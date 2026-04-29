package com.chaoxing.core;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentManager;
import com.chaoxing.core.widget.SwipeBackLayout;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public abstract class BaseSwipeBackChildFragment extends ChildFragment implements SwipeBackLayout.InterfaceC6814a {

    /* renamed from: i */
    public static final int f20915i = 0;

    /* renamed from: j */
    public static final int f20916j = 1;

    /* renamed from: k */
    public static final int f20917k = 2;

    /* renamed from: h */
    public SwipeBackLayout f20918h;

    /* renamed from: D9 */
    public abstract View m24525D9(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState);

    /* renamed from: F9 */
    public void m24527F9(int mode) {
        SwipeBackLayout swipeBackLayout = this.f20918h;
        if (swipeBackLayout == null) {
            return;
        }
        if (mode == 0) {
            swipeBackLayout.setForbidSlide(true);
            return;
        }
        if (mode == 1) {
            swipeBackLayout.setScreenEdge(false);
            this.f20918h.setForbidSlide(false);
        } else if (mode == 2) {
            swipeBackLayout.setForbidSlide(false);
            this.f20918h.setScreenEdge(true);
        }
    }

    @Override // com.chaoxing.core.widget.SwipeBackLayout.InterfaceC6814a
    /* renamed from: Q */
    public void mo24522Q() {
        FragmentManager fragmentManager;
        try {
            m24526E9();
            if (!m24547l9() && (fragmentManager = getFragmentManager()) != null) {
                fragmentManager.popBackStack();
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        if (this.f20918h == null) {
            SwipeBackLayout swipeBackLayout = (SwipeBackLayout) inflater.inflate(C25727R.layout.swipe_back_layout, (ViewGroup) null);
            this.f20918h = swipeBackLayout;
            swipeBackLayout.setCallBackListener(this);
            this.f20918h.addView(m24525D9(inflater, container, savedInstanceState));
        }
        SwipeBackLayout swipeBackLayout2 = this.f20918h;
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return swipeBackLayout2;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    /* renamed from: E9 */
    public void m24526E9() {
    }
}
