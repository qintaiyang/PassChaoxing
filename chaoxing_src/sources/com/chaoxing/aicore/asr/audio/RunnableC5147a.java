package com.chaoxing.aicore.asr.audio;

import android.media.AudioRecord;
import androidx.core.content.ContextCompat;
import com.chaoxing.aicore.asr.audio.C5148b;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.aicore.asr.audio.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class RunnableC5147a implements Runnable, C5148b.c {
    public static final int AUDIO_FORMAT = 2;
    public static final int BUFFER_SIZE = 1920;
    public static final int CHANNEL = 16;
    public static final int SAMPLE_RATE = 16000;
    public static final int VOLUME_CAPTURE_TIME = 200;
    private a mAudioCallback;
    private AudioRecord mAudioRecord;
    private final C5148b mVolumeTimer;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
    private final AtomicBoolean isRecording = new AtomicBoolean(false);
    private final byte[] mBuffer = new byte[BUFFER_SIZE];
    private final AtomicBoolean isVolumeCapture = new AtomicBoolean(false);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.asr.audio.a$a */
    public interface a {
        /* renamed from: a */
        void mo2188a(int db);

        /* renamed from: f */
        void mo2192f(byte[] data, int length);

        /* renamed from: h */
        void mo2194h(int code, String reason, Throwable tr);
    }

    public RunnableC5147a() {
        C5148b c5148b = new C5148b();
        this.mVolumeTimer = c5148b;
        c5148b.m15682d(this);
    }

    private static int calcVolume(byte[] buffer, int len) {
        int i9 = len / 2;
        ByteBuffer.wrap(buffer, 0, len).order(ByteOrder.LITTLE_ENDIAN).asShortBuffer().get(new short[i9]);
        double d10 = 0.0d;
        for (int i10 = 0; i10 < i9; i10++) {
            double d11 = r1[i10] / 32768.0d;
            d10 += d11 * d11;
        }
        if (d10 == 0.0d) {
            return 0;
        }
        return (int) Math.abs(Math.log10((d10 / i9) / 2.0E-5d) * 20.0d);
    }

    private void onError(int code, String reason, Throwable tr) {
        a aVar = this.mAudioCallback;
        if (aVar != null) {
            aVar.mo2194h(code, reason, tr);
        }
    }

    private void recordData() throws Throwable {
        int i9 = this.mAudioRecord.read(this.mBuffer, 0, BUFFER_SIZE);
        if (i9 > 0) {
            a aVar = this.mAudioCallback;
            if (aVar != null) {
                aVar.mo2192f(this.mBuffer, i9);
            }
            if (this.isVolumeCapture.get()) {
                int iCalcVolume = calcVolume(this.mBuffer, i9);
                this.isVolumeCapture.compareAndSet(true, false);
                a aVar2 = this.mAudioCallback;
                if (aVar2 != null) {
                    aVar2.mo2188a(iCalcVolume);
                }
            }
        }
    }

    public boolean isRecording() {
        return this.isRecording.get();
    }

    @Override // com.chaoxing.aicore.asr.audio.C5148b.c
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
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
                this.mAudioRecord.release();
            }
            this.mVolumeTimer.m15680b();
            this.mAudioRecord = null;
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        while (this.isRecording.get()) {
            try {
                recordData();
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    public boolean start() {
        if (ContextCompat.checkSelfPermission(a5.b.f().g(), "android.permission.RECORD_AUDIO") != 0) {
            onError(1000, "asr audio no permission", null);
            return false;
        }
        if (this.isRecording.get()) {
            return true;
        }
        try {
            AudioRecord audioRecord = new AudioRecord(1, 16000, 16, 2, BUFFER_SIZE);
            this.mAudioRecord = audioRecord;
            audioRecord.startRecording();
            this.isRecording.compareAndSet(false, true);
            new Thread(this).start();
            this.mVolumeTimer.m15683e(0, 200);
            return true;
        } catch (Throwable th) {
            onError(1001, "asr audio init err", th);
            return false;
        }
    }
}
