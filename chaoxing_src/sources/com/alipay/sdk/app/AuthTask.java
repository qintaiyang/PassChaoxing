package com.alipay.sdk.app;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import com.alipay.sdk.protocol.EnumC4500a;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import p038b2.C2853a;
import p038b2.C2854b;
import p056c2.C3086a;
import p056c2.C3087b;
import p502d2.C32378c;
import p533e2.C32695a;
import p671j2.C35027a;
import p704k2.C35243a;
import p731l2.C37307a;
import p731l2.C37308b;
import p774n2.C37848d;
import p774n2.C37849e;
import p774n2.C37853i;
import p774n2.C37855k;
import p848p2.C38871a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AuthTask {

    /* renamed from: c */
    public static final Object f9647c = C37849e.class;

    /* renamed from: a */
    public Activity f9648a;

    /* renamed from: b */
    public C38871a f9649b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alipay.sdk.app.AuthTask$a */
    public class C4490a implements C37849e.e {
        public C4490a() {
        }

        @Override // p774n2.C37849e.e
        /* renamed from: a */
        public void mo11981a() {
            AuthTask.this.m11977c();
        }

        @Override // p774n2.C37849e.e
        /* renamed from: b */
        public void mo11982b() {
        }
    }

    public synchronized String auth(String str, boolean z11) {
        return innerAuth(new C37307a(this.f9648a, str, "auth"), str, z11);
    }

    public synchronized Map<String, String> authV2(String str, boolean z11) {
        C37307a c37307a;
        c37307a = new C37307a(this.f9648a, str, "authV2");
        return C37853i.m155726d(c37307a, innerAuth(c37307a, str, z11));
    }

    public synchronized String innerAuth(C37307a c37307a, String str, boolean z11) {
        String strM3127a;
        if (z11) {
            try {
                m11980f();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        C37308b.m153502e().m153505b(this.f9648a);
        strM3127a = C2854b.m3127a();
        C2853a.m3125b("");
        try {
            try {
                strM3127a = m11975a(this.f9648a, str, c37307a);
                C3086a.m4970d(c37307a, C3087b.f3582l, C3087b.f3569Z, "" + SystemClock.elapsedRealtime());
                C3086a.m4970d(c37307a, C3087b.f3582l, C3087b.f3570a0, C37853i.m155723a(strM3127a, C37853i.f139777a) + "|" + C37853i.m155723a(strM3127a, C37853i.f139778b));
            } catch (Exception e11) {
                C37848d.m155690e(e11);
            }
            if (!C32695a.m132948H().m132956C()) {
            }
        } finally {
            C3086a.m4970d(c37307a, C3087b.f3582l, C3087b.f3569Z, "" + SystemClock.elapsedRealtime());
            C3086a.m4970d(c37307a, C3087b.f3582l, C3087b.f3570a0, C37853i.m155723a(strM3127a, C37853i.f139777a) + "|" + C37853i.m155723a(strM3127a, C37853i.f139778b));
            if (!C32695a.m132948H().m132956C()) {
                C32695a.m132948H().m132963f(c37307a, this.f9648a, false);
            }
            m11977c();
            C3086a.m4974h(this.f9648a, c37307a, str, c37307a.f137784d);
        }
        return strM3127a;
    }

    /* renamed from: a */
    public final String m11975a(Activity activity, String str, C37307a c37307a) {
        String strM153487b = c37307a.m153487b(str);
        List<C32695a.b> listM132979w = C32695a.m132948H().m132979w();
        if (!C32695a.m132948H().f126264g || listM132979w == null) {
            listM132979w = C2853a.f2835d;
        }
        if (!C37855k.m155734E(c37307a, this.f9648a, listM132979w)) {
            C3086a.m4969c(c37307a, C3087b.f3582l, C3087b.f3587n0);
            return m11978d(activity, strM153487b, c37307a);
        }
        String strM155705c = new C37849e(activity, c37307a, m11979e()).m155705c(strM153487b);
        if (!TextUtils.equals(strM155705c, "failed") && !TextUtils.equals(strM155705c, C37849e.f139750k)) {
            return TextUtils.isEmpty(strM155705c) ? C2854b.m3127a() : strM155705c;
        }
        C3086a.m4969c(c37307a, C3087b.f3582l, C3087b.f3585m0);
        return m11978d(activity, strM153487b, c37307a);
    }

    /* renamed from: c */
    public final void m11977c() {
        C38871a c38871a = this.f9649b;
        if (c38871a != null) {
            c38871a.m158705c();
        }
    }

    /* renamed from: e */
    public final C37849e.e m11979e() {
        return new C4490a();
    }

    /* renamed from: f */
    public final void m11980f() {
        C38871a c38871a = this.f9649b;
        if (c38871a != null) {
            c38871a.m158710j();
        }
    }

    public AuthTask(Activity activity) {
        this.f9648a = activity;
        C37308b.m153502e().m153505b(this.f9648a);
        this.f9649b = new C38871a(activity, C38871a.f141738k);
    }

    /* renamed from: b */
    public final String m11976b(C37307a c37307a, C35243a c35243a) {
        String[] strArrM140253g = c35243a.m140253g();
        Bundle bundle = new Bundle();
        bundle.putString("url", strArrM140253g[0]);
        Intent intent = new Intent(this.f9648a, (Class<?>) H5AuthActivity.class);
        intent.putExtras(bundle);
        C37307a.a.m153500c(c37307a, intent);
        this.f9648a.startActivity(intent);
        Object obj = f9647c;
        synchronized (obj) {
            try {
                obj.wait();
            } catch (InterruptedException unused) {
                return C2854b.m3127a();
            }
        }
        String strM3133g = C2854b.m3133g();
        if (TextUtils.isEmpty(strM3133g)) {
            return C2854b.m3127a();
        }
        return strM3133g;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0075  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String m11978d(Activity activity, String str, C37307a c37307a) {
        m11980f();
        EnumC4499c enumC4499cM12022b = null;
        try {
            try {
                List<C35243a> listM140247b = C35243a.m140247b(new C35027a().mo136831b(c37307a, activity, str).m136815c().optJSONObject(C32378c.f125360c).optJSONObject(C32378c.f125361d));
                m11977c();
                for (int i11 = 0; i11 < listM140247b.size(); i11++) {
                    if (listM140247b.get(i11).m140251a() == EnumC4500a.WapPay) {
                        String strM11976b = m11976b(c37307a, listM140247b.get(i11));
                        m11977c();
                        return strM11976b;
                    }
                }
                m11977c();
            } catch (Throwable th2) {
                m11977c();
                throw th2;
            }
        } catch (IOException e11) {
            enumC4499cM12022b = EnumC4499c.m12022b(EnumC4499c.NETWORK_ERROR.m12026b());
            C3086a.m4973g(c37307a, C3087b.f3580k, e11);
            m11977c();
            if (enumC4499cM12022b == null) {
            }
            return C2854b.m3128b(enumC4499cM12022b.m12026b(), enumC4499cM12022b.m12023a(), "");
        } catch (Throwable th3) {
            C3086a.m4971e(c37307a, C3087b.f3582l, C3087b.f3545G, th3);
            m11977c();
            if (enumC4499cM12022b == null) {
            }
            return C2854b.m3128b(enumC4499cM12022b.m12026b(), enumC4499cM12022b.m12023a(), "");
        }
        if (enumC4499cM12022b == null) {
            enumC4499cM12022b = EnumC4499c.m12022b(EnumC4499c.FAILED.m12026b());
        }
        return C2854b.m3128b(enumC4499cM12022b.m12026b(), enumC4499cM12022b.m12023a(), "");
    }
}
