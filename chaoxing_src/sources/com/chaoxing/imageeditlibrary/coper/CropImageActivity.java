package com.chaoxing.imageeditlibrary.coper;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.imageeditlibrary.C7489R;
import com.chaoxing.imageeditlibrary.coper.CropImage;
import com.chaoxing.imageeditlibrary.coper.CropImageView;
import com.chaoxing.mobile.C19747o;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.File;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CropImageActivity extends AppCompatActivity implements CropImageView.InterfaceC7503g, CropImageView.InterfaceC7499c {

    /* renamed from: m */
    public static final String f23821m = "CropImageActivity";

    /* renamed from: a */
    public CropImageView f23822a;

    /* renamed from: b */
    public Uri f23823b;

    /* renamed from: c */
    public CropImageOptions f23824c;

    /* renamed from: d */
    public TextView f23825d;

    /* renamed from: e */
    public View f23826e;

    /* renamed from: f */
    public View f23827f;

    /* renamed from: g */
    public TextView f23828g;

    /* renamed from: h */
    public Rect f23829h;

    /* renamed from: i */
    public int f23830i;

    /* renamed from: j */
    public int f23831j;

    /* renamed from: k */
    public boolean f23832k = false;

    /* renamed from: l */
    public CropImageView.InterfaceC7500d f23833l = new C7494b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.imageeditlibrary.coper.CropImageActivity$a */
    public class ViewTreeObserverOnGlobalLayoutListenerC7493a implements ViewTreeObserver.OnGlobalLayoutListener {
        public ViewTreeObserverOnGlobalLayoutListenerC7493a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        @RequiresApi(api = 16)
        public void onGlobalLayout() {
            CropImageActivity.this.f23822a.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            CropImageActivity cropImageActivity = CropImageActivity.this;
            cropImageActivity.f23830i = cropImageActivity.f23822a.getMeasuredWidth();
            CropImageActivity cropImageActivity2 = CropImageActivity.this;
            cropImageActivity2.f23831j = cropImageActivity2.f23822a.getMeasuredHeight();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.imageeditlibrary.coper.CropImageActivity$b */
    public class C7494b implements CropImageView.InterfaceC7500d {
        public C7494b() {
        }

        @Override // com.chaoxing.imageeditlibrary.coper.CropImageView.InterfaceC7500d
        /* renamed from: a */
        public void mo27949a(Rect rect) {
            Log.i("CropImageActivity", "onCropOverlayMoved: left" + rect.left + " right:" + rect.right + " top:" + rect.top + " bottom:" + rect.bottom);
            Log.i("CropImageActivity", "imageRectf: left" + CropImageActivity.this.f23829h.left + " right:" + CropImageActivity.this.f23829h.right + " top:" + CropImageActivity.this.f23829h.top + " bottom:" + CropImageActivity.this.f23829h.bottom);
            CropImageActivity.this.m27946n5(CropImageActivity.this.f23822a.getCropRect());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.imageeditlibrary.coper.CropImageActivity$c */
    public class ViewOnClickListenerC7495c implements View.OnClickListener {
        public ViewOnClickListenerC7495c() {
        }

        public /* synthetic */ ViewOnClickListenerC7495c(CropImageActivity cropImageActivity, ViewTreeObserverOnGlobalLayoutListenerC7493a viewTreeObserverOnGlobalLayoutListenerC7493a) {
            this();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            int id2 = view.getId();
            if (id2 == C7489R.id.tvReset) {
                CropImageActivity.this.m27937h5();
            } else if (id2 == C7489R.id.tvRoote) {
                CropImageActivity cropImageActivity = CropImageActivity.this;
                cropImageActivity.m27943i5(cropImageActivity.f23824c.rotationDegrees);
            } else if (id2 == C7489R.id.tvCancle) {
                CropImageActivity.this.m27948s5();
            } else if (id2 == C7489R.id.tvCrop) {
                CropImageActivity.this.m27940b5();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* renamed from: s5 */
    public void m27948s5() {
        setResult(0);
        finish();
    }

    /* renamed from: f5 */
    private void m27935f5() {
        ViewTreeObserverOnGlobalLayoutListenerC7493a viewTreeObserverOnGlobalLayoutListenerC7493a = null;
        this.f23825d.setOnClickListener(new ViewOnClickListenerC7495c(this, viewTreeObserverOnGlobalLayoutListenerC7493a));
        this.f23826e.setOnClickListener(new ViewOnClickListenerC7495c(this, viewTreeObserverOnGlobalLayoutListenerC7493a));
        this.f23827f.setOnClickListener(new ViewOnClickListenerC7495c(this, viewTreeObserverOnGlobalLayoutListenerC7493a));
        this.f23828g.setOnClickListener(new ViewOnClickListenerC7495c(this, viewTreeObserverOnGlobalLayoutListenerC7493a));
        this.f23822a.setOnSetCropOverlayMovedListener(this.f23833l);
        this.f23829h = new Rect();
        this.f23822a.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC7493a());
    }

    /* renamed from: g5 */
    private void m27936g5() {
        this.f23825d = (TextView) findViewById(C7489R.id.tvReset);
        this.f23826e = findViewById(C7489R.id.tvRoote);
        this.f23827f = findViewById(C7489R.id.tvCancle);
        this.f23828g = (TextView) findViewById(C7489R.id.tvCrop);
        m27945l5();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h5 */
    public void m27937h5() {
        this.f23822a.m27991z();
        m27945l5();
        this.f23832k = false;
    }

    @Override // com.chaoxing.imageeditlibrary.coper.CropImageView.InterfaceC7503g
    /* renamed from: N0 */
    public void mo27939N0(CropImageView cropImageView, Uri uri, Exception exc) {
        if (exc != null) {
            m27947q5(null, exc, 1);
            return;
        }
        Rect rect = this.f23824c.initialCropWindowRectangle;
        if (rect != null) {
            this.f23822a.setCropRect(rect);
        }
        int i11 = this.f23824c.initialRotation;
        if (i11 > -1) {
            this.f23822a.setRotatedDegrees(i11);
        }
    }

    /* renamed from: b5 */
    public void m27940b5() {
        if (this.f23824c.noOutputImage) {
            m27947q5(null, null, 1);
            return;
        }
        Uri uriM27941c5 = m27941c5();
        CropImageView cropImageView = this.f23822a;
        CropImageOptions cropImageOptions = this.f23824c;
        cropImageView.m27960E(uriM27941c5, cropImageOptions.outputCompressFormat, cropImageOptions.outputCompressQuality, cropImageOptions.outputRequestWidth, cropImageOptions.outputRequestHeight, cropImageOptions.outputRequestSizeOptions);
    }

    /* renamed from: c5 */
    public Uri m27941c5() {
        Uri uri = this.f23824c.outputUri;
        if (uri != null && !uri.equals(Uri.EMPTY)) {
            return uri;
        }
        try {
            Bitmap.CompressFormat compressFormat = this.f23824c.outputCompressFormat;
            return Uri.fromFile(File.createTempFile("cropped", compressFormat == Bitmap.CompressFormat.JPEG ? C19747o.f72588d : compressFormat == Bitmap.CompressFormat.PNG ? ".png" : ".webp", getCacheDir()));
        } catch (IOException e11) {
            throw new RuntimeException("Failed to create temp file for output image", e11);
        }
    }

    /* renamed from: e5 */
    public Intent m27942e5(Uri uri, Exception exc, int i11) {
        CropImage.ActivityResult activityResult = new CropImage.ActivityResult(this.f23822a.getImageUri(), uri, exc, this.f23822a.getCropPoints(), this.f23822a.getCropRect(), this.f23822a.getRotatedDegrees(), this.f23822a.getWholeImageRect(), i11);
        Intent intent = new Intent();
        intent.putExtras(getIntent());
        intent.putExtra("CROP_IMAGE_EXTRA_RESULT", activityResult);
        return intent;
    }

    /* renamed from: i5 */
    public void m27943i5(int i11) {
        this.f23822a.m27956A(i11);
        if (this.f23822a.getRotatedDegrees() % 360 != 0 || this.f23832k) {
            m27944j5();
        } else {
            m27945l5();
        }
    }

    /* renamed from: j5 */
    public final void m27944j5() {
        this.f23825d.setEnabled(true);
        this.f23828g.setEnabled(true);
        this.f23825d.setTextColor(-1);
        this.f23828g.setTextColor(-1);
    }

    /* renamed from: l5 */
    public final void m27945l5() {
        this.f23828g.setTextColor(Color.parseColor("#777777"));
        this.f23825d.setTextColor(Color.parseColor("#777777"));
        this.f23828g.setEnabled(false);
        this.f23825d.setEnabled(false);
    }

    /* renamed from: q5 */
    public void m27947q5(Uri uri, Exception exc, int i11) {
        setResult(exc == null ? -1 : 204, m27942e5(uri, exc, i11));
        finish();
    }

    @Override // com.chaoxing.imageeditlibrary.coper.CropImageView.InterfaceC7499c
    /* renamed from: B3 */
    public void mo27938B3(CropImageView cropImageView, CropImageView.C7498b c7498b) {
        m27947q5(c7498b.getUri(), c7498b.getError(), c7498b.getSampleSize());
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: n5 */
    public final void m27946n5(Rect rect) {
        m27944j5();
        this.f23832k = true;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    @SuppressLint({"NewApi"})
    public void onActivityResult(int i11, int i12, Intent intent) {
        super.onActivityResult(i11, i12, intent);
        if (i11 == 200) {
            if (i12 == 0) {
                m27948s5();
            }
            if (i12 == -1) {
                Uri uriM27868j = CropImage.m27868j(this, intent);
                this.f23823b = uriM27868j;
                if (CropImage.m27871m(this, uriM27868j)) {
                    requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 201);
                } else {
                    this.f23822a.setImageUriAsync(this.f23823b);
                }
            }
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        m27948s5();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    @SuppressLint({"NewApi"})
    public void onCreate(Bundle bundle) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(bundle);
        Window window = getWindow();
        requestWindowFeature(1);
        window.setFlags(1024, 1024);
        setContentView(C7489R.layout.image_edit_crop_image_activity);
        this.f23822a = (CropImageView) findViewById(C7489R.id.cropImageView);
        Bundle bundleExtra = getIntent().getBundleExtra("CROP_IMAGE_EXTRA_BUNDLE");
        this.f23823b = (Uri) bundleExtra.getParcelable("CROP_IMAGE_EXTRA_SOURCE");
        this.f23824c = (CropImageOptions) bundleExtra.getParcelable("CROP_IMAGE_EXTRA_OPTIONS");
        m27936g5();
        m27935f5();
        if (bundle == null) {
            Uri uri = this.f23823b;
            if (uri != null && !uri.equals(Uri.EMPTY)) {
                if (CropImage.m27871m(this, this.f23823b)) {
                    requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 201);
                } else {
                    this.f23822a.setImageUriAsync(this.f23823b);
                }
            } else if (CropImage.m27870l(this)) {
                requestPermissions(new String[]{"android.permission.CAMERA"}, 2011);
            } else {
                CropImage.m27873o(this);
            }
        }
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i11, @NonNull String[] strArr, @NonNull int[] iArr) {
        super.onRequestPermissionsResult(i11, strArr, iArr);
        if (i11 == 201) {
            Uri uri = this.f23823b;
            if (uri != null && iArr.length > 0 && iArr[0] == 0) {
                this.f23822a.setImageUriAsync(uri);
            } else {
                C6518a.m23605j(this, C7489R.string.image_edit_crop_image_activity_no_permissions).m23623s();
                m27948s5();
            }
        }
        if (i11 == 2011) {
            CropImage.m27873o(this);
        }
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
        this.f23822a.setOnSetImageUriCompleteListener(this);
        this.f23822a.setOnCropImageCompleteListener(this);
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
        this.f23822a.setOnSetImageUriCompleteListener(null);
        this.f23822a.setOnCropImageCompleteListener(null);
    }
}
