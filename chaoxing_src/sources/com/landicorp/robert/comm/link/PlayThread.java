package com.landicorp.robert.comm.link;

import android.media.AudioTrack;
import android.os.Handler;
import android.os.Process;
import android.util.Log;
import com.ksyun.media.streamer.kit.StreamerConstants;
import com.landicorp.robert.comm.control.Logger;
import com.landicorp.robert.comm.encode.Encode;
import com.landicorp.robert.comm.setting.CSetting;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class PlayThread extends Thread {
    public static final String LOG_FILENAME = "I-PlayThread.txt";
    private static final float MUTE_TIME = 0.1f;
    public static final int TAG_NONE = -1;
    protected Encode encode;
    protected Handler mRoutineHandler;
    protected float m_leftVolumn;
    protected float m_maxVolumn;
    protected int m_playBaudRate;
    protected int m_playBufRate;
    protected float m_rightVolumn;
    protected int m_sampleRate;
    protected AudioTrack audioTrack = null;
    protected int playBufSize = 0;
    protected boolean bExit = false;
    protected SyncQueue<PlayData> playQueue = new SyncQueue<>();
    protected float m_minVolumn = AudioTrack.getMinVolume();
    protected short[] mMuteData = null;
    protected boolean bSuspend = true;
    protected Object lockObject = new Object();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class PlayData {
        public short[] data;
        public int tag1 = -1;
        public int tag2 = -1;
        public boolean bCallBack = false;

        public PlayData(short[] sArr) {
            this.data = sArr;
        }
    }

    public void Play(byte[] bArr) {
        this.playQueue.increase(new PlayData(EncodeData(bArr)));
    }

    public int PlayTime(byte[] bArr) {
        int iLengthOfEncodeData;
        if (bArr == null || this.m_sampleRate <= 0 || (iLengthOfEncodeData = lengthOfEncodeData(bArr)) <= 0) {
            return 0;
        }
        return (int) ((iLengthOfEncodeData / this.m_sampleRate) * 1000.0d);
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        short[] sArr;
        boolean z11;
        int i11;
        int i12;
        synchronized (this) {
            super.run();
            try {
                try {
                    init();
                    int i13 = this.m_playBufRate * this.playBufSize;
                    while (true) {
                        if (this.bSuspend) {
                            stopAudioTrack();
                            try {
                                wait();
                            } catch (InterruptedException unused) {
                            }
                            startForAudioTrack();
                        }
                        if (this.bExit) {
                            break;
                        }
                        PlayData playData = getPlayData();
                        if (playData != null) {
                            sArr = playData.data;
                            i11 = playData.tag1;
                            i12 = playData.tag2;
                            z11 = playData.bCallBack;
                            Logger.shareInstance().writeLog(LOG_FILENAME, "Play data...");
                        } else {
                            sArr = this.mMuteData;
                            z11 = false;
                            i11 = -1;
                            i12 = -1;
                        }
                        if (sArr != null && sArr.length > 0) {
                            int length = sArr.length;
                            int i14 = 0;
                            do {
                                int iWrite = this.audioTrack.write(sArr, i14, length > i13 ? i13 : length);
                                if (iWrite <= 0) {
                                    break;
                                }
                                length -= iWrite;
                                i14 += iWrite;
                            } while (length > 0);
                            if (length <= 0) {
                                Handler handler = this.mRoutineHandler;
                                if (handler != null && z11) {
                                    handler.obtainMessage(0, i11, i12, sArr).sendToTarget();
                                }
                            } else {
                                releaseAudioTrack();
                                tryForStartAudioTrack();
                                Handler handler2 = this.mRoutineHandler;
                                if (handler2 != null && z11) {
                                    handler2.obtainMessage(-1, i11, i12, sArr).sendToTarget();
                                }
                            }
                        }
                    }
                } catch (Exception e11) {
                    Log.e("PlayThread", "PlayThread-Exception...");
                    e11.printStackTrace();
                }
            } finally {
                release();
            }
        }
    }

    @Override // java.lang.Thread
    public synchronized void start() {
        this.bExit = false;
        this.bSuspend = true;
        super.start();
    }

    public short[] EncodeMuteData(int i11) {
        short[] sArr = new short[i11];
        this.encode.EncodeMuteStream(sArr, 0, i11);
        return sArr;
    }

    public void Flush() throws InterruptedException {
        if (this.bSuspend || this.bExit) {
            return;
        }
        while (this.playQueue.getCurrentCount() > 0) {
            SuspendPlay();
            ResumePlay();
            try {
                Thread.sleep(10L);
            } catch (InterruptedException e11) {
                e11.printStackTrace();
            }
        }
    }

    public void Reset() {
        SyncQueue<PlayData> syncQueue = this.playQueue;
        if (syncQueue != null) {
            syncQueue.clear();
        }
    }

    public boolean ResumePlay() {
        synchronized (this.lockObject) {
            if (this.bSuspend) {
                synchronized (this) {
                    try {
                        if (!tryForStartAudioTrack()) {
                            Handler handler = this.mRoutineHandler;
                            if (handler != null) {
                                handler.obtainMessage(-4, 0, 0, null).sendToTarget();
                            }
                            return false;
                        }
                        this.bSuspend = false;
                        notify();
                    } finally {
                    }
                }
            }
            return true;
        }
    }

    public void SetSoftMute() {
        float f11 = this.m_minVolumn;
        SetSoftVolumn(f11, f11);
    }

    public void SetSoftPower() {
        float f11 = this.m_maxVolumn;
        SetSoftVolumn(f11, f11);
    }

    public void SetSoftVolumn(float f11, float f12) {
        AudioTrack audioTrack;
        synchronized (this.lockObject) {
            try {
                this.m_leftVolumn = f11;
                this.m_rightVolumn = f12;
                audioTrack = this.audioTrack;
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            if (audioTrack != null) {
                audioTrack.setStereoVolume(f11, f12);
            }
        }
    }

    public boolean SuspendPlay() {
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

    public PlayData getPlayData() {
        if (this.playQueue.getCurrentCount() > 0) {
            return this.playQueue.decrease(1L);
        }
        return null;
    }

    public void init() throws SecurityException, IllegalArgumentException {
        Process.setThreadPriority(-16);
        int i11 = this.m_playBufRate * this.playBufSize;
        if (i11 == 0) {
            throw new IllegalArgumentException("Arguments Error: PlayThread init() EncodeMuteData throw Exception");
        }
        short[] sArrEncodeMuteData = EncodeMuteData(i11);
        this.mMuteData = sArrEncodeMuteData;
        Play(sArrEncodeMuteData);
    }

    public boolean initForAudioTrack() {
        try {
            this.playBufSize = AudioTrack.getMinBufferSize(this.m_sampleRate, 4, 2);
            AudioTrack audioTrack = new AudioTrack(3, this.m_sampleRate, 4, 2, this.m_playBufRate * this.playBufSize, 1);
            this.audioTrack = audioTrack;
            return 1 == audioTrack.getState();
        } catch (Exception e11) {
            Log.e("PlayThread", "PlayThread : initForAudioTrack exception...");
            e11.printStackTrace();
            return false;
        }
    }

    public int lengthOfEncodeData(byte[] bArr) {
        return this.encode.LengthOfEncodeData(bArr) + lengthOfMuteData();
    }

    public int lengthOfMuteData() {
        return (int) (this.m_sampleRate * 0.1f);
    }

    public void releaseAudioTrack() throws IllegalStateException {
        try {
            AudioTrack audioTrack = this.audioTrack;
            if (audioTrack != null) {
                if (audioTrack.getPlayState() != 1) {
                    this.audioTrack.stop();
                }
                this.audioTrack.release();
                this.audioTrack = null;
            }
        } catch (Exception e11) {
            Log.e("PlayThread", "PlayThread : releaseAudioTrack exception...");
            e11.printStackTrace();
        }
    }

    public boolean startForAudioTrack() throws IllegalStateException {
        try {
            AudioTrack audioTrack = this.audioTrack;
            if (audioTrack == null || 1 != audioTrack.getState()) {
                return false;
            }
            this.audioTrack.play();
            if (this.audioTrack.getPlayState() != 3) {
                return false;
            }
            if (this.audioTrack.setStereoVolume(AudioTrack.getMaxVolume(), AudioTrack.getMaxVolume()) != 0) {
                Log.e("AudioTrack", "setStereoVolume fail...");
            }
            return true;
        } catch (IllegalStateException e11) {
            Log.e("PlayThread", "audioTrack play() fail...throw exception(1)");
            e11.printStackTrace();
            return false;
        }
    }

    public void stopAudioTrack() throws IllegalStateException {
        try {
            AudioTrack audioTrack = this.audioTrack;
            if (audioTrack == null || audioTrack.getPlayState() == 1) {
                return;
            }
            try {
                this.audioTrack.stop();
            } catch (IllegalStateException e11) {
                e11.printStackTrace();
            }
        } catch (Exception e12) {
            e12.printStackTrace();
        }
    }

    public PlayThread(CSetting cSetting) {
        this.m_sampleRate = StreamerConstants.DEFAULT_AUDIO_SAMPLE_RATE;
        this.m_playBufRate = 2;
        this.m_playBaudRate = 3675;
        this.m_leftVolumn = AudioTrack.getMaxVolume();
        this.m_rightVolumn = AudioTrack.getMaxVolume();
        this.m_maxVolumn = AudioTrack.getMaxVolume();
        this.encode = null;
        this.mRoutineHandler = null;
        this.m_sampleRate = cSetting.getPlaySampleRate();
        this.m_playBaudRate = cSetting.getPlayBaudRate();
        this.m_playBufRate = cSetting.getPlayBufRate();
        this.m_leftVolumn = cSetting.getPlayVolume();
        this.m_rightVolumn = cSetting.getPlayVolume();
        this.m_maxVolumn = cSetting.getPlayVolume();
        this.encode = cSetting.getEncode();
        this.mRoutineHandler = cSetting.getRoutineHandler();
        initForAudioTrack();
    }

    public short[] EncodeData(byte[] bArr) {
        short[] sArr = new short[lengthOfEncodeData(bArr)];
        this.encode.EncodeData(sArr, this.encode.EncodeMuteStream(sArr, 0, lengthOfMuteData()), bArr, bArr.length);
        Logger.shareInstance().writeLog("playQueue.pcm", sArr);
        return sArr;
    }

    public void Play(short[] sArr) {
        this.playQueue.increase(new PlayData(sArr));
    }

    public void PlayMuteStream(int i11) {
        this.playQueue.increase(new PlayData(EncodeMuteData(i11)));
    }

    public void Stop() {
        SuspendPlay();
        this.bExit = true;
        interrupt();
        synchronized (this) {
        }
    }

    public void finalize() throws Throwable {
        super.finalize();
    }

    public void release() throws IllegalStateException {
        releaseAudioTrack();
        SyncQueue<PlayData> syncQueue = this.playQueue;
        if (syncQueue != null) {
            syncQueue.clear();
        }
    }

    public boolean tryForStartAudioTrack() throws IllegalStateException {
        if (!startForAudioTrack()) {
            releaseAudioTrack();
            initForAudioTrack();
            return startForAudioTrack();
        }
        return true;
    }

    public void Play(byte[] bArr, int i11, int i12) throws IllegalArgumentException {
        PlayData playData = new PlayData(EncodeData(bArr));
        playData.tag1 = i11;
        playData.tag2 = i12;
        playData.bCallBack = true;
        this.playQueue.increase(playData);
    }

    public int PlayTime(short[] sArr) {
        int i11;
        if (sArr == null || (i11 = this.m_sampleRate) <= 0) {
            return 0;
        }
        return (int) ((sArr.length / i11) * 1000.0d);
    }

    public void Play(short[] sArr, int i11, int i12) throws IllegalArgumentException {
        PlayData playData = new PlayData(sArr);
        playData.tag1 = i11;
        playData.tag2 = i12;
        playData.bCallBack = true;
        this.playQueue.increase(playData);
    }
}
