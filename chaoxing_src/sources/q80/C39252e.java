package q80;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import q80.InterfaceC39250c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: q80.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C39252e extends InterfaceC39250c.b {

    /* renamed from: m */
    public final C39253f f142634m;

    @Override // q80.InterfaceC39250c.b
    /* renamed from: a */
    public InterfaceC39250c.a mo159687a(long j11, int i11) throws IOException {
        return new C39249b(this.f142634m, this, j11, i11);
    }

    @Override // q80.InterfaceC39250c.b
    /* renamed from: b */
    public InterfaceC39250c.c mo159688b(long j11) throws IOException {
        return new C39255h(this.f142634m, this, j11);
    }

    @Override // q80.InterfaceC39250c.b
    /* renamed from: c */
    public InterfaceC39250c.d mo159689c(int i11) throws IOException {
        return new C39257j(this.f142634m, this, i11);
    }

    public C39252e(boolean z11, C39253f c39253f) throws IOException {
        ByteOrder byteOrder;
        this.f142617a = z11;
        this.f142634m = c39253f;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        if (z11) {
            byteOrder = ByteOrder.BIG_ENDIAN;
        } else {
            byteOrder = ByteOrder.LITTLE_ENDIAN;
        }
        byteBufferAllocate.order(byteOrder);
        this.f142618b = c39253f.m159696p(byteBufferAllocate, 16L);
        this.f142619c = c39253f.m159697q(byteBufferAllocate, 32L);
        this.f142620d = c39253f.m159697q(byteBufferAllocate, 40L);
        this.f142621e = c39253f.m159696p(byteBufferAllocate, 54L);
        this.f142622f = c39253f.m159696p(byteBufferAllocate, 56L);
        this.f142623g = c39253f.m159696p(byteBufferAllocate, 58L);
        this.f142624h = c39253f.m159696p(byteBufferAllocate, 60L);
        this.f142625i = c39253f.m159696p(byteBufferAllocate, 62L);
    }
}
