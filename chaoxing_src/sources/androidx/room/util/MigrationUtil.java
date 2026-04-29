package androidx.room.util;

import androidx.annotation.RestrictTo;
import androidx.room.DatabaseConfiguration;
import androidx.room.RoomDatabase;
import androidx.room.migration.Migration;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.C35381h0;
import kotlin.collections.C35391k1;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38925j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC38925j(name = "MigrationUtil")
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class MigrationUtil {
    public static final boolean contains(@NotNull RoomDatabase.MigrationContainer migrationContainer, int i11, int i12) {
        C35645f0.m144276p(migrationContainer, "<this>");
        Map<Integer, Map<Integer, Migration>> migrations = migrationContainer.getMigrations();
        if (!migrations.containsKey(Integer.valueOf(i11))) {
            return false;
        }
        Map<Integer, Migration> mapM142667z = migrations.get(Integer.valueOf(i11));
        if (mapM142667z == null) {
            mapM142667z = C35391k1.m142667z();
        }
        return mapM142667z.containsKey(Integer.valueOf(i12));
    }

    @Nullable
    public static final List<Migration> findMigrationPath(@NotNull RoomDatabase.MigrationContainer migrationContainer, int i11, int i12) {
        C35645f0.m144276p(migrationContainer, "<this>");
        if (i11 == i12) {
            return C35381h0.m142535J();
        }
        return findUpMigrationPath(migrationContainer, new ArrayList(), i12 > i11, i11, i12);
    }

    private static final List<Migration> findUpMigrationPath(RoomDatabase.MigrationContainer migrationContainer, List<Migration> list, boolean z11, int i11, int i12) {
        int iIntValue;
        boolean z12;
        while (true) {
            if (z11) {
                if (i11 >= i12) {
                    return list;
                }
            } else if (i11 <= i12) {
                return list;
            }
            Pair<Map<Integer, Migration>, Iterable<Integer>> sortedDescendingNodes$room_runtime_release = z11 ? migrationContainer.getSortedDescendingNodes$room_runtime_release(i11) : migrationContainer.getSortedNodes$room_runtime_release(i11);
            if (sortedDescendingNodes$room_runtime_release == null) {
                return null;
            }
            Map<Integer, Migration> mapComponent1 = sortedDescendingNodes$room_runtime_release.component1();
            Iterator<Integer> it = sortedDescendingNodes$room_runtime_release.component2().iterator();
            while (it.hasNext()) {
                iIntValue = it.next().intValue();
                if (!z11) {
                    if (i12 <= iIntValue && iIntValue < i11) {
                        Migration migration = mapComponent1.get(Integer.valueOf(iIntValue));
                        C35645f0.m144273m(migration);
                        list.add(migration);
                        z12 = true;
                        break;
                    }
                } else if (i11 + 1 <= iIntValue && iIntValue <= i12) {
                    Migration migration2 = mapComponent1.get(Integer.valueOf(iIntValue));
                    C35645f0.m144273m(migration2);
                    list.add(migration2);
                    z12 = true;
                    break;
                }
            }
            iIntValue = i11;
            z12 = false;
            if (!z12) {
                return null;
            }
            i11 = iIntValue;
        }
    }

    public static final boolean isMigrationRequired(@NotNull DatabaseConfiguration databaseConfiguration, int i11, int i12) {
        C35645f0.m144276p(databaseConfiguration, "<this>");
        if (i11 > i12 && databaseConfiguration.allowDestructiveMigrationOnDowngrade) {
            return false;
        }
        Set<Integer> migrationNotRequiredFrom$room_runtime_release = databaseConfiguration.getMigrationNotRequiredFrom$room_runtime_release();
        return databaseConfiguration.requireMigration && (migrationNotRequiredFrom$room_runtime_release == null || !migrationNotRequiredFrom$room_runtime_release.contains(Integer.valueOf(i11)));
    }
}
