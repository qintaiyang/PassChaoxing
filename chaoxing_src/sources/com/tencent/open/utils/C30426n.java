package com.tencent.open.utils;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.ComponentName;
import android.content.ContentUris;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.res.AssetManager;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.util.Base64;
import android.util.DisplayMetrics;
import androidx.core.content.FileProvider;
import com.bumptech.glide.manager.C5552f;
import com.tencent.connect.common.Constants;
import com.tencent.open.log.SLog;
import com.tencent.tauth.IUiListener;
import com.tencent.tauth.Tencent;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import p774n2.C37850f;
import p951t.C40111a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.tencent.open.utils.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30426n {

    /* renamed from: a */
    private static String f115828a = "";

    /* renamed from: b */
    private static String f115829b = "";

    /* renamed from: c */
    private static String f115830c = "";

    /* renamed from: d */
    private static String f115831d = "";

    /* renamed from: e */
    private static int f115832e = -1;

    /* renamed from: f */
    private static String f115833f = "0123456789ABCDEF";

    /* renamed from: a */
    private static char m123268a(int i11) {
        int i12 = i11 & 15;
        return (char) (i12 < 10 ? i12 + 48 : i12 + 87);
    }

    /* renamed from: b */
    public static Bundle m123293b(String str) {
        try {
            URL url = new URL(str.replace("auth://", "http://"));
            Bundle bundleM123273a = m123273a(url.getQuery());
            bundleM123273a.putAll(m123273a(url.getRef()));
            return bundleM123273a;
        } catch (MalformedURLException unused) {
            return new Bundle();
        }
    }

    /* renamed from: c */
    public static JSONObject m123301c(String str) {
        try {
            URL url = new URL(str.replace("auth://", "http://"));
            JSONObject jSONObjectM123284a = m123284a((JSONObject) null, url.getQuery());
            m123284a(jSONObjectM123284a, url.getRef());
            return jSONObjectM123284a;
        } catch (MalformedURLException unused) {
            return new JSONObject();
        }
    }

    /* renamed from: d */
    public static JSONObject m123304d(String str) throws JSONException {
        if (str.equals("false")) {
            str = "{value : false}";
        }
        if (str.equals(C40111a.f146200j)) {
            str = "{value : true}";
        }
        if (str.contains("allback(")) {
            str = str.replaceFirst("[\\s\\S]*allback\\(([\\s\\S]*)\\);[^\\)]*\\z", "$1").trim();
        }
        if (str.contains("online[0]=")) {
            str = "{online:" + str.charAt(str.length() - 2) + C37850f.f139769d;
        }
        return new JSONObject(str);
    }

    /* renamed from: e */
    public static boolean m123308e(String str) {
        return str == null || str.length() == 0;
    }

    /* renamed from: f */
    public static String m123309f(String str) {
        try {
            return URLEncoder.encode(str, "UTF-8");
        } catch (UnsupportedEncodingException e11) {
            SLog.m123117e("openSDK_LOG.Util", "urlEncode: UnsupportedEncodingException", e11);
            return "";
        }
    }

    /* renamed from: g */
    private static boolean m123313g(Context context) throws PackageManager.NameNotFoundException, NoSuchAlgorithmException {
        Signature[] signatureArr;
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo("com.tencent.mtt", 64);
            String str = packageInfo.versionName;
            if (C30424l.m123237a(str, "4.3") >= 0 && !str.startsWith("4.4") && (signatureArr = packageInfo.signatures) != null) {
                try {
                    MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                    messageDigest.update(signatureArr[0].toByteArray());
                    String strM123283a = m123283a(messageDigest.digest());
                    messageDigest.reset();
                    if (strM123283a.equals("d8391a394d4a179e6fe7bdb8a301258b")) {
                        return true;
                    }
                } catch (NoSuchAlgorithmException e11) {
                    SLog.m123116e("openSDK_LOG.Util", "isQQBrowerAvailable has exception: " + e11.getMessage());
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    /* renamed from: h */
    public static final boolean m123316h(String str) {
        if (str == null) {
            return false;
        }
        return str.startsWith("http://") || str.startsWith("https://");
    }

    /* renamed from: i */
    public static boolean m123318i(String str) {
        return str != null && new File(str).exists();
    }

    /* renamed from: k */
    public static String m123320k(String str) {
        return m123279a(str, 2);
    }

    /* renamed from: a */
    public static Bundle m123273a(String str) {
        Bundle bundle = new Bundle();
        if (str != null) {
            try {
                for (String str2 : str.split("&")) {
                    String[] strArrM123292a = m123292a(str2, "=");
                    if (strArrM123292a.length == 2) {
                        bundle.putString(URLDecoder.decode(strArrM123292a[0]), URLDecoder.decode(strArrM123292a[1]));
                    }
                }
            } catch (Exception unused) {
                return null;
            }
        }
        return bundle;
    }

    /* renamed from: e */
    public static String m123306e(Context context, String str) throws PackageManager.NameNotFoundException {
        if (context == null) {
            return "";
        }
        String strM123303d = m123303d(context, str);
        f115830c = strM123303d;
        return strM123303d;
    }

    /* renamed from: h */
    public static File m123315h(Context context, String str) {
        File[] externalFilesDirs;
        if (context == null) {
            return null;
        }
        try {
            externalFilesDirs = context.getExternalFilesDirs(str);
        } catch (Throwable th2) {
            SLog.m123117e("openSDK_LOG.Util", "getExternalFilesDirs exception", th2);
            externalFilesDirs = null;
        }
        if (externalFilesDirs == null || externalFilesDirs.length <= 0) {
            return null;
        }
        return externalFilesDirs[0];
    }

    /* renamed from: j */
    public static byte[] m123319j(String str) {
        try {
            return str.getBytes("UTF-8");
        } catch (UnsupportedEncodingException e11) {
            SLog.m123117e("openSDK_LOG.Util", "getBytesUTF8: UnsupportedEncodingException", e11);
            return new byte[0];
        }
    }

    /* renamed from: l */
    public static File m123321l(String str) throws IOException {
        File file = new File(str);
        if (!file.exists()) {
            if (file.getParentFile() != null && !file.getParentFile().exists()) {
                if (file.getParentFile().mkdirs()) {
                    file.createNewFile();
                    return file;
                }
                SLog.m123114d("openSDK_LOG.Util", "createFile failed" + str);
                return file;
            }
            file.createNewFile();
        }
        return file;
    }

    /* renamed from: i */
    private static boolean m123317i(Context context, String str) {
        if (Build.VERSION.SDK_INT < 23) {
            return false;
        }
        try {
            return context.checkSelfPermission(str) != 0;
        } catch (Exception e11) {
            SLog.m123117e("openSDK_LOG.Util", "checkSelfPermission exception", e11);
            return false;
        }
    }

    /* renamed from: m */
    public static boolean m123322m(String str) {
        String strM123294b = m123294b();
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(strM123294b) && str.contains(strM123294b)) {
            return true;
        }
        return false;
    }

    /* renamed from: e */
    public static boolean m123307e(Context context) {
        return C30424l.m123254c(context, "8.1.8") >= 0;
    }

    /* renamed from: f */
    public static boolean m123311f(Context context, String str) {
        boolean z11 = !m123302c(context) || C30424l.m123243a(context, Constants.PACKAGE_QQ_PAD) == null;
        if (z11 && C30424l.m123243a(context, Constants.PACKAGE_TIM) != null) {
            z11 = false;
        }
        return z11 ? C30424l.m123254c(context, str) < 0 : z11;
    }

    /* renamed from: b */
    public static boolean m123297b(Context context) {
        ConnectivityManager connectivityManager;
        if (context == null || m123317i(context, C5552f.f16373b)) {
            return true;
        }
        NetworkInfo[] allNetworkInfo = null;
        try {
            connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        } catch (Throwable th2) {
            SLog.m123117e("openSDK_LOG.Util", "Util.isNetWorkAvailable getConnectivity has exception", th2);
            connectivityManager = null;
        }
        if (connectivityManager == null) {
            return true;
        }
        try {
            allNetworkInfo = connectivityManager.getAllNetworkInfo();
        } catch (Exception e11) {
            SLog.m123117e("openSDK_LOG.Util", "Util.isNetWorkAvailable has exception: ", e11);
        }
        if (allNetworkInfo != null && allNetworkInfo.length != 0) {
            for (NetworkInfo networkInfo : allNetworkInfo) {
                if (networkInfo.isConnectedOrConnecting()) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: c */
    public static String m123300c(Context context, String str) throws PackageManager.NameNotFoundException {
        if (context == null) {
            return "";
        }
        m123296b(context, str);
        return f115829b;
    }

    /* renamed from: f */
    public static boolean m123310f(Context context) {
        return C30424l.m123254c(context, "5.9.5") >= 0;
    }

    /* renamed from: a */
    public static String[] m123292a(String str, String str2) {
        int iIndexOf = str.indexOf(str2);
        if (iIndexOf == -1) {
            return new String[]{str};
        }
        return new String[]{str.substring(0, iIndexOf), str.substring(iIndexOf + str2.length())};
    }

    /* renamed from: c */
    public static boolean m123302c(Context context) {
        double dSqrt;
        try {
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            dSqrt = Math.sqrt(Math.pow(displayMetrics.widthPixels / displayMetrics.xdpi, 2.0d) + Math.pow(displayMetrics.heightPixels / displayMetrics.ydpi, 2.0d));
        } catch (Throwable unused) {
            dSqrt = 0.0d;
        }
        return dSqrt > 6.5d;
    }

    /* renamed from: d */
    public static String m123303d(Context context, String str) throws PackageManager.NameNotFoundException {
        if (context == null) {
            return "";
        }
        m123296b(context, str);
        return f115828a;
    }

    /* renamed from: a */
    public static JSONObject m123284a(JSONObject jSONObject, String str) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        if (str != null) {
            for (String str2 : str.split("&")) {
                String[] strArrSplit = str2.split("=");
                if (strArrSplit.length == 2) {
                    try {
                        strArrSplit[0] = URLDecoder.decode(strArrSplit[0]);
                        strArrSplit[1] = URLDecoder.decode(strArrSplit[1]);
                    } catch (Exception unused) {
                    }
                    try {
                        jSONObject.put(strArrSplit[0], strArrSplit[1]);
                    } catch (JSONException e11) {
                        SLog.m123116e("openSDK_LOG.Util", "decodeUrlToJson has exception: " + e11.getMessage());
                    }
                }
            }
        }
        return jSONObject;
    }

    /* renamed from: g */
    public static String m123312g(String str) throws NoSuchAlgorithmException {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(m123319j(str));
            byte[] bArrDigest = messageDigest.digest();
            if (bArrDigest == null) {
                return str;
            }
            StringBuilder sb2 = new StringBuilder();
            for (byte b11 : bArrDigest) {
                sb2.append(m123268a(b11 >>> 4));
                sb2.append(m123268a(b11));
            }
            return sb2.toString();
        } catch (NoSuchAlgorithmException e11) {
            SLog.m123116e("openSDK_LOG.Util", "encrypt has exception: " + e11.getMessage());
            return str;
        }
    }

    /* renamed from: d */
    public static boolean m123305d(Context context) {
        return C30424l.m123254c(context, "8.1.5") >= 0;
    }

    /* renamed from: b */
    public static void m123296b(Context context, String str) throws PackageManager.NameNotFoundException {
        if (context == null) {
            return;
        }
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(str, 0);
            String str2 = packageInfo.versionName;
            f115829b = str2;
            f115828a = str2.substring(0, str2.lastIndexOf(46));
            String str3 = f115829b;
            f115831d = str3.substring(str3.lastIndexOf(46) + 1, f115829b.length());
            f115832e = packageInfo.versionCode;
        } catch (PackageManager.NameNotFoundException e11) {
            SLog.m123116e("openSDK_LOG.Util", "getPackageInfo has exception: " + e11.getMessage());
        } catch (Exception e12) {
            SLog.m123116e("openSDK_LOG.Util", "getPackageInfo has exception: " + e12.getMessage());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x01e9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0206 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0224 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:150:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0074 A[Catch: all -> 0x00b3, Exception -> 0x00ba, TRY_LEAVE, TryCatch #20 {Exception -> 0x00ba, all -> 0x00b3, blocks: (B:22:0x006b, B:24:0x0074, B:39:0x00c0, B:41:0x00c6, B:42:0x00c9, B:44:0x00d8, B:45:0x00db), top: B:148:0x006b }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00c0 A[Catch: all -> 0x00b3, Exception -> 0x00ba, TRY_ENTER, TryCatch #20 {Exception -> 0x00ba, all -> 0x00b3, blocks: (B:22:0x006b, B:24:0x0074, B:39:0x00c0, B:41:0x00c6, B:42:0x00c9, B:44:0x00d8, B:45:0x00db), top: B:148:0x006b }] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m123299c(Context context, Uri uri) throws Throwable {
        Uri uri2;
        Cursor cursorQuery;
        Throwable th2;
        FileOutputStream fileOutputStream;
        ParcelFileDescriptor parcelFileDescriptor;
        Exception exc;
        FileInputStream fileInputStream;
        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor;
        File fileM123315h;
        FileInputStream fileInputStream2 = null;
        try {
            uri2 = uri;
            try {
                cursorQuery = context.getContentResolver().query(uri2, new String[]{"_data"}, null, null, null);
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            return cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data"));
                        }
                    } catch (Exception e11) {
                        e = e11;
                        SLog.m123116e("openSDK_LOG.Util", "queryAbsolutePath error : " + e.getMessage());
                        if (cursorQuery != null) {
                        }
                        try {
                            parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(uri2, "r");
                            try {
                                fileInputStream = new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                            } catch (Exception e12) {
                                exc = e12;
                                parcelFileDescriptor = parcelFileDescriptorOpenFileDescriptor;
                                fileOutputStream = null;
                                fileInputStream = null;
                            } catch (Throwable th3) {
                                th2 = th3;
                                parcelFileDescriptor = parcelFileDescriptorOpenFileDescriptor;
                                fileOutputStream = null;
                            }
                        } catch (Exception e13) {
                            exc = e13;
                            fileOutputStream = null;
                            parcelFileDescriptor = null;
                            fileInputStream = null;
                        } catch (Throwable th4) {
                            th2 = th4;
                            fileOutputStream = null;
                            parcelFileDescriptor = null;
                        }
                        try {
                            fileM123315h = m123315h(context, "Images");
                            if (fileM123315h != null) {
                            }
                        } catch (Exception e14) {
                            exc = e14;
                            parcelFileDescriptor = parcelFileDescriptorOpenFileDescriptor;
                            fileOutputStream = null;
                        } catch (Throwable th5) {
                            th2 = th5;
                            parcelFileDescriptor = parcelFileDescriptorOpenFileDescriptor;
                            fileOutputStream = null;
                            fileInputStream2 = fileInputStream;
                            if (fileInputStream2 != null) {
                            }
                            if (fileOutputStream != null) {
                            }
                            if (parcelFileDescriptor != null) {
                            }
                        }
                    }
                }
                return null;
            } catch (Exception e15) {
                e = e15;
                cursorQuery = null;
                SLog.m123116e("openSDK_LOG.Util", "queryAbsolutePath error : " + e.getMessage());
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(uri2, "r");
                fileInputStream = new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                fileM123315h = m123315h(context, "Images");
                if (fileM123315h != null) {
                    SLog.m123116e("openSDK_LOG.Util", "getExternalFilesDir return null");
                    try {
                        fileInputStream.close();
                    } catch (IOException e16) {
                        SLog.m123116e("openSDK_LOG.Util", "close fileIuputStream error" + e16.getMessage());
                    }
                    try {
                        parcelFileDescriptorOpenFileDescriptor.close();
                    } catch (IOException e17) {
                        SLog.m123116e("openSDK_LOG.Util", "close ParcelFileDescriptor error" + e17.getMessage());
                    }
                    return null;
                }
                if (!fileM123315h.exists()) {
                    fileM123315h.mkdirs();
                }
                File file = new File(fileM123315h, uri2.getLastPathSegment());
                if (!file.exists()) {
                    file.createNewFile();
                }
                FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                try {
                    byte[] bArr = new byte[2048];
                    while (true) {
                        int i11 = fileInputStream.read(bArr);
                        if (i11 == -1) {
                            break;
                        }
                        fileOutputStream2.write(bArr, 0, i11);
                    }
                    fileOutputStream2.flush();
                    String absolutePath = file.getAbsolutePath();
                    try {
                        fileInputStream.close();
                    } catch (IOException e18) {
                        SLog.m123116e("openSDK_LOG.Util", "close fileIuputStream error" + e18.getMessage());
                    }
                    try {
                        fileOutputStream2.close();
                    } catch (IOException e19) {
                        SLog.m123116e("openSDK_LOG.Util", "close fileOutputStream error" + e19.getMessage());
                    }
                    try {
                        parcelFileDescriptorOpenFileDescriptor.close();
                    } catch (IOException e21) {
                        SLog.m123116e("openSDK_LOG.Util", "close ParcelFileDescriptor error" + e21.getMessage());
                    }
                    return absolutePath;
                } catch (Exception e22) {
                    parcelFileDescriptor = parcelFileDescriptorOpenFileDescriptor;
                    fileOutputStream = fileOutputStream2;
                    exc = e22;
                    try {
                        SLog.m123116e("openSDK_LOG.Util", "copy file from uri error : " + exc.getMessage());
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (IOException e23) {
                                SLog.m123116e("openSDK_LOG.Util", "close fileIuputStream error" + e23.getMessage());
                            }
                        }
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException e24) {
                                SLog.m123116e("openSDK_LOG.Util", "close fileOutputStream error" + e24.getMessage());
                            }
                        }
                        if (parcelFileDescriptor != null) {
                            try {
                                parcelFileDescriptor.close();
                            } catch (IOException e25) {
                                SLog.m123116e("openSDK_LOG.Util", "close ParcelFileDescriptor error" + e25.getMessage());
                            }
                        }
                        return null;
                    } catch (Throwable th6) {
                        th2 = th6;
                        fileInputStream2 = fileInputStream;
                        if (fileInputStream2 != null) {
                            try {
                                fileInputStream2.close();
                            } catch (IOException e26) {
                                SLog.m123116e("openSDK_LOG.Util", "close fileIuputStream error" + e26.getMessage());
                            }
                        }
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException e27) {
                                SLog.m123116e("openSDK_LOG.Util", "close fileOutputStream error" + e27.getMessage());
                            }
                        }
                        if (parcelFileDescriptor != null) {
                            try {
                                parcelFileDescriptor.close();
                                throw th2;
                            } catch (IOException e28) {
                                SLog.m123116e("openSDK_LOG.Util", "close ParcelFileDescriptor error" + e28.getMessage());
                                throw th2;
                            }
                        }
                        throw th2;
                    }
                } catch (Throwable th7) {
                    parcelFileDescriptor = parcelFileDescriptorOpenFileDescriptor;
                    fileInputStream2 = fileInputStream;
                    fileOutputStream = fileOutputStream2;
                    th2 = th7;
                    if (fileInputStream2 != null) {
                    }
                    if (fileOutputStream != null) {
                    }
                    if (parcelFileDescriptor != null) {
                    }
                }
            }
        } catch (Exception e29) {
            e = e29;
            uri2 = uri;
        }
    }

    /* renamed from: a */
    public static boolean m123287a(Context context, String str) {
        boolean zM123313g;
        try {
            zM123313g = m123313g(context);
        } catch (Exception unused) {
            zM123313g = false;
        }
        try {
            if (zM123313g) {
                m123285a(context, "com.tencent.mtt", "com.tencent.mtt.MainActivity", str);
            } else {
                m123285a(context, "com.android.browser", "com.android.browser.BrowserActivity", str);
            }
            return true;
        } catch (Exception unused2) {
            if (zM123313g) {
                try {
                    try {
                        try {
                            m123285a(context, "com.android.browser", "com.android.browser.BrowserActivity", str);
                            return true;
                        } catch (Exception unused3) {
                            m123285a(context, "com.google.android.browser", "com.android.browser.BrowserActivity", str);
                            return true;
                        }
                    } catch (Exception unused4) {
                        return false;
                    }
                } catch (Exception unused5) {
                    m123285a(context, "com.android.chrome", "com.google.android.apps.chrome.Main", str);
                    return true;
                }
            }
            try {
                try {
                    m123285a(context, "com.google.android.browser", "com.android.browser.BrowserActivity", str);
                    return true;
                } catch (Exception unused6) {
                    return false;
                }
            } catch (Exception unused7) {
                m123285a(context, "com.android.chrome", "com.google.android.apps.chrome.Main", str);
                return true;
            }
        }
    }

    /* renamed from: g */
    public static boolean m123314g(Context context, String str) {
        boolean z11 = !m123302c(context) || C30424l.m123243a(context, Constants.PACKAGE_QQ_PAD) == null;
        return z11 ? C30424l.m123254c(context, str) < 0 : z11;
    }

    @SuppressLint({"NewApi"})
    /* renamed from: b */
    public static String m123295b(Context context, Uri uri) {
        Uri uri2;
        if (uri == null) {
            return null;
        }
        if (DocumentsContract.isDocumentUri(context, uri)) {
            String authority = uri.getAuthority();
            if ("com.android.externalstorage.documents".equals(authority)) {
                String[] strArrSplit = DocumentsContract.getDocumentId(uri).split(com.xiaomi.mipush.sdk.Constants.COLON_SEPARATOR);
                String str = strArrSplit[0];
                if ("primary".equals(str)) {
                    return Environment.getExternalStorageDirectory().getAbsolutePath().concat("/").concat(strArrSplit[1]);
                }
                return "/storage/".concat(str).concat("/").concat(strArrSplit[1]);
            }
            if ("com.android.providers.downloads.documents".equals(authority)) {
                String documentId = DocumentsContract.getDocumentId(uri);
                if (documentId.startsWith("raw:")) {
                    return documentId.replaceFirst("raw:", "");
                }
                return m123299c(context, ContentUris.withAppendedId(Uri.parse("content://downloads/public_downloads"), Long.parseLong(documentId)));
            }
            if ("com.android.providers.media.documents".equals(authority)) {
                String[] strArrSplit2 = DocumentsContract.getDocumentId(uri).split(com.xiaomi.mipush.sdk.Constants.COLON_SEPARATOR);
                String str2 = strArrSplit2[0];
                if ("image".equals(str2)) {
                    uri2 = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                } else if ("video".equals(str2)) {
                    uri2 = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
                } else if ("audio".equals(str2)) {
                    uri2 = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
                }
                return m123299c(context, ContentUris.withAppendedId(uri2, Long.parseLong(strArrSplit2[1])));
            }
            return null;
        }
        String scheme = uri.getScheme();
        if ("content".equals(scheme)) {
            return m123299c(context, uri);
        }
        if ("file".equals(scheme)) {
            return uri.getPath();
        }
        return null;
    }

    /* renamed from: a */
    private static void m123285a(Context context, String str, String str2, String str3) {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(str, str2));
        intent.setAction("android.intent.action.VIEW");
        intent.addFlags(1073741824);
        intent.addFlags(268435456);
        intent.setData(Uri.parse(str3));
        context.startActivity(intent);
    }

    /* renamed from: a */
    public static boolean m123286a() {
        return (Environment.getExternalStorageState().equals("mounted") ? Environment.getExternalStorageDirectory() : null) != null;
    }

    /* renamed from: a */
    public static String m123283a(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder(bArr.length * 2);
        for (byte b11 : bArr) {
            String string = Integer.toString(b11 & 255, 16);
            if (string.length() == 1) {
                string = "0" + string;
            }
            sb2.append(string);
        }
        return sb2.toString();
    }

    /* renamed from: a */
    public static final String m123278a(Context context) {
        CharSequence applicationLabel;
        if (context == null || (applicationLabel = context.getPackageManager().getApplicationLabel(context.getApplicationInfo())) == null) {
            return null;
        }
        return applicationLabel.toString();
    }

    /* renamed from: a */
    public static final String m123280a(String str, int i11, String str2, String str3) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        if (TextUtils.isEmpty(str2)) {
            str2 = "UTF-8";
        }
        try {
            if (str.getBytes(str2).length > i11) {
                int i12 = 0;
                int length = 0;
                while (i12 < str.length()) {
                    int i13 = i12 + 1;
                    length += str.substring(i12, i13).getBytes(str2).length;
                    if (length > i11) {
                        String strSubstring = str.substring(0, i12);
                        if (TextUtils.isEmpty(str3)) {
                            return strSubstring;
                        }
                        return strSubstring + str3;
                    }
                    i12 = i13;
                }
            }
            return str;
        } catch (Exception e11) {
            SLog.m123116e("openSDK_LOG.Util", "Util.subString has exception: " + e11.getMessage());
            return str;
        }
    }

    /* renamed from: b */
    public static String m123294b() {
        File fileM123218d = C30420h.m123218d();
        if (fileM123218d == null) {
            return null;
        }
        if (!fileM123218d.exists()) {
            fileM123218d.mkdirs();
        }
        return fileM123218d.toString();
    }

    /* renamed from: b */
    public static boolean m123298b(String str, String str2) {
        File file = new File(str);
        if (!file.exists()) {
            return false;
        }
        try {
            return m123290a(file, m123321l(str2));
        } catch (IOException e11) {
            SLog.m123115d("openSDK_LOG.Util", "copy fail from " + str + " to " + str2 + " ", e11);
            return false;
        }
    }

    /* renamed from: a */
    public static Bundle m123272a(Bundle bundle, String str) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putString("result", str);
        return bundle;
    }

    /* renamed from: a */
    public static Bundle m123276a(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11) {
        Bundle bundle = new Bundle();
        bundle.putString("openid", str);
        bundle.putString("report_type", str2);
        bundle.putString("act_type", str3);
        bundle.putString(SocializeProtocolConstants.PROTOCOL_KEY_VERIFY_MEDIA, str4);
        bundle.putString("app_id", str5);
        bundle.putString("type", str6);
        bundle.putString("login_status", str7);
        bundle.putString("need_user_auth", str8);
        bundle.putString("to_uin", str9);
        bundle.putString("call_source", str10);
        bundle.putString("to_type", str11);
        bundle.putString("platform", "1");
        return bundle;
    }

    /* renamed from: a */
    public static Bundle m123274a(String str, String str2, String str3, String str4, String str5) {
        return m123276a(str, str3, str4, str2, str5, "", "", "", "", "", "");
    }

    /* renamed from: a */
    public static Bundle m123275a(String str, String str2, String str3, String str4, String str5, String str6) {
        return m123277a(str, str3, str4, str2, str5, str6, "", "", "", "", "", "");
    }

    /* renamed from: a */
    public static Bundle m123277a(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12) {
        return m123272a(m123276a(str, str2, str3, str4, str5, str7, str8, str9, str10, str11, str12), str6);
    }

    /* renamed from: a */
    public static boolean m123289a(Context context, boolean z11) {
        return (m123302c(context) && C30424l.m123243a(context, Constants.PACKAGE_QQ_PAD) != null) || C30424l.m123254c(context, "4.1") >= 0 || C30424l.m123243a(context, Constants.PACKAGE_TIM) != null;
    }

    /* renamed from: a */
    public static long m123269a(Context context, Uri uri) {
        Cursor cursorQuery = context.getContentResolver().query(uri, new String[]{"_size"}, null, null, null);
        long j11 = 0;
        if (cursorQuery != null) {
            try {
                if (cursorQuery.getCount() != 0) {
                    try {
                        int columnIndexOrThrow = cursorQuery.getColumnIndexOrThrow("_size");
                        if (cursorQuery.moveToFirst()) {
                            j11 = cursorQuery.getLong(columnIndexOrThrow);
                        }
                    } catch (Exception e11) {
                        SLog.m123117e("openSDK_LOG.Util", "cursor exception", e11);
                    }
                    try {
                        cursorQuery.close();
                    } catch (Exception e12) {
                        SLog.m123117e("openSDK_LOG.Util", "cursor exception", e12);
                    }
                    return j11;
                }
            } finally {
            }
        }
        return 0L;
    }

    /* renamed from: a */
    public static String m123279a(String str, int i11) {
        if (!TextUtils.isEmpty(str)) {
            try {
                return Base64.encodeToString(str.getBytes("UTF-8"), i11);
            } catch (UnsupportedEncodingException e11) {
                SLog.m123116e("openSDK_LOG.Util", "convert2Base64String exception: " + e11.getMessage());
                return "";
            }
        }
        return "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static Drawable m123270a(String str, Context context) throws Throwable {
        InputStream inputStreamOpen;
        StringBuilder sb2;
        InputStream inputStream = null;
        drawableCreateFromStream = null;
        Drawable drawableCreateFromStream = null;
        if (context == null) {
            SLog.m123116e("openSDK_LOG.Util", "context null!");
            return null;
        }
        AssetManager assets = context.getAssets();
        try {
            try {
                inputStreamOpen = assets.open(str);
                try {
                    drawableCreateFromStream = Drawable.createFromStream(inputStreamOpen, str);
                    try {
                        inputStreamOpen.close();
                        assets = inputStreamOpen;
                    } catch (Exception e11) {
                        e = e11;
                        sb2 = new StringBuilder();
                        sb2.append("inputStream close exception: ");
                        sb2.append(e.getMessage());
                        SLog.m123116e("openSDK_LOG.Util", sb2.toString());
                        return drawableCreateFromStream;
                    }
                } catch (IOException e12) {
                    e = e12;
                    SLog.m123116e("openSDK_LOG.Util", "getDrawable exception: " + e.getMessage());
                    try {
                        inputStreamOpen.close();
                        assets = inputStreamOpen;
                    } catch (Exception e13) {
                        e = e13;
                        sb2 = new StringBuilder();
                        sb2.append("inputStream close exception: ");
                        sb2.append(e.getMessage());
                        SLog.m123116e("openSDK_LOG.Util", sb2.toString());
                        return drawableCreateFromStream;
                    }
                    return drawableCreateFromStream;
                }
            } catch (Throwable th2) {
                th = th2;
                inputStream = assets;
                try {
                    inputStream.close();
                } catch (Exception e14) {
                    SLog.m123116e("openSDK_LOG.Util", "inputStream close exception: " + e14.getMessage());
                }
                throw th;
            }
        } catch (IOException e15) {
            e = e15;
            inputStreamOpen = null;
        } catch (Throwable th3) {
            th = th3;
            inputStream.close();
            throw th;
        }
        return drawableCreateFromStream;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:81:0x008a A[EXC_TOP_SPLITTER, PHI: r2 r7
  0x008a: PHI (r2v6 java.io.FileOutputStream) = (r2v4 java.io.FileOutputStream), (r2v7 java.io.FileOutputStream) binds: [B:52:0x0088, B:65:0x00a2] A[DONT_GENERATE, DONT_INLINE]
  0x008a: PHI (r7v9 ??) = (r7v7 ??), (r7v10 ??) binds: [B:52:0x0088, B:65:0x00a2] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17, types: [java.io.BufferedInputStream, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.io.BufferedInputStream] */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9, types: [java.io.BufferedInputStream] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m123290a(File file, File file2) throws Throwable {
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                if (file2.exists()) {
                    file2.delete();
                }
                if (file2.getParentFile() != null && !file2.getParentFile().exists()) {
                    file2.getParentFile().mkdirs();
                }
                fileOutputStream = new FileOutputStream((File) file2);
                try {
                    file2 = new BufferedInputStream(new FileInputStream(file));
                } catch (IOException e11) {
                    e = e11;
                    file2 = 0;
                } catch (OutOfMemoryError e12) {
                    e = e12;
                    file2 = 0;
                } catch (Throwable th2) {
                    th = th2;
                    file2 = 0;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (IOException e13) {
            e = e13;
            file2 = 0;
        } catch (OutOfMemoryError e14) {
            e = e14;
            file2 = 0;
        } catch (Throwable th4) {
            th = th4;
            file2 = 0;
        }
        try {
            byte[] bArr = new byte[102400];
            while (true) {
                int i11 = file2.read(bArr);
                if (i11 != -1) {
                    fileOutputStream.write(bArr, 0, i11);
                    fileOutputStream.flush();
                } else {
                    try {
                        break;
                    } catch (IOException e15) {
                        SLog.m123117e("openSDK_LOG.Util", "copyFile error, ", e15);
                    }
                }
            }
            fileOutputStream.close();
            try {
                file2.close();
            } catch (IOException e16) {
                SLog.m123117e("openSDK_LOG.Util", "copyFile error, ", e16);
            }
            return true;
        } catch (IOException e17) {
            e = e17;
            fileOutputStream2 = fileOutputStream;
            file2 = file2;
            SLog.m123117e("openSDK_LOG.Util", "copyFile error, ", e);
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (IOException e18) {
                    SLog.m123117e("openSDK_LOG.Util", "copyFile error, ", e18);
                }
            }
            if (file2 != 0) {
                try {
                    file2.close();
                } catch (IOException e19) {
                    SLog.m123117e("openSDK_LOG.Util", "copyFile error, ", e19);
                }
            }
            return false;
        } catch (OutOfMemoryError e21) {
            e = e21;
            fileOutputStream2 = fileOutputStream;
            file2 = file2;
            SLog.m123117e("openSDK_LOG.Util", "copyFile error, ", e);
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (IOException e22) {
                    SLog.m123117e("openSDK_LOG.Util", "copyFile error, ", e22);
                }
            }
            if (file2 != 0) {
            }
            return false;
        } catch (Throwable th5) {
            th = th5;
            fileOutputStream2 = fileOutputStream;
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (IOException e23) {
                    SLog.m123117e("openSDK_LOG.Util", "copyFile error, ", e23);
                }
            }
            if (file2 != 0) {
                try {
                    file2.close();
                    throw th;
                } catch (IOException e24) {
                    SLog.m123117e("openSDK_LOG.Util", "copyFile error, ", e24);
                    throw th;
                }
            }
            throw th;
        }
    }

    /* renamed from: a */
    public static boolean m123288a(Context context, String str, String str2) {
        boolean zM123298b;
        try {
            zM123298b = m123298b(str, str2);
        } catch (Throwable th2) {
            SLog.m123117e("openSDK_LOG.Util", "copyFileByCheckPermission catch exception", th2);
            zM123298b = false;
        }
        SLog.m123118i("openSDK_LOG.Util", "copyFileByCheckPermission() copy success:" + zM123298b);
        return zM123298b;
    }

    /* renamed from: a */
    public static String m123281a(String str, Activity activity, String str2, IUiListener iUiListener) {
        String str3;
        try {
            boolean zM123322m = m123322m(str2);
            SLog.m123118i("openSDK_LOG.Util", "doPublishMood() check file: isAppSpecificDir=" + zM123322m);
            if (!zM123322m) {
                File fileM123214a = C30420h.m123214a("Images");
                if (fileM123214a != null) {
                    str3 = fileM123214a.getAbsolutePath() + File.separator + Constants.QQ_SHARE_TEMP_DIR;
                } else {
                    File cacheDir = C30420h.m123213a().getCacheDir();
                    if (cacheDir == null) {
                        SLog.m123116e("openSDK_LOG.Util", "getMediaFileUri error, cacheDir is null");
                        return null;
                    }
                    str3 = cacheDir.getAbsolutePath() + File.separator + Constants.QQ_SHARE_TEMP_DIR;
                }
                File file = new File(str2);
                String absolutePath = file.getAbsolutePath();
                String str4 = str3 + File.separator + file.getName();
                str2 = m123298b(absolutePath, str4) ? str4 : null;
            }
            Uri uriM123271a = m123271a(activity, str, str2);
            if (uriM123271a == null) {
                return null;
            }
            return uriM123271a.toString();
        } catch (Exception e11) {
            SLog.m123117e("openSDK_LOG.Util", "getMediaFileUri error", e11);
            return null;
        }
    }

    /* renamed from: a */
    public static boolean m123291a(Map<String, Object> map, String str, boolean z11) {
        if (map == null) {
            SLog.m123116e("openSDK_LOG.Util", "getBoolean error, params==null");
            return z11;
        }
        if (!map.containsKey(str)) {
            SLog.m123116e("openSDK_LOG.Util", "getBoolean error, not comtain : " + str);
            return z11;
        }
        Object obj = map.get(str);
        return obj instanceof Boolean ? ((Boolean) obj).booleanValue() : z11;
    }

    /* renamed from: a */
    public static String m123282a(Map<String, Object> map, String str, String str2) {
        if (map == null) {
            SLog.m123116e("openSDK_LOG.Util", "getString error, params==null");
            return str2;
        }
        if (!map.containsKey(str)) {
            SLog.m123116e("openSDK_LOG.Util", "getString error, not comtain : " + str);
            return str2;
        }
        Object obj = map.get(str);
        return obj instanceof String ? (String) obj : str2;
    }

    /* renamed from: a */
    public static Uri m123271a(Activity activity, String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            SLog.m123116e("openSDK_LOG.Util", "grantUriPermissionToAllQQVersion -- stringForFileUri is empty");
            return null;
        }
        try {
            String authorities = Tencent.getAuthorities(str);
            if (TextUtils.isEmpty(authorities)) {
                return null;
            }
            Uri uriForFile = FileProvider.getUriForFile(activity, authorities, new File(str2));
            activity.grantUriPermission("com.tencent.mobileqq", uriForFile, 3);
            activity.grantUriPermission(Constants.PACKAGE_TIM, uriForFile, 3);
            activity.grantUriPermission(Constants.PACKAGE_QQ_PAD, uriForFile, 3);
            activity.grantUriPermission(Constants.PACKAGE_QQ_SPEED, uriForFile, 3);
            return uriForFile;
        } catch (Exception e11) {
            SLog.m123117e("openSDK_LOG.Util", "grantUriPermissionToAllQQVersion exception:", e11);
            return null;
        }
    }
}
