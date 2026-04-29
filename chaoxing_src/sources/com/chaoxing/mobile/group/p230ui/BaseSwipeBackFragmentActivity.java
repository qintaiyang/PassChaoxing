package com.chaoxing.mobile.group.p230ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.chaoxing.core.DefaultFragmentActivity;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.widget.SwipeBackLayout;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class BaseSwipeBackFragmentActivity extends DefaultFragmentActivity implements SwipeBackLayout.InterfaceC15981a {

    /* renamed from: b */
    public static final int f50577b = 0;

    /* renamed from: c */
    public static final int f50578c = 1;

    /* renamed from: d */
    public static final int f50579d = 2;

    /* renamed from: a */
    public SwipeBackLayout f50580a;

    /* renamed from: T4 */
    public void m56379T4(int mode) {
        SwipeBackLayout swipeBackLayout = this.f50580a;
        if (swipeBackLayout == null) {
            return;
        }
        if (mode == 0) {
            swipeBackLayout.setForbidSlide(true);
            return;
        }
        if (mode == 1) {
            swipeBackLayout.setScreenEdge(false);
            this.f50580a.setForbidSlide(false);
        } else if (mode == 2) {
            swipeBackLayout.setForbidSlide(false);
            this.f50580a.setScreenEdge(true);
        }
    }

    @Override // com.chaoxing.mobile.group.widget.SwipeBackLayout.InterfaceC15981a
    /* renamed from: Q */
    public void mo56375Q() {
        m56378Q4();
        if (!isFinishing()) {
            finish();
        }
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        SwipeBackLayout swipeBackLayout = (SwipeBackLayout) LayoutInflater.from(this).inflate(C8207R.layout.base_swipe_back_layout, (ViewGroup) null);
        this.f50580a = swipeBackLayout;
        swipeBackLayout.m61847a(this);
    }

    /* renamed from: Q4 */
    public void m56378Q4() {
    }
}
