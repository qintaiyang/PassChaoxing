package com.baidu.mshield.utility;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.baidu.mshield.core.C5050a;
import com.baidu.mshield.p155b.p158c.C5036a;
import com.baidu.mshield.p155b.p160e.C5041a;
import com.baidu.mshield.p155b.p161f.C5044a;
import com.baidu.mshield.p155b.p161f.C5048e;
import com.baidu.mshield.sharedpreferences.C5061a;
import com.baidu.sec.privacy.p198e.C5327a;
import com.xiaomi.mipush.sdk.Constants;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.UUID;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.utility.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C5066c {

    /* renamed from: a */
    public static String f14361a;

    /* renamed from: a */
    public static String m15533a(String str) {
        try {
            String str2 = new String(C5044a.m15326a(Base64.decode(str, 10), C5044a.m15325a(16)), "UTF-8");
            return !TextUtils.isEmpty(str2) ? str2 : "";
        } catch (Throwable th2) {
            C5036a.m15290a(th2);
            return "";
        }
    }

    /* renamed from: b */
    public static synchronized String m15536b(Context context) {
        try {
            if (!TextUtils.isEmpty(f14361a)) {
                return f14361a;
            }
            String strM15532a = m15532a(context, false);
            if (!TextUtils.isEmpty(strM15532a)) {
                f14361a = strM15532a;
                return strM15532a;
            }
            C5061a c5061aM15413a = C5061a.m15413a(context);
            String strM15483q = c5061aM15413a.m15483q();
            if (!TextUtils.isEmpty(strM15483q)) {
                try {
                    String strM15533a = m15533a(strM15483q);
                    if (!TextUtils.isEmpty(strM15533a)) {
                        f14361a = strM15533a;
                        return strM15533a;
                    }
                } catch (Throwable th2) {
                    C5036a.m15290a(th2);
                }
            }
            String strM15476n = c5061aM15413a.m15476n();
            if (!TextUtils.isEmpty(strM15476n)) {
                c5061aM15413a.m15463i(new String(Base64.encode(C5044a.m15327b(strM15476n.getBytes("UTF-8"), C5044a.m15325a(16)), 10), "UTF-8"));
                f14361a = strM15476n;
                return strM15476n;
            }
            String strM15537c = m15537c(context);
            String strM15539e = m15539e(context);
            if (TextUtils.isEmpty(strM15539e)) {
                strM15539e = "0";
            }
            String str = strM15537c + "|" + new StringBuffer(strM15539e).reverse().toString();
            String str2 = new String(Base64.encode(C5044a.m15327b(str.getBytes("UTF-8"), C5044a.m15325a(16)), 10), "UTF-8");
            String strM15476n2 = c5061aM15413a.m15476n();
            if (!TextUtils.isEmpty(strM15476n2)) {
                f14361a = strM15476n2;
                return strM15476n2;
            }
            c5061aM15413a.m15460h(str);
            c5061aM15413a.m15463i(str2);
            f14361a = str;
            return str;
        } catch (Throwable th3) {
            C5036a.m15290a(th3);
            return "";
        }
    }

    /* renamed from: c */
    public static String m15537c(Context context) {
        String strM15539e;
        String strM15531a = "";
        try {
            strM15539e = m15539e(context);
            try {
                strM15531a = m15531a(context);
            } catch (Throwable th2) {
                th = th2;
                C5036a.m15290a(th);
                return m15535a((strM15539e + strM15531a + UUID.randomUUID().toString()).getBytes(), true);
            }
        } catch (Throwable th3) {
            th = th3;
            strM15539e = "";
        }
        return m15535a((strM15539e + strM15531a + UUID.randomUUID().toString()).getBytes(), true);
    }

    /* renamed from: d */
    public static String m15538d(Context context) {
        try {
            try {
                if (TextUtils.isEmpty(C5327a.m16813a(context).m16829c("bd_setting_i", true))) {
                    m15539e(context);
                }
                TextUtils.isEmpty(m15539e(context));
                return "";
            } catch (Throwable th2) {
                C5036a.m15290a(th2);
                return "";
            }
        } catch (Exception unused) {
            return "";
        }
    }

    @SuppressLint({"MissingPermission"})
    /* renamed from: e */
    public static String m15539e(Context context) {
        return "";
    }

    /* renamed from: f */
    public static String m15540f(Context context) {
        return "";
    }

    /* renamed from: g */
    public static String m15541g(Context context) {
        try {
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            DisplayMetrics displayMetrics = new DisplayMetrics();
            defaultDisplay.getMetrics(displayMetrics);
            if (displayMetrics.widthPixels < displayMetrics.heightPixels) {
                return displayMetrics.widthPixels + "*" + displayMetrics.heightPixels;
            }
            return displayMetrics.heightPixels + "*" + displayMetrics.widthPixels;
        } catch (Throwable th2) {
            C5036a.m15290a(th2);
            return "";
        }
    }

    /* renamed from: h */
    public static String m15542h(Context context) {
        try {
            C5061a c5061aM15413a = C5061a.m15413a(context);
            String strM15452f = c5061aM15413a.m15452f();
            if (!TextUtils.isEmpty(strM15452f)) {
                return strM15452f;
            }
            if (Build.VERSION.SDK_INT > 25) {
                return "";
            }
            String strM15539e = m15539e(context);
            String strM15531a = m15531a(context);
            if (TextUtils.isEmpty(strM15539e) && TextUtils.isEmpty(strM15531a)) {
                return "";
            }
            byte[] bytes = (strM15539e + Constants.COLON_SEPARATOR + strM15531a).getBytes();
            for (int i11 = 0; i11 < bytes.length; i11++) {
                bytes[i11] = (byte) (bytes[i11] ^ 246);
            }
            String strM15343c = C5048e.m15343c(bytes);
            if (TextUtils.isEmpty(strM15343c)) {
                return "";
            }
            c5061aM15413a.m15481o(strM15343c);
            return strM15343c;
        } catch (Throwable th2) {
            C5036a.m15290a(th2);
            return "";
        }
    }

    /* renamed from: i */
    public static String m15543i(Context context) {
        try {
            if (TextUtils.isEmpty(C5041a.m15320d(context, "bd_setting_i"))) {
                m15539e(context);
            }
            TextUtils.isEmpty(m15539e(context));
        } catch (Throwable unused) {
        }
        return "";
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0036 A[Catch: all -> 0x008e, TryCatch #2 {all -> 0x008e, blocks: (B:3:0x0003, B:15:0x0025, B:17:0x0036, B:20:0x005e, B:23:0x006b, B:14:0x0022), top: B:30:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005e A[Catch: all -> 0x008e, TRY_LEAVE, TryCatch #2 {all -> 0x008e, blocks: (B:3:0x0003, B:15:0x0025, B:17:0x0036, B:20:0x005e, B:23:0x006b, B:14:0x0022), top: B:30:0x0003 }] */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m15544j(Context context) {
        String strM16829c;
        String strM16829c2;
        try {
            String strM15531a = m15531a(context);
            try {
                strM16829c = C5327a.m16813a(context).m16829c("bd_setting_i", true);
            } catch (Throwable th2) {
                th = th2;
                strM16829c = "";
            }
            try {
                if (TextUtils.isEmpty(strM16829c)) {
                    strM16829c = m15539e(context);
                }
            } catch (Throwable th3) {
                th = th3;
                C5036a.m15290a(th);
                strM16829c2 = C5327a.m16813a(context).m16829c("com.baidu.deviceid", true);
                if (TextUtils.isEmpty(strM16829c2)) {
                }
                if (strM16829c2 != null) {
                }
            }
            strM16829c2 = C5327a.m16813a(context).m16829c("com.baidu.deviceid", true);
            if (TextUtils.isEmpty(strM16829c2)) {
                strM16829c2 = C5327a.m16813a(context).m16829c(m15535a(("com.baidu" + strM16829c + strM15531a).getBytes(), true), true);
            }
            if (strM16829c2 != null) {
                return "";
            }
            String strM15539e = m15539e(context);
            if (TextUtils.isEmpty(strM15539e)) {
                strM15539e = "0";
            }
            return strM16829c2 + "|" + new StringBuffer(strM15539e).reverse().toString();
        } catch (Throwable unused) {
            return "";
        }
    }

    /* renamed from: a */
    public static String m15531a(Context context) {
        return C5050a.m15349a("arid");
    }

    /* renamed from: a */
    public static String m15535a(byte[] bArr, boolean z11) throws NoSuchAlgorithmException {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.reset();
            messageDigest.update(bArr);
            return m15534a(messageDigest.digest(), "", z11);
        } catch (NoSuchAlgorithmException e11) {
            C5036a.m15290a(e11);
            return null;
        }
    }

    /* renamed from: a */
    public static String m15534a(byte[] bArr, String str, boolean z11) {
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
    public static String m15530a() {
        return Build.DISPLAY;
    }

    /* renamed from: a */
    public static String m15532a(Context context, boolean z11) {
        try {
            Bundle bundleM15559a = C5070g.m15559a(context, "getRemoteZid", null, z11, null, false);
            if (bundleM15559a == null) {
                return "";
            }
            String string = bundleM15559a.getString("_zid");
            return !TextUtils.isEmpty(string) ? string : "";
        } catch (Throwable th2) {
            C5064a.m15510a(th2);
            return "";
        }
    }
}
