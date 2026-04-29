package cn.com.chinatelecom.account.api.p070c;

import android.content.Context;
import android.text.TextUtils;
import cn.com.chinatelecom.account.api.p068a.C3229d;
import cn.com.chinatelecom.account.api.p069b.AbstractRunnableC3235e;
import cn.com.chinatelecom.account.api.p069b.C3234d;
import cn.com.chinatelecom.account.api.p071d.C3247b;
import cn.com.chinatelecom.account.api.p071d.C3249d;
import cn.com.chinatelecom.account.api.p071d.C3250e;
import cn.com.chinatelecom.account.api.p071d.C3251f;
import cn.com.chinatelecom.account.api.p071d.C3252g;
import cn.com.chinatelecom.account.api.p071d.C3255j;
import com.taobao.accs.utl.BaseMonitor;
import java.net.InetAddress;

/* renamed from: cn.com.chinatelecom.account.api.c.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3239c {

    /* renamed from: a */
    private static final String f4097a = "c";

    /* renamed from: b */
    private static String f4098b = null;

    /* renamed from: c */
    private static long f4099c = 0;

    /* renamed from: d */
    private static long f4100d = 1800000;

    /* renamed from: a */
    public static synchronized String m5732a() {
        if (System.currentTimeMillis() >= f4099c || !C3249d.m5791a(f4098b)) {
            return null;
        }
        return f4098b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static String m5737b(String str, String str2, int i11) {
        StringBuilder sb2;
        String str3;
        try {
            C3251f.m5821a(str2).m5810b(i11);
            return InetAddress.getByName(str).getHostAddress();
        } catch (Exception e11) {
            if (i11 == 0) {
                sb2 = new StringBuilder();
                str3 = "first exception: ";
            } else {
                sb2 = new StringBuilder();
                str3 = "retry exception: ";
            }
            sb2.append(str3);
            sb2.append(e11.getMessage());
            C3251f.m5821a(str2).m5820g(sb2.toString());
            return null;
        }
    }

    /* renamed from: a */
    public static void m5735a(final Context context) {
        if (f4098b == null && C3252g.m5831a() == null) {
            new C3234d().m5725a(new AbstractRunnableC3235e() { // from class: cn.com.chinatelecom.account.api.c.c.1
                @Override // cn.com.chinatelecom.account.api.p069b.AbstractRunnableC3235e
                public void runTask() {
                    C3250e c3250eM5807a;
                    String strM5688a;
                    try {
                        String strM5787a = C3249d.m5787a();
                        C3251f.m5821a(strM5787a).m5808a(C3249d.m5788a(context)).m5814c(BaseMonitor.COUNT_POINT_DNS).m5812b(C3252g.m5841f(context));
                        String strM5688a2 = C3229d.m5688a(C3247b.f4143f);
                        String strM5737b = C3239c.m5737b(strM5688a2, strM5787a, 0);
                        if (TextUtils.isEmpty(strM5737b)) {
                            strM5737b = C3239c.m5737b(strM5688a2, strM5787a, 1);
                        }
                        synchronized (C3239c.class) {
                            try {
                                if (!TextUtils.isEmpty(strM5737b)) {
                                    String unused = C3239c.f4098b = strM5737b;
                                    long unused2 = C3239c.f4099c = System.currentTimeMillis() + C3239c.f4100d;
                                    c3250eM5807a = C3251f.m5821a(strM5787a).m5807a(0);
                                    strM5688a = "success";
                                } else {
                                    c3250eM5807a = C3251f.m5821a(strM5787a).m5807a(80011);
                                    strM5688a = C3229d.m5688a(C3255j.f4203q);
                                }
                                c3250eM5807a.m5818e(strM5688a);
                            } finally {
                            }
                        }
                        C3251f.m5826b(strM5787a);
                    } catch (Throwable th2) {
                        th2.printStackTrace();
                    }
                }
            });
        }
    }
}
