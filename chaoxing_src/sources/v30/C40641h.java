package v30;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import v30.InterfaceC40636c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: v30.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C40641h extends InterfaceC40636c.c {
    public C40641h(C40639f c40639f, InterfaceC40636c.b bVar, long j11) throws IOException {
        ByteOrder byteOrder;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        if (bVar.f148229a) {
            byteOrder = ByteOrder.BIG_ENDIAN;
        } else {
            byteOrder = ByteOrder.LITTLE_ENDIAN;
        }
        byteBufferAllocate.order(byteOrder);
        long j12 = bVar.f148231c + (j11 * bVar.f148233e);
        this.f148240a = c40639f.m165317D(byteBufferAllocate, j12);
        this.f148241b = c40639f.m165324q(byteBufferAllocate, 8 + j12);
        this.f148242c = c40639f.m165324q(byteBufferAllocate, 16 + j12);
        this.f148243d = c40639f.m165324q(byteBufferAllocate, j12 + 40);
    }
}
