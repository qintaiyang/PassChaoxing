package com.umeng.commonsdk.statistics.idtracking;

import android.content.Context;
import android.text.TextUtils;
import com.umeng.analytics.pro.C30761bd;
import com.umeng.analytics.pro.C30795ck;
import com.umeng.analytics.pro.C30801cq;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.statistics.common.HelperUtils;
import com.umeng.commonsdk.statistics.common.MLog;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;
import com.umeng.commonsdk.statistics.proto.C30957a;
import com.umeng.commonsdk.statistics.proto.C30958b;
import com.umeng.commonsdk.statistics.proto.C30959c;
import com.umeng.commonsdk.utils.C30965d;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p1096xr.C41468i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.commonsdk.statistics.idtracking.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30939f {

    /* renamed from: a */
    public static final long f119232a = 86400000;

    /* renamed from: b */
    public static C30939f f119233b;

    /* renamed from: c */
    private static final String f119234c = C30761bd.m125244b().m125247b("id");

    /* renamed from: j */
    private static Object f119235j = new Object();

    /* renamed from: d */
    private File f119236d;

    /* renamed from: f */
    private long f119238f;

    /* renamed from: i */
    private a f119241i;

    /* renamed from: e */
    private C30959c f119237e = null;

    /* renamed from: h */
    private Set<AbstractC30934a> f119240h = new HashSet();

    /* renamed from: g */
    private long f119239g = 86400000;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.umeng.commonsdk.statistics.idtracking.f$a */
    public static class a {

        /* renamed from: a */
        private Context f119242a;

        /* renamed from: b */
        private Set<String> f119243b = new HashSet();

        /* renamed from: a */
        public synchronized boolean m126269a(String str) {
            return !this.f119243b.contains(str);
        }

        /* renamed from: b */
        public synchronized void m126271b(String str) {
            this.f119243b.add(str);
        }

        /* renamed from: a */
        public synchronized void m126268a() {
            try {
                if (!this.f119243b.isEmpty()) {
                    StringBuilder sb2 = new StringBuilder();
                    Iterator<String> it = this.f119243b.iterator();
                    while (it.hasNext()) {
                        sb2.append(it.next());
                        sb2.append(',');
                    }
                    sb2.deleteCharAt(sb2.length() - 1);
                    PreferenceWrapper.getDefault(this.f119242a).edit().putString("invld_id", sb2.toString()).commit();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }

        /* renamed from: c */
        public void m126272c(String str) {
            this.f119243b.remove(str);
        }

        public a(Context context) {
            this.f119242a = context;
        }

        /* renamed from: b */
        public synchronized void m126270b() {
            String[] strArrSplit;
            String string = PreferenceWrapper.getDefault(this.f119242a).getString("invld_id", null);
            if (!TextUtils.isEmpty(string) && (strArrSplit = string.split(",")) != null) {
                for (String str : strArrSplit) {
                    if (!TextUtils.isEmpty(str)) {
                        this.f119243b.add(str);
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public static synchronized void m126255a() {
        C30939f c30939f = f119233b;
        if (c30939f != null) {
            c30939f.m126265e();
            f119233b = null;
        }
    }

    /* renamed from: h */
    private synchronized void m126259h() {
        try {
            C30959c c30959c = new C30959c();
            HashMap map = new HashMap();
            ArrayList arrayList = new ArrayList();
            for (AbstractC30934a abstractC30934a : this.f119240h) {
                if (abstractC30934a.m126250c()) {
                    if (abstractC30934a.m126251d() != null) {
                        map.put(abstractC30934a.m126249b(), abstractC30934a.m126251d());
                    }
                    if (abstractC30934a.m126252e() != null && !abstractC30934a.m126252e().isEmpty()) {
                        arrayList.addAll(abstractC30934a.m126252e());
                    }
                }
            }
            c30959c.m126386a(arrayList);
            c30959c.m126387a(map);
            synchronized (this) {
                this.f119237e = c30959c;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: b */
    public synchronized void m126262b() {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - this.f119238f >= this.f119239g) {
                boolean z11 = false;
                for (AbstractC30934a abstractC30934a : this.f119240h) {
                    if (abstractC30934a.m126250c() && abstractC30934a.m126248a()) {
                        if (!abstractC30934a.m126250c()) {
                            this.f119241i.m126271b(abstractC30934a.m126249b());
                        }
                        z11 = true;
                    }
                }
                if (z11) {
                    m126259h();
                    this.f119241i.m126268a();
                    m126267g();
                }
                this.f119238f = jCurrentTimeMillis;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: c */
    public synchronized C30959c m126263c() {
        return this.f119237e;
    }

    /* renamed from: d */
    public String m126264d() {
        return null;
    }

    /* renamed from: e */
    public synchronized void m126265e() {
        try {
            if (f119233b == null) {
                return;
            }
            boolean z11 = false;
            for (AbstractC30934a abstractC30934a : this.f119240h) {
                if (abstractC30934a.m126250c() && abstractC30934a.m126252e() != null && !abstractC30934a.m126252e().isEmpty()) {
                    abstractC30934a.m126247a((List<C30957a>) null);
                    z11 = true;
                }
            }
            if (z11) {
                this.f119237e.m126392b(false);
                m126267g();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: f */
    public synchronized void m126266f() {
        C30959c c30959cM126260i = m126260i();
        if (c30959cM126260i == null) {
            return;
        }
        m126256a(c30959cM126260i);
        ArrayList arrayList = new ArrayList(this.f119240h.size());
        synchronized (this) {
            try {
                this.f119237e = c30959cM126260i;
                for (AbstractC30934a abstractC30934a : this.f119240h) {
                    abstractC30934a.m126246a(this.f119237e);
                    if (!abstractC30934a.m126250c()) {
                        arrayList.add(abstractC30934a);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    this.f119240h.remove((AbstractC30934a) it.next());
                }
                m126259h();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: g */
    public synchronized void m126267g() {
        C30959c c30959c = this.f119237e;
        if (c30959c != null) {
            m126258b(c30959c);
        }
    }

    /* renamed from: i */
    private C30959c m126260i() {
        Throwable th2;
        FileInputStream fileInputStream;
        synchronized (f119235j) {
            if (!this.f119236d.exists()) {
                return null;
            }
            try {
                fileInputStream = new FileInputStream(this.f119236d);
                try {
                    try {
                        byte[] streamToByteArray = HelperUtils.readStreamToByteArray(fileInputStream);
                        C30959c c30959c = new C30959c();
                        new C30795ck().m125468a(c30959c, streamToByteArray);
                        HelperUtils.safeClose(fileInputStream);
                        return c30959c;
                    } catch (Exception e11) {
                        e = e11;
                        e.printStackTrace();
                        HelperUtils.safeClose(fileInputStream);
                        return null;
                    }
                } catch (Throwable th3) {
                    th2 = th3;
                    HelperUtils.safeClose(fileInputStream);
                    throw th2;
                }
            } catch (Exception e12) {
                e = e12;
                fileInputStream = null;
            } catch (Throwable th4) {
                th2 = th4;
                fileInputStream = null;
                HelperUtils.safeClose(fileInputStream);
                throw th2;
            }
        }
    }

    public C30939f(Context context) {
        this.f119241i = null;
        this.f119236d = new File(context.getFilesDir(), f119234c);
        a aVar = new a(context);
        this.f119241i = aVar;
        aVar.m126270b();
    }

    /* renamed from: a */
    public static synchronized C30939f m126254a(Context context) {
        try {
            if (f119233b == null) {
                C30939f c30939f = new C30939f(context);
                f119233b = c30939f;
                c30939f.m126257a(new C30940g(context));
                f119233b.m126257a(new C30935b(context));
                f119233b.m126257a(new C30944k(context));
                f119233b.m126257a(new C30938e(context));
                f119233b.m126257a(new C30937d(context));
                f119233b.m126257a(new C30941h(context));
                f119233b.m126257a(new C30943j());
                if (FieldManager.allow(C30965d.f119407G)) {
                    f119233b.m126257a(new C30942i(context));
                    if (DeviceConfig.isHonorDevice()) {
                        f119233b.m126257a(new C30936c(context));
                    }
                }
                f119233b.m126266f();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f119233b;
    }

    /* renamed from: b */
    private void m126258b(C30959c c30959c) {
        byte[] bArrM125480a;
        synchronized (f119235j) {
            if (c30959c != null) {
                try {
                    synchronized (this) {
                        m126256a(c30959c);
                        bArrM125480a = new C30801cq().m125480a(c30959c);
                    }
                    if (bArrM125480a != null) {
                        HelperUtils.writeFile(this.f119236d, bArrM125480a);
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
        }
    }

    /* renamed from: a */
    private boolean m126257a(AbstractC30934a abstractC30934a) {
        if (this.f119241i.m126269a(abstractC30934a.m126249b())) {
            return this.f119240h.add(abstractC30934a);
        }
        if (!AnalyticsConstants.UM_DEBUG) {
            return false;
        }
        MLog.m126160w("invalid domain: " + abstractC30934a.m126249b());
        return false;
    }

    /* renamed from: a */
    public void m126261a(long j11) {
        this.f119239g = j11;
    }

    /* renamed from: a */
    private void m126256a(C30959c c30959c) {
        Map<String, C30958b> map;
        if (c30959c == null || (map = c30959c.f119328a) == null) {
            return;
        }
        if (map.containsKey("mac") && !FieldManager.allow(C30965d.f119457h)) {
            c30959c.f119328a.remove("mac");
        }
        if (c30959c.f119328a.containsKey("imei") && !FieldManager.allow(C30965d.f119456g)) {
            c30959c.f119328a.remove("imei");
        }
        if (c30959c.f119328a.containsKey(SocializeProtocolConstants.PROTOCOL_KEY_ANDROID_ID) && !FieldManager.allow(C30965d.f119458i)) {
            c30959c.f119328a.remove(SocializeProtocolConstants.PROTOCOL_KEY_ANDROID_ID);
        }
        if (c30959c.f119328a.containsKey("serial") && !FieldManager.allow(C30965d.f119459j)) {
            c30959c.f119328a.remove("serial");
        }
        if (c30959c.f119328a.containsKey("idfa") && !FieldManager.allow(C30965d.f119472w)) {
            c30959c.f119328a.remove("idfa");
        }
        if (!c30959c.f119328a.containsKey(C41468i.f150785a) || FieldManager.allow(C30965d.f119407G)) {
            return;
        }
        c30959c.f119328a.remove(C41468i.f150785a);
    }
}
