package com.networkbench.agent.impl.plugin.traceroute;

import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.plugin.traceroute.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29620b {

    /* renamed from: a */
    protected static InterfaceC29242e f111883a = C29243f.m117462a();

    /* renamed from: d */
    private static final String f111884d = "traceroute to";

    /* renamed from: b */
    int f111885b = -1;

    /* renamed from: c */
    String f111886c = "";

    /* renamed from: a */
    public String m119136a() {
        return this.f111886c;
    }

    /* renamed from: b */
    public int m119137b() {
        return this.f111885b;
    }

    /* renamed from: c */
    public String m119138c() {
        String strSubstring;
        try {
        } catch (Throwable th2) {
            f111883a.mo117455a("parseIpFromResult error", th2);
        }
        if (this.f111886c.contains(f111884d)) {
            String str = this.f111886c.split("\n")[0];
            f111883a.mo117454a("hostInfo:" + str);
            strSubstring = str.substring(str.indexOf("(") + 1, str.indexOf(")"));
        } else {
            strSubstring = "";
        }
        return strSubstring == null ? "" : strSubstring;
    }

    /* renamed from: d */
    public ArrayList<String> m119139d() {
        ArrayList<String> arrayList = new ArrayList<>();
        try {
            String[] strArrSplit = this.f111886c.split("\n");
            if (strArrSplit.length > 1) {
                for (int i11 = 1; i11 < strArrSplit.length; i11++) {
                    arrayList.add(strArrSplit[i11]);
                }
            }
            return arrayList;
        } catch (Exception e11) {
            f111883a.mo117455a("parseDetailFromResult error", e11);
            return arrayList;
        }
    }
}
