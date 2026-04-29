package com.fanzhou.util;

import android.content.Context;
import android.os.Build;
import android.util.DisplayMetrics;
import com.chaoxing.android.log.C6335d;
import com.taobao.accs.common.Constants;
import com.umeng.ccg.C30869a;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.List;
import org.apache.http.NameValuePair;
import org.apache.http.message.BasicNameValuePair;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.fanzhou.util.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C26098d {
    /* renamed from: a */
    public static List<NameValuePair> m106599a(Context context) {
        ArrayList arrayList = new ArrayList();
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        arrayList.add(new BasicNameValuePair("density", String.valueOf(displayMetrics.density)));
        arrayList.add(new BasicNameValuePair("densityDpi", String.valueOf(displayMetrics.densityDpi)));
        arrayList.add(new BasicNameValuePair("scaledDensity", String.valueOf(displayMetrics.densityDpi)));
        arrayList.add(new BasicNameValuePair("heightPixels", String.valueOf(displayMetrics.heightPixels)));
        arrayList.add(new BasicNameValuePair("widthPixels", String.valueOf(displayMetrics.widthPixels)));
        arrayList.add(new BasicNameValuePair("xdpi", String.valueOf(displayMetrics.xdpi)));
        arrayList.add(new BasicNameValuePair("ydpi", String.valueOf(displayMetrics.ydpi)));
        return arrayList;
    }

    /* renamed from: b */
    public static List<NameValuePair> m106600b(Context context) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new BasicNameValuePair("cpuAbi", Build.CPU_ABI));
        arrayList.add(new BasicNameValuePair("cpuAbi2", Build.CPU_ABI2));
        arrayList.add(new BasicNameValuePair(Constants.KEY_MODEL, Build.MODEL));
        return arrayList;
    }

    /* renamed from: d */
    public static List<NameValuePair> m106602d(Context context) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new BasicNameValuePair("osVersion", Build.VERSION.RELEASE));
        arrayList.add(new BasicNameValuePair(C30869a.f118770u, String.valueOf(Build.VERSION.SDK_INT)));
        return arrayList;
    }

    /* renamed from: c */
    public static String m106601c() throws SocketException {
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            while (networkInterfaces.hasMoreElements()) {
                Enumeration<InetAddress> inetAddresses = networkInterfaces.nextElement().getInetAddresses();
                while (inetAddresses.hasMoreElements()) {
                    InetAddress inetAddressNextElement = inetAddresses.nextElement();
                    if (!inetAddressNextElement.isLoopbackAddress() && !inetAddressNextElement.isLinkLocalAddress()) {
                        return inetAddressNextElement.getHostAddress().toString();
                    }
                }
            }
            return null;
        } catch (SocketException e11) {
            C6335d.m22919d().mo22955z("WifiPreference IpAddress", e11);
            return null;
        }
    }
}
