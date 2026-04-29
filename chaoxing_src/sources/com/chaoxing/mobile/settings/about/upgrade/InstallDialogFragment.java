package com.chaoxing.mobile.settings.about.upgrade;

import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.core.content.FileProvider;
import ba.C2934b;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.settings.about.model.VersionInfo;
import com.chaoxing.mobile.settings.about.upgrade.InstallDialogFragment;
import com.networkbench.agent.impl.fragmentadapt.FragmentTrackHelper;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import fm.C33105g;
import java.io.File;
import java.util.Objects;
import p010a9.C0112b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class InstallDialogFragment extends AppCompatDialogFragment {

    /* renamed from: e */
    public static final String f81187e = "versionInfo";

    /* renamed from: d */
    public VersionInfo f81188d;

    /* renamed from: l9 */
    public static InstallDialogFragment m87723l9(@NonNull VersionInfo versionInfo) {
        InstallDialogFragment installDialogFragment = new InstallDialogFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable("versionInfo", versionInfo);
        installDialogFragment.setArguments(bundle);
        return installDialogFragment;
    }

    /* renamed from: i9 */
    public static /* synthetic */ void m87720i9(InstallDialogFragment installDialogFragment, View view) {
        Uri uriFromFile;
        installDialogFragment.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        try {
            File file = new File(C33105g.m134483j(view.getContext()), C33105g.m134484k(installDialogFragment.f81188d.getApkInfo().getShowedversion()));
            Intent intent = new Intent("android.intent.action.VIEW");
            if (Build.VERSION.SDK_INT >= 24) {
                uriFromFile = FileProvider.getUriForFile(view.getContext(), C0112b.m560a() + ".appFileProvider", file);
                intent.addFlags(1);
            } else {
                uriFromFile = Uri.fromFile(file);
            }
            intent.setDataAndType(uriFromFile, "application/vnd.android.package-archive");
            intent.addFlags(268435456);
            if (intent.resolveActivity(view.getContext().getPackageManager()) != null) {
                view.getContext().startActivity(intent);
            }
        } catch (Exception e11) {
            C2934b.m4126j().m4157d("安装失败", e11);
        }
        installDialogFragment.dismiss();
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: j9 */
    public static /* synthetic */ void m87721j9(InstallDialogFragment installDialogFragment, View view) {
        installDialogFragment.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        installDialogFragment.dismiss();
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: k9 */
    public static /* synthetic */ void m87722k9(InstallDialogFragment installDialogFragment, View view) {
        installDialogFragment.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        C33105g.m134486m(view.getContext(), installDialogFragment.f81188d.getApkInfo().getShowedversion());
        installDialogFragment.dismiss();
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.f81188d = (VersionInfo) getArguments().getParcelable("versionInfo");
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.dialog_fragment_install, container, false);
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
        super.onViewCreated(view, savedInstanceState);
        Window window = requireDialog().getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = (int) TypedValue.applyDimension(1, 300.0f, requireDialog().getContext().getResources().getDisplayMetrics());
        window.setAttributes(attributes);
        Window window2 = requireDialog().getWindow();
        Objects.requireNonNull(window2);
        window2.setBackgroundDrawable(new ColorDrawable(0));
        view.findViewById(C8207R.id.btnClose).setOnClickListener(new View.OnClickListener() { // from class: fm.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                InstallDialogFragment.m87722k9(this.f127319a, view2);
            }
        });
        view.findViewById(C8207R.id.btnNegative).setOnClickListener(new View.OnClickListener() { // from class: fm.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                InstallDialogFragment.m87721j9(this.f127320a, view2);
            }
        });
        view.findViewById(C8207R.id.btnPositive).setOnClickListener(new View.OnClickListener() { // from class: fm.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                InstallDialogFragment.m87720i9(this.f127321a, view2);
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
