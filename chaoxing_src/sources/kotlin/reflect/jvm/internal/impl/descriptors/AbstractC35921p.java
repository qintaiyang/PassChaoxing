package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC35921p extends AbstractC35954s {

    /* renamed from: a */
    @NotNull
    public final AbstractC35865g1 f134474a;

    public AbstractC35921p(@NotNull AbstractC35865g1 delegate) {
        C35645f0.m144276p(delegate, "delegate");
        this.f134474a = delegate;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.AbstractC35954s
    @NotNull
    /* renamed from: b */
    public AbstractC35865g1 mo145763b() {
        return this.f134474a;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.AbstractC35954s
    @NotNull
    /* renamed from: c */
    public String mo145764c() {
        return mo145763b().mo5291b();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.AbstractC35954s
    @NotNull
    /* renamed from: f */
    public AbstractC35954s mo145765f() {
        AbstractC35954s abstractC35954sM145779j = C35925r.m145779j(mo145763b().mo5292d());
        C35645f0.m144275o(abstractC35954sM145779j, "toDescriptorVisibility(delegate.normalize())");
        return abstractC35954sM145779j;
    }
}
