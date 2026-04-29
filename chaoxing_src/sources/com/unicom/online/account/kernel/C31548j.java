package com.unicom.online.account.kernel;

import android.content.Context;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.Enumeration;

/* renamed from: com.unicom.online.account.kernel.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31548j {

    /* renamed from: a */
    private static final String f121082a = "j";

    /* renamed from: b */
    private static Boolean f121083b = Boolean.TRUE;

    /* renamed from: a */
    private static String m127457a() throws SocketException {
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            while (networkInterfaces.hasMoreElements()) {
                Enumeration<InetAddress> inetAddresses = networkInterfaces.nextElement().getInetAddresses();
                while (inetAddresses.hasMoreElements()) {
                    InetAddress inetAddressNextElement = inetAddresses.nextElement();
                    if (!inetAddressNextElement.isLoopbackAddress() && (inetAddressNextElement instanceof Inet4Address)) {
                        return inetAddressNextElement.getHostAddress();
                    }
                }
            }
            return null;
        } catch (SocketException unused) {
            return null;
        }
    }

    /* renamed from: a */
    public static String m127458a(Context context, String str, String str2) {
        try {
            String strM127462c = m127462c(context, str, str2);
            if (C31538an.m127419b(strM127462c).booleanValue()) {
                return C31551m.m127471a(context, strM127462c);
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: b */
    public static void m127461b(Context context, String str, String str2) {
        if (context != null) {
            C31551m.m127476d(context, "accessCode" + str + str2);
        }
    }

    /* renamed from: a */
    public static void m127459a(Context context) {
        if (context != null) {
            C31551m.m127476d(context, "accessCode");
        }
    }

    /* renamed from: c */
    private static String m127462c(Context context, String str, String str2) throws SocketException {
        String strM127389a = C31536al.m127389a(context);
        String strM127457a = m127457a();
        if (C31538an.m127419b(strM127457a).booleanValue()) {
            return "accessCode" + str + str2 + strM127389a + strM127457a;
        }
        return null;
    }

    /* renamed from: a */
    public static boolean m127460a(Context context, String str, String str2, String str3) throws SocketException {
        if (!C31538an.m127419b(str3).booleanValue()) {
            return false;
        }
        String strM127462c = m127462c(context, str, str2);
        if (C31538an.m127419b(strM127462c).booleanValue()) {
            return C31551m.m127473a(context, strM127462c, str3);
        }
        return false;
    }
}
