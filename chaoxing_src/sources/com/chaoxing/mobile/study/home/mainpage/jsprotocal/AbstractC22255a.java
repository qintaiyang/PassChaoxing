package com.chaoxing.mobile.study.home.mainpage.jsprotocal;

import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;
import android.webkit.WebView;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.study.home.mainpage.jsprotocal.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public abstract class AbstractC22255a implements InterfaceC23018e {

    /* renamed from: f */
    public static final int f82003f = 256;

    /* renamed from: a */
    public Activity f82004a;

    /* renamed from: b */
    public String f82005b = "";

    /* renamed from: c */
    public ArrayList<String> f82006c = new ArrayList<>();

    /* renamed from: d */
    public List<Integer> f82007d = new ArrayList();

    /* renamed from: e */
    public WebView f82008e;

    /* renamed from: c */
    public boolean m88547c() {
        return true;
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void destory() {
        this.f82004a = null;
        this.f82008e = null;
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public abstract void execute(String value);

    /* renamed from: k */
    public void m88555k(String name, String jsonStr) {
        String str = String.format("jsBridge.trigger('%s', %s)", name, jsonStr);
        if (this.f82008e != null) {
            C6335d.m22919d().mo22952m(name);
            m88548d(str);
        }
    }

    /* renamed from: l */
    public void m88556l(String name) {
        m88548d(String.format("jsBridge.trigger('%s')", name));
    }

    /* renamed from: d */
    public void m88548d(String jsCode) {
        WebView webView = this.f82008e;
        if (webView != null) {
            webView.evaluateJavascript("javascript:" + jsCode, null);
        }
    }

    /* renamed from: e */
    public int m88549e(String requestActivity) {
        Iterator<String> it = this.f82006c.iterator();
        while (it.hasNext()) {
            if (requestActivity.equals(it.next())) {
                return 257;
            }
        }
        this.f82006c.add(requestActivity);
        return this.f82006c.size();
    }

    /* renamed from: f */
    public String m88550f() {
        return this.f82005b;
    }

    /* renamed from: g */
    public boolean m88551g(int requestCode, int resultCode, Intent data) {
        Iterator<Integer> it = this.f82007d.iterator();
        while (it.hasNext()) {
            if (it.next().intValue() == requestCode) {
                it.remove();
                mo88545a(requestCode, resultCode, data);
                return true;
            }
        }
        return false;
    }

    /* renamed from: m */
    public void m88557m(String mProtocalName) {
        this.f82005b = mProtocalName;
    }

    public AbstractC22255a(Activity activity, WebView vWeb) {
        this.f82004a = activity;
        this.f82008e = vWeb;
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    /* renamed from: b */
    public boolean mo88546b(String protocalName) {
        if (!TextUtils.isEmpty(m88550f()) && !TextUtils.isEmpty(protocalName)) {
            return m88550f().equals(protocalName);
        }
        return false;
    }

    /* renamed from: j */
    public void m88554j(String message) {
        m88555k(m88550f(), message);
    }

    /* renamed from: h */
    public void m88552h() {
    }

    /* renamed from: i */
    public void m88553i() {
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    /* renamed from: a */
    public void mo88545a(int requestCode, int resultCode, Intent data) {
    }
}
