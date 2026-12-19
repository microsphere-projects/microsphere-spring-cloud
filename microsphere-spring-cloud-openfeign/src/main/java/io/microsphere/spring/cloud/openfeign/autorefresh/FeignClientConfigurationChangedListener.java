package io.microsphere.spring.cloud.openfeign.autorefresh;

import org.springframework.cloud.context.environment.EnvironmentChangeEvent;
import org.springframework.context.ApplicationListener;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

import static io.microsphere.collection.SetUtils.newHashSet;

/**
 * @author <a href="mailto:maimengzzz@gmail.com">韩超</a>
 * @since 1.0.0
 */
public class FeignClientConfigurationChangedListener implements ApplicationListener<EnvironmentChangeEvent> {

    private final FeignComponentRegistry registry;

    /**
     * Constructs a listener that refreshes Feign components when the environment changes.
     *
     * <h3>Example Usage</h3>
     * <pre>{@code
     * FeignComponentRegistry registry = ...;
     * FeignClientConfigurationChangedListener listener =
     *     new FeignClientConfigurationChangedListener(registry);
     * }</pre>
     *
     * @param registry the {@link FeignComponentRegistry} used to refresh affected Feign components
     */
    public FeignClientConfigurationChangedListener(FeignComponentRegistry registry) {
        this.registry = registry;
    }

    private final String PREFIX = "spring.cloud.openfeign.client.config.";

    /**
     * Handles an {@link EnvironmentChangeEvent} by resolving which Feign clients are affected
     * and triggering a refresh on the corresponding components in the registry.
     *
     * <h3>Example Usage</h3>
     * <pre>{@code
     * // Invoked automatically by the Spring event system
     * listener.onApplicationEvent(environmentChangeEvent);
     * }</pre>
     *
     * @param event the {@link EnvironmentChangeEvent} containing the changed property keys
     */
    @Override
    public void onApplicationEvent(EnvironmentChangeEvent event) {
        Map<String, Set<String>> effectiveClients = resolveChangedClient(event);
        if (!effectiveClients.isEmpty()) {
            effectiveClients.forEach(registry::refresh);
        }
    }

    /**
     * Resolves which Feign client names and their changed configuration keys are affected
     * by the given {@link EnvironmentChangeEvent}.
     *
     * <h3>Example Usage</h3>
     * <pre>{@code
     * Map<String, Set<String>> changed = listener.resolveChangedClient(event);
     * // e.g. {"my-client" -> {"retryer", "decoder"}}
     * }</pre>
     *
     * @param event the {@link EnvironmentChangeEvent} containing the changed property keys
     * @return a map of client names to their changed configuration sub-keys
     */
    protected Map<String, Set<String>> resolveChangedClient(EnvironmentChangeEvent event) {
        Set<String> keys = event.getKeys();
        Set<String> clientNames = this.registry.getClientNames();
        Map<String, Set<String>> effectiveClients = new LinkedHashMap<>();
        for (String key : keys) {
            if (!key.startsWith(PREFIX)) {
                continue;
            }
            String changedConfig = key.substring(PREFIX.length());
            String clientName = matchClientName(changedConfig, clientNames);
            if (clientName == null) {
                continue;
            }
            String subConfig = changedConfig.substring(clientName.length() + 1);
            if (subConfig.isEmpty()) {
                continue;
            }
            effectiveClients.computeIfAbsent(clientName, name -> newHashSet()).add(subConfig);
        }
        return effectiveClients;
    }

    private static String matchClientName(String changedConfig, Set<String> clientNames) {
        if (clientNames.contains(changedConfig)) {
            return null;
        }
        String matchedClientName = null;
        for (String clientName : clientNames) {
            if (clientName.isEmpty()) {
                continue;
            }
            if (changedConfig.startsWith(clientName + ".") &&
                    (matchedClientName == null || clientName.length() > matchedClientName.length())) {
                matchedClientName = clientName;
            }
        }
        return matchedClientName;
    }

}