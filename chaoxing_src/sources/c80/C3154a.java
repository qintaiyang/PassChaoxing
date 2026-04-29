package c80;

import java.io.IOException;
import java.io.OutputStream;
import net.lingala.zip4j.model.ZipParameters;
import x70.C41318b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: c80.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C3154a extends AbstractC3155b<C41318b> {

    /* renamed from: c */
    public byte[] f3783c;

    /* renamed from: d */
    public int f3784d;

    @Override // c80.AbstractC3155b, java.io.OutputStream
    public void write(int i11) throws IOException {
        write(new byte[]{(byte) i11});
    }

    @Override // c80.AbstractC3155b
    /* renamed from: g */
    public void mo5306g() throws IOException {
        int i11 = this.f3784d;
        if (i11 != 0) {
            super.write(this.f3783c, 0, i11);
            this.f3784d = 0;
        }
        m5312p(m5310h().m167166e());
        super.mo5306g();
    }

    @Override // c80.AbstractC3155b
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public C41318b mo5307j(OutputStream outputStream, ZipParameters zipParameters, char[] cArr, boolean z11) throws IOException {
        C41318b c41318b = new C41318b(cArr, zipParameters.m156081a(), z11);
        m5309v(c41318b);
        return c41318b;
    }

    @Override // c80.AbstractC3155b, java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    public C3154a(C3163j c3163j, ZipParameters zipParameters, char[] cArr, boolean z11) throws IOException {
        super(c3163j, zipParameters, cArr, z11);
        this.f3783c = new byte[16];
        this.f3784d = 0;
    }

    /* renamed from: v */
    public final void m5309v(C41318b c41318b) throws IOException {
        m5312p(c41318b.m167167f());
        m5312p(c41318b.m167165d());
    }

    @Override // c80.AbstractC3155b, java.io.OutputStream
    public void write(byte[] bArr, int i11, int i12) throws IOException {
        int i13;
        int i14 = this.f3784d;
        if (i12 >= 16 - i14) {
            System.arraycopy(bArr, i11, this.f3783c, i14, 16 - i14);
            byte[] bArr2 = this.f3783c;
            super.write(bArr2, 0, bArr2.length);
            int i15 = 16 - this.f3784d;
            int i16 = i12 - i15;
            this.f3784d = 0;
            if (i16 != 0 && (i13 = i16 % 16) != 0) {
                System.arraycopy(bArr, (i16 + i15) - i13, this.f3783c, 0, i13);
                this.f3784d = i13;
                i16 -= i13;
            }
            super.write(bArr, i15, i16);
            return;
        }
        System.arraycopy(bArr, i11, this.f3783c, i14, i12);
        this.f3784d += i12;
    }
}
