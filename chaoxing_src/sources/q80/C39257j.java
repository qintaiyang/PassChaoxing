package q80;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import q80.InterfaceC39250c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: q80.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C39257j extends InterfaceC39250c.d {
    public C39257j(C39253f c39253f, InterfaceC39250c.b bVar, int i11) throws IOException {
        ByteOrder byteOrder;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        if (bVar.f142617a) {
            byteOrder = ByteOrder.BIG_ENDIAN;
        } else {
            byteOrder = ByteOrder.LITTLE_ENDIAN;
        }
        byteBufferAllocate.order(byteOrder);
        this.f142632a = c39253f.m159690D(byteBufferAllocate, bVar.f142620d + (i11 * bVar.f142623g) + 44);
    }
}
