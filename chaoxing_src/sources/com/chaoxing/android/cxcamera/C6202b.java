package com.chaoxing.android.cxcamera;

import android.content.ContentValues;
import android.content.Context;
import android.graphics.Rect;
import android.hardware.Camera;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import android.util.DisplayMetrics;
import android.util.Pair;
import android.util.Size;
import android.view.Display;
import android.view.WindowManager;
import android.view.WindowMetrics;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.chaoxing.mobile.C19747o;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.android.cxcamera.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6202b {
    /* renamed from: h */
    public static boolean m22400h() {
        String str;
        int iIndexOf;
        try {
            if ("HUAWEI".equalsIgnoreCase(Build.MANUFACTURER) && (str = Build.VERSION.INCREMENTAL) != null && (iIndexOf = str.indexOf(46)) > 0) {
                return Integer.parseInt(str.substring(0, iIndexOf)) >= 104;
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        return false;
    }

    /* renamed from: a */
    public static int m22393a(Camera.CameraInfo cameraInfo, int i11) {
        return cameraInfo.facing == 1 ? (360 - ((cameraInfo.orientation + i11) % 360)) % 360 : ((cameraInfo.orientation - i11) + 360) % 360;
    }

    /* renamed from: b */
    public static int m22394b(Camera.CameraInfo cameraInfo, int i11) {
        if (cameraInfo.facing == 1) {
            return (cameraInfo.orientation + i11) % 360;
        }
        return ((cameraInfo.orientation + i11) + (m22401i(i11) ? 180 : 0)) % 360;
    }

    /* renamed from: d */
    public static String m22396d(@NonNull CaptureType captureType) {
        String str = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        if (captureType == CaptureType.PICTURE) {
            return "IMG_" + str + C19747o.f72588d;
        }
        if (captureType != CaptureType.VIDEO) {
            throw new RuntimeException("不支持的CaptureType: " + captureType);
        }
        return "VID_" + str + ".mp4";
    }

    /* renamed from: e */
    public static Size m22397e(@NonNull Context context) {
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (Build.VERSION.SDK_INT >= 30) {
            Rect bounds = windowManager.getCurrentWindowMetrics().getBounds();
            return new Size(bounds.width(), bounds.height());
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        return new Size(displayMetrics.widthPixels, displayMetrics.heightPixels);
    }

    @NonNull
    /* renamed from: f */
    public static File m22398f(@Nullable String str, @NonNull CaptureType captureType) {
        File externalStoragePublicDirectory = (str == null || str.length() <= 0) ? Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES) : new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES), str);
        if (!externalStoragePublicDirectory.exists()) {
            externalStoragePublicDirectory.mkdirs();
        }
        return new File(externalStoragePublicDirectory, m22396d(captureType));
    }

    /* renamed from: g */
    public static int m22399g(@NonNull Context context) {
        int rotation = ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getRotation();
        if (rotation == 1) {
            return 90;
        }
        if (rotation == 2) {
            return 180;
        }
        return rotation == 3 ? 270 : 0;
    }

    /* renamed from: i */
    public static boolean m22401i(int i11) {
        return i11 == 90 || i11 == 270;
    }

    @NonNull
    @RequiresApi(29)
    /* renamed from: c */
    public static Pair<Uri, ContentValues> m22395c(@NonNull Context context, @Nullable String str, @NonNull CaptureType captureType) {
        Uri uri;
        String str2;
        String str3;
        String strM22396d = m22396d(captureType);
        if (captureType == CaptureType.PICTURE) {
            uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
            str2 = "image/jpeg";
        } else if (captureType == CaptureType.VIDEO) {
            uri = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
            str2 = "video/mp4";
        } else {
            throw new RuntimeException("不支持的CaptureType: " + captureType);
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("_display_name", strM22396d);
        contentValues.put("mime_type", str2);
        if (str != null) {
            str3 = Environment.DIRECTORY_PICTURES + File.separator + str;
        } else {
            str3 = Environment.DIRECTORY_PICTURES;
        }
        contentValues.put("relative_path", str3);
        contentValues.put("is_pending", (Integer) 1);
        return new Pair<>(context.getApplicationContext().getContentResolver().insert(uri, contentValues), contentValues);
    }

    /* renamed from: j */
    public static boolean m22402j(@NonNull Context context) {
        int iHeight;
        int iWidth;
        WindowManager windowManager = (WindowManager) context.getApplicationContext().getSystemService("window");
        if (Build.VERSION.SDK_INT >= 30) {
            WindowMetrics currentWindowMetrics = windowManager.getCurrentWindowMetrics();
            iWidth = (int) (currentWindowMetrics.getBounds().width() / context.getResources().getDisplayMetrics().density);
            iHeight = (int) (currentWindowMetrics.getBounds().height() / context.getResources().getDisplayMetrics().density);
        } else {
            Display defaultDisplay = windowManager.getDefaultDisplay();
            if (defaultDisplay != null) {
                DisplayMetrics displayMetrics = new DisplayMetrics();
                defaultDisplay.getMetrics(displayMetrics);
                float f11 = displayMetrics.widthPixels;
                float f12 = displayMetrics.density;
                int i11 = (int) (displayMetrics.heightPixels / f12);
                iWidth = (int) (f11 / f12);
                iHeight = i11;
            } else {
                iHeight = 0;
                iWidth = 0;
            }
        }
        if (iWidth < 600 || iHeight < 480) {
            return false;
        }
        return true;
    }
}
