package com.chaoxing.mobile.chat.manager;

import android.content.Context;
import ax.C2815a;
import com.chaoxing.mobile.common.C10880b;
import com.chaoxing.mobile.util.C22775j0;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.util.C26117w;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Timer;
import java.util.TimerTask;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.manager.f3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C8715f3 extends C10880b {

    /* renamed from: g */
    public static C8715f3 f28730g = null;

    /* renamed from: h */
    public static final String f28731h = "msg_send_limit_key";

    /* renamed from: b */
    public ArrayList<d> f28732b;

    /* renamed from: c */
    public int f28733c;

    /* renamed from: d */
    public long[] f28734d;

    /* renamed from: e */
    public boolean f28735e;

    /* renamed from: f */
    public Timer f28736f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.f3$a */
    public class a extends C2815a<ArrayList<d>> {
        public a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.f3$b */
    public class b extends TimerTask {
        public b() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            C8715f3.this.f28735e = false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.f3$c */
    public class c extends TimerTask {
        public c() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            C8715f3.this.f28735e = false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.f3$d */
    public class d {

        /* renamed from: a */
        public String f28738a;

        /* renamed from: b */
        public long f28739b;

        public /* synthetic */ d(C8715f3 c8715f3, String str, long j11, a aVar) {
            this(str, j11);
        }

        public d(String id2, long time) {
            this.f28738a = id2;
            this.f28739b = time;
        }

        /* renamed from: a */
        public String m33220a() {
            return this.f28738a;
        }

        /* renamed from: b */
        public long m33221b() {
            return this.f28739b;
        }

        /* renamed from: c */
        public void m33222c(String id2) {
            this.f28738a = id2;
        }

        /* renamed from: d */
        public void m33223d(long time) {
            this.f28739b = time;
        }
    }

    /* renamed from: c */
    public static C8715f3 m33214c(Context context) {
        if (f28730g == null) {
            f28730g = new C8715f3(context.getApplicationContext());
        }
        return f28730g;
    }

    /* renamed from: e */
    private void m33215e() {
        if (this.f28732b == null) {
            this.f28732b = new ArrayList<>();
            ArrayList arrayList = (ArrayList) C41243d.m166798a().m107936s(C22775j0.m91367f(this.f36805a, f28731h, ""), new a().m2969g());
            if (arrayList != null) {
                this.f28732b.addAll(arrayList);
            }
        }
    }

    /* renamed from: b */
    public boolean m33216b() {
        if (this.f28735e) {
            return true;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String puid = AccountManager.m97946E().m97969F().getPuid();
        long jM33217d = m33217d(puid);
        if (jM33217d != 0 && jCurrentTimeMillis - jM33217d < 60000) {
            this.f28735e = true;
            this.f28736f.schedule(new b(), (jM33217d + 60000) - jCurrentTimeMillis);
            return true;
        }
        long[] jArr = this.f28734d;
        int i11 = this.f28733c;
        jArr[i11 % 6] = jCurrentTimeMillis;
        int i12 = i11 + 1;
        this.f28733c = i12;
        if (i12 >= 6 && jCurrentTimeMillis - jArr[(i11 - 5) % 6] < 1000) {
            m33219g(puid, jCurrentTimeMillis);
            this.f28735e = true;
            this.f28736f.schedule(new c(), 60000L);
        } else {
            this.f28735e = false;
        }
        return this.f28735e;
    }

    /* renamed from: d */
    public final long m33217d(String id2) {
        ArrayList<d> arrayList = this.f28732b;
        if (arrayList == null) {
            return 0L;
        }
        Iterator<d> it = arrayList.iterator();
        while (it.hasNext()) {
            d next = it.next();
            if (C26117w.m106852d(id2, next.m33220a())) {
                return next.m33221b();
            }
        }
        return 0L;
    }

    /* renamed from: g */
    public final void m33219g(String id2, long time) {
        ArrayList<d> arrayList = this.f28732b;
        if (arrayList != null) {
            Iterator<d> it = arrayList.iterator();
            while (it.hasNext()) {
                d next = it.next();
                if (C26117w.m106852d(id2, next.m33220a())) {
                    next.m33223d(time);
                    m33218f();
                    return;
                }
            }
            this.f28732b.add(new d(this, id2, time, null));
            m33218f();
        }
    }

    public C8715f3(Context context) {
        super(context);
        this.f28734d = new long[6];
        this.f28736f = new Timer();
        m33215e();
    }

    /* renamed from: f */
    public final void m33218f() {
        C22775j0.m91371j(this.f36805a, f28731h, C41243d.m166798a().m107913D(this.f28732b));
    }
}
