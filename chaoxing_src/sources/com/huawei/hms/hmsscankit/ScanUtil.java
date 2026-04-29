package com.huawei.hms.hmsscankit;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.util.Log;
import com.huawei.hms.feature.dynamic.DynamicModule;
import com.huawei.hms.mlsdk.common.MLFrame;
import com.huawei.hms.p317ml.scan.HmsBuildBitmapOption;
import com.huawei.hms.p317ml.scan.HmsScan;
import com.huawei.hms.p317ml.scan.HmsScanAnalyzerOptions;
import com.huawei.hms.p317ml.scan.HmsScanBase;
import com.huawei.hms.p317ml.scan.HmsScanFrame;
import com.huawei.hms.p317ml.scan.HmsScanFrameOptions;
import com.huawei.hms.p317ml.scan.HmsScanResult;
import com.huawei.hms.scankit.p319p.C27599c5;
import com.huawei.hms.scankit.p319p.C27718o4;
import com.huawei.hms.scankit.p319p.C27795w7;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class ScanUtil {
    public static final int CAMERA_INIT_ERROR = -1000;
    static final String CONTEXT_METHOD = "initializeModule";
    static final String CONTEXT_PATH = "com.huawei.hms.feature.DynamicModuleInitializer";
    static final String CREATOR_PATH = "com.huawei.hms.scankit.Creator";
    public static final int ERROR_ABNORMAL_RESTART = 3;
    public static final int ERROR_INVALID_PARAM = 4;
    public static final int ERROR_NO_CAMERA_PERMISSION = 1;
    public static final int ERROR_NO_READ_PERMISSION = 2;
    private static final int LITE_VERSION = 10320300;
    private static final int MAX_BITMAP_SIZE = 52428800;
    static final String MODULE_SCANKIT = "huawei_module_scankit";
    static final String MODULE_SCANKIT_LOCAL = "huawei_module_scankit_local";
    private static final int NEW_VERSION = 21002300;
    public static final String RESULT = "SCAN_RESULT";
    public static final String RESULT_CODE = "SCAN_RESULT_CODE";
    public static final int SCAN_NO_DETECTED = 4096;
    public static final int SUCCESS = 0;
    private static final int WR_VERSION = 201000300;

    private static HmsScanResult checkHmsScan(HmsScan[] hmsScanArr, HmsScanFrameOptions hmsScanFrameOptions) {
        return hmsScanArr.length == 0 ? new HmsScanResult(4096, null) : (hmsScanArr[0].getOriginalValue() != "" || hmsScanArr[0].getZoomValue() <= 1.0d) ? hmsScanArr[0].getOriginalValue() != "" ? new HmsScanResult(0, hmsScanArr) : new HmsScanResult(4096, hmsScanArr) : new HmsScanResult(4098, hmsScanArr);
    }

    private static boolean checkVersion(int i11, int i12) {
        if (i11 == LITE_VERSION && (i12 < NEW_VERSION || i12 == WR_VERSION)) {
            return true;
        }
        if (i11 != LITE_VERSION) {
            return i11 < NEW_VERSION || i12 == WR_VERSION || i12 < NEW_VERSION;
        }
        return false;
    }

    public static HmsScanResult decode(Context context, HmsScanFrame hmsScanFrame, HmsScanFrameOptions hmsScanFrameOptions) {
        if (hmsScanFrame == null || (hmsScanFrame.getYuvImage() == null && hmsScanFrame.getBitmap() == null)) {
            return new HmsScanResult(4, new HmsScan[0]);
        }
        C27718o4.m111794d("Scankit", "frame height " + hmsScanFrame.getHeight() + " width " + hmsScanFrame.getWidth());
        if (hmsScanFrame.getHeight() * hmsScanFrame.getHeight() > 52428800 || hmsScanFrame.getHeight() * hmsScanFrame.getHeight() == 0) {
            C27718o4.m111795e("ScanUtil", "input image is invalid:" + hmsScanFrame.getWidth() + " " + hmsScanFrame.getHeight());
            return new HmsScanResult(4, new HmsScan[0]);
        }
        try {
            if (C27486g.f103439d == Integer.MIN_VALUE) {
                C27486g.f103439d = C27486g.m110594a(context);
            }
            if (C27486g.f103440e == Integer.MIN_VALUE) {
                C27486g.f103440e = DynamicModule.getRemoteVersion(context.getApplicationContext(), MODULE_SCANKIT);
            }
        } catch (Exception unused) {
            C27718o4.m111792b("Scankit", "get remote version failed");
        }
        if (hmsScanFrameOptions != null && hmsScanFrameOptions.isMultiMode()) {
            HmsScan[] hmsScanArrM110580a = C27481b.m110580a(context, hmsScanFrame, new HmsScanAnalyzerOptions.Creator().setHmsScanTypes(hmsScanFrameOptions.getType(), new int[0]).setPhotoMode(hmsScanFrameOptions.isPhotoMode()).setParseResult(hmsScanFrameOptions.isParseResult()).create());
            return hmsScanArrM110580a.length == 0 ? new HmsScanResult(4096, hmsScanArrM110580a) : (hmsScanArrM110580a.length == 1 && hmsScanArrM110580a[0].getZoomValue() > 1.0d && TextUtils.isEmpty(hmsScanArrM110580a[0].getOriginalValue())) ? new HmsScanResult(4098, hmsScanArrM110580a) : (hmsScanArrM110580a.length < 1 || TextUtils.isEmpty(hmsScanArrM110580a[0].getOriginalValue())) ? new HmsScanResult(4096, hmsScanArrM110580a) : new HmsScanResult(0, hmsScanArrM110580a);
        }
        HmsScanAnalyzerOptions hmsScanAnalyzerOptionsCreate = hmsScanFrameOptions == null ? new HmsScanAnalyzerOptions.Creator().create() : new HmsScanAnalyzerOptions.Creator().setHmsScanTypes(hmsScanFrameOptions.getType(), new int[0]).setPhotoMode(hmsScanFrameOptions.isPhotoMode()).setParseResult(hmsScanFrameOptions.isParseResult()).create();
        if (hmsScanFrame.getBitmap() != null) {
            return checkHmsScan(C27485f.m110592a(context, hmsScanFrame.getBitmap(), hmsScanAnalyzerOptionsCreate), hmsScanFrameOptions);
        }
        if (hmsScanFrame.getYuvImage() == null) {
            return new HmsScanResult(4, new HmsScan[0]);
        }
        Log.i("scankit", "local version " + C27486g.f103439d + " remote version" + C27486g.f103440e);
        return checkVersion(C27486g.f103439d, C27486g.f103440e) ? C27485f.m110583a(context, hmsScanFrame, hmsScanAnalyzerOptionsCreate) : C27485f.m110584a(context, hmsScanFrame.getYuvImage().getYuvData(), hmsScanFrame.getYuvImage().getWidth(), hmsScanFrame.getYuvImage().getHeight(), hmsScanAnalyzerOptionsCreate);
    }

    public static boolean isScanAvailable(Context context) {
        return true;
    }

    public static Bitmap buildBitmap(String str, int i11, int i12, int i13, HmsBuildBitmapOption hmsBuildBitmapOption) throws WriterException {
        return new C27599c5().m111182a(str, i11, i12, i13, hmsBuildBitmapOption);
    }

    public static Bitmap compressBitmap(Context context, String str) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        NBSBitmapFactoryInstrumentation.decodeFile(str, options);
        dealBitmapFactoryOption(context, options);
        return NBSBitmapFactoryInstrumentation.decodeFile(str, options);
    }

    /* JADX WARN: Not initialized variable reg: 4, insn: 0x003c: MOVE (r3 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]) (LINE:57), block:B:10:0x003b */
    /* JADX WARN: Removed duplicated region for block: B:11:0x003e A[Catch: all -> 0x003a, Exception -> 0x0067, NullPointerException -> 0x0071, TryCatch #6 {all -> 0x003a, blocks: (B:5:0x0022, B:7:0x0028, B:11:0x003e, B:13:0x0049, B:21:0x0067, B:26:0x0071), top: B:45:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x005f A[Catch: Exception -> 0x007d, TRY_ENTER, TRY_LEAVE, TryCatch #0 {Exception -> 0x007d, blocks: (B:16:0x005f, B:23:0x006c, B:28:0x0079), top: B:41:0x000a }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Bitmap compressBitmapForAndroid29(Context context, String str) {
        Throwable th2;
        Cursor cursor;
        Cursor cursorQuery;
        Uri uri;
        Uri uriWithAppendedPath;
        Uri uri2 = null;
        uri2 = null;
        uri2 = null;
        uri2 = null;
        uri2 = null;
        uri2 = null;
        Cursor cursor2 = null;
        try {
        } catch (Throwable th3) {
            th2 = th3;
            cursor2 = cursor;
        }
        try {
            try {
                ContentResolver contentResolver = context.getContentResolver();
                uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                cursorQuery = contentResolver.query(uri, new String[]{"_id"}, "_data=?", new String[]{str}, null);
            } catch (Exception unused) {
                C27718o4.m111792b("exception", "Exception");
            }
        } catch (NullPointerException unused2) {
            cursorQuery = null;
        } catch (Exception unused3) {
            cursorQuery = null;
        } catch (Throwable th4) {
            th2 = th4;
            if (cursor2 == null) {
                throw th2;
            }
            try {
                cursor2.close();
                throw th2;
            } catch (Exception unused4) {
                C27718o4.m111792b("exception", "Exception");
                throw th2;
            }
        }
        if (cursorQuery != null) {
            try {
            } catch (NullPointerException unused5) {
                C27718o4.m111792b("exception", "NullPointerException");
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                getBitmapFromUri(context, uri2, options);
                dealBitmapFactoryOption(context, options);
                return getBitmapFromUri(context, uri2, options);
            } catch (Exception unused6) {
                C27718o4.m111792b("exception", "Exception");
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                BitmapFactory.Options options2 = new BitmapFactory.Options();
                options2.inJustDecodeBounds = true;
                getBitmapFromUri(context, uri2, options2);
                dealBitmapFactoryOption(context, options2);
                return getBitmapFromUri(context, uri2, options2);
            }
            if (cursorQuery.moveToFirst()) {
                uriWithAppendedPath = Uri.withAppendedPath(uri, String.valueOf(cursorQuery.getInt(cursorQuery.getColumnIndex("_id"))));
            } else {
                if (new File(str).exists()) {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("_data", str);
                    uriWithAppendedPath = context.getContentResolver().insert(uri, contentValues);
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            }
            uri2 = uriWithAppendedPath;
            if (cursorQuery != null) {
            }
        }
        BitmapFactory.Options options22 = new BitmapFactory.Options();
        options22.inJustDecodeBounds = true;
        getBitmapFromUri(context, uri2, options22);
        dealBitmapFactoryOption(context, options22);
        return getBitmapFromUri(context, uri2, options22);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void dealBitmapFactoryOption(Context context, BitmapFactory.Options options) {
        ActivityManager.MemoryInfo memoryInfo;
        boolean z11;
        int i11 = options.outWidth;
        int i12 = options.outHeight;
        if (i11 == 0 || i12 == 0) {
            return;
        }
        if (i11 > i12) {
            i11 = i12;
        }
        if (Build.VERSION.SDK_INT >= 23) {
            try {
                ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
                memoryInfo = new ActivityManager.MemoryInfo();
                activityManager.getMemoryInfo(memoryInfo);
            } catch (NullPointerException unused) {
                C27718o4.m111792b("exception", "NullPointerException");
            } catch (Exception unused2) {
                C27718o4.m111792b("exception", "Exception");
            }
            z11 = ((double) memoryInfo.totalMem) / Math.pow(1024.0d, 3.0d) < 5.5d;
        }
        int i13 = z11 ? 1200 : 3000;
        options.inSampleSize = i11 > i13 ? Math.round(i11 / i13) : 1;
        options.inJustDecodeBounds = false;
        options.inPreferredConfig = Bitmap.Config.ARGB_8888;
        options.inPurgeable = true;
        options.inInputShareable = true;
    }

    public static HmsScan[] decodeWithBitmap(Context context, Bitmap bitmap, HmsScanAnalyzerOptions hmsScanAnalyzerOptions) {
        if (bitmap != null && bitmap.getWidth() * bitmap.getHeight() <= 52428800) {
            return C27485f.m110592a(context, bitmap, hmsScanAnalyzerOptions);
        }
        if (bitmap != null) {
            C27718o4.m111795e("ScanUtil", "input image is too large:" + bitmap.getWidth());
        }
        return new HmsScan[0];
    }

    private static Bitmap getBitmapFromUri(Context context, Uri uri, BitmapFactory.Options options) throws IOException {
        if (uri == null) {
            C27718o4.m111789a("ScanBitmap", "uri == null");
            return null;
        }
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r");
            Bitmap bitmapDecodeFileDescriptor = NBSBitmapFactoryInstrumentation.decodeFileDescriptor(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor(), null, options);
            parcelFileDescriptorOpenFileDescriptor.close();
            return bitmapDecodeFileDescriptor;
        } catch (FileNotFoundException unused) {
            C27718o4.m111792b("exception", "FileNotFoundException");
            return null;
        } catch (IOException unused2) {
            C27718o4.m111792b("exception", "IOException");
            return null;
        } catch (Exception unused3) {
            C27718o4.m111792b("exception", "Exception");
            return null;
        }
    }

    public static boolean selfPermissionGranted(Context context, int i11, String str) {
        if (Build.VERSION.SDK_INT < 23) {
            return true;
        }
        if (i11 >= 23) {
            if (C27795w7.m112299a(str) != null && context.checkSelfPermission(str) != 0) {
                return false;
            }
        } else if (C27795w7.m112289a(context, str) != 0) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int startScan(Activity activity, int i11, HmsScanAnalyzerOptions hmsScanAnalyzerOptions) {
        int i12;
        C27718o4.m111794d("ScanUtil", "startScan before");
        try {
            i12 = activity.getPackageManager().getPackageInfo(activity.getPackageName(), 16384).applicationInfo.targetSdkVersion;
        } catch (PackageManager.NameNotFoundException unused) {
            C27718o4.m111792b("exception", "NameNotFoundException");
            i12 = 28;
            boolean zSelfPermissionGranted = selfPermissionGranted(activity, i12, "android.permission.CAMERA");
            if (!C27795w7.f104895c) {
            }
        } catch (RuntimeException unused2) {
            C27718o4.m111792b("exception", "RuntimeException");
            i12 = 28;
            boolean zSelfPermissionGranted2 = selfPermissionGranted(activity, i12, "android.permission.CAMERA");
            if (!C27795w7.f104895c) {
            }
        }
        boolean zSelfPermissionGranted22 = selfPermissionGranted(activity, i12, "android.permission.CAMERA");
        if (!C27795w7.f104895c) {
            C27718o4.m111794d("ScanUtil", "startScan failed");
            return 3;
        }
        if (!zSelfPermissionGranted22 && (hmsScanAnalyzerOptions == null || !hmsScanAnalyzerOptions.showGuide)) {
            return 1;
        }
        Intent intent = new Intent(activity, (Class<?>) ScanKitActivity.class);
        if (hmsScanAnalyzerOptions != null) {
            intent.putExtra(HmsScanBase.SCAN_FORMAT_FLAG, hmsScanAnalyzerOptions.mode);
            intent.putExtra(HmsScanBase.SCAN_VIEW_FLAG, hmsScanAnalyzerOptions.viewType);
            intent.putExtra(HmsScanBase.SCAN_ERROR_CHECK_FLAG, hmsScanAnalyzerOptions.errorCheck);
            intent.putExtra(HmsScanBase.SCAN_GUIDE_FLAG, hmsScanAnalyzerOptions.showGuide);
        }
        C27718o4.m111794d("ScanUtil", "startScan success");
        C27795w7.f104895c = false;
        activity.startActivityForResult(intent, i11);
        return 0;
    }

    public static HmsScan[] detectForHmsDector(Context context, MLFrame mLFrame, HmsScanAnalyzerOptions hmsScanAnalyzerOptions) {
        return C27481b.m110581a(context, mLFrame, hmsScanAnalyzerOptions);
    }
}
