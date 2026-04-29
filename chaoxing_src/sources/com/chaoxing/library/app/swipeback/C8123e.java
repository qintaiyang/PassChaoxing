package com.chaoxing.library.app.swipeback;

import android.annotation.TargetApi;
import android.app.Activity;
import android.graphics.drawable.ColorDrawable;
import android.view.ViewGroup;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.library.app.swipeback.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C8123e {

    /* renamed from: a */
    public boolean f26422a = true;

    /* renamed from: b */
    public boolean f26423b = false;

    /* renamed from: c */
    public Activity f26424c;

    /* renamed from: d */
    public SwipeBackLayout f26425d;

    /* renamed from: e */
    public C8119a f26426e;

    /* renamed from: f */
    public InterfaceC8122d f26427f;

    /* renamed from: a */
    public C8123e m31116a(InterfaceC8124f listener) {
        this.f26425d.m31087o(listener);
        return this;
    }

    /* renamed from: b */
    public void m31117b() {
        SwipeBackLayout swipeBackLayout = this.f26425d;
        if (swipeBackLayout != null) {
            swipeBackLayout.m31089q();
        }
    }

    /* renamed from: c */
    public SwipeBackLayout m31118c() {
        return this.f26425d;
    }

    /* renamed from: d */
    public InterfaceC8122d m31119d() {
        return this.f26427f;
    }

    /* renamed from: e */
    public final void m31120e() {
        if (this.f26422a || this.f26423b) {
            this.f26425d.m31088p(this.f26424c);
        } else {
            this.f26425d.m31092t(this.f26424c);
        }
    }

    /* renamed from: f */
    public void m31121f() {
        this.f26424c.getWindow().setBackgroundDrawable(new ColorDrawable(0));
        this.f26424c.getWindow().getDecorView().setBackgroundColor(0);
        SwipeBackLayout swipeBackLayout = new SwipeBackLayout(this.f26424c);
        this.f26425d = swipeBackLayout;
        swipeBackLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.f26426e = new C8119a(this);
    }

    /* renamed from: h */
    public C8123e m31123h(InterfaceC8124f listener) {
        this.f26425d.m31093u(listener);
        return this;
    }

    /* renamed from: i */
    public void m31124i() {
        this.f26425d.m31094v();
    }

    /* renamed from: j */
    public C8123e m31125j(float percent) {
        this.f26425d.setScrollThreshold(percent);
        return this;
    }

    /* renamed from: k */
    public C8123e m31126k(boolean disallowIntercept) {
        this.f26425d.setDisallowInterceptTouchEvent(disallowIntercept);
        return this;
    }

    /* renamed from: l */
    public void m31127l(InterfaceC8122d interceptor) {
        this.f26427f = interceptor;
        this.f26425d.setInterceptor(interceptor);
    }

    /* renamed from: m */
    public C8123e m31128m(int color) {
        this.f26425d.setScrimColor(color);
        return this;
    }

    /* renamed from: n */
    public C8123e m31129n(boolean enable) {
        this.f26422a = enable;
        this.f26425d.setEnableGesture(enable);
        m31120e();
        return this;
    }

    /* renamed from: o */
    public C8123e m31130o(int swipeEdge) {
        this.f26425d.setEdgeSize(swipeEdge);
        return this;
    }

    /* renamed from: p */
    public C8123e m31131p(float swipeEdgePercent) {
        this.f26425d.setEdgeSizePercent(swipeEdgePercent);
        return this;
    }

    @TargetApi(11)
    /* renamed from: q */
    public C8123e m31132q(boolean enable) {
        this.f26423b = enable;
        this.f26426e.m31106a(enable);
        return this;
    }

    /* renamed from: r */
    public C8123e m31133r(int offset) {
        this.f26426e.m31107b(offset);
        return this;
    }

    /* renamed from: s */
    public C8123e m31134s(float sensitivity) {
        this.f26425d.m31096x(this.f26424c, sensitivity);
        return this;
    }

    public C8123e(Activity activity) {
        this.f26424c = activity;
    }

    /* renamed from: g */
    public void m31122g() {
        m31120e();
    }
}
