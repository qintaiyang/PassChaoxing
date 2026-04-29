package androidx.window.layout;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.RestrictTo;
import androidx.window.layout.WindowInfoTracker;
import kotlin.NotImplementedError;
import kotlin.jvm.internal.C35645f0;
import kotlinx.coroutines.flow.InterfaceC36951e;
import org.jetbrains.annotations.NotNull;
import p50.InterfaceC38925j;
import p50.InterfaceC38930o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: androidx.window.layout.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final /* synthetic */ class C2582a {
    static {
        WindowInfoTracker.Companion companion = WindowInfoTracker.Companion;
    }

    @NotNull
    /* renamed from: a */
    public static InterfaceC36951e m2322a(WindowInfoTracker windowInfoTracker, @NotNull Context context) {
        C35645f0.m144276p(context, "context");
        Activity activity = context instanceof Activity ? (Activity) context : null;
        InterfaceC36951e<WindowLayoutInfo> interfaceC36951eWindowLayoutInfo = activity != null ? windowInfoTracker.windowLayoutInfo(activity) : null;
        if (interfaceC36951eWindowLayoutInfo != null) {
            return interfaceC36951eWindowLayoutInfo;
        }
        throw new NotImplementedError("Must override windowLayoutInfo(context) and provide an implementation.");
    }

    @InterfaceC38925j(name = "getOrCreate")
    @InterfaceC38930o
    @NotNull
    /* renamed from: b */
    public static WindowInfoTracker m2323b(@NotNull Context context) {
        return WindowInfoTracker.Companion.getOrCreate(context);
    }

    @InterfaceC38930o
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: c */
    public static void m2324c(@NotNull WindowInfoTrackerDecorator windowInfoTrackerDecorator) {
        WindowInfoTracker.Companion.overrideDecorator(windowInfoTrackerDecorator);
    }

    @InterfaceC38930o
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: d */
    public static void m2325d() {
        WindowInfoTracker.Companion.reset();
    }
}
