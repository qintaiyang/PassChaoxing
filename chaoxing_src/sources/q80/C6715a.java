package q80;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import q80.InterfaceC6717c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: q80.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C6715a extends InterfaceC6717c.a {
    public C6715a(C6720f c6720f, InterfaceC6717c.b bVar, long j9, int i9) throws IOException {
        ByteOrder byteOrder;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        if (bVar.f20265a) {
            byteOrder = ByteOrder.BIG_ENDIAN;
        } else {
            byteOrder = ByteOrder.LITTLE_ENDIAN;
        }
        byteBufferAllocate.order(byteOrder);
        long j10 = j9 + (i9 * 8);
        this.f20260a = c6720f.m22123D(byteBufferAllocate, j10);
        this.f20261b = c6720f.m22123D(byteBufferAllocate, j10 + 4);
    }
}
