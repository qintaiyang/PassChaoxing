package androidx.navigation;

import androidx.annotation.IdRes;
import androidx.navigation.NavOptions;
import kotlin.C35487h2;
import kotlin.InterfaceC35700o;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.text.C36680l0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nNavOptionsBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavOptionsBuilder.kt\nandroidx/navigation/NavOptionsBuilder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,211:1\n1#2:212\n*E\n"})
@NavOptionsDsl
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class NavOptionsBuilder {
    private boolean inclusive;
    private boolean launchSingleTop;

    @Nullable
    private String popUpToRoute;
    private boolean restoreState;
    private boolean saveState;

    @NotNull
    private final NavOptions.Builder builder = new NavOptions.Builder();

    @IdRes
    private int popUpToId = -1;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void popUpTo$default(NavOptionsBuilder navOptionsBuilder, int i11, InterfaceC39210l interfaceC39210l, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            interfaceC39210l = new InterfaceC39210l<PopUpToBuilder, C35487h2>() { // from class: androidx.navigation.NavOptionsBuilder.popUpTo.1
                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull PopUpToBuilder popUpToBuilder) {
                    C35645f0.m144276p(popUpToBuilder, "$this$null");
                }

                @Override // q50.InterfaceC39210l
                public /* bridge */ /* synthetic */ C35487h2 invoke(PopUpToBuilder popUpToBuilder) {
                    invoke2(popUpToBuilder);
                    return C35487h2.f133515a;
                }
            };
        }
        navOptionsBuilder.popUpTo(i11, (InterfaceC39210l<? super PopUpToBuilder, C35487h2>) interfaceC39210l);
    }

    public final void popUpTo(@IdRes int i11, @NotNull InterfaceC39210l<? super PopUpToBuilder, C35487h2> popUpToBuilder) {
        C35645f0.m144276p(popUpToBuilder, "popUpToBuilder");
        setPopUpToId$navigation_common_release(i11);
        setPopUpToRoute(null);
        PopUpToBuilder popUpToBuilder2 = new PopUpToBuilder();
        popUpToBuilder.invoke(popUpToBuilder2);
        this.inclusive = popUpToBuilder2.getInclusive();
        this.saveState = popUpToBuilder2.getSaveState();
    }

    @InterfaceC35700o(message = "Use the popUpTo function and passing in the id.")
    public final void setPopUpTo(int i11) {
        popUpTo$default(this, i11, (InterfaceC39210l) null, 2, (Object) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void popUpTo$default(NavOptionsBuilder navOptionsBuilder, String str, InterfaceC39210l interfaceC39210l, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            interfaceC39210l = new InterfaceC39210l<PopUpToBuilder, C35487h2>() { // from class: androidx.navigation.NavOptionsBuilder.popUpTo.2
                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull PopUpToBuilder popUpToBuilder) {
                    C35645f0.m144276p(popUpToBuilder, "$this$null");
                }

                @Override // q50.InterfaceC39210l
                public /* bridge */ /* synthetic */ C35487h2 invoke(PopUpToBuilder popUpToBuilder) {
                    invoke2(popUpToBuilder);
                    return C35487h2.f133515a;
                }
            };
        }
        navOptionsBuilder.popUpTo(str, (InterfaceC39210l<? super PopUpToBuilder, C35487h2>) interfaceC39210l);
    }

    private final void setPopUpToRoute(String str) {
        if (str != null) {
            if (C36680l0.m150122O3(str)) {
                throw new IllegalArgumentException("Cannot pop up to an empty route");
            }
            this.popUpToRoute = str;
            this.inclusive = false;
        }
    }

    public final void anim(@NotNull InterfaceC39210l<? super AnimBuilder, C35487h2> animBuilder) {
        C35645f0.m144276p(animBuilder, "animBuilder");
        AnimBuilder animBuilder2 = new AnimBuilder();
        animBuilder.invoke(animBuilder2);
        this.builder.setEnterAnim(animBuilder2.getEnter()).setExitAnim(animBuilder2.getExit()).setPopEnterAnim(animBuilder2.getPopEnter()).setPopExitAnim(animBuilder2.getPopExit());
    }

    @NotNull
    public final NavOptions build$navigation_common_release() {
        NavOptions.Builder builder = this.builder;
        builder.setLaunchSingleTop(this.launchSingleTop);
        builder.setRestoreState(this.restoreState);
        String str = this.popUpToRoute;
        if (str != null) {
            builder.setPopUpTo(str, this.inclusive, this.saveState);
        } else {
            builder.setPopUpTo(this.popUpToId, this.inclusive, this.saveState);
        }
        return builder.build();
    }

    public final boolean getLaunchSingleTop() {
        return this.launchSingleTop;
    }

    public final int getPopUpTo() {
        return this.popUpToId;
    }

    public final int getPopUpToId() {
        return this.popUpToId;
    }

    @Nullable
    public final String getPopUpToRoute() {
        return this.popUpToRoute;
    }

    public final boolean getRestoreState() {
        return this.restoreState;
    }

    public final void setLaunchSingleTop(boolean z11) {
        this.launchSingleTop = z11;
    }

    public final void setPopUpToId$navigation_common_release(int i11) {
        this.popUpToId = i11;
        this.inclusive = false;
    }

    public final void setRestoreState(boolean z11) {
        this.restoreState = z11;
    }

    public final void popUpTo(@NotNull String route, @NotNull InterfaceC39210l<? super PopUpToBuilder, C35487h2> popUpToBuilder) {
        C35645f0.m144276p(route, "route");
        C35645f0.m144276p(popUpToBuilder, "popUpToBuilder");
        setPopUpToRoute(route);
        setPopUpToId$navigation_common_release(-1);
        PopUpToBuilder popUpToBuilder2 = new PopUpToBuilder();
        popUpToBuilder.invoke(popUpToBuilder2);
        this.inclusive = popUpToBuilder2.getInclusive();
        this.saveState = popUpToBuilder2.getSaveState();
    }

    @InterfaceC35700o(message = "Use the popUpToId property.")
    public static /* synthetic */ void getPopUpTo$annotations() {
    }
}
