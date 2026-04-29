package com.theartofdev.edmodo.cropper;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import com.chaoxing.mobile.C19747o;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.theartofdev.edmodo.cropper.CropImage;
import com.theartofdev.edmodo.cropper.CropImageView;
import java.io.File;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class CropImageActivity extends AppCompatActivity implements CropImageView.InterfaceC30444g, CropImageView.InterfaceC30440c {

    /* renamed from: a */
    public CropImageView f115859a;

    /* renamed from: b */
    public Uri f115860b;

    /* renamed from: c */
    public CropImageOptions f115861c;

    /* renamed from: X4 */
    public void m123414X4() {
        setResult(0);
        finish();
    }

    /* renamed from: O4 */
    public void m123409O4() {
        if (this.f115861c.noOutputImage) {
            m123413W4(null, null, 1);
            return;
        }
        Uri uriM123410Q4 = m123410Q4();
        CropImageView cropImageView = this.f115859a;
        CropImageOptions cropImageOptions = this.f115861c;
        cropImageView.m123426E(uriM123410Q4, cropImageOptions.outputCompressFormat, cropImageOptions.outputCompressQuality, cropImageOptions.outputRequestWidth, cropImageOptions.outputRequestHeight, cropImageOptions.outputRequestSizeOptions);
    }

    /* renamed from: Q4 */
    public Uri m123410Q4() {
        Uri uri = this.f115861c.outputUri;
        if (uri != null && !uri.equals(Uri.EMPTY)) {
            return uri;
        }
        try {
            Bitmap.CompressFormat compressFormat = this.f115861c.outputCompressFormat;
            return Uri.fromFile(File.createTempFile("cropped", compressFormat == Bitmap.CompressFormat.JPEG ? C19747o.f72588d : compressFormat == Bitmap.CompressFormat.PNG ? ".png" : ".webp", getCacheDir()));
        } catch (IOException e11) {
            throw new RuntimeException("Failed to create temp file for output image", e11);
        }
    }

    /* renamed from: T4 */
    public Intent m123411T4(Uri uri, Exception exc, int i11) {
        CropImage.ActivityResult activityResult = new CropImage.ActivityResult(this.f115859a.getImageUri(), uri, exc, this.f115859a.getCropPoints(), this.f115859a.getCropRect(), this.f115859a.getRotatedDegrees(), this.f115859a.getWholeImageRect(), i11);
        Intent intent = new Intent();
        intent.putExtras(getIntent());
        intent.putExtra("CROP_IMAGE_EXTRA_RESULT", activityResult);
        return intent;
    }

    /* renamed from: U4 */
    public void m123412U4(int i11) {
        this.f115859a.m123422A(i11);
    }

    /* renamed from: W4 */
    public void m123413W4(Uri uri, Exception exc, int i11) {
        setResult(exc == null ? -1 : 204, m123411T4(uri, exc, i11));
        finish();
    }

    @Override // com.theartofdev.edmodo.cropper.CropImageView.InterfaceC30444g
    /* renamed from: a2 */
    public void mo57194a2(CropImageView cropImageView, Uri uri, Exception exc) {
        if (exc != null) {
            m123413W4(null, exc, 1);
            return;
        }
        Rect rect = this.f115861c.initialCropWindowRectangle;
        if (rect != null) {
            this.f115859a.setCropRect(rect);
        }
        int i11 = this.f115861c.initialRotation;
        if (i11 > -1) {
            this.f115859a.setRotatedDegrees(i11);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    @SuppressLint({"NewApi"})
    public void onActivityResult(int i11, int i12, Intent intent) {
        if (i11 == 200) {
            if (i12 == 0) {
                m123414X4();
            }
            if (i12 == -1) {
                Uri uriM123349j = CropImage.m123349j(this, intent);
                this.f115860b = uriM123349j;
                if (CropImage.m123352m(this, uriM123349j)) {
                    requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 201);
                } else {
                    this.f115859a.setImageUriAsync(this.f115860b);
                }
            }
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i11, @NonNull String[] strArr, @NonNull int[] iArr) {
        if (i11 == 201) {
            Uri uri = this.f115860b;
            if (uri == null || iArr.length <= 0 || iArr[0] != 0) {
                Toast.makeText(this, C30449R.string.crop_image_activity_no_permissions, 1).show();
                m123414X4();
            } else {
                this.f115859a.setImageUriAsync(uri);
            }
        }
        if (i11 == 2011) {
            CropImage.m123354o(this);
        }
    }

    /* renamed from: a5 */
    public final void m123415a5(Menu menu, int i11, int i12) {
        Drawable icon;
        MenuItem menuItemFindItem = menu.findItem(i11);
        if (menuItemFindItem != null && (icon = menuItemFindItem.getIcon()) != null) {
            try {
                icon.mutate();
                icon.setColorFilter(i12, PorterDuff.Mode.SRC_ATOP);
                menuItemFindItem.setIcon(icon);
            } catch (Exception e11) {
                Log.w("AIC", "Failed to update menu item color", e11);
            }
        }
    }

    @Override // com.theartofdev.edmodo.cropper.CropImageView.InterfaceC30440c
    /* renamed from: k3 */
    public void mo57198k3(CropImageView cropImageView, CropImageView.C30439b c30439b) {
        m123413W4(c30439b.getUri(), c30439b.getError(), c30439b.getSampleSize());
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        m123414X4();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    @SuppressLint({"NewApi"})
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        CharSequence string;
        CharSequence charSequence;
        super.onCreate(bundle);
        setContentView(C30449R.layout.crop_image_activity);
        this.f115859a = (CropImageView) findViewById(C30449R.id.cropImageView);
        Bundle bundleExtra = getIntent().getBundleExtra("CROP_IMAGE_EXTRA_BUNDLE");
        this.f115860b = (Uri) bundleExtra.getParcelable("CROP_IMAGE_EXTRA_SOURCE");
        this.f115861c = (CropImageOptions) bundleExtra.getParcelable("CROP_IMAGE_EXTRA_OPTIONS");
        if (bundle == null) {
            Uri uri = this.f115860b;
            if (uri != null && !uri.equals(Uri.EMPTY)) {
                if (CropImage.m123352m(this, this.f115860b)) {
                    requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 201);
                } else {
                    this.f115859a.setImageUriAsync(this.f115860b);
                }
            } else if (CropImage.m123351l(this)) {
                requestPermissions(new String[]{"android.permission.CAMERA"}, 2011);
            } else {
                CropImage.m123354o(this);
            }
        }
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            CropImageOptions cropImageOptions = this.f115861c;
            if (cropImageOptions != null && (charSequence = cropImageOptions.activityTitle) != null && charSequence.length() > 0) {
                string = this.f115861c.activityTitle;
            } else {
                string = getResources().getString(C30449R.string.crop_image_activity_title);
            }
            supportActionBar.setTitle(string);
            supportActionBar.setDisplayHomeAsUpEnabled(true);
        }
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(C30449R.menu.crop_image_menu, menu);
        CropImageOptions cropImageOptions = this.f115861c;
        if (!cropImageOptions.allowRotation) {
            menu.removeItem(C30449R.id.crop_image_menu_rotate_left);
            menu.removeItem(C30449R.id.crop_image_menu_rotate_right);
        } else if (cropImageOptions.allowCounterRotation) {
            menu.findItem(C30449R.id.crop_image_menu_rotate_left).setVisible(true);
        }
        if (!this.f115861c.allowFlipping) {
            menu.removeItem(C30449R.id.crop_image_menu_flip);
        }
        if (this.f115861c.cropMenuCropButtonTitle != null) {
            menu.findItem(C30449R.id.crop_image_menu_crop).setTitle(this.f115861c.cropMenuCropButtonTitle);
        }
        Drawable drawable = null;
        try {
            int i11 = this.f115861c.cropMenuCropButtonIcon;
            if (i11 != 0) {
                drawable = ContextCompat.getDrawable(this, i11);
                menu.findItem(C30449R.id.crop_image_menu_crop).setIcon(drawable);
            }
        } catch (Exception e11) {
            Log.w("AIC", "Failed to read menu crop drawable", e11);
        }
        int i12 = this.f115861c.activityMenuIconColor;
        if (i12 != 0) {
            m123415a5(menu, C30449R.id.crop_image_menu_rotate_left, i12);
            m123415a5(menu, C30449R.id.crop_image_menu_rotate_right, this.f115861c.activityMenuIconColor);
            m123415a5(menu, C30449R.id.crop_image_menu_flip, this.f115861c.activityMenuIconColor);
            if (drawable != null) {
                m123415a5(menu, C30449R.id.crop_image_menu_crop, this.f115861c.activityMenuIconColor);
            }
        }
        return true;
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        NBSActionInstrumentation.onOptionsItemSelectedEnter(menuItem);
        if (menuItem.getItemId() == C30449R.id.crop_image_menu_crop) {
            m123409O4();
            NBSActionInstrumentation.onOptionsItemSelectedExit();
            return true;
        }
        if (menuItem.getItemId() == C30449R.id.crop_image_menu_rotate_left) {
            m123412U4(-this.f115861c.rotationDegrees);
            NBSActionInstrumentation.onOptionsItemSelectedExit();
            return true;
        }
        if (menuItem.getItemId() == C30449R.id.crop_image_menu_rotate_right) {
            m123412U4(this.f115861c.rotationDegrees);
            NBSActionInstrumentation.onOptionsItemSelectedExit();
            return true;
        }
        if (menuItem.getItemId() == C30449R.id.crop_image_menu_flip_horizontally) {
            this.f115859a.m123440h();
            NBSActionInstrumentation.onOptionsItemSelectedExit();
            return true;
        }
        if (menuItem.getItemId() == C30449R.id.crop_image_menu_flip_vertically) {
            this.f115859a.m123441i();
            NBSActionInstrumentation.onOptionsItemSelectedExit();
            return true;
        }
        if (menuItem.getItemId() == 16908332) {
            m123414X4();
            NBSActionInstrumentation.onOptionsItemSelectedExit();
            return true;
        }
        boolean zOnOptionsItemSelected = super.onOptionsItemSelected(menuItem);
        NBSActionInstrumentation.onOptionsItemSelectedExit();
        return zOnOptionsItemSelected;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        this.f115859a.setOnSetImageUriCompleteListener(this);
        this.f115859a.setOnCropImageCompleteListener(this);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        this.f115859a.setOnSetImageUriCompleteListener(null);
        this.f115859a.setOnCropImageCompleteListener(null);
    }
}
