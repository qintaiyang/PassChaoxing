package p774n2;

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
import com.alipay.sdk.app.EnumC4499c;
import com.fanzhou.document.SpeechInfo;
import com.umeng.analytics.pro.C30761bd;
import com.umeng.analytics.pro.C30836f;
import com.vivo.push.PushClientConstants;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import me.C37737b;
import org.json.JSONObject;
import p003a2.C0056b;
import p038b2.C2853a;
import p038b2.C2854b;
import p056c2.C3086a;
import p056c2.C3087b;
import p502d2.C32376a;
import p502d2.C32377b;
import p533e2.C32695a;
import p731l2.C37307a;
import p774n2.C37855k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: n2.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C37849e {

    /* renamed from: j */
    public static final String f139749j = "failed";

    /* renamed from: k */
    public static final String f139750k = "scheme_failed";

    /* renamed from: a */
    public Activity f139751a;

    /* renamed from: b */
    public volatile IAlixPay f139752b;

    /* renamed from: d */
    public boolean f139754d;

    /* renamed from: e */
    public e f139755e;

    /* renamed from: f */
    public final C37307a f139756f;

    /* renamed from: c */
    public final Object f139753c = IAlixPay.class;

    /* renamed from: g */
    public boolean f139757g = false;

    /* renamed from: h */
    public String f139758h = null;

    /* renamed from: i */
    public String f139759i = null;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: n2.e$a */
    public class a implements AlipayResultActivity.InterfaceC4489a {

        /* renamed from: a */
        public final /* synthetic */ CountDownLatch f139760a;

        public a(CountDownLatch countDownLatch) {
            this.f139760a = countDownLatch;
        }

        @Override // com.alipay.sdk.app.AlipayResultActivity.InterfaceC4489a
        /* renamed from: a */
        public void mo11973a(int i11, String str, String str2) {
            C37849e.this.f139758h = C2854b.m3128b(i11, str, str2);
            this.f139760a.countDown();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: n2.e$b */
    public class b implements APayEntranceActivity.InterfaceC4488a {

        /* renamed from: a */
        public final /* synthetic */ CountDownLatch f139762a;

        public b(CountDownLatch countDownLatch) {
            this.f139762a = countDownLatch;
        }

        @Override // com.alipay.sdk.app.APayEntranceActivity.InterfaceC4488a
        /* renamed from: a */
        public void mo11971a(String str) {
            C37849e.this.f139759i = str;
            this.f139762a.countDown();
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

        public /* synthetic */ c(C37849e c37849e, a aVar) {
            this();
        }

        @Override // com.alipay.android.app.IRemoteServiceCallback
        public void r03(String str, String str2, Map map) throws RemoteException {
            C3086a.m4970d(C37849e.this.f139756f, C3087b.f3592q, str, str2);
        }

        @Override // com.alipay.android.app.IRemoteServiceCallback
        public void startActivity(String str, String str2, int i11, Bundle bundle) throws RemoteException {
            Intent intent = new Intent("android.intent.action.MAIN", (Uri) null);
            if (bundle == null) {
                bundle = new Bundle();
            }
            try {
                bundle.putInt("CallingPid", i11);
                intent.putExtras(bundle);
            } catch (Exception e11) {
                C3086a.m4971e(C37849e.this.f139756f, C3087b.f3582l, C3087b.f3573d0, e11);
            }
            intent.setClassName(str, str2);
            try {
                ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
                ActivityManager.getMyMemoryState(runningAppProcessInfo);
                C3086a.m4970d(C37849e.this.f139756f, C3087b.f3582l, "isFg", runningAppProcessInfo.processName + "|" + runningAppProcessInfo.importance + "|");
            } catch (Throwable unused) {
            }
            try {
                if (C37849e.this.f139751a != null) {
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    C37849e.this.f139751a.startActivity(intent);
                    C3086a.m4970d(C37849e.this.f139756f, C3087b.f3582l, "stAct2", "" + (SystemClock.elapsedRealtime() - jElapsedRealtime));
                } else {
                    C3086a.m4975i(C37849e.this.f139756f, C3087b.f3582l, "ErrActNull", "");
                    Context contextM153486a = C37849e.this.f139756f.m153486a();
                    if (contextM153486a != null) {
                        contextM153486a.startActivity(intent);
                    }
                }
                C37849e.this.f139755e.mo11981a();
            } catch (Throwable th2) {
                C3086a.m4971e(C37849e.this.f139756f, C3087b.f3582l, "ErrActNull", th2);
                throw th2;
            }
        }

        @Override // com.alipay.android.app.IRemoteServiceCallback
        public void payEnd(boolean z11, String str) throws RemoteException {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: n2.e$d */
    public class d implements ServiceConnection {
        public d() {
        }

        public /* synthetic */ d(C37849e c37849e, a aVar) {
            this();
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            C3086a.m4969c(C37849e.this.f139756f, C3087b.f3582l, "srvCon");
            synchronized (C37849e.this.f139753c) {
                C37849e.this.f139752b = IAlixPay.Stub.asInterface(iBinder);
                C37849e.this.f139753c.notify();
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            C3086a.m4969c(C37849e.this.f139756f, C3087b.f3582l, "srvDis");
            C37849e.this.f139752b = null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: n2.e$e */
    public interface e {
        /* renamed from: a */
        void mo11981a();

        /* renamed from: b */
        void mo11982b();
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x010f  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String m155708f(String str, String str2, PackageInfo packageInfo, C37855k.c cVar) {
        String str3;
        C37307a c37307a;
        boolean zContains = false;
        int i11 = packageInfo != null ? packageInfo.versionCode : 0;
        String str4 = packageInfo != null ? packageInfo.versionName : "";
        C37848d.m155694i(C32376a.f125344x, "pay bind or scheme");
        C3086a.m4970d(this.f139756f, C3087b.f3582l, C3087b.f3571b0, str2 + "|" + str4);
        C37307a c37307a2 = this.f139756f;
        if (c37307a2 != null && !TextUtils.isEmpty(c37307a2.f137787g)) {
            zContains = this.f139756f.f137787g.toLowerCase().contains("auth");
        }
        if (!zContains && C37855k.m155752W()) {
            if (cVar != null) {
                try {
                    if (C32695a.m132948H().m132959F()) {
                        m155710j(cVar);
                    }
                } catch (Throwable unused) {
                }
            }
            C3086a.m4969c(this.f139756f, C3087b.f3582l, "BindSkipByModel");
        } else {
            if (zContains || !C37855k.m155742M(this.f139756f, str2)) {
                if (cVar != null) {
                    try {
                        if (!C32695a.m132948H().m132954A()) {
                            m155710j(cVar);
                        }
                    } catch (Throwable unused2) {
                    }
                }
                Pair<String, Boolean> pairM155704a = m155704a(str, str2, this.f139756f);
                str3 = (String) pairM155704a.first;
                try {
                    if ("failed".equals(str3) && ((Boolean) pairM155704a.second).booleanValue() && C32695a.m132948H().m132981y()) {
                        C3086a.m4969c(this.f139756f, C3087b.f3582l, "BindRetry");
                        str3 = (String) m155704a(str, str2, this.f139756f).first;
                    }
                } catch (Throwable th2) {
                    C3086a.m4971e(this.f139756f, C3087b.f3582l, "BindRetryEx", th2);
                }
                C37848d.m155694i(C32376a.f125344x, "pay bind result: " + str3);
                Activity activity = this.f139751a;
                C37307a c37307a3 = this.f139756f;
                C3086a.m4968b(activity, c37307a3, str, c37307a3.f137784d);
                if ("failed".equals(str3)) {
                    if (!C32695a.m132948H().m132976t()) {
                        C3086a.m4970d(this.f139756f, C3087b.f3582l, "BSPNotStartByConfig", "");
                        return str3;
                    }
                    if (C37855k.f139782b.equals(str2) && i11 > 125) {
                        if (!C32695a.m132948H().m132980x() || (c37307a = this.f139756f) == null || C37855k.m155780z(c37307a.f137786f) == 0) {
                            Activity activity2 = this.f139751a;
                            return (activity2 == null || !m155699k(str2, activity2, this.f139756f)) ? f139750k : m155706d(str, str2);
                        }
                        C3086a.m4969c(this.f139756f, C3087b.f3582l, "BSPNotStartByUsr");
                        return str3;
                    }
                    C3086a.m4970d(this.f139756f, C3087b.f3582l, "BSPNotStartByPkg", str2 + "|" + i11);
                }
                return str3;
            }
            if (cVar != null) {
                try {
                    if (C32695a.m132948H().m132959F()) {
                        m155710j(cVar);
                    }
                } catch (Throwable unused3) {
                }
            }
            C3086a.m4969c(this.f139756f, C3087b.f3582l, "BindSkipByL");
        }
        str3 = "failed";
        C37848d.m155694i(C32376a.f125344x, "pay bind result: " + str3);
        Activity activity3 = this.f139751a;
        C37307a c37307a32 = this.f139756f;
        C3086a.m4968b(activity3, c37307a32, str, c37307a32.f137784d);
        if ("failed".equals(str3)) {
        }
        return str3;
    }

    /* renamed from: i */
    public void m155709i() {
        this.f139751a = null;
        this.f139755e = null;
    }

    /* renamed from: k */
    public static boolean m155699k(String str, Context context, C37307a c37307a) {
        try {
            Intent intent = new Intent("android.intent.action.MAIN", (Uri) null);
            intent.setClassName(str, "com.alipay.android.msp.ui.views.MspContainerActivity");
            if (intent.resolveActivityInfo(context.getPackageManager(), 0) != null) {
                return true;
            }
            C3086a.m4969c(c37307a, C3087b.f3582l, "BSPDetectFail");
            return false;
        } catch (Throwable th2) {
            C3086a.m4971e(c37307a, C3087b.f3582l, "BSPDetectFail", th2);
            return false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:173:0x028f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Pair<String, Boolean> m155704a(String str, String str2, C37307a c37307a) {
        int i11;
        IRemoteServiceCallback cVar;
        Activity activity;
        int version;
        String strM3127a;
        Activity activity2;
        Activity activity3;
        Intent intent = new Intent();
        intent.setPackage(str2);
        intent.setAction(C37855k.m155732C(str2));
        String strM155759e = C37855k.m155759e(this.f139751a, str2);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("");
        sb2.append(jElapsedRealtime);
        sb2.append("|");
        sb2.append(str != null ? str.length() : 0);
        C3086a.m4970d(c37307a, C3087b.f3582l, C3087b.f3565V, sb2.toString());
        C3086a.m4968b(this.f139751a, c37307a, str, c37307a.f137784d);
        try {
            try {
                if (C32695a.m132948H().m132973q()) {
                    C3086a.m4970d(c37307a, C3087b.f3582l, "stSrv", "skipped");
                } else {
                    ComponentName componentNameStartService = this.f139751a.getApplication().startService(intent);
                    C3086a.m4970d(c37307a, C3087b.f3582l, "stSrv", componentNameStartService != null ? componentNameStartService.getPackageName() : "null");
                }
            } catch (Throwable th2) {
                C3086a.m4971e(c37307a, C3087b.f3582l, C3087b.f3557N, th2);
                return new Pair<>("failed", Boolean.TRUE);
            }
        } catch (Throwable th3) {
            C3086a.m4971e(c37307a, C3087b.f3582l, C3087b.f3558O, th3);
        }
        if (C32695a.m132948H().m132966i()) {
            C3086a.m4970d(c37307a, C3087b.f3582l, "bindFlg", C30761bd.f117864c);
            i11 = 65;
        } else {
            i11 = 1;
        }
        a aVar = null;
        d dVar = new d(this, aVar);
        if (!this.f139751a.getApplicationContext().bindService(intent, dVar, i11)) {
            throw new Throwable("bindService fail");
        }
        synchronized (this.f139753c) {
            if (this.f139752b == null) {
                try {
                    this.f139753c.wait(C32695a.m132948H().m132978v());
                } catch (InterruptedException e11) {
                    C3086a.m4971e(c37307a, C3087b.f3582l, C3087b.f3559P, e11);
                }
            }
        }
        IAlixPay iAlixPay = this.f139752b;
        try {
            if (iAlixPay == null) {
                C3086a.m4975i(c37307a, C3087b.f3582l, C3087b.f3549I, strM155759e + "|" + C37855k.m155759e(this.f139751a, str2));
                Pair<String, Boolean> pair = new Pair<>("failed", Boolean.TRUE);
                try {
                    this.f139751a.getApplicationContext().unbindService(dVar);
                } catch (Throwable th4) {
                    C37848d.m155690e(th4);
                }
                C3086a.m4970d(c37307a, C3087b.f3582l, C3087b.f3567X, "" + SystemClock.elapsedRealtime());
                C3086a.m4968b(this.f139751a, c37307a, str, c37307a.f137784d);
                this.f139752b = null;
                if (this.f139754d && (activity3 = this.f139751a) != null) {
                    activity3.setRequestedOrientation(0);
                    this.f139754d = false;
                }
                return pair;
            }
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            C3086a.m4970d(c37307a, C3087b.f3582l, C3087b.f3566W, "" + jElapsedRealtime2);
            e eVar = this.f139755e;
            if (eVar != null) {
                eVar.mo11982b();
            }
            if (this.f139751a.getRequestedOrientation() == 0) {
                this.f139751a.setRequestedOrientation(1);
                this.f139754d = true;
            }
            try {
                version = iAlixPay.getVersion();
            } catch (Throwable th5) {
                C37848d.m155690e(th5);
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
                C3086a.m4970d(c37307a, C3087b.f3582l, C3087b.f3568Y, "" + jElapsedRealtime3);
                if (version >= 3) {
                    iAlixPay.r03(C3087b.f3582l, "bind_pay", null);
                }
                try {
                    if (version >= 2) {
                        Map mapM153483f = C37307a.m153483f(c37307a);
                        mapM153483f.put("ts_bind", String.valueOf(jElapsedRealtime));
                        mapM153483f.put("ts_bend", String.valueOf(jElapsedRealtime2));
                        mapM153483f.put("ts_pay", String.valueOf(jElapsedRealtime3));
                        strM3127a = iAlixPay.pay02(str, mapM153483f);
                    } else {
                        strM3127a = iAlixPay.Pay(str);
                    }
                } catch (Throwable th6) {
                    C3086a.m4971e(c37307a, C3087b.f3582l, C3087b.f3555L, th6);
                    strM3127a = C2854b.m3127a();
                }
                String str3 = strM3127a;
                try {
                    iAlixPay.unregisterCallback(cVar);
                } catch (Throwable th7) {
                    C37848d.m155690e(th7);
                }
                try {
                    this.f139751a.getApplicationContext().unbindService(dVar);
                } catch (Throwable th8) {
                    C37848d.m155690e(th8);
                }
                C3086a.m4970d(c37307a, C3087b.f3582l, C3087b.f3567X, "" + SystemClock.elapsedRealtime());
                C3086a.m4968b(this.f139751a, c37307a, str, c37307a.f137784d);
                this.f139752b = null;
                if (this.f139754d && (activity2 = this.f139751a) != null) {
                    activity2.setRequestedOrientation(0);
                    this.f139754d = false;
                }
                return new Pair<>(str3, Boolean.FALSE);
            } catch (Throwable th9) {
                th = th9;
                try {
                    C3086a.m4972f(c37307a, C3087b.f3582l, C3087b.f3549I, th, "in_bind");
                    Pair<String, Boolean> pair2 = new Pair<>("failed", Boolean.TRUE);
                    if (cVar != null) {
                        try {
                            iAlixPay.unregisterCallback(cVar);
                        } catch (Throwable th10) {
                            C37848d.m155690e(th10);
                        }
                    }
                    try {
                        this.f139751a.getApplicationContext().unbindService(dVar);
                    } catch (Throwable th11) {
                        C37848d.m155690e(th11);
                    }
                    C3086a.m4970d(c37307a, C3087b.f3582l, C3087b.f3567X, "" + SystemClock.elapsedRealtime());
                    C3086a.m4968b(this.f139751a, c37307a, str, c37307a.f137784d);
                    this.f139752b = null;
                    if (this.f139754d && (activity = this.f139751a) != null) {
                        activity.setRequestedOrientation(0);
                        this.f139754d = false;
                    }
                    return pair2;
                } finally {
                }
            }
        } catch (Throwable th12) {
            th = th12;
            cVar = null;
            C3086a.m4972f(c37307a, C3087b.f3582l, C3087b.f3549I, th, "in_bind");
            Pair<String, Boolean> pair22 = new Pair<>("failed", Boolean.TRUE);
            if (cVar != null) {
            }
            this.f139751a.getApplicationContext().unbindService(dVar);
            C3086a.m4970d(c37307a, C3087b.f3582l, C3087b.f3567X, "" + SystemClock.elapsedRealtime());
            C3086a.m4968b(this.f139751a, c37307a, str, c37307a.f137784d);
            this.f139752b = null;
            if (this.f139754d) {
                activity.setRequestedOrientation(0);
                this.f139754d = false;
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
    public String m155705c(String str) {
        C37855k.c cVarM155771q;
        String strM155757c = "";
        try {
            List<C32695a.b> listM132979w = C32695a.m132948H().m132979w();
            if (!C32695a.m132948H().f126264g || listM132979w == null) {
                listM132979w = C2853a.f2835d;
            }
            cVarM155771q = C37855k.m155771q(this.f139756f, this.f139751a, listM132979w);
        } catch (Throwable th2) {
            th = th2;
            cVarM155771q = null;
        }
        if (cVarM155771q != null) {
            try {
            } catch (Throwable th3) {
                th = th3;
                C3086a.m4971e(this.f139756f, C3087b.f3582l, C3087b.f3561R, th);
                if (!this.f139757g) {
                }
            }
            if (cVarM155771q.m155782b(this.f139756f) || cVarM155771q.m155781a() || C37855k.m155774t(cVarM155771q.f139790a)) {
                return "failed";
            }
            PackageInfo packageInfo = cVarM155771q.f139790a;
            strM155757c = (packageInfo == null || C37855k.f139782b.equals(packageInfo.packageName)) ? C37855k.m155757c() : cVarM155771q.f139790a.packageName;
            PackageInfo packageInfo2 = cVarM155771q.f139790a;
            packageInfo = packageInfo2 != null ? packageInfo2 : null;
            String strM132968l = C32695a.m132948H().m132968l();
            if (strM132968l != null) {
                if (strM132968l.length() > 0) {
                    try {
                        JSONObject jSONObjectOptJSONObject = new JSONObject(strM132968l).optJSONObject(strM155757c);
                        if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.length() > 0) {
                            Iterator itKeys = jSONObjectOptJSONObject.keys();
                            while (itKeys.hasNext()) {
                                String str2 = (String) itKeys.next();
                                int i11 = Integer.parseInt(str2);
                                if (packageInfo != null && packageInfo.versionCode >= i11) {
                                    try {
                                        boolean zM132967j = C32695a.m132948H().m132967j(this.f139751a, Integer.parseInt(jSONObjectOptJSONObject.getString(str2)));
                                        this.f139757g = zM132967j;
                                        if (zM132967j) {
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
            return !this.f139757g ? m155707e(str, strM155757c, packageInfo) : m155708f(str, strM155757c, packageInfo, cVarM155771q);
        }
        return "failed";
    }

    /* renamed from: d */
    public final String m155706d(String str, String str2) {
        String str3;
        String str4;
        String strSubstring;
        String strSubstring2;
        JSONObject jSONObject;
        String strReplace = str;
        CountDownLatch countDownLatch = new CountDownLatch(1);
        String strM155758d = C37855k.m155758d(32);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        C3086a.m4970d(this.f139756f, C3087b.f3582l, "BSPStart", strM155758d + "|" + jElapsedRealtime);
        C37307a.a.m153501d(this.f139756f, strM155758d);
        AlipayResultActivity.f9646a.put(strM155758d, new a(countDownLatch));
        int i11 = 0;
        try {
            try {
                String[] strArrSplit = strReplace.split("&", -1);
                int length = strArrSplit.length;
                int i12 = 0;
                while (true) {
                    if (i12 >= length) {
                        str4 = null;
                        strSubstring = "";
                        strSubstring2 = strSubstring;
                        jSONObject = null;
                        break;
                    }
                    str4 = strArrSplit[i12];
                    if (str4.startsWith(C37307a.f137768m)) {
                        String strSubstring3 = str4.substring(str4.indexOf("{"), str4.lastIndexOf(C37850f.f139769d) + 1);
                        int iIndexOf = str4.indexOf(strSubstring3);
                        strSubstring2 = str4.substring(i11, iIndexOf);
                        strSubstring = str4.substring(iIndexOf + strSubstring3.length());
                        jSONObject = new JSONObject(strSubstring3);
                        if (jSONObject.optString(SpeechInfo.SCORE).equals("h5tonative")) {
                            jSONObject.put(SpeechInfo.SCORE, "h5tonative_scheme");
                        } else {
                            jSONObject.put(SpeechInfo.SCORE, "h5tonative_sdkscheme");
                        }
                    } else {
                        i12++;
                        i11 = 0;
                    }
                }
            } catch (Throwable th2) {
                C3086a.m4971e(this.f139756f, C3087b.f3582l, "BSPEx", th2);
                return f139750k;
            }
        } catch (Exception e11) {
            try {
                C3086a.m4972f(this.f139756f, C3087b.f3582l, "BSPSCReplaceEx", e11, Base64.encodeToString(strReplace.getBytes(), 2));
            } catch (InterruptedException e12) {
                C3086a.m4971e(this.f139756f, C3087b.f3582l, "BSPWaiting", e12);
                EnumC4499c enumC4499c = EnumC4499c.PAY_WAITTING;
                return C2854b.m3128b(enumC4499c.m12026b(), enumC4499c.m12023a(), "");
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
        jSONObject2.put(C32377b.f125350d, strReplace);
        jSONObject2.put(PushClientConstants.TAG_PKG_NAME, this.f139751a.getPackageName());
        jSONObject2.put(C30836f.f118337aC, strM155758d);
        String strEncodeToString = Base64.encodeToString(jSONObject2.toString().getBytes("UTF-8"), 2);
        Uri.Builder builderAppendQueryParameter = new Uri.Builder().scheme("alipays").authority("platformapi").path("startapp").appendQueryParameter(C37737b.f139172f, "20000125");
        builderAppendQueryParameter.appendQueryParameter("mqpSchemePay", strEncodeToString);
        try {
            HashMap<String, String> mapM153483f = C37307a.m153483f(this.f139756f);
            mapM153483f.put("ts_scheme", String.valueOf(jElapsedRealtime));
            builderAppendQueryParameter.appendQueryParameter("mqpLoc", new JSONObject((Map) mapM153483f).toString());
        } catch (Throwable th3) {
            C3086a.m4971e(this.f139756f, C3087b.f3582l, "BSPLocEx", th3);
        }
        String string = builderAppendQueryParameter.build().toString();
        Intent intent = new Intent();
        intent.setPackage(str2);
        intent.addFlags(268435456);
        intent.setData(Uri.parse(string));
        Activity activity = this.f139751a;
        C37307a c37307a = this.f139756f;
        C3086a.m4968b(activity, c37307a, strReplace, c37307a.f137784d);
        this.f139751a.startActivity(intent);
        C32695a.m132948H().m132963f(this.f139756f, this.f139751a.getApplicationContext(), false);
        C37848d.m155694i(C32376a.f125344x, "pay scheme waiting " + string);
        countDownLatch.await();
        String str5 = this.f139758h;
        try {
            str3 = C37853i.m155726d(this.f139756f, str5).get(C37853i.f139777a);
            if (str3 == null) {
                str3 = "null";
            }
        } catch (Throwable th4) {
            C3086a.m4971e(this.f139756f, C3087b.f3582l, "BSPStatEx", th4);
            str3 = "unknown";
        }
        C3086a.m4969c(this.f139756f, C3087b.f3582l, "BSPDone-" + str3);
        if (!TextUtils.isEmpty(str5)) {
            return str5;
        }
        C3086a.m4969c(this.f139756f, C3087b.f3582l, "BSPEmpty");
        return f139750k;
    }

    /* renamed from: e */
    public final String m155707e(String str, String str2, PackageInfo packageInfo) {
        String str3 = packageInfo != null ? packageInfo.versionName : "";
        C37848d.m155694i(C32376a.f125344x, "pay bind or scheme");
        C3086a.m4970d(this.f139756f, C3087b.f3582l, C3087b.f3571b0, str2 + "|" + str3);
        Activity activity = this.f139751a;
        C37307a c37307a = this.f139756f;
        C3086a.m4968b(activity, c37307a, str, c37307a.f137784d);
        return m155711m(str, str2);
    }

    /* renamed from: j */
    public final void m155710j(C37855k.c cVar) throws InterruptedException {
        PackageInfo packageInfo;
        if (cVar == null || (packageInfo = cVar.f139790a) == null) {
            return;
        }
        String str = packageInfo.packageName;
        Intent intent = new Intent();
        intent.setClassName(str, "com.alipay.android.app.TransProcessPayActivity");
        try {
            this.f139751a.startActivity(intent);
        } catch (Throwable th2) {
            C3086a.m4971e(this.f139756f, C3087b.f3582l, C3087b.f3577h0, th2);
        }
        Thread.sleep(200L);
    }

    /* renamed from: m */
    public final String m155711m(String str, String str2) {
        JSONObject jSONObject;
        String str3;
        CountDownLatch countDownLatch = new CountDownLatch(1);
        String strM155758d = C37855k.m155758d(32);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        C3086a.m4970d(this.f139756f, C3087b.f3582l, "BSAStart", strM155758d + "|" + jElapsedRealtime);
        C37307a.a.m153501d(this.f139756f, strM155758d);
        APayEntranceActivity.f9643g.put(strM155758d, new b(countDownLatch));
        try {
            HashMap<String, String> mapM153483f = C37307a.m153483f(this.f139756f);
            mapM153483f.put("ts_intent", String.valueOf(jElapsedRealtime));
            jSONObject = new JSONObject((Map) mapM153483f);
        } catch (Throwable th2) {
            try {
                C3086a.m4971e(this.f139756f, C3087b.f3582l, "BSALocEx", th2);
                jSONObject = null;
            } catch (InterruptedException e11) {
                C3086a.m4971e(this.f139756f, C3087b.f3582l, "BSAWaiting", e11);
                EnumC4499c enumC4499c = EnumC4499c.PAY_WAITTING;
                return C2854b.m3128b(enumC4499c.m12026b(), enumC4499c.m12023a(), "");
            } catch (Throwable th3) {
                C3086a.m4971e(this.f139756f, C3087b.f3582l, "BSAEx", th3);
                return f139750k;
            }
        }
        Intent intent = new Intent(this.f139751a, (Class<?>) APayEntranceActivity.class);
        intent.putExtra(APayEntranceActivity.f9639c, str);
        intent.putExtra(APayEntranceActivity.f9640d, str2);
        intent.putExtra(APayEntranceActivity.f9641e, strM155758d);
        if (jSONObject != null) {
            intent.putExtra(APayEntranceActivity.f9642f, jSONObject.toString());
        }
        Activity activity = this.f139751a;
        C37307a c37307a = this.f139756f;
        C3086a.m4968b(activity, c37307a, str, c37307a.f137784d);
        this.f139751a.startActivity(intent);
        C32695a.m132948H().m132963f(this.f139756f, this.f139751a.getApplicationContext(), false);
        countDownLatch.await();
        String str4 = this.f139759i;
        try {
            str3 = C37853i.m155726d(this.f139756f, str4).get(C37853i.f139777a);
            if (str3 == null) {
                str3 = "null";
            }
        } catch (Throwable th4) {
            C3086a.m4971e(this.f139756f, C3087b.f3582l, "BSAStatEx", th4);
            str3 = "unknown";
        }
        C3086a.m4969c(this.f139756f, C3087b.f3582l, "BSADone-" + str3);
        if (!TextUtils.isEmpty(str4)) {
            return str4;
        }
        C3086a.m4969c(this.f139756f, C3087b.f3582l, "BSAEmpty");
        return f139750k;
    }

    public C37849e(Activity activity, C37307a c37307a, e eVar) {
        this.f139751a = activity;
        this.f139756f = c37307a;
        this.f139755e = eVar;
        C37848d.m155694i(C32376a.f125344x, C0056b.f130e);
    }
}
