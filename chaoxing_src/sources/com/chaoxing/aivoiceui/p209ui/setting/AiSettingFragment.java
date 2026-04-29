package com.chaoxing.aivoiceui.p209ui.setting;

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
import com.chaoxing.aicommon.utils.C5659d;
import com.chaoxing.aicommon.utils.C5664i;
import com.chaoxing.aicore.account.AiAccountManager;
import com.chaoxing.aicore.tencent.tts.TencentFlowingTTS;
import com.chaoxing.aicore.tencent.tts.TencentTimbre;
import com.chaoxing.aivoiceui.C5947R;
import com.chaoxing.aivoiceui.C5948a;
import com.chaoxing.aivoiceui.event.AiSettingEvent;
import com.chaoxing.aivoiceui.p209ui.AiBaseFragment;
import com.chaoxing.aivoiceui.p209ui.C5992b;
import com.chaoxing.aivoiceui.p209ui.setting.AiSettingFragment;
import com.chaoxing.aivoiceui.p209ui.view.AiCustomerDialog;
import com.chaoxing.aivoiceui.p209ui.view.AiToolbar;
import com.kyleduo.switchbutton.SwitchButton;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.UUID;
import org.greenrobot.eventbus.EventBus;
import p006a5.C0094d;
import p1074x5.C41309b;
import p1147z6.C41879b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiSettingFragment extends AiBaseFragment implements View.OnClickListener {

    /* renamed from: A */
    public TextView f18708A;

    /* renamed from: B */
    public RelativeLayout f18709B;

    /* renamed from: C */
    public final CompoundButton.OnCheckedChangeListener f18710C = new C6124a();

    /* renamed from: D */
    public final CompoundButton.OnCheckedChangeListener f18711D = new CompoundButton.OnCheckedChangeListener() { // from class: q8.d
        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
            AiSettingFragment.m21911q9(this.f142604a, compoundButton, z11);
        }
    };

    /* renamed from: E */
    public final CompoundButton.OnCheckedChangeListener f18712E = new C6126c();

    /* renamed from: e */
    public AiToolbar f18713e;

    /* renamed from: f */
    public ImageView f18714f;

    /* renamed from: g */
    public RelativeLayout f18715g;

    /* renamed from: h */
    public RelativeLayout f18716h;

    /* renamed from: i */
    public SwitchButton f18717i;

    /* renamed from: j */
    public SwitchButton f18718j;

    /* renamed from: k */
    public SwitchButton f18719k;

    /* renamed from: l */
    public AiTimbreView f18720l;

    /* renamed from: m */
    public AiTimbreView f18721m;

    /* renamed from: n */
    public AiTimbreView f18722n;

    /* renamed from: o */
    public AiTimbreView f18723o;

    /* renamed from: p */
    public AiProfileView f18724p;

    /* renamed from: q */
    public AiProfileView f18725q;

    /* renamed from: r */
    public AnimLinearLayout f18726r;

    /* renamed from: s */
    public RelativeLayout f18727s;

    /* renamed from: t */
    public RelativeLayout f18728t;

    /* renamed from: u */
    public RelativeLayout f18729u;

    /* renamed from: v */
    public RelativeLayout f18730v;

    /* renamed from: w */
    public RelativeLayout f18731w;

    /* renamed from: x */
    public RelativeLayout f18732x;

    /* renamed from: y */
    public RelativeLayout f18733y;

    /* renamed from: z */
    public RelativeLayout f18734z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.setting.AiSettingFragment$a */
    public class C6124a implements CompoundButton.OnCheckedChangeListener {
        public C6124a() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
            AiSettingFragment.this.m21937X9(z11);
            C41309b.m167134i(z11);
            EventBus.getDefault().post(AiSettingEvent.m20259a(z11));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.setting.AiSettingFragment$b */
    public class C6125b extends C5948a.d {
        public C6125b() {
        }

        @Override // com.chaoxing.aivoiceui.C5948a.d, com.chaoxing.aivoiceui.C5948a.c
        /* renamed from: a */
        public void mo20253a() {
            AiSettingFragment.this.m21939Z9(true);
            C41309b.m167138m(true);
        }

        @Override // com.chaoxing.aivoiceui.C5948a.d, com.chaoxing.aivoiceui.C5948a.c
        /* renamed from: b */
        public void mo20254b() {
            AiSettingFragment.this.m21939Z9(false);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.setting.AiSettingFragment$c */
    public class C6126c implements CompoundButton.OnCheckedChangeListener {
        public C6126c() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
            AiSettingFragment.this.m21938Y9(z11);
            C41309b.m167136k(z11);
            if (z11) {
                AiSettingFragment.this.f18726r.m21951g();
            } else {
                AiSettingFragment.this.f18726r.m21948d();
            }
            EventBus.getDefault().post(AiSettingEvent.m20261c(z11));
        }
    }

    /* renamed from: ca */
    public static void m21910ca(Context context, int i11) {
        TencentFlowingTTS.m20164j().m20172l(UUID.randomUUID().toString(), TencentTimbre.valueOf(i11), i11 == 1 ? context.getString(C5947R.string.cxai_timbre_boy) : i11 == 2 ? context.getString(C5947R.string.cxai_timbre_girl) : i11 == 3 ? context.getString(C5947R.string.cxai_timbre_child) : context.getString(C5947R.string.cxai_timbre_native));
    }

    /* renamed from: B9 */
    public final View m21921B9(int i11) {
        return i11 == 1 ? this.f18725q : this.f18724p;
    }

    /* renamed from: D9 */
    public final View m21923D9(int i11) {
        return i11 == 1 ? this.f18721m : i11 == 2 ? this.f18722n : i11 == 3 ? this.f18723o : this.f18720l;
    }

    /* renamed from: G9 */
    public static AiSettingFragment m21905G9() {
        return new AiSettingFragment();
    }

    /* renamed from: W9 */
    private void m21909W9() {
        this.f18713e.setTitle(getString(C5947R.string.cxai_setting));
        boolean zM19057a = C0094d.m405e().m19009k().m19057a();
        this.f18713e.getTagView().setVisibility(zM19057a ? 8 : 0);
        this.f18714f.setVisibility(zM19057a ? 8 : 0);
    }

    /* renamed from: q9 */
    public static /* synthetic */ void m21911q9(AiSettingFragment aiSettingFragment, CompoundButton compoundButton, boolean z11) {
        if (z11) {
            aiSettingFragment.m21940aa();
        } else {
            aiSettingFragment.m21939Z9(false);
            C41309b.m167138m(false);
        }
    }

    /* renamed from: C9 */
    public final int m21922C9(View view) {
        return view == this.f18725q ? 1 : 0;
    }

    /* renamed from: E9 */
    public final int m21924E9(View view) {
        if (view == this.f18721m) {
            return 1;
        }
        if (view == this.f18722n) {
            return 2;
        }
        return view == this.f18723o ? 3 : 0;
    }

    /* renamed from: J9 */
    public final void m21925J9() {
        C5992b.m20587i(this, "", getString(C5947R.string.cxai_url_privacy_policy));
    }

    /* renamed from: K9 */
    public final void m21926K9() {
        C5992b.m20587i(this, getString(C5947R.string.cxai_to_know_star), getString(C5947R.string.cxai_setting_star_url));
    }

    /* renamed from: L9 */
    public final void m21927L9() {
        C5992b.m20587i(this, "", getString(C5947R.string.cxai_url_third_sdk));
    }

    /* renamed from: M9 */
    public final void m21928M9() {
        C5992b.m20587i(this, "", getString(C5947R.string.cxai_url_user_agreement));
    }

    /* renamed from: N9 */
    public final void m21929N9(View view) {
        AiProfileView aiProfileView = this.f18724p;
        aiProfileView.setSelectedProfile(aiProfileView == view);
        AiProfileView aiProfileView2 = this.f18725q;
        aiProfileView2.setSelectedProfile(aiProfileView2 == view);
    }

    /* renamed from: O9 */
    public final void m21930O9(View view) {
        AiTimbreView aiTimbreView = this.f18720l;
        aiTimbreView.setSelectedTimbre(aiTimbreView == view);
        AiTimbreView aiTimbreView2 = this.f18721m;
        aiTimbreView2.setSelectedTimbre(aiTimbreView2 == view);
        AiTimbreView aiTimbreView3 = this.f18722n;
        aiTimbreView3.setSelectedTimbre(aiTimbreView3 == view);
        AiTimbreView aiTimbreView4 = this.f18723o;
        aiTimbreView4.setSelectedTimbre(aiTimbreView4 == view);
    }

    /* renamed from: S9 */
    public final void m21934S9() {
        this.f18724p.m21902c(C5947R.drawable.cxai_ic_profile, getString(C5947R.string.cxai_profile1), true);
        this.f18725q.m21902c(C5947R.drawable.cxai_ic_profile2, getString(C5947R.string.cxai_profile2), false);
        m21929N9(m21921B9(C41309b.m167127b()));
    }

    /* renamed from: V9 */
    public final void m21936V9(boolean z11) {
        this.f18720l.setTimbreImage(C5947R.drawable.cxai_ic_chat_firefly_avatar);
        this.f18720l.setTimbreName(getString(C5947R.string.cxai_firefly));
        this.f18721m.setTimbreImage(C5947R.drawable.cxai_ic_timbre2);
        this.f18721m.setTimbreName(getString(C5947R.string.cxai_cute_female_voice));
        this.f18722n.setTimbreImage(C5947R.drawable.cxai_ic_timbre3);
        this.f18722n.setTimbreName(getString(C5947R.string.cxai_mature_male_voice));
        this.f18723o.setTimbreImage(C5947R.drawable.cxai_ic_timbre4);
        this.f18723o.setTimbreName(getString(C5947R.string.cxai_milk_cute_child_voice));
        m21930O9(m21923D9(C41309b.m167128c()));
        this.f18726r.setup(z11);
    }

    /* renamed from: X9 */
    public final void m21937X9(boolean z11) {
        this.f18717i.setOnCheckedChangeListener(null);
        this.f18717i.setChecked(z11);
        this.f18717i.setOnCheckedChangeListener(this.f18710C);
    }

    /* renamed from: Y9 */
    public final void m21938Y9(boolean z11) {
        this.f18719k.setOnCheckedChangeListener(null);
        this.f18719k.setChecked(z11);
        this.f18719k.setOnCheckedChangeListener(this.f18712E);
    }

    /* renamed from: aa */
    public final void m21940aa() {
        new C5948a().m20252f(this, new C6125b());
    }

    /* renamed from: ba */
    public final void m21941ba() {
        AiCustomerDialog aiCustomerDialogM22065G = new AiCustomerDialog(getContext()).m22090z(C5947R.string.cxai_confirm_logout).m22070L(C5947R.string.cxai_confirm, new DialogInterface.OnClickListener() { // from class: q8.b
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                AiSettingFragment.m21913s9(this.f142603a, dialogInterface, i11);
            }
        }).m22065G(C5947R.string.cxai_cancel, new DialogInterface.OnClickListener() { // from class: q8.c
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                AiSettingFragment.m21914t9(dialogInterface, i11);
            }
        });
        aiCustomerDialogM22065G.setCancelable(true);
        aiCustomerDialogM22065G.setCanceledOnTouchOutside(true);
        aiCustomerDialogM22065G.show();
    }

    @Override // com.chaoxing.aivoiceui.p209ui.AiBaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) throws PackageManager.NameNotFoundException {
        this.f18713e = (AiToolbar) view.findViewById(C5947R.id.toolbar);
        this.f18717i = (SwitchButton) view.findViewById(C5947R.id.sw_voice_float);
        this.f18718j = (SwitchButton) view.findViewById(C5947R.id.sw_voice_wake);
        this.f18719k = (SwitchButton) view.findViewById(C5947R.id.sw_voice_speak);
        this.f18714f = (ImageView) view.findViewById(C5947R.id.iv_color_bg);
        this.f18726r = (AnimLinearLayout) view.findViewById(C5947R.id.ll_timbre_container);
        this.f18720l = (AiTimbreView) view.findViewById(C5947R.id.view_timbre);
        this.f18721m = (AiTimbreView) view.findViewById(C5947R.id.view_timbre2);
        this.f18722n = (AiTimbreView) view.findViewById(C5947R.id.view_timbre3);
        this.f18723o = (AiTimbreView) view.findViewById(C5947R.id.view_timbre4);
        this.f18724p = (AiProfileView) view.findViewById(C5947R.id.view_profile);
        this.f18725q = (AiProfileView) view.findViewById(C5947R.id.view_profile2);
        this.f18715g = (RelativeLayout) view.findViewById(C5947R.id.rl_wakeup);
        this.f18716h = (RelativeLayout) view.findViewById(C5947R.id.rl_wakeup_word);
        this.f18727s = (RelativeLayout) view.findViewById(C5947R.id.rl_skill_strategy);
        this.f18728t = (RelativeLayout) view.findViewById(C5947R.id.rl_common_question);
        this.f18729u = (RelativeLayout) view.findViewById(C5947R.id.rl_privacy_policy);
        this.f18730v = (RelativeLayout) view.findViewById(C5947R.id.rl_user_agreement);
        this.f18731w = (RelativeLayout) view.findViewById(C5947R.id.rl_third_sdk);
        this.f18732x = (RelativeLayout) view.findViewById(C5947R.id.rl_understand_star);
        this.f18733y = (RelativeLayout) view.findViewById(C5947R.id.rl_about);
        this.f18734z = (RelativeLayout) view.findViewById(C5947R.id.rl_suggestion);
        this.f18708A = (TextView) view.findViewById(C5947R.id.tv_app_version);
        this.f18709B = (RelativeLayout) view.findViewById(C5947R.id.rl_logout);
        this.f18713e.setCallback(new AiToolbar.InterfaceC6143a() { // from class: q8.a
            @Override // com.chaoxing.aivoiceui.p209ui.view.AiToolbar.InterfaceC6143a
            /* renamed from: a */
            public final void mo22104a(AiToolbar aiToolbar, View view2) {
                this.f142602a.m21907I9(aiToolbar, view2);
            }
        });
        this.f18720l.setOnClickListener(this);
        this.f18721m.setOnClickListener(this);
        this.f18722n.setOnClickListener(this);
        this.f18723o.setOnClickListener(this);
        this.f18724p.setOnClickListener(this);
        this.f18725q.setOnClickListener(this);
        this.f18727s.setOnClickListener(this);
        this.f18728t.setOnClickListener(this);
        this.f18729u.setOnClickListener(this);
        this.f18730v.setOnClickListener(this);
        this.f18731w.setOnClickListener(this);
        this.f18732x.setOnClickListener(this);
        this.f18733y.setOnClickListener(this);
        this.f18709B.setOnClickListener(this);
        this.f18734z.setOnClickListener(this);
        m21904F9();
    }

    /* renamed from: F9 */
    private void m21904F9() throws PackageManager.NameNotFoundException {
        m21908U9();
        m21909W9();
        m21937X9(C41309b.m167130e());
        m21939Z9(C41309b.m167132g());
        boolean zM167131f = C41309b.m167131f();
        m21938Y9(zM167131f);
        m21936V9(zM167131f);
        m21934S9();
        m21933R9();
        m21935T9();
        m21931P9();
        m21932Q9();
    }

    /* renamed from: H9 */
    private void m21906H9() {
        AiBaseFragment.BackMode backMode;
        if (C0094d.m405e().m19009k().m19057a()) {
            backMode = AiBaseFragment.BackMode.activity_back;
        } else {
            backMode = AiBaseFragment.BackMode.root_fragment_back;
        }
        m20551n9(backMode);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: I9 */
    public void m21907I9(AiToolbar aiToolbar, View view) {
        if (view == aiToolbar.getBackView()) {
            m21906H9();
        }
    }

    /* renamed from: U9 */
    private void m21908U9() {
        ViewCompat.setOnApplyWindowInsetsListener(requireView(), new OnApplyWindowInsetsListener() { // from class: q8.e
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                return AiSettingFragment.m21912r9(this.f142605a, view, windowInsetsCompat);
            }
        });
    }

    /* renamed from: r9 */
    public static /* synthetic */ WindowInsetsCompat m21912r9(AiSettingFragment aiSettingFragment, View view, WindowInsetsCompat windowInsetsCompat) {
        aiSettingFragment.getClass();
        Insets insets = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.systemBars());
        if (C0094d.m405e().m19009k().m19057a()) {
            aiSettingFragment.f18713e.setPadding(insets.left, insets.f152649top, insets.right, 0);
        }
        return windowInsetsCompat;
    }

    /* renamed from: s9 */
    public static /* synthetic */ void m21913s9(AiSettingFragment aiSettingFragment, DialogInterface dialogInterface, int i11) {
        aiSettingFragment.getClass();
        C41879b.m169325b().mo91612D(aiSettingFragment.requireActivity());
    }

    /* renamed from: A9 */
    public final void m21920A9(View view) {
        if (!view.isSelected()) {
            m21930O9(view);
            int iM21924E9 = m21924E9(view);
            C41309b.m167137l(iM21924E9);
            m21910ca(requireContext(), iM21924E9);
        }
    }

    /* renamed from: P9 */
    public final void m21931P9() throws PackageManager.NameNotFoundException {
        int i11;
        boolean zM19058b = C0094d.m405e().m19009k().m19058b();
        RelativeLayout relativeLayout = this.f18733y;
        if (zM19058b) {
            i11 = 0;
        } else {
            i11 = 8;
        }
        relativeLayout.setVisibility(i11);
        try {
            this.f18708A.setText(requireContext().getPackageManager().getPackageInfo(requireContext().getPackageName(), 0).versionName);
        } catch (Exception unused) {
        }
    }

    /* renamed from: Q9 */
    public final void m21932Q9() {
        boolean z11;
        int i11 = 0;
        if (C0094d.m405e().m19009k().m19058b() && !AiAccountManager.m18917c().m18920e()) {
            z11 = true;
        } else {
            z11 = false;
        }
        RelativeLayout relativeLayout = this.f18709B;
        if (!z11) {
            i11 = 8;
        }
        relativeLayout.setVisibility(i11);
    }

    /* renamed from: R9 */
    public final void m21933R9() {
        int i11;
        int i12;
        int i13;
        boolean zM19059c = C0094d.m405e().m19009k().m19059c();
        RelativeLayout relativeLayout = this.f18729u;
        int i14 = 8;
        if (zM19059c) {
            i11 = 0;
        } else {
            i11 = 8;
        }
        relativeLayout.setVisibility(i11);
        RelativeLayout relativeLayout2 = this.f18730v;
        if (zM19059c) {
            i12 = 0;
        } else {
            i12 = 8;
        }
        relativeLayout2.setVisibility(i12);
        RelativeLayout relativeLayout3 = this.f18731w;
        if (zM19059c) {
            i13 = 0;
        } else {
            i13 = 8;
        }
        relativeLayout3.setVisibility(i13);
        RelativeLayout relativeLayout4 = this.f18734z;
        if (zM19059c) {
            i14 = 0;
        }
        relativeLayout4.setVisibility(i14);
    }

    /* renamed from: T9 */
    public final void m21935T9() {
        int i11;
        boolean zM19058b = C0094d.m405e().m19009k().m19058b();
        RelativeLayout relativeLayout = this.f18732x;
        if (!zM19058b) {
            i11 = 0;
        } else {
            i11 = 8;
        }
        relativeLayout.setVisibility(i11);
    }

    /* renamed from: Z9 */
    public final void m21939Z9(boolean z11) {
        int i11;
        boolean zM19062f = C0094d.m405e().m19009k().m19062f();
        RelativeLayout relativeLayout = this.f18715g;
        int i12 = 8;
        if (zM19062f) {
            i11 = 0;
        } else {
            i11 = 8;
        }
        relativeLayout.setVisibility(i11);
        RelativeLayout relativeLayout2 = this.f18716h;
        if (zM19062f) {
            i12 = 0;
        }
        relativeLayout2.setVisibility(i12);
        this.f18718j.setOnCheckedChangeListener(null);
        this.f18718j.setChecked(z11);
        this.f18718j.setOnCheckedChangeListener(this.f18711D);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view != this.f18720l && view != this.f18721m && view != this.f18722n && view != this.f18723o) {
            if (view != this.f18724p && view != this.f18725q) {
                if (view == this.f18727s) {
                    C5992b.m20586h(this);
                } else if (view == this.f18728t) {
                    C5992b.m20580b(this);
                } else if (view == this.f18729u) {
                    m21925J9();
                } else if (view == this.f18730v) {
                    m21928M9();
                } else if (view == this.f18731w) {
                    m21927L9();
                } else if (view == this.f18732x) {
                    m21926K9();
                } else if (view == this.f18733y) {
                    C41879b.m169325b().mo91618J(requireContext());
                } else if (view == this.f18734z) {
                    C41879b.m169325b().mo91651w(requireContext(), getString(C5947R.string.cxai_feedback_suggestion), getString(C5947R.string.cxai_feedback_suggestion_url));
                } else if (view == this.f18709B) {
                    m21941ba();
                }
            } else {
                m21942z9(view);
            }
        } else {
            m21920A9(view);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, viewGroup);
        View viewInflate = layoutInflater.inflate(C5947R.layout.cxai_fragment_setting, viewGroup, false);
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
    public final void m21942z9(View view) {
        if (!view.isSelected()) {
            m21929N9(view);
            int iM21922C9 = m21922C9(view);
            C41309b.m167135j(iM21922C9);
            EventBus.getDefault().post(AiSettingEvent.m20260b(iM21922C9));
            C5664i.m18856j(getContext(), C5947R.string.cxai_profile_to_switched).m18869n(80, 0, (int) C5659d.m18810a(getContext(), 60.0f)).m18874s();
        }
    }

    /* renamed from: t9 */
    public static /* synthetic */ void m21914t9(DialogInterface dialogInterface, int i11) {
    }
}
