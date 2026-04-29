package com.chaoxing.mobile.settings.about;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.navigation.Navigation;
import com.chaoxing.android.cxhttp.ResponseData;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C17272n;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.settings.about.StableVersionFragment;
import com.chaoxing.mobile.settings.about.model.VersionInfo;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.fragmentadapt.FragmentTrackHelper;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import p550em.C32844p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class StableVersionFragment extends Fragment {

    /* renamed from: d */
    public Toolbar f81177d;

    /* renamed from: e */
    public CardView f81178e;

    /* renamed from: f */
    public TextView f81179f;

    /* renamed from: g */
    public VersionInfo f81180g;

    /* renamed from: h */
    public final View.OnClickListener f81181h = new ViewOnClickListenerC21970b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.settings.about.StableVersionFragment$a */
    public class ViewOnApplyWindowInsetsListenerC21969a implements View.OnApplyWindowInsetsListener {

        /* renamed from: a */
        public final /* synthetic */ Rect f81182a;

        /* renamed from: b */
        public final /* synthetic */ Rect f81183b;

        public ViewOnApplyWindowInsetsListenerC21969a(final Rect val$viewPadding, final Rect val$toolbarPadding) {
            this.f81182a = val$viewPadding;
            this.f81183b = val$toolbarPadding;
        }

        @Override // android.view.View.OnApplyWindowInsetsListener
        @NonNull
        public WindowInsets onApplyWindowInsets(@NonNull View v11, @NonNull WindowInsets insets) {
            Rect rect = new Rect(insets.getSystemWindowInsetLeft(), insets.getSystemWindowInsetTop(), insets.getSystemWindowInsetRight(), insets.getSystemWindowInsetBottom());
            View viewRequireView = StableVersionFragment.this.requireView();
            Rect rect2 = this.f81182a;
            viewRequireView.setPadding(rect2.left, rect2.top, rect2.right, rect2.bottom + rect.bottom);
            Toolbar toolbar = StableVersionFragment.this.f81177d;
            Rect rect3 = this.f81183b;
            toolbar.setPadding(rect3.left + rect.left, rect3.top + rect.top, rect3.right + rect.right, rect3.bottom);
            return insets;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.settings.about.StableVersionFragment$b */
    public class ViewOnClickListenerC21970b implements View.OnClickListener {
        public ViewOnClickListenerC21970b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) throws Resources.NotFoundException {
            NBSActionInstrumentation.onClickEventEnter(v11);
            int id2 = v11.getId();
            if (id2 == C8207R.id.cvVersion) {
                StableVersionFragment.this.m87709q9();
            } else if (id2 == C8207R.id.cvFilingInformation) {
                Navigation.findNavController(StableVersionFragment.this.requireView()).navigate(C17272n.m66936a());
            } else if (id2 == C8207R.id.btnDownloadUrl && StableVersionFragment.this.f81180g != null && StableVersionFragment.this.f81180g.getApkInfo() != null) {
                try {
                    Intent intent = new Intent("android.intent.action.VIEW");
                    intent.setData(Uri.parse(StableVersionFragment.this.f81180g.getApkInfo().getTooltipUrl()));
                    intent.addFlags(268435456);
                    PackageManager packageManager = StableVersionFragment.this.requireContext().getPackageManager();
                    if (intent.resolveActivity(packageManager) != null) {
                        if (packageManager.queryIntentActivities(intent, 0).size() > 1) {
                            StableVersionFragment.this.startActivity(Intent.createChooser(intent, null));
                        } else {
                            StableVersionFragment.this.startActivity(intent);
                        }
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* renamed from: j9 */
    public static /* synthetic */ void m87702j9(StableVersionFragment stableVersionFragment, VersionInfo versionInfo) {
        stableVersionFragment.f81180g = versionInfo;
        stableVersionFragment.f81179f.setText(versionInfo.getApkInfo().getShowedversion());
    }

    /* renamed from: p9 */
    private void m87708p9() {
        requireView().setOnApplyWindowInsetsListener(new ViewOnApplyWindowInsetsListenerC21969a(new Rect(requireView().getPaddingLeft(), requireView().getPaddingTop(), requireView().getPaddingRight(), requireView().getPaddingBottom()), new Rect(this.f81177d.getPaddingLeft(), this.f81177d.getPaddingTop(), this.f81177d.getPaddingRight(), this.f81177d.getPaddingBottom())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q9 */
    public void m87709q9() {
        this.f81178e.setOnClickListener(null);
        this.f81178e.setClickable(false);
        C32844p.m133658o().observe(getViewLifecycleOwner(), new Observer() { // from class: em.y
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                StableVersionFragment.m87701i9(this.f126674a, (ResponseData) obj);
            }
        });
    }

    /* renamed from: r9 */
    private Intent m87710r9(@NonNull Context context, @NonNull String url, @Nullable String title) {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(url);
        webViewerParams.setUseClientTool(1);
        webViewerParams.setTitle(title);
        Intent intent = new Intent(context, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        return intent;
    }

    /* renamed from: i9 */
    public static /* synthetic */ void m87701i9(StableVersionFragment stableVersionFragment, ResponseData responseData) {
        stableVersionFragment.getClass();
        if (responseData.status == 0) {
            stableVersionFragment.f81178e.setOnClickListener(stableVersionFragment.f81181h);
            if (responseData.message != null) {
                C6518a.m23606k(stableVersionFragment.requireContext(), responseData.message).m23623s();
            }
        }
    }

    /* renamed from: k9 */
    public static /* synthetic */ boolean m87703k9(StableVersionFragment stableVersionFragment, Button button, View view) {
        ((ClipboardManager) stableVersionFragment.requireContext().getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("", button.getText()));
        C6518a.m23605j(stableVersionFragment.requireContext(), C8207R.string.settings_toast_copied_to_clipboard).m23623s();
        return true;
    }

    /* renamed from: l9 */
    public static /* synthetic */ void m87704l9(StableVersionFragment stableVersionFragment, View view) {
        stableVersionFragment.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        stableVersionFragment.requireActivity().getOnBackPressedDispatcher().onBackPressed();
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_stable_version, container, false);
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
        this.f81177d = toolbar;
        toolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: em.v
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                StableVersionFragment.m87704l9(this.f126670a, view2);
            }
        });
        this.f81178e = (CardView) view.findViewById(C8207R.id.cvVersion);
        this.f81179f = (TextView) view.findViewById(C8207R.id.tvVersion);
        view.findViewById(C8207R.id.cvFilingInformation).setOnClickListener(this.f81181h);
        final Button button = (Button) view.findViewById(C8207R.id.btnDownloadUrl);
        button.setText(C32844p.f126657c);
        button.setOnClickListener(this.f81181h);
        button.setOnLongClickListener(new View.OnLongClickListener() { // from class: em.w
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view2) {
                return StableVersionFragment.m87703k9(this.f126671a, button, view2);
            }
        });
        ((ImageView) view.findViewById(C8207R.id.ivQrcode)).setImageResource(C25727R.drawable.qrcode_app_chaoxing_com);
        m87708p9();
        m87709q9();
        C32844p.m133654k().observe(getViewLifecycleOwner(), new Observer() { // from class: em.x
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                StableVersionFragment.m87702j9(this.f126673a, (VersionInfo) obj);
            }
        });
        FragmentTrackHelper.onFragmentViewCreated(this, view, savedInstanceState);
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void setUserVisibleHint(boolean z11) {
        super.setUserVisibleHint(z11);
        FragmentTrackHelper.trackFragmentSetUserVisibleHint(this, z11);
    }
}
