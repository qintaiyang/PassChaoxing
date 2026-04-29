package com.chaoxing.facedetection.sensetime.activity;

import android.annotation.SuppressLint;
import android.content.Intent;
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
import com.chaoxing.facedetection.InterfaceC6871b;
import com.chaoxing.facedetection.UploadResult;
import com.chaoxing.facedetection.bean.CollectFile;
import com.chaoxing.facedetection.sensetime.C6897R;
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
import p766mb.C37725c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class SenseFaceUploadActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: a */
    public CToolbar f21695a;

    /* renamed from: b */
    public ImageView f21696b;

    /* renamed from: c */
    public TextView f21697c;

    /* renamed from: d */
    public TextView f21698d;

    /* renamed from: e */
    public View f21699e;

    /* renamed from: f */
    public int f21700f;

    /* renamed from: g */
    public CollectFile f21701g;

    /* renamed from: h */
    public boolean f21702h;

    /* renamed from: i */
    public String f21703i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.facedetection.sensetime.activity.SenseFaceUploadActivity$a */
    public class C6899a extends AbstractC41861n<Bitmap> {
        public C6899a() {
        }

        @Override // p1144z3.InterfaceC41863p
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo5112b(@NonNull Bitmap bitmap, @Nullable InterfaceC0070f<? super Bitmap> interfaceC0070f) {
            SenseFaceUploadActivity.this.m25443c5(bitmap);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.facedetection.sensetime.activity.SenseFaceUploadActivity$b */
    public class C6900b implements Observer<UploadResult> {
        public C6900b() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable UploadResult uploadResult) {
            SenseFaceUploadActivity.this.m25440X4(uploadResult);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c5 */
    public void m25443c5(Bitmap bitmap) {
        boolean z11 = bitmap != null && bitmap.getWidth() > bitmap.getHeight();
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) this.f21696b.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ConstraintLayout.LayoutParams(-2, -2);
        }
        if (z11) {
            ((ViewGroup.MarginLayoutParams) layoutParams).width = C37725c.m155202a(this, 360.0f);
            ((ViewGroup.MarginLayoutParams) layoutParams).height = C37725c.m155202a(this, 270.0f);
        } else {
            ((ViewGroup.MarginLayoutParams) layoutParams).width = C37725c.m155202a(this, 270.0f);
            ((ViewGroup.MarginLayoutParams) layoutParams).height = C37725c.m155202a(this, 360.0f);
        }
        layoutParams.leftToLeft = 0;
        layoutParams.rightToRight = 0;
        layoutParams.topToTop = 0;
        this.f21696b.setLayoutParams(layoutParams);
        this.f21696b.setImageBitmap(bitmap);
    }

    /* renamed from: f5 */
    private void m25445f5() {
        CollectFile collectFile;
        this.f21702h = true;
        m25444e5();
        InterfaceC6871b interfaceC6871bM25179h = FaceCollector.m25174g().m25179h();
        if (interfaceC6871bM25179h == null || (collectFile = this.f21701g) == null || !C33960f.m137137m(collectFile.getPath())) {
            m25439W4();
        } else {
            interfaceC6871bM25179h.mo25186a(this.f21701g).observe(this, new C6900b());
        }
    }

    /* renamed from: a5 */
    private void m25441a5() {
        this.f21699e.setVisibility(8);
    }

    /* renamed from: b5 */
    private void m25442b5() {
        this.f21697c.setOnClickListener(this);
        this.f21698d.setOnClickListener(this);
    }

    /* renamed from: e5 */
    private void m25444e5() {
        this.f21699e.setVisibility(0);
    }

    private void initView() {
        CToolbar cToolbar = (CToolbar) findViewById(C6897R.id.toolbar);
        this.f21695a = cToolbar;
        cToolbar.getLeftAction().setVisibility(8);
        this.f21695a.setTitle(C6897R.string.face_sense_upload_face_collect);
        this.f21696b = (ImageView) findViewById(C6897R.id.iv_face);
        this.f21697c = (TextView) findViewById(C6897R.id.tv_upload);
        this.f21698d = (TextView) findViewById(C6897R.id.tv_retry);
        TextView textView = (TextView) findViewById(C6897R.id.tv_tips);
        if (C33960f.m137137m(this.f21703i)) {
            textView.setText(this.f21703i);
        } else {
            textView.setText(C6897R.string.face_sense_upload_tips);
        }
        this.f21699e = findViewById(C6897R.id.view_loading);
        CollectFile collectFile = this.f21701g;
        if (collectFile == null || !C33960f.m137137m(collectFile.getPath())) {
            return;
        }
        File file = new File(this.f21701g.getPath());
        if (file.exists()) {
            ComponentCallbacks2C5403c.m17357H(this).mo17592t().mo17509k(Uri.fromFile(file)).m17544j1(new C6899a());
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f21702h) {
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("isRetry", true);
        setResult(-1, intent);
        super.onBackPressed();
    }

    /* renamed from: W4 */
    private void m25439W4() {
        m25441a5();
        CollectResult collectResult = new CollectResult();
        collectResult.setCollectType(this.f21700f);
        FaceCollector.m25174g().m25180i(collectResult);
        setResult(-1);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"WrongConstant"})
    /* renamed from: X4 */
    public void m25440X4(UploadResult uploadResult) {
        m25441a5();
        CollectResult collectResult = new CollectResult();
        collectResult.setResult(1);
        collectResult.setCollectType(this.f21700f);
        CollectFile collectFile = this.f21701g;
        if (collectFile != null) {
            collectResult.setLiveDetectionStatus(collectFile.getCollectState());
            collectResult.setImagePath(this.f21701g.getPath());
            collectResult.setSenseDetectResult(this.f21701g.getSenseDetectResult());
        }
        collectResult.setUploadResult(uploadResult);
        FaceCollector.m25174g().m25180i(collectResult);
        setResult(-1);
        finish();
    }

    private void init() {
        this.f21700f = getIntent().getIntExtra("collect_type", 1);
        this.f21701g = (CollectFile) getIntent().getParcelableExtra("collect_file");
        this.f21703i = getIntent().getStringExtra("upload_tips");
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
        if (id2 == C6897R.id.tv_upload) {
            m25445f5();
        } else if (id2 == C6897R.id.tv_retry) {
            onBackPressed();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(bundle);
        C8121c.m31110c(this).m31129n(false);
        setContentView(C6897R.layout.face_sense_activity_upload);
        init();
        initView();
        m25442b5();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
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
