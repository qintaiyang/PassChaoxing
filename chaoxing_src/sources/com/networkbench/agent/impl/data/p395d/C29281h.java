package com.networkbench.agent.impl.data.p395d;

import androidx.annotation.VisibleForTesting;
import com.networkbench.agent.impl.data.type.C29306o;
import com.networkbench.agent.impl.harvest.type.HarvestableArray;
import com.networkbench.agent.impl.instrumentation.NBSTraceUnit;
import com.networkbench.agent.impl.instrumentation.NBSUnit;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.agent.impl.util.Logger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.data.d.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29281h {

    /* renamed from: a */
    public static int f110557a = 8000;

    /* renamed from: b */
    private static final String f110558b = "NBSAgent.OverLapView";

    /* renamed from: c */
    private static Map<String, Set<C29279f>> f110559c = new ConcurrentHashMap();

    /* renamed from: d */
    private static final String f110560d = "pageLoading";

    @VisibleForTesting
    /* renamed from: a */
    public static void m117772a() {
        f110559c.clear();
    }

    /* renamed from: b */
    public static String m117777b() {
        Set<C29279f> set;
        C29279f c29279fM117780c;
        try {
            InterfaceC29242e interfaceC29242e = C29705p.f112214B;
            interfaceC29242e.mo117454a("11111 pageDataMap size:" + f110559c.size());
            if (C29279f.f110547a == null || f110559c.size() <= 0 || (set = f110559c.get(C29279f.f110547a.m117732a())) == null || set.size() <= 0 || (c29279fM117780c = m117780c(set)) == null) {
                return "";
            }
            String strM117781c = m117781c(c29279fM117780c);
            interfaceC29242e.mo117454a("getFirstVCForVisual firstVC:" + strM117781c);
            return strM117781c;
        } catch (Throwable th2) {
            C29705p.f112214B.mo117455a("error getFirstVCForVisual", th2);
            return "";
        }
    }

    /* renamed from: c */
    public static List<HarvestableArray> m117782c() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Map.Entry<String, Set<C29279f>> entry : f110559c.entrySet()) {
            Set<C29279f> value = entry.getValue();
            if (m117779b(value)) {
                arrayList2.add(entry.getKey().toString());
                C29279f c29279fM117767a = m117767a(value);
                Logger.debug(f110558b, "overlap page is null");
                if (c29279fM117767a != null && !c29279fM117767a.m117763n()) {
                    arrayList.add(c29279fM117767a);
                }
            }
        }
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            f110559c.remove((String) it.next());
        }
        return arrayList;
    }

    /* renamed from: a */
    public static void m117773a(C29279f c29279f, String str) {
        if (c29279f == null || str == null) {
            return;
        }
        if (m117776a(str)) {
            f110559c.get(str).add(c29279f);
        } else {
            f110559c.put(str, m117771a(c29279f));
        }
    }

    /* renamed from: d */
    private static List<C29306o> m117783d(Set<C29279f> set) {
        ArrayList arrayList = new ArrayList();
        if (set.size() > 0) {
            Iterator<C29279f> it = set.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().m117753d());
            }
        }
        return arrayList;
    }

    /* renamed from: e */
    private static long m117784e(Set<C29279f> set) {
        long jM117761l = 0;
        if (set.size() > 0) {
            for (C29279f c29279f : set) {
                if (jM117761l < c29279f.m117761l()) {
                    jM117761l = c29279f.m117761l();
                }
            }
        }
        return jM117761l;
    }

    /* renamed from: f */
    private static long m117785f(Set<C29279f> set) {
        long jM117762m = 0;
        if (set.size() > 0) {
            for (C29279f c29279f : set) {
                if (jM117762m < c29279f.m117762m()) {
                    jM117762m = c29279f.m117762m();
                }
            }
        }
        return jM117762m;
    }

    /* renamed from: a */
    public static boolean m117776a(String str) {
        return f110559c.containsKey(str);
    }

    /* renamed from: a */
    private static Set<C29279f> m117771a(C29279f c29279f) {
        CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
        copyOnWriteArraySet.add(c29279f);
        return copyOnWriteArraySet;
    }

    /* renamed from: a */
    public static C29279f m117767a(Set<C29279f> set) {
        C29279f c29279fM117780c = m117780c(set);
        if (c29279fM117780c == null) {
            return null;
        }
        m117778b(c29279fM117780c);
        long jM117760k = c29279fM117780c.m117760k();
        long jM117784e = m117784e(set);
        long jM117785f = m117785f(set);
        if (jM117785f == 0) {
            jM117785f = jM117784e;
        }
        return new C29279f(3, jM117784e - jM117760k, jM117785f - jM117760k, c29279fM117780c.m117755f(), m117769a(m117783d(set), jM117760k, jM117785f, jM117784e));
    }

    /* renamed from: b */
    private static boolean m117779b(Set<C29279f> set) {
        for (C29279f c29279f : set) {
            if (System.currentTimeMillis() - c29279f.m117761l() >= 0 && System.currentTimeMillis() - c29279f.m117761l() < f110557a) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: b */
    private static void m117778b(C29279f c29279f) {
        c29279f.m117758i();
    }

    /* renamed from: c */
    private static String m117781c(C29279f c29279f) {
        return c29279f.m117759j();
    }

    /* renamed from: c */
    private static C29279f m117780c(Set<C29279f> set) {
        C29279f c29279f = null;
        if (set.size() > 0) {
            for (C29279f c29279f2 : set) {
                if (c29279f == null) {
                    c29279f = c29279f2;
                }
                if (c29279f.m117760k() > c29279f2.m117760k()) {
                    c29279f = c29279f2;
                }
            }
        }
        return c29279f;
    }

    /* renamed from: a */
    private static C29306o m117769a(List<C29306o> list, long j11, long j12, long j13) {
        C29306o c29306oM117768a = m117768a(j11, j12, j13);
        Iterator<C29306o> it = list.iterator();
        while (it.hasNext()) {
            m117774a(it.next(), c29306oM117768a);
        }
        m117775a(c29306oM117768a.m117957a(), c29306oM117768a.mo116834b());
        return c29306oM117768a;
    }

    /* renamed from: a */
    private static NBSTraceUnit m117770a(long j11) {
        NBSTraceUnit nBSTraceUnit = new NBSTraceUnit(j11);
        nBSTraceUnit.metricName = f110560d;
        nBSTraceUnit.setUnitThreadWithUIThread();
        nBSTraceUnit.segmentType = 0;
        nBSTraceUnit.callType = 1;
        nBSTraceUnit.nodeType = 2;
        return nBSTraceUnit;
    }

    /* renamed from: a */
    private static C29306o m117768a(long j11, long j12, long j13) {
        C29306o c29306o = new C29306o(m117770a(j11));
        c29306o.m116920c(j13);
        c29306o.m117962e(j12);
        return c29306o;
    }

    /* renamed from: a */
    private static void m117774a(C29306o c29306o, C29306o c29306o2) {
        if (c29306o.m117957a() == null) {
            return;
        }
        for (Map.Entry<UUID, NBSUnit> entry : c29306o.m117957a().entrySet()) {
            if (entry.getValue().metricName != null && !entry.getValue().metricName.equals(f110560d)) {
                if (entry.getValue().parentUUID == c29306o.mo116834b().myUUID) {
                    entry.getValue().parentUUID = c29306o2.mo116834b().myUUID;
                }
                if (!c29306o2.m117957a().containsKey(entry.getKey())) {
                    c29306o2.m117957a().put(entry.getKey(), entry.getValue());
                }
            }
        }
        c29306o.mo116834b().myUUID = c29306o2.mo116834b().myUUID;
        c29306o2.m116933o().putAll(c29306o.m116933o());
    }

    /* renamed from: a */
    public static void m117775a(Map<UUID, NBSUnit> map, NBSUnit nBSUnit) {
        Object[] array = map.values().toArray();
        ArrayList arrayList = new ArrayList();
        for (Object obj : array) {
            if (((NBSTraceUnit) obj).callType == 1) {
                arrayList.add(obj);
            }
        }
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            NBSUnit nBSUnit2 = null;
            for (int i12 = 0; i12 < arrayList.size(); i12++) {
                if (((NBSUnit) arrayList.get(i11)).entryTimestamp > ((NBSUnit) arrayList.get(i12)).entryTimestamp && ((NBSUnit) arrayList.get(i11)).entryTimestamp < ((NBSUnit) arrayList.get(i12)).exitTimestamp && (nBSUnit2 == null || nBSUnit2.entryTimestamp < ((NBSUnit) arrayList.get(i12)).entryTimestamp)) {
                    nBSUnit2 = (NBSUnit) arrayList.get(i12);
                }
            }
            if (nBSUnit2 != null) {
                ((NBSUnit) arrayList.get(i11)).parentUUID = nBSUnit2.myUUID;
            }
            if ((((NBSUnit) arrayList.get(i11)).parentUUID == null || nBSUnit2 == null) && !((NBSUnit) arrayList.get(i11)).equals(nBSUnit)) {
                ((NBSUnit) arrayList.get(i11)).parentUUID = nBSUnit.myUUID;
            }
        }
    }
}
