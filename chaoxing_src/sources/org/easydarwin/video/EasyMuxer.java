package org.easydarwin.video;

import android.annotation.TargetApi;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import android.os.SystemClock;
import android.text.TextUtils;
import com.chaoxing.android.log.AbstractC6346o;
import com.chaoxing.android.log.C6335d;
import com.xiaomi.mipush.sdk.Constants;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.security.InvalidParameterException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@TargetApi(18)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class EasyMuxer {
    private static final String TAG = "EasyMuxer";
    public static final boolean VERBOSE = true;
    private final long durationMillis;
    private boolean hasAudio;
    private int index;
    private MediaFormat mAudioFormat;
    private final String mFilePath;
    private MediaMuxer mMuxer;
    private MediaFormat mVideoFormat;
    private int mVideoTrackIndex = -1;
    private int mAudioTrackIndex = -1;
    private long mBeginMillis = 0;
    private long video_stample = 0;
    private long audio_stample = 0;

    public synchronized void addTrack(MediaFormat format, boolean isVideo) {
        try {
            if (this.mAudioTrackIndex != -1 && this.mVideoTrackIndex != -1) {
                throw new RuntimeException("already add all tracks");
            }
            int iAddTrack = this.mMuxer.addTrack(format);
            AbstractC6346o abstractC6346oM22919d = C6335d.m22919d();
            String str = TAG;
            abstractC6346oM22919d.mo22909i(str, String.format("addTrack %s result %d", isVideo ? "video" : "audio", Integer.valueOf(iAddTrack)));
            if (isVideo) {
                this.mVideoFormat = format;
                this.mVideoTrackIndex = iAddTrack;
                if (this.mAudioTrackIndex != -1 || !this.hasAudio) {
                    C6335d.m22919d().mo22909i(str, "both audio and video added,and muxer is started");
                    this.mMuxer.start();
                }
            } else {
                this.mAudioFormat = format;
                this.mAudioTrackIndex = iAddTrack;
                if (this.mVideoTrackIndex != -1) {
                    this.mMuxer.start();
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized void release() {
        try {
            if (this.mMuxer != null) {
                if (this.mVideoTrackIndex != -1 && (this.mAudioTrackIndex != -1 || !this.hasAudio)) {
                    C6335d.m22919d().mo22909i(TAG, String.format("muxer is started. now it will be stoped.", new Object[0]));
                    try {
                        this.mMuxer.stop();
                        this.mMuxer.release();
                    } catch (IllegalStateException e11) {
                        e11.printStackTrace();
                    }
                }
                this.mMuxer = null;
            }
            this.mBeginMillis = 0L;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized void pumpStream(ByteBuffer outputBuffer, MediaCodec.BufferInfo bufferInfo, boolean isVideo) {
        try {
            if (this.mMuxer == null) {
                C6335d.m22919d().mo22911w(TAG, "muxer is null!");
            }
            if (this.mVideoTrackIndex == -1) {
                C6335d.m22919d().mo22909i(TAG, String.format("pumpStream [%s] but muxer is not start.ignore..", isVideo ? "video" : "audio"));
                return;
            }
            if (this.mAudioTrackIndex == -1 && this.hasAudio) {
                C6335d.m22919d().mo22909i(TAG, String.format("pumpStream [%s] but muxer is not start.ignore..", isVideo ? "video" : "audio"));
                return;
            }
            if (isVideo && this.mBeginMillis == 0 && (bufferInfo.flags & 1) == 0) {
                C6335d.m22919d().mo22909i(TAG, String.format("pumpStream [%s] but key frame not GOTTEN.ignore..", isVideo ? "video" : "audio"));
                return;
            }
            if (!isVideo && this.mBeginMillis == 0) {
                C6335d.m22919d().mo22909i(TAG, String.format("pumpStream [%s] but video frame not GOTTEN.ignore..", isVideo ? "video" : "audio"));
                return;
            }
            if (isVideo && this.mBeginMillis == 0) {
                this.mBeginMillis = SystemClock.elapsedRealtime();
            }
            if ((bufferInfo.flags & 2) == 0 && bufferInfo.size != 0) {
                if (isVideo && this.mVideoTrackIndex == -1) {
                    throw new InvalidParameterException("muxer hasn't started");
                }
                outputBuffer.position(bufferInfo.offset);
                outputBuffer.limit(bufferInfo.offset + bufferInfo.size);
                AbstractC6346o abstractC6346oM22919d = C6335d.m22919d();
                String str = TAG;
                abstractC6346oM22919d.mo22905d(str, String.format("sent %s [" + bufferInfo.size + "] with timestamp:[%d] to muxer", isVideo ? "video" : "audio", Long.valueOf(bufferInfo.presentationTimeUs / 1000)));
                if (isVideo) {
                    long j11 = this.video_stample;
                    if (j11 != 0) {
                        long j12 = bufferInfo.presentationTimeUs;
                        if (j12 - j11 <= 0) {
                            C6335d.m22919d().mo22911w(str, "video timestample goback, ignore!");
                            return;
                        }
                        this.video_stample = j12;
                    } else {
                        this.video_stample = bufferInfo.presentationTimeUs;
                    }
                } else {
                    long j13 = this.audio_stample;
                    if (j13 != 0) {
                        long j14 = bufferInfo.presentationTimeUs;
                        if (j14 - j13 <= 0) {
                            C6335d.m22919d().mo22911w(str, "audio timestample goback, ignore!");
                            return;
                        }
                        this.audio_stample = j14;
                    } else {
                        this.audio_stample = bufferInfo.presentationTimeUs;
                    }
                }
                this.mMuxer.writeSampleData(isVideo ? this.mVideoTrackIndex : this.mAudioTrackIndex, outputBuffer, bufferInfo);
            }
            if ((bufferInfo.flags & 4) != 0) {
                C6335d.m22919d().mo22909i(TAG, "BUFFER_FLAG_END_OF_STREAM received");
            }
            if (SystemClock.elapsedRealtime() - this.mBeginMillis >= this.durationMillis && isVideo && (bufferInfo.flags & 1) != 0) {
                C6335d.m22919d().mo22909i(TAG, String.format("record file reach expiration.create new file:" + this.index, new Object[0]));
                try {
                    this.mMuxer.stop();
                    this.mMuxer.release();
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
                this.mMuxer = null;
                this.mAudioTrackIndex = -1;
                this.mVideoTrackIndex = -1;
                try {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(this.mFilePath);
                    sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                    int i11 = this.index;
                    this.index = i11 + 1;
                    sb2.append(i11);
                    sb2.append(".mp4");
                    this.mMuxer = new MediaMuxer(sb2.toString(), 0);
                    addTrack(this.mVideoFormat, true);
                    MediaFormat mediaFormat = this.mAudioFormat;
                    if (mediaFormat != null) {
                        addTrack(mediaFormat, false);
                    }
                    this.mBeginMillis = 0L;
                    pumpStream(outputBuffer, bufferInfo, isVideo);
                } catch (IOException e12) {
                    e12.printStackTrace();
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public EasyMuxer(String path, boolean hasAudio, long durationMillis) {
        this.index = 0;
        if (!TextUtils.isEmpty(path)) {
            path = path.toLowerCase().endsWith(".mp4") ? path.substring(0, path.toLowerCase().lastIndexOf(".mp4")) : path;
            this.mFilePath = path;
            this.hasAudio = hasAudio;
            this.durationMillis = durationMillis;
            try {
                try {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(path);
                    sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                    int i11 = this.index;
                    this.index = i11 + 1;
                    sb2.append(i11);
                    sb2.append(".mp4");
                    this.mMuxer = new MediaMuxer(sb2.toString(), 0);
                    return;
                } catch (IOException e11) {
                    e11.printStackTrace();
                    this.mMuxer = null;
                    return;
                }
            } catch (Throwable th2) {
                this.mMuxer = null;
                throw th2;
            }
        }
        throw new InvalidParameterException("path should not be empty!");
    }
}
