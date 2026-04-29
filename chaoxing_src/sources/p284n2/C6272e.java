package p284n2;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageInfo;
import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import com.alipay.android.app.IAlixPay;
import com.alipay.android.app.IRemoteServiceCallback;
import com.alipay.sdk.app.APayEntranceActivity;
import com.alipay.sdk.app.AlipayResultActivity;
import com.alipay.sdk.app.EnumC3973c;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import org.json.JSONObject;
import p026c2.C2655a;
import p026c2.C2656b;
import p179d1.C5684o;
import p180d2.C5692a;
import p180d2.C5693b;
import p192e2.C5792a;
import p264l2.C6120a;
import p284n2.C6278k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: n2.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6272e {

    /* renamed from: j */
    public static final String f19290j = "failed";

    /* renamed from: k */
    public static final String f19291k = "scheme_failed";

    /* renamed from: a */
    public Activity f19292a;

    /* renamed from: b */
    public volatile IAlixPay f19293b;

    /* renamed from: d */
    public boolean f19295d;

    /* renamed from: e */
    public e f19296e;

    /* renamed from: f */
    public final C6120a f19297f;

    /* renamed from: c */
    public final Object f19294c = IAlixPay.class;

    /* renamed from: g */
    public boolean f19298g = false;

    /* renamed from: h */
    public String f19299h = null;

    /* renamed from: i */
    public String f19300i = null;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: n2.e$a */
    public class a implements AlipayResultActivity.InterfaceC3963a {

        /* renamed from: a */
        public final /* synthetic */ CountDownLatch f19301a;

        public a(CountDownLatch countDownLatch) {
            this.f19301a = countDownLatch;
        }

        @Override // com.alipay.sdk.app.AlipayResultActivity.InterfaceC3963a
        /* renamed from: a */
        public void mo8691a(int i9, String str, String str2) {
            C6272e.this.f19299h = b2.b.b(i9, str, str2);
            this.f19301a.countDown();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: n2.e$b */
    public class b implements APayEntranceActivity.InterfaceC3962a {

        /* renamed from: a */
        public final /* synthetic */ CountDownLatch f19303a;

        public b(CountDownLatch countDownLatch) {
            this.f19303a = countDownLatch;
        }

        @Override // com.alipay.sdk.app.APayEntranceActivity.InterfaceC3962a
        /* renamed from: a */
        public void mo8689a(String str) {
            C6272e.this.f19300i = str;
            this.f19303a.countDown();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: n2.e$c */
    public class c extends IRemoteServiceCallback.Stub {
        public c() {
        }

        @Override // com.alipay.android.app.IRemoteServiceCallback
        public int getVersion() throws RemoteException {
            return 3;
        }

        @Override // com.alipay.android.app.IRemoteServiceCallback
        public boolean isHideLoadingScreen() throws RemoteException {
            return false;
        }

        public /* synthetic */ c(C6272e c6272e, a aVar) {
            this();
        }

        @Override // com.alipay.android.app.IRemoteServiceCallback
        public void r03(String str, String str2, Map map) throws RemoteException {
            C2655a.m2064d(C6272e.this.f19297f, C2656b.f2135q, str, str2);
        }

        @Override // com.alipay.android.app.IRemoteServiceCallback
        public void startActivity(String str, String str2, int i9, Bundle bundle) throws RemoteException {
            Intent intent = new Intent("android.intent.action.MAIN", (Uri) null);
            if (bundle == null) {
                bundle = new Bundle();
            }
            try {
                bundle.putInt("CallingPid", i9);
                intent.putExtras(bundle);
            } catch (Exception e10) {
                C2655a.m2065e(C6272e.this.f19297f, C2656b.f2125l, C2656b.f2116d0, e10);
            }
            intent.setClassName(str, str2);
            try {
                ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
                ActivityManager.getMyMemoryState(runningAppProcessInfo);
                C2655a.m2064d(C6272e.this.f19297f, C2656b.f2125l, "isFg", runningAppProcessInfo.processName + "|" + runningAppProcessInfo.importance + "|");
            } catch (Throwable unused) {
            }
            try {
                if (C6272e.this.f19292a != null) {
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    C6272e.this.f19292a.startActivity(intent);
                    C2655a.m2064d(C6272e.this.f19297f, C2656b.f2125l, "stAct2", "" + (SystemClock.elapsedRealtime() - jElapsedRealtime));
                } else {
                    C2655a.m2069i(C6272e.this.f19297f, C2656b.f2125l, "ErrActNull", "");
                    Context contextM20520a = C6272e.this.f19297f.m20520a();
                    if (contextM20520a != null) {
                        contextM20520a.startActivity(intent);
                    }
                }
                C6272e.this.f19296e.mo8699a();
            } catch (Throwable th) {
                C2655a.m2065e(C6272e.this.f19297f, C2656b.f2125l, "ErrActNull", th);
                throw th;
            }
        }

        @Override // com.alipay.android.app.IRemoteServiceCallback
        public void payEnd(boolean z9, String str) throws RemoteException {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: n2.e$d */
    public class d implements ServiceConnection {
        public d() {
        }

        public /* synthetic */ d(C6272e c6272e, a aVar) {
            this();
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            C2655a.m2063c(C6272e.this.f19297f, C2656b.f2125l, "srvCon");
            synchronized (C6272e.this.f19294c) {
                C6272e.this.f19293b = IAlixPay.Stub.asInterface(iBinder);
                C6272e.this.f19294c.notify();
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            C2655a.m2063c(C6272e.this.f19297f, C2656b.f2125l, "srvDis");
            C6272e.this.f19293b = null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: n2.e$e */
    public interface e {
        /* renamed from: a */
        void mo8699a();

        /* renamed from: b */
        void mo8700b();
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x010f  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String m20896f(String str, String str2, PackageInfo packageInfo, C6278k.c cVar) {
        String str3;
        C6120a c6120a;
        boolean zContains = false;
        int i9 = packageInfo != null ? packageInfo.versionCode : 0;
        String str4 = packageInfo != null ? packageInfo.versionName : "";
        C6271d.m20882i(C5692a.f17686x, "pay bind or scheme");
        C2655a.m2064d(this.f19297f, C2656b.f2125l, C2656b.f2114b0, str2 + "|" + str4);
        C6120a c6120a2 = this.f19297f;
        if (c6120a2 != null && !TextUtils.isEmpty(c6120a2.f18923g)) {
            zContains = this.f19297f.f18923g.toLowerCase().contains(C2656b.f2129n);
        }
        if (!zContains && C6278k.m20940W()) {
            if (cVar != null) {
                try {
                    if (C5792a.m19402H().m19413F()) {
                        m20898j(cVar);
                    }
                } catch (Throwable unused) {
                }
            }
            C2655a.m2063c(this.f19297f, C2656b.f2125l, "BindSkipByModel");
        } else {
            if (zContains || !C6278k.m20930M(this.f19297f, str2)) {
                if (cVar != null) {
                    try {
                        if (!C5792a.m19402H().m19408A()) {
                            m20898j(cVar);
                        }
                    } catch (Throwable unused2) {
                    }
                }
                Pair<String, Boolean> pairM20892a = m20892a(str, str2, this.f19297f);
                str3 = (String) pairM20892a.first;
                try {
                    if ("failed".equals(str3) && ((Boolean) pairM20892a.second).booleanValue() && C5792a.m19402H().m19435y()) {
                        C2655a.m2063c(this.f19297f, C2656b.f2125l, "BindRetry");
                        str3 = (String) m20892a(str, str2, this.f19297f).first;
                    }
                } catch (Throwable th) {
                    C2655a.m2065e(this.f19297f, C2656b.f2125l, "BindRetryEx", th);
                }
                C6271d.m20882i(C5692a.f17686x, "pay bind result: " + str3);
                Activity activity = this.f19292a;
                C6120a c6120a3 = this.f19297f;
                C2655a.m2062b(activity, c6120a3, str, c6120a3.f18920d);
                if ("failed".equals(str3)) {
                    if (!C5792a.m19402H().m19430t()) {
                        C2655a.m2064d(this.f19297f, C2656b.f2125l, "BSPNotStartByConfig", "");
                        return str3;
                    }
                    if (C6278k.f19323b.equals(str2) && i9 > 125) {
                        if (!C5792a.m19402H().m19434x() || (c6120a = this.f19297f) == null || C6278k.m20968z(c6120a.f18922f) == 0) {
                            Activity activity2 = this.f19292a;
                            return (activity2 == null || !m20887k(str2, activity2, this.f19297f)) ? f19291k : m20894d(str, str2);
                        }
                        C2655a.m2063c(this.f19297f, C2656b.f2125l, "BSPNotStartByUsr");
                        return str3;
                    }
                    C2655a.m2064d(this.f19297f, C2656b.f2125l, "BSPNotStartByPkg", str2 + "|" + i9);
                }
                return str3;
            }
            if (cVar != null) {
                try {
                    if (C5792a.m19402H().m19413F()) {
                        m20898j(cVar);
                    }
                } catch (Throwable unused3) {
                }
            }
            C2655a.m2063c(this.f19297f, C2656b.f2125l, "BindSkipByL");
        }
        str3 = "failed";
        C6271d.m20882i(C5692a.f17686x, "pay bind result: " + str3);
        Activity activity3 = this.f19292a;
        C6120a c6120a32 = this.f19297f;
        C2655a.m2062b(activity3, c6120a32, str, c6120a32.f18920d);
        if ("failed".equals(str3)) {
        }
        return str3;
    }

    /* renamed from: i */
    public void m20897i() {
        this.f19292a = null;
        this.f19296e = null;
    }

    /* renamed from: k */
    public static boolean m20887k(String str, Context context, C6120a c6120a) {
        try {
            Intent intent = new Intent("android.intent.action.MAIN", (Uri) null);
            intent.setClassName(str, "com.alipay.android.msp.ui.views.MspContainerActivity");
            if (intent.resolveActivityInfo(context.getPackageManager(), 0) != null) {
                return true;
            }
            C2655a.m2063c(c6120a, C2656b.f2125l, "BSPDetectFail");
            return false;
        } catch (Throwable th) {
            C2655a.m2065e(c6120a, C2656b.f2125l, "BSPDetectFail", th);
            return false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:173:0x028f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Pair<String, Boolean> m20892a(String str, String str2, C6120a c6120a) {
        int i9;
        IRemoteServiceCallback cVar;
        Activity activity;
        int version;
        String strA;
        Activity activity2;
        Activity activity3;
        Intent intent = new Intent();
        intent.setPackage(str2);
        intent.setAction(C6278k.m20920C(str2));
        String strM20947e = C6278k.m20947e(this.f19292a, str2);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        StringBuilder sb = new StringBuilder();
        sb.append("");
        sb.append(jElapsedRealtime);
        sb.append("|");
        sb.append(str != null ? str.length() : 0);
        C2655a.m2064d(c6120a, C2656b.f2125l, C2656b.f2108V, sb.toString());
        C2655a.m2062b(this.f19292a, c6120a, str, c6120a.f18920d);
        try {
            try {
                if (C5792a.m19402H().m19427q()) {
                    C2655a.m2064d(c6120a, C2656b.f2125l, "stSrv", "skipped");
                } else {
                    ComponentName componentNameStartService = this.f19292a.getApplication().startService(intent);
                    C2655a.m2064d(c6120a, C2656b.f2125l, "stSrv", componentNameStartService != null ? componentNameStartService.getPackageName() : "null");
                }
            } catch (Throwable th) {
                C2655a.m2065e(c6120a, C2656b.f2125l, C2656b.f2100N, th);
                return new Pair<>("failed", Boolean.TRUE);
            }
        } catch (Throwable th2) {
            C2655a.m2065e(c6120a, C2656b.f2125l, C2656b.f2101O, th2);
        }
        if (C5792a.m19402H().m19420i()) {
            C2655a.m2064d(c6120a, C2656b.f2125l, "bindFlg", "imp");
            i9 = 65;
        } else {
            i9 = 1;
        }
        a aVar = null;
        d dVar = new d(this, aVar);
        if (!this.f19292a.getApplicationContext().bindService(intent, dVar, i9)) {
            throw new Throwable("bindService fail");
        }
        synchronized (this.f19294c) {
            if (this.f19293b == null) {
                try {
                    this.f19294c.wait(C5792a.m19402H().m19432v());
                } catch (InterruptedException e10) {
                    C2655a.m2065e(c6120a, C2656b.f2125l, C2656b.f2102P, e10);
                }
            }
        }
        IAlixPay iAlixPay = this.f19293b;
        try {
            if (iAlixPay == null) {
                C2655a.m2069i(c6120a, C2656b.f2125l, C2656b.f2092I, strM20947e + "|" + C6278k.m20947e(this.f19292a, str2));
                Pair<String, Boolean> pair = new Pair<>("failed", Boolean.TRUE);
                try {
                    this.f19292a.getApplicationContext().unbindService(dVar);
                } catch (Throwable th3) {
                    C6271d.m20878e(th3);
                }
                C2655a.m2064d(c6120a, C2656b.f2125l, C2656b.f2110X, "" + SystemClock.elapsedRealtime());
                C2655a.m2062b(this.f19292a, c6120a, str, c6120a.f18920d);
                this.f19293b = null;
                if (this.f19295d && (activity3 = this.f19292a) != null) {
                    activity3.setRequestedOrientation(0);
                    this.f19295d = false;
                }
                return pair;
            }
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            C2655a.m2064d(c6120a, C2656b.f2125l, C2656b.f2109W, "" + jElapsedRealtime2);
            e eVar = this.f19296e;
            if (eVar != null) {
                eVar.mo8700b();
            }
            if (this.f19292a.getRequestedOrientation() == 0) {
                this.f19292a.setRequestedOrientation(1);
                this.f19295d = true;
            }
            try {
                version = iAlixPay.getVersion();
            } catch (Throwable th4) {
                C6271d.m20878e(th4);
                version = 0;
            }
            cVar = new c(this, aVar);
            try {
                if (version >= 3) {
                    iAlixPay.registerCallback03(cVar, str, null);
                } else {
                    iAlixPay.registerCallback(cVar);
                }
                long jElapsedRealtime3 = SystemClock.elapsedRealtime();
                C2655a.m2064d(c6120a, C2656b.f2125l, C2656b.f2111Y, "" + jElapsedRealtime3);
                if (version >= 3) {
                    iAlixPay.r03(C2656b.f2125l, "bind_pay", null);
                }
                try {
                    if (version >= 2) {
                        Map mapM20517f = C6120a.m20517f(c6120a);
                        mapM20517f.put("ts_bind", String.valueOf(jElapsedRealtime));
                        mapM20517f.put("ts_bend", String.valueOf(jElapsedRealtime2));
                        mapM20517f.put("ts_pay", String.valueOf(jElapsedRealtime3));
                        strA = iAlixPay.pay02(str, mapM20517f);
                    } else {
                        strA = iAlixPay.Pay(str);
                    }
                } catch (Throwable th5) {
                    C2655a.m2065e(c6120a, C2656b.f2125l, C2656b.f2098L, th5);
                    strA = b2.b.a();
                }
                String str3 = strA;
                try {
                    iAlixPay.unregisterCallback(cVar);
                } catch (Throwable th6) {
                    C6271d.m20878e(th6);
                }
                try {
                    this.f19292a.getApplicationContext().unbindService(dVar);
                } catch (Throwable th7) {
                    C6271d.m20878e(th7);
                }
                C2655a.m2064d(c6120a, C2656b.f2125l, C2656b.f2110X, "" + SystemClock.elapsedRealtime());
                C2655a.m2062b(this.f19292a, c6120a, str, c6120a.f18920d);
                this.f19293b = null;
                if (this.f19295d && (activity2 = this.f19292a) != null) {
                    activity2.setRequestedOrientation(0);
                    this.f19295d = false;
                }
                return new Pair<>(str3, Boolean.FALSE);
            } catch (Throwable th8) {
                th = th8;
                try {
                    C2655a.m2066f(c6120a, C2656b.f2125l, C2656b.f2092I, th, "in_bind");
                    Pair<String, Boolean> pair2 = new Pair<>("failed", Boolean.TRUE);
                    if (cVar != null) {
                        try {
                            iAlixPay.unregisterCallback(cVar);
                        } catch (Throwable th9) {
                            C6271d.m20878e(th9);
                        }
                    }
                    try {
                        this.f19292a.getApplicationContext().unbindService(dVar);
                    } catch (Throwable th10) {
                        C6271d.m20878e(th10);
                    }
                    C2655a.m2064d(c6120a, C2656b.f2125l, C2656b.f2110X, "" + SystemClock.elapsedRealtime());
                    C2655a.m2062b(this.f19292a, c6120a, str, c6120a.f18920d);
                    this.f19293b = null;
                    if (this.f19295d && (activity = this.f19292a) != null) {
                        activity.setRequestedOrientation(0);
                        this.f19295d = false;
                    }
                    return pair2;
                } finally {
                }
            }
        } catch (Throwable th11) {
            th = th11;
            cVar = null;
            C2655a.m2066f(c6120a, C2656b.f2125l, C2656b.f2092I, th, "in_bind");
            Pair<String, Boolean> pair22 = new Pair<>("failed", Boolean.TRUE);
            if (cVar != null) {
            }
            this.f19292a.getApplicationContext().unbindService(dVar);
            C2655a.m2064d(c6120a, C2656b.f2125l, C2656b.f2110X, "" + SystemClock.elapsedRealtime());
            C2655a.m2062b(this.f19292a, c6120a, str, c6120a.f18920d);
            this.f19293b = null;
            if (this.f19295d) {
                activity.setRequestedOrientation(0);
                this.f19295d = false;
            }
            return pair22;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00c9  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String m20893c(String str) {
        C6278k.c cVarM20959q;
        String strM20945c = "";
        try {
            List<C5792a.b> listM19433w = C5792a.m19402H().m19433w();
            if (!C5792a.m19402H().f18164g || listM19433w == null) {
                listM19433w = b2.a.d;
            }
            cVarM20959q = C6278k.m20959q(this.f19297f, this.f19292a, listM19433w);
        } catch (Throwable th) {
            th = th;
            cVarM20959q = null;
        }
        if (cVarM20959q != null) {
            try {
            } catch (Throwable th2) {
                th = th2;
                C2655a.m2065e(this.f19297f, C2656b.f2125l, C2656b.f2104R, th);
                if (!this.f19298g) {
                }
            }
            if (cVarM20959q.m20970b(this.f19297f) || cVarM20959q.m20969a() || C6278k.m20962t(cVarM20959q.f19331a)) {
                return "failed";
            }
            PackageInfo packageInfo = cVarM20959q.f19331a;
            strM20945c = (packageInfo == null || C6278k.f19323b.equals(packageInfo.packageName)) ? C6278k.m20945c() : cVarM20959q.f19331a.packageName;
            PackageInfo packageInfo2 = cVarM20959q.f19331a;
            packageInfo = packageInfo2 != null ? packageInfo2 : null;
            String strM19422l = C5792a.m19402H().m19422l();
            if (strM19422l != null) {
                if (strM19422l.length() > 0) {
                    try {
                        JSONObject jSONObjectOptJSONObject = new JSONObject(strM19422l).optJSONObject(strM20945c);
                        if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.length() > 0) {
                            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                            while (itKeys.hasNext()) {
                                String next = itKeys.next();
                                int i9 = Integer.parseInt(next);
                                if (packageInfo != null && packageInfo.versionCode >= i9) {
                                    try {
                                        boolean zM19421j = C5792a.m19402H().m19421j(this.f19292a, Integer.parseInt(jSONObjectOptJSONObject.getString(next)));
                                        this.f19298g = zM19421j;
                                        if (zM19421j) {
                                            break;
                                        }
                                    } catch (Exception unused) {
                                        continue;
                                    }
                                }
                            }
                        }
                    } catch (Throwable unused2) {
                    }
                }
            }
            return !this.f19298g ? m20895e(str, strM20945c, packageInfo) : m20896f(str, strM20945c, packageInfo, cVarM20959q);
        }
        return "failed";
    }

    /* renamed from: d */
    public final String m20894d(String str, String str2) {
        String str3;
        String str4;
        String strSubstring;
        String strSubstring2;
        JSONObject jSONObject;
        String strReplace = str;
        CountDownLatch countDownLatch = new CountDownLatch(1);
        String strM20946d = C6278k.m20946d(32);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        C2655a.m2064d(this.f19297f, C2656b.f2125l, "BSPStart", strM20946d + "|" + jElapsedRealtime);
        C6120a.a.m20535d(this.f19297f, strM20946d);
        AlipayResultActivity.f7919a.put(strM20946d, new a(countDownLatch));
        int i9 = 0;
        try {
            try {
                String[] strArrSplit = strReplace.split("&", -1);
                int length = strArrSplit.length;
                int i10 = 0;
                while (true) {
                    if (i10 >= length) {
                        str4 = null;
                        strSubstring = "";
                        strSubstring2 = strSubstring;
                        jSONObject = null;
                        break;
                    }
                    str4 = strArrSplit[i10];
                    if (str4.startsWith(C6120a.f18904m)) {
                        String strSubstring3 = str4.substring(str4.indexOf("{"), str4.lastIndexOf(C6273f.f19310d) + 1);
                        int iIndexOf = str4.indexOf(strSubstring3);
                        strSubstring2 = str4.substring(i9, iIndexOf);
                        strSubstring = str4.substring(iIndexOf + strSubstring3.length());
                        jSONObject = new JSONObject(strSubstring3);
                        if (jSONObject.optString("sc").equals("h5tonative")) {
                            jSONObject.put("sc", "h5tonative_scheme");
                        } else {
                            jSONObject.put("sc", "h5tonative_sdkscheme");
                        }
                    } else {
                        i10++;
                        i9 = 0;
                    }
                }
            } catch (Throwable th) {
                C2655a.m2065e(this.f19297f, C2656b.f2125l, "BSPEx", th);
                return f19291k;
            }
        } catch (Exception e10) {
            try {
                C2655a.m2066f(this.f19297f, C2656b.f2125l, "BSPSCReplaceEx", e10, Base64.encodeToString(strReplace.getBytes(), 2));
            } catch (InterruptedException e11) {
                C2655a.m2065e(this.f19297f, C2656b.f2125l, "BSPWaiting", e11);
                EnumC3973c enumC3973c = EnumC3973c.PAY_WAITTING;
                return b2.b.b(enumC3973c.m8744b(), enumC3973c.m8741a(), "");
            }
        }
        if (TextUtils.isEmpty(str4)) {
            throw new RuntimeException("empty ctx_args");
        }
        if (strReplace.indexOf(str4) != strReplace.lastIndexOf(str4)) {
            throw new RuntimeException("multi ctx_args");
        }
        strReplace = strReplace.replace(str4, strSubstring2 + jSONObject.toString() + strSubstring);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("sourcePid", Binder.getCallingPid());
        jSONObject2.put(C5693b.f17692d, strReplace);
        jSONObject2.put("pkgName", this.f19292a.getPackageName());
        jSONObject2.put("session", strM20946d);
        String strEncodeToString = Base64.encodeToString(jSONObject2.toString().getBytes("UTF-8"), 2);
        Uri.Builder builderAppendQueryParameter = new Uri.Builder().scheme("alipays").authority("platformapi").path("startapp").appendQueryParameter("appId", "20000125");
        builderAppendQueryParameter.appendQueryParameter("mqpSchemePay", strEncodeToString);
        try {
            HashMap<String, String> mapM20517f = C6120a.m20517f(this.f19297f);
            mapM20517f.put("ts_scheme", String.valueOf(jElapsedRealtime));
            builderAppendQueryParameter.appendQueryParameter("mqpLoc", new JSONObject(mapM20517f).toString());
        } catch (Throwable th2) {
            C2655a.m2065e(this.f19297f, C2656b.f2125l, "BSPLocEx", th2);
        }
        String string = builderAppendQueryParameter.build().toString();
        Intent intent = new Intent();
        intent.setPackage(str2);
        intent.addFlags(C5684o.f17438p);
        intent.setData(Uri.parse(string));
        Activity activity = this.f19292a;
        C6120a c6120a = this.f19297f;
        C2655a.m2062b(activity, c6120a, strReplace, c6120a.f18920d);
        this.f19292a.startActivity(intent);
        C5792a.m19402H().m19417f(this.f19297f, this.f19292a.getApplicationContext(), false);
        C6271d.m20882i(C5692a.f17686x, "pay scheme waiting " + string);
        countDownLatch.await();
        String str5 = this.f19299h;
        try {
            str3 = C6276i.m20914d(this.f19297f, str5).get(C6276i.f19318a);
            if (str3 == null) {
                str3 = "null";
            }
        } catch (Throwable th3) {
            C2655a.m2065e(this.f19297f, C2656b.f2125l, "BSPStatEx", th3);
            str3 = "unknown";
        }
        C2655a.m2063c(this.f19297f, C2656b.f2125l, "BSPDone-" + str3);
        if (!TextUtils.isEmpty(str5)) {
            return str5;
        }
        C2655a.m2063c(this.f19297f, C2656b.f2125l, "BSPEmpty");
        return f19291k;
    }

    /* renamed from: e */
    public final String m20895e(String str, String str2, PackageInfo packageInfo) {
        String str3 = packageInfo != null ? packageInfo.versionName : "";
        C6271d.m20882i(C5692a.f17686x, "pay bind or scheme");
        C2655a.m2064d(this.f19297f, C2656b.f2125l, C2656b.f2114b0, str2 + "|" + str3);
        Activity activity = this.f19292a;
        C6120a c6120a = this.f19297f;
        C2655a.m2062b(activity, c6120a, str, c6120a.f18920d);
        return m20899m(str, str2);
    }

    /* renamed from: j */
    public final void m20898j(C6278k.c cVar) throws InterruptedException {
        PackageInfo packageInfo;
        if (cVar == null || (packageInfo = cVar.f19331a) == null) {
            return;
        }
        String str = packageInfo.packageName;
        Intent intent = new Intent();
        intent.setClassName(str, "com.alipay.android.app.TransProcessPayActivity");
        try {
            this.f19292a.startActivity(intent);
        } catch (Throwable th) {
            C2655a.m2065e(this.f19297f, C2656b.f2125l, C2656b.f2120h0, th);
        }
        Thread.sleep(200L);
    }

    /* renamed from: m */
    public final String m20899m(String str, String str2) {
        JSONObject jSONObject;
        String str3;
        CountDownLatch countDownLatch = new CountDownLatch(1);
        String strM20946d = C6278k.m20946d(32);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        C2655a.m2064d(this.f19297f, C2656b.f2125l, "BSAStart", strM20946d + "|" + jElapsedRealtime);
        C6120a.a.m20535d(this.f19297f, strM20946d);
        APayEntranceActivity.f7916g.put(strM20946d, new b(countDownLatch));
        try {
            HashMap<String, String> mapM20517f = C6120a.m20517f(this.f19297f);
            mapM20517f.put("ts_intent", String.valueOf(jElapsedRealtime));
            jSONObject = new JSONObject(mapM20517f);
        } catch (Throwable th) {
            try {
                C2655a.m2065e(this.f19297f, C2656b.f2125l, "BSALocEx", th);
                jSONObject = null;
            } catch (InterruptedException e10) {
                C2655a.m2065e(this.f19297f, C2656b.f2125l, "BSAWaiting", e10);
                EnumC3973c enumC3973c = EnumC3973c.PAY_WAITTING;
                return b2.b.b(enumC3973c.m8744b(), enumC3973c.m8741a(), "");
            } catch (Throwable th2) {
                C2655a.m2065e(this.f19297f, C2656b.f2125l, "BSAEx", th2);
                return f19291k;
            }
        }
        Intent intent = new Intent(this.f19292a, (Class<?>) APayEntranceActivity.class);
        intent.putExtra(APayEntranceActivity.f7912c, str);
        intent.putExtra(APayEntranceActivity.f7913d, str2);
        intent.putExtra(APayEntranceActivity.f7914e, strM20946d);
        if (jSONObject != null) {
            intent.putExtra(APayEntranceActivity.f7915f, jSONObject.toString());
        }
        Activity activity = this.f19292a;
        C6120a c6120a = this.f19297f;
        C2655a.m2062b(activity, c6120a, str, c6120a.f18920d);
        this.f19292a.startActivity(intent);
        C5792a.m19402H().m19417f(this.f19297f, this.f19292a.getApplicationContext(), false);
        countDownLatch.await();
        String str4 = this.f19300i;
        try {
            str3 = C6276i.m20914d(this.f19297f, str4).get(C6276i.f19318a);
            if (str3 == null) {
                str3 = "null";
            }
        } catch (Throwable th3) {
            C2655a.m2065e(this.f19297f, C2656b.f2125l, "BSAStatEx", th3);
            str3 = "unknown";
        }
        C2655a.m2063c(this.f19297f, C2656b.f2125l, "BSADone-" + str3);
        if (!TextUtils.isEmpty(str4)) {
            return str4;
        }
        C2655a.m2063c(this.f19297f, C2656b.f2125l, "BSAEmpty");
        return f19291k;
    }

    public C6272e(Activity activity, C6120a c6120a, e eVar) {
        this.f19292a = activity;
        this.f19297f = c6120a;
        this.f19296e = eVar;
        C6271d.m20882i(C5692a.f17686x, "noUtdid");
    }
}
