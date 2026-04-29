package androidx.navigation.p002ui;

import android.content.res.Resources;
import android.os.Bundle;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.IdRes;
import androidx.annotation.RestrictTo;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.customview.widget.Openable;
import androidx.navigation.ActivityNavigator;
import androidx.navigation.FloatingWindow;
import androidx.navigation.NavController;
import androidx.navigation.NavDestination;
import androidx.navigation.NavGraph;
import androidx.navigation.NavOptions;
import androidx.navigation.p002ui.AppBarConfiguration;
import androidx.profileinstaller.ProfileVerifier;
import com.baidu.platform.comapi.map.MapController;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.navigation.NavigationBarView;
import com.google.android.material.navigation.NavigationView;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.t0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.k;
import p50.o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@t0({"SMAP\nNavigationUI.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavigationUI.kt\nandroidx/navigation/ui/NavigationUI\n+ 2 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,728:1\n1229#2,2:729\n*S KotlinDebug\n*F\n+ 1 NavigationUI.kt\nandroidx/navigation/ui/NavigationUI\n*L\n726#1:729,2\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class NavigationUI {

    @NotNull
    public static final NavigationUI INSTANCE = new NavigationUI();

    @NotNull
    private static final String TAG = "NavigationUI";

    @o
    public static final boolean navigateUp(@NotNull NavController navController, @Nullable Openable openable) {
        f0.p(navController, "navController");
        return navigateUp(navController, new AppBarConfiguration.Builder(navController.getGraph()).setOpenableLayout(openable).build());
    }

    @o
    public static final boolean onNavDestinationSelected(@NotNull MenuItem menuItem, @NotNull NavController navController) throws Resources.NotFoundException {
        f0.p(menuItem, MapController.ITEM_LAYER_TAG);
        f0.p(navController, "navController");
        NavOptions.Builder restoreState = new NavOptions.Builder().setLaunchSingleTop(true).setRestoreState(true);
        NavDestination currentDestination = navController.getCurrentDestination();
        f0.m(currentDestination);
        NavGraph parent = currentDestination.getParent();
        f0.m(parent);
        if (parent.findNode(menuItem.getItemId()) instanceof ActivityNavigator.Destination) {
            restoreState.setEnterAnim(C1644R.anim.nav_default_enter_anim).setExitAnim(C1644R.anim.nav_default_exit_anim).setPopEnterAnim(C1644R.anim.nav_default_pop_enter_anim).setPopExitAnim(C1644R.anim.nav_default_pop_exit_anim);
        } else {
            restoreState.setEnterAnim(C1644R.animator.nav_default_enter_anim).setExitAnim(C1644R.animator.nav_default_exit_anim).setPopEnterAnim(C1644R.animator.nav_default_pop_enter_anim).setPopExitAnim(C1644R.animator.nav_default_pop_exit_anim);
        }
        if ((menuItem.getOrder() & ProfileVerifier.CompilationStatus.f985xf2722a21) == 0) {
            restoreState.setPopUpTo(NavGraph.Companion.findStartDestination(navController.getGraph()).getId(), false, true);
        }
        try {
            navController.navigate(menuItem.getItemId(), (Bundle) null, restoreState.build());
            NavDestination currentDestination2 = navController.getCurrentDestination();
            if (currentDestination2 != null) {
                return matchDestination$navigation_ui_release(currentDestination2, menuItem.getItemId());
            }
            return false;
        } catch (IllegalArgumentException e10) {
            Log.i(TAG, "Ignoring onNavDestinationSelected for MenuItem " + NavDestination.Companion.getDisplayName(navController.getContext(), menuItem.getItemId()) + " as it cannot be found from the current destination " + navController.getCurrentDestination(), e10);
            return false;
        }
    }

    @k
    @o
    public static final void setupActionBarWithNavController(@NotNull AppCompatActivity appCompatActivity, @NotNull NavController navController) {
        f0.p(appCompatActivity, "activity");
        f0.p(navController, "navController");
        setupActionBarWithNavController$default(appCompatActivity, navController, null, 4, null);
    }

    @k
    @o
    public static final void setupWithNavController(@NotNull Toolbar toolbar, @NotNull NavController navController) {
        f0.p(toolbar, "toolbar");
        f0.p(navController, "navController");
        setupWithNavController$default(toolbar, navController, null, 4, null);
    }

    public static /* synthetic */ void setupWithNavController$default(Toolbar toolbar, NavController navController, AppBarConfiguration appBarConfiguration, int i9, Object obj) {
        if ((i9 & 4) != 0) {
            appBarConfiguration = new AppBarConfiguration.Builder(navController.getGraph()).build();
        }
        setupWithNavController(toolbar, navController, appBarConfiguration);
    }

    @o
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @Nullable
    public static final BottomSheetBehavior<?> findBottomSheetBehavior(@NotNull View view) {
        f0.p(view, "view");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof CoordinatorLayout.LayoutParams) {
            BottomSheetBehavior<?> behavior = ((CoordinatorLayout.LayoutParams) layoutParams).getBehavior();
            if (behavior instanceof BottomSheetBehavior) {
                return behavior;
            }
            return null;
        }
        Object parent = view.getParent();
        if (parent instanceof View) {
            return findBottomSheetBehavior((View) parent);
        }
        return null;
    }

    @o
    public static final boolean matchDestination$navigation_ui_release(@NotNull NavDestination navDestination, @IdRes int i9) {
        f0.p(navDestination, "<this>");
        Iterator it = NavDestination.Companion.getHierarchy(navDestination).iterator();
        while (it.hasNext()) {
            if (((NavDestination) it.next()).getId() == i9) {
                return true;
            }
        }
        return false;
    }

    @o
    public static final void setupActionBarWithNavController(@NotNull AppCompatActivity appCompatActivity, @NotNull NavController navController, @Nullable Openable openable) {
        f0.p(appCompatActivity, "activity");
        f0.p(navController, "navController");
        setupActionBarWithNavController(appCompatActivity, navController, new AppBarConfiguration.Builder(navController.getGraph()).setOpenableLayout(openable).build());
    }

    public static /* synthetic */ void setupActionBarWithNavController$default(AppCompatActivity appCompatActivity, NavController navController, AppBarConfiguration appBarConfiguration, int i9, Object obj) {
        if ((i9 & 4) != 0) {
            appBarConfiguration = new AppBarConfiguration.Builder(navController.getGraph()).build();
        }
        setupActionBarWithNavController(appCompatActivity, navController, appBarConfiguration);
    }

    @k
    @o
    public static final void setupWithNavController(@NotNull CollapsingToolbarLayout collapsingToolbarLayout, @NotNull Toolbar toolbar, @NotNull NavController navController) {
        f0.p(collapsingToolbarLayout, "collapsingToolbarLayout");
        f0.p(toolbar, "toolbar");
        f0.p(navController, "navController");
        setupWithNavController$default(collapsingToolbarLayout, toolbar, navController, null, 8, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupWithNavController$lambda$1(NavController navController, AppBarConfiguration appBarConfiguration, View view) {
        f0.p(navController, "$navController");
        f0.p(appBarConfiguration, "$configuration");
        navigateUp(navController, appBarConfiguration);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupWithNavController$lambda$2(NavController navController, AppBarConfiguration appBarConfiguration, View view) {
        f0.p(navController, "$navController");
        f0.p(appBarConfiguration, "$configuration");
        navigateUp(navController, appBarConfiguration);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean setupWithNavController$lambda$3(NavController navController, NavigationView navigationView, MenuItem menuItem) throws Resources.NotFoundException {
        f0.p(navController, "$navController");
        f0.p(navigationView, "$navigationView");
        f0.p(menuItem, MapController.ITEM_LAYER_TAG);
        boolean zOnNavDestinationSelected = onNavDestinationSelected(menuItem, navController);
        if (zOnNavDestinationSelected) {
            ViewParent parent = navigationView.getParent();
            if (parent instanceof Openable) {
                ((Openable) parent).close();
                return zOnNavDestinationSelected;
            }
            BottomSheetBehavior<?> bottomSheetBehaviorFindBottomSheetBehavior = findBottomSheetBehavior(navigationView);
            if (bottomSheetBehaviorFindBottomSheetBehavior != null) {
                bottomSheetBehaviorFindBottomSheetBehavior.setState(5);
            }
        }
        return zOnNavDestinationSelected;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean setupWithNavController$lambda$5(NavController navController, boolean z9, NavigationView navigationView, MenuItem menuItem) throws Resources.NotFoundException {
        f0.p(navController, "$navController");
        f0.p(navigationView, "$navigationView");
        f0.p(menuItem, MapController.ITEM_LAYER_TAG);
        boolean zOnNavDestinationSelected = onNavDestinationSelected(menuItem, navController, z9);
        if (zOnNavDestinationSelected) {
            ViewParent parent = navigationView.getParent();
            if (parent instanceof Openable) {
                ((Openable) parent).close();
                return zOnNavDestinationSelected;
            }
            BottomSheetBehavior<?> bottomSheetBehaviorFindBottomSheetBehavior = findBottomSheetBehavior(navigationView);
            if (bottomSheetBehaviorFindBottomSheetBehavior != null) {
                bottomSheetBehaviorFindBottomSheetBehavior.setState(5);
            }
        }
        return zOnNavDestinationSelected;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean setupWithNavController$lambda$6(NavController navController, MenuItem menuItem) {
        f0.p(navController, "$navController");
        f0.p(menuItem, MapController.ITEM_LAYER_TAG);
        return onNavDestinationSelected(menuItem, navController);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean setupWithNavController$lambda$8(NavController navController, boolean z9, MenuItem menuItem) {
        f0.p(navController, "$navController");
        f0.p(menuItem, MapController.ITEM_LAYER_TAG);
        return onNavDestinationSelected(menuItem, navController, z9);
    }

    private NavigationUI() {
    }

    @o
    public static final void setupWithNavController(@NotNull Toolbar toolbar, @NotNull NavController navController, @Nullable Openable openable) {
        f0.p(toolbar, "toolbar");
        f0.p(navController, "navController");
        setupWithNavController(toolbar, navController, new AppBarConfiguration.Builder(navController.getGraph()).setOpenableLayout(openable).build());
    }

    public static /* synthetic */ void setupWithNavController$default(CollapsingToolbarLayout collapsingToolbarLayout, Toolbar toolbar, NavController navController, AppBarConfiguration appBarConfiguration, int i9, Object obj) {
        if ((i9 & 8) != 0) {
            appBarConfiguration = new AppBarConfiguration.Builder(navController.getGraph()).build();
        }
        setupWithNavController(collapsingToolbarLayout, toolbar, navController, appBarConfiguration);
    }

    @o
    public static final boolean navigateUp(@NotNull NavController navController, @NotNull AppBarConfiguration appBarConfiguration) {
        f0.p(navController, "navController");
        f0.p(appBarConfiguration, "configuration");
        Openable openableLayout = appBarConfiguration.getOpenableLayout();
        NavDestination currentDestination = navController.getCurrentDestination();
        if (openableLayout != null && currentDestination != null && appBarConfiguration.isTopLevelDestination(currentDestination)) {
            openableLayout.open();
            return true;
        }
        if (navController.navigateUp()) {
            return true;
        }
        AppBarConfiguration.OnNavigateUpListener fallbackOnNavigateUpListener = appBarConfiguration.getFallbackOnNavigateUpListener();
        if (fallbackOnNavigateUpListener != null) {
            return fallbackOnNavigateUpListener.onNavigateUp();
        }
        return false;
    }

    @k
    @o
    public static final void setupActionBarWithNavController(@NotNull AppCompatActivity appCompatActivity, @NotNull NavController navController, @NotNull AppBarConfiguration appBarConfiguration) {
        f0.p(appCompatActivity, "activity");
        f0.p(navController, "navController");
        f0.p(appBarConfiguration, "configuration");
        navController.addOnDestinationChangedListener(new ActionBarOnDestinationChangedListener(appCompatActivity, appBarConfiguration));
    }

    @k
    @o
    public static final void setupWithNavController(@NotNull Toolbar toolbar, @NotNull final NavController navController, @NotNull final AppBarConfiguration appBarConfiguration) {
        f0.p(toolbar, "toolbar");
        f0.p(navController, "navController");
        f0.p(appBarConfiguration, "configuration");
        navController.addOnDestinationChangedListener(new ToolbarOnDestinationChangedListener(toolbar, appBarConfiguration));
        toolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: androidx.navigation.ui.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NavigationUI.setupWithNavController$lambda$1(navController, appBarConfiguration, view);
            }
        });
    }

    @o
    public static final void setupWithNavController(@NotNull CollapsingToolbarLayout collapsingToolbarLayout, @NotNull Toolbar toolbar, @NotNull NavController navController, @Nullable Openable openable) {
        f0.p(collapsingToolbarLayout, "collapsingToolbarLayout");
        f0.p(toolbar, "toolbar");
        f0.p(navController, "navController");
        setupWithNavController(collapsingToolbarLayout, toolbar, navController, new AppBarConfiguration.Builder(navController.getGraph()).setOpenableLayout(openable).build());
    }

    @k
    @o
    public static final void setupWithNavController(@NotNull CollapsingToolbarLayout collapsingToolbarLayout, @NotNull Toolbar toolbar, @NotNull final NavController navController, @NotNull final AppBarConfiguration appBarConfiguration) {
        f0.p(collapsingToolbarLayout, "collapsingToolbarLayout");
        f0.p(toolbar, "toolbar");
        f0.p(navController, "navController");
        f0.p(appBarConfiguration, "configuration");
        navController.addOnDestinationChangedListener(new CollapsingToolbarOnDestinationChangedListener(collapsingToolbarLayout, toolbar, appBarConfiguration));
        toolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: androidx.navigation.ui.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NavigationUI.setupWithNavController$lambda$2(navController, appBarConfiguration, view);
            }
        });
    }

    @o
    public static final void setupWithNavController(@NotNull final NavigationView navigationView, @NotNull final NavController navController) {
        f0.p(navigationView, "navigationView");
        f0.p(navController, "navController");
        navigationView.setNavigationItemSelectedListener(new NavigationView.OnNavigationItemSelectedListener() { // from class: androidx.navigation.ui.f
            public final boolean onNavigationItemSelected(MenuItem menuItem) {
                return NavigationUI.setupWithNavController$lambda$3(navController, navigationView, menuItem);
            }
        });
        final WeakReference weakReference = new WeakReference(navigationView);
        navController.addOnDestinationChangedListener(new NavController.OnDestinationChangedListener() { // from class: androidx.navigation.ui.NavigationUI.setupWithNavController.4
            @Override // androidx.navigation.NavController.OnDestinationChangedListener
            public void onDestinationChanged(@NotNull NavController navController2, @NotNull NavDestination navDestination, @Nullable Bundle bundle) {
                f0.p(navController2, "controller");
                f0.p(navDestination, "destination");
                NavigationView navigationView2 = weakReference.get();
                if (navigationView2 == null) {
                    navController.removeOnDestinationChangedListener(this);
                    return;
                }
                if (navDestination instanceof FloatingWindow) {
                    return;
                }
                Menu menu = navigationView2.getMenu();
                f0.o(menu, "view.menu");
                int size = menu.size();
                for (int i9 = 0; i9 < size; i9++) {
                    MenuItem item = menu.getItem(i9);
                    f0.h(item, "getItem(index)");
                    item.setChecked(NavigationUI.matchDestination$navigation_ui_release(navDestination, item.getItemId()));
                }
            }
        });
    }

    @NavigationUiSaveStateControl
    @o
    public static final void setupWithNavController(@NotNull final NavigationView navigationView, @NotNull final NavController navController, final boolean z9) {
        f0.p(navigationView, "navigationView");
        f0.p(navController, "navController");
        if (!z9) {
            navigationView.setNavigationItemSelectedListener(new NavigationView.OnNavigationItemSelectedListener() { // from class: androidx.navigation.ui.c
                public final boolean onNavigationItemSelected(MenuItem menuItem) {
                    return NavigationUI.setupWithNavController$lambda$5(navController, z9, navigationView, menuItem);
                }
            });
            final WeakReference weakReference = new WeakReference(navigationView);
            navController.addOnDestinationChangedListener(new NavController.OnDestinationChangedListener() { // from class: androidx.navigation.ui.NavigationUI.setupWithNavController.7
                @Override // androidx.navigation.NavController.OnDestinationChangedListener
                public void onDestinationChanged(@NotNull NavController navController2, @NotNull NavDestination navDestination, @Nullable Bundle bundle) {
                    f0.p(navController2, "controller");
                    f0.p(navDestination, "destination");
                    NavigationView navigationView2 = weakReference.get();
                    if (navigationView2 == null) {
                        navController.removeOnDestinationChangedListener(this);
                        return;
                    }
                    if (navDestination instanceof FloatingWindow) {
                        return;
                    }
                    Menu menu = navigationView2.getMenu();
                    f0.o(menu, "view.menu");
                    int size = menu.size();
                    for (int i9 = 0; i9 < size; i9++) {
                        MenuItem item = menu.getItem(i9);
                        f0.h(item, "getItem(index)");
                        item.setChecked(NavigationUI.matchDestination$navigation_ui_release(navDestination, item.getItemId()));
                    }
                }
            });
            return;
        }
        throw new IllegalStateException("Leave the saveState parameter out entirely to use the non-experimental version of this API, which saves the state by default");
    }

    @NavigationUiSaveStateControl
    @o
    public static final boolean onNavDestinationSelected(@NotNull MenuItem menuItem, @NotNull NavController navController, boolean z9) throws Resources.NotFoundException {
        f0.p(menuItem, MapController.ITEM_LAYER_TAG);
        f0.p(navController, "navController");
        if (!z9) {
            NavOptions.Builder launchSingleTop = new NavOptions.Builder().setLaunchSingleTop(true);
            NavDestination currentDestination = navController.getCurrentDestination();
            f0.m(currentDestination);
            NavGraph parent = currentDestination.getParent();
            f0.m(parent);
            if (parent.findNode(menuItem.getItemId()) instanceof ActivityNavigator.Destination) {
                launchSingleTop.setEnterAnim(C1644R.anim.nav_default_enter_anim).setExitAnim(C1644R.anim.nav_default_exit_anim).setPopEnterAnim(C1644R.anim.nav_default_pop_enter_anim).setPopExitAnim(C1644R.anim.nav_default_pop_exit_anim);
            } else {
                launchSingleTop.setEnterAnim(C1644R.animator.nav_default_enter_anim).setExitAnim(C1644R.animator.nav_default_exit_anim).setPopEnterAnim(C1644R.animator.nav_default_pop_enter_anim).setPopExitAnim(C1644R.animator.nav_default_pop_exit_anim);
            }
            if ((menuItem.getOrder() & ProfileVerifier.CompilationStatus.f985xf2722a21) == 0) {
                NavOptions.Builder.setPopUpTo$default(launchSingleTop, NavGraph.Companion.findStartDestination(navController.getGraph()).getId(), false, false, 4, (Object) null);
            }
            try {
                navController.navigate(menuItem.getItemId(), (Bundle) null, launchSingleTop.build());
                NavDestination currentDestination2 = navController.getCurrentDestination();
                if (currentDestination2 != null) {
                    return matchDestination$navigation_ui_release(currentDestination2, menuItem.getItemId());
                }
                return false;
            } catch (IllegalArgumentException e10) {
                Log.i(TAG, "Ignoring onNavDestinationSelected for MenuItem " + NavDestination.Companion.getDisplayName(navController.getContext(), menuItem.getItemId()) + " as it cannot be found from the current destination " + navController.getCurrentDestination(), e10);
                return false;
            }
        }
        throw new IllegalStateException("Leave the saveState parameter out entirely to use the non-experimental version of this API, which saves the state by default");
    }

    @o
    public static final void setupWithNavController(@NotNull NavigationBarView navigationBarView, @NotNull final NavController navController) {
        f0.p(navigationBarView, "navigationBarView");
        f0.p(navController, "navController");
        navigationBarView.setOnItemSelectedListener(new NavigationBarView.OnItemSelectedListener() { // from class: androidx.navigation.ui.e
            public final boolean onNavigationItemSelected(MenuItem menuItem) {
                return NavigationUI.setupWithNavController$lambda$6(navController, menuItem);
            }
        });
        final WeakReference weakReference = new WeakReference(navigationBarView);
        navController.addOnDestinationChangedListener(new NavController.OnDestinationChangedListener() { // from class: androidx.navigation.ui.NavigationUI.setupWithNavController.9
            @Override // androidx.navigation.NavController.OnDestinationChangedListener
            public void onDestinationChanged(@NotNull NavController navController2, @NotNull NavDestination navDestination, @Nullable Bundle bundle) {
                f0.p(navController2, "controller");
                f0.p(navDestination, "destination");
                NavigationBarView navigationBarView2 = weakReference.get();
                if (navigationBarView2 == null) {
                    navController.removeOnDestinationChangedListener(this);
                    return;
                }
                if (navDestination instanceof FloatingWindow) {
                    return;
                }
                Menu menu = navigationBarView2.getMenu();
                f0.o(menu, "view.menu");
                int size = menu.size();
                for (int i9 = 0; i9 < size; i9++) {
                    MenuItem item = menu.getItem(i9);
                    f0.h(item, "getItem(index)");
                    if (NavigationUI.matchDestination$navigation_ui_release(navDestination, item.getItemId())) {
                        item.setChecked(true);
                    }
                }
            }
        });
    }

    @NavigationUiSaveStateControl
    @o
    public static final void setupWithNavController(@NotNull NavigationBarView navigationBarView, @NotNull final NavController navController, final boolean z9) {
        f0.p(navigationBarView, "navigationBarView");
        f0.p(navController, "navController");
        if (!z9) {
            navigationBarView.setOnItemSelectedListener(new NavigationBarView.OnItemSelectedListener() { // from class: androidx.navigation.ui.a
                public final boolean onNavigationItemSelected(MenuItem menuItem) {
                    return NavigationUI.setupWithNavController$lambda$8(navController, z9, menuItem);
                }
            });
            final WeakReference weakReference = new WeakReference(navigationBarView);
            navController.addOnDestinationChangedListener(new NavController.OnDestinationChangedListener() { // from class: androidx.navigation.ui.NavigationUI.setupWithNavController.12
                @Override // androidx.navigation.NavController.OnDestinationChangedListener
                public void onDestinationChanged(@NotNull NavController navController2, @NotNull NavDestination navDestination, @Nullable Bundle bundle) {
                    f0.p(navController2, "controller");
                    f0.p(navDestination, "destination");
                    NavigationBarView navigationBarView2 = weakReference.get();
                    if (navigationBarView2 == null) {
                        navController.removeOnDestinationChangedListener(this);
                        return;
                    }
                    if (navDestination instanceof FloatingWindow) {
                        return;
                    }
                    Menu menu = navigationBarView2.getMenu();
                    f0.o(menu, "view.menu");
                    int size = menu.size();
                    for (int i9 = 0; i9 < size; i9++) {
                        MenuItem item = menu.getItem(i9);
                        f0.h(item, "getItem(index)");
                        if (NavigationUI.matchDestination$navigation_ui_release(navDestination, item.getItemId())) {
                            item.setChecked(true);
                        }
                    }
                }
            });
            return;
        }
        throw new IllegalStateException("Leave the saveState parameter out entirely to use the non-experimental version of this API, which saves the state by default");
    }
}
