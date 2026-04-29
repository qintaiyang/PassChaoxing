package com.networkbench.agent.impl.plugin.p421f;

import android.text.TextUtils;
import com.networkbench.agent.impl.data.p394c.C29269a;
import com.networkbench.agent.impl.data.p394c.C29272d;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.plugin.AbstractC29614h;
import com.networkbench.agent.impl.plugin.C29569b;
import com.networkbench.agent.impl.plugin.C29615i;
import com.networkbench.agent.impl.plugin.C29616j;
import com.networkbench.agent.impl.plugin.C29617k;
import com.networkbench.agent.impl.plugin.p416a.C29567b;
import com.networkbench.agent.impl.plugin.p417b.C29570a;
import com.networkbench.agent.impl.plugin.p418c.C29576d;
import com.networkbench.agent.impl.plugin.p419d.C29582b;
import com.networkbench.agent.impl.plugin.p420e.C29589c;
import com.networkbench.agent.impl.plugin.p422g.C29602a;
import com.networkbench.agent.impl.util.C29705p;
import com.taobao.accs.utl.BaseMonitor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.plugin.f.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29598h {

    /* renamed from: a */
    public static boolean f111754a;

    /* renamed from: b */
    public static boolean f111755b;

    /* renamed from: c */
    public static boolean f111756c;

    /* renamed from: d */
    public static boolean f111757d;

    /* renamed from: e */
    public static boolean f111758e;

    /* renamed from: f */
    public static boolean f111759f;

    /* renamed from: g */
    public static boolean f111760g;

    /* renamed from: h */
    public static final Map<String, Boolean> f111761h = new ConcurrentHashMap();

    /* renamed from: i */
    public static final Map<String, C29595e> f111762i = new ConcurrentHashMap();

    /* renamed from: a */
    public static void m119055a(C29269a c29269a) {
        if (!C29705p.m119822v().m119882ag()) {
            C29245h.m117478e("SceneRegisterObserver   plugin switch  is " + C29705p.m119822v().m119882ag());
            return;
        }
        for (C29272d c29272d : c29269a.m117716c()) {
            m119056a(c29272d);
            C29245h.m117478e("setExtensionConfig  添加 taskId : " + c29272d.f110513a);
            Map<String, C29595e> map = f111762i;
            if (!map.containsKey(c29272d.f110513a)) {
                map.put(c29272d.f110513a, new C29595e(0L, false));
                C29245h.m117478e("setExtensionConfig  添加 新的taskId : " + c29272d.f110513a);
            }
        }
    }

    /* renamed from: b */
    public static void m119059b() {
        C29269a.m117711a().m117717d();
        f111761h.clear();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* renamed from: a */
    public static synchronized void m119056a(C29272d c29272d) {
        try {
            String str = c29272d.f110514b;
            switch (str.hashCode()) {
                case -1432646770:
                    if (str.equals("on_background")) {
                        f111756c = true;
                        break;
                    }
                    break;
                case -1325812763:
                    if (str.equals("on_task")) {
                        f111760g = true;
                        break;
                    }
                    break;
                case 554628996:
                    if (str.equals("after_crash")) {
                        f111759f = true;
                        break;
                    }
                    break;
                case 556492261:
                    if (str.equals("after_error")) {
                        f111755b = true;
                        break;
                    }
                    break;
                case 1019568386:
                    if (str.equals("after_anr")) {
                        f111758e = true;
                        break;
                    }
                    break;
                case 1019580602:
                    if (str.equals("after_net")) {
                        f111754a = true;
                        break;
                    }
                    break;
                case 1884004259:
                    if (str.equals("on_foreground")) {
                        f111757d = true;
                        break;
                    }
                    break;
            }
        } finally {
        }
    }

    /* renamed from: a */
    private static boolean m119058a(C29272d c29272d, AbstractC29614h abstractC29614h) {
        if ((!(abstractC29614h instanceof C29569b) && !(abstractC29614h instanceof C29602a) && !(abstractC29614h instanceof C29570a)) || !c29272d.m117729a()) {
            return true;
        }
        if (!f111761h.containsKey(c29272d.f110515c + c29272d.f110514b + abstractC29614h.f111856h)) {
            return true;
        }
        C29245h.m117478e("isEnterObserver .........true  ... ");
        return false;
    }

    /* renamed from: a */
    public static void m119054a() {
        ArrayList arrayList = new ArrayList();
        for (String str : f111762i.keySet()) {
            if (!f111762i.get(str).f111753b) {
                arrayList.add(str);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            f111762i.remove((String) it.next());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0105  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static synchronized void m119057a(AbstractC29599i abstractC29599i) {
        AbstractC29614h c29617k;
        try {
            for (C29272d c29272d : C29269a.m117711a().m117716c()) {
                if (c29272d.f110514b.equals(abstractC29599i.f111766e.name())) {
                    C29245h.m117478e("registerObserver : " + c29272d.toString());
                    String str = c29272d.f110515c;
                    switch (str.hashCode()) {
                        case -1546464044:
                            if (str.equals("tailLog")) {
                                c29617k = new C29617k(abstractC29599i, c29272d);
                                break;
                            } else {
                                c29617k = null;
                                break;
                            }
                        case -1483547405:
                            if (str.equals("tcpPing")) {
                                c29617k = new C29602a(abstractC29599i, c29272d);
                                break;
                            }
                            break;
                        case -744059407:
                            if (str.equals("allCellInfo")) {
                                c29617k = new C29567b(abstractC29599i, c29272d);
                                C29705p.m119822v().m119959o(true);
                                break;
                            }
                            break;
                        case -9845937:
                            if (str.equals("ICMPPing")) {
                                c29617k = new C29589c(abstractC29599i, c29272d);
                                break;
                            }
                            break;
                        case 76580:
                            if (str.equals("Log")) {
                                c29617k = new C29576d(abstractC29599i, c29272d);
                                break;
                            }
                            break;
                        case 76683:
                            if (str.equals("MTR")) {
                                c29617k = new C29582b(abstractC29599i, c29272d);
                                break;
                            }
                            break;
                        case 99625:
                            if (str.equals(BaseMonitor.COUNT_POINT_DNS)) {
                                c29617k = new C29569b(abstractC29599i, c29272d);
                                break;
                            }
                            break;
                        case 107332:
                            if (str.equals("log")) {
                                c29617k = new C29576d(abstractC29599i, c29272d);
                                break;
                            }
                            c29617k = null;
                            break;
                        case 108459:
                            if (str.equals("mtr")) {
                                c29617k = new C29582b(abstractC29599i, c29272d);
                                break;
                            }
                            c29617k = null;
                            break;
                        case 1149719823:
                            if (str.equals("requestHead")) {
                                c29617k = new C29615i(abstractC29599i, c29272d);
                                break;
                            }
                            break;
                        case 1427818632:
                            if (str.equals("download")) {
                                c29617k = new C29570a(abstractC29599i, c29272d);
                                break;
                            }
                            break;
                        case 1438862785:
                            if (str.equals("responseHead")) {
                                c29617k = new C29616j(abstractC29599i, c29272d);
                                break;
                            }
                            break;
                        default:
                            c29617k = null;
                            break;
                    }
                    if (c29617k != null) {
                        C29245h.m117478e(" isClientConditionAvalid :" + c29617k.mo118878f() + " ----, getIsUsed() : " + c29272d.m117731b());
                        if (!c29617k.mo118878f()) {
                            continue;
                        } else {
                            if (!c29617k.m119125a(abstractC29599i)) {
                                C29245h.m117478e(" isErrCodeMapping :  code不匹配 不采集...");
                                return;
                            }
                            if (!c29272d.m117729a()) {
                                if (C29705p.f112228q == 0) {
                                    StringBuilder sb2 = new StringBuilder();
                                    sb2.append("taskId 包含....");
                                    Map<String, C29595e> map = f111762i;
                                    sb2.append(map.size());
                                    C29245h.m117478e(sb2.toString());
                                    if (map.containsKey(c29272d.f110513a)) {
                                        C29245h.m117478e("taskId 包含...." + map.size());
                                        C29595e c29595e = map.get(c29272d.f110513a);
                                        C29245h.m117478e("taskId 包含....");
                                        if (c29595e.f111753b) {
                                            C29245h.m117478e("taskId 对应的任务还在运行, 此次任务退出....");
                                        } else if (c29595e.m119052a(c29617k)) {
                                            C29245h.m117478e("taskId 对应的任务的间隔小于1分钟...");
                                        } else {
                                            c29595e.f111752a = System.currentTimeMillis();
                                        }
                                    }
                                }
                            }
                            if (m119058a(c29272d, c29617k)) {
                                if (!TextUtils.isEmpty(c29617k.f111856h)) {
                                    f111761h.put(c29272d.f110515c + c29272d.f110514b + c29617k.f111856h, Boolean.TRUE);
                                }
                                C29245h.m117478e("sceneSubject begin registerObserver, observer:" + c29617k.getClass().getName());
                                abstractC29599i.m119062a(c29617k, Boolean.valueOf(c29272d.m117729a()));
                            }
                            c29272d.m117728a(true);
                        }
                    } else {
                        continue;
                    }
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
