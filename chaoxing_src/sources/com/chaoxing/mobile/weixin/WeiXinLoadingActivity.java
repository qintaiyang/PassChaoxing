package com.chaoxing.mobile.weixin;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.KeyEvent;
import android.view.MotionEvent;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.pathserver.LoadingActivity;
import com.fanzhou.document.BookDetailUrlInfo;
import com.fanzhou.document.SearchResultInfo;
import com.fanzhou.scholarship.p293ui.BookDetailActivity;
import com.fort.andjni.JniLib;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import cw.C32308d;
import ie.C33960f;
import java.util.ArrayList;
import p1161zl.C41948a;
import p556ew.C32910b;
import tg.C40304w;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class WeiXinLoadingActivity extends LoadingActivity {

    /* renamed from: g */
    public static final int f86180g = 1;

    /* renamed from: h */
    public static final int f86181h = 2;

    /* renamed from: i */
    public static final int f86182i = 3;

    /* renamed from: j */
    public static int f86183j = 0;

    /* renamed from: k */
    public static final String f86184k = "_key_WeiXinLoading_type";

    /* renamed from: c */
    public SearchResultInfo f86185c = null;

    /* renamed from: d */
    public String f86186d = null;

    /* renamed from: e */
    public String f86187e;

    /* renamed from: f */
    public HandlerC23369b f86188f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.weixin.WeiXinLoadingActivity$a */
    public class C23368a extends Thread {
        final /* synthetic */ String val$bookDetailUrl;

        public C23368a(final String val$bookDetailUrl) {
            this.val$bookDetailUrl = val$bookDetailUrl;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                WeiXinLoadingActivity.this.f86185c = new SearchResultInfo();
                ArrayList arrayList = new ArrayList();
                WeiXinLoadingActivity weiXinLoadingActivity = WeiXinLoadingActivity.this;
                weiXinLoadingActivity.f86186d = C32910b.m133815o(this.val$bookDetailUrl, arrayList, weiXinLoadingActivity.f86185c);
                if (arrayList.size() > 0) {
                    WeiXinLoadingActivity.this.f86188f.obtainMessage(1, arrayList.get(0)).sendToTarget();
                } else if (C33960f.m137136l(WeiXinLoadingActivity.this)) {
                    WeiXinLoadingActivity.this.f86188f.obtainMessage(3).sendToTarget();
                } else {
                    WeiXinLoadingActivity.this.f86188f.obtainMessage(4).sendToTarget();
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.weixin.WeiXinLoadingActivity$b */
    public class HandlerC23369b extends Handler {
        public static final int DATA_ERROR = 2;
        public static final int DATA_OK = 1;
        public static final int NO_NETWORK = 4;
        public static final int OUT_TIME = 3;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public HandlerC23369b() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            super.handleMessage(msg);
            int i11 = msg.what;
            if (i11 == 1) {
                if (WeiXinLoadingActivity.f86183j == 1) {
                    WeiXinLoadingActivity.this.m93689g5((BookDetailUrlInfo) msg.obj);
                }
            } else if (i11 == 3) {
                WeiXinLoadingActivity.this.m93686h5(C8207R.string.network_timeout);
            } else if (i11 == 4) {
                WeiXinLoadingActivity.this.m93686h5(C8207R.string.network_exception);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    @Override // com.chaoxing.pathserver.LoadingActivity, com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        JniLib.m107279cV(WeiXinLoadingActivity.class, this, savedInstanceState, 111);
    }

    @Override // com.chaoxing.pathserver.LoadingActivity
    /* renamed from: U4 */
    public int mo65939U4(Intent response) {
        if (f86183j == 1) {
            String stringExtra = getIntent().getStringExtra(BookDetailActivity.f99072o);
            String stringExtra2 = getIntent().getStringExtra(BookDetailActivity.f99071n);
            String str = "dxNumber=" + stringExtra2;
            String str2 = "&d=" + stringExtra;
            if (getIntent().getBooleanExtra(BookDetailActivity.f99073p, true)) {
                this.f86187e = C32308d.f124820m0 + str + str2;
            } else {
                this.f86187e = String.format(C32308d.f124822n0, stringExtra2, stringExtra);
            }
            m93688f5(this.f86187e);
        }
        return 0;
    }

    /* renamed from: f5 */
    public final void m93688f5(final String bookDetailUrl) {
        new C23368a(bookDetailUrl).start();
    }

    /* renamed from: g5 */
    public final void m93689g5(BookDetailUrlInfo urlInfo) {
        Intent intent = new Intent(this, (Class<?>) BookDetailActivity.class);
        intent.putExtra("type", 5);
        intent.putExtra("bookDetailUrlInfo", urlInfo);
        intent.putExtra("searchResultInfo", this.f86185c);
        intent.putExtra(C40304w.f146842v, this.f86186d);
        intent.putExtra(C41948a.a.f152335q, this.f86187e);
        setResult(-1);
        startActivity(intent);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h5 */
    public void m93686h5(int resid) {
        C6518a.m23605j(this, resid).m23623s();
    }

    /* renamed from: i5 */
    private void m93687i5(String msg) {
        C6518a.m23606k(this, msg).m23623s();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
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

    @Override // com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }
}
