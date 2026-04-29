package com.alibaba.sdk.android.httpdns.p103l;

import com.alibaba.sdk.android.httpdns.CacheTtlChanger;
import com.alibaba.sdk.android.httpdns.RequestIpType;
import com.alibaba.sdk.android.httpdns.log.HttpDnsLog;
import com.alibaba.sdk.android.httpdns.p092a.C4310a;
import com.alibaba.sdk.android.httpdns.p093b.C4311a;
import com.alibaba.sdk.android.httpdns.p093b.C4312b;
import com.alibaba.sdk.android.httpdns.p097f.C4326b;
import com.alibaba.sdk.android.httpdns.p101j.C4348b;
import com.alibaba.sdk.android.httpdns.p101j.InterfaceC4347a;
import com.alibaba.sdk.android.httpdns.p103l.C4363a;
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
public class C4375m {

    /* renamed from: a */
    private CacheTtlChanger f9306a;

    /* renamed from: a */
    private final C4312b f9307a;

    /* renamed from: a */
    private final C4326b f9308a;

    /* renamed from: a */
    private final C4348b f9309a;

    /* renamed from: a */
    private final C4370h f9310a;

    /* renamed from: a */
    private boolean f9312a = false;

    /* renamed from: a */
    private final ArrayList<String> f9311a = new ArrayList<>();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.sdk.android.httpdns.l.m$a */
    public class a implements InterfaceC4347a {

        /* renamed from: a */
        final /* synthetic */ C4311a f9313a;

        public a(C4311a c4311a) {
            this.f9313a = c4311a;
        }

        @Override // com.alibaba.sdk.android.httpdns.p101j.InterfaceC4347a
        /* renamed from: a */
        public void mo11534a(String str, String[] strArr) {
            C4375m.this.m11636a(str, RequestIpType.v4, this.f9313a.m11331a(), strArr);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.alibaba.sdk.android.httpdns.l.m$b */
    public class b implements Runnable {

        /* renamed from: a */
        final /* synthetic */ ArrayList f9316a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public b(ArrayList arrayList) {
            this.f9316a = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C4375m.this.f9307a.m11355b(this.f9316a);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.alibaba.sdk.android.httpdns.l.m$c */
    public class c implements Runnable {

        /* renamed from: a */
        final /* synthetic */ ArrayList f9318a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public c(ArrayList arrayList) {
            this.f9318a = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C4375m.this.f9307a.m11355b(this.f9318a);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.alibaba.sdk.android.httpdns.l.m$d */
    public class d implements Runnable {

        /* renamed from: a */
        final /* synthetic */ ArrayList f9320a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public d(ArrayList arrayList) {
            this.f9320a = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C4375m.this.f9307a.m11355b(this.f9320a);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.alibaba.sdk.android.httpdns.l.m$e */
    public class e implements Runnable {

        /* renamed from: a */
        final /* synthetic */ List f9322a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public e(List list) {
            this.f9322a = list;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C4375m.this.f9307a.m11354a(this.f9322a);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.alibaba.sdk.android.httpdns.l.m$f */
    public class f implements Runnable {

        /* renamed from: a */
        final /* synthetic */ List f9324a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public f(List list) {
            this.f9324a = list;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C4375m.this.f9307a.m11354a(this.f9324a);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.alibaba.sdk.android.httpdns.l.m$g */
    public class g implements Runnable {

        /* renamed from: a */
        final /* synthetic */ long f9325a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public g(long j11) {
            this.f9325a = j11;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C4375m.this.m11628a(this.f9325a);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: a */
    public C4310a m11631a(String str, RequestIpType requestIpType, String str2) {
        return this.f9310a.m11602a(str2).m11595a(str, requestIpType);
    }

    /* renamed from: b */
    public void m11641b() {
        this.f9310a.m11603a();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.sdk.android.httpdns.l.m$h */
    public static /* synthetic */ class h {

        /* renamed from: a */
        static final /* synthetic */ int[] f9327a;

        static {
            int[] iArr = new int[RequestIpType.values().length];
            f9327a = iArr;
            try {
                iArr[RequestIpType.v4.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9327a[RequestIpType.v6.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f9327a[RequestIpType.both.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* renamed from: a */
    private C4311a m11626a(String str, String str2, RequestIpType requestIpType, String str3, String str4, String[] strArr, int i11, String str5) {
        CacheTtlChanger cacheTtlChanger = this.f9306a;
        int iChangeCacheTtl = cacheTtlChanger != null ? cacheTtlChanger.changeCacheTtl(str2, requestIpType, i11) : i11;
        if (HttpDnsLog.m11666a()) {
            HttpDnsLog.m11663a("save host " + str2 + " for type " + requestIpType.name() + " ttl is " + iChangeCacheTtl);
        }
        return this.f9310a.m11602a(str4).m11597a(str, str2, requestIpType, str3, str4, strArr, iChangeCacheTtl, str5);
    }

    /* renamed from: b */
    private void m11630b(String str, RequestIpType requestIpType, String str2, String[] strArr) {
        C4311a c4311aM11596a = this.f9310a.m11602a(str2).m11596a(str, requestIpType, strArr);
        if (this.f9312a || this.f9311a.contains(str)) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(c4311aM11596a);
            try {
                this.f9308a.m11419a().execute(new b(arrayList));
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: c */
    public void m11642c() {
        this.f9310a.m11604a(new ArrayList(m11632a().keySet()));
    }

    public C4375m(C4326b c4326b, C4348b c4348b, C4312b c4312b, C4370h c4370h) {
        this.f9308a = c4326b;
        this.f9309a = c4348b;
        this.f9307a = c4312b;
        this.f9310a = c4370h;
    }

    /* renamed from: a */
    public HashMap<String, RequestIpType> m11632a() {
        HashMap<String, RequestIpType> mapM11598a = this.f9310a.m11602a((String) null).m11598a();
        Iterator<String> it = this.f9311a.iterator();
        while (it.hasNext()) {
            mapM11598a.remove(it.next());
        }
        return mapM11598a;
    }

    /* renamed from: a */
    public void m11633a() {
        List<C4311a> listM11603a = this.f9310a.m11603a();
        if (!this.f9312a || listM11603a.size() <= 0) {
            return;
        }
        try {
            this.f9308a.m11419a().execute(new e(listM11603a));
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m11628a(long j11) {
        String strM11439d = this.f9308a.m11439d();
        List<C4311a> listM11353a = this.f9307a.m11353a(strM11439d);
        for (C4311a c4311a : listM11353a) {
            if (c4311a.m11338a() == null || c4311a.m11338a().length == 0) {
                c4311a.m11335a(false);
            }
            if (this.f9311a.contains(c4311a.m11346c())) {
                c4311a.m11335a(false);
            }
            this.f9310a.m11602a(c4311a.m11331a()).m11601a(c4311a);
        }
        if (HttpDnsLog.m11666a()) {
            HttpDnsLog.m11663a("cache ready");
        }
        ArrayList arrayList = new ArrayList();
        for (C4311a c4311a2 : listM11353a) {
            if (System.currentTimeMillis() > c4311a2.m11340b() + (c4311a2.m11329a() * 1000) + j11) {
                arrayList.add(c4311a2);
            }
        }
        this.f9307a.m11354a(arrayList);
        if (!this.f9308a.m11439d().equals(strM11439d)) {
            this.f9310a.m11603a();
            return;
        }
        for (C4311a c4311a3 : listM11353a) {
            RequestIpType requestIpType = RequestIpType.values()[c4311a3.m11339b()];
            if (!c4311a3.m11337a() && requestIpType == RequestIpType.v4) {
                this.f9309a.m11537a(c4311a3.m11346c(), c4311a3.m11338a(), new a(c4311a3));
            }
        }
    }

    /* renamed from: a */
    public void m11634a(CacheTtlChanger cacheTtlChanger) {
        this.f9306a = cacheTtlChanger;
    }

    /* renamed from: a */
    public void m11635a(String str, RequestIpType requestIpType, C4363a c4363a) {
        ArrayList arrayList = new ArrayList();
        for (C4363a.a aVar : c4363a.m11574a()) {
            String str2 = str;
            C4311a c4311aM11626a = m11626a(str2, aVar.m11577a(), aVar.m11576a(), null, null, aVar.m11578a(), aVar.m11575a(), c4363a.m11573a());
            if (this.f9312a || this.f9311a.contains(aVar.m11577a()) || aVar.m11578a() == null || aVar.m11578a().length == 0) {
                arrayList.add(c4311aM11626a);
            }
            str = str2;
        }
        if (arrayList.size() > 0) {
            try {
                this.f9308a.m11419a().execute(new d(arrayList));
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: a */
    public void m11636a(String str, RequestIpType requestIpType, String str2, String[] strArr) {
        int i11 = h.f9327a[requestIpType.ordinal()];
        if (i11 == 1) {
            m11630b(str, RequestIpType.v4, str2, strArr);
            return;
        }
        if (i11 == 2) {
            m11630b(str, RequestIpType.v6, str2, strArr);
            return;
        }
        HttpDnsLog.m11667b("update both is impossible for " + str);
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
    public void m11637a(String str, String str2, RequestIpType requestIpType, String str3, String str4, C4374l c4374l) {
        C4311a c4311aM11626a;
        ArrayList arrayList = new ArrayList();
        int i11 = h.f9327a[requestIpType.ordinal()];
        if (i11 == 1) {
            c4311aM11626a = m11626a(str, str2, RequestIpType.v4, str3, str4, c4374l.m11623a(), c4374l.m11621a(), c4374l.m11624b());
            if (this.f9312a || this.f9311a.contains(str2) || c4374l.m11623a() == null || c4374l.m11623a().length == 0) {
            }
        } else if (i11 == 2) {
            c4311aM11626a = m11626a(str, str2, RequestIpType.v6, str3, str4, c4374l.m11625b(), c4374l.m11621a(), c4374l.m11624b());
            if (this.f9312a || this.f9311a.contains(str2) || c4374l.m11625b() == null || c4374l.m11625b().length == 0) {
            }
        } else if (i11 == 3) {
            c4311aM11626a = m11626a(str, str2, RequestIpType.v4, str3, str4, c4374l.m11623a(), c4374l.m11621a(), c4374l.m11624b());
            C4311a c4311aM11626a2 = m11626a(str, str2, RequestIpType.v6, str3, str4, c4374l.m11625b(), c4374l.m11621a(), c4374l.m11624b());
            if (this.f9312a || this.f9311a.contains(str2) || ((c4374l.m11623a() == null || c4374l.m11623a().length == 0) && (c4374l.m11625b() == null || c4374l.m11625b().length == 0))) {
                arrayList.add(c4311aM11626a);
            } else if (c4374l.m11623a() == null || c4374l.m11623a().length == 0) {
                arrayList.add(c4311aM11626a);
            } else if (c4374l.m11625b() == null || c4374l.m11625b().length == 0) {
            }
            arrayList.add(c4311aM11626a2);
        }
        if (arrayList.size() > 0) {
            try {
                this.f9308a.m11419a().execute(new c(arrayList));
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: a */
    public void m11638a(ArrayList<String> arrayList) {
        if (arrayList == null || arrayList.size() == 0) {
            m11633a();
            return;
        }
        List<C4311a> listM11604a = this.f9310a.m11604a(arrayList);
        if (listM11604a.size() <= 0 || !this.f9312a) {
            return;
        }
        try {
            this.f9308a.m11419a().execute(new f(listM11604a));
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    public void m11639a(List<String> list) {
        this.f9311a.clear();
        if (list != null) {
            this.f9311a.addAll(list);
        }
    }

    /* renamed from: a */
    public void m11640a(boolean z11, long j11) {
        this.f9312a = z11;
        try {
            this.f9308a.m11419a().execute(new g(j11));
        } catch (Throwable unused) {
        }
    }
}
