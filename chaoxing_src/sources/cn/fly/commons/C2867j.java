package cn.fly.commons;

import android.text.TextUtils;
import cn.fly.tools.FlyLog;
import cn.fly.tools.network.NetworkHelper;
import cn.fly.tools.utils.HashonHelper;
import com.alipay.sdk.app.PayTask;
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
public class C2867j {

    /* renamed from: d */
    private static volatile C2867j f3372d;

    /* renamed from: g */
    private ArrayList<String> f3375g;

    /* renamed from: h */
    private volatile HashMap<String, Long> f3376h;

    /* renamed from: i */
    private ReentrantReadWriteLock f3377i;

    /* renamed from: j */
    private ReentrantReadWriteLock f3378j;

    /* renamed from: c */
    private static final CountDownLatch f3371c = new CountDownLatch(1);

    /* renamed from: a */
    public static HashMap<String, String> f3369a = new HashMap<>();

    /* renamed from: b */
    private static final ArrayList<String> f3370b = new ArrayList<>(Arrays.asList("cfgc.zztfly.com"));

    /* renamed from: k */
    private volatile CountDownLatch f3379k = f3371c;

    /* renamed from: l */
    private volatile boolean f3380l = true;

    /* renamed from: e */
    private volatile HashMap<String, HashMap<String, ArrayList<String>>> f3373e = C2806ae.m3141b().m3188q();

    /* renamed from: f */
    private volatile HashMap<String, String> f3374f = C2806ae.m3141b().m3189r();

    /* renamed from: b */
    public void m3566b() {
        this.f3380l = false;
    }

    /* renamed from: c */
    public void m3567c() {
        if (this.f3379k != f3371c && this.f3379k.getCount() != 0) {
            FlyLog.getInstance().m4628d("DM obt abort", new Object[0]);
            return;
        }
        FlyLog.getInstance().m4628d("DM obt start", new Object[0]);
        this.f3379k = new CountDownLatch(1);
        C2804ac.f3080a.execute(new Runnable() { // from class: cn.fly.commons.j.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C2867j c2867j = C2867j.this;
                c2867j.m3559a(c2867j.f3379k, 0);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    static {
        f3369a.put("gcfg", "cfgc.zztfly.com");
        f3369a.put("gclg", "upc.zztfly.com");
        f3369a.put("el", "errc.zztfly.com");
        f3369a.put("dg", "devc.zztfly.com");
        f3369a.put("dtc", "fdl.zztfly.com");
        f3369a.put("tcig", "tgc.zztfly.com");
        f3369a.put("gdg", "gd.zztfly.com");
    }

    /* renamed from: b */
    private boolean m3562b(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                InetAddress[] allByName = InetAddress.getAllByName(str);
                if (allByName != null) {
                    for (InetAddress inetAddress : allByName) {
                        if (!m3563c(inetAddress.getHostAddress())) {
                            FlyLog.getInstance().m4628d("DM ck ht: " + str + ", fai", new Object[0]);
                            return false;
                        }
                    }
                }
                FlyLog.getInstance().m4628d("DM ck ht: " + str + ", suc", new Object[0]);
                return true;
            } catch (Throwable th) {
                FlyLog.getInstance().m4630d(th, "DM " + th.getMessage(), new Object[0]);
            }
        }
        FlyLog.getInstance().m4628d("DM ck ht: " + str + ", fai_emp|exp", new Object[0]);
        return false;
    }

    private C2867j() {
        ArrayList<String> arrayListM3190s = C2806ae.m3141b().m3190s();
        this.f3375g = arrayListM3190s;
        if (arrayListM3190s == null || arrayListM3190s.isEmpty()) {
            this.f3375g = f3370b;
        }
        this.f3376h = C2806ae.m3141b().m3191t();
        this.f3377i = new ReentrantReadWriteLock();
        this.f3378j = new ReentrantReadWriteLock();
    }

    /* renamed from: a */
    public static C2867j m3556a() {
        if (f3372d == null) {
            synchronized (C2867j.class) {
                try {
                    if (f3372d == null) {
                        f3372d = new C2867j();
                    }
                } finally {
                }
            }
        }
        return f3372d;
    }

    /* renamed from: c */
    private static boolean m3563c(String str) {
        if (TextUtils.isEmpty(str) || str.equals("127.0.0.1") || str.startsWith("10.") || str.startsWith("192.168")) {
            return false;
        }
        if (str.startsWith("172.")) {
            String[] strArrSplit = str.split("\\.");
            if (strArrSplit.length > 1) {
                try {
                    int i9 = Integer.parseInt(strArrSplit[1]);
                    return i9 < 16 || i9 > 31;
                } catch (Throwable th) {
                    FlyLog.getInstance().m4630d(th, "DM " + th.getMessage(), new Object[0]);
                }
            }
        }
        return true;
    }

    /* renamed from: a */
    public String m3564a(String str) {
        return C2875r.m3625a(m3556a().m3565a("FCOMMON", str, f3369a.get(str), false));
    }

    /* renamed from: a */
    public String m3565a(String str, String str2, String str3, boolean z9) {
        HashMap<String, ArrayList<String>> map;
        ArrayList<String> arrayList;
        FlyLog.getInstance().m4628d("DM get: " + str + "-" + str2 + "-" + str3 + "-" + z9, new Object[0]);
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && this.f3380l) {
            boolean z10 = this.f3379k.getCount() == 0;
            try {
                if (this.f3377i.readLock().tryLock(PayTask.f7964j, TimeUnit.MILLISECONDS) && this.f3373e != null && this.f3373e.containsKey(str) && (map = this.f3373e.get(str)) != null && map.containsKey(str2) && (arrayList = map.get(str2)) != null && !arrayList.isEmpty()) {
                    Iterator<String> it = arrayList.iterator();
                    while (it.hasNext()) {
                        String next = it.next();
                        if (z9 && m3560a(str, str2)) {
                            if (m3561a(str, str2, next)) {
                                FlyLog.getInstance().m4628d("DM rtn [cac|chk]: " + str + "-" + str2 + ": " + next, new Object[0]);
                                HashMap<String, String> map2 = this.f3374f;
                                StringBuilder sb = new StringBuilder();
                                sb.append(str);
                                sb.append("-");
                                sb.append(str2);
                                map2.put(sb.toString(), next);
                                C2806ae.m3141b().m3171d(this.f3374f);
                                try {
                                    this.f3377i.readLock().unlock();
                                    return next;
                                } catch (Throwable th) {
                                    FlyLog.getInstance().m4630d(th, "DM " + th.getMessage(), new Object[0]);
                                    return next;
                                }
                            }
                        } else {
                            if (this.f3374f.containsKey(str + "-" + str2)) {
                                String str4 = this.f3374f.get(str + "-" + str2);
                                FlyLog.getInstance().m4628d("DM rtn [cac|chk_abt]: " + str + "-" + str2 + ": " + str4, new Object[0]);
                                try {
                                    this.f3377i.readLock().unlock();
                                    return str4;
                                } catch (Throwable th2) {
                                    FlyLog.getInstance().m4630d(th2, "DM " + th2.getMessage(), new Object[0]);
                                    return str4;
                                }
                            }
                            if (!TextUtils.isEmpty(next)) {
                                FlyLog.getInstance().m4628d("DM rtn [cac]: " + str + "-" + str2 + ": " + next, new Object[0]);
                                try {
                                    this.f3377i.readLock().unlock();
                                    return next;
                                } catch (Throwable th3) {
                                    FlyLog.getInstance().m4630d(th3, "DM " + th3.getMessage(), new Object[0]);
                                    return next;
                                }
                            }
                        }
                    }
                }
                try {
                    this.f3377i.readLock().unlock();
                } catch (Throwable th4) {
                    FlyLog.getInstance().m4630d(th4, "DM " + th4.getMessage(), new Object[0]);
                }
            } catch (Throwable th5) {
                try {
                    FlyLog.getInstance().m4630d(th5, "DM " + th5.getMessage(), new Object[0]);
                    try {
                        this.f3377i.readLock().unlock();
                    } catch (Throwable th6) {
                        FlyLog.getInstance().m4630d(th6, "DM " + th6.getMessage(), new Object[0]);
                    }
                } catch (Throwable th7) {
                    try {
                        this.f3377i.readLock().unlock();
                    } catch (Throwable th8) {
                        FlyLog.getInstance().m4630d(th8, "DM " + th8.getMessage(), new Object[0]);
                    }
                    throw th7;
                }
            }
            try {
                this.f3374f.remove(str + "-" + str2);
                C2806ae.m3141b().m3171d(this.f3374f);
                if (z9 && m3560a(str, str2)) {
                    if (m3561a(str, str2, str3)) {
                        FlyLog.getInstance().m4628d("DM rtn [def|chk_true]: " + str + "-" + str2 + ": " + str3, new Object[0]);
                        HashMap<String, String> map3 = this.f3374f;
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(str);
                        sb2.append("-");
                        sb2.append(str2);
                        map3.put(sb2.toString(), str3);
                        C2806ae.m3141b().m3171d(this.f3374f);
                    } else if (!z10) {
                        if (this.f3379k.await(5000L, TimeUnit.MILLISECONDS)) {
                            FlyLog.getInstance().m4628d("DM awt next", new Object[0]);
                            return m3565a(str, str2, str3, z9);
                        }
                        FlyLog.getInstance().m4628d("DM rtn [def|awt_to]" + str + "-" + str2 + ": " + str3, new Object[0]);
                    } else {
                        FlyLog.getInstance().m4628d("DM rtn [def|chk_false]" + str + "-" + str2 + ": " + str3, new Object[0]);
                    }
                } else {
                    if (this.f3374f.containsKey(str + "-" + str2)) {
                        String str5 = this.f3374f.get(str + "-" + str2);
                        FlyLog.getInstance().m4628d("DM rtn [def|chk_abt]: " + str + "-" + str2 + ": " + str5, new Object[0]);
                        return str5;
                    }
                    FlyLog.getInstance().m4628d("DM rtn [def]" + str + "-" + str2 + ": " + str3, new Object[0]);
                }
                return str3;
            } catch (Throwable th9) {
                FlyLog.getInstance().m4630d(th9, "DM " + th9.getMessage(), new Object[0]);
                FlyLog.getInstance().m4628d("DM rtn [def|exp]" + str + "-" + str2 + ": " + str3, new Object[0]);
                return str3;
            }
        }
        FlyLog.getInstance().m4628d("DM Params 'sName' or 'aName' is null", new Object[0]);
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
    public void m3559a(CountDownLatch countDownLatch, int i9) {
        long j9;
        ArrayList<String> arrayList;
        Object obj;
        ArrayList arrayList2;
        try {
            arrayList = this.f3375g;
            try {
            } catch (Throwable th) {
                th = th;
                try {
                    FlyLog.getInstance().m4630d(th, "DM " + th.getMessage(), new Object[0]);
                    m3559a(countDownLatch, i9 + 1);
                    if (countDownLatch.getCount() <= j9) {
                        return;
                    }
                } finally {
                    if (countDownLatch.getCount() > j9) {
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
            j9 = 0;
        }
        if (arrayList != null && i9 < arrayList.size()) {
            String strM3625a = C2875r.m3625a(this.f3375g.get(i9) + "/dm");
            HashMap<String, Object> map = new HashMap<>();
            map.put(C2871n.m3606a("006bhhWcf-dAca"), C2874q.m3613a());
            NetworkHelper.NetworkTimeOut networkTimeOut = new NetworkHelper.NetworkTimeOut();
            networkTimeOut.connectionTimeout = 3000;
            networkTimeOut.readTimout = 5000;
            String strHttpGetNew = new NetworkHelper().httpGetNew(strM3625a, map, null, networkTimeOut);
            FlyLog.getInstance().m4628d("DM resp: " + strHttpGetNew, new Object[0]);
            HashMap mapFromJson = HashonHelper.fromJson(strHttpGetNew);
            if (mapFromJson != null && !mapFromJson.isEmpty() && (obj = mapFromJson.get(C2871n.m3606a("004a0biba d"))) != null && ((Integer) obj).intValue() == 200) {
                HashMap map2 = (HashMap) mapFromJson.get(C2871n.m3606a("004_baSbgb"));
                if (map2 != null) {
                    if (!map2.isEmpty()) {
                        try {
                            HashMap map3 = (HashMap) map2.get(C2871n.m3606a("004Rba7bgb"));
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
                                                        if (m3562b(str3)) {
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
                                    j9 = 0;
                                    if (!map4.isEmpty()) {
                                        try {
                                            FlyLog.getInstance().m4628d("DM busi w 2 cac: " + map4, new Object[0]);
                                            if (this.f3377i.writeLock().tryLock(PayTask.f7964j, TimeUnit.MILLISECONDS)) {
                                                this.f3373e.clear();
                                                this.f3373e.putAll(map4);
                                                C2806ae.m3141b().m3168c(this.f3373e);
                                            }
                                            try {
                                                this.f3377i.writeLock().unlock();
                                            } catch (Throwable th3) {
                                                FlyLog.getInstance().m4630d(th3, "DM " + th3.getMessage(), new Object[0]);
                                            }
                                        } catch (Throwable th4) {
                                            try {
                                                FlyLog.getInstance().m4630d(th4, "DM " + th4.getMessage(), new Object[0]);
                                                try {
                                                    this.f3377i.writeLock().unlock();
                                                } catch (Throwable th5) {
                                                    FlyLog.getInstance().m4630d(th5, "DM " + th5.getMessage(), new Object[0]);
                                                }
                                            } finally {
                                            }
                                        }
                                    } else {
                                        FlyLog.getInstance().m4628d("DM busi no avai dm", new Object[0]);
                                    }
                                } else {
                                    j9 = 0;
                                    C2806ae.m3141b().m3168c((HashMap<String, HashMap<String, ArrayList<String>>>) null);
                                }
                            } catch (Throwable th6) {
                                th = th6;
                                try {
                                    FlyLog.getInstance().m4630d(th, "DM " + th.getMessage(), new Object[0]);
                                    arrayList2 = (ArrayList) map2.get("p");
                                    if (arrayList2 == null) {
                                        C2806ae.m3141b().m3155a((ArrayList<String>) null);
                                    }
                                } finally {
                                    countDownLatch.countDown();
                                }
                            }
                        } catch (Throwable th7) {
                            th = th7;
                            j9 = 0;
                        }
                        try {
                            arrayList2 = (ArrayList) map2.get("p");
                            if (arrayList2 == null && !arrayList2.isEmpty()) {
                                ArrayList arrayList5 = new ArrayList();
                                Iterator it2 = arrayList2.iterator();
                                while (it2.hasNext()) {
                                    String str4 = (String) it2.next();
                                    if (m3562b(str4)) {
                                        arrayList5.add(str4);
                                    }
                                }
                                if (!arrayList5.isEmpty()) {
                                    FlyLog.getInstance().m4628d("DM prx w 2 cac: " + arrayList5, new Object[0]);
                                    this.f3375g.clear();
                                    this.f3375g.addAll(arrayList5);
                                    C2806ae.m3141b().m3155a(this.f3375g);
                                } else {
                                    FlyLog.getInstance().m4628d("DM prx no avai dm", new Object[0]);
                                }
                            } else {
                                C2806ae.m3141b().m3155a((ArrayList<String>) null);
                            }
                        } catch (Throwable th8) {
                            FlyLog.getInstance().m4630d(th8, "DM " + th8.getMessage(), new Object[0]);
                        }
                    } else {
                        j9 = 0;
                        C2806ae.m3141b().m3155a((ArrayList<String>) null);
                        C2806ae.m3141b().m3168c((HashMap<String, HashMap<String, ArrayList<String>>>) null);
                    }
                }
            }
            j9 = 0;
            m3559a(countDownLatch, i9 + 1);
        } else {
            j9 = 0;
            FlyLog.getInstance().m4644w("DM No pdm");
        }
    }

    /* renamed from: a */
    private boolean m3560a(String str, String str2) {
        Long l9;
        boolean z9 = true;
        try {
            if (this.f3378j.readLock().tryLock(PayTask.f7964j, TimeUnit.MILLISECONDS)) {
                String str3 = str + "_" + str2;
                if (this.f3376h != null && this.f3376h.containsKey(str3) && (l9 = this.f3376h.get(str3)) != null) {
                    if (System.currentTimeMillis() - l9.longValue() < 1800000) {
                        z9 = false;
                    }
                }
            }
            try {
                this.f3378j.readLock().unlock();
            } catch (Throwable th) {
                FlyLog.getInstance().m4630d(th, "DM " + th.getMessage(), new Object[0]);
            }
        } catch (Throwable th2) {
            try {
                FlyLog.getInstance().m4630d(th2, "DM " + th2.getMessage(), new Object[0]);
                try {
                    this.f3378j.readLock().unlock();
                } catch (Throwable th3) {
                    FlyLog.getInstance().m4630d(th3, "DM " + th3.getMessage(), new Object[0]);
                }
            } catch (Throwable th4) {
                try {
                    this.f3378j.readLock().unlock();
                } catch (Throwable th5) {
                    FlyLog.getInstance().m4630d(th5, "DM " + th5.getMessage(), new Object[0]);
                }
                throw th4;
            }
        }
        FlyLog.getInstance().m4628d("DM ck dur: " + str + "-" + str2 + ", pass: " + z9, new Object[0]);
        return z9;
    }

    /* renamed from: a */
    private boolean m3561a(String str, String str2, String str3) {
        boolean zM3562b = m3562b(str3);
        if (zM3562b) {
            try {
                if (this.f3378j.writeLock().tryLock(PayTask.f7964j, TimeUnit.MILLISECONDS)) {
                    this.f3376h.put(str + "_" + str2, Long.valueOf(System.currentTimeMillis()));
                    C2806ae.m3141b().m3174e(this.f3376h);
                }
                try {
                    this.f3378j.writeLock().unlock();
                    return zM3562b;
                } catch (Throwable th) {
                    FlyLog.getInstance().m4630d(th, "DM " + th.getMessage(), new Object[0]);
                }
            } catch (Throwable th2) {
                try {
                    FlyLog.getInstance().m4630d(th2, "DM " + th2.getMessage(), new Object[0]);
                    try {
                        this.f3378j.writeLock().unlock();
                    } catch (Throwable th3) {
                        FlyLog.getInstance().m4630d(th3, "DM " + th3.getMessage(), new Object[0]);
                    }
                } catch (Throwable th4) {
                    try {
                        this.f3378j.writeLock().unlock();
                    } catch (Throwable th5) {
                        FlyLog.getInstance().m4630d(th5, "DM " + th5.getMessage(), new Object[0]);
                    }
                    throw th4;
                }
            }
        }
        return zM3562b;
    }
}
