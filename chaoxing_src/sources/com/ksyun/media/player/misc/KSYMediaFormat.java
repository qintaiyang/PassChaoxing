package com.ksyun.media.player.misc;

import android.annotation.TargetApi;
import android.text.TextUtils;
import com.alibaba.android.arouter.utils.C3734b;
import com.ksyun.media.player.KSYMediaMeta;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class KSYMediaFormat implements InterfaceC28284c {
    public static final String CODEC_NAME_H264 = "h264";
    public static final String KEY_IJK_BIT_RATE_UI = "ijk-bit-rate-ui";
    public static final String KEY_IJK_CHANNEL_UI = "ijk-channel-ui";
    public static final String KEY_IJK_CODEC_LONG_NAME_UI = "ijk-codec-long-name-ui";
    public static final String KEY_IJK_CODEC_PIXEL_FORMAT_UI = "ijk-pixel-format-ui";
    public static final String KEY_IJK_CODEC_PROFILE_LEVEL_UI = "ijk-profile-level-ui";
    public static final String KEY_IJK_FRAME_RATE_UI = "ijk-frame-rate-ui";
    public static final String KEY_IJK_RESOLUTION_UI = "ijk-resolution-ui";
    public static final String KEY_IJK_SAMPLE_RATE_UI = "ijk-sample-rate-ui";

    /* renamed from: d */
    private static final Map<String, AbstractC28281a> f106722d = new HashMap();
    public final KSYMediaMeta.KSYStreamMeta mMediaFormat;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.ksyun.media.player.misc.KSYMediaFormat$a */
    public static abstract class AbstractC28281a {
        private AbstractC28281a() {
        }

        /* renamed from: a */
        public String m113677a() {
            return "N/A";
        }

        /* renamed from: a */
        public abstract String mo113676a(KSYMediaFormat kSYMediaFormat);

        /* renamed from: b */
        public String m113678b(KSYMediaFormat kSYMediaFormat) {
            String strMo113676a = mo113676a(kSYMediaFormat);
            if (TextUtils.isEmpty(strMo113676a)) {
                return m113677a();
            }
            return strMo113676a;
        }
    }

    @Override // com.ksyun.media.player.misc.InterfaceC28284c
    @TargetApi(16)
    public int getInteger(String str) {
        KSYMediaMeta.KSYStreamMeta kSYStreamMeta = this.mMediaFormat;
        if (kSYStreamMeta == null) {
            return 0;
        }
        return kSYStreamMeta.getInt(str);
    }

    @Override // com.ksyun.media.player.misc.InterfaceC28284c
    public String getString(String str) {
        if (this.mMediaFormat == null) {
            return null;
        }
        Map<String, AbstractC28281a> map = f106722d;
        return map.containsKey(str) ? map.get(str).m113678b(this) : this.mMediaFormat.getString(str);
    }

    public KSYMediaFormat(KSYMediaMeta.KSYStreamMeta kSYStreamMeta) {
        Map<String, AbstractC28281a> map = f106722d;
        map.put("ijk-codec-long-name-ui", new AbstractC28281a() { // from class: com.ksyun.media.player.misc.KSYMediaFormat.1
            @Override // com.ksyun.media.player.misc.KSYMediaFormat.AbstractC28281a
            /* renamed from: a */
            public String mo113676a(KSYMediaFormat kSYMediaFormat) {
                return KSYMediaFormat.this.mMediaFormat.getString("codec_long_name");
            }
        });
        map.put("ijk-bit-rate-ui", new AbstractC28281a() { // from class: com.ksyun.media.player.misc.KSYMediaFormat.2
            @Override // com.ksyun.media.player.misc.KSYMediaFormat.AbstractC28281a
            /* renamed from: a */
            public String mo113676a(KSYMediaFormat kSYMediaFormat) {
                int integer = kSYMediaFormat.getInteger("bitrate");
                if (integer <= 0) {
                    return null;
                }
                return integer < 1000 ? String.format(Locale.US, "%d bit/s", Integer.valueOf(integer)) : String.format(Locale.US, "%d kb/s", Integer.valueOf(integer / 1000));
            }
        });
        map.put("ijk-profile-level-ui", new AbstractC28281a() { // from class: com.ksyun.media.player.misc.KSYMediaFormat.3
            @Override // com.ksyun.media.player.misc.KSYMediaFormat.AbstractC28281a
            /* renamed from: a */
            public String mo113676a(KSYMediaFormat kSYMediaFormat) {
                String string = kSYMediaFormat.getString("codec_profile");
                if (TextUtils.isEmpty(string)) {
                    return null;
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append(string);
                String string2 = kSYMediaFormat.getString("codec_name");
                if (!TextUtils.isEmpty(string2) && string2.equalsIgnoreCase("h264")) {
                    int integer = kSYMediaFormat.getInteger("codec_level");
                    if (integer < 10) {
                        return sb2.toString();
                    }
                    sb2.append(" Profile Level ");
                    sb2.append((integer / 10) % 10);
                    int i11 = integer % 10;
                    if (i11 != 0) {
                        sb2.append(C3734b.f7400h);
                        sb2.append(i11);
                    }
                }
                return sb2.toString();
            }
        });
        map.put("ijk-pixel-format-ui", new AbstractC28281a() { // from class: com.ksyun.media.player.misc.KSYMediaFormat.4
            @Override // com.ksyun.media.player.misc.KSYMediaFormat.AbstractC28281a
            /* renamed from: a */
            public String mo113676a(KSYMediaFormat kSYMediaFormat) {
                return kSYMediaFormat.getString("codec_pixel_format");
            }
        });
        map.put("ijk-resolution-ui", new AbstractC28281a() { // from class: com.ksyun.media.player.misc.KSYMediaFormat.5
            @Override // com.ksyun.media.player.misc.KSYMediaFormat.AbstractC28281a
            /* renamed from: a */
            public String mo113676a(KSYMediaFormat kSYMediaFormat) {
                int integer = kSYMediaFormat.getInteger("width");
                int integer2 = kSYMediaFormat.getInteger("height");
                int integer3 = kSYMediaFormat.getInteger("sar_num");
                int integer4 = kSYMediaFormat.getInteger("sar_den");
                if (integer <= 0 || integer2 <= 0) {
                    return null;
                }
                return (integer3 <= 0 || integer4 <= 0) ? String.format(Locale.US, "%d x %d", Integer.valueOf(integer), Integer.valueOf(integer2)) : String.format(Locale.US, "%d x %d [SAR %d:%d]", Integer.valueOf(integer), Integer.valueOf(integer2), Integer.valueOf(integer3), Integer.valueOf(integer4));
            }
        });
        map.put("ijk-frame-rate-ui", new AbstractC28281a() { // from class: com.ksyun.media.player.misc.KSYMediaFormat.6
            @Override // com.ksyun.media.player.misc.KSYMediaFormat.AbstractC28281a
            /* renamed from: a */
            public String mo113676a(KSYMediaFormat kSYMediaFormat) {
                int integer = kSYMediaFormat.getInteger("fps_num");
                int integer2 = kSYMediaFormat.getInteger("fps_den");
                if (integer <= 0 || integer2 <= 0) {
                    return null;
                }
                return String.valueOf(integer / integer2);
            }
        });
        map.put("ijk-sample-rate-ui", new AbstractC28281a() { // from class: com.ksyun.media.player.misc.KSYMediaFormat.7
            @Override // com.ksyun.media.player.misc.KSYMediaFormat.AbstractC28281a
            /* renamed from: a */
            public String mo113676a(KSYMediaFormat kSYMediaFormat) {
                int integer = kSYMediaFormat.getInteger("sample_rate");
                if (integer <= 0) {
                    return null;
                }
                return String.format(Locale.US, "%d Hz", Integer.valueOf(integer));
            }
        });
        map.put("ijk-channel-ui", new AbstractC28281a() { // from class: com.ksyun.media.player.misc.KSYMediaFormat.8
            @Override // com.ksyun.media.player.misc.KSYMediaFormat.AbstractC28281a
            /* renamed from: a */
            public String mo113676a(KSYMediaFormat kSYMediaFormat) {
                int integer = kSYMediaFormat.getInteger("channel_layout");
                if (integer <= 0) {
                    return null;
                }
                long j11 = integer;
                return j11 == 4 ? "mono" : j11 == 3 ? "stereo" : String.format(Locale.US, "%x", Integer.valueOf(integer));
            }
        });
        this.mMediaFormat = kSYStreamMeta;
    }
}
