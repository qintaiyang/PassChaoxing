package androidx.room;

import android.database.SQLException;
import androidx.annotation.RestrictTo;
import androidx.sqlite.SQLiteConnection;
import java.util.Collection;
import java.util.List;
import kotlin.collections.C35378g0;
import kotlin.collections.C35381h0;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.text.C36680l0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nEntityUpsertAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EntityUpsertAdapter.kt\nandroidx/room/EntityUpsertAdapter\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,238:1\n13402#2,2:239\n13402#2,2:243\n1863#3,2:241\n1863#3,2:245\n*S KotlinDebug\n*F\n+ 1 EntityUpsertAdapter.kt\nandroidx/room/EntityUpsertAdapter\n*L\n61#1:239,2\n139#1:243,2\n73#1:241,2\n157#1:245,2\n*E\n"})
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class EntityUpsertAdapter<T> {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    private static final String ErrorMsg = "unique";

    @NotNull
    private static final String SQLITE_CONSTRAINT_PRIMARYKEY = "1555";

    @NotNull
    private static final String SQLITE_CONSTRAINT_UNIQUE = "2067";

    @NotNull
    private final EntityInsertAdapter<T> entityInsertAdapter;

    @NotNull
    private final EntityDeleteOrUpdateAdapter<T> updateAdapter;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public final void upsert(@NotNull SQLiteConnection connection, @Nullable T t11) {
        C35645f0.m144276p(connection, "connection");
        try {
            this.entityInsertAdapter.insert(connection, (SQLiteConnection) t11);
        } catch (SQLException e11) {
            checkUniquenessException(e11);
            this.updateAdapter.handle(connection, t11);
        }
    }

    @NotNull
    public final long[] upsertAndReturnIdsArray(@NotNull SQLiteConnection connection, @Nullable T[] tArr) {
        long jInsertAndReturnId;
        C35645f0.m144276p(connection, "connection");
        if (tArr == null) {
            return new long[0];
        }
        int length = tArr.length;
        long[] jArr = new long[length];
        for (int i11 = 0; i11 < length; i11++) {
            try {
                jInsertAndReturnId = this.entityInsertAdapter.insertAndReturnId(connection, tArr[i11]);
            } catch (SQLException e11) {
                checkUniquenessException(e11);
                this.updateAdapter.handle(connection, tArr[i11]);
                jInsertAndReturnId = -1;
            }
            jArr[i11] = jInsertAndReturnId;
        }
        return jArr;
    }

    @NotNull
    public final Long[] upsertAndReturnIdsArrayBox(@NotNull SQLiteConnection connection, @Nullable T[] tArr) {
        long jInsertAndReturnId;
        C35645f0.m144276p(connection, "connection");
        if (tArr == null) {
            return new Long[0];
        }
        int length = tArr.length;
        Long[] lArr = new Long[length];
        for (int i11 = 0; i11 < length; i11++) {
            try {
                jInsertAndReturnId = this.entityInsertAdapter.insertAndReturnId(connection, tArr[i11]);
            } catch (SQLException e11) {
                checkUniquenessException(e11);
                this.updateAdapter.handle(connection, tArr[i11]);
                jInsertAndReturnId = -1;
            }
            lArr[i11] = Long.valueOf(jInsertAndReturnId);
        }
        return lArr;
    }

    @NotNull
    public final List<Long> upsertAndReturnIdsList(@NotNull SQLiteConnection connection, @Nullable T[] tArr) {
        C35645f0.m144276p(connection, "connection");
        if (tArr == null) {
            return C35381h0.m142535J();
        }
        List listM142515j = C35378g0.m142515j();
        for (T t11 : tArr) {
            try {
                listM142515j.add(Long.valueOf(this.entityInsertAdapter.insertAndReturnId(connection, t11)));
            } catch (SQLException e11) {
                checkUniquenessException(e11);
                this.updateAdapter.handle(connection, t11);
                listM142515j.add(-1L);
            }
        }
        return C35378g0.m142507b(listM142515j);
    }

    public EntityUpsertAdapter(@NotNull EntityInsertAdapter<T> entityInsertAdapter, @NotNull EntityDeleteOrUpdateAdapter<T> updateAdapter) {
        C35645f0.m144276p(entityInsertAdapter, "entityInsertAdapter");
        C35645f0.m144276p(updateAdapter, "updateAdapter");
        this.entityInsertAdapter = entityInsertAdapter;
        this.updateAdapter = updateAdapter;
    }

    public final long upsertAndReturnId(@NotNull SQLiteConnection connection, @Nullable T t11) {
        C35645f0.m144276p(connection, "connection");
        try {
            return this.entityInsertAdapter.insertAndReturnId(connection, t11);
        } catch (SQLException e11) {
            checkUniquenessException(e11);
            this.updateAdapter.handle(connection, t11);
            return -1L;
        }
    }

    private final void checkUniquenessException(SQLException sQLException) {
        String message = sQLException.getMessage();
        if (message != null) {
            if (!C36680l0.m150197k3(message, ErrorMsg, true) && !C36680l0.m150209n3(message, SQLITE_CONSTRAINT_UNIQUE, false, 2, null) && !C36680l0.m150209n3(message, SQLITE_CONSTRAINT_PRIMARYKEY, false, 2, null)) {
                throw sQLException;
            }
            return;
        }
        throw sQLException;
    }

    public final void upsert(@NotNull SQLiteConnection connection, @Nullable T[] tArr) {
        C35645f0.m144276p(connection, "connection");
        if (tArr == null) {
            return;
        }
        for (T t11 : tArr) {
            try {
                this.entityInsertAdapter.insert(connection, (SQLiteConnection) t11);
            } catch (SQLException e11) {
                checkUniquenessException(e11);
                this.updateAdapter.handle(connection, t11);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final long[] upsertAndReturnIdsArray(@NotNull SQLiteConnection connection, @Nullable Collection<? extends T> collection) {
        long jInsertAndReturnId;
        C35645f0.m144276p(connection, "connection");
        if (collection == null) {
            return new long[0];
        }
        int size = collection.size();
        long[] jArr = new long[size];
        for (int i11 = 0; i11 < size; i11++) {
            try {
                jInsertAndReturnId = this.entityInsertAdapter.insertAndReturnId(connection, C35411r0.m143334k2(collection, i11));
            } catch (SQLException e11) {
                checkUniquenessException(e11);
                this.updateAdapter.handle(connection, C35411r0.m143334k2(collection, i11));
                jInsertAndReturnId = -1;
            }
            jArr[i11] = jInsertAndReturnId;
        }
        return jArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final Long[] upsertAndReturnIdsArrayBox(@NotNull SQLiteConnection connection, @Nullable Collection<? extends T> collection) {
        long jInsertAndReturnId;
        C35645f0.m144276p(connection, "connection");
        if (collection == null) {
            return new Long[0];
        }
        int size = collection.size();
        Long[] lArr = new Long[size];
        for (int i11 = 0; i11 < size; i11++) {
            try {
                jInsertAndReturnId = this.entityInsertAdapter.insertAndReturnId(connection, C35411r0.m143334k2(collection, i11));
            } catch (SQLException e11) {
                checkUniquenessException(e11);
                this.updateAdapter.handle(connection, C35411r0.m143334k2(collection, i11));
                jInsertAndReturnId = -1;
            }
            lArr[i11] = Long.valueOf(jInsertAndReturnId);
        }
        return lArr;
    }

    public final void upsert(@NotNull SQLiteConnection connection, @Nullable Iterable<? extends T> iterable) {
        C35645f0.m144276p(connection, "connection");
        if (iterable == null) {
            return;
        }
        for (T t11 : iterable) {
            try {
                this.entityInsertAdapter.insert(connection, (SQLiteConnection) t11);
            } catch (SQLException e11) {
                checkUniquenessException(e11);
                this.updateAdapter.handle(connection, t11);
            }
        }
    }

    @NotNull
    public final List<Long> upsertAndReturnIdsList(@NotNull SQLiteConnection connection, @Nullable Collection<? extends T> collection) {
        C35645f0.m144276p(connection, "connection");
        if (collection == null) {
            return C35381h0.m142535J();
        }
        List listM142515j = C35378g0.m142515j();
        for (T t11 : collection) {
            try {
                listM142515j.add(Long.valueOf(this.entityInsertAdapter.insertAndReturnId(connection, t11)));
            } catch (SQLException e11) {
                checkUniquenessException(e11);
                this.updateAdapter.handle(connection, t11);
                listM142515j.add(-1L);
            }
        }
        return C35378g0.m142507b(listM142515j);
    }
}
