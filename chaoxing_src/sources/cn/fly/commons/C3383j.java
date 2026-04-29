package cn.fly.commons;

import android.text.TextUtils;
import cn.fly.tools.FlyLog;
import cn.fly.tools.network.NetworkHelper;
import cn.fly.tools.utils.HashonHelper;
import com.danikula.videocache.C25467i;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.xiaomi.mipush.sdk.Constants;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* renamed from: cn.fly.commons.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3383j {

    /* renamed from: d */
    private static volatile C3383j f5079d;

    /* renamed from: g */
    private ArrayList<String> f5082g;

    /* renamed from: h */
    private volatile HashMap<String, Long> f5083h;

    /* renamed from: i */
    private ReentrantReadWriteLock f5084i;

    /* renamed from: j */
    private ReentrantReadWriteLock f5085j;

    /* renamed from: c */
    private static final CountDownLatch f5078c = new CountDownLatch(1);

    /* renamed from: a */
    public static HashMap<String, String> f5076a = new HashMap<>();

    /* renamed from: b */
    private static final ArrayList<String> f5077b = new ArrayList<>(Arrays.asList("cfgc.zztfly.com"));

    /* renamed from: k */
    private volatile CountDownLatch f5086k = f5078c;

    /* renamed from: l */
    private volatile boolean f5087l = true;

    /* renamed from: e */
    private volatile HashMap<String, HashMap<String, ArrayList<String>>> f5080e = C3322ae.m6432b().m6479q();

    /* renamed from: f */
    private volatile HashMap<String, String> f5081f = C3322ae.m6432b().m6480r();

    /* renamed from: b */
    public void m6857b() {
        this.f5087l = false;
    }

    /* renamed from: c */
    public void m6858c() {
        if (this.f5086k != f5078c && this.f5086k.getCount() != 0) {
            FlyLog.getInstance().m7919d("DM obt abort", new Object[0]);
            return;
        }
        FlyLog.getInstance().m7919d("DM obt start", new Object[0]);
        this.f5086k = new CountDownLatch(1);
        C3320ac.f4787a.execute(new Runnable() { // from class: cn.fly.commons.j.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C3383j c3383j = C3383j.this;
                c3383j.m6850a(c3383j.f5086k, 0);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    static {
        f5076a.put("gcfg", "cfgc.zztfly.com");
        f5076a.put("gclg", "upc.zztfly.com");
        f5076a.put("el", "errc.zztfly.com");
        f5076a.put("dg", "devc.zztfly.com");
        f5076a.put("dtc", "fdl.zztfly.com");
        f5076a.put("tcig", "tgc.zztfly.com");
        f5076a.put("gdg", "gd.zztfly.com");
    }

    /* renamed from: b */
    private boolean m6853b(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                InetAddress[] allByName = InetAddress.getAllByName(str);
                if (allByName != null) {
                    for (InetAddress inetAddress : allByName) {
                        if (!m6854c(inetAddress.getHostAddress())) {
                            FlyLog.getInstance().m7919d("DM ck ht: " + str + ", fai", new Object[0]);
                            return false;
                        }
                    }
                }
                FlyLog.getInstance().m7919d("DM ck ht: " + str + ", suc", new Object[0]);
                return true;
            } catch (Throwable th2) {
                FlyLog.getInstance().m7921d(th2, "DM " + th2.getMessage(), new Object[0]);
            }
        }
        FlyLog.getInstance().m7919d("DM ck ht: " + str + ", fai_emp|exp", new Object[0]);
        return false;
    }

    private C3383j() {
        ArrayList<String> arrayListM6481s = C3322ae.m6432b().m6481s();
        this.f5082g = arrayListM6481s;
        if (arrayListM6481s == null || arrayListM6481s.isEmpty()) {
            this.f5082g = f5077b;
        }
        this.f5083h = C3322ae.m6432b().m6482t();
        this.f5084i = new ReentrantReadWriteLock();
        this.f5085j = new ReentrantReadWriteLock();
    }

    /* renamed from: a */
    public static C3383j m6847a() {
        if (f5079d == null) {
            synchronized (C3383j.class) {
                try {
                    if (f5079d == null) {
                        f5079d = new C3383j();
                    }
                } finally {
                }
            }
        }
        return f5079d;
    }

    /* renamed from: c */
    private static boolean m6854c(String str) {
        if (TextUtils.isEmpty(str) || str.equals(C25467i.f97028i) || str.startsWith("10.") || str.startsWith("192.168")) {
            return false;
        }
        if (str.startsWith("172.")) {
            String[] strArrSplit = str.split("\\.");
            if (strArrSplit.length > 1) {
                try {
                    int i11 = Integer.parseInt(strArrSplit[1]);
                    return i11 < 16 || i11 > 31;
                } catch (Throwable th2) {
                    FlyLog.getInstance().m7921d(th2, "DM " + th2.getMessage(), new Object[0]);
                }
            }
        }
        return true;
    }

    /* renamed from: a */
    public String m6855a(String str) {
        return C3391r.m6916a(m6847a().m6856a("FCOMMON", str, f5076a.get(str), false));
    }

    /* renamed from: a */
    public String m6856a(String str, String str2, String str3, boolean z11) {
        HashMap<String, ArrayList<String>> map;
        ArrayList<String> arrayList;
        FlyLog.getInstance().m7919d("DM get: " + str + Constants.ACCEPT_TIME_SEPARATOR_SERVER + str2 + Constants.ACCEPT_TIME_SEPARATOR_SERVER + str3 + Constants.ACCEPT_TIME_SEPARATOR_SERVER + z11, new Object[0]);
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && this.f5087l) {
            boolean z12 = this.f5086k.getCount() == 0;
            try {
                if (this.f5084i.readLock().tryLock(3000L, TimeUnit.MILLISECONDS) && this.f5080e != null && this.f5080e.containsKey(str) && (map = this.f5080e.get(str)) != null && map.containsKey(str2) && (arrayList = map.get(str2)) != null && !arrayList.isEmpty()) {
                    Iterator<String> it = arrayList.iterator();
                    while (it.hasNext()) {
                        String next = it.next();
                        if (z11 && m6851a(str, str2)) {
                            if (m6852a(str, str2, next)) {
                                FlyLog.getInstance().m7919d("DM rtn [cac|chk]: " + str + Constants.ACCEPT_TIME_SEPARATOR_SERVER + str2 + ": " + next, new Object[0]);
                                HashMap<String, String> map2 = this.f5081f;
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(str);
                                sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                                sb2.append(str2);
                                map2.put(sb2.toString(), next);
                                C3322ae.m6432b().m6462d(this.f5081f);
                                try {
                                    this.f5084i.readLock().unlock();
                                    return next;
                                } catch (Throwable th2) {
                                    FlyLog.getInstance().m7921d(th2, "DM " + th2.getMessage(), new Object[0]);
                                    return next;
                                }
                            }
                        } else {
                            if (this.f5081f.containsKey(str + Constants.ACCEPT_TIME_SEPARATOR_SERVER + str2)) {
                                String str4 = this.f5081f.get(str + Constants.ACCEPT_TIME_SEPARATOR_SERVER + str2);
                                FlyLog.getInstance().m7919d("DM rtn [cac|chk_abt]: " + str + Constants.ACCEPT_TIME_SEPARATOR_SERVER + str2 + ": " + str4, new Object[0]);
                                try {
                                    this.f5084i.readLock().unlock();
                                    return str4;
                                } catch (Throwable th3) {
                                    FlyLog.getInstance().m7921d(th3, "DM " + th3.getMessage(), new Object[0]);
                                    return str4;
                                }
                            }
                            if (!TextUtils.isEmpty(next)) {
                                FlyLog.getInstance().m7919d("DM rtn [cac]: " + str + Constants.ACCEPT_TIME_SEPARATOR_SERVER + str2 + ": " + next, new Object[0]);
                                try {
                                    this.f5084i.readLock().unlock();
                                    return next;
                                } catch (Throwable th4) {
                                    FlyLog.getInstance().m7921d(th4, "DM " + th4.getMessage(), new Object[0]);
                                    return next;
                                }
                            }
                        }
                    }
                }
                try {
                    this.f5084i.readLock().unlock();
                } catch (Throwable th5) {
                    FlyLog.getInstance().m7921d(th5, "DM " + th5.getMessage(), new Object[0]);
                }
            } catch (Throwable th6) {
                try {
                    FlyLog.getInstance().m7921d(th6, "DM " + th6.getMessage(), new Object[0]);
                    try {
                        this.f5084i.readLock().unlock();
                    } catch (Throwable th7) {
                        FlyLog.getInstance().m7921d(th7, "DM " + th7.getMessage(), new Object[0]);
                    }
                } catch (Throwable th8) {
                    try {
                        this.f5084i.readLock().unlock();
                    } catch (Throwable th9) {
                        FlyLog.getInstance().m7921d(th9, "DM " + th9.getMessage(), new Object[0]);
                    }
                    throw th8;
                }
            }
            try {
                this.f5081f.remove(str + Constants.ACCEPT_TIME_SEPARATOR_SERVER + str2);
                C3322ae.m6432b().m6462d(this.f5081f);
                if (z11 && m6851a(str, str2)) {
                    if (m6852a(str, str2, str3)) {
                        FlyLog.getInstance().m7919d("DM rtn [def|chk_true]: " + str + Constants.ACCEPT_TIME_SEPARATOR_SERVER + str2 + ": " + str3, new Object[0]);
                        HashMap<String, String> map3 = this.f5081f;
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(str);
                        sb3.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                        sb3.append(str2);
                        map3.put(sb3.toString(), str3);
                        C3322ae.m6432b().m6462d(this.f5081f);
                    } else if (!z12) {
                        if (this.f5086k.await(5000L, TimeUnit.MILLISECONDS)) {
                            FlyLog.getInstance().m7919d("DM awt next", new Object[0]);
                            return m6856a(str, str2, str3, z11);
                        }
                        FlyLog.getInstance().m7919d("DM rtn [def|awt_to]" + str + Constants.ACCEPT_TIME_SEPARATOR_SERVER + str2 + ": " + str3, new Object[0]);
                    } else {
                        FlyLog.getInstance().m7919d("DM rtn [def|chk_false]" + str + Constants.ACCEPT_TIME_SEPARATOR_SERVER + str2 + ": " + str3, new Object[0]);
                    }
                } else {
                    if (this.f5081f.containsKey(str + Constants.ACCEPT_TIME_SEPARATOR_SERVER + str2)) {
                        String str5 = this.f5081f.get(str + Constants.ACCEPT_TIME_SEPARATOR_SERVER + str2);
                        FlyLog.getInstance().m7919d("DM rtn [def|chk_abt]: " + str + Constants.ACCEPT_TIME_SEPARATOR_SERVER + str2 + ": " + str5, new Object[0]);
                        return str5;
                    }
                    FlyLog.getInstance().m7919d("DM rtn [def]" + str + Constants.ACCEPT_TIME_SEPARATOR_SERVER + str2 + ": " + str3, new Object[0]);
                }
                return str3;
            } catch (Throwable th10) {
                FlyLog.getInstance().m7921d(th10, "DM " + th10.getMessage(), new Object[0]);
                FlyLog.getInstance().m7919d("DM rtn [def|exp]" + str + Constants.ACCEPT_TIME_SEPARATOR_SERVER + str2 + ": " + str3, new Object[0]);
                return str3;
            }
        }
        FlyLog.getInstance().m7919d("DM Params 'sName' or 'aName' is null", new Object[0]);
        return str3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:105:0x02ef A[Catch: all -> 0x02aa, TRY_LEAVE, TryCatch #8 {all -> 0x02aa, blocks: (B:89:0x027a, B:91:0x0285, B:93:0x028b, B:94:0x0294, B:96:0x029a, B:98:0x02a6, B:101:0x02ac, B:103:0x02b2, B:104:0x02e2, B:105:0x02ef), top: B:147:0x027a, outer: #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0389 A[ORIG_RETURN, RETURN] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m6850a(CountDownLatch countDownLatch, int i11) {
        long j11;
        ArrayList<String> arrayList;
        Object obj;
        ArrayList arrayList2;
        try {
            arrayList = this.f5082g;
            try {
            } catch (Throwable th2) {
                th = th2;
                try {
                    FlyLog.getInstance().m7921d(th, "DM " + th.getMessage(), new Object[0]);
                    m6850a(countDownLatch, i11 + 1);
                    if (countDownLatch.getCount() <= j11) {
                        return;
                    }
                } finally {
                    if (countDownLatch.getCount() > j11) {
                    }
                }
            }
        } catch (Throwable th3) {
            th = th3;
            j11 = 0;
        }
        if (arrayList != null && i11 < arrayList.size()) {
            String strM6916a = C3391r.m6916a(this.f5082g.get(i11) + "/dm");
            HashMap<String, Object> map = new HashMap<>();
            map.put(C3387n.m6897a("006bhhWcf-dAca"), C3390q.m6904a());
            NetworkHelper.NetworkTimeOut networkTimeOut = new NetworkHelper.NetworkTimeOut();
            networkTimeOut.connectionTimeout = 3000;
            networkTimeOut.readTimout = 5000;
            String strHttpGetNew = new NetworkHelper().httpGetNew(strM6916a, map, null, networkTimeOut);
            FlyLog.getInstance().m7919d("DM resp: " + strHttpGetNew, new Object[0]);
            HashMap mapFromJson = HashonHelper.fromJson(strHttpGetNew);
            if (mapFromJson != null && !mapFromJson.isEmpty() && (obj = mapFromJson.get(C3387n.m6897a("004a0biba d"))) != null && ((Integer) obj).intValue() == 200) {
                HashMap map2 = (HashMap) mapFromJson.get(C3387n.m6897a("004_baSbgb"));
                if (map2 != null) {
                    if (!map2.isEmpty()) {
                        try {
                            HashMap map3 = (HashMap) map2.get(C3387n.m6897a("004Rba7bgb"));
                            try {
                                if (map3 != null && !map3.isEmpty()) {
                                    HashMap map4 = new HashMap();
                                    for (Map.Entry entry : map3.entrySet()) {
                                        String str = (String) entry.getKey();
                                        HashMap map5 = (HashMap) entry.getValue();
                                        HashMap map6 = new HashMap();
                                        if (map5 != null && !map5.isEmpty()) {
                                            for (Map.Entry entry2 : map5.entrySet()) {
                                                String str2 = (String) entry2.getKey();
                                                ArrayList arrayList3 = (ArrayList) entry2.getValue();
                                                ArrayList arrayList4 = new ArrayList();
                                                if (arrayList3 != null && !arrayList3.isEmpty()) {
                                                    Iterator it = arrayList3.iterator();
                                                    while (it.hasNext()) {
                                                        String str3 = (String) it.next();
                                                        if (m6853b(str3)) {
                                                            arrayList4.add(str3);
                                                        }
                                                    }
                                                }
                                                if (!arrayList4.isEmpty()) {
                                                    map6.put(str2, arrayList4);
                                                }
                                            }
                                        }
                                        if (!map6.isEmpty()) {
                                            map4.put(str, map6);
                                        }
                                    }
                                    j11 = 0;
                                    if (!map4.isEmpty()) {
                                        try {
                                            FlyLog.getInstance().m7919d("DM busi w 2 cac: " + map4, new Object[0]);
                                            if (this.f5084i.writeLock().tryLock(3000L, TimeUnit.MILLISECONDS)) {
                                                this.f5080e.clear();
                                                this.f5080e.putAll(map4);
                                                C3322ae.m6432b().m6459c(this.f5080e);
                                            }
                                            try {
                                                this.f5084i.writeLock().unlock();
                                            } catch (Throwable th4) {
                                                FlyLog.getInstance().m7921d(th4, "DM " + th4.getMessage(), new Object[0]);
                                            }
                                        } catch (Throwable th5) {
                                            try {
                                                FlyLog.getInstance().m7921d(th5, "DM " + th5.getMessage(), new Object[0]);
                                                try {
                                                    this.f5084i.writeLock().unlock();
                                                } catch (Throwable th6) {
                                                    FlyLog.getInstance().m7921d(th6, "DM " + th6.getMessage(), new Object[0]);
                                                }
                                            } finally {
                                            }
                                        }
                                    } else {
                                        FlyLog.getInstance().m7919d("DM busi no avai dm", new Object[0]);
                                    }
                                } else {
                                    j11 = 0;
                                    C3322ae.m6432b().m6459c((HashMap<String, HashMap<String, ArrayList<String>>>) null);
                                }
                            } catch (Throwable th7) {
                                th = th7;
                                try {
                                    FlyLog.getInstance().m7921d(th, "DM " + th.getMessage(), new Object[0]);
                                    arrayList2 = (ArrayList) map2.get("p");
                                    if (arrayList2 == null) {
                                        C3322ae.m6432b().m6446a((ArrayList<String>) null);
                                    }
                                } finally {
                                    countDownLatch.countDown();
                                }
                            }
                        } catch (Throwable th8) {
                            th = th8;
                            j11 = 0;
                        }
                        try {
                            arrayList2 = (ArrayList) map2.get("p");
                            if (arrayList2 == null && !arrayList2.isEmpty()) {
                                ArrayList arrayList5 = new ArrayList();
                                Iterator it2 = arrayList2.iterator();
                                while (it2.hasNext()) {
                                    String str4 = (String) it2.next();
                                    if (m6853b(str4)) {
                                        arrayList5.add(str4);
                                    }
                                }
                                if (!arrayList5.isEmpty()) {
                                    FlyLog.getInstance().m7919d("DM prx w 2 cac: " + arrayList5, new Object[0]);
                                    this.f5082g.clear();
                                    this.f5082g.addAll(arrayList5);
                                    C3322ae.m6432b().m6446a(this.f5082g);
                                } else {
                                    FlyLog.getInstance().m7919d("DM prx no avai dm", new Object[0]);
                                }
                            } else {
                                C3322ae.m6432b().m6446a((ArrayList<String>) null);
                            }
                        } catch (Throwable th9) {
                            FlyLog.getInstance().m7921d(th9, "DM " + th9.getMessage(), new Object[0]);
                        }
                    } else {
                        j11 = 0;
                        C3322ae.m6432b().m6446a((ArrayList<String>) null);
                        C3322ae.m6432b().m6459c((HashMap<String, HashMap<String, ArrayList<String>>>) null);
                    }
                }
            }
            j11 = 0;
            m6850a(countDownLatch, i11 + 1);
        } else {
            j11 = 0;
            FlyLog.getInstance().m7935w("DM No pdm");
        }
    }

    /* renamed from: a */
    private boolean m6851a(String str, String str2) {
        Long l11;
        boolean z11 = true;
        try {
            if (this.f5085j.readLock().tryLock(3000L, TimeUnit.MILLISECONDS)) {
                String str3 = str + "_" + str2;
                if (this.f5083h != null && this.f5083h.containsKey(str3) && (l11 = this.f5083h.get(str3)) != null) {
                    if (System.currentTimeMillis() - l11.longValue() < 1800000) {
                        z11 = false;
                    }
                }
            }
            try {
                this.f5085j.readLock().unlock();
            } catch (Throwable th2) {
                FlyLog.getInstance().m7921d(th2, "DM " + th2.getMessage(), new Object[0]);
            }
        } catch (Throwable th3) {
            try {
                FlyLog.getInstance().m7921d(th3, "DM " + th3.getMessage(), new Object[0]);
                try {
                    this.f5085j.readLock().unlock();
                } catch (Throwable th4) {
                    FlyLog.getInstance().m7921d(th4, "DM " + th4.getMessage(), new Object[0]);
                }
            } catch (Throwable th5) {
                try {
                    this.f5085j.readLock().unlock();
                } catch (Throwable th6) {
                    FlyLog.getInstance().m7921d(th6, "DM " + th6.getMessage(), new Object[0]);
                }
                throw th5;
            }
        }
        FlyLog.getInstance().m7919d("DM ck dur: " + str + Constants.ACCEPT_TIME_SEPARATOR_SERVER + str2 + ", pass: " + z11, new Object[0]);
        return z11;
    }

    /* renamed from: a */
    private boolean m6852a(String str, String str2, String str3) {
        boolean zM6853b = m6853b(str3);
        if (zM6853b) {
            try {
                if (this.f5085j.writeLock().tryLock(3000L, TimeUnit.MILLISECONDS)) {
                    this.f5083h.put(str + "_" + str2, Long.valueOf(System.currentTimeMillis()));
                    C3322ae.m6432b().m6465e(this.f5083h);
                }
                try {
                    this.f5085j.writeLock().unlock();
                    return zM6853b;
                } catch (Throwable th2) {
                    FlyLog.getInstance().m7921d(th2, "DM " + th2.getMessage(), new Object[0]);
                }
            } catch (Throwable th3) {
                try {
                    FlyLog.getInstance().m7921d(th3, "DM " + th3.getMessage(), new Object[0]);
                    try {
                        this.f5085j.writeLock().unlock();
                    } catch (Throwable th4) {
                        FlyLog.getInstance().m7921d(th4, "DM " + th4.getMessage(), new Object[0]);
                    }
                } catch (Throwable th5) {
                    try {
                        this.f5085j.writeLock().unlock();
                    } catch (Throwable th6) {
                        FlyLog.getInstance().m7921d(th6, "DM " + th6.getMessage(), new Object[0]);
                    }
                    throw th5;
                }
            }
        }
        return zM6853b;
    }
}
