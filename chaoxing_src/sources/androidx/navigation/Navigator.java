package androidx.navigation;

import android.os.Bundle;
import androidx.activity.C0264s;
import androidx.annotation.CallSuper;
import androidx.navigation.NavDestination;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.C35487h2;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.AnnotationTarget;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.sequences.SequencesKt___SequencesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;
import z40.InterfaceC41872c;
import z40.InterfaceC41873d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nNavigator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Navigator.kt\nandroidx/navigation/Navigator\n+ 2 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,241:1\n1295#2,2:242\n*S KotlinDebug\n*F\n+ 1 Navigator.kt\nandroidx/navigation/Navigator\n*L\n131#1:242,2\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public abstract class Navigator<D extends NavDestination> {

    @Nullable
    private NavigatorState _state;
    private boolean isAttached;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface Extras {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @Target({ElementType.TYPE, ElementType.ANNOTATION_TYPE})
    @InterfaceC41873d(allowedTargets = {AnnotationTarget.ANNOTATION_CLASS, AnnotationTarget.CLASS})
    @InterfaceC41872c(AnnotationRetention.RUNTIME)
    @Retention(RetentionPolicy.RUNTIME)
    public @interface Name {
        String value();
    }

    @NotNull
    public abstract D createDestination();

    @Nullable
    public NavDestination navigate(@NotNull D destination, @Nullable Bundle bundle, @Nullable NavOptions navOptions, @Nullable Extras extras) {
        C35645f0.m144276p(destination, "destination");
        return destination;
    }

    @Nullable
    public Bundle onSaveState() {
        return null;
    }

    public boolean popBackStack() {
        return true;
    }

    @NotNull
    public final NavigatorState getState() {
        NavigatorState navigatorState = this._state;
        if (navigatorState != null) {
            return navigatorState;
        }
        throw new IllegalStateException("You cannot access the Navigator's state until the Navigator is attached");
    }

    public final boolean isAttached() {
        return this.isAttached;
    }

    public void navigate(@NotNull List<NavBackStackEntry> entries, @Nullable final NavOptions navOptions, @Nullable final Extras extras) {
        C35645f0.m144276p(entries, "entries");
        Iterator it = SequencesKt___SequencesKt.m149392X0(SequencesKt___SequencesKt.m149353N1(C35411r0.m143174E1(entries), new InterfaceC39210l<NavBackStackEntry, NavBackStackEntry>(this) { // from class: androidx.navigation.Navigator.navigate.1
            final /* synthetic */ Navigator<D> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
                this.this$0 = this;
            }

            @Override // q50.InterfaceC39210l
            @Nullable
            public final NavBackStackEntry invoke(@NotNull NavBackStackEntry backStackEntry) {
                NavDestination navDestinationNavigate;
                C35645f0.m144276p(backStackEntry, "backStackEntry");
                NavDestination destination = backStackEntry.getDestination();
                if (!C0264s.m968a(destination)) {
                    destination = null;
                }
                if (destination == null || (navDestinationNavigate = this.this$0.navigate(destination, backStackEntry.getArguments(), navOptions, extras)) == null) {
                    return null;
                }
                return C35645f0.m144267g(navDestinationNavigate, destination) ? backStackEntry : this.this$0.getState().createBackStackEntry(navDestinationNavigate, navDestinationNavigate.addInDefaultArgs(backStackEntry.getArguments()));
            }
        })).iterator();
        while (it.hasNext()) {
            getState().push((NavBackStackEntry) it.next());
        }
    }

    @CallSuper
    public void onAttach(@NotNull NavigatorState state) {
        C35645f0.m144276p(state, "state");
        this._state = state;
        this.isAttached = true;
    }

    public void onLaunchSingleTop(@NotNull NavBackStackEntry backStackEntry) {
        C35645f0.m144276p(backStackEntry, "backStackEntry");
        NavDestination destination = backStackEntry.getDestination();
        if (!C0264s.m968a(destination)) {
            destination = null;
        }
        if (destination == null) {
            return;
        }
        navigate(destination, null, NavOptionsBuilderKt.navOptions(new InterfaceC39210l<NavOptionsBuilder, C35487h2>() { // from class: androidx.navigation.Navigator.onLaunchSingleTop.1
            @Override // q50.InterfaceC39210l
            public /* bridge */ /* synthetic */ C35487h2 invoke(NavOptionsBuilder navOptionsBuilder) {
                invoke2(navOptionsBuilder);
                return C35487h2.f133515a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull NavOptionsBuilder navOptions) {
                C35645f0.m144276p(navOptions, "$this$navOptions");
                navOptions.setLaunchSingleTop(true);
            }
        }), null);
        getState().onLaunchSingleTop(backStackEntry);
    }

    public void onRestoreState(@NotNull Bundle savedState) {
        C35645f0.m144276p(savedState, "savedState");
    }

    public void popBackStack(@NotNull NavBackStackEntry popUpTo, boolean z11) {
        C35645f0.m144276p(popUpTo, "popUpTo");
        List<NavBackStackEntry> value = getState().getBackStack().getValue();
        if (!value.contains(popUpTo)) {
            throw new IllegalStateException(("popBackStack was called with " + popUpTo + " which does not exist in back stack " + value).toString());
        }
        ListIterator<NavBackStackEntry> listIterator = value.listIterator(value.size());
        NavBackStackEntry navBackStackEntryPrevious = null;
        while (popBackStack()) {
            navBackStackEntryPrevious = listIterator.previous();
            if (C35645f0.m144267g(navBackStackEntryPrevious, popUpTo)) {
                break;
            }
        }
        if (navBackStackEntryPrevious != null) {
            getState().pop(navBackStackEntryPrevious, z11);
        }
    }
}
