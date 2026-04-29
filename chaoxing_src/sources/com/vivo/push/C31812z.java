package com.vivo.push;

import android.text.TextUtils;
import com.baidu.mapapi.UIMsg;
import com.vivo.push.p482c.C31647a;
import com.vivo.push.restructure.C31723a;
import com.vivo.push.restructure.p490b.InterfaceC31741a;
import com.vivo.push.util.C31802u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.vivo.push.z */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31812z implements InterfaceC31713k {

    /* renamed from: a */
    private C31811y f121702a = new C31811y();

    /* renamed from: b */
    private C31811y f121703b = new C31811y();

    /* renamed from: c */
    private C31647a f121704c;

    /* renamed from: d */
    private volatile String f121705d;

    /* renamed from: e */
    private InterfaceC31741a f121706e;

    /* renamed from: d */
    private void m128175d(String str) {
        this.f121705d = str;
        this.f121706e.mo127960c(this.f121705d);
    }

    @Override // com.vivo.push.InterfaceC31713k
    /* renamed from: b */
    public final String mo127852b() throws Throwable {
        if (!TextUtils.isEmpty(this.f121705d)) {
            return this.f121705d;
        }
        String strM128174d = m128174d();
        if (TextUtils.isEmpty(strM128174d)) {
            strM128174d = this.f121706e.mo127965f();
            C31766t.m128012c(new RunnableC31617aa(this, strM128174d));
        }
        this.f121705d = strM128174d;
        C31802u.m128151d("SubscribeImpl", "getRegidByCoreSdk code = ".concat(String.valueOf(strM128174d)));
        return strM128174d;
    }

    @Override // com.vivo.push.InterfaceC31713k
    /* renamed from: c */
    public final void mo127854c(String str) {
        m128175d(str);
    }

    /* renamed from: c */
    private int m128173c() throws Throwable {
        if (!this.f121704c.m127735d()) {
            return UIMsg.m_AppUI.MSG_MAP_OFFLINE;
        }
        if (this.f121703b.m128171a()) {
            C31802u.m128151d("SubscribeImpl", "isAppSubscribe 两秒内重复调用  ");
            return 1002;
        }
        int i11 = 1;
        try {
            String strMo127774a = new C31667e(1, C31723a.m127910a().m127912b().getPackageName(), "", "", C31723a.m127910a().m127915e().mo127965f()).mo127774a();
            C31802u.m128151d("SubscribeImpl", "isAppSubscribe parameter = ".concat(String.valueOf(strMo127774a)));
            String strM127730a = C31647a.m127730a(C31723a.m127910a().m127912b(), strMo127774a);
            C31802u.m128151d("SubscribeImpl", "isAppSubscribe isSubscribe = ".concat(String.valueOf(strM127730a)));
            if (!TextUtils.isEmpty(strM127730a)) {
                i11 = 1 ^ (Boolean.parseBoolean(C31708g.f121461a.mo127777a(strM127730a).m127831b()) ? 1 : 0);
            }
        } catch (Exception e11) {
            C31802u.m128135a("SubscribeImpl", "isAppSubscribe", e11);
        }
        C31802u.m128151d("SubscribeImpl", "isAppSubscribe code = ".concat(String.valueOf(i11)));
        return i11;
    }

    @Override // com.vivo.push.InterfaceC31713k
    /* renamed from: a */
    public final void mo127849a(IPushActionListener iPushActionListener, String str, String str2) {
        if (this.f121704c.m127734c() || iPushActionListener == null) {
            C31715m.m127857a().m127881b(iPushActionListener, str, str2);
        } else {
            iPushActionListener.onStateChanged(UIMsg.m_AppUI.MSG_MAP_PAOPAO);
        }
    }

    public C31812z(C31647a c31647a, InterfaceC31741a interfaceC31741a) {
        this.f121704c = c31647a;
        this.f121706e = interfaceC31741a;
    }

    /* renamed from: d */
    private String m128174d() throws Throwable {
        String strM127831b = "";
        if (!this.f121704c.m127735d()) {
            C31802u.m128151d("SubscribeImpl", "getRegidByCoreSdk 系统不支持查询regid  ");
            return "";
        }
        if (this.f121702a.m128171a()) {
            C31802u.m128151d("SubscribeImpl", "getRegidByCoreSdk 两秒内重复调用  ");
            return "";
        }
        try {
            String strMo127774a = new C31667e(2, C31723a.m127910a().m127912b().getPackageName(), "", "", C31723a.m127910a().m127915e().mo127965f()).mo127774a();
            C31802u.m128151d("SubscribeImpl", "getRegidByCoreSdk parameter = ".concat(String.valueOf(strMo127774a)));
            String strM127730a = C31647a.m127730a(C31723a.m127910a().m127912b(), strMo127774a);
            C31802u.m128151d("SubscribeImpl", "getRegidByCoreSdk isSubscribe = ".concat(String.valueOf(strM127730a)));
            if (!TextUtils.isEmpty(strM127730a)) {
                strM127831b = C31708g.f121461a.mo127777a(strM127730a).m127831b();
            }
        } catch (Exception e11) {
            C31802u.m128135a("SubscribeImpl", "getRegidByCoreSdk", e11);
        }
        C31802u.m128151d("SubscribeImpl", "getRegidByCoreSdk code = ".concat(String.valueOf(strM127831b)));
        return strM127831b;
    }

    @Override // com.vivo.push.InterfaceC31713k
    /* renamed from: a */
    public final int mo127848a() {
        return m128173c();
    }

    @Override // com.vivo.push.InterfaceC31713k
    /* renamed from: a */
    public final void mo127851a(String str, String str2, String str3) {
        m128175d(str);
        this.f121706e.mo127956a(str2);
        this.f121706e.mo127958b(str3);
    }

    @Override // com.vivo.push.InterfaceC31713k
    /* renamed from: a */
    public final void mo127850a(String str) {
        m128175d(str);
        this.f121706e.mo127961d();
        this.f121706e.mo127957b();
    }

    @Override // com.vivo.push.InterfaceC31713k
    /* renamed from: b */
    public final void mo127853b(String str) {
        m128175d(str);
        C31715m.m127857a().m127887e();
        this.f121706e.mo127967h();
        this.f121706e.mo127961d();
        this.f121706e.mo127957b();
    }
}
