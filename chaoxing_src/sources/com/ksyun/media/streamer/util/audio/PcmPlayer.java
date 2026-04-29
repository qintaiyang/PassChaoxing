package com.ksyun.media.streamer.util.audio;

import android.media.AudioTrack;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.util.Log;
import com.ksyun.media.streamer.kit.StreamerConstants;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.nio.ByteBuffer;
import java.nio.ShortBuffer;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class PcmPlayer {
    private static final int CMD_RELEASE = 4;
    private static final int CMD_STOP = 3;
    private static final int QUEUE_SIZE = 4;
    public static final String TAG = "PcmPlayer";
    private static final boolean VERBOSE = true;
    private BlockingQueue<short[]> mAudioQueue;
    private AudioTrack mAudioTrack;
    private int mChannel;
    private Handler mHandler;
    private HandlerThread mHandlerThread;
    private int mSampleFormat;
    private int mSampleRate;

    public PcmPlayer() {
        this.mSampleRate = StreamerConstants.DEFAULT_AUDIO_SAMPLE_RATE;
        this.mChannel = 4;
        this.mSampleFormat = 2;
        init();
    }

    public void play(short[] sArr, int i11, int i12) {
        short[] pcmCache;
        if (sArr == null || sArr.length < i11 + i12 || (pcmCache = getPcmCache(i12)) == null) {
            return;
        }
        System.arraycopy(sArr, i11, pcmCache, 0, i12);
        playInternal(pcmCache, 0, i12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doStop() throws IllegalStateException {
        AudioTrack audioTrack = this.mAudioTrack;
        if (audioTrack != null) {
            audioTrack.pause();
            this.mAudioTrack.flush();
            this.mAudioTrack.stop();
            this.mAudioTrack.release();
            this.mAudioTrack = null;
        }
    }

    private short[] getPcmCache(int i11) {
        short[] sArrPoll = this.mAudioQueue.poll();
        if (sArrPoll == null) {
            Log.w(TAG, "Dropped " + (i11 * 2) + " bytes pcm data");
            return null;
        }
        int length = sArrPoll.length;
        while (length < i11) {
            length *= 2;
        }
        if (sArrPoll.length >= length) {
            return sArrPoll;
        }
        Log.d(TAG, "realloc pcm size from " + sArrPoll.length + " to " + length);
        return new short[length];
    }

    private void initThread() {
        HandlerThread handlerThread = new HandlerThread("pcm_player_thread");
        this.mHandlerThread = handlerThread;
        handlerThread.start();
        this.mHandler = new Handler(this.mHandlerThread.getLooper()) { // from class: com.ksyun.media.streamer.util.audio.PcmPlayer.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // android.os.Handler
            public void handleMessage(Message message) throws IllegalStateException {
                NBSRunnableInstrumentation.preRunMethod(this);
                int i11 = message.what;
                if (i11 == 3) {
                    PcmPlayer.this.doStop();
                } else if (i11 == 4) {
                    PcmPlayer.this.mHandlerThread.quit();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        };
    }

    private void playInternal(final short[] sArr, final int i11, final int i12) {
        this.mHandler.post(new Runnable() { // from class: com.ksyun.media.streamer.util.audio.PcmPlayer.2
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() throws IllegalStateException {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (PcmPlayer.this.mAudioTrack == null) {
                    int minBufferSize = AudioTrack.getMinBufferSize(PcmPlayer.this.mSampleRate, PcmPlayer.this.mChannel, PcmPlayer.this.mSampleFormat);
                    PcmPlayer.this.mAudioTrack = new AudioTrack(3, PcmPlayer.this.mSampleRate, PcmPlayer.this.mChannel, PcmPlayer.this.mSampleFormat, minBufferSize, 1);
                    PcmPlayer.this.mAudioTrack.play();
                }
                PcmPlayer.this.mAudioTrack.write(sArr, i11, i12);
                PcmPlayer.this.mAudioQueue.offer(sArr);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void release() throws InterruptedException {
        if (this.mHandlerThread != null) {
            stop();
            this.mHandler.sendEmptyMessage(4);
            try {
                this.mHandlerThread.join();
            } catch (InterruptedException unused) {
                Log.d(TAG, "Pcm Player Thread Interrupted!");
            }
            this.mHandlerThread = null;
            this.mHandler = null;
        }
        this.mAudioQueue.clear();
    }

    public void stop() {
        this.mHandler.removeCallbacksAndMessages(null);
        this.mHandler.sendEmptyMessage(3);
    }

    private void init() {
        initThread();
        this.mAudioQueue = new ArrayBlockingQueue(4);
        for (int i11 = 0; i11 < 4; i11++) {
            this.mAudioQueue.offer(new short[2048]);
        }
    }

    public void play(short[] sArr) {
        play(sArr, 0, sArr.length);
    }

    public PcmPlayer(int i11, int i12, int i13) {
        this.mSampleRate = i11;
        this.mChannel = i12;
        this.mSampleFormat = i13;
        init();
    }

    public void play(ByteBuffer byteBuffer) {
        int iLimit;
        short[] pcmCache;
        if (byteBuffer == null || (pcmCache = getPcmCache((iLimit = byteBuffer.limit() / 2))) == null) {
            return;
        }
        ShortBuffer shortBufferAsShortBuffer = byteBuffer.asShortBuffer();
        shortBufferAsShortBuffer.limit(iLimit);
        shortBufferAsShortBuffer.get(pcmCache, 0, iLimit);
        playInternal(pcmCache, 0, iLimit);
    }
}
