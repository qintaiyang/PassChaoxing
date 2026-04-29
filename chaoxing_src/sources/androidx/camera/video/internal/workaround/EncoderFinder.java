package androidx.camera.video.internal.workaround;

import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaFormat;
import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import androidx.camera.core.Logger;
import androidx.camera.video.internal.DebugUtils;
import androidx.camera.video.internal.compat.quirk.DeviceQuirks;
import androidx.camera.video.internal.compat.quirk.MediaCodecInfoReportIncorrectInfoQuirk;
import androidx.camera.video.internal.compat.quirk.MediaFormatMustNotUseFrameRateToFindEncoderQuirk;
import androidx.camera.video.internal.encoder.InvalidConfigException;
import androidx.core.util.Preconditions;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@RequiresApi(21)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class EncoderFinder {
    private static final String TAG = "EncoderFinder";
    private final boolean mShouldRemoveKeyFrameRate;

    /* JADX WARN: Removed duplicated region for block: B:37:0x009c A[PHI: r11
  0x009c: PHI (r11v2 java.lang.Integer) = (r11v1 java.lang.Integer), (r11v7 java.lang.Integer) binds: [B:41:0x00ae, B:36:0x009a] A[DONT_GENERATE, DONT_INLINE]] */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String findEncoderWithNearestCompatibleBitrate(@NonNull MediaFormat mediaFormat, @NonNull MediaCodecInfo[] mediaCodecInfoArr) throws Throwable {
        Integer numValueOf;
        MediaCodecInfo.CodecCapabilities capabilitiesForType;
        int iIntValue;
        String string = mediaFormat.getString("mime");
        Integer num = null;
        if (string == null) {
            Logger.m1216w(TAG, "MediaFormat does not contain mime info.");
            return null;
        }
        int length = mediaCodecInfoArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            MediaCodecInfo mediaCodecInfo = mediaCodecInfoArr[i11];
            if (mediaCodecInfo.isEncoder()) {
                try {
                    capabilitiesForType = mediaCodecInfo.getCapabilitiesForType(string);
                    Preconditions.checkArgument(capabilitiesForType != null, "MIME type is not supported");
                    if (mediaFormat.containsKey("bitrate")) {
                        MediaCodecInfo.VideoCapabilities videoCapabilities = capabilitiesForType.getVideoCapabilities();
                        Preconditions.checkArgument(videoCapabilities != null, "Not video codec");
                        numValueOf = Integer.valueOf(mediaFormat.getInteger("bitrate"));
                        try {
                            iIntValue = ((Integer) videoCapabilities.getBitrateRange().clamp(numValueOf)).intValue();
                            mediaFormat.setInteger("bitrate", iIntValue);
                        } catch (IllegalArgumentException unused) {
                            if (numValueOf != null) {
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            num = numValueOf;
                            if (num != null) {
                                mediaFormat.setInteger("bitrate", num.intValue());
                            }
                            throw th;
                        }
                    } else {
                        iIntValue = -1;
                        numValueOf = null;
                    }
                } catch (IllegalArgumentException unused2) {
                    numValueOf = null;
                } catch (Throwable th3) {
                    th = th3;
                }
                if (capabilitiesForType.isFormatSupported(mediaFormat)) {
                    Logger.m1216w(TAG, String.format("No encoder found that supports requested bitrate. Adjusting bitrate to nearest supported bitrate [requested: %dbps, nearest: %dbps]", numValueOf, Integer.valueOf(iIntValue)));
                    String name = mediaCodecInfo.getName();
                    if (numValueOf != null) {
                        mediaFormat.setInteger("bitrate", numValueOf.intValue());
                    }
                    return name;
                }
                if (numValueOf != null) {
                    mediaFormat.setInteger("bitrate", numValueOf.intValue());
                }
            }
        }
        return null;
    }

    private boolean shouldCreateCodecByType(@NonNull MediaFormat mediaFormat) {
        MediaCodecInfoReportIncorrectInfoQuirk mediaCodecInfoReportIncorrectInfoQuirk = (MediaCodecInfoReportIncorrectInfoQuirk) DeviceQuirks.get(MediaCodecInfoReportIncorrectInfoQuirk.class);
        if (mediaCodecInfoReportIncorrectInfoQuirk == null) {
            return false;
        }
        return mediaCodecInfoReportIncorrectInfoQuirk.isUnSupportMediaCodecInfo(mediaFormat);
    }

    @NonNull
    public MediaCodec findEncoder(@NonNull MediaFormat mediaFormat) throws InvalidConfigException {
        MediaCodecList mediaCodecList = new MediaCodecList(1);
        String strFindEncoderForFormat = findEncoderForFormat(mediaFormat, mediaCodecList);
        try {
            if (!TextUtils.isEmpty(strFindEncoderForFormat)) {
                return MediaCodec.createByCodecName(strFindEncoderForFormat);
            }
            String string = mediaFormat.getString("mime");
            MediaCodec mediaCodecCreateEncoderByType = MediaCodec.createEncoderByType(string);
            Logger.m1216w(TAG, String.format("No encoder found that supports requested MediaFormat %s. Create encoder by MIME type. Dump codec info:\n%s", mediaFormat, DebugUtils.dumpCodecCapabilities(string, mediaCodecCreateEncoderByType, mediaFormat)));
            return mediaCodecCreateEncoderByType;
        } catch (IOException e11) {
            e = e11;
            throw new InvalidConfigException("Encoder cannot created: " + strFindEncoderForFormat + ", isMediaFormatInQuirk: " + shouldCreateCodecByType(mediaFormat) + "\n" + DebugUtils.dumpMediaCodecListForFormat(mediaCodecList, mediaFormat), e);
        } catch (IllegalArgumentException e12) {
            e = e12;
            throw new InvalidConfigException("Encoder cannot created: " + strFindEncoderForFormat + ", isMediaFormatInQuirk: " + shouldCreateCodecByType(mediaFormat) + "\n" + DebugUtils.dumpMediaCodecListForFormat(mediaCodecList, mediaFormat), e);
        } catch (NullPointerException e13) {
            e = e13;
            throw new InvalidConfigException("Encoder cannot created: " + strFindEncoderForFormat + ", isMediaFormatInQuirk: " + shouldCreateCodecByType(mediaFormat) + "\n" + DebugUtils.dumpMediaCodecListForFormat(mediaCodecList, mediaFormat), e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x006c  */
    @Nullable
    @VisibleForTesting
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String findEncoderForFormat(@NonNull MediaFormat mediaFormat, @NonNull MediaCodecList mediaCodecList) throws Throwable {
        Integer numValueOf;
        Integer numValueOf2;
        Integer num = null;
        try {
            if (this.mShouldRemoveKeyFrameRate && mediaFormat.containsKey("frame-rate")) {
                numValueOf2 = Integer.valueOf(mediaFormat.getInteger("frame-rate"));
                try {
                    mediaFormat.setString("frame-rate", null);
                } catch (Throwable th2) {
                    th = th2;
                    numValueOf = num;
                    num = numValueOf2;
                    if (num != null) {
                        mediaFormat.setInteger("frame-rate", num.intValue());
                    }
                    if (numValueOf != null) {
                        mediaFormat.setInteger("aac-profile", numValueOf.intValue());
                    }
                    throw th;
                }
            } else {
                numValueOf2 = null;
            }
            if (Build.VERSION.SDK_INT <= 23 && mediaFormat.containsKey("aac-profile")) {
                numValueOf = Integer.valueOf(mediaFormat.getInteger("aac-profile"));
                try {
                    mediaFormat.setString("aac-profile", null);
                    num = numValueOf;
                } catch (Throwable th3) {
                    th = th3;
                    num = numValueOf2;
                    if (num != null) {
                    }
                    if (numValueOf != null) {
                    }
                    throw th;
                }
            }
            String strFindEncoderForFormat = mediaCodecList.findEncoderForFormat(mediaFormat);
            if (strFindEncoderForFormat == null) {
                strFindEncoderForFormat = findEncoderWithNearestCompatibleBitrate(mediaFormat, mediaCodecList.getCodecInfos());
            }
            if (numValueOf2 != null) {
                mediaFormat.setInteger("frame-rate", numValueOf2.intValue());
            }
            if (num != null) {
                mediaFormat.setInteger("aac-profile", num.intValue());
            }
            return strFindEncoderForFormat;
        } catch (Throwable th4) {
            th = th4;
            numValueOf = null;
        }
    }

    public EncoderFinder() {
        boolean z11;
        if (((MediaFormatMustNotUseFrameRateToFindEncoderQuirk) DeviceQuirks.get(MediaFormatMustNotUseFrameRateToFindEncoderQuirk.class)) != null) {
            z11 = true;
        } else {
            z11 = false;
        }
        this.mShouldRemoveKeyFrameRate = z11;
    }
}
