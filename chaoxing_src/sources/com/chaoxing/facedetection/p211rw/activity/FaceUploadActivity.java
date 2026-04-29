package com.chaoxing.facedetection.p211rw.activity;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Observer;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.chaoxing.facedetection.CollectResult;
import com.chaoxing.facedetection.FaceCollector;
import com.chaoxing.facedetection.FaceLog;
import com.chaoxing.facedetection.InterfaceC6871b;
import com.chaoxing.facedetection.UploadResult;
import com.chaoxing.facedetection.bean.CollectFile;
import com.chaoxing.facedetection.p211rw.C6878R;
import com.chaoxing.facedetection.p211rw.util.C6893d;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.app.swipeback.C8121c;
import com.chaoxing.library.widget.CToolbar;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;
import java.io.File;
import p005a4.InterfaceC0070f;
import p1144z3.AbstractC41861n;
import p572fb.C33024a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class FaceUploadActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: a */
    public CToolbar f21558a;

    /* renamed from: b */
    public ImageView f21559b;

    /* renamed from: c */
    public TextView f21560c;

    /* renamed from: d */
    public TextView f21561d;

    /* renamed from: e */
    public View f21562e;

    /* renamed from: f */
    public int f21563f;

    /* renamed from: g */
    public CollectFile f21564g;

    /* renamed from: h */
    public boolean f21565h;

    /* renamed from: i */
    public String f21566i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.facedetection.rw.activity.FaceUploadActivity$a */
    public class C6879a extends AbstractC41861n<Bitmap> {
        public C6879a() {
        }

        @Override // p1144z3.InterfaceC41863p
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo5112b(@NonNull Bitmap bitmap, @Nullable InterfaceC0070f<? super Bitmap> interfaceC0070f) {
            FaceUploadActivity.this.m25208c5(bitmap);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.facedetection.rw.activity.FaceUploadActivity$b */
    public class C6880b implements Observer<UploadResult> {
        public C6880b() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable UploadResult uploadResult) {
            FaceUploadActivity.this.m25207X4(uploadResult);
        }
    }

    /* renamed from: c5 */
    public final void m25208c5(Bitmap bitmap) {
        boolean z11 = bitmap != null && bitmap.getWidth() > bitmap.getHeight();
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) this.f21559b.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ConstraintLayout.LayoutParams(-2, -2);
        }
        if (z11) {
            ((ViewGroup.MarginLayoutParams) layoutParams).width = C6893d.m25364b(this, 360.0f);
            ((ViewGroup.MarginLayoutParams) layoutParams).height = C6893d.m25364b(this, 270.0f);
        } else {
            ((ViewGroup.MarginLayoutParams) layoutParams).width = C6893d.m25364b(this, 270.0f);
            ((ViewGroup.MarginLayoutParams) layoutParams).height = C6893d.m25364b(this, 360.0f);
        }
        layoutParams.leftToLeft = 0;
        layoutParams.rightToRight = 0;
        layoutParams.topToTop = 0;
        this.f21559b.setLayoutParams(layoutParams);
        this.f21559b.setImageBitmap(bitmap);
    }

    /* renamed from: f5 */
    public final void m25209f5() {
        CollectFile collectFile;
        this.f21565h = true;
        m25205e5();
        InterfaceC6871b interfaceC6871bM25179h = FaceCollector.m25174g().m25179h();
        FaceLog faceLogM134255a = C33024a.m134255a();
        if (interfaceC6871bM25179h == null || (collectFile = this.f21564g) == null || !C33960f.m137137m(collectFile.getPath())) {
            m25206W4();
        } else {
            this.f21564g.setFaceLog(faceLogM134255a);
            interfaceC6871bM25179h.mo25186a(this.f21564g).observe(this, new C6880b());
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        C33024a.m134256b(null);
        super.onDestroy();
    }

    /* renamed from: a5 */
    private void m25203a5() {
        this.f21562e.setVisibility(8);
    }

    /* renamed from: b5 */
    private void m25204b5() {
        this.f21560c.setOnClickListener(this);
        this.f21561d.setOnClickListener(this);
    }

    /* renamed from: e5 */
    private void m25205e5() {
        this.f21562e.setVisibility(0);
    }

    private void initView() {
        CToolbar cToolbar = (CToolbar) findViewById(C6878R.id.toolbar);
        this.f21558a = cToolbar;
        cToolbar.getLeftAction().setVisibility(8);
        this.f21558a.setTitle(C6878R.string.face_upload_face_collect);
        this.f21559b = (ImageView) findViewById(C6878R.id.iv_face);
        this.f21560c = (TextView) findViewById(C6878R.id.tv_upload);
        this.f21561d = (TextView) findViewById(C6878R.id.tv_retry);
        TextView textView = (TextView) findViewById(C6878R.id.tv_tips);
        if (C33960f.m137137m(this.f21566i)) {
            textView.setText(this.f21566i);
        } else {
            textView.setText(C6878R.string.face_upload_tips);
        }
        this.f21562e = findViewById(C6878R.id.view_loading);
        CollectFile collectFile = this.f21564g;
        if (collectFile == null || !C33960f.m137137m(collectFile.getPath())) {
            return;
        }
        File file = new File(this.f21564g.getPath());
        if (file.exists()) {
            ComponentCallbacks2C5403c.m17357H(this).mo17592t().mo17509k(Uri.fromFile(file)).m17544j1(new C6879a());
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f21565h) {
            return;
        }
        super.onBackPressed();
    }

    private void init() {
        this.f21563f = getIntent().getIntExtra("collect_type", 1);
        this.f21564g = (CollectFile) getIntent().getParcelableExtra("collect_file");
        this.f21566i = getIntent().getStringExtra("upload_tips");
    }

    /* renamed from: W4 */
    public final void m25206W4() {
        m25203a5();
        CollectResult collectResult = new CollectResult();
        collectResult.setCollectType(this.f21563f);
        FaceCollector.m25174g().m25180i(collectResult);
        setResult(-1);
        finish();
    }

    @SuppressLint({"WrongConstant"})
    /* renamed from: X4 */
    public final void m25207X4(UploadResult uploadResult) {
        m25203a5();
        CollectResult collectResult = new CollectResult();
        collectResult.setResult(1);
        collectResult.setCollectType(this.f21563f);
        CollectFile collectFile = this.f21564g;
        if (collectFile != null) {
            collectResult.setLiveDetectionStatus(collectFile.getCollectState());
            collectResult.setImagePath(this.f21564g.getPath());
            collectResult.setFaceLog(this.f21564g.getFaceLog());
        }
        collectResult.setUploadResult(uploadResult);
        FaceCollector.m25174g().m25180i(collectResult);
        setResult(-1);
        finish();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        int id2 = view.getId();
        if (id2 == C6878R.id.tv_upload) {
            m25209f5();
        } else if (id2 == C6878R.id.tv_retry) {
            finish();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(bundle);
        C8121c.m31110c(this).m31129n(false);
        setContentView(C6878R.layout.face_activity_face_upload);
        init();
        initView();
        m25204b5();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // android.app.Activity
    public void onRestart() {
        NBSAppInstrumentation.activityRestartBeginIns(this);
        super.onRestart();
        NBSAppInstrumentation.activityRestartEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }
}
