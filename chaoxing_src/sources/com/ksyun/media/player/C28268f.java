package com.ksyun.media.player;

import android.annotation.TargetApi;
import android.media.MediaCodecInfo;
import android.text.TextUtils;
import android.util.Log;
import androidx.room.RoomMasterTable;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.ksyun.media.player.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28268f {

    /* renamed from: a */
    public static int f106677a = 1000;

    /* renamed from: b */
    public static final int f106678b = 800;

    /* renamed from: c */
    public static final int f106679c = 700;

    /* renamed from: d */
    public static final int f106680d = 600;

    /* renamed from: e */
    public static final int f106681e = 300;

    /* renamed from: f */
    public static final int f106682f = 200;

    /* renamed from: g */
    public static final int f106683g = 100;

    /* renamed from: h */
    public static final int f106684h = 0;

    /* renamed from: l */
    private static final String f106685l = "KSYMediaCodecInfo";

    /* renamed from: m */
    private static Map<String, Integer> f106686m;

    /* renamed from: i */
    public MediaCodecInfo f106687i;

    /* renamed from: j */
    public int f106688j = 0;

    /* renamed from: k */
    public String f106689k;

    /* renamed from: a */
    private static synchronized Map<String, Integer> m113658a() {
        Map<String, Integer> map = f106686m;
        if (map != null) {
            return map;
        }
        TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        f106686m = treeMap;
        treeMap.put("OMX.Nvidia.h264.decode", 800);
        f106686m.put("OMX.Nvidia.h264.decode.secure", 300);
        f106686m.put("OMX.Intel.hw_vd.h264", 801);
        f106686m.put("OMX.Intel.VideoDecoder.AVC", 800);
        f106686m.put("OMX.qcom.video.decoder.avc", 800);
        f106686m.put("OMX.ittiam.video.decoder.avc", 0);
        f106686m.put("OMX.SEC.avc.dec", 800);
        f106686m.put("OMX.SEC.AVC.Decoder", 799);
        f106686m.put("OMX.SEC.avcdec", 798);
        f106686m.put("OMX.SEC.avc.sw.dec", 200);
        f106686m.put("OMX.SEC.hevc.sw.dec", 200);
        f106686m.put("OMX.Exynos.avc.dec", 800);
        f106686m.put("OMX.Exynos.AVC.Decoder", 799);
        f106686m.put("OMX.k3.video.decoder.avc", 800);
        f106686m.put("OMX.IMG.MSVDX.Decoder.AVC", 800);
        f106686m.put("OMX.TI.DUCATI1.VIDEO.DECODER", 800);
        f106686m.put("OMX.rk.video_decoder.avc", 800);
        f106686m.put("OMX.amlogic.avc.decoder.awesome", 800);
        f106686m.put("OMX.MARVELL.VIDEO.HW.CODA7542DECODER", 800);
        f106686m.put("OMX.MARVELL.VIDEO.H264DECODER", 200);
        f106686m.remove("OMX.Action.Video.Decoder");
        f106686m.remove("OMX.allwinner.video.decoder.avc");
        f106686m.remove("OMX.BRCM.vc4.decoder.avc");
        f106686m.remove("OMX.brcm.video.h264.hw.decoder");
        f106686m.remove("OMX.brcm.video.h264.decoder");
        f106686m.remove("OMX.cosmo.video.decoder.avc");
        f106686m.remove("OMX.duos.h264.decoder");
        f106686m.remove("OMX.hantro.81x0.video.decoder");
        f106686m.remove("OMX.hantro.G1.video.decoder");
        f106686m.remove("OMX.hisi.video.decoder");
        f106686m.remove("OMX.LG.decoder.video.avc");
        f106686m.remove("OMX.MS.AVC.Decoder");
        f106686m.remove("OMX.RENESAS.VIDEO.DECODER.H264");
        f106686m.remove("OMX.RTK.video.decoder");
        f106686m.remove("OMX.sprd.h264.decoder");
        f106686m.remove("OMX.ST.VFM.H264Dec");
        f106686m.remove("OMX.vpu.video_decoder.avc");
        f106686m.remove("OMX.WMT.decoder.avc");
        f106686m.remove("OMX.bluestacks.hw.decoder");
        f106686m.put("OMX.google.h264.decoder", 200);
        f106686m.put("OMX.google.h264.lc.decoder", 200);
        f106686m.put("OMX.k3.ffmpeg.decoder", 200);
        f106686m.put("OMX.ffmpeg.video.decoder", 200);
        f106686m.put("OMX.sprd.soft.h264.decoder", 200);
        return f106686m;
    }

    /* renamed from: b */
    public static String m113659b(int i11) {
        if (i11 == 1) {
            return "1";
        }
        if (i11 == 2) {
            return "1b";
        }
        switch (i11) {
            case 4:
                return "11";
            case 8:
                return "12";
            case 16:
                return "13";
            case 32:
                return "2";
            case 64:
                return "21";
            case 128:
                return "22";
            case 256:
                return "3";
            case 512:
                return "31";
            case 1024:
                return "32";
            case 2048:
                return "4";
            case 4096:
                return "41";
            case 8192:
                return RoomMasterTable.DEFAULT_ID;
            case 16384:
                return "5";
            case 32768:
                return "51";
            case 65536:
                return "52";
            default:
                return "0";
        }
    }

    @TargetApi(16)
    /* renamed from: a */
    public static C28268f m113655a(MediaCodecInfo mediaCodecInfo, String str) {
        int iIntValue;
        if (mediaCodecInfo == null) {
            return null;
        }
        String name = mediaCodecInfo.getName();
        if (TextUtils.isEmpty(name)) {
            return null;
        }
        String lowerCase = name.toLowerCase(Locale.US);
        if (!lowerCase.startsWith("omx.")) {
            iIntValue = 100;
        } else if (lowerCase.startsWith("omx.pv") || lowerCase.startsWith("omx.google.") || lowerCase.startsWith("omx.ffmpeg.") || lowerCase.startsWith("omx.k3.ffmpeg.") || lowerCase.startsWith("omx.avcodec.")) {
            iIntValue = 200;
        } else if (lowerCase.startsWith("omx.ittiam.")) {
            iIntValue = 0;
        } else if (lowerCase.startsWith("omx.mtk.")) {
            iIntValue = 800;
        } else {
            Integer num = m113658a().get(lowerCase);
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 600;
                try {
                    if (mediaCodecInfo.getCapabilitiesForType(str) != null) {
                        iIntValue = 700;
                    }
                } catch (Throwable unused) {
                }
            }
        }
        C28268f c28268f = new C28268f();
        c28268f.f106687i = mediaCodecInfo;
        c28268f.f106688j = iIntValue;
        c28268f.f106689k = str;
        return c28268f;
    }

    @TargetApi(16)
    /* renamed from: a */
    public void m113660a(String str) {
        int iMax;
        int iMax2;
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        try {
            MediaCodecInfo.CodecCapabilities capabilitiesForType = this.f106687i.getCapabilitiesForType(str);
            if (capabilitiesForType == null || (codecProfileLevelArr = capabilitiesForType.profileLevels) == null) {
                iMax = 0;
                iMax2 = 0;
            } else {
                iMax = 0;
                iMax2 = 0;
                for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : codecProfileLevelArr) {
                    if (codecProfileLevel != null) {
                        iMax = Math.max(iMax, codecProfileLevel.profile);
                        iMax2 = Math.max(iMax2, codecProfileLevel.level);
                    }
                }
            }
            Log.i(f106685l, String.format(Locale.US, "%s", m113657a(iMax, iMax2)));
        } catch (Throwable unused) {
            Log.i(f106685l, "profile-level: exception");
        }
    }

    /* renamed from: a */
    public static String m113657a(int i11, int i12) {
        return String.format(Locale.US, " %s Profile Level %s (%d,%d)", m113656a(i11), m113659b(i12), Integer.valueOf(i11), Integer.valueOf(i12));
    }

    /* renamed from: a */
    public static String m113656a(int i11) {
        if (i11 == 1) {
            return "Baseline";
        }
        if (i11 == 2) {
            return "Main";
        }
        if (i11 == 4) {
            return "Extends";
        }
        if (i11 == 8) {
            return "High";
        }
        if (i11 == 16) {
            return "High10";
        }
        if (i11 == 32) {
            return "High422";
        }
        if (i11 != 64) {
            return "Unknown";
        }
        return "High444";
    }
}
