package com.chaoxing.mobile.settings.about;

import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.settings.about.ICPFragment;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.google.android.material.textview.MaterialTextView;
import com.networkbench.agent.impl.fragmentadapt.FragmentTrackHelper;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import p550em.C32844p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ICPFragment extends Fragment {

    /* renamed from: d */
    public Toolbar f81173d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.settings.about.ICPFragment$a */
    public class ViewOnApplyWindowInsetsListenerC21968a implements View.OnApplyWindowInsetsListener {

        /* renamed from: a */
        public final /* synthetic */ Rect f81174a;

        /* renamed from: b */
        public final /* synthetic */ Rect f81175b;

        public ViewOnApplyWindowInsetsListenerC21968a(final Rect val$viewPadding, final Rect val$toolbarPadding) {
            this.f81174a = val$viewPadding;
            this.f81175b = val$toolbarPadding;
        }

        @Override // android.view.View.OnApplyWindowInsetsListener
        @NonNull
        public WindowInsets onApplyWindowInsets(@NonNull View v11, @NonNull WindowInsets insets) {
            Rect rect = new Rect(insets.getSystemWindowInsetLeft(), insets.getSystemWindowInsetTop(), insets.getSystemWindowInsetRight(), insets.getSystemWindowInsetBottom());
            View viewRequireView = ICPFragment.this.requireView();
            Rect rect2 = this.f81174a;
            viewRequireView.setPadding(rect2.left, rect2.top, rect2.right, rect2.bottom + rect.bottom);
            Toolbar toolbar = ICPFragment.this.f81173d;
            Rect rect3 = this.f81175b;
            toolbar.setPadding(rect3.left + rect.left, rect3.top + rect.top, rect3.right + rect.right, rect3.bottom);
            return insets;
        }
    }

    /* renamed from: l9 */
    private void m87699l9() {
        requireView().setOnApplyWindowInsetsListener(new ViewOnApplyWindowInsetsListenerC21968a(new Rect(requireView().getPaddingLeft(), requireView().getPaddingTop(), requireView().getPaddingRight(), requireView().getPaddingBottom()), new Rect(this.f81173d.getPaddingLeft(), this.f81173d.getPaddingTop(), this.f81173d.getPaddingRight(), this.f81173d.getPaddingBottom())));
    }

    /* renamed from: m9 */
    private Intent m87700m9(@NonNull Context context, @NonNull String url, @Nullable String title) {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(url);
        webViewerParams.setUseClientTool(1);
        webViewerParams.setTitle(title);
        Intent intent = new Intent(context, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        return intent;
    }

    /* renamed from: i9 */
    public static /* synthetic */ void m87696i9(ICPFragment iCPFragment, View view) {
        iCPFragment.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        iCPFragment.startActivity(iCPFragment.m87700m9(iCPFragment.requireContext(), C32844p.f126656b, null));
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: j9 */
    public static /* synthetic */ void m87697j9(ICPFragment iCPFragment, View view) {
        iCPFragment.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        iCPFragment.requireActivity().getOnBackPressedDispatcher().onBackPressed();
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_icp, container, false);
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
        this.f81173d = toolbar;
        toolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: em.s
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ICPFragment.m87697j9(this.f126668a, view2);
            }
        });
        view.findViewById(C8207R.id.btnInquiryICP).setOnClickListener(new View.OnClickListener() { // from class: em.t
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ICPFragment.m87696i9(this.f126669a, view2);
            }
        });
        ((MaterialTextView) view.findViewById(C8207R.id.tvFilingNumber)).setText(getResources().getString(C8207R.string.settings_filing_number));
        m87699l9();
        FragmentTrackHelper.onFragmentViewCreated(this, view, savedInstanceState);
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void setUserVisibleHint(boolean z11) {
        super.setUserVisibleHint(z11);
        FragmentTrackHelper.trackFragmentSetUserVisibleHint(this, z11);
    }
}
