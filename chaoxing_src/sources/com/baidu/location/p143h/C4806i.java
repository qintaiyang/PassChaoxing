package com.baidu.location.p143h;

import android.content.Context;
import android.content.pm.PackageManager;
import android.location.Location;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Process;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.location.BDLocation;
import com.baidu.location.Jni;
import com.baidu.location.ServiceC4716f;
import com.baidu.location.p136c.C4704c;
import com.baidu.location.p139f.C4717a;
import com.baidu.location.p139f.C4764d;
import com.baidu.location.p139f.C4768f;
import com.baidu.location.p139f.C4776k;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Enumeration;
import java.util.Locale;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import org.json.JSONObject;

/* renamed from: com.baidu.location.h.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4806i {

    /* renamed from: A */
    public static float f11799A = 2.3f;

    /* renamed from: B */
    public static float f11800B = 3.8f;

    /* renamed from: C */
    public static int f11801C = 3;

    /* renamed from: D */
    public static int f11802D = 10;

    /* renamed from: E */
    public static int f11803E = 2;

    /* renamed from: F */
    public static int f11804F = 7;

    /* renamed from: G */
    public static int f11805G = 20;

    /* renamed from: H */
    public static int f11806H = 70;

    /* renamed from: I */
    public static int f11807I = 120;

    /* renamed from: J */
    public static float f11808J = 2.0f;

    /* renamed from: K */
    public static float f11809K = 10.0f;

    /* renamed from: L */
    public static float f11810L = 50.0f;

    /* renamed from: M */
    public static float f11811M = 200.0f;

    /* renamed from: N */
    public static int f11812N = 16;

    /* renamed from: O */
    public static int f11813O = 32;

    /* renamed from: P */
    public static float f11814P = 0.9f;

    /* renamed from: Q */
    public static int f11815Q = 10000;

    /* renamed from: R */
    public static float f11816R = 0.5f;

    /* renamed from: S */
    public static float f11817S = 0.0f;

    /* renamed from: T */
    public static float f11818T = 0.1f;

    /* renamed from: U */
    public static int f11819U = 30;

    /* renamed from: V */
    public static int f11820V = 100;

    /* renamed from: W */
    public static int f11821W = 0;

    /* renamed from: X */
    public static int f11822X = 0;

    /* renamed from: Y */
    public static int f11823Y = 0;

    /* renamed from: Z */
    public static int f11824Z = 420000;

    /* renamed from: a */
    public static boolean f11825a = false;

    /* renamed from: aA */
    public static float f11826aA = 0.75f;

    /* renamed from: aB */
    public static double f11827aB = -0.10000000149011612d;

    /* renamed from: aC */
    public static int f11828aC = 0;

    /* renamed from: aD */
    public static int f11829aD = 0;

    /* renamed from: aE */
    public static int f11830aE = 1;

    /* renamed from: aF */
    public static int f11831aF = 1;

    /* renamed from: aG */
    public static int f11832aG = 0;

    /* renamed from: aH */
    public static float f11833aH = 0.8f;

    /* renamed from: aI */
    public static float f11834aI = 0.2f;

    /* renamed from: aJ */
    public static int f11835aJ = 0;

    /* renamed from: aK */
    public static int[] f11836aK = null;

    /* renamed from: aL */
    public static boolean f11837aL = false;

    /* renamed from: aM */
    public static int f11838aM = 8;

    /* renamed from: aN */
    public static int f11839aN = 4000;

    /* renamed from: aO */
    public static int f11840aO = 1;

    /* renamed from: aP */
    public static boolean f11841aP = false;

    /* renamed from: aQ */
    public static int f11842aQ = -1;

    /* renamed from: aR */
    public static int f11843aR = 10;

    /* renamed from: aS */
    public static int f11844aS = 3;

    /* renamed from: aT */
    public static int f11845aT = 40;

    /* renamed from: aU */
    public static double[] f11846aU = null;

    /* renamed from: aV */
    public static int f11847aV = 1;

    /* renamed from: aW */
    public static int f11848aW = 1;

    /* renamed from: aX */
    public static int f11849aX = 1;

    /* renamed from: aa */
    public static boolean f11852aa = true;

    /* renamed from: ab */
    public static boolean f11853ab = true;

    /* renamed from: ac */
    public static int f11854ac = 20;

    /* renamed from: ad */
    public static int f11855ad = 300;

    /* renamed from: ae */
    public static int f11856ae = 1000;

    /* renamed from: af */
    public static int f11857af = Integer.MAX_VALUE;

    /* renamed from: ag */
    public static long f11858ag = 900000;

    /* renamed from: ah */
    public static long f11859ah = 420000;

    /* renamed from: ai */
    public static long f11860ai = 180000;

    /* renamed from: aj */
    public static long f11861aj = 0;

    /* renamed from: ak */
    public static long f11862ak = 15;

    /* renamed from: al */
    public static long f11863al = 300000;

    /* renamed from: am */
    public static int f11864am = 1000;

    /* renamed from: an */
    public static int f11865an = 0;

    /* renamed from: ao */
    public static int f11866ao = 30000;

    /* renamed from: ap */
    public static int f11867ap = 30000;

    /* renamed from: aq */
    public static float f11868aq = 10.0f;

    /* renamed from: ar */
    public static float f11869ar = 6.0f;

    /* renamed from: as */
    public static float f11870as = 10.0f;

    /* renamed from: at */
    public static int f11871at = 60;

    /* renamed from: au */
    public static int f11872au = 70;

    /* renamed from: av */
    public static int f11873av = 6;

    /* renamed from: aw */
    public static String f11874aw = null;

    /* renamed from: ax */
    public static boolean f11875ax = false;

    /* renamed from: ay */
    public static int f11876ay = 16;

    /* renamed from: az */
    public static int f11877az = 15;

    /* renamed from: b */
    public static boolean f11878b = false;

    /* renamed from: c */
    public static boolean f11883c = false;

    /* renamed from: d */
    public static int f11884d = 0;

    /* renamed from: e */
    public static String f11885e = "no";

    /* renamed from: f */
    public static int f11886f = 4;

    /* renamed from: g */
    public static boolean f11887g = false;

    /* renamed from: h */
    public static boolean f11888h = false;

    /* renamed from: i */
    public static boolean f11889i = false;

    /* renamed from: j */
    public static boolean f11890j = false;

    /* renamed from: k */
    public static boolean f11891k = false;

    /* renamed from: l */
    public static boolean f11892l = false;

    /* renamed from: m */
    public static String f11893m = "gcj02";

    /* renamed from: n */
    public static String f11894n = "";

    /* renamed from: o */
    public static boolean f11895o = true;

    /* renamed from: p */
    public static int f11896p = 3;

    /* renamed from: q */
    public static double f11897q = 0.0d;

    /* renamed from: r */
    public static double f11898r = 0.0d;

    /* renamed from: s */
    public static double f11899s = 0.0d;

    /* renamed from: t */
    public static double f11900t = 0.0d;

    /* renamed from: u */
    public static int f11901u = 0;

    /* renamed from: v */
    public static byte[] f11902v = null;

    /* renamed from: w */
    public static boolean f11903w = false;

    /* renamed from: x */
    public static int f11904x = 0;

    /* renamed from: y */
    public static float f11905y = 1.1f;

    /* renamed from: z */
    public static float f11906z = 2.2f;

    /* renamed from: bd */
    private static String f11882bd = Build.MANUFACTURER;

    /* renamed from: aY */
    public static boolean f11850aY = false;

    /* renamed from: aZ */
    public static String f11851aZ = null;

    /* renamed from: ba */
    public static int f11879ba = -1;

    /* renamed from: bb */
    public static String f11880bb = null;

    /* renamed from: bc */
    public static String f11881bc = null;

    /* renamed from: a */
    public static double m13864a(double d11, double d12, double d13, double d14) {
        Location.distanceBetween(d11, d12, d13, d14, new float[1]);
        return r9[0];
    }

    /* renamed from: b */
    public static int m13882b(Context context) {
        try {
            return Settings.Global.getInt(context.getContentResolver(), "airplane_mode_on", 0);
        } catch (Exception unused) {
            return 2;
        }
    }

    /* renamed from: c */
    public static int m13888c(Context context) {
        try {
            return Settings.Secure.getInt(context.getContentResolver(), "location_mode", -1);
        } catch (Exception unused) {
            return -1;
        }
    }

    /* renamed from: d */
    public static String m13891d() {
        return C4801d.f11739i;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0021  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m13894e() {
        String path;
        if (Build.VERSION.SDK_INT <= 28) {
            try {
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            path = Environment.getExternalStorageState().equals("mounted") ? Environment.getExternalStorageDirectory().getPath() : null;
        }
        if (path == null && Build.VERSION.SDK_INT > 28 && ServiceC4716f.getServiceContext() != null) {
            try {
                path = ServiceC4716f.getServiceContext().getExternalFilesDir(Environment.DIRECTORY_MOVIES).getAbsolutePath();
            } catch (Exception unused) {
                path = null;
            }
        }
        if (path != null) {
            try {
                File file = new File(path + "/baidu/tempdata");
                if (!file.exists()) {
                    file.mkdirs();
                }
            } catch (Exception e12) {
                e12.printStackTrace();
                return null;
            }
        }
        return path;
    }

    /* renamed from: f */
    public static String m13897f() {
        String strM13894e = m13894e();
        if (strM13894e == null) {
            return null;
        }
        return strM13894e + "/baidu/tempdata";
    }

    /* renamed from: g */
    public static String m13899g() {
        try {
            File file = new File(ServiceC4716f.getServiceContext().getFilesDir() + File.separator + "lldt");
            if (!file.exists()) {
                file.mkdirs();
            }
            return file.getAbsolutePath();
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: h */
    public static int m13901h(Context context) {
        int iM13866a = m13866a(context, "android.permission.ACCESS_FINE_LOCATION") | m13866a(context, "android.permission.ACCESS_COARSE_LOCATION");
        if (m13888c(context) != 0 && iM13866a == 1) {
            return 1;
        }
        if (m13888c(context) == 0 || iM13866a == 1) {
            return (m13888c(context) >= 1 || iM13866a != 1) ? 0 : -1;
        }
        return -2;
    }

    /* renamed from: i */
    public static String m13903i() {
        try {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(ServiceC4716f.getServiceContext().getFilesDir());
            String str = File.separator;
            sb2.append(str);
            sb2.append("/baidu/tempdata");
            File file = new File(sb2.toString());
            if (!file.exists()) {
                file.mkdirs();
            }
            return ServiceC4716f.getServiceContext().getFilesDir().getPath() + str + "/baidu/tempdata";
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: a */
    public static int m13865a(char c11) {
        switch (c11) {
            case '1':
                return 1;
            case '2':
                return 2;
            case '3':
                return 3;
            case '4':
                return 4;
            case '5':
                return 5;
            case '6':
                return 6;
            case '7':
                return 7;
            case '8':
                return 8;
            case '9':
                return 9;
            default:
                switch (c11) {
                    case 'A':
                        return 10;
                    case 'B':
                        return 11;
                    case 'C':
                        return 12;
                    case 'D':
                        return 13;
                    case 'E':
                        return 14;
                    case 'F':
                        return 15;
                    default:
                        switch (c11) {
                            case 'a':
                                return 10;
                            case 'b':
                                return 11;
                            case 'c':
                                return 12;
                            case 'd':
                                return 13;
                            case 'e':
                                return 14;
                            case 'f':
                                return 15;
                            default:
                                return 0;
                        }
                }
        }
    }

    /* renamed from: b */
    public static Object m13883b(Object obj, String str) throws Exception {
        Field declaredField = obj.getClass().getDeclaredField(str);
        declaredField.setAccessible(true);
        return declaredField.get(obj);
    }

    /* renamed from: c */
    public static long m13889c(String str) {
        try {
            return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(str).getTime() / 1000;
        } catch (Exception unused) {
            return 0L;
        }
    }

    /* renamed from: d */
    public static boolean m13892d(Context context) {
        int iM13866a;
        if (context == null) {
            return true;
        }
        try {
            iM13866a = m13866a(context, "android.permission.ACCESS_COARSE_LOCATION");
        } catch (Exception e11) {
            e11.printStackTrace();
            iM13866a = 1;
        }
        boolean z11 = iM13866a == 1;
        if (!z11 || Build.VERSION.SDK_INT < 23) {
            return z11;
        }
        try {
            return Settings.Secure.getInt(context.getContentResolver(), "location_mode", 1) != 0 ? z11 : false;
        } catch (Exception unused) {
            return z11;
        }
    }

    /* renamed from: e */
    public static String m13895e(Context context) {
        int iM13866a = m13866a(context, "android.permission.ACCESS_COARSE_LOCATION");
        int iM13866a2 = m13866a(context, "android.permission.ACCESS_FINE_LOCATION");
        int iM13866a3 = m13866a(context, "android.permission.READ_PHONE_STATE");
        if (Build.VERSION.SDK_INT < 29) {
            return "&per=" + iM13866a + "|" + iM13866a2 + "|" + iM13866a3;
        }
        return "&per=" + iM13866a + "|" + iM13866a2 + "|" + iM13866a3 + "|" + m13866a(context, "android.permission.ACCESS_BACKGROUND_LOCATION");
    }

    /* renamed from: f */
    public static String m13898f(Context context) {
        int type = -1;
        if (context != null) {
            try {
                NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
                if (activeNetworkInfo != null && activeNetworkInfo.isAvailable()) {
                    type = activeNetworkInfo.getType();
                }
            } catch (Throwable unused) {
            }
        }
        return "&netc=" + type;
    }

    /* renamed from: g */
    public static String m13900g(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: h */
    public static String m13902h() {
        try {
            File file = new File(ServiceC4716f.getServiceContext().getFilesDir() + File.separator + "/baidu/tempdata");
            if (!file.exists()) {
                file.mkdirs();
            }
            return ServiceC4716f.getServiceContext().getFilesDir().getPath();
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: i */
    public static boolean m13904i(Context context) {
        ConnectivityManager connectivityManager;
        NetworkCapabilities networkCapabilities;
        if (context == null) {
            return false;
        }
        try {
            connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        } catch (Exception unused) {
        }
        if (Build.VERSION.SDK_INT >= 29) {
            Network activeNetwork = connectivityManager.getActiveNetwork();
            return activeNetwork != null && (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) != null && networkCapabilities.hasCapability(12) && networkCapabilities.hasCapability(16);
        }
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        if (activeNetworkInfo == null) {
            return false;
        }
        return activeNetworkInfo.isConnected();
    }

    /* renamed from: j */
    public static String m13905j() {
        return m13884b("ro.mediatek.platform");
    }

    /* renamed from: k */
    public static SSLSocketFactory m13906k() throws Exception {
        TrustManager[] trustManagerArr = {new X509TrustManager() { // from class: com.baidu.location.h.i.1
            @Override // javax.net.ssl.X509TrustManager
            public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
                for (X509Certificate x509Certificate : x509CertificateArr) {
                    x509Certificate.checkValidity();
                }
            }

            @Override // javax.net.ssl.X509TrustManager
            public X509Certificate[] getAcceptedIssuers() {
                return new X509Certificate[0];
            }

            @Override // javax.net.ssl.X509TrustManager
            public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) {
            }
        }};
        SSLContext sSLContext = SSLContext.getInstance("TLS");
        sSLContext.init(null, trustManagerArr, new SecureRandom());
        return sSLContext.getSocketFactory();
    }

    /* renamed from: a */
    public static int m13866a(Context context, String str) {
        try {
            return context.checkPermission(str, Process.myPid(), Process.myUid()) == 0 ? 1 : 0;
        } catch (Exception unused) {
            return 1;
        }
    }

    /* renamed from: b */
    public static String m13884b(String str) throws Throwable {
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2 = null;
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("getprop " + str).getInputStream()), 1024);
            try {
                String line = bufferedReader.readLine();
                bufferedReader.close();
                try {
                    bufferedReader.close();
                } catch (IOException unused) {
                }
                if (TextUtils.isEmpty(line)) {
                    return null;
                }
                return line;
            } catch (Exception unused2) {
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                    } catch (IOException unused3) {
                    }
                }
                return null;
            } catch (Throwable th2) {
                th = th2;
                bufferedReader2 = bufferedReader;
                if (bufferedReader2 != null) {
                    try {
                        bufferedReader2.close();
                    } catch (IOException unused4) {
                    }
                }
                throw th;
            }
        } catch (Exception unused5) {
            bufferedReader = null;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* renamed from: c */
    public static String m13890c() {
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            while (networkInterfaces.hasMoreElements()) {
                Enumeration<InetAddress> inetAddresses = networkInterfaces.nextElement().getInetAddresses();
                while (inetAddresses.hasMoreElements()) {
                    InetAddress inetAddressNextElement = inetAddresses.nextElement();
                    if (!inetAddressNextElement.isLoopbackAddress() && (inetAddressNextElement instanceof Inet6Address) && inetAddressNextElement.getHostAddress() != null && !inetAddressNextElement.getHostAddress().startsWith("fe80:")) {
                        return inetAddressNextElement.getHostAddress();
                    }
                }
            }
            return "";
        } catch (Throwable unused) {
            return "";
        }
    }

    /* renamed from: d */
    public static byte[] m13893d(String str) {
        char[] charArray = str.toCharArray();
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i11 = 0; i11 < length; i11++) {
            int i12 = i11 * 2;
            bArr[i11] = (byte) ((m13865a(charArray[i12 + 1]) | (m13865a(charArray[i12]) << 4)) & 255);
        }
        return bArr;
    }

    /* renamed from: e */
    public static String m13896e(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("enc3")) {
                return new String(m13887b(Base64.decode(jSONObject.optString("enc3").getBytes(), 0)), "UTF-8");
            }
        } catch (Exception unused) {
        }
        return str;
    }

    /* renamed from: l */
    public static boolean m13907l() {
        if (ServiceC4716f.getServiceContext() == null) {
            return false;
        }
        int iM13866a = m13866a(ServiceC4716f.getServiceContext(), "android.permission.ACCESS_FINE_LOCATION");
        int iM13866a2 = m13866a(ServiceC4716f.getServiceContext(), "android.permission.ACCESS_COARSE_LOCATION");
        if (Build.VERSION.SDK_INT < 31 || iM13866a != 0 || iM13866a2 != 1) {
            return false;
        }
        return true;
    }

    /* renamed from: a */
    public static int m13867a(Object obj, String str) throws Exception {
        Method declaredMethod = obj.getClass().getDeclaredMethod(str, null);
        if (!declaredMethod.isAccessible()) {
            declaredMethod.setAccessible(true);
        }
        return ((Integer) declaredMethod.invoke(obj, null)).intValue();
    }

    /* renamed from: b */
    public static boolean m13885b() {
        return false;
    }

    /* renamed from: a */
    public static int m13868a(String str, String str2, String str3) {
        int iIndexOf;
        int length;
        int iIndexOf2;
        String strSubstring;
        if (str != null && !str.equals("") && (iIndexOf = str.indexOf(str2)) != -1 && (iIndexOf2 = str.indexOf(str3, (length = iIndexOf + str2.length()))) != -1 && (strSubstring = str.substring(length, iIndexOf2)) != null && !strSubstring.equals("")) {
            try {
                return Integer.parseInt(strSubstring);
            } catch (NumberFormatException unused) {
            }
        }
        return Integer.MIN_VALUE;
    }

    /* renamed from: b */
    public static boolean m13886b(Context context, String str) throws PackageManager.NameNotFoundException {
        try {
            context.getPackageManager().getPackageInfo(str, 1);
            return true;
        } catch (PackageManager.NameNotFoundException e11) {
            e11.printStackTrace();
            return false;
        }
    }

    /* renamed from: a */
    public static String m13869a() {
        Calendar calendar = Calendar.getInstance();
        int i11 = calendar.get(5);
        return String.format(Locale.CHINA, "%d-%02d-%02d %02d:%02d:%02d", Integer.valueOf(calendar.get(1)), Integer.valueOf(calendar.get(2) + 1), Integer.valueOf(i11), Integer.valueOf(calendar.get(11)), Integer.valueOf(calendar.get(12)), Integer.valueOf(calendar.get(13)));
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0046 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static byte[] m13887b(byte[] bArr) throws Throwable {
        GZIPInputStream gZIPInputStream;
        Throwable th2;
        IOException e11;
        byte[] bArr2;
        if (bArr == null || bArr.length == 0) {
            return new byte[0];
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            gZIPInputStream = new GZIPInputStream(new ByteArrayInputStream(bArr));
            try {
                try {
                    bArr2 = new byte[2048];
                } catch (IOException e12) {
                    e11 = e12;
                    e11.printStackTrace();
                    if (gZIPInputStream != null) {
                        try {
                            break;
                            gZIPInputStream.close();
                        } catch (IOException e13) {
                            e13.printStackTrace();
                        }
                    }
                    return byteArrayOutputStream.toByteArray();
                }
            } catch (Throwable th3) {
                th2 = th3;
                if (gZIPInputStream != null) {
                    try {
                        gZIPInputStream.close();
                    } catch (IOException e14) {
                        e14.printStackTrace();
                    }
                }
                throw th2;
            }
        } catch (IOException e15) {
            gZIPInputStream = null;
            e11 = e15;
        } catch (Throwable th4) {
            gZIPInputStream = null;
            th2 = th4;
            if (gZIPInputStream != null) {
            }
            throw th2;
        }
        while (true) {
            int i11 = gZIPInputStream.read(bArr2);
            if (i11 >= 0) {
                byteArrayOutputStream.write(bArr2, 0, i11);
            }
            break;
        }
        gZIPInputStream.close();
        return byteArrayOutputStream.toByteArray();
    }

    /* renamed from: a */
    public static String m13870a(C4717a c4717a, C4776k c4776k, Location location, String str, int i11) {
        return m13871a(c4717a, c4776k, location, str, i11, false);
    }

    /* renamed from: a */
    public static String m13871a(C4717a c4717a, C4776k c4776k, Location location, String str, int i11, boolean z11) {
        String strM13724b;
        StringBuffer stringBuffer = new StringBuffer(2048);
        if (c4717a != null && (strM13724b = C4768f.m13694a().m13724b(c4717a)) != null) {
            stringBuffer.append(strM13724b);
        }
        if (c4776k != null) {
            String strM13714a = C4768f.m13694a().m13714a(i11 == 0 ? f11812N : f11877az, true, c4776k, f11876ay);
            if (strM13714a != null) {
                stringBuffer.append(strM13714a);
            }
        }
        if (location != null) {
            String strM13632b = (f11884d == 0 || i11 == 0) ? C4764d.m13632b(location) : C4764d.m13642c(location);
            if (strM13632b != null) {
                stringBuffer.append(strM13632b);
            }
        }
        String strM13824a = C4797b.m13822a().m13824a(i11 == 0);
        if (strM13824a != null) {
            stringBuffer.append(strM13824a);
        }
        if (str != null) {
            stringBuffer.append(str);
        }
        String strM13241d = C4704c.m13235a().m13241d();
        if (!TextUtils.isEmpty(strM13241d)) {
            stringBuffer.append("&bc=");
            stringBuffer.append(strM13241d);
        }
        stringBuffer.append(C4764d.m13612a().m13686n());
        String strM13716a = C4768f.m13694a().m13716a(c4717a);
        if (strM13716a != null && strM13716a.length() + stringBuffer.length() < 2000) {
            stringBuffer.append(strM13716a);
        }
        String string = stringBuffer.toString();
        if (location != null && c4776k != null) {
            try {
                float speed = location.getSpeed();
                int i12 = f11884d;
                int iM13709a = C4768f.m13694a().m13709a(c4776k);
                int iM13783a = c4776k.m13783a();
                boolean z12 = c4776k.f11642d;
                if (speed < f11869ar && ((i12 == 1 || i12 == 0) && (iM13709a < f11871at || z12))) {
                    f11896p = 1;
                    return string;
                }
                if (speed < f11870as && ((i12 == 1 || i12 == 0 || i12 == 3) && (iM13709a < f11872au || iM13783a > f11873av))) {
                    f11896p = 2;
                    return string;
                }
            } catch (Exception unused) {
                f11896p = 3;
                return string;
            }
        }
        f11896p = 3;
        return string;
    }

    /* renamed from: a */
    public static String m13872a(String str) {
        return Jni.en1(f11894n + ";" + str);
    }

    /* renamed from: a */
    public static String m13873a(byte[] bArr, String str, boolean z11) {
        StringBuilder sb2 = new StringBuilder();
        for (byte b11 : bArr) {
            String hexString = Integer.toHexString(b11 & 255);
            if (z11) {
                hexString = hexString.toUpperCase();
            }
            if (hexString.length() == 1) {
                sb2.append("0");
            }
            sb2.append(hexString);
            sb2.append(str);
        }
        return sb2.toString();
    }

    /* renamed from: a */
    public static String m13874a(byte[] bArr, boolean z11) throws NoSuchAlgorithmException {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.reset();
            messageDigest.update(bArr);
            return m13873a(messageDigest.digest(), "", z11);
        } catch (NoSuchAlgorithmException e11) {
            throw new RuntimeException(e11);
        }
    }

    /* renamed from: a */
    public static boolean m13875a(double d11, double d12) {
        return Math.abs(d11 - d12) <= 1.192092896E-7d;
    }

    /* renamed from: a */
    public static boolean m13876a(float f11, float f12) {
        return Math.abs(f11 - f12) <= 1.1920929E-7f;
    }

    /* renamed from: a */
    public static boolean m13877a(Context context) {
        NetworkInfo[] allNetworkInfo;
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (connectivityManager != null) {
            try {
                allNetworkInfo = connectivityManager.getAllNetworkInfo();
            } catch (Exception unused) {
                allNetworkInfo = null;
            }
            if (allNetworkInfo != null) {
                for (NetworkInfo networkInfo : allNetworkInfo) {
                    if (networkInfo.getState() == NetworkInfo.State.CONNECTED) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* renamed from: a */
    public static boolean m13878a(Location location) {
        String str;
        if (location != null && (str = f11882bd) != null && "huawei".equalsIgnoreCase(str)) {
            try {
                Bundle extras = location.getExtras();
                if (extras != null) {
                    if ((extras.getInt("SourceType") & 128) == 128) {
                        return true;
                    }
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }

    /* renamed from: a */
    public static boolean m13879a(BDLocation bDLocation) {
        int locType = bDLocation.getLocType();
        return (locType > 100 && locType < 200) || locType == 62;
    }

    /* renamed from: a */
    public static boolean m13880a(int[] iArr) {
        if (iArr != null && iArr.length >= 18) {
            for (int i11 : iArr) {
                if (i11 == 1) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: a */
    public static byte[] m13881a(byte[] bArr) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            gZIPOutputStream.write(bArr);
            gZIPOutputStream.close();
        } catch (IOException e11) {
            e11.printStackTrace();
        }
        return byteArrayOutputStream.toByteArray();
    }
}
