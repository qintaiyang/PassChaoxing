package p221h;

import androidx.annotation.IntRange;
import androidx.sqlite.SQLiteStatement;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: h.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final /* synthetic */ class C5935a {
    /* renamed from: b */
    public static void m20006b(SQLiteStatement sQLiteStatement, @IntRange(from = 1) int i9, float f10) {
        sQLiteStatement.mo26471bindDouble(i9, f10);
    }

    /* renamed from: c */
    public static void m20007c(SQLiteStatement sQLiteStatement, @IntRange(from = 1) int i9, int i10) {
        sQLiteStatement.mo26472bindLong(i9, i10);
    }

    /* renamed from: a */
    public static void m20005a(SQLiteStatement sQLiteStatement, @IntRange(from = 1) int i9, boolean z9) {
        sQLiteStatement.mo26472bindLong(i9, z9 ? 1L : 0L);
    }

    /* renamed from: d */
    public static boolean m20008d(SQLiteStatement sQLiteStatement, @IntRange(from = 0) int i9) {
        if (sQLiteStatement.getLong(i9) != 0) {
            return true;
        }
        return false;
    }

    @NotNull
    /* renamed from: e */
    public static List m20009e(SQLiteStatement sQLiteStatement) {
        int columnCount = sQLiteStatement.getColumnCount();
        ArrayList arrayList = new ArrayList(columnCount);
        for (int i9 = 0; i9 < columnCount; i9++) {
            arrayList.add(sQLiteStatement.getColumnName(i9));
        }
        return arrayList;
    }

    /* renamed from: f */
    public static float m20010f(SQLiteStatement sQLiteStatement, @IntRange(from = 0) int i9) {
        return (float) sQLiteStatement.getDouble(i9);
    }

    /* renamed from: g */
    public static int m20011g(SQLiteStatement sQLiteStatement, @IntRange(from = 0) int i9) {
        return (int) sQLiteStatement.getLong(i9);
    }
}
