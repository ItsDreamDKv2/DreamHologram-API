package dk.dream.hologram.api;

import org.bukkit.Location;

import java.util.Collection;
import java.util.List;

public interface HologramAPI {

    void createHologram(String name, Location location, List<String> lines);

    void createHologram(String name, Location location, String... lines);

    boolean deleteHologram(String name);

    boolean renameHologram(String oldName, String newName);

    HologramHandle getHologram(String name);

    boolean exists(String name);

    Collection<HologramHandle> getHolograms();

    void reload();
}
