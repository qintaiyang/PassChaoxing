package com.baidu.location.p105e;

import android.content.Context;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import com.baidu.location.BDLocation;
import com.baidu.location.ServiceC4190f;
import com.baidu.location.p105e.C4187e;
import com.baidu.location.p106f.C4191a;
import com.baidu.location.p106f.C4250k;
import com.baidu.location.p110h.C4271b;
import com.baidu.location.p110h.C4280i;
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
public final class C4186d {

    /* renamed from: a */
    static final String f9598a = "http://ofloc.map.baidu.com/offline_loc";

    /* renamed from: b */
    private static Context f9599b;

    /* renamed from: c */
    private static volatile C4186d f9600c;

    /* renamed from: d */
    private static Object f9601d = new Object();

    /* renamed from: e */
    private final File f9602e;

    /* renamed from: f */
    private final C4188f f9603f;

    /* renamed from: g */
    private final C4184b f9604g;

    /* renamed from: h */
    private final C4189g f9605h;

    /* renamed from: i */
    private final C4185c f9606i;

    /* renamed from: j */
    private ExecutorService f9607j = null;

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
    public static final Uri m10139c(String str) {
        return Uri.parse(String.format("content://%s/", str));
    }

    /* renamed from: a */
    public long m10143a(String str) {
        return this.f9606i.m10112a(str);
    }

    /* renamed from: b */
    public Context m10145b() {
        return f9599b;
    }

    /* renamed from: q */
    private void m10141q() {
        this.f9606i.m10119g();
    }

    /* renamed from: r */
    private boolean m10142r() {
        String packageName = f9599b.getPackageName();
        ProviderInfo providerInfoResolveContentProvider = null;
        for (String str : this.f9606i.m10127o()) {
            try {
                providerInfoResolveContentProvider = f9599b.getPackageManager().resolveContentProvider(str, 0);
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
    public BDLocation m10144a(C4191a c4191a, C4250k c4250k, BDLocation bDLocation, b bVar, a aVar) {
        String strM10551e;
        int i9;
        if (bVar == b.IS_MIX_MODE) {
            int iM10111a = this.f9606i.m10111a();
            strM10551e = C4271b.m10541a().m10551e() + "&mixMode=1";
            i9 = iM10111a;
        } else {
            strM10551e = C4271b.m10541a().m10551e();
            i9 = 0;
        }
        String[] strArrM10164a = C4187e.m10164a(c4191a, c4250k, bDLocation, strM10551e, (aVar == a.NEED_TO_LOG ? Boolean.TRUE : Boolean.FALSE).booleanValue(), i9);
        if (strArrM10164a.length <= 0) {
            return null;
        }
        BDLocation bDLocationM10133a = m10133a(strArrM10164a);
        if (bDLocationM10133a != null) {
            bDLocationM10133a.getLocType();
        }
        return bDLocationM10133a;
    }

    /* renamed from: c */
    public File m10146c() {
        return this.f9602e;
    }

    /* renamed from: d */
    public boolean m10147d() {
        return this.f9606i.m10120h();
    }

    /* renamed from: e */
    public boolean m10148e() {
        return this.f9606i.m10121i();
    }

    /* renamed from: f */
    public boolean m10149f() {
        return this.f9606i.m10122j();
    }

    /* renamed from: g */
    public boolean m10150g() {
        return this.f9606i.m10123k();
    }

    /* renamed from: h */
    public boolean m10151h() {
        return this.f9606i.m10125m();
    }

    /* renamed from: j */
    public C4188f m10153j() {
        return this.f9603f;
    }

    /* renamed from: k */
    public C4189g m10154k() {
        return this.f9605h;
    }

    /* renamed from: l */
    public C4185c m10155l() {
        return this.f9606i;
    }

    /* renamed from: o */
    public double m10158o() {
        NetworkInfo activeNetworkInfo;
        c cVar;
        try {
            activeNetworkInfo = ((ConnectivityManager) f9599b.getSystemService("connectivity")).getActiveNetworkInfo();
        } catch (Throwable th) {
            th.printStackTrace();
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
            return this.f9606i.m10114b();
        }
        if (cVar == c.NETWORK_WIFI) {
            return this.f9606i.m10115c();
        }
        if (cVar == c.NETWORK_2G) {
            return this.f9606i.m10116d();
        }
        if (cVar == c.NETWORK_3G) {
            return this.f9606i.m10117e();
        }
        if (cVar == c.NETWORK_4G) {
            return this.f9606i.m10118f();
        }
        return 0.0d;
    }

    private C4186d() {
        File file;
        File file2 = null;
        try {
            file = new File(f9599b.getFilesDir(), "ofld");
        } catch (Exception unused) {
        }
        try {
            if (!file.exists()) {
                file.mkdir();
            }
        } catch (Exception unused2) {
            file2 = file;
            file = file2;
            this.f9602e = file;
            C4184b c4184b = new C4184b(this);
            this.f9604g = c4184b;
            this.f9603f = new C4188f(c4184b.m10050a());
            C4185c c4185c = new C4185c(this, c4184b.m10050a());
            this.f9606i = c4185c;
            this.f9605h = new C4189g(this, c4184b.m10050a(), c4185c.m10126n());
        }
        this.f9602e = file;
        C4184b c4184b2 = new C4184b(this);
        this.f9604g = c4184b2;
        this.f9603f = new C4188f(c4184b2.m10050a());
        C4185c c4185c2 = new C4185c(this, c4184b2.m10050a());
        this.f9606i = c4185c2;
        this.f9605h = new C4189g(this, c4184b2.m10050a(), c4185c2.m10126n());
    }

    /* renamed from: a */
    private BDLocation m10133a(final String[] strArr) {
        new BDLocation();
        if (this.f9607j == null) {
            this.f9607j = Executors.newSingleThreadExecutor();
        }
        FutureTask futureTask = (FutureTask) this.f9607j.submit(new Callable<BDLocation>() { // from class: com.baidu.location.e.d.1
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
            public BDLocation m10159a() throws Throwable {
                Cursor cursorQuery;
                BDLocation bDLocation = new BDLocation();
                if (strArr.length <= 0) {
                    return bDLocation;
                }
                Cursor cursor = null;
                bDLocationM10161a = null;
                bDLocationM10161a = null;
                bDLocationM10161a = null;
                BDLocation bDLocationM10161a = null;
                Cursor cursor2 = null;
                ProviderInfo providerInfoResolveContentProvider = null;
                for (String str : C4186d.this.f9606i.m10127o()) {
                    try {
                        providerInfoResolveContentProvider = C4186d.f9599b.getPackageManager().resolveContentProvider(str, 0);
                    } catch (Exception unused) {
                        providerInfoResolveContentProvider = null;
                    }
                    if (providerInfoResolveContentProvider != null) {
                        break;
                    }
                }
                if (providerInfoResolveContentProvider != null) {
                    try {
                        cursorQuery = C4186d.f9599b.getContentResolver().query(C4186d.m10139c(providerInfoResolveContentProvider.authority), strArr, null, null, null);
                    } catch (Exception unused2) {
                        cursorQuery = null;
                    } catch (Throwable th) {
                        th = th;
                    }
                    try {
                        bDLocationM10161a = C4187e.m10161a(cursorQuery);
                    } catch (Exception unused3) {
                        if (cursorQuery != null) {
                        }
                        if (bDLocationM10161a != null) {
                        }
                        return bDLocationM10161a;
                    } catch (Throwable th2) {
                        th = th2;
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
                        cursorQuery = C4186d.this.f9604g.m10049a(new C4187e.a(strArr));
                        try {
                            bDLocationM10161a = C4187e.m10161a(cursorQuery);
                            if (cursorQuery != null) {
                            }
                        } catch (Exception unused6) {
                            if (cursorQuery != null) {
                            }
                            if (bDLocationM10161a != null) {
                                bDLocationM10161a.setLocType(66);
                            }
                            return bDLocationM10161a;
                        } catch (Throwable th3) {
                            th = th3;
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
                    } catch (Throwable th4) {
                        th = th4;
                    }
                }
                if (bDLocationM10161a != null && bDLocationM10161a.getLocType() != 67) {
                    bDLocationM10161a.setLocType(66);
                }
                return bDLocationM10161a;
            }

            @Override // java.util.concurrent.Callable
            public /* synthetic */ BDLocation call() throws Exception {
                NBSRunnableInstrumentation.preRunMethod(this);
                BDLocation bDLocationM10159a = m10159a();
                NBSRunnableInstrumentation.sufRunMethod(this);
                return bDLocationM10159a;
            }
        });
        try {
            return (BDLocation) futureTask.get(2000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException unused) {
            futureTask.cancel(true);
            return null;
        }
    }

    /* renamed from: i */
    public void m10152i() {
        if (!C4280i.m10604b()) {
            this.f9603f.m10169a();
        }
    }

    /* renamed from: m */
    public void m10156m() {
        if (m10142r() && !C4280i.m10604b()) {
            this.f9604g.m10051b();
        }
    }

    /* renamed from: a */
    public static C4186d m10135a() {
        C4186d c4186d;
        synchronized (f9601d) {
            try {
                if (f9600c == null) {
                    if (f9599b == null) {
                        m10136a(ServiceC4190f.getServiceContext());
                    }
                    f9600c = new C4186d();
                }
                f9600c.m10141q();
                c4186d = f9600c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c4186d;
    }

    /* renamed from: a */
    public static void m10136a(Context context) {
        if (f9599b == null) {
            f9599b = context;
            C4271b.m10541a().m10545a(f9599b);
        }
    }

    /* renamed from: n */
    public void m10157n() {
    }
}
