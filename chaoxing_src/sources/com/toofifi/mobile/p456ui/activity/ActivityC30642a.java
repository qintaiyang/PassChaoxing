package com.toofifi.mobile.p456ui.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.baidu.speech.asr.SpeechConstant;
import com.google.zxing.C26985l;
import com.journeyapps.barcodescanner.BarcodeCallback;
import com.journeyapps.barcodescanner.BarcodeResult;
import com.journeyapps.barcodescanner.CompoundBarcodeView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.toofifi.mobile.C30454R;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.toofifi.mobile.ui.activity.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class ActivityC30642a extends Activity implements View.OnClickListener {

    /* renamed from: a */
    public CompoundBarcodeView f117246a;

    /* renamed from: b */
    public Button f117247b;

    /* renamed from: d */
    public LinearLayout f117249d;

    /* renamed from: e */
    public TextView f117250e;

    /* renamed from: c */
    public boolean f117248c = false;

    /* renamed from: f */
    public BarcodeCallback f117251f = new a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.ui.activity.a$a */
    public class a implements BarcodeCallback {
        public a() {
        }

        /* renamed from: a */
        public void m124390a(BarcodeResult barcodeResult) {
            if (barcodeResult != null) {
                String string = barcodeResult.getText().toString();
                Log.d(SpeechConstant.DEV, barcodeResult.getText());
                Intent intent = new Intent();
                intent.putExtra("result", string);
                ActivityC30642a.this.setResult(-1, intent);
                ActivityC30642a.this.finish();
            }
        }

        /* renamed from: b */
        public void m124391b(List<C26985l> list) {
        }
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        return this.f117246a.onKeyDown(i11, keyEvent) || super.onKeyDown(i11, keyEvent);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        boolean z11;
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view.getId() == C30454R.id.capture_flashlight) {
            if (this.f117248c) {
                this.f117246a.setTorchOff();
                this.f117247b.setBackgroundResource(C30454R.drawable.scan_flashlight_normal);
                this.f117250e.setText(C30454R.string.flashlight_on);
                z11 = false;
            } else {
                this.f117246a.setTorchOn();
                this.f117247b.setBackgroundResource(C30454R.drawable.scan_flashlight_pressed);
                this.f117250e.setText(C30454R.string.flashlight_off);
                z11 = true;
            }
            this.f117248c = z11;
        } else if (view.getId() == C30454R.id.top_leftLy) {
            finish();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C30454R.layout.activity_capture_new);
        this.f117246a = findViewById(C30454R.id.barcode_scanner);
        this.f117247b = (Button) findViewById(C30454R.id.capture_flashlight);
        this.f117249d = (LinearLayout) findViewById(C30454R.id.top_leftLy);
        this.f117250e = (TextView) findViewById(C30454R.id.tv_flashlight);
        this.f117246a.decodeContinuous(this.f117251f);
        this.f117246a.initializeFromIntent(new Intent());
        getIntent().getIntExtra("type", 0);
        this.f117247b.setOnClickListener(this);
        this.f117249d.setOnClickListener(this);
        if (!getApplicationContext().getPackageManager().hasSystemFeature("android.hardware.camera.flash")) {
            this.f117247b.setVisibility(8);
        }
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        this.f117246a.pause();
    }

    @Override // android.app.Activity
    public void onRestart() {
        super.onRestart();
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        this.f117246a.resume();
    }
}
