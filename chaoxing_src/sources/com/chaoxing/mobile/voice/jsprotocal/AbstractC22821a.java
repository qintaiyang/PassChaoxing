package com.chaoxing.mobile.voice.jsprotocal;

import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;
import android.webkit.WebView;
import com.chaoxing.android.log.C6335d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p1012v8.InterfaceC40697b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.voice.jsprotocal.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public abstract class AbstractC22821a implements InterfaceC40697b {

    /* renamed from: f */
    public static final int f84294f = 256;

    /* renamed from: a */
    public Activity f84295a;

    /* renamed from: b */
    public String f84296b = "";

    /* renamed from: c */
    public ArrayList<String> f84297c = new ArrayList<>();

    /* renamed from: d */
    public List<Integer> f84298d = new ArrayList();

    /* renamed from: e */
    public WebView f84299e;

    /* renamed from: c */
    public boolean m91657c() {
        return true;
    }

    @Override // p1012v8.InterfaceC40697b
    public void destory() {
        this.f84299e = null;
        this.f84295a = null;
    }

    @Override // p1012v8.InterfaceC40697b
    public abstract void execute(String value);

    /* renamed from: k */
    public void m91665k(String name, String jsonStr) {
        String str = String.format("jsBridge.trigger('%s', %s)", name, jsonStr);
        if (this.f84299e != null) {
            C6335d.m22919d().mo22952m(name);
            m91658d(str);
        }
    }

    /* renamed from: l */
    public void m91666l(String name) {
        m91658d(String.format("jsBridge.trigger('%s')", name));
    }

    /* renamed from: d */
    public void m91658d(String jsCode) {
        WebView webView = this.f84299e;
        if (webView != null) {
            webView.evaluateJavascript("javascript:" + jsCode, null);
        }
    }

    /* renamed from: e */
    public int m91659e(String requestActivity) {
        Iterator<String> it = this.f84297c.iterator();
        while (it.hasNext()) {
            if (requestActivity.equals(it.next())) {
                return 257;
            }
        }
        this.f84297c.add(requestActivity);
        return this.f84297c.size();
    }

    /* renamed from: f */
    public String m91660f() {
        return this.f84296b;
    }

    /* renamed from: g */
    public boolean m91661g(int requestCode, int resultCode, Intent data) {
        Iterator<Integer> it = this.f84298d.iterator();
        while (it.hasNext()) {
            if (it.next().intValue() == requestCode) {
                it.remove();
                mo91655a(requestCode, resultCode, data);
                return true;
            }
        }
        return false;
    }

    /* renamed from: m */
    public void m91667m(String mProtocalName) {
        this.f84296b = mProtocalName;
    }

    public AbstractC22821a(Activity activity, WebView vWeb) {
        this.f84295a = activity;
        this.f84299e = vWeb;
    }

    @Override // p1012v8.InterfaceC40697b
    /* renamed from: b */
    public boolean mo91656b(String protocalName) {
        if (!TextUtils.isEmpty(m91660f()) && !TextUtils.isEmpty(protocalName)) {
            return m91660f().equals(protocalName);
        }
        return false;
    }

    /* renamed from: j */
    public void m91664j(String message) {
        m91665k(m91660f(), message);
    }

    /* renamed from: h */
    public void m91662h() {
    }

    /* renamed from: i */
    public void m91663i() {
    }

    @Override // p1012v8.InterfaceC40697b
    /* renamed from: a */
    public void mo91655a(int requestCode, int resultCode, Intent data) {
    }
}
