package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import r60.InterfaceC39474h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC35954s {
    @NotNull
    /* renamed from: b */
    public abstract AbstractC35865g1 mo145763b();

    @NotNull
    /* renamed from: c */
    public abstract String mo145764c();

    /* renamed from: e */
    public abstract boolean mo145781e(@Nullable InterfaceC39474h interfaceC39474h, @NotNull InterfaceC35919o interfaceC35919o, @NotNull InterfaceC35911k interfaceC35911k, boolean z11);

    @NotNull
    /* renamed from: f */
    public abstract AbstractC35954s mo145765f();

    @Nullable
    /* renamed from: a */
    public final Integer m145850a(@NotNull AbstractC35954s visibility) {
        C35645f0.m144276p(visibility, "visibility");
        return mo145763b().mo5290a(visibility.mo145763b());
    }

    /* renamed from: d */
    public final boolean m145851d() {
        return mo145763b().m145437c();
    }

    @NotNull
    public final String toString() {
        return mo145763b().toString();
    }
}
