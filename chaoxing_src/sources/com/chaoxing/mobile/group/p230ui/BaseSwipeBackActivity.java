package com.chaoxing.mobile.group.p230ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.chaoxing.core.DefaultActivity;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.widget.SwipeBackLayout;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class BaseSwipeBackActivity extends DefaultActivity implements SwipeBackLayout.InterfaceC15981a {

    /* renamed from: a */
    public SwipeBackLayout f50576a;

    /* renamed from: T4 */
    public void m56377T4(boolean isForbidSlide) {
        this.f50576a.setForbidSlide(isForbidSlide);
    }

    @Override // com.chaoxing.mobile.group.widget.SwipeBackLayout.InterfaceC15981a
    /* renamed from: Q */
    public void mo56375Q() {
        m56376Q4();
        if (!isFinishing()) {
            finish();
        }
    }

    @Override // com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        SwipeBackLayout swipeBackLayout = (SwipeBackLayout) LayoutInflater.from(this).inflate(C8207R.layout.base_swipe_back_layout, (ViewGroup) null);
        this.f50576a = swipeBackLayout;
        swipeBackLayout.m61847a(this);
    }

    /* renamed from: Q4 */
    public void m56376Q4() {
    }
}
