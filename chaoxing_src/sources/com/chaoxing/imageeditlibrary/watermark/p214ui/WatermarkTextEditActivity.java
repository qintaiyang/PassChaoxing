package com.chaoxing.imageeditlibrary.watermark.p214ui;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.imageeditlibrary.C7489R;
import com.chaoxing.imageeditlibrary.watermark.p214ui.WatermarkTextEditActivity;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.helper.C8162a;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class WatermarkTextEditActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: a */
    public View f24413a;

    /* renamed from: b */
    public EditText f24414b;

    /* renamed from: c */
    public ImageView f24415c;

    /* renamed from: d */
    public final C8162a.d f24416d = new C8162a.d() { // from class: vc.p
        @Override // com.chaoxing.library.helper.C8162a.d
        /* renamed from: Y0 */
        public final boolean mo31060Y0(Activity activity, boolean z11, int i11) {
            return WatermarkTextEditActivity.m28487T4(this.f148358a, activity, z11, i11);
        }
    };

    /* renamed from: T4 */
    public static /* synthetic */ boolean m28487T4(WatermarkTextEditActivity watermarkTextEditActivity, Activity activity, boolean z11, int i11) {
        if (z11) {
            watermarkTextEditActivity.getClass();
            return false;
        }
        watermarkTextEditActivity.onBackPressed();
        return true;
    }

    /* renamed from: X4 */
    private void m28488X4() {
        this.f24415c.setOnClickListener(this);
        this.f24413a.setOnClickListener(this);
        C8162a.m31304d(this, this.f24416d);
    }

    /* renamed from: U4 */
    public final void m28489U4() {
        String strTrim = this.f24414b.getText().toString().trim();
        if (C33960f.m137127c(strTrim)) {
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("content", strTrim);
        setResult(-1, intent);
        onBackPressed();
    }

    /* renamed from: W4 */
    public final GradientDrawable m28490W4() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(Color.parseColor("#FFFFFF"));
        gradientDrawable.setStroke((int) C6514d.m23592a(this, 0.5f), Color.parseColor("#66000000"));
        gradientDrawable.setCornerRadius(C6514d.m23592a(this, 2.0f));
        gradientDrawable.setShape(0);
        return gradientDrawable;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    public void initView() {
        String stringExtra = getIntent().getStringExtra("content");
        this.f24413a = findViewById(C7489R.id.view_container);
        findViewById(C7489R.id.et_container).setBackground(m28490W4());
        EditText editText = (EditText) findViewById(C7489R.id.et_input);
        this.f24414b = editText;
        editText.setFocusable(true);
        this.f24414b.setFocusableInTouchMode(true);
        this.f24414b.requestFocus();
        if (C33960f.m137137m(stringExtra)) {
            this.f24414b.setText(stringExtra);
            this.f24414b.setSelection(stringExtra.length());
        }
        this.f24415c = (ImageView) findViewById(C7489R.id.iv_ok);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        overridePendingTransition(0, 0);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        int id2 = view.getId();
        if (id2 == C7489R.id.iv_ok) {
            m28489U4();
        } else if (id2 == C7489R.id.view_container) {
            onBackPressed();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(bundle);
        setContentView(C7489R.layout.image_edit_watermark_activity_text_edit);
        initView();
        m28488X4();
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
