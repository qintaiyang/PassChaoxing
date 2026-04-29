package com.vivo.push;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseArray;
import com.chaoxing.mobile.group.p230ui.C15894k2;
import com.chaoxing.ocr.p261ui.camera.C23470c;
import com.vivo.push.p481b.C31620a;
import com.vivo.push.p481b.C31621b;
import com.vivo.push.p481b.C31622c;
import com.vivo.push.p481b.C31626g;
import com.vivo.push.p481b.C31633n;
import com.vivo.push.p481b.C31645z;
import com.vivo.push.p486f.AbstractC31673aa;
import com.vivo.push.restructure.C31723a;
import com.vivo.push.sdk.PushMessageCallback;
import com.vivo.push.util.C31776aa;
import com.vivo.push.util.C31779ad;
import com.vivo.push.util.C31782ag;
import com.vivo.push.util.C31802u;
import com.vivo.push.util.ContextDelegate;
import com.vivo.push.util.VivoPushException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.vivo.push.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31715m {

    /* renamed from: a */
    private static volatile C31715m f121479a;

    /* renamed from: h */
    private Context f121486h;

    /* renamed from: j */
    private String f121488j;

    /* renamed from: m */
    private Boolean f121491m;

    /* renamed from: n */
    private Long f121492n;

    /* renamed from: o */
    private boolean f121493o;

    /* renamed from: q */
    private int f121495q;

    /* renamed from: b */
    private long f121480b = -1;

    /* renamed from: c */
    private long f121481c = -1;

    /* renamed from: d */
    private long f121482d = -1;

    /* renamed from: e */
    private long f121483e = -1;

    /* renamed from: f */
    private long f121484f = -1;

    /* renamed from: g */
    private long f121485g = -1;

    /* renamed from: i */
    private boolean f121487i = true;

    /* renamed from: k */
    private SparseArray<a> f121489k = new SparseArray<>();

    /* renamed from: l */
    private int f121490l = 0;

    /* renamed from: p */
    private IPushClientFactory f121494p = new C31714l();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.vivo.push.m$a */
    public static class a {

        /* renamed from: a */
        private IPushActionListener f121496a;

        /* renamed from: b */
        private C31622c f121497b;

        /* renamed from: c */
        private IPushActionListener f121498c;

        /* renamed from: d */
        private Runnable f121499d;

        /* renamed from: e */
        private Object[] f121500e;

        /* renamed from: a */
        public final void m127895a(int i11, Object... objArr) {
            this.f121500e = objArr;
            IPushActionListener iPushActionListener = this.f121498c;
            if (iPushActionListener != null) {
                iPushActionListener.onStateChanged(i11);
            }
            IPushActionListener iPushActionListener2 = this.f121496a;
            if (iPushActionListener2 != null) {
                iPushActionListener2.onStateChanged(i11);
            }
        }

        /* renamed from: b */
        public final Object[] m127898b() {
            return this.f121500e;
        }

        public a(C31622c c31622c, IPushActionListener iPushActionListener) {
            this.f121497b = c31622c;
            this.f121496a = iPushActionListener;
        }

        /* renamed from: a */
        public final void m127897a(Runnable runnable) {
            this.f121499d = runnable;
        }

        /* renamed from: a */
        public final void m127894a() {
            Runnable runnable = this.f121499d;
            if (runnable == null) {
                C31802u.m128134a("PushClientManager", "task is null");
            } else {
                runnable.run();
            }
        }

        /* renamed from: a */
        public final void m127896a(IPushActionListener iPushActionListener) {
            this.f121498c = iPushActionListener;
        }
    }

    /* renamed from: c */
    public static List<String> m127867c() {
        String strMo127966g = C31723a.m127910a().m127915e().mo127966g();
        ArrayList arrayList = new ArrayList();
        try {
            if (!TextUtils.isEmpty(strMo127966g)) {
                Iterator itKeys = new JSONObject(strMo127966g).keys();
                while (itKeys.hasNext()) {
                    arrayList.add(itKeys.next());
                }
            }
            return arrayList;
        } catch (JSONException unused) {
            C31723a.m127910a().m127915e().mo127967h();
            arrayList.clear();
            C31802u.m128151d("PushClientManager", "getTags error");
            return arrayList;
        }
    }

    /* renamed from: e */
    public final void m127887e() {
        this.f121488j = null;
        C31723a.m127910a().m127915e().mo127969j();
    }

    /* renamed from: a */
    public static synchronized C31715m m127857a() {
        try {
            if (f121479a == null) {
                f121479a = new C31715m();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f121479a;
    }

    /* renamed from: l */
    private boolean m127869l() {
        if (this.f121491m == null) {
            this.f121491m = Boolean.valueOf(m127893k() >= 1230 && C31782ag.m128065d(this.f121486h));
        }
        return this.f121491m.booleanValue();
    }

    /* renamed from: b */
    public final void m127880b() throws PackageManager.NameNotFoundException, VivoPushException {
        Context context = this.f121486h;
        if (context != null) {
            C31782ag.m128061b(context);
        }
    }

    /* renamed from: d */
    public final boolean m127886d() {
        if (this.f121486h == null) {
            C31802u.m128151d("PushClientManager", "support:context is null");
            return false;
        }
        Boolean boolValueOf = Boolean.valueOf(m127869l());
        this.f121491m = boolValueOf;
        return boolValueOf.booleanValue();
    }

    /* renamed from: f */
    public final boolean m127888f() {
        return this.f121493o;
    }

    /* renamed from: g */
    public final boolean m127889g() {
        return this.f121487i;
    }

    /* renamed from: h */
    public final Context m127890h() {
        return this.f121486h;
    }

    /* renamed from: i */
    public final String m127891i() {
        return this.f121488j;
    }

    /* renamed from: j */
    public final int m127892j() {
        return this.f121495q;
    }

    /* renamed from: k */
    public final long m127893k() {
        Context context = this.f121486h;
        if (context == null) {
            return -1L;
        }
        if (this.f121492n == null) {
            this.f121492n = Long.valueOf(C31782ag.m128048a(context));
        }
        return this.f121492n.longValue();
    }

    private C31715m() {
    }

    /* renamed from: b */
    public static void m127866b(List<String> list) {
        JSONObject jSONObject;
        try {
            if (list.size() <= 0) {
                return;
            }
            String strMo127966g = C31723a.m127910a().m127915e().mo127966g();
            if (TextUtils.isEmpty(strMo127966g)) {
                jSONObject = new JSONObject();
            } else {
                jSONObject = new JSONObject(strMo127966g);
            }
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                jSONObject.remove(it.next());
            }
            String string = jSONObject.toString();
            if (TextUtils.isEmpty(string)) {
                C31723a.m127910a().m127915e().mo127967h();
            } else {
                C31723a.m127910a().m127915e().mo127962d(string);
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
            C31723a.m127910a().m127915e().mo127967h();
        }
    }

    /* renamed from: a */
    public final synchronized void m127871a(Context context) {
        if (this.f121486h == null) {
            this.f121486h = ContextDelegate.getContext(context);
            this.f121493o = C31776aa.m128029c(context, context.getPackageName());
            C31779ad.m128040b().m128042a(this.f121486h);
            m127873a(new C31626g());
            this.f121488j = C31723a.m127910a().m127915e().mo127968i();
        }
    }

    /* renamed from: c */
    public final void m127885c(List<String> list) {
        if (list.contains(this.f121488j)) {
            m127887e();
        }
    }

    /* renamed from: a */
    public static void m127861a(List<String> list) {
        JSONObject jSONObject;
        try {
            if (list.size() <= 0) {
                return;
            }
            String strMo127966g = C31723a.m127910a().m127915e().mo127966g();
            if (TextUtils.isEmpty(strMo127966g)) {
                jSONObject = new JSONObject();
            } else {
                jSONObject = new JSONObject(strMo127966g);
            }
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                jSONObject.put(it.next(), System.currentTimeMillis());
            }
            String string = jSONObject.toString();
            if (TextUtils.isEmpty(string)) {
                C31723a.m127910a().m127915e().mo127967h();
            } else {
                C31723a.m127910a().m127915e().mo127962d(string);
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
            C31723a.m127910a().m127915e().mo127967h();
        }
    }

    /* renamed from: c */
    public final void m127884c(IPushActionListener iPushActionListener, String str, String str2) {
        m127859a(iPushActionListener, str, str2, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m127868c(String str) {
        C31766t.m128010a(new RunnableC31722r(this, str));
    }

    /* renamed from: b */
    public final void m127881b(IPushActionListener iPushActionListener, String str, String str2) {
        m127859a(iPushActionListener, str, str2, 11);
    }

    /* renamed from: b */
    public final void m127882b(String str, String str2, String str3, IPushActionListener iPushActionListener) {
        if (this.f121486h == null) {
            if (iPushActionListener != null) {
                iPushActionListener.onStateChanged(102);
                return;
            }
            return;
        }
        if (TextUtils.isEmpty(this.f121488j)) {
            if (iPushActionListener != null) {
                iPushActionListener.onStateChanged(0);
                return;
            }
            return;
        }
        if (TextUtils.isEmpty(str)) {
            if (iPushActionListener != null) {
                iPushActionListener.onStateChanged(C15894k2.f56338h);
                return;
            }
            return;
        }
        if (str.length() > 70) {
            if (iPushActionListener != null) {
                iPushActionListener.onStateChanged(C15894k2.f56339i);
                return;
            }
            return;
        }
        if (!m127862a(this.f121483e)) {
            if (iPushActionListener != null) {
                iPushActionListener.onStateChanged(1002);
                return;
            }
            return;
        }
        if (this.f121493o) {
            if (!m127869l()) {
                if (iPushActionListener != null) {
                    iPushActionListener.onStateChanged(101);
                    return;
                }
                return;
            } else if (TextUtils.isEmpty(C31723a.m127910a().m127918h().mo127852b())) {
                if (iPushActionListener != null) {
                    iPushActionListener.onStateChanged(C15894k2.f56337g);
                    return;
                }
                return;
            }
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        C31620a c31620a = new C31620a(false, this.f121486h.getPackageName(), arrayList);
        c31620a.m127678b(100);
        c31620a.m127680c(str2);
        c31620a.m127682d(str3);
        this.f121483e = SystemClock.elapsedRealtime();
        String strM127858a = m127858a(new a(c31620a, iPushActionListener));
        c31620a.m127679b(strM127858a);
        m127873a(c31620a);
        m127868c(strM127858a);
    }

    /* renamed from: a */
    public final void m127879a(boolean z11) {
        this.f121487i = z11;
    }

    /* renamed from: a */
    public final void m127872a(IPushActionListener iPushActionListener, String str, String str2) {
        if (this.f121486h == null) {
            if (iPushActionListener != null) {
                iPushActionListener.onStateChanged(102);
                return;
            }
            return;
        }
        if (m127863a(str, str2)) {
            if (iPushActionListener != null) {
                iPushActionListener.onStateChanged(10001);
                return;
            }
            return;
        }
        C31723a.m127910a().m127918h().mo127852b();
        if (!m127862a(this.f121480b)) {
            if (iPushActionListener != null) {
                iPushActionListener.onStateChanged(1002);
                return;
            }
            return;
        }
        this.f121480b = SystemClock.elapsedRealtime();
        String packageName = this.f121486h.getPackageName();
        a aVarM127856a = null;
        if (this.f121486h != null) {
            C31621b c31621b = new C31621b(true, packageName);
            c31621b.m127683e();
            c31621b.m127680c(str);
            c31621b.m127682d(str2);
            c31621b.m127678b(100);
            if (!this.f121493o || m127869l()) {
                aVarM127856a = m127856a(c31621b, iPushActionListener);
            } else if (iPushActionListener != null) {
                iPushActionListener.onStateChanged(101);
            }
        } else if (iPushActionListener != null) {
            iPushActionListener.onStateChanged(102);
        }
        if (aVarM127856a == null) {
            return;
        }
        aVarM127856a.m127896a(new C31718n(this, aVarM127856a, str, str2));
        aVarM127856a.m127894a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public synchronized a m127865b(String str) {
        if (str != null) {
            try {
                int i11 = Integer.parseInt(str);
                a aVar = this.f121489k.get(i11);
                this.f121489k.delete(i11);
                return aVar;
            } catch (Exception unused) {
            }
        }
        return null;
    }

    /* renamed from: a */
    private a m127856a(C31621b c31621b, IPushActionListener iPushActionListener) {
        a aVar = new a(c31621b, iPushActionListener);
        String strM127858a = m127858a(aVar);
        c31621b.m127679b(strM127858a);
        aVar.m127897a(new RunnableC31719o(this, c31621b, strM127858a));
        return aVar;
    }

    /* renamed from: b */
    public final void m127883b(ArrayList<String> arrayList, String str, String str2, IPushActionListener iPushActionListener) {
        if (this.f121486h == null) {
            if (iPushActionListener != null) {
                iPushActionListener.onStateChanged(102);
                return;
            }
            return;
        }
        if (!m127862a(this.f121485g)) {
            if (iPushActionListener != null) {
                iPushActionListener.onStateChanged(1002);
                return;
            }
            return;
        }
        this.f121485g = SystemClock.elapsedRealtime();
        if (arrayList.size() < 0) {
            if (iPushActionListener != null) {
                iPushActionListener.onStateChanged(20002);
                return;
            }
            return;
        }
        Iterator<String> it = arrayList.iterator();
        while (it.hasNext()) {
            if (it.next().length() > 70) {
                if (iPushActionListener != null) {
                    iPushActionListener.onStateChanged(20003);
                    return;
                }
                return;
            }
        }
        if (this.f121493o) {
            if (!m127869l()) {
                if (iPushActionListener != null) {
                    iPushActionListener.onStateChanged(101);
                    return;
                }
                return;
            } else if (TextUtils.isEmpty(C31723a.m127910a().m127918h().mo127852b())) {
                if (iPushActionListener != null) {
                    iPushActionListener.onStateChanged(20001);
                    return;
                }
                return;
            }
        }
        C31645z c31645z = new C31645z(false, this.f121486h.getPackageName(), arrayList);
        c31645z.m127678b(500);
        c31645z.m127680c(str);
        c31645z.m127682d(str2);
        String strM127858a = m127858a(new a(c31645z, iPushActionListener));
        c31645z.m127679b(strM127858a);
        m127873a(c31645z);
        m127868c(strM127858a);
    }

    /* renamed from: a */
    private void m127859a(IPushActionListener iPushActionListener, String str, String str2, int i11) {
        if (this.f121486h == null) {
            if (iPushActionListener != null) {
                iPushActionListener.onStateChanged(102);
            }
        } else if (m127863a(str, str2)) {
            if (iPushActionListener != null) {
                iPushActionListener.onStateChanged(10001);
            }
        } else {
            if (m127862a(this.f121481c)) {
                this.f121481c = SystemClock.elapsedRealtime();
                a aVarM127855a = m127855a(iPushActionListener, this.f121486h.getPackageName(), str, str2, i11);
                if (aVarM127855a == null) {
                    return;
                }
                aVarM127855a.m127896a(new C31720p(this));
                aVarM127855a.m127894a();
                return;
            }
            if (iPushActionListener != null) {
                iPushActionListener.onStateChanged(1002);
            }
        }
    }

    /* renamed from: a */
    private a m127855a(IPushActionListener iPushActionListener, String str, String str2, String str3, int i11) {
        if (this.f121486h == null) {
            if (iPushActionListener != null) {
                iPushActionListener.onStateChanged(102);
            }
            return null;
        }
        C31621b c31621b = new C31621b(false, str);
        c31621b.m127680c(str2);
        c31621b.m127682d(str3);
        if (i11 > 0) {
            c31621b.m127676a(i11);
        }
        c31621b.m127683e();
        c31621b.m127678b(100);
        if (this.f121493o) {
            if (!m127869l()) {
                if (iPushActionListener != null) {
                    iPushActionListener.onStateChanged(101);
                }
                return null;
            }
            a aVar = new a(c31621b, iPushActionListener);
            String strM127858a = m127858a(aVar);
            c31621b.m127679b(strM127858a);
            aVar.m127897a(new RunnableC31721q(this, c31621b, strM127858a));
            return aVar;
        }
        if (c31621b.m127677a(this.f121486h) == 2) {
            return m127856a(c31621b, iPushActionListener);
        }
        return m127856a(c31621b, iPushActionListener);
    }

    /* renamed from: a */
    public final void m127876a(String str, int i11, Object... objArr) {
        a aVarM127865b = m127865b(str);
        if (aVarM127865b != null) {
            aVarM127865b.m127895a(i11, objArr);
        } else {
            C31802u.m128151d("PushClientManager", "notifyApp token is null");
        }
    }

    /* renamed from: a */
    public final void m127877a(String str, String str2, String str3, IPushActionListener iPushActionListener) {
        if (this.f121486h == null) {
            if (iPushActionListener != null) {
                iPushActionListener.onStateChanged(102);
                return;
            }
            return;
        }
        if (!TextUtils.isEmpty(this.f121488j) && this.f121488j.equals(str)) {
            if (iPushActionListener != null) {
                iPushActionListener.onStateChanged(0);
                return;
            }
            return;
        }
        if (TextUtils.isEmpty(str)) {
            if (iPushActionListener != null) {
                iPushActionListener.onStateChanged(C15894k2.f56338h);
                return;
            }
            return;
        }
        if (str.length() > 70) {
            if (iPushActionListener != null) {
                iPushActionListener.onStateChanged(C15894k2.f56339i);
                return;
            }
            return;
        }
        if (!m127862a(this.f121482d)) {
            if (iPushActionListener != null) {
                iPushActionListener.onStateChanged(1002);
                return;
            }
            return;
        }
        if (this.f121493o) {
            if (!m127869l()) {
                if (iPushActionListener != null) {
                    iPushActionListener.onStateChanged(101);
                    return;
                }
                return;
            } else if (TextUtils.isEmpty(C31723a.m127910a().m127918h().mo127852b())) {
                if (iPushActionListener != null) {
                    iPushActionListener.onStateChanged(C15894k2.f56337g);
                    return;
                }
                return;
            }
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        C31620a c31620a = new C31620a(true, this.f121486h.getPackageName(), arrayList);
        c31620a.m127678b(100);
        c31620a.m127680c(str2);
        c31620a.m127682d(str3);
        this.f121482d = SystemClock.elapsedRealtime();
        String strM127858a = m127858a(new a(c31620a, iPushActionListener));
        c31620a.m127679b(strM127858a);
        m127873a(c31620a);
        m127868c(strM127858a);
    }

    /* renamed from: a */
    private static boolean m127862a(long j11) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        return j11 == -1 || jElapsedRealtime <= j11 || jElapsedRealtime >= j11 + C23470c.f86893b;
    }

    /* renamed from: a */
    private static boolean m127863a(String str, String str2) {
        return TextUtils.isEmpty(str) || TextUtils.isEmpty(str2);
    }

    /* renamed from: a */
    public final void m127874a(String str) {
        this.f121488j = str;
        C31723a.m127910a().m127915e().mo127964e(str);
    }

    /* renamed from: a */
    public final void m127875a(String str, int i11) {
        a aVarM127865b = m127865b(str);
        if (aVarM127865b != null) {
            aVarM127865b.m127895a(i11, new Object[0]);
        } else {
            C31802u.m128151d("PushClientManager", "notifyStatusChanged token is null");
        }
    }

    /* renamed from: a */
    private synchronized String m127858a(a aVar) {
        int i11;
        this.f121489k.put(this.f121490l, aVar);
        i11 = this.f121490l;
        this.f121490l = i11 + 1;
        return Integer.toString(i11);
    }

    /* renamed from: a */
    public final void m127878a(ArrayList<String> arrayList, String str, String str2, IPushActionListener iPushActionListener) {
        if (this.f121486h == null) {
            if (iPushActionListener != null) {
                iPushActionListener.onStateChanged(102);
                return;
            }
            return;
        }
        if (!m127862a(this.f121484f)) {
            if (iPushActionListener != null) {
                iPushActionListener.onStateChanged(1002);
                return;
            }
            return;
        }
        this.f121484f = SystemClock.elapsedRealtime();
        if (arrayList.size() < 0) {
            if (iPushActionListener != null) {
                iPushActionListener.onStateChanged(20002);
                return;
            }
            return;
        }
        if (arrayList.size() + m127867c().size() > 500) {
            if (iPushActionListener != null) {
                iPushActionListener.onStateChanged(20004);
                return;
            }
            return;
        }
        Iterator<String> it = arrayList.iterator();
        while (it.hasNext()) {
            if (it.next().length() > 70) {
                if (iPushActionListener != null) {
                    iPushActionListener.onStateChanged(20003);
                    return;
                }
                return;
            }
        }
        if (this.f121493o) {
            if (!m127869l()) {
                if (iPushActionListener != null) {
                    iPushActionListener.onStateChanged(101);
                    return;
                }
                return;
            } else if (TextUtils.isEmpty(C31723a.m127910a().m127918h().mo127852b())) {
                if (iPushActionListener != null) {
                    iPushActionListener.onStateChanged(20001);
                    return;
                }
                return;
            }
        }
        C31645z c31645z = new C31645z(true, this.f121486h.getPackageName(), arrayList);
        c31645z.m127678b(500);
        c31645z.m127680c(str);
        c31645z.m127682d(str2);
        String strM127858a = m127858a(new a(c31645z, iPushActionListener));
        c31645z.m127679b(strM127858a);
        m127873a(c31645z);
        m127868c(strM127858a);
    }

    /* renamed from: a */
    public final int m127870a(Intent intent, PushMessageCallback pushMessageCallback) {
        AbstractC31808v abstractC31808vCreateReceiverCommand = this.f121494p.createReceiverCommand(intent);
        Context context = m127857a().f121486h;
        if (abstractC31808vCreateReceiverCommand == null) {
            C31802u.m128134a("PushClientManager", "sendCommand, null command!");
            if (context == null) {
                return 2805;
            }
            C31802u.m128150c(context, "[执行指令失败]指令空！");
            return 2805;
        }
        AbstractC31673aa abstractC31673aaCreateReceiveTask = this.f121494p.createReceiveTask(abstractC31808vCreateReceiverCommand);
        if (abstractC31673aaCreateReceiveTask == null) {
            C31802u.m128134a("PushClientManager", "sendCommand, null command task! pushCommand = ".concat(String.valueOf(abstractC31808vCreateReceiverCommand)));
            if (context == null) {
                return 2806;
            }
            C31802u.m128150c(context, "[执行指令失败]指令" + abstractC31808vCreateReceiverCommand + "任务空！");
            return 2806;
        }
        if (context != null && !(abstractC31808vCreateReceiverCommand instanceof C31633n)) {
            C31802u.m128139a(context, "[接收指令]".concat(String.valueOf(abstractC31808vCreateReceiverCommand)));
        }
        abstractC31673aaCreateReceiveTask.m127796a(pushMessageCallback);
        abstractC31673aaCreateReceiveTask.run();
        return abstractC31673aaCreateReceiveTask.m127799c();
    }

    /* renamed from: a */
    public final void m127873a(AbstractC31808v abstractC31808v) {
        Context context = m127857a().f121486h;
        if (abstractC31808v == null) {
            C31802u.m128134a("PushClientManager", "sendCommand, null command!");
            if (context != null) {
                C31802u.m128150c(context, "[执行指令失败]指令空！");
                return;
            }
            return;
        }
        AbstractRunnableC31762s abstractRunnableC31762sCreateTask = this.f121494p.createTask(abstractC31808v);
        if (abstractRunnableC31762sCreateTask == null) {
            C31802u.m128134a("PushClientManager", "sendCommand, null command task! pushCommand = ".concat(String.valueOf(abstractC31808v)));
            if (context != null) {
                C31802u.m128150c(context, "[执行指令失败]指令" + abstractC31808v + "任务空！");
                return;
            }
            return;
        }
        C31802u.m128151d("PushClientManager", "client--sendCommand, command = ".concat(String.valueOf(abstractC31808v)));
        C31766t.m128009a(abstractRunnableC31762sCreateTask);
    }
}
