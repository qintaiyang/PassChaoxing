package com.iflytek.cloud.record;

import com.iflytek.cloud.SpeechError;
import com.iflytek.cloud.msc.util.log.DebugLog;
import com.iflytek.cloud.record.PcmRecorder;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class z895z extends PcmRecorder {

    /* renamed from: n */
    private int f106072n;

    /* renamed from: o */
    private boolean f106073o;

    /* renamed from: p */
    private int f106074p;

    /* renamed from: q */
    private final short f106075q;

    /* renamed from: r */
    private PcmRecorder.PcmRecordListener f106076r;

    /* renamed from: s */
    private String f106077s;

    @Override // com.iflytek.cloud.record.PcmRecorder
    public void stopRecord(boolean z11) {
        this.f106073o = true;
    }

    /* renamed from: b */
    private void m113310b() {
        PcmRecorder.PcmRecordListener pcmRecordListener;
        if (this.f106077s != null && new File(this.f106077s).exists() && (pcmRecordListener = this.f106076r) != null) {
            pcmRecordListener.onRecordReleased();
            this.f106076r = null;
        }
        DebugLog.LogD("release record over");
    }

    @Override // com.iflytek.cloud.record.PcmRecorder
    /* renamed from: a */
    public void mo113309a(short s11, int i11, int i12) throws SpeechError {
        this.f106072n = Math.min(((((i11 * 100) / 1000) * s11) * 16) / 8, 2560);
        if (this.f106077s == null || !new File(this.f106077s).exists()) {
            throw new SpeechError(20006);
        }
    }

    @Override // com.iflytek.cloud.record.PcmRecorder, java.lang.Thread, java.lang.Runnable
    public void run() throws InterruptedException, IOException {
        try {
            mo113309a((short) 1, this.f106074p, 0);
            PcmRecorder.PcmRecordListener pcmRecordListener = this.f106076r;
            if (pcmRecordListener != null) {
                pcmRecordListener.onRecordStarted(true);
            }
            FileInputStream fileInputStream = new FileInputStream(new File(this.f106077s));
            byte[] bArr = new byte[this.f106072n];
            while (true) {
                if (this.f106073o) {
                    break;
                }
                int i11 = fileInputStream.read(bArr);
                if (i11 < 0) {
                    this.f106073o = true;
                    break;
                }
                PcmRecorder.PcmRecordListener pcmRecordListener2 = this.f106076r;
                if (pcmRecordListener2 != null) {
                    pcmRecordListener2.onRecordBuffer(bArr, 0, i11);
                }
                Thread.sleep(5L);
            }
            fileInputStream.close();
        } catch (Exception e11) {
            DebugLog.LogE(e11);
            PcmRecorder.PcmRecordListener pcmRecordListener3 = this.f106076r;
            if (pcmRecordListener3 != null) {
                pcmRecordListener3.onError(new SpeechError(20006));
            }
        }
        m113310b();
    }

    @Override // com.iflytek.cloud.record.PcmRecorder
    public void startRecording(PcmRecorder.PcmRecordListener pcmRecordListener) throws SpeechError {
        this.f106076r = pcmRecordListener;
        setPriority(10);
        start();
    }

    public z895z(int i11, int i12, int i13, String str, int i14) {
        super(i11, i12, i13, i14);
        this.f106072n = 0;
        this.f106073o = false;
        this.f106075q = (short) 16;
        this.f106076r = null;
        this.f106074p = i11;
        this.f106077s = str;
    }

    @Override // com.iflytek.cloud.record.PcmRecorder
    public void finalize() throws Throwable {
        m113310b();
        super.finalize();
    }
}
