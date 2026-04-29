package androidx.emoji2.text.flatbuffer;

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class Struct {

    /* renamed from: bb */
    protected ByteBuffer f1638bb;
    protected int bb_pos;

    public void __reset(int i11, ByteBuffer byteBuffer) {
        this.f1638bb = byteBuffer;
        if (byteBuffer != null) {
            this.bb_pos = i11;
        } else {
            this.bb_pos = 0;
        }
    }

    public void __reset() {
        __reset(0, null);
    }
}
