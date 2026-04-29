package p410z2;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.aliyun.ams.ipdetector.UdpConnectType;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InterfaceAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: z2.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7880b {

    /* renamed from: a */
    public static final String f24590a = "ams.Inet64Util";

    /* renamed from: c */
    public static int m26026c(Context context) {
        return m26024a(context, true);
    }

    /* renamed from: f */
    public static int m26029f(Context context) {
        return m26024a(context, false);
    }

    static {
        try {
            System.loadLibrary("ipdetector");
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    /* renamed from: a */
    public static int m26024a(Context context, boolean z9) {
        int iM26027d;
        int iM26028e = 0;
        try {
            iM26028e = m26028e();
            if (z9 && iM26028e == 3 && ((iM26027d = m26027d(context)) == 1 || iM26027d == 2)) {
                C7882d.m26036e(f24590a, "startIpStackDetect ip stack: " + iM26028e + ", new stack: " + iM26027d);
                iM26028e = iM26027d;
            }
        } catch (Throwable th) {
            C7882d.m26035d(f24590a, "[detectIpStack]error.", th);
        }
        C7882d.m26036e(f24590a, "detectIpStack ip stack: " + iM26028e + ", detectType: udp_connectcheckLocal: " + z9);
        return iM26028e;
    }

    /* renamed from: d */
    public static int m26027d(Context context) throws SocketException {
        int iIntValue;
        TreeMap treeMap = new TreeMap();
        Iterator it = Collections.list(NetworkInterface.getNetworkInterfaces()).iterator();
        while (true) {
            iIntValue = 0;
            if (!it.hasNext()) {
                break;
            }
            NetworkInterface networkInterface = (NetworkInterface) it.next();
            if (!networkInterface.getInterfaceAddresses().isEmpty()) {
                String displayName = networkInterface.getDisplayName();
                C7882d.m26036e(f24590a, "find NetworkInterface:" + displayName);
                Iterator<InterfaceAddress> it2 = networkInterface.getInterfaceAddresses().iterator();
                while (it2.hasNext()) {
                    InetAddress address = it2.next().getAddress();
                    if (address instanceof Inet6Address) {
                        Inet6Address inet6Address = (Inet6Address) address;
                        if (!m26025b(inet6Address)) {
                            C7882d.m26036e(f24590a, "Found IPv6 address:" + inet6Address.toString());
                            if ((iIntValue & 2) != 2) {
                                iIntValue |= 2;
                            }
                        }
                    } else if (address instanceof Inet4Address) {
                        Inet4Address inet4Address = (Inet4Address) address;
                        if (!m26025b(inet4Address) && !inet4Address.getHostAddress().startsWith("192.168.43.")) {
                            C7882d.m26036e(f24590a, "Found IPv4 address:" + inet4Address.toString());
                            if ((iIntValue & 1) != 1) {
                                iIntValue |= 1;
                            }
                        }
                    }
                }
                if (iIntValue != 0) {
                    treeMap.put(displayName.toLowerCase(), Integer.valueOf(iIntValue));
                }
            }
        }
        if (treeMap.isEmpty()) {
            return 0;
        }
        if (treeMap.size() == 1) {
            return ((Integer) treeMap.firstEntry().getValue()).intValue();
        }
        String str = m26031h(context) ? "wlan" : m26030g(context) ? "rmnet" : null;
        if (str != null) {
            Iterator it3 = treeMap.entrySet().iterator();
            while (true) {
                if (!it3.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it3.next();
                if (((String) entry.getKey()).startsWith(str)) {
                    iIntValue = ((Integer) entry.getValue()).intValue();
                    break;
                }
            }
        }
        return (iIntValue == 2 && treeMap.containsKey("v4-wlan0")) ? ((Integer) treeMap.remove("v4-wlan0")).intValue() | iIntValue : iIntValue;
    }

    /* renamed from: g */
    public static boolean m26030g(Context context) {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.getType() == 0;
    }

    /* renamed from: h */
    public static boolean m26031h(Context context) {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.getType() == 1;
    }

    /* renamed from: b */
    public static boolean m26025b(InetAddress inetAddress) {
        if (!inetAddress.isLoopbackAddress() && !inetAddress.isLinkLocalAddress() && !inetAddress.isAnyLocalAddress()) {
            return false;
        }
        return true;
    }

    /* renamed from: e */
    public static int m26028e() {
        boolean zM8799a = UdpConnectType.m8799a();
        if (UdpConnectType.m8800b()) {
            return (zM8799a ? 1 : 0) | 2;
        }
        return zM8799a ? 1 : 0;
    }
}
