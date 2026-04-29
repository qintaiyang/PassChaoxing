package p231i;

import android.annotation.SuppressLint;
import android.database.sqlite.SQLiteTransactionListener;
import androidx.sqlite.p003db.SupportSQLiteDatabase;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: i.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final /* synthetic */ class C5996a {
    /* renamed from: d */
    public static boolean m20184d(SupportSQLiteDatabase supportSQLiteDatabase) {
        return false;
    }

    /* renamed from: b */
    public static void m20182b(SupportSQLiteDatabase supportSQLiteDatabase, @NotNull SQLiteTransactionListener sQLiteTransactionListener) {
        f0.p(sQLiteTransactionListener, "transactionListener");
        supportSQLiteDatabase.beginTransactionWithListener(sQLiteTransactionListener);
    }

    /* renamed from: c */
    public static void m20183c(SupportSQLiteDatabase supportSQLiteDatabase, @NotNull String str, @SuppressLint({"ArrayReturn"}) @Nullable Object[] objArr) {
        f0.p(str, "sql");
        throw new UnsupportedOperationException();
    }

    /* renamed from: a */
    public static void m20181a(SupportSQLiteDatabase supportSQLiteDatabase) {
        supportSQLiteDatabase.beginTransaction();
    }
}
