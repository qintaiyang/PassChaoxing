package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k;
import kotlin.reflect.jvm.internal.impl.resolve.deprecation.DeprecationLevelValue;
import o60.AbstractC38107b;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.load.java.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35999e extends AbstractC38107b {

    /* renamed from: a */
    @NotNull
    public final InterfaceC35911k f134646a;

    public C35999e(@NotNull InterfaceC35911k target) {
        C35645f0.m144276p(target, "target");
        this.f134646a = target;
    }

    @Override // o60.AbstractC38106a
    @NotNull
    /* renamed from: b */
    public DeprecationLevelValue mo146011b() {
        return DeprecationLevelValue.ERROR;
    }
}
