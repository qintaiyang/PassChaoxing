package com.iflytek.msc;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class VAD {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class VadData {
        public int audioQuality;
        public int endByte;
        public int endRemainFrameNum;
        public int firstOutByte;
        public int inSpeech;
        public int startByte;
        public int startRemainFrameNum;
        public int status;
        public int volumeLevel;
        public int waitPauseOrEnd;
        public int waitStart;
        public byte[] wavData;
        public int wavDataSize;
    }

    public static native int AppendData(long j11, byte[] bArr, int i11);

    public static native int CalcVolumLevel(long j11, byte[] bArr, int i11, VadData vadData);

    public static native int EndAudioData(long j11);

    public static native int FetchData(long j11, VadData vadData);

    public static native int GetLastSpeechPos(long j11, VadData vadData);

    public static native long Initialize(int i11);

    public static native void Reset(long j11);

    public static native int SetParam(long j11, int i11, int i12);

    public static native void Uninitialize(long j11);
}
