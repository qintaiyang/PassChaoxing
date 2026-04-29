package v30;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import v30.InterfaceC40636c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: v30.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C40642i extends InterfaceC40636c.d {
    public C40642i(C40639f c40639f, InterfaceC40636c.b bVar, int i11) throws IOException {
        ByteOrder byteOrder;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        if (bVar.f148229a) {
            byteOrder = ByteOrder.BIG_ENDIAN;
        } else {
            byteOrder = ByteOrder.LITTLE_ENDIAN;
        }
        byteBufferAllocate.order(byteOrder);
        this.f148244a = c40639f.m165317D(byteBufferAllocate, bVar.f148232d + (i11 * bVar.f148235g) + 28);
    }
}
