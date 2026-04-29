package cn.fly.tools.utils;

import android.text.TextUtils;
import cn.fly.commons.p076a.C3313l;
import cn.fly.tools.utils.C3479DH;

/* renamed from: cn.fly.tools.utils.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3521f {

    /* renamed from: a */
    private static C3521f f6125a;

    /* renamed from: cn.fly.tools.utils.f$a */
    public enum a {
        MIUI(C3313l.m6341a("006[fjejReAelegej")),
        EMUI(C3313l.m6341a("006i$ehTeLghOgOej")),
        FLYME(C3313l.m6341a("0051egQg.ejheeh")),
        ONEUI(C3313l.m6341a("007XgjVeDeggjehDfSfk")),
        COLOR_OS(C3313l.m6341a("004JelHkkTel")),
        FUNTOUCH_OS(C3313l.m6341a("004+eeejeeel")),
        EUI(C3313l.m6341a("004hgj?ee")),
        SENSE(C3313l.m6341a("003ijd")),
        GOOGLE(C3313l.m6341a("006Mfkelelfk+hg")),
        LENOVO(C3313l.m6341a("006hgfZeleeel")),
        SMARTISAN(C3313l.m6341a("006di7ehejheej")),
        ONEPLUS(C3313l.m6341a("007:el:fgkh4ehgj")),
        YUNOS(C3313l.m6341a("005%fdeh f(elgj")),
        QIHOO(C3313l.m6341a("005ZefejViNelel")),
        NUBIA(C3313l.m6341a("005f2ehggej*e")),
        LGE(C3313l.m6341a("002hJfk")),
        AMIGO(C3313l.m6341a("005*ihej9fh0ej")),
        OTHER("");


        /* renamed from: s */
        private String f6146s;

        /* renamed from: a */
        public String m8271a() {
            return this.f6146s;
        }

        a(String str) {
            this.f6146s = str;
        }
    }

    /* renamed from: a */
    public static C3521f m8267a() {
        if (f6125a == null) {
            synchronized (C3521f.class) {
                try {
                    if (f6125a == null) {
                        f6125a = new C3521f();
                    }
                } finally {
                }
            }
        }
        return f6125a;
    }

    /* renamed from: cn.fly.tools.utils.f$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a */
        static final /* synthetic */ int[] f6126a;

        static {
            int[] iArr = new int[a.values().length];
            f6126a = iArr;
            try {
                iArr[a.MIUI.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6126a[a.EMUI.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f6126a[a.AMIGO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f6126a[a.FLYME.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f6126a[a.LENOVO.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f6126a[a.ONEUI.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f6126a[a.COLOR_OS.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f6126a[a.FUNTOUCH_OS.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f6126a[a.EUI.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f6126a[a.SENSE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f6126a[a.GOOGLE.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f6126a[a.SMARTISAN.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f6126a[a.ONEPLUS.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f6126a[a.YUNOS.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f6126a[a.QIHOO.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f6126a[a.NUBIA.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f6126a[a.LGE.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    /* renamed from: c */
    private a m8269c() {
        if (!TextUtils.isEmpty(m8268a("ro.miui.ui.version.code")) || !TextUtils.isEmpty(m8268a(C3313l.m6341a("023'ekelemegejehejemehejemeePgKekgjejelFf?em+feSegFg"))) || !TextUtils.isEmpty(m8268a("ro.miui.internal.storage"))) {
            return a.MIUI;
        }
        if (!TextUtils.isEmpty(m8268a(C3313l.m6341a("021!ekelemggehej8h^edemee@gSekgjejel$f<emRg=egehej"))) || !TextUtils.isEmpty(m8268a("ro.build.hw_emui_api_level")) || !TextUtils.isEmpty(m8268a("ro.confg.hw_systemversion"))) {
            return a.EMUI;
        }
        if (!TextUtils.isEmpty(m8268a(C3313l.m6341a("026kg.ekgjejgj7j:emgjfdgjemehgjDg=emfgBhBfdegIg@emej%dDel5f"))) || !TextUtils.isEmpty(m8268a(C3313l.m6341a("026AekelemegRgEejheehemgjAgj]ehAkVghejhe<e'ekedemfg.hVfdeg^g"))) || !TextUtils.isEmpty(m8268a(C3313l.m6341a("018WekelemfgZh%fdegXg<emFk7ehggGh?ejgj+igHed")))) {
            return a.FLYME;
        }
        if (!TextUtils.isEmpty(m8268a(C3313l.m6341a("024d1elegemgj)e'eggjeh-f4fkemgjHkg.fkemedejgjCe:ggQhg"))) || !TextUtils.isEmpty(m8268a("init.svc.health-hal-2-1-samsung"))) {
            return a.ONEUI;
        }
        if (!TextUtils.isEmpty(m8268a(C3313l.m6341a("0240ekelemggehejBhMedemeeFg3ekgjejel6fRemelAkk^elekeleg")))) {
            return a.COLOR_OS;
        }
        if (!TextUtils.isEmpty(m8268a(C3313l.m6341a("027Iekelemeeejeeelemelgjemggehej9hIedemedejgj2khe?fdemejed"))) || !TextUtils.isEmpty(m8268a(C3313l.m6341a("018 ekelemeeejeeelemelgjemee8gUekgjejel3f")))) {
            return a.FUNTOUCH_OS;
        }
        if (!TextUtils.isEmpty(m8268a(C3313l.m6341a("023<ekelem-hgj7eeemek^ghgeOgj^gEemeeBg^ekgjejel?f")))) {
            return a.EUI;
        }
        if (!TextUtils.isEmpty(m8268a(C3313l.m6341a("022!ekelemggehej+h_edemgjCgfCgjIg9emee(gHekgjejelYf")))) {
            return a.SENSE;
        }
        if (C3313l.m6341a("014ef]edekelejedilfkelelfk!hg").equals(m8268a(C3313l.m6341a("026Bekelem2dTelegemfkelelfk1hgLem@dhHej$gfjOejedgg<eDgj?g")))) {
            return a.GOOGLE;
        }
        if (!TextUtils.isEmpty(m8268a(C3313l.m6341a("020!ekelemgjegTe>ekRjVejgj3ef<emee)g+ekgjejelBf")))) {
            return a.SMARTISAN;
        }
        if (!TextUtils.isEmpty(m8268a(C3313l.m6341a("014KekelemekelegemeeJg;ekgjejel7f")))) {
            return a.ONEPLUS;
        }
        if (!TextUtils.isEmpty(m8268a(C3313l.m6341a("020QekelemWdje2emfdeh?fYelgjemee3g5ekgjejelJf")))) {
            return a.YUNOS;
        }
        if (!TextUtils.isEmpty(m8268a(C3313l.m6341a("018BekelemggehejMhWedemehejeeOg*ekgjejelNf")))) {
            return a.QIHOO;
        }
        if (!TextUtils.isEmpty(m8268a(C3313l.m6341a("023%ekelemggehej6hJedemMf?ehggej%e)emekelegem[d=eledMg"))) || !TextUtils.isEmpty(m8268a(C3313l.m6341a("015Fekelemggehej.hBedemekelegemejed")))) {
            return a.NUBIA;
        }
        if (!TextUtils.isEmpty(m8268a(C3313l.m6341a("021'gjfdgjem^h[fkRgSemMhXfkegedegeieeXg[ekgjejel[f")))) {
            return a.LGE;
        }
        if (!TextUtils.isEmpty(m8268a(C3313l.m6341a("019Gekelemggehej[h2edemedejgjZkhe_fdemejed"))) && m8268a(C3313l.m6341a("0199ekelemggehej=h=edemedejgj.khe3fdemejed")).matches("amigo([\\d.]+)[a-zA-Z]*")) {
            return a.AMIGO;
        }
        for (a aVar : a.values()) {
            if (aVar.m8271a().equalsIgnoreCase(C3479DH.SyncMtd.getManufacturerForFly())) {
                return aVar;
            }
        }
        return a.OTHER;
    }

    private C3521f() {
    }

    /* renamed from: b */
    public String m8270b() {
        String strM8268a;
        switch (AnonymousClass1.f6126a[m8269c().ordinal()]) {
            case 1:
                strM8268a = m8268a(C3313l.m6341a("023IekelemegejehejemehejemeeEgEekgjejel*f)em[fe:eg.g"));
                break;
            case 2:
                strM8268a = m8268a(C3313l.m6341a("021LekelemggehejWh?edemeeBg8ekgjejel!f3em%g5egehej"));
                break;
            case 3:
            case 4:
                strM8268a = m8268a(C3313l.m6341a("0193ekelemggehejIh:edemedejgjQkheGfdemejed"));
                break;
            case 5:
            case 6:
                strM8268a = m8268a(C3313l.m6341a("028@ekelemggehej2hCedemee]gHekgjejel_fSemejLfdKek+gVeg9gfjeh"));
                break;
            case 7:
                strM8268a = m8268a(C3313l.m6341a("024TekelemggehejJh4edemee7gCekgjejelMfPemelOkk,elekeleg"));
                break;
            case 8:
                strM8268a = m8268a(C3313l.m6341a("027,ekelemeeejeeelemelgjemggehej%h?edemedejgjXkhe(fdemejed"));
                if (TextUtils.isEmpty(strM8268a)) {
                    strM8268a = m8268a(C3313l.m6341a("018@ekelemeeejeeelemelgjemeeYg=ekgjejel)f"));
                    break;
                }
                break;
            case 9:
                strM8268a = m8268a(C3313l.m6341a("023KekelemOhgj;eeemek:ghgeNgj2g+emee4g?ekgjejelLf"));
                break;
            case 10:
                strM8268a = m8268a(C3313l.m6341a("022$ekelemggehejXhKedemgj3gf$gj[gKemee+g]ekgjejelLf"));
                break;
            case 11:
                strM8268a = m8268a(C3313l.m6341a("024VekelemggehejVhJedemee-gQekgjejel]fBemekWghge.gjKg"));
                break;
            case 12:
                strM8268a = m8268a(C3313l.m6341a("020;ekelemgjeg_eOekSjEejgj>ef-emee2g6ekgjejel$f"));
                break;
            case 13:
                strM8268a = m8268a(C3313l.m6341a("014!ekelemekelegemeeOgLekgjejel@f"));
                break;
            case 14:
                strM8268a = m8268a(C3313l.m6341a("020AekelemZdje<emfdehMf4elgjemeeXgEekgjejelSf"));
                break;
            case 15:
                strM8268a = m8268a(C3313l.m6341a("018HekelemggehejDh*edemehejeeKg@ekgjejel[f"));
                break;
            case 16:
                strM8268a = m8268a(C3313l.m6341a("023[ekelemggehejOh_edem5f0ehggej^e:emekelegemVd<eled(g"));
                if (TextUtils.isEmpty(strM8268a)) {
                    strM8268a = m8268a(C3313l.m6341a("015PekelemggehejCh9edemekelegemejed"));
                    break;
                }
                break;
            case 17:
                strM8268a = m8268a(C3313l.m6341a("021KgjfdgjemBh(fk[g4em3h<fkegedegeiee=g=ekgjejel?f"));
                break;
            default:
                strM8268a = m8268a(C3313l.m6341a("019JekelemggehejQh4edemedejgj=khe,fdemejed"));
                break;
        }
        if (TextUtils.isEmpty(strM8268a)) {
            return m8268a(C3313l.m6341a("0198ekelemggehej(h6edemedejgj<kheGfdemejed"));
        }
        return strM8268a;
    }

    /* renamed from: a */
    private String m8268a(String str) {
        return C3479DH.SyncMtd.getSystemProperties(str);
    }
}
