package com.networkbench.agent.impl.plugin.p416a;

import android.content.Context;
import android.os.Build;
import android.telephony.CellInfo;
import android.telephony.CellInfoCdma;
import android.telephony.CellInfoGsm;
import android.telephony.CellInfoLte;
import android.telephony.CellInfoWcdma;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.agent.impl.util.C29709t;
import com.networkbench.agent.impl.util.NBSAndroidAgentImpl;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.plugin.a.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29568c {

    /* renamed from: a */
    private static final InterfaceC29242e f111584a = C29243f.m117462a();

    /* renamed from: b */
    private static boolean f111585b = false;

    /* renamed from: c */
    private TelephonyManager f111586c;

    /* renamed from: d */
    private Context f111587d;

    /* renamed from: a */
    private void m118884a(C29566a c29566a, CellInfoCdma cellInfoCdma) {
    }

    /* renamed from: b */
    private int m118891b(int i11) {
        if (Integer.MAX_VALUE == i11) {
            return 0;
        }
        return i11;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.networkbench.agent.impl.plugin.a.c$a */
    public static class a {

        /* renamed from: a */
        public static C29568c f111589a = new C29568c(C29705p.m119822v().m119833K());

        private a() {
        }
    }

    private C29568c(Context context) {
        this.f111586c = (TelephonyManager) context.getSystemService("phone");
        this.f111587d = context;
    }

    /* renamed from: a */
    public static C29568c m118881a() {
        return a.f111589a;
    }

    /* renamed from: b */
    private boolean m118892b() {
        return f111585b && m118888a(17) && NBSAndroidAgentImpl.m119243a(this.f111587d, "android.permission.ACCESS_COARSE_LOCATION").booleanValue();
    }

    /* renamed from: c */
    private List<CellInfo> m118894c() {
        return this.f111586c.getAllCellInfo();
    }

    /* renamed from: a */
    public static void m118887a(boolean z11) {
        f111585b = z11;
    }

    /* renamed from: a */
    private boolean m118888a(int i11) {
        return Build.VERSION.SDK_INT >= i11;
    }

    /* renamed from: a */
    public List<C29566a> m118895a(JSONArray jSONArray, int i11) {
        ArrayList arrayList = new ArrayList();
        if (!m118892b()) {
            return arrayList;
        }
        List<CellInfo> listM118894c = m118894c();
        f111584a.mo117454a("cellInfoTypeName:" + jSONArray + ", numLImit:" + i11);
        Iterator<CellInfo> it = listM118894c.iterator();
        int i12 = 0;
        while (it.hasNext()) {
            CellInfo next = it.next();
            if (!m118890a(next, jSONArray)) {
                InterfaceC29242e interfaceC29242e = f111584a;
                StringBuilder sb2 = new StringBuilder();
                sb2.append("cellinfo classname:");
                sb2.append(next != null ? next.getClass().getSimpleName() : "null");
                interfaceC29242e.mo117461e(sb2.toString());
            } else {
                if (next.isRegistered()) {
                    i12++;
                }
                if (i11 + i12 > arrayList.size() || next.isRegistered()) {
                    arrayList.add(m118880a(next));
                }
            }
        }
        m118897a(arrayList);
        return arrayList;
    }

    /* renamed from: b */
    public C29566a m118898b(List<String> list) {
        try {
            if (m118892b()) {
                f111584a.mo117454a("getRegisterCellInfo isEnvironmentGood is true");
                List<CellInfo> listM118894c = m118894c();
                if (listM118894c == null) {
                    return null;
                }
                for (String str : list) {
                    for (CellInfo cellInfo : listM118894c) {
                        if (m118889a(cellInfo, str)) {
                            return m118880a(cellInfo);
                        }
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    /* renamed from: b */
    private boolean m118893b(CellInfo cellInfo, String str) {
        return cellInfo != null && cellInfo.getClass().getSimpleName().equals(str);
    }

    /* renamed from: a */
    public void m118897a(List<C29566a> list) {
        if (list.size() <= 0) {
            return;
        }
        Collections.sort(list, new Comparator<C29566a>() { // from class: com.networkbench.agent.impl.plugin.a.c.1
            @Override // java.util.Comparator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public int compare(C29566a c29566a, C29566a c29566a2) {
                int i11 = c29566a.f111577i;
                int i12 = c29566a2.f111577i;
                if (i11 == i12) {
                    return 0;
                }
                return (i11 == 0 || i12 == 0 || i11 > i12) ? -1 : 1;
            }
        });
    }

    /* renamed from: a */
    private C29566a m118880a(CellInfo cellInfo) {
        C29566a c29566a = new C29566a();
        c29566a.f111569a = cellInfo.isRegistered();
        c29566a.f111571c = this.f111586c.getNetworkOperator();
        c29566a.f111570b = C29709t.m120045c(this.f111587d);
        if (cellInfo instanceof CellInfoLte) {
            m118896a(c29566a, (CellInfoLte) cellInfo);
        }
        if (cellInfo instanceof CellInfoGsm) {
            m118885a(c29566a, (CellInfoGsm) cellInfo);
        }
        if (cellInfo instanceof CellInfoCdma) {
            m118884a(c29566a, (CellInfoCdma) cellInfo);
        }
        if (m118888a(18) && (cellInfo instanceof CellInfoWcdma)) {
            m118886a(c29566a, (CellInfoWcdma) cellInfo);
        }
        m118883a(c29566a);
        return c29566a;
    }

    /* renamed from: a */
    private void m118883a(C29566a c29566a) {
        if (!c29566a.f111569a) {
            c29566a.f111571c = "";
        }
        c29566a.f111572d = m118891b(c29566a.f111572d);
        c29566a.f111573e = m118891b(c29566a.f111573e);
        c29566a.f111574f = m118891b(c29566a.f111574f);
        c29566a.f111575g = m118891b(c29566a.f111575g);
        c29566a.f111576h = m118891b(c29566a.f111576h);
        c29566a.f111577i = m118891b(c29566a.f111577i);
        c29566a.f111578j = m118891b(c29566a.f111578j);
    }

    /* renamed from: a */
    private boolean m118889a(CellInfo cellInfo, String str) {
        if (!TextUtils.isEmpty(str) && cellInfo.isRegistered()) {
            return m118893b(cellInfo, str);
        }
        return false;
    }

    /* renamed from: a */
    private boolean m118890a(CellInfo cellInfo, JSONArray jSONArray) {
        if (jSONArray.length() > 0 && cellInfo != null) {
            for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                if (cellInfo.getClass().getSimpleName().equals(String.valueOf(jSONArray.opt(i11)))) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: a */
    public void m118896a(C29566a c29566a, CellInfoLte cellInfoLte) {
        c29566a.f111572d = cellInfoLte.getCellIdentity().getMcc();
        c29566a.f111573e = cellInfoLte.getCellIdentity().getMnc();
        c29566a.f111574f = cellInfoLte.getCellIdentity().getCi();
        c29566a.f111575g = cellInfoLte.getCellIdentity().getPci();
        if (Build.VERSION.SDK_INT >= 24) {
            c29566a.f111576h = cellInfoLte.getCellIdentity().getEarfcn();
        }
        Map<String, Integer> mapM118882a = m118882a(cellInfoLte.getCellSignalStrength().toString());
        c29566a.f111577i = m118879a(mapM118882a, "rsrp");
        c29566a.f111578j = m118879a(mapM118882a, "rsrq");
    }

    /* renamed from: a */
    private void m118885a(C29566a c29566a, CellInfoGsm cellInfoGsm) {
        c29566a.f111572d = cellInfoGsm.getCellIdentity().getMcc();
        c29566a.f111573e = cellInfoGsm.getCellIdentity().getMnc();
        c29566a.f111574f = cellInfoGsm.getCellIdentity().getCid();
    }

    /* renamed from: a */
    private void m118886a(C29566a c29566a, CellInfoWcdma cellInfoWcdma) {
        c29566a.f111572d = cellInfoWcdma.getCellIdentity().getMcc();
        c29566a.f111573e = cellInfoWcdma.getCellIdentity().getMnc();
        c29566a.f111574f = cellInfoWcdma.getCellIdentity().getCid();
    }

    /* renamed from: a */
    private int m118879a(Map<String, Integer> map, String str) {
        if (map.containsKey(str)) {
            return map.get(str).intValue();
        }
        return 0;
    }

    /* renamed from: a */
    private Map<String, Integer> m118882a(String str) {
        HashMap map = new HashMap();
        try {
            for (String str2 : str.split(" ")) {
                if (str2.contains("=")) {
                    String[] strArrSplit = str2.split("=");
                    if (strArrSplit.length != 2) {
                        f111584a.mo117460d("error keyvalue info:" + str2);
                    } else {
                        map.put(strArrSplit[0], Integer.valueOf(strArrSplit[1]));
                    }
                }
            }
            return map;
        } catch (Throwable th2) {
            f111584a.mo117460d("parseString error:" + th2.getMessage());
            return map;
        }
    }
}
