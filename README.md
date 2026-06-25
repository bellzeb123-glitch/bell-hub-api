# bell-hub-api

Publiczny kontrakt SPI panelu **BellHub** (webowy panel-hub ekosystemu Bell dla Minecraft/Paper).

To repozytorium zawiera wyłącznie **interfejsy i rekordy** opisujące jak plugin podłącza się do panelu —
żadnej logiki ani kodu samego panelu. Implementację (serwer WWW, mapa, auth) dostarcza zamknięty plugin BellHub
w runtime (relacja `softdepend: [BellHub]`).

## Użycie (Maven, przez JitPack)

```xml
<repositories>
    <repository>
        <id>jitpack.io</id>
        <url>https://jitpack.io</url>
    </repository>
</repositories>

<dependency>
    <groupId>com.github.bellzeb123-glitch</groupId>
    <artifactId>bell-hub-api</artifactId>
    <version>0.1.0</version>
    <scope>provided</scope>
</dependency>
```

`scope=provided` — klas API **nie bundlujemy** do jara pluginu; dostarcza je BellHub w runtime.

## Implementacja modułu

Zaimplementuj `pl.bell.hub.api.BellModule` i zarejestruj instancję przez Bukkit `ServicesManager`
w `onEnable()` za guardem `if (getServer().getPluginManager().getPlugin("BellHub") != null)`.
BellHub odkryje moduł automatycznie.

## Główne typy

- `BellModule` — interfejs modułu (id, displayName, dashboard, markers, view, invoke, actions, liveTopics)
- `MapMarker`, `MapFilter` — nakładka na mapę
- `Stat` — kafelek pulpitu
- `ActionDef`, `ActionField`, `HubAction`, `ActionResult`, `Actor` — akcje zarządzania
- `TileProvider` — dostawca kafelków terenu (np. Pl3xMap)
