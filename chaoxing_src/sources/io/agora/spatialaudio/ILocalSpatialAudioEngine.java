package io.agora.spatialaudio;

import io.agora.rtc2.RtcConnection;
import io.agora.spatialaudio.internal.LocalSpatialAudioImpl;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public abstract class ILocalSpatialAudioEngine extends IBaseSpatialAudioEngine {
    private static ILocalSpatialAudioEngine mInstance;

    public abstract int clearRemotePositions();

    public abstract int clearRemotePositionsEx(RtcConnection connection);

    public abstract int initialize(LocalSpatialAudioConfig config);

    public abstract int release();

    public abstract int removeRemotePosition(int uid);

    public abstract int removeRemotePositionEx(int uid, RtcConnection connection);

    public abstract int setRemoteAudioAttenuation(int uid, double attenuation, boolean forceSet);

    public abstract int updateRemotePosition(int uid, RemoteVoicePositionInfo posInfo);

    public abstract int updateRemotePositionEx(int uid, RemoteVoicePositionInfo posInfo, RtcConnection connection);

    public static synchronized ILocalSpatialAudioEngine create() {
        try {
            if (mInstance == null) {
                mInstance = new LocalSpatialAudioImpl();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return mInstance;
    }

    public static synchronized void destroy() {
        ILocalSpatialAudioEngine iLocalSpatialAudioEngine = mInstance;
        if (iLocalSpatialAudioEngine == null) {
            return;
        }
        iLocalSpatialAudioEngine.release();
        mInstance = null;
    }
}
