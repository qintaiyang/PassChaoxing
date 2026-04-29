package com.tencent.aai.task;

import com.tencent.aai.asr.C30285a;
import com.tencent.aai.log.AAILogger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.tencent.aai.task.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30292a {

    /* renamed from: a */
    public int f115247a;

    /* renamed from: b */
    public AudioPcmData f115248b;

    /* renamed from: a */
    public byte[] m122615a() {
        AudioPcmData audioPcmData = this.f115248b;
        int i11 = 0;
        if (audioPcmData == null || audioPcmData.getBuffer() == null) {
            return new byte[0];
        }
        AAILogger.m122613i("AudioRecognizeTask", "pcm audio data length = " + this.f115248b.getBuffer().length);
        short[] buffer = this.f115248b.getBuffer();
        int length = buffer.length * 2;
        byte[] bArr = new byte[length];
        int i12 = 0;
        while (i11 < buffer.length) {
            short s11 = buffer[i11];
            bArr[i12] = (byte) (s11 & 255);
            bArr[i12 + 1] = (byte) ((s11 >> 8) & 255);
            i11++;
            i12 += 2;
        }
        AAILogger.m122613i("AudioRecognizeTask", "pcm audio data length = " + length);
        return bArr;
    }

    /* renamed from: b */
    public byte[] m122616b() {
        AudioPcmData audioPcmData = this.f115248b;
        if (audioPcmData == null || audioPcmData.getBuffer() == null) {
            return new byte[0];
        }
        AAILogger.m122613i("AudioRecognizeTask", "pcm audio data length = " + this.f115248b.getBuffer().length);
        short[] buffer = this.f115248b.getBuffer();
        int length = buffer.length * 2;
        byte[] bArr = new byte[length];
        int iM122610a = C30285a.m122608a().m122610a(buffer, bArr);
        if (iM122610a <= 0 || iM122610a > length) {
            AAILogger.m122612e("AudioRecognizeTask", "Invalid encoded data length: " + iM122610a);
            return new byte[0];
        }
        byte[] bArr2 = new byte[iM122610a];
        System.arraycopy(bArr, 0, bArr2, 0, iM122610a);
        AAILogger.m122613i("AudioRecognizeTask", "op audio data length = " + iM122610a);
        return bArr2;
    }

    public C30292a(int i11, AudioPcmData audioPcmData) {
        this.f115247a = i11;
        this.f115248b = audioPcmData;
    }
}
