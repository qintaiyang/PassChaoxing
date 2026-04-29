package com.alibaba.sdk.android.httpdns.p067i;

import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import p284n2.C6273f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.sdk.android.httpdns.i.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final /* synthetic */ class C3820j {
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static void m8251a(InterfaceC3815e interfaceC3815e, String str) throws UnknownHostException {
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
                StringBuilder sb = new StringBuilder();
                int iMo8225a = interfaceC3815e.mo8225a();
                if ((iMo8225a & 1) == 1) {
                    for (int i9 = 0; i9 != arrayList2.size(); i9++) {
                        sb.append((String) arrayList2.get(i9));
                        if (i9 != arrayList2.size() - 1) {
                            sb.append(",");
                        }
                    }
                }
                if ((iMo8225a & 2) == 2) {
                    if (!arrayList3.isEmpty() && sb.length() > 0) {
                        sb.append(C6273f.f19308b);
                    }
                    for (int i10 = 0; i10 != arrayList3.size(); i10++) {
                        sb.append((String) arrayList3.get(i10));
                        if (i10 != arrayList3.size() - 1) {
                            sb.append(",");
                        }
                    }
                }
                if (interfaceC3815e instanceof AbstractC3816f) {
                    ((AbstractC3816f) interfaceC3815e).mo8223d(sb.toString());
                }
            }
        } catch (Exception unused) {
        }
    }
}
