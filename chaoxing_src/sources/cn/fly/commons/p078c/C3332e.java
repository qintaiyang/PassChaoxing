package cn.fly.commons.p078c;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import cn.fly.commons.C3327c;
import cn.fly.commons.C3388o;
import cn.fly.tools.FlyLog;
import cn.fly.tools.utils.C3479DH;
import com.huawei.hms.android.SystemUtils;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* renamed from: cn.fly.commons.c.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3332e {

    /* renamed from: a */
    private static AbstractC3335h f4882a;

    /* renamed from: cn.fly.commons.c.e$a */
    public enum a {
        UNSUPPORT(-1, C3388o.m6899a("009?dgUeNfidg;jj*dkdjEi")),
        HUA_WEI(0, C3388o.m6899a("006<fkekfdgfgiee"), C3388o.m6899a("021Fdjdkdlffdgdi4g9dcdlddUf!djfididk^e1dlWfCdfdgdi")),
        XIAOMI(1, C3388o.m6899a("006SggdiUd[dkdfdi"), C3388o.m6899a("023,djdkdldfdidgdidldgdidldd-fVdjfididk,e>dlNed7df'f")),
        VIVO(2, C3388o.m6899a("004^dddidddk"), C3388o.m6899a("018Zdjdkdldddidddkdldkfidldd_f>djfididk4e")),
        OPPO(3, C3388o.m6899a("004Udk2jj:dk"), C3388o.m6899a("024JdjdkdlffdgdiDg<dcdldd*fJdjfididkMe=dldkTjjDdkdjdkdf")),
        MOTO(4, C3388o.m6899a("008KdfdkQiQdkdjdkOgd")),
        LENOVO(5, C3388o.m6899a("006gfeNdkdddk")),
        ASUS(6, C3388o.m6899a("004d=fidgfi")),
        SAMSUNG(7, C3388o.m6899a("007Rfi?dAdffidgTeJej")),
        MEIZU(8, C3388o.m6899a("005XdfUfZdigddg")),
        ALPS(9, C3388o.m6899a("004dgj!fi")),
        NUBIA(10, C3388o.m6899a("005e'dgffdi^d")),
        ONEPLUS(11, C3388o.m6899a("007AdkVefjgHdgfi")),
        BLACKSHARK(12, C3388o.m6899a("010Fff6gdcEehfi4hd=djeh")),
        ZTE(13, C3388o.m6899a("003Tgd[if")),
        FERRMEOS(14, C3388o.m6899a("008YefdjXff7df2f>dkfi")),
        SSUI(15, C3388o.m6899a("0041fifidgdi")),
        HORNOR(16, SystemUtils.PRODUCT_HONOR),
        REALME(17, "REALME"),
        REDMI(18, "REDMI"),
        MEITU(19, "MEITU"),
        ZUK(20, "ZUK"),
        MBLU(21, "MBLU"),
        COOLPAD(22, "COOLPAD"),
        COOSEA(23, "COOSEA"),
        QIKU(24, "360OS", C3388o.m6899a("018)djdkdlffdgdi%g)dcdldgdidd=fHdjfididk:e")),
        IQOO(25, "iqoo");


        /* renamed from: B */
        private final int f4914B;

        /* renamed from: C */
        private String f4915C;

        /* renamed from: D */
        private String f4916D;

        a(int i11, String str) {
            this.f4914B = i11;
            this.f4915C = str;
        }

        a(int i11, String str, String str2) {
            this.f4914B = i11;
            this.f4915C = str;
            this.f4916D = str2;
        }
    }

    /* renamed from: a */
    public static synchronized void m6603a(Context context) {
        try {
            if (f4882a != null) {
                return;
            }
            a aVarM6602a = m6602a(context, Build.MANUFACTURER, Build.BRAND);
            if (aVarM6602a == a.UNSUPPORT) {
                return;
            }
            switch (AnonymousClass2.f4885a[aVarM6602a.ordinal()]) {
                case 1:
                case 2:
                case 3:
                case 4:
                    f4882a = new C3344q(context);
                    break;
                case 5:
                case 6:
                    f4882a = new C3343p(context);
                    break;
                case 7:
                    f4882a = new C3334g(context);
                    break;
                case 8:
                    f4882a = new C3333f(context);
                    break;
                case 9:
                case 10:
                    f4882a = new C3340m(context);
                    break;
                case 11:
                    f4882a = new C3339l(context);
                    break;
                case 12:
                case 13:
                case 14:
                    f4882a = new C3337j(context);
                    break;
                case 15:
                    f4882a = new C3328a(context);
                    break;
                case 16:
                    f4882a = new C3342o(context);
                    break;
                case 17:
                case 18:
                case 19:
                    f4882a = new C3336i(context);
                    break;
                case 20:
                    f4882a = new C3338k(context);
                    break;
                case 21:
                case 22:
                case 23:
                    f4882a = new C3345r(context);
                    break;
                case 24:
                    f4882a = new C3329b(context);
                    break;
                case 25:
                    f4882a = new C3341n(context);
                    break;
                case 26:
                    f4882a = new C3330c(context);
                    break;
            }
        } finally {
        }
    }

    /* renamed from: b */
    public static String m6605b(Context context) {
        m6603a(context);
        AbstractC3335h abstractC3335h = f4882a;
        if (abstractC3335h == null) {
            return null;
        }
        if (abstractC3335h instanceof C3333f) {
            String strMo6618d = abstractC3335h.mo6618d();
            if (!TextUtils.isEmpty(strMo6618d) && !Pattern.compile("^[0fF\\-]+").matcher(strMo6618d).matches()) {
                return strMo6618d;
            }
            f4882a = new C3334g(context);
        } else if (abstractC3335h instanceof C3339l) {
            String strMo6618d2 = abstractC3335h.mo6618d();
            if (!TextUtils.isEmpty(strMo6618d2) && !Pattern.compile("^[0fF\\-]+").matcher(strMo6618d2).matches()) {
                return strMo6618d2;
            }
            f4882a = new C3340m(context);
        }
        return f4882a.mo6618d();
    }

    /* renamed from: c */
    private static boolean m6608c(Context context) {
        try {
            final Object[] objArr = new Object[1];
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            C3479DH.requester(context).getMpfo(C3388o.m6899a("027cOdkdfdl^c-dkdk:gjd(dcdldcSf1dddi5cfKdidcfidgYjjHdkdj7i"), 0).request(new C3479DH.DHResponder() { // from class: cn.fly.commons.c.e.1
                @Override // cn.fly.tools.utils.C3479DH.DHResponder
                public void onResponse(C3479DH.DHResponse dHResponse) throws Throwable {
                    objArr[0] = dHResponse.getMpfo(new int[0]);
                    countDownLatch.countDown();
                }
            });
            countDownLatch.await(3L, TimeUnit.SECONDS);
            return objArr[0] != null;
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
            return false;
        }
    }

    /* renamed from: cn.fly.commons.c.e$2, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass2 {

        /* renamed from: a */
        static final /* synthetic */ int[] f4885a;

        static {
            int[] iArr = new int[a.values().length];
            f4885a = iArr;
            try {
                iArr[a.XIAOMI.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f4885a[a.REDMI.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f4885a[a.MEITU.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f4885a[a.BLACKSHARK.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f4885a[a.IQOO.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f4885a[a.VIVO.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f4885a[a.HUA_WEI.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f4885a[a.HORNOR.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f4885a[a.OPPO.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f4885a[a.REALME.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f4885a[a.ONEPLUS.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f4885a[a.MOTO.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f4885a[a.ZUK.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f4885a[a.LENOVO.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f4885a[a.ASUS.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f4885a[a.SAMSUNG.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f4885a[a.MEIZU.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f4885a[a.MBLU.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                f4885a[a.ALPS.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f4885a[a.NUBIA.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f4885a[a.ZTE.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f4885a[a.FERRMEOS.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f4885a[a.SSUI.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f4885a[a.COOLPAD.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f4885a[a.QIKU.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f4885a[a.COOSEA.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
        }
    }

    /* renamed from: c */
    private static boolean m6607c() {
        return "PRIZE".equalsIgnoreCase(C3479DH.SyncMtd.getSystemProperties("ro.odm.manufacturer"));
    }

    /* renamed from: b */
    private static boolean m6606b() {
        String systemProperties = C3479DH.SyncMtd.getSystemProperties(C3388o.m6899a("015;djdkdlfifidgdidl_jLdjdkdcdgNci"));
        return (TextUtils.isEmpty(systemProperties) || systemProperties.equalsIgnoreCase(C3388o.m6899a("007Vdg1e'ehLeTdkfg.e"))) ? false : true;
    }

    /* renamed from: a */
    public static a m6602a(Context context, String str, String str2) {
        if (!TextUtils.isEmpty(str)) {
            for (a aVar : a.values()) {
                if (aVar.f4915C.equalsIgnoreCase(str) || aVar.f4915C.equalsIgnoreCase(str2) || !(TextUtils.isEmpty(aVar.f4916D) || TextUtils.isEmpty(C3479DH.SyncMtd.getSystemProperties(aVar.f4916D)))) {
                    return aVar;
                }
            }
        }
        if (!m6604a() && !m6606b()) {
            if (C3327c.m6544a() && m6608c(context)) {
                return a.COOLPAD;
            }
            if (m6607c()) {
                return a.COOSEA;
            }
            return a.UNSUPPORT;
        }
        return a.ZTE;
    }

    /* renamed from: a */
    private static boolean m6604a() {
        String systemProperties = C3479DH.SyncMtd.getSystemProperties(C3388o.m6899a("021?djdkdlffdgdi4g!dcdlefdj)ffCdfLf dl gd1ff=fg"));
        return !TextUtils.isEmpty(systemProperties) && systemProperties.equalsIgnoreCase(C3388o.m6899a("008Zgcgjgigihcgighel"));
    }
}
