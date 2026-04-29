package androidx.emoji2.text.flatbuffer;

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class BaseVector {

    /* renamed from: bb */
    protected ByteBuffer f1633bb;
    private int element_size;
    private int length;
    private int vector;

    public void reset() {
        __reset(0, 0, null);
    }

    public int __element(int i11) {
        return this.vector + (i11 * this.element_size);
    }

    public void __reset(int i11, int i12, ByteBuffer byteBuffer) {
        this.f1633bb = byteBuffer;
        if (byteBuffer != null) {
            this.vector = i11;
            this.length = byteBuffer.getInt(i11 - 4);
            this.element_size = i12;
        } else {
            this.vector = 0;
            this.length = 0;
            this.element_size = 0;
        }
    }

    public int __vector() {
        return this.vector;
    }

    public int length() {
        return this.length;
    }
}
