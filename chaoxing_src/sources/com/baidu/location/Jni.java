package com.baidu.location;

import com.xiaomi.mipush.sdk.Constants;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class Jni {

    /* renamed from: a */
    private static int f10423a = 0;

    /* renamed from: b */
    private static int f10424b = 1;

    /* renamed from: c */
    private static int f10425c = 2;

    /* renamed from: d */
    private static int f10426d = 11;

    /* renamed from: e */
    private static int f10427e = 12;

    /* renamed from: f */
    private static int f10428f = 13;

    /* renamed from: g */
    private static int f10429g = 14;

    /* renamed from: h */
    private static int f10430h = 15;

    /* renamed from: i */
    private static int f10431i = 1024;

    /* renamed from: j */
    private static boolean f10432j;

    /* renamed from: a */
    private static native String m12760a(byte[] bArr, int i11);

    /* renamed from: b */
    private static native String m12761b(double d11, double d12, int i11, int i12);

    /* renamed from: c */
    private static native String m12762c(byte[] bArr, int i11);

    /* renamed from: ee */
    private static native String m12763ee(String str, int i11);

    private static native String encodeNotLimit(String str, int i11);

    private static native double gsr(float f11, double d11, double d12);

    private static native String ldkaiv();

    private static native long murmur(String str);

    static {
        try {
            System.loadLibrary("locSDK8b");
        } catch (UnsatisfiedLinkError e11) {
            e11.printStackTrace();
            f10432j = true;
        }
    }

    public static double[] coorEncrypt(double d11, double d12, String str) {
        double[] dArr = {0.0d, 0.0d};
        if (f10432j) {
            return dArr;
        }
        try {
            String[] strArrSplit = m12761b(d11, d12, str.equals("gcj2wgs") ? 16 : str.equals("bd09") ? f10423a : str.equals("bd09ll") ? f10424b : str.equals("gcj02") ? f10425c : str.equals(BDLocation.BDLOCATION_WGS84_TO_GCJ02) ? f10426d : str.equals(BDLocation.BDLOCATION_BD09_TO_GCJ02) ? f10427e : str.equals(BDLocation.BDLOCATION_BD09LL_TO_GCJ02) ? f10428f : str.equals("wgs842mc") ? f10430h : -1, 132456).split(Constants.COLON_SEPARATOR);
            dArr[0] = Double.parseDouble(strArrSplit[0]);
            dArr[1] = Double.parseDouble(strArrSplit[1]);
            return dArr;
        } catch (Throwable unused) {
            dArr[0] = 0.0d;
            dArr[1] = 0.0d;
            return dArr;
        }
    }

    public static String en1(String str) {
        if (f10432j) {
            return "err!";
        }
        if (str == null) {
            return "null";
        }
        byte[] bytes = str.getBytes();
        byte[] bArr = new byte[f10431i];
        int length = bytes.length;
        if (length > 740) {
            length = 740;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12++) {
            byte b11 = bytes[i12];
            if (b11 != 0) {
                bArr[i11] = b11;
                i11++;
            }
        }
        try {
            return m12760a(bArr, 132456);
        } catch (UnsatisfiedLinkError e11) {
            e11.printStackTrace();
            return "err!";
        }
    }

    public static String encode(String str) {
        if (f10432j) {
            return "err!";
        }
        return en1(str) + "|tp=3";
    }

    public static String encode2(String str) {
        if (f10432j) {
            return "err!";
        }
        if (str == null) {
            return "null";
        }
        try {
            return m12762c(str.getBytes(), 132456);
        } catch (UnsatisfiedLinkError e11) {
            e11.printStackTrace();
            return "err!";
        }
    }

    public static Long encode3(String str) {
        String str2;
        if (f10432j) {
            return null;
        }
        try {
            str2 = new String(str.getBytes(), "UTF-8");
        } catch (Exception unused) {
            str2 = "";
        }
        try {
            return Long.valueOf(murmur(str2));
        } catch (UnsatisfiedLinkError e11) {
            e11.printStackTrace();
            return null;
        }
    }

    public static String encodeOfflineLocationUpdateRequest(String str) {
        String str2;
        String strEncodeNotLimit = "err!";
        if (f10432j) {
            return "err!";
        }
        try {
            str2 = new String(str.getBytes(), "UTF-8");
        } catch (Exception unused) {
            str2 = "";
        }
        try {
            strEncodeNotLimit = encodeNotLimit(str2, 132456);
        } catch (UnsatisfiedLinkError e11) {
            e11.printStackTrace();
        }
        return strEncodeNotLimit + "|tp=3";
    }

    public static String encodeTp4(String str) {
        String str2;
        String strM12763ee = "err!";
        if (f10432j) {
            return "err!";
        }
        try {
            str2 = new String(str.getBytes(), "UTF-8");
        } catch (Exception unused) {
            str2 = "";
        }
        try {
            strM12763ee = m12763ee(str2, 132456);
        } catch (UnsatisfiedLinkError e11) {
            e11.printStackTrace();
        }
        return strM12763ee + "|tp=4";
    }

    public static String encodeTp4NoTag(String str) {
        String str2;
        if (f10432j) {
            return "err!";
        }
        try {
            str2 = new String(str.getBytes(), "UTF-8");
        } catch (Exception unused) {
            str2 = "";
        }
        try {
            return m12763ee(str2, 132456);
        } catch (UnsatisfiedLinkError e11) {
            e11.printStackTrace();
            return "err!";
        }
    }

    public static double getGpsSwiftRadius(float f11, double d11, double d12) {
        if (f10432j) {
            return 0.0d;
        }
        try {
            return gsr(f11, d11, d12);
        } catch (UnsatisfiedLinkError unused) {
            return 0.0d;
        }
    }

    public static String getldkaiv() {
        if (f10432j) {
            return null;
        }
        try {
            return ldkaiv();
        } catch (UnsatisfiedLinkError e11) {
            e11.printStackTrace();
            return null;
        }
    }
}
