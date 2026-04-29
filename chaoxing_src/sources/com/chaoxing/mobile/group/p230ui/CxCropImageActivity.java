package com.chaoxing.mobile.group.p230ui;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.helper.C8163b;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C19747o;
import com.chaoxing.mobile.C8207R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.theartofdev.edmodo.cropper.C30449R;
import com.theartofdev.edmodo.cropper.CropImage;
import com.theartofdev.edmodo.cropper.CropImageOptions;
import com.theartofdev.edmodo.cropper.CropImageView;
import java.io.File;
import java.io.IOException;
import p1063wv.C41240a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class CxCropImageActivity extends BaseActivity implements CropImageView.InterfaceC30444g, CropImageView.InterfaceC30440c {

    /* renamed from: a */
    public CropImageView f51418a;

    /* renamed from: b */
    public Uri f51419b;

    /* renamed from: c */
    public CropImageOptions f51420c;

    /* renamed from: d */
    public int f51421d;

    /* renamed from: e */
    public CToolbar f51422e;

    /* renamed from: f */
    public CToolbar.InterfaceC8173c f51423f = new C14811a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CxCropImageActivity$a */
    public class C14811a implements CToolbar.InterfaceC8173c {
        public C14811a() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar cToolbar, View view) {
            if (view == CxCropImageActivity.this.f51422e.getLeftAction()) {
                CxCropImageActivity.this.m57197c5();
            } else if (view == CxCropImageActivity.this.f51422e.getRightAction()) {
                CxCropImageActivity.this.m57191U4();
            }
        }
    }

    @Override // com.theartofdev.edmodo.cropper.CropImageView.InterfaceC30444g
    /* renamed from: a2 */
    public void mo57194a2(CropImageView view, Uri uri, Exception error) {
        if (error != null) {
            m57196b5(null, error, 1);
            return;
        }
        Rect rect = this.f51420c.initialCropWindowRectangle;
        if (rect != null) {
            this.f51418a.setCropRect(rect);
        } else if (this.f51421d == 1) {
            Rect wholeImageRect = view.getWholeImageRect();
            int rotatedDegrees = this.f51418a.getRotatedDegrees();
            if (rotatedDegrees == 90 || rotatedDegrees == 270) {
                wholeImageRect.set(0, 0, wholeImageRect.height(), wholeImageRect.width());
            }
            this.f51418a.setCropRect(wholeImageRect);
        }
        int i11 = this.f51420c.initialRotation;
        if (i11 > -1) {
            this.f51418a.setRotatedDegrees(i11);
        }
    }

    /* renamed from: c5 */
    public void m57197c5() {
        setResult(0);
        finish();
    }

    /* renamed from: U4 */
    public void m57191U4() {
        if (this.f51420c.noOutputImage) {
            m57196b5(null, null, 1);
            return;
        }
        Uri uriM57192W4 = m57192W4();
        CropImageView cropImageView = this.f51418a;
        CropImageOptions cropImageOptions = this.f51420c;
        cropImageView.m123426E(uriM57192W4, cropImageOptions.outputCompressFormat, cropImageOptions.outputCompressQuality, cropImageOptions.outputRequestWidth, cropImageOptions.outputRequestHeight, cropImageOptions.outputRequestSizeOptions);
    }

    /* renamed from: W4 */
    public Uri m57192W4() {
        Uri uri = this.f51420c.outputUri;
        if (uri != null && !uri.equals(Uri.EMPTY)) {
            return uri;
        }
        try {
            Bitmap.CompressFormat compressFormat = this.f51420c.outputCompressFormat;
            return Uri.fromFile(File.createTempFile("cropped", compressFormat == Bitmap.CompressFormat.JPEG ? C19747o.f72588d : compressFormat == Bitmap.CompressFormat.PNG ? ".png" : ".webp", getCacheDir()));
        } catch (IOException e11) {
            throw new RuntimeException("Failed to create temp file for output image", e11);
        }
    }

    /* renamed from: X4 */
    public Intent m57193X4(Uri uri, Exception error, int sampleSize) {
        CropImage.ActivityResult activityResult = new CropImage.ActivityResult(this.f51418a.getImageUri(), uri, error, this.f51418a.getCropPoints(), this.f51418a.getCropRect(), this.f51418a.getRotatedDegrees(), this.f51418a.getWholeImageRect(), sampleSize);
        Intent intent = new Intent();
        intent.putExtras(getIntent());
        intent.putExtra("CROP_IMAGE_EXTRA_RESULT", activityResult);
        return intent;
    }

    /* renamed from: a5 */
    public void m57195a5(int degrees) {
        this.f51418a.m123422A(degrees);
    }

    /* renamed from: b5 */
    public void m57196b5(Uri uri, Exception error, int sampleSize) {
        setResult(error == null ? -1 : 204, m57193X4(uri, error, sampleSize));
        finish();
    }

    @Override // com.chaoxing.library.app.BaseActivity
    public int getBaseStatusBarColor() {
        return ContextCompat.getColor(this, C8207R.color.black);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    @SuppressLint({"NewApi"})
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode == 200) {
            if (resultCode == 0) {
                m57197c5();
            }
            if (resultCode == -1) {
                Uri uriM123349j = CropImage.m123349j(this, data);
                this.f51419b = uriM123349j;
                if (CropImage.m123352m(this, uriM123349j)) {
                    requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 201);
                } else {
                    this.f51418a.setImageUriAsync(this.f51419b);
                }
            }
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        if (requestCode == 201) {
            Uri uri = this.f51419b;
            if (uri == null || grantResults.length <= 0 || grantResults[0] != 0) {
                C6518a.m23605j(this, C30449R.string.crop_image_activity_no_permissions).m23617m(1).m23623s();
                m57197c5();
            } else {
                this.f51418a.setImageUriAsync(uri);
            }
        }
        if (requestCode == 2011) {
            CropImage.m123354o(this);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.theartofdev.edmodo.cropper.CropImageView.InterfaceC30440c
    /* renamed from: k3 */
    public void mo57198k3(CropImageView view, CropImageView.C30439b result) {
        m57196b5(result.getUri(), result.getError(), result.getSampleSize());
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        m57197c5();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    @SuppressLint({"NewApi"})
    public void onCreate(Bundle savedInstanceState) throws Resources.NotFoundException {
        CharSequence string;
        CharSequence charSequence;
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.cx_crop_image_activity);
        this.f51418a = (CropImageView) findViewById(C8207R.id.cropImageView);
        CToolbar cToolbar = (CToolbar) findViewById(C8207R.id.toolBar);
        this.f51422e = cToolbar;
        cToolbar.getRightAction().setVisibility(0);
        this.f51422e.getRightAction().setText(getResources().getString(C8207R.string.positive));
        this.f51422e.getRightAction().setTextColor(ContextCompat.getColor(this, C8207R.color.white));
        Bundle bundleExtra = getIntent().getBundleExtra("CROP_IMAGE_EXTRA_BUNDLE");
        this.f51419b = (Uri) bundleExtra.getParcelable("CROP_IMAGE_EXTRA_SOURCE");
        this.f51420c = (CropImageOptions) bundleExtra.getParcelable("CROP_IMAGE_EXTRA_OPTIONS");
        this.f51421d = getIntent().getIntExtra(C41240a.f149745h, 0);
        if (savedInstanceState == null) {
            Uri uri = this.f51419b;
            if (uri != null && !uri.equals(Uri.EMPTY)) {
                if (CropImage.m123352m(this, this.f51419b)) {
                    requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 201);
                } else {
                    this.f51418a.setImageUriAsync(this.f51419b);
                }
            } else if (CropImage.m123351l(this)) {
                requestPermissions(new String[]{"android.permission.CAMERA"}, 2011);
            } else {
                CropImage.m123354o(this);
            }
        }
        CropImageOptions cropImageOptions = this.f51420c;
        if (cropImageOptions != null && (charSequence = cropImageOptions.activityTitle) != null && charSequence.length() > 0) {
            string = this.f51420c.activityTitle;
        } else {
            string = getResources().getString(C30449R.string.crop_image_activity_title);
        }
        this.f51422e.getTitleView().setText(string);
        this.f51422e.getTitleView().setTextColor(ContextCompat.getColor(this, C8207R.color.white));
        this.f51422e.setOnActionClickListener(this.f51423f);
        this.f51422e.getLeftAction().setCompoundDrawablesRelativeWithIntrinsicBounds(this.f51422e.getIconDarkArrowLeft(), 0, 0, 0);
        this.f51422e.getBottomLine().setVisibility(8);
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
        this.f51418a.setOnSetImageUriCompleteListener(this);
        this.f51418a.setOnCropImageCompleteListener(this);
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
        this.f51418a.setOnSetImageUriCompleteListener(null);
        this.f51418a.setOnCropImageCompleteListener(null);
    }

    @Override // com.chaoxing.library.app.BaseActivity
    public void setStatusBarColor() {
        C8163b.m31317j(getWindow(), -16777216, false);
    }
}
