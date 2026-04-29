package com.networkbench.agent.impl.plugin.p422g.p423a;

import android.os.Build;
import java.lang.reflect.Method;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import uz.C40592d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.plugin.g.a.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C29603a {

    /* renamed from: a */
    private static final String f111785a = "<iframe src=\"";

    /* renamed from: b */
    private static final String f111786b = ".php";

    /* renamed from: c */
    private static final String f111787c = "<tr>";

    /* renamed from: d */
    private static final String f111788d = "</table>";

    /* renamed from: c */
    private static InetAddress[] m119092c() {
        return null;
    }

    /* renamed from: d */
    private static InetAddress[] m119093d() {
        InetAddress byName;
        String hostAddress;
        try {
            if (Build.VERSION.SDK_INT < 26) {
                Method method = Class.forName("android.os.SystemProperties").getMethod(C40592d.f148095f, String.class);
                ArrayList arrayList = new ArrayList(5);
                String[] strArr = {"net.dns1", "net.dns2", "net.dns3", "net.dns4"};
                for (int i11 = 0; i11 < 4; i11++) {
                    String str = (String) method.invoke(null, strArr[i11]);
                    if (str != null && str.length() != 0 && (byName = InetAddress.getByName(str)) != null && (hostAddress = byName.getHostAddress()) != null && hostAddress.length() != 0 && !arrayList.contains(byName)) {
                        arrayList.add(byName);
                    }
                }
                if (arrayList.size() > 0) {
                    return (InetAddress[]) arrayList.toArray(new InetAddress[arrayList.size()]);
                }
            }
        } catch (Throwable th2) {
            Logger.getLogger("AndroidDnsServer").log(Level.WARNING, "Exception in findDNSByReflection", th2);
        }
        return null;
    }

    /* renamed from: a */
    public static String[] m119090a() {
        InetAddress[] inetAddressArrM119093d = m119093d();
        if (inetAddressArrM119093d == null && (inetAddressArrM119093d = m119092c()) == null) {
            return new String[]{"119.29.29.29"};
        }
        int length = inetAddressArrM119093d.length;
        String[] strArr = new String[length];
        for (int i11 = 0; i11 < length; i11++) {
            String string = inetAddressArrM119093d[i11].toString();
            strArr[i11] = string;
            if (string.indexOf(47) == 0) {
                strArr[i11] = strArr[i11].substring(1);
            }
        }
        return strArr;
    }

    /* renamed from: b */
    public static String m119091b() {
        InetAddress[] inetAddressArrM119092c;
        if (m119093d() == null && (inetAddressArrM119092c = m119092c()) != null && inetAddressArrM119092c.length > 0) {
            String string = inetAddressArrM119092c[0].toString();
            if (string.indexOf(47) == 0) {
                return string.substring(1);
            }
        }
        return "";
    }
}
