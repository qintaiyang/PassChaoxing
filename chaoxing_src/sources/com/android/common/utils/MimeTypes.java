package com.android.common.utils;

import com.alibaba.android.arouter.utils.C3734b;
import com.chaoxing.mobile.C19747o;
import com.chaoxing.router.reader.bean.BookFormat;
import com.ksyun.media.streamer.encoder.AudioEncodeFormat;
import java.util.Locale;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class MimeTypes {
    private static final String[][] MIME_MapTable = {new String[]{".3gp", "video/3gpp"}, new String[]{".apk", "application/vnd.android.package-archive"}, new String[]{".asf", "video/x-ms-asf"}, new String[]{".avi", "video/x-msvideo"}, new String[]{".bin", "application/octet-stream"}, new String[]{".bmp", "image/bmp"}, new String[]{".c", "text/plain"}, new String[]{".class", "application/octet-stream"}, new String[]{".conf", "text/plain"}, new String[]{".cpp", "text/plain"}, new String[]{".doc", "application/msword"}, new String[]{".docx", "application/vnd.openxmlformats-officedocument.wordprocessingml.document"}, new String[]{".xls", "application/vnd.ms-excel"}, new String[]{".xlsx", "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"}, new String[]{".exe", "application/octet-stream"}, new String[]{".gif", "image/gif"}, new String[]{".gtar", "application/x-gtar"}, new String[]{".gz", "application/x-gzip"}, new String[]{".h", "text/plain"}, new String[]{".htm", "text/html"}, new String[]{".html", "text/html"}, new String[]{".jar", "application/java-archive"}, new String[]{".java", "text/plain"}, new String[]{".jpeg", "image/jpeg"}, new String[]{C19747o.f72588d, "image/jpeg"}, new String[]{".js", "application/x-javascript"}, new String[]{".log", "text/plain"}, new String[]{".m3u", "audio/x-mpegurl"}, new String[]{".m4a", AudioEncodeFormat.MIME_AAC}, new String[]{".m4b", AudioEncodeFormat.MIME_AAC}, new String[]{".m4p", AudioEncodeFormat.MIME_AAC}, new String[]{".m4u", "video/vnd.mpegurl"}, new String[]{".m4v", "video/x-m4v"}, new String[]{".mov", "video/quicktime"}, new String[]{".mp2", "audio/x-mpeg"}, new String[]{".mp3", "audio/x-mpeg"}, new String[]{".mp4", "video/mp4"}, new String[]{".mpc", "application/vnd.mpohun.certificate"}, new String[]{".mpe", "video/mpeg"}, new String[]{".mpeg", "video/mpeg"}, new String[]{".mpg", "video/mpeg"}, new String[]{".mpg4", "video/mp4"}, new String[]{".mpga", "audio/mpeg"}, new String[]{".msg", "application/vnd.ms-outlook"}, new String[]{".ogg", "audio/ogg"}, new String[]{BookFormat.FORMAT_PDF, "application/pdf"}, new String[]{".png", "image/png"}, new String[]{".pps", "application/vnd.ms-powerpoint"}, new String[]{".ppt", "application/vnd.ms-powerpoint"}, new String[]{".pptx", "application/vnd.openxmlformats-officedocument.presentationml.presentation"}, new String[]{".prop", "text/plain"}, new String[]{".rc", "text/plain"}, new String[]{".rmvb", "audio/x-pn-realaudio"}, new String[]{".rtf", "application/rtf"}, new String[]{".sh", "text/plain"}, new String[]{".tar", "application/x-tar"}, new String[]{".tgz", "application/x-compressed"}, new String[]{BookFormat.FORMAT_TXT, "text/plain"}, new String[]{".wav", "audio/x-wav"}, new String[]{".wma", "audio/x-ms-wma"}, new String[]{".wmv", "audio/x-ms-wmv"}, new String[]{".wps", "application/vnd.ms-works"}, new String[]{".xml", "text/plain"}, new String[]{".z", "application/x-compress"}, new String[]{".zip", "application/x-zip-compressed"}, new String[]{"", "*/*"}};

    public static String getMIMEType(String fName) {
        String lowerCase;
        int iLastIndexOf = fName.lastIndexOf(C3734b.f7400h);
        String str = "*/*";
        if (iLastIndexOf < 0 || (lowerCase = fName.substring(iLastIndexOf, fName.length()).toLowerCase(Locale.getDefault())) == "") {
            return "*/*";
        }
        int i11 = 0;
        while (true) {
            String[][] strArr = MIME_MapTable;
            if (i11 >= strArr.length) {
                return str;
            }
            if (lowerCase.equals(strArr[i11][0])) {
                str = strArr[i11][1];
            }
            i11++;
        }
    }

    public static String getMIMETypeByFileType(String fType) {
        String str = "*/*";
        if (fType != null && !"".equals(fType.trim())) {
            if (!fType.startsWith(C3734b.f7400h)) {
                fType = C3734b.f7400h + fType;
            }
            int i11 = 0;
            while (true) {
                String[][] strArr = MIME_MapTable;
                if (i11 >= strArr.length) {
                    break;
                }
                if (fType.equals(strArr[i11][0])) {
                    str = strArr[i11][1];
                }
                i11++;
            }
        }
        return str;
    }
}
