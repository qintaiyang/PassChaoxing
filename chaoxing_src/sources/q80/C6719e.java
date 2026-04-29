package q80;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import q80.InterfaceC6717c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: q80.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C6719e extends InterfaceC6717c.b {

    /* renamed from: m */
    public final C6720f f20282m;

    @Override // q80.InterfaceC6717c.b
    /* renamed from: a */
    public InterfaceC6717c.a mo22120a(long j9, int i9) throws IOException {
        return new C6716b(this.f20282m, this, j9, i9);
    }

    @Override // q80.InterfaceC6717c.b
    /* renamed from: b */
    public InterfaceC6717c.c mo22121b(long j9) throws IOException {
        return new C6722h(this.f20282m, this, j9);
    }

    @Override // q80.InterfaceC6717c.b
    /* renamed from: c */
    public InterfaceC6717c.d mo22122c(int i9) throws IOException {
        return new C6724j(this.f20282m, this, i9);
    }

    public C6719e(boolean z9, C6720f c6720f) throws IOException {
        ByteOrder byteOrder;
        this.f20265a = z9;
        this.f20282m = c6720f;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        if (z9) {
            byteOrder = ByteOrder.BIG_ENDIAN;
        } else {
            byteOrder = ByteOrder.LITTLE_ENDIAN;
        }
        byteBufferAllocate.order(byteOrder);
        this.f20266b = c6720f.m22129p(byteBufferAllocate, 16L);
        this.f20267c = c6720f.m22130q(byteBufferAllocate, 32L);
        this.f20268d = c6720f.m22130q(byteBufferAllocate, 40L);
        this.f20269e = c6720f.m22129p(byteBufferAllocate, 54L);
        this.f20270f = c6720f.m22129p(byteBufferAllocate, 56L);
        this.f20271g = c6720f.m22129p(byteBufferAllocate, 58L);
        this.f20272h = c6720f.m22129p(byteBufferAllocate, 60L);
        this.f20273i = c6720f.m22129p(byteBufferAllocate, 62L);
    }
}
