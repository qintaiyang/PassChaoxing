package androidx.navigation;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.net.Uri;
import androidx.annotation.IdRes;
import androidx.navigation.ActivityNavigator;
import kotlin.InterfaceC35700o;
import kotlin.InterfaceC36765z0;
import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.InterfaceC35725d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.C38917b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NavDestinationDsl
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class ActivityNavigatorDestinationBuilder extends NavDestinationBuilder<ActivityNavigator.Destination> {

    @Nullable
    private String action;

    @Nullable
    private InterfaceC35725d<? extends Activity> activityClass;

    @NotNull
    private Context context;

    @Nullable
    private Uri data;

    @Nullable
    private String dataPattern;

    @Nullable
    private String targetPackage;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @InterfaceC35700o(message = "Use routes to create your ActivityNavigatorDestinationBuilder instead", replaceWith = @InterfaceC36765z0(expression = "ActivityNavigatorDestinationBuilder(navigator, route = id.toString())", imports = {}))
    public ActivityNavigatorDestinationBuilder(@NotNull ActivityNavigator navigator, @IdRes int i11) {
        super(navigator, i11);
        C35645f0.m144276p(navigator, "navigator");
        this.context = navigator.getContext();
    }

    @Override // androidx.navigation.NavDestinationBuilder
    @NotNull
    public ActivityNavigator.Destination build() {
        ActivityNavigator.Destination destination = (ActivityNavigator.Destination) super.build();
        destination.setTargetPackage(this.targetPackage);
        InterfaceC35725d<? extends Activity> interfaceC35725d = this.activityClass;
        if (interfaceC35725d != null) {
            destination.setComponentName(new ComponentName(this.context, (Class<?>) C38917b.m158879e(interfaceC35725d)));
        }
        destination.setAction(this.action);
        destination.setData(this.data);
        destination.setDataPattern(this.dataPattern);
        return destination;
    }

    @Nullable
    public final String getAction() {
        return this.action;
    }

    @Nullable
    public final InterfaceC35725d<? extends Activity> getActivityClass() {
        return this.activityClass;
    }

    @Nullable
    public final Uri getData() {
        return this.data;
    }

    @Nullable
    public final String getDataPattern() {
        return this.dataPattern;
    }

    @Nullable
    public final String getTargetPackage() {
        return this.targetPackage;
    }

    public final void setAction(@Nullable String str) {
        this.action = str;
    }

    public final void setActivityClass(@Nullable InterfaceC35725d<? extends Activity> interfaceC35725d) {
        this.activityClass = interfaceC35725d;
    }

    public final void setData(@Nullable Uri uri) {
        this.data = uri;
    }

    public final void setDataPattern(@Nullable String str) {
        this.dataPattern = str;
    }

    public final void setTargetPackage(@Nullable String str) {
        this.targetPackage = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActivityNavigatorDestinationBuilder(@NotNull ActivityNavigator navigator, @NotNull String route) {
        super(navigator, route);
        C35645f0.m144276p(navigator, "navigator");
        C35645f0.m144276p(route, "route");
        this.context = navigator.getContext();
    }
}
