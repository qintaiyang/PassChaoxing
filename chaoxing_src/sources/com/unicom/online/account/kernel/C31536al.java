package com.unicom.online.account.kernel;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.xiaomi.mipush.sdk.Constants;
import io.noties.markwon.image.C34306j;
import java.lang.reflect.Method;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.List;
import org.bouncycastle.crypto.digests.SM3Digest;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.unicom.online.account.kernel.al */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31536al {

    /* renamed from: a */
    private static final char[] f121038a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* renamed from: b */
    private static int f121039b = 1;

    /* renamed from: c */
    private static int f121040c = 0;

    /* renamed from: a */
    public static String m127387a() {
        return C31535ak.m127375d();
    }

    /* renamed from: b */
    public static int m127398b(Context context) {
        int iM127408d = m127408d(context);
        C31535ak.m127363a(iM127408d);
        return iM127408d;
    }

    /* renamed from: c */
    public static int m127404c() {
        f121040c = 0;
        f121039b = 0;
        return 0;
    }

    /* renamed from: d */
    public static int m127407d() {
        return f121039b;
    }

    /* renamed from: e */
    public static int m127410e() {
        return f121040c;
    }

    /* renamed from: a */
    public static String m127388a(int i11) {
        return C31534aj.m127353a(i11);
    }

    /* renamed from: b */
    public static String m127399b(String str) throws NoSuchAlgorithmException {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(new String(C31553o.m127484b("TUQ1")));
            messageDigest.update(str.getBytes());
            byte[] bArrDigest = messageDigest.digest();
            StringBuffer stringBuffer = new StringBuffer("");
            for (int i11 = 0; i11 < bArrDigest.length; i11++) {
                int i12 = bArrDigest[i11];
                if (i12 < 0) {
                    i12 += 256;
                }
                if (i12 < 16) {
                    stringBuffer.append("0");
                }
                stringBuffer.append(Integer.toHexString(i12));
            }
            return stringBuffer.toString();
        } catch (NoSuchAlgorithmException e11) {
            C31534aj.m127356a(e11);
            return "";
        }
    }

    /* renamed from: c */
    public static String m127405c(Context context) throws PackageManager.NameNotFoundException {
        try {
            return (String) context.getPackageManager().getApplicationLabel(context.getPackageManager().getApplicationInfo(context.getPackageName(), 0));
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: d */
    private static int m127408d(Context context) {
        ConnectivityManager connectivityManager;
        NetworkInfo activeNetworkInfo;
        try {
            connectivityManager = (ConnectivityManager) context.getApplicationContext().getSystemService("connectivity");
            activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        } catch (Exception e11) {
            C31534aj.m127356a(e11);
        }
        if (activeNetworkInfo != null && activeNetworkInfo.isAvailable()) {
            if (activeNetworkInfo.getType() == 1) {
                if (m127397a(connectivityManager)) {
                    C31534aj.m127357a("Data and WIFI");
                    return 1;
                }
                C31534aj.m127357a("Only WIFI");
                return 2;
            }
            if (activeNetworkInfo.getType() == 0) {
                C31534aj.m127357a("Only Data");
                String extraInfo = activeNetworkInfo.getExtraInfo();
                if (TextUtils.isEmpty(extraInfo)) {
                    return 0;
                }
                C31535ak.m127377d(extraInfo);
                C31535ak.m127370b(C31535ak.m127379e(extraInfo));
                return 0;
            }
            return -1;
        }
        return -1;
    }

    /* renamed from: e */
    public static void m127411e(String str) {
        C31534aj.m127355a(0, str);
    }

    /* renamed from: f */
    public static int m127412f() {
        int i11 = f121040c;
        if (i11 < 0 || i11 > f121039b) {
            return f121039b;
        }
        int i12 = i11 + 1;
        f121040c = i12;
        return i12;
    }

    /* renamed from: h */
    private static List<String> m127414h() throws SocketException {
        Enumeration<InetAddress> inetAddresses;
        ArrayList arrayList = new ArrayList();
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            if (networkInterfaces != null) {
                while (networkInterfaces.hasMoreElements()) {
                    NetworkInterface networkInterfaceNextElement = networkInterfaces.nextElement();
                    if (!networkInterfaceNextElement.isVirtual() && networkInterfaceNextElement.isUp() && (inetAddresses = networkInterfaceNextElement.getInetAddresses()) != null) {
                        while (inetAddresses.hasMoreElements()) {
                            InetAddress inetAddressNextElement = inetAddresses.nextElement();
                            if (!inetAddressNextElement.isLoopbackAddress() && !inetAddressNextElement.isLinkLocalAddress() && !inetAddressNextElement.isMulticastAddress() && !inetAddressNextElement.isAnyLocalAddress() && ((inetAddressNextElement instanceof Inet4Address) || (inetAddressNextElement instanceof Inet6Address))) {
                                arrayList.add(inetAddressNextElement.getHostAddress());
                            }
                        }
                    }
                }
            }
            return arrayList;
        } catch (SocketException e11) {
            C31534aj.m127356a(e11);
            return arrayList;
        }
    }

    /* renamed from: a */
    public static String m127389a(Context context) {
        return ((TelephonyManager) context.getSystemService("phone")).getSimOperator();
    }

    /* renamed from: b */
    public static String m127400b(String str, String str2, String str3) {
        return C31552n.m127478a(str, str2, str3);
    }

    /* renamed from: c */
    public static String m127406c(String str) {
        SM3Digest sM3Digest = new SM3Digest();
        byte[] bytes = str.getBytes(Charset.forName("UTF-8"));
        sM3Digest.update(bytes, 0, bytes.length);
        byte[] bArr = new byte[sM3Digest.getDigestSize()];
        sM3Digest.doFinal(bArr, 0);
        return C31559u.m127492a(bArr);
    }

    /* renamed from: d */
    public static int m127409d(String str) {
        try {
            byte[] address = InetAddress.getByName(str).getAddress();
            return (address[0] & 255) | ((address[3] & 255) << 24) | ((address[2] & 255) << 16) | ((address[1] & 255) << 8);
        } catch (UnknownHostException unused) {
            return -1;
        }
    }

    /* renamed from: g */
    public static String m127413g() {
        try {
            return m127394a(m127414h());
        } catch (JSONException unused) {
            return "{\"privateIp\":\"0.0.0.0\"}";
        }
    }

    /* renamed from: a */
    public static String m127390a(Context context, String str) {
        try {
            return m127401b(m127403b(context, str));
        } catch (Exception e11) {
            C31534aj.m127356a(e11);
            return "";
        }
    }

    /* renamed from: b */
    private static String m127401b(byte[] bArr) {
        try {
            SM3Digest sM3Digest = new SM3Digest();
            sM3Digest.update(bArr, 0, bArr.length);
            byte[] bArr2 = new byte[sM3Digest.getDigestSize()];
            sM3Digest.doFinal(bArr2, 0);
            return m127395a(bArr2);
        } catch (Exception e11) {
            C31534aj.m127356a(e11);
            return "";
        }
    }

    /* renamed from: a */
    public static String m127391a(Context context, String str, String str2) {
        try {
            return m127396a(m127403b(context, str), str2.toLowerCase());
        } catch (Exception e11) {
            C31534aj.m127356a(e11);
            return "";
        }
    }

    /* renamed from: b */
    public static void m127402b() {
        C31534aj.m127354a();
    }

    /* renamed from: a */
    public static String m127392a(String str) throws NoSuchAlgorithmException {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(new String(C31553o.m127484b("U0hBMjU2")));
            messageDigest.update(str.getBytes());
            byte[] bArrDigest = messageDigest.digest();
            StringBuffer stringBuffer = new StringBuffer("");
            for (int i11 = 0; i11 < bArrDigest.length; i11++) {
                int i12 = bArrDigest[i11];
                if (i12 < 0) {
                    i12 += 256;
                }
                if (i12 < 16) {
                    stringBuffer.append("0");
                }
                stringBuffer.append(Integer.toHexString(i12));
            }
            return stringBuffer.toString();
        } catch (NoSuchAlgorithmException e11) {
            C31534aj.m127356a(e11);
            return "";
        }
    }

    /* renamed from: b */
    private static byte[] m127403b(Context context, String str) throws PackageManager.NameNotFoundException {
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 64);
            if (packageInfo.packageName.equals(str)) {
                return packageInfo.signatures[0].toByteArray();
            }
            return null;
        } catch (Exception e11) {
            C31534aj.m127356a(e11);
            return null;
        }
    }

    /* renamed from: a */
    public static String m127393a(String str, String str2, String str3) {
        return C31552n.m127479b(str, str2, str3);
    }

    /* renamed from: a */
    private static String m127394a(List<String> list) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        StringBuffer stringBuffer = new StringBuffer();
        StringBuffer stringBuffer2 = new StringBuffer();
        if (list.size() != 0) {
            for (int i11 = 0; i11 < list.size(); i11++) {
                String str = list.get(i11);
                String strSubstring = str.substring(0, 3);
                try {
                    byte[] address = InetAddress.getByName(str).getAddress();
                    if (str.length() != 0) {
                        if (address.length == 4) {
                            if (!strSubstring.equals("127") && !strSubstring.equals("192")) {
                                stringBuffer.append(str);
                                stringBuffer.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                            }
                        } else if (!str.contains(C34306j.f129810a) && !"::1".equals(str)) {
                            stringBuffer2.append(str);
                            stringBuffer2.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                        }
                    }
                } catch (UnknownHostException e11) {
                    C31534aj.m127356a(e11);
                    return "{\"privateIp\":\"0.0.0.0\"}";
                }
            }
            if (stringBuffer.length() != 0 && '-' == stringBuffer.charAt(stringBuffer.length() - 1)) {
                StringBuffer stringBufferDeleteCharAt = stringBuffer.deleteCharAt(stringBuffer.length() - 1);
                int iMin = Math.min(stringBuffer2.length(), 5);
                for (int i12 = 0; i12 < iMin; i12++) {
                    jSONObject.put("privateIp", stringBufferDeleteCharAt);
                }
            }
            if (stringBuffer2.length() != 0 && '-' == stringBuffer2.charAt(stringBuffer2.length() - 1)) {
                StringBuffer stringBufferDeleteCharAt2 = stringBuffer2.deleteCharAt(stringBuffer2.length() - 1);
                int iMin2 = Math.min(stringBuffer2.length(), 5);
                for (int i13 = 0; i13 < iMin2; i13++) {
                    jSONObject.put("privateIp_v6", stringBufferDeleteCharAt2);
                }
            }
            if (jSONObject.length() > 0) {
                return jSONObject.toString();
            }
        }
        return "{\"privateIp\":\"0.0.0.0\"}";
    }

    /* renamed from: a */
    private static String m127395a(byte[] bArr) {
        String str = "";
        for (int i11 = 0; i11 < bArr.length; i11++) {
            if (i11 != 0) {
                str = str + Constants.COLON_SEPARATOR;
            }
            String hexString = Integer.toHexString(bArr[i11] & 255);
            if (hexString.length() == 1) {
                str = str + "0";
            }
            str = str + hexString;
        }
        return str;
    }

    /* renamed from: a */
    private static String m127396a(byte[] bArr, String str) {
        try {
            return m127395a(MessageDigest.getInstance(str).digest(bArr));
        } catch (Exception e11) {
            C31534aj.m127356a(e11);
            return "";
        }
    }

    /* renamed from: a */
    private static boolean m127397a(ConnectivityManager connectivityManager) throws NoSuchMethodException, SecurityException {
        try {
            Method declaredMethod = ConnectivityManager.class.getDeclaredMethod("getMobileDataEnabled", null);
            declaredMethod.setAccessible(true);
            return ((Boolean) declaredMethod.invoke(connectivityManager, null)).booleanValue();
        } catch (Exception e11) {
            C31534aj.m127356a(e11);
            return true;
        }
    }
}
