package p045h;

import android.support.v4.media.session.PlaybackStateCompat;
import androidx.annotation.IntRange;
import androidx.sqlite.SQLiteStatement;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: h.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final /* synthetic */ class C2874a {
    /* renamed from: b */
    public static void m4145b(SQLiteStatement sQLiteStatement, @IntRange(from = PlaybackStateCompat.ACTION_STOP) int i2, float f2) {
        sQLiteStatement.mo4395bindDouble(i2, f2);
    }

    /* renamed from: c */
    public static void m4146c(SQLiteStatement sQLiteStatement, @IntRange(from = PlaybackStateCompat.ACTION_STOP) int i2, int i3) {
        sQLiteStatement.mo4396bindLong(i2, i3);
    }

    /* renamed from: a */
    public static void m4144a(SQLiteStatement sQLiteStatement, @IntRange(from = PlaybackStateCompat.ACTION_STOP) int i2, boolean z) {
        sQLiteStatement.mo4396bindLong(i2, z ? 1L : 0L);
    }

    /* renamed from: d */
    public static boolean m4147d(SQLiteStatement sQLiteStatement, @IntRange(from = 0) int i2) {
        if (sQLiteStatement.getLong(i2) != 0) {
            return true;
        }
        return false;
    }

    @NotNull
    /* renamed from: e */
    public static List m4148e(SQLiteStatement sQLiteStatement) {
        int columnCount = sQLiteStatement.getColumnCount();
        ArrayList arrayList = new ArrayList(columnCount);
        for (int i2 = 0; i2 < columnCount; i2++) {
            arrayList.add(sQLiteStatement.getColumnName(i2));
        }
        return arrayList;
    }

    /* renamed from: f */
    public static float m4149f(SQLiteStatement sQLiteStatement, @IntRange(from = 0) int i2) {
        return (float) sQLiteStatement.getDouble(i2);
    }

    /* renamed from: g */
    public static int m4150g(SQLiteStatement sQLiteStatement, @IntRange(from = 0) int i2) {
        return (int) sQLiteStatement.getLong(i2);
    }
}
