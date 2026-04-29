package com.chaoxing.mobile.user.settings;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.chaoxing.android.cxhttp.ResponseData;
import com.chaoxing.library.app.DialogC8106g;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.manager.C8717g0;
import com.chaoxing.mobile.user.Pager;
import com.chaoxing.mobile.user.bean.FollowStatus;
import com.chaoxing.mobile.user.bean.User;
import com.chaoxing.mobile.user.settings.UserSettingsFragment;
import com.google.android.material.materialswitch.MaterialSwitch;
import com.networkbench.agent.impl.fragmentadapt.FragmentTrackHelper;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.Objects;
import p1022vo.C40780g;
import p678j9.C35109t;
import p770mj.C37752a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class UserSettingsFragment extends Fragment {

    /* renamed from: d */
    public ActivityResultLauncher<Intent> f84054d;

    /* renamed from: e */
    public UserSettingsViewModel f84055e;

    /* renamed from: f */
    public ActivityResultLauncher<Intent> f84056f;

    /* renamed from: g */
    public Toolbar f84057g;

    /* renamed from: h */
    public TextView f84058h;

    /* renamed from: i */
    public TextView f84059i;

    /* renamed from: j */
    public View f84060j;

    /* renamed from: k */
    public MaterialSwitch f84061k;

    /* renamed from: l */
    public MaterialSwitch f84062l;

    /* renamed from: m */
    public MaterialSwitch f84063m;

    /* renamed from: n */
    public final View.OnClickListener f84064n = new ViewOnClickListenerC22749a();

    /* renamed from: o */
    public final CompoundButton.OnCheckedChangeListener f84065o = new C22750b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.user.settings.UserSettingsFragment$a */
    public class ViewOnClickListenerC22749a implements View.OnClickListener {
        public ViewOnClickListenerC22749a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            int id2 = v11.getId();
            if (id2 == C8207R.id.remarkView) {
                UserSettingsFragment.this.f84054d.launch(C40780g.m165652k().mo91062c(UserSettingsFragment.this.requireContext(), new RemarkSettingsParams(UserSettingsFragment.this.f84055e.m91256f().puid)));
            } else if (id2 == C8207R.id.reportView) {
                UserSettingsFragment.this.m91244K9();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.user.settings.UserSettingsFragment$b */
    public class C22750b implements CompoundButton.OnCheckedChangeListener {
        public C22750b() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) throws Resources.NotFoundException {
            int id2 = buttonView.getId();
            if (id2 == C8207R.id.swFreeze) {
                UserSettingsFragment.this.m91242F9(isChecked);
                return;
            }
            if (id2 == C8207R.id.swSpecialFollow) {
                if (UserSettingsFragment.this.f84055e.f84071d.getValue() != null) {
                    UserSettingsFragment.this.m91243G9(isChecked);
                    return;
                } else {
                    UserSettingsFragment.this.f84055e.m91262l();
                    UserSettingsFragment.this.m91247O9();
                    return;
                }
            }
            if (id2 == C8207R.id.swAddToBlacklist) {
                if (isChecked) {
                    UserSettingsFragment.this.m91248Q9();
                } else {
                    UserSettingsFragment.this.m91241E9(false);
                }
            }
        }
    }

    /* renamed from: F9 */
    public final void m91242F9(boolean status) throws Resources.NotFoundException {
        if (!status) {
            this.f84061k.setEnabled(false);
            this.f84055e.m91265o().observe(getViewLifecycleOwner(), new Observer() { // from class: yo.k1
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) throws Resources.NotFoundException {
                    UserSettingsFragment.m91232r9(this.f151317a, (C35109t) obj);
                }
            });
            return;
        }
        Pager pagerM165652k = C40780g.m165652k();
        Context contextRequireContext = requireContext();
        String str = this.f84055e.m91256f().puid;
        Objects.requireNonNull(str);
        this.f84056f.launch(pagerM165652k.mo91061b(contextRequireContext, new FreezeSettingsParams(str)));
        this.f84061k.setOnCheckedChangeListener(null);
        this.f84061k.setChecked(false);
        this.f84061k.setOnCheckedChangeListener(this.f84065o);
    }

    /* renamed from: I9 */
    public static UserSettingsFragment m91219I9(UserSettingsParams params) {
        UserSettingsFragment userSettingsFragment = new UserSettingsFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable("params", params);
        userSettingsFragment.setArguments(bundle);
        return userSettingsFragment;
    }

    /* renamed from: J9 */
    private void m91220J9() {
        this.f84055e.f84072e.observe(getViewLifecycleOwner(), new Observer() { // from class: yo.l1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                UserSettingsFragment.m91227m9(this.f151321a, (FollowStatus) obj);
            }
        });
        this.f84055e.f84073f.observe(getViewLifecycleOwner(), new Observer() { // from class: yo.m1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f151324a.m91246N9();
            }
        });
        this.f84055e.f84070c.observe(getViewLifecycleOwner(), new Observer() { // from class: yo.n1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                UserSettingsFragment.m91228n9(this.f151326a, (User) obj);
            }
        });
        this.f84055e.f84071d.observe(getViewLifecycleOwner(), new Observer() { // from class: yo.b1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) throws Resources.NotFoundException {
                UserSettingsFragment.m91226l9(this.f151280a, (User) obj);
            }
        });
        this.f84055e.f84074g.observe(getViewLifecycleOwner(), new Observer() { // from class: yo.c1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) throws Resources.NotFoundException {
                this.f151283a.m91247O9();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: L9 */
    public void m91221L9() throws Resources.NotFoundException {
        User value = this.f84055e.f84071d.getValue();
        Objects.requireNonNull(value);
        this.f84063m.setOnCheckedChangeListener(null);
        this.f84063m.setChecked(value.getIsShield() == 1);
        this.f84063m.setOnCheckedChangeListener(this.f84065o);
    }

    /* renamed from: P9 */
    private void m91222P9() {
        final Rect rect = new Rect(this.f84057g.getPaddingStart(), this.f84057g.getPaddingTop(), this.f84057g.getPaddingEnd(), this.f84057g.getPaddingBottom());
        final Rect rect2 = new Rect(requireView().getPaddingStart(), requireView().getPaddingTop(), requireView().getPaddingEnd(), requireView().getPaddingBottom());
        ViewCompat.setOnApplyWindowInsetsListener(requireView(), new OnApplyWindowInsetsListener() { // from class: yo.d1
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                return UserSettingsFragment.m91235u9(this.f151286a, rect, rect2, view, windowInsetsCompat);
            }
        });
    }

    /* renamed from: i9 */
    public static /* synthetic */ void m91223i9(UserSettingsFragment userSettingsFragment, boolean z11, C35109t c35109t) throws Resources.NotFoundException {
        userSettingsFragment.f84062l.setEnabled(true);
        if (c35109t.isSuccessful()) {
            User value = userSettingsFragment.f84055e.f84071d.getValue();
            if (value != null) {
                C8717g0.m33244M1(z11, value.getUid());
            }
            if (((ResponseData) c35109t.m139286g()).status == 1) {
                userSettingsFragment.f84055e.f84074g.setValue(Integer.valueOf(z11 ? 1 : 0));
                return;
            }
        }
        userSettingsFragment.m91247O9();
    }

    /* renamed from: m9 */
    public static /* synthetic */ void m91227m9(UserSettingsFragment userSettingsFragment, FollowStatus followStatus) {
        userSettingsFragment.f84058h.setText(userSettingsFragment.f84055e.m91257g() ? C8207R.string.personal_info_settings_remark : C8207R.string.personal_info_settings_group);
        userSettingsFragment.m91246N9();
        userSettingsFragment.f84055e.m91261k();
    }

    /* renamed from: n9 */
    public static /* synthetic */ void m91228n9(UserSettingsFragment userSettingsFragment, User user) {
        View view = userSettingsFragment.f84060j;
        User value = userSettingsFragment.f84055e.f84070c.getValue();
        Objects.requireNonNull(value);
        view.setVisibility(C40780g.m165653l(value.getOperationAuth()) == 1 ? 0 : 8);
    }

    /* renamed from: r9 */
    public static /* synthetic */ void m91232r9(UserSettingsFragment userSettingsFragment, C35109t c35109t) throws Resources.NotFoundException {
        userSettingsFragment.f84061k.setEnabled(true);
        if (c35109t.isSuccessful() && ((ResponseData) c35109t.m139286g()).status == 1) {
            User value = userSettingsFragment.f84055e.f84071d.getValue();
            if (value != null) {
                value.setSign_ban(0);
            }
            userSettingsFragment.f84055e.m91262l();
        }
        userSettingsFragment.m91245M9();
    }

    /* renamed from: s9 */
    public static /* synthetic */ void m91233s9(UserSettingsFragment userSettingsFragment, boolean z11, C35109t c35109t) throws Resources.NotFoundException {
        userSettingsFragment.f84063m.setEnabled(true);
        if (c35109t.isSuccessful() && ((ResponseData) c35109t.m139286g()).status == 1) {
            User value = userSettingsFragment.f84055e.f84071d.getValue();
            Objects.requireNonNull(value);
            value.setIsShield(z11 ? 1 : 0);
            userSettingsFragment.f84055e.m91262l();
        }
        userSettingsFragment.m91221L9();
    }

    /* renamed from: E9 */
    public final void m91241E9(final boolean add) {
        this.f84063m.setEnabled(false);
        this.f84055e.m91255e(add).observe(getViewLifecycleOwner(), new Observer() { // from class: yo.i1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) throws Resources.NotFoundException {
                UserSettingsFragment.m91233s9(this.f151307a, add, (C35109t) obj);
            }
        });
    }

    /* renamed from: G9 */
    public final void m91243G9(final boolean status) {
        this.f84062l.setEnabled(false);
        this.f84055e.m91264n(status).observe(getViewLifecycleOwner(), new Observer() { // from class: yo.e1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) throws Resources.NotFoundException {
                UserSettingsFragment.m91223i9(this.f151291a, status, (C35109t) obj);
            }
        });
    }

    /* renamed from: K9 */
    public final void m91244K9() {
        try {
            String str = this.f84055e.m91256f().puid;
            Objects.requireNonNull(str);
            C37752a.m155287d(requireActivity(), "user", Long.parseLong(str), getArguments() != null ? getArguments().getString("extroInfo") : null);
        } catch (Exception unused) {
        }
    }

    /* renamed from: M9 */
    public final void m91245M9() throws Resources.NotFoundException {
        User value = this.f84055e.f84071d.getValue();
        Objects.requireNonNull(value);
        int sign_ban = value.getSign_ban();
        this.f84061k.setOnCheckedChangeListener(null);
        this.f84061k.setChecked(sign_ban == 1);
        this.f84061k.setOnCheckedChangeListener(this.f84065o);
    }

    /* renamed from: N9 */
    public final void m91246N9() {
        this.f84059i.setText(this.f84055e.m91257g() ? this.f84055e.f84073f.getValue() : null);
    }

    /* renamed from: O9 */
    public final void m91247O9() throws Resources.NotFoundException {
        this.f84062l.setOnCheckedChangeListener(null);
        MaterialSwitch materialSwitch = this.f84062l;
        Integer value = this.f84055e.f84074g.getValue();
        Objects.requireNonNull(value);
        materialSwitch.setChecked(value.intValue() == 1);
        this.f84062l.setOnCheckedChangeListener(this.f84065o);
    }

    /* renamed from: Q9 */
    public final void m91248Q9() {
        DialogC8106g dialogC8106g = new DialogC8106g(requireContext());
        dialogC8106g.m31044y(C8207R.string.user_prompt_add_blacklist);
        dialogC8106g.setCancelable(false);
        dialogC8106g.m31021F(R.string.cancel, new DialogInterface.OnClickListener() { // from class: yo.g1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) throws Resources.NotFoundException {
                this.f151299a.m91221L9();
            }
        });
        dialogC8106g.m31026K(C8207R.string.cx_add, new DialogInterface.OnClickListener() { // from class: yo.h1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                this.f151302a.m91241E9(true);
            }
        });
        dialogC8106g.show();
    }

    /* renamed from: H9 */
    private void m91218H9() {
        m91220J9();
        this.f84055e.m91258h();
        this.f84055e.m91260j();
        this.f84055e.m91262l();
    }

    /* renamed from: l9 */
    public static /* synthetic */ void m91226l9(UserSettingsFragment userSettingsFragment, User user) throws Resources.NotFoundException {
        userSettingsFragment.m91245M9();
        userSettingsFragment.m91221L9();
        userSettingsFragment.f84055e.m91259i();
    }

    /* renamed from: p9 */
    public static /* synthetic */ void m91230p9(UserSettingsFragment userSettingsFragment, View view) {
        userSettingsFragment.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        userSettingsFragment.requireActivity().getOnBackPressedDispatcher().onBackPressed();
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: u9 */
    public static /* synthetic */ WindowInsetsCompat m91235u9(UserSettingsFragment userSettingsFragment, Rect rect, Rect rect2, View view, WindowInsetsCompat windowInsetsCompat) {
        userSettingsFragment.getClass();
        Insets insets = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.systemBars());
        Insets insets2 = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.displayCutout());
        userSettingsFragment.f84057g.setPadding(rect.left, rect.top + insets.f152649top, rect.right, rect.bottom);
        userSettingsFragment.requireView().setPadding(rect2.left + insets2.left, rect2.top, rect2.right + insets2.right, rect2.bottom + insets.bottom);
        return windowInsetsCompat;
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        Objects.requireNonNull(arguments);
        UserSettingsParams userSettingsParams = (UserSettingsParams) arguments.getParcelable("params");
        UserSettingsViewModel userSettingsViewModel = (UserSettingsViewModel) new ViewModelProvider(this).get(UserSettingsViewModel.class);
        this.f84055e = userSettingsViewModel;
        userSettingsViewModel.m91263m(userSettingsParams);
        this.f84054d = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: yo.a1
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                this.f151277a.f84055e.m91258h();
            }
        });
        this.f84056f = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: yo.f1
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                this.f151295a.f84055e.m91262l();
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_user_settings, container, false);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void onHiddenChanged(boolean z11) {
        super.onHiddenChanged(z11);
        FragmentTrackHelper.trackOnHiddenChanged(this, z11);
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void onPause() {
        super.onPause();
        FragmentTrackHelper.trackFragmentPause(this);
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

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        Toolbar toolbar = (Toolbar) view.findViewById(C8207R.id.toolbar);
        this.f84057g = toolbar;
        toolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: yo.j1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                UserSettingsFragment.m91230p9(this.f151313a, view2);
            }
        });
        view.findViewById(C8207R.id.remarkView).setOnClickListener(this.f84064n);
        this.f84058h = (TextView) view.findViewById(C8207R.id.tvLabelRemark);
        this.f84059i = (TextView) view.findViewById(C8207R.id.tvRemark);
        this.f84060j = view.findViewById(C8207R.id.freezeView);
        MaterialSwitch materialSwitch = (MaterialSwitch) view.findViewById(C8207R.id.swFreeze);
        this.f84061k = materialSwitch;
        materialSwitch.setOnCheckedChangeListener(this.f84065o);
        this.f84060j.setVisibility(8);
        MaterialSwitch materialSwitch2 = (MaterialSwitch) view.findViewById(C8207R.id.swSpecialFollow);
        this.f84062l = materialSwitch2;
        materialSwitch2.setOnCheckedChangeListener(this.f84065o);
        this.f84063m = (MaterialSwitch) view.findViewById(C8207R.id.swAddToBlacklist);
        view.findViewById(C8207R.id.reportView).setOnClickListener(this.f84064n);
        m91222P9();
        m91218H9();
        FragmentTrackHelper.onFragmentViewCreated(this, view, savedInstanceState);
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void setUserVisibleHint(boolean z11) {
        super.setUserVisibleHint(z11);
        FragmentTrackHelper.trackFragmentSetUserVisibleHint(this, z11);
    }
}
