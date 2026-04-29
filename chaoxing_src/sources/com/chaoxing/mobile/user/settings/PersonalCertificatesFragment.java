package com.chaoxing.mobile.user.settings;

import android.graphics.Rect;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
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
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.cxhttp.ResponseData;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.user.bean.User;
import com.chaoxing.mobile.user.settings.PersonalCertificatesFragment;
import com.google.android.material.divider.MaterialDividerItemDecoration;
import com.networkbench.agent.impl.fragmentadapt.FragmentTrackHelper;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.Objects;
import p678j9.C35109t;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class PersonalCertificatesFragment extends Fragment {

    /* renamed from: d */
    public PersonalCertificatesViewModel f84013d;

    /* renamed from: e */
    public Toolbar f84014e;

    /* renamed from: f */
    public PersonalCertificatesAdapter f84015f;

    /* renamed from: g */
    public Button f84016g;

    /* renamed from: h */
    public final View.OnClickListener f84017h = new ViewOnClickListenerC22740a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.user.settings.PersonalCertificatesFragment$a */
    public class ViewOnClickListenerC22740a implements View.OnClickListener {
        public ViewOnClickListenerC22740a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (v11.getId() == C8207R.id.btnReload) {
                PersonalCertificatesFragment.this.m91140o9();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o9 */
    public void m91140o9() {
        this.f84016g.setVisibility(8);
        this.f84013d.m91148b().observe(getViewLifecycleOwner(), new Observer() { // from class: yo.v
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                C35109t c35109t = (C35109t) obj;
                this.f151355a.f84016g.setVisibility((c35109t.isSuccessful() && ((ResponseData) c35109t.m139286g()).status == 1) ? 8 : 0);
            }
        });
    }

    /* renamed from: p9 */
    public static PersonalCertificatesFragment m91141p9(PersonalCertificatesParams params) {
        PersonalCertificatesFragment personalCertificatesFragment = new PersonalCertificatesFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable("params", params);
        personalCertificatesFragment.setArguments(bundle);
        return personalCertificatesFragment;
    }

    /* renamed from: q9 */
    private void m91142q9() {
        this.f84013d.f84020b.observe(getViewLifecycleOwner(), new Observer() { // from class: yo.s
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f151344a.m91144r9();
            }
        });
    }

    /* renamed from: s9 */
    private void m91143s9() {
        final Rect rect = new Rect(this.f84014e.getPaddingStart(), this.f84014e.getPaddingTop(), this.f84014e.getPaddingEnd(), this.f84014e.getPaddingBottom());
        final Rect rect2 = new Rect(requireView().getPaddingStart(), requireView().getPaddingTop(), requireView().getPaddingEnd(), requireView().getPaddingBottom());
        ViewCompat.setOnApplyWindowInsetsListener(requireView(), new OnApplyWindowInsetsListener() { // from class: yo.u
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                return PersonalCertificatesFragment.m91134i9(this.f151350a, rect, rect2, view, windowInsetsCompat);
            }
        });
    }

    /* renamed from: r9 */
    public final void m91144r9() {
        User value = this.f84013d.f84020b.getValue();
        Objects.requireNonNull(value);
        this.f84015f.m91133o(value.getCertificates());
    }

    /* renamed from: i9 */
    public static /* synthetic */ WindowInsetsCompat m91134i9(PersonalCertificatesFragment personalCertificatesFragment, Rect rect, Rect rect2, View view, WindowInsetsCompat windowInsetsCompat) {
        personalCertificatesFragment.getClass();
        Insets insets = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.systemBars());
        Insets insets2 = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.displayCutout());
        personalCertificatesFragment.f84014e.setPadding(rect.left, rect.top + insets.f152649top, rect.right, rect.bottom);
        personalCertificatesFragment.requireView().setPadding(rect2.left + insets2.left, rect2.top, rect2.right + insets2.right, rect2.bottom + insets.bottom);
        return windowInsetsCompat;
    }

    /* renamed from: j9 */
    public static /* synthetic */ void m91135j9(PersonalCertificatesFragment personalCertificatesFragment, View view) {
        personalCertificatesFragment.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        personalCertificatesFragment.requireActivity().getOnBackPressedDispatcher().onBackPressed();
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: n9 */
    private void m91139n9() {
        m91142q9();
        m91140o9();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        PersonalCertificatesParams personalCertificatesParams = (PersonalCertificatesParams) requireArguments().getParcelable("params");
        PersonalCertificatesViewModel personalCertificatesViewModel = (PersonalCertificatesViewModel) new ViewModelProvider(this).get(PersonalCertificatesViewModel.class);
        this.f84013d = personalCertificatesViewModel;
        personalCertificatesViewModel.m91149c(personalCertificatesParams);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_personal_certificates, container, false);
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
        this.f84014e = toolbar;
        toolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: yo.t
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                PersonalCertificatesFragment.m91135j9(this.f151347a, view2);
            }
        });
        RecyclerView recyclerView = (RecyclerView) view.findViewById(C8207R.id.rvCertificates);
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        MaterialDividerItemDecoration materialDividerItemDecoration = new MaterialDividerItemDecoration(requireContext(), 1);
        materialDividerItemDecoration.setDividerThickness((int) TypedValue.applyDimension(1, 16.0f, getResources().getDisplayMetrics()));
        materialDividerItemDecoration.setDividerColor(0);
        recyclerView.addItemDecoration(materialDividerItemDecoration);
        PersonalCertificatesAdapter personalCertificatesAdapter = new PersonalCertificatesAdapter();
        this.f84015f = personalCertificatesAdapter;
        recyclerView.setAdapter(personalCertificatesAdapter);
        Button button = (Button) view.findViewById(C8207R.id.btnReload);
        this.f84016g = button;
        button.setVisibility(8);
        this.f84016g.setOnClickListener(this.f84017h);
        m91143s9();
        m91139n9();
        FragmentTrackHelper.onFragmentViewCreated(this, view, savedInstanceState);
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void setUserVisibleHint(boolean z11) {
        super.setUserVisibleHint(z11);
        FragmentTrackHelper.trackFragmentSetUserVisibleHint(this, z11);
    }
}
