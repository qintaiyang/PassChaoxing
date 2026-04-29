package com.chaoxing.mobile.rss.p248ui;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ProgressBar;
import bw.C3030c;
import com.chaoxing.core.DefaultActivity;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.widget.PhotoView;
import com.fanzhou.image.loader.C25836a;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import p1135yv.C41783j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class RssImageActivity extends DefaultActivity {

    /* renamed from: b */
    public ProgressBar f80716b;

    /* renamed from: d */
    public String f80718d;

    /* renamed from: a */
    public PhotoView f80715a = null;

    /* renamed from: c */
    public C25836a f80717c = C25836a.m105597h();

    /* renamed from: e */
    public final int f80719e = 4;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rss.ui.RssImageActivity$a */
    public class C21881a extends C41783j {

        /* renamed from: a */
        public final /* synthetic */ String f80720a;

        public C21881a(final String val$path) {
            this.f80720a = val$path;
        }

        @Override // p1135yv.C41783j, p1135yv.InterfaceC41779f
        public void onComplete(String imageUri, View view, Bitmap loadedImage) {
            RssImageActivity.this.f80716b.setVisibility(8);
            if (loadedImage != null) {
                RssImageActivity.this.m86577W4(loadedImage);
                C26119y.m106935m0(loadedImage, this.f80720a);
            }
        }

        @Override // p1135yv.C41783j, p1135yv.InterfaceC41779f
        public void onStarted(String imageUri, View view) {
            RssImageActivity.this.f80716b.setVisibility(0);
        }
    }

    /* renamed from: U4 */
    public final void m86576U4() {
        String strM4695d = C3030c.m4695d(this.f80718d);
        Bitmap bitmapM105612q = this.f80717c.m105612q(strM4695d);
        if (bitmapM105612q == null) {
            this.f80717c.m105607l(this.f80718d, new C21881a(strM4695d));
        } else {
            m86577W4(bitmapM105612q);
            this.f80716b.setVisibility(8);
        }
    }

    /* renamed from: W4 */
    public final void m86577W4(Bitmap bitmap) {
        int i11;
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        Rect rect = new Rect();
        int i12 = displayMetrics.widthPixels;
        int i13 = displayMetrics.heightPixels - rect.top;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (width < i12 / 4) {
            i11 = height * 4;
        } else {
            i11 = (height * i12) / width;
        }
        if (i11 > i13) {
            this.f80715a.setMinimumHeight(i11);
            this.f80715a.setMinimumWidth(i12);
        } else {
            this.f80715a.setMinimumHeight(i13);
            this.f80715a.setMinimumWidth(i12);
        }
        this.f80715a.setImageBitmap(bitmap);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        finish();
        super.onBackPressed();
    }

    @Override // com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_rss_img);
        this.f80715a = (PhotoView) findViewById(C8207R.id.image);
        this.f80716b = (ProgressBar) findViewById(C8207R.id.loadPressBar);
        this.f80718d = getIntent().getStringExtra("imgUrl");
        m86576U4();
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
