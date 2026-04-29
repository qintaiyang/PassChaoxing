package com.iflytek.cloud.record;

import android.media.AudioRecord;
import com.iflytek.cloud.ErrorCode;
import com.iflytek.cloud.SpeechError;
import com.iflytek.cloud.msc.util.log.DebugLog;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class PcmRecorder extends Thread {
    public static final int RATE16K = 16000;
    public static final int READ_INTERVAL40MS = 40;

    /* renamed from: a */
    private final short f106059a;

    /* renamed from: b */
    private byte[] f106060b;

    /* renamed from: c */
    private AudioRecord f106061c;

    /* renamed from: d */
    private PcmRecordListener f106062d;

    /* renamed from: e */
    private PcmRecordListener f106063e;

    /* renamed from: f */
    private volatile boolean f106064f;

    /* renamed from: g */
    private double f106065g;

    /* renamed from: h */
    private double f106066h;

    /* renamed from: i */
    private int f106067i;

    /* renamed from: j */
    private int f106068j;

    /* renamed from: k */
    private int f106069k;

    /* renamed from: l */
    private int f106070l;

    /* renamed from: m */
    private int f106071m;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface PcmRecordListener {
        void onError(SpeechError speechError);

        void onRecordBuffer(byte[] bArr, int i11, int i12);

        void onRecordReleased();

        void onRecordStarted(boolean z11);
    }

    public PcmRecorder(int i11, int i12, int i13) {
        this(i11, i12, 1, i13);
    }

    /* renamed from: b */
    private void m113308b() {
        synchronized (this) {
            try {
                try {
                    if (this.f106061c != null) {
                        DebugLog.LogD("release record begin");
                        this.f106061c.release();
                        this.f106061c = null;
                        PcmRecordListener pcmRecordListener = this.f106063e;
                        if (pcmRecordListener != null) {
                            pcmRecordListener.onRecordReleased();
                            this.f106063e = null;
                        }
                        DebugLog.LogD("release record over");
                    }
                } catch (Exception e11) {
                    DebugLog.LogE(e11.toString());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: a */
    public void mo113309a(short s11, int i11, int i12) throws SpeechError {
        if (this.f106061c != null) {
            DebugLog.LogD("[initRecord] recoder release first");
            m113308b();
        }
        int i13 = (i12 * i11) / 1000;
        int i14 = ((i13 * 64) * s11) / 8;
        int i15 = s11 == 1 ? 2 : 3;
        int minBufferSize = AudioRecord.getMinBufferSize(i11, i15, 2);
        int i16 = i14 < minBufferSize ? minBufferSize : i14;
        this.f106061c = new AudioRecord(this.f106070l, i11, i15, 2, i16);
        this.f106060b = new byte[((s11 * i13) * 16) / 8];
        DebugLog.LogD("\nSampleRate:" + i11 + "\nChannel:" + i15 + "\nFormat:2\nFramePeriod:" + i13 + "\nBufferSize:" + i16 + "\nMinBufferSize:" + minBufferSize + "\nActualBufferSize:" + this.f106060b.length + "\n");
        if (this.f106061c.getState() == 1) {
            return;
        }
        DebugLog.LogD("create AudioRecord error");
        throw new SpeechError(20006);
    }

    public void stopRecord(boolean z11) {
        this.f106064f = true;
        if (this.f106063e == null) {
            this.f106063e = this.f106062d;
        }
        this.f106062d = null;
        if (z11) {
            synchronized (this) {
                try {
                    DebugLog.LogD("stopRecord...release");
                    AudioRecord audioRecord = this.f106061c;
                    if (audioRecord != null) {
                        if (3 == audioRecord.getRecordingState() && 1 == this.f106061c.getState()) {
                            DebugLog.LogD("stopRecord releaseRecording ing...");
                            this.f106061c.release();
                            DebugLog.LogD("stopRecord releaseRecording end...");
                            this.f106061c = null;
                        }
                        PcmRecordListener pcmRecordListener = this.f106063e;
                        if (pcmRecordListener != null) {
                            pcmRecordListener.onRecordReleased();
                            this.f106063e = null;
                        }
                    }
                } catch (Exception e11) {
                    DebugLog.LogE(e11.toString());
                } finally {
                }
            }
        }
        DebugLog.LogD("stop record");
    }

    public PcmRecorder(int i11, int i12, int i13, int i14) {
        this.f106059a = (short) 16;
        this.f106060b = null;
        this.f106061c = null;
        this.f106062d = null;
        this.f106063e = null;
        this.f106064f = false;
        this.f106065g = 0.0d;
        this.f106066h = 0.0d;
        this.f106069k = 40;
        this.f106071m = 1000;
        this.f106070l = i13;
        this.f106067i = i11;
        this.f106068j = i12;
        if (i12 < 40 || i12 > 100) {
            this.f106068j = 40;
        }
        this.f106069k = 10;
        this.f106071m = i14;
    }

    public void finalize() throws Throwable {
        DebugLog.LogD("[finalize] release recoder");
        m113308b();
        super.finalize();
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() throws IllegalStateException, InterruptedException, SpeechError {
        try {
            boolean z11 = true;
            if (!this.f106064f) {
                try {
                    mo113309a((short) 1, this.f106067i, this.f106068j);
                } catch (Exception unused) {
                    Thread.sleep(40L);
                    throw new SpeechError(20006);
                }
            }
            int i11 = 0;
            while (!this.f106064f) {
                try {
                    this.f106061c.startRecording();
                    if (this.f106061c.getRecordingState() == 3) {
                        break;
                    }
                    DebugLog.LogE("recorder state is not recoding");
                    throw new SpeechError(20006);
                } catch (Exception unused2) {
                    i11++;
                    if (i11 >= 10) {
                        DebugLog.LogE("recoder start failed");
                        throw new SpeechError(20006);
                    }
                    Thread.sleep(40L);
                }
            }
            PcmRecordListener pcmRecordListener = this.f106062d;
            if (pcmRecordListener != null) {
                pcmRecordListener.onRecordStarted(true);
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            while (!this.f106064f) {
                int iM113307a = m113307a();
                if (z11) {
                    this.f106065g += iM113307a;
                    double d11 = this.f106066h;
                    byte[] bArr = this.f106060b;
                    this.f106066h = d11 + m113306a(bArr, bArr.length);
                    if (System.currentTimeMillis() - jCurrentTimeMillis >= this.f106071m) {
                        if (this.f106065g == 0.0d || this.f106066h == 0.0d) {
                            DebugLog.LogE("cannot get record permission, get invalid audio data.");
                            throw new SpeechError(ErrorCode.ERROR_AUDIO_RECORD_TOO_SHORT);
                        }
                        z11 = false;
                    }
                }
                if (this.f106060b.length > iM113307a) {
                    DebugLog.LogI("current record read size is less than buffer size: " + iM113307a);
                    Thread.sleep((long) this.f106069k);
                }
            }
        } catch (Exception e11) {
            DebugLog.LogE(e11);
            if (this.f106062d != null) {
                this.f106062d.onError(e11 instanceof SpeechError ? (SpeechError) e11 : new SpeechError(20006));
            }
        }
        m113308b();
    }

    public void startRecording(PcmRecordListener pcmRecordListener) throws SpeechError {
        this.f106062d = pcmRecordListener;
        setPriority(10);
        start();
    }

    /* renamed from: a */
    private int m113307a() throws SpeechError {
        PcmRecordListener pcmRecordListener;
        AudioRecord audioRecord = this.f106061c;
        if (audioRecord == null || this.f106062d == null) {
            return 0;
        }
        byte[] bArr = this.f106060b;
        int i11 = audioRecord.read(bArr, 0, bArr.length);
        if (i11 > 0 && (pcmRecordListener = this.f106062d) != null) {
            pcmRecordListener.onRecordBuffer(this.f106060b, 0, i11);
            return i11;
        }
        if (i11 >= 0) {
            return i11;
        }
        DebugLog.LogE("Record read data error: " + i11);
        throw new SpeechError(20006);
    }

    /* renamed from: a */
    private double m113306a(byte[] bArr, int i11) {
        double dPow = 0.0d;
        if (bArr == null || i11 <= 0) {
            return 0.0d;
        }
        double d11 = 0.0d;
        for (byte b11 : bArr) {
            d11 += b11;
        }
        double length = d11 / bArr.length;
        for (byte b12 : bArr) {
            dPow += Math.pow(b12 - length, 2.0d);
        }
        return Math.sqrt(dPow / (bArr.length - 1));
    }
}
