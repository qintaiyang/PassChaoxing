package com.efs.sdk.net.p287a.p288a;

import java.io.ByteArrayOutputStream;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.efs.sdk.net.a.a.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C25703h {

    /* renamed from: a */
    public final InterfaceC25701f f98309a;

    /* renamed from: b */
    public ByteArrayOutputStream f98310b;

    /* renamed from: c */
    public C25696a f98311c;

    /* renamed from: d */
    private final String f98312d;

    /* renamed from: a */
    public final boolean m105109a() {
        return this.f98310b != null;
    }

    public C25703h(InterfaceC25701f interfaceC25701f, String str) {
        this.f98309a = interfaceC25701f;
        this.f98312d = str;
    }

    /* renamed from: b */
    public final void m105110b() {
        if (m105109a()) {
        } else {
            throw new IllegalStateException("No body found; has createBodySink been called?");
        }
    }
}
