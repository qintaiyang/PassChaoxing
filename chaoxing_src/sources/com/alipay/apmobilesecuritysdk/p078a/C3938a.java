package com.alipay.apmobilesecuritysdk.p078a;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Environment;
import anet.channel.strategy.dispatch.DispatchConstants;
import com.alipay.apmobilesecuritysdk.common.C3942a;
import com.alipay.apmobilesecuritysdk.otherid.UmidSdkWrapper;
import com.alipay.apmobilesecuritysdk.p079b.C3939a;
import com.alipay.apmobilesecuritysdk.p080c.C3940a;
import com.alipay.apmobilesecuritysdk.p080c.C3941b;
import com.alipay.apmobilesecuritysdk.p081d.C3947e;
import com.alipay.apmobilesecuritysdk.p082e.C3948a;
import com.alipay.apmobilesecuritysdk.p082e.C3949b;
import com.alipay.apmobilesecuritysdk.p082e.C3950c;
import com.alipay.apmobilesecuritysdk.p082e.C3951d;
import com.alipay.apmobilesecuritysdk.p082e.C3954g;
import com.alipay.apmobilesecuritysdk.p082e.C3955h;
import com.alipay.apmobilesecuritysdk.p082e.C3956i;
import java.io.File;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Map;
import p180d2.C5693b;
import p319q2.C6671a;
import p340s2.C7174c;
import p360u2.C7362b;
import p370v2.C7421d;
import p390x2.C7743c;
import p390x2.C7744d;
import p400y2.InterfaceC7801a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alipay.apmobilesecuritysdk.a.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3938a {

    /* renamed from: a */
    public Context f7868a;

    /* renamed from: b */
    public C3939a f7869b = C3939a.m8595a();

    /* renamed from: c */
    public int f7870c = 4;

    /* renamed from: b */
    public static String m8591b(Context context) {
        try {
            String strM8667b = C3956i.m8667b();
            if (!C6671a.m22033d(strM8667b)) {
                return strM8667b;
            }
            C3950c c3950cM8627b = C3951d.m8627b(context);
            if (c3950cM8627b != null) {
                C3956i.m8664a(c3950cM8627b);
                String str = c3950cM8627b.f7878a;
                if (C6671a.m22036g(str)) {
                    return str;
                }
            }
            C3949b c3949bM8620b = C3948a.m8620b(context);
            if (c3949bM8620b == null) {
                return "";
            }
            C3956i.m8663a(c3949bM8620b);
            String str2 = c3949bM8620b.f7875a;
            return C6671a.m22036g(str2) ? str2 : "";
        } catch (Throwable unused) {
            return "";
        }
    }

    /* renamed from: a */
    public final int m8594a(Map<String, String> map) {
        boolean z9;
        String str;
        try {
            C3940a.m8599a(this.f7868a, C6671a.m22032c(map, "tid", ""), C6671a.m22032c(map, C5693b.f17695g, ""), m8588a(this.f7868a));
            String strM22032c = C6671a.m22032c(map, DispatchConstants.APP_NAME, "");
            m8593b();
            m8591b(this.f7868a);
            m8589a(this.f7868a, strM22032c);
            C3956i.m8662a();
            int i9 = 0;
            if (m8590a() || C3942a.m8603a(this.f7868a)) {
                z9 = C6671a.m22033d(m8589a(this.f7868a, strM22032c)) || C6671a.m22033d(m8591b(this.f7868a));
            } else {
                C3947e.m8612a();
                if (C6671a.m22034e(C3947e.m8613b(this.f7868a, map), C3956i.m8669c())) {
                    String strM22032c2 = C6671a.m22032c(map, "tid", "");
                    String strM22032c3 = C6671a.m22032c(map, C5693b.f17695g, "");
                    if ((C6671a.m22036g(strM22032c2) && !C6671a.m22034e(strM22032c2, C3956i.m8671d())) || ((C6671a.m22036g(strM22032c3) && !C6671a.m22034e(strM22032c3, C3956i.m8673e())) || !C3956i.m8666a(this.f7868a, strM22032c) || C6671a.m22033d(m8589a(this.f7868a, strM22032c)) || C6671a.m22033d(m8591b(this.f7868a)))) {
                    }
                }
            }
            Context context = this.f7868a;
            C7174c.m24022e();
            C3955h.m8650b(context, String.valueOf(C7174c.m24001B()));
            if (z9) {
                new C3941b();
                UmidSdkWrapper.startUmidTaskSync(this.f7868a, C3939a.m8595a().m8597b());
                C7743c c7743cM8592b = m8592b(map);
                int iM25374c = c7743cM8592b != null ? c7743cM8592b.m25374c() : 2;
                if (iM25374c == 1) {
                    C3955h.m8648a(this.f7868a, c7743cM8592b.m25373b());
                    C3955h.m8654d(this.f7868a, c7743cM8592b.m25372a());
                    C3955h.m8656e(this.f7868a, c7743cM8592b.f23783g);
                    C3955h.m8645a(this.f7868a, c7743cM8592b.f23784h);
                    C3955h.m8658f(this.f7868a, c7743cM8592b.f23785i);
                    C3955h.m8659g(this.f7868a, c7743cM8592b.f23787k);
                    C3956i.m8670c(C3947e.m8613b(this.f7868a, map));
                    C3956i.m8665a(strM22032c, c7743cM8592b.f23780d);
                    C3956i.m8668b(c7743cM8592b.f23779c);
                    C3956i.m8672d(c7743cM8592b.f23786j);
                    String strM22032c4 = C6671a.m22032c(map, "tid", "");
                    if (!C6671a.m22036g(strM22032c4) || C6671a.m22034e(strM22032c4, C3956i.m8671d())) {
                        strM22032c4 = C3956i.m8671d();
                    } else {
                        C3956i.m8674e(strM22032c4);
                    }
                    C3956i.m8674e(strM22032c4);
                    String strM22032c5 = C6671a.m22032c(map, C5693b.f17695g, "");
                    if (!C6671a.m22036g(strM22032c5) || C6671a.m22034e(strM22032c5, C3956i.m8673e())) {
                        strM22032c5 = C3956i.m8673e();
                    } else {
                        C3956i.m8676f(strM22032c5);
                    }
                    C3956i.m8676f(strM22032c5);
                    C3956i.m8662a();
                    C3951d.m8625a(this.f7868a, C3956i.m8677g());
                    C3951d.m8623a();
                    C3948a.m8618a(this.f7868a, new C3949b(C3956i.m8667b(), C3956i.m8669c(), C3956i.m8675f()));
                    C3948a.m8616a();
                    C3954g.m8643a(this.f7868a, strM22032c, C3956i.m8661a(strM22032c));
                    C3954g.m8641a();
                    C3955h.m8646a(this.f7868a, strM22032c, System.currentTimeMillis());
                } else if (iM25374c != 3) {
                    if (c7743cM8592b != null) {
                        str = "Server error, result:" + c7743cM8592b.f23773b;
                    } else {
                        str = "Server error, returned null";
                    }
                    C3940a.m8600a(str);
                    if (C6671a.m22033d(m8589a(this.f7868a, strM22032c))) {
                        i9 = 4;
                    }
                } else {
                    i9 = 1;
                }
            }
            this.f7870c = i9;
            InterfaceC7801a interfaceC7801aM24861c = C7421d.m24861c(this.f7868a, this.f7869b.m8598c());
            Context context2 = this.f7868a;
            ConnectivityManager connectivityManager = (ConnectivityManager) context2.getSystemService("connectivity");
            NetworkInfo activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
            if (activeNetworkInfo != null && activeNetworkInfo.isConnected() && activeNetworkInfo.getType() == 1 && C3955h.m8652c(context2)) {
                new C7362b(context2.getFilesDir().getAbsolutePath() + "/log/ap", interfaceC7801aM24861c).m24574b();
            }
        } catch (Exception e10) {
            C3940a.m8601a(e10);
        }
        return this.f7870c;
    }

    /* renamed from: a */
    public static String m8588a(Context context) {
        String strM8591b = m8591b(context);
        return C6671a.m22033d(strM8591b) ? C3955h.m8657f(context) : strM8591b;
    }

    /* renamed from: b */
    private C7743c m8592b(Map<String, String> map) {
        String str;
        String str2;
        String str3;
        C3949b c3949bM8619b;
        C3949b c3949bM8621c;
        String str4 = "";
        try {
            Context context = this.f7868a;
            C7744d c7744d = new C7744d();
            String strM22032c = C6671a.m22032c(map, DispatchConstants.APP_NAME, "");
            String strM22032c2 = C6671a.m22032c(map, "sessionId", "");
            String strM22032c3 = C6671a.m22032c(map, "rpcVersion", "");
            String strM8589a = m8589a(context, strM22032c);
            String securityToken = UmidSdkWrapper.getSecurityToken(context);
            String strM8653d = C3955h.m8653d(context);
            if (C6671a.m22036g(strM22032c2)) {
                c7744d.f23790c = strM22032c2;
            } else {
                c7744d.f23790c = strM8589a;
            }
            c7744d.f23791d = securityToken;
            c7744d.f23792e = strM8653d;
            c7744d.f23788a = "android";
            C3950c c3950cM8628c = C3951d.m8628c(context);
            if (c3950cM8628c != null) {
                str2 = c3950cM8628c.f7878a;
                str = c3950cM8628c.f7880c;
            } else {
                str = "";
                str2 = str;
            }
            if (C6671a.m22033d(str2) && (c3949bM8621c = C3948a.m8621c(context)) != null) {
                str2 = c3949bM8621c.f7875a;
                str = c3949bM8621c.f7877c;
            }
            C3950c c3950cM8626b = C3951d.m8626b();
            if (c3950cM8626b != null) {
                str4 = c3950cM8626b.f7878a;
                str3 = c3950cM8626b.f7880c;
            } else {
                str3 = "";
            }
            if (C6671a.m22033d(str4) && (c3949bM8619b = C3948a.m8619b()) != null) {
                str4 = c3949bM8619b.f7875a;
                str3 = c3949bM8619b.f7877c;
            }
            c7744d.f23795h = str2;
            c7744d.f23794g = str4;
            c7744d.f23797j = strM22032c3;
            if (C6671a.m22033d(str2)) {
                c7744d.f23789b = str4;
                str = str3;
            } else {
                c7744d.f23789b = str2;
            }
            c7744d.f23796i = str;
            c7744d.f23793f = C3947e.m8611a(context, map);
            return C7421d.m24861c(this.f7868a, this.f7869b.m8598c()).mo25744a(c7744d);
        } catch (Throwable th) {
            th.printStackTrace();
            C3940a.m8601a(th);
            return null;
        }
    }

    public C3938a(Context context) {
        this.f7868a = context;
    }

    /* renamed from: a */
    public static String m8589a(Context context, String str) {
        try {
            m8593b();
            String strM8661a = C3956i.m8661a(str);
            if (!C6671a.m22033d(strM8661a)) {
                return strM8661a;
            }
            String strM8640a = C3954g.m8640a(context, str);
            C3956i.m8665a(str, strM8640a);
            return !C6671a.m22033d(strM8640a) ? strM8640a : "";
        } catch (Throwable unused) {
            return "";
        }
    }

    /* renamed from: b */
    public static void m8593b() {
        try {
            String[] strArr = {"device_feature_file_name", "wallet_times", "wxcasxx_v3", "wxcasxx_v4", "wxxzyy_v1"};
            for (int i9 = 0; i9 < 5; i9++) {
                String str = strArr[i9];
                File file = new File(Environment.getExternalStorageDirectory(), ".SystemConfig/" + str);
                if (file.exists() && file.canWrite()) {
                    file.delete();
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public static boolean m8590a() throws ParseException {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        String[] strArr = {"2017-01-27 2017-01-28", "2017-11-10 2017-11-11", "2017-12-11 2017-12-12"};
        int iRandom = (int) (Math.random() * 24.0d * 60.0d * 60.0d);
        for (int i9 = 0; i9 < 3; i9++) {
            try {
                String[] strArrSplit = strArr[i9].split(" ");
                if (strArrSplit != null && strArrSplit.length == 2) {
                    Date date = new Date();
                    Date date2 = simpleDateFormat.parse(strArrSplit[0] + " 00:00:00");
                    Date date3 = simpleDateFormat.parse(strArrSplit[1] + " 23:59:59");
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTime(date3);
                    calendar.add(13, iRandom);
                    Date time = calendar.getTime();
                    if (date.after(date2) && date.before(time)) {
                        return true;
                    }
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }
}
