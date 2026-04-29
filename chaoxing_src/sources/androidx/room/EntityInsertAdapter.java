package androidx.room;

import androidx.annotation.RestrictTo;
import androidx.room.util.SQLiteConnectionUtil;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.C35487h2;
import kotlin.collections.C35378g0;
import kotlin.collections.C35381h0;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35648h;
import kotlin.jvm.internal.InterfaceC35673t0;
import n50.C37877a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nEntityInsertAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EntityInsertAdapter.kt\nandroidx/room/EntityInsertAdapter\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,264:1\n13402#2,2:265\n1863#3,2:267\n*S KotlinDebug\n*F\n+ 1 EntityInsertAdapter.kt\nandroidx/room/EntityInsertAdapter\n*L\n223#1:265,2\n250#1:267,2\n*E\n"})
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public abstract class EntityInsertAdapter<T> {
    public abstract void bind(@NotNull SQLiteStatement sQLiteStatement, T t11);

    @NotNull
    public abstract String createQuery();

    public final void insert(@NotNull SQLiteConnection connection, @Nullable T t11) {
        C35645f0.m144276p(connection, "connection");
        if (t11 == null) {
            return;
        }
        SQLiteStatement sQLiteStatementPrepare = connection.prepare(createQuery());
        try {
            bind(sQLiteStatementPrepare, t11);
            sQLiteStatementPrepare.step();
            C37877a.m155862c(sQLiteStatementPrepare, null);
        } finally {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final long[] insertAndReturnIdsArray(@NotNull SQLiteConnection connection, @Nullable Collection<? extends T> collection) {
        long lastInsertedRowId;
        C35645f0.m144276p(connection, "connection");
        if (collection == null) {
            return new long[0];
        }
        SQLiteStatement sQLiteStatementPrepare = connection.prepare(createQuery());
        try {
            int size = collection.size();
            long[] jArr = new long[size];
            for (int i11 = 0; i11 < size; i11++) {
                Object objM143334k2 = C35411r0.m143334k2(collection, i11);
                if (objM143334k2 != null) {
                    bind(sQLiteStatementPrepare, objM143334k2);
                    sQLiteStatementPrepare.step();
                    sQLiteStatementPrepare.reset();
                    lastInsertedRowId = SQLiteConnectionUtil.getLastInsertedRowId(connection);
                } else {
                    lastInsertedRowId = -1;
                }
                jArr[i11] = lastInsertedRowId;
            }
            C37877a.m155862c(sQLiteStatementPrepare, null);
            return jArr;
        } finally {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final Long[] insertAndReturnIdsArrayBox(@NotNull SQLiteConnection connection, @Nullable Collection<? extends T> collection) {
        long lastInsertedRowId;
        C35645f0.m144276p(connection, "connection");
        if (collection == null) {
            return new Long[0];
        }
        SQLiteStatement sQLiteStatementPrepare = connection.prepare(createQuery());
        try {
            int size = collection.size();
            Long[] lArr = new Long[size];
            for (int i11 = 0; i11 < size; i11++) {
                Object objM143334k2 = C35411r0.m143334k2(collection, i11);
                if (objM143334k2 != null) {
                    bind(sQLiteStatementPrepare, objM143334k2);
                    sQLiteStatementPrepare.step();
                    sQLiteStatementPrepare.reset();
                    lastInsertedRowId = SQLiteConnectionUtil.getLastInsertedRowId(connection);
                } else {
                    lastInsertedRowId = -1;
                }
                lArr[i11] = Long.valueOf(lastInsertedRowId);
            }
            C37877a.m155862c(sQLiteStatementPrepare, null);
            return lArr;
        } finally {
        }
    }

    @NotNull
    public final List<Long> insertAndReturnIdsList(@NotNull SQLiteConnection connection, @Nullable T[] tArr) {
        C35645f0.m144276p(connection, "connection");
        if (tArr == null) {
            return C35381h0.m142535J();
        }
        List listM142515j = C35378g0.m142515j();
        SQLiteStatement sQLiteStatementPrepare = connection.prepare(createQuery());
        try {
            for (T t11 : tArr) {
                if (t11 != null) {
                    bind(sQLiteStatementPrepare, t11);
                    sQLiteStatementPrepare.step();
                    sQLiteStatementPrepare.reset();
                    listM142515j.add(Long.valueOf(SQLiteConnectionUtil.getLastInsertedRowId(connection)));
                } else {
                    listM142515j.add(-1L);
                }
            }
            C35487h2 c35487h2 = C35487h2.f133515a;
            C37877a.m155862c(sQLiteStatementPrepare, null);
            return C35378g0.m142507b(listM142515j);
        } finally {
        }
    }

    public final long insertAndReturnId(@NotNull SQLiteConnection connection, @Nullable T t11) {
        C35645f0.m144276p(connection, "connection");
        if (t11 == null) {
            return -1L;
        }
        SQLiteStatement sQLiteStatementPrepare = connection.prepare(createQuery());
        try {
            bind(sQLiteStatementPrepare, t11);
            sQLiteStatementPrepare.step();
            C37877a.m155862c(sQLiteStatementPrepare, null);
            return SQLiteConnectionUtil.getLastInsertedRowId(connection);
        } finally {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void insert(@NotNull SQLiteConnection connection, @Nullable T[] tArr) {
        C35645f0.m144276p(connection, "connection");
        if (tArr == null) {
            return;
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
                }
            }
            C35487h2 c35487h2 = C35487h2.f133515a;
            C37877a.m155862c(sQLiteStatementPrepare, null);
        } finally {
        }
    }

    @NotNull
    public final long[] insertAndReturnIdsArray(@NotNull SQLiteConnection connection, @Nullable T[] tArr) {
        long lastInsertedRowId;
        C35645f0.m144276p(connection, "connection");
        if (tArr == null) {
            return new long[0];
        }
        SQLiteStatement sQLiteStatementPrepare = connection.prepare(createQuery());
        try {
            int length = tArr.length;
            long[] jArr = new long[length];
            for (int i11 = 0; i11 < length; i11++) {
                T t11 = tArr[i11];
                if (t11 != null) {
                    bind(sQLiteStatementPrepare, t11);
                    sQLiteStatementPrepare.step();
                    sQLiteStatementPrepare.reset();
                    lastInsertedRowId = SQLiteConnectionUtil.getLastInsertedRowId(connection);
                } else {
                    lastInsertedRowId = -1;
                }
                jArr[i11] = lastInsertedRowId;
            }
            C37877a.m155862c(sQLiteStatementPrepare, null);
            return jArr;
        } finally {
        }
    }

    @NotNull
    public final Long[] insertAndReturnIdsArrayBox(@NotNull SQLiteConnection connection, @Nullable T[] tArr) {
        long lastInsertedRowId;
        C35645f0.m144276p(connection, "connection");
        if (tArr == null) {
            return new Long[0];
        }
        SQLiteStatement sQLiteStatementPrepare = connection.prepare(createQuery());
        try {
            int length = tArr.length;
            Long[] lArr = new Long[length];
            for (int i11 = 0; i11 < length; i11++) {
                T t11 = tArr[i11];
                if (t11 != null) {
                    bind(sQLiteStatementPrepare, t11);
                    sQLiteStatementPrepare.step();
                    sQLiteStatementPrepare.reset();
                    lastInsertedRowId = SQLiteConnectionUtil.getLastInsertedRowId(connection);
                } else {
                    lastInsertedRowId = -1;
                }
                lArr[i11] = Long.valueOf(lastInsertedRowId);
            }
            C37877a.m155862c(sQLiteStatementPrepare, null);
            return lArr;
        } finally {
        }
    }

    public final void insert(@NotNull SQLiteConnection connection, @Nullable Iterable<? extends T> iterable) {
        C35645f0.m144276p(connection, "connection");
        if (iterable == null) {
            return;
        }
        SQLiteStatement sQLiteStatementPrepare = connection.prepare(createQuery());
        try {
            for (T t11 : iterable) {
                if (t11 != null) {
                    bind(sQLiteStatementPrepare, t11);
                    sQLiteStatementPrepare.step();
                    sQLiteStatementPrepare.reset();
                }
            }
            C35487h2 c35487h2 = C35487h2.f133515a;
            C37877a.m155862c(sQLiteStatementPrepare, null);
        } finally {
        }
    }

    @NotNull
    public final List<Long> insertAndReturnIdsList(@NotNull SQLiteConnection connection, @Nullable Collection<? extends T> collection) {
        C35645f0.m144276p(connection, "connection");
        if (collection == null) {
            return C35381h0.m142535J();
        }
        List listM142515j = C35378g0.m142515j();
        SQLiteStatement sQLiteStatementPrepare = connection.prepare(createQuery());
        try {
            for (T t11 : collection) {
                if (t11 != null) {
                    bind(sQLiteStatementPrepare, t11);
                    sQLiteStatementPrepare.step();
                    sQLiteStatementPrepare.reset();
                    listM142515j.add(Long.valueOf(SQLiteConnectionUtil.getLastInsertedRowId(connection)));
                } else {
                    listM142515j.add(-1L);
                }
            }
            C35487h2 c35487h2 = C35487h2.f133515a;
            C37877a.m155862c(sQLiteStatementPrepare, null);
            return C35378g0.m142507b(listM142515j);
        } finally {
        }
    }
}
