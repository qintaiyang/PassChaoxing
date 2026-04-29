package anet.channel.util;

import java.io.IOException;
import java.io.InputStream;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anet.channel.util.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2715a extends InputStream {

    /* renamed from: a */
    private InputStream f2436a;

    /* renamed from: b */
    private long f2437b = 0;

    @Override // java.io.InputStream
    public int read() throws IOException {
        this.f2437b++;
        return this.f2436a.read();
    }

    /* renamed from: a */
    public long m2658a() {
        return this.f2437b;
    }

    public C2715a(InputStream inputStream) {
        this.f2436a = null;
        if (inputStream != null) {
            this.f2436a = inputStream;
            return;
        }
        throw new NullPointerException("input stream cannot be null");
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i11, int i12) throws IOException {
        int i13 = this.f2436a.read(bArr, i11, i12);
        if (i13 != -1) {
            this.f2437b += i13;
        }
        return i13;
    }
}
