package com.chaoxing.imageeditlibrary.watermark.p214ui;

import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.bumptech.glide.load.engine.AbstractC5467h;
import com.bumptech.glide.request.C5576h;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.imageeditlibrary.C7489R;
import com.chaoxing.imageeditlibrary.watermark.CWatermark;
import com.chaoxing.imageeditlibrary.watermark.bean.WatermarkParams;
import com.chaoxing.imageeditlibrary.watermark.p214ui.WatermarkSelectActivity;
import com.chaoxing.imageeditlibrary.watermark.p214ui.viewmodel.WatermarkViewModel;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.fanya.view.WheelView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;
import p1119yd.C41628a;
import p20.C38876c;
import r40.InterfaceC39432g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class WatermarkSelectActivity extends BaseActivity implements CToolbar.InterfaceC8173c, View.OnClickListener {

    /* renamed from: g */
    public static final String f24404g = "params";

    /* renamed from: h */
    public static final int f24405h = 4097;

    /* renamed from: i */
    public static final int f24406i = 4098;

    /* renamed from: a */
    public CToolbar f24407a;

    /* renamed from: b */
    public ImageView f24408b;

    /* renamed from: c */
    public TextView f24409c;

    /* renamed from: d */
    public TextView f24410d;

    /* renamed from: e */
    public WatermarkParams f24411e;

    /* renamed from: f */
    public WatermarkViewModel f24412f;

    /* renamed from: c5 */
    private void m28481c5() {
        this.f24407a.setOnActionClickListener(this);
        this.f24409c.setOnClickListener(this);
        this.f24410d.setOnClickListener(this);
    }

    private void initView() {
        CToolbar cToolbar = (CToolbar) findViewById(C7489R.id.toolbar);
        this.f24407a = cToolbar;
        cToolbar.setTitle("添加水印");
        this.f24408b = (ImageView) findViewById(C7489R.id.iv_source);
        TextView textView = (TextView) findViewById(C7489R.id.tv_image);
        this.f24409c = textView;
        textView.setText("图片水印");
        this.f24409c.setBackground(m28483a5());
        TextView textView2 = (TextView) findViewById(C7489R.id.tv_text);
        this.f24410d = textView2;
        textView2.setText("文字水印");
        this.f24410d.setBackground(m28483a5());
    }

    /* renamed from: a5 */
    public final GradientDrawable m28483a5() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(Color.parseColor("#FFFFFF"));
        gradientDrawable.setCornerRadius(C6514d.m23592a(this, 4.0f));
        gradientDrawable.setStroke((int) C6514d.m23592a(this, 1.0f), Color.parseColor(WheelView.f45509w));
        gradientDrawable.setShape(0);
        return gradientDrawable;
    }

    /* renamed from: e5 */
    public final void m28484e5(String str) {
        Intent intent = new Intent(this, (Class<?>) WatermarkActivity.class);
        intent.putExtra("params", this.f24411e);
        intent.putExtra("path", str);
        intent.putExtra("mark_mode", 0);
        startActivityForResult(intent, 4098);
    }

    /* renamed from: f5 */
    public final void m28485f5() {
        Intent intent = new Intent(this, (Class<?>) WatermarkActivity.class);
        intent.putExtra("params", this.f24411e);
        intent.putExtra("mark_mode", 1);
        startActivityForResult(intent, 4098);
    }

    /* renamed from: T4 */
    public static /* synthetic */ void m28476T4(WatermarkSelectActivity watermarkSelectActivity, Boolean bool) {
        watermarkSelectActivity.getClass();
        if (bool.booleanValue()) {
            watermarkSelectActivity.m28480b5();
        } else {
            C6518a.m23606k(watermarkSelectActivity, "请开启存储权限").m23623s();
        }
    }

    /* renamed from: W4 */
    public static /* synthetic */ void m28478W4(WatermarkSelectActivity watermarkSelectActivity, Throwable th2) {
        watermarkSelectActivity.getClass();
        C6518a.m23606k(watermarkSelectActivity, C41628a.m168537a(th2)).m23623s();
        watermarkSelectActivity.onBackPressed();
    }

    /* renamed from: X4 */
    public static /* synthetic */ void m28479X4(WatermarkSelectActivity watermarkSelectActivity, String str) {
        watermarkSelectActivity.getClass();
        if (C33960f.m137137m(str)) {
            watermarkSelectActivity.m28484e5(str);
        }
    }

    /* renamed from: b5 */
    private void m28480b5() {
        initView();
        m28481c5();
        initData();
    }

    /* renamed from: g5 */
    private void m28482g5(Intent intent) {
        Uri uriMo28412e;
        if (CWatermark.m28403b().m28404c() != null && (uriMo28412e = CWatermark.m28403b().m28404c().mo28412e(intent)) != null) {
            this.f24412f.m28618h(uriMo28412e).observe(this, new Observer() { // from class: vc.l
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    WatermarkSelectActivity.m28479X4(this.f148353a, (String) obj);
                }
            });
        }
    }

    private void initData() {
        WatermarkParams watermarkParams = (WatermarkParams) getIntent().getParcelableExtra("params");
        this.f24411e = watermarkParams;
        if (watermarkParams != null && !C33960f.m137127c(watermarkParams.getImageUrl())) {
            final String imageUrl = this.f24411e.getImageUrl();
            this.f24408b.post(new Runnable() { // from class: vc.o
                @Override // java.lang.Runnable
                public final void run() {
                    WatermarkSelectActivity watermarkSelectActivity = this.f148356a;
                    ComponentCallbacks2C5403c.m17357H(watermarkSelectActivity).mo17592t().load(imageUrl).mo17535b(new C5576h().mo18334w0(watermarkSelectActivity.f24408b.getWidth(), watermarkSelectActivity.f24408b.getHeight()).mo18272H0(true).mo18325s(AbstractC5467h.f16001a)).m17547m1(watermarkSelectActivity.f24408b);
                }
            });
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: h5 */
    public final void m28486h5() {
        if (CWatermark.m28403b().m28404c() != null) {
            CWatermark.m28403b().m28404c().mo28408a(this, 4097);
        }
    }

    @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
    public void onActionClick(CToolbar cToolbar, View view) {
        if (view == cToolbar.getLeftAction()) {
            onBackPressed();
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i11, int i12, Intent intent) {
        super.onActivityResult(i11, i12, intent);
        if (i11 == 4097) {
            if (i12 == -1 && intent != null) {
                m28482g5(intent);
                return;
            }
            return;
        }
        if (i11 == 4098 && i12 == -1 && intent != null && intent.getBooleanExtra("success", false)) {
            finish();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view == this.f24409c) {
            m28486h5();
        } else if (view == this.f24410d) {
            m28485f5();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(bundle);
        setContentView(C7489R.layout.image_edit_watermark_activity_select);
        this.f24412f = (WatermarkViewModel) new ViewModelProvider(this).get(WatermarkViewModel.class);
        new C38876c(this).m158743q("android.permission.WRITE_EXTERNAL_STORAGE").subscribe(new InterfaceC39432g() { // from class: vc.m
            @Override // r40.InterfaceC39432g
            public final void accept(Object obj) {
                WatermarkSelectActivity.m28476T4(this.f148354a, (Boolean) obj);
            }
        }, new InterfaceC39432g() { // from class: vc.n
            @Override // r40.InterfaceC39432g
            public final void accept(Object obj) {
                WatermarkSelectActivity.m28478W4(this.f148355a, (Throwable) obj);
            }
        });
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
