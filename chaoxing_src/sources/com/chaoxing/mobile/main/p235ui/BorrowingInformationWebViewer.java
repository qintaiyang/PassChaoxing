package com.chaoxing.mobile.main.p235ui;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.chaoxing.android.res.C6447R;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C8207R;
import com.fanzhou.p295ui.WebViewer;
import com.fanzhou.util.GestureDetectorOnGestureListenerC26105k;
import com.fort.andjni.JniLib;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import ie.C33960f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class BorrowingInformationWebViewer extends WebViewer {

    /* renamed from: n */
    public static final int f60643n = 0;

    /* renamed from: j */
    public TextView f60644j;

    /* renamed from: k */
    public ImageView f60645k;

    /* renamed from: l */
    public Handler f60646l = new HandlerC17012a();

    /* renamed from: m */
    public boolean f60647m;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.main.ui.BorrowingInformationWebViewer$a */
    public class HandlerC17012a extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public HandlerC17012a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            super.handleMessage(msg);
            if (msg.what == 0) {
                C6518a.m23606k(BorrowingInformationWebViewer.this, "当前频道没有数据").m23623s();
                BorrowingInformationWebViewer.this.loadUrl("");
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.ui.BorrowingInformationWebViewer$b */
    public class C17013b extends GestureDetectorOnGestureListenerC26105k {
        public C17013b(Context context) {
            super(context);
        }

        @Override // com.fanzhou.util.GestureDetectorOnGestureListenerC26105k
        /* renamed from: b */
        public boolean mo65944b() {
            return super.mo65944b();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.main.ui.BorrowingInformationWebViewer$c */
    public class ViewOnClickListenerC17014c implements View.OnClickListener {
        public ViewOnClickListenerC17014c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            BorrowingInformationWebViewer.this.finish();
            BorrowingInformationWebViewer.this.overridePendingTransition(C6447R.anim.cx_empty, C8207R.anim.slide_out_bottom);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    @Override // com.fanzhou.p295ui.WebViewer, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        JniLib.m107279cV(BorrowingInformationWebViewer.class, this, savedInstanceState, 61);
    }

    @Override // com.fanzhou.p295ui.WebViewer, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        this.f60647m = true;
        super.onPause();
    }

    @Override // com.fanzhou.p295ui.WebViewer
    /* renamed from: U4 */
    public void mo65942U4() {
        if (this.f100178d.m106532b()) {
            this.f100178d.m106543m();
        }
    }

    @Override // com.fanzhou.p295ui.WebViewer
    /* renamed from: W4 */
    public void mo65943W4() {
        setContentView(C8207R.layout.borrowing_information_webview);
    }

    @Override // com.fanzhou.p295ui.WebViewer
    public void injectViews() {
        TextView textView = (TextView) findViewById(C8207R.id.tvTitle);
        this.f60644j = textView;
        textView.setText(getIntent().getStringExtra("title"));
        ImageView imageView = (ImageView) findViewById(C8207R.id.btnDone);
        this.f60645k = imageView;
        imageView.setOnClickListener(new ViewOnClickListenerC17014c());
        super.injectViews();
    }

    @Override // com.fanzhou.p295ui.WebViewer, com.chaoxing.core.DefaultFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f100178d.m106532b()) {
            this.f100178d.m106543m();
        } else {
            finish();
            overridePendingTransition(C6447R.anim.cx_empty, C8207R.anim.slide_out_bottom);
        }
    }

    @Override // com.fanzhou.p295ui.WebViewer
    /* renamed from: T4 */
    public void mo65941T4() {
        String stringExtra = getIntent().getStringExtra("url");
        if (!C33960f.m137136l(this)) {
            loadUrl("");
        } else {
            loadUrl(stringExtra);
        }
    }

    @Override // com.fanzhou.p295ui.WebViewer, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.fanzhou.p295ui.WebViewer, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // com.fanzhou.p295ui.WebViewer, android.app.Activity
    public void onRestart() {
        NBSAppInstrumentation.activityRestartBeginIns(this);
        super.onRestart();
        NBSAppInstrumentation.activityRestartEndIns();
    }

    @Override // com.fanzhou.p295ui.WebViewer, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        this.f60647m = false;
        super.onResume();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // com.fanzhou.p295ui.WebViewer, com.chaoxing.core.DefaultFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // com.fanzhou.p295ui.WebViewer, com.chaoxing.core.DefaultFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }
}
