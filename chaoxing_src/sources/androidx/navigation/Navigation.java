package androidx.navigation;

import android.app.Activity;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.IdRes;
import androidx.core.app.ActivityCompat;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.C35645f0;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.sequences.SequencesKt___SequencesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38926k;
import p50.InterfaceC38930o;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class Navigation {

    @NotNull
    public static final Navigation INSTANCE = new Navigation();

    @InterfaceC38926k
    @InterfaceC38930o
    @NotNull
    public static final View.OnClickListener createNavigateOnClickListener(@IdRes int i11) {
        return createNavigateOnClickListener$default(i11, null, 2, null);
    }

    @InterfaceC38930o
    @NotNull
    public static final NavController findNavController(@NotNull Activity activity, @IdRes int i11) {
        C35645f0.m144276p(activity, "activity");
        View viewRequireViewById = ActivityCompat.requireViewById(activity, i11);
        C35645f0.m144275o(viewRequireViewById, "requireViewById<View>(activity, viewId)");
        NavController navControllerFindViewNavController = INSTANCE.findViewNavController(viewRequireViewById);
        if (navControllerFindViewNavController != null) {
            return navControllerFindViewNavController;
        }
        throw new IllegalStateException("Activity " + activity + " does not have a NavController set on " + i11);
    }

    @InterfaceC38926k
    @InterfaceC38930o
    @NotNull
    public static final View.OnClickListener createNavigateOnClickListener(@IdRes final int i11, @Nullable final Bundle bundle) {
        return new View.OnClickListener() { // from class: androidx.navigation.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws Resources.NotFoundException {
                Navigation.createNavigateOnClickListener$lambda$0(i11, bundle, view);
            }
        };
    }

    public static /* synthetic */ View.OnClickListener createNavigateOnClickListener$default(int i11, Bundle bundle, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            bundle = null;
        }
        return createNavigateOnClickListener(i11, bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createNavigateOnClickListener$lambda$0(int i11, Bundle bundle, View view) throws Resources.NotFoundException {
        C35645f0.m144275o(view, "view");
        findNavController(view).navigate(i11, bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createNavigateOnClickListener$lambda$1(NavDirections directions, View view) throws Resources.NotFoundException {
        C35645f0.m144276p(directions, "$directions");
        C35645f0.m144275o(view, "view");
        findNavController(view).navigate(directions);
    }

    private final NavController findViewNavController(View view) {
        return (NavController) SequencesKt___SequencesKt.m149436i1(SequencesKt___SequencesKt.m149373S1(SequencesKt__SequencesKt.m149293t(view, new InterfaceC39210l<View, View>() { // from class: androidx.navigation.Navigation.findViewNavController.1
            @Override // q50.InterfaceC39210l
            @Nullable
            public final View invoke(@NotNull View it) {
                C35645f0.m144276p(it, "it");
                Object parent = it.getParent();
                if (parent instanceof View) {
                    return (View) parent;
                }
                return null;
            }
        }), new InterfaceC39210l<View, NavController>() { // from class: androidx.navigation.Navigation.findViewNavController.2
            @Override // q50.InterfaceC39210l
            @Nullable
            public final NavController invoke(@NotNull View it) {
                C35645f0.m144276p(it, "it");
                return Navigation.INSTANCE.getViewNavController(it);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final NavController getViewNavController(View view) {
        Object tag = view.getTag(C1815R.id.nav_controller_view_tag);
        if (tag instanceof WeakReference) {
            return (NavController) ((WeakReference) tag).get();
        }
        if (tag instanceof NavController) {
            return (NavController) tag;
        }
        return null;
    }

    @InterfaceC38930o
    public static final void setViewNavController(@NotNull View view, @Nullable NavController navController) {
        C35645f0.m144276p(view, "view");
        view.setTag(C1815R.id.nav_controller_view_tag, navController);
    }

    private Navigation() {
    }

    @InterfaceC38930o
    @NotNull
    public static final View.OnClickListener createNavigateOnClickListener(@NotNull final NavDirections directions) {
        C35645f0.m144276p(directions, "directions");
        return new View.OnClickListener() { // from class: androidx.navigation.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws Resources.NotFoundException {
                Navigation.createNavigateOnClickListener$lambda$1(directions, view);
            }
        };
    }

    @InterfaceC38930o
    @NotNull
    public static final NavController findNavController(@NotNull View view) {
        C35645f0.m144276p(view, "view");
        NavController navControllerFindViewNavController = INSTANCE.findViewNavController(view);
        if (navControllerFindViewNavController != null) {
            return navControllerFindViewNavController;
        }
        throw new IllegalStateException("View " + view + " does not have a NavController set");
    }
}
