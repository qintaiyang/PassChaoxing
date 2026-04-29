package org.easydarwin.easyscreenlive.screen_live;

import android.media.AudioRecord;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.media.MediaRecorder;
import android.os.Process;
import android.view.Surface;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.study.account.C24067f;
import com.iflytek.cloud.ErrorCode;
import com.ksyun.media.streamer.encoder.AudioEncodeFormat;
import com.ksyun.media.streamer.kit.StreamerConstants;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.p457uc.crashsdk.export.LogType;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.nio.ByteBuffer;
import org.easydarwin.easyscreenlive.screen_live.base.EasyAudioStreamCallback;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
class AudioStream {
    public static final int[] AUDIO_SAMPLING_RATES = {96000, 88200, 64000, 48000, StreamerConstants.DEFAULT_AUDIO_SAMPLE_RATE, LogType.UNEXP_KNOWN_REASON, ErrorCode.ERROR_TTS_INVALID_PARA, 22050, 16000, ErrorCode.MSP_ERROR_HTTP_BASE, 11025, 8000, 7350, -1, -1, -1};
    private AudioRecord mAudioRecord;
    private EasyAudioStreamCallback mAudioStreamCb;
    private MediaCodec mMediaCodec;
    int mSamplingRateIndex;
    private int mAudioEncCodec = 86018;
    private int mSamplingRate = 8000;
    private int mBitsPerSample = 2;
    private int mChannelNum = 1;
    private int bitRate = 16000;
    private int BUFFER_SIZE = 1600;
    private Thread mThread = null;
    private Thread encodeThread = null;
    String TAG = "AudioStream";
    private boolean stoped = false;
    private boolean mPushAudio = false;
    protected MediaCodec.BufferInfo mBufferInfo = new MediaCodec.BufferInfo();
    protected ByteBuffer[] mBuffers = null;
    protected ByteBuffer mBuffer = null;
    protected int mIndex = -1;

    /* JADX INFO: Access modifiers changed from: private */
    public void addADTStoPacket(byte[] packet, int packetLen) {
        packet[0] = -1;
        packet[1] = -15;
        packet[2] = (byte) ((this.mSamplingRateIndex << 2) + 64);
        packet[3] = (byte) ((packetLen >> 11) + 64);
        packet[4] = (byte) ((packetLen & 2047) >> 3);
        packet[5] = (byte) (((packetLen & 7) << 5) + 31);
        packet[6] = -4;
    }

    private synchronized void startEncode() {
        this.mBuffers = this.mMediaCodec.getOutputBuffers();
        this.mBuffer = null;
        Thread thread = new Thread(new Runnable() { // from class: org.easydarwin.easyscreenlive.screen_live.AudioStream.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() throws IllegalStateException {
                NBSRunnableInstrumentation.preRunMethod(this);
                while (!Thread.interrupted() && !AudioStream.this.stoped) {
                    try {
                        try {
                            AudioStream audioStream = AudioStream.this;
                            if (audioStream.mBuffer == null) {
                                audioStream.mBuffer = ByteBuffer.allocate(BmLocated.HALF_RIGHT_BOTTOM);
                            }
                            while (true) {
                                if (Thread.currentThread().isInterrupted() || AudioStream.this.stoped) {
                                    break;
                                }
                                int iDequeueOutputBuffer = AudioStream.this.mMediaCodec.dequeueOutputBuffer(AudioStream.this.mBufferInfo, C24067f.f90655b);
                                AudioStream audioStream2 = AudioStream.this;
                                audioStream2.mIndex = iDequeueOutputBuffer;
                                if (iDequeueOutputBuffer >= 0) {
                                    if (audioStream2.mBufferInfo.flags != 2) {
                                        audioStream2.mBuffer.clear();
                                        AudioStream.this.mBuffer.position(7);
                                        AudioStream audioStream3 = AudioStream.this;
                                        audioStream3.mBuffers[audioStream3.mIndex].get(audioStream3.mBuffer.array(), 7, AudioStream.this.mBufferInfo.size);
                                        AudioStream audioStream4 = AudioStream.this;
                                        audioStream4.mBuffers[audioStream4.mIndex].clear();
                                        ByteBuffer byteBuffer = AudioStream.this.mBuffer;
                                        byteBuffer.position(byteBuffer.position() + AudioStream.this.mBufferInfo.size);
                                        AudioStream audioStream5 = AudioStream.this;
                                        audioStream5.addADTStoPacket(audioStream5.mBuffer.array(), AudioStream.this.mBufferInfo.size + 7);
                                        AudioStream.this.mBuffer.flip();
                                        AudioStream.this.mMediaCodec.releaseOutputBuffer(AudioStream.this.mIndex, false);
                                        break;
                                    }
                                } else if (iDequeueOutputBuffer == -3) {
                                    audioStream2.mBuffers = audioStream2.mMediaCodec.getOutputBuffers();
                                } else if (iDequeueOutputBuffer == -2) {
                                    C6335d.m22919d().mo22910v(AudioStream.this.TAG, "output format changed...");
                                } else if (iDequeueOutputBuffer != -1) {
                                    C6335d.m22919d().mo22907e(AudioStream.this.TAG, "Message: " + AudioStream.this.mIndex);
                                }
                            }
                            AudioStream audioStream6 = AudioStream.this;
                            int i11 = audioStream6.mBufferInfo.size + 7;
                            if (audioStream6.mPushAudio) {
                                AudioStream.this.mAudioStreamCb.audioDataBack(System.currentTimeMillis(), AudioStream.this.mBuffer.array(), 0, i11);
                            }
                        } catch (Exception e11) {
                            StringWriter stringWriter = new StringWriter();
                            e11.printStackTrace(new PrintWriter(stringWriter));
                            String string = stringWriter.toString();
                            C6335d.m22919d().mo22909i(AudioStream.this.TAG, "record" + string);
                            if (AudioStream.this.stoped) {
                            }
                        }
                        if (AudioStream.this.stoped) {
                            AudioStream.this.release();
                        }
                    } catch (Throwable th2) {
                        if (AudioStream.this.stoped) {
                            AudioStream.this.release();
                        }
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        throw th2;
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }, "AACEncoder");
        this.encodeThread = thread;
        thread.start();
    }

    public void startPush() {
        this.mPushAudio = true;
    }

    public synchronized void startRecord() {
        try {
            init();
            this.mAudioRecord.startRecording();
            this.mMediaCodec.start();
            final ByteBuffer[] inputBuffers = this.mMediaCodec.getInputBuffers();
            Thread thread = new Thread(new Runnable() { // from class: org.easydarwin.easyscreenlive.screen_live.AudioStream.2
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() throws MediaCodec.CryptoException, SecurityException, IllegalArgumentException {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    Process.setThreadPriority(-16);
                    while (!Thread.interrupted() && !AudioStream.this.stoped) {
                        try {
                            int iDequeueInputBuffer = AudioStream.this.mMediaCodec.dequeueInputBuffer(C24067f.f90655b);
                            if (iDequeueInputBuffer >= 0) {
                                inputBuffers[iDequeueInputBuffer].clear();
                                int i11 = AudioStream.this.mAudioRecord.read(inputBuffers[iDequeueInputBuffer], AudioStream.this.BUFFER_SIZE);
                                if (i11 != -3 && i11 != -2) {
                                    AudioStream.this.mMediaCodec.queueInputBuffer(iDequeueInputBuffer, 0, i11, 0L, 0);
                                } else {
                                    AudioStream.this.mMediaCodec.queueInputBuffer(iDequeueInputBuffer, 0, 0, 0L, 0);
                                }
                            }
                        } catch (Exception e11) {
                            StringWriter stringWriter = new StringWriter();
                            e11.printStackTrace(new PrintWriter(stringWriter));
                            String string = stringWriter.toString();
                            C6335d.m22919d().mo22909i(AudioStream.this.TAG, "record" + string);
                        }
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }, "AACRecoder");
            this.mThread = thread;
            thread.start();
            startEncode();
        } catch (Exception unused) {
            C6335d.m22919d().mo22907e(this.TAG, "Record___Error!!!!!");
        }
    }

    public void stop() {
        this.stoped = true;
    }

    public void stopPush() {
        this.mPushAudio = false;
    }

    private boolean AACStreamingSupported() throws NoSuchFieldException {
        try {
            MediaRecorder.OutputFormat.class.getField("AAC_ADTS");
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    private void init() {
        try {
            this.stoped = false;
            this.mPushAudio = false;
            this.mAudioEncCodec = 86018;
            this.mBitsPerSample = 16;
            this.mChannelNum = 1;
            this.mAudioRecord = new AudioRecord(1, this.mSamplingRate, 16, 2, AudioRecord.getMinBufferSize(this.mSamplingRate, 16, 2) * 16);
            this.mMediaCodec = MediaCodec.createEncoderByType(AudioEncodeFormat.MIME_AAC);
            MediaFormat mediaFormat = new MediaFormat();
            mediaFormat.setString("mime", AudioEncodeFormat.MIME_AAC);
            mediaFormat.setInteger("bitrate", this.bitRate);
            mediaFormat.setInteger("channel-count", 1);
            mediaFormat.setInteger("sample-rate", this.mSamplingRate);
            mediaFormat.setInteger("aac-profile", 2);
            mediaFormat.setInteger("max-input-size", this.BUFFER_SIZE);
            this.mMediaCodec.configure(mediaFormat, (Surface) null, (MediaCrypto) null, 1);
        } catch (Exception unused) {
        }
    }

    public int getAudioEncCodec() {
        return this.mAudioEncCodec;
    }

    public int getBitsPerSample() {
        return this.mBitsPerSample;
    }

    public int getChannelNum() {
        return this.mChannelNum;
    }

    public int getSamplingRate() {
        return this.mSamplingRate;
    }

    public void release() throws IllegalStateException {
        try {
            Thread thread = this.mThread;
            if (thread != null) {
                thread.interrupt();
            }
            Thread thread2 = this.encodeThread;
            if (thread2 != null) {
                thread2.interrupt();
            }
            AudioRecord audioRecord = this.mAudioRecord;
            if (audioRecord != null) {
                audioRecord.stop();
                this.mAudioRecord.release();
                this.mAudioRecord = null;
            }
            MediaCodec mediaCodec = this.mMediaCodec;
            if (mediaCodec != null) {
                mediaCodec.stop();
                this.mMediaCodec.release();
                this.mMediaCodec = null;
            }
        } catch (Exception unused) {
            C6335d.m22919d().mo22907e(this.TAG, "Stop___Error!!!!!");
        }
    }

    public AudioStream(EasyAudioStreamCallback audioStreamCb) {
        int i11 = 0;
        this.mSamplingRateIndex = 0;
        this.mAudioStreamCb = audioStreamCb;
        while (true) {
            int[] iArr = AUDIO_SAMPLING_RATES;
            if (i11 < iArr.length) {
                if (iArr[i11] == this.mSamplingRate) {
                    this.mSamplingRateIndex = i11;
                    return;
                }
                i11++;
            } else {
                return;
            }
        }
    }
}
