package com.chaoxing.aicore.tencent.tts;

import android.media.AudioTrack;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.tencent.tts.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5933b {

    /* renamed from: b */
    public static final int f17420b = 16000;

    /* renamed from: a */
    public AudioTrack f17421a;

    /* renamed from: a */
    public static AudioTrack m20178a() {
        return new AudioTrack(3, 16000, 4, 2, AudioTrack.getMinBufferSize(16000, 4, 2), 1);
    }

    /* renamed from: c */
    public void m20180c() throws IllegalStateException {
        try {
            AudioTrack audioTrack = this.f17421a;
            if (audioTrack != null) {
                audioTrack.stop();
                this.f17421a.release();
                this.f17421a = null;
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: d */
    public void m20181d(ByteBuffer buffer) {
        if (this.f17421a != null) {
            int iRemaining = buffer.remaining();
            byte[] bArr = new byte[iRemaining];
            buffer.get(bArr);
            this.f17421a.write(bArr, 0, iRemaining);
        }
    }

    /* renamed from: b */
    public void m20179b() throws IllegalStateException {
        m20180c();
        try {
            AudioTrack audioTrackM20178a = m20178a();
            this.f17421a = audioTrackM20178a;
            audioTrackM20178a.play();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }
}
