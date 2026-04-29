package v30;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import v30.InterfaceC40636c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: v30.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C40637d extends InterfaceC40636c.b {

    /* renamed from: m */
    public final C40639f f148245m;

    @Override // v30.InterfaceC40636c.b
    /* renamed from: a */
    public InterfaceC40636c.a mo165314a(long j11, int i11) throws IOException {
        return new C40634a(this.f148245m, this, j11, i11);
    }

    @Override // v30.InterfaceC40636c.b
    /* renamed from: b */
    public InterfaceC40636c.c mo165315b(long j11) throws IOException {
        return new C40640g(this.f148245m, this, j11);
    }

    @Override // v30.InterfaceC40636c.b
    /* renamed from: c */
    public InterfaceC40636c.d mo165316c(int i11) throws IOException {
        return new C40642i(this.f148245m, this, i11);
    }

    public C40637d(boolean z11, C40639f c40639f) throws IOException {
        ByteOrder byteOrder;
        this.f148229a = z11;
        this.f148245m = c40639f;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        if (z11) {
            byteOrder = ByteOrder.BIG_ENDIAN;
        } else {
            byteOrder = ByteOrder.LITTLE_ENDIAN;
        }
        byteBufferAllocate.order(byteOrder);
        this.f148230b = c40639f.m165323p(byteBufferAllocate, 16L);
        this.f148231c = c40639f.m165317D(byteBufferAllocate, 28L);
        this.f148232d = c40639f.m165317D(byteBufferAllocate, 32L);
        this.f148233e = c40639f.m165323p(byteBufferAllocate, 42L);
        this.f148234f = c40639f.m165323p(byteBufferAllocate, 44L);
        this.f148235g = c40639f.m165323p(byteBufferAllocate, 46L);
        this.f148236h = c40639f.m165323p(byteBufferAllocate, 48L);
        this.f148237i = c40639f.m165323p(byteBufferAllocate, 50L);
    }
}
