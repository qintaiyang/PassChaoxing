package androidx.navigation.p019ui;

import android.view.Menu;
import androidx.customview.widget.Openable;
import androidx.navigation.NavGraph;
import androidx.navigation.p019ui.AppBarConfiguration;
import java.util.Set;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class AppBarConfigurationKt {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nAppBarConfiguration.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppBarConfiguration.kt\nandroidx/navigation/ui/AppBarConfigurationKt$AppBarConfiguration$1\n*L\n1#1,307:1\n*E\n"})
    /* renamed from: androidx.navigation.ui.AppBarConfigurationKt$AppBarConfiguration$1 */
    public static final class C18311 extends Lambda implements InterfaceC39199a<Boolean> {
        public static final C18311 INSTANCE = new C18311();

        public C18311() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // q50.InterfaceC39199a
        @NotNull
        public final Boolean invoke() {
            return Boolean.FALSE;
        }
    }

    @NotNull
    public static final AppBarConfiguration AppBarConfiguration(@NotNull NavGraph navGraph, @Nullable Openable openable, @NotNull InterfaceC39199a<Boolean> fallbackOnNavigateUpListener) {
        C35645f0.m144276p(navGraph, "navGraph");
        C35645f0.m144276p(fallbackOnNavigateUpListener, "fallbackOnNavigateUpListener");
        return new AppBarConfiguration.Builder(navGraph).setOpenableLayout(openable).setFallbackOnNavigateUpListener(new C1834x56421ee5(fallbackOnNavigateUpListener)).build();
    }

    public static /* synthetic */ AppBarConfiguration AppBarConfiguration$default(NavGraph navGraph, Openable openable, InterfaceC39199a fallbackOnNavigateUpListener, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            openable = null;
        }
        if ((i11 & 4) != 0) {
            fallbackOnNavigateUpListener = C18311.INSTANCE;
        }
        C35645f0.m144276p(navGraph, "navGraph");
        C35645f0.m144276p(fallbackOnNavigateUpListener, "fallbackOnNavigateUpListener");
        return new AppBarConfiguration.Builder(navGraph).setOpenableLayout(openable).setFallbackOnNavigateUpListener(new C1834x56421ee5(fallbackOnNavigateUpListener)).build();
    }

    @NotNull
    public static final AppBarConfiguration AppBarConfiguration(@NotNull Menu topLevelMenu, @Nullable Openable openable, @NotNull InterfaceC39199a<Boolean> fallbackOnNavigateUpListener) {
        C35645f0.m144276p(topLevelMenu, "topLevelMenu");
        C35645f0.m144276p(fallbackOnNavigateUpListener, "fallbackOnNavigateUpListener");
        return new AppBarConfiguration.Builder(topLevelMenu).setOpenableLayout(openable).setFallbackOnNavigateUpListener(new C1834x56421ee5(fallbackOnNavigateUpListener)).build();
    }

    public static /* synthetic */ AppBarConfiguration AppBarConfiguration$default(Menu topLevelMenu, Openable openable, InterfaceC39199a fallbackOnNavigateUpListener, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            openable = null;
        }
        if ((i11 & 4) != 0) {
            fallbackOnNavigateUpListener = new InterfaceC39199a<Boolean>() { // from class: androidx.navigation.ui.AppBarConfigurationKt.AppBarConfiguration.2
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // q50.InterfaceC39199a
                @NotNull
                public final Boolean invoke() {
                    return Boolean.FALSE;
                }
            };
        }
        C35645f0.m144276p(topLevelMenu, "topLevelMenu");
        C35645f0.m144276p(fallbackOnNavigateUpListener, "fallbackOnNavigateUpListener");
        return new AppBarConfiguration.Builder(topLevelMenu).setOpenableLayout(openable).setFallbackOnNavigateUpListener(new C1834x56421ee5(fallbackOnNavigateUpListener)).build();
    }

    @NotNull
    public static final AppBarConfiguration AppBarConfiguration(@NotNull Set<Integer> topLevelDestinationIds, @Nullable Openable openable, @NotNull InterfaceC39199a<Boolean> fallbackOnNavigateUpListener) {
        C35645f0.m144276p(topLevelDestinationIds, "topLevelDestinationIds");
        C35645f0.m144276p(fallbackOnNavigateUpListener, "fallbackOnNavigateUpListener");
        return new AppBarConfiguration.Builder(topLevelDestinationIds).setOpenableLayout(openable).setFallbackOnNavigateUpListener(new C1834x56421ee5(fallbackOnNavigateUpListener)).build();
    }

    public static /* synthetic */ AppBarConfiguration AppBarConfiguration$default(Set topLevelDestinationIds, Openable openable, InterfaceC39199a fallbackOnNavigateUpListener, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            openable = null;
        }
        if ((i11 & 4) != 0) {
            fallbackOnNavigateUpListener = new InterfaceC39199a<Boolean>() { // from class: androidx.navigation.ui.AppBarConfigurationKt.AppBarConfiguration.3
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // q50.InterfaceC39199a
                @NotNull
                public final Boolean invoke() {
                    return Boolean.FALSE;
                }
            };
        }
        C35645f0.m144276p(topLevelDestinationIds, "topLevelDestinationIds");
        C35645f0.m144276p(fallbackOnNavigateUpListener, "fallbackOnNavigateUpListener");
        return new AppBarConfiguration.Builder((Set<Integer>) topLevelDestinationIds).setOpenableLayout(openable).setFallbackOnNavigateUpListener(new C1834x56421ee5(fallbackOnNavigateUpListener)).build();
    }
}
