package com.chaoxing.aicore.tencent.tts;

import android.media.AudioTrack;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.tencent.tts.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5407b {

    /* renamed from: b */
    public static final int f15693b = 16000;

    /* renamed from: a */
    public AudioTrack f15694a;

    /* renamed from: a */
    public static AudioTrack m16919a() {
        return new AudioTrack(3, 16000, 4, 2, AudioTrack.getMinBufferSize(16000, 4, 2), 1);
    }

    /* renamed from: c */
    public void m16921c() throws IllegalStateException {
        try {
            AudioTrack audioTrack = this.f15694a;
            if (audioTrack != null) {
                audioTrack.stop();
                this.f15694a.release();
                this.f15694a = null;
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    /* renamed from: d */
    public void m16922d(ByteBuffer buffer) {
        if (this.f15694a != null) {
            int iRemaining = buffer.remaining();
            byte[] bArr = new byte[iRemaining];
            buffer.get(bArr);
            this.f15694a.write(bArr, 0, iRemaining);
        }
    }

    /* renamed from: b */
    public void m16920b() throws IllegalStateException {
        m16921c();
        try {
            AudioTrack audioTrackM16919a = m16919a();
            this.f15694a = audioTrackM16919a;
            audioTrackM16919a.play();
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }
}
