package com.baidu.location.p138e;

import android.content.Context;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import com.baidu.location.BDLocation;
import com.baidu.location.ServiceC4716f;
import com.baidu.location.p138e.C4713e;
import com.baidu.location.p139f.C4717a;
import com.baidu.location.p139f.C4776k;
import com.baidu.location.p143h.C4797b;
import com.baidu.location.p143h.C4806i;
import com.chaoxing.ocr.p261ui.camera.C23470c;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.File;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* renamed from: com.baidu.location.e.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4712d {

    /* renamed from: a */
    static final String f11325a = "http://ofloc.map.baidu.com/offline_loc";

    /* renamed from: b */
    private static Context f11326b;

    /* renamed from: c */
    private static volatile C4712d f11327c;

    /* renamed from: d */
    private static Object f11328d = new Object();

    /* renamed from: e */
    private final File f11329e;

    /* renamed from: f */
    private final C4714f f11330f;

    /* renamed from: g */
    private final C4710b f11331g;

    /* renamed from: h */
    private final C4715g f11332h;

    /* renamed from: i */
    private final C4711c f11333i;

    /* renamed from: j */
    private ExecutorService f11334j = null;

    /* renamed from: com.baidu.location.e.d$a */
    public enum a {
        NEED_TO_LOG,
        NO_NEED_TO_LOG
    }

    /* renamed from: com.baidu.location.e.d$b */
    public enum b {
        IS_MIX_MODE,
        IS_NOT_MIX_MODE
    }

    /* renamed from: com.baidu.location.e.d$c */
    public enum c {
        NETWORK_UNKNOWN,
        NETWORK_WIFI,
        NETWORK_2G,
        NETWORK_3G,
        NETWORK_4G
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static final Uri m13420c(String str) {
        return Uri.parse(String.format("content://%s/", str));
    }

    /* renamed from: a */
    public long m13424a(String str) {
        return this.f11333i.m13393a(str);
    }

    /* renamed from: b */
    public Context m13426b() {
        return f11326b;
    }

    /* renamed from: q */
    private void m13422q() {
        this.f11333i.m13400g();
    }

    /* renamed from: r */
    private boolean m13423r() {
        String packageName = f11326b.getPackageName();
        ProviderInfo providerInfoResolveContentProvider = null;
        for (String str : this.f11333i.m13408o()) {
            try {
                providerInfoResolveContentProvider = f11326b.getPackageManager().resolveContentProvider(str, 0);
            } catch (Exception unused) {
                providerInfoResolveContentProvider = null;
            }
            if (providerInfoResolveContentProvider != null) {
                break;
            }
        }
        return providerInfoResolveContentProvider == null || packageName.equals(providerInfoResolveContentProvider.packageName);
    }

    /* renamed from: a */
    public BDLocation m13425a(C4717a c4717a, C4776k c4776k, BDLocation bDLocation, b bVar, a aVar) {
        String strM13832e;
        int i11;
        if (bVar == b.IS_MIX_MODE) {
            int iM13392a = this.f11333i.m13392a();
            strM13832e = C4797b.m13822a().m13832e() + "&mixMode=1";
            i11 = iM13392a;
        } else {
            strM13832e = C4797b.m13822a().m13832e();
            i11 = 0;
        }
        String[] strArrM13445a = C4713e.m13445a(c4717a, c4776k, bDLocation, strM13832e, (aVar == a.NEED_TO_LOG ? Boolean.TRUE : Boolean.FALSE).booleanValue(), i11);
        if (strArrM13445a.length <= 0) {
            return null;
        }
        BDLocation bDLocationM13414a = m13414a(strArrM13445a);
        if (bDLocationM13414a != null) {
            bDLocationM13414a.getLocType();
        }
        return bDLocationM13414a;
    }

    /* renamed from: c */
    public File m13427c() {
        return this.f11329e;
    }

    /* renamed from: d */
    public boolean m13428d() {
        return this.f11333i.m13401h();
    }

    /* renamed from: e */
    public boolean m13429e() {
        return this.f11333i.m13402i();
    }

    /* renamed from: f */
    public boolean m13430f() {
        return this.f11333i.m13403j();
    }

    /* renamed from: g */
    public boolean m13431g() {
        return this.f11333i.m13404k();
    }

    /* renamed from: h */
    public boolean m13432h() {
        return this.f11333i.m13406m();
    }

    /* renamed from: j */
    public C4714f m13434j() {
        return this.f11330f;
    }

    /* renamed from: k */
    public C4715g m13435k() {
        return this.f11332h;
    }

    /* renamed from: l */
    public C4711c m13436l() {
        return this.f11333i;
    }

    /* renamed from: o */
    public double m13439o() {
        NetworkInfo activeNetworkInfo;
        c cVar;
        try {
            activeNetworkInfo = ((ConnectivityManager) f11326b.getSystemService("connectivity")).getActiveNetworkInfo();
        } catch (Throwable th2) {
            th2.printStackTrace();
            activeNetworkInfo = null;
        }
        c cVar2 = c.NETWORK_UNKNOWN;
        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
            cVar = cVar2;
        } else {
            cVar = activeNetworkInfo.getType() == 1 ? c.NETWORK_WIFI : cVar2;
            if (activeNetworkInfo.getType() == 0) {
                int subtype = activeNetworkInfo.getSubtype();
                if (subtype == 1 || subtype == 2 || subtype == 4 || subtype == 7 || subtype == 11) {
                    cVar = c.NETWORK_2G;
                } else if (subtype == 3 || subtype == 5 || subtype == 6 || subtype == 8 || subtype == 9 || subtype == 10 || subtype == 12 || subtype == 14 || subtype == 15) {
                    cVar = c.NETWORK_3G;
                } else if (subtype == 13) {
                    cVar = c.NETWORK_4G;
                }
            }
        }
        if (cVar == cVar2) {
            return this.f11333i.m13395b();
        }
        if (cVar == c.NETWORK_WIFI) {
            return this.f11333i.m13396c();
        }
        if (cVar == c.NETWORK_2G) {
            return this.f11333i.m13397d();
        }
        if (cVar == c.NETWORK_3G) {
            return this.f11333i.m13398e();
        }
        if (cVar == c.NETWORK_4G) {
            return this.f11333i.m13399f();
        }
        return 0.0d;
    }

    private C4712d() {
        File file;
        File file2 = null;
        try {
            file = new File(f11326b.getFilesDir(), "ofld");
        } catch (Exception unused) {
        }
        try {
            if (!file.exists()) {
                file.mkdir();
            }
        } catch (Exception unused2) {
            file2 = file;
            file = file2;
            this.f11329e = file;
            C4710b c4710b = new C4710b(this);
            this.f11331g = c4710b;
            this.f11330f = new C4714f(c4710b.m13331a());
            C4711c c4711c = new C4711c(this, c4710b.m13331a());
            this.f11333i = c4711c;
            this.f11332h = new C4715g(this, c4710b.m13331a(), c4711c.m13407n());
        }
        this.f11329e = file;
        C4710b c4710b2 = new C4710b(this);
        this.f11331g = c4710b2;
        this.f11330f = new C4714f(c4710b2.m13331a());
        C4711c c4711c2 = new C4711c(this, c4710b2.m13331a());
        this.f11333i = c4711c2;
        this.f11332h = new C4715g(this, c4710b2.m13331a(), c4711c2.m13407n());
    }

    /* renamed from: a */
    private BDLocation m13414a(final String[] strArr) {
        new BDLocation();
        if (this.f11334j == null) {
            this.f11334j = Executors.newSingleThreadExecutor();
        }
        FutureTask futureTask = (FutureTask) this.f11334j.submit(new Callable<BDLocation>() { // from class: com.baidu.location.e.d.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            /* JADX WARN: Removed duplicated region for block: B:48:0x0097  */
            /* JADX WARN: Removed duplicated region for block: B:59:0x0051 A[EXC_TOP_SPLITTER, PHI: r1 r2
  0x0051: PHI (r1v6 android.database.Cursor) = 
  (r1v4 android.database.Cursor)
  (r1v5 android.database.Cursor)
  (r1v10 android.database.Cursor)
  (r1v13 android.database.Cursor)
 binds: [B:29:0x0067, B:16:0x004f, B:45:0x0092, B:34:0x007f] A[DONT_GENERATE, DONT_INLINE]
  0x0051: PHI (r2v6 com.baidu.location.BDLocation) = 
  (r2v15 com.baidu.location.BDLocation)
  (r2v5 com.baidu.location.BDLocation)
  (r2v17 com.baidu.location.BDLocation)
  (r2v12 com.baidu.location.BDLocation)
 binds: [B:29:0x0067, B:16:0x004f, B:45:0x0092, B:34:0x007f] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
            /* renamed from: a */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public BDLocation m13440a() throws Throwable {
                Cursor cursorQuery;
                BDLocation bDLocation = new BDLocation();
                if (strArr.length <= 0) {
                    return bDLocation;
                }
                Cursor cursor = null;
                bDLocationM13442a = null;
                bDLocationM13442a = null;
                bDLocationM13442a = null;
                BDLocation bDLocationM13442a = null;
                Cursor cursor2 = null;
                ProviderInfo providerInfoResolveContentProvider = null;
                for (String str : C4712d.this.f11333i.m13408o()) {
                    try {
                        providerInfoResolveContentProvider = C4712d.f11326b.getPackageManager().resolveContentProvider(str, 0);
                    } catch (Exception unused) {
                        providerInfoResolveContentProvider = null;
                    }
                    if (providerInfoResolveContentProvider != null) {
                        break;
                    }
                }
                if (providerInfoResolveContentProvider != null) {
                    try {
                        cursorQuery = C4712d.f11326b.getContentResolver().query(C4712d.m13420c(providerInfoResolveContentProvider.authority), strArr, null, null, null);
                    } catch (Exception unused2) {
                        cursorQuery = null;
                    } catch (Throwable th2) {
                        th = th2;
                    }
                    try {
                        bDLocationM13442a = C4713e.m13442a(cursorQuery);
                    } catch (Exception unused3) {
                        if (cursorQuery != null) {
                        }
                        if (bDLocationM13442a != null) {
                        }
                        return bDLocationM13442a;
                    } catch (Throwable th3) {
                        th = th3;
                        cursor = cursorQuery;
                        if (cursor != null) {
                            try {
                                cursor.close();
                            } catch (Exception unused4) {
                            }
                        }
                        throw th;
                    }
                    if (cursorQuery != null) {
                        try {
                            cursorQuery.close();
                        } catch (Exception unused5) {
                        }
                    }
                } else {
                    try {
                        cursorQuery = C4712d.this.f11331g.m13330a(new C4713e.a(strArr));
                        try {
                            bDLocationM13442a = C4713e.m13442a(cursorQuery);
                            if (cursorQuery != null) {
                            }
                        } catch (Exception unused6) {
                            if (cursorQuery != null) {
                            }
                            if (bDLocationM13442a != null) {
                                bDLocationM13442a.setLocType(66);
                            }
                            return bDLocationM13442a;
                        } catch (Throwable th4) {
                            th = th4;
                            cursor2 = cursorQuery;
                            if (cursor2 != null) {
                                try {
                                    cursor2.close();
                                } catch (Exception unused7) {
                                }
                            }
                            throw th;
                        }
                    } catch (Exception unused8) {
                        cursorQuery = null;
                    } catch (Throwable th5) {
                        th = th5;
                    }
                }
                if (bDLocationM13442a != null && bDLocationM13442a.getLocType() != 67) {
                    bDLocationM13442a.setLocType(66);
                }
                return bDLocationM13442a;
            }

            @Override // java.util.concurrent.Callable
            public /* synthetic */ BDLocation call() throws Exception {
                NBSRunnableInstrumentation.preRunMethod(this);
                BDLocation bDLocationM13440a = m13440a();
                NBSRunnableInstrumentation.sufRunMethod(this);
                return bDLocationM13440a;
            }
        });
        try {
            return (BDLocation) futureTask.get(C23470c.f86893b, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException unused) {
            futureTask.cancel(true);
            return null;
        }
    }

    /* renamed from: i */
    public void m13433i() {
        if (!C4806i.m13885b()) {
            this.f11330f.m13450a();
        }
    }

    /* renamed from: m */
    public void m13437m() {
        if (m13423r() && !C4806i.m13885b()) {
            this.f11331g.m13332b();
        }
    }

    /* renamed from: a */
    public static C4712d m13416a() {
        C4712d c4712d;
        synchronized (f11328d) {
            try {
                if (f11327c == null) {
                    if (f11326b == null) {
                        m13417a(ServiceC4716f.getServiceContext());
                    }
                    f11327c = new C4712d();
                }
                f11327c.m13422q();
                c4712d = f11327c;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c4712d;
    }

    /* renamed from: a */
    public static void m13417a(Context context) {
        if (f11326b == null) {
            f11326b = context;
            C4797b.m13822a().m13826a(f11326b);
        }
    }

    /* renamed from: n */
    public void m13438n() {
    }
}
