package androidx.core.database;

import android.database.Cursor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class CursorKt {
    @Nullable
    public static final byte[] getBlobOrNull(@NotNull Cursor cursor, int i11) {
        if (cursor.isNull(i11)) {
            return null;
        }
        return cursor.getBlob(i11);
    }

    @Nullable
    public static final Double getDoubleOrNull(@NotNull Cursor cursor, int i11) {
        if (cursor.isNull(i11)) {
            return null;
        }
        return Double.valueOf(cursor.getDouble(i11));
    }

    @Nullable
    public static final Float getFloatOrNull(@NotNull Cursor cursor, int i11) {
        if (cursor.isNull(i11)) {
            return null;
        }
        return Float.valueOf(cursor.getFloat(i11));
    }

    @Nullable
    public static final Integer getIntOrNull(@NotNull Cursor cursor, int i11) {
        if (cursor.isNull(i11)) {
            return null;
        }
        return Integer.valueOf(cursor.getInt(i11));
    }

    @Nullable
    public static final Long getLongOrNull(@NotNull Cursor cursor, int i11) {
        if (cursor.isNull(i11)) {
            return null;
        }
        return Long.valueOf(cursor.getLong(i11));
    }

    @Nullable
    public static final Short getShortOrNull(@NotNull Cursor cursor, int i11) {
        if (cursor.isNull(i11)) {
            return null;
        }
        return Short.valueOf(cursor.getShort(i11));
    }

    @Nullable
    public static final String getStringOrNull(@NotNull Cursor cursor, int i11) {
        if (cursor.isNull(i11)) {
            return null;
        }
        return cursor.getString(i11);
    }
}
