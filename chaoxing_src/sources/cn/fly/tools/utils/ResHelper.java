package cn.fly.tools.utils;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Point;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import anet.channel.util.HttpConstant;
import cn.fly.FlySDK;
import cn.fly.commons.C3327c;
import cn.fly.commons.C3391r;
import cn.fly.commons.C3399z;
import cn.fly.commons.p076a.C3313l;
import cn.fly.tools.FlyLog;
import cn.fly.tools.proguard.PublicMemberKeeper;
import cn.fly.tools.utils.C3479DH;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStreamWriter;
import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.net.URL;
import java.net.URLDecoder;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import l30.C37317b;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class ResHelper implements PublicMemberKeeper {

    /* renamed from: a */
    private static float f6064a;

    /* renamed from: b */
    private static int f6065b;

    /* renamed from: c */
    private static Uri f6066c;

    public static void clearCache(Context context) throws Throwable {
        deleteFileAndFolder(new File(getCachePath(context, null)));
    }

    public static boolean copyFile(String str, String str2) {
        FileOutputStream fileOutputStream;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || !new File(str).exists()) {
            return false;
        }
        FileInputStream fileInputStream = null;
        try {
            FileInputStream fileInputStream2 = new FileInputStream(str);
            try {
                fileOutputStream = new FileOutputStream(str2);
                try {
                    copyFile(fileInputStream2, fileOutputStream);
                    C3391r.m6924a(fileInputStream2, fileOutputStream);
                    return true;
                } catch (Throwable unused) {
                    fileInputStream = fileInputStream2;
                    C3391r.m6924a(fileInputStream, fileOutputStream);
                    return false;
                }
            } catch (Throwable unused2) {
                fileOutputStream = null;
            }
        } catch (Throwable unused3) {
            fileOutputStream = null;
        }
    }

    public static int designToDevice(Context context, int i11, int i12) {
        if (f6065b == 0) {
            int[] screenSize = getScreenSize(context);
            int i13 = screenSize[0];
            int i14 = screenSize[1];
            if (i13 >= i14) {
                i13 = i14;
            }
            f6065b = i13;
        }
        return (int) (((i12 * f6065b) / i11) + 0.5f);
    }

    public static <T> T forceCast(Object obj) {
        return (T) forceCast(obj, null);
    }

    public static String getCacheRoot(Context context) {
        return getCacheRoot(context, false);
    }

    public static File getDataCacheFile(Context context, String str) {
        return getDataCacheFile(context, str, false);
    }

    @Deprecated
    public static long getFileSize(String str) throws Throwable {
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        return getFileSize(new File(str));
    }

    public static int[] getScreenSize(Context context) {
        WindowManager windowManager;
        Display defaultDisplay = null;
        try {
            windowManager = (WindowManager) C3479DH.SyncMtd.getSystemServiceSafe("window");
        } catch (Throwable th2) {
            FlyLog.getInstance().m7936w(th2);
            windowManager = null;
        }
        if (windowManager == null) {
            return new int[]{0, 0};
        }
        try {
            defaultDisplay = windowManager.getDefaultDisplay();
        } catch (Throwable th3) {
            FlyLog.getInstance().m7936w(th3);
        }
        if (defaultDisplay == null) {
            try {
                DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
                return new int[]{displayMetrics.widthPixels, displayMetrics.heightPixels};
            } catch (Throwable th4) {
                FlyLog.getInstance().m7936w(th4);
                return new int[]{0, 0};
            }
        }
        try {
            Point point = new Point();
            Method method = defaultDisplay.getClass().getMethod(C3313l.m6341a("011@fkHgjQhk;geh<fmejheLg"), Point.class);
            method.setAccessible(true);
            method.invoke(defaultDisplay, point);
            return new int[]{point.x, point.y};
        } catch (Throwable th5) {
            FlyLog.getInstance().m7936w(th5);
            return new int[]{0, 0};
        }
    }

    public static int[] getStyleableRes(Context context, String str) {
        try {
            Object staticField = ReflectHelper.getStaticField(ReflectHelper.importClass(context.getPackageName() + ".R$styleable"), str);
            return staticField == null ? new int[0] : staticField.getClass().isArray() ? (int[]) staticField : new int[]{((Integer) staticField).intValue()};
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
            return new int[0];
        }
    }

    public static <T> boolean isEqual(T t11, T t12) {
        return !((t11 == null && t12 != null) || !(t11 == null || t11.equals(t12)));
    }

    @Deprecated
    public static int parseInt(String str) throws Throwable {
        return parseInt(str, 10);
    }

    @Deprecated
    public static long parseLong(String str) throws Throwable {
        return parseLong(str, 10);
    }

    public static ArrayList<HashMap<String, String>> readArrayListFromFile(String str) {
        return readArrayListFromFile(str, false);
    }

    public static byte[] readFromFileNoCompress(File file) {
        FileChannel channel;
        FileInputStream fileInputStream;
        if (file != null && file.exists()) {
            try {
                fileInputStream = new FileInputStream(file);
                try {
                    channel = fileInputStream.getChannel();
                    try {
                        ByteBuffer byteBufferAllocate = ByteBuffer.allocate((int) channel.size());
                        while (channel.read(byteBufferAllocate) > 0) {
                        }
                        byte[] bArrArray = byteBufferAllocate.array();
                        C3391r.m6924a(channel, fileInputStream);
                        return bArrArray;
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            FlyLog.getInstance().m7920d(th);
                            C3391r.m6924a(channel, fileInputStream);
                            return null;
                        } catch (Throwable th3) {
                            C3391r.m6924a(channel, fileInputStream);
                            throw th3;
                        }
                    }
                } catch (Throwable th4) {
                    th = th4;
                    channel = null;
                }
            } catch (Throwable th5) {
                th = th5;
                channel = null;
                fileInputStream = null;
            }
        }
        return null;
    }

    public static void saveArrayListToFile(ArrayList<HashMap<String, String>> arrayList, String str) {
        saveArrayListToFile(arrayList, str, false);
    }

    public static boolean checkAndCreateDir(String str) {
        File file = new File(str);
        try {
            if (file.exists()) {
                return file.isDirectory();
            }
            file.mkdirs();
            return file.exists() && file.isDirectory();
        } catch (Exception unused) {
            return false;
        }
    }

    @Deprecated
    public static long dateStrToLong(String str) {
        return new SimpleDateFormat(C37317b.f137893b).parse(str, new ParsePosition(0)).getTime();
    }

    @Deprecated
    public static long dateToLong(String str) {
        try {
            Date date = new Date(str);
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(date);
            return calendar.getTimeInMillis();
        } catch (Throwable th2) {
            FlyLog.getInstance().m7936w(th2);
            return 0L;
        }
    }

    @Deprecated
    public static Bundle decodeUrl(String str) {
        Bundle bundle = new Bundle();
        if (str != null) {
            for (String str2 : str.split("&")) {
                String[] strArrSplit = str2.split("=");
                if (strArrSplit.length < 2 || strArrSplit[1] == null) {
                    bundle.putString(URLDecoder.decode(strArrSplit[0]), "");
                } else {
                    bundle.putString(URLDecoder.decode(strArrSplit[0]), URLDecoder.decode(strArrSplit[1]));
                }
            }
        }
        return bundle;
    }

    public static void deleteFileAndFolder(File file) {
        if (file == null || !file.exists()) {
            return;
        }
        if (file.isFile()) {
            file.delete();
            return;
        }
        String[] list = file.list();
        if (list == null || list.length <= 0) {
            file.delete();
            return;
        }
        for (String str : list) {
            File file2 = new File(file, str);
            if (file2.isDirectory()) {
                deleteFileAndFolder(file2);
            } else {
                file2.delete();
            }
        }
        file.delete();
    }

    public static int dipToPx(Context context, int i11) {
        if (f6064a <= 0.0f) {
            f6064a = context.getResources().getDisplayMetrics().density;
        }
        return (int) ((i11 * f6064a) + 0.5f);
    }

    @Deprecated
    public static String encodeUrl(Bundle bundle) {
        if (bundle == null) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        boolean z11 = true;
        for (String str : bundle.keySet()) {
            Object obj = bundle.get(str);
            if (obj == null) {
                obj = "";
            }
            if (z11) {
                z11 = false;
            } else {
                sb2.append("&");
            }
            sb2.append(Data.urlEncode(str) + "=" + Data.urlEncode(String.valueOf(obj)));
        }
        return sb2.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> T forceCast(Object obj, T t11) {
        if (obj != 0) {
            try {
                if (obj instanceof Integer) {
                    return t11 instanceof Long ? (T) Long.valueOf(((Integer) obj).intValue()) : obj;
                }
                return obj;
            } catch (Throwable unused) {
            }
        }
        return t11;
    }

    public static int getAnimRes(Context context, String str) {
        return getResId(context, "anim", str);
    }

    public static int getBitmapRes(Context context, String str) {
        int resId = getResId(context, "drawable", str);
        return resId <= 0 ? getResId(context, "mipmap", str) : resId;
    }

    public static String getCachePath(Context context, String str) {
        String str2 = context.getFilesDir().getAbsolutePath() + C3313l.m6341a("001m") + "fvv" + C3313l.m6341a("007mdedigm");
        try {
            String sandboxPath = C3479DH.SyncMtd.getSandboxPath();
            if (sandboxPath != null) {
                str2 = sandboxPath + C3313l.m6341a("001m") + "fvv" + C3313l.m6341a("001m") + C3479DH.SyncMtd.getPackageName() + C3313l.m6341a("007mdedigm");
            }
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
        }
        if (!TextUtils.isEmpty(str)) {
            str2 = str2 + str + C3313l.m6341a("001m");
        }
        File file = new File(str2);
        if (!file.exists() || !file.isDirectory()) {
            file.mkdirs();
        }
        return str2;
    }

    public static String getCacheRoot(Context context, boolean z11) {
        String dataCache;
        if (z11) {
            dataCache = null;
        } else {
            try {
                dataCache = getDataCache(context);
            } catch (Throwable th2) {
                FlyLog.getInstance().m7936w(th2);
                return null;
            }
        }
        String sandboxPath = C3479DH.SyncMtd.getSandboxPath();
        if (sandboxPath != null) {
            dataCache = sandboxPath + C3313l.m6341a("001m") + "fvv";
        }
        if (TextUtils.isEmpty(dataCache)) {
            return null;
        }
        File file = new File(dataCache);
        if (file.exists() && file.isDirectory()) {
            return dataCache;
        }
        file.delete();
        file.mkdirs();
        return dataCache;
    }

    public static int getColorRes(Context context, String str) {
        return getResId(context, "color", str);
    }

    public static String getDataCache(Context context) {
        String str = context.getFilesDir().getAbsolutePath() + C3313l.m6341a("001m") + "fvv";
        File file = new File(str);
        if (file.exists() && file.isDirectory()) {
            return str;
        }
        file.delete();
        file.mkdirs();
        return str;
    }

    public static File getDataCacheFile(Context context, String str, boolean z11) {
        File file = new File(getDataCache(context), str);
        if (z11 && !file.exists()) {
            try {
                File parentFile = file.getParentFile();
                if (parentFile != null && !parentFile.exists()) {
                    parentFile.mkdirs();
                }
                file.createNewFile();
                return file;
            } catch (Throwable th2) {
                FlyLog.getInstance().m7920d(th2);
            }
        }
        return file;
    }

    public static float getDensity(Context context) {
        if (f6064a <= 0.0f) {
            f6064a = context.getResources().getDisplayMetrics().density;
        }
        return f6064a;
    }

    public static int getIdRes(Context context, String str) {
        return getResId(context, C3313l.m6341a("002Hejed"), str);
    }

    public static String getImageCachePath(Context context) {
        return getCachePath(context, "images");
    }

    public static int getLayoutRes(Context context, String str) {
        return getResId(context, C3313l.m6341a("006heSfdelehOj"), str);
    }

    @Deprecated
    public static synchronized Uri getMediaUri(Context context, String str, String str2) {
        Uri uri;
        final Object obj = new Object();
        f6066c = null;
        MediaScannerConnection.scanFile(context, new String[]{str}, new String[]{str2}, new MediaScannerConnection.OnScanCompletedListener() { // from class: cn.fly.tools.utils.ResHelper.1
            @Override // android.media.MediaScannerConnection.OnScanCompletedListener
            public void onScanCompleted(String str3, Uri uri2) {
                Uri unused = ResHelper.f6066c = uri2;
                synchronized (obj) {
                    obj.notifyAll();
                }
            }
        });
        try {
            if (f6066c == null) {
                synchronized (obj) {
                    obj.wait(10000L);
                }
            }
        } catch (Throwable unused) {
        }
        uri = f6066c;
        f6066c = null;
        return uri;
    }

    public static int getRawRes(Context context, String str) {
        return getResId(context, "raw", str);
    }

    public static int getResId(Context context, String str, String str2) {
        if (context == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return 0;
        }
        String packageName = context.getPackageName();
        if (TextUtils.isEmpty(packageName)) {
            return 0;
        }
        int identifier = context.getResources().getIdentifier(str2, str, packageName);
        if (identifier <= 0) {
            identifier = context.getResources().getIdentifier(str2.toLowerCase(), str, packageName);
        }
        if (identifier <= 0) {
            FlyLog.getInstance().m7935w("failed to parse " + str + " resource \"" + str2 + "\"");
        }
        return identifier;
    }

    public static double getScreenInch(Context context) {
        try {
            int screenWidth = getScreenWidth(context);
            int screenHeight = getScreenHeight(context);
            float[] densityXYDpi = getDensityXYDpi(context);
            if (densityXYDpi == null || densityXYDpi.length != 2) {
                return 0.0d;
            }
            double d11 = screenWidth / densityXYDpi[0];
            double d12 = screenHeight / densityXYDpi[1];
            return new BigDecimal(Math.sqrt((d11 * d11) + (d12 * d12))).setScale(1, 4).doubleValue();
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
            return 0.0d;
        }
    }

    public static int getStringArrayRes(Context context, String str) {
        return getResId(context, "array", str);
    }

    public static int getStringRes(Context context, String str) {
        return getResId(context, TypedValues.Custom.S_STRING, str);
    }

    public static int getStyleRes(Context context, String str) {
        return getResId(context, "style", str);
    }

    @Deprecated
    public static int parseInt(String str, int i11) throws Throwable {
        return Integer.parseInt(str, i11);
    }

    @Deprecated
    public static long parseLong(String str, int i11) throws Throwable {
        return Long.parseLong(str, i11);
    }

    @Deprecated
    public static Uri pathToContentUri(Context context, String str) {
        try {
            if (!C3479DH.SyncMtd.checkPermission(C3313l.m6341a("040ef*edekelejedemZkg[ekegejgjgjejel[f,emhkhjgegmeihjhhgdhjhkfhgegfeifmgdhihkgejehj"))) {
                return null;
            }
            ContentResolver contentResolver = context.getContentResolver();
            Uri uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
            Cursor cursorQuery = contentResolver.query(uri, new String[]{"_id"}, "_data=? ", new String[]{str}, null);
            if (cursorQuery == null || !cursorQuery.moveToFirst()) {
                if (!new File(str).exists()) {
                    return null;
                }
                ContentValues contentValues = new ContentValues();
                contentValues.put("_data", str);
                return context.getContentResolver().insert(uri, contentValues);
            }
            int i11 = cursorQuery.getInt(cursorQuery.getColumnIndex("_id"));
            return Uri.withAppendedPath(Uri.parse("content://media/external/images/media"), "" + i11);
        } catch (Throwable th2) {
            FlyLog.getInstance().m7936w(th2);
            return null;
        }
    }

    public static int pxToDip(Context context, int i11) {
        if (f6064a <= 0.0f) {
            f6064a = context.getResources().getDisplayMetrics().density;
        }
        return (int) ((i11 / f6064a) + 0.5f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v3 */
    public static ArrayList<HashMap<String, String>> readArrayListFromFile(String str, boolean z11) {
        GZIPInputStream gZIPInputStream;
        InputStreamReader inputStreamReader;
        Closeable closeable;
        ArrayList<HashMap<String, String>> arrayList;
        FileInputStream fileInputStream;
        BufferedReader bufferedReader;
        File dataCacheFile = getDataCacheFile(FlySDK.getContext(), str, false);
        if (dataCacheFile.exists() && dataCacheFile.length() > 0) {
            FileInputStream fileInputStream2 = null;
            try {
                arrayList = new ArrayList<>();
                fileInputStream = new FileInputStream(dataCacheFile);
                try {
                    gZIPInputStream = new GZIPInputStream(fileInputStream);
                } catch (Throwable th2) {
                    th = th2;
                    gZIPInputStream = null;
                    inputStreamReader = null;
                }
            } catch (Throwable th3) {
                th = th3;
                gZIPInputStream = null;
                inputStreamReader = null;
                closeable = null;
            }
            try {
                inputStreamReader = new InputStreamReader(gZIPInputStream, "utf-8");
                try {
                    bufferedReader = new BufferedReader(inputStreamReader);
                } catch (Throwable th4) {
                    th = th4;
                    bufferedReader = 0;
                }
                try {
                    String line = bufferedReader.readLine();
                    while (line != null) {
                        if (z11) {
                            line = new String(Base64.decode(line, 2), "utf-8");
                        }
                        arrayList.add(HashonHelper.fromJson(line));
                        line = bufferedReader.readLine();
                    }
                    C3391r.m6924a(bufferedReader, inputStreamReader, gZIPInputStream, fileInputStream);
                    return arrayList;
                } catch (Throwable th5) {
                    th = th5;
                    fileInputStream2 = fileInputStream;
                    closeable = bufferedReader;
                    try {
                        FlyLog.getInstance().m7920d(th);
                        C3391r.m6924a(closeable, inputStreamReader, gZIPInputStream, fileInputStream2);
                        return new ArrayList<>();
                    } catch (Throwable th6) {
                        C3391r.m6924a(closeable, inputStreamReader, gZIPInputStream, fileInputStream2);
                        throw th6;
                    }
                }
            } catch (Throwable th7) {
                th = th7;
                inputStreamReader = null;
                bufferedReader = inputStreamReader;
                fileInputStream2 = fileInputStream;
                closeable = bufferedReader;
                FlyLog.getInstance().m7920d(th);
                C3391r.m6924a(closeable, inputStreamReader, gZIPInputStream, fileInputStream2);
                return new ArrayList<>();
            }
        }
        return new ArrayList<>();
    }

    public static void saveArrayListToFile(ArrayList<HashMap<String, String>> arrayList, String str, boolean z11) {
        GZIPOutputStream gZIPOutputStream;
        OutputStreamWriter outputStreamWriter;
        Closeable closeable = null;
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(getDataCacheFile(FlySDK.getContext(), str, true));
            try {
                gZIPOutputStream = new GZIPOutputStream(fileOutputStream);
                try {
                    outputStreamWriter = new OutputStreamWriter(gZIPOutputStream, "utf-8");
                    try {
                        Iterator<HashMap<String, String>> it = arrayList.iterator();
                        while (it.hasNext()) {
                            String strFromHashMap = HashonHelper.fromHashMap(it.next());
                            if (z11) {
                                strFromHashMap = new String(Base64.encode(strFromHashMap.getBytes("utf-8"), 2), "utf-8");
                            }
                            outputStreamWriter.append((CharSequence) strFromHashMap).append('\n');
                        }
                        C3391r.m6924a(outputStreamWriter, gZIPOutputStream, fileOutputStream);
                    } catch (Throwable th2) {
                        th = th2;
                        closeable = fileOutputStream;
                        try {
                            FlyLog.getInstance().m7920d(th);
                            C3391r.m6924a(outputStreamWriter, gZIPOutputStream, closeable);
                        } catch (Throwable th3) {
                            C3391r.m6924a(outputStreamWriter, gZIPOutputStream, closeable);
                            throw th3;
                        }
                    }
                } catch (Throwable th4) {
                    th = th4;
                    outputStreamWriter = null;
                }
            } catch (Throwable th5) {
                th = th5;
                gZIPOutputStream = null;
                outputStreamWriter = null;
            }
        } catch (Throwable th6) {
            th = th6;
            gZIPOutputStream = null;
            outputStreamWriter = null;
        }
    }

    @Deprecated
    public static long strToDate(String str) {
        return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(str, new ParsePosition(0)).getTime();
    }

    @Deprecated
    public static Bundle urlToBundle(String str) {
        String str2;
        int iIndexOf = str.indexOf(HttpConstant.SCHEME_SPLIT);
        if (iIndexOf >= 0) {
            str2 = C3313l.m6341a("007ijjklmm") + str.substring(iIndexOf + 1);
        } else {
            str2 = C3313l.m6341a("007ijjklmm") + str;
        }
        try {
            URL url = new URL(str2);
            Bundle bundleDecodeUrl = decodeUrl(url.getQuery());
            bundleDecodeUrl.putAll(decodeUrl(url.getRef()));
            return bundleDecodeUrl;
        } catch (Throwable th2) {
            FlyLog.getInstance().m7936w(th2);
            return new Bundle();
        }
    }

    @Deprecated
    public static Uri videoPathToContentUri(Context context, String str) {
        try {
            if (!C3479DH.SyncMtd.checkPermission(C3313l.m6341a("040efAedekelejedem)kgQekegejgjgjejel.f+emhkhjgegmeihjhhgdhjhkfhgegfeifmgdhihkgejehj"))) {
                return null;
            }
            ContentResolver contentResolver = context.getContentResolver();
            Uri uri = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
            Cursor cursorQuery = contentResolver.query(uri, new String[]{"_id"}, "_data=? ", new String[]{str}, null);
            if (cursorQuery == null || !cursorQuery.moveToFirst()) {
                if (!new File(str).exists()) {
                    return null;
                }
                ContentValues contentValues = new ContentValues();
                contentValues.put("_data", str);
                return context.getContentResolver().insert(uri, contentValues);
            }
            int i11 = cursorQuery.getInt(cursorQuery.getColumnIndex("_id"));
            return Uri.withAppendedPath(Uri.parse("content://media/external/video/media"), "" + i11);
        } catch (Throwable th2) {
            FlyLog.getInstance().m7936w(th2);
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void writeToFileNoCompress(File file, byte[] bArr) throws IOException {
        FileChannel fileChannel;
        FileOutputStream fileOutputStream;
        if (file == null || bArr == null) {
            return;
        }
        if (!file.exists()) {
            if (!file.getParentFile().exists()) {
                file.getParentFile().mkdirs();
            }
            try {
                file.createNewFile();
            } catch (IOException e11) {
                FlyLog.getInstance().m7920d(e11);
            }
        }
        if (file.exists()) {
            FileChannel channel = null;
            try {
                fileOutputStream = new FileOutputStream(file);
            } catch (Throwable th2) {
                th = th2;
                fileChannel = null;
            }
            try {
                channel = fileOutputStream.getChannel();
                channel.write(ByteBuffer.wrap(bArr));
                channel.force(true);
                C3391r.m6924a(channel, fileOutputStream);
            } catch (Throwable th3) {
                th = th3;
                fileChannel = channel;
                channel = fileOutputStream;
                try {
                    FlyLog.getInstance().m7920d(th);
                    C3391r.m6924a(fileChannel, channel);
                } catch (Throwable th4) {
                    C3391r.m6924a(fileChannel, channel);
                    throw th4;
                }
            }
        }
    }

    public static void closeIOs(Closeable... closeableArr) {
        C3391r.m6924a(closeableArr);
    }

    public static File getCacheRootFile(Context context, String str) {
        try {
            String cacheRoot = getCacheRoot(context);
            if (cacheRoot != null) {
                File file = new File(cacheRoot, str);
                if (file.getParentFile().exists() && file.getParentFile().isDirectory()) {
                    return file;
                }
                file.getParentFile().delete();
                file.getParentFile().mkdirs();
                return file;
            }
            return null;
        } catch (Throwable th2) {
            FlyLog.getInstance().m7936w(th2);
            return null;
        }
    }

    public static long getCaliSysTime() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (C3327c.f4847b != 0 && C3327c.f4848c != 0) {
            return C3327c.f4847b + (SystemClock.elapsedRealtime() - C3327c.f4848c);
        }
        return jCurrentTimeMillis;
    }

    public static int getDensityDpi(Context context) {
        return context.getResources().getDisplayMetrics().densityDpi;
    }

    public static float[] getDensityXYDpi(Context context) {
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        return new float[]{displayMetrics.xdpi, displayMetrics.ydpi};
    }

    public static long getFLT() {
        return C3399z.m6986a().m6996d();
    }

    public static int getScreenHeight(Context context) {
        return getScreenSize(context)[1];
    }

    public static int getScreenPpi(Context context) {
        try {
            int screenWidth = getScreenWidth(context);
            int screenHeight = getScreenHeight(context);
            return (int) Math.round(Math.sqrt((screenWidth * screenWidth) + (screenHeight * screenHeight)) / getScreenInch(context));
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
            return 0;
        }
    }

    public static int getScreenWidth(Context context) {
        return getScreenSize(context)[0];
    }

    public static Object readObjectFromFile(String str) {
        File file;
        GZIPInputStream gZIPInputStream;
        FileInputStream fileInputStream;
        ObjectInputStream objectInputStream;
        if (!TextUtils.isEmpty(str)) {
            try {
                file = new File(str);
            } catch (Throwable th2) {
                FlyLog.getInstance().m7920d(th2);
            }
            if (!file.exists()) {
                file = null;
            }
            if (file != null) {
                try {
                    fileInputStream = new FileInputStream(file);
                    try {
                        gZIPInputStream = new GZIPInputStream(fileInputStream);
                        try {
                            objectInputStream = new ObjectInputStream(gZIPInputStream);
                            try {
                                Object object = objectInputStream.readObject();
                                objectInputStream.close();
                                C3391r.m6924a(objectInputStream, gZIPInputStream, fileInputStream);
                                return object;
                            } catch (Throwable th3) {
                                th = th3;
                                try {
                                    FlyLog.getInstance().m7920d(th);
                                    C3391r.m6924a(objectInputStream, gZIPInputStream, fileInputStream);
                                    return null;
                                } catch (Throwable th4) {
                                    C3391r.m6924a(objectInputStream, gZIPInputStream, fileInputStream);
                                    throw th4;
                                }
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            objectInputStream = null;
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        gZIPInputStream = null;
                        objectInputStream = null;
                    }
                } catch (Throwable th7) {
                    th = th7;
                    gZIPInputStream = null;
                    fileInputStream = null;
                    objectInputStream = null;
                }
            }
        }
        return null;
    }

    public static boolean saveObjectToFile(String str, Object obj) {
        File file;
        GZIPOutputStream gZIPOutputStream;
        ObjectOutputStream objectOutputStream;
        if (!TextUtils.isEmpty(str)) {
            FileOutputStream fileOutputStream = null;
            try {
                file = new File(str);
                if (file.exists()) {
                    file.delete();
                }
            } catch (Throwable th2) {
                FlyLog.getInstance().m7920d(th2);
                file = null;
            }
            if (obj == null) {
                return true;
            }
            if (!file.getParentFile().exists() || !file.getParentFile().isDirectory()) {
                file.getParentFile().delete();
                file.getParentFile().mkdirs();
            }
            file.createNewFile();
            if (file != null) {
                try {
                    FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                    try {
                        gZIPOutputStream = new GZIPOutputStream(fileOutputStream2);
                        try {
                            objectOutputStream = new ObjectOutputStream(gZIPOutputStream);
                            try {
                                objectOutputStream.writeObject(obj);
                                objectOutputStream.flush();
                                objectOutputStream.close();
                                C3391r.m6924a(objectOutputStream, gZIPOutputStream, fileOutputStream2);
                                return true;
                            } catch (Throwable th3) {
                                th = th3;
                                fileOutputStream = fileOutputStream2;
                                try {
                                    FlyLog.getInstance().m7920d(th);
                                    C3391r.m6924a(objectOutputStream, gZIPOutputStream, fileOutputStream);
                                    return false;
                                } catch (Throwable th4) {
                                    C3391r.m6924a(objectOutputStream, gZIPOutputStream, fileOutputStream);
                                    throw th4;
                                }
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            objectOutputStream = null;
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        gZIPOutputStream = null;
                        objectOutputStream = null;
                    }
                } catch (Throwable th7) {
                    th = th7;
                    gZIPOutputStream = null;
                    objectOutputStream = null;
                }
            }
        }
        return false;
    }

    @Deprecated
    public static long getFileSize(File file) throws Throwable {
        if (!file.exists()) {
            return 0L;
        }
        if (file.isDirectory()) {
            int fileSize = 0;
            for (String str : file.list()) {
                fileSize = (int) (fileSize + getFileSize(new File(file, str)));
            }
            return fileSize;
        }
        return file.length();
    }

    public static int designToDevice(Context context, float f11, int i11) {
        if (f6064a <= 0.0f) {
            f6064a = context.getResources().getDisplayMetrics().density;
        }
        return (int) (((i11 * f6064a) / f11) + 0.5f);
    }

    public static void copyFile(FileInputStream fileInputStream, FileOutputStream fileOutputStream) throws Throwable {
        byte[] bArr = new byte[65536];
        int i11 = fileInputStream.read(bArr);
        while (i11 > 0) {
            fileOutputStream.write(bArr, 0, i11);
            i11 = fileInputStream.read(bArr);
        }
        fileInputStream.close();
        fileOutputStream.close();
    }
}
