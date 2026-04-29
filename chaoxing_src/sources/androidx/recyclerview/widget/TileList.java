package androidx.recyclerview.widget;

import android.util.SparseArray;
import androidx.annotation.NonNull;
import java.lang.reflect.Array;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class TileList<T> {
    Tile<T> mLastAccessedTile;
    final int mTileSize;
    private final SparseArray<Tile<T>> mTiles = new SparseArray<>(10);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Tile<T> {
        public int mItemCount;
        public final T[] mItems;
        Tile<T> mNext;
        public int mStartPosition;

        public boolean containsPosition(int i11) {
            int i12 = this.mStartPosition;
            return i12 <= i11 && i11 < i12 + this.mItemCount;
        }

        public T getByPosition(int i11) {
            return this.mItems[i11 - this.mStartPosition];
        }

        public Tile(@NonNull Class<T> cls, int i11) {
            this.mItems = (T[]) ((Object[]) Array.newInstance((Class<?>) cls, i11));
        }
    }

    public Tile<T> addOrReplace(Tile<T> tile) {
        int iIndexOfKey = this.mTiles.indexOfKey(tile.mStartPosition);
        if (iIndexOfKey < 0) {
            this.mTiles.put(tile.mStartPosition, tile);
            return null;
        }
        Tile<T> tileValueAt = this.mTiles.valueAt(iIndexOfKey);
        this.mTiles.setValueAt(iIndexOfKey, tile);
        if (this.mLastAccessedTile == tileValueAt) {
            this.mLastAccessedTile = tile;
        }
        return tileValueAt;
    }

    public void clear() {
        this.mTiles.clear();
    }

    public Tile<T> getAtIndex(int i11) {
        if (i11 < 0 || i11 >= this.mTiles.size()) {
            return null;
        }
        return this.mTiles.valueAt(i11);
    }

    public T getItemAt(int i11) {
        Tile<T> tile = this.mLastAccessedTile;
        if (tile == null || !tile.containsPosition(i11)) {
            int iIndexOfKey = this.mTiles.indexOfKey(i11 - (i11 % this.mTileSize));
            if (iIndexOfKey < 0) {
                return null;
            }
            this.mLastAccessedTile = this.mTiles.valueAt(iIndexOfKey);
        }
        return this.mLastAccessedTile.getByPosition(i11);
    }

    public Tile<T> removeAtPos(int i11) {
        Tile<T> tile = this.mTiles.get(i11);
        if (this.mLastAccessedTile == tile) {
            this.mLastAccessedTile = null;
        }
        this.mTiles.delete(i11);
        return tile;
    }

    public int size() {
        return this.mTiles.size();
    }

    public TileList(int i11) {
        this.mTileSize = i11;
    }
}
