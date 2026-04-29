package org.apache.commons.httpclient;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
class WireLogInputStream extends FilterInputStream {

    /* renamed from: in */
    private InputStream f141274in;
    private Wire wire;

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i11, int i12) throws IOException {
        int i13 = this.f141274in.read(bArr, i11, i12);
        if (i13 > 0) {
            this.wire.input(bArr, i11, i13);
        }
        return i13;
    }

    public WireLogInputStream(InputStream inputStream, Wire wire) {
        super(inputStream);
        this.f141274in = inputStream;
        this.wire = wire;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        int i11 = this.f141274in.read();
        if (i11 > 0) {
            this.wire.input(i11);
        }
        return i11;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        int i11 = this.f141274in.read(bArr);
        if (i11 > 0) {
            this.wire.input(bArr, 0, i11);
        }
        return i11;
    }
}
