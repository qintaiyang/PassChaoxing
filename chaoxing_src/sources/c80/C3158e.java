package c80;

import java.io.IOException;
import java.util.zip.Deflater;
import net.lingala.zip4j.model.enums.CompressionLevel;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: c80.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C3158e extends AbstractC3156c {

    /* renamed from: b */
    public byte[] f3790b;

    /* renamed from: c */
    public Deflater f3791c;

    @Override // c80.AbstractC3156c, java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // c80.AbstractC3156c
    /* renamed from: g */
    public void mo5313g() throws IOException {
        if (!this.f3791c.finished()) {
            this.f3791c.finish();
            while (!this.f3791c.finished()) {
                m5322i();
            }
        }
        this.f3791c.end();
        super.mo5313g();
    }

    /* renamed from: i */
    public final void m5322i() throws IOException {
        Deflater deflater = this.f3791c;
        byte[] bArr = this.f3790b;
        int iDeflate = deflater.deflate(bArr, 0, bArr.length);
        if (iDeflate > 0) {
            super.write(this.f3790b, 0, iDeflate);
        }
    }

    @Override // c80.AbstractC3156c, java.io.OutputStream
    public void write(int i11) throws IOException {
        write(new byte[]{(byte) i11}, 0, 1);
    }

    public C3158e(AbstractC3155b<?> abstractC3155b, CompressionLevel compressionLevel, int i11) {
        super(abstractC3155b);
        this.f3791c = new Deflater(compressionLevel.getLevel(), true);
        this.f3790b = new byte[i11];
    }

    @Override // c80.AbstractC3156c, java.io.OutputStream
    public void write(byte[] bArr, int i11, int i12) throws IOException {
        this.f3791c.setInput(bArr, i11, i12);
        while (!this.f3791c.needsInput()) {
            m5322i();
        }
    }
}
