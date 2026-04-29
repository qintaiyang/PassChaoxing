package com.chaoxing.core;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.chaoxing.core.widget.SwipeBackLayout;
import com.fanzhou.C25727R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class BaseSwipeBackFragmentActivity extends DefaultFragmentActivity implements SwipeBackLayout.InterfaceC6814a {

    /* renamed from: b */
    public static final int f20923b = 0;

    /* renamed from: c */
    public static final int f20924c = 1;

    /* renamed from: d */
    public static final int f20925d = 2;

    /* renamed from: a */
    public SwipeBackLayout f20926a;

    /* renamed from: T4 */
    public void m24532T4(int mode) {
        SwipeBackLayout swipeBackLayout = this.f20926a;
        if (swipeBackLayout == null) {
            return;
        }
        if (mode == 0) {
            swipeBackLayout.setForbidSlide(true);
            return;
        }
        if (mode == 1) {
            swipeBackLayout.setScreenEdge(false);
            this.f20926a.setForbidSlide(false);
        } else if (mode == 2) {
            swipeBackLayout.setForbidSlide(false);
            this.f20926a.setScreenEdge(true);
        }
    }

    @Override // com.chaoxing.core.widget.SwipeBackLayout.InterfaceC6814a
    /* renamed from: Q */
    public void mo24522Q() {
        m24531Q4();
        if (!isFinishing()) {
            finish();
        }
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        SwipeBackLayout swipeBackLayout = (SwipeBackLayout) LayoutInflater.from(this).inflate(C25727R.layout.swipe_back_layout, (ViewGroup) null);
        this.f20926a = swipeBackLayout;
        swipeBackLayout.m24950a(this);
    }

    /* renamed from: Q4 */
    public void m24531Q4() {
    }
}
