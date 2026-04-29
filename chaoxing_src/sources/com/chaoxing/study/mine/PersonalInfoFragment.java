package com.chaoxing.study.mine;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.transition.TransitionManager;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.C8096R;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.app.swipeback.C8121c;
import com.chaoxing.library.network.ApiDataEmptyException;
import com.chaoxing.library.widget.ActionView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.ChatCourseInfo;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.group.Certificate;
import com.chaoxing.mobile.group.UserProfile;
import com.chaoxing.mobile.login.model.AttentionState;
import com.chaoxing.mobile.login.model.UserUnitClass;
import com.chaoxing.mobile.main.branch.model.UserUnit;
import com.chaoxing.mobile.personalinfo.dynamic.DynamicFragment;
import com.chaoxing.mobile.user.Pager;
import com.chaoxing.mobile.user.settings.PersonalCertificatesParams;
import com.chaoxing.mobile.user.settings.UserSettingsParams;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.fanzhou.C25727R;
import com.fanzhou.p294to.TMsg;
import com.fanzhou.util.C26119y;
import com.google.android.flexbox.FlexboxLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.google.android.material.button.MaterialButton;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import de.C32518b;
import ie.C33960f;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import jm.C35166f;
import jp.wasabeef.blurry.Blurry;
import p005a4.InterfaceC0070f;
import p010a9.C0111a;
import p011aa.C0117a;
import p045b9.InterfaceC2930m;
import p1022vo.C40780g;
import p1119yd.C41628a;
import p1144z3.AbstractC41853f;
import p1144z3.C41850c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class PersonalInfoFragment extends BaseFragment {

    /* renamed from: C0 */
    public static final String f93774C0 = "puid";

    /* renamed from: P0 */
    public static final String f93775P0 = "uid";

    /* renamed from: V0 */
    public static final int f93776V0 = 10;

    /* renamed from: W0 */
    public static final int f93777W0 = 3;

    /* renamed from: X0 */
    public static final int f93778X0 = 65504;

    /* renamed from: A */
    public TextView f93779A;

    /* renamed from: B */
    public View f93780B;

    /* renamed from: C */
    public TextView f93781C;

    /* renamed from: D */
    public View f93782D;

    /* renamed from: E */
    public TextView f93783E;

    /* renamed from: F */
    public TextView f93784F;

    /* renamed from: G */
    public TextView f93785G;

    /* renamed from: H */
    public TextView f93786H;

    /* renamed from: I */
    public TextView f93787I;

    /* renamed from: J */
    public TextView f93788J;

    /* renamed from: K */
    public CardView f93789K;

    /* renamed from: L */
    public View f93790L;

    /* renamed from: M */
    public TextView f93791M;

    /* renamed from: N */
    public View f93792N;

    /* renamed from: O */
    public TextView f93793O;

    /* renamed from: P */
    public View f93794P;

    /* renamed from: Q */
    public View f93795Q;

    /* renamed from: R */
    public TextView f93796R;

    /* renamed from: S */
    public View f93797S;

    /* renamed from: T */
    public View f93798T;

    /* renamed from: U */
    public ActionView f93799U;

    /* renamed from: V */
    public PersonalInfoViewModel f93800V;

    /* renamed from: W */
    public DynamicFragment f93801W;

    /* renamed from: X */
    public int f93802X;

    /* renamed from: Y */
    public int f93803Y;

    /* renamed from: Z */
    public AppBarLayout.OnOffsetChangedListener f93804Z = new C24639j();

    /* renamed from: a0 */
    public View.OnClickListener f93805a0 = new ViewOnClickListenerC24640k();

    /* renamed from: b0 */
    public View.OnLongClickListener f93806b0 = new ViewOnLongClickListenerC24641l();

    /* renamed from: c0 */
    public int f93807c0;

    /* renamed from: e */
    public ActivityResultLauncher<Intent> f93808e;

    /* renamed from: f */
    public ImageView f93809f;

    /* renamed from: g */
    public AppBarLayout f93810g;

    /* renamed from: h */
    public CollapsingToolbarLayout f93811h;

    /* renamed from: i */
    public View f93812i;

    /* renamed from: j */
    public View f93813j;

    /* renamed from: k */
    public TextView f93814k;

    /* renamed from: l */
    public ActionView f93815l;

    /* renamed from: m */
    public View f93816m;

    /* renamed from: n */
    public ImageView f93817n;

    /* renamed from: o */
    public ImageView f93818o;

    /* renamed from: p */
    public TextView f93819p;

    /* renamed from: q */
    public ActionView f93820q;

    /* renamed from: r */
    public ActionView f93821r;

    /* renamed from: s */
    public ImageView f93822s;

    /* renamed from: t */
    public TextView f93823t;

    /* renamed from: u */
    public TextView f93824u;

    /* renamed from: v */
    public ImageView f93825v;

    /* renamed from: w */
    public ImageView f93826w;

    /* renamed from: x */
    public FlexboxLayout f93827x;

    /* renamed from: y */
    public TextView f93828y;

    /* renamed from: z */
    public View f93829z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.mine.PersonalInfoFragment$a */
    public class C24630a implements Observer<String> {
        public C24630a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable String homeBackgroundUrl) {
            PersonalInfoFragment.this.m100768Da();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.mine.PersonalInfoFragment$b */
    public class C24631b implements Observer<UserStatistic> {
        public C24631b() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable UserStatistic userStatistic) {
            PersonalInfoFragment.this.m100826ya();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.mine.PersonalInfoFragment$c */
    public class C24632c implements Observer<StatisticCount> {
        public C24632c() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable StatisticCount statisticCount) {
            PersonalInfoFragment.this.m100766Ca();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.mine.PersonalInfoFragment$d */
    public class C24633d implements Observer<AttentionState> {
        public C24633d() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable AttentionState attentionState) {
            PersonalInfoFragment.this.m100849za();
            PersonalInfoFragment.this.m100776Ha();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.mine.PersonalInfoFragment$e */
    public class C24634e implements Observer<Boolean> {
        public C24634e() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Boolean status) {
            PersonalInfoFragment.this.m100836ea(status);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.mine.PersonalInfoFragment$f */
    public class C24635f extends C41850c {
        public C24635f(ImageView view) {
            super(view);
        }

        @Override // p1144z3.C41850c, p1144z3.AbstractC41857j
        /* renamed from: w */
        public void mo53587u(Bitmap bitmap) {
            super.mo53587u(bitmap);
            if (bitmap != null) {
                PersonalInfoFragment.this.m100770Ea(bitmap);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.mine.PersonalInfoFragment$g */
    public class C24636g extends AbstractC41853f<MaterialButton, Drawable> {

        /* renamed from: h */
        public final /* synthetic */ MaterialButton f93836h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C24636g(MaterialButton view, final MaterialButton val$btnCertificate) {
            super(view);
            this.f93836h = val$btnCertificate;
        }

        @Override // p1144z3.AbstractC41853f
        /* renamed from: l */
        public void mo5113l(@Nullable Drawable placeholder) {
            this.f93836h.setIcon(null);
        }

        @Override // p1144z3.InterfaceC41863p
        /* renamed from: u, reason: merged with bridge method [inline-methods] */
        public void mo5112b(@NonNull Drawable resource, @Nullable InterfaceC0070f<? super Drawable> transition) {
            this.f93836h.setIcon(resource);
        }

        @Override // p1144z3.InterfaceC41863p
        /* renamed from: o */
        public void mo5114o(@Nullable Drawable errorDrawable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.mine.PersonalInfoFragment$h */
    public class ViewOnClickListenerC24637h implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f93838a;

        public ViewOnClickListenerC24637h(final PopupWindow val$pw) {
            this.f93838a = val$pw;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            this.f93838a.dismiss();
            PersonalInfoFragment.this.f93800V.m100940x(PersonalInfoFragment.this);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.mine.PersonalInfoFragment$i */
    public class C24638i implements Observer<InterfaceC2930m.a> {
        public C24638i() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable InterfaceC2930m.a insets) {
            PersonalInfoFragment.this.m100831V9(insets);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.mine.PersonalInfoFragment$j */
    public class C24639j implements AppBarLayout.OnOffsetChangedListener {
        public C24639j() {
        }

        @Override // com.google.android.material.appbar.AppBarLayout.OnOffsetChangedListener, com.google.android.material.appbar.AppBarLayout.BaseOnOffsetChangedListener
        public void onOffsetChanged(AppBarLayout appBarLayout, int verticalOffset) {
            if (PersonalInfoFragment.this.f93801W != null && PersonalInfoFragment.this.f93801W.isAdded()) {
                PersonalInfoFragment.this.f93801W.m80406s9();
            }
            float fAbs = Math.abs(verticalOffset) / (appBarLayout.getHeight() - PersonalInfoFragment.this.f93811h.getMinimumHeight());
            float f11 = 1.0f - fAbs;
            PersonalInfoFragment.this.f93814k.setAlpha(f11);
            PersonalInfoFragment.this.f93812i.setAlpha(f11);
            if (f11 == 0.0f) {
                PersonalInfoFragment.this.f93814k.setVisibility(4);
                PersonalInfoFragment.this.f93812i.setVisibility(4);
            } else {
                PersonalInfoFragment.this.f93814k.setVisibility(0);
                PersonalInfoFragment.this.f93812i.setVisibility(0);
            }
            PersonalInfoFragment.this.f93816m.setAlpha(fAbs);
            PersonalInfoFragment.this.f93819p.setAlpha(fAbs);
            if (fAbs == 0.0f) {
                PersonalInfoFragment.this.f93816m.setVisibility(4);
                PersonalInfoFragment.this.f93819p.setVisibility(4);
            } else {
                PersonalInfoFragment.this.f93816m.setVisibility(0);
                PersonalInfoFragment.this.f93819p.setVisibility(0);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.mine.PersonalInfoFragment$k */
    public class ViewOnClickListenerC24640k implements View.OnClickListener {
        public ViewOnClickListenerC24640k() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C33960f.m137133i()) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            int id2 = v11.getId();
            if (id2 != C8207R.id.left_action && id2 != C8207R.id.action_back) {
                if (id2 == C8207R.id.right_action) {
                    PersonalInfoFragment.this.m100794Ra();
                } else if (id2 == C8207R.id.right_action2) {
                    PersonalInfoFragment.this.m100842qa();
                } else if (id2 == C8207R.id.iv_avatar) {
                    PersonalInfoFragment.this.m100820ta();
                } else if (id2 == C8207R.id.unit_dept_view) {
                    PersonalInfoFragment.this.m100843ra();
                } else if (id2 == C8207R.id.internalLetterView) {
                    PersonalInfoFragment.this.m100845ua();
                } else if (id2 == C8207R.id.phone_number_view) {
                    PersonalInfoFragment.this.m100833Y9();
                } else if (id2 == C8207R.id.attention_view) {
                    PersonalInfoFragment.this.m100799X9();
                } else if (id2 == C8207R.id.fans_view) {
                    PersonalInfoFragment.this.m100800Z9();
                } else if (id2 == C8207R.id.great_view) {
                    PersonalInfoFragment.this.m100802da();
                } else if (id2 == C8207R.id.btn_attention) {
                    PersonalInfoFragment.this.m100832W9();
                } else if (id2 == C8207R.id.btn_send_message) {
                    PersonalInfoFragment.this.m100846va();
                }
            } else {
                PersonalInfoFragment.this.getActivity().onBackPressed();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.mine.PersonalInfoFragment$l */
    public class ViewOnLongClickListenerC24641l implements View.OnLongClickListener {
        public ViewOnLongClickListenerC24641l() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v11) {
            NBSActionInstrumentation.onLongClickEventEnter(v11);
            if (v11 == PersonalInfoFragment.this.f93795Q) {
                PersonalInfoFragment.this.m100844sa();
                NBSActionInstrumentation.onLongClickEventExit();
                return true;
            }
            NBSActionInstrumentation.onLongClickEventExit();
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.mine.PersonalInfoFragment$m */
    public class C24642m implements Observer<C32518b<TMsg<UserProfile>>> {
        public C24642m() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TMsg<UserProfile>> apiResponse) {
            if (apiResponse.m132375f()) {
                if (C33960f.m137127c(PersonalInfoFragment.this.f93823t.getText())) {
                    PersonalInfoFragment.this.f93823t.setText(C25727R.string.loading);
                    return;
                }
                return;
            }
            if (apiResponse.m132376g()) {
                TMsg<UserProfile> tMsg = apiResponse.f125855c;
                if (tMsg == null) {
                    C6518a.m23606k(PersonalInfoFragment.this.getContext(), C41628a.m168537a(new ApiDataEmptyException())).m23623s();
                    return;
                }
                if (tMsg.getResult() == 1) {
                    UserProfile msg = tMsg.getMsg();
                    if (msg != null) {
                        PersonalInfoFragment.this.f93800V.m100906Q().setValue(msg);
                        return;
                    }
                    return;
                }
                C6518a.m23606k(PersonalInfoFragment.this.getContext(), tMsg.getErrorMsg()).m23623s();
                return;
            }
            if (apiResponse.m132373d()) {
                C6518a.m23606k(PersonalInfoFragment.this.getContext(), C41628a.m168537a(apiResponse.f125856d)).m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.mine.PersonalInfoFragment$n */
    public class C24643n implements Observer<UserProfile> {
        public C24643n() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable UserProfile personalInfo) {
            if (personalInfo == null) {
                return;
            }
            PersonalInfoFragment.this.m100778Ia();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.mine.PersonalInfoFragment$o */
    public class C24644o implements Observer<String> {
        public C24644o() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(String remark) {
            PersonalInfoFragment.this.m100776Ha();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.mine.PersonalInfoFragment$p */
    public class C24645p implements Observer<UserUnit> {
        public C24645p() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable UserUnit unitPrivacyConfig) throws NumberFormatException {
            PersonalInfoFragment.this.m100790Pa();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.mine.PersonalInfoFragment$q */
    public class C24646q implements Observer<List<UserUnitClass>> {
        public C24646q() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<UserUnitClass> userUnitClasses) throws NumberFormatException {
            PersonalInfoFragment.this.m100790Pa();
        }
    }

    /* renamed from: Aa */
    private void m100762Aa() {
        String strM100895G = this.f93800V.m100895G();
        if (strM100895G != null) {
            strM100895G = ImageUrlBuilder.m98169l(strM100895G).m98180k(1080).m98171b();
        }
        ComponentCallbacks2C5403c.m17355F(this.f93822s).load(strM100895G).mo18336x0(C8207R.drawable.ic_avatar_75dp).m17547m1(this.f93822s);
        ComponentCallbacks2C5403c.m17355F(this.f93817n).load(strM100895G).mo18336x0(C8207R.drawable.ic_avatar_75dp).m17547m1(this.f93817n);
        if (strM100895G == null || this.f93800V.m100902M().getValue() != null) {
            return;
        }
        this.f93800V.m100902M().setValue(null);
    }

    /* renamed from: Ba */
    private void m100764Ba() {
        this.f93827x.removeAllViews();
        UserProfile value = this.f93800V.m100906Q().getValue();
        List<Certificate> certificates = value != null ? value.getCertificates() : null;
        if (certificates == null || certificates.isEmpty()) {
            return;
        }
        ArrayList<Certificate> arrayList = new ArrayList(certificates.subList(0, Math.min(certificates.size(), 3)));
        for (Certificate certificate : arrayList) {
            MaterialButton materialButton = (MaterialButton) LayoutInflater.from(requireContext()).inflate(C8207R.layout.view_certificate, (ViewGroup) this.f93827x, false);
            int iApplyDimension = (int) TypedValue.applyDimension(1, 12.0f, getResources().getDisplayMetrics());
            ComponentCallbacks2C5403c.m17355F(materialButton).mo17593u().load(certificate.getIcon()).mo18334w0(iApplyDimension, iApplyDimension).m17544j1(new C24636g(materialButton, materialButton));
            materialButton.setText(certificate.getCertificate());
            this.f93827x.addView(materialButton);
        }
        if (certificates.size() > arrayList.size()) {
            MaterialButton materialButton2 = (MaterialButton) LayoutInflater.from(requireContext()).inflate(C8207R.layout.view_certificate, (ViewGroup) this.f93827x, false);
            materialButton2.setId(C8207R.id.user_profile_certificate_more);
            materialButton2.setText(C8207R.string.personal_certificate_more);
            materialButton2.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.study.mine.t
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PersonalInfoFragment.m100810m9(this.f93971a, view);
                }
            });
            this.f93827x.addView(materialButton2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ca */
    public void m100766Ca() {
        String strM100901L = this.f93800V.m100901L();
        if (Objects.equals(strM100901L, this.f93783E.getText().toString())) {
            return;
        }
        this.f93783E.setText(strM100901L);
        C0111a.m559a(this.f93783E);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Da */
    public void m100768Da() {
        String value = this.f93800V.m100902M().getValue();
        if (value != null) {
            C26119y.m106940p(getContext(), ImageUrlBuilder.m98169l(value).m98180k(1080).m98171b(), this.f93809f);
            return;
        }
        String strM100895G = this.f93800V.m100895G();
        if (strM100895G == null) {
            m100770Ea(NBSBitmapFactoryInstrumentation.decodeResource(getResources(), C8207R.drawable.ic_avatar_75dp));
        } else {
            ComponentCallbacks2C5403c.m17356G(this).mo17592t().load(ImageUrlBuilder.m98169l(strM100895G).m98180k(1080).m98171b()).m17544j1(new C24635f(this.f93809f));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ea */
    public void m100770Ea(Bitmap bitmap) {
        this.f93809f.setImageBitmap(bitmap);
        Blurry.with(getContext()).async().radius(10).sampling(3).from(bitmap).into(this.f93809f);
    }

    /* renamed from: Fa */
    private void m100772Fa() {
        String strM100903N = this.f93800V.m100903N();
        this.f93793O.setText(strM100903N);
        this.f93792N.setVisibility(strM100903N != null ? 0 : 8);
    }

    /* renamed from: Ga */
    private void m100774Ga() {
        String strM100897H = this.f93800V.m100897H();
        this.f93828y.setText(strM100897H);
        if (C33960f.m137127c(strM100897H)) {
            this.f93828y.setVisibility(8);
        } else {
            this.f93828y.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ha */
    public void m100776Ha() {
        AttentionState value = this.f93800V.m100893F().getValue();
        String value2 = (value == null || !value.isFollower()) ? null : this.f93800V.m100909T().getValue();
        if (C0117a.m582d(value2)) {
            this.f93823t.setText(this.f93800V.m100904O());
            this.f93824u.setText((CharSequence) null);
            this.f93824u.setVisibility(8);
        } else {
            this.f93823t.setText(value2);
            this.f93824u.setText(getString(C8207R.string.personal_label_name) + this.f93800V.m100904O());
            this.f93824u.setVisibility(0);
        }
        this.f93819p.setText(this.f93800V.m100905P());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ia */
    public void m100778Ia() {
        if (this.f93800V.m100921h0()) {
            getView().setSystemUiVisibility(getView().getSystemUiVisibility() | 8192);
            this.f93798T.setVisibility(0);
            return;
        }
        this.f93798T.setVisibility(8);
        this.f93800V.m100930r0();
        this.f93800V.m100937v0();
        this.f93800V.m100935u0();
        this.f93800V.m100928p0();
        this.f93800V.m100939w0();
        this.f93800V.m100933t0();
        this.f93800V.m100927o0();
        m100788Oa();
        m100762Aa();
        m100792Qa();
        m100776Ha();
        m100783La();
        m100764Ba();
        m100780Ja();
        m100774Ga();
        m100772Fa();
        m100847wa();
        m100848xa();
        m100828Ka();
        int height = getView().findViewById(C8207R.id.main).getHeight() - this.f93811h.getMinimumHeight();
        DynamicFragment dynamicFragmentM80399p9 = DynamicFragment.m80399p9(DynamicFragment.Params.create(this.f93800V.m100908S()));
        this.f93801W = dynamicFragmentM80399p9;
        dynamicFragmentM80399p9.m80405r9(height);
        getChildFragmentManager().beginTransaction().replace(C8207R.id.list_view_layout, this.f93801W).commit();
    }

    /* renamed from: Ja */
    private void m100780Ja() {
        String strM100907R = this.f93800V.m100891D0() ? this.f93800V.m100907R() : null;
        this.f93796R.setText(strM100907R);
        this.f93795Q.setVisibility(!C33960f.m137127c(strM100907R) ? 0 : 8);
        m100796Sa();
    }

    /* renamed from: La */
    private void m100783La() {
        int iM100911V = this.f93800V.m100911V();
        if (iM100911V == 1) {
            this.f93825v.setImageResource(C8207R.drawable.ic_sex_male);
            this.f93825v.setVisibility(0);
        } else if (iM100911V != 0) {
            this.f93825v.setVisibility(8);
        } else {
            this.f93825v.setImageResource(C8207R.drawable.ic_sex_female);
            this.f93825v.setVisibility(0);
        }
    }

    /* renamed from: Oa */
    private void m100788Oa() {
        this.f93814k.setText(this.f93800V.m100913X());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Pa */
    public void m100790Pa() throws NumberFormatException {
        TransitionManager.beginDelayedTransition(this.f93789K);
        if (this.f93800V.m100915Z().getValue() == null) {
            this.f93790L.setVisibility(8);
            this.f93794P.setVisibility(8);
            m100796Sa();
            this.f93800V.m100937v0();
            return;
        }
        if (this.f93800V.m100914Y().getValue() == null) {
            this.f93800V.m100935u0();
        }
        String strM100916a0 = this.f93800V.m100916a0();
        this.f93791M.setText(strM100916a0);
        if (C33960f.m137127c(strM100916a0)) {
            this.f93790L.setVisibility(8);
            this.f93794P.setVisibility(8);
        } else {
            if (this.f93800V.m100924k0()) {
                this.f93791M.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.arrow_right_12, 0);
                this.f93790L.setOnClickListener(this.f93805a0);
            } else {
                this.f93791M.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
                this.f93790L.setOnClickListener(null);
            }
            this.f93790L.setVisibility(0);
            this.f93794P.setVisibility(0);
        }
        m100796Sa();
    }

    /* renamed from: Qa */
    private void m100792Qa() {
        if (!this.f93800V.m100920g0()) {
            this.f93826w.setImageResource(C8207R.drawable.uncertified_20);
            this.f93818o.setImageResource(C8207R.drawable.uncertified_20);
            this.f93826w.setVisibility(0);
            this.f93818o.setVisibility(0);
            return;
        }
        this.f93800V.m100906Q().getValue();
        this.f93826w.setImageResource(C8207R.drawable.certified_20);
        this.f93818o.setImageResource(C8207R.drawable.certified_20);
        this.f93818o.setVisibility(0);
        this.f93826w.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ra */
    public void m100794Ra() {
        this.f93800V.m100889C0(this);
    }

    /* renamed from: Sa */
    private void m100796Sa() {
        if (this.f93790L.getVisibility() == 8 && this.f93794P.getVisibility() == 8 && this.f93795Q.getVisibility() == 8) {
            m100830Ta(true);
        } else {
            this.f93800V.m100923j0().observe(getViewLifecycleOwner(), new Observer() { // from class: com.chaoxing.study.mine.p
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    PersonalInfoFragment.m100812n9(this.f93967a, (Boolean) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: X9 */
    public void m100799X9() {
        this.f93800V.m100939w0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Z9 */
    public void m100800Z9() {
        this.f93800V.m100939w0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: aa */
    public void m100801aa() {
        if (this.f93827x.getFlexItemCount() < 2 || this.f93827x.getFlexLines().size() <= 1) {
            return;
        }
        FlexboxLayout flexboxLayout = this.f93827x;
        if (flexboxLayout.mo107406b(flexboxLayout.getFlexItemCount() - 1).getId() != C8207R.id.user_profile_certificate_more) {
            MaterialButton materialButton = (MaterialButton) LayoutInflater.from(requireContext()).inflate(C8207R.layout.view_certificate, (ViewGroup) this.f93827x, false);
            materialButton.setId(C8207R.id.user_profile_certificate_more);
            materialButton.setText(C8207R.string.personal_certificate_more);
            materialButton.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.study.mine.u
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PersonalInfoFragment.m100809l9(this.f93972a, view);
                }
            });
            this.f93827x.addView(materialButton);
            return;
        }
        int iM107531c = this.f93827x.getFlexLines().get(0).m107531c() > 1 ? 1 : 0;
        for (int i11 = 1; i11 < this.f93827x.getFlexLines().size(); i11++) {
            iM107531c += this.f93827x.getFlexLines().get(i11).m107531c();
        }
        FlexboxLayout flexboxLayout2 = this.f93827x;
        flexboxLayout2.removeViews(flexboxLayout2.getFlexItemCount() - iM107531c, iM107531c - 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: da */
    public void m100802da() {
        this.f93800V.m100933t0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: fa */
    public void m100803fa() {
        this.f93800V.m100929q0().observe(getViewLifecycleOwner(), new C24642m());
    }

    /* renamed from: ga */
    public static PersonalInfoFragment m100804ga(Bundle args) {
        PersonalInfoFragment personalInfoFragment = new PersonalInfoFragment();
        personalInfoFragment.setArguments(args);
        return personalInfoFragment;
    }

    /* renamed from: ia */
    private void m100805ia() {
        this.f93800V.m100902M().observe(getViewLifecycleOwner(), new C24630a());
    }

    /* renamed from: ja */
    private void m100807ja() {
        this.f93800V.m100906Q().observe(getViewLifecycleOwner(), new C24643n());
    }

    /* renamed from: ma */
    private void m100811ma() {
        this.f93800V.m100912W().observe(getViewLifecycleOwner(), new C24632c());
    }

    /* renamed from: pa */
    private void m100815pa() {
        this.f93800V.m100917b0().observe(getViewLifecycleOwner(), new C24631b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ta */
    public void m100820ta() {
        String strM100895G = this.f93800V.m100895G();
        if (strM100895G == null) {
            return;
        }
        C24703x.m101064h(this, ImageUrlBuilder.m98169l(strM100895G).m98176g().m98171b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ya */
    public void m100826ya() {
        String strM100892E = this.f93800V.m100892E();
        if (!Objects.equals(strM100892E, this.f93779A.getText().toString())) {
            this.f93779A.setText(strM100892E);
            C0111a.m559a(this.f93779A);
        }
        String strM100900K = this.f93800V.m100900K();
        if (Objects.equals(strM100900K, this.f93781C.getText().toString())) {
            return;
        }
        this.f93781C.setText(strM100900K);
        C0111a.m559a(this.f93781C);
    }

    /* renamed from: Ka */
    public final void m100828Ka() {
        this.f93800V.m100931s0();
    }

    /* renamed from: W9 */
    public final void m100832W9() {
        if (this.f93800V.m100893F().getValue() == null) {
            this.f93800V.m100927o0();
        } else {
            this.f93800V.m100936v(this, 65504);
        }
    }

    /* renamed from: ba */
    public String m100834ba() {
        PersonalInfoViewModel personalInfoViewModel = this.f93800V;
        return personalInfoViewModel != null ? personalInfoViewModel.m100904O() : "";
    }

    /* renamed from: ca */
    public int m100835ca() {
        return this.f93807c0;
    }

    /* renamed from: ha */
    public final void m100837ha() {
        this.f93800V.m100893F().observe(getViewLifecycleOwner(), new C24633d());
    }

    /* renamed from: ka */
    public final void m100838ka() {
        this.f93800V.m100909T().observe(getViewLifecycleOwner(), new C24644o());
    }

    /* renamed from: la */
    public final void m100839la() {
        this.f93800V.m100910U().observe(getViewLifecycleOwner(), new C24634e());
    }

    /* renamed from: na */
    public final void m100840na() {
        this.f93800V.m100914Y().observe(getViewLifecycleOwner(), new C24646q());
    }

    /* renamed from: oa */
    public final void m100841oa() {
        this.f93800V.m100915Z().observe(getViewLifecycleOwner(), new C24645p());
    }

    /* renamed from: qa */
    public final void m100842qa() {
        if (this.f93800V.m100906Q().getValue() != null) {
            Pager pagerM165652k = C40780g.m165652k();
            Context contextRequireContext = requireContext();
            UserProfile value = this.f93800V.m100906Q().getValue();
            Objects.requireNonNull(value);
            this.f93808e.launch(pagerM165652k.mo91063d(contextRequireContext, new UserSettingsParams(value.getPuid())));
        }
    }

    /* renamed from: ra */
    public final void m100843ra() {
        if (Build.VERSION.SDK_INT <= 28) {
            getView().setSystemUiVisibility(getView().getSystemUiVisibility() | 8192);
        }
        getActivity().getSupportFragmentManager().beginTransaction().setCustomAnimations(C8096R.anim.cl_activity_slide_in_right, 0, 0, C8096R.anim.cl_activity_slide_out_right).add(C8207R.id.fragment_container, UnitDeptListFragment.m100996m9()).addToBackStack(UnitDeptListFragment.class.getName()).commit();
        if (getActivity() instanceof BaseActivity) {
            C8121c.m31110c((BaseActivity) getActivity()).m31129n(false);
        }
    }

    /* renamed from: sa */
    public final void m100844sa() {
        FrameLayout frameLayout = new FrameLayout(getContext());
        frameLayout.setBackgroundDrawable(getResources().getDrawable(C8207R.drawable.ic_popupwindow_background));
        TextView textView = new TextView(getContext());
        textView.setTextColor(-1);
        textView.setTextSize(12.0f);
        textView.setText(R.string.copy);
        int iApplyDimension = (int) TypedValue.applyDimension(1, 13.0f, getResources().getDisplayMetrics());
        textView.setPadding(iApplyDimension, 0, iApplyDimension, 0);
        frameLayout.addView(textView);
        PopupWindow popupWindow = new PopupWindow((View) frameLayout, -2, -2, true);
        popupWindow.setBackgroundDrawable(new ColorDrawable(0));
        popupWindow.setOutsideTouchable(true);
        frameLayout.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        int measuredWidth = frameLayout.getMeasuredWidth();
        int measuredHeight = frameLayout.getMeasuredHeight();
        this.f93796R.getWidth();
        popupWindow.showAsDropDown(this.f93796R, (this.f93796R.getWidth() - measuredWidth) / 2, (-(this.f93796R.getHeight() + measuredHeight)) - ((int) TypedValue.applyDimension(1, 3.0f, getResources().getDisplayMetrics())));
        textView.setOnClickListener(new ViewOnClickListenerC24637h(popupWindow));
    }

    /* renamed from: ua */
    public final void m100845ua() {
        this.f93800V.m100943y0(this);
    }

    /* renamed from: wa */
    public final void m100847wa() {
        this.f93787I.setVisibility(this.f93800V.m100918d0() ? 0 : 8);
    }

    /* renamed from: xa */
    public final void m100848xa() {
        this.f93788J.setVisibility(this.f93800V.m100919f0() ? 0 : 8);
    }

    /* renamed from: za */
    public final void m100849za() {
        AttentionState value = this.f93800V.m100893F().getValue();
        if (value == null) {
            return;
        }
        if (value.isFollower() && value.isFollowed()) {
            this.f93784F.setText(C8207R.string.personal_info_mutual_attention);
            this.f93784F.setTextColor(-1140850689);
            this.f93784F.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
            this.f93784F.setBackgroundResource(C8207R.drawable.personal_info_btn_attention2);
            this.f93785G.setVisibility(8);
        } else if (value.isFollower()) {
            this.f93784F.setText(C8207R.string.personal_info_followed);
            this.f93784F.setTextColor(-1140850689);
            this.f93784F.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
            this.f93784F.setBackgroundResource(C8207R.drawable.personal_info_btn_attention2);
            this.f93785G.setVisibility(8);
        } else {
            this.f93784F.setText(C8207R.string.user_label_follow);
            this.f93784F.setTextColor(-1);
            this.f93784F.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.ic_plus_12dp, 0, 0, 0);
            this.f93784F.setBackgroundResource(C8207R.drawable.personal_info_btn_attention);
            this.f93785G.setVisibility(value.isFollowed() ? 0 : 8);
        }
        this.f93784F.setVisibility(0);
    }

    /* renamed from: Na */
    private void m100786Na() {
        m100829Ma();
        this.f93802X = this.f93813j.getPaddingTop();
        this.f93803Y = getView().getPaddingBottom();
        if (getActivity() instanceof InterfaceC2930m) {
            ((InterfaceC2930m) getActivity()).mo4115L0().observe(getViewLifecycleOwner(), new C24638i());
        }
    }

    /* renamed from: l9 */
    public static /* synthetic */ void m100809l9(PersonalInfoFragment personalInfoFragment, View view) {
        personalInfoFragment.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        Pager pagerM165652k = C40780g.m165652k();
        Context contextRequireContext = personalInfoFragment.requireContext();
        UserProfile value = personalInfoFragment.f93800V.m100906Q().getValue();
        Objects.requireNonNull(value);
        personalInfoFragment.startActivity(pagerM165652k.mo91060a(contextRequireContext, new PersonalCertificatesParams(value.getPuid())));
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: m9 */
    public static /* synthetic */ void m100810m9(PersonalInfoFragment personalInfoFragment, View view) {
        personalInfoFragment.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        personalInfoFragment.startActivity(C40780g.m165652k().mo91060a(personalInfoFragment.requireContext(), new PersonalCertificatesParams(personalInfoFragment.f93800V.m100906Q().getValue().getPuid())));
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: n9 */
    public static /* synthetic */ void m100812n9(PersonalInfoFragment personalInfoFragment, Boolean bool) {
        personalInfoFragment.getClass();
        personalInfoFragment.m100830Ta(bool.booleanValue());
    }

    /* renamed from: Ma */
    public void m100829Ma() {
        getView().setSystemUiVisibility(getView().getSystemUiVisibility() & (-8193));
    }

    /* renamed from: Ta */
    public final void m100830Ta(boolean isGone) {
        int i11 = -((int) TypedValue.applyDimension(1, 15.0f, getResources().getDisplayMetrics()));
        if (isGone) {
            C6335d.m22919d().m23008u().mo22909i("TAG", "updateContactViewLayout isShieldingMe isGone");
            this.f93789K.setVisibility(8);
        } else {
            this.f93789K.setVisibility(0);
            this.f93789K.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
            int measuredHeight = this.f93789K.getMeasuredHeight();
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f93789K.getLayoutParams();
            marginLayoutParams.topMargin = (-measuredHeight) / 2;
            this.f93789K.setLayoutParams(marginLayoutParams);
            i11 = marginLayoutParams.topMargin;
        }
        int iApplyDimension = (int) TypedValue.applyDimension(1, 10.0f, getResources().getDisplayMetrics());
        View view = this.f93812i;
        view.setPadding(view.getPaddingLeft(), this.f93812i.getPaddingTop(), this.f93812i.getPaddingRight(), iApplyDimension + (-i11));
    }

    /* renamed from: V9 */
    public final void m100831V9(InterfaceC2930m.a insets) {
        View view = getView();
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), this.f93803Y + insets.f2962a.bottom);
        View view2 = this.f93813j;
        view2.setPadding(view2.getPaddingLeft(), this.f93802X + insets.f2962a.top, this.f93813j.getPaddingRight(), this.f93813j.getPaddingBottom());
        this.f93813j.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        int measuredHeight = this.f93813j.getMeasuredHeight();
        View view3 = this.f93812i;
        view3.setPadding(view3.getPaddingLeft(), measuredHeight, this.f93812i.getPaddingRight(), this.f93812i.getPaddingBottom());
        this.f93811h.setMinimumHeight(measuredHeight + (-((ViewGroup.MarginLayoutParams) this.f93797S.getLayoutParams()).topMargin));
        this.f93798T.setPadding(0, insets.f2962a.top, 0, 0);
    }

    /* renamed from: Y9 */
    public final void m100833Y9() {
        C24703x.m101058b(getContext(), this.f93800V.m100907R());
    }

    /* renamed from: ea */
    public final void m100836ea(Boolean status) {
        if (status.booleanValue()) {
            this.f93800V.m100923j0().observe(getViewLifecycleOwner(), new Observer() { // from class: com.chaoxing.study.mine.v
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    this.f93973a.f93786H.setVisibility(((Boolean) obj).booleanValue() ? 8 : 0);
                }
            });
        } else {
            this.f93786H.setVisibility(8);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        String string;
        String string2;
        super.onActivityCreated(savedInstanceState);
        C35166f.m139711t();
        this.f93800V = (PersonalInfoViewModel) new ViewModelProvider(getActivity()).get(PersonalInfoViewModel.class);
        this.f93802X = this.f93813j.getPaddingTop();
        this.f93803Y = getView().getPaddingBottom();
        m100786Na();
        m100796Sa();
        Bundle arguments = getArguments();
        if (arguments != null) {
            string = arguments.getString("puid");
            string2 = arguments.getString("uid");
        } else {
            string = null;
            string2 = null;
        }
        if (C33960f.m137127c(string) && C33960f.m137127c(string2)) {
            getActivity().finish();
            return;
        }
        this.f93800V.m100885A0(string);
        this.f93800V.m100887B0(string2);
        m100788Oa();
        m100807ja();
        m100838ka();
        m100841oa();
        m100840na();
        m100805ia();
        m100815pa();
        m100811ma();
        m100837ha();
        m100839la();
        if (this.f93800V.m100906Q().getValue() != null) {
            m100778Ia();
        } else {
            m100803fa();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        AttentionState value;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 65504) {
            this.f93807c0 = resultCode;
            if (resultCode != 0 && (value = this.f93800V.m100893F().getValue()) != null) {
                value.setFollower(!value.isFollower());
                this.f93800V.m100893F().setValue(value);
                m100828Ka();
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.f93808e = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.chaoxing.study.mine.s
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                this.f93970a.m100803fa();
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_personal_info, container, false);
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

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        this.f93809f = (ImageView) view.findViewById(C8207R.id.iv_background);
        m100770Ea(NBSBitmapFactoryInstrumentation.decodeResource(getResources(), C8207R.drawable.ic_avatar_75dp));
        AppBarLayout appBarLayout = (AppBarLayout) view.findViewById(C8207R.id.app_bar);
        this.f93810g = appBarLayout;
        appBarLayout.addOnOffsetChangedListener(this.f93804Z);
        this.f93811h = (CollapsingToolbarLayout) view.findViewById(C8207R.id.collapsing_toolbar);
        this.f93812i = view.findViewById(C8207R.id.header_content);
        this.f93813j = view.findViewById(C8207R.id.toolbar);
        this.f93814k = (TextView) view.findViewById(C8207R.id.tv_title);
        ActionView actionView = (ActionView) this.f93813j.findViewById(C8207R.id.left_action);
        this.f93815l = actionView;
        actionView.setOnClickListener(this.f93805a0);
        View viewFindViewById = this.f93813j.findViewById(C8207R.id.left_avatar);
        this.f93816m = viewFindViewById;
        viewFindViewById.setOnClickListener(this.f93805a0);
        this.f93817n = (ImageView) this.f93813j.findViewById(C8207R.id.left_iv_avatar);
        ImageView imageView = (ImageView) this.f93813j.findViewById(C8207R.id.leftIvCertified);
        this.f93818o = imageView;
        imageView.setVisibility(8);
        this.f93819p = (TextView) this.f93813j.findViewById(C8207R.id.left_tv_action_text);
        ActionView actionView2 = (ActionView) this.f93813j.findViewById(C8207R.id.right_action);
        this.f93820q = actionView2;
        actionView2.setActionIcon(C8207R.drawable.ic_share_white);
        this.f93820q.setVisibility(0);
        this.f93820q.setOnClickListener(this.f93805a0);
        ActionView actionView3 = (ActionView) this.f93813j.findViewById(C8207R.id.right_action2);
        this.f93821r = actionView3;
        actionView3.setActionIcon(C8207R.drawable.ic_menu_list_24dp_white);
        this.f93821r.setOnClickListener(this.f93805a0);
        ImageView imageView2 = (ImageView) view.findViewById(C8207R.id.iv_avatar);
        this.f93822s = imageView2;
        imageView2.setOnClickListener(this.f93805a0);
        this.f93823t = (TextView) view.findViewById(C8207R.id.tvRemark);
        this.f93824u = (TextView) view.findViewById(C8207R.id.tvName);
        this.f93825v = (ImageView) view.findViewById(C8207R.id.iv_sex);
        ImageView imageView3 = (ImageView) view.findViewById(C8207R.id.ivCertified);
        this.f93826w = imageView3;
        imageView3.setVisibility(8);
        FlexboxLayout flexboxLayout = (FlexboxLayout) view.findViewById(C8207R.id.fbCertificates);
        this.f93827x = flexboxLayout;
        flexboxLayout.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.chaoxing.study.mine.q
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view2, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
                PersonalInfoFragment personalInfoFragment = this.f93968a;
                personalInfoFragment.f93827x.post(new Runnable() { // from class: com.chaoxing.study.mine.r
                    @Override // java.lang.Runnable
                    public final void run() {
                        personalInfoFragment.m100801aa();
                    }
                });
            }
        });
        TextView textView = (TextView) view.findViewById(C8207R.id.tv_me);
        this.f93828y = textView;
        textView.setVisibility(8);
        View viewFindViewById2 = view.findViewById(C8207R.id.attention_view);
        this.f93829z = viewFindViewById2;
        viewFindViewById2.setOnClickListener(this.f93805a0);
        this.f93779A = (TextView) view.findViewById(C8207R.id.tv_attention);
        View viewFindViewById3 = view.findViewById(C8207R.id.fans_view);
        this.f93780B = viewFindViewById3;
        viewFindViewById3.setOnClickListener(this.f93805a0);
        this.f93781C = (TextView) view.findViewById(C8207R.id.tv_fans);
        View viewFindViewById4 = view.findViewById(C8207R.id.great_view);
        this.f93782D = viewFindViewById4;
        viewFindViewById4.setOnClickListener(this.f93805a0);
        this.f93783E = (TextView) view.findViewById(C8207R.id.tv_great);
        TextView textView2 = (TextView) view.findViewById(C8207R.id.btn_attention);
        this.f93784F = textView2;
        textView2.setOnClickListener(this.f93805a0);
        this.f93784F.setVisibility(8);
        TextView textView3 = (TextView) view.findViewById(C8207R.id.tv_fans_status);
        this.f93785G = textView3;
        textView3.setVisibility(8);
        TextView textView4 = (TextView) view.findViewById(C8207R.id.btn_send_message);
        this.f93786H = textView4;
        textView4.setOnClickListener(this.f93805a0);
        this.f93786H.setVisibility(8);
        TextView textView5 = (TextView) view.findViewById(C8207R.id.tv_caution_account_freeze);
        this.f93787I = textView5;
        textView5.setVisibility(8);
        TextView textView6 = (TextView) view.findViewById(C8207R.id.tv_caution_added_to_blacklist);
        this.f93788J = textView6;
        textView6.setVisibility(8);
        CardView cardView = (CardView) view.findViewById(C8207R.id.contact_view);
        this.f93789K = cardView;
        cardView.setVisibility(8);
        View viewFindViewById5 = view.findViewById(C8207R.id.unit_dept_view);
        this.f93790L = viewFindViewById5;
        viewFindViewById5.setVisibility(8);
        this.f93791M = (TextView) view.findViewById(C8207R.id.tv_unit_dept);
        View viewFindViewById6 = view.findViewById(C8207R.id.jobPositionView);
        this.f93792N = viewFindViewById6;
        viewFindViewById6.setVisibility(8);
        this.f93793O = (TextView) view.findViewById(C8207R.id.tvJobPosition);
        View viewFindViewById7 = view.findViewById(C8207R.id.internalLetterView);
        this.f93794P = viewFindViewById7;
        viewFindViewById7.setOnClickListener(this.f93805a0);
        this.f93794P.setVisibility(8);
        View viewFindViewById8 = view.findViewById(C8207R.id.phone_number_view);
        this.f93795Q = viewFindViewById8;
        viewFindViewById8.setVisibility(8);
        this.f93795Q.setOnClickListener(this.f93805a0);
        this.f93795Q.setOnLongClickListener(this.f93806b0);
        this.f93796R = (TextView) view.findViewById(C8207R.id.tv_phone_number);
        this.f93797S = view.findViewById(C8207R.id.list_view_layout);
        View viewFindViewById9 = view.findViewById(C8207R.id.logout_cover);
        this.f93798T = viewFindViewById9;
        viewFindViewById9.setVisibility(8);
        ActionView actionView4 = (ActionView) view.findViewById(C8207R.id.action_back);
        this.f93799U = actionView4;
        actionView4.setOnClickListener(this.f93805a0);
    }

    /* renamed from: va */
    public final void m100846va() {
        int i11;
        ChatCourseInfo chatCourseInfo;
        int i12;
        C35166f.m139712u();
        Bundle arguments = getArguments();
        if (arguments != null) {
            i11 = arguments.getInt(C10883e.f36843a);
            i12 = arguments.getInt(C10883e.f36845b);
            chatCourseInfo = (ChatCourseInfo) arguments.getParcelable("clazzData");
        } else {
            i11 = 0;
            chatCourseInfo = null;
            i12 = 0;
        }
        this.f93800V.m100944z0(this, i11, i12, chatCourseInfo);
    }
}
