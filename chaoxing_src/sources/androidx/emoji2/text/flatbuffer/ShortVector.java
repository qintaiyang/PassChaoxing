package androidx.emoji2.text.flatbuffer;

import java.nio.ByteBuffer;
import kotlin.C35467d2;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class ShortVector extends BaseVector {
    public ShortVector __assign(int i11, ByteBuffer byteBuffer) {
        __reset(i11, 2, byteBuffer);
        return this;
    }

    public short get(int i11) {
        return this.f1633bb.getShort(__element(i11));
    }

    public int getAsUnsigned(int i11) {
        return get(i11) & C35467d2.f133506d;
    }
}
