package com.ksyun.media.player.misc;

import android.content.Context;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import com.xiaomi.mipush.sdk.Constants;
import java.net.URLEncoder;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import uz.C40592d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.ksyun.media.player.misc.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28286e {

    /* renamed from: a */
    private static C28286e f106758a = null;

    /* renamed from: b */
    private static final String f106759b = "ffffffffff";

    /* renamed from: c */
    private String f106760c;

    /* renamed from: d */
    private String f106761d;

    /* renamed from: e */
    private String f106762e;

    /* renamed from: f */
    private String f106763f;

    /* renamed from: g */
    private Context f106764g;

    /* renamed from: a */
    public static C28286e m113700a() {
        C28286e c28286e;
        synchronized (C28286e.class) {
            try {
                if (f106758a == null) {
                    f106758a = new C28286e();
                }
                c28286e = f106758a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c28286e;
    }

    /* renamed from: b */
    public String m113710b() {
        return this.f106760c;
    }

    /* renamed from: c */
    public String m113711c() {
        return this.f106761d;
    }

    /* renamed from: b */
    private String m113701b(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return URLEncoder.encode(new String(str.getBytes(), "UTF-8"), "UTF-8");
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: c */
    private boolean m113702c(String str) {
        Context context = this.f106764g;
        return context != null && context.checkCallingOrSelfPermission(str) == 0;
    }

    /* renamed from: h */
    private String m113703h() {
        TelephonyManager telephonyManager;
        if (this.f106764g != null && m113702c("android.permission.READ_PHONE_STATE") && (telephonyManager = (TelephonyManager) this.f106764g.getSystemService("phone")) != null) {
            try {
                return telephonyManager.getDeviceId();
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        return null;
    }

    /* renamed from: i */
    private String m113704i() {
        Context context = this.f106764g;
        if (context == null) {
            return null;
        }
        return Settings.Secure.getString(context.getContentResolver(), SocializeProtocolConstants.PROTOCOL_KEY_ANDROID_ID);
    }

    /* renamed from: j */
    private String m113705j() {
        if (this.f106764g == null || !m113702c("android.permission.ACCESS_WIFI_STATE")) {
            return null;
        }
        return ((WifiManager) this.f106764g.getSystemService("wifi")).getConnectionInfo().getMacAddress();
    }

    /* renamed from: k */
    private String m113706k() throws ClassNotFoundException {
        if (this.f106764g == null) {
            return null;
        }
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod(C40592d.f148095f, String.class, String.class).invoke(cls, "ro.serialno", "unknown");
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: d */
    public String m113712d() {
        return this.f106762e;
    }

    /* renamed from: e */
    public String m113713e() {
        return this.f106763f;
    }

    /* renamed from: f */
    public String m113714f() {
        if (this.f106764g == null) {
            return null;
        }
        return m113701b(this.f106764g.getPackageName() + ';' + Build.VERSION.RELEASE + ';' + Build.MODEL);
    }

    /* renamed from: g */
    public String m113715g() throws ClassNotFoundException {
        if (this.f106764g == null) {
            return null;
        }
        String strM113703h = m113703h();
        boolean zIsEmpty = TextUtils.isEmpty(strM113703h);
        String str = f106759b;
        if (zIsEmpty) {
            strM113703h = f106759b;
        }
        String strM113704i = m113704i();
        if (TextUtils.isEmpty(strM113704i)) {
            strM113704i = f106759b;
        }
        String strM113706k = m113706k();
        if (!TextUtils.isEmpty(strM113706k)) {
            str = strM113706k;
        }
        return m113701b(strM113703h + Constants.ACCEPT_TIME_SEPARATOR_SERVER + m113707a(str + strM113704i));
    }

    private C28286e() {
    }

    /* renamed from: a */
    public void m113708a(Context context) {
        this.f106764g = context;
    }

    /* renamed from: a */
    public void m113709a(String str, String str2, String str3, String str4) {
        this.f106760c = m113701b(str);
        this.f106761d = m113701b(str2);
        this.f106762e = m113701b(str3);
        this.f106763f = m113701b(str4);
    }

    /* renamed from: a */
    public String m113707a(String str) {
        try {
            byte[] bArrDigest = MessageDigest.getInstance("MD5").digest(str.getBytes());
            StringBuilder sb2 = new StringBuilder(bArrDigest.length * 2);
            for (byte b11 : bArrDigest) {
                int i11 = b11 & 255;
                if (i11 < 16) {
                    sb2.append("0");
                }
                sb2.append(Integer.toHexString(i11));
            }
            return sb2.toString();
        } catch (NoSuchAlgorithmException e11) {
            throw new RuntimeException("Huh, MD5 should be supported?", e11);
        }
    }
}
