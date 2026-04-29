package b80;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.PushbackInputStream;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: b80.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C2908d extends AbstractC2907c {

    /* renamed from: c */
    public Inflater f2912c;

    /* renamed from: d */
    public byte[] f2913d;

    /* renamed from: e */
    public byte[] f2914e;

    /* renamed from: f */
    public int f2915f;

    @Override // b80.AbstractC2907c, java.io.InputStream
    public int read() throws IOException {
        if (read(this.f2914e) == -1) {
            return -1;
        }
        return this.f2914e[0];
    }

    @Override // b80.AbstractC2907c
    /* renamed from: a */
    public void mo4050a(InputStream inputStream) throws IOException {
        Inflater inflater = this.f2912c;
        if (inflater != null) {
            inflater.end();
            this.f2912c = null;
        }
        super.mo4050a(inputStream);
    }

    @Override // b80.AbstractC2907c, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        Inflater inflater = this.f2912c;
        if (inflater != null) {
            inflater.end();
        }
        super.close();
    }

    @Override // b80.AbstractC2907c
    /* renamed from: h */
    public void mo4052h(PushbackInputStream pushbackInputStream) throws IOException {
        int remaining = this.f2912c.getRemaining();
        if (remaining > 0) {
            pushbackInputStream.unread(m4051g(), this.f2915f - remaining, remaining);
        }
    }

    /* renamed from: i */
    public final void m4053i() throws IOException {
        byte[] bArr = this.f2913d;
        int i11 = super.read(bArr, 0, bArr.length);
        this.f2915f = i11;
        if (i11 == -1) {
            throw new EOFException("Unexpected end of input stream");
        }
        this.f2912c.setInput(this.f2913d, 0, i11);
    }

    public C2908d(AbstractC2906b<?> abstractC2906b, int i11) {
        super(abstractC2906b);
        this.f2914e = new byte[1];
        this.f2912c = new Inflater(true);
        this.f2913d = new byte[i11];
    }

    @Override // b80.AbstractC2907c, java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    @Override // b80.AbstractC2907c, java.io.InputStream
    public int read(byte[] bArr, int i11, int i12) throws DataFormatException, IOException {
        while (true) {
            try {
                int iInflate = this.f2912c.inflate(bArr, i11, i12);
                if (iInflate != 0) {
                    return iInflate;
                }
                if (!this.f2912c.finished() && !this.f2912c.needsDictionary()) {
                    if (this.f2912c.needsInput()) {
                        m4053i();
                    }
                }
                return -1;
            } catch (DataFormatException e11) {
                throw new IOException(e11);
            }
        }
    }
}
