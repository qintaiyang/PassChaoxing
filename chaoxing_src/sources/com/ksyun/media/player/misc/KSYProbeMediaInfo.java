package com.ksyun.media.player.misc;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.os.Bundle;
import android.text.TextUtils;
import com.ksyun.media.player.C28265e;
import com.ksyun.media.player.KSYLibraryManager;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class KSYProbeMediaInfo {
    private static String KSY_AUDIO_BITRATE = "audio_bitrate";
    private static String KSY_AUDIO_CHANNEL = "audio_channel";
    private static String KSY_AUDIO_CODEC = "audio_codec";
    private static String KSY_AUDIO_FRAME_SIZE = "audio_frame_size";
    private static String KSY_AUDIO_SAMPLE_FORMAT = "audio_sample_format";
    private static String KSY_AUDIO_SAMPLE_RATE = "audio_sample_rate";
    private static String KSY_AUDIO_STREAM_NUMBER = "audio_stream_num";
    private static String KSY_MEDIA_BITRATE = "media_bitrate";
    private static String KSY_MEDIA_DURATION = "media_duration";
    private static String KSY_MEDIA_FORMAT = "media_format";
    private static String KSY_STREAM_ARRAY_LIST = "ksy_streams";
    private static String KSY_STREAM_TYPE = "stream_type";
    private static String KSY_VIDEO_CODEC = "video_codec";
    private static String KSY_VIDEO_HEIGHT = "video_height";
    private static String KSY_VIDEO_STREAM_NUMBER = "video_stream_num";
    private static String KSY_VIDEO_WIDTH = "video_width";
    private int mMediaBitrate;
    private long mMediaDuration;
    private KSYMediaFormat mMediaFormat;
    private ArrayList<KSYProbeMediaData> mVideoStreams = new ArrayList<>();
    private ArrayList<KSYProbeMediaData> mAudioStreams = new ArrayList<>();
    private int mAudioStreamNum = 0;
    private int mVideoStreamNum = 0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum KSYAudioCodecType {
        KSY_Audio_NULL,
        KSY_Audio_AAC,
        KSY_Audio_AC3,
        KSY_Audio_AC3_PLUS,
        KSY_Audio_PCM,
        KSY_Audio_ALAC,
        KSY_Audio_AMR_NB,
        KSY_Audio_AMR_WB,
        KSY_Audio_APE,
        KSY_Audio_MPEG,
        KSY_Audio_MP3,
        KSY_Audio_COOK,
        KSY_Audio_DTS,
        KSY_Audio_DIRAC,
        KSY_Audio_FLAC,
        KSY_Audio_G723_1,
        KSY_Audio_G729,
        KSY_Audio_GSM,
        KSY_Audio_GSM_MS,
        KSY_Audio_WMA1,
        KSY_Audio_WMA2,
        KSY_Audio_WMAPRO,
        KSY_Audio_NELLYMOSER
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum KSYAudioSampleFormat {
        KSY_SAMPLE_FMT_NULL,
        KSY_SAMPLE_FMT_U8,
        KSY_SAMPLE_FMT_S16,
        KSY_SAMPLE_FMT_S32,
        KSY_SAMPLE_FMT_FLT,
        KSY_SAMPLE_FMT_DBL,
        KSY_SAMPLE_FMT_U8P,
        KSY_SAMPLE_FMT_S16P,
        KSY_SAMPLE_FMT_S32P,
        KSY_SAMPLE_FMT_FLTP,
        KSY_SAMPLE_FMT_DBLP,
        KSY_SAMPLE_FMT_NB
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum KSYMediaFormat {
        KSY_FORMAT_NULL,
        KSY_FORMAT_MP2T,
        KSY_FORMAT_MOV,
        KSY_FORMAT_AVI,
        KSY_FORMAT_FLV,
        KSY_FORMAT_MKV,
        KSY_FORMAT_ASF,
        KSY_FORMAT_RM,
        KSY_FORMAT_WAV,
        KSY_FORMAT_OGG,
        KSY_FORMAT_APE,
        KSY_FORMAT_RAWVIDEO,
        KSY_FORMAT_HLS
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class KSYProbeMediaData {
        private int mAudioBitrate;
        private int mAudioChannel;
        private KSYAudioCodecType mAudioCodec;
        private int mAudioFrameSize;
        private KSYAudioSampleFormat mAudioSampleFormat;
        private int mAudioSampleRate;
        private KSYVideoCodecType mVideoCodec;
        private int mVideoHeight;
        private int mVideoWidth;

        public KSYProbeMediaData() {
        }

        public int getAudioBitrate() {
            return this.mAudioBitrate;
        }

        public int getAudioChannel() {
            return this.mAudioChannel;
        }

        public KSYAudioCodecType getAudioCodecType() {
            return this.mAudioCodec;
        }

        public KSYAudioSampleFormat getAudioFormat() {
            return this.mAudioSampleFormat;
        }

        public int getAudioFrameSize() {
            return this.mAudioFrameSize;
        }

        public int getAudioSampleRate() {
            return this.mAudioSampleRate;
        }

        public KSYVideoCodecType getVideoCodecType() {
            return this.mVideoCodec;
        }

        public int getVideoHeight() {
            return this.mVideoHeight;
        }

        public int getVideoWidth() {
            return this.mVideoWidth;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum KSYVideoCodecType {
        KSY_VIDEO_NULL,
        KSY_VIDEO_MP1V,
        KSY_VIDEO_MP2V,
        KSY_VIDEO_MP4V,
        KSY_VIDEO_MJPEG,
        KSY_VIDEO_JPEG2000,
        KSY_VIDEO_H263,
        KSY_VIDEO_H264,
        KSY_VIDEO_H265,
        KSY_VIDEO_MAD,
        KSY_VIDEO_FLV,
        KSY_VIDEO_PNG,
        KSY_VIDEO_RV10,
        KSY_VIDEO_RV20,
        KSY_VIDEO_RV30,
        KSY_VIDEO_RV40,
        KSY_VIDEO_SVQ1,
        KSY_VIDEO_SVQ3,
        KSY_VIDEO_TARGA,
        KSY_VIDEO_TARGA_Y216,
        KSY_VIDEO_AYUV,
        KSY_VIDEO_YUV4,
        KSY_VIDEO_HUFFYUV,
        KSY_VIDEO_CYUV,
        KSY_VIDEO_PGMYUV,
        KSY_VIDEO_GIF,
        KSY_VIDEO_TIFF,
        KSY_VIDEO_VC1,
        KSY_VIDEO_VP6,
        KSY_VIDEO_VP6F,
        KSY_VIDEO_VP6A,
        KSY_VIDEO_VP8,
        KSY_VIDEO_WEBP,
        KSY_VIDEO_WMV1,
        KSY_VIDEO_WMV2,
        KSY_VIDEO_WMV3
    }

    private native Bundle _native_getMediaInfo(String str, int i11, String str2, int i12);

    private native int _native_thumbnail(Bitmap bitmap, String str, long j11, int i11, int i12, int i13);

    private void resetInternalData() {
        this.mAudioStreamNum = 0;
        this.mVideoStreamNum = 0;
        this.mMediaBitrate = 0;
        this.mMediaFormat = KSYMediaFormat.KSY_FORMAT_NULL;
        ArrayList<KSYProbeMediaData> arrayList = this.mAudioStreams;
        if (arrayList != null) {
            arrayList.clear();
        }
        ArrayList<KSYProbeMediaData> arrayList2 = this.mVideoStreams;
        if (arrayList2 != null) {
            arrayList2.clear();
        }
    }

    public Bitmap getVideoThumbnailAtTime(String str, long j11, int i11, int i12) {
        return getVideoThumbnailAtTime(str, j11, i11, i12, false);
    }

    public int getAudioStreamCount() {
        return this.mAudioStreamNum;
    }

    public ArrayList<KSYProbeMediaData> getAudioStreams() {
        return this.mAudioStreams;
    }

    public int getMediaBitrate() {
        return this.mMediaBitrate;
    }

    public long getMediaDuration() {
        return this.mMediaDuration;
    }

    public KSYMediaFormat getMediaFormat() {
        return this.mMediaFormat;
    }

    public int getVideoStreamCount() {
        return this.mVideoStreamNum;
    }

    public ArrayList<KSYProbeMediaData> getVideoStreams() {
        return this.mVideoStreams;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Bitmap getVideoThumbnailAtTime(String str, long j11, int i11, int i12, boolean z11) {
        int i13;
        long j12;
        int i14;
        int i15;
        String str2;
        int i16;
        Bitmap bitmap;
        KSYProbeMediaData kSYProbeMediaData;
        int i_native_thumbnail;
        int i17 = i11;
        int i18 = i12;
        if (TextUtils.isEmpty(str) || j11 < 0 || i17 < 0 || i18 < 0) {
            return null;
        }
        if (i17 <= 0 || i18 <= 0) {
            probeMediaInfo(str, 5, null, true);
            int videoHeight = 0;
            if (this.mVideoStreamNum <= 0 || (kSYProbeMediaData = this.mVideoStreams.get(0)) == null) {
                i13 = 0;
            } else {
                int videoWidth = kSYProbeMediaData.getVideoWidth();
                videoHeight = kSYProbeMediaData.getVideoHeight();
                i13 = videoWidth;
            }
            if (videoHeight <= 0 || i13 <= 0) {
                j12 = j11;
                i14 = z11 ? 1 : 0;
                i15 = i18;
                str2 = str;
                i16 = i17;
                bitmap = null;
                i_native_thumbnail = _native_thumbnail(bitmap, str2, j12, i16, i15, i14);
                Bitmap bitmap2 = bitmap;
                int i19 = i16;
                int i21 = i15;
                if (i_native_thumbnail > 0) {
                    if (i_native_thumbnail < 0) {
                        return null;
                    }
                    return bitmap2;
                }
                Matrix matrix = new Matrix();
                matrix.postRotate(360 - i_native_thumbnail);
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap2, 0, 0, i19, i21, matrix, true);
                bitmap2.recycle();
                return bitmapCreateBitmap;
            }
            if (i17 <= 0 && i18 <= 0) {
                i17 = i13;
                i18 = videoHeight;
            } else if (i17 > 0) {
                i18 = (i17 * videoHeight) / i13;
            } else {
                i17 = (i18 * i13) / videoHeight;
            }
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(i17, i18, Bitmap.Config.RGB_565);
            i14 = z11 ? 1 : 0;
            i15 = i18;
            str2 = str;
            i16 = i17;
            bitmap = bitmapCreateBitmap2;
        } else {
            Bitmap bitmapCreateBitmap3 = Bitmap.createBitmap(i17, i18, Bitmap.Config.RGB_565);
            i14 = z11 ? 1 : 0;
            i16 = i17;
            i15 = i18;
            bitmap = bitmapCreateBitmap3;
            str2 = str;
        }
        j12 = j11;
        i_native_thumbnail = _native_thumbnail(bitmap, str2, j12, i16, i15, i14);
        Bitmap bitmap22 = bitmap;
        int i192 = i16;
        int i212 = i15;
        if (i_native_thumbnail > 0) {
        }
    }

    static {
        if (TextUtils.isEmpty(KSYLibraryManager.getLocalLibraryPath())) {
            if (!C28265e.m113640a("ksylive")) {
                C28265e.m113640a("ksyplayer");
            }
        } else if (!C28265e.m113641a(KSYLibraryManager.getLocalLibraryPath(), "ksylive")) {
            C28265e.m113641a(KSYLibraryManager.getLocalLibraryPath(), "ksyplayer");
        }
    }

    public void probeMediaInfo(String str, int i11, Map<String, String> map, boolean z11) {
        String string;
        resetInternalData();
        if (map != null && !map.isEmpty()) {
            StringBuilder sb2 = new StringBuilder();
            for (Map.Entry<String, String> entry : map.entrySet()) {
                sb2.append(entry.getKey());
                sb2.append(Constants.COLON_SEPARATOR);
                if (!TextUtils.isEmpty(entry.getValue())) {
                    sb2.append(" " + entry.getValue());
                }
                sb2.append("\r\n");
            }
            string = sb2.toString();
        } else {
            string = null;
        }
        Bundle bundle_native_getMediaInfo = _native_getMediaInfo(str, i11, string, z11 ? 1 : 0);
        if (bundle_native_getMediaInfo != null) {
            this.mMediaFormat = KSYMediaFormat.values()[bundle_native_getMediaInfo.getInt(KSY_MEDIA_FORMAT, 0)];
            this.mMediaBitrate = bundle_native_getMediaInfo.getInt(KSY_MEDIA_BITRATE, 0);
            this.mMediaDuration = bundle_native_getMediaInfo.getLong(KSY_MEDIA_DURATION);
            this.mVideoStreamNum = bundle_native_getMediaInfo.getInt(KSY_VIDEO_STREAM_NUMBER, 0);
            this.mAudioStreamNum = bundle_native_getMediaInfo.getInt(KSY_AUDIO_STREAM_NUMBER, 0);
            ArrayList parcelableArrayList = bundle_native_getMediaInfo.getParcelableArrayList(KSY_STREAM_ARRAY_LIST);
            if (parcelableArrayList != null) {
                Iterator it = parcelableArrayList.iterator();
                while (it.hasNext()) {
                    Bundle bundle = (Bundle) it.next();
                    String string2 = bundle.getString(KSY_STREAM_TYPE);
                    if (!TextUtils.isEmpty(string2)) {
                        KSYProbeMediaData kSYProbeMediaData = new KSYProbeMediaData();
                        if (string2.equals("video")) {
                            kSYProbeMediaData.mVideoCodec = KSYVideoCodecType.values()[bundle.getInt(KSY_VIDEO_CODEC, 0)];
                            kSYProbeMediaData.mVideoWidth = bundle.getInt(KSY_VIDEO_WIDTH);
                            kSYProbeMediaData.mVideoHeight = bundle.getInt(KSY_VIDEO_HEIGHT);
                            this.mVideoStreams.add(kSYProbeMediaData);
                        } else if (string2.equals("audio")) {
                            kSYProbeMediaData.mAudioCodec = KSYAudioCodecType.values()[bundle.getInt(KSY_AUDIO_CODEC, 0)];
                            kSYProbeMediaData.mAudioBitrate = bundle.getInt(KSY_AUDIO_BITRATE, 0);
                            kSYProbeMediaData.mAudioChannel = bundle.getInt(KSY_AUDIO_CHANNEL, 0);
                            kSYProbeMediaData.mAudioSampleFormat = KSYAudioSampleFormat.values()[bundle.getInt(KSY_AUDIO_SAMPLE_FORMAT, 0)];
                            kSYProbeMediaData.mAudioSampleRate = bundle.getInt(KSY_AUDIO_SAMPLE_RATE, 0);
                            kSYProbeMediaData.mAudioFrameSize = bundle.getInt(KSY_AUDIO_FRAME_SIZE, 0);
                            this.mAudioStreams.add(kSYProbeMediaData);
                        }
                    }
                }
            }
        }
    }
}
