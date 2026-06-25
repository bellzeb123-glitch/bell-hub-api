package pl.bell.hub.api;

import java.util.List;

/**
 * Deklaracja akcji admina, ktora moduł udostepnia panelowi. Panel renderuje przycisk/formularz
 * z {@link #fields()} i wysyla {@link HubAction} z {@link #id()} do {@code invoke(...)}.
 *
 * @param id          identyfikator akcji, np. "claim.delete"
 * @param label       etykieta w UI
 * @param category    sekcja UI, np. "Działki", "Flagi", "Limity", "Ustawienia"
 * @param destructive czy wymaga potwierdzenia (usuwanie itp.)
 * @param fields      pola formularza (puste = akcja-przycisk bez parametrow)
 */
public record ActionDef(String id, String label, String category, boolean destructive, List<ActionField> fields) {

    public static ActionDef of(String id, String label, String category, ActionField... fields) {
        return new ActionDef(id, label, category, false, List.of(fields));
    }

    public static ActionDef destructive(String id, String label, String category, ActionField... fields) {
        return new ActionDef(id, label, category, true, List.of(fields));
    }
}
