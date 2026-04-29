package c80;

import e80.C32760j0;
import java.io.IOException;
import java.io.OutputStream;
import net.lingala.zip4j.model.ZipParameters;
import okhttp3.internal.p819ws.WebSocketProtocol;
import x70.C41323g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: c80.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C3165l extends AbstractC3155b<C41323g> {
    @Override // c80.AbstractC3155b, java.io.OutputStream
    public void write(int i11) throws IOException {
        write(new byte[]{(byte) i11});
    }

    @Override // c80.AbstractC3155b, java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    public C3165l(C3163j c3163j, ZipParameters zipParameters, char[] cArr, boolean z11) throws IOException {
        super(c3163j, zipParameters, cArr, z11);
    }

    /* renamed from: q */
    public final long m5349q(ZipParameters zipParameters) {
        if (zipParameters.m156101u()) {
            return (C32760j0.m133218h(zipParameters.m156092l()) & WebSocketProtocol.PAYLOAD_SHORT_MAX) << 16;
        }
        return zipParameters.m156087g();
    }

    @Override // c80.AbstractC3155b
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public C41323g mo5307j(OutputStream outputStream, ZipParameters zipParameters, char[] cArr, boolean z11) throws IOException {
        C41323g c41323g = new C41323g(cArr, m5349q(zipParameters), z11);
        m5312p(c41323g.m167177e());
        return c41323g;
    }

    @Override // c80.AbstractC3155b, java.io.OutputStream
    public void write(byte[] bArr, int i11, int i12) throws IOException {
        super.write(bArr, i11, i12);
    }
}
