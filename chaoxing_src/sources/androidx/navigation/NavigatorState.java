package androidx.navigation;

import android.os.Bundle;
import androidx.annotation.CallSuper;
import androidx.annotation.RestrictTo;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.C35487h2;
import kotlin.collections.C35381h0;
import kotlin.collections.C35411r0;
import kotlin.collections.C35424v1;
import kotlin.collections.C35427w1;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlinx.coroutines.flow.C36953g;
import kotlinx.coroutines.flow.C36992v;
import kotlinx.coroutines.flow.InterfaceC36980j;
import kotlinx.coroutines.flow.InterfaceC36991u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nNavigatorState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavigatorState.kt\nandroidx/navigation/NavigatorState\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,228:1\n1747#2,3:229\n1747#2,3:232\n959#2,7:235\n1747#2,3:242\n2624#2,3:245\n533#2,6:248\n378#2,7:254\n451#2,6:261\n*S KotlinDebug\n*F\n+ 1 NavigatorState.kt\nandroidx/navigation/NavigatorState\n*L\n83#1:229,3\n84#1:232,3\n112#1:235,7\n134#1:242,3\n135#1:245,3\n140#1:248,6\n167#1:254,7\n192#1:261,6\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public abstract class NavigatorState {

    @NotNull
    private final InterfaceC36980j<List<NavBackStackEntry>> _backStack;

    @NotNull
    private final InterfaceC36980j<Set<NavBackStackEntry>> _transitionsInProgress;

    @NotNull
    private final InterfaceC36991u<List<NavBackStackEntry>> backStack;

    @NotNull
    private final ReentrantLock backStackLock = new ReentrantLock(true);
    private boolean isNavigating;

    @NotNull
    private final InterfaceC36991u<Set<NavBackStackEntry>> transitionsInProgress;

    @NotNull
    public abstract NavBackStackEntry createBackStackEntry(@NotNull NavDestination navDestination, @Nullable Bundle bundle);

    @NotNull
    public final InterfaceC36991u<List<NavBackStackEntry>> getBackStack() {
        return this.backStack;
    }

    @NotNull
    public final InterfaceC36991u<Set<NavBackStackEntry>> getTransitionsInProgress() {
        return this.transitionsInProgress;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public final boolean isNavigating() {
        return this.isNavigating;
    }

    public void markTransitionComplete(@NotNull NavBackStackEntry entry) {
        C35645f0.m144276p(entry, "entry");
        InterfaceC36980j<Set<NavBackStackEntry>> interfaceC36980j = this._transitionsInProgress;
        interfaceC36980j.setValue(C35427w1.m143457y(interfaceC36980j.getValue(), entry));
    }

    @CallSuper
    public void onLaunchSingleTop(@NotNull NavBackStackEntry backStackEntry) {
        int iNextIndex;
        C35645f0.m144276p(backStackEntry, "backStackEntry");
        ReentrantLock reentrantLock = this.backStackLock;
        reentrantLock.lock();
        try {
            List<NavBackStackEntry> listM143303d6 = C35411r0.m143303d6(this.backStack.getValue());
            ListIterator<NavBackStackEntry> listIterator = listM143303d6.listIterator(listM143303d6.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    iNextIndex = -1;
                    break;
                } else if (C35645f0.m144267g(listIterator.previous().getId(), backStackEntry.getId())) {
                    iNextIndex = listIterator.nextIndex();
                    break;
                }
            }
            listM143303d6.set(iNextIndex, backStackEntry);
            this._backStack.setValue(listM143303d6);
            C35487h2 c35487h2 = C35487h2.f133515a;
            reentrantLock.unlock();
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    @CallSuper
    public void onLaunchSingleTopWithTransition(@NotNull NavBackStackEntry backStackEntry) {
        C35645f0.m144276p(backStackEntry, "backStackEntry");
        List<NavBackStackEntry> value = this.backStack.getValue();
        ListIterator<NavBackStackEntry> listIterator = value.listIterator(value.size());
        while (listIterator.hasPrevious()) {
            NavBackStackEntry navBackStackEntryPrevious = listIterator.previous();
            if (C35645f0.m144267g(navBackStackEntryPrevious.getId(), backStackEntry.getId())) {
                InterfaceC36980j<Set<NavBackStackEntry>> interfaceC36980j = this._transitionsInProgress;
                interfaceC36980j.setValue(C35427w1.m143452D(C35427w1.m143452D(interfaceC36980j.getValue(), navBackStackEntryPrevious), backStackEntry));
                onLaunchSingleTop(backStackEntry);
                return;
            }
        }
        throw new NoSuchElementException("List contains no element matching the predicate.");
    }

    public void pop(@NotNull NavBackStackEntry popUpTo, boolean z11) {
        C35645f0.m144276p(popUpTo, "popUpTo");
        ReentrantLock reentrantLock = this.backStackLock;
        reentrantLock.lock();
        try {
            InterfaceC36980j<List<NavBackStackEntry>> interfaceC36980j = this._backStack;
            List<NavBackStackEntry> value = interfaceC36980j.getValue();
            ArrayList arrayList = new ArrayList();
            for (Object obj : value) {
                if (C35645f0.m144267g((NavBackStackEntry) obj, popUpTo)) {
                    break;
                } else {
                    arrayList.add(obj);
                }
            }
            interfaceC36980j.setValue(arrayList);
            C35487h2 c35487h2 = C35487h2.f133515a;
            reentrantLock.unlock();
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public void popWithTransition(@NotNull NavBackStackEntry popUpTo, boolean z11) {
        NavBackStackEntry navBackStackEntryPrevious;
        C35645f0.m144276p(popUpTo, "popUpTo");
        Set<NavBackStackEntry> value = this._transitionsInProgress.getValue();
        if (!(value instanceof Collection) || !value.isEmpty()) {
            Iterator<T> it = value.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (((NavBackStackEntry) it.next()) == popUpTo) {
                    List<NavBackStackEntry> value2 = this.backStack.getValue();
                    if ((value2 instanceof Collection) && value2.isEmpty()) {
                        return;
                    }
                    Iterator<T> it2 = value2.iterator();
                    while (it2.hasNext()) {
                        if (((NavBackStackEntry) it2.next()) == popUpTo) {
                        }
                    }
                    return;
                }
            }
        }
        InterfaceC36980j<Set<NavBackStackEntry>> interfaceC36980j = this._transitionsInProgress;
        interfaceC36980j.setValue(C35427w1.m143452D(interfaceC36980j.getValue(), popUpTo));
        List<NavBackStackEntry> value3 = this.backStack.getValue();
        ListIterator<NavBackStackEntry> listIterator = value3.listIterator(value3.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                navBackStackEntryPrevious = null;
                break;
            }
            navBackStackEntryPrevious = listIterator.previous();
            NavBackStackEntry navBackStackEntry = navBackStackEntryPrevious;
            if (!C35645f0.m144267g(navBackStackEntry, popUpTo) && this.backStack.getValue().lastIndexOf(navBackStackEntry) < this.backStack.getValue().lastIndexOf(popUpTo)) {
                break;
            }
        }
        NavBackStackEntry navBackStackEntry2 = navBackStackEntryPrevious;
        if (navBackStackEntry2 != null) {
            InterfaceC36980j<Set<NavBackStackEntry>> interfaceC36980j2 = this._transitionsInProgress;
            interfaceC36980j2.setValue(C35427w1.m143452D(interfaceC36980j2.getValue(), navBackStackEntry2));
        }
        pop(popUpTo, z11);
    }

    @CallSuper
    public void prepareForTransition(@NotNull NavBackStackEntry entry) {
        C35645f0.m144276p(entry, "entry");
        InterfaceC36980j<Set<NavBackStackEntry>> interfaceC36980j = this._transitionsInProgress;
        interfaceC36980j.setValue(C35427w1.m143452D(interfaceC36980j.getValue(), entry));
    }

    public void push(@NotNull NavBackStackEntry backStackEntry) {
        C35645f0.m144276p(backStackEntry, "backStackEntry");
        ReentrantLock reentrantLock = this.backStackLock;
        reentrantLock.lock();
        try {
            InterfaceC36980j<List<NavBackStackEntry>> interfaceC36980j = this._backStack;
            interfaceC36980j.setValue(C35411r0.m143202J4(interfaceC36980j.getValue(), backStackEntry));
            C35487h2 c35487h2 = C35487h2.f133515a;
        } finally {
            reentrantLock.unlock();
        }
    }

    public void pushWithTransition(@NotNull NavBackStackEntry backStackEntry) {
        C35645f0.m144276p(backStackEntry, "backStackEntry");
        Set<NavBackStackEntry> value = this._transitionsInProgress.getValue();
        if (!(value instanceof Collection) || !value.isEmpty()) {
            Iterator<T> it = value.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (((NavBackStackEntry) it.next()) == backStackEntry) {
                    List<NavBackStackEntry> value2 = this.backStack.getValue();
                    if (!(value2 instanceof Collection) || !value2.isEmpty()) {
                        Iterator<T> it2 = value2.iterator();
                        while (it2.hasNext()) {
                            if (((NavBackStackEntry) it2.next()) == backStackEntry) {
                                return;
                            }
                        }
                    }
                }
            }
        }
        NavBackStackEntry navBackStackEntry = (NavBackStackEntry) C35411r0.m143156A3(this.backStack.getValue());
        if (navBackStackEntry != null) {
            InterfaceC36980j<Set<NavBackStackEntry>> interfaceC36980j = this._transitionsInProgress;
            interfaceC36980j.setValue(C35427w1.m143452D(interfaceC36980j.getValue(), navBackStackEntry));
        }
        InterfaceC36980j<Set<NavBackStackEntry>> interfaceC36980j2 = this._transitionsInProgress;
        interfaceC36980j2.setValue(C35427w1.m143452D(interfaceC36980j2.getValue(), backStackEntry));
        push(backStackEntry);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public final void setNavigating(boolean z11) {
        this.isNavigating = z11;
    }

    public NavigatorState() {
        InterfaceC36980j<List<NavBackStackEntry>> interfaceC36980jM152299a = C36992v.m152299a(C35381h0.m142535J());
        this._backStack = interfaceC36980jM152299a;
        InterfaceC36980j<Set<NavBackStackEntry>> interfaceC36980jM152299a2 = C36992v.m152299a(C35424v1.m143436k());
        this._transitionsInProgress = interfaceC36980jM152299a2;
        this.backStack = C36953g.m152193m(interfaceC36980jM152299a);
        this.transitionsInProgress = C36953g.m152193m(interfaceC36980jM152299a2);
    }
}
