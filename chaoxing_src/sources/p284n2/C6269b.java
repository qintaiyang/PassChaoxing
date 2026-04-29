package p284n2;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.WifiManager;
import android.text.TextUtils;
import com.alipay.sdk.util.EnumC3976e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: n2.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6269b {

    /* renamed from: b */
    public static final String f19285b = "00:00:00:00:00:00";

    /* renamed from: c */
    public static C6269b f19286c;

    /* renamed from: a */
    public String f19287a;

    public C6269b(Context context) {
        String macAddress;
        try {
            try {
                macAddress = ((WifiManager) context.getApplicationContext().getSystemService("wifi")).getConnectionInfo().getMacAddress();
                this.f19287a = macAddress;
            } catch (Exception e10) {
                C6271d.m20878e(e10);
                if (TextUtils.isEmpty(this.f19287a)) {
                }
            }
            if (TextUtils.isEmpty(macAddress)) {
                this.f19287a = f19285b;
            }
        } catch (Throwable th) {
            if (TextUtils.isEmpty(this.f19287a)) {
                this.f19287a = f19285b;
            }
            throw th;
        }
    }

    /* renamed from: d */
    public static C6269b m20866d(Context context) {
        if (f19286c == null) {
            f19286c = new C6269b(context);
        }
        return f19286c;
    }

    /* renamed from: f */
    public static String m20867f(Context context) {
        if (context == null) {
            return "";
        }
        try {
            return context.getResources().getConfiguration().locale.toString();
        } catch (Throwable unused) {
            return "";
        }
    }

    /* renamed from: c */
    public String m20870c() {
        return "000000000000000";
    }

    /* renamed from: e */
    public String m20871e() {
        return "000000000000000";
    }

    /* renamed from: h */
    public String m20872h() {
        return this.f19287a;
    }

    /* renamed from: b */
    public static String m20865b(Context context) {
        return m20866d(context).m20869a().substring(0, 8);
    }

    /* renamed from: g */
    public static EnumC3976e m20868g(Context context) {
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getApplicationContext().getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo != null && activeNetworkInfo.getType() == 0) {
                return EnumC3976e.m8746a(activeNetworkInfo.getSubtype());
            }
            if (activeNetworkInfo != null && activeNetworkInfo.getType() == 1) {
                return EnumC3976e.WIFI;
            }
            return EnumC3976e.NONE;
        } catch (Exception unused) {
            return EnumC3976e.NONE;
        }
    }

    /* renamed from: a */
    public String m20869a() {
        String str = m20870c() + "|";
        String strM20871e = m20871e();
        if (TextUtils.isEmpty(strM20871e)) {
            return str + "000000000000000";
        }
        return str + strM20871e;
    }
}
