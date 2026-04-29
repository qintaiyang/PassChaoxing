package androidx.room;

import android.database.sqlite.SQLiteConstraintException;
import androidx.annotation.RestrictTo;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.InterfaceC35700o;
import kotlin.InterfaceC36765z0;
import kotlin.collections.C35378g0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.text.C36680l0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nEntityUpsertionAdapter.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EntityUpsertionAdapter.android.kt\nandroidx/room/EntityUpsertionAdapter\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,217:1\n13402#2,2:218\n13402#2,2:222\n1863#3,2:220\n1863#3,2:224\n*S KotlinDebug\n*F\n+ 1 EntityUpsertionAdapter.android.kt\nandroidx/room/EntityUpsertionAdapter\n*L\n73#1:218,2\n145#1:222,2\n84#1:220,2\n159#1:224,2\n*E\n"})
@InterfaceC35700o(message = "No longer used by generated code.", replaceWith = @InterfaceC36765z0(expression = "EntityUpsertAdapter", imports = {}))
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class EntityUpsertionAdapter<T> {

    @NotNull
    private final EntityInsertionAdapter<T> insertionAdapter;

    @NotNull
    private final EntityDeletionOrUpdateAdapter<T> updateAdapter;

    public final void upsert(T t11) {
        try {
            this.insertionAdapter.insert((EntityInsertionAdapter<T>) t11);
        } catch (SQLiteConstraintException e11) {
            checkUniquenessException(e11);
            this.updateAdapter.handle(t11);
        }
    }

    @NotNull
    public final long[] upsertAndReturnIdsArray(@NotNull T[] entities) {
        long jInsertAndReturnId;
        C35645f0.m144276p(entities, "entities");
        int length = entities.length;
        long[] jArr = new long[length];
        for (int i11 = 0; i11 < length; i11++) {
            try {
                jInsertAndReturnId = this.insertionAdapter.insertAndReturnId(entities[i11]);
            } catch (SQLiteConstraintException e11) {
                checkUniquenessException(e11);
                this.updateAdapter.handle(entities[i11]);
                jInsertAndReturnId = -1;
            }
            jArr[i11] = jInsertAndReturnId;
        }
        return jArr;
    }

    @NotNull
    public final Long[] upsertAndReturnIdsArrayBox(@NotNull T[] entities) {
        long jInsertAndReturnId;
        C35645f0.m144276p(entities, "entities");
        int length = entities.length;
        Long[] lArr = new Long[length];
        for (int i11 = 0; i11 < length; i11++) {
            try {
                jInsertAndReturnId = this.insertionAdapter.insertAndReturnId(entities[i11]);
            } catch (SQLiteConstraintException e11) {
                checkUniquenessException(e11);
                this.updateAdapter.handle(entities[i11]);
                jInsertAndReturnId = -1;
            }
            lArr[i11] = Long.valueOf(jInsertAndReturnId);
        }
        return lArr;
    }

    @NotNull
    public final List<Long> upsertAndReturnIdsList(@NotNull T[] entities) {
        C35645f0.m144276p(entities, "entities");
        List listM142515j = C35378g0.m142515j();
        for (T t11 : entities) {
            try {
                listM142515j.add(Long.valueOf(this.insertionAdapter.insertAndReturnId(t11)));
            } catch (SQLiteConstraintException e11) {
                checkUniquenessException(e11);
                this.updateAdapter.handle(t11);
                listM142515j.add(-1L);
            }
        }
        return C35378g0.m142507b(listM142515j);
    }

    public EntityUpsertionAdapter(@NotNull EntityInsertionAdapter<T> insertionAdapter, @NotNull EntityDeletionOrUpdateAdapter<T> updateAdapter) {
        C35645f0.m144276p(insertionAdapter, "insertionAdapter");
        C35645f0.m144276p(updateAdapter, "updateAdapter");
        this.insertionAdapter = insertionAdapter;
        this.updateAdapter = updateAdapter;
    }

    public final long upsertAndReturnId(T t11) {
        try {
            return this.insertionAdapter.insertAndReturnId(t11);
        } catch (SQLiteConstraintException e11) {
            checkUniquenessException(e11);
            this.updateAdapter.handle(t11);
            return -1L;
        }
    }

    private final void checkUniquenessException(SQLiteConstraintException sQLiteConstraintException) {
        String message = sQLiteConstraintException.getMessage();
        if (message != null) {
            if (!C36680l0.m150197k3(message, "unique", true) && !C36680l0.m150209n3(message, "2067", false, 2, null) && !C36680l0.m150209n3(message, "1555", false, 2, null)) {
                throw sQLiteConstraintException;
            }
            return;
        }
        throw sQLiteConstraintException;
    }

    public final void upsert(@NotNull T[] entities) {
        C35645f0.m144276p(entities, "entities");
        for (T t11 : entities) {
            try {
                this.insertionAdapter.insert((EntityInsertionAdapter<T>) t11);
            } catch (SQLiteConstraintException e11) {
                checkUniquenessException(e11);
                this.updateAdapter.handle(t11);
            }
        }
    }

    @NotNull
    public final long[] upsertAndReturnIdsArray(@NotNull Collection<? extends T> entities) {
        long jInsertAndReturnId;
        C35645f0.m144276p(entities, "entities");
        Iterator<? extends T> it = entities.iterator();
        int size = entities.size();
        long[] jArr = new long[size];
        for (int i11 = 0; i11 < size; i11++) {
            T next = it.next();
            try {
                jInsertAndReturnId = this.insertionAdapter.insertAndReturnId(next);
            } catch (SQLiteConstraintException e11) {
                checkUniquenessException(e11);
                this.updateAdapter.handle(next);
                jInsertAndReturnId = -1;
            }
            jArr[i11] = jInsertAndReturnId;
        }
        return jArr;
    }

    @NotNull
    public final Long[] upsertAndReturnIdsArrayBox(@NotNull Collection<? extends T> entities) {
        long jInsertAndReturnId;
        C35645f0.m144276p(entities, "entities");
        Iterator<? extends T> it = entities.iterator();
        int size = entities.size();
        Long[] lArr = new Long[size];
        for (int i11 = 0; i11 < size; i11++) {
            T next = it.next();
            try {
                jInsertAndReturnId = this.insertionAdapter.insertAndReturnId(next);
            } catch (SQLiteConstraintException e11) {
                checkUniquenessException(e11);
                this.updateAdapter.handle(next);
                jInsertAndReturnId = -1;
            }
            lArr[i11] = Long.valueOf(jInsertAndReturnId);
        }
        return lArr;
    }

    public final void upsert(@NotNull Iterable<? extends T> entities) {
        C35645f0.m144276p(entities, "entities");
        for (T t11 : entities) {
            try {
                this.insertionAdapter.insert((EntityInsertionAdapter<T>) t11);
            } catch (SQLiteConstraintException e11) {
                checkUniquenessException(e11);
                this.updateAdapter.handle(t11);
            }
        }
    }

    @NotNull
    public final List<Long> upsertAndReturnIdsList(@NotNull Collection<? extends T> entities) {
        C35645f0.m144276p(entities, "entities");
        List listM142515j = C35378g0.m142515j();
        for (T t11 : entities) {
            try {
                listM142515j.add(Long.valueOf(this.insertionAdapter.insertAndReturnId(t11)));
            } catch (SQLiteConstraintException e11) {
                checkUniquenessException(e11);
                this.updateAdapter.handle(t11);
                listM142515j.add(-1L);
            }
        }
        return C35378g0.m142507b(listM142515j);
    }
}
