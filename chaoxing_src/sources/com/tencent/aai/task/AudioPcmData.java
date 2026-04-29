package com.tencent.aai.task;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class AudioPcmData implements Cloneable {
    private final short[] buffer;

    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public AudioPcmData m170503clone() {
        return new AudioPcmData((short[]) this.buffer.clone());
    }

    public short[] getBuffer() {
        return this.buffer;
    }

    public AudioPcmData(short[] sArr) {
        this.buffer = sArr;
    }
}
