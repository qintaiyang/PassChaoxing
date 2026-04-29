package com.alipay.apmobilesecuritysdk.p111a;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Environment;
import bf.C2967t;
import com.alipay.apmobilesecuritysdk.common.C4468a;
import com.alipay.apmobilesecuritysdk.otherid.UmidSdkWrapper;
import com.alipay.apmobilesecuritysdk.p112b.C4465a;
import com.alipay.apmobilesecuritysdk.p113c.C4466a;
import com.alipay.apmobilesecuritysdk.p113c.C4467b;
import com.alipay.apmobilesecuritysdk.p114d.C4473e;
import com.alipay.apmobilesecuritysdk.p115e.C4474a;
import com.alipay.apmobilesecuritysdk.p115e.C4475b;
import com.alipay.apmobilesecuritysdk.p115e.C4476c;
import com.alipay.apmobilesecuritysdk.p115e.C4477d;
import com.alipay.apmobilesecuritysdk.p115e.C4480g;
import com.alipay.apmobilesecuritysdk.p115e.C4481h;
import com.alipay.apmobilesecuritysdk.p115e.C4482i;
import java.io.File;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Map;
import p1006v2.C40616d;
import p1071x2.C41283c;
import p1071x2.C41284d;
import p1108y2.InterfaceC41512a;
import p871q2.C39171a;
import p939s2.C39969c;
import p975u2.C40418b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alipay.apmobilesecuritysdk.a.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4464a {

    /* renamed from: a */
    public Context f9595a;

    /* renamed from: b */
    public C4465a f9596b = C4465a.m11877a();

    /* renamed from: c */
    public int f9597c = 4;

    /* renamed from: b */
    public static String m11873b(Context context) {
        try {
            String strM11949b = C4482i.m11949b();
            if (!C39171a.m159571d(strM11949b)) {
                return strM11949b;
            }
            C4476c c4476cM11909b = C4477d.m11909b(context);
            if (c4476cM11909b != null) {
                C4482i.m11946a(c4476cM11909b);
                String str = c4476cM11909b.f9605a;
                if (C39171a.m159574g(str)) {
                    return str;
                }
            }
            C4475b c4475bM11902b = C4474a.m11902b(context);
            if (c4475bM11902b == null) {
                return "";
            }
            C4482i.m11945a(c4475bM11902b);
            String str2 = c4475bM11902b.f9602a;
            return C39171a.m159574g(str2) ? str2 : "";
        } catch (Throwable unused) {
            return "";
        }
    }

    /* renamed from: a */
    public final int m11876a(Map<String, String> map) {
        boolean z11;
        String str;
        try {
            C4466a.m11881a(this.f9595a, C39171a.m159570c(map, "tid", ""), C39171a.m159570c(map, "utdid", ""), m11870a(this.f9595a));
            String strM159570c = C39171a.m159570c(map, "appName", "");
            m11875b();
            m11873b(this.f9595a);
            m11871a(this.f9595a, strM159570c);
            C4482i.m11944a();
            int i11 = 0;
            if (m11872a() || C4468a.m11885a(this.f9595a)) {
                z11 = C39171a.m159571d(m11871a(this.f9595a, strM159570c)) || C39171a.m159571d(m11873b(this.f9595a));
            } else {
                C4473e.m11894a();
                if (C39171a.m159572e(C4473e.m11895b(this.f9595a, map), C4482i.m11951c())) {
                    String strM159570c2 = C39171a.m159570c(map, "tid", "");
                    String strM159570c3 = C39171a.m159570c(map, "utdid", "");
                    if ((C39171a.m159574g(strM159570c2) && !C39171a.m159572e(strM159570c2, C4482i.m11953d())) || ((C39171a.m159574g(strM159570c3) && !C39171a.m159572e(strM159570c3, C4482i.m11955e())) || !C4482i.m11948a(this.f9595a, strM159570c) || C39171a.m159571d(m11871a(this.f9595a, strM159570c)) || C39171a.m159571d(m11873b(this.f9595a)))) {
                    }
                }
            }
            Context context = this.f9595a;
            C39969c.m162529e();
            C4481h.m11932b(context, String.valueOf(C39969c.m162508B()));
            if (z11) {
                new C4467b();
                UmidSdkWrapper.startUmidTaskSync(this.f9595a, C4465a.m11877a().m11879b());
                C41283c c41283cM11874b = m11874b(map);
                int iM167081c = c41283cM11874b != null ? c41283cM11874b.m167081c() : 2;
                if (iM167081c == 1) {
                    C4481h.m11930a(this.f9595a, c41283cM11874b.m167080b());
                    C4481h.m11936d(this.f9595a, c41283cM11874b.m167079a());
                    C4481h.m11938e(this.f9595a, c41283cM11874b.f150002g);
                    C4481h.m11927a(this.f9595a, c41283cM11874b.f150003h);
                    C4481h.m11940f(this.f9595a, c41283cM11874b.f150004i);
                    C4481h.m11941g(this.f9595a, c41283cM11874b.f150006k);
                    C4482i.m11952c(C4473e.m11895b(this.f9595a, map));
                    C4482i.m11947a(strM159570c, c41283cM11874b.f149999d);
                    C4482i.m11950b(c41283cM11874b.f149998c);
                    C4482i.m11954d(c41283cM11874b.f150005j);
                    String strM159570c4 = C39171a.m159570c(map, "tid", "");
                    if (!C39171a.m159574g(strM159570c4) || C39171a.m159572e(strM159570c4, C4482i.m11953d())) {
                        strM159570c4 = C4482i.m11953d();
                    } else {
                        C4482i.m11956e(strM159570c4);
                    }
                    C4482i.m11956e(strM159570c4);
                    String strM159570c5 = C39171a.m159570c(map, "utdid", "");
                    if (!C39171a.m159574g(strM159570c5) || C39171a.m159572e(strM159570c5, C4482i.m11955e())) {
                        strM159570c5 = C4482i.m11955e();
                    } else {
                        C4482i.m11958f(strM159570c5);
                    }
                    C4482i.m11958f(strM159570c5);
                    C4482i.m11944a();
                    C4477d.m11907a(this.f9595a, C4482i.m11959g());
                    C4477d.m11905a();
                    C4474a.m11900a(this.f9595a, new C4475b(C4482i.m11949b(), C4482i.m11951c(), C4482i.m11957f()));
                    C4474a.m11898a();
                    C4480g.m11925a(this.f9595a, strM159570c, C4482i.m11943a(strM159570c));
                    C4480g.m11923a();
                    C4481h.m11928a(this.f9595a, strM159570c, System.currentTimeMillis());
                } else if (iM167081c != 3) {
                    if (c41283cM11874b != null) {
                        str = "Server error, result:" + c41283cM11874b.f149992b;
                    } else {
                        str = "Server error, returned null";
                    }
                    C4466a.m11882a(str);
                    if (C39171a.m159571d(m11871a(this.f9595a, strM159570c))) {
                        i11 = 4;
                    }
                } else {
                    i11 = 1;
                }
            }
            this.f9597c = i11;
            InterfaceC41512a interfaceC41512aM165257c = C40616d.m165257c(this.f9595a, this.f9596b.m11880c());
            Context context2 = this.f9595a;
            ConnectivityManager connectivityManager = (ConnectivityManager) context2.getSystemService("connectivity");
            NetworkInfo activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
            if (activeNetworkInfo != null && activeNetworkInfo.isConnected() && activeNetworkInfo.getType() == 1 && C4481h.m11934c(context2)) {
                new C40418b(context2.getFilesDir().getAbsolutePath() + "/log/ap", interfaceC41512aM165257c).m164292b();
            }
        } catch (Exception e11) {
            C4466a.m11883a(e11);
        }
        return this.f9597c;
    }

    /* renamed from: a */
    public static String m11870a(Context context) {
        String strM11873b = m11873b(context);
        return C39171a.m159571d(strM11873b) ? C4481h.m11939f(context) : strM11873b;
    }

    /* renamed from: b */
    private C41283c m11874b(Map<String, String> map) {
        String str;
        String str2;
        String str3;
        C4475b c4475bM11901b;
        C4475b c4475bM11903c;
        String str4 = "";
        try {
            Context context = this.f9595a;
            C41284d c41284d = new C41284d();
            String strM159570c = C39171a.m159570c(map, "appName", "");
            String strM159570c2 = C39171a.m159570c(map, C2967t.f3098i, "");
            String strM159570c3 = C39171a.m159570c(map, "rpcVersion", "");
            String strM11871a = m11871a(context, strM159570c);
            String securityToken = UmidSdkWrapper.getSecurityToken(context);
            String strM11935d = C4481h.m11935d(context);
            if (C39171a.m159574g(strM159570c2)) {
                c41284d.f150009c = strM159570c2;
            } else {
                c41284d.f150009c = strM11871a;
            }
            c41284d.f150010d = securityToken;
            c41284d.f150011e = strM11935d;
            c41284d.f150007a = "android";
            C4476c c4476cM11910c = C4477d.m11910c(context);
            if (c4476cM11910c != null) {
                str2 = c4476cM11910c.f9605a;
                str = c4476cM11910c.f9607c;
            } else {
                str = "";
                str2 = str;
            }
            if (C39171a.m159571d(str2) && (c4475bM11903c = C4474a.m11903c(context)) != null) {
                str2 = c4475bM11903c.f9602a;
                str = c4475bM11903c.f9604c;
            }
            C4476c c4476cM11908b = C4477d.m11908b();
            if (c4476cM11908b != null) {
                str4 = c4476cM11908b.f9605a;
                str3 = c4476cM11908b.f9607c;
            } else {
                str3 = "";
            }
            if (C39171a.m159571d(str4) && (c4475bM11901b = C4474a.m11901b()) != null) {
                str4 = c4475bM11901b.f9602a;
                str3 = c4475bM11901b.f9604c;
            }
            c41284d.f150014h = str2;
            c41284d.f150013g = str4;
            c41284d.f150016j = strM159570c3;
            if (C39171a.m159571d(str2)) {
                c41284d.f150008b = str4;
                str = str3;
            } else {
                c41284d.f150008b = str2;
            }
            c41284d.f150015i = str;
            c41284d.f150012f = C4473e.m11893a(context, map);
            return C40616d.m165257c(this.f9595a, this.f9596b.m11880c()).mo167928a(c41284d);
        } catch (Throwable th2) {
            th2.printStackTrace();
            C4466a.m11883a(th2);
            return null;
        }
    }

    public C4464a(Context context) {
        this.f9595a = context;
    }

    /* renamed from: a */
    public static String m11871a(Context context, String str) {
        try {
            m11875b();
            String strM11943a = C4482i.m11943a(str);
            if (!C39171a.m159571d(strM11943a)) {
                return strM11943a;
            }
            String strM11922a = C4480g.m11922a(context, str);
            C4482i.m11947a(str, strM11922a);
            return !C39171a.m159571d(strM11922a) ? strM11922a : "";
        } catch (Throwable unused) {
            return "";
        }
    }

    /* renamed from: b */
    public static void m11875b() {
        try {
            String[] strArr = {"device_feature_file_name", "wallet_times", "wxcasxx_v3", "wxcasxx_v4", "wxxzyy_v1"};
            for (int i11 = 0; i11 < 5; i11++) {
                String str = strArr[i11];
                File file = new File(Environment.getExternalStorageDirectory(), ".SystemConfig/" + str);
                if (file.exists() && file.canWrite()) {
                    file.delete();
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public static boolean m11872a() throws ParseException {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        String[] strArr = {"2017-01-27 2017-01-28", "2017-11-10 2017-11-11", "2017-12-11 2017-12-12"};
        int iRandom = (int) (Math.random() * 24.0d * 60.0d * 60.0d);
        for (int i11 = 0; i11 < 3; i11++) {
            try {
                String[] strArrSplit = strArr[i11].split(" ");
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
