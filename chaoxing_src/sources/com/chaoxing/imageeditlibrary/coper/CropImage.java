package com.chaoxing.imageeditlibrary.coper;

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
import com.chaoxing.imageeditlibrary.C7489R;
import com.chaoxing.imageeditlibrary.coper.CropImageView;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public final class CropImage {

    /* renamed from: a */
    public static final String f23810a = "CROP_IMAGE_EXTRA_SOURCE";

    /* renamed from: b */
    public static final String f23811b = "CROP_IMAGE_EXTRA_OPTIONS";

    /* renamed from: c */
    public static final String f23812c = "CROP_IMAGE_EXTRA_BUNDLE";

    /* renamed from: d */
    public static final String f23813d = "CROP_IMAGE_EXTRA_RESULT";

    /* renamed from: e */
    public static final int f23814e = 200;

    /* renamed from: f */
    public static final int f23815f = 201;

    /* renamed from: g */
    public static final int f23816g = 2011;

    /* renamed from: h */
    public static final int f23817h = 203;

    /* renamed from: i */
    public static final int f23818i = 204;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class ActivityResult extends CropImageView.C7498b implements Parcelable {
        public static final Parcelable.Creator<ActivityResult> CREATOR = new C7490a();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.imageeditlibrary.coper.CropImage$ActivityResult$a */
        public class C7490a implements Parcelable.Creator<ActivityResult> {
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
    /* renamed from: com.chaoxing.imageeditlibrary.coper.CropImage$b */
    public static final class C7492b {

        /* renamed from: a */
        @Nullable
        public final Uri f23819a;

        /* renamed from: b */
        public final CropImageOptions f23820b;

        public C7492b(@Nullable Uri uri) {
            this.f23819a = uri;
            this.f23820b = new CropImageOptions();
        }

        /* renamed from: A */
        public C7492b m27878A(Rect rect) {
            this.f23820b.initialCropWindowRectangle = rect;
            return this;
        }

        /* renamed from: B */
        public C7492b m27879B(int i11) {
            this.f23820b.initialRotation = (i11 + 360) % 360;
            return this;
        }

        /* renamed from: C */
        public C7492b m27880C(int i11, int i12) {
            CropImageOptions cropImageOptions = this.f23820b;
            cropImageOptions.maxCropResultWidth = i11;
            cropImageOptions.maxCropResultHeight = i12;
            return this;
        }

        /* renamed from: D */
        public C7492b m27881D(int i11) {
            this.f23820b.maxZoom = i11;
            return this;
        }

        /* renamed from: E */
        public C7492b m27882E(int i11, int i12) {
            CropImageOptions cropImageOptions = this.f23820b;
            cropImageOptions.minCropResultWidth = i11;
            cropImageOptions.minCropResultHeight = i12;
            return this;
        }

        /* renamed from: F */
        public C7492b m27883F(int i11, int i12) {
            CropImageOptions cropImageOptions = this.f23820b;
            cropImageOptions.minCropWindowWidth = i11;
            cropImageOptions.minCropWindowHeight = i12;
            return this;
        }

        /* renamed from: G */
        public C7492b m27884G(boolean z11) {
            this.f23820b.multiTouchEnabled = z11;
            return this;
        }

        /* renamed from: H */
        public C7492b m27885H(boolean z11) {
            this.f23820b.noOutputImage = z11;
            return this;
        }

        /* renamed from: I */
        public C7492b m27886I(Bitmap.CompressFormat compressFormat) {
            this.f23820b.outputCompressFormat = compressFormat;
            return this;
        }

        /* renamed from: J */
        public C7492b m27887J(int i11) {
            this.f23820b.outputCompressQuality = i11;
            return this;
        }

        /* renamed from: K */
        public C7492b m27888K(Uri uri) {
            this.f23820b.outputUri = uri;
            return this;
        }

        /* renamed from: L */
        public C7492b m27889L(int i11, int i12) {
            return m27890M(i11, i12, CropImageView.RequestSizeOptions.RESIZE_INSIDE);
        }

        /* renamed from: M */
        public C7492b m27890M(int i11, int i12, CropImageView.RequestSizeOptions requestSizeOptions) {
            CropImageOptions cropImageOptions = this.f23820b;
            cropImageOptions.outputRequestWidth = i11;
            cropImageOptions.outputRequestHeight = i12;
            cropImageOptions.outputRequestSizeOptions = requestSizeOptions;
            return this;
        }

        /* renamed from: N */
        public C7492b m27891N(int i11) {
            this.f23820b.rotationDegrees = (i11 + 360) % 360;
            return this;
        }

        /* renamed from: O */
        public C7492b m27892O(@NonNull CropImageView.ScaleType scaleType) {
            this.f23820b.scaleType = scaleType;
            return this;
        }

        /* renamed from: P */
        public C7492b m27893P(boolean z11) {
            this.f23820b.showCropOverlay = z11;
            return this;
        }

        /* renamed from: Q */
        public C7492b m27894Q(float f11) {
            this.f23820b.snapRadius = f11;
            return this;
        }

        /* renamed from: R */
        public C7492b m27895R(float f11) {
            this.f23820b.touchRadius = f11;
            return this;
        }

        /* renamed from: S */
        public void m27896S(@NonNull Activity activity) {
            this.f23820b.validate();
            activity.startActivityForResult(m27902a(activity), 203);
        }

        /* renamed from: T */
        public void m27897T(@NonNull Activity activity, @Nullable Class<?> cls) {
            this.f23820b.validate();
            activity.startActivityForResult(m27903b(activity, cls), 203);
        }

        /* renamed from: a */
        public Intent m27902a(@NonNull Context context) {
            return m27903b(context, CropImageActivity.class);
        }

        /* renamed from: b */
        public Intent m27903b(@NonNull Context context, @Nullable Class<?> cls) {
            this.f23820b.validate();
            Intent intent = new Intent();
            intent.setClass(context, cls);
            Bundle bundle = new Bundle();
            bundle.putParcelable("CROP_IMAGE_EXTRA_SOURCE", this.f23819a);
            bundle.putParcelable("CROP_IMAGE_EXTRA_OPTIONS", this.f23820b);
            intent.putExtra("CROP_IMAGE_EXTRA_BUNDLE", bundle);
            return intent;
        }

        /* renamed from: c */
        public C7492b m27904c(int i11) {
            this.f23820b.activityMenuIconColor = i11;
            return this;
        }

        /* renamed from: d */
        public C7492b m27905d(CharSequence charSequence) {
            this.f23820b.activityTitle = charSequence;
            return this;
        }

        /* renamed from: e */
        public C7492b m27906e(boolean z11) {
            this.f23820b.allowCounterRotation = z11;
            return this;
        }

        /* renamed from: f */
        public C7492b m27907f(boolean z11) {
            this.f23820b.allowFlipping = z11;
            return this;
        }

        /* renamed from: g */
        public C7492b m27908g(boolean z11) {
            this.f23820b.allowRotation = z11;
            return this;
        }

        /* renamed from: h */
        public C7492b m27909h(int i11, int i12) {
            CropImageOptions cropImageOptions = this.f23820b;
            cropImageOptions.aspectRatioX = i11;
            cropImageOptions.aspectRatioY = i12;
            cropImageOptions.fixAspectRatio = true;
            return this;
        }

        /* renamed from: i */
        public C7492b m27910i(boolean z11) {
            this.f23820b.autoZoomEnabled = z11;
            return this;
        }

        /* renamed from: j */
        public C7492b m27911j(int i11) {
            this.f23820b.backgroundColor = i11;
            return this;
        }

        /* renamed from: k */
        public C7492b m27912k(int i11) {
            this.f23820b.borderCornerColor = i11;
            return this;
        }

        /* renamed from: l */
        public C7492b m27913l(float f11) {
            this.f23820b.borderCornerLength = f11;
            return this;
        }

        /* renamed from: m */
        public C7492b m27914m(float f11) {
            this.f23820b.borderCornerOffset = f11;
            return this;
        }

        /* renamed from: n */
        public C7492b m27915n(float f11) {
            this.f23820b.borderCornerThickness = f11;
            return this;
        }

        /* renamed from: o */
        public C7492b m27916o(int i11) {
            this.f23820b.borderLineColor = i11;
            return this;
        }

        /* renamed from: p */
        public C7492b m27917p(float f11) {
            this.f23820b.borderLineThickness = f11;
            return this;
        }

        /* renamed from: q */
        public C7492b m27918q(@DrawableRes int i11) {
            this.f23820b.cropMenuCropButtonIcon = i11;
            return this;
        }

        /* renamed from: r */
        public C7492b m27919r(CharSequence charSequence) {
            this.f23820b.cropMenuCropButtonTitle = charSequence;
            return this;
        }

        /* renamed from: s */
        public C7492b m27920s(@NonNull CropImageView.CropShape cropShape) {
            this.f23820b.cropShape = cropShape;
            return this;
        }

        /* renamed from: t */
        public C7492b m27921t(boolean z11) {
            this.f23820b.fixAspectRatio = z11;
            return this;
        }

        /* renamed from: u */
        public C7492b m27922u(boolean z11) {
            this.f23820b.flipHorizontally = z11;
            return this;
        }

        /* renamed from: v */
        public C7492b m27923v(boolean z11) {
            this.f23820b.flipVertically = z11;
            return this;
        }

        /* renamed from: w */
        public C7492b m27924w(@NonNull CropImageView.Guidelines guidelines) {
            this.f23820b.guidelines = guidelines;
            return this;
        }

        /* renamed from: x */
        public C7492b m27925x(int i11) {
            this.f23820b.guidelinesColor = i11;
            return this;
        }

        /* renamed from: y */
        public C7492b m27926y(float f11) {
            this.f23820b.guidelinesThickness = f11;
            return this;
        }

        /* renamed from: z */
        public C7492b m27927z(float f11) {
            this.f23820b.initialCropWindowPaddingRatio = f11;
            return this;
        }

        @RequiresApi(api = 11)
        /* renamed from: U */
        public void m27898U(@NonNull Context context, @NonNull Fragment fragment) {
            fragment.startActivityForResult(m27902a(context), 203);
        }

        @RequiresApi(api = 11)
        /* renamed from: V */
        public void m27899V(@NonNull Context context, @NonNull Fragment fragment, @Nullable Class<?> cls) {
            fragment.startActivityForResult(m27903b(context, cls), 203);
        }

        /* renamed from: W */
        public void m27900W(@NonNull Context context, @NonNull androidx.fragment.app.Fragment fragment) {
            fragment.startActivityForResult(m27902a(context), 203);
        }

        /* renamed from: X */
        public void m27901X(@NonNull Context context, @NonNull androidx.fragment.app.Fragment fragment, @Nullable Class<?> cls) {
            fragment.startActivityForResult(m27903b(context, cls), 203);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static C7492b m27859a() {
        return new C7492b(null);
    }

    /* renamed from: b */
    public static C7492b m27860b(@Nullable Uri uri) {
        return new C7492b(uri);
    }

    /* renamed from: c */
    public static ActivityResult m27861c(@Nullable Intent intent) {
        if (intent != null) {
            return (ActivityResult) intent.getParcelableExtra("CROP_IMAGE_EXTRA_RESULT");
        }
        return null;
    }

    /* renamed from: d */
    public static Intent m27862d(@NonNull Context context, Uri uri) {
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        if (uri == null) {
            uri = m27864f(context);
        }
        intent.putExtra("output", uri);
        return intent;
    }

    /* renamed from: e */
    public static List<Intent> m27863e(@NonNull Context context, @NonNull PackageManager packageManager) {
        ArrayList arrayList = new ArrayList();
        Uri uriM27864f = m27864f(context);
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        for (ResolveInfo resolveInfo : packageManager.queryIntentActivities(intent, 0)) {
            Intent intent2 = new Intent(intent);
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            intent2.setComponent(new ComponentName(activityInfo.packageName, activityInfo.name));
            intent2.setPackage(resolveInfo.activityInfo.packageName);
            if (uriM27864f != null) {
                intent2.putExtra("output", uriM27864f);
            }
            arrayList.add(intent2);
        }
        return arrayList;
    }

    /* renamed from: g */
    public static List<Intent> m27865g(@NonNull PackageManager packageManager, String str, boolean z11) {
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
    public static Intent m27866h(@NonNull Context context) {
        return m27867i(context, context.getString(C7489R.string.image_edit_pick_image_intent_chooser_title), false, true);
    }

    /* renamed from: i */
    public static Intent m27867i(@NonNull Context context, CharSequence charSequence, boolean z11, boolean z12) {
        Intent intent;
        ArrayList arrayList = new ArrayList();
        PackageManager packageManager = context.getPackageManager();
        if (!m27870l(context) && z12) {
            arrayList.addAll(m27863e(context, packageManager));
        }
        List<Intent> listM27865g = m27865g(packageManager, "android.intent.action.GET_CONTENT", z11);
        if (listM27865g.size() == 0) {
            listM27865g = m27865g(packageManager, "android.intent.action.PICK", z11);
        }
        arrayList.addAll(listM27865g);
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
    public static Uri m27868j(@NonNull Context context, @Nullable Intent intent) {
        String action;
        return (intent == null || intent.getData() == null || ((action = intent.getAction()) != null && action.equals("android.media.action.IMAGE_CAPTURE")) || intent.getData() == null) ? m27864f(context) : intent.getData();
    }

    /* renamed from: l */
    public static boolean m27870l(@NonNull Context context) {
        return Build.VERSION.SDK_INT >= 23 && m27869k(context, "android.permission.CAMERA") && context.checkSelfPermission("android.permission.CAMERA") != 0;
    }

    /* renamed from: m */
    public static boolean m27871m(@NonNull Context context, @NonNull Uri uri) {
        return Build.VERSION.SDK_INT >= 23 && context.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0 && m27872n(context, uri);
    }

    /* renamed from: f */
    public static Uri m27864f(@NonNull Context context) {
        File externalCacheDir = context.getExternalCacheDir();
        if (externalCacheDir != null) {
            return Uri.fromFile(new File(externalCacheDir.getPath(), "pickImageResult.jpeg"));
        }
        return null;
    }

    /* renamed from: k */
    public static boolean m27869k(@NonNull Context context, @NonNull String str) {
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
    public static boolean m27872n(@NonNull Context context, @NonNull Uri uri) throws IOException {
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
    public static void m27873o(@NonNull Activity activity) {
        activity.startActivityForResult(m27866h(activity), 200);
    }

    /* renamed from: p */
    public static void m27874p(@NonNull Context context, @NonNull androidx.fragment.app.Fragment fragment) {
        fragment.startActivityForResult(m27866h(context), 200);
    }

    /* renamed from: q */
    public static Bitmap m27875q(@NonNull Bitmap bitmap) {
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
