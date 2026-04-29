package io.agora.musiccontentcenter.internal;

import io.agora.musiccontentcenter.IAgoraMusicContentCenter;
import io.agora.musiccontentcenter.IAgoraMusicPlayer;
import io.agora.musiccontentcenter.IMusicContentCenterEventHandler;
import io.agora.musiccontentcenter.MusicCacheInfo;
import io.agora.musiccontentcenter.MusicContentCenterConfiguration;
import io.agora.rtc2.RtcEngine;
import io.agora.rtc2.internal.Logging;
import io.agora.rtc2.internal.RtcEngineImpl;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class MusicContentCenterImpl extends IAgoraMusicContentCenter {
    private static final String TAG = "MusicContentCenterImpl";
    private final AtomicBoolean mIsDestroying = new AtomicBoolean(false);
    private long mNativeHandle;
    private final RtcEngineImpl mRtcEngine;

    private native MusicPlayerProperty nativeCreateMusicPlayer(long nativeMusicContentCenterImplAndroid);

    private static native int nativeDestroy(long handle, long rtcEngine);

    private native MusicCacheInfo[] nativeGetCaches(long nativeMusicContentCenterImplAndroid);

    private native long nativeGetInternalSongCode(long nativeMusicContentCenterImplAndroid, long songCode, String jsonOption);

    private native String nativeGetLyric(long nativeMusicContentCenterImplAndroid, long songCode, int lyricType);

    private native String nativeGetMusicCharts(long nativeMusicContentCenterImplAndroid);

    private native String nativeGetMusicCollectionByMusicChartId(long nativeMusicContentCenterImplAndroid, int type, int page, int pageSize, String option);

    private native String nativeGetSongSimpleInfo(long nativeMusicContentCenterImplAndroid, long songCode);

    private native int nativeInitialize(long nativeMusicContentCenterImplAndroid, Object configuration);

    private native int nativeIsPreloaded(long nativeMusicContentCenterImplAndroid, long songCode);

    private native long nativeObjectInit(long rtcEngine);

    private native int nativePreload(long nativeMusicContentCenterImplAndroid, long songCode, String jsonOption);

    private native String nativePreloadWithSongCode(long nativeMusicContentCenterImplAndroid, long songCode);

    private native int nativeRegisterEventHandler(long nativeMusicContentCenterImplAndroid, Object handler);

    private native int nativeRemoveCache(long nativeMusicContentCenterImplAndroid, long songCode);

    private native int nativeRenewToken(long nativeMusicContentCenterImplAndroid, String token);

    private native String nativeSearchMusic(long nativeMusicContentCenterImplAndroid, String keyword, int page, int pageSize, String option);

    private native int nativeUnregisterEventHandler(long nativeMusicContentCenterImplAndroid);

    @Override // io.agora.musiccontentcenter.IAgoraMusicContentCenter
    public int preload(long songCode, String jsonOption) {
        RtcEngineImpl rtcEngineImpl;
        if (this.mIsDestroying.get() || (rtcEngineImpl = this.mRtcEngine) == null) {
            return -8;
        }
        synchronized (rtcEngineImpl) {
            try {
                if (this.mNativeHandle != 0 && this.mRtcEngine.getNativeHandle() != 0) {
                    return nativePreload(this.mNativeHandle, songCode, jsonOption);
                }
                Logging.m137357e(TAG, "MusicContentCenter does not initialize or it may be destroyed (preload)");
                return -7;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.musiccontentcenter.IAgoraMusicContentCenter
    public IAgoraMusicPlayer createMusicPlayer() {
        RtcEngineImpl rtcEngineImpl;
        AgoraMusicPlayerImpl agoraMusicPlayerImpl = null;
        if (this.mIsDestroying.get() || (rtcEngineImpl = this.mRtcEngine) == null) {
            return null;
        }
        synchronized (rtcEngineImpl) {
            try {
                if (this.mNativeHandle == 0 || this.mRtcEngine.getNativeHandle() == 0) {
                    Logging.m137357e(TAG, "MusicContentCenter does not initialize or it may be destroyed (createMusicPlayer)");
                } else {
                    MusicPlayerProperty musicPlayerPropertyNativeCreateMusicPlayer = nativeCreateMusicPlayer(this.mNativeHandle);
                    if (musicPlayerPropertyNativeCreateMusicPlayer.handler != 0) {
                        agoraMusicPlayerImpl = new AgoraMusicPlayerImpl(this.mRtcEngine, musicPlayerPropertyNativeCreateMusicPlayer.handler, musicPlayerPropertyNativeCreateMusicPlayer.f129528id);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return agoraMusicPlayerImpl;
    }

    @Override // io.agora.musiccontentcenter.IAgoraMusicContentCenter
    public void doDestroy() {
        RtcEngineImpl rtcEngineImpl = this.mRtcEngine;
        if (rtcEngineImpl == null) {
            return;
        }
        synchronized (rtcEngineImpl) {
            try {
                if (this.mNativeHandle != 0) {
                    this.mIsDestroying.set(true);
                    nativeDestroy(this.mNativeHandle, this.mRtcEngine.getNativeHandle());
                    this.mNativeHandle = 0L;
                    this.mIsDestroying.set(false);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.musiccontentcenter.IAgoraMusicContentCenter
    public MusicCacheInfo[] getCaches() {
        RtcEngineImpl rtcEngineImpl;
        MusicCacheInfo[] musicCacheInfoArrNativeGetCaches;
        if (this.mIsDestroying.get() || (rtcEngineImpl = this.mRtcEngine) == null) {
            return new MusicCacheInfo[0];
        }
        synchronized (rtcEngineImpl) {
            try {
                if (this.mNativeHandle == 0 || this.mRtcEngine.getNativeHandle() == 0) {
                    Logging.m137357e(TAG, "MusicContentCenter does not initialize or it may be destroyed (getCaches)");
                    musicCacheInfoArrNativeGetCaches = new MusicCacheInfo[0];
                } else {
                    musicCacheInfoArrNativeGetCaches = nativeGetCaches(this.mNativeHandle);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return musicCacheInfoArrNativeGetCaches;
    }

    @Override // io.agora.musiccontentcenter.IAgoraMusicContentCenter
    public long getInternalSongCode(long songCode, String jsonOption) {
        RtcEngineImpl rtcEngineImpl;
        if (this.mIsDestroying.get() || (rtcEngineImpl = this.mRtcEngine) == null) {
            return 0L;
        }
        synchronized (rtcEngineImpl) {
            try {
                if (this.mNativeHandle != 0 && this.mRtcEngine.getNativeHandle() != 0) {
                    return nativeGetInternalSongCode(this.mNativeHandle, songCode, jsonOption);
                }
                Logging.m137357e(TAG, "MusicContentCenter does not initialize or it may be destroyed (getInternalSongCode)");
                return 0L;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.musiccontentcenter.IAgoraMusicContentCenter
    public String getLyric(long songCode, int lyricType) {
        RtcEngineImpl rtcEngineImpl;
        if (this.mIsDestroying.get() || (rtcEngineImpl = this.mRtcEngine) == null) {
            return null;
        }
        synchronized (rtcEngineImpl) {
            try {
                if (this.mNativeHandle != 0 && this.mRtcEngine.getNativeHandle() != 0) {
                    return nativeGetLyric(this.mNativeHandle, songCode, lyricType);
                }
                Logging.m137357e(TAG, "MusicContentCenter does not initialize or it may be destroyed (getLyric)");
                return null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.musiccontentcenter.IAgoraMusicContentCenter
    public String getMusicCharts() {
        RtcEngineImpl rtcEngineImpl;
        String strNativeGetMusicCharts = null;
        if (this.mIsDestroying.get() || (rtcEngineImpl = this.mRtcEngine) == null) {
            return null;
        }
        synchronized (rtcEngineImpl) {
            try {
                if (this.mNativeHandle == 0 || this.mRtcEngine.getNativeHandle() == 0) {
                    Logging.m137357e(TAG, "MusicContentCenter does not initialize or it may be destroyed (getMusicCharts)");
                } else {
                    strNativeGetMusicCharts = nativeGetMusicCharts(this.mNativeHandle);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return strNativeGetMusicCharts;
    }

    @Override // io.agora.musiccontentcenter.IAgoraMusicContentCenter
    public String getMusicCollectionByMusicChartId(int musicChartId, int page, int pageSize, String option) {
        RtcEngineImpl rtcEngineImpl;
        if (this.mIsDestroying.get() || (rtcEngineImpl = this.mRtcEngine) == null) {
            return null;
        }
        synchronized (rtcEngineImpl) {
            try {
                if (this.mNativeHandle != 0 && this.mRtcEngine.getNativeHandle() != 0) {
                    return nativeGetMusicCollectionByMusicChartId(this.mNativeHandle, musicChartId, page, pageSize, option);
                }
                Logging.m137357e(TAG, "MusicContentCenter does not initialize or it may be destroyed (getMusicCollectionByMusicChartId)");
                return null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.musiccontentcenter.IAgoraMusicContentCenter
    public String getSongSimpleInfo(long songCode) {
        RtcEngineImpl rtcEngineImpl;
        if (this.mIsDestroying.get() || (rtcEngineImpl = this.mRtcEngine) == null) {
            return null;
        }
        synchronized (rtcEngineImpl) {
            try {
                if (this.mNativeHandle != 0 && this.mRtcEngine.getNativeHandle() != 0) {
                    return nativeGetSongSimpleInfo(this.mNativeHandle, songCode);
                }
                Logging.m137357e(TAG, "MusicContentCenter does not initialize or it may be destroyed (getSongSimpleInfo)");
                return null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.musiccontentcenter.IAgoraMusicContentCenter
    public int initialize(MusicContentCenterConfiguration configuration) {
        RtcEngineImpl rtcEngineImpl;
        if (this.mIsDestroying.get() || (rtcEngineImpl = this.mRtcEngine) == null) {
            return -8;
        }
        synchronized (rtcEngineImpl) {
            try {
                if (this.mNativeHandle != 0 && this.mRtcEngine.getNativeHandle() != 0) {
                    return nativeInitialize(this.mNativeHandle, configuration);
                }
                Logging.m137357e(TAG, "MusicContentCenter does not initialize or it may be destroyed (initialize)");
                return -7;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.musiccontentcenter.IAgoraMusicContentCenter
    public int isPreloaded(long songCode) {
        RtcEngineImpl rtcEngineImpl;
        if (this.mIsDestroying.get() || (rtcEngineImpl = this.mRtcEngine) == null) {
            return -8;
        }
        synchronized (rtcEngineImpl) {
            try {
                if (this.mNativeHandle != 0 && this.mRtcEngine.getNativeHandle() != 0) {
                    return nativeIsPreloaded(this.mNativeHandle, songCode);
                }
                Logging.m137357e(TAG, "MusicContentCenter does not initialize or it may be destroyed (isPreloaded)");
                return -7;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.musiccontentcenter.IAgoraMusicContentCenter
    public String preload(long songCode) {
        RtcEngineImpl rtcEngineImpl;
        if (this.mIsDestroying.get() || (rtcEngineImpl = this.mRtcEngine) == null) {
            return null;
        }
        synchronized (rtcEngineImpl) {
            try {
                if (this.mNativeHandle != 0 && this.mRtcEngine.getNativeHandle() != 0) {
                    return nativePreloadWithSongCode(this.mNativeHandle, songCode);
                }
                Logging.m137357e(TAG, "MusicContentCenter does not initialize or it may be destroyed (preload)");
                return null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.musiccontentcenter.IAgoraMusicContentCenter
    public int registerEventHandler(IMusicContentCenterEventHandler eventHandler) {
        RtcEngineImpl rtcEngineImpl;
        if (this.mIsDestroying.get() || (rtcEngineImpl = this.mRtcEngine) == null) {
            return -8;
        }
        synchronized (rtcEngineImpl) {
            try {
                if (this.mNativeHandle != 0 && this.mRtcEngine.getNativeHandle() != 0) {
                    return nativeRegisterEventHandler(this.mNativeHandle, eventHandler);
                }
                Logging.m137357e(TAG, "MusicContentCenter does not initialize or it may be destroyed (registerEventHandler)");
                return -7;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.musiccontentcenter.IAgoraMusicContentCenter
    public int removeCache(long songCode) {
        RtcEngineImpl rtcEngineImpl;
        if (this.mIsDestroying.get() || (rtcEngineImpl = this.mRtcEngine) == null) {
            return -8;
        }
        synchronized (rtcEngineImpl) {
            try {
                if (this.mNativeHandle != 0 && this.mRtcEngine.getNativeHandle() != 0) {
                    return nativeRemoveCache(this.mNativeHandle, songCode);
                }
                Logging.m137357e(TAG, "MusicContentCenter does not initialize or it may be destroyed (removeCache)");
                return -7;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.musiccontentcenter.IAgoraMusicContentCenter
    public int renewToken(String token) {
        RtcEngineImpl rtcEngineImpl;
        if (this.mIsDestroying.get() || (rtcEngineImpl = this.mRtcEngine) == null) {
            return -8;
        }
        synchronized (rtcEngineImpl) {
            try {
                if (this.mNativeHandle != 0 && this.mRtcEngine.getNativeHandle() != 0) {
                    return nativeRenewToken(this.mNativeHandle, token);
                }
                Logging.m137357e(TAG, "MusicContentCenter does not initialize or it may be destroyed (renewToken)");
                return -7;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.musiccontentcenter.IAgoraMusicContentCenter
    public String searchMusic(String keyword, int page, int pageSize, String option) {
        RtcEngineImpl rtcEngineImpl;
        if (this.mIsDestroying.get() || (rtcEngineImpl = this.mRtcEngine) == null) {
            return null;
        }
        synchronized (rtcEngineImpl) {
            try {
                if (this.mNativeHandle != 0 && this.mRtcEngine.getNativeHandle() != 0) {
                    return nativeSearchMusic(this.mNativeHandle, keyword, page, pageSize, option);
                }
                Logging.m137357e(TAG, "MusicContentCenter does not initialize or it may be destroyed (searchMusic)");
                return null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.musiccontentcenter.IAgoraMusicContentCenter
    public int unregisterEventHandler() {
        RtcEngineImpl rtcEngineImpl;
        if (this.mIsDestroying.get() || (rtcEngineImpl = this.mRtcEngine) == null) {
            return -8;
        }
        synchronized (rtcEngineImpl) {
            try {
                if (this.mNativeHandle != 0 && this.mRtcEngine.getNativeHandle() != 0) {
                    return nativeUnregisterEventHandler(this.mNativeHandle);
                }
                Logging.m137357e(TAG, "MusicContentCenter does not initialize or it may be destroyed (unregisterEventHandler)");
                return -7;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public MusicContentCenterImpl(RtcEngine rtcEngine) {
        this.mNativeHandle = 0L;
        if (rtcEngine instanceof RtcEngineImpl) {
            RtcEngineImpl rtcEngineImpl = (RtcEngineImpl) rtcEngine;
            this.mRtcEngine = rtcEngineImpl;
            synchronized (rtcEngineImpl) {
                this.mNativeHandle = nativeObjectInit(rtcEngine.getNativeHandle());
            }
            return;
        }
        this.mRtcEngine = null;
    }
}
