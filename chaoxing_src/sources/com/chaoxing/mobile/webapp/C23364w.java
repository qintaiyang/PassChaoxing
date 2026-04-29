package com.chaoxing.mobile.webapp;

import com.chaoxing.mobile.webapp.p260ui.WebAppViewerFragment;
import ie.C33960f;
import java.util.UUID;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.webapp.w */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23364w {

    /* renamed from: a */
    public String f86174a;

    /* renamed from: b */
    public WebAppViewerFragment f86175b;

    /* renamed from: c */
    public C23364w f86176c;

    /* renamed from: d */
    public C23364w f86177d;

    /* renamed from: a */
    public static C23364w m93649a(WebAppViewerFragment webViewFragment) {
        return m93650b(webViewFragment, null);
    }

    /* renamed from: c */
    public String m93651c() {
        return this.f86174a;
    }

    /* renamed from: d */
    public WebAppViewerFragment m93652d() {
        return this.f86175b;
    }

    /* renamed from: e */
    public C23364w m93653e() {
        return this.f86177d;
    }

    /* renamed from: f */
    public C23364w m93654f() {
        return this.f86176c;
    }

    /* renamed from: g */
    public C23364w m93655g(String id2) {
        this.f86174a = id2;
        return this;
    }

    /* renamed from: h */
    public void m93656h(C23364w next) {
        this.f86177d = next;
    }

    /* renamed from: i */
    public void m93657i(C23364w prev) {
        this.f86176c = prev;
    }

    /* renamed from: j */
    public C23364w m93658j(WebAppViewerFragment webViewFragment) {
        this.f86175b = webViewFragment;
        return this;
    }

    /* renamed from: b */
    public static C23364w m93650b(WebAppViewerFragment webViewFragment, String pageId) {
        if (C33960f.m137127c(pageId)) {
            pageId = UUID.randomUUID().toString();
        }
        return new C23364w().m93655g(pageId).m93658j(webViewFragment);
    }
}
