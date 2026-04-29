package com.chaoxing.mobile.login;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okio.InterfaceC38226m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.login.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C16759g extends RequestBody {

    /* renamed from: c */
    public static final int f59645c = 2048;

    /* renamed from: a */
    public String f59646a;

    /* renamed from: b */
    public InterfaceC16763k f59647b;

    /* renamed from: a */
    public void m64958a(InterfaceC16763k progressListener) {
        this.f59647b = progressListener;
    }

    @Override // okhttp3.RequestBody
    public long contentLength() throws IOException {
        return new File(this.f59646a).length();
    }

    @Override // okhttp3.RequestBody
    public MediaType contentType() {
        return MediaType.parse("application/octet-stream");
    }

    @Override // okhttp3.RequestBody
    public void writeTo(InterfaceC38226m sink) throws IOException {
        File file = new File(this.f59646a);
        long length = file.length();
        byte[] bArr = new byte[2048];
        FileInputStream fileInputStream = new FileInputStream(file);
        long j11 = 0;
        while (true) {
            try {
                int i11 = fileInputStream.read(bArr);
                if (i11 == -1) {
                    return;
                }
                j11 += i11;
                sink.write(bArr, 0, i11);
                int i12 = (int) ((j11 / length) * 100.0f);
                if (i12 > 100) {
                    i12 = 100;
                }
                InterfaceC16763k interfaceC16763k = this.f59647b;
                if (interfaceC16763k != null) {
                    interfaceC16763k.mo64972a(i12);
                }
            } finally {
                fileInputStream.close();
            }
        }
    }

    public C16759g(String path) {
        this.f59646a = path;
    }
}
