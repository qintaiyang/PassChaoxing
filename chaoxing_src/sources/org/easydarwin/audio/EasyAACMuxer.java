package org.easydarwin.audio;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.view.Surface;
import com.chaoxing.android.log.C6335d;
import com.ksyun.media.streamer.encoder.AudioEncodeFormat;
import java.io.IOException;
import java.nio.ByteBuffer;
import org.easydarwin.video.EasyMuxer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class EasyAACMuxer extends EasyMuxer {
    String TAG;
    private MediaFormat mAudioFormat;
    protected MediaCodec.BufferInfo mBufferInfo;
    protected ByteBuffer[] mBuffers;
    MediaCodec mMediaCodec;

    @Override // org.easydarwin.video.EasyMuxer
    public synchronized void addTrack(MediaFormat format, boolean isVideo) {
        super.addTrack(format, isVideo);
        if (!isVideo) {
            this.mAudioFormat = format;
        }
    }

    @Override // org.easydarwin.video.EasyMuxer
    public synchronized void release() {
        try {
            MediaCodec mediaCodec = this.mMediaCodec;
            if (mediaCodec != null) {
                mediaCodec.release();
            }
            this.mMediaCodec = null;
            super.release();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized void pumpPCMStream(byte[] pcm, int length, long timeUs) throws IOException {
        int iDequeueInputBuffer;
        try {
            if (this.mMediaCodec == null) {
                if (this.mAudioFormat == null) {
                    return;
                }
                this.mMediaCodec = MediaCodec.createEncoderByType(AudioEncodeFormat.MIME_AAC);
                C6335d.m22919d().mo22909i(this.TAG, String.valueOf(this.mAudioFormat));
                this.mAudioFormat.setString("mime", AudioEncodeFormat.MIME_AAC);
                this.mAudioFormat.setInteger("aac-profile", 2);
                this.mAudioFormat.setInteger("bitrate", 16000);
                this.mMediaCodec.configure(this.mAudioFormat, (Surface) null, (MediaCrypto) null, 1);
                this.mMediaCodec.start();
                this.mBuffers = this.mMediaCodec.getOutputBuffers();
            }
            do {
                int iDequeueOutputBuffer = this.mMediaCodec.dequeueOutputBuffer(this.mBufferInfo, 1000L);
                if (iDequeueOutputBuffer >= 0) {
                    MediaCodec.BufferInfo bufferInfo = this.mBufferInfo;
                    if ((bufferInfo.flags & 2) == 0 && bufferInfo.presentationTimeUs != 0) {
                        C6335d.m22919d().mo22905d(this.TAG, String.format("dequeueOutputBuffer data length:%d,tmUS:%d", Integer.valueOf(this.mBufferInfo.size), Long.valueOf(this.mBufferInfo.presentationTimeUs)));
                        pumpStream(this.mBuffers[iDequeueOutputBuffer], this.mBufferInfo, false);
                        this.mMediaCodec.releaseOutputBuffer(iDequeueOutputBuffer, false);
                    }
                } else if (iDequeueOutputBuffer == -3) {
                    this.mBuffers = this.mMediaCodec.getOutputBuffers();
                } else if (iDequeueOutputBuffer == -2) {
                    C6335d.m22919d().mo22910v(this.TAG, "output format changed...");
                    MediaFormat outputFormat = this.mMediaCodec.getOutputFormat();
                    C6335d.m22919d().mo22910v(this.TAG, "output format changed..." + outputFormat);
                } else if (iDequeueOutputBuffer == -1) {
                    C6335d.m22919d().mo22910v(this.TAG, "No buffer available...");
                } else {
                    C6335d.m22919d().mo22907e(this.TAG, "Message: " + iDequeueOutputBuffer);
                }
                if (iDequeueOutputBuffer < 0) {
                    break;
                }
            } while (!Thread.currentThread().isInterrupted());
            ByteBuffer[] inputBuffers = this.mMediaCodec.getInputBuffers();
            do {
                iDequeueInputBuffer = this.mMediaCodec.dequeueInputBuffer(1000L);
                if (iDequeueInputBuffer >= 0) {
                    inputBuffers[iDequeueInputBuffer].clear();
                    inputBuffers[iDequeueInputBuffer].put(pcm, 0, length);
                    C6335d.m22919d().mo22905d(this.TAG, String.format("queueInputBuffer pcm data length:%d,tmUS:%d", Integer.valueOf(length), Long.valueOf(timeUs)));
                    this.mMediaCodec.queueInputBuffer(iDequeueInputBuffer, 0, length, timeUs, 0);
                }
                if (Thread.currentThread().isInterrupted()) {
                    break;
                }
            } while (iDequeueInputBuffer < 0);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public EasyAACMuxer(String path, boolean hasAudio, long durationMillis) {
        super(path, hasAudio, durationMillis);
        this.TAG = "EasyAACMuxer";
        this.mBufferInfo = new MediaCodec.BufferInfo();
        this.mBuffers = null;
    }
}
