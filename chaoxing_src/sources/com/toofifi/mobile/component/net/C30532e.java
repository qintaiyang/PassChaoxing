package com.toofifi.mobile.component.net;

import com.xiaomi.mipush.sdk.Constants;
import fi.iki.elonen.NanoHTTPD;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.apache.http.HttpHeaders;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.toofifi.mobile.component.net.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30532e extends NanoHTTPD {

    /* renamed from: m */
    public File f116323m;

    public C30532e(File file) {
        super(6898);
        this.f116323m = file;
    }

    @Override // fi.iki.elonen.NanoHTTPD
    /* renamed from: d */
    public NanoHTTPD.Response mo123857d(NanoHTTPD.InterfaceC33082m interfaceC33082m) throws NumberFormatException, IOException {
        long j11;
        String str;
        NanoHTTPD.Response responseM134339b;
        StringBuilder sb2;
        String str2;
        NanoHTTPD.Response.Status status;
        String str3;
        NanoHTTPD.Response responseM134340c;
        long j12;
        int iIndexOf;
        long j13;
        NanoHTTPD.C33081l c33081l = (NanoHTTPD.C33081l) interfaceC33082m;
        Map<String, String> mapM134392e = c33081l.m134392e();
        Map<String, String> mapM134400m = c33081l.m134400m();
        String strM134399l = c33081l.m134399l();
        System.out.println(c33081l.m134389b() + " '" + strM134399l + "' ");
        for (String str4 : mapM134392e.keySet()) {
            System.out.println("  header: '" + str4 + "' = '" + mapM134392e.get(str4) + "'");
        }
        HashMap map = (HashMap) mapM134400m;
        for (String str5 : map.keySet()) {
            System.out.println("  parms: '" + str5 + "' = '" + ((String) map.get(str5)) + "'");
        }
        Map mapUnmodifiableMap = Collections.unmodifiableMap(mapM134392e);
        String strReplace = strM134399l.trim().replace(File.separatorChar, '/');
        if (strReplace.indexOf(63) >= 0) {
            strReplace = strReplace.substring(0, strReplace.indexOf(63));
        }
        if (strReplace.contains("../")) {
            return NanoHTTPD.m134340c(NanoHTTPD.Response.Status.FORBIDDEN, "text/plain", "FORBIDDEN: ");
        }
        File file = new File(this.f116323m, strReplace);
        if (!file.exists()) {
            return NanoHTTPD.m134340c(NanoHTTPD.Response.Status.NOT_FOUND, "text/plain", "Error 404, file not found.");
        }
        int iLastIndexOf = strReplace.lastIndexOf(46);
        String str6 = iLastIndexOf >= 0 ? NanoHTTPD.m134345i().get(strReplace.substring(iLastIndexOf + 1).toLowerCase()) : null;
        if (str6 == null) {
            str6 = "application/octet-stream";
        }
        try {
            String hexString = Integer.toHexString((file.getAbsolutePath() + file.lastModified() + "" + file.length()).hashCode());
            String strSubstring = (String) mapUnmodifiableMap.get("range");
            long j14 = -1;
            if (strSubstring == null || !strSubstring.startsWith("bytes=") || (iIndexOf = (strSubstring = strSubstring.substring(6)).indexOf(45)) <= 0) {
                j11 = 0;
            } else {
                try {
                    j13 = Long.parseLong(strSubstring.substring(0, iIndexOf));
                    try {
                        j14 = Long.parseLong(strSubstring.substring(iIndexOf + 1));
                    } catch (NumberFormatException unused) {
                    }
                } catch (NumberFormatException unused2) {
                    j13 = 0;
                }
                j11 = j13;
            }
            String str7 = (String) mapUnmodifiableMap.get("if-range");
            boolean z11 = str7 == null || hexString.equals(str7);
            String str8 = (String) mapUnmodifiableMap.get("if-none-match");
            boolean z12 = str8 != null && ("*".equals(str8) || str8.equals(hexString));
            long length = file.length();
            boolean z13 = z11;
            if (!z13 || strSubstring == null || j11 < 0 || j11 >= length) {
                str = hexString;
                if (!z13 || strSubstring == null || j11 < length) {
                    if ((strSubstring != null || !z12) && (z13 || !z12)) {
                        responseM134339b = NanoHTTPD.m134339b(NanoHTTPD.Response.Status.OK, str6, new FileInputStream(file), (int) file.length());
                        responseM134339b.m134370v("Accept-Ranges", "bytes");
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append("");
                        sb2 = sb3;
                        str2 = "Content-Length";
                        sb2.append(length);
                        responseM134339b.m134370v(str2, sb2.toString());
                        responseM134340c = responseM134339b;
                    }
                    status = NanoHTTPD.Response.Status.NOT_MODIFIED;
                    responseM134340c = NanoHTTPD.m134340c(status, str6, "");
                } else {
                    responseM134339b = NanoHTTPD.m134340c(NanoHTTPD.Response.Status.RANGE_NOT_SATISFIABLE, "text/plain", "");
                    sb2 = new StringBuilder();
                    str3 = "bytes */";
                    sb2.append(str3);
                    str2 = "Content-Range";
                    sb2.append(length);
                    responseM134339b.m134370v(str2, sb2.toString());
                    responseM134340c = responseM134339b;
                }
            } else if (z12) {
                status = NanoHTTPD.Response.Status.NOT_MODIFIED;
                str = hexString;
                responseM134340c = NanoHTTPD.m134340c(status, str6, "");
            } else {
                if (j14 < 0) {
                    j14 = length - 1;
                }
                long j15 = (j14 - j11) + 1;
                if (j15 < 0) {
                    str = hexString;
                    j12 = 0;
                } else {
                    str = hexString;
                    j12 = j15;
                }
                FileInputStream fileInputStream = new FileInputStream(file);
                fileInputStream.skip(j11);
                responseM134339b = NanoHTTPD.m134339b(NanoHTTPD.Response.Status.PARTIAL_CONTENT, str6, fileInputStream, j12);
                responseM134339b.m134370v("Accept-Ranges", "bytes");
                responseM134339b.m134370v("Content-Length", "" + j12);
                sb2 = new StringBuilder();
                sb2.append("bytes ");
                sb2.append(j11);
                sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                sb2.append(j14);
                str3 = "/";
                sb2.append(str3);
                str2 = "Content-Range";
                sb2.append(length);
                responseM134339b.m134370v(str2, sb2.toString());
                responseM134340c = responseM134339b;
            }
            responseM134340c.m134370v(HttpHeaders.ETAG, str);
            return responseM134340c;
        } catch (IOException unused3) {
            return NanoHTTPD.m134340c(NanoHTTPD.Response.Status.FORBIDDEN, "text/plain", "Reading file failed. ");
        }
    }

    static {
        NanoHTTPD.m134345i();
    }
}
