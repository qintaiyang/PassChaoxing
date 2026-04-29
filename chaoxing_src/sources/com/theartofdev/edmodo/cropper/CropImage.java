package com.theartofdev.edmodo.cropper;

import android.app.Activity;
import android.app.Fragment;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.provider.MediaStore;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.theartofdev.edmodo.cropper.CropImageView;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class CropImage {

    /* renamed from: a */
    public static final String f115848a = "CROP_IMAGE_EXTRA_SOURCE";

    /* renamed from: b */
    public static final String f115849b = "CROP_IMAGE_EXTRA_OPTIONS";

    /* renamed from: c */
    public static final String f115850c = "CROP_IMAGE_EXTRA_BUNDLE";

    /* renamed from: d */
    public static final String f115851d = "CROP_IMAGE_EXTRA_RESULT";

    /* renamed from: e */
    public static final int f115852e = 200;

    /* renamed from: f */
    public static final int f115853f = 201;

    /* renamed from: g */
    public static final int f115854g = 2011;

    /* renamed from: h */
    public static final int f115855h = 203;

    /* renamed from: i */
    public static final int f115856i = 204;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class ActivityResult extends CropImageView.C30439b implements Parcelable {
        public static final Parcelable.Creator<ActivityResult> CREATOR = new C30434a();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.theartofdev.edmodo.cropper.CropImage$ActivityResult$a */
        public static class C30434a implements Parcelable.Creator<ActivityResult> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public ActivityResult createFromParcel(Parcel parcel) {
                return new ActivityResult(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public ActivityResult[] newArray(int i11) {
                return new ActivityResult[i11];
            }
        }

        public ActivityResult(Uri uri, Uri uri2, Exception exc, float[] fArr, Rect rect, int i11, Rect rect2, int i12) {
            super(null, uri, null, uri2, exc, fArr, rect, rect2, i11, i12);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public ActivityResult(Parcel parcel) {
            super(null, (Uri) parcel.readParcelable(Uri.class.getClassLoader()), null, (Uri) parcel.readParcelable(Uri.class.getClassLoader()), (Exception) parcel.readSerializable(), parcel.createFloatArray(), (Rect) parcel.readParcelable(Rect.class.getClassLoader()), (Rect) parcel.readParcelable(Rect.class.getClassLoader()), parcel.readInt(), parcel.readInt());
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            parcel.writeParcelable(getOriginalUri(), i11);
            parcel.writeParcelable(getUri(), i11);
            parcel.writeSerializable(getError());
            parcel.writeFloatArray(getCropPoints());
            parcel.writeParcelable(getCropRect(), i11);
            parcel.writeParcelable(getWholeImageRect(), i11);
            parcel.writeInt(getRotation());
            parcel.writeInt(getSampleSize());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.theartofdev.edmodo.cropper.CropImage$b */
    public static final class C30436b {

        /* renamed from: a */
        @Nullable
        public final Uri f115857a;

        /* renamed from: b */
        public final CropImageOptions f115858b;

        public C30436b(@Nullable Uri uri) {
            this.f115857a = uri;
            this.f115858b = new CropImageOptions();
        }

        /* renamed from: A */
        public C30436b m123359A(Rect rect) {
            this.f115858b.initialCropWindowRectangle = rect;
            return this;
        }

        /* renamed from: B */
        public C30436b m123360B(int i11) {
            this.f115858b.initialRotation = (i11 + 360) % 360;
            return this;
        }

        /* renamed from: C */
        public C30436b m123361C(int i11, int i12) {
            CropImageOptions cropImageOptions = this.f115858b;
            cropImageOptions.maxCropResultWidth = i11;
            cropImageOptions.maxCropResultHeight = i12;
            return this;
        }

        /* renamed from: D */
        public C30436b m123362D(int i11) {
            this.f115858b.maxZoom = i11;
            return this;
        }

        /* renamed from: E */
        public C30436b m123363E(int i11, int i12) {
            CropImageOptions cropImageOptions = this.f115858b;
            cropImageOptions.minCropResultWidth = i11;
            cropImageOptions.minCropResultHeight = i12;
            return this;
        }

        /* renamed from: F */
        public C30436b m123364F(int i11, int i12) {
            CropImageOptions cropImageOptions = this.f115858b;
            cropImageOptions.minCropWindowWidth = i11;
            cropImageOptions.minCropWindowHeight = i12;
            return this;
        }

        /* renamed from: G */
        public C30436b m123365G(boolean z11) {
            this.f115858b.multiTouchEnabled = z11;
            return this;
        }

        /* renamed from: H */
        public C30436b m123366H(boolean z11) {
            this.f115858b.noOutputImage = z11;
            return this;
        }

        /* renamed from: I */
        public C30436b m123367I(Bitmap.CompressFormat compressFormat) {
            this.f115858b.outputCompressFormat = compressFormat;
            return this;
        }

        /* renamed from: J */
        public C30436b m123368J(int i11) {
            this.f115858b.outputCompressQuality = i11;
            return this;
        }

        /* renamed from: K */
        public C30436b m123369K(Uri uri) {
            this.f115858b.outputUri = uri;
            return this;
        }

        /* renamed from: L */
        public C30436b m123370L(int i11, int i12) {
            return m123371M(i11, i12, CropImageView.RequestSizeOptions.RESIZE_INSIDE);
        }

        /* renamed from: M */
        public C30436b m123371M(int i11, int i12, CropImageView.RequestSizeOptions requestSizeOptions) {
            CropImageOptions cropImageOptions = this.f115858b;
            cropImageOptions.outputRequestWidth = i11;
            cropImageOptions.outputRequestHeight = i12;
            cropImageOptions.outputRequestSizeOptions = requestSizeOptions;
            return this;
        }

        /* renamed from: N */
        public C30436b m123372N(int i11) {
            this.f115858b.rotationDegrees = (i11 + 360) % 360;
            return this;
        }

        /* renamed from: O */
        public C30436b m123373O(@NonNull CropImageView.ScaleType scaleType) {
            this.f115858b.scaleType = scaleType;
            return this;
        }

        /* renamed from: P */
        public C30436b m123374P(boolean z11) {
            this.f115858b.showCropOverlay = z11;
            return this;
        }

        /* renamed from: Q */
        public C30436b m123375Q(float f11) {
            this.f115858b.snapRadius = f11;
            return this;
        }

        /* renamed from: R */
        public C30436b m123376R(float f11) {
            this.f115858b.touchRadius = f11;
            return this;
        }

        /* renamed from: S */
        public void m123377S(@NonNull Activity activity) {
            this.f115858b.validate();
            activity.startActivityForResult(m123383a(activity), 203);
        }

        /* renamed from: T */
        public void m123378T(@NonNull Activity activity, @Nullable Class<?> cls) {
            this.f115858b.validate();
            activity.startActivityForResult(m123384b(activity, cls), 203);
        }

        /* renamed from: a */
        public Intent m123383a(@NonNull Context context) {
            return m123384b(context, CropImageActivity.class);
        }

        /* renamed from: b */
        public Intent m123384b(@NonNull Context context, @Nullable Class<?> cls) {
            this.f115858b.validate();
            Intent intent = new Intent();
            intent.setClass(context, cls);
            Bundle bundle = new Bundle();
            bundle.putParcelable("CROP_IMAGE_EXTRA_SOURCE", this.f115857a);
            bundle.putParcelable("CROP_IMAGE_EXTRA_OPTIONS", this.f115858b);
            intent.putExtra("CROP_IMAGE_EXTRA_BUNDLE", bundle);
            return intent;
        }

        /* renamed from: c */
        public C30436b m123385c(int i11) {
            this.f115858b.activityMenuIconColor = i11;
            return this;
        }

        /* renamed from: d */
        public C30436b m123386d(CharSequence charSequence) {
            this.f115858b.activityTitle = charSequence;
            return this;
        }

        /* renamed from: e */
        public C30436b m123387e(boolean z11) {
            this.f115858b.allowCounterRotation = z11;
            return this;
        }

        /* renamed from: f */
        public C30436b m123388f(boolean z11) {
            this.f115858b.allowFlipping = z11;
            return this;
        }

        /* renamed from: g */
        public C30436b m123389g(boolean z11) {
            this.f115858b.allowRotation = z11;
            return this;
        }

        /* renamed from: h */
        public C30436b m123390h(int i11, int i12) {
            CropImageOptions cropImageOptions = this.f115858b;
            cropImageOptions.aspectRatioX = i11;
            cropImageOptions.aspectRatioY = i12;
            cropImageOptions.fixAspectRatio = true;
            return this;
        }

        /* renamed from: i */
        public C30436b m123391i(boolean z11) {
            this.f115858b.autoZoomEnabled = z11;
            return this;
        }

        /* renamed from: j */
        public C30436b m123392j(int i11) {
            this.f115858b.backgroundColor = i11;
            return this;
        }

        /* renamed from: k */
        public C30436b m123393k(int i11) {
            this.f115858b.borderCornerColor = i11;
            return this;
        }

        /* renamed from: l */
        public C30436b m123394l(float f11) {
            this.f115858b.borderCornerLength = f11;
            return this;
        }

        /* renamed from: m */
        public C30436b m123395m(float f11) {
            this.f115858b.borderCornerOffset = f11;
            return this;
        }

        /* renamed from: n */
        public C30436b m123396n(float f11) {
            this.f115858b.borderCornerThickness = f11;
            return this;
        }

        /* renamed from: o */
        public C30436b m123397o(int i11) {
            this.f115858b.borderLineColor = i11;
            return this;
        }

        /* renamed from: p */
        public C30436b m123398p(float f11) {
            this.f115858b.borderLineThickness = f11;
            return this;
        }

        /* renamed from: q */
        public C30436b m123399q(@DrawableRes int i11) {
            this.f115858b.cropMenuCropButtonIcon = i11;
            return this;
        }

        /* renamed from: r */
        public C30436b m123400r(CharSequence charSequence) {
            this.f115858b.cropMenuCropButtonTitle = charSequence;
            return this;
        }

        /* renamed from: s */
        public C30436b m123401s(@NonNull CropImageView.CropShape cropShape) {
            this.f115858b.cropShape = cropShape;
            return this;
        }

        /* renamed from: t */
        public C30436b m123402t(boolean z11) {
            this.f115858b.fixAspectRatio = z11;
            return this;
        }

        /* renamed from: u */
        public C30436b m123403u(boolean z11) {
            this.f115858b.flipHorizontally = z11;
            return this;
        }

        /* renamed from: v */
        public C30436b m123404v(boolean z11) {
            this.f115858b.flipVertically = z11;
            return this;
        }

        /* renamed from: w */
        public C30436b m123405w(@NonNull CropImageView.Guidelines guidelines) {
            this.f115858b.guidelines = guidelines;
            return this;
        }

        /* renamed from: x */
        public C30436b m123406x(int i11) {
            this.f115858b.guidelinesColor = i11;
            return this;
        }

        /* renamed from: y */
        public C30436b m123407y(float f11) {
            this.f115858b.guidelinesThickness = f11;
            return this;
        }

        /* renamed from: z */
        public C30436b m123408z(float f11) {
            this.f115858b.initialCropWindowPaddingRatio = f11;
            return this;
        }

        @RequiresApi(api = 11)
        /* renamed from: U */
        public void m123379U(@NonNull Context context, @NonNull Fragment fragment) {
            fragment.startActivityForResult(m123383a(context), 203);
        }

        @RequiresApi(api = 11)
        /* renamed from: V */
        public void m123380V(@NonNull Context context, @NonNull Fragment fragment, @Nullable Class<?> cls) {
            fragment.startActivityForResult(m123384b(context, cls), 203);
        }

        /* renamed from: W */
        public void m123381W(@NonNull Context context, @NonNull androidx.fragment.app.Fragment fragment) {
            fragment.startActivityForResult(m123383a(context), 203);
        }

        /* renamed from: X */
        public void m123382X(@NonNull Context context, @NonNull androidx.fragment.app.Fragment fragment, @Nullable Class<?> cls) {
            fragment.startActivityForResult(m123384b(context, cls), 203);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static C30436b m123340a() {
        return new C30436b(null);
    }

    /* renamed from: b */
    public static C30436b m123341b(@Nullable Uri uri) {
        return new C30436b(uri);
    }

    /* renamed from: c */
    public static ActivityResult m123342c(@Nullable Intent intent) {
        if (intent != null) {
            return (ActivityResult) intent.getParcelableExtra("CROP_IMAGE_EXTRA_RESULT");
        }
        return null;
    }

    /* renamed from: d */
    public static Intent m123343d(@NonNull Context context, Uri uri) {
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        if (uri == null) {
            uri = m123345f(context);
        }
        intent.putExtra("output", uri);
        return intent;
    }

    /* renamed from: e */
    public static List<Intent> m123344e(@NonNull Context context, @NonNull PackageManager packageManager) {
        ArrayList arrayList = new ArrayList();
        Uri uriM123345f = m123345f(context);
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        for (ResolveInfo resolveInfo : packageManager.queryIntentActivities(intent, 0)) {
            Intent intent2 = new Intent(intent);
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            intent2.setComponent(new ComponentName(activityInfo.packageName, activityInfo.name));
            intent2.setPackage(resolveInfo.activityInfo.packageName);
            if (uriM123345f != null) {
                intent2.putExtra("output", uriM123345f);
            }
            arrayList.add(intent2);
        }
        return arrayList;
    }

    /* renamed from: g */
    public static List<Intent> m123346g(@NonNull PackageManager packageManager, String str, boolean z11) {
        ArrayList arrayList = new ArrayList();
        Intent intent = str == "android.intent.action.GET_CONTENT" ? new Intent(str) : new Intent(str, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        intent.setType("image/*");
        for (ResolveInfo resolveInfo : packageManager.queryIntentActivities(intent, 0)) {
            Intent intent2 = new Intent(intent);
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            intent2.setComponent(new ComponentName(activityInfo.packageName, activityInfo.name));
            intent2.setPackage(resolveInfo.activityInfo.packageName);
            arrayList.add(intent2);
        }
        if (!z11) {
            Iterator it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Intent intent3 = (Intent) it.next();
                if (intent3.getComponent().getClassName().equals("com.android.documentsui.DocumentsActivity")) {
                    arrayList.remove(intent3);
                    break;
                }
            }
        }
        return arrayList;
    }

    /* renamed from: h */
    public static Intent m123347h(@NonNull Context context) {
        return m123348i(context, context.getString(C30449R.string.pick_image_intent_chooser_title), false, true);
    }

    /* renamed from: i */
    public static Intent m123348i(@NonNull Context context, CharSequence charSequence, boolean z11, boolean z12) {
        Intent intent;
        ArrayList arrayList = new ArrayList();
        PackageManager packageManager = context.getPackageManager();
        if (!m123351l(context) && z12) {
            arrayList.addAll(m123344e(context, packageManager));
        }
        List<Intent> listM123346g = m123346g(packageManager, "android.intent.action.GET_CONTENT", z11);
        if (listM123346g.size() == 0) {
            listM123346g = m123346g(packageManager, "android.intent.action.PICK", z11);
        }
        arrayList.addAll(listM123346g);
        if (arrayList.isEmpty()) {
            intent = new Intent();
        } else {
            intent = (Intent) arrayList.get(arrayList.size() - 1);
            arrayList.remove(arrayList.size() - 1);
        }
        Intent intentCreateChooser = Intent.createChooser(intent, charSequence);
        intentCreateChooser.putExtra("android.intent.extra.INITIAL_INTENTS", (Parcelable[]) arrayList.toArray(new Parcelable[arrayList.size()]));
        return intentCreateChooser;
    }

    /* renamed from: j */
    public static Uri m123349j(@NonNull Context context, @Nullable Intent intent) {
        String action;
        return (intent == null || intent.getData() == null || ((action = intent.getAction()) != null && action.equals("android.media.action.IMAGE_CAPTURE")) || intent.getData() == null) ? m123345f(context) : intent.getData();
    }

    /* renamed from: l */
    public static boolean m123351l(@NonNull Context context) {
        return Build.VERSION.SDK_INT >= 23 && m123350k(context, "android.permission.CAMERA") && context.checkSelfPermission("android.permission.CAMERA") != 0;
    }

    /* renamed from: m */
    public static boolean m123352m(@NonNull Context context, @NonNull Uri uri) {
        return Build.VERSION.SDK_INT >= 23 && context.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0 && m123353n(context, uri);
    }

    /* renamed from: f */
    public static Uri m123345f(@NonNull Context context) {
        File externalCacheDir = context.getExternalCacheDir();
        if (externalCacheDir != null) {
            return Uri.fromFile(new File(externalCacheDir.getPath(), "pickImageResult.jpeg"));
        }
        return null;
    }

    /* renamed from: k */
    public static boolean m123350k(@NonNull Context context, @NonNull String str) {
        try {
            String[] strArr = context.getPackageManager().getPackageInfo(context.getPackageName(), 4096).requestedPermissions;
            if (strArr != null && strArr.length > 0) {
                for (String str2 : strArr) {
                    if (str2.equalsIgnoreCase(str)) {
                        return true;
                    }
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return false;
    }

    /* renamed from: n */
    public static boolean m123353n(@NonNull Context context, @NonNull Uri uri) throws IOException {
        try {
            InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
            if (inputStreamOpenInputStream != null) {
                inputStreamOpenInputStream.close();
                return false;
            }
            return false;
        } catch (Exception unused) {
            return true;
        }
    }

    /* renamed from: o */
    public static void m123354o(@NonNull Activity activity) {
        activity.startActivityForResult(m123347h(activity), 200);
    }

    /* renamed from: p */
    public static void m123355p(@NonNull Context context, @NonNull androidx.fragment.app.Fragment fragment) {
        fragment.startActivityForResult(m123347h(context), 200);
    }

    /* renamed from: q */
    public static Bitmap m123356q(@NonNull Bitmap bitmap) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        canvas.drawARGB(0, 0, 0, 0);
        paint.setColor(-12434878);
        canvas.drawOval(new RectF(0.0f, 0.0f, width, height), paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        bitmap.recycle();
        return bitmapCreateBitmap;
    }
}
