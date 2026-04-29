package com.alibaba.sdk.android.httpdns.p070l;

import com.alibaba.sdk.android.httpdns.CacheTtlChanger;
import com.alibaba.sdk.android.httpdns.RequestIpType;
import com.alibaba.sdk.android.httpdns.log.HttpDnsLog;
import com.alibaba.sdk.android.httpdns.p059a.C3784a;
import com.alibaba.sdk.android.httpdns.p060b.C3785a;
import com.alibaba.sdk.android.httpdns.p060b.C3786b;
import com.alibaba.sdk.android.httpdns.p064f.C3800b;
import com.alibaba.sdk.android.httpdns.p068j.C3822b;
import com.alibaba.sdk.android.httpdns.p068j.InterfaceC3821a;
import com.alibaba.sdk.android.httpdns.p070l.C3837a;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.sdk.android.httpdns.l.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3849m {

    /* renamed from: a */
    private CacheTtlChanger f7579a;

    /* renamed from: a */
    private final C3786b f7580a;

    /* renamed from: a */
    private final C3800b f7581a;

    /* renamed from: a */
    private final C3822b f7582a;

    /* renamed from: a */
    private final C3844h f7583a;

    /* renamed from: a */
    private boolean f7585a = false;

    /* renamed from: a */
    private final ArrayList<String> f7584a = new ArrayList<>();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.sdk.android.httpdns.l.m$a */
    public class a implements InterfaceC3821a {

        /* renamed from: a */
        final /* synthetic */ C3785a f7586a;

        public a(C3785a c3785a) {
            this.f7586a = c3785a;
        }

        @Override // com.alibaba.sdk.android.httpdns.p068j.InterfaceC3821a
        /* renamed from: a */
        public void mo8252a(String str, String[] strArr) {
            C3849m.this.m8354a(str, RequestIpType.v4, this.f7586a.m8049a(), strArr);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.alibaba.sdk.android.httpdns.l.m$b */
    public class b implements Runnable {

        /* renamed from: a */
        final /* synthetic */ ArrayList f7589a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public b(ArrayList arrayList) {
            this.f7589a = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C3849m.this.f7580a.m8073b(this.f7589a);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.alibaba.sdk.android.httpdns.l.m$c */
    public class c implements Runnable {

        /* renamed from: a */
        final /* synthetic */ ArrayList f7591a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public c(ArrayList arrayList) {
            this.f7591a = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C3849m.this.f7580a.m8073b(this.f7591a);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.alibaba.sdk.android.httpdns.l.m$d */
    public class d implements Runnable {

        /* renamed from: a */
        final /* synthetic */ ArrayList f7593a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public d(ArrayList arrayList) {
            this.f7593a = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C3849m.this.f7580a.m8073b(this.f7593a);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.alibaba.sdk.android.httpdns.l.m$e */
    public class e implements Runnable {

        /* renamed from: a */
        final /* synthetic */ List f7595a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public e(List list) {
            this.f7595a = list;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C3849m.this.f7580a.m8072a(this.f7595a);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.alibaba.sdk.android.httpdns.l.m$f */
    public class f implements Runnable {

        /* renamed from: a */
        final /* synthetic */ List f7597a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public f(List list) {
            this.f7597a = list;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C3849m.this.f7580a.m8072a(this.f7597a);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.alibaba.sdk.android.httpdns.l.m$g */
    public class g implements Runnable {

        /* renamed from: a */
        final /* synthetic */ long f7598a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public g(long j9) {
            this.f7598a = j9;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C3849m.this.m8346a(this.f7598a);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: a */
    public C3784a m8349a(String str, RequestIpType requestIpType, String str2) {
        return this.f7583a.m8320a(str2).m8313a(str, requestIpType);
    }

    /* renamed from: b */
    public void m8359b() {
        this.f7583a.m8321a();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.sdk.android.httpdns.l.m$h */
    public static /* synthetic */ class h {

        /* renamed from: a */
        static final /* synthetic */ int[] f7600a;

        static {
            int[] iArr = new int[RequestIpType.values().length];
            f7600a = iArr;
            try {
                iArr[RequestIpType.v4.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f7600a[RequestIpType.v6.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f7600a[RequestIpType.both.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* renamed from: a */
    private C3785a m8344a(String str, String str2, RequestIpType requestIpType, String str3, String str4, String[] strArr, int i9, String str5) {
        CacheTtlChanger cacheTtlChanger = this.f7579a;
        int iChangeCacheTtl = cacheTtlChanger != null ? cacheTtlChanger.changeCacheTtl(str2, requestIpType, i9) : i9;
        if (HttpDnsLog.m8384a()) {
            HttpDnsLog.m8381a("save host " + str2 + " for type " + requestIpType.name() + " ttl is " + iChangeCacheTtl);
        }
        return this.f7583a.m8320a(str4).m8315a(str, str2, requestIpType, str3, str4, strArr, iChangeCacheTtl, str5);
    }

    /* renamed from: b */
    private void m8348b(String str, RequestIpType requestIpType, String str2, String[] strArr) {
        C3785a c3785aM8314a = this.f7583a.m8320a(str2).m8314a(str, requestIpType, strArr);
        if (this.f7585a || this.f7584a.contains(str)) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(c3785aM8314a);
            try {
                this.f7581a.m8137a().execute(new b(arrayList));
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: c */
    public void m8360c() {
        this.f7583a.m8322a(new ArrayList(m8350a().keySet()));
    }

    public C3849m(C3800b c3800b, C3822b c3822b, C3786b c3786b, C3844h c3844h) {
        this.f7581a = c3800b;
        this.f7582a = c3822b;
        this.f7580a = c3786b;
        this.f7583a = c3844h;
    }

    /* renamed from: a */
    public HashMap<String, RequestIpType> m8350a() {
        HashMap<String, RequestIpType> mapM8316a = this.f7583a.m8320a((String) null).m8316a();
        Iterator<String> it = this.f7584a.iterator();
        while (it.hasNext()) {
            mapM8316a.remove(it.next());
        }
        return mapM8316a;
    }

    /* renamed from: a */
    public void m8351a() {
        List<C3785a> listM8321a = this.f7583a.m8321a();
        if (!this.f7585a || listM8321a.size() <= 0) {
            return;
        }
        try {
            this.f7581a.m8137a().execute(new e(listM8321a));
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m8346a(long j9) {
        String strM8157d = this.f7581a.m8157d();
        List<C3785a> listM8071a = this.f7580a.m8071a(strM8157d);
        for (C3785a c3785a : listM8071a) {
            if (c3785a.m8056a() == null || c3785a.m8056a().length == 0) {
                c3785a.m8053a(false);
            }
            if (this.f7584a.contains(c3785a.m8064c())) {
                c3785a.m8053a(false);
            }
            this.f7583a.m8320a(c3785a.m8049a()).m8319a(c3785a);
        }
        if (HttpDnsLog.m8384a()) {
            HttpDnsLog.m8381a("cache ready");
        }
        ArrayList arrayList = new ArrayList();
        for (C3785a c3785a2 : listM8071a) {
            if (System.currentTimeMillis() > c3785a2.m8058b() + (c3785a2.m8047a() * 1000) + j9) {
                arrayList.add(c3785a2);
            }
        }
        this.f7580a.m8072a(arrayList);
        if (!this.f7581a.m8157d().equals(strM8157d)) {
            this.f7583a.m8321a();
            return;
        }
        for (C3785a c3785a3 : listM8071a) {
            RequestIpType requestIpType = RequestIpType.values()[c3785a3.m8057b()];
            if (!c3785a3.m8055a() && requestIpType == RequestIpType.v4) {
                this.f7582a.m8255a(c3785a3.m8064c(), c3785a3.m8056a(), new a(c3785a3));
            }
        }
    }

    /* renamed from: a */
    public void m8352a(CacheTtlChanger cacheTtlChanger) {
        this.f7579a = cacheTtlChanger;
    }

    /* renamed from: a */
    public void m8353a(String str, RequestIpType requestIpType, C3837a c3837a) {
        ArrayList arrayList = new ArrayList();
        for (C3837a.a aVar : c3837a.m8292a()) {
            String str2 = str;
            C3785a c3785aM8344a = m8344a(str2, aVar.m8295a(), aVar.m8294a(), null, null, aVar.m8296a(), aVar.m8293a(), c3837a.m8291a());
            if (this.f7585a || this.f7584a.contains(aVar.m8295a()) || aVar.m8296a() == null || aVar.m8296a().length == 0) {
                arrayList.add(c3785aM8344a);
            }
            str = str2;
        }
        if (arrayList.size() > 0) {
            try {
                this.f7581a.m8137a().execute(new d(arrayList));
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: a */
    public void m8354a(String str, RequestIpType requestIpType, String str2, String[] strArr) {
        int i9 = h.f7600a[requestIpType.ordinal()];
        if (i9 == 1) {
            m8348b(str, RequestIpType.v4, str2, strArr);
            return;
        }
        if (i9 == 2) {
            m8348b(str, RequestIpType.v6, str2, strArr);
            return;
        }
        HttpDnsLog.m8385b("update both is impossible for " + str);
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00f7 A[PHI: r14
  0x00f7: PHI (r14v4 com.alibaba.sdk.android.httpdns.b.a) = 
  (r14v3 com.alibaba.sdk.android.httpdns.b.a)
  (r14v3 com.alibaba.sdk.android.httpdns.b.a)
  (r14v3 com.alibaba.sdk.android.httpdns.b.a)
  (r14v3 com.alibaba.sdk.android.httpdns.b.a)
  (r14v5 com.alibaba.sdk.android.httpdns.b.a)
  (r14v5 com.alibaba.sdk.android.httpdns.b.a)
  (r14v5 com.alibaba.sdk.android.httpdns.b.a)
  (r14v5 com.alibaba.sdk.android.httpdns.b.a)
  (r14v6 com.alibaba.sdk.android.httpdns.b.a)
  (r14v6 com.alibaba.sdk.android.httpdns.b.a)
 binds: [B:43:0x00e0, B:45:0x00e8, B:47:0x00ee, B:49:0x00f5, B:34:0x00ae, B:36:0x00b6, B:38:0x00bc, B:40:0x00c3, B:23:0x0073, B:25:0x007a] A[DONT_GENERATE, DONT_INLINE]] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m8355a(String str, String str2, RequestIpType requestIpType, String str3, String str4, C3848l c3848l) {
        C3785a c3785aM8344a;
        ArrayList arrayList = new ArrayList();
        int i9 = h.f7600a[requestIpType.ordinal()];
        if (i9 == 1) {
            c3785aM8344a = m8344a(str, str2, RequestIpType.v4, str3, str4, c3848l.m8341a(), c3848l.m8339a(), c3848l.m8342b());
            if (this.f7585a || this.f7584a.contains(str2) || c3848l.m8341a() == null || c3848l.m8341a().length == 0) {
            }
        } else if (i9 == 2) {
            c3785aM8344a = m8344a(str, str2, RequestIpType.v6, str3, str4, c3848l.m8343b(), c3848l.m8339a(), c3848l.m8342b());
            if (this.f7585a || this.f7584a.contains(str2) || c3848l.m8343b() == null || c3848l.m8343b().length == 0) {
            }
        } else if (i9 == 3) {
            c3785aM8344a = m8344a(str, str2, RequestIpType.v4, str3, str4, c3848l.m8341a(), c3848l.m8339a(), c3848l.m8342b());
            C3785a c3785aM8344a2 = m8344a(str, str2, RequestIpType.v6, str3, str4, c3848l.m8343b(), c3848l.m8339a(), c3848l.m8342b());
            if (this.f7585a || this.f7584a.contains(str2) || ((c3848l.m8341a() == null || c3848l.m8341a().length == 0) && (c3848l.m8343b() == null || c3848l.m8343b().length == 0))) {
                arrayList.add(c3785aM8344a);
            } else if (c3848l.m8341a() == null || c3848l.m8341a().length == 0) {
                arrayList.add(c3785aM8344a);
            } else if (c3848l.m8343b() == null || c3848l.m8343b().length == 0) {
            }
            arrayList.add(c3785aM8344a2);
        }
        if (arrayList.size() > 0) {
            try {
                this.f7581a.m8137a().execute(new c(arrayList));
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: a */
    public void m8356a(ArrayList<String> arrayList) {
        if (arrayList == null || arrayList.size() == 0) {
            m8351a();
            return;
        }
        List<C3785a> listM8322a = this.f7583a.m8322a(arrayList);
        if (listM8322a.size() <= 0 || !this.f7585a) {
            return;
        }
        try {
            this.f7581a.m8137a().execute(new f(listM8322a));
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    public void m8357a(List<String> list) {
        this.f7584a.clear();
        if (list != null) {
            this.f7584a.addAll(list);
        }
    }

    /* renamed from: a */
    public void m8358a(boolean z9, long j9) {
        this.f7585a = z9;
        try {
            this.f7581a.m8137a().execute(new g(j9));
        } catch (Throwable unused) {
        }
    }
}
