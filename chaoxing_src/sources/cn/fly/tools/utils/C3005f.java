package cn.fly.tools.utils;

import android.text.TextUtils;
import cn.fly.commons.p043a.C2797l;
import cn.fly.tools.utils.C2963DH;

/* renamed from: cn.fly.tools.utils.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3005f {

    /* renamed from: a */
    private static C3005f f4418a;

    /* renamed from: cn.fly.tools.utils.f$a */
    public enum a {
        MIUI(C2797l.m3050a("006[fjejReAelegej")),
        EMUI(C2797l.m3050a("006i$ehTeLghOgOej")),
        FLYME(C2797l.m3050a("0051egQg.ejheeh")),
        ONEUI(C2797l.m3050a("007XgjVeDeggjehDfSfk")),
        COLOR_OS(C2797l.m3050a("004JelHkkTel")),
        FUNTOUCH_OS(C2797l.m3050a("004+eeejeeel")),
        EUI(C2797l.m3050a("004hgj?ee")),
        SENSE(C2797l.m3050a("003ijd")),
        GOOGLE(C2797l.m3050a("006Mfkelelfk+hg")),
        LENOVO(C2797l.m3050a("006hgfZeleeel")),
        SMARTISAN(C2797l.m3050a("006di7ehejheej")),
        ONEPLUS(C2797l.m3050a("007:el:fgkh4ehgj")),
        YUNOS(C2797l.m3050a("005%fdeh f(elgj")),
        QIHOO(C2797l.m3050a("005ZefejViNelel")),
        NUBIA(C2797l.m3050a("005f2ehggej*e")),
        LGE(C2797l.m3050a("002hJfk")),
        AMIGO(C2797l.m3050a("005*ihej9fh0ej")),
        OTHER("");


        /* renamed from: s */
        private String f4439s;

        /* renamed from: a */
        public String m4980a() {
            return this.f4439s;
        }

        a(String str) {
            this.f4439s = str;
        }
    }

    /* renamed from: a */
    public static C3005f m4976a() {
        if (f4418a == null) {
            synchronized (C3005f.class) {
                try {
                    if (f4418a == null) {
                        f4418a = new C3005f();
                    }
                } finally {
                }
            }
        }
        return f4418a;
    }

    /* renamed from: cn.fly.tools.utils.f$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a */
        static final /* synthetic */ int[] f4419a;

        static {
            int[] iArr = new int[a.values().length];
            f4419a = iArr;
            try {
                iArr[a.MIUI.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f4419a[a.EMUI.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f4419a[a.AMIGO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f4419a[a.FLYME.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f4419a[a.LENOVO.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f4419a[a.ONEUI.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f4419a[a.COLOR_OS.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f4419a[a.FUNTOUCH_OS.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f4419a[a.EUI.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f4419a[a.SENSE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f4419a[a.GOOGLE.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f4419a[a.SMARTISAN.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f4419a[a.ONEPLUS.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f4419a[a.YUNOS.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f4419a[a.QIHOO.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f4419a[a.NUBIA.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f4419a[a.LGE.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    /* renamed from: c */
    private a m4978c() {
        if (!TextUtils.isEmpty(m4977a("ro.miui.ui.version.code")) || !TextUtils.isEmpty(m4977a(C2797l.m3050a("023'ekelemegejehejemehejemeePgKekgjejelFf?em+feSegFg"))) || !TextUtils.isEmpty(m4977a("ro.miui.internal.storage"))) {
            return a.MIUI;
        }
        if (!TextUtils.isEmpty(m4977a(C2797l.m3050a("021!ekelemggehej8h^edemee@gSekgjejel$f<emRg=egehej"))) || !TextUtils.isEmpty(m4977a("ro.build.hw_emui_api_level")) || !TextUtils.isEmpty(m4977a("ro.confg.hw_systemversion"))) {
            return a.EMUI;
        }
        if (!TextUtils.isEmpty(m4977a(C2797l.m3050a("026kg.ekgjejgj7j:emgjfdgjemehgjDg=emfgBhBfdegIg@emej%dDel5f"))) || !TextUtils.isEmpty(m4977a(C2797l.m3050a("026AekelemegRgEejheehemgjAgj]ehAkVghejhe<e'ekedemfg.hVfdeg^g"))) || !TextUtils.isEmpty(m4977a(C2797l.m3050a("018WekelemfgZh%fdegXg<emFk7ehggGh?ejgj+igHed")))) {
            return a.FLYME;
        }
        if (!TextUtils.isEmpty(m4977a(C2797l.m3050a("024d1elegemgj)e'eggjeh-f4fkemgjHkg.fkemedejgjCe:ggQhg"))) || !TextUtils.isEmpty(m4977a("init.svc.health-hal-2-1-samsung"))) {
            return a.ONEUI;
        }
        if (!TextUtils.isEmpty(m4977a(C2797l.m3050a("0240ekelemggehejBhMedemeeFg3ekgjejel6fRemelAkk^elekeleg")))) {
            return a.COLOR_OS;
        }
        if (!TextUtils.isEmpty(m4977a(C2797l.m3050a("027Iekelemeeejeeelemelgjemggehej9hIedemedejgj2khe?fdemejed"))) || !TextUtils.isEmpty(m4977a(C2797l.m3050a("018 ekelemeeejeeelemelgjemee8gUekgjejel3f")))) {
            return a.FUNTOUCH_OS;
        }
        if (!TextUtils.isEmpty(m4977a(C2797l.m3050a("023<ekelem-hgj7eeemek^ghgeOgj^gEemeeBg^ekgjejel?f")))) {
            return a.EUI;
        }
        if (!TextUtils.isEmpty(m4977a(C2797l.m3050a("022!ekelemggehej+h_edemgjCgfCgjIg9emee(gHekgjejelYf")))) {
            return a.SENSE;
        }
        if (C2797l.m3050a("014ef]edekelejedilfkelelfk!hg").equals(m4977a(C2797l.m3050a("026Bekelem2dTelegemfkelelfk1hgLem@dhHej$gfjOejedgg<eDgj?g")))) {
            return a.GOOGLE;
        }
        if (!TextUtils.isEmpty(m4977a(C2797l.m3050a("020!ekelemgjegTe>ekRjVejgj3ef<emee)g+ekgjejelBf")))) {
            return a.SMARTISAN;
        }
        if (!TextUtils.isEmpty(m4977a(C2797l.m3050a("014KekelemekelegemeeJg;ekgjejel7f")))) {
            return a.ONEPLUS;
        }
        if (!TextUtils.isEmpty(m4977a(C2797l.m3050a("020QekelemWdje2emfdeh?fYelgjemee3g5ekgjejelJf")))) {
            return a.YUNOS;
        }
        if (!TextUtils.isEmpty(m4977a(C2797l.m3050a("018BekelemggehejMhWedemehejeeOg*ekgjejelNf")))) {
            return a.QIHOO;
        }
        if (!TextUtils.isEmpty(m4977a(C2797l.m3050a("023%ekelemggehej6hJedemMf?ehggej%e)emekelegem[d=eledMg"))) || !TextUtils.isEmpty(m4977a(C2797l.m3050a("015Fekelemggehej.hBedemekelegemejed")))) {
            return a.NUBIA;
        }
        if (!TextUtils.isEmpty(m4977a(C2797l.m3050a("021'gjfdgjem^h[fkRgSemMhXfkegedegeieeXg[ekgjejel[f")))) {
            return a.LGE;
        }
        if (!TextUtils.isEmpty(m4977a(C2797l.m3050a("019Gekelemggehej[h2edemedejgjZkhe_fdemejed"))) && m4977a(C2797l.m3050a("0199ekelemggehej=h=edemedejgj.khe3fdemejed")).matches("amigo([\\d.]+)[a-zA-Z]*")) {
            return a.AMIGO;
        }
        for (a aVar : a.values()) {
            if (aVar.m4980a().equalsIgnoreCase(C2963DH.SyncMtd.getManufacturerForFly())) {
                return aVar;
            }
        }
        return a.OTHER;
    }

    private C3005f() {
    }

    /* renamed from: b */
    public String m4979b() {
        String strM4977a;
        switch (AnonymousClass1.f4419a[m4978c().ordinal()]) {
            case 1:
                strM4977a = m4977a(C2797l.m3050a("023IekelemegejehejemehejemeeEgEekgjejel*f)em[fe:eg.g"));
                break;
            case 2:
                strM4977a = m4977a(C2797l.m3050a("021LekelemggehejWh?edemeeBg8ekgjejel!f3em%g5egehej"));
                break;
            case 3:
            case 4:
                strM4977a = m4977a(C2797l.m3050a("0193ekelemggehejIh:edemedejgjQkheGfdemejed"));
                break;
            case 5:
            case 6:
                strM4977a = m4977a(C2797l.m3050a("028@ekelemggehej2hCedemee]gHekgjejel_fSemejLfdKek+gVeg9gfjeh"));
                break;
            case 7:
                strM4977a = m4977a(C2797l.m3050a("024TekelemggehejJh4edemee7gCekgjejelMfPemelOkk,elekeleg"));
                break;
            case 8:
                strM4977a = m4977a(C2797l.m3050a("027,ekelemeeejeeelemelgjemggehej%h?edemedejgjXkhe(fdemejed"));
                if (TextUtils.isEmpty(strM4977a)) {
                    strM4977a = m4977a(C2797l.m3050a("018@ekelemeeejeeelemelgjemeeYg=ekgjejel)f"));
                    break;
                }
                break;
            case 9:
                strM4977a = m4977a(C2797l.m3050a("023KekelemOhgj;eeemek:ghgeNgj2g+emee4g?ekgjejelLf"));
                break;
            case 10:
                strM4977a = m4977a(C2797l.m3050a("022$ekelemggehejXhKedemgj3gf$gj[gKemee+g]ekgjejelLf"));
                break;
            case 11:
                strM4977a = m4977a(C2797l.m3050a("024VekelemggehejVhJedemee-gQekgjejel]fBemekWghge.gjKg"));
                break;
            case 12:
                strM4977a = m4977a(C2797l.m3050a("020;ekelemgjeg_eOekSjEejgj>ef-emee2g6ekgjejel$f"));
                break;
            case 13:
                strM4977a = m4977a(C2797l.m3050a("014!ekelemekelegemeeOgLekgjejel@f"));
                break;
            case 14:
                strM4977a = m4977a(C2797l.m3050a("020AekelemZdje<emfdehMf4elgjemeeXgEekgjejelSf"));
                break;
            case 15:
                strM4977a = m4977a(C2797l.m3050a("018HekelemggehejDh*edemehejeeKg@ekgjejel[f"));
                break;
            case 16:
                strM4977a = m4977a(C2797l.m3050a("023[ekelemggehejOh_edem5f0ehggej^e:emekelegemVd<eled(g"));
                if (TextUtils.isEmpty(strM4977a)) {
                    strM4977a = m4977a(C2797l.m3050a("015PekelemggehejCh9edemekelegemejed"));
                    break;
                }
                break;
            case 17:
                strM4977a = m4977a(C2797l.m3050a("021KgjfdgjemBh(fk[g4em3h<fkegedegeiee=g=ekgjejel?f"));
                break;
            default:
                strM4977a = m4977a(C2797l.m3050a("019JekelemggehejQh4edemedejgj=khe,fdemejed"));
                break;
        }
        if (TextUtils.isEmpty(strM4977a)) {
            return m4977a(C2797l.m3050a("0198ekelemggehej(h6edemedejgj<kheGfdemejed"));
        }
        return strM4977a;
    }

    /* renamed from: a */
    private String m4977a(String str) {
        return C2963DH.SyncMtd.getSystemProperties(str);
    }
}
