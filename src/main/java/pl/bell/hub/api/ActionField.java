package pl.bell.hub.api;

import java.util.List;

/**
 * Pole formularza akcji admina. Panel renderuje je generycznie wg typu.
 *
 * @param key     nazwa parametru przekazywanego do {@link HubAction}
 * @param label   etykieta w UI
 * @param type    "text" | "number" | "bool" | "select" | "player" | "world" | "hidden"
 * @param options dla "select" — dostepne wartosci; w innych typach puste
 */
public record ActionField(String key, String label, String type, List<String> options) {

    public static ActionField text(String key, String label) {
        return new ActionField(key, label, "text", List.of());
    }

    public static ActionField number(String key, String label) {
        return new ActionField(key, label, "number", List.of());
    }

    public static ActionField bool(String key, String label) {
        return new ActionField(key, label, "bool", List.of());
    }

    public static ActionField select(String key, String label, List<String> options) {
        return new ActionField(key, label, "select", options);
    }

    public static ActionField player(String key, String label) {
        return new ActionField(key, label, "player", List.of());
    }

    /** Ukryte pole (np. id strefy podstawiane z kontekstu, nie pokazywane uzytkownikowi). */
    public static ActionField hidden(String key) {
        return new ActionField(key, key, "hidden", List.of());
    }
}
