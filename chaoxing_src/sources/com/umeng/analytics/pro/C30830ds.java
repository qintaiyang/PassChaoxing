package com.umeng.analytics.pro;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.analytics.pro.ds */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30830ds extends AbstractC30832du {

    /* renamed from: a */
    protected InputStream f118295a;

    /* renamed from: b */
    protected OutputStream f118296b;

    public C30830ds() {
        this.f118295a = null;
        this.f118296b = null;
    }

    @Override // com.umeng.analytics.pro.AbstractC30832du
    /* renamed from: a */
    public boolean mo125604a() {
        return true;
    }

    @Override // com.umeng.analytics.pro.AbstractC30832du
    /* renamed from: b */
    public void mo125605b() throws C30833dv {
    }

    @Override // com.umeng.analytics.pro.AbstractC30832du
    /* renamed from: a */
    public int mo125603a(byte[] bArr, int i11, int i12) throws IOException, C30833dv {
        InputStream inputStream = this.f118295a;
        if (inputStream == null) {
            throw new C30833dv(1, "Cannot read from null inputStream");
        }
        try {
            int i13 = inputStream.read(bArr, i11, i12);
            if (i13 >= 0) {
                return i13;
            }
            throw new C30833dv(4);
        } catch (IOException e11) {
            throw new C30833dv(0, e11);
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC30832du
    /* renamed from: b */
    public void mo125606b(byte[] bArr, int i11, int i12) throws IOException, C30833dv {
        OutputStream outputStream = this.f118296b;
        if (outputStream == null) {
            throw new C30833dv(1, "Cannot write to null outputStream");
        }
        try {
            outputStream.write(bArr, i11, i12);
        } catch (IOException e11) {
            throw new C30833dv(0, e11);
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC30832du
    /* renamed from: c */
    public void mo125607c() throws IOException {
        InputStream inputStream = this.f118295a;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException e11) {
                e11.printStackTrace();
            }
            this.f118295a = null;
        }
        OutputStream outputStream = this.f118296b;
        if (outputStream != null) {
            try {
                outputStream.close();
            } catch (IOException e12) {
                e12.printStackTrace();
            }
            this.f118296b = null;
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC30832du
    /* renamed from: d */
    public void mo125608d() throws IOException, C30833dv {
        OutputStream outputStream = this.f118296b;
        if (outputStream == null) {
            throw new C30833dv(1, "Cannot flush null outputStream");
        }
        try {
            outputStream.flush();
        } catch (IOException e11) {
            throw new C30833dv(0, e11);
        }
    }

    public C30830ds(InputStream inputStream) {
        this.f118296b = null;
        this.f118295a = inputStream;
    }

    public C30830ds(OutputStream outputStream) {
        this.f118295a = null;
        this.f118296b = outputStream;
    }

    public C30830ds(InputStream inputStream, OutputStream outputStream) {
        this.f118295a = inputStream;
        this.f118296b = outputStream;
    }
}
