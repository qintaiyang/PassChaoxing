package p774n2;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.WifiManager;
import android.text.TextUtils;
import com.alipay.sdk.util.EnumC4502e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: n2.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C37846b {

    /* renamed from: b */
    public static final String f139744b = "00:00:00:00:00:00";

    /* renamed from: c */
    public static C37846b f139745c;

    /* renamed from: a */
    public String f139746a;

    public C37846b(Context context) {
        String macAddress;
        try {
            try {
                macAddress = ((WifiManager) context.getApplicationContext().getSystemService("wifi")).getConnectionInfo().getMacAddress();
                this.f139746a = macAddress;
            } catch (Exception e11) {
                C37848d.m155690e(e11);
                if (TextUtils.isEmpty(this.f139746a)) {
                }
            }
            if (TextUtils.isEmpty(macAddress)) {
                this.f139746a = f139744b;
            }
        } catch (Throwable th2) {
            if (TextUtils.isEmpty(this.f139746a)) {
                this.f139746a = f139744b;
            }
            throw th2;
        }
    }

    /* renamed from: d */
    public static C37846b m155678d(Context context) {
        if (f139745c == null) {
            f139745c = new C37846b(context);
        }
        return f139745c;
    }

    /* renamed from: f */
    public static String m155679f(Context context) {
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
    public String m155682c() {
        return "000000000000000";
    }

    /* renamed from: e */
    public String m155683e() {
        return "000000000000000";
    }

    /* renamed from: h */
    public String m155684h() {
        return this.f139746a;
    }

    /* renamed from: b */
    public static String m155677b(Context context) {
        return m155678d(context).m155681a().substring(0, 8);
    }

    /* renamed from: g */
    public static EnumC4502e m155680g(Context context) {
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getApplicationContext().getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo != null && activeNetworkInfo.getType() == 0) {
                return EnumC4502e.m12028a(activeNetworkInfo.getSubtype());
            }
            if (activeNetworkInfo != null && activeNetworkInfo.getType() == 1) {
                return EnumC4502e.WIFI;
            }
            return EnumC4502e.NONE;
        } catch (Exception unused) {
            return EnumC4502e.NONE;
        }
    }

    /* renamed from: a */
    public String m155681a() {
        String str = m155682c() + "|";
        String strM155683e = m155683e();
        if (TextUtils.isEmpty(strM155683e)) {
            return str + "000000000000000";
        }
        return str + strM155683e;
    }
}
