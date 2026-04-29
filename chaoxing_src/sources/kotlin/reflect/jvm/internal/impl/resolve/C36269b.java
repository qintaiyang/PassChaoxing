package kotlin.reflect.jvm.internal.impl.resolve;

import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35834a;
import kotlin.reflect.jvm.internal.impl.types.InterfaceC36526z0;
import kotlin.reflect.jvm.internal.impl.types.checker.InterfaceC36447e;

/* renamed from: kotlin.reflect.jvm.internal.impl.resolve.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C36269b implements InterfaceC36447e.a {

    /* renamed from: a */
    public final boolean f135631a;

    /* renamed from: b */
    public final InterfaceC35834a f135632b;

    /* renamed from: c */
    public final InterfaceC35834a f135633c;

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.InterfaceC36447e.a
    /* renamed from: a */
    public boolean mo147976a(InterfaceC36526z0 interfaceC36526z0, InterfaceC36526z0 interfaceC36526z02) {
        return DescriptorEquivalenceForOverrides.m147922d(this.f135631a, this.f135632b, this.f135633c, interfaceC36526z0, interfaceC36526z02);
    }

    public C36269b(boolean z11, InterfaceC35834a interfaceC35834a, InterfaceC35834a interfaceC35834a2) {
        this.f135631a = z11;
        this.f135632b = interfaceC35834a;
        this.f135633c = interfaceC35834a2;
    }
}
