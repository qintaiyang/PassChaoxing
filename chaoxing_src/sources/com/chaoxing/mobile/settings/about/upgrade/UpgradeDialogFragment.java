package com.chaoxing.mobile.settings.about.upgrade;

import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.method.ScrollingMovementMethod;
import android.text.style.AbsoluteSizeSpan;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatDialogFragment;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.settings.about.model.ApkInfo;
import com.chaoxing.mobile.settings.about.model.VersionInfo;
import com.chaoxing.mobile.settings.about.upgrade.UpgradeDialogFragment;
import com.fanzhou.util.C26112r;
import com.networkbench.agent.impl.fragmentadapt.FragmentTrackHelper;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import fm.C33105g;
import java.util.Objects;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class UpgradeDialogFragment extends AppCompatDialogFragment {

    /* renamed from: e */
    public static final String f81191e = "versionInfo";

    /* renamed from: d */
    public VersionInfo f81192d;

    /* renamed from: m9 */
    public static UpgradeDialogFragment m87731m9(VersionInfo versionInfo) {
        UpgradeDialogFragment upgradeDialogFragment = new UpgradeDialogFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable("versionInfo", versionInfo);
        upgradeDialogFragment.setArguments(bundle);
        return upgradeDialogFragment;
    }

    /* renamed from: l9 */
    public final boolean m87732l9() {
        return this.f81192d.getApkInfo() != null && this.f81192d.getApkInfo().getIsForcedUpdate() == 1;
    }

    /* renamed from: i9 */
    public static /* synthetic */ void m87728i9(UpgradeDialogFragment upgradeDialogFragment, View view) {
        upgradeDialogFragment.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        C33105g.m134487n(upgradeDialogFragment.requireContext(), upgradeDialogFragment.f81192d.getApkInfo().getVersion());
        upgradeDialogFragment.dismiss();
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: j9 */
    public static /* synthetic */ void m87729j9(UpgradeDialogFragment upgradeDialogFragment, View view) {
        upgradeDialogFragment.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        if (upgradeDialogFragment.m87732l9()) {
            C8104e.m30969l().m30975h();
        } else {
            upgradeDialogFragment.dismiss();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: k9 */
    public static /* synthetic */ void m87730k9(UpgradeDialogFragment upgradeDialogFragment, View view) {
        upgradeDialogFragment.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        C26112r.m106771n(upgradeDialogFragment.requireContext());
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse(upgradeDialogFragment.f81192d.getApkInfo().getTooltipUrl()));
        intent.addFlags(268435456);
        if (intent.resolveActivity(upgradeDialogFragment.requireContext().getPackageManager()) != null) {
            upgradeDialogFragment.startActivity(intent);
        }
        if (!upgradeDialogFragment.m87732l9()) {
            upgradeDialogFragment.dismiss();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.f81192d = (VersionInfo) getArguments().getParcelable("versionInfo");
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.dialog_fragment_upgrade, container, false);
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

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        String message;
        super.onViewCreated(view, savedInstanceState);
        Window window = requireDialog().getWindow();
        Objects.requireNonNull(window);
        int i11 = 0;
        window.setBackgroundDrawable(new ColorDrawable(0));
        view.findViewById(C8207R.id.btnDismiss).setOnClickListener(new View.OnClickListener() { // from class: fm.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                UpgradeDialogFragment.m87729j9(this.f127345a, view2);
            }
        });
        TextView textView = (TextView) view.findViewById(C8207R.id.tvNotes);
        textView.setMovementMethod(ScrollingMovementMethod.getInstance());
        ApkInfo apkInfo = this.f81192d.getApkInfo();
        String str = "发现新版本：" + apkInfo.getVersion() + "\n\n更新内容：\n";
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        if (apkInfo.getMessage() != null) {
            message = apkInfo.getMessage();
        } else {
            message = "";
        }
        sb2.append(message);
        String string = sb2.toString();
        AbsoluteSizeSpan absoluteSizeSpan = new AbsoluteSizeSpan((int) TypedValue.applyDimension(2, 16.0f, requireContext().getResources().getDisplayMetrics()));
        SpannableString spannableString = new SpannableString(string);
        spannableString.setSpan(absoluteSizeSpan, 0, str.length(), 33);
        textView.setText(spannableString);
        View viewFindViewById = view.findViewById(C8207R.id.btnNegative);
        if (m87732l9()) {
            i11 = 8;
        }
        viewFindViewById.setVisibility(i11);
        view.findViewById(C8207R.id.btnNegative).setOnClickListener(new View.OnClickListener() { // from class: fm.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                UpgradeDialogFragment.m87728i9(this.f127346a, view2);
            }
        });
        view.findViewById(C8207R.id.btnPositive).setOnClickListener(new View.OnClickListener() { // from class: fm.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                UpgradeDialogFragment.m87730k9(this.f127347a, view2);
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
