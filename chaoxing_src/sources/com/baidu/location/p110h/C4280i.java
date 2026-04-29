package com.baidu.location.p110h;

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
import com.baidu.location.ServiceC4190f;
import com.baidu.location.p103c.C4178c;
import com.baidu.location.p106f.C4191a;
import com.baidu.location.p106f.C4238d;
import com.baidu.location.p106f.C4242f;
import com.baidu.location.p106f.C4250k;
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
import p179d1.InterfaceC5687r;
import p284n2.C6273f;
import p284n2.C6278k;

/* renamed from: com.baidu.location.h.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4280i {

    /* renamed from: A */
    public static float f10072A = 2.3f;

    /* renamed from: B */
    public static float f10073B = 3.8f;

    /* renamed from: C */
    public static int f10074C = 3;

    /* renamed from: D */
    public static int f10075D = 10;

    /* renamed from: E */
    public static int f10076E = 2;

    /* renamed from: F */
    public static int f10077F = 7;

    /* renamed from: G */
    public static int f10078G = 20;

    /* renamed from: H */
    public static int f10079H = 70;

    /* renamed from: I */
    public static int f10080I = 120;

    /* renamed from: J */
    public static float f10081J = 2.0f;

    /* renamed from: K */
    public static float f10082K = 10.0f;

    /* renamed from: L */
    public static float f10083L = 50.0f;

    /* renamed from: M */
    public static float f10084M = 200.0f;

    /* renamed from: N */
    public static int f10085N = 16;

    /* renamed from: O */
    public static int f10086O = 32;

    /* renamed from: P */
    public static float f10087P = 0.9f;

    /* renamed from: Q */
    public static int f10088Q = 10000;

    /* renamed from: R */
    public static float f10089R = 0.5f;

    /* renamed from: S */
    public static float f10090S = 0.0f;

    /* renamed from: T */
    public static float f10091T = 0.1f;

    /* renamed from: U */
    public static int f10092U = 30;

    /* renamed from: V */
    public static int f10093V = 100;

    /* renamed from: W */
    public static int f10094W = 0;

    /* renamed from: X */
    public static int f10095X = 0;

    /* renamed from: Y */
    public static int f10096Y = 0;

    /* renamed from: Z */
    public static int f10097Z = 420000;

    /* renamed from: a */
    public static boolean f10098a = false;

    /* renamed from: aA */
    public static float f10099aA = 0.75f;

    /* renamed from: aB */
    public static double f10100aB = -0.10000000149011612d;

    /* renamed from: aC */
    public static int f10101aC = 0;

    /* renamed from: aD */
    public static int f10102aD = 0;

    /* renamed from: aE */
    public static int f10103aE = 1;

    /* renamed from: aF */
    public static int f10104aF = 1;

    /* renamed from: aG */
    public static int f10105aG = 0;

    /* renamed from: aH */
    public static float f10106aH = 0.8f;

    /* renamed from: aI */
    public static float f10107aI = 0.2f;

    /* renamed from: aJ */
    public static int f10108aJ = 0;

    /* renamed from: aK */
    public static int[] f10109aK = null;

    /* renamed from: aL */
    public static boolean f10110aL = false;

    /* renamed from: aM */
    public static int f10111aM = 8;

    /* renamed from: aN */
    public static int f10112aN = 4000;

    /* renamed from: aO */
    public static int f10113aO = 1;

    /* renamed from: aP */
    public static boolean f10114aP = false;

    /* renamed from: aQ */
    public static int f10115aQ = -1;

    /* renamed from: aR */
    public static int f10116aR = 10;

    /* renamed from: aS */
    public static int f10117aS = 3;

    /* renamed from: aT */
    public static int f10118aT = 40;

    /* renamed from: aU */
    public static double[] f10119aU = null;

    /* renamed from: aV */
    public static int f10120aV = 1;

    /* renamed from: aW */
    public static int f10121aW = 1;

    /* renamed from: aX */
    public static int f10122aX = 1;

    /* renamed from: aa */
    public static boolean f10125aa = true;

    /* renamed from: ab */
    public static boolean f10126ab = true;

    /* renamed from: ac */
    public static int f10127ac = 20;

    /* renamed from: ad */
    public static int f10128ad = 300;

    /* renamed from: ae */
    public static int f10129ae = 1000;

    /* renamed from: af */
    public static int f10130af = Integer.MAX_VALUE;

    /* renamed from: ag */
    public static long f10131ag = 900000;

    /* renamed from: ah */
    public static long f10132ah = 420000;

    /* renamed from: ai */
    public static long f10133ai = 180000;

    /* renamed from: aj */
    public static long f10134aj = 0;

    /* renamed from: ak */
    public static long f10135ak = 15;

    /* renamed from: al */
    public static long f10136al = 300000;

    /* renamed from: am */
    public static int f10137am = 1000;

    /* renamed from: an */
    public static int f10138an = 0;

    /* renamed from: ao */
    public static int f10139ao = 30000;

    /* renamed from: ap */
    public static int f10140ap = 30000;

    /* renamed from: aq */
    public static float f10141aq = 10.0f;

    /* renamed from: ar */
    public static float f10142ar = 6.0f;

    /* renamed from: as */
    public static float f10143as = 10.0f;

    /* renamed from: at */
    public static int f10144at = 60;

    /* renamed from: au */
    public static int f10145au = 70;

    /* renamed from: av */
    public static int f10146av = 6;

    /* renamed from: aw */
    public static String f10147aw = null;

    /* renamed from: ax */
    public static boolean f10148ax = false;

    /* renamed from: ay */
    public static int f10149ay = 16;

    /* renamed from: az */
    public static int f10150az = 15;

    /* renamed from: b */
    public static boolean f10151b = false;

    /* renamed from: c */
    public static boolean f10156c = false;

    /* renamed from: d */
    public static int f10157d = 0;

    /* renamed from: e */
    public static String f10158e = "no";

    /* renamed from: f */
    public static int f10159f = 4;

    /* renamed from: g */
    public static boolean f10160g = false;

    /* renamed from: h */
    public static boolean f10161h = false;

    /* renamed from: i */
    public static boolean f10162i = false;

    /* renamed from: j */
    public static boolean f10163j = false;

    /* renamed from: k */
    public static boolean f10164k = false;

    /* renamed from: l */
    public static boolean f10165l = false;

    /* renamed from: m */
    public static String f10166m = "gcj02";

    /* renamed from: n */
    public static String f10167n = "";

    /* renamed from: o */
    public static boolean f10168o = true;

    /* renamed from: p */
    public static int f10169p = 3;

    /* renamed from: q */
    public static double f10170q = 0.0d;

    /* renamed from: r */
    public static double f10171r = 0.0d;

    /* renamed from: s */
    public static double f10172s = 0.0d;

    /* renamed from: t */
    public static double f10173t = 0.0d;

    /* renamed from: u */
    public static int f10174u = 0;

    /* renamed from: v */
    public static byte[] f10175v = null;

    /* renamed from: w */
    public static boolean f10176w = false;

    /* renamed from: x */
    public static int f10177x = 0;

    /* renamed from: y */
    public static float f10178y = 1.1f;

    /* renamed from: z */
    public static float f10179z = 2.2f;

    /* renamed from: bd */
    private static String f10155bd = Build.MANUFACTURER;

    /* renamed from: aY */
    public static boolean f10123aY = false;

    /* renamed from: aZ */
    public static String f10124aZ = null;

    /* renamed from: ba */
    public static int f10152ba = -1;

    /* renamed from: bb */
    public static String f10153bb = null;

    /* renamed from: bc */
    public static String f10154bc = null;

    /* renamed from: a */
    public static double m10583a(double d10, double d11, double d12, double d13) {
        Location.distanceBetween(d10, d11, d12, d13, new float[1]);
        return r9[0];
    }

    /* renamed from: b */
    public static int m10601b(Context context) {
        try {
            return Settings.Global.getInt(context.getContentResolver(), "airplane_mode_on", 0);
        } catch (Exception unused) {
            return 2;
        }
    }

    /* renamed from: c */
    public static int m10607c(Context context) {
        try {
            return Settings.Secure.getInt(context.getContentResolver(), "location_mode", -1);
        } catch (Exception unused) {
            return -1;
        }
    }

    /* renamed from: d */
    public static String m10610d() {
        return C4275d.f10012i;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0021  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m10613e() {
        String path;
        if (Build.VERSION.SDK_INT <= 28) {
            try {
            } catch (Exception e10) {
                e10.printStackTrace();
            }
            path = Environment.getExternalStorageState().equals("mounted") ? Environment.getExternalStorageDirectory().getPath() : null;
        }
        if (path == null && Build.VERSION.SDK_INT > 28 && ServiceC4190f.getServiceContext() != null) {
            try {
                path = ServiceC4190f.getServiceContext().getExternalFilesDir(Environment.DIRECTORY_MOVIES).getAbsolutePath();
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
            } catch (Exception e11) {
                e11.printStackTrace();
                return null;
            }
        }
        return path;
    }

    /* renamed from: f */
    public static String m10616f() {
        String strM10613e = m10613e();
        if (strM10613e == null) {
            return null;
        }
        return strM10613e + "/baidu/tempdata";
    }

    /* renamed from: g */
    public static String m10618g() {
        try {
            File file = new File(ServiceC4190f.getServiceContext().getFilesDir() + File.separator + "lldt");
            if (!file.exists()) {
                file.mkdirs();
            }
            return file.getAbsolutePath();
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: h */
    public static int m10620h(Context context) {
        int iM10585a = m10585a(context, "android.permission.ACCESS_FINE_LOCATION") | m10585a(context, "android.permission.ACCESS_COARSE_LOCATION");
        if (m10607c(context) != 0 && iM10585a == 1) {
            return 1;
        }
        if (m10607c(context) == 0 || iM10585a == 1) {
            return (m10607c(context) >= 1 || iM10585a != 1) ? 0 : -1;
        }
        return -2;
    }

    /* renamed from: i */
    public static String m10622i() {
        try {
            StringBuilder sb = new StringBuilder();
            sb.append(ServiceC4190f.getServiceContext().getFilesDir());
            String str = File.separator;
            sb.append(str);
            sb.append("/baidu/tempdata");
            File file = new File(sb.toString());
            if (!file.exists()) {
                file.mkdirs();
            }
            return ServiceC4190f.getServiceContext().getFilesDir().getPath() + str + "/baidu/tempdata";
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: a */
    public static int m10584a(char c10) {
        switch (c10) {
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
                switch (c10) {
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
                        switch (c10) {
                            case InterfaceC5687r.f17515U /* 97 */:
                                return 10;
                            case 'b':
                                return 11;
                            case C6278k.f19325d /* 99 */:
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
    public static Object m10602b(Object obj, String str) throws Exception {
        Field declaredField = obj.getClass().getDeclaredField(str);
        declaredField.setAccessible(true);
        return declaredField.get(obj);
    }

    /* renamed from: c */
    public static long m10608c(String str) {
        try {
            return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(str).getTime() / 1000;
        } catch (Exception unused) {
            return 0L;
        }
    }

    /* renamed from: d */
    public static boolean m10611d(Context context) {
        int iM10585a;
        if (context == null) {
            return true;
        }
        try {
            iM10585a = m10585a(context, "android.permission.ACCESS_COARSE_LOCATION");
        } catch (Exception e10) {
            e10.printStackTrace();
            iM10585a = 1;
        }
        boolean z9 = iM10585a == 1;
        if (!z9 || Build.VERSION.SDK_INT < 23) {
            return z9;
        }
        try {
            return Settings.Secure.getInt(context.getContentResolver(), "location_mode", 1) != 0 ? z9 : false;
        } catch (Exception unused) {
            return z9;
        }
    }

    /* renamed from: e */
    public static String m10614e(Context context) {
        int iM10585a = m10585a(context, "android.permission.ACCESS_COARSE_LOCATION");
        int iM10585a2 = m10585a(context, "android.permission.ACCESS_FINE_LOCATION");
        int iM10585a3 = m10585a(context, "android.permission.READ_PHONE_STATE");
        if (Build.VERSION.SDK_INT < 29) {
            return "&per=" + iM10585a + "|" + iM10585a2 + "|" + iM10585a3;
        }
        return "&per=" + iM10585a + "|" + iM10585a2 + "|" + iM10585a3 + "|" + m10585a(context, "android.permission.ACCESS_BACKGROUND_LOCATION");
    }

    /* renamed from: f */
    public static String m10617f(Context context) {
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
    public static String m10619g(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: h */
    public static String m10621h() {
        try {
            File file = new File(ServiceC4190f.getServiceContext().getFilesDir() + File.separator + "/baidu/tempdata");
            if (!file.exists()) {
                file.mkdirs();
            }
            return ServiceC4190f.getServiceContext().getFilesDir().getPath();
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: i */
    public static boolean m10623i(Context context) {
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
    public static String m10624j() {
        return m10603b("ro.mediatek.platform");
    }

    /* renamed from: k */
    public static SSLSocketFactory m10625k() throws Exception {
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
    public static int m10585a(Context context, String str) {
        try {
            return context.checkPermission(str, Process.myPid(), Process.myUid()) == 0 ? 1 : 0;
        } catch (Exception unused) {
            return 1;
        }
    }

    /* renamed from: b */
    public static String m10603b(String str) throws Throwable {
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
            } catch (Throwable th) {
                th = th;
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
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* renamed from: c */
    public static String m10609c() {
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
    public static byte[] m10612d(String str) {
        char[] charArray = str.toCharArray();
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i9 = 0; i9 < length; i9++) {
            int i10 = i9 * 2;
            bArr[i9] = (byte) ((m10584a(charArray[i10 + 1]) | (m10584a(charArray[i10]) << 4)) & 255);
        }
        return bArr;
    }

    /* renamed from: e */
    public static String m10615e(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("enc3")) {
                return new String(m10606b(Base64.decode(jSONObject.optString("enc3").getBytes(), 0)), "UTF-8");
            }
        } catch (Exception unused) {
        }
        return str;
    }

    /* renamed from: l */
    public static boolean m10626l() {
        if (ServiceC4190f.getServiceContext() == null) {
            return false;
        }
        int iM10585a = m10585a(ServiceC4190f.getServiceContext(), "android.permission.ACCESS_FINE_LOCATION");
        int iM10585a2 = m10585a(ServiceC4190f.getServiceContext(), "android.permission.ACCESS_COARSE_LOCATION");
        if (Build.VERSION.SDK_INT < 31 || iM10585a != 0 || iM10585a2 != 1) {
            return false;
        }
        return true;
    }

    /* renamed from: a */
    public static int m10586a(Object obj, String str) throws Exception {
        Method declaredMethod = obj.getClass().getDeclaredMethod(str, null);
        if (!declaredMethod.isAccessible()) {
            declaredMethod.setAccessible(true);
        }
        return ((Integer) declaredMethod.invoke(obj, null)).intValue();
    }

    /* renamed from: b */
    public static boolean m10604b() {
        return false;
    }

    /* renamed from: a */
    public static int m10587a(String str, String str2, String str3) {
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
    public static boolean m10605b(Context context, String str) throws PackageManager.NameNotFoundException {
        try {
            context.getPackageManager().getPackageInfo(str, 1);
            return true;
        } catch (PackageManager.NameNotFoundException e10) {
            e10.printStackTrace();
            return false;
        }
    }

    /* renamed from: a */
    public static String m10588a() {
        Calendar calendar = Calendar.getInstance();
        int i9 = calendar.get(5);
        return String.format(Locale.CHINA, "%d-%02d-%02d %02d:%02d:%02d", Integer.valueOf(calendar.get(1)), Integer.valueOf(calendar.get(2) + 1), Integer.valueOf(i9), Integer.valueOf(calendar.get(11)), Integer.valueOf(calendar.get(12)), Integer.valueOf(calendar.get(13)));
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0046 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static byte[] m10606b(byte[] bArr) throws Throwable {
        GZIPInputStream gZIPInputStream;
        Throwable th;
        IOException e10;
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
                } catch (IOException e11) {
                    e10 = e11;
                    e10.printStackTrace();
                    if (gZIPInputStream != null) {
                        try {
                            break;
                            gZIPInputStream.close();
                        } catch (IOException e12) {
                            e12.printStackTrace();
                        }
                    }
                    return byteArrayOutputStream.toByteArray();
                }
            } catch (Throwable th2) {
                th = th2;
                if (gZIPInputStream != null) {
                    try {
                        gZIPInputStream.close();
                    } catch (IOException e13) {
                        e13.printStackTrace();
                    }
                }
                throw th;
            }
        } catch (IOException e14) {
            gZIPInputStream = null;
            e10 = e14;
        } catch (Throwable th3) {
            gZIPInputStream = null;
            th = th3;
            if (gZIPInputStream != null) {
            }
            throw th;
        }
        while (true) {
            int i9 = gZIPInputStream.read(bArr2);
            if (i9 >= 0) {
                byteArrayOutputStream.write(bArr2, 0, i9);
            }
            break;
        }
        gZIPInputStream.close();
        return byteArrayOutputStream.toByteArray();
    }

    /* renamed from: a */
    public static String m10589a(C4191a c4191a, C4250k c4250k, Location location, String str, int i9) {
        return m10590a(c4191a, c4250k, location, str, i9, false);
    }

    /* renamed from: a */
    public static String m10590a(C4191a c4191a, C4250k c4250k, Location location, String str, int i9, boolean z9) {
        String strM10443b;
        StringBuffer stringBuffer = new StringBuffer(2048);
        if (c4191a != null && (strM10443b = C4242f.m10413a().m10443b(c4191a)) != null) {
            stringBuffer.append(strM10443b);
        }
        if (c4250k != null) {
            String strM10433a = C4242f.m10413a().m10433a(i9 == 0 ? f10085N : f10150az, true, c4250k, f10149ay);
            if (strM10433a != null) {
                stringBuffer.append(strM10433a);
            }
        }
        if (location != null) {
            String strM10351b = (f10157d == 0 || i9 == 0) ? C4238d.m10351b(location) : C4238d.m10361c(location);
            if (strM10351b != null) {
                stringBuffer.append(strM10351b);
            }
        }
        String strM10543a = C4271b.m10541a().m10543a(i9 == 0);
        if (strM10543a != null) {
            stringBuffer.append(strM10543a);
        }
        if (str != null) {
            stringBuffer.append(str);
        }
        String strM9960d = C4178c.m9954a().m9960d();
        if (!TextUtils.isEmpty(strM9960d)) {
            stringBuffer.append("&bc=");
            stringBuffer.append(strM9960d);
        }
        stringBuffer.append(C4238d.m10331a().m10405n());
        String strM10435a = C4242f.m10413a().m10435a(c4191a);
        if (strM10435a != null && strM10435a.length() + stringBuffer.length() < 2000) {
            stringBuffer.append(strM10435a);
        }
        String string = stringBuffer.toString();
        if (location != null && c4250k != null) {
            try {
                float speed = location.getSpeed();
                int i10 = f10157d;
                int iM10428a = C4242f.m10413a().m10428a(c4250k);
                int iM10502a = c4250k.m10502a();
                boolean z10 = c4250k.f9915d;
                if (speed < f10142ar && ((i10 == 1 || i10 == 0) && (iM10428a < f10144at || z10))) {
                    f10169p = 1;
                    return string;
                }
                if (speed < f10143as && ((i10 == 1 || i10 == 0 || i10 == 3) && (iM10428a < f10145au || iM10502a > f10146av))) {
                    f10169p = 2;
                    return string;
                }
            } catch (Exception unused) {
                f10169p = 3;
                return string;
            }
        }
        f10169p = 3;
        return string;
    }

    /* renamed from: a */
    public static String m10591a(String str) {
        return Jni.en1(f10167n + C6273f.f19308b + str);
    }

    /* renamed from: a */
    public static String m10592a(byte[] bArr, String str, boolean z9) {
        StringBuilder sb = new StringBuilder();
        for (byte b2 : bArr) {
            String hexString = Integer.toHexString(b2 & 255);
            if (z9) {
                hexString = hexString.toUpperCase();
            }
            if (hexString.length() == 1) {
                sb.append("0");
            }
            sb.append(hexString);
            sb.append(str);
        }
        return sb.toString();
    }

    /* renamed from: a */
    public static String m10593a(byte[] bArr, boolean z9) throws NoSuchAlgorithmException {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.reset();
            messageDigest.update(bArr);
            return m10592a(messageDigest.digest(), "", z9);
        } catch (NoSuchAlgorithmException e10) {
            throw new RuntimeException(e10);
        }
    }

    /* renamed from: a */
    public static boolean m10594a(double d10, double d11) {
        return Math.abs(d10 - d11) <= 1.192092896E-7d;
    }

    /* renamed from: a */
    public static boolean m10595a(float f10, float f11) {
        return Math.abs(f10 - f11) <= 1.1920929E-7f;
    }

    /* renamed from: a */
    public static boolean m10596a(Context context) {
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
    public static boolean m10597a(Location location) {
        String str;
        if (location != null && (str = f10155bd) != null && "huawei".equalsIgnoreCase(str)) {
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
    public static boolean m10598a(BDLocation bDLocation) {
        int locType = bDLocation.getLocType();
        return (locType > 100 && locType < 200) || locType == 62;
    }

    /* renamed from: a */
    public static boolean m10599a(int[] iArr) {
        if (iArr != null && iArr.length >= 18) {
            for (int i9 : iArr) {
                if (i9 == 1) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: a */
    public static byte[] m10600a(byte[] bArr) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            gZIPOutputStream.write(bArr);
            gZIPOutputStream.close();
        } catch (IOException e10) {
            e10.printStackTrace();
        }
        return byteArrayOutputStream.toByteArray();
    }
}
