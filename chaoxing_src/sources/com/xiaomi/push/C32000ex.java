package com.xiaomi.push;

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.ex */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C32000ex extends C31994er {
    public C32000ex() {
        m129573a("PING", (String) null);
        m129572a("0");
        m129569a(0);
    }

    @Override // com.xiaomi.push.C31994er
    /* renamed from: a */
    public ByteBuffer mo129567a(ByteBuffer byteBuffer) {
        if (m129577a().length == 0) {
            return byteBuffer;
        }
        return super.mo129567a(byteBuffer);
    }

    @Override // com.xiaomi.push.C31994er
    /* renamed from: c */
    public int mo129585c() {
        if (m129577a().length == 0) {
            return 0;
        }
        return super.mo129585c();
    }
}
