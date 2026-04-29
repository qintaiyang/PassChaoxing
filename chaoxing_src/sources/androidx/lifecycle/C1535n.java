package androidx.lifecycle;

import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.viewmodel.ViewModelInitializer;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import p50.o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: androidx.lifecycle.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final /* synthetic */ class C1535n {
    static {
        ViewModelProvider.Factory.Companion companion = ViewModelProvider.Factory.Companion;
    }

    @NotNull
    /* renamed from: a */
    public static ViewModel m1096a(ViewModelProvider.Factory factory, @NotNull Class cls) {
        f0.p(cls, "modelClass");
        throw new UnsupportedOperationException("Factory.create(String) is unsupported.  This Factory requires `CreationExtras` to be passed into `create` method.");
    }

    @NotNull
    /* renamed from: b */
    public static ViewModel m1097b(ViewModelProvider.Factory factory, @NotNull Class cls, @NotNull CreationExtras creationExtras) {
        f0.p(cls, "modelClass");
        f0.p(creationExtras, "extras");
        return factory.create(cls);
    }

    @o
    @NotNull
    /* renamed from: c */
    public static ViewModelProvider.Factory m1098c(@NotNull ViewModelInitializer<?>... viewModelInitializerArr) {
        return ViewModelProvider.Factory.Companion.from(viewModelInitializerArr);
    }
}
