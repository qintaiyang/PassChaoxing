package com.taobao.accs.utl;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.taobao.accs.utl.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30263r extends ByteArrayOutputStream {
    public C30263r(int i11) {
        super(i11);
    }

    /* renamed from: a */
    public C30263r m122554a(byte b11) throws IOException {
        write(b11);
        return this;
    }

    public C30263r() {
    }

    /* renamed from: a */
    public C30263r m122555a(short s11) throws IOException {
        write(s11 >> 8);
        write(s11);
        return this;
    }
}
