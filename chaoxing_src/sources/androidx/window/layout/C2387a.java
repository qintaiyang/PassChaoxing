package androidx.window.layout;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.RestrictTo;
import androidx.window.layout.WindowInfoTracker;
import kotlin.NotImplementedError;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import p50.j;
import p50.o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: androidx.window.layout.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final /* synthetic */ class C2387a {
    static {
        WindowInfoTracker.Companion companion = WindowInfoTracker.Companion;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NotImplementedError */
    @NotNull
    /* renamed from: a */
    public static kotlinx.coroutines.flow.e m1386a(WindowInfoTracker windowInfoTracker, @NotNull Context context) throws NotImplementedError {
        f0.p(context, "context");
        Activity activity = context instanceof Activity ? (Activity) context : null;
        kotlinx.coroutines.flow.e<WindowLayoutInfo> eVarWindowLayoutInfo = activity != null ? windowInfoTracker.windowLayoutInfo(activity) : null;
        if (eVarWindowLayoutInfo != null) {
            return eVarWindowLayoutInfo;
        }
        throw new NotImplementedError("Must override windowLayoutInfo(context) and provide an implementation.");
    }

    @j(name = "getOrCreate")
    @o
    @NotNull
    /* renamed from: b */
    public static WindowInfoTracker m1387b(@NotNull Context context) {
        return WindowInfoTracker.Companion.getOrCreate(context);
    }

    @o
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: c */
    public static void m1388c(@NotNull WindowInfoTrackerDecorator windowInfoTrackerDecorator) {
        WindowInfoTracker.Companion.overrideDecorator(windowInfoTrackerDecorator);
    }

    @o
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: d */
    public static void m1389d() {
        WindowInfoTracker.Companion.reset();
    }
}
