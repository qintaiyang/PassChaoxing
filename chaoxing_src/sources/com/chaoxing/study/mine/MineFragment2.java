package com.chaoxing.study.mine;

import android.content.Intent;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.UserProfile;
import com.chaoxing.mobile.mobileoa.schedule.C17267s;
import com.chaoxing.mobile.settings.SwitchAccountActivity;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.C24062c0;
import com.chaoxing.study.account.InterfaceC24057a;
import com.chaoxing.study.account.InterfaceC24063d;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.chaoxing.study.mine.QrcodeDialogFragment;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;
import java.util.Objects;
import jm.C35166f;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import p787nm.C37970a;
import p816oj.C38152b;
import p899qv.C39327a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MineFragment2 extends BaseFragment {

    /* renamed from: e */
    public CToolbar f93572e;

    /* renamed from: f */
    public ScrollView f93573f;

    /* renamed from: g */
    public CardView f93574g;

    /* renamed from: h */
    public ImageView f93575h;

    /* renamed from: i */
    public TextView f93576i;

    /* renamed from: j */
    public TextView f93577j;

    /* renamed from: k */
    public ImageView f93578k;

    /* renamed from: l */
    public CardView f93579l;

    /* renamed from: m */
    public TextView f93580m;

    /* renamed from: n */
    public CardView f93581n;

    /* renamed from: o */
    public CardView f93582o;

    /* renamed from: p */
    public CardView f93583p;

    /* renamed from: q */
    public CardView f93584q;

    /* renamed from: r */
    public CardView f93585r;

    /* renamed from: s */
    public CardView f93586s;

    /* renamed from: t */
    public CardView f93587t;

    /* renamed from: u */
    public MineViewModel f93588u;

    /* renamed from: v */
    public CToolbar.InterfaceC8173c f93589v = new C24577a();

    /* renamed from: w */
    public View.OnClickListener f93590w = new ViewOnClickListenerC24578b();

    /* renamed from: x */
    public InterfaceC24057a f93591x = new C24580d();

    /* renamed from: y */
    public InterfaceC24063d f93592y = new C24581e();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.mine.MineFragment2$a */
    public class C24577a implements CToolbar.InterfaceC8173c {
        public C24577a() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View actionView) {
            if (actionView == toolbar.getLeftAction()) {
                MineFragment2.this.getActivity().onBackPressed();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.mine.MineFragment2$b */
    public class ViewOnClickListenerC24578b implements View.OnClickListener {
        public ViewOnClickListenerC24578b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            int id2 = v11.getId();
            if (id2 == C8207R.id.cv_personal_info) {
                MineFragment2.this.f93588u.m100544o(MineFragment2.this.getActivity());
            } else if (id2 == C8207R.id.tvSwitchAccount) {
                MineFragment2.this.m100523t9();
            } else if (v11 == MineFragment2.this.f93578k) {
                C35166f.m139703l();
                MineFragment2.this.m100509A9();
            } else if (id2 == C8207R.id.cv_schedule) {
                MineFragment2.this.f93588u.m100545p(MineFragment2.this);
            } else if (id2 == C8207R.id.cv_course) {
                MineFragment2.this.f93588u.m100541l(MineFragment2.this.getActivity());
            } else if (id2 == C8207R.id.cv_bookshelf) {
                MineFragment2.this.f93588u.m100538i(MineFragment2.this.getActivity());
            } else if (id2 == C8207R.id.cv_cloud_disk) {
                MineFragment2.this.f93588u.m100539j(MineFragment2.this.getActivity());
            } else if (id2 == C8207R.id.cv_group) {
                MineFragment2.this.f93588u.m100542m(MineFragment2.this.getActivity());
            } else if (id2 == C8207R.id.cv_notebook) {
                MineFragment2.this.f93588u.m100543n(MineFragment2.this.getActivity());
            } else if (id2 == C8207R.id.cv_settings) {
                MineFragment2.this.f93588u.m100546q(MineFragment2.this.getActivity());
            } else if (id2 == C8207R.id.cv_cloud_disk_mirror) {
                MineFragment2.this.f93588u.m100540k(MineFragment2.this.getActivity());
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.mine.MineFragment2$c */
    public class C24579c implements Observer<Boolean> {
        public C24579c() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Boolean aBoolean) {
            MineFragment2.this.f93577j.setVisibility(Objects.equals(aBoolean, Boolean.TRUE) ? 0 : 8);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.mine.MineFragment2$d */
    public class C24580d extends C24062c0 {
        public C24580d() {
        }

        @Override // com.chaoxing.study.account.C24062c0, com.chaoxing.study.account.InterfaceC24057a
        /* renamed from: a */
        public void mo25592a() {
            MineFragment2.this.f93588u.m100547r();
            MineFragment2.this.f93588u.m100536g();
            MineFragment2.this.m100525x9();
        }

        @Override // com.chaoxing.study.account.C24062c0, com.chaoxing.study.account.InterfaceC24057a
        /* renamed from: b */
        public void mo25593b() {
            MineFragment2.this.f93588u.m100547r();
            MineFragment2.this.f93588u.m100537h();
            MineFragment2.this.m100525x9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.mine.MineFragment2$e */
    public class C24581e implements InterfaceC24063d {
        public C24581e() {
        }

        @Override // com.chaoxing.study.account.InterfaceC24063d
        /* renamed from: a */
        public void mo89188a() {
            MineFragment2.this.m100525x9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.mine.MineFragment2$f */
    public class C24582f implements Observer<UserProfile> {
        public C24582f() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable UserProfile userProfile) {
        }
    }

    /* renamed from: p9 */
    private void m100516p9() {
        this.f93572e.setTitle(C8207R.string.mine_me);
        this.f93572e.getLeftAction().setVisibility(8);
        m100520B9();
        this.f93588u.m100547r();
        EventBus.getDefault().register(this);
        m100524v9();
        AccountManager.m97946E().m98021l(this, this.f93591x);
        AccountManager.m97946E().m98023m(this, this.f93592y);
        m100521r9();
        this.f93588u.m100536g();
        m100525x9();
    }

    /* renamed from: q9 */
    public static MineFragment2 m100517q9() {
        return new MineFragment2();
    }

    /* renamed from: w9 */
    private void m100519w9() {
        this.f93576i.setText(this.f93588u.m100533d());
    }

    /* renamed from: B9 */
    public final void m100520B9() {
        this.f93588u.m100535f().observe(getViewLifecycleOwner(), new C24579c());
    }

    /* renamed from: r9 */
    public final void m100521r9() {
        this.f93588u.m100534e().observe(getViewLifecycleOwner(), new C24582f());
    }

    /* renamed from: t9 */
    public final void m100523t9() {
        startActivity(new Intent(requireContext(), (Class<?>) SwitchAccountActivity.class));
    }

    /* renamed from: v9 */
    public final void m100524v9() {
        this.f93585r.setVisibility(C39327a.f142996B ? 0 : 8);
        this.f93583p.setVisibility(C39327a.f143004J ? 0 : 8);
        this.f93586s.setVisibility(C39327a.f143003I ? 0 : 8);
        this.f93584q.setVisibility(AccountManager.m97946E().m98027o0() ? 0 : 8);
    }

    /* renamed from: y9 */
    public final void m100526y9() {
        if (this.f93578k == null) {
            ImageView imageView = new ImageView(getContext());
            this.f93578k = imageView;
            imageView.setContentDescription("二维码");
            int iApplyDimension = (int) TypedValue.applyDimension(1, 40.0f, getResources().getDisplayMetrics());
            this.f93572e.getRightActionLayout().addView(this.f93578k, new ViewGroup.LayoutParams(iApplyDimension, iApplyDimension));
            this.f93578k.setImageResource(C8207R.drawable.ic_qrcode_black);
            this.f93578k.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            this.f93578k.setOnClickListener(this.f93590w);
        }
        if (AccountManager.m97946E().m98012c0()) {
            this.f93578k.setVisibility(8);
        } else {
            this.f93578k.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: A9 */
    public void m100509A9() {
        if (AccountManager.m97946E().m98012c0()) {
            AccountManager.m97946E().m97988O0();
            return;
        }
        UserProfile value = this.f93588u.m100534e().getValue();
        if (value == null) {
            this.f93588u.m100536g();
            return;
        }
        QrcodeDialogFragment qrcodeDialogFragmentM100970r9 = QrcodeDialogFragment.m100970r9(QrcodeDialogFragment.Params.crate(value));
        qrcodeDialogFragmentM100970r9.setCancelable(true);
        qrcodeDialogFragmentM100970r9.show(getChildFragmentManager(), QrcodeDialogFragment.class.getName());
    }

    /* renamed from: u9 */
    private void m100518u9() {
        String pic = AccountManager.m97946E().m97969F().getPic();
        if (C33960f.m137127c(pic)) {
            ComponentCallbacks2C5403c.m17356G(this).mo17512p(Integer.valueOf(C8207R.drawable.ic_avatar_75dp)).m17547m1(this.f93575h);
        } else {
            ComponentCallbacks2C5403c.m17355F(this.f93575h).load(ImageUrlBuilder.m98169l(pic).m98180k(120).m98171b()).mo18336x0(C8207R.drawable.ic_avatar_75dp).m17547m1(this.f93575h);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onBackTop(C38152b event) {
        ScrollView scrollView;
        if (event.m157074a() == 2 && (scrollView = this.f93573f) != null) {
            scrollView.scrollTo(0, 0);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.f93588u = (MineViewModel) new ViewModelProvider(this).get(MineViewModel.class);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_mine2, container, false);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        EventBus.getDefault().unregister(this);
        AccountManager.m97946E().m97972G0(this.f93591x);
        AccountManager.m97946E().m97974H0(this);
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        m100527z9();
        this.f93588u.m100547r();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onUpdateConfig(C37970a event) {
        m100524v9();
    }

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        CToolbar cToolbar = (CToolbar) view.findViewById(C8207R.id.toolbar);
        this.f93572e = cToolbar;
        cToolbar.setOnActionClickListener(this.f93589v);
        this.f93573f = (ScrollView) view.findViewById(C8207R.id.sv_content);
        CardView cardView = (CardView) view.findViewById(C8207R.id.cv_personal_info);
        this.f93574g = cardView;
        cardView.setOnClickListener(this.f93590w);
        this.f93575h = (ImageView) view.findViewById(C8207R.id.iv_avatar);
        this.f93576i = (TextView) view.findViewById(C8207R.id.tv_name);
        TextView textView = (TextView) view.findViewById(C8207R.id.tvSwitchAccount);
        this.f93577j = textView;
        textView.setOnClickListener(this.f93590w);
        CardView cardView2 = (CardView) view.findViewById(C8207R.id.cv_schedule);
        this.f93579l = cardView2;
        cardView2.setOnClickListener(this.f93590w);
        CardView cardView3 = (CardView) view.findViewById(C8207R.id.cv_schedule);
        this.f93579l = cardView3;
        cardView3.setOnClickListener(this.f93590w);
        TextView textView2 = (TextView) view.findViewById(C8207R.id.tv_schedule_count);
        this.f93580m = textView2;
        textView2.setVisibility(8);
        CardView cardView4 = (CardView) view.findViewById(C8207R.id.cv_course);
        this.f93581n = cardView4;
        cardView4.setOnClickListener(this.f93590w);
        CardView cardView5 = (CardView) view.findViewById(C8207R.id.cv_bookshelf);
        this.f93582o = cardView5;
        cardView5.setOnClickListener(this.f93590w);
        CardView cardView6 = (CardView) view.findViewById(C8207R.id.cv_cloud_disk);
        this.f93583p = cardView6;
        cardView6.setOnClickListener(this.f93590w);
        CardView cardView7 = (CardView) view.findViewById(C8207R.id.cv_cloud_disk_mirror);
        this.f93584q = cardView7;
        cardView7.setOnClickListener(this.f93590w);
        CardView cardView8 = (CardView) view.findViewById(C8207R.id.cv_group);
        this.f93585r = cardView8;
        cardView8.setOnClickListener(this.f93590w);
        CardView cardView9 = (CardView) view.findViewById(C8207R.id.cv_notebook);
        this.f93586s = cardView9;
        cardView9.setOnClickListener(this.f93590w);
        CardView cardView10 = (CardView) view.findViewById(C8207R.id.cv_settings);
        this.f93587t = cardView10;
        cardView10.setOnClickListener(this.f93590w);
        m100516p9();
    }

    /* renamed from: x9 */
    public final void m100525x9() {
        m100518u9();
        m100519w9();
        m100526y9();
    }

    /* renamed from: z9 */
    public final void m100527z9() {
        int i11;
        int iM66910d = C17267s.m66910d(getContext());
        this.f93580m.setText(iM66910d + "");
        TextView textView = this.f93580m;
        if (iM66910d > 0) {
            i11 = 0;
        } else {
            i11 = 8;
        }
        textView.setVisibility(i11);
    }

    /* renamed from: s9 */
    public void m100522s9(boolean hasFocus) {
    }
}
