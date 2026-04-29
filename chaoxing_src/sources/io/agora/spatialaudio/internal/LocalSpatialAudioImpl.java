package io.agora.spatialaudio.internal;

import io.agora.rtc2.RtcConnection;
import io.agora.rtc2.RtcEngine;
import io.agora.spatialaudio.ILocalSpatialAudioEngine;
import io.agora.spatialaudio.LocalSpatialAudioConfig;
import io.agora.spatialaudio.RemoteVoicePositionInfo;
import io.agora.spatialaudio.SpatialAudioZone;
import java.util.Locale;
import p951t.C40111a;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class LocalSpatialAudioImpl extends ILocalSpatialAudioEngine {
    private static final String TAG = "LocalSpatialAudioImpl";
    private long mNativeHandle = 0;

    private native int nativeClearRemotePositions(long nativeLocalSpatialAudioAndroid);

    private native int nativeClearRemotePositionsEx(long nativeLocalSpatialAudioAndroid, String channelId, int localUid);

    private static native int nativeDestroy(long handle);

    private native int nativeMuteRemoteAudioStream(long nativeLocalSpatialAudioAndroid, int uid, boolean mute);

    private native long nativeObjectInit(LocalSpatialAudioConfig config, long rtcEngine);

    private native int nativeRemoveRemotePosition(long nativeLocalSpatialAudioAndroid, int uid);

    private native int nativeRemoveRemotePositionEx(long nativeLocalSpatialAudioAndroid, int uid, String channelId, int localUid);

    private native int nativeSetParameters(long nativeLocalSpatialAudioAndroid, String param);

    private native int nativeSetPlayerAttenuation(long nativeLocalSpatialAudioAndroid, int playerId, double attenuation, boolean forceSet);

    private native int nativeSetRemoteAudioAttenuation(long nativeLocalSpatialAudioAndroid, int uid, double attenuation, boolean forceSet);

    private native int nativeSetZones(long nativeLocalSpatialAudioAndroid, SpatialAudioZone[] zones);

    private native int nativeUpdatePlayerPositionInfo(long nativeLocalSpatialAudioAndroid, int playerId, RemoteVoicePositionInfo posInfo);

    private native int nativeUpdateRemotePosition(long nativeLocalSpatialAudioAndroid, int uid, float[] position, float[] forward);

    private native int nativeUpdateRemotePositionEx(long nativeLocalSpatialAudioAndroid, int uid, float[] position, float[] forward, String channelId, int localUid);

    private native int nativeUpdateSelfPosition(long nativeLocalSpatialAudioAndroid, float[] position, float[] axisForward, float[] axisRight, float[] axisUp);

    private native int nativeUpdateSelfPositionEx(long nativeLocalSpatialAudioAndroid, float[] position, float[] axisForward, float[] axisRight, float[] axisUp, String channelID, int uid);

    public static String getChannelId(RtcConnection connection) {
        if (connection != null) {
            return connection.channelId;
        }
        return null;
    }

    public static int getUserId(RtcConnection connection) {
        if (connection != null) {
            return connection.localUid;
        }
        return 0;
    }

    @Override // io.agora.spatialaudio.ILocalSpatialAudioEngine
    public int clearRemotePositions() {
        long j11 = this.mNativeHandle;
        if (j11 == 0) {
            return -7;
        }
        return nativeClearRemotePositions(j11);
    }

    @Override // io.agora.spatialaudio.ILocalSpatialAudioEngine
    public int clearRemotePositionsEx(RtcConnection connection) {
        long j11 = this.mNativeHandle;
        if (j11 == 0) {
            return -7;
        }
        return nativeClearRemotePositionsEx(j11, getChannelId(connection), getUserId(connection));
    }

    @Override // io.agora.spatialaudio.ILocalSpatialAudioEngine
    public int initialize(LocalSpatialAudioConfig config) {
        RtcEngine rtcEngine = config.mRtcEngine;
        if (rtcEngine == null) {
            return -2;
        }
        long jNativeObjectInit = nativeObjectInit(config, rtcEngine.getNativeHandle());
        this.mNativeHandle = jNativeObjectInit;
        return jNativeObjectInit == 0 ? -7 : 0;
    }

    @Override // io.agora.spatialaudio.IBaseSpatialAudioEngine
    public int muteAllRemoteAudioStreams(boolean mute) {
        long j11 = this.mNativeHandle;
        if (j11 == 0) {
            return -7;
        }
        return nativeSetParameters(j11, String.format(Locale.US, "{\"rtc.local_spatial_audio.mute_all_remote_audio_streams\":%s}", mute ? C40111a.f146200j : "false"));
    }

    @Override // io.agora.spatialaudio.IBaseSpatialAudioEngine
    public int muteLocalAudioStream(boolean mute) {
        long j11 = this.mNativeHandle;
        if (j11 == 0) {
            return -7;
        }
        return nativeSetParameters(j11, String.format(Locale.US, "{\"rtc.local_spatial_audio.mute_local_stream\":%s}", mute ? C40111a.f146200j : "false"));
    }

    @Override // io.agora.spatialaudio.IBaseSpatialAudioEngine
    public int muteRemoteAudioStream(int uid, boolean mute) {
        long j11 = this.mNativeHandle;
        if (j11 == 0) {
            return -7;
        }
        return nativeMuteRemoteAudioStream(j11, uid, mute);
    }

    @Override // io.agora.spatialaudio.ILocalSpatialAudioEngine
    public int release() {
        long j11 = this.mNativeHandle;
        if (j11 == 0) {
            return 0;
        }
        nativeDestroy(j11);
        this.mNativeHandle = 0L;
        return 0;
    }

    @Override // io.agora.spatialaudio.ILocalSpatialAudioEngine
    public int removeRemotePosition(int uid) {
        long j11 = this.mNativeHandle;
        if (j11 == 0) {
            return -7;
        }
        return nativeRemoveRemotePosition(j11, uid);
    }

    @Override // io.agora.spatialaudio.ILocalSpatialAudioEngine
    public int removeRemotePositionEx(int uid, RtcConnection connection) {
        long j11 = this.mNativeHandle;
        if (j11 == 0) {
            return -7;
        }
        return nativeRemoveRemotePositionEx(j11, uid, getChannelId(connection), getUserId(connection));
    }

    @Override // io.agora.spatialaudio.IBaseSpatialAudioEngine
    public int setAudioRecvRange(float range) {
        long j11 = this.mNativeHandle;
        if (j11 == 0) {
            return -7;
        }
        return nativeSetParameters(j11, String.format(Locale.US, "{\"rtc.local_spatial_audio.hear_range\":%f}", Float.valueOf(range)));
    }

    @Override // io.agora.spatialaudio.IBaseSpatialAudioEngine
    public int setDistanceUnit(float unit) {
        long j11 = this.mNativeHandle;
        if (j11 == 0) {
            return -7;
        }
        return nativeSetParameters(j11, String.format(Locale.US, "{\"rtc.local_spatial_audio.distance_unit\":%f}", Float.valueOf(unit)));
    }

    @Override // io.agora.spatialaudio.IBaseSpatialAudioEngine
    public int setMaxAudioRecvCount(int maxCount) {
        long j11 = this.mNativeHandle;
        if (j11 == 0) {
            return -7;
        }
        return nativeSetParameters(j11, String.format(Locale.US, "{\"rtc.local_spatial_audio.max_hear_count\":%d}", Integer.valueOf(maxCount)));
    }

    @Override // io.agora.spatialaudio.IBaseSpatialAudioEngine
    public int setPlayerAttenuation(int playerId, double attenuation, boolean forceSet) {
        long j11 = this.mNativeHandle;
        if (j11 == 0) {
            return -7;
        }
        return nativeSetPlayerAttenuation(j11, playerId, attenuation, forceSet);
    }

    @Override // io.agora.spatialaudio.ILocalSpatialAudioEngine
    public int setRemoteAudioAttenuation(int uid, double attenuation, boolean forceSet) {
        long j11 = this.mNativeHandle;
        if (j11 == 0) {
            return -7;
        }
        return nativeSetRemoteAudioAttenuation(j11, uid, attenuation, forceSet);
    }

    @Override // io.agora.spatialaudio.IBaseSpatialAudioEngine
    public int setZones(SpatialAudioZone[] zones) {
        float[] fArr;
        float[] fArr2;
        float[] fArr3;
        float[] fArr4;
        long j11 = this.mNativeHandle;
        if (j11 == 0) {
            return -7;
        }
        if (zones == null || zones.length <= 0) {
            return nativeSetZones(j11, null);
        }
        for (SpatialAudioZone spatialAudioZone : zones) {
            if (spatialAudioZone == null || (fArr = spatialAudioZone.position) == null || fArr.length != 3 || (fArr2 = spatialAudioZone.forward) == null || fArr2.length != 3 || (fArr3 = spatialAudioZone.right) == null || fArr3.length != 3 || (fArr4 = spatialAudioZone.f129556up) == null || fArr4.length != 3) {
                return -2;
            }
        }
        return nativeSetZones(this.mNativeHandle, zones);
    }

    @Override // io.agora.spatialaudio.IBaseSpatialAudioEngine
    public int updatePlayerPositionInfo(int playerId, RemoteVoicePositionInfo positionInfo) {
        float[] fArr;
        long j11 = this.mNativeHandle;
        if (j11 == 0) {
            return -7;
        }
        if (positionInfo == null || (fArr = positionInfo.position) == null || fArr.length != 3) {
            return -2;
        }
        float[] fArr2 = positionInfo.forward;
        if (fArr2 == null || fArr2.length == 3) {
            return nativeUpdatePlayerPositionInfo(j11, playerId, positionInfo);
        }
        return -2;
    }

    @Override // io.agora.spatialaudio.ILocalSpatialAudioEngine
    public int updateRemotePosition(int uid, RemoteVoicePositionInfo posInfo) {
        float[] fArr;
        long j11 = this.mNativeHandle;
        if (j11 == 0) {
            return -7;
        }
        if (posInfo == null || (fArr = posInfo.position) == null || fArr.length != 3) {
            return -2;
        }
        if (posInfo.forward == null) {
            posInfo.forward = new float[]{0.0f, 0.0f, 0.0f};
        }
        return nativeUpdateRemotePosition(j11, uid, fArr, posInfo.forward);
    }

    @Override // io.agora.spatialaudio.ILocalSpatialAudioEngine
    public int updateRemotePositionEx(int uid, RemoteVoicePositionInfo posInfo, RtcConnection connection) {
        float[] fArr;
        long j11 = this.mNativeHandle;
        if (j11 == 0) {
            return -7;
        }
        if (posInfo == null || (fArr = posInfo.position) == null || fArr.length != 3) {
            return -2;
        }
        if (posInfo.forward == null) {
            posInfo.forward = new float[]{0.0f, 0.0f, 0.0f};
        }
        return nativeUpdateRemotePositionEx(j11, uid, fArr, posInfo.forward, getChannelId(connection), getUserId(connection));
    }

    @Override // io.agora.spatialaudio.IBaseSpatialAudioEngine
    public int updateSelfPosition(float[] position, float[] axisForward, float[] axisRight, float[] axisUp) {
        long j11 = this.mNativeHandle;
        if (j11 == 0) {
            return -7;
        }
        if (position.length == 3 && axisForward.length == 3 && axisRight.length == 3 && axisUp.length == 3) {
            return nativeUpdateSelfPosition(j11, position, axisForward, axisRight, axisUp);
        }
        return -2;
    }

    @Override // io.agora.spatialaudio.IBaseSpatialAudioEngine
    public int updateSelfPositionEx(float[] position, float[] axisForward, float[] axisRight, float[] axisUp, RtcConnection connection) {
        long j11 = this.mNativeHandle;
        if (j11 == 0) {
            return -7;
        }
        if (position.length == 3 && axisForward.length == 3 && axisRight.length == 3 && axisUp.length == 3) {
            return nativeUpdateSelfPositionEx(j11, position, axisForward, axisRight, axisUp, getChannelId(connection), getUserId(connection));
        }
        return -2;
    }
}
