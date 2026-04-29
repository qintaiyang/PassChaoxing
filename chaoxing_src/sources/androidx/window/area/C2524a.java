package androidx.window.area;

import androidx.annotation.RestrictTo;
import androidx.window.area.WindowAreaController;
import org.jetbrains.annotations.NotNull;
import p50.InterfaceC38925j;
import p50.InterfaceC38930o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: androidx.window.area.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final /* synthetic */ class C2524a {
    static {
        WindowAreaController.Companion companion = WindowAreaController.Companion;
    }

    @InterfaceC38925j(name = "getOrCreate")
    @InterfaceC38930o
    @NotNull
    /* renamed from: a */
    public static WindowAreaController m2297a() {
        return WindowAreaController.Companion.getOrCreate();
    }

    @InterfaceC38930o
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: b */
    public static void m2298b(@NotNull WindowAreaControllerDecorator windowAreaControllerDecorator) {
        WindowAreaController.Companion.overrideDecorator(windowAreaControllerDecorator);
    }

    @InterfaceC38930o
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: c */
    public static void m2299c() {
        WindowAreaController.Companion.reset();
    }
}
