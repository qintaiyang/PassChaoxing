package com.chaoxing.mobile.settings.about.upgrade;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.method.ScrollingMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.exifinterface.media.ExifInterface;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.settings.about.model.VersionInfo;
import com.chaoxing.mobile.settings.about.upgrade.UpgradeBetaDialogFragment;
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
public class UpgradeBetaDialogFragment extends AppCompatDialogFragment {

    /* renamed from: e */
    public static final String f81189e = "versionInfo";

    /* renamed from: d */
    public VersionInfo f81190d;

    /* renamed from: l9 */
    public static UpgradeBetaDialogFragment m87727l9(@NonNull VersionInfo versionInfo) {
        UpgradeBetaDialogFragment upgradeBetaDialogFragment = new UpgradeBetaDialogFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable("versionInfo", versionInfo);
        upgradeBetaDialogFragment.setArguments(bundle);
        return upgradeBetaDialogFragment;
    }

    /* renamed from: i9 */
    public static /* synthetic */ void m87724i9(UpgradeBetaDialogFragment upgradeBetaDialogFragment, View view) {
        upgradeBetaDialogFragment.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        C33105g.m134485l(upgradeBetaDialogFragment.requireContext(), upgradeBetaDialogFragment.f81190d.getApkInfo_part().getPartversion());
        upgradeBetaDialogFragment.dismiss();
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: j9 */
    public static /* synthetic */ void m87725j9(UpgradeBetaDialogFragment upgradeBetaDialogFragment, View view) {
        upgradeBetaDialogFragment.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        C26112r.m106771n(upgradeBetaDialogFragment.requireContext());
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse(upgradeBetaDialogFragment.f81190d.getApkInfo_part().getPartdownloadurl()));
        intent.addFlags(268435456);
        if (intent.resolveActivity(upgradeBetaDialogFragment.requireContext().getPackageManager()) != null) {
            upgradeBetaDialogFragment.startActivity(intent);
        }
        upgradeBetaDialogFragment.dismiss();
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: k9 */
    public static /* synthetic */ void m87726k9(UpgradeBetaDialogFragment upgradeBetaDialogFragment, View view) {
        upgradeBetaDialogFragment.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        upgradeBetaDialogFragment.dismiss();
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.f81190d = (VersionInfo) getArguments().getParcelable("versionInfo");
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.dialog_fragment_upgrade_beta, container, false);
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
    @SuppressLint({"SetTextI18n"})
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        Window window = requireDialog().getWindow();
        Objects.requireNonNull(window);
        window.setBackgroundDrawable(new ColorDrawable(0));
        view.findViewById(C8207R.id.btnDismiss).setOnClickListener(new View.OnClickListener() { // from class: fm.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                UpgradeBetaDialogFragment.m87726k9(this.f127342a, view2);
            }
        });
        ((TextView) view.findViewById(C8207R.id.tvTitle)).setText(ExifInterface.GPS_MEASUREMENT_INTERRUPTED + this.f81190d.getApkInfo_part().getPartversion() + " " + getString(C8207R.string.settings_beta_version_experience_invitation));
        TextView textView = (TextView) view.findViewById(C8207R.id.tvNotes);
        textView.setMovementMethod(ScrollingMovementMethod.getInstance());
        String partmessage = this.f81190d.getApkInfo_part().getPartmessage();
        if (partmessage == null) {
            partmessage = "";
        }
        textView.setText(partmessage);
        view.findViewById(C8207R.id.btnNegative).setOnClickListener(new View.OnClickListener() { // from class: fm.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                UpgradeBetaDialogFragment.m87724i9(this.f127343a, view2);
            }
        });
        view.findViewById(C8207R.id.btnPositive).setOnClickListener(new View.OnClickListener() { // from class: fm.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                UpgradeBetaDialogFragment.m87725j9(this.f127344a, view2);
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
