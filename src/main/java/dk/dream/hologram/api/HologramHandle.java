package dk.dream.hologram.api;

import org.bukkit.Location;

import java.util.List;

public interface HologramHandle {

    String getName();

    Location getLocation();

    List<String> getLines();

    void teleport(Location location);

    void setLine(int index, String line);

    boolean addLine(String line);

    void removeLine(int index);

    void delete();

    void save();

    int MAX_LINES = 14;
}
