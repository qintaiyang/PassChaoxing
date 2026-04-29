package com.alibaba.sdk.android.httpdns.p100i;

import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.sdk.android.httpdns.i.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final /* synthetic */ class C4346j {
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static void m11533a(InterfaceC4341e interfaceC4341e, String str) throws UnknownHostException {
        String hostAddress;
        ArrayList arrayList;
        try {
            InetAddress[] allByName = InetAddress.getAllByName(str);
            if (allByName != null && allByName.length > 0) {
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                for (InetAddress inetAddress : allByName) {
                    if (inetAddress instanceof Inet4Address) {
                        hostAddress = inetAddress.getHostAddress();
                        arrayList = arrayList2;
                    } else if (inetAddress instanceof Inet6Address) {
                        hostAddress = inetAddress.getHostAddress();
                        arrayList = arrayList3;
                    }
                    arrayList.add(hostAddress);
                }
                StringBuilder sb2 = new StringBuilder();
                int iMo11507a = interfaceC4341e.mo11507a();
                if ((iMo11507a & 1) == 1) {
                    for (int i11 = 0; i11 != arrayList2.size(); i11++) {
                        sb2.append((String) arrayList2.get(i11));
                        if (i11 != arrayList2.size() - 1) {
                            sb2.append(",");
                        }
                    }
                }
                if ((iMo11507a & 2) == 2) {
                    if (!arrayList3.isEmpty() && sb2.length() > 0) {
                        sb2.append(";");
                    }
                    for (int i12 = 0; i12 != arrayList3.size(); i12++) {
                        sb2.append((String) arrayList3.get(i12));
                        if (i12 != arrayList3.size() - 1) {
                            sb2.append(",");
                        }
                    }
                }
                if (interfaceC4341e instanceof AbstractC4342f) {
                    ((AbstractC4342f) interfaceC4341e).mo11505d(sb2.toString());
                }
            }
        } catch (Exception unused) {
        }
    }
}
