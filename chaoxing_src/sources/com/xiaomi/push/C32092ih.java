package com.xiaomi.push;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.ih */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32092ih extends AbstractC32095ik {

    /* renamed from: a */
    protected InputStream f123782a;

    /* renamed from: a */
    protected OutputStream f123783a;

    public C32092ih() {
        this.f123782a = null;
        this.f123783a = null;
    }

    @Override // com.xiaomi.push.AbstractC32095ik
    /* renamed from: a */
    public int mo130543a(byte[] bArr, int i11, int i12) throws C32096il, IOException {
        InputStream inputStream = this.f123782a;
        if (inputStream == null) {
            throw new C32096il(1, "Cannot read from null inputStream");
        }
        try {
            int i13 = inputStream.read(bArr, i11, i12);
            if (i13 >= 0) {
                return i13;
            }
            throw new C32096il(4);
        } catch (IOException e11) {
            throw new C32096il(0, e11);
        }
    }

    public C32092ih(OutputStream outputStream) {
        this.f123782a = null;
        this.f123783a = outputStream;
    }

    @Override // com.xiaomi.push.AbstractC32095ik
    /* renamed from: a */
    public void mo130544a(byte[] bArr, int i11, int i12) throws C32096il, IOException {
        OutputStream outputStream = this.f123783a;
        if (outputStream != null) {
            try {
                outputStream.write(bArr, i11, i12);
                return;
            } catch (IOException e11) {
                throw new C32096il(0, e11);
            }
        }
        throw new C32096il(1, "Cannot write to null outputStream");
    }
}
