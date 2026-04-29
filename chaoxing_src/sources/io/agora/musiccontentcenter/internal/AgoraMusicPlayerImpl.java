package io.agora.musiccontentcenter.internal;

import io.agora.musiccontentcenter.IAgoraMusicPlayer;
import io.agora.rtc2.internal.Logging;
import io.agora.rtc2.internal.MediaPlayerImpl;
import io.agora.rtc2.internal.RtcEngineImpl;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class AgoraMusicPlayerImpl extends MediaPlayerImpl implements IAgoraMusicPlayer {
    private static final String TAG = "AgoraMusicPlayerImpl";
    private final AtomicBoolean mIsDestroying;
    private long mNativeHandle;
    private final RtcEngineImpl mRtcEngineImpl;

    private static native int nativeDestroy(long handle);

    private static native String nativeGetPlaySrc(long nativeAgoraMusicPlayerImplAndroid);

    private native int nativeOpen(long nativeAgoraMusicPlayerImplAndroid, long songCode, long startPos);

    private native int nativeOpenWithUrl(long nativeAgoraMusicPlayerImplAndroid, String url, long startPos);

    private static native int nativeStop(long nativeAgoraMusicPlayerImplAndroid);

    @Override // io.agora.musiccontentcenter.IAgoraMusicPlayer
    public int open(long songCode, long startPos) {
        RtcEngineImpl rtcEngineImpl;
        if (this.mIsDestroying.get() || (rtcEngineImpl = this.mRtcEngineImpl) == null) {
            return -8;
        }
        synchronized (rtcEngineImpl) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 != 0) {
                    return nativeOpen(j11, songCode, startPos);
                }
                Logging.m137357e(TAG, "AgoraMusicPlayer does not initialize or it may be destroyed (open)");
                return -7;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.internal.MediaPlayerImpl, io.agora.mediaplayer.IMediaPlayer
    public int destroy() {
        int iDestroy;
        RtcEngineImpl rtcEngineImpl = this.mRtcEngineImpl;
        if (rtcEngineImpl == null) {
            return -8;
        }
        synchronized (rtcEngineImpl) {
            try {
                if (this.mNativeHandle != 0) {
                    this.mIsDestroying.set(true);
                    nativeDestroy(this.mNativeHandle);
                    this.mNativeHandle = 0L;
                    this.mIsDestroying.set(false);
                }
                iDestroy = super.destroy();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return iDestroy;
    }

    @Override // io.agora.rtc2.internal.MediaPlayerImpl, io.agora.mediaplayer.IMediaPlayer
    public String getPlaySrc() {
        String strNativeGetPlaySrc;
        if (this.mIsDestroying.get()) {
            return null;
        }
        synchronized (this.mRtcEngineImpl) {
            try {
                long j11 = this.mNativeHandle;
                strNativeGetPlaySrc = j11 != 0 ? nativeGetPlaySrc(j11) : super.getPlaySrc();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return strNativeGetPlaySrc;
    }

    @Override // io.agora.rtc2.internal.MediaPlayerImpl, io.agora.mediaplayer.IMediaPlayer
    public int open(String url, long startPos) {
        RtcEngineImpl rtcEngineImpl;
        if (this.mIsDestroying.get() || (rtcEngineImpl = this.mRtcEngineImpl) == null) {
            return -8;
        }
        synchronized (rtcEngineImpl) {
            try {
                long j11 = this.mNativeHandle;
                if (j11 != 0) {
                    return nativeOpenWithUrl(j11, url, startPos);
                }
                Logging.m137357e(TAG, "AgoraMusicPlayer does not initialize or it may be destroyed (open)");
                return -7;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.internal.MediaPlayerImpl, io.agora.mediaplayer.IMediaPlayer
    public int stop() {
        int iNativeStop;
        if (this.mIsDestroying.get()) {
            return -8;
        }
        synchronized (this.mRtcEngineImpl) {
            try {
                long j11 = this.mNativeHandle;
                iNativeStop = j11 != 0 ? nativeStop(j11) : super.stop();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return iNativeStop;
    }

    public AgoraMusicPlayerImpl(RtcEngineImpl rtcEngineImpl, long playerHandle, int sourceId) {
        super(rtcEngineImpl, sourceId);
        this.mNativeHandle = 0L;
        this.mIsDestroying = new AtomicBoolean(false);
        this.mRtcEngineImpl = rtcEngineImpl;
        this.mNativeHandle = playerHandle;
    }
}
