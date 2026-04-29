package p609h;

import androidx.annotation.IntRange;
import androidx.sqlite.SQLiteStatement;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: h.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final /* synthetic */ class C33459a {
    /* renamed from: b */
    public static void m135559b(SQLiteStatement sQLiteStatement, @IntRange(from = 1) int i11, float f11) {
        sQLiteStatement.mo170253bindDouble(i11, f11);
    }

    /* renamed from: c */
    public static void m135560c(SQLiteStatement sQLiteStatement, @IntRange(from = 1) int i11, int i12) {
        sQLiteStatement.mo170254bindLong(i11, i12);
    }

    /* renamed from: a */
    public static void m135558a(SQLiteStatement sQLiteStatement, @IntRange(from = 1) int i11, boolean z11) {
        sQLiteStatement.mo170254bindLong(i11, z11 ? 1L : 0L);
    }

    /* renamed from: d */
    public static boolean m135561d(SQLiteStatement sQLiteStatement, @IntRange(from = 0) int i11) {
        if (sQLiteStatement.getLong(i11) != 0) {
            return true;
        }
        return false;
    }

    @NotNull
    /* renamed from: e */
    public static List m135562e(SQLiteStatement sQLiteStatement) {
        int columnCount = sQLiteStatement.getColumnCount();
        ArrayList arrayList = new ArrayList(columnCount);
        for (int i11 = 0; i11 < columnCount; i11++) {
            arrayList.add(sQLiteStatement.getColumnName(i11));
        }
        return arrayList;
    }

    /* renamed from: f */
    public static float m135563f(SQLiteStatement sQLiteStatement, @IntRange(from = 0) int i11) {
        return (float) sQLiteStatement.getDouble(i11);
    }

    /* renamed from: g */
    public static int m135564g(SQLiteStatement sQLiteStatement, @IntRange(from = 0) int i11) {
        return (int) sQLiteStatement.getLong(i11);
    }
}
