package q80;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import q80.InterfaceC39250c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: q80.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C39255h extends InterfaceC39250c.c {
    public C39255h(C39253f c39253f, InterfaceC39250c.b bVar, long j11) throws IOException {
        ByteOrder byteOrder;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        if (bVar.f142617a) {
            byteOrder = ByteOrder.BIG_ENDIAN;
        } else {
            byteOrder = ByteOrder.LITTLE_ENDIAN;
        }
        byteBufferAllocate.order(byteOrder);
        long j12 = bVar.f142619c + (j11 * bVar.f142621e);
        this.f142628a = c39253f.m159690D(byteBufferAllocate, j12);
        this.f142629b = c39253f.m159697q(byteBufferAllocate, 8 + j12);
        this.f142630c = c39253f.m159697q(byteBufferAllocate, 16 + j12);
        this.f142631d = c39253f.m159697q(byteBufferAllocate, j12 + 40);
    }
}
