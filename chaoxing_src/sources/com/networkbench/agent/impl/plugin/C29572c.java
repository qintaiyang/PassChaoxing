package com.networkbench.agent.impl.plugin;

import android.annotation.TargetApi;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.net.RouteInfo;
import android.os.Build;
import com.networkbench.agent.impl.p391d.C29245h;
import java.io.BufferedReader;
import java.lang.reflect.Method;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.text.C36700v0;
import uz.C40592d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.plugin.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29572c {

    /* renamed from: a */
    private static final String[] f111619a = {"8.8.8.8", "8.8.4.4"};

    /* renamed from: b */
    private static final String f111620b = "]: [";

    /* renamed from: c */
    private Context f111621c;

    /* renamed from: d */
    private String[] m118917d() {
        return null;
    }

    /* renamed from: a */
    public String[] m118918a() throws NoSuchMethodException, SecurityException {
        String[] strArrM118916c = m118916c();
        if (strArrM118916c != null && strArrM118916c.length > 0) {
            return strArrM118916c;
        }
        String[] strArrM118915b = m118915b();
        if (strArrM118915b != null && strArrM118915b.length > 0) {
            return strArrM118915b;
        }
        String[] strArrM118917d = m118917d();
        return (strArrM118917d == null || strArrM118917d.length <= 0) ? f111619a : strArrM118917d;
    }

    /* renamed from: b */
    private String[] m118915b() {
        try {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ConnectivityManager connectivityManager = (ConnectivityManager) this.f111621c.getSystemService("connectivity");
            if (connectivityManager != null) {
                for (Network network : connectivityManager.getAllNetworks()) {
                    if (connectivityManager.getNetworkInfo(network).isConnected()) {
                        LinkProperties linkProperties = connectivityManager.getLinkProperties(network);
                        List<InetAddress> dnsServers = linkProperties.getDnsServers();
                        if (m118914a(linkProperties)) {
                            Iterator<InetAddress> it = dnsServers.iterator();
                            while (it.hasNext()) {
                                arrayList.add(it.next().getHostAddress());
                            }
                        } else {
                            Iterator<InetAddress> it2 = dnsServers.iterator();
                            while (it2.hasNext()) {
                                arrayList2.add(it2.next().getHostAddress());
                            }
                        }
                    }
                }
            }
            if (arrayList.isEmpty()) {
                arrayList.addAll(arrayList2);
            }
            if (arrayList.size() > 0) {
                return (String[]) arrayList.toArray(new String[0]);
            }
            return null;
        } catch (Exception e11) {
            C29245h.m117484k("Exception detecting DNS servers using ConnectivityManager method" + e11.getMessage());
            return null;
        }
    }

    /* renamed from: c */
    private String[] m118916c() throws NoSuchMethodException, SecurityException {
        if (Build.VERSION.SDK_INT < 26) {
            ArrayList arrayList = new ArrayList();
            try {
                Method method = Class.forName("android.os.SystemProperties").getMethod(C40592d.f148095f, String.class);
                String[] strArr = {"net.dns1", "net.dns2", "net.dns3", "net.dns4"};
                for (int i11 = 0; i11 < 4; i11++) {
                    String str = (String) method.invoke(null, strArr[i11]);
                    if (str != null && (str.matches("^\\d+(\\.\\d+){3}$") || str.matches("^[0-9a-f]+(:[0-9a-f]*)+:[0-9a-f]+$"))) {
                        if (!arrayList.contains(str)) {
                            arrayList.add(str);
                        }
                    }
                }
                if (arrayList.size() > 0) {
                    return (String[]) arrayList.toArray(new String[0]);
                }
            } catch (Exception e11) {
                C29245h.m117484k("Exception detecting DNS servers using SystemProperties method" + e11.getMessage());
            }
        }
        return null;
    }

    public C29572c(Context context) {
        this.f111621c = context;
    }

    /* renamed from: a */
    private Set<String> m118913a(BufferedReader bufferedReader) throws Exception {
        String hostAddress;
        HashSet hashSet = new HashSet(10);
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                return hashSet;
            }
            int iIndexOf = line.indexOf(f111620b);
            if (iIndexOf != -1) {
                String strSubstring = line.substring(1, iIndexOf);
                int i11 = iIndexOf + 4;
                int length = line.length() - 1;
                if (length < i11) {
                    C29245h.m117484k("Malformed property detected: \"" + line + C36700v0.f136558b);
                } else {
                    String strSubstring2 = line.substring(i11, length);
                    if (!strSubstring2.isEmpty() && (strSubstring.endsWith(".dns") || strSubstring.endsWith(".dns1") || strSubstring.endsWith(".dns2") || strSubstring.endsWith(".dns3") || strSubstring.endsWith(".dns4"))) {
                        InetAddress byName = InetAddress.getByName(strSubstring2);
                        if (byName != null && (hostAddress = byName.getHostAddress()) != null && hostAddress.length() != 0) {
                            hashSet.add(hostAddress);
                        }
                    }
                }
            }
        }
    }

    @TargetApi(21)
    /* renamed from: a */
    private boolean m118914a(LinkProperties linkProperties) {
        Iterator<RouteInfo> it = linkProperties.getRoutes().iterator();
        while (it.hasNext()) {
            if (it.next().isDefaultRoute()) {
                return true;
            }
        }
        return false;
    }
}
