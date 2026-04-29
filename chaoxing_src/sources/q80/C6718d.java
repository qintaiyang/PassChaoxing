package q80;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import q80.InterfaceC6717c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: q80.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C6718d extends InterfaceC6717c.b {

    /* renamed from: m */
    public final C6720f f20281m;

    @Override // q80.InterfaceC6717c.b
    /* renamed from: a */
    public InterfaceC6717c.a mo22120a(long j9, int i9) throws IOException {
        return new C6715a(this.f20281m, this, j9, i9);
    }

    @Override // q80.InterfaceC6717c.b
    /* renamed from: b */
    public InterfaceC6717c.c mo22121b(long j9) throws IOException {
        return new C6721g(this.f20281m, this, j9);
    }

    @Override // q80.InterfaceC6717c.b
    /* renamed from: c */
    public InterfaceC6717c.d mo22122c(int i9) throws IOException {
        return new C6723i(this.f20281m, this, i9);
    }

    public C6718d(boolean z9, C6720f c6720f) throws IOException {
        ByteOrder byteOrder;
        this.f20265a = z9;
        this.f20281m = c6720f;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        if (z9) {
            byteOrder = ByteOrder.BIG_ENDIAN;
        } else {
            byteOrder = ByteOrder.LITTLE_ENDIAN;
        }
        byteBufferAllocate.order(byteOrder);
        this.f20266b = c6720f.m22129p(byteBufferAllocate, 16L);
        this.f20267c = c6720f.m22123D(byteBufferAllocate, 28L);
        this.f20268d = c6720f.m22123D(byteBufferAllocate, 32L);
        this.f20269e = c6720f.m22129p(byteBufferAllocate, 42L);
        this.f20270f = c6720f.m22129p(byteBufferAllocate, 44L);
        this.f20271g = c6720f.m22129p(byteBufferAllocate, 46L);
        this.f20272h = c6720f.m22129p(byteBufferAllocate, 48L);
        this.f20273i = c6720f.m22129p(byteBufferAllocate, 50L);
    }
}
