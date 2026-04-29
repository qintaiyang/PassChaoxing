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
import com.baidu.mshield.core.C4524a;
import com.baidu.mshield.p122b.p125c.C4510a;
import com.baidu.mshield.p122b.p127e.C4515a;
import com.baidu.mshield.p122b.p128f.C4518a;
import com.baidu.mshield.p122b.p128f.C4522e;
import com.baidu.mshield.sharedpreferences.C4535a;
import com.baidu.sec.privacy.p165e.C4801a;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.UUID;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.utility.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4540c {

    /* renamed from: a */
    public static String f12634a;

    /* renamed from: a */
    public static String m12252a(String str) {
        try {
            String str2 = new String(C4518a.m12045a(Base64.decode(str, 10), C4518a.m12044a(16)), "UTF-8");
            return !TextUtils.isEmpty(str2) ? str2 : "";
        } catch (Throwable th) {
            C4510a.m12009a(th);
            return "";
        }
    }

    /* renamed from: b */
    public static synchronized String m12255b(Context context) {
        try {
            if (!TextUtils.isEmpty(f12634a)) {
                return f12634a;
            }
            String strM12251a = m12251a(context, false);
            if (!TextUtils.isEmpty(strM12251a)) {
                f12634a = strM12251a;
                return strM12251a;
            }
            C4535a c4535aM12132a = C4535a.m12132a(context);
            String strM12202q = c4535aM12132a.m12202q();
            if (!TextUtils.isEmpty(strM12202q)) {
                try {
                    String strM12252a = m12252a(strM12202q);
                    if (!TextUtils.isEmpty(strM12252a)) {
                        f12634a = strM12252a;
                        return strM12252a;
                    }
                } catch (Throwable th) {
                    C4510a.m12009a(th);
                }
            }
            String strM12195n = c4535aM12132a.m12195n();
            if (!TextUtils.isEmpty(strM12195n)) {
                c4535aM12132a.m12182i(new String(Base64.encode(C4518a.m12046b(strM12195n.getBytes("UTF-8"), C4518a.m12044a(16)), 10), "UTF-8"));
                f12634a = strM12195n;
                return strM12195n;
            }
            String strM12256c = m12256c(context);
            String strM12258e = m12258e(context);
            if (TextUtils.isEmpty(strM12258e)) {
                strM12258e = "0";
            }
            String str = strM12256c + "|" + new StringBuffer(strM12258e).reverse().toString();
            String str2 = new String(Base64.encode(C4518a.m12046b(str.getBytes("UTF-8"), C4518a.m12044a(16)), 10), "UTF-8");
            String strM12195n2 = c4535aM12132a.m12195n();
            if (!TextUtils.isEmpty(strM12195n2)) {
                f12634a = strM12195n2;
                return strM12195n2;
            }
            c4535aM12132a.m12179h(str);
            c4535aM12132a.m12182i(str2);
            f12634a = str;
            return str;
        } catch (Throwable th2) {
            C4510a.m12009a(th2);
            return "";
        }
    }

    /* renamed from: c */
    public static String m12256c(Context context) {
        String strM12258e;
        String strM12250a = "";
        try {
            strM12258e = m12258e(context);
            try {
                strM12250a = m12250a(context);
            } catch (Throwable th) {
                th = th;
                C4510a.m12009a(th);
                return m12254a((strM12258e + strM12250a + UUID.randomUUID().toString()).getBytes(), true);
            }
        } catch (Throwable th2) {
            th = th2;
            strM12258e = "";
        }
        return m12254a((strM12258e + strM12250a + UUID.randomUUID().toString()).getBytes(), true);
    }

    /* renamed from: d */
    public static String m12257d(Context context) {
        try {
            try {
                if (TextUtils.isEmpty(C4801a.m13532a(context).m13548c("bd_setting_i", true))) {
                    m12258e(context);
                }
                TextUtils.isEmpty(m12258e(context));
                return "";
            } catch (Throwable th) {
                C4510a.m12009a(th);
                return "";
            }
        } catch (Exception unused) {
            return "";
        }
    }

    @SuppressLint({"MissingPermission"})
    /* renamed from: e */
    public static String m12258e(Context context) {
        return "";
    }

    /* renamed from: f */
    public static String m12259f(Context context) {
        return "";
    }

    /* renamed from: g */
    public static String m12260g(Context context) {
        try {
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            DisplayMetrics displayMetrics = new DisplayMetrics();
            defaultDisplay.getMetrics(displayMetrics);
            if (displayMetrics.widthPixels < displayMetrics.heightPixels) {
                return displayMetrics.widthPixels + "*" + displayMetrics.heightPixels;
            }
            return displayMetrics.heightPixels + "*" + displayMetrics.widthPixels;
        } catch (Throwable th) {
            C4510a.m12009a(th);
            return "";
        }
    }

    /* renamed from: h */
    public static String m12261h(Context context) {
        try {
            C4535a c4535aM12132a = C4535a.m12132a(context);
            String strM12171f = c4535aM12132a.m12171f();
            if (!TextUtils.isEmpty(strM12171f)) {
                return strM12171f;
            }
            if (Build.VERSION.SDK_INT > 25) {
                return "";
            }
            String strM12258e = m12258e(context);
            String strM12250a = m12250a(context);
            if (TextUtils.isEmpty(strM12258e) && TextUtils.isEmpty(strM12250a)) {
                return "";
            }
            byte[] bytes = (strM12258e + ":" + strM12250a).getBytes();
            for (int i9 = 0; i9 < bytes.length; i9++) {
                bytes[i9] = (byte) (bytes[i9] ^ 246);
            }
            String strM12062c = C4522e.m12062c(bytes);
            if (TextUtils.isEmpty(strM12062c)) {
                return "";
            }
            c4535aM12132a.m12200o(strM12062c);
            return strM12062c;
        } catch (Throwable th) {
            C4510a.m12009a(th);
            return "";
        }
    }

    /* renamed from: i */
    public static String m12262i(Context context) {
        try {
            if (TextUtils.isEmpty(C4515a.m12039d(context, "bd_setting_i"))) {
                m12258e(context);
            }
            TextUtils.isEmpty(m12258e(context));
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
    public static String m12263j(Context context) {
        String strM13548c;
        String strM13548c2;
        try {
            String strM12250a = m12250a(context);
            try {
                strM13548c = C4801a.m13532a(context).m13548c("bd_setting_i", true);
            } catch (Throwable th) {
                th = th;
                strM13548c = "";
            }
            try {
                if (TextUtils.isEmpty(strM13548c)) {
                    strM13548c = m12258e(context);
                }
            } catch (Throwable th2) {
                th = th2;
                C4510a.m12009a(th);
                strM13548c2 = C4801a.m13532a(context).m13548c("com.baidu.deviceid", true);
                if (TextUtils.isEmpty(strM13548c2)) {
                }
                if (strM13548c2 != null) {
                }
            }
            strM13548c2 = C4801a.m13532a(context).m13548c("com.baidu.deviceid", true);
            if (TextUtils.isEmpty(strM13548c2)) {
                strM13548c2 = C4801a.m13532a(context).m13548c(m12254a(("com.baidu" + strM13548c + strM12250a).getBytes(), true), true);
            }
            if (strM13548c2 != null) {
                return "";
            }
            String strM12258e = m12258e(context);
            if (TextUtils.isEmpty(strM12258e)) {
                strM12258e = "0";
            }
            return strM13548c2 + "|" + new StringBuffer(strM12258e).reverse().toString();
        } catch (Throwable unused) {
            return "";
        }
    }

    /* renamed from: a */
    public static String m12250a(Context context) {
        return C4524a.m12068a("arid");
    }

    /* renamed from: a */
    public static String m12254a(byte[] bArr, boolean z9) throws NoSuchAlgorithmException {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.reset();
            messageDigest.update(bArr);
            return m12253a(messageDigest.digest(), "", z9);
        } catch (NoSuchAlgorithmException e10) {
            C4510a.m12009a(e10);
            return null;
        }
    }

    /* renamed from: a */
    public static String m12253a(byte[] bArr, String str, boolean z9) {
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
    public static String m12249a() {
        return Build.DISPLAY;
    }

    /* renamed from: a */
    public static String m12251a(Context context, boolean z9) {
        try {
            Bundle bundleM12278a = C4544g.m12278a(context, "getRemoteZid", null, z9, null, false);
            if (bundleM12278a == null) {
                return "";
            }
            String string = bundleM12278a.getString("_zid");
            return !TextUtils.isEmpty(string) ? string : "";
        } catch (Throwable th) {
            C4538a.m12229a(th);
            return "";
        }
    }
}
