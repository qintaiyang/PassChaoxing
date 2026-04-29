package com.xiaomi.push;

import com.xiaomi.push.C32080hw;
import java.io.ByteArrayOutputStream;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.hv */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32079hv {

    /* renamed from: a */
    private AbstractC32085ia f123735a;

    /* renamed from: a */
    private final C32092ih f123736a;

    /* renamed from: a */
    private final ByteArrayOutputStream f123737a;

    public C32079hv() {
        this(new C32080hw.a());
    }

    public C32079hv(InterfaceC32087ic interfaceC32087ic) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        this.f123737a = byteArrayOutputStream;
        C32092ih c32092ih = new C32092ih(byteArrayOutputStream);
        this.f123736a = c32092ih;
        this.f123735a = interfaceC32087ic.mo130508a(c32092ih);
    }

    /* renamed from: a */
    public byte[] m130469a(InterfaceC32074hq interfaceC32074hq) {
        this.f123737a.reset();
        interfaceC32074hq.mo129493b(this.f123735a);
        return this.f123737a.toByteArray();
    }
}
