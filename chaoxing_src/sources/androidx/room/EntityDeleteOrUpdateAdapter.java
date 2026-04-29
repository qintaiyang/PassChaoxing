package androidx.room;

import androidx.annotation.RestrictTo;
import androidx.room.util.SQLiteConnectionUtil;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import java.util.Iterator;
import kotlin.C35487h2;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35648h;
import n50.C37877a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public abstract class EntityDeleteOrUpdateAdapter<T> {
    public abstract void bind(@NotNull SQLiteStatement sQLiteStatement, T t11);

    @NotNull
    public abstract String createQuery();

    public final int handleMultiple(@NotNull SQLiteConnection connection, @Nullable Iterable<? extends T> iterable) {
        C35645f0.m144276p(connection, "connection");
        int totalChangedRows = 0;
        if (iterable == null) {
            return 0;
        }
        SQLiteStatement sQLiteStatementPrepare = connection.prepare(createQuery());
        try {
            for (T t11 : iterable) {
                if (t11 != null) {
                    bind(sQLiteStatementPrepare, t11);
                    sQLiteStatementPrepare.step();
                    sQLiteStatementPrepare.reset();
                    totalChangedRows += SQLiteConnectionUtil.getTotalChangedRows(connection);
                }
            }
            C35487h2 c35487h2 = C35487h2.f133515a;
            C37877a.m155862c(sQLiteStatementPrepare, null);
            return totalChangedRows;
        } finally {
        }
    }

    public final int handle(@NotNull SQLiteConnection connection, @Nullable T t11) {
        C35645f0.m144276p(connection, "connection");
        if (t11 == null) {
            return 0;
        }
        SQLiteStatement sQLiteStatementPrepare = connection.prepare(createQuery());
        try {
            bind(sQLiteStatementPrepare, t11);
            sQLiteStatementPrepare.step();
            C37877a.m155862c(sQLiteStatementPrepare, null);
            return SQLiteConnectionUtil.getTotalChangedRows(connection);
        } finally {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int handleMultiple(@NotNull SQLiteConnection connection, @Nullable T[] tArr) {
        C35645f0.m144276p(connection, "connection");
        int totalChangedRows = 0;
        if (tArr == null) {
            return 0;
        }
        SQLiteStatement sQLiteStatementPrepare = connection.prepare(createQuery());
        try {
            Iterator itM144289a = C35648h.m144289a(tArr);
            while (itM144289a.hasNext()) {
                Object next = itM144289a.next();
                if (next != null) {
                    bind(sQLiteStatementPrepare, next);
                    sQLiteStatementPrepare.step();
                    sQLiteStatementPrepare.reset();
                    totalChangedRows += SQLiteConnectionUtil.getTotalChangedRows(connection);
                }
            }
            C35487h2 c35487h2 = C35487h2.f133515a;
            C37877a.m155862c(sQLiteStatementPrepare, null);
            return totalChangedRows;
        } finally {
        }
    }
}
