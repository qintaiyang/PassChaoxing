package com.huawei.hms.scankit.p319p;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.AppOpsManager;
import android.content.ContentUris;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.net.Uri;
import android.os.Build;
import android.os.Process;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.Display;
import android.view.WindowManager;
import com.huawei.hms.feature.dynamic.p308f.C27341e;
import com.huawei.hms.framework.common.SystemPropUtils;
import com.huawei.hms.hmsscankit.ScanUtil;
import com.huawei.hms.p317ml.scan.HmsScan;
import com.huawei.hms.p317ml.scan.HmsScanBase;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.kshark.AndroidReferenceMatchers;
import com.xiaomi.mipush.sdk.Constants;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Locale;
import uz.C40592d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.huawei.hms.scankit.p.w7 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27795w7 {

    /* renamed from: a */
    private static String f104893a = null;

    /* renamed from: b */
    private static String f104894b = null;

    /* renamed from: c */
    public static boolean f104895c = true;

    /* renamed from: a */
    public static boolean m112308a(int[][] iArr, int i11) {
        return i11 >= 0 && i11 < iArr.length;
    }

    /* renamed from: b */
    public static int m112311b(int i11) {
        if (i11 == 8191) {
            return 8191;
        }
        if (i11 == HmsScanBase.QRCODE_SCAN_TYPE) {
            return 256;
        }
        if (i11 == HmsScanBase.AZTEC_SCAN_TYPE) {
            return 4096;
        }
        if (i11 == HmsScanBase.DATAMATRIX_SCAN_TYPE) {
            return 16;
        }
        if (i11 == HmsScanBase.PDF417_SCAN_TYPE) {
            return 2048;
        }
        if (i11 == HmsScanBase.CODE39_SCAN_TYPE) {
            return 2;
        }
        if (i11 == HmsScanBase.CODE93_SCAN_TYPE) {
            return 4;
        }
        if (i11 == HmsScanBase.CODE128_SCAN_TYPE) {
            return 1;
        }
        if (i11 == HmsScanBase.EAN13_SCAN_TYPE) {
            return 32;
        }
        if (i11 == HmsScanBase.EAN8_SCAN_TYPE) {
            return 64;
        }
        if (i11 == HmsScanBase.ITF14_SCAN_TYPE) {
            return 128;
        }
        if (i11 == HmsScanBase.UPCCODE_A_SCAN_TYPE) {
            return 512;
        }
        if (i11 == HmsScanBase.UPCCODE_E_SCAN_TYPE) {
            return 1024;
        }
        if (i11 == HmsScanBase.CODABAR_SCAN_TYPE) {
            return 8;
        }
        if (i11 == HmsScanBase.WX_SCAN_TYPE) {
            return 16384;
        }
        if (i11 == HmsScanBase.MULTI_FUNCTIONAL_SCAN_TYPE) {
            return 8192;
        }
        return i11;
    }

    /* renamed from: c */
    public static boolean m112318c(Context context) {
        if (m112315b(context) && TextUtils.isEmpty(f104894b)) {
            f104894b = context.getSharedPreferences("scanExt", 0).getString("scanExt", "unSet");
        }
        return "forbid".equals(f104894b);
    }

    /* renamed from: d */
    public static int m112319d(Context context) {
        int identifier;
        if (context.getResources() == null || (identifier = context.getResources().getIdentifier("status_bar_height", "dimen", "android")) <= 0) {
            return 0;
        }
        return context.getResources().getDimensionPixelSize(identifier);
    }

    /* renamed from: e */
    public static boolean m112321e() {
        try {
            return "-1".equalsIgnoreCase(SystemPropUtils.getProperty(C40592d.f148095f, "sys.hw_multiwin_for_camera", "android.os.SystemProperties", "UNKNOWN"));
        } catch (RuntimeException | Exception unused) {
            return false;
        }
    }

    /* renamed from: f */
    public static boolean m112324f(Context context) {
        return Build.VERSION.SDK_INT >= 24 && (context instanceof Activity) && ((Activity) context).isInMultiWindowMode();
    }

    /* renamed from: g */
    public static boolean m112325g(Context context) {
        try {
            return C27341e.f103034e.equalsIgnoreCase(SystemPropUtils.getProperty(C40592d.f148095f, "ro.hw.country", "android.os.SystemProperties", "UNKNOWN"));
        } catch (RuntimeException | Exception unused) {
            return false;
        }
    }

    /* renamed from: a */
    public static boolean m112305a(int[] iArr, int i11) {
        return i11 >= 0 && i11 < iArr.length;
    }

    /* renamed from: f */
    public static boolean m112323f() {
        String str = Build.BRAND;
        return str != null && str.toLowerCase().equals(AndroidReferenceMatchers.SAMSUNG);
    }

    /* renamed from: h */
    public static boolean m112326h(Context context) {
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getMetrics(displayMetrics);
        return Math.sqrt(Math.pow((double) (((float) displayMetrics.widthPixels) / displayMetrics.xdpi), 2.0d) + Math.pow((double) (((float) displayMetrics.heightPixels) / displayMetrics.ydpi), 2.0d)) >= 5.5d;
    }

    /* renamed from: i */
    public static boolean m112327i(Context context) {
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getMetrics(displayMetrics);
        return Math.sqrt(Math.pow((double) (((float) displayMetrics.widthPixels) / displayMetrics.xdpi), 2.0d) + Math.pow((double) (((float) displayMetrics.heightPixels) / displayMetrics.ydpi), 2.0d)) >= 8.0d && ((float) displayMetrics.widthPixels) / ((float) displayMetrics.heightPixels) > 1.3f;
    }

    /* renamed from: j */
    public static boolean m112328j(Context context) {
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getMetrics(displayMetrics);
        return Math.sqrt(Math.pow((double) (((float) displayMetrics.widthPixels) / displayMetrics.xdpi), 2.0d) + Math.pow((double) (((float) displayMetrics.heightPixels) / displayMetrics.ydpi), 2.0d)) >= 7.0d;
    }

    /* renamed from: a */
    public static boolean m112303a(byte[] bArr, int i11) {
        return i11 >= 0 && i11 < bArr.length;
    }

    /* renamed from: k */
    public static boolean m112329k(Context context) {
        if (Settings.Global.getInt(context.getContentResolver(), m112297a(), 0) != 0) {
            return false;
        }
        return true;
    }

    /* renamed from: a */
    public static boolean m112307a(byte[][] bArr, int i11) {
        return i11 >= 0 && i11 < bArr.length;
    }

    /* renamed from: d */
    public static boolean m112320d() {
        return "ar".equals(Locale.getDefault().getLanguage()) || "ur".equals(Locale.getDefault().getLanguage()) || "ug".equals(Locale.getDefault().getLanguage()) || "iw".equals(Locale.getDefault().getLanguage()) || "fa".equals(Locale.getDefault().getLanguage());
    }

    /* renamed from: e */
    public static boolean m112322e(Context context) {
        String string = context.getResources().getConfiguration().toString();
        return string.contains("hwMultiwindow-magic") || string.contains("hw-magic-windows");
    }

    /* renamed from: a */
    public static boolean m112306a(String[] strArr, int i11) {
        return i11 >= 0 && i11 < strArr.length;
    }

    /* renamed from: c */
    public static boolean m112317c(Activity activity) {
        int rotation = activity.getWindowManager().getDefaultDisplay().getRotation();
        return rotation == 0 || rotation == 2;
    }

    /* renamed from: a */
    public static boolean m112304a(float[] fArr, int i11) {
        return i11 >= 0 && i11 < fArr.length;
    }

    /* renamed from: c */
    public static boolean m112316c() {
        String str = Build.MANUFACTURER;
        return str.equalsIgnoreCase("HUAWEI") || str.equalsIgnoreCase("honor");
    }

    /* renamed from: a */
    public static HmsScan[] m112310a(HmsScan[] hmsScanArr) {
        if (hmsScanArr != null && hmsScanArr.length != 0) {
            for (HmsScan hmsScan : hmsScanArr) {
                if (hmsScan != null) {
                    hmsScan.scanType = m112311b(hmsScan.scanType);
                }
            }
        }
        return hmsScanArr;
    }

    /* renamed from: a */
    public static int m112287a(int i11) {
        if (i11 <= 0) {
            return 8191;
        }
        if (((i11 - 1) & i11) == 0) {
            return i11;
        }
        int i12 = HmsScanBase.AZTEC_SCAN_TYPE;
        int iM112311b = (i11 & i12) != 0 ? m112311b(i12) : 0;
        int i13 = HmsScanBase.CODABAR_SCAN_TYPE;
        if ((i11 & i13) != 0) {
            iM112311b |= m112311b(i13);
        }
        int i14 = HmsScanBase.CODE39_SCAN_TYPE;
        if ((i11 & i14) != 0) {
            iM112311b |= m112311b(i14);
        }
        int i15 = HmsScanBase.CODE93_SCAN_TYPE;
        if ((i11 & i15) != 0) {
            iM112311b |= m112311b(i15);
        }
        int i16 = HmsScanBase.CODE128_SCAN_TYPE;
        if ((i11 & i16) != 0) {
            iM112311b |= m112311b(i16);
        }
        int i17 = HmsScanBase.DATAMATRIX_SCAN_TYPE;
        if ((i11 & i17) != 0) {
            iM112311b |= m112311b(i17);
        }
        int i18 = HmsScanBase.EAN8_SCAN_TYPE;
        if ((i11 & i18) != 0) {
            iM112311b |= m112311b(i18);
        }
        int i19 = HmsScanBase.EAN13_SCAN_TYPE;
        if ((i11 & i19) != 0) {
            iM112311b |= m112311b(i19);
        }
        int i21 = HmsScanBase.QRCODE_SCAN_TYPE;
        if ((i11 & i21) != 0) {
            iM112311b |= m112311b(i21);
        }
        int i22 = HmsScanBase.ITF14_SCAN_TYPE;
        if ((i11 & i22) != 0) {
            iM112311b |= m112311b(i22);
        }
        int i23 = HmsScanBase.PDF417_SCAN_TYPE;
        if ((i11 & i23) != 0) {
            iM112311b |= m112311b(i23);
        }
        int i24 = HmsScanBase.UPCCODE_A_SCAN_TYPE;
        if ((i11 & i24) != 0) {
            iM112311b |= m112311b(i24);
        }
        int i25 = HmsScanBase.UPCCODE_E_SCAN_TYPE;
        if ((i11 & i25) != 0) {
            iM112311b |= m112311b(i25);
        }
        int i26 = HmsScanBase.MULTI_FUNCTIONAL_SCAN_TYPE;
        if ((i11 & i26) != 0) {
            iM112311b |= m112311b(i26);
        }
        int i27 = HmsScanBase.WX_SCAN_TYPE;
        return (i11 & i27) != 0 ? m112311b(i27) | iM112311b : iM112311b;
    }

    /* renamed from: b */
    public static boolean m112313b() {
        try {
            return "-1".equalsIgnoreCase(SystemPropUtils.getProperty(C40592d.f148095f, "sys.multiwin_for_camera", "android.os.SystemProperties", "UNKNOWN"));
        } catch (RuntimeException | Exception unused) {
            return false;
        }
    }

    /* renamed from: b */
    public static boolean m112314b(Activity activity) {
        return m112288a(activity) == 102;
    }

    /* renamed from: b */
    public static boolean m112315b(Context context) {
        if (TextUtils.isEmpty(f104893a)) {
            try {
                f104893a = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.getString("scanExt", "unSet");
            } catch (PackageManager.NameNotFoundException unused) {
                Log.e("scanerror", "checkPermission NameNotFoundException");
            } catch (Exception unused2) {
                Log.e("scanerror", "checkPermission Exception");
            }
        }
        return "readUri".equals(f104893a);
    }

    /* renamed from: b */
    private static String m112312b(Context context, Intent intent) {
        Uri data = new Intent(intent).getData();
        if (DocumentsContract.isDocumentUri(context, data)) {
            String documentId = DocumentsContract.getDocumentId(data);
            if ("com.android.providers.media.documents".equals(data.getAuthority())) {
                return m112298a(context, MediaStore.Images.Media.EXTERNAL_CONTENT_URI, "_id=" + documentId.split(Constants.COLON_SEPARATOR)[1]);
            }
            if ("com.android.providers.downloads.documents".equals(data.getAuthority())) {
                try {
                    return m112298a(context, ContentUris.withAppendedId(Uri.parse("content://downloads/public_downloads"), Long.parseLong(documentId)), (String) null);
                } catch (NumberFormatException unused) {
                    C27718o4.m111792b("ScankitUtils", "NumberFormatException in withAppendedId");
                    return null;
                } catch (Exception unused2) {
                    C27718o4.m111792b("ScankitUtils", "Exception in withAppendedId");
                    return null;
                }
            }
        } else if ("content".equalsIgnoreCase(data.getScheme())) {
            return m112298a(context, data, (String) null);
        }
        return null;
    }

    /* renamed from: a */
    public static Bitmap m112296a(Bitmap bitmap, int i11, int i12) {
        if (bitmap.getWidth() <= 0 || bitmap.getHeight() <= 0) {
            return null;
        }
        return m112294a(bitmap, i11 / bitmap.getWidth(), i12 / bitmap.getHeight());
    }

    /* renamed from: a */
    public static Bitmap m112294a(Bitmap bitmap, float f11, float f12) {
        if (f11 <= 0.0f || f12 <= 0.0f) {
            return null;
        }
        float f13 = 1.0f / f11;
        float f14 = 1.0f / f12;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i11 = (int) (width * f11);
        int i12 = (int) (height * f12);
        int[] iArr = new int[width * height];
        bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
        int[] iArr2 = new int[i11 * i12];
        for (int i13 = 0; i13 < i12; i13++) {
            for (int i14 = 0; i14 < i11; i14++) {
                iArr2[(i13 * i11) + i14] = iArr[(((int) (i13 * f14)) * width) + ((int) (i14 * f13))];
            }
        }
        Log.d(">>>", "dstPixels:" + i11 + " x " + i12);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i11, i12, Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.setPixels(iArr2, 0, i11, 0, 0, i11, i12);
        return bitmapCreateBitmap;
    }

    /* renamed from: a */
    public static int m112289a(Context context, String str) {
        return context.checkPermission(str, Process.myPid(), Process.myUid()) == -1 ? -1 : 0;
    }

    /* renamed from: a */
    public static String m112299a(String str) {
        if (Build.VERSION.SDK_INT >= 23) {
            return AppOpsManager.permissionToOp(str);
        }
        return null;
    }

    /* renamed from: a */
    private static String m112297a() {
        String str = Build.BRAND;
        if (TextUtils.isEmpty(str) || str.equalsIgnoreCase("HUAWEI")) {
            return "navigationbar_is_min";
        }
        if (str.equalsIgnoreCase("XIAOMI")) {
            return "force_fsg_nav_bar";
        }
        return (str.equalsIgnoreCase("VIVO") || str.equalsIgnoreCase("OPPO")) ? "navigation_gesture_on" : "navigationbar_is_min";
    }

    /* renamed from: a */
    public static ResolveInfo m112290a(Intent intent, String str, Activity activity) {
        intent.setPackage(str);
        List<ResolveInfo> listQueryIntentActivities = activity.getPackageManager().queryIntentActivities(intent, 0);
        if (listQueryIntentActivities.isEmpty()) {
            return null;
        }
        return listQueryIntentActivities.get(0);
    }

    /* renamed from: a */
    public static boolean m112302a(String str, Activity activity) throws PackageManager.NameNotFoundException {
        PackageInfo packageInfo;
        try {
            packageInfo = activity.getPackageManager().getPackageInfo(str, 0);
        } catch (PackageManager.NameNotFoundException unused) {
            C27718o4.m111794d("Utils", "NameNotFoundException Exception");
            packageInfo = null;
        }
        if (packageInfo == null) {
            return false;
        }
        int i11 = packageInfo.applicationInfo.flags;
        return ((i11 & 1) == 1) || ((i11 & 128) == 1);
    }

    /* renamed from: a */
    public static int m112288a(Activity activity) throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        try {
            Class<?> cls = Class.forName("com.huawei.android.app.ActivityManagerEx");
            Method declaredMethod = cls.getDeclaredMethod("getActivityWindowMode", Activity.class);
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(cls, activity);
            if (objInvoke == null) {
                return -1;
            }
            return Integer.valueOf(String.valueOf(objInvoke)).intValue();
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | NumberFormatException | InvocationTargetException unused) {
            return -1;
        }
    }

    /* renamed from: a */
    public static Bitmap m112293a(Bitmap bitmap, float f11) {
        if (bitmap == null) {
            return null;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Matrix matrix = new Matrix();
        matrix.setRotate(f11, width / 2, height / 2);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, false);
        if (!bitmapCreateBitmap.equals(bitmap) && !bitmap.isRecycled()) {
            bitmap.recycle();
        }
        return bitmapCreateBitmap;
    }

    /* renamed from: a */
    public static Bitmap m112295a(Bitmap bitmap, int i11) {
        if (i11 == 0) {
            return m112293a(bitmap, 90.0f);
        }
        if (i11 != 2) {
            return i11 != 3 ? bitmap : m112293a(bitmap, 180.0f);
        }
        return m112293a(bitmap, 270.0f);
    }

    /* renamed from: a */
    public static Bitmap m112291a(Context context, Intent intent) {
        Bitmap bitmapM112292a;
        Bitmap bitmapCompressBitmap;
        if (!m112315b(context)) {
            String strM112312b = m112312b(context, intent);
            if (TextUtils.isEmpty(strM112312b)) {
                return null;
            }
            if (Build.VERSION.SDK_INT > 28 && context.getApplicationInfo() != null && context.getApplicationInfo().targetSdkVersion > 28) {
                C27718o4.m111789a("ScanBitmap", "compressBitmap above android 29");
                bitmapCompressBitmap = ScanUtil.compressBitmapForAndroid29(context, strM112312b);
            } else {
                C27718o4.m111789a("ScanBitmap", "compressBitmap below android 29");
                bitmapCompressBitmap = ScanUtil.compressBitmap(context, strM112312b);
            }
            if (bitmapCompressBitmap != null) {
                return bitmapCompressBitmap;
            }
            C27718o4.m111789a("ScanBitmap", "compressBitmap above android 29");
            return ScanUtil.compressBitmapForAndroid29(context, strM112312b);
        }
        Uri data = intent.getData();
        if (data == null || (bitmapM112292a = m112292a(context, data)) == null) {
            return null;
        }
        return bitmapM112292a;
    }

    /* renamed from: a */
    private static String m112298a(Context context, Uri uri, String str) {
        try {
            Cursor cursorQuery = context.getContentResolver().query(uri, new String[]{"_data"}, str, null, null);
            if (cursorQuery != null) {
                string = cursorQuery.moveToFirst() ? cursorQuery.getString(cursorQuery.getColumnIndex("_data")) : null;
                cursorQuery.close();
            }
            return string;
        } catch (IllegalStateException unused) {
            C27718o4.m111792b("ScankitUtils", "IllegalStateException in getImagePath");
            return null;
        } catch (Exception unused2) {
            C27718o4.m111792b("ScankitUtils", "Exception in getImagePath");
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0054 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Bitmap m112292a(Context context, Uri uri) throws Throwable {
        InputStream inputStreamOpenInputStream;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        ?? r42 = 0;
        try {
            try {
                try {
                    inputStreamOpenInputStream = context.getApplicationContext().getContentResolver().openInputStream(uri);
                } catch (Throwable th2) {
                    th = th2;
                    r42 = uri;
                    if (r42 != 0) {
                        try {
                            r42.close();
                        } catch (IOException unused) {
                            C27718o4.m111792b("ScankitUtils", "IOException in getImagePath");
                        }
                    }
                    throw th;
                }
            } catch (IOException unused2) {
                inputStreamOpenInputStream = null;
            } catch (Throwable th3) {
                th = th3;
                if (r42 != 0) {
                }
                throw th;
            }
        } catch (IOException unused3) {
            C27718o4.m111792b("ScankitUtils", "IOException in getImagePath");
        }
        if (inputStreamOpenInputStream == null) {
            if (inputStreamOpenInputStream != null) {
                inputStreamOpenInputStream.close();
            }
            return null;
        }
        try {
            byte[] bArrM112309a = m112309a(inputStreamOpenInputStream);
            NBSBitmapFactoryInstrumentation.decodeByteArray(bArrM112309a, 0, bArrM112309a.length, options);
            m112300a(context, options);
            Bitmap bitmapDecodeByteArray = NBSBitmapFactoryInstrumentation.decodeByteArray(bArrM112309a, 0, bArrM112309a.length, options);
            try {
                inputStreamOpenInputStream.close();
                return bitmapDecodeByteArray;
            } catch (IOException unused4) {
                C27718o4.m111792b("ScankitUtils", "IOException in getImagePath");
                return bitmapDecodeByteArray;
            }
        } catch (IOException unused5) {
            C27718o4.m111792b("ScankitUtils", "compressBitmapFromUri IOException");
            if (inputStreamOpenInputStream != null) {
                inputStreamOpenInputStream.close();
            }
            return null;
        }
    }

    /* renamed from: a */
    public static byte[] m112309a(InputStream inputStream) throws IOException {
        byte[] bArr = new byte[1024];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        while (true) {
            int i11 = inputStream.read(bArr);
            if (i11 != -1) {
                byteArrayOutputStream.write(bArr, 0, i11);
            } else {
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                byteArrayOutputStream.close();
                return byteArray;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003a  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void m112300a(Context context, BitmapFactory.Options options) {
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

    /* renamed from: a */
    public static boolean m112301a(Context context) {
        return m112315b(context) || context.checkPermission("android.permission.CAMERA", Process.myPid(), Process.myUid()) == 0;
    }
}
