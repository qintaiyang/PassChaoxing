package com.chaoxing.aivoiceui.p176ui.setting;

import a5.d;
import android.content.Context;
import android.content.DialogInterface;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.chaoxing.aicommon.utils.C5133d;
import com.chaoxing.aicommon.utils.C5138i;
import com.chaoxing.aicore.account.AiAccountManager;
import com.chaoxing.aicore.tencent.tts.TencentFlowingTTS;
import com.chaoxing.aicore.tencent.tts.TencentTimbre;
import com.chaoxing.aivoiceui.C5421R;
import com.chaoxing.aivoiceui.C5422a;
import com.chaoxing.aivoiceui.event.AiSettingEvent;
import com.chaoxing.aivoiceui.p176ui.AiBaseFragment;
import com.chaoxing.aivoiceui.p176ui.C5466b;
import com.chaoxing.aivoiceui.p176ui.setting.AiSettingFragment;
import com.chaoxing.aivoiceui.p176ui.view.AiCustomerDialog;
import com.chaoxing.aivoiceui.p176ui.view.AiToolbar;
import com.kyleduo.switchbutton.SwitchButton;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.UUID;
import org.greenrobot.eventbus.EventBus;
import p393x5.C7756b;
import p414z6.C7910b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiSettingFragment extends AiBaseFragment implements View.OnClickListener {

    /* renamed from: A */
    public TextView f16981A;

    /* renamed from: B */
    public RelativeLayout f16982B;

    /* renamed from: C */
    public final CompoundButton.OnCheckedChangeListener f16983C = new C5598a();

    /* renamed from: D */
    public final CompoundButton.OnCheckedChangeListener f16984D = new CompoundButton.OnCheckedChangeListener() { // from class: q8.d
        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public final void onCheckedChanged(CompoundButton compoundButton, boolean z9) {
            AiSettingFragment.m18669q9(this.f20252a, compoundButton, z9);
        }
    };

    /* renamed from: E */
    public final CompoundButton.OnCheckedChangeListener f16985E = new C5600c();

    /* renamed from: e */
    public AiToolbar f16986e;

    /* renamed from: f */
    public ImageView f16987f;

    /* renamed from: g */
    public RelativeLayout f16988g;

    /* renamed from: h */
    public RelativeLayout f16989h;

    /* renamed from: i */
    public SwitchButton f16990i;

    /* renamed from: j */
    public SwitchButton f16991j;

    /* renamed from: k */
    public SwitchButton f16992k;

    /* renamed from: l */
    public AiTimbreView f16993l;

    /* renamed from: m */
    public AiTimbreView f16994m;

    /* renamed from: n */
    public AiTimbreView f16995n;

    /* renamed from: o */
    public AiTimbreView f16996o;

    /* renamed from: p */
    public AiProfileView f16997p;

    /* renamed from: q */
    public AiProfileView f16998q;

    /* renamed from: r */
    public AnimLinearLayout f16999r;

    /* renamed from: s */
    public RelativeLayout f17000s;

    /* renamed from: t */
    public RelativeLayout f17001t;

    /* renamed from: u */
    public RelativeLayout f17002u;

    /* renamed from: v */
    public RelativeLayout f17003v;

    /* renamed from: w */
    public RelativeLayout f17004w;

    /* renamed from: x */
    public RelativeLayout f17005x;

    /* renamed from: y */
    public RelativeLayout f17006y;

    /* renamed from: z */
    public RelativeLayout f17007z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.setting.AiSettingFragment$a */
    public class C5598a implements CompoundButton.OnCheckedChangeListener {
        public C5598a() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z9) {
            AiSettingFragment.this.m18695X9(z9);
            C7756b.m25391i(z9);
            EventBus.getDefault().post(AiSettingEvent.m17000a(z9));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.setting.AiSettingFragment$b */
    public class C5599b extends C5422a.d {
        public C5599b() {
        }

        @Override // com.chaoxing.aivoiceui.C5422a.d, com.chaoxing.aivoiceui.C5422a.c
        /* renamed from: a */
        public void mo16994a() {
            AiSettingFragment.this.m18697Z9(true);
            C7756b.m25395m(true);
        }

        @Override // com.chaoxing.aivoiceui.C5422a.d, com.chaoxing.aivoiceui.C5422a.c
        /* renamed from: b */
        public void mo16995b() {
            AiSettingFragment.this.m18697Z9(false);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.setting.AiSettingFragment$c */
    public class C5600c implements CompoundButton.OnCheckedChangeListener {
        public C5600c() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z9) {
            AiSettingFragment.this.m18696Y9(z9);
            C7756b.m25393k(z9);
            if (z9) {
                AiSettingFragment.this.f16999r.m18709g();
            } else {
                AiSettingFragment.this.f16999r.m18706d();
            }
            EventBus.getDefault().post(AiSettingEvent.m17002c(z9));
        }
    }

    /* renamed from: ca */
    public static void m18668ca(Context context, int i9) {
        TencentFlowingTTS.m16905j().m16913l(UUID.randomUUID().toString(), TencentTimbre.valueOf(i9), i9 == 1 ? context.getString(C5421R.string.cxai_timbre_boy) : i9 == 2 ? context.getString(C5421R.string.cxai_timbre_girl) : i9 == 3 ? context.getString(C5421R.string.cxai_timbre_child) : context.getString(C5421R.string.cxai_timbre_native));
    }

    /* renamed from: B9 */
    public final View m18679B9(int i9) {
        return i9 == 1 ? this.f16998q : this.f16997p;
    }

    /* renamed from: D9 */
    public final View m18681D9(int i9) {
        return i9 == 1 ? this.f16994m : i9 == 2 ? this.f16995n : i9 == 3 ? this.f16996o : this.f16993l;
    }

    /* renamed from: G9 */
    public static AiSettingFragment m18663G9() {
        return new AiSettingFragment();
    }

    /* renamed from: W9 */
    private void m18667W9() {
        this.f16986e.setTitle(getString(C5421R.string.cxai_setting));
        boolean zM15797a = d.e().m15749k().m15797a();
        this.f16986e.getTagView().setVisibility(zM15797a ? 8 : 0);
        this.f16987f.setVisibility(zM15797a ? 8 : 0);
    }

    /* renamed from: q9 */
    public static /* synthetic */ void m18669q9(AiSettingFragment aiSettingFragment, CompoundButton compoundButton, boolean z9) {
        if (z9) {
            aiSettingFragment.m18698aa();
        } else {
            aiSettingFragment.m18697Z9(false);
            C7756b.m25395m(false);
        }
    }

    /* renamed from: C9 */
    public final int m18680C9(View view) {
        return view == this.f16998q ? 1 : 0;
    }

    /* renamed from: E9 */
    public final int m18682E9(View view) {
        if (view == this.f16994m) {
            return 1;
        }
        if (view == this.f16995n) {
            return 2;
        }
        return view == this.f16996o ? 3 : 0;
    }

    /* renamed from: J9 */
    public final void m18683J9() {
        C5466b.m17328i(this, "", getString(C5421R.string.cxai_url_privacy_policy));
    }

    /* renamed from: K9 */
    public final void m18684K9() {
        C5466b.m17328i(this, getString(C5421R.string.cxai_to_know_star), getString(C5421R.string.cxai_setting_star_url));
    }

    /* renamed from: L9 */
    public final void m18685L9() {
        C5466b.m17328i(this, "", getString(C5421R.string.cxai_url_third_sdk));
    }

    /* renamed from: M9 */
    public final void m18686M9() {
        C5466b.m17328i(this, "", getString(C5421R.string.cxai_url_user_agreement));
    }

    /* renamed from: N9 */
    public final void m18687N9(View view) {
        AiProfileView aiProfileView = this.f16997p;
        aiProfileView.setSelectedProfile(aiProfileView == view);
        AiProfileView aiProfileView2 = this.f16998q;
        aiProfileView2.setSelectedProfile(aiProfileView2 == view);
    }

    /* renamed from: O9 */
    public final void m18688O9(View view) {
        AiTimbreView aiTimbreView = this.f16993l;
        aiTimbreView.setSelectedTimbre(aiTimbreView == view);
        AiTimbreView aiTimbreView2 = this.f16994m;
        aiTimbreView2.setSelectedTimbre(aiTimbreView2 == view);
        AiTimbreView aiTimbreView3 = this.f16995n;
        aiTimbreView3.setSelectedTimbre(aiTimbreView3 == view);
        AiTimbreView aiTimbreView4 = this.f16996o;
        aiTimbreView4.setSelectedTimbre(aiTimbreView4 == view);
    }

    /* renamed from: S9 */
    public final void m18692S9() {
        this.f16997p.m18660c(C5421R.drawable.cxai_ic_profile, getString(C5421R.string.cxai_profile1), true);
        this.f16998q.m18660c(C5421R.drawable.cxai_ic_profile2, getString(C5421R.string.cxai_profile2), false);
        m18687N9(m18679B9(C7756b.m25384b()));
    }

    /* renamed from: V9 */
    public final void m18694V9(boolean z9) {
        this.f16993l.setTimbreImage(C5421R.drawable.cxai_ic_chat_firefly_avatar);
        this.f16993l.setTimbreName(getString(C5421R.string.cxai_firefly));
        this.f16994m.setTimbreImage(C5421R.drawable.cxai_ic_timbre2);
        this.f16994m.setTimbreName(getString(C5421R.string.cxai_cute_female_voice));
        this.f16995n.setTimbreImage(C5421R.drawable.cxai_ic_timbre3);
        this.f16995n.setTimbreName(getString(C5421R.string.cxai_mature_male_voice));
        this.f16996o.setTimbreImage(C5421R.drawable.cxai_ic_timbre4);
        this.f16996o.setTimbreName(getString(C5421R.string.cxai_milk_cute_child_voice));
        m18688O9(m18681D9(C7756b.m25385c()));
        this.f16999r.setup(z9);
    }

    /* renamed from: X9 */
    public final void m18695X9(boolean z9) {
        this.f16990i.setOnCheckedChangeListener((CompoundButton.OnCheckedChangeListener) null);
        this.f16990i.setChecked(z9);
        this.f16990i.setOnCheckedChangeListener(this.f16983C);
    }

    /* renamed from: Y9 */
    public final void m18696Y9(boolean z9) {
        this.f16992k.setOnCheckedChangeListener((CompoundButton.OnCheckedChangeListener) null);
        this.f16992k.setChecked(z9);
        this.f16992k.setOnCheckedChangeListener(this.f16985E);
    }

    /* renamed from: aa */
    public final void m18698aa() {
        new C5422a().m16993f(this, new C5599b());
    }

    /* renamed from: ba */
    public final void m18699ba() {
        AiCustomerDialog aiCustomerDialogM18826G = new AiCustomerDialog(getContext()).m18851z(C5421R.string.cxai_confirm_logout).m18831L(C5421R.string.cxai_confirm, new DialogInterface.OnClickListener() { // from class: q8.b
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i9) {
                AiSettingFragment.m18671s9(this.f20251a, dialogInterface, i9);
            }
        }).m18826G(C5421R.string.cxai_cancel, new DialogInterface.OnClickListener() { // from class: q8.c
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i9) {
                AiSettingFragment.m18672t9(dialogInterface, i9);
            }
        });
        aiCustomerDialogM18826G.setCancelable(true);
        aiCustomerDialogM18826G.setCanceledOnTouchOutside(true);
        aiCustomerDialogM18826G.show();
    }

    @Override // com.chaoxing.aivoiceui.p176ui.AiBaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) throws PackageManager.NameNotFoundException {
        this.f16986e = (AiToolbar) view.findViewById(C5421R.id.toolbar);
        this.f16990i = view.findViewById(C5421R.id.sw_voice_float);
        this.f16991j = view.findViewById(C5421R.id.sw_voice_wake);
        this.f16992k = view.findViewById(C5421R.id.sw_voice_speak);
        this.f16987f = (ImageView) view.findViewById(C5421R.id.iv_color_bg);
        this.f16999r = (AnimLinearLayout) view.findViewById(C5421R.id.ll_timbre_container);
        this.f16993l = (AiTimbreView) view.findViewById(C5421R.id.view_timbre);
        this.f16994m = (AiTimbreView) view.findViewById(C5421R.id.view_timbre2);
        this.f16995n = (AiTimbreView) view.findViewById(C5421R.id.view_timbre3);
        this.f16996o = (AiTimbreView) view.findViewById(C5421R.id.view_timbre4);
        this.f16997p = (AiProfileView) view.findViewById(C5421R.id.view_profile);
        this.f16998q = (AiProfileView) view.findViewById(C5421R.id.view_profile2);
        this.f16988g = (RelativeLayout) view.findViewById(C5421R.id.rl_wakeup);
        this.f16989h = (RelativeLayout) view.findViewById(C5421R.id.rl_wakeup_word);
        this.f17000s = (RelativeLayout) view.findViewById(C5421R.id.rl_skill_strategy);
        this.f17001t = (RelativeLayout) view.findViewById(C5421R.id.rl_common_question);
        this.f17002u = (RelativeLayout) view.findViewById(C5421R.id.rl_privacy_policy);
        this.f17003v = (RelativeLayout) view.findViewById(C5421R.id.rl_user_agreement);
        this.f17004w = (RelativeLayout) view.findViewById(C5421R.id.rl_third_sdk);
        this.f17005x = (RelativeLayout) view.findViewById(C5421R.id.rl_understand_star);
        this.f17006y = (RelativeLayout) view.findViewById(C5421R.id.rl_about);
        this.f17007z = (RelativeLayout) view.findViewById(C5421R.id.rl_suggestion);
        this.f16981A = (TextView) view.findViewById(C5421R.id.tv_app_version);
        this.f16982B = (RelativeLayout) view.findViewById(C5421R.id.rl_logout);
        this.f16986e.setCallback(new AiToolbar.InterfaceC5617a() { // from class: q8.a
            @Override // com.chaoxing.aivoiceui.p176ui.view.AiToolbar.InterfaceC5617a
            /* renamed from: a */
            public final void mo18865a(AiToolbar aiToolbar, View view2) {
                this.f20250a.m18665I9(aiToolbar, view2);
            }
        });
        this.f16993l.setOnClickListener(this);
        this.f16994m.setOnClickListener(this);
        this.f16995n.setOnClickListener(this);
        this.f16996o.setOnClickListener(this);
        this.f16997p.setOnClickListener(this);
        this.f16998q.setOnClickListener(this);
        this.f17000s.setOnClickListener(this);
        this.f17001t.setOnClickListener(this);
        this.f17002u.setOnClickListener(this);
        this.f17003v.setOnClickListener(this);
        this.f17004w.setOnClickListener(this);
        this.f17005x.setOnClickListener(this);
        this.f17006y.setOnClickListener(this);
        this.f16982B.setOnClickListener(this);
        this.f17007z.setOnClickListener(this);
        m18662F9();
    }

    /* renamed from: F9 */
    private void m18662F9() throws PackageManager.NameNotFoundException {
        m18666U9();
        m18667W9();
        m18695X9(C7756b.m25387e());
        m18697Z9(C7756b.m25389g());
        boolean zM25388f = C7756b.m25388f();
        m18696Y9(zM25388f);
        m18694V9(zM25388f);
        m18692S9();
        m18691R9();
        m18693T9();
        m18689P9();
        m18690Q9();
    }

    /* renamed from: H9 */
    private void m18664H9() {
        AiBaseFragment.BackMode backMode;
        if (d.e().m15749k().m15797a()) {
            backMode = AiBaseFragment.BackMode.activity_back;
        } else {
            backMode = AiBaseFragment.BackMode.root_fragment_back;
        }
        m17292n9(backMode);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: I9 */
    public void m18665I9(AiToolbar aiToolbar, View view) {
        if (view == aiToolbar.getBackView()) {
            m18664H9();
        }
    }

    /* renamed from: U9 */
    private void m18666U9() {
        ViewCompat.setOnApplyWindowInsetsListener(requireView(), new OnApplyWindowInsetsListener() { // from class: q8.e
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                return AiSettingFragment.m18670r9(this.f20253a, view, windowInsetsCompat);
            }
        });
    }

    /* renamed from: r9 */
    public static /* synthetic */ WindowInsetsCompat m18670r9(AiSettingFragment aiSettingFragment, View view, WindowInsetsCompat windowInsetsCompat) {
        aiSettingFragment.getClass();
        Insets insets = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.systemBars());
        if (d.e().m15749k().m15797a()) {
            aiSettingFragment.f16986e.setPadding(insets.left, insets.f24885top, insets.right, 0);
        }
        return windowInsetsCompat;
    }

    /* renamed from: s9 */
    public static /* synthetic */ void m18671s9(AiSettingFragment aiSettingFragment, DialogInterface dialogInterface, int i9) {
        aiSettingFragment.getClass();
        C7910b.m26178b().mo26136D(aiSettingFragment.requireActivity());
    }

    /* renamed from: A9 */
    public final void m18678A9(View view) {
        if (!view.isSelected()) {
            m18688O9(view);
            int iM18682E9 = m18682E9(view);
            C7756b.m25394l(iM18682E9);
            m18668ca(requireContext(), iM18682E9);
        }
    }

    /* renamed from: P9 */
    public final void m18689P9() throws PackageManager.NameNotFoundException {
        int i9;
        boolean zM15798b = d.e().m15749k().m15798b();
        RelativeLayout relativeLayout = this.f17006y;
        if (zM15798b) {
            i9 = 0;
        } else {
            i9 = 8;
        }
        relativeLayout.setVisibility(i9);
        try {
            this.f16981A.setText(requireContext().getPackageManager().getPackageInfo(requireContext().getPackageName(), 0).versionName);
        } catch (Exception unused) {
        }
    }

    /* renamed from: Q9 */
    public final void m18690Q9() {
        boolean z9;
        int i9 = 0;
        if (d.e().m15749k().m15798b() && !AiAccountManager.m15657c().m15660e()) {
            z9 = true;
        } else {
            z9 = false;
        }
        RelativeLayout relativeLayout = this.f16982B;
        if (!z9) {
            i9 = 8;
        }
        relativeLayout.setVisibility(i9);
    }

    /* renamed from: R9 */
    public final void m18691R9() {
        int i9;
        int i10;
        int i11;
        boolean zM15799c = d.e().m15749k().m15799c();
        RelativeLayout relativeLayout = this.f17002u;
        int i12 = 8;
        if (zM15799c) {
            i9 = 0;
        } else {
            i9 = 8;
        }
        relativeLayout.setVisibility(i9);
        RelativeLayout relativeLayout2 = this.f17003v;
        if (zM15799c) {
            i10 = 0;
        } else {
            i10 = 8;
        }
        relativeLayout2.setVisibility(i10);
        RelativeLayout relativeLayout3 = this.f17004w;
        if (zM15799c) {
            i11 = 0;
        } else {
            i11 = 8;
        }
        relativeLayout3.setVisibility(i11);
        RelativeLayout relativeLayout4 = this.f17007z;
        if (zM15799c) {
            i12 = 0;
        }
        relativeLayout4.setVisibility(i12);
    }

    /* renamed from: T9 */
    public final void m18693T9() {
        int i9;
        boolean zM15798b = d.e().m15749k().m15798b();
        RelativeLayout relativeLayout = this.f17005x;
        if (!zM15798b) {
            i9 = 0;
        } else {
            i9 = 8;
        }
        relativeLayout.setVisibility(i9);
    }

    /* renamed from: Z9 */
    public final void m18697Z9(boolean z9) {
        int i9;
        boolean zM15802f = d.e().m15749k().m15802f();
        RelativeLayout relativeLayout = this.f16988g;
        int i10 = 8;
        if (zM15802f) {
            i9 = 0;
        } else {
            i9 = 8;
        }
        relativeLayout.setVisibility(i9);
        RelativeLayout relativeLayout2 = this.f16989h;
        if (zM15802f) {
            i10 = 0;
        }
        relativeLayout2.setVisibility(i10);
        this.f16991j.setOnCheckedChangeListener((CompoundButton.OnCheckedChangeListener) null);
        this.f16991j.setChecked(z9);
        this.f16991j.setOnCheckedChangeListener(this.f16984D);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view != this.f16993l && view != this.f16994m && view != this.f16995n && view != this.f16996o) {
            if (view != this.f16997p && view != this.f16998q) {
                if (view == this.f17000s) {
                    C5466b.m17327h(this);
                } else if (view == this.f17001t) {
                    C5466b.m17321b(this);
                } else if (view == this.f17002u) {
                    m18683J9();
                } else if (view == this.f17003v) {
                    m18686M9();
                } else if (view == this.f17004w) {
                    m18685L9();
                } else if (view == this.f17005x) {
                    m18684K9();
                } else if (view == this.f17006y) {
                    C7910b.m26178b().mo26142J(requireContext());
                } else if (view == this.f17007z) {
                    C7910b.m26178b().mo26173w(requireContext(), getString(C5421R.string.cxai_feedback_suggestion), getString(C5421R.string.cxai_feedback_suggestion_url));
                } else if (view == this.f16982B) {
                    m18699ba();
                }
            } else {
                m18700z9(view);
            }
        } else {
            m18678A9(view);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, viewGroup);
        View viewInflate = layoutInflater.inflate(C5421R.layout.cxai_fragment_setting, viewGroup, false);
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

    /* renamed from: z9 */
    public final void m18700z9(View view) {
        if (!view.isSelected()) {
            m18687N9(view);
            int iM18680C9 = m18680C9(view);
            C7756b.m25392j(iM18680C9);
            EventBus.getDefault().post(AiSettingEvent.m17001b(iM18680C9));
            C5138i.m15596j(getContext(), C5421R.string.cxai_profile_to_switched).m15609n(80, 0, (int) C5133d.m15540a(getContext(), 60.0f)).m15614s();
        }
    }

    /* renamed from: t9 */
    public static /* synthetic */ void m18672t9(DialogInterface dialogInterface, int i9) {
    }
}
