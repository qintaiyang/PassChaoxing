package cn.fly.commons;

import android.text.TextUtils;
import cn.fly.tools.FlyLog;
import cn.fly.tools.network.NetworkHelper;
import cn.fly.tools.utils.HashonHelper;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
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
public class C2784j {

    /* renamed from: d */
    private static volatile C2784j f3130d;

    /* renamed from: g */
    private ArrayList<String> f3133g;

    /* renamed from: h */
    private volatile HashMap<String, Long> f3134h;

    /* renamed from: i */
    private ReentrantReadWriteLock f3135i;

    /* renamed from: j */
    private ReentrantReadWriteLock f3136j;

    /* renamed from: c */
    private static final CountDownLatch f3129c = new CountDownLatch(1);

    /* renamed from: a */
    public static HashMap<String, String> f3127a = new HashMap<>();

    /* renamed from: b */
    private static final ArrayList<String> f3128b = new ArrayList<>(Arrays.asList("cfgc.zztfly.com"));

    /* renamed from: k */
    private volatile CountDownLatch f3137k = f3129c;

    /* renamed from: l */
    private volatile boolean f3138l = true;

    /* renamed from: e */
    private volatile HashMap<String, HashMap<String, ArrayList<String>>> f3131e = C2723ae.m2847b().m2894q();

    /* renamed from: f */
    private volatile HashMap<String, String> f3132f = C2723ae.m2847b().m2895r();

    /* renamed from: b */
    public void m3294b() {
        this.f3138l = false;
    }

    /* renamed from: c */
    public void m3295c() {
        if (this.f3137k != f3129c && this.f3137k.getCount() != 0) {
            FlyLog.getInstance().d("DM obt abort", new Object[0]);
            return;
        }
        FlyLog.getInstance().d("DM obt start", new Object[0]);
        this.f3137k = new CountDownLatch(1);
        C2721ac.f2838a.execute(new Runnable() { // from class: cn.fly.commons.j.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C2784j c2784j = C2784j.this;
                c2784j.m3287a(c2784j.f3137k, 0);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    static {
        f3127a.put("gcfg", "cfgc.zztfly.com");
        f3127a.put("gclg", "upc.zztfly.com");
        f3127a.put("el", "errc.zztfly.com");
        f3127a.put("dg", "devc.zztfly.com");
        f3127a.put("dtc", "fdl.zztfly.com");
        f3127a.put("tcig", "tgc.zztfly.com");
        f3127a.put("gdg", "gd.zztfly.com");
    }

    /* renamed from: b */
    private boolean m3290b(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                InetAddress[] allByName = InetAddress.getAllByName(str);
                if (allByName != null) {
                    for (InetAddress inetAddress : allByName) {
                        if (!m3291c(inetAddress.getHostAddress())) {
                            FlyLog.getInstance().d("DM ck ht: " + str + ", fai", new Object[0]);
                            return false;
                        }
                    }
                }
                FlyLog.getInstance().d("DM ck ht: " + str + ", suc", new Object[0]);
                return true;
            } catch (Throwable th) {
                FlyLog.getInstance().d(th, "DM " + th.getMessage(), new Object[0]);
            }
        }
        FlyLog.getInstance().d("DM ck ht: " + str + ", fai_emp|exp", new Object[0]);
        return false;
    }

    private C2784j() {
        ArrayList<String> arrayListM2896s = C2723ae.m2847b().m2896s();
        this.f3133g = arrayListM2896s;
        if (arrayListM2896s == null || arrayListM2896s.isEmpty()) {
            this.f3133g = f3128b;
        }
        this.f3134h = C2723ae.m2847b().m2897t();
        this.f3135i = new ReentrantReadWriteLock();
        this.f3136j = new ReentrantReadWriteLock();
    }

    /* renamed from: a */
    public static C2784j m3284a() {
        if (f3130d == null) {
            synchronized (C2784j.class) {
                try {
                    if (f3130d == null) {
                        f3130d = new C2784j();
                    }
                } finally {
                }
            }
        }
        return f3130d;
    }

    /* renamed from: c */
    private static boolean m3291c(String str) {
        if (TextUtils.isEmpty(str) || str.equals("127.0.0.1") || str.startsWith("10.") || str.startsWith("192.168")) {
            return false;
        }
        if (str.startsWith("172.")) {
            String[] strArrSplit = str.split("\\.");
            if (strArrSplit.length > 1) {
                try {
                    int i2 = Integer.parseInt(strArrSplit[1]);
                    return i2 < 16 || i2 > 31;
                } catch (Throwable th) {
                    FlyLog.getInstance().d(th, "DM " + th.getMessage(), new Object[0]);
                }
            }
        }
        return true;
    }

    /* renamed from: a */
    public String m3292a(String str) {
        return C2792r.m3353a(m3284a().m3293a("FCOMMON", str, f3127a.get(str), false));
    }

    /* renamed from: a */
    public String m3293a(String str, String str2, String str3, boolean z) {
        HashMap<String, ArrayList<String>> map;
        ArrayList<String> arrayList;
        FlyLog.getInstance().d("DM get: " + str + "-" + str2 + "-" + str3 + "-" + z, new Object[0]);
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && this.f3138l) {
            boolean z2 = this.f3137k.getCount() == 0;
            try {
                if (this.f3135i.readLock().tryLock(3000L, TimeUnit.MILLISECONDS) && this.f3131e != null && this.f3131e.containsKey(str) && (map = this.f3131e.get(str)) != null && map.containsKey(str2) && (arrayList = map.get(str2)) != null && !arrayList.isEmpty()) {
                    Iterator<String> it = arrayList.iterator();
                    while (it.hasNext()) {
                        String next = it.next();
                        if (z && m3288a(str, str2)) {
                            if (m3289a(str, str2, next)) {
                                FlyLog.getInstance().d("DM rtn [cac|chk]: " + str + "-" + str2 + ": " + next, new Object[0]);
                                HashMap<String, String> map2 = this.f3132f;
                                StringBuilder sb = new StringBuilder();
                                sb.append(str);
                                sb.append("-");
                                sb.append(str2);
                                map2.put(sb.toString(), next);
                                C2723ae.m2847b().m2877d(this.f3132f);
                                try {
                                    this.f3135i.readLock().unlock();
                                    return next;
                                } catch (Throwable th) {
                                    FlyLog.getInstance().d(th, "DM " + th.getMessage(), new Object[0]);
                                    return next;
                                }
                            }
                        } else {
                            if (this.f3132f.containsKey(str + "-" + str2)) {
                                String str4 = this.f3132f.get(str + "-" + str2);
                                FlyLog.getInstance().d("DM rtn [cac|chk_abt]: " + str + "-" + str2 + ": " + str4, new Object[0]);
                                try {
                                    this.f3135i.readLock().unlock();
                                    return str4;
                                } catch (Throwable th2) {
                                    FlyLog.getInstance().d(th2, "DM " + th2.getMessage(), new Object[0]);
                                    return str4;
                                }
                            }
                            if (!TextUtils.isEmpty(next)) {
                                FlyLog.getInstance().d("DM rtn [cac]: " + str + "-" + str2 + ": " + next, new Object[0]);
                                try {
                                    this.f3135i.readLock().unlock();
                                    return next;
                                } catch (Throwable th3) {
                                    FlyLog.getInstance().d(th3, "DM " + th3.getMessage(), new Object[0]);
                                    return next;
                                }
                            }
                        }
                    }
                }
                try {
                    this.f3135i.readLock().unlock();
                } catch (Throwable th4) {
                    FlyLog.getInstance().d(th4, "DM " + th4.getMessage(), new Object[0]);
                }
            } catch (Throwable th5) {
                try {
                    FlyLog.getInstance().d(th5, "DM " + th5.getMessage(), new Object[0]);
                    try {
                        this.f3135i.readLock().unlock();
                    } catch (Throwable th6) {
                        FlyLog.getInstance().d(th6, "DM " + th6.getMessage(), new Object[0]);
                    }
                } catch (Throwable th7) {
                    try {
                        this.f3135i.readLock().unlock();
                    } catch (Throwable th8) {
                        FlyLog.getInstance().d(th8, "DM " + th8.getMessage(), new Object[0]);
                    }
                    throw th7;
                }
            }
            try {
                this.f3132f.remove(str + "-" + str2);
                C2723ae.m2847b().m2877d(this.f3132f);
                if (z && m3288a(str, str2)) {
                    if (m3289a(str, str2, str3)) {
                        FlyLog.getInstance().d("DM rtn [def|chk_true]: " + str + "-" + str2 + ": " + str3, new Object[0]);
                        HashMap<String, String> map3 = this.f3132f;
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(str);
                        sb2.append("-");
                        sb2.append(str2);
                        map3.put(sb2.toString(), str3);
                        C2723ae.m2847b().m2877d(this.f3132f);
                    } else if (!z2) {
                        if (this.f3137k.await(5000L, TimeUnit.MILLISECONDS)) {
                            FlyLog.getInstance().d("DM awt next", new Object[0]);
                            return m3293a(str, str2, str3, z);
                        }
                        FlyLog.getInstance().d("DM rtn [def|awt_to]" + str + "-" + str2 + ": " + str3, new Object[0]);
                    } else {
                        FlyLog.getInstance().d("DM rtn [def|chk_false]" + str + "-" + str2 + ": " + str3, new Object[0]);
                    }
                } else {
                    if (this.f3132f.containsKey(str + "-" + str2)) {
                        String str5 = this.f3132f.get(str + "-" + str2);
                        FlyLog.getInstance().d("DM rtn [def|chk_abt]: " + str + "-" + str2 + ": " + str5, new Object[0]);
                        return str5;
                    }
                    FlyLog.getInstance().d("DM rtn [def]" + str + "-" + str2 + ": " + str3, new Object[0]);
                }
                return str3;
            } catch (Throwable th9) {
                FlyLog.getInstance().d(th9, "DM " + th9.getMessage(), new Object[0]);
                FlyLog.getInstance().d("DM rtn [def|exp]" + str + "-" + str2 + ": " + str3, new Object[0]);
                return str3;
            }
        }
        FlyLog.getInstance().d("DM Params 'sName' or 'aName' is null", new Object[0]);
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
    public void m3287a(CountDownLatch countDownLatch, int i2) {
        long j2;
        ArrayList<String> arrayList;
        Object obj;
        ArrayList arrayList2;
        try {
            arrayList = this.f3133g;
            try {
            } catch (Throwable th) {
                th = th;
                try {
                    FlyLog.getInstance().d(th, "DM " + th.getMessage(), new Object[0]);
                    m3287a(countDownLatch, i2 + 1);
                    if (countDownLatch.getCount() <= j2) {
                        return;
                    }
                } finally {
                    if (countDownLatch.getCount() > j2) {
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
            j2 = 0;
        }
        if (arrayList != null && i2 < arrayList.size()) {
            String strM3353a = C2792r.m3353a(this.f3133g.get(i2) + "/dm");
            HashMap map = new HashMap();
            map.put(C2788n.m3334a("006bhhWcf-dAca"), C2791q.m3341a());
            NetworkHelper.NetworkTimeOut networkTimeOut = new NetworkHelper.NetworkTimeOut();
            networkTimeOut.connectionTimeout = 3000;
            networkTimeOut.readTimout = 5000;
            String strHttpGetNew = new NetworkHelper().httpGetNew(strM3353a, map, (HashMap) null, networkTimeOut);
            FlyLog.getInstance().d("DM resp: " + strHttpGetNew, new Object[0]);
            HashMap mapFromJson = HashonHelper.fromJson(strHttpGetNew);
            if (mapFromJson != null && !mapFromJson.isEmpty() && (obj = mapFromJson.get(C2788n.m3334a("004a0biba d"))) != null && ((Integer) obj).intValue() == 200) {
                HashMap map2 = (HashMap) mapFromJson.get(C2788n.m3334a("004_baSbgb"));
                if (map2 != null) {
                    if (!map2.isEmpty()) {
                        try {
                            HashMap map3 = (HashMap) map2.get(C2788n.m3334a("004Rba7bgb"));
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
                                                        if (m3290b(str3)) {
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
                                    j2 = 0;
                                    if (!map4.isEmpty()) {
                                        try {
                                            FlyLog.getInstance().d("DM busi w 2 cac: " + map4, new Object[0]);
                                            if (this.f3135i.writeLock().tryLock(3000L, TimeUnit.MILLISECONDS)) {
                                                this.f3131e.clear();
                                                this.f3131e.putAll(map4);
                                                C2723ae.m2847b().m2874c(this.f3131e);
                                            }
                                            try {
                                                this.f3135i.writeLock().unlock();
                                            } catch (Throwable th3) {
                                                FlyLog.getInstance().d(th3, "DM " + th3.getMessage(), new Object[0]);
                                            }
                                        } catch (Throwable th4) {
                                            try {
                                                FlyLog.getInstance().d(th4, "DM " + th4.getMessage(), new Object[0]);
                                                try {
                                                    this.f3135i.writeLock().unlock();
                                                } catch (Throwable th5) {
                                                    FlyLog.getInstance().d(th5, "DM " + th5.getMessage(), new Object[0]);
                                                }
                                            } finally {
                                            }
                                        }
                                    } else {
                                        FlyLog.getInstance().d("DM busi no avai dm", new Object[0]);
                                    }
                                } else {
                                    j2 = 0;
                                    C2723ae.m2847b().m2874c((HashMap<String, HashMap<String, ArrayList<String>>>) null);
                                }
                            } catch (Throwable th6) {
                                th = th6;
                                try {
                                    FlyLog.getInstance().d(th, "DM " + th.getMessage(), new Object[0]);
                                    arrayList2 = (ArrayList) map2.get("p");
                                    if (arrayList2 == null) {
                                        C2723ae.m2847b().m2861a((ArrayList<String>) null);
                                    }
                                } finally {
                                    countDownLatch.countDown();
                                }
                            }
                        } catch (Throwable th7) {
                            th = th7;
                            j2 = 0;
                        }
                        try {
                            arrayList2 = (ArrayList) map2.get("p");
                            if (arrayList2 == null && !arrayList2.isEmpty()) {
                                ArrayList arrayList5 = new ArrayList();
                                Iterator it2 = arrayList2.iterator();
                                while (it2.hasNext()) {
                                    String str4 = (String) it2.next();
                                    if (m3290b(str4)) {
                                        arrayList5.add(str4);
                                    }
                                }
                                if (!arrayList5.isEmpty()) {
                                    FlyLog.getInstance().d("DM prx w 2 cac: " + arrayList5, new Object[0]);
                                    this.f3133g.clear();
                                    this.f3133g.addAll(arrayList5);
                                    C2723ae.m2847b().m2861a(this.f3133g);
                                } else {
                                    FlyLog.getInstance().d("DM prx no avai dm", new Object[0]);
                                }
                            } else {
                                C2723ae.m2847b().m2861a((ArrayList<String>) null);
                            }
                        } catch (Throwable th8) {
                            FlyLog.getInstance().d(th8, "DM " + th8.getMessage(), new Object[0]);
                        }
                    } else {
                        j2 = 0;
                        C2723ae.m2847b().m2861a((ArrayList<String>) null);
                        C2723ae.m2847b().m2874c((HashMap<String, HashMap<String, ArrayList<String>>>) null);
                    }
                }
            }
            j2 = 0;
            m3287a(countDownLatch, i2 + 1);
        } else {
            j2 = 0;
            FlyLog.getInstance().w("DM No pdm");
        }
    }

    /* renamed from: a */
    private boolean m3288a(String str, String str2) {
        Long l2;
        boolean z = true;
        try {
            if (this.f3136j.readLock().tryLock(3000L, TimeUnit.MILLISECONDS)) {
                String str3 = str + "_" + str2;
                if (this.f3134h != null && this.f3134h.containsKey(str3) && (l2 = this.f3134h.get(str3)) != null) {
                    if (System.currentTimeMillis() - l2.longValue() < 1800000) {
                        z = false;
                    }
                }
            }
            try {
                this.f3136j.readLock().unlock();
            } catch (Throwable th) {
                FlyLog.getInstance().d(th, "DM " + th.getMessage(), new Object[0]);
            }
        } catch (Throwable th2) {
            try {
                FlyLog.getInstance().d(th2, "DM " + th2.getMessage(), new Object[0]);
                try {
                    this.f3136j.readLock().unlock();
                } catch (Throwable th3) {
                    FlyLog.getInstance().d(th3, "DM " + th3.getMessage(), new Object[0]);
                }
            } catch (Throwable th4) {
                try {
                    this.f3136j.readLock().unlock();
                } catch (Throwable th5) {
                    FlyLog.getInstance().d(th5, "DM " + th5.getMessage(), new Object[0]);
                }
                throw th4;
            }
        }
        FlyLog.getInstance().d("DM ck dur: " + str + "-" + str2 + ", pass: " + z, new Object[0]);
        return z;
    }

    /* renamed from: a */
    private boolean m3289a(String str, String str2, String str3) {
        boolean zM3290b = m3290b(str3);
        if (zM3290b) {
            try {
                if (this.f3136j.writeLock().tryLock(3000L, TimeUnit.MILLISECONDS)) {
                    this.f3134h.put(str + "_" + str2, Long.valueOf(System.currentTimeMillis()));
                    C2723ae.m2847b().m2880e(this.f3134h);
                }
                try {
                    this.f3136j.writeLock().unlock();
                    return zM3290b;
                } catch (Throwable th) {
                    FlyLog.getInstance().d(th, "DM " + th.getMessage(), new Object[0]);
                }
            } catch (Throwable th2) {
                try {
                    FlyLog.getInstance().d(th2, "DM " + th2.getMessage(), new Object[0]);
                    try {
                        this.f3136j.writeLock().unlock();
                    } catch (Throwable th3) {
                        FlyLog.getInstance().d(th3, "DM " + th3.getMessage(), new Object[0]);
                    }
                } catch (Throwable th4) {
                    try {
                        this.f3136j.writeLock().unlock();
                    } catch (Throwable th5) {
                        FlyLog.getInstance().d(th5, "DM " + th5.getMessage(), new Object[0]);
                    }
                    throw th4;
                }
            }
        }
        return zM3290b;
    }
}
