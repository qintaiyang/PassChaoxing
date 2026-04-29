package com.chaoxing.aicore.asr.audio;

import android.media.AudioRecord;
import androidx.core.content.ContextCompat;
import com.chaoxing.aicore.asr.audio.C5674b;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.concurrent.atomic.AtomicBoolean;
import p006a5.C0092b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.aicore.asr.audio.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class RunnableC5673a implements Runnable, C5674b.c {
    public static final int AUDIO_FORMAT = 2;
    public static final int BUFFER_SIZE = 1920;
    public static final int CHANNEL = 16;
    public static final int SAMPLE_RATE = 16000;
    public static final int VOLUME_CAPTURE_TIME = 200;
    private a mAudioCallback;
    private AudioRecord mAudioRecord;
    private final C5674b mVolumeTimer;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
    private final AtomicBoolean isRecording = new AtomicBoolean(false);
    private final byte[] mBuffer = new byte[1920];
    private final AtomicBoolean isVolumeCapture = new AtomicBoolean(false);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.asr.audio.a$a */
    public interface a {
        /* renamed from: a */
        void mo5149a(int db2);

        /* renamed from: f */
        void mo5153f(byte[] data, int length);

        /* renamed from: h */
        void mo5155h(int code, String reason, Throwable tr2);
    }

    public RunnableC5673a() {
        C5674b c5674b = new C5674b();
        this.mVolumeTimer = c5674b;
        c5674b.m18942d(this);
    }

    private static int calcVolume(byte[] buffer, int len) {
        int i11 = len / 2;
        ByteBuffer.wrap(buffer, 0, len).order(ByteOrder.LITTLE_ENDIAN).asShortBuffer().get(new short[i11]);
        double d11 = 0.0d;
        for (int i12 = 0; i12 < i11; i12++) {
            double d12 = r1[i12] / 32768.0d;
            d11 += d12 * d12;
        }
        if (d11 == 0.0d) {
            return 0;
        }
        return (int) Math.abs(Math.log10((d11 / i11) / 2.0E-5d) * 20.0d);
    }

    private void onError(int code, String reason, Throwable tr2) {
        a aVar = this.mAudioCallback;
        if (aVar != null) {
            aVar.mo5155h(code, reason, tr2);
        }
    }

    private void recordData() throws Throwable {
        int i11 = this.mAudioRecord.read(this.mBuffer, 0, 1920);
        if (i11 > 0) {
            a aVar = this.mAudioCallback;
            if (aVar != null) {
                aVar.mo5153f(this.mBuffer, i11);
            }
            if (this.isVolumeCapture.get()) {
                int iCalcVolume = calcVolume(this.mBuffer, i11);
                this.isVolumeCapture.compareAndSet(true, false);
                a aVar2 = this.mAudioCallback;
                if (aVar2 != null) {
                    aVar2.mo5149a(iCalcVolume);
                }
            }
        }
    }

    public boolean isRecording() {
        return this.isRecording.get();
    }

    @Override // com.chaoxing.aicore.asr.audio.C5674b.c
    public void onTimeReady() {
        this.isVolumeCapture.compareAndSet(false, true);
    }

    public void setAudioCallback(a callback) {
        this.mAudioCallback = callback;
    }

    public void stop() throws IllegalStateException {
        if (this.isRecording.compareAndSet(true, false)) {
            AudioRecord audioRecord = this.mAudioRecord;
            if (audioRecord != null) {
                try {
                    audioRecord.stop();
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
                this.mAudioRecord.release();
            }
            this.mVolumeTimer.m18940b();
            this.mAudioRecord = null;
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        while (this.isRecording.get()) {
            try {
                recordData();
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    public boolean start() {
        if (ContextCompat.checkSelfPermission(C0092b.m378f().m385g(), "android.permission.RECORD_AUDIO") != 0) {
            onError(1000, "asr audio no permission", null);
            return false;
        }
        if (this.isRecording.get()) {
            return true;
        }
        try {
            AudioRecord audioRecord = new AudioRecord(1, 16000, 16, 2, 1920);
            this.mAudioRecord = audioRecord;
            audioRecord.startRecording();
            this.isRecording.compareAndSet(false, true);
            new Thread(this).start();
            this.mVolumeTimer.m18943e(0, 200);
            return true;
        } catch (Throwable th2) {
            onError(1001, "asr audio init err", th2);
            return false;
        }
    }
}
