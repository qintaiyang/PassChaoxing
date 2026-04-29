package io.agora.rtc2.video;

import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
class VideoCaptureFormatParser {
    public static VideoCaptureFormat[] fromString(String str) {
        VideoCaptureFormat videoCaptureFormatFromString;
        if (str == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (String str2 : str.split("/")) {
            if (str2 != null && !str2.isEmpty() && (videoCaptureFormatFromString = VideoCaptureFormat.fromString(str2)) != null) {
                arrayList.add(videoCaptureFormatFromString);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return (VideoCaptureFormat[]) arrayList.toArray(new VideoCaptureFormat[arrayList.size()]);
    }

    public static String toString(VideoCaptureFormat[] videoCaptureFormatArr) {
        String str = "";
        if (videoCaptureFormatArr == null) {
            return "";
        }
        for (int i11 = 0; i11 < videoCaptureFormatArr.length; i11++) {
            str = str + videoCaptureFormatArr[i11].toString();
            if (i11 != videoCaptureFormatArr.length - 1) {
                str = str + "/";
            }
        }
        return str;
    }
}
