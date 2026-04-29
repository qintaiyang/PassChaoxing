package com.chaoxing.mobile.app;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.fanzhou.widget.SwipeBackLayout;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class SwipeBackActivity2 extends BaseActivity2 {

    /* renamed from: c */
    public SwipeBackLayout f27053c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.app.SwipeBackActivity2$a */
    public class C8271a implements SwipeBackLayout.InterfaceC26158b {
        public C8271a() {
        }

        @Override // com.fanzhou.widget.SwipeBackLayout.InterfaceC26158b
        /* renamed from: a */
        public boolean mo31729a() {
            return SwipeBackActivity2.this.m31726b5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.app.SwipeBackActivity2$b */
    public class C8272b implements SwipeBackLayout.InterfaceC26159c {
        public C8272b() {
        }

        @Override // com.fanzhou.widget.SwipeBackLayout.InterfaceC26159c
        /* renamed from: a */
        public void mo31730a() {
            SwipeBackActivity2.this.onBackPressed();
        }
    }

    /* renamed from: b5 */
    public boolean m31726b5() {
        return false;
    }

    /* renamed from: a5 */
    public SwipeBackLayout m31725a5() {
        return this.f27053c;
    }

    /* renamed from: c5 */
    public void m31727c5(int orientation) {
        this.f27053c.setEdgeOrientation(orientation);
    }

    /* renamed from: e5 */
    public void m31728e5(boolean enable) {
        this.f27053c.setEnableGesture(enable);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(int layoutResID) {
        View viewInflate = LayoutInflater.from(this).inflate(layoutResID, (ViewGroup) null);
        SwipeBackLayout swipeBackLayout = new SwipeBackLayout(this);
        this.f27053c = swipeBackLayout;
        swipeBackLayout.m107196u();
        this.f27053c.setOnGestureCallback(new C8271a());
        this.f27053c.setOnSwipeBackListener(new C8272b());
        setContentView(this.f27053c.m107188m(viewInflate));
    }
}
