import java.util.*;

public class ConfigService{
        private final Map<String, String> config;

        public ConfigService(Map<String, String> config) {
            this.config = config;
        }

        public Optional<String> get(String key) {
            return Optional.ofNullable(config.get(key));
        }

        public String getOrDefault(String key, String defaultValue) {
            return get(key).orElse(defaultValue);
        }

        public Optional<Integer> getInt(String key) {
            return get(key).flatMap(value -> {
                try {
                    return Optional.of(Integer.parseInt(value));
                } catch (NumberFormatException e) {
                    return Optional.empty();
                }
            });
        }

        public Optional<Boolean> getBoolean(String key) {
            return get(key).flatMap(value -> {
                if (value.equalsIgnoreCase("true")) {
                    return Optional.of(true);
                }
                if (value.equalsIgnoreCase("false")) {
                    return Optional.of(false);
                }
                return Optional.empty();
            });
        }

        public boolean isEnabled(String featureKey) {
            return getBoolean(featureKey).orElse(false);
        }

    public static void main(String[] args) {
        Map<String, String> configs = Map.of("app.name", "Config","max.users", "100","feature.login", "true","feature.payment", "false","timeout", "abc","debug", "yes");
        ConfigService service = new ConfigService(configs);

        System.out.println("app.name: "+ service.get("app.name").orElse("Not Found"));
        System.out.println("version: "+ service.get("version").orElse("Not Found"));
        System.out.println("theme: "+ service.getOrDefault("theme", "Light"));
        System.out.println("max.users: "+ service.getInt("max.users").orElse(null));
        System.out.println("timeout: "+ service.getInt("timeout").orElse(null));
        System.out.println("port: "+ service.getInt("port").orElse(null));
        System.out.println("feature.login: "+ service.getBoolean("feature.login").orElse(null));
        System.out.println("feature.payment: "+ service.getBoolean("feature.payment").orElse(null));
        System.out.println("debug: "+ service.getBoolean("debug").orElse(null));
        System.out.println("logging: "+ service.getBoolean("logging").orElse(null));
        System.out.println("Login Enabled: "+ service.isEnabled("feature.login"));
        System.out.println("Payment Enabled: "+ service.isEnabled("feature.payment"));
        System.out.println("Logging Enabled: "+ service.isEnabled("logging"));
    }
}