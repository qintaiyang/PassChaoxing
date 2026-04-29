package anet.channel.util;

import java.io.IOException;
import java.io.InputStream;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anet.channel.util.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2520a extends InputStream {

    /* renamed from: a */
    private InputStream f1706a;

    /* renamed from: b */
    private long f1707b = 0;

    @Override // java.io.InputStream
    public int read() throws IOException {
        this.f1707b++;
        return this.f1706a.read();
    }

    /* renamed from: a */
    public long m1722a() {
        return this.f1707b;
    }

    public C2520a(InputStream inputStream) {
        this.f1706a = null;
        if (inputStream != null) {
            this.f1706a = inputStream;
            return;
        }
        throw new NullPointerException("input stream cannot be null");
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i9, int i10) throws IOException {
        int i11 = this.f1706a.read(bArr, i9, i10);
        if (i11 != -1) {
            this.f1707b += i11;
        }
        return i11;
    }
}
