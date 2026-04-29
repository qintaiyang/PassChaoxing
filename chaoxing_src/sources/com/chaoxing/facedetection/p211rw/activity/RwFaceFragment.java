package com.chaoxing.facedetection.p211rw.activity;

import android.R;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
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
import com.chaoxing.facedetection.FaceLog;
import com.chaoxing.facedetection.InterfaceC6871b;
import com.chaoxing.facedetection.UploadResult;
import com.chaoxing.facedetection.bean.CollectConfig;
import com.chaoxing.facedetection.bean.CollectFile;
import com.chaoxing.facedetection.p211rw.C6878R;
import com.chaoxing.facedetection.p211rw.FaceDetectAction;
import com.chaoxing.facedetection.p211rw.activity.RwFaceFragment;
import com.chaoxing.facedetection.p211rw.capture.picture.C6884b;
import com.chaoxing.facedetection.p211rw.capture.video.C6887b;
import com.chaoxing.facedetection.p211rw.util.C6892c;
import com.chaoxing.facedetection.p211rw.util.C6893d;
import com.chaoxing.facedetection.p211rw.view.FaceDetectStepLayout;
import com.chaoxing.facedetection.p211rw.view.FaceOverlayView;
import com.chaoxing.facedetection.widget.AspectRatio;
import com.chaoxing.facedetection.widget.C6921g;
import com.chaoxing.facedetection.widget.CameraView;
import com.chaoxing.library.app.DialogC8106g;
import com.chaoxing.library.widget.CToolbar;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import gb.AbstractC33329a;
import gb.C33330b;
import p542eb.C32799d;
import p572fb.C33024a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class RwFaceFragment extends BaseFragment {

    /* renamed from: A */
    public static final int f21569A = 51715;

    /* renamed from: B */
    public static final int f21570B = 2;

    /* renamed from: v */
    public static final String[] f21571v = {"android.permission.CAMERA"};

    /* renamed from: w */
    public static final int f21572w = 0;

    /* renamed from: x */
    public static final int f21573x = 1;

    /* renamed from: y */
    public static final int f21574y = 51713;

    /* renamed from: z */
    public static final int f21575z = 51714;

    /* renamed from: e */
    public CToolbar f21576e;

    /* renamed from: f */
    public CameraView f21577f;

    /* renamed from: g */
    public FaceOverlayView f21578g;

    /* renamed from: h */
    public AppCompatTextView f21579h;

    /* renamed from: i */
    public AppCompatTextView f21580i;

    /* renamed from: j */
    public FaceDetectStepLayout f21581j;

    /* renamed from: k */
    public View f21582k;

    /* renamed from: l */
    public TextView f21583l;

    /* renamed from: m */
    public TextView f21584m;

    /* renamed from: n */
    public RelativeLayout f21585n;

    /* renamed from: o */
    public AbstractC33329a f21586o;

    /* renamed from: p */
    public RwFaceViewModel f21587p;

    /* renamed from: q */
    public C32799d f21588q;

    /* renamed from: r */
    public boolean f21589r;

    /* renamed from: s */
    public CollectConfig f21590s;

    /* renamed from: t */
    public int f21591t;

    /* renamed from: u */
    public final CameraView.AbstractC6911b f21592u = new C6881a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.facedetection.rw.activity.RwFaceFragment$a */
    public class C6881a extends CameraView.AbstractC6911b {
        public C6881a() {
        }

        @Override // com.chaoxing.facedetection.widget.CameraView.AbstractC6911b
        /* renamed from: a */
        public void mo25255a(CameraView cameraView) {
            if (RwFaceFragment.this.f21578g != null) {
                RwFaceFragment.this.f21578g.m25392r();
            }
        }

        @Override // com.chaoxing.facedetection.widget.CameraView.AbstractC6911b
        /* renamed from: b */
        public void mo25256b(Exception exc) {
            DialogC8106g dialogC8106g = new DialogC8106g(RwFaceFragment.this.requireContext());
            dialogC8106g.m31044y(C6878R.string.face_open_camera_error);
            dialogC8106g.m31026K(C6878R.string.face_closed, new DialogInterface.OnClickListener() { // from class: fb.o
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i11) {
                    RwFaceFragment.this.m25236A9(-1);
                }
            });
            dialogC8106g.setCancelable(false);
            dialogC8106g.show();
            C6338g.b bVarM22917b = C6335d.m22917b();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("cx_rw_face:camera err:");
            sb2.append(exc != null ? exc.getMessage() : "");
            bVarM22917b.m22960c(sb2.toString());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.facedetection.rw.activity.RwFaceFragment$b */
    public class C6882b implements Observer<Boolean> {
        public C6882b() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Boolean bool) {
            RwFaceFragment.this.m25252X9();
            RwFaceFragment.this.m25250V9();
        }
    }

    /* renamed from: n9 */
    public static /* synthetic */ void m25223n9(RwFaceFragment rwFaceFragment, DialogInterface dialogInterface, int i11) {
        rwFaceFragment.f21591t = 0;
        rwFaceFragment.f21583l.setText(C6878R.string.face_no_face_detected);
        rwFaceFragment.f21579h.setText(C6878R.string.face_no_face_detected);
        rwFaceFragment.m25251W9();
        rwFaceFragment.f21586o.mo25299n(true);
    }

    /* renamed from: F9 */
    private void m25212F9() {
        this.f21577f.setFacing(1);
        this.f21577f.setAspectRatio(AspectRatio.m25479of(16, 9));
        this.f21577f.setPreviewSize(new C6921g(1280, 720));
        this.f21577f.setPictureSize(new C6921g(1280, 720));
        this.f21578g.setDebug(this.f21588q.m133355k());
        this.f21578g.setTimeOutTime(this.f21590s.getCollectType() > 0 ? 10000 : 20000);
        this.f21581j.setMaxStep(this.f21588q.m133354j());
        m25248S9(getResources().getConfiguration().orientation);
        this.f21586o.mo25298j(this.f21577f, this.f21578g.getLimitRect());
    }

    /* renamed from: I9 */
    public static RwFaceFragment m25213I9(CollectConfig collectConfig) {
        RwFaceFragment rwFaceFragment = new RwFaceFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable(CollectConfig.TAG, collectConfig);
        rwFaceFragment.setArguments(bundle);
        return rwFaceFragment;
    }

    /* renamed from: J9 */
    private void m25214J9() {
        this.f21586o.m135107g().observe(getViewLifecycleOwner(), new Observer() { // from class: fb.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f127183a.m25247O9((C33330b) obj);
            }
        });
        this.f21586o.m135106f().observe(getViewLifecycleOwner(), new Observer() { // from class: fb.f
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f127187a.m25246N9(((Integer) obj).intValue());
            }
        });
        this.f21586o.m135104d().observe(getViewLifecycleOwner(), new Observer() { // from class: fb.g
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f127188a.m25244L9((FaceLog) obj);
            }
        });
        this.f21586o.m135105e().observe(getViewLifecycleOwner(), new Observer() { // from class: fb.h
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f127189a.m25245M9((RectF[]) obj);
            }
        });
    }

    /* renamed from: Q9 */
    private void m25216Q9() {
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.fromParts("package", requireContext().getPackageName(), null));
        startActivityForResult(intent, f21575z);
    }

    /* renamed from: R9 */
    private void m25217R9() {
        String[] strArr = f21571v;
        if (C6892c.m25362e(this, strArr)) {
            m25218U9(false);
        } else {
            C6892c.m25361d(this, f21574y, strArr);
        }
    }

    /* renamed from: U9 */
    private void m25218U9(final boolean z11) {
        DialogC8106g dialogC8106g = new DialogC8106g(requireContext());
        dialogC8106g.m31039t(C6878R.string.face_camera_permission_prompt);
        dialogC8106g.m31044y(C6878R.string.face_camera_permission_content);
        dialogC8106g.m31026K(C6878R.string.face_camera_permission_to_set, new DialogInterface.OnClickListener() { // from class: fb.l
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                RwFaceFragment.m25229t9(this.f127194a, z11, dialogInterface, i11);
            }
        });
        dialogC8106g.m31021F(C6878R.string.face_camera_permission_jump_over, new DialogInterface.OnClickListener() { // from class: fb.m
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                this.f127196a.m25236A9(-1);
            }
        }).setCancelable(false);
        dialogC8106g.show();
    }

    /* renamed from: t9 */
    public static /* synthetic */ void m25229t9(RwFaceFragment rwFaceFragment, boolean z11, DialogInterface dialogInterface, int i11) {
        if (z11) {
            rwFaceFragment.m25216Q9();
        } else {
            rwFaceFragment.getClass();
            C6892c.m25361d(rwFaceFragment, f21574y, f21571v);
        }
    }

    /* renamed from: A9 */
    public final void m25236A9(int i11) {
        CollectResult collectResult = new CollectResult();
        collectResult.setCollectType(this.f21590s.getCollectType());
        collectResult.setLiveDetectionStatus(i11);
        FaceCollector.m25174g().m25180i(collectResult);
        requireActivity().finish();
    }

    /* renamed from: C9 */
    public final void m25238C9() {
        int collectTimeoutType = this.f21590s.getCollectTimeoutType();
        if (collectTimeoutType == 1) {
            m25252X9();
            m25250V9();
        } else if (collectTimeoutType != 2) {
            m25252X9();
            m25236A9(0);
        } else {
            AbstractC33329a abstractC33329a = this.f21586o;
            if (abstractC33329a instanceof C6884b) {
                ((C6884b) abstractC33329a).m25291S();
            }
        }
    }

    /* renamed from: D9 */
    public final void m25239D9() {
        ((C6887b) this.f21586o).m25334E().observe(this, new C6882b());
    }

    /* renamed from: E9 */
    public void m25240E9() {
        this.f21582k.setVisibility(8);
    }

    /* renamed from: H9 */
    public final boolean m25242H9(CollectFile collectFile) {
        return (this.f21590s.isSupportOpenUpload() && collectFile.getCollectState() == 1) || this.f21590s.isForceOpenUpload();
    }

    /* renamed from: K9 */
    public final void m25243K9() {
        if (this.f21590s.getCollectType() > 0) {
            this.f21591t++;
            this.f21584m.setVisibility(0);
            int i11 = this.f21591t;
            if (i11 < 2) {
                this.f21586o.m135111l(i11);
                this.f21578g.m25390p();
                return;
            }
        }
        this.f21586o.m135112m(true);
        if (this.f21586o instanceof C6887b) {
            m25239D9();
        } else {
            m25238C9();
        }
    }

    /* renamed from: M9 */
    public final void m25245M9(RectF[] rectFArr) {
        if (rectFArr != null) {
            this.f21578g.m25387m(rectFArr);
        }
    }

    /* renamed from: N9 */
    public final void m25246N9(int i11) {
        if (i11 >= this.f21588q.m133354j()) {
            this.f21578g.m25392r();
        } else {
            FaceDetectAction faceDetectActionM135103c = this.f21586o.m135103c();
            if (faceDetectActionM135103c != null) {
                this.f21580i.setText(faceDetectActionM135103c.getDesc());
            }
            this.f21578g.m25390p();
        }
        this.f21581j.setStep(i11);
    }

    /* renamed from: O9 */
    public final void m25247O9(C33330b c33330b) {
        if (c33330b == null) {
            return;
        }
        if (c33330b.f127832a == -1) {
            c33330b.f127832a = this.f21578g.m25386l() ? 1 : 0;
        }
        if (c33330b.f127832a == 1) {
            this.f21583l.setText(C6878R.string.face_keep_sufficient_light);
            this.f21579h.setText(c33330b.f127833b);
            this.f21579h.setVisibility(0);
            this.f21578g.setTipsVisible(true);
            return;
        }
        this.f21583l.setText(c33330b.f127833b);
        this.f21579h.setText(c33330b.f127833b);
        this.f21579h.setVisibility(8);
        this.f21578g.setTipsVisible(false);
    }

    /* renamed from: S9 */
    public final void m25248S9(int i11) {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f21585n.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(14);
        }
        if (i11 == 1) {
            int iM25364b = C6893d.m25364b(requireContext(), 320.0f);
            layoutParams.width = (int) ((iM25364b * 3) / 4.0f);
            layoutParams.height = iM25364b;
        } else {
            int iMin = Math.min(C6893d.m25364b(requireContext(), 360.0f), C6893d.m25365c(requireContext()) - C6893d.m25364b(requireContext(), 136.0f));
            layoutParams.width = (int) ((iMin * 16) / 9.0f);
            layoutParams.height = iMin;
        }
        this.f21585n.setLayoutParams(layoutParams);
        if (i11 == 2) {
            this.f21581j.setVisibility(8);
        }
    }

    /* renamed from: T9 */
    public void m25249T9() {
        this.f21582k.setVisibility(0);
    }

    /* renamed from: V9 */
    public final void m25250V9() {
        DialogC8106g dialogC8106g = new DialogC8106g(requireContext());
        dialogC8106g.m31044y(C6878R.string.face_collect_timeout);
        dialogC8106g.m31026K(C6878R.string.face_retry, new DialogInterface.OnClickListener() { // from class: fb.i
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                RwFaceFragment.m25223n9(this.f127190a, dialogInterface, i11);
            }
        }).m31021F(R.string.cancel, new DialogInterface.OnClickListener() { // from class: fb.j
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                this.f127191a.m25236A9(0);
            }
        });
        dialogC8106g.setCancelable(false);
        dialogC8106g.show();
    }

    /* renamed from: Y9 */
    public final void m25253Y9(final CollectFile collectFile) {
        this.f21587p.m25259b(true);
        InterfaceC6871b interfaceC6871bM25179h = FaceCollector.m25174g().m25179h();
        if (interfaceC6871bM25179h == null) {
            m25236A9(-2);
        } else {
            interfaceC6871bM25179h.mo25186a(collectFile).observe(this, new Observer() { // from class: fb.k
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    RwFaceFragment.m25227r9(this.f127192a, collectFile, (UploadResult) obj);
                }
            });
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        AbstractC33329a abstractC33329a = this.f21586o;
        if (abstractC33329a != null) {
            abstractC33329a.mo25297b();
        }
        C33024a.m134256b(null);
        super.onDestroyView();
    }

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        this.f21576e = (CToolbar) view.findViewById(C6878R.id.toolbar);
        this.f21583l = (TextView) view.findViewById(C6878R.id.tv_prompt);
        this.f21584m = (TextView) view.findViewById(C6878R.id.tv_prompt2);
        this.f21585n = (RelativeLayout) view.findViewById(C6878R.id.rl_camera);
        this.f21577f = (CameraView) view.findViewById(C6878R.id.camera_view);
        this.f21578g = (FaceOverlayView) view.findViewById(C6878R.id.face_view);
        this.f21579h = (AppCompatTextView) view.findViewById(C6878R.id.tv_tips);
        this.f21580i = (AppCompatTextView) view.findViewById(C6878R.id.tv_action_tip);
        this.f21581j = (FaceDetectStepLayout) view.findViewById(C6878R.id.view_step_layout);
        this.f21582k = view.findViewById(C6878R.id.view_loading);
        ViewCompat.setOnApplyWindowInsetsListener(requireView(), new OnApplyWindowInsetsListener() { // from class: fb.n
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view2, WindowInsetsCompat windowInsetsCompat) {
                return RwFaceFragment.m25222m9(view2, windowInsetsCompat);
            }
        });
        this.f21576e.setOnActionClickListener(new CToolbar.InterfaceC8173c() { // from class: fb.c
            @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
            public final void onActionClick(CToolbar cToolbar, View view2) {
                this.f127184a.m25215P9(cToolbar, view2);
            }
        });
        this.f21578g.setOnTimingCallback(new FaceOverlayView.InterfaceC6896b() { // from class: fb.d
            @Override // com.chaoxing.facedetection.p211rw.view.FaceOverlayView.InterfaceC6896b
            /* renamed from: a */
            public final void mo25393a() {
                this.f127185a.m25243K9();
            }
        });
        this.f21577f.mo25482a(this.f21592u);
        m25241G9();
        m25214J9();
        m25212F9();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: P9 */
    public void m25215P9(CToolbar cToolbar, View view) {
        if (view == cToolbar.getLeftAction()) {
            requireActivity().onBackPressed();
        }
    }

    /* renamed from: m9 */
    public static /* synthetic */ WindowInsetsCompat m25222m9(View view, WindowInsetsCompat windowInsetsCompat) {
        Insets insets = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.systemBars());
        view.setPadding(insets.left, insets.f152649top, insets.right, insets.bottom);
        return windowInsetsCompat;
    }

    /* renamed from: r9 */
    public static /* synthetic */ void m25227r9(RwFaceFragment rwFaceFragment, CollectFile collectFile, UploadResult uploadResult) {
        boolean z11;
        int i11;
        rwFaceFragment.m25240E9();
        int i12 = 1;
        if (uploadResult != null && uploadResult.getStatus() == 1) {
            z11 = true;
        } else {
            z11 = false;
        }
        CollectResult collectResult = new CollectResult();
        collectResult.setResult(1);
        collectResult.setCollectType(rwFaceFragment.f21590s.getCollectType());
        if (collectFile.getCollectState() != 1) {
            i12 = 0;
        }
        collectResult.setLiveDetectionStatus(i12);
        collectResult.setImagePath(collectFile.getPath());
        collectResult.setUploadResult(uploadResult);
        collectResult.setFaceLog(collectFile.getFaceLog());
        FaceCollector.m25174g().m25180i(collectResult);
        if (rwFaceFragment.f21590s.getCollectType() == 0) {
            if (z11) {
                i11 = C6878R.string.face_collect_success;
            } else {
                i11 = C6878R.string.face_collect_fail;
            }
            Toast.makeText(rwFaceFragment.requireContext(), rwFaceFragment.getString(i11), 0).show();
        }
        rwFaceFragment.requireActivity().finish();
    }

    /* renamed from: u9 */
    public static /* synthetic */ void m25230u9(RwFaceFragment rwFaceFragment) {
        if (rwFaceFragment.getLifecycle().getCurrentState() == Lifecycle.State.RESUMED) {
            rwFaceFragment.m25251W9();
        }
    }

    /* renamed from: B9 */
    public final void m25237B9() {
        if (getLifecycle().getCurrentState() == Lifecycle.State.RESUMED) {
            m25251W9();
        } else if (getLifecycle().getCurrentState() == Lifecycle.State.STARTED) {
            m22178i9().post(new Runnable() { // from class: fb.e
                @Override // java.lang.Runnable
                public final void run() {
                    RwFaceFragment.m25230u9(this.f127186a);
                }
            });
        }
    }

    /* renamed from: G9 */
    public final void m25241G9() {
        if (getArguments() != null) {
            this.f21590s = (CollectConfig) getArguments().getParcelable(CollectConfig.TAG);
        }
        CollectConfig collectConfig = this.f21590s;
        if (collectConfig == null) {
            collectConfig = new CollectConfig();
        }
        this.f21590s = collectConfig;
        if (collectConfig.getCollectType() > 1) {
            this.f21590s.setCollectType(1);
        }
        this.f21588q = new C32799d().m133356l(false).m133364t(this.f21590s.getCollectStep()).m133363s(640).m133358n(360).m133357m(20).m133360p(20).m133361q(20).m133362r(20);
        if (this.f21590s.getCollectType() == 0) {
            this.f21588q.m133364t(1);
            this.f21586o = new C6887b(requireContext(), this.f21588q);
        } else {
            this.f21586o = new C6884b(requireContext(), this.f21588q);
        }
    }

    /* renamed from: L9 */
    public final void m25244L9(FaceLog faceLog) {
        String path;
        int i11;
        m25252X9();
        if (faceLog != null) {
            path = faceLog.getPath();
        } else {
            path = "";
        }
        if (!this.f21586o.m135108h() && faceLog != null && faceLog.isLive()) {
            i11 = 1;
        } else {
            i11 = 0;
        }
        CollectFile collectFile = new CollectFile();
        collectFile.setPath(path);
        collectFile.setCollectState(i11);
        if (this.f21590s.getCollectType() == 1 && m25242H9(collectFile)) {
            C33024a.m134256b(faceLog);
            Intent intent = new Intent(requireContext(), (Class<?>) FaceUploadActivity.class);
            intent.putExtra("collect_type", this.f21590s.getCollectType());
            intent.putExtra("collect_file", collectFile);
            intent.putExtra("upload_tips", this.f21590s.getUploadTips());
            startActivityForResult(intent, f21569A);
            return;
        }
        m25249T9();
        collectFile.setFaceLog(faceLog);
        m25253Y9(collectFile);
    }

    /* renamed from: W9 */
    public final void m25251W9() {
        m22178i9().removeCallbacksAndMessages(null);
        if (C6892c.m25360c(requireContext(), f21571v)) {
            this.f21586o.m135110k();
            this.f21589r = false;
            this.f21584m.setVisibility(8);
            this.f21591t = 0;
            this.f21586o.m135112m(false);
            this.f21577f.m25487f();
            return;
        }
        if (!this.f21589r) {
            this.f21589r = true;
            m25217R9();
        }
    }

    /* renamed from: X9 */
    public final void m25252X9() {
        m22178i9().removeCallbacksAndMessages(null);
        CameraView cameraView = this.f21577f;
        if (cameraView != null) {
            cameraView.m25488g();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i11, int i12, Intent intent) {
        super.onActivityResult(i11, i12, intent);
        if (i11 == 51714) {
            if (!C6892c.m25360c(requireContext(), f21571v)) {
                m25217R9();
            }
        } else if (i11 == 51715 && i12 == -1) {
            requireActivity().finish();
        }
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(@NonNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        m25248S9(configuration.orientation);
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.f21587p = (RwFaceViewModel) new ViewModelProvider(requireActivity()).get(RwFaceViewModel.class);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, viewGroup);
        View viewInflate = layoutInflater.inflate(C6878R.layout.face_fragment_detection_rw, viewGroup, false);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onPause() {
        m25252X9();
        super.onPause();
    }

    @Override // androidx.fragment.app.Fragment
    public void onRequestPermissionsResult(int i11, @NonNull String[] strArr, @NonNull int[] iArr) {
        super.onRequestPermissionsResult(i11, strArr, iArr);
        if (i11 == 51713) {
            String[] strArr2 = f21571v;
            if (C6892c.m25359b(strArr2, strArr, iArr)) {
                m25237B9();
            } else if (C6892c.m25362e(this, strArr2)) {
                m25217R9();
            } else {
                m25218U9(true);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        m25251W9();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }
}
