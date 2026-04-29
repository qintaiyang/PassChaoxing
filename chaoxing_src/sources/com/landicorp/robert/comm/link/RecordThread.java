package com.landicorp.robert.comm.link;

import android.media.AudioRecord;
import android.os.Handler;
import android.os.Process;
import com.ksyun.media.streamer.kit.StreamerConstants;
import com.landicorp.robert.comm.control.Logger;
import com.landicorp.robert.comm.setting.CSetting;
import java.util.Date;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class RecordThread extends Thread {
    public static final String LOG_FILENAME = "I-RecordThread.txt";
    protected int audioSource;
    protected Handler mRoutineHandler;
    protected int m_recordBufRate;
    protected int m_sampleRate;
    protected int recordBufSize = 0;
    protected AudioRecord audioRecord = null;
    protected int readSize = 0;
    protected SyncQueue<short[]> recordQueue = new SyncQueue<>();
    protected boolean bExit = false;
    protected boolean bSuspend = true;
    protected long blockTimeout = 3000;
    protected Object audioLockObject = new Object();
    protected Object lockObject = new Object();

    /* JADX WARN: Removed duplicated region for block: B:26:0x002d A[Catch: all -> 0x0016, Exception -> 0x0018, TRY_ENTER, TryCatch #2 {Exception -> 0x0018, blocks: (B:4:0x0004, B:5:0x0007, B:7:0x000b, B:9:0x0012, B:15:0x001a, B:17:0x001e, B:20:0x0023, B:26:0x002d, B:27:0x0033, B:33:0x0042, B:36:0x0048, B:37:0x004e, B:39:0x0052, B:41:0x0056, B:43:0x005a, B:44:0x0062), top: B:54:0x0004, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0027 A[EDGE_INSN: B:61:0x0027->B:22:0x0027 BREAK  A[LOOP:0: B:5:0x0007->B:65:0x0007], SYNTHETIC] */
    @Override // java.lang.Thread, java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() {
        int i11;
        synchronized (this) {
            super.run();
            try {
                try {
                    init();
                    while (true) {
                        if (this.bSuspend) {
                            stopAudioRecord();
                            SyncQueue<short[]> syncQueue = this.recordQueue;
                            if (syncQueue != null) {
                                syncQueue.clear();
                            }
                            try {
                                wait();
                            } catch (InterruptedException unused) {
                                if (this.bExit) {
                                    break;
                                }
                            }
                            if (!this.bExit) {
                                break;
                            }
                            int i12 = this.readSize;
                            short[] sArr = new short[i12];
                            int i13 = 0;
                            do {
                                i11 = this.audioRecord.read(sArr, i13, i12);
                                if (i11 == -3 || i11 == -2 || i11 == 0) {
                                    break;
                                }
                                i12 -= i11;
                                i13 += i11;
                            } while (i12 > 0);
                            if (i11 > 0) {
                                this.recordQueue.increase(sArr);
                            } else if (!this.bSuspend && !this.bExit) {
                                Handler handler = this.mRoutineHandler;
                                if (handler != null) {
                                    handler.obtainMessage(-3, 0, 0, null).sendToTarget();
                                }
                                releaseAudioRecord();
                                tryForStartAudioRecord();
                            }
                        } else if (!this.bExit) {
                        }
                    }
                } finally {
                    release();
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    @Override // java.lang.Thread
    public synchronized void start() {
        this.bExit = false;
        this.bSuspend = true;
        super.start();
    }

    public short[] GetDataFromRecordQueue() {
        return this.recordQueue.decrease();
    }

    public boolean ResumeRecord() {
        synchronized (this.lockObject) {
            if (this.bSuspend) {
                synchronized (this) {
                    if (!blockForStartAudioRecord(this.blockTimeout)) {
                        Handler handler = this.mRoutineHandler;
                        if (handler != null) {
                            handler.obtainMessage(-2, 0, 0, null).sendToTarget();
                        }
                        return false;
                    }
                    this.bSuspend = false;
                    notify();
                    try {
                        Thread.sleep(100L);
                    } catch (InterruptedException unused) {
                    }
                }
            }
            return true;
        }
    }

    public boolean SuspendRecord() {
        synchronized (this.lockObject) {
            try {
                if (!this.bSuspend) {
                    this.bSuspend = true;
                }
                synchronized (this) {
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return true;
    }

    public void init() throws SecurityException, IllegalArgumentException {
        Process.setThreadPriority(-16);
        initForAudioRecord();
    }

    public void initForAudioRecord() {
        try {
            int minBufferSize = AudioRecord.getMinBufferSize(this.m_sampleRate, 16, 2);
            this.recordBufSize = minBufferSize;
            this.readSize = minBufferSize;
            this.audioRecord = new AudioRecord(this.audioSource, this.m_sampleRate, 16, 2, this.m_recordBufRate * this.recordBufSize);
        } catch (Exception e11) {
            Logger.shareInstance().writeLog(LOG_FILENAME, "RecordThread : initForAudioRecord exception :" + e11.toString());
            e11.printStackTrace();
        }
    }

    public void releaseAudioRecord() {
        synchronized (this.audioLockObject) {
            try {
            } catch (Exception e11) {
                Logger.shareInstance().writeLog(LOG_FILENAME, "RecordThread : releaseAudioRecord exception:" + e11.toString());
                e11.printStackTrace();
            }
            if (this.audioRecord != null) {
                stopAudioRecord();
                this.audioRecord.release();
                this.audioRecord = null;
            }
        }
    }

    public void reset() {
        SyncQueue<short[]> syncQueue = this.recordQueue;
        if (syncQueue != null) {
            syncQueue.clear();
        }
    }

    public boolean startForAudioRecord() throws IllegalStateException {
        try {
            AudioRecord audioRecord = this.audioRecord;
            if (audioRecord == null) {
                return false;
            }
            if (audioRecord.getRecordingState() == 3) {
                return true;
            }
            try {
                if (this.audioRecord.getState() != 1) {
                    return false;
                }
                this.audioRecord.startRecording();
                return this.audioRecord.getRecordingState() == 3;
            } catch (IllegalStateException e11) {
                Logger.shareInstance().writeLog(LOG_FILENAME, "startForAudioRecord start Exception:" + e11.toString());
                e11.printStackTrace();
                return false;
            }
        } catch (Exception e12) {
            Logger.shareInstance().writeLog(LOG_FILENAME, "RecordThread : startForAudioRecord exception :" + e12.toString());
            e12.printStackTrace();
            return false;
        }
    }

    public void stopAudioRecord() throws IllegalStateException {
        try {
            AudioRecord audioRecord = this.audioRecord;
            if (audioRecord == null || audioRecord.getState() == 1) {
                return;
            }
            try {
                this.audioRecord.stop();
            } catch (IllegalStateException e11) {
                Logger.shareInstance().writeLog(LOG_FILENAME, "audioRecord stop fail,state is wrong :" + e11.toString());
                e11.printStackTrace();
            }
        } catch (Exception e12) {
            Logger.shareInstance().writeLog(LOG_FILENAME, "RecordThread : stopAudioRecord exception :" + e12.toString());
            e12.printStackTrace();
        }
    }

    public RecordThread(CSetting cSetting) {
        this.m_sampleRate = StreamerConstants.DEFAULT_AUDIO_SAMPLE_RATE;
        this.m_recordBufRate = 4;
        this.mRoutineHandler = null;
        this.audioSource = 1;
        this.m_sampleRate = cSetting.getRecordSampleRate();
        this.m_recordBufRate = cSetting.getRecordBufRate();
        this.mRoutineHandler = cSetting.getRoutineHandler();
        this.audioSource = checkAudioSource(cSetting.getRecordSource());
    }

    public void Stop() {
        SuspendRecord();
        this.bExit = true;
        interrupt();
        synchronized (this) {
        }
    }

    public boolean blockForStartAudioRecord(long j11) {
        if (startForAudioRecord()) {
            return true;
        }
        releaseAudioRecord();
        Date date = new Date();
        do {
            releaseAudioRecord();
            initForAudioRecord();
            if (startForAudioRecord()) {
                return true;
            }
            if (new Date().getTime() - date.getTime() >= j11) {
                Logger.shareInstance().writeLog(LOG_FILENAME, "blockForStartAudioRecord Timeout :" + j11);
                return false;
            }
        } while (!this.bExit);
        return false;
    }

    public int checkAudioSource(int i11) {
        switch (i11) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                return i11;
            default:
                return 1;
        }
    }

    public void finalize() throws Throwable {
        super.finalize();
    }

    public void release() {
        releaseAudioRecord();
        SyncQueue<short[]> syncQueue = this.recordQueue;
        if (syncQueue != null) {
            syncQueue.clear();
        }
    }

    public boolean tryForStartAudioRecord() {
        if (!startForAudioRecord()) {
            releaseAudioRecord();
            initForAudioRecord();
            return startForAudioRecord();
        }
        return true;
    }
}
