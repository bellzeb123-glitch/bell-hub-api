package pl.bell.hub.api;

import java.util.List;

/**
 * Kontrakt, ktory implementuje kazdy plugin Bell chcacy pojawic sie w panelu BellHub.
 *
 * <p>Rejestracja (w {@code onEnable} pluginu):
 * <pre>
 *   Bukkit.getServicesManager().register(BellModule.class, new MyModule(),
 *           this, org.bukkit.plugin.ServicePriority.Normal);
 * </pre>
 * BellHub odkrywa wszystkie zarejestrowane moduly przez ServicesManager — zero
 * twardych zaleznosci. Przyszly plugin = implementuje ten interfejs i juz jest w panelu.
 */
public interface BellModule {

    /** Stabilny identyfikator modulu, np. {@code "belllands"}. Uzywany w URL-ach API. */
    String id();

    /** Nazwa wyswietlana w nawigacji panelu, np. {@code "BellLands"}. */
    String displayName();

    /** Nazwa ikony Tabler (outline), np. {@code "map-pin"}. Bez prefiksu {@code ti-}. */
    String icon();

    /**
     * Uprawnienie wymagane, by zobaczyc/uzyc modul w panelu, np.
     * {@code "bellhub.module.belllands"}. {@code null} = tylko {@code bellhub.admin}.
     */
    default String permission() {
        return null;
    }

    /**
     * Statystyki pokazywane na karcie modulu na pulpicie. Wywolywane na watku serwera
     * (BellHub zapewnia bezpieczny kontekst) — nie blokuj dlugo.
     */
    List<Stat> dashboard();

    /**
     * Markery wnoszone na mape (claimy, warpy, domy, skrzynie itd.). Domyslnie brak.
     * BellHub filtruje wg {@link MapFilter} i laczy markery wszystkich modulow.
     */
    default List<MapMarker> markers(MapFilter filter) {
        return List.of();
    }

    /**
     * Wykonanie akcji wywolanej z panelu (np. give, ban, delete). Domyslnie brak wsparcia.
     * Implementacja MUSI sama sprawdzic uprawnienia {@code actor} dla danej akcji.
     */
    default ActionResult invoke(HubAction action, Actor actor) {
        return ActionResult.error("Modul nie obsluguje akcji.");
    }

    /**
     * Lista akcji admina udostepnianych panelowi (zarzadzanie). Panel renderuje je generycznie.
     * Domyslnie brak (modul tylko do odczytu).
     */
    default List<ActionDef> actions() {
        return List.of();
    }

    /**
     * Strukturalne dane do bogatych widokow admina (np. "player" → strefy/flagi/warpy gracza,
     * "settings" → ustawienia globalne). Zwraca surowy JSON. Domyslnie pusty obiekt.
     *
     * @param viewId identyfikator widoku
     * @param params parametry (np. nick gracza)
     */
    default String view(String viewId, java.util.Map<String, String> params) {
        return "{}";
    }

    /**
     * Tematy strumienia na zywo (WebSocket), ktore ten modul publikuje do panelu,
     * np. {@code "chat"} dla podgladu czatu graczy. Panel subskrybuje wybrane tematy
     * przez {@code /api/v1/ws} i otrzymuje zdarzenia publikowane przez modul w runtime.
     * Domyslnie brak (modul bez strumienia live).
     */
    default List<String> liveTopics() {
        return List.of();
    }
}
