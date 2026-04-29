package com.iflytek.msc;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class MetaVAD {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Instance {
        public static final long INVALID_HANDLE = 0;
        public static final byte SEG = 2;
        public static final byte SEG_FIRST = 1;
        public static final byte SEG_LAST = 3;
        public static final byte SEG_NONE = 0;
        public long handle = 0;
        public int rate = 0;
        public int begin = 0;
        public int end = 0;
        public int seg = 0;
        public int volume = 0;

        /* renamed from: a */
        public void m113353a() {
            this.begin = 0;
            this.end = 0;
            this.seg = 0;
            this.volume = 0;
        }
    }

    public static native int VADAppendPCM(Instance instance, byte[] bArr, int i11, int i12, int i13);

    public static native int VADCreateSession(Instance instance);

    public static native int VADDelResource(int i11);

    public static native int VADDestroySession(Instance instance);

    public static native int VADGetSeg(Instance instance);

    public static native float VADGetSentConfidence(Instance instance);

    public static native int VADInitialize(byte[] bArr);

    public static native int VADLoadResource(int i11, byte[] bArr);

    public static native int VADResetSentence(Instance instance);

    public static native int VADResetSession(Instance instance);

    public static native int VADSetParam(Instance instance, byte[] bArr, byte[] bArr2);

    public static native int VADUninitialize();
}
