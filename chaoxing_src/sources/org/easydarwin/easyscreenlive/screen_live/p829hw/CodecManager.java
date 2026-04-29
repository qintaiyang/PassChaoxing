package org.easydarwin.easyscreenlive.screen_live.p829hw;

import android.annotation.SuppressLint;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import com.chaoxing.android.log.C6335d;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@SuppressLint({"InlinedApi"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class CodecManager {
    public static final String TAG = "CodecManager";
    public static final int[] SUPPORTED_COLOR_FORMATS = {21, 39, 19, 20, 2130706688};
    private static Codec[] sEncoders = null;
    private static Codec[] sDecoders = null;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Codec {
        public Integer[] formats;
        public String name;

        public Codec(String name, Integer[] formats) {
            this.name = name;
            this.formats = formats;
        }
    }

    @SuppressLint({"NewApi"})
    public static synchronized Codec[] findDecodersForMimeType(String mimeType) {
        try {
            Codec[] codecArr = sDecoders;
            if (codecArr != null) {
                return codecArr;
            }
            ArrayList arrayList = new ArrayList();
            for (int codecCount = MediaCodecList.getCodecCount() - 1; codecCount >= 0; codecCount--) {
                MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(codecCount);
                if (!codecInfoAt.isEncoder()) {
                    for (String str : codecInfoAt.getSupportedTypes()) {
                        if (str.equalsIgnoreCase(mimeType)) {
                            try {
                                MediaCodecInfo.CodecCapabilities capabilitiesForType = codecInfoAt.getCapabilitiesForType(mimeType);
                                HashSet hashSet = new HashSet();
                                int i11 = 0;
                                while (true) {
                                    int[] iArr = capabilitiesForType.colorFormats;
                                    if (i11 >= iArr.length) {
                                        break;
                                    }
                                    int i12 = iArr[i11];
                                    int i13 = 0;
                                    while (true) {
                                        int[] iArr2 = SUPPORTED_COLOR_FORMATS;
                                        if (i13 >= iArr2.length) {
                                            break;
                                        }
                                        if (i12 == iArr2[i13]) {
                                            hashSet.add(Integer.valueOf(i12));
                                            break;
                                        }
                                        i13++;
                                    }
                                    i11++;
                                }
                                arrayList.add(new Codec(codecInfoAt.getName(), (Integer[]) hashSet.toArray(new Integer[hashSet.size()])));
                            } catch (Exception e11) {
                                C6335d.m22919d().mo22908e(TAG, "", e11);
                            }
                        }
                    }
                }
            }
            sDecoders = (Codec[]) arrayList.toArray(new Codec[arrayList.size()]);
            int i14 = 0;
            while (true) {
                Codec[] codecArr2 = sDecoders;
                if (i14 >= codecArr2.length) {
                    return codecArr2;
                }
                if (codecArr2[i14].name.equalsIgnoreCase("omx.google.h264.decoder")) {
                    Codec[] codecArr3 = sDecoders;
                    Codec codec = codecArr3[0];
                    codecArr3[0] = codecArr3[i14];
                    codecArr3[i14] = codec;
                }
                i14++;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @SuppressLint({"NewApi"})
    public static synchronized Codec[] findEncodersForMimeType(String mimeType) {
        try {
            Codec[] codecArr = sEncoders;
            if (codecArr != null) {
                return codecArr;
            }
            ArrayList arrayList = new ArrayList();
            for (int codecCount = MediaCodecList.getCodecCount() - 1; codecCount >= 0; codecCount--) {
                MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(codecCount);
                if (codecInfoAt.isEncoder()) {
                    String[] supportedTypes = codecInfoAt.getSupportedTypes();
                    for (int i11 = 0; i11 < supportedTypes.length; i11++) {
                        C6335d.m22919d().mo22907e(TAG, "" + codecInfoAt.getName() + "  support:" + supportedTypes[i11]);
                        if (supportedTypes[i11].equalsIgnoreCase(mimeType)) {
                            try {
                                MediaCodecInfo.CodecCapabilities capabilitiesForType = codecInfoAt.getCapabilitiesForType(mimeType);
                                HashSet hashSet = new HashSet();
                                int i12 = 0;
                                while (true) {
                                    int[] iArr = capabilitiesForType.colorFormats;
                                    if (i12 >= iArr.length) {
                                        break;
                                    }
                                    int i13 = iArr[i12];
                                    int i14 = 0;
                                    while (true) {
                                        int[] iArr2 = SUPPORTED_COLOR_FORMATS;
                                        if (i14 >= iArr2.length) {
                                            break;
                                        }
                                        if (i13 == iArr2[i14]) {
                                            hashSet.add(Integer.valueOf(i13));
                                            break;
                                        }
                                        i14++;
                                    }
                                    i12++;
                                }
                                arrayList.add(new Codec(codecInfoAt.getName(), (Integer[]) hashSet.toArray(new Integer[hashSet.size()])));
                            } catch (Exception e11) {
                                C6335d.m22919d().mo22908e(TAG, "", e11);
                            }
                        }
                    }
                }
            }
            Codec[] codecArr2 = (Codec[]) arrayList.toArray(new Codec[arrayList.size()]);
            sEncoders = codecArr2;
            if (codecArr2.length == 0) {
                sEncoders = new Codec[]{new Codec(null, new Integer[]{0})};
            }
            return sEncoders;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public static synchronized int isSupportH264OrH265(boolean isHardwareSupport, String mimeType, int w11, int h11) {
        try {
            int i11 = -1;
            if (mimeType.equals("video/hevc") && !isHardwareSupport) {
                return -1;
            }
            for (int codecCount = MediaCodecList.getCodecCount() - 1; codecCount >= 0; codecCount--) {
                MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(codecCount);
                if (codecInfoAt.isEncoder()) {
                    if (!isHardwareSupport && codecInfoAt.getName().contains("google.h264.encoder")) {
                        i11 = codecInfoAt.getCapabilitiesForType(mimeType).getVideoCapabilities().isSizeSupported(w11, h11) ? 0 : -2;
                    } else if (isHardwareSupport && !codecInfoAt.getName().contains("google.h264.encoder")) {
                        String[] supportedTypes = codecInfoAt.getSupportedTypes();
                        for (int i12 = 0; i12 < supportedTypes.length; i12++) {
                            C6335d.m22919d().mo22907e(TAG, "" + codecInfoAt.getName() + "  support:" + supportedTypes[i12]);
                            if (supportedTypes[i12].equalsIgnoreCase(mimeType)) {
                                i11 = codecInfoAt.getCapabilitiesForType(mimeType).getVideoCapabilities().isSizeSupported(w11, h11) ? 0 : -2;
                            }
                        }
                    }
                }
            }
            return i11;
        } finally {
        }
    }
}
