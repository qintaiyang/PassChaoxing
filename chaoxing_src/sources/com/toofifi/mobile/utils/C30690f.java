package com.toofifi.mobile.utils;

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import com.alibaba.android.arouter.utils.C3734b;
import com.chaoxing.router.reader.bean.BookFormat;
import com.danikula.videocache.C25467i;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.toofifi.mobile.utils.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30690f {
    /* JADX WARN: Not initialized variable reg: 1, insn: 0x003c: MOVE (r0 I:??[OBJECT, ARRAY]) = (r1 I:??[OBJECT, ARRAY]) (LINE:60), block:B:11:0x003c */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0054 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m124474b(String str) throws Throwable {
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2;
        BufferedReader bufferedReader3 = null;
        try {
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("getprop " + str).getInputStream()), 1024);
                try {
                    String line = bufferedReader.readLine();
                    bufferedReader.close();
                    try {
                        bufferedReader.close();
                        return line;
                    } catch (IOException e11) {
                        e11.printStackTrace();
                        return line;
                    }
                } catch (IOException e12) {
                    e = e12;
                    e.printStackTrace();
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (IOException e13) {
                            e13.printStackTrace();
                        }
                    }
                    return null;
                }
            } catch (Throwable th2) {
                th = th2;
                bufferedReader3 = bufferedReader2;
                if (bufferedReader3 != null) {
                    try {
                        bufferedReader3.close();
                    } catch (IOException e14) {
                        e14.printStackTrace();
                    }
                }
                throw th;
            }
        } catch (IOException e15) {
            e = e15;
            bufferedReader = null;
        } catch (Throwable th3) {
            th = th3;
            if (bufferedReader3 != null) {
            }
            throw th;
        }
    }

    static {
        try {
            Pattern.compile("(([01]?\\d\\d?|2[0-4]\\d|25[0-5])\\.){3}([01]?\\d\\d?|2[0-4]\\d|25[0-5])", 2);
            Pattern.compile("([0-9a-f]{1,4}:){7}([0-9a-f]){1,4}", 2);
        } catch (PatternSyntaxException unused) {
        }
    }

    /* renamed from: a */
    public static int m124473a(byte[] bArr, int i11) {
        if (i11 + 4 < bArr.length && bArr[i11] == 0 && bArr[i11 + 1] == 0 && bArr[i11 + 2] == 0 && bArr[i11 + 3] == 1) {
            return 4;
        }
        return (i11 + 3 < bArr.length && bArr[i11] == 0 && bArr[i11 + 1] == 0 && bArr[i11 + 2] == 1) ? 3 : 0;
    }

    /* renamed from: d */
    public static Map<String, String> m124476d(String str) {
        String str2;
        HashMap map = new HashMap();
        String strTrim = str.trim();
        String[] strArrSplit = strTrim.split("[?]");
        if (strTrim.length() <= 1 || strArrSplit.length <= 1 || (str2 = strArrSplit[1]) == null) {
            str2 = null;
        }
        if (str2 != null) {
            for (String str3 : str2.split("[&]")) {
                String[] strArrSplit2 = str3.split("[=]");
                if (strArrSplit2.length > 1) {
                    map.put(strArrSplit2[0], strArrSplit2[1]);
                } else {
                    String str4 = strArrSplit2[0];
                    if (str4 != "") {
                        map.put(str4, "");
                    }
                }
            }
        }
        return map;
    }

    /* renamed from: e */
    public static void m124477e(Context context, View view) {
        if (view != null) {
            ((InputMethodManager) context.getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    /* renamed from: f */
    public static boolean m124478f() {
        String str = Build.BRAND;
        return str != null && str.toLowerCase().equals("vivo");
    }

    /* renamed from: h */
    public static boolean m124480h(String str) {
        int iLastIndexOf;
        if (str == null || (iLastIndexOf = str.lastIndexOf(C3734b.f7400h)) == -1) {
            return false;
        }
        String lowerCase = str.substring(iLastIndexOf + 1).toLowerCase();
        return lowerCase.endsWith("avi") || lowerCase.endsWith("mp4") || lowerCase.endsWith("mov") || lowerCase.endsWith("mkv") || lowerCase.endsWith("3gp") || lowerCase.endsWith("mp3") || lowerCase.endsWith("wma") || lowerCase.endsWith("flac") || lowerCase.endsWith("flv") || lowerCase.endsWith("rmvb") || lowerCase.endsWith("wmv") || lowerCase.endsWith("mpg");
    }

    /* renamed from: c */
    public static String m124475c(boolean z11) throws SocketException {
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            while (networkInterfaces.hasMoreElements()) {
                Enumeration<InetAddress> inetAddresses = networkInterfaces.nextElement().getInetAddresses();
                while (inetAddresses.hasMoreElements()) {
                    InetAddress inetAddressNextElement = inetAddresses.nextElement();
                    String string = inetAddressNextElement.getHostAddress().toString();
                    boolean z12 = inetAddressNextElement instanceof Inet4Address;
                    boolean z13 = inetAddressNextElement instanceof Inet6Address;
                    System.out.println("getLocalIpAddress() ip=" + string + ", _isIpv4=" + z12 + ", _isIpv6=" + z13);
                    if (string != null && !C25467i.f97028i.equals(string) && !"::1".equals(string)) {
                        if (z11 && z13) {
                            int iIndexOf = string.indexOf(37);
                            if (iIndexOf > 0) {
                                return string.substring(0, iIndexOf);
                            }
                        } else if (z13 || !z12) {
                        }
                        return string;
                    }
                }
            }
            return null;
        } catch (SocketException unused) {
            return null;
        }
    }

    /* renamed from: g */
    public static boolean m124479g(String str) {
        String lowerCase = str.toLowerCase();
        if (!lowerCase.endsWith(".doc") && !lowerCase.endsWith(".docx") && !lowerCase.endsWith(".xls") && !lowerCase.endsWith(".xlsx") && !lowerCase.endsWith(".ppt") && !lowerCase.endsWith(".pptx") && !lowerCase.endsWith(BookFormat.FORMAT_PDF)) {
            return false;
        }
        return true;
    }
}
