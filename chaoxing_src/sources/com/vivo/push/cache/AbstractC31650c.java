package com.vivo.push.cache;

import android.content.Context;
import android.text.TextUtils;
import com.vivo.push.util.C31779ad;
import com.vivo.push.util.C31781af;
import com.vivo.push.util.C31792k;
import com.vivo.push.util.C31802u;
import com.vivo.push.util.ContextDelegate;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.vivo.push.cache.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AbstractC31650c<T> {

    /* renamed from: a */
    protected static final Object f121377a = new Object();

    /* renamed from: b */
    protected List<T> f121378b = new ArrayList();

    /* renamed from: c */
    protected Context f121379c;

    /* renamed from: d */
    private byte[] f121380d;

    /* renamed from: e */
    private byte[] f121381e;

    /* renamed from: b */
    private String m127744b() {
        return C31781af.m128046b(this.f121379c).mo128037a(mo127737a(), null);
    }

    /* renamed from: d */
    private void m127746d(String str) {
        C31781af.m128046b(this.f121379c).mo128039b(mo127737a(), str);
    }

    /* renamed from: a */
    public abstract String mo127737a();

    /* renamed from: a */
    public abstract List<T> mo127738a(String str);

    /* renamed from: b */
    public abstract String mo127740b(String str) throws Exception;

    /* renamed from: c */
    public final void m127747c() {
        synchronized (f121377a) {
            C31792k.m128103a(mo127737a());
            this.f121378b.clear();
            m127745c(m127744b());
        }
    }

    /* renamed from: d */
    public final void m127748d() {
        synchronized (f121377a) {
            this.f121378b.clear();
            m127746d("");
            C31802u.m128151d("CacheSettings", "clear " + mo127737a() + " strApps");
        }
    }

    /* renamed from: e */
    public final byte[] m127749e() {
        byte[] bArr = this.f121380d;
        return (bArr == null || bArr.length <= 0) ? C31779ad.m128040b().m128043c() : bArr;
    }

    /* renamed from: f */
    public final byte[] m127750f() {
        byte[] bArr = this.f121381e;
        return (bArr == null || bArr.length <= 0) ? C31779ad.m128040b().m128044d() : bArr;
    }

    public AbstractC31650c(Context context) {
        this.f121379c = ContextDelegate.getContext(context);
        C31779ad c31779adM128040b = C31779ad.m128040b();
        c31779adM128040b.m128042a(this.f121379c);
        this.f121380d = c31779adM128040b.m128043c();
        this.f121381e = c31779adM128040b.m128044d();
        m127747c();
    }

    /* renamed from: c */
    private void m127745c(String str) {
        if (TextUtils.isEmpty(str)) {
            C31802u.m128151d("CacheSettings", "ClientManager init " + mo127737a() + " strApps empty.");
            return;
        }
        if (str.length() > 10000) {
            C31802u.m128151d("CacheSettings", "sync " + mo127737a() + " strApps lenght too large");
            m127748d();
            return;
        }
        try {
            C31802u.m128151d("CacheSettings", "ClientManager init " + mo127737a() + " strApps : " + str);
            List<T> listMo127738a = mo127738a(mo127740b(str));
            if (listMo127738a != null) {
                this.f121378b.addAll(listMo127738a);
            }
        } catch (Exception e11) {
            m127748d();
            C31802u.m128151d("CacheSettings", C31802u.m128137a(e11));
        }
    }
}
