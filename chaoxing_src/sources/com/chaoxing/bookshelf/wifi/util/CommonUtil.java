package com.chaoxing.bookshelf.wifi.util;

import android.content.Context;
import android.net.wifi.WifiManager;
import androidx.annotation.RequiresPermission;
import androidx.exifinterface.media.ExifInterface;
import com.chaoxing.android.log.C6335d;
import com.networkbench.agent.impl.NBSSpanMetricUnit;
import java.io.UnsupportedEncodingException;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.net.URLEncoder;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.List;
import java.util.StringTokenizer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CommonUtil {

    /* renamed from: b */
    public static final String f20848b = "application/octet-stream";

    /* renamed from: a */
    public static final DecimalFormat f20847a = new DecimalFormat("#,##0.00");

    /* renamed from: c */
    public static final List<String> f20849c = new ArrayList<String>() { // from class: com.chaoxing.bookshelf.wifi.util.CommonUtil.1
        {
            add("index.html");
            add("index.htm");
        }
    };

    /* renamed from: a */
    public static String m24458a(long btyes) {
        String[] strArr = {NBSSpanMetricUnit.Byte, "K", "M", "G", ExifInterface.GPS_DIRECTION_TRUE};
        double d11 = btyes;
        int i11 = 0;
        while (i11 < 4 && d11 >= 1024.0d) {
            d11 /= 1024.0d;
            i11++;
        }
        return f20847a.format(d11) + strArr[i11];
    }

    /* renamed from: b */
    public static String m24459b(String uri) {
        StringTokenizer stringTokenizer = new StringTokenizer(uri, "/ ", true);
        String str = "";
        while (stringTokenizer.hasMoreTokens()) {
            String strNextToken = stringTokenizer.nextToken();
            if (strNextToken.equals("/")) {
                str = str + "/";
            } else if (strNextToken.equals(" ")) {
                str = str + "%20";
            } else {
                try {
                    str = str + URLEncoder.encode(strNextToken, "UTF-8");
                } catch (UnsupportedEncodingException unused) {
                }
            }
        }
        return str;
    }

    /* renamed from: c */
    public static String m24460c(int addr) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(addr & 255);
        sb2.append('.');
        sb2.append((addr >>> 8) & 255);
        sb2.append('.');
        sb2.append((addr >>> 16) & 255);
        sb2.append('.');
        sb2.append((addr >>> 24) & 255);
        return sb2.toString();
    }

    /* renamed from: e */
    public static String m24462e(int addr) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(addr & 255);
        sb2.append('.');
        sb2.append((addr >>> 8) & 255);
        sb2.append('.');
        sb2.append((addr >>> 16) & 255);
        sb2.append('.');
        return sb2.toString();
    }

    /* renamed from: d */
    public static String m24461d(Context context) throws SocketException {
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            while (networkInterfaces != null && networkInterfaces.hasMoreElements()) {
                NetworkInterface networkInterfaceNextElement = networkInterfaces.nextElement();
                if (networkInterfaceNextElement.isUp() && !networkInterfaceNextElement.isLoopback()) {
                    Enumeration<InetAddress> inetAddresses = networkInterfaceNextElement.getInetAddresses();
                    while (inetAddresses.hasMoreElements()) {
                        InetAddress inetAddressNextElement = inetAddresses.nextElement();
                        if (!inetAddressNextElement.isLoopbackAddress() && !inetAddressNextElement.isLinkLocalAddress() && (inetAddressNextElement instanceof Inet4Address)) {
                            return inetAddressNextElement.getHostAddress();
                        }
                    }
                }
            }
            return "";
        } catch (SocketException e11) {
            C6335d.m22919d().mo22955z("CommonUtil", e11);
            return "";
        }
    }

    @RequiresPermission("android.permission.ACCESS_COARSE_LOCATION")
    /* renamed from: f */
    public static String m24463f(Context mContext) {
        return ((WifiManager) mContext.getApplicationContext().getSystemService("wifi")).getConnectionInfo().getSSID();
    }

    /* renamed from: g */
    public static boolean m24464g(Context mContext) {
        return ((WifiManager) mContext.getApplicationContext().getSystemService("wifi")).isWifiEnabled();
    }
}
