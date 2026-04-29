package u20;

import android.app.Activity;
import android.content.Context;
import android.net.DhcpInfo;
import android.net.wifi.WifiManager;
import android.text.TextUtils;
import android.util.Log;
import com.alibaba.android.arouter.utils.C3734b;
import com.danikula.videocache.C25467i;
import com.toofifi.mobile.smallball.C30610c;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: u20.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C40427g {

    /* renamed from: a */
    public static int f147537a;

    /* renamed from: o */
    public static String f147551o;

    /* renamed from: p */
    public static String f147552p;

    /* renamed from: b */
    public static ConcurrentHashMap<String, C30610c> f147538b = new ConcurrentHashMap<>();

    /* renamed from: c */
    public static Lock f147539c = new ReentrantLock();

    /* renamed from: d */
    public static int f147540d = 0;

    /* renamed from: e */
    public static int f147541e = 0;

    /* renamed from: f */
    public static int f147542f = 0;

    /* renamed from: g */
    public static int f147543g = 0;

    /* renamed from: h */
    public static Lock f147544h = new ReentrantLock();

    /* renamed from: i */
    public static int f147545i = 0;

    /* renamed from: j */
    public static Lock f147546j = new ReentrantLock();

    /* renamed from: k */
    public static Lock f147547k = new ReentrantLock();

    /* renamed from: l */
    public static int f147548l = 0;

    /* renamed from: m */
    public static int f147549m = 0;

    /* renamed from: n */
    public static int f147550n = 0;

    /* renamed from: q */
    public static List<Activity> f147553q = new ArrayList();

    /* renamed from: a */
    public static int m164304a() {
        f147539c.lock();
        int size = f147538b.size();
        f147539c.unlock();
        return size;
    }

    /* renamed from: b */
    public static int m164305b(Activity activity) {
        int size = f147553q.size();
        for (int i11 = 0; i11 < f147553q.size(); i11++) {
            Activity activity2 = f147553q.get(i11);
            Log.e("activity_stack", "finishAllActivity() activity=" + activity2.getLocalClassName() + ",t_activity=" + activity.getLocalClassName());
            if (!activity2.getLocalClassName().equals(activity.getLocalClassName())) {
                activity2.finish();
            }
        }
        return size;
    }

    /* renamed from: d */
    public static List<C30610c> m164307d() {
        ArrayList arrayList = new ArrayList();
        f147539c.lock();
        int size = f147538b.size();
        for (int i11 = 0; i11 < size; i11++) {
            Iterator<Map.Entry<String, C30610c>> it = f147538b.entrySet().iterator();
            while (true) {
                if (it.hasNext()) {
                    Map.Entry<String, C30610c> next = it.next();
                    if (i11 == next.getValue().f116869h) {
                        arrayList.add(next.getValue());
                        break;
                    }
                }
            }
        }
        f147539c.unlock();
        return arrayList;
    }

    /* renamed from: e */
    public static void m164308e(int i11) {
        f147547k.lock();
        f147547k.unlock();
    }

    /* renamed from: f */
    public static void m164309f(Activity activity) {
        f147553q.add(activity);
    }

    /* renamed from: h */
    public static int m164311h() {
        f147546j.lock();
        int i11 = f147545i;
        f147546j.unlock();
        return i11;
    }

    /* renamed from: i */
    public static void m164312i(int i11) {
        f147546j.lock();
        f147545i = i11;
        f147546j.unlock();
    }

    /* renamed from: j */
    public static void m164313j(Activity activity) {
        f147553q.remove(activity);
    }

    /* renamed from: k */
    public static boolean m164314k(String str) {
        Pattern patternCompile = Pattern.compile("^(([0-9]|[1-9][0-9]|1[0-9]{2}|2[0-4][0-9]|25[0-5])\\.){3}([0-9]|[1-9][0-9]|1[0-9]{2}|2[0-4][0-9]|25[0-5])$");
        if (str == null || str.equals("")) {
            return false;
        }
        return patternCompile.matcher(str).matches();
    }

    /* renamed from: l */
    public static int m164315l() {
        f147544h.lock();
        int i11 = f147543g;
        f147544h.unlock();
        return i11;
    }

    /* renamed from: c */
    public static InetAddress m164306c(Context context) {
        DhcpInfo dhcpInfo = ((WifiManager) context.getSystemService("wifi")).getDhcpInfo();
        if (dhcpInfo == null) {
            return InetAddress.getByName("255.255.255.255");
        }
        if (dhcpInfo.gateway == 0) {
            int i11 = (dhcpInfo.ipAddress & 16777215) | (-16777216);
            return InetAddress.getByName((i11 & 255) + C3734b.f7400h + ((i11 >> 8) & 255) + C3734b.f7400h + ((i11 >> 16) & 255) + C3734b.f7400h + 255);
        }
        int i12 = dhcpInfo.ipAddress;
        int i13 = dhcpInfo.netmask;
        int i14 = (~i13) | (i12 & i13);
        byte[] bArr = new byte[4];
        for (int i15 = 0; i15 < 4; i15++) {
            bArr[i15] = (byte) ((i14 >> (i15 * 8)) & 255);
        }
        return InetAddress.getByAddress(bArr);
    }

    /* renamed from: g */
    public static boolean m164310g(String str) throws SocketException {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            while (networkInterfaces.hasMoreElements()) {
                String name = networkInterfaces.nextElement().getName();
                String hostAddress = null;
                if (name != null) {
                    try {
                        NetworkInterface byName = NetworkInterface.getByName(name);
                        if (byName != null) {
                            Enumeration<InetAddress> inetAddresses = byName.getInetAddresses();
                            while (inetAddresses.hasMoreElements()) {
                                InetAddress inetAddressNextElement = inetAddresses.nextElement();
                                if (inetAddressNextElement instanceof Inet4Address) {
                                    hostAddress = inetAddressNextElement.getHostAddress();
                                    if (!C25467i.f97028i.equals(hostAddress)) {
                                        break;
                                    }
                                }
                            }
                        }
                    } catch (Exception e11) {
                        e11.printStackTrace();
                    }
                }
                if (str.equalsIgnoreCase(hostAddress)) {
                    return true;
                }
            }
            return false;
        } catch (Exception e12) {
            e12.printStackTrace();
            return false;
        }
    }
}
