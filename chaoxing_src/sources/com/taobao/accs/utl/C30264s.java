package com.taobao.accs.utl;

import java.io.ByteArrayInputStream;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.taobao.accs.utl.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30264s extends ByteArrayInputStream {
    /* renamed from: a */
    public int m122556a() {
        return read() & 255;
    }

    /* renamed from: a */
    public String m122557a(int i11) throws IOException {
        byte[] bArr = new byte[i11];
        int i12 = read(bArr);
        if (i12 == i11) {
            return new String(bArr, "utf-8");
        }
        throw new IOException("read len not match. ask for " + i11 + " but read for " + i12);
    }

    public C30264s(byte[] bArr) {
        super(bArr);
    }

    /* renamed from: b */
    public int m122558b() {
        return (m122556a() << 8) | m122556a();
    }

    /* renamed from: c */
    public byte[] m122559c() throws IOException {
        byte[] bArr = new byte[available()];
        read(bArr);
        return bArr;
    }
}
