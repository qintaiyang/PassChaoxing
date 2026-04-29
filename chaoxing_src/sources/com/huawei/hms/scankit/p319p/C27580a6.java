package com.huawei.hms.scankit.p319p;

import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.a6 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27580a6 implements InterfaceC27638g4 {

    /* renamed from: a */
    private final float f103883a;

    /* renamed from: b */
    private final float f103884b;

    @Override // com.huawei.hms.scankit.p319p.InterfaceC27638g4
    /* renamed from: a */
    public void mo111045a(@NonNull C27793w5 c27793w5) {
        float fM111751a = this.f103883a;
        float f11 = this.f103884b;
        if (fM111751a != f11) {
            fM111751a = C27710n6.m111751a(fM111751a - f11) + this.f103884b;
        }
        c27793w5.m112281b(fM111751a);
        c27793w5.m112276a(fM111751a);
    }

    public C27580a6(float f11, float f12) {
        this.f103884b = f11;
        this.f103883a = f12;
    }
}
