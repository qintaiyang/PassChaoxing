package p1143z2;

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
public class C41840b {

    /* renamed from: a */
    public static final String f151864a = "ams.Inet64Util";

    /* renamed from: c */
    public static int m169214c(Context context) {
        return m169212a(context, true);
    }

    /* renamed from: f */
    public static int m169217f(Context context) {
        return m169212a(context, false);
    }

    static {
        try {
            System.loadLibrary("ipdetector");
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    /* renamed from: a */
    public static int m169212a(Context context, boolean z11) {
        int iM169215d;
        int iM169216e = 0;
        try {
            iM169216e = m169216e();
            if (z11 && iM169216e == 3 && ((iM169215d = m169215d(context)) == 1 || iM169215d == 2)) {
                C41842d.m169224e(f151864a, "startIpStackDetect ip stack: " + iM169216e + ", new stack: " + iM169215d);
                iM169216e = iM169215d;
            }
        } catch (Throwable th2) {
            C41842d.m169223d(f151864a, "[detectIpStack]error.", th2);
        }
        C41842d.m169224e(f151864a, "detectIpStack ip stack: " + iM169216e + ", detectType: udp_connectcheckLocal: " + z11);
        return iM169216e;
    }

    /* renamed from: d */
    public static int m169215d(Context context) throws SocketException {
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
                C41842d.m169224e(f151864a, "find NetworkInterface:" + displayName);
                Iterator<InterfaceAddress> it2 = networkInterface.getInterfaceAddresses().iterator();
                while (it2.hasNext()) {
                    InetAddress address = it2.next().getAddress();
                    if (address instanceof Inet6Address) {
                        Inet6Address inet6Address = (Inet6Address) address;
                        if (!m169213b(inet6Address)) {
                            C41842d.m169224e(f151864a, "Found IPv6 address:" + inet6Address.toString());
                            if ((iIntValue & 2) != 2) {
                                iIntValue |= 2;
                            }
                        }
                    } else if (address instanceof Inet4Address) {
                        Inet4Address inet4Address = (Inet4Address) address;
                        if (!m169213b(inet4Address) && !inet4Address.getHostAddress().startsWith("192.168.43.")) {
                            C41842d.m169224e(f151864a, "Found IPv4 address:" + inet4Address.toString());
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
        String str = m169219h(context) ? "wlan" : m169218g(context) ? "rmnet" : null;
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
    public static boolean m169218g(Context context) {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.getType() == 0;
    }

    /* renamed from: h */
    public static boolean m169219h(Context context) {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.getType() == 1;
    }

    /* renamed from: b */
    public static boolean m169213b(InetAddress inetAddress) {
        if (!inetAddress.isLoopbackAddress() && !inetAddress.isLinkLocalAddress() && !inetAddress.isAnyLocalAddress()) {
            return false;
        }
        return true;
    }

    /* renamed from: e */
    public static int m169216e() {
        boolean zM12080a = UdpConnectType.m12080a();
        if (UdpConnectType.m12081b()) {
            return (zM12080a ? 1 : 0) | 2;
        }
        return zM12080a ? 1 : 0;
    }
}
