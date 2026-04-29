package com.chaoxing.libhtmleditor.p215ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.libhtmleditor.C7662R;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class EditorRecordVoiceFragment extends BaseFragment implements View.OnClickListener {

    /* renamed from: e */
    public View f25520e;

    /* renamed from: f */
    public ImageView f25521f;

    /* renamed from: g */
    public ImageView f25522g;

    /* renamed from: h */
    public ImageView f25523h;

    /* renamed from: i */
    public InterfaceC7833a f25524i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.EditorRecordVoiceFragment$a */
    public interface InterfaceC7833a {
        /* renamed from: k */
        void mo29786k();

        /* renamed from: n */
        void mo29787n();

        /* renamed from: o */
        void mo29789o();
    }

    private void initView(View view) {
        this.f25520e = view.findViewById(C7662R.id.rl_recording);
        this.f25521f = (ImageView) view.findViewById(C7662R.id.iv_recognize);
        this.f25522g = (ImageView) view.findViewById(C7662R.id.iv_recording_mark);
        this.f25523h = (ImageView) view.findViewById(C7662R.id.iv_recording_end);
        this.f25521f.setOnClickListener(this);
        this.f25522g.setOnClickListener(this);
        this.f25523h.setOnClickListener(this);
    }

    /* renamed from: j9 */
    public void m29820j9(InterfaceC7833a interfaceC7833a) {
        this.f25524i = interfaceC7833a;
    }

    /* renamed from: k9 */
    public void m29821k9(boolean z11) {
        if (isAdded() && !C26119y.m106919e0(getContext())) {
            if (z11) {
                this.f25521f.setImageResource(C7662R.drawable.icon_recognize_end);
            } else {
                this.f25521f.setImageResource(C7662R.drawable.icon_recognize_start);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        InterfaceC7833a interfaceC7833a;
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view == this.f25521f) {
            InterfaceC7833a interfaceC7833a2 = this.f25524i;
            if (interfaceC7833a2 != null) {
                interfaceC7833a2.mo29789o();
            }
        } else if (view == this.f25522g) {
            InterfaceC7833a interfaceC7833a3 = this.f25524i;
            if (interfaceC7833a3 != null) {
                interfaceC7833a3.mo29786k();
            }
        } else if (view == this.f25523h && (interfaceC7833a = this.f25524i) != null) {
            interfaceC7833a.mo29787n();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, viewGroup);
        View viewInflate = layoutInflater.inflate(C7662R.layout.fra_editor_record_voice, (ViewGroup) null);
        initView(viewInflate);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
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
