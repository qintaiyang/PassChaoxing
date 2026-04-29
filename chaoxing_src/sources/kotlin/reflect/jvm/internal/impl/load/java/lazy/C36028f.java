package kotlin.reflect.jvm.internal.impl.load.java.lazy;

import h60.InterfaceC33568g;
import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p60.C38943c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.load.java.lazy.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36028f implements InterfaceC36027e {

    /* renamed from: a */
    public C38943c f134801a;

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.InterfaceC36027e
    @Nullable
    /* renamed from: a */
    public InterfaceC35854d mo146241a(@NotNull InterfaceC33568g javaClass) {
        C35645f0.m144276p(javaClass, "javaClass");
        return m146242b().m158903b(javaClass);
    }

    @NotNull
    /* renamed from: b */
    public final C38943c m146242b() {
        C38943c c38943c = this.f134801a;
        if (c38943c != null) {
            return c38943c;
        }
        C35645f0.m144260S("resolver");
        return null;
    }

    /* renamed from: c */
    public final void m146243c(@NotNull C38943c c38943c) {
        C35645f0.m144276p(c38943c, "<set-?>");
        this.f134801a = c38943c;
    }
}
