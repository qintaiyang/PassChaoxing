package androidx.navigation.p002ui;

import android.view.Menu;
import androidx.customview.widget.Openable;
import androidx.navigation.NavGraph;
import androidx.navigation.p002ui.AppBarConfiguration;
import java.util.Set;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.t0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class AppBarConfigurationKt {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @t0({"SMAP\nAppBarConfiguration.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppBarConfiguration.kt\nandroidx/navigation/ui/AppBarConfigurationKt$AppBarConfiguration$1\n*L\n1#1,307:1\n*E\n"})
    /* renamed from: androidx.navigation.ui.AppBarConfigurationKt$AppBarConfiguration$1 */
    public static final class C16361 extends Lambda implements a<Boolean> {
        public static final C16361 INSTANCE = new C16361();

        public C16361() {
            super(0);
        }

        @NotNull
        /* renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Boolean m26459invoke() {
            return Boolean.FALSE;
        }
    }

    @NotNull
    public static final AppBarConfiguration AppBarConfiguration(@NotNull NavGraph navGraph, @Nullable Openable openable, @NotNull a<Boolean> aVar) {
        f0.p(navGraph, "navGraph");
        f0.p(aVar, "fallbackOnNavigateUpListener");
        return new AppBarConfiguration.Builder(navGraph).setOpenableLayout(openable).setFallbackOnNavigateUpListener(new C1639x56421ee5(aVar)).build();
    }

    public static /* synthetic */ AppBarConfiguration AppBarConfiguration$default(NavGraph navGraph, Openable openable, a aVar, int i9, Object obj) {
        if ((i9 & 2) != 0) {
            openable = null;
        }
        if ((i9 & 4) != 0) {
            aVar = C16361.INSTANCE;
        }
        f0.p(navGraph, "navGraph");
        f0.p(aVar, "fallbackOnNavigateUpListener");
        return new AppBarConfiguration.Builder(navGraph).setOpenableLayout(openable).setFallbackOnNavigateUpListener(new C1639x56421ee5(aVar)).build();
    }

    @NotNull
    public static final AppBarConfiguration AppBarConfiguration(@NotNull Menu menu, @Nullable Openable openable, @NotNull a<Boolean> aVar) {
        f0.p(menu, "topLevelMenu");
        f0.p(aVar, "fallbackOnNavigateUpListener");
        return new AppBarConfiguration.Builder(menu).setOpenableLayout(openable).setFallbackOnNavigateUpListener(new C1639x56421ee5(aVar)).build();
    }

    public static /* synthetic */ AppBarConfiguration AppBarConfiguration$default(Menu menu, Openable openable, a aVar, int i9, Object obj) {
        if ((i9 & 2) != 0) {
            openable = null;
        }
        if ((i9 & 4) != 0) {
            aVar = new a<Boolean>() { // from class: androidx.navigation.ui.AppBarConfigurationKt.AppBarConfiguration.2
                @NotNull
                /* renamed from: invoke, reason: merged with bridge method [inline-methods] */
                public final Boolean m26460invoke() {
                    return Boolean.FALSE;
                }
            };
        }
        f0.p(menu, "topLevelMenu");
        f0.p(aVar, "fallbackOnNavigateUpListener");
        return new AppBarConfiguration.Builder(menu).setOpenableLayout(openable).setFallbackOnNavigateUpListener(new C1639x56421ee5(aVar)).build();
    }

    @NotNull
    public static final AppBarConfiguration AppBarConfiguration(@NotNull Set<Integer> set, @Nullable Openable openable, @NotNull a<Boolean> aVar) {
        f0.p(set, "topLevelDestinationIds");
        f0.p(aVar, "fallbackOnNavigateUpListener");
        return new AppBarConfiguration.Builder(set).setOpenableLayout(openable).setFallbackOnNavigateUpListener(new C1639x56421ee5(aVar)).build();
    }

    public static /* synthetic */ AppBarConfiguration AppBarConfiguration$default(Set set, Openable openable, a aVar, int i9, Object obj) {
        if ((i9 & 2) != 0) {
            openable = null;
        }
        if ((i9 & 4) != 0) {
            aVar = new a<Boolean>() { // from class: androidx.navigation.ui.AppBarConfigurationKt.AppBarConfiguration.3
                @NotNull
                /* renamed from: invoke, reason: merged with bridge method [inline-methods] */
                public final Boolean m26461invoke() {
                    return Boolean.FALSE;
                }
            };
        }
        f0.p(set, "topLevelDestinationIds");
        f0.p(aVar, "fallbackOnNavigateUpListener");
        return new AppBarConfiguration.Builder((Set<Integer>) set).setOpenableLayout(openable).setFallbackOnNavigateUpListener(new C1639x56421ee5(aVar)).build();
    }
}
