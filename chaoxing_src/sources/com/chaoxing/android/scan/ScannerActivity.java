package com.chaoxing.android.scan;

import android.animation.ValueAnimator;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.BitmapFactory;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import android.provider.MediaStore;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.android.scan.MarkerOverlayView;
import com.chaoxing.android.scan.ScanOptions;
import com.chaoxing.android.scan.ScanResult;
import com.chaoxing.android.scan.ScannerActivity;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.umeng.analytics.pro.C30777bt;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;
import p20.C38875b;
import p20.C38876c;
import r40.InterfaceC39432g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ScannerActivity extends AppCompatActivity {

    /* renamed from: a */
    public ScanOptions f19922a;

    /* renamed from: b */
    public Toolbar f19923b;

    /* renamed from: c */
    public View f19924c;

    /* renamed from: d */
    public ImageView f19925d;

    /* renamed from: e */
    public MarkerOverlayView f19926e;

    /* renamed from: f */
    public View f19927f;

    /* renamed from: g */
    public ImageView f19928g;

    /* renamed from: h */
    public TextView f19929h;

    /* renamed from: i */
    public View f19930i;

    /* renamed from: j */
    public View f19931j;

    /* renamed from: k */
    public ProgressBar f19932k;

    /* renamed from: l */
    public ActivityResultLauncher<Intent> f19933l;

    /* renamed from: m */
    public ActivityResultLauncher<Intent> f19934m;

    /* renamed from: n */
    public ActivityResultLauncher<Intent> f19935n;

    /* renamed from: o */
    public ScannerFragment f19936o;

    /* renamed from: p */
    public boolean f19937p;

    /* renamed from: w */
    public int f19944w;

    /* renamed from: q */
    public final ValueAnimator f19938q = new ValueAnimator();

    /* renamed from: r */
    public final ValueAnimator f19939r = new ValueAnimator();

    /* renamed from: s */
    public final ValueAnimator f19940s = new ValueAnimator();

    /* renamed from: t */
    public final ValueAnimator.AnimatorUpdateListener f19941t = new C6457b();

    /* renamed from: u */
    public final ValueAnimator.AnimatorUpdateListener f19942u = new C6458c();

    /* renamed from: v */
    public final InterfaceC6473b f19943v = new C6463h();

    /* renamed from: x */
    public final SensorEventListener f19945x = new C6464i();

    /* renamed from: y */
    public final InterfaceC6482h f19946y = new C6465j();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.android.scan.ScannerActivity$a */
    public class C6456a extends LiveData<ScanResult> {

        /* renamed from: a */
        public final /* synthetic */ AtomicBoolean f19947a;

        /* renamed from: b */
        public final /* synthetic */ Uri f19948b;

        public C6456a(AtomicBoolean atomicBoolean, Uri uri) {
            this.f19947a = atomicBoolean;
            this.f19948b = uri;
        }

        /* renamed from: a */
        public static /* synthetic */ void m23509a(C6456a c6456a, Uri uri) {
            c6456a.getClass();
            try {
                try {
                    ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = ScannerActivity.this.getContentResolver().openFileDescriptor(uri, "r");
                    try {
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inJustDecodeBounds = true;
                        NBSBitmapFactoryInstrumentation.decodeFileDescriptor(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor(), null, options);
                        int iM23502I5 = ScannerActivity.this.m23502I5(options.outWidth, options.outHeight);
                        options.inJustDecodeBounds = false;
                        options.inSampleSize = iM23502I5;
                        ScanResult scanResultM23584c = C6475c.m23584c(NBSBitmapFactoryInstrumentation.decodeFileDescriptor(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor(), null, options));
                        parcelFileDescriptorOpenFileDescriptor.close();
                        c6456a.postValue(scanResultM23584c);
                    } catch (Throwable th2) {
                        if (parcelFileDescriptorOpenFileDescriptor != null) {
                            try {
                                parcelFileDescriptorOpenFileDescriptor.close();
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                            }
                        }
                        throw th2;
                    }
                } catch (Throwable th4) {
                    c6456a.postValue(null);
                    throw th4;
                }
            } catch (Exception e11) {
                e11.printStackTrace();
                c6456a.postValue(null);
            }
        }

        @Override // androidx.lifecycle.LiveData
        public void onActive() {
            super.onActive();
            if (this.f19947a.compareAndSet(false, true)) {
                final Uri uri = this.f19948b;
                new Thread(new Runnable() { // from class: com.chaoxing.android.scan.s
                    @Override // java.lang.Runnable
                    public final void run() {
                        ScannerActivity.C6456a.m23509a(this.f20023a, uri);
                    }
                }).start();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.scan.ScannerActivity$b */
    public class C6457b implements ValueAnimator.AnimatorUpdateListener {
        public C6457b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
            int i11;
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            ScannerActivity.this.f19927f.setAlpha(fFloatValue);
            View view = ScannerActivity.this.f19927f;
            if (fFloatValue > 0.0f) {
                i11 = 0;
            } else {
                i11 = 8;
            }
            view.setVisibility(i11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.scan.ScannerActivity$c */
    public class C6458c implements ValueAnimator.AnimatorUpdateListener {
        public C6458c() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
            float fIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            ScannerActivity.this.f19925d.setTranslationY(fIntValue);
            float fM23503J5 = fIntValue / ScannerActivity.this.m23503J5();
            if (fM23503J5 <= 0.1f) {
                ScannerActivity.this.f19925d.setAlpha(fM23503J5 * 10.0f);
            } else if (fM23503J5 >= 0.9f) {
                ScannerActivity.this.f19925d.setAlpha((1.0f - fM23503J5) * 10.0f);
            } else {
                ScannerActivity.this.f19925d.setAlpha(1.0f);
            }
            if (ScannerActivity.this.f19925d.getVisibility() != 0) {
                ScannerActivity.this.f19925d.setVisibility(0);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.scan.ScannerActivity$d */
    public class C6459d implements ActivityResultCallback<ActivityResult> {
        public C6459d() {
        }

        @Override // androidx.activity.result.ActivityResultCallback
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onActivityResult(ActivityResult activityResult) {
            Intent data;
            if (activityResult.getResultCode() == -1 && (data = activityResult.getData()) != null) {
                ScannerActivity.this.m23508R5(new ScanResult(data.getStringExtra(InputCodeActivity.f19890d), true));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.scan.ScannerActivity$e */
    public class C6460e implements ActivityResultCallback<ActivityResult> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.android.scan.ScannerActivity$e$a */
        public class a implements Observer<ScanResult> {

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            /* renamed from: com.chaoxing.android.scan.ScannerActivity$e$a$a, reason: collision with other inner class name */
            public class DialogInterfaceOnClickListenerC42057a implements DialogInterface.OnClickListener {
                public DialogInterfaceOnClickListenerC42057a() {
                }

                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i11) throws IOException {
                    if (ScannerActivity.this.f19936o == null || !ScannerActivity.this.f19936o.isAdded()) {
                        return;
                    }
                    ScannerActivity.this.f19936o.m23573ka();
                }
            }

            public a() {
            }

            @Override // androidx.lifecycle.Observer
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onChanged(ScanResult scanResult) {
                ScannerActivity.this.f19932k.setVisibility(8);
                if (scanResult != null) {
                    ScannerActivity.this.m23508R5(scanResult);
                } else {
                    new MaterialAlertDialogBuilder(ScannerActivity.this).setMessage(C6451R.string.cx_scan_toast_not_scanned).setCancelable(false).setPositiveButton(android.R.string.ok, (DialogInterface.OnClickListener) new DialogInterfaceOnClickListenerC42057a()).show();
                }
            }
        }

        public C6460e() {
        }

        @Override // androidx.activity.result.ActivityResultCallback
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onActivityResult(ActivityResult activityResult) throws IOException {
            Uri data;
            if (activityResult.getResultCode() == -1 && activityResult.getData() != null && activityResult.getData().getData() != null) {
                data = activityResult.getData().getData();
            } else {
                data = null;
            }
            if (data != null) {
                ScannerActivity.this.f19932k.setVisibility(0);
                ScannerActivity.this.m23507P5(data).observe(ScannerActivity.this, new a());
            } else if (ScannerActivity.this.f19936o != null && ScannerActivity.this.f19936o.isAdded()) {
                ScannerActivity.this.f19936o.m23573ka();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.scan.ScannerActivity$f */
    public class C6461f implements ActivityResultCallback<ActivityResult> {
        public C6461f() {
        }

        @Override // androidx.activity.result.ActivityResultCallback
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onActivityResult(ActivityResult activityResult) {
            ScannerActivity.this.m23506O5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.scan.ScannerActivity$g */
    public class ViewOnTouchListenerC6462g implements View.OnTouchListener {

        /* renamed from: a */
        public float f19957a;

        /* renamed from: b */
        public float f19958b;

        /* renamed from: c */
        public float f19959c;

        /* renamed from: d */
        public float f19960d;

        public ViewOnTouchListenerC6462g() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 2) {
                if (actionMasked == 5 && motionEvent.getPointerCount() == 2) {
                    if (ScannerActivity.this.f19936o == null || !ScannerActivity.this.f19936o.isAdded()) {
                        return false;
                    }
                    this.f19957a = ScannerActivity.this.f19936o.m23557Q9();
                    float x11 = motionEvent.getX(0);
                    float y11 = motionEvent.getY(0);
                    float x12 = x11 - motionEvent.getX(1);
                    float y12 = y11 - motionEvent.getY(1);
                    float fSqrt = (float) Math.sqrt((x12 * x12) + (y12 * y12));
                    this.f19958b = fSqrt;
                    this.f19959c = fSqrt - (this.f19957a * ScannerActivity.this.f19924c.getHeight());
                    this.f19960d = ((1.0f - this.f19957a) * ScannerActivity.this.f19924c.getHeight()) + this.f19958b;
                }
            } else if (motionEvent.getPointerCount() == 2) {
                float x13 = motionEvent.getX(0);
                float y13 = motionEvent.getY(0);
                float x14 = x13 - motionEvent.getX(1);
                float y14 = y13 - motionEvent.getY(1);
                float fSqrt2 = (float) Math.sqrt((x14 * x14) + (y14 * y14));
                float f11 = this.f19959c;
                if (fSqrt2 < f11) {
                    float f12 = f11 - fSqrt2;
                    this.f19959c = fSqrt2;
                    this.f19958b -= f12;
                    this.f19960d -= f12;
                    ScannerActivity.this.f19936o.m23574la(0.0f);
                } else {
                    float f13 = this.f19960d;
                    if (fSqrt2 > f13) {
                        float f14 = fSqrt2 - f13;
                        this.f19960d = f13 + f14;
                        this.f19958b += f14;
                        this.f19959c = f11 + f14;
                        ScannerActivity.this.f19936o.m23574la(1.0f);
                    } else {
                        ScannerActivity.this.f19936o.m23574la(this.f19957a + ((fSqrt2 - this.f19958b) / ScannerActivity.this.f19924c.getHeight()));
                    }
                }
            }
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.scan.ScannerActivity$h */
    public class C6463h implements InterfaceC6473b {
        public C6463h() {
        }

        @Override // com.chaoxing.android.scan.InterfaceC6473b
        /* renamed from: a */
        public void mo23514a() {
            ((SensorManager) ScannerActivity.this.getSystemService(C30777bt.f117979ac)).unregisterListener(ScannerActivity.this.f19945x);
            ScannerActivity.this.m23477T5();
            ScannerActivity.this.f19940s.cancel();
            ScannerActivity.this.f19925d.setVisibility(8);
        }

        @Override // com.chaoxing.android.scan.InterfaceC6473b
        /* renamed from: b */
        public void mo23515b() {
            SensorManager sensorManager = (SensorManager) ScannerActivity.this.getSystemService(C30777bt.f117979ac);
            sensorManager.unregisterListener(ScannerActivity.this.f19945x);
            sensorManager.registerListener(ScannerActivity.this.f19945x, sensorManager.getDefaultSensor(5), 3);
            int iM23504K5 = ScannerActivity.this.m23504K5();
            int iM23503J5 = ScannerActivity.this.m23503J5();
            ScannerActivity.this.f19940s.cancel();
            ScannerActivity.this.f19940s.setIntValues(iM23504K5, iM23503J5);
            ScannerActivity.this.f19940s.setDuration(3000L);
            ScannerActivity.this.f19940s.setRepeatCount(-1);
            ScannerActivity.this.f19940s.start();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.scan.ScannerActivity$i */
    public class C6464i implements SensorEventListener {
        public C6464i() {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent sensorEvent) {
            float f11 = sensorEvent.values[0];
            if (ScannerActivity.this.f19937p) {
                return;
            }
            if (f11 <= 15.0f) {
                ScannerActivity.m23493q5(ScannerActivity.this);
                if (ScannerActivity.this.f19944w >= 10) {
                    ScannerActivity.this.f19944w = 10;
                    ScannerActivity.this.f19939r.cancel();
                    if (ScannerActivity.this.f19938q.isRunning()) {
                        return;
                    }
                    ScannerActivity.this.f19938q.setFloatValues(ScannerActivity.this.f19927f.getAlpha(), 1.0f);
                    ScannerActivity.this.f19938q.setDuration((long) ((1.0f - ScannerActivity.this.f19927f.getAlpha()) * 300.0f));
                    ScannerActivity.this.f19938q.start();
                    return;
                }
                return;
            }
            ScannerActivity.m23494s5(ScannerActivity.this);
            if (ScannerActivity.this.f19944w <= 0) {
                ScannerActivity.this.f19944w = 0;
                ScannerActivity.this.f19938q.cancel();
                if (ScannerActivity.this.f19939r.isRunning() || ScannerActivity.this.f19927f.getVisibility() != 0) {
                    return;
                }
                ScannerActivity.this.f19939r.setFloatValues(ScannerActivity.this.f19927f.getAlpha(), 0.0f);
                ScannerActivity.this.f19939r.setDuration((long) (ScannerActivity.this.f19927f.getAlpha() * 300.0f));
                ScannerActivity.this.f19939r.start();
            }
        }

        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.scan.ScannerActivity$j */
    public class C6465j implements InterfaceC6482h {
        public C6465j() {
        }

        @Override // com.chaoxing.android.scan.InterfaceC6482h
        /* renamed from: a */
        public void mo23516a() {
            ScannerActivity.this.f19926e.m23446d(null);
            ScannerActivity.this.f19926e.setVisibility(8);
        }

        @Override // com.chaoxing.android.scan.InterfaceC6482h
        /* renamed from: b */
        public void mo23517b(@NonNull ScanResult scanResult) {
            if (scanResult.scans.length == 1) {
                ScannerActivity.this.m23508R5(scanResult);
            } else {
                ScannerActivity.this.f19926e.m23446d(scanResult);
                ScannerActivity.this.f19926e.setVisibility(0);
            }
        }

        @Override // com.chaoxing.android.scan.InterfaceC6482h
        public void onCanceled() {
            ScannerActivity.this.m23505L5();
        }
    }

    /* renamed from: I5 */
    public final int m23502I5(int i11, int i12) {
        int i13 = 1;
        while (i11 * i12 > 12000000) {
            i13 *= 2;
            i11 /= 2;
            i12 /= 2;
        }
        return i13;
    }

    /* renamed from: L5 */
    public final void m23505L5() {
        setResult(0);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: T5 */
    public void m23477T5() {
        ScannerFragment scannerFragment = this.f19936o;
        if (scannerFragment == null || !scannerFragment.isAdded()) {
            return;
        }
        this.f19936o.m23575na();
        this.f19928g.setImageResource(C6451R.mipmap.cx_scan_ic_turn_on_flash);
        this.f19929h.setText(C6451R.string.cx_scan_turn_on_flash);
        this.f19937p = false;
    }

    /* renamed from: U5 */
    private void m23479U5() {
        ScannerFragment scannerFragment = this.f19936o;
        if (scannerFragment == null || !scannerFragment.isAdded()) {
            return;
        }
        this.f19936o.m23576oa();
        this.f19928g.setImageResource(C6451R.mipmap.cx_scan_ic_turn_off_flash);
        this.f19929h.setText(C6451R.string.cx_scan_turn_off_flash);
        this.f19937p = true;
    }

    private void init() {
        this.f19940s.setInterpolator(new LinearInterpolator());
        this.f19940s.addUpdateListener(this.f19942u);
        this.f19938q.addUpdateListener(this.f19941t);
        this.f19939r.addUpdateListener(this.f19941t);
        ScannerFragment scannerFragmentM23529aa = ScannerFragment.m23529aa();
        this.f19936o = scannerFragmentM23529aa;
        scannerFragmentM23529aa.m23549I9(this.f19943v);
        this.f19936o.m23550J9(this.f19946y);
        getSupportFragmentManager().beginTransaction().add(C6451R.id.fragmentScanner, this.f19936o).commit();
    }

    private void initView() {
        Toolbar toolbar = (Toolbar) findViewById(C6451R.id.toolbar);
        this.f19923b = toolbar;
        toolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.android.scan.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ScannerActivity.m23483b5(this.f20018a, view);
            }
        });
        this.f19923b.setNavigationContentDescription(C6451R.string.cx_scan_content_description_navigation_back);
        View viewFindViewById = findViewById(C6451R.id.fragmentScanner);
        this.f19924c = viewFindViewById;
        viewFindViewById.setOnTouchListener(new ViewOnTouchListenerC6462g());
        ImageView imageView = (ImageView) findViewById(C6451R.id.ivScanLine);
        this.f19925d = imageView;
        imageView.setVisibility(8);
        MarkerOverlayView markerOverlayView = (MarkerOverlayView) findViewById(C6451R.id.locationOverlayView);
        this.f19926e = markerOverlayView;
        markerOverlayView.setOnCodeClickListener(new MarkerOverlayView.InterfaceC6448a() { // from class: com.chaoxing.android.scan.n
            @Override // com.chaoxing.android.scan.MarkerOverlayView.InterfaceC6448a
            /* renamed from: a */
            public final void mo23447a(ScanResult scanResult, int i11) {
                ScannerActivity.m23476T4(this.f20019a, scanResult, i11);
            }
        });
        this.f19926e.setVisibility(8);
        View viewFindViewById2 = findViewById(C6451R.id.switchFlash);
        this.f19927f = viewFindViewById2;
        viewFindViewById2.setAlpha(0.0f);
        this.f19927f.setVisibility(8);
        this.f19927f.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.android.scan.o
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ScannerActivity.m23478U4(this.f20020a, view);
            }
        });
        this.f19928g = (ImageView) findViewById(C6451R.id.ivSwitchFlash);
        this.f19929h = (TextView) findViewById(C6451R.id.tvSwitchFlash);
        View viewFindViewById3 = findViewById(C6451R.id.inputCode);
        this.f19930i = viewFindViewById3;
        viewFindViewById3.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.android.scan.p
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ScannerActivity.m23481X4(this.f20021a, view);
            }
        });
        this.f19930i.setVisibility(this.f19922a.input ? 0 : 8);
        View viewFindViewById4 = findViewById(C6451R.id.gallery);
        this.f19931j = viewFindViewById4;
        viewFindViewById4.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.android.scan.q
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ScannerActivity.m23482a5(this.f20022a, view);
            }
        });
        this.f19931j.setVisibility(this.f19922a.gallery ? 0 : 8);
        ProgressBar progressBar = (ProgressBar) findViewById(C6451R.id.progressBar);
        this.f19932k = progressBar;
        progressBar.setVisibility(8);
    }

    /* renamed from: q5 */
    public static /* synthetic */ int m23493q5(ScannerActivity scannerActivity) {
        int i11 = scannerActivity.f19944w;
        scannerActivity.f19944w = i11 + 1;
        return i11;
    }

    /* renamed from: s5 */
    public static /* synthetic */ int m23494s5(ScannerActivity scannerActivity) {
        int i11 = scannerActivity.f19944w;
        scannerActivity.f19944w = i11 - 1;
        return i11;
    }

    /* renamed from: O5 */
    public final void m23506O5() {
        new C38876c(this).m158744r("android.permission.READ_EXTERNAL_STORAGE").subscribe(new InterfaceC39432g() { // from class: com.chaoxing.android.scan.i
            @Override // r40.InterfaceC39432g
            public final void accept(Object obj) {
                ScannerActivity.m23480W4(this.f20013a, (C38875b) obj);
            }
        });
    }

    /* renamed from: P5 */
    public final LiveData<ScanResult> m23507P5(Uri uri) {
        return new C6456a(new AtomicBoolean(false), uri);
    }

    /* renamed from: R5 */
    public final void m23508R5(ScanResult scanResult) {
        Intent intent = new Intent();
        intent.putExtra("SCAN_RESULT", scanResult);
        setResult(-1, intent);
        finish();
    }

    /* renamed from: O4 */
    public static /* synthetic */ WindowInsetsCompat m23474O4(AppBarLayout appBarLayout, int i11, View view, WindowInsetsCompat windowInsetsCompat) {
        view.setPadding(appBarLayout.getPaddingStart(), i11 + windowInsetsCompat.getInsets(WindowInsetsCompat.Type.systemBars()).f152649top, appBarLayout.getPaddingEnd(), appBarLayout.getPaddingBottom());
        return WindowInsetsCompat.CONSUMED;
    }

    /* renamed from: Q4 */
    public static /* synthetic */ void m23475Q4(ScannerActivity scannerActivity, DialogInterface dialogInterface, int i11) {
        scannerActivity.getClass();
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.fromParts("package", scannerActivity.getPackageName(), null));
        scannerActivity.f19935n.launch(intent);
    }

    /* renamed from: T4 */
    public static /* synthetic */ void m23476T4(ScannerActivity scannerActivity, ScanResult scanResult, int i11) {
        scannerActivity.getClass();
        scannerActivity.m23508R5(new ScanResult(scanResult.imageWidth, scanResult.imageHeight, new ScanResult.Scan[]{scanResult.scans[i11]}));
    }

    /* renamed from: U4 */
    public static /* synthetic */ void m23478U4(ScannerActivity scannerActivity, View view) {
        scannerActivity.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        if (scannerActivity.f19937p) {
            scannerActivity.m23477T5();
        } else {
            scannerActivity.m23479U5();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: W4 */
    public static /* synthetic */ void m23480W4(final ScannerActivity scannerActivity, C38875b c38875b) {
        scannerActivity.getClass();
        if (c38875b.f141759b) {
            Intent intentCreateChooser = Intent.createChooser(new Intent("android.intent.action.PICK", MediaStore.Images.Media.EXTERNAL_CONTENT_URI), scannerActivity.getString(C6451R.string.cx_scan_choose_picture));
            if (intentCreateChooser.resolveActivity(scannerActivity.getPackageManager()) != null) {
                scannerActivity.f19934m.launch(intentCreateChooser);
                ScannerFragment scannerFragment = scannerActivity.f19936o;
                if (scannerFragment != null && scannerFragment.isAdded()) {
                    scannerActivity.f19936o.m23569ga();
                    return;
                }
                return;
            }
            return;
        }
        if (c38875b.f141760c) {
            new MaterialAlertDialogBuilder(scannerActivity).setMessage(C6451R.string.cx_scan_request_permission_rationale_open_gallery).setCancelable(false).setPositiveButton(android.R.string.ok, new DialogInterface.OnClickListener() { // from class: com.chaoxing.android.scan.k
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i11) {
                    this.f20016a.m23506O5();
                }
            }).setNegativeButton(android.R.string.cancel, (DialogInterface.OnClickListener) null).show();
        } else {
            new MaterialAlertDialogBuilder(scannerActivity).setMessage(C6451R.string.cx_scan_request_permission_settings_open_gallery).setCancelable(false).setPositiveButton(android.R.string.ok, new DialogInterface.OnClickListener() { // from class: com.chaoxing.android.scan.l
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i11) {
                    ScannerActivity.m23475Q4(this.f20017a, dialogInterface, i11);
                }
            }).setNegativeButton(android.R.string.cancel, (DialogInterface.OnClickListener) null).show();
        }
    }

    /* renamed from: X4 */
    public static /* synthetic */ void m23481X4(ScannerActivity scannerActivity, View view) {
        scannerActivity.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        scannerActivity.f19933l.launch(new Intent(scannerActivity, (Class<?>) InputCodeActivity.class));
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: a5 */
    public static /* synthetic */ void m23482a5(ScannerActivity scannerActivity, View view) {
        scannerActivity.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        scannerActivity.m23506O5();
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: b5 */
    public static /* synthetic */ void m23483b5(ScannerActivity scannerActivity, View view) {
        scannerActivity.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        scannerActivity.m23505L5();
        NBSActionInstrumentation.onClickEventExit();
    }

    private void setSystemUI() {
        Window window = getWindow();
        window.addFlags(Integer.MIN_VALUE);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        WindowInsetsControllerCompat insetsController = WindowCompat.getInsetsController(getWindow(), getWindow().getDecorView());
        insetsController.setAppearanceLightStatusBars(false);
        insetsController.setAppearanceLightNavigationBars(false);
        WindowCompat.setDecorFitsSystemWindows(getWindow(), false);
        final AppBarLayout appBarLayout = (AppBarLayout) findViewById(C6451R.id.appBarLayout);
        final int paddingTop = appBarLayout.getPaddingTop();
        ViewCompat.setOnApplyWindowInsetsListener(appBarLayout, new OnApplyWindowInsetsListener() { // from class: com.chaoxing.android.scan.j
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                return ScannerActivity.m23474O4(appBarLayout, paddingTop, view, windowInsetsCompat);
            }
        });
    }

    /* renamed from: J5 */
    public final int m23503J5() {
        int iM23504K5 = m23504K5();
        int height = this.f19924c.getHeight() - ((int) TypedValue.applyDimension(1, 300.0f, getResources().getDisplayMetrics()));
        if (height < iM23504K5) {
            return iM23504K5;
        }
        return height;
    }

    /* renamed from: K5 */
    public final int m23504K5() {
        return (int) TypedValue.applyDimension(1, 80.0f, getResources().getDisplayMetrics());
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(bundle);
        setContentView(C6451R.layout.cx_scan_activity_scanner);
        ScanOptions scanOptions = (ScanOptions) getIntent().getParcelableExtra(C6475c.f19995b);
        this.f19922a = scanOptions;
        if (scanOptions == null) {
            this.f19922a = new ScanOptions.C6453b().m23461a();
        }
        setSystemUI();
        initView();
        init();
        this.f19933l = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new C6459d());
        this.f19934m = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new C6460e());
        this.f19935n = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new C6461f());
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

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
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
