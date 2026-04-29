package cn.fly.commons.p030c;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import cn.fly.commons.C2728c;
import cn.fly.commons.C2789o;
import cn.fly.tools.FlyLog;
import cn.fly.tools.utils.DH;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* renamed from: cn.fly.commons.c.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2733e {

    /* renamed from: a */
    private static AbstractC2736h f2933a;

    /* renamed from: cn.fly.commons.c.e$a */
    public enum a {
        UNSUPPORT(-1, C2789o.m3336a("009?dgUeNfidg;jj*dkdjEi")),
        HUA_WEI(0, C2789o.m3336a("006<fkekfdgfgiee"), C2789o.m3336a("021Fdjdkdlffdgdi4g9dcdlddUf!djfididk^e1dlWfCdfdgdi")),
        XIAOMI(1, C2789o.m3336a("006SggdiUd[dkdfdi"), C2789o.m3336a("023,djdkdldfdidgdidldgdidldd-fVdjfididk,e>dlNed7df'f")),
        VIVO(2, C2789o.m3336a("004^dddidddk"), C2789o.m3336a("018Zdjdkdldddidddkdldkfidldd_f>djfididk4e")),
        OPPO(3, C2789o.m3336a("004Udk2jj:dk"), C2789o.m3336a("024JdjdkdlffdgdiDg<dcdldd*fJdjfididkMe=dldkTjjDdkdjdkdf")),
        MOTO(4, C2789o.m3336a("008KdfdkQiQdkdjdkOgd")),
        LENOVO(5, C2789o.m3336a("006gfeNdkdddk")),
        ASUS(6, C2789o.m3336a("004d=fidgfi")),
        SAMSUNG(7, C2789o.m3336a("007Rfi?dAdffidgTeJej")),
        MEIZU(8, C2789o.m3336a("005XdfUfZdigddg")),
        ALPS(9, C2789o.m3336a("004dgj!fi")),
        NUBIA(10, C2789o.m3336a("005e'dgffdi^d")),
        ONEPLUS(11, C2789o.m3336a("007AdkVefjgHdgfi")),
        BLACKSHARK(12, C2789o.m3336a("010Fff6gdcEehfi4hd=djeh")),
        ZTE(13, C2789o.m3336a("003Tgd[if")),
        FERRMEOS(14, C2789o.m3336a("008YefdjXff7df2f>dkfi")),
        SSUI(15, C2789o.m3336a("0041fifidgdi")),
        HORNOR(16, "HONOR"),
        REALME(17, "REALME"),
        REDMI(18, "REDMI"),
        MEITU(19, "MEITU"),
        ZUK(20, "ZUK"),
        MBLU(21, "MBLU"),
        COOLPAD(22, "COOLPAD"),
        COOSEA(23, "COOSEA"),
        QIKU(24, "360OS", C2789o.m3336a("018)djdkdlffdgdi%g)dcdldgdidd=fHdjfididk:e")),
        IQOO(25, "iqoo");


        /* renamed from: B */
        private final int f2965B;

        /* renamed from: C */
        private String f2966C;

        /* renamed from: D */
        private String f2967D;

        a(int i2, String str) {
            this.f2965B = i2;
            this.f2966C = str;
        }

        a(int i2, String str, String str2) {
            this.f2965B = i2;
            this.f2966C = str;
            this.f2967D = str2;
        }
    }

    /* renamed from: a */
    public static synchronized void m3033a(Context context) {
        try {
            if (f2933a != null) {
                return;
            }
            a aVarM3032a = m3032a(context, Build.MANUFACTURER, Build.BRAND);
            if (aVarM3032a == a.UNSUPPORT) {
                return;
            }
            switch (AnonymousClass2.f2936a[aVarM3032a.ordinal()]) {
                case 1:
                case 2:
                case 3:
                case 4:
                    f2933a = new C2745q(context);
                    break;
                case 5:
                case 6:
                    f2933a = new C2744p(context);
                    break;
                case 7:
                    f2933a = new C2735g(context);
                    break;
                case 8:
                    f2933a = new C2734f(context);
                    break;
                case 9:
                case 10:
                    f2933a = new C2741m(context);
                    break;
                case 11:
                    f2933a = new C2740l(context);
                    break;
                case 12:
                case 13:
                case 14:
                    f2933a = new C2738j(context);
                    break;
                case 15:
                    f2933a = new C2729a(context);
                    break;
                case 16:
                    f2933a = new C2743o(context);
                    break;
                case 17:
                case 18:
                case 19:
                    f2933a = new C2737i(context);
                    break;
                case 20:
                    f2933a = new C2739k(context);
                    break;
                case 21:
                case 22:
                case 23:
                    f2933a = new C2746r(context);
                    break;
                case 24:
                    f2933a = new C2730b(context);
                    break;
                case 25:
                    f2933a = new C2742n(context);
                    break;
                case 26:
                    f2933a = new C2731c(context);
                    break;
            }
        } finally {
        }
    }

    /* renamed from: b */
    public static String m3035b(Context context) {
        m3033a(context);
        AbstractC2736h abstractC2736h = f2933a;
        if (abstractC2736h == null) {
            return null;
        }
        if (abstractC2736h instanceof C2734f) {
            String strMo3048d = abstractC2736h.mo3048d();
            if (!TextUtils.isEmpty(strMo3048d) && !Pattern.compile("^[0fF\\-]+").matcher(strMo3048d).matches()) {
                return strMo3048d;
            }
            f2933a = new C2735g(context);
        } else if (abstractC2736h instanceof C2740l) {
            String strMo3048d2 = abstractC2736h.mo3048d();
            if (!TextUtils.isEmpty(strMo3048d2) && !Pattern.compile("^[0fF\\-]+").matcher(strMo3048d2).matches()) {
                return strMo3048d2;
            }
            f2933a = new C2741m(context);
        }
        return f2933a.mo3048d();
    }

    /* renamed from: c */
    private static boolean m3038c(Context context) {
        try {
            final Object[] objArr = new Object[1];
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            DH.requester(context).getMpfo(C2789o.m3336a("027cOdkdfdl^c-dkdk:gjd(dcdldcSf1dddi5cfKdidcfidgYjjHdkdj7i"), 0).request(new DH.DHResponder() { // from class: cn.fly.commons.c.e.1
                public void onResponse(DH.DHResponse dHResponse) throws Throwable {
                    objArr[0] = dHResponse.getMpfo(new int[0]);
                    countDownLatch.countDown();
                }
            });
            countDownLatch.await(3L, TimeUnit.SECONDS);
            return objArr[0] != null;
        } catch (Throwable th) {
            FlyLog.getInstance().d(th);
            return false;
        }
    }

    /* renamed from: cn.fly.commons.c.e$2, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass2 {

        /* renamed from: a */
        static final /* synthetic */ int[] f2936a;

        static {
            int[] iArr = new int[a.values().length];
            f2936a = iArr;
            try {
                iArr[a.XIAOMI.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2936a[a.REDMI.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2936a[a.MEITU.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f2936a[a.BLACKSHARK.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f2936a[a.IQOO.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f2936a[a.VIVO.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f2936a[a.HUA_WEI.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f2936a[a.HORNOR.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f2936a[a.OPPO.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f2936a[a.REALME.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f2936a[a.ONEPLUS.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f2936a[a.MOTO.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f2936a[a.ZUK.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f2936a[a.LENOVO.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f2936a[a.ASUS.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f2936a[a.SAMSUNG.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f2936a[a.MEIZU.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f2936a[a.MBLU.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                f2936a[a.ALPS.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f2936a[a.NUBIA.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f2936a[a.ZTE.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f2936a[a.FERRMEOS.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f2936a[a.SSUI.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f2936a[a.COOLPAD.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f2936a[a.QIKU.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f2936a[a.COOSEA.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
        }
    }

    /* renamed from: c */
    private static boolean m3037c() {
        return "PRIZE".equalsIgnoreCase(DH.SyncMtd.getSystemProperties("ro.odm.manufacturer"));
    }

    /* renamed from: b */
    private static boolean m3036b() {
        String systemProperties = DH.SyncMtd.getSystemProperties(C2789o.m3336a("015;djdkdlfifidgdidl_jLdjdkdcdgNci"));
        return (TextUtils.isEmpty(systemProperties) || systemProperties.equalsIgnoreCase(C2789o.m3336a("007Vdg1e'ehLeTdkfg.e"))) ? false : true;
    }

    /* renamed from: a */
    public static a m3032a(Context context, String str, String str2) {
        if (!TextUtils.isEmpty(str)) {
            for (a aVar : a.values()) {
                if (aVar.f2966C.equalsIgnoreCase(str) || aVar.f2966C.equalsIgnoreCase(str2) || !(TextUtils.isEmpty(aVar.f2967D) || TextUtils.isEmpty(DH.SyncMtd.getSystemProperties(aVar.f2967D)))) {
                    return aVar;
                }
            }
        }
        if (!m3034a() && !m3036b()) {
            if (C2728c.m2965a() && m3038c(context)) {
                return a.COOLPAD;
            }
            if (m3037c()) {
                return a.COOSEA;
            }
            return a.UNSUPPORT;
        }
        return a.ZTE;
    }

    /* renamed from: a */
    private static boolean m3034a() {
        String systemProperties = DH.SyncMtd.getSystemProperties(C2789o.m3336a("021?djdkdlffdgdi4g!dcdlefdj)ffCdfLf dl gd1ff=fg"));
        return !TextUtils.isEmpty(systemProperties) && systemProperties.equalsIgnoreCase(C2789o.m3336a("008Zgcgjgigihcgighel"));
    }
}
