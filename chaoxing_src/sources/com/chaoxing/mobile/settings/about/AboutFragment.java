package com.chaoxing.mobile.settings.about;

import android.R;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Rect;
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
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.mobile.C17272n;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.settings.about.AboutFragment;
import com.chaoxing.mobile.settings.about.download.DownloadInfo;
import com.chaoxing.mobile.settings.about.model.ApkInfo;
import com.chaoxing.mobile.settings.about.model.VersionInfo;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.fragmentadapt.FragmentTrackHelper;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.concurrent.atomic.AtomicBoolean;
import p550em.C32839k;
import p550em.C32844p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class AboutFragment extends Fragment {

    /* renamed from: d */
    public Toolbar f81163d;

    /* renamed from: e */
    public CardView f81164e;

    /* renamed from: f */
    public TextView f81165f;

    /* renamed from: g */
    public TextView f81166g;

    /* renamed from: h */
    public final View.OnClickListener f81167h = new ViewOnClickListenerC21967b();

    /* renamed from: i */
    public final AtomicBoolean f81168i = new AtomicBoolean(false);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.settings.about.AboutFragment$a */
    public class ViewOnApplyWindowInsetsListenerC21966a implements View.OnApplyWindowInsetsListener {

        /* renamed from: a */
        public final /* synthetic */ Rect f81169a;

        /* renamed from: b */
        public final /* synthetic */ Rect f81170b;

        public ViewOnApplyWindowInsetsListenerC21966a(final Rect val$viewPadding, final Rect val$toolbarPadding) {
            this.f81169a = val$viewPadding;
            this.f81170b = val$toolbarPadding;
        }

        @Override // android.view.View.OnApplyWindowInsetsListener
        @NonNull
        public WindowInsets onApplyWindowInsets(@NonNull View v11, @NonNull WindowInsets insets) {
            Rect rect = new Rect(insets.getSystemWindowInsetLeft(), insets.getSystemWindowInsetTop(), insets.getSystemWindowInsetRight(), insets.getSystemWindowInsetBottom());
            View viewRequireView = AboutFragment.this.requireView();
            Rect rect2 = this.f81169a;
            viewRequireView.setPadding(rect2.left, rect2.top, rect2.right, rect2.bottom + rect.bottom);
            Toolbar toolbar = AboutFragment.this.f81163d;
            Rect rect3 = this.f81170b;
            toolbar.setPadding(rect3.left + rect.left, rect3.top + rect.top, rect3.right + rect.right, rect3.bottom);
            return insets;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.settings.about.AboutFragment$b */
    public class ViewOnClickListenerC21967b implements View.OnClickListener {
        public ViewOnClickListenerC21967b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) throws Resources.NotFoundException {
            NBSActionInstrumentation.onClickEventEnter(v11);
            int id2 = v11.getId();
            if (id2 == C8207R.id.cvFeedback) {
                if (AccountManager.m97946E().m98012c0()) {
                    AccountManager.m97946E().m97988O0();
                } else {
                    AboutFragment aboutFragment = AboutFragment.this;
                    AboutFragment.this.startActivity(aboutFragment.m87695y9(aboutFragment.requireContext(), C32844p.f126655a, null));
                }
            } else if (id2 == C8207R.id.cvLatestVersion) {
                AboutFragment.this.m87693w9();
            } else if (id2 == C8207R.id.cvStableVersion) {
                Navigation.findNavController(AboutFragment.this.requireView()).navigate(C32839k.m133642b());
            } else if (id2 == C8207R.id.cvFilingInformation) {
                Navigation.findNavController(AboutFragment.this.requireView()).navigate(C17272n.m66936a());
            } else if (id2 == C8207R.id.btnDownloadUrl) {
                AboutFragment.this.m87690A9();
            } else if (id2 == C8207R.id.btnDevelopmentAssistance) {
                Navigation.findNavController(AboutFragment.this.requireView()).navigate(C32839k.m133641a());
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: j9 */
    public static /* synthetic */ void m87677j9(AboutFragment aboutFragment, ResponseData responseData) {
        T t11;
        aboutFragment.f81168i.set(false);
        if (responseData.status != 1 || (t11 = responseData.data) == 0 || ((VersionInfo) t11).getApkInfo() == null) {
            return;
        }
        aboutFragment.m87691B9((VersionInfo) responseData.data);
    }

    /* renamed from: B9 */
    public final void m87691B9(final VersionInfo versionInfo) {
        CustomerDialog customerDialog = new CustomerDialog(getContext());
        customerDialog.m24883z(C8207R.string.settings_text_download_last_version);
        customerDialog.m24862G(R.string.cancel, null);
        customerDialog.m24867L(C8207R.string.settings_download, new DialogInterface.OnClickListener() { // from class: em.e
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                AboutFragment.m87679l9(this.f126639a, versionInfo, dialogInterface, i11);
            }
        });
        customerDialog.setCancelable(false);
        customerDialog.show();
    }

    /* renamed from: v9 */
    public final void m87692v9() {
        requireView().setOnApplyWindowInsetsListener(new ViewOnApplyWindowInsetsListenerC21966a(new Rect(requireView().getPaddingLeft(), requireView().getPaddingTop(), requireView().getPaddingRight(), requireView().getPaddingBottom()), new Rect(this.f81163d.getPaddingLeft(), this.f81163d.getPaddingTop(), this.f81163d.getPaddingRight(), this.f81163d.getPaddingBottom())));
    }

    /* renamed from: w9 */
    public final void m87693w9() {
        this.f81164e.setOnClickListener(null);
        this.f81164e.setClickable(false);
        C32844p.m133657n(requireContext()).observe(getViewLifecycleOwner(), new Observer() { // from class: em.f
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AboutFragment.m87683p9(this.f126641a, (ResponseData) obj);
            }
        });
    }

    /* renamed from: y9 */
    public final Intent m87695y9(@NonNull Context context, @NonNull String url, @Nullable String title) {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(url);
        webViewerParams.setUseClientTool(1);
        webViewerParams.setTitle(title);
        Intent intent = new Intent(context, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        return intent;
    }

    /* renamed from: i9 */
    public static /* synthetic */ void m87676i9(AboutFragment aboutFragment, View view) {
        aboutFragment.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        aboutFragment.requireActivity().getOnBackPressedDispatcher().onBackPressed();
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: k9 */
    public static /* synthetic */ boolean m87678k9(AboutFragment aboutFragment, Button button, View view) {
        ((ClipboardManager) aboutFragment.requireContext().getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("", button.getText()));
        C6518a.m23605j(aboutFragment.requireContext(), C8207R.string.settings_toast_copied_to_clipboard).m23623s();
        return true;
    }

    /* renamed from: l9 */
    public static /* synthetic */ void m87679l9(AboutFragment aboutFragment, VersionInfo versionInfo, DialogInterface dialogInterface, int i11) {
        String downloadurl;
        aboutFragment.getClass();
        ApkInfo apkInfo = versionInfo.getApkInfo();
        if (apkInfo != null) {
            downloadurl = apkInfo.getDownloadurl();
        } else {
            downloadurl = null;
        }
        if (downloadurl != null) {
            C32844p.m133650g(aboutFragment.requireContext(), downloadurl, apkInfo.getShowedversion());
            C6518a.m23605j(aboutFragment.requireContext(), C8207R.string.settings_text_start_downloading).m23623s();
        }
    }

    /* renamed from: m9 */
    public static /* synthetic */ void m87680m9(AboutFragment aboutFragment, VersionInfo versionInfo) {
        aboutFragment.getClass();
        aboutFragment.f81165f.setText(versionInfo.getApkInfo().getShowedversion());
    }

    /* renamed from: n9 */
    public static /* synthetic */ void m87681n9(AboutFragment aboutFragment, ResponseData responseData) {
        aboutFragment.getClass();
        if (responseData.status == 0 && responseData.message != null) {
            C6518a.m23606k(aboutFragment.requireContext(), responseData.message).m23623s();
        }
    }

    /* renamed from: o9 */
    public static /* synthetic */ void m87682o9(AboutFragment aboutFragment, VersionInfo versionInfo) {
        aboutFragment.getClass();
        aboutFragment.f81166g.setText(versionInfo.getApkInfo().getShowedversion());
    }

    /* renamed from: p9 */
    public static /* synthetic */ void m87683p9(AboutFragment aboutFragment, ResponseData responseData) {
        aboutFragment.getClass();
        if (responseData.status == 0) {
            aboutFragment.f81164e.setOnClickListener(aboutFragment.f81167h);
            if (responseData.message != null) {
                C6518a.m23606k(aboutFragment.requireContext(), responseData.message).m23623s();
            }
        }
    }

    /* renamed from: q9 */
    public static /* synthetic */ void m87684q9(AboutFragment aboutFragment, Long l11) {
        DownloadInfo downloadInfoM133652i = C32844p.m133652i(aboutFragment.requireContext());
        if (downloadInfoM133652i != null && downloadInfoM133652i.downloadId == l11.longValue()) {
            C32844p.m133662s(aboutFragment.requireActivity(), downloadInfoM133652i);
        }
    }

    /* renamed from: z9 */
    private void m87689z9() {
        C32844p.m133660q(this);
        C32844p.m133651h().observe(getViewLifecycleOwner(), new Observer() { // from class: em.d
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AboutFragment.m87684q9(this.f126638a, (Long) obj);
            }
        });
    }

    /* renamed from: A9 */
    public final void m87690A9() {
        VersionInfo value = C32844p.m133653j().getValue();
        if (value != null) {
            m87691B9(value);
        } else if (this.f81168i.compareAndSet(false, true)) {
            C32844p.m133657n(requireContext()).observe(getViewLifecycleOwner(), new Observer() { // from class: em.c
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    AboutFragment.m87677j9(this.f126637a, (ResponseData) obj);
                }
            });
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_about, container, false);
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
        this.f81163d = toolbar;
        toolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: em.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                AboutFragment.m87676i9(this.f126642a, view2);
            }
        });
        view.findViewById(C8207R.id.cvFeedback).setOnClickListener(this.f81167h);
        ((TextView) requireView().findViewById(C8207R.id.tvVersionLabel)).setText(C8207R.string.settings_local_version);
        ((TextView) requireView().findViewById(C8207R.id.tvVersion)).setText(C32844p.m133655l(requireContext()));
        this.f81164e = (CardView) view.findViewById(C8207R.id.cvLatestVersion);
        this.f81165f = (TextView) view.findViewById(C8207R.id.tvLatestVersion);
        view.findViewById(C8207R.id.latestVersion).setVisibility(8);
        view.findViewById(C8207R.id.cvFilingInformation).setOnClickListener(this.f81167h);
        ((CardView) view.findViewById(C8207R.id.cvStableVersion)).setOnClickListener(this.f81167h);
        this.f81166g = (TextView) view.findViewById(C8207R.id.tvStableVersion);
        view.findViewById(C8207R.id.stableVersion).setVisibility(8);
        final Button button = (Button) view.findViewById(C8207R.id.btnDownloadUrl);
        button.setText(C32844p.f126657c);
        button.setOnClickListener(this.f81167h);
        button.setOnLongClickListener(new View.OnLongClickListener() { // from class: em.h
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view2) {
                return AboutFragment.m87678k9(this.f126643a, button, view2);
            }
        });
        ((ImageView) view.findViewById(C8207R.id.ivQrcode)).setImageResource(C25727R.drawable.qrcode_app_chaoxing_com);
        Button button2 = (Button) view.findViewById(C8207R.id.btnDevelopmentAssistance);
        button2.setVisibility(8);
        button2.setOnClickListener(this.f81167h);
        m87692v9();
        C32844p.m133653j().observe(getViewLifecycleOwner(), new Observer() { // from class: em.i
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AboutFragment.m87680m9(this.f126645a, (VersionInfo) obj);
            }
        });
        C32844p.m133654k().observe(getViewLifecycleOwner(), new Observer() { // from class: em.j
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AboutFragment.m87682o9(this.f126646a, (VersionInfo) obj);
            }
        });
        m87689z9();
        FragmentTrackHelper.onFragmentViewCreated(this, view, savedInstanceState);
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void setUserVisibleHint(boolean z11) {
        super.setUserVisibleHint(z11);
        FragmentTrackHelper.trackFragmentSetUserVisibleHint(this, z11);
    }

    /* renamed from: x9 */
    public final void m87694x9() {
        C32844p.m133658o().observe(getViewLifecycleOwner(), new Observer() { // from class: em.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AboutFragment.m87681n9(this.f126636a, (ResponseData) obj);
            }
        });
    }
}
