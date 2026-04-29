package com.chaoxing.mobile.chat.p217ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.mobile.C8207R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ExpressionFragment extends BaseFragment implements View.OnClickListener {

    /* renamed from: e */
    public View f32180e;

    /* renamed from: f */
    public View f32181f;

    /* renamed from: g */
    public SmileFragment f32182g;

    /* renamed from: h */
    public ChaoXingSmileFragment f32183h;

    /* renamed from: i */
    public InterfaceC9915k3 f32184i;

    /* renamed from: j9 */
    public void m37130j9(InterfaceC9915k3 itemClickListener) {
        this.f32184i = itemClickListener;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        this.f32182g = new SmileFragment();
        this.f32183h = new ChaoXingSmileFragment();
        this.f32182g.m37896q9(this.f32184i);
        this.f32183h.m34464m9(this.f32184i);
        getChildFragmentManager().beginTransaction().replace(C8207R.id.fl_container, this.f32182g).commitAllowingStateLoss();
        this.f32180e.setBackgroundColor(getResources().getColor(C8207R.color.chat_expression));
        this.f32181f.setBackgroundColor(-1);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        View view = this.f32180e;
        if (v11 == view) {
            view.setBackgroundColor(getResources().getColor(C8207R.color.chat_expression));
            this.f32181f.setBackgroundColor(-1);
            getChildFragmentManager().beginTransaction().replace(C8207R.id.fl_container, this.f32182g).commitAllowingStateLoss();
        } else {
            View view2 = this.f32181f;
            if (v11 == view2) {
                view2.setBackgroundColor(getResources().getColor(C8207R.color.chat_expression));
                this.f32180e.setBackgroundColor(-1);
                getChildFragmentManager().beginTransaction().replace(C8207R.id.fl_container, this.f32183h).commitAllowingStateLoss();
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fra_expression, (ViewGroup) null);
        this.f32181f = viewInflate.findViewById(C8207R.id.rlBigSmile);
        View viewFindViewById = viewInflate.findViewById(C8207R.id.rlSmile);
        this.f32180e = viewFindViewById;
        viewFindViewById.setOnClickListener(this);
        this.f32181f.setOnClickListener(this);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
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
}
