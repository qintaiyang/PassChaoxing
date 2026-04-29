package com.chaoxing.facedetection.sensetime.activity;

import android.R;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.log.C6338g;
import com.chaoxing.facedetection.CollectResult;
import com.chaoxing.facedetection.FaceCollector;
import com.chaoxing.facedetection.bean.CollectConfig;
import com.chaoxing.facedetection.bean.CollectFile;
import com.chaoxing.facedetection.bean.SenseDetectResult;
import com.chaoxing.facedetection.sensetime.C6897R;
import com.chaoxing.facedetection.sensetime.activity.SenseFaceFragment;
import com.chaoxing.facedetection.sensetime.bean.SenseSession;
import com.chaoxing.facedetection.sensetime.view.SenseFaceOverlay;
import com.chaoxing.facedetection.widget.AspectRatio;
import com.chaoxing.facedetection.widget.C6921g;
import com.chaoxing.facedetection.widget.CameraView;
import com.chaoxing.library.app.DialogC8106g;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.library.widget.CToolbar;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensetime.senseid.Message;
import lb.C37424d;
import p652ib.C33941a;
import p713kb.C35297b;
import p766mb.C37723a;
import p766mb.C37725c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class SenseFaceFragment extends BaseFragment {

    /* renamed from: r */
    public static final int f21677r = 4097;

    /* renamed from: s */
    public static final int f21678s = 4098;

    /* renamed from: t */
    public static final int f21679t = 4099;

    /* renamed from: u */
    public static final String[] f21680u = {"android.permission.CAMERA"};

    /* renamed from: e */
    public ConstraintLayout f21681e;

    /* renamed from: f */
    public CToolbar f21682f;

    /* renamed from: g */
    public CameraView f21683g;

    /* renamed from: h */
    public SenseFaceOverlay f21684h;

    /* renamed from: i */
    public TextView f21685i;

    /* renamed from: j */
    public View f21686j;

    /* renamed from: l */
    public boolean f21688l;

    /* renamed from: m */
    public CollectConfig f21689m;

    /* renamed from: o */
    public C37424d f21691o;

    /* renamed from: p */
    public SenseFaceViewModel f21692p;

    /* renamed from: k */
    public float f21687k = 1.0f;

    /* renamed from: n */
    public SenseDetectResult f21690n = new SenseDetectResult();

    /* renamed from: q */
    public final CameraView.AbstractC6911b f21693q = new C6898a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.facedetection.sensetime.activity.SenseFaceFragment$a */
    public class C6898a extends CameraView.AbstractC6911b {
        public C6898a() {
        }

        @Override // com.chaoxing.facedetection.widget.CameraView.AbstractC6911b
        /* renamed from: a */
        public void mo25255a(CameraView cameraView) {
            SenseFaceFragment.this.f21684h.m25478o();
        }

        @Override // com.chaoxing.facedetection.widget.CameraView.AbstractC6911b
        /* renamed from: b */
        public void mo25256b(Exception exc) {
            SenseFaceFragment senseFaceFragment = SenseFaceFragment.this;
            senseFaceFragment.m25434T9(senseFaceFragment.getString(C6897R.string.face_sense_open_camera_error), -1);
            C6338g.b bVarM22917b = C6335d.m22917b();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("cx_sense_face:camera err:");
            sb2.append(exc != null ? exc.getMessage() : "");
            bVarM22917b.m22960c(sb2.toString());
        }
    }

    /* renamed from: S9 */
    private void m25405S9(int i11) {
        if (i11 != 1) {
            int iM155202a = C37725c.m155202a(requireContext(), 50.0f);
            this.f21684h.setPadding(0, iM155202a, 0, iM155202a);
            ConstraintSet constraintSet = new ConstraintSet();
            constraintSet.clone(this.f21681e);
            constraintSet.connect(C6897R.id.camera_view, 4, 0, 4);
            constraintSet.setDimensionRatio(C6897R.id.camera_view, "4:3");
            constraintSet.constrainHeight(C6897R.id.tv_tip, iM155202a);
            constraintSet.applyTo(this.f21681e);
            return;
        }
        int iM155202a2 = C37725c.m155202a(requireContext(), 50.0f);
        int iM155202a3 = C37725c.m155202a(requireContext(), 100.0f);
        this.f21684h.setPadding(iM155202a2, iM155202a3, iM155202a2, 0);
        ConstraintSet constraintSet2 = new ConstraintSet();
        constraintSet2.clone(this.f21681e);
        constraintSet2.clear(C6897R.id.camera_view, 4);
        constraintSet2.setDimensionRatio(C6897R.id.camera_view, "3:4");
        constraintSet2.constrainHeight(C6897R.id.tv_tip, iM155202a3);
        constraintSet2.applyTo(this.f21681e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: B9 */
    public void m25394B9(int i11) {
        this.f21690n.setResult(0);
        this.f21690n.setErrCode(i11);
        CollectResult collectResult = new CollectResult();
        collectResult.setCollectType(this.f21689m.getCollectType());
        collectResult.setLiveDetectionStatus(i11);
        collectResult.setSenseDetectResult(this.f21690n);
        FaceCollector.m25174g().m25180i(collectResult);
        requireActivity().finish();
    }

    /* renamed from: E9 */
    private void m25396E9() {
        this.f21686j.setVisibility(8);
    }

    /* renamed from: F9 */
    private void m25397F9() {
        this.f21684h.setTimeOutTime(30000);
        this.f21682f.getBottomLine().setVisibility(8);
        m25405S9(getResources().getConfiguration().orientation);
        this.f21692p.m25448a().setValue(Boolean.FALSE);
        if (getArguments() != null) {
            this.f21689m = (CollectConfig) getArguments().getParcelable(CollectConfig.TAG);
        }
        CollectConfig collectConfig = this.f21689m;
        if (collectConfig == null) {
            collectConfig = new CollectConfig();
        }
        this.f21689m = collectConfig;
        collectConfig.setCollectType(1);
        this.f21691o.m153744t(this.f21683g, this.f21684h);
        m25428D9();
    }

    /* renamed from: H9 */
    private boolean m25398H9(CollectFile collectFile) {
        return (this.f21689m.isSupportOpenUpload() && collectFile.getCollectState() == 1) || this.f21689m.isForceOpenUpload();
    }

    /* renamed from: I9 */
    public static SenseFaceFragment m25399I9(CollectConfig collectConfig) {
        SenseFaceFragment senseFaceFragment = new SenseFaceFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable(CollectConfig.TAG, collectConfig);
        senseFaceFragment.setArguments(bundle);
        return senseFaceFragment;
    }

    /* renamed from: J9 */
    private void m25400J9() {
        this.f21691o.m153740p().observe(getViewLifecycleOwner(), new Observer() { // from class: jb.k
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f132676a.m25433O9(((Integer) obj).intValue());
            }
        });
        this.f21691o.m153739o().observe(getViewLifecycleOwner(), new Observer() { // from class: jb.l
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f132677a.m25432N9((C35297b) obj);
            }
        });
        this.f21691o.m153738n().observe(getViewLifecycleOwner(), new Observer() { // from class: jb.m
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f132678a.m25431M9((C35297b) obj);
            }
        });
        this.f21691o.m153737m().observe(getViewLifecycleOwner(), new Observer() { // from class: jb.n
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f132679a.m25430L9((CollectFile) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: K9 */
    public void m25401K9() {
        int collectTimeoutType = this.f21689m.getCollectTimeoutType();
        if (collectTimeoutType == 1) {
            m25436Y9();
            m25408W9();
        } else if (collectTimeoutType == 2) {
            m25427A9();
        } else {
            m25436Y9();
            m25394B9(0);
        }
    }

    /* renamed from: Q9 */
    private void m25403Q9() {
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.fromParts("package", requireContext().getPackageName(), null));
        startActivityForResult(intent, 4098);
    }

    /* renamed from: R9 */
    private void m25404R9() {
        String[] strArr = f21680u;
        if (C37723a.m155198e(this, strArr)) {
            m25407V9(false);
        } else {
            C37723a.m155197d(this, 4097, strArr);
        }
    }

    /* renamed from: U9 */
    private void m25406U9() {
        this.f21686j.setVisibility(0);
    }

    /* renamed from: V9 */
    private void m25407V9(final boolean z11) {
        DialogC8106g dialogC8106g = new DialogC8106g(requireContext());
        dialogC8106g.m31039t(C6897R.string.face_sense_camera_permission_prompt);
        dialogC8106g.m31044y(C6897R.string.face_sense_camera_permission_content);
        dialogC8106g.m31026K(C6897R.string.face_sense_camera_permission_to_set, new DialogInterface.OnClickListener() { // from class: jb.a
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                SenseFaceFragment.m25411k9(this.f132665a, z11, dialogInterface, i11);
            }
        });
        dialogC8106g.m31021F(C6897R.string.face_sense_camera_permission_jump_over, new DialogInterface.OnClickListener() { // from class: jb.g
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                this.f132672a.m25394B9(-1);
            }
        }).setCancelable(false);
        dialogC8106g.show();
    }

    /* renamed from: W9 */
    private void m25408W9() {
        DialogC8106g dialogC8106g = new DialogC8106g(requireContext());
        dialogC8106g.m31044y(C6897R.string.face_sense_collect_timeout);
        dialogC8106g.m31026K(C6897R.string.face_sense_retry, new DialogInterface.OnClickListener() { // from class: jb.o
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                SenseFaceFragment.m25420t9(this.f132680a, dialogInterface, i11);
            }
        }).m31021F(R.string.cancel, new DialogInterface.OnClickListener() { // from class: jb.b
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                this.f132667a.m25394B9(0);
            }
        });
        dialogC8106g.setCancelable(false);
        dialogC8106g.show();
    }

    /* renamed from: Z9 */
    private void m25409Z9(CollectFile collectFile) {
        this.f21692p.m25453f(true);
        m25406U9();
        this.f21691o.m153747w(collectFile).observe(this, new Observer() { // from class: jb.i
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SenseFaceFragment.m25416p9(this.f132674a, (CollectResult) obj);
            }
        });
    }

    /* renamed from: k9 */
    public static /* synthetic */ void m25411k9(SenseFaceFragment senseFaceFragment, boolean z11, DialogInterface dialogInterface, int i11) {
        if (z11) {
            senseFaceFragment.m25403Q9();
        } else {
            senseFaceFragment.getClass();
            C37723a.m155197d(senseFaceFragment, 4097, f21680u);
        }
    }

    /* renamed from: D9 */
    public final void m25428D9() {
        this.f21692p.m25452e(false);
        this.f21690n = new SenseDetectResult();
        this.f21691o.m153736l().observe(getViewLifecycleOwner(), new Observer() { // from class: jb.j
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SenseFaceFragment.m25419s9(this.f132675a, (DataModel) obj);
            }
        });
    }

    /* renamed from: G9 */
    public final void m25429G9() {
        this.f21683g.setFacing(1);
        this.f21683g.setAspectRatio(AspectRatio.m25479of(4, 3));
        this.f21683g.setPreviewSize(new C6921g(640, 480));
        this.f21683g.mo25482a(this.f21693q);
    }

    /* renamed from: L9 */
    public final void m25430L9(CollectFile collectFile) {
        this.f21692p.m25452e(true);
        m25436Y9();
        CollectFile collectFile2 = new CollectFile();
        collectFile2.setPath(collectFile.getPath());
        collectFile2.setSenseDetectResult(this.f21690n);
        if (this.f21689m.getCollectType() != 1 || !m25398H9(collectFile2)) {
            m25409Z9(collectFile2);
            return;
        }
        m25396E9();
        Intent intent = new Intent(requireContext(), (Class<?>) SenseFaceUploadActivity.class);
        intent.putExtra("collect_type", this.f21689m.getCollectType());
        intent.putExtra("upload_tips", this.f21689m.getUploadTips());
        intent.putExtra("collect_file", collectFile2);
        startActivityForResult(intent, 4099);
    }

    /* renamed from: M9 */
    public final void m25431M9(C35297b c35297b) {
        this.f21692p.m25452e(true);
        this.f21690n.setResult(c35297b.f133299a != 0 ? 0 : 1);
        this.f21690n.setErrCode(c35297b.f133299a);
        this.f21690n.setErrMsg(c35297b.f133300b);
        C6335d.m22917b().m22960c("cx_sense_face:detect_result:" + c35297b.f133299a + "  msg:" + c35297b.f133300b);
        m25406U9();
        m25427A9();
    }

    /* renamed from: N9 */
    public final void m25432N9(C35297b c35297b) {
        int i11 = c35297b.f133299a;
        if (i11 != 0) {
            String strM137073b = C33941a.m137073b(i11);
            if (TextUtils.isEmpty(strM137073b)) {
                return;
            }
            this.f21685i.setText(strM137073b);
            return;
        }
        Message message = c35297b.f133301c;
        if (message == null) {
            return;
        }
        String strM137072a = C33941a.m137072a(message);
        if (!TextUtils.isEmpty(strM137072a)) {
            this.f21685i.setText(strM137072a);
        }
        if (c35297b.f133301c.getActionType() != 0 || c35297b.f133301c.getColor() <= 0) {
            return;
        }
        int color = c35297b.f133301c.getColor() | (-16777216);
        this.f21681e.setBackgroundColor(color);
        this.f21684h.setMaskColor(color);
    }

    /* renamed from: O9 */
    public final void m25433O9(int i11) {
        if (i11 == 0) {
            this.f21684h.m25476m();
            return;
        }
        this.f21690n.setErrCode(i11);
        this.f21690n.setErrMsg("sense init error");
        C6335d.m22917b().m22960c("cx_sense_face:init_err:" + i11);
        this.f21692p.m25448a().postValue(Boolean.TRUE);
    }

    /* renamed from: T9 */
    public final void m25434T9(String str, final int i11) {
        DialogC8106g dialogC8106g = new DialogC8106g(requireContext());
        dialogC8106g.m31017B(str);
        dialogC8106g.m31026K(C6897R.string.face_sense_closed, new DialogInterface.OnClickListener() { // from class: jb.c
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i12) {
                this.f132668a.m25394B9(i11);
            }
        });
        dialogC8106g.setCancelable(false);
        dialogC8106g.show();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.f21691o.m153745u();
        super.onDestroyView();
    }

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        this.f21681e = (ConstraintLayout) view.findViewById(C6897R.id.cl_container);
        this.f21682f = (CToolbar) view.findViewById(C6897R.id.toolbar);
        this.f21683g = (CameraView) view.findViewById(C6897R.id.camera_view);
        this.f21684h = (SenseFaceOverlay) view.findViewById(C6897R.id.view_sense_overlay);
        this.f21685i = (TextView) view.findViewById(C6897R.id.tv_tip);
        this.f21686j = view.findViewById(C6897R.id.view_loading);
        ViewCompat.setOnApplyWindowInsetsListener(this.f21681e, new OnApplyWindowInsetsListener() { // from class: jb.d
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view2, WindowInsetsCompat windowInsetsCompat) {
                return SenseFaceFragment.m25413m9(view2, windowInsetsCompat);
            }
        });
        this.f21682f.setOnActionClickListener(new CToolbar.InterfaceC8173c() { // from class: jb.e
            @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
            public final void onActionClick(CToolbar cToolbar, View view2) {
                this.f132670a.m25402P9(cToolbar, view2);
            }
        });
        this.f21684h.setOnTimeoutListener(new SenseFaceOverlay.InterfaceC6907b() { // from class: jb.f
            @Override // com.chaoxing.facedetection.sensetime.view.SenseFaceOverlay.InterfaceC6907b
            public final void onTimeout() {
                this.f132671a.m25401K9();
            }
        });
        m25429G9();
        m25400J9();
        m25397F9();
    }

    /* renamed from: C9 */
    private void m25395C9() {
        if (getLifecycle().getCurrentState() == Lifecycle.State.RESUMED) {
            m25435X9();
        } else if (getLifecycle().getCurrentState() == Lifecycle.State.STARTED) {
            m22178i9().post(new Runnable() { // from class: jb.h
                @Override // java.lang.Runnable
                public final void run() {
                    SenseFaceFragment.m25418r9(this.f132673a);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: P9 */
    public void m25402P9(CToolbar cToolbar, View view) {
        if (view == cToolbar.getLeftAction()) {
            requireActivity().onBackPressed();
        }
    }

    /* renamed from: m9 */
    public static /* synthetic */ WindowInsetsCompat m25413m9(View view, WindowInsetsCompat windowInsetsCompat) {
        Insets insets = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.systemBars());
        view.setPadding(insets.left, insets.f152649top, insets.right, insets.bottom);
        return windowInsetsCompat;
    }

    /* renamed from: p9 */
    public static /* synthetic */ void m25416p9(SenseFaceFragment senseFaceFragment, CollectResult collectResult) {
        senseFaceFragment.m25396E9();
        FaceCollector.m25174g().m25180i(collectResult);
        senseFaceFragment.requireActivity().finish();
    }

    /* renamed from: r9 */
    public static /* synthetic */ void m25418r9(SenseFaceFragment senseFaceFragment) {
        if (senseFaceFragment.getLifecycle().getCurrentState() == Lifecycle.State.RESUMED) {
            senseFaceFragment.m25435X9();
        }
    }

    /* renamed from: s9 */
    public static /* synthetic */ void m25419s9(SenseFaceFragment senseFaceFragment, DataModel dataModel) {
        senseFaceFragment.getClass();
        if (dataModel.getResult() == 1 && dataModel.getData() != null) {
            senseFaceFragment.f21690n.setSessionId(((SenseSession) dataModel.getData()).session_id);
            senseFaceFragment.f21691o.m153742r((SenseSession) dataModel.getData());
            return;
        }
        senseFaceFragment.f21690n.setErrCode(-101);
        senseFaceFragment.f21690n.setErrMsg(dataModel.getErrorMsg());
        C6335d.m22917b().m22960c("cx_sense_face:create_session_err:" + dataModel.getErrorMsg());
        senseFaceFragment.f21692p.m25448a().setValue(Boolean.TRUE);
    }

    /* renamed from: t9 */
    public static /* synthetic */ void m25420t9(SenseFaceFragment senseFaceFragment, DialogInterface dialogInterface, int i11) {
        senseFaceFragment.m25435X9();
        senseFaceFragment.m25428D9();
    }

    /* renamed from: A9 */
    public final void m25427A9() {
        m25406U9();
        this.f21691o.m153746v(true);
    }

    /* renamed from: X9 */
    public final void m25435X9() {
        m22178i9().removeCallbacksAndMessages(null);
        if (C37723a.m155196c(requireContext(), f21680u)) {
            this.f21688l = false;
            this.f21683g.m25487f();
            this.f21684h.m25476m();
        } else if (!this.f21688l) {
            this.f21688l = true;
            m25404R9();
        }
    }

    /* renamed from: Y9 */
    public final void m25436Y9() {
        m22178i9().removeCallbacksAndMessages(null);
        CameraView cameraView = this.f21683g;
        if (cameraView != null) {
            cameraView.m25488g();
            this.f21684h.m25478o();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i11, int i12, Intent intent) {
        super.onActivityResult(i11, i12, intent);
        if (i11 == 4098) {
            if (!C37723a.m155196c(requireContext(), f21680u)) {
                m25404R9();
            }
        } else if (i11 == 4099 && i12 == -1) {
            if (intent != null && intent.getBooleanExtra("isRetry", false)) {
                m25428D9();
            } else {
                requireActivity().finish();
            }
        }
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(@NonNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        m25405S9(configuration.orientation);
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.f21691o = new C37424d(requireContext());
        this.f21692p = (SenseFaceViewModel) new ViewModelProvider(requireActivity()).get(SenseFaceViewModel.class);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, viewGroup);
        View viewInflate = layoutInflater.inflate(C6897R.layout.face_sense_fragment_detection, viewGroup, false);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        Window window = requireActivity().getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.screenBrightness = this.f21687k;
            window.setAttributes(attributes);
        }
        m25436Y9();
    }

    @Override // androidx.fragment.app.Fragment
    public void onRequestPermissionsResult(int i11, @NonNull String[] strArr, @NonNull int[] iArr) {
        super.onRequestPermissionsResult(i11, strArr, iArr);
        if (i11 == 4097) {
            String[] strArr2 = f21680u;
            if (C37723a.m155195b(strArr2, strArr, iArr)) {
                m25395C9();
            } else if (C37723a.m155198e(this, strArr2)) {
                m25404R9();
            } else {
                m25407V9(true);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        Window window = requireActivity().getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            this.f21687k = attributes.screenBrightness;
            attributes.screenBrightness = 1.0f;
            window.setAttributes(attributes);
        }
        m25435X9();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        if (!this.f21692p.m25450c() && !this.f21692p.m25449b()) {
            requireActivity().finish();
        }
    }
}
