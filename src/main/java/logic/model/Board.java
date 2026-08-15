
package logic.model;

import logic.tiles.Tile;

import java.io.Serializable;
import java.util.List;

public class Board<T extends Tile> implements Serializable {
    private static final long serialVersionUID = 1L;
    private final List<T> tiles;

    public Board(List<T> tiles) {
        this.tiles = tiles;
    }

    public T getTile(int index) {
        return tiles.get(index);
    }

    public List<T> getTiles() {
        return tiles;
    }

    public int getSize() {
        return tiles.size();
    }
}