package c80;

import java.io.IOException;
import java.io.OutputStream;
import net.lingala.zip4j.model.ZipParameters;
import x70.InterfaceC41321e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: c80.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C3159f extends AbstractC3155b<a> {
    public C3159f(C3163j c3163j, ZipParameters zipParameters, char[] cArr) throws IOException {
        super(c3163j, zipParameters, cArr, true);
    }

    @Override // c80.AbstractC3155b
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public a mo5307j(OutputStream outputStream, ZipParameters zipParameters, char[] cArr, boolean z11) {
        return new a();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: c80.f$a */
    public static class a implements InterfaceC41321e {
        @Override // x70.InterfaceC41321e
        /* renamed from: b */
        public int mo5325b(byte[] bArr) {
            return mo5324a(bArr, 0, bArr.length);
        }

        @Override // x70.InterfaceC41321e
        /* renamed from: a */
        public int mo5324a(byte[] bArr, int i11, int i12) {
            return i12;
        }
    }
}
