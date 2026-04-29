package androidx.room;

import androidx.activity.C0264s;
import androidx.room.InvalidationTracker;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.C35421u1;
import kotlin.collections.C35424v1;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.text.C36670g0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nInvalidationTracker.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InvalidationTracker.android.kt\nandroidx/room/ObserverWrapper\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,592:1\n13497#2,3:593\n1755#3,3:596\n1863#3,2:599\n*S KotlinDebug\n*F\n+ 1 InvalidationTracker.android.kt\nandroidx/room/ObserverWrapper\n*L\n532#1:593,3\n550#1:596,3\n558#1:599,2\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class ObserverWrapper {

    @NotNull
    private final InvalidationTracker.Observer observer;

    @NotNull
    private final Set<String> singleTableSet;

    @NotNull
    private final int[] tableIds;

    @NotNull
    private final String[] tableNames;

    public ObserverWrapper(@NotNull InvalidationTracker.Observer observer, @NotNull int[] tableIds, @NotNull String[] tableNames) {
        C35645f0.m144276p(observer, "observer");
        C35645f0.m144276p(tableIds, "tableIds");
        C35645f0.m144276p(tableNames, "tableNames");
        this.observer = observer;
        this.tableIds = tableIds;
        this.tableNames = tableNames;
        if (tableIds.length != tableNames.length) {
            throw new IllegalStateException("Check failed.");
        }
        this.singleTableSet = !(tableNames.length == 0) ? C35421u1.m143431f(tableNames[0]) : C35424v1.m143436k();
    }

    @NotNull
    public final InvalidationTracker.Observer getObserver$room_runtime_release() {
        return this.observer;
    }

    @NotNull
    public final int[] getTableIds$room_runtime_release() {
        return this.tableIds;
    }

    public final void notifyByTableIds$room_runtime_release(@NotNull Set<Integer> invalidatedTablesIds) {
        Set<String> setM143436k;
        C35645f0.m144276p(invalidatedTablesIds, "invalidatedTablesIds");
        int[] iArr = this.tableIds;
        int length = iArr.length;
        if (length != 0) {
            int i11 = 0;
            if (length != 1) {
                Set setM143429d = C35421u1.m143429d();
                int[] iArr2 = this.tableIds;
                int length2 = iArr2.length;
                int i12 = 0;
                while (i11 < length2) {
                    int i13 = i12 + 1;
                    if (invalidatedTablesIds.contains(Integer.valueOf(iArr2[i11]))) {
                        setM143429d.add(this.tableNames[i12]);
                    }
                    i11++;
                    i12 = i13;
                }
                setM143436k = C35421u1.m143426a(setM143429d);
            } else {
                setM143436k = invalidatedTablesIds.contains(Integer.valueOf(iArr[0])) ? this.singleTableSet : C35424v1.m143436k();
            }
        } else {
            setM143436k = C35424v1.m143436k();
        }
        if (setM143436k.isEmpty()) {
            return;
        }
        this.observer.onInvalidated(setM143436k);
    }

    public final void notifyByTableNames$room_runtime_release(@NotNull Set<String> invalidatedTablesNames) {
        Set<String> setM143436k;
        C35645f0.m144276p(invalidatedTablesNames, "invalidatedTablesNames");
        int length = this.tableNames.length;
        if (length == 0) {
            setM143436k = C35424v1.m143436k();
        } else if (length != 1) {
            Set setM143429d = C35421u1.m143429d();
            for (String str : invalidatedTablesNames) {
                String[] strArr = this.tableNames;
                int length2 = strArr.length;
                int i11 = 0;
                while (true) {
                    if (i11 < length2) {
                        String str2 = strArr[i11];
                        if (C36670g0.m149920c2(str2, str, true)) {
                            setM143429d.add(str2);
                            break;
                        }
                        i11++;
                    }
                }
            }
            setM143436k = C35421u1.m143426a(setM143429d);
        } else if (C0264s.m968a(invalidatedTablesNames) && invalidatedTablesNames.isEmpty()) {
            setM143436k = C35424v1.m143436k();
        } else {
            Iterator<T> it = invalidatedTablesNames.iterator();
            while (it.hasNext()) {
                if (C36670g0.m149920c2((String) it.next(), this.tableNames[0], true)) {
                    setM143436k = this.singleTableSet;
                    break;
                }
            }
            setM143436k = C35424v1.m143436k();
        }
        if (setM143436k.isEmpty()) {
            return;
        }
        this.observer.onInvalidated(setM143436k);
    }
}
