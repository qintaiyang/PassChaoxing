package com.chaoxing.fanya.aphone.p212ui.chapter.detail.p213ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.android.app.BaseFragment;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public abstract class LazyFragment extends BaseFragment {

    /* renamed from: e */
    public boolean f22071e;

    /* renamed from: f */
    public boolean f22072f = true;

    /* renamed from: g */
    public boolean f22073g;

    /* renamed from: h */
    public boolean f22074h;

    /* renamed from: j9 */
    public abstract void mo25922j9();

    /* renamed from: k9 */
    public abstract View mo25923k9(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState);

    /* renamed from: o9 */
    public void mo25932o9() {
        this.f22071e = false;
    }

    /* renamed from: p9 */
    public void m25933p9() {
        this.f22071e = true;
        m25931n9();
    }

    /* renamed from: l9 */
    public boolean m25929l9() {
        return this.f22072f;
    }

    /* renamed from: m9 */
    public boolean m25930m9() {
        return this.f22071e;
    }

    /* renamed from: n9 */
    public void m25931n9() {
        if (this.f22073g && m25930m9()) {
            if (this.f22072f || this.f22074h) {
                this.f22072f = false;
                this.f22074h = false;
                mo25922j9();
            }
        }
    }

    /* renamed from: q9 */
    public void m25934q9(boolean forceLoad) {
        this.f22074h = forceLoad;
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        this.f22072f = true;
        View viewMo25923k9 = mo25923k9(inflater, container, savedInstanceState);
        this.f22073g = true;
        m25931n9();
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewMo25923k9;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.f22073g = false;
    }

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean hidden) {
        super.onHiddenChanged(hidden);
        if (!hidden) {
            m25933p9();
        } else {
            mo25932o9();
        }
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

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void setUserVisibleHint(boolean isVisibleToUser) {
        super.setUserVisibleHint(isVisibleToUser);
        if (getUserVisibleHint()) {
            m25933p9();
        } else {
            mo25932o9();
        }
    }
}
