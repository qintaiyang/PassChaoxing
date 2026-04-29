package com.chaoxing.mobile.notify.p239ui;

import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.libhtmleditor.manager.C7687d;
import com.chaoxing.libhtmleditor.p215ui.EditorOperationBottomFragment;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.chat.p217ui.VoiceInputFragment;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.File;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoticeEditorBottomFragment extends EditorOperationBottomFragment {

    /* renamed from: f1 */
    public RelativeLayout f70390f1;

    /* renamed from: g1 */
    public RelativeLayout f70391g1;

    /* renamed from: h1 */
    public InterfaceC19243b f70392h1;

    /* renamed from: i1 */
    public int f70393i1;

    /* renamed from: j1 */
    public ImageView f70394j1;

    /* renamed from: k1 */
    public ImageView f70395k1;

    /* renamed from: l1 */
    public VoiceInputFragment.InterfaceC9849g f70396l1 = new C19242a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeEditorBottomFragment$a */
    public class C19242a implements VoiceInputFragment.InterfaceC9849g {
        public C19242a() {
        }

        @Override // com.chaoxing.mobile.chat.p217ui.VoiceInputFragment.InterfaceC9849g
        /* renamed from: B */
        public void mo34557B() {
            NoticeEditorBottomFragment noticeEditorBottomFragment = NoticeEditorBottomFragment.this;
            noticeEditorBottomFragment.f25494t = true;
            noticeEditorBottomFragment.f25495u = false;
        }

        @Override // com.chaoxing.mobile.chat.p217ui.VoiceInputFragment.InterfaceC9849g
        /* renamed from: G0 */
        public void mo34559G0() throws Resources.NotFoundException {
            if (NoticeEditorBottomFragment.this.f70392h1 != null) {
                NoticeEditorBottomFragment.this.f70392h1.mo75774d(false);
            }
            NoticeEditorBottomFragment.this.mo29791p9();
        }

        @Override // com.chaoxing.mobile.chat.p217ui.VoiceInputFragment.InterfaceC9849g
        /* renamed from: I */
        public void mo34560I(boolean show) {
            NoticeEditorBottomFragment.this.m75768aa(!show);
        }

        @Override // com.chaoxing.mobile.chat.p217ui.VoiceInputFragment.InterfaceC9849g
        /* renamed from: R1 */
        public void mo34562R1(Attachment attachment, String recognizeResult) {
            if (NoticeEditorBottomFragment.this.f70392h1 != null) {
                if (!TextUtils.isEmpty(recognizeResult)) {
                    NoticeEditorBottomFragment.this.f70392h1.mo75776f(recognizeResult);
                }
                if (attachment != null) {
                    NoticeEditorBottomFragment.this.f25455F.mo29617o1(attachment);
                }
            }
            NoticeEditorBottomFragment noticeEditorBottomFragment = NoticeEditorBottomFragment.this;
            noticeEditorBottomFragment.f25494t = false;
            noticeEditorBottomFragment.f25495u = true;
            noticeEditorBottomFragment.m29797t9();
            NoticeEditorBottomFragment.this.m75768aa(true);
        }

        @Override // com.chaoxing.mobile.chat.p217ui.VoiceInputFragment.InterfaceC9849g
        /* renamed from: Y */
        public void mo34565Y() {
            NoticeEditorBottomFragment noticeEditorBottomFragment = NoticeEditorBottomFragment.this;
            noticeEditorBottomFragment.f25494t = false;
            noticeEditorBottomFragment.f25495u = true;
            noticeEditorBottomFragment.m29797t9();
            NoticeEditorBottomFragment.this.m75768aa(true);
            if (NoticeEditorBottomFragment.this.f70392h1 != null) {
                NoticeEditorBottomFragment.this.f70392h1.mo75774d(true);
            }
        }

        @Override // com.chaoxing.mobile.chat.p217ui.VoiceInputFragment.InterfaceC9849g
        /* renamed from: v */
        public void mo34567v() {
            NoticeEditorBottomFragment noticeEditorBottomFragment = NoticeEditorBottomFragment.this;
            noticeEditorBottomFragment.f25494t = false;
            noticeEditorBottomFragment.f25495u = true;
        }

        @Override // com.chaoxing.mobile.chat.p217ui.VoiceInputFragment.InterfaceC9849g
        /* renamed from: Q1 */
        public void mo34561Q1(boolean remove) {
        }

        @Override // com.chaoxing.mobile.chat.p217ui.VoiceInputFragment.InterfaceC9849g
        /* renamed from: A */
        public void mo34556A() {
        }

        @Override // com.chaoxing.mobile.chat.p217ui.VoiceInputFragment.InterfaceC9849g
        /* renamed from: C */
        public void mo34558C() {
        }

        @Override // com.chaoxing.mobile.chat.p217ui.VoiceInputFragment.InterfaceC9849g
        /* renamed from: S0 */
        public void mo34563S0() {
        }

        @Override // com.chaoxing.mobile.chat.p217ui.VoiceInputFragment.InterfaceC9849g
        /* renamed from: j1 */
        public void mo34566j1() {
        }

        @Override // com.chaoxing.mobile.chat.p217ui.VoiceInputFragment.InterfaceC9849g
        /* renamed from: S1 */
        public void mo34564S1(int recordMode, File recordFile, String result, long soundLength) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeEditorBottomFragment$b */
    public interface InterfaceC19243b {
        /* renamed from: c */
        void mo75773c(boolean show);

        /* renamed from: d */
        void mo75774d(boolean isShow);

        /* renamed from: e */
        void mo75775e();

        /* renamed from: f */
        void mo75776f(String result);

        /* renamed from: g */
        void mo75777g();
    }

    /* renamed from: Y9 */
    public void m75771Y9(int type, boolean show) {
        RelativeLayout relativeLayout;
        if (type == 1) {
            RelativeLayout relativeLayout2 = this.f70390f1;
            if (relativeLayout2 != null) {
                relativeLayout2.setVisibility(show ? 0 : 8);
                return;
            }
            return;
        }
        if (type != 2 || (relativeLayout = this.f70391g1) == null) {
            return;
        }
        relativeLayout.setVisibility(0);
        if (show) {
            this.f70391g1.setClickable(true);
            this.f70394j1.setImageResource(C8207R.drawable.ic_notice_settings);
        } else {
            this.f70391g1.setClickable(false);
            this.f70394j1.setImageResource(C8207R.drawable.ic_notice_settings_unable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: aa */
    public void m75768aa(boolean show) {
        this.f25463N.setVisibility(show ? 0 : 8);
        this.f25465P.setVisibility(show ? 0 : 8);
        this.f25457H.setVisibility(show ? 0 : 8);
        InterfaceC19243b interfaceC19243b = this.f70392h1;
        if (interfaceC19243b != null) {
            interfaceC19243b.mo75773c(!show);
        }
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.EditorOperationBottomFragment
    /* renamed from: L9 */
    public void mo29765L9() {
        int i11 = this.f70393i1;
        if (i11 > 0) {
            m29752D9(i11);
        }
        super.mo29765L9();
    }

    /* renamed from: X9 */
    public void m75770X9(boolean show) {
        View view = this.f25500z;
        if (view != null) {
            view.setVisibility(0);
        }
        View view2 = this.f25449A;
        if (view2 != null) {
            view2.setVisibility(0);
        }
        View view3 = this.f25450B;
        if (view3 != null) {
            view3.setVisibility(0);
        }
        m29773Q9(!show);
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.EditorOperationBottomFragment
    /* renamed from: Y1 */
    public void mo29778Y1() throws Resources.NotFoundException {
        int i11 = this.f70393i1;
        if (i11 > 0) {
            m29752D9(i11);
        }
        super.mo29778Y1();
    }

    /* renamed from: Z9 */
    public void m75772Z9(InterfaceC19243b noticeOperationListener) {
        this.f70392h1 = noticeOperationListener;
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.EditorOperationBottomFragment
    /* renamed from: p9 */
    public void mo29791p9() throws Resources.NotFoundException {
        EditorOperationBottomFragment.InterfaceC7829m interfaceC7829m = this.f25455F;
        if (interfaceC7829m != null) {
            interfaceC7829m.mo29488I(true);
        }
        ViewGroup.LayoutParams layoutParams = this.f25485k.getLayoutParams();
        this.f70393i1 = layoutParams.height;
        layoutParams.height = -2;
        if (C7687d.m29162c(getContext()).m29166e() == null) {
            C7687d.m29162c(getContext()).m29167f();
        }
        Fragment fragmentFindFragmentByTag = getChildFragmentManager().findFragmentByTag("TAG_RECORD_VOICE");
        if (fragmentFindFragmentByTag != null) {
            getChildFragmentManager().beginTransaction().show(fragmentFindFragmentByTag).commitAllowingStateLoss();
        } else {
            VoiceInputFragment voiceInputFragment = new VoiceInputFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("type", 1);
            bundle.putString("record_uuid", this.f25468S);
            voiceInputFragment.setArguments(bundle);
            voiceInputFragment.m37936E9(this.f70396l1);
            getChildFragmentManager().beginTransaction().add(C8207R.id.fl_footer_panel, voiceInputFragment, "TAG_RECORD_VOICE").commitAllowingStateLoss();
        }
        Fragment fragmentFindFragmentByTag2 = getChildFragmentManager().findFragmentByTag("TAG_FONTSELECT");
        if (fragmentFindFragmentByTag2 != null) {
            getChildFragmentManager().beginTransaction().hide(fragmentFindFragmentByTag2).commitAllowingStateLoss();
        }
        Fragment fragmentFindFragmentByTag3 = getChildFragmentManager().findFragmentByTag(EditorOperationBottomFragment.f25442Y0);
        if (fragmentFindFragmentByTag3 != null) {
            getChildFragmentManager().beginTransaction().hide(fragmentFindFragmentByTag3).commitAllowingStateLoss();
        }
        this.f25486l.setCurrentItem(0);
        this.f25479e.setImageResource(C8207R.drawable.note_panel_open);
        this.f25485k.setVisibility(0);
        this.f25490p = 4;
        m29746A9(true);
    }

    /* renamed from: W9 */
    public final void m75769W9(View view, int width) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
        layoutParams.width = width;
        layoutParams.weight = 0.0f;
        view.setLayoutParams(layoutParams);
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.EditorOperationBottomFragment, android.view.View.OnClickListener
    public void onClick(View v11) throws Resources.NotFoundException {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f70390f1) {
            InterfaceC19243b interfaceC19243b = this.f70392h1;
            if (interfaceC19243b != null) {
                interfaceC19243b.mo75777g();
            }
        } else if (v11 == this.f70391g1) {
            InterfaceC19243b interfaceC19243b2 = this.f70392h1;
            if (interfaceC19243b2 != null) {
                interfaceC19243b2.mo75775e();
            }
        } else {
            super.onClick(v11);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.EditorOperationBottomFragment, androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewOnCreateView = super.onCreateView(inflater, container, savedInstanceState);
        this.f70390f1 = (RelativeLayout) inflater.inflate(C8207R.layout.layout_notice_oper_remind, (ViewGroup) this.f25484j, false);
        this.f70391g1 = (RelativeLayout) inflater.inflate(C8207R.layout.layout_notice_oper_reply_mode, (ViewGroup) this.f25484j, false);
        this.f70395k1 = (ImageView) this.f70390f1.findViewById(C8207R.id.iv_remind);
        this.f70394j1 = (ImageView) this.f70391g1.findViewById(C8207R.id.iv_reply_mode);
        this.f25484j.addView(this.f70390f1);
        this.f25484j.addView(this.f70391g1);
        this.f70390f1.setOnClickListener(this);
        this.f70391g1.setOnClickListener(this);
        this.f25480f.setVisibility(8);
        this.f25454E.setVisibility(8);
        int width = C6515e.m23596a(requireActivity()).getWidth();
        this.f25483i.measure(0, 0);
        int measuredWidth = (width - this.f25483i.getMeasuredWidth()) / 5;
        m75769W9(this.f25453D, measuredWidth);
        m75769W9(this.f25500z, measuredWidth);
        m75769W9(this.f25449A, measuredWidth);
        m75769W9(this.f25450B, measuredWidth);
        m75769W9(this.f70390f1, measuredWidth);
        m75769W9(this.f70391g1, measuredWidth);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewOnCreateView;
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.EditorOperationBottomFragment, androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.EditorOperationBottomFragment, androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }
}
