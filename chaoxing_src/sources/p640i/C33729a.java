package p640i;

import android.annotation.SuppressLint;
import android.database.sqlite.SQLiteTransactionListener;
import androidx.sqlite.p020db.SupportSQLiteDatabase;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: i.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final /* synthetic */ class C33729a {
    /* renamed from: d */
    public static boolean m136613d(SupportSQLiteDatabase supportSQLiteDatabase) {
        return false;
    }

    /* renamed from: b */
    public static void m136611b(SupportSQLiteDatabase supportSQLiteDatabase, @NotNull SQLiteTransactionListener transactionListener) {
        C35645f0.m144276p(transactionListener, "transactionListener");
        supportSQLiteDatabase.beginTransactionWithListener(transactionListener);
    }

    /* renamed from: c */
    public static void m136612c(SupportSQLiteDatabase supportSQLiteDatabase, @NotNull String sql, @SuppressLint({"ArrayReturn"}) @Nullable Object[] objArr) {
        C35645f0.m144276p(sql, "sql");
        throw new UnsupportedOperationException();
    }

    /* renamed from: a */
    public static void m136610a(SupportSQLiteDatabase supportSQLiteDatabase) {
        supportSQLiteDatabase.beginTransaction();
    }
}
