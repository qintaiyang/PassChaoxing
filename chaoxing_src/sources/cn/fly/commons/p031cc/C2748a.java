package cn.fly.commons.p031cc;

import android.content.Context;
import android.content.pm.PackageManager;
import cn.fly.commons.BinderC2794t;
import cn.fly.commons.C2789o;
import cn.fly.commons.p031cc.C2759l;
import cn.fly.commons.p031cc.C2770w;
import cn.fly.tools.FlyHandlerThread;
import cn.fly.tools.network.NetCommunicator;
import cn.fly.tools.network.NetworkHelper;
import cn.fly.tools.utils.FlyPersistence;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;

/* renamed from: cn.fly.commons.cc.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2748a {

    /* renamed from: a */
    private static final C2764q f2991a = new C2764q();

    /* renamed from: b */
    private static final C2756i f2992b = new C2756i();

    /* renamed from: c */
    private static final C2761n f2993c = new C2761n();

    /* renamed from: d */
    private static volatile C2759l f2994d;

    /* renamed from: e */
    private static volatile C2759l f2995e;

    /* renamed from: a */
    public static int m3070a() {
        return C2770w.m3141a();
    }

    static {
        try {
            f2994d = new C2759l(new C2759l.a() { // from class: cn.fly.commons.cc.a.1
                @Override // cn.fly.commons.p031cc.C2759l.a
                /* renamed from: a */
                public Object mo3077a(String str, ArrayList<Object> arrayList) {
                    try {
                        if (C2748a.f2995e != null) {
                            return C2748a.f2995e.m3096a(str, arrayList);
                        }
                        return null;
                    } catch (Throwable unused) {
                        return null;
                    }
                }
            });
            f2995e = new C2759l(new C2759l.a() { // from class: cn.fly.commons.cc.a.2
                @Override // cn.fly.commons.p031cc.C2759l.a
                /* renamed from: a */
                public Object mo3077a(String str, ArrayList<Object> arrayList) {
                    return str + "" + arrayList;
                }
            });
            f2994d.m3096a("tt", null);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public static void m3074a(Context context, byte[] bArr, String str, Method method) throws Throwable {
        m3075a(C2770w.m3144a(bArr), context, str, method);
    }

    /* renamed from: a */
    public static void m3072a(Context context, String str, String str2, Method method) throws Throwable {
        m3075a(C2770w.m3143a(str), context, str2, method);
    }

    /* renamed from: a */
    public static void m3073a(Context context, String str, String str2, HashMap<String, Object> map, HashMap<String, Object> map2) throws Throwable {
        C2770w.c cVarM3143a = C2770w.m3143a(str);
        cVarM3143a.m3151a("ss_dhMap", map).m3161a("ss_dataMaps", map2);
        m3075a(cVarM3143a, context, str2, (Method) null);
    }

    /* renamed from: a */
    public static LinkedList<Object> m3071a(Object obj, Object... objArr) throws Throwable {
        return ((C2772y) obj).mo3187b(objArr);
    }

    /* renamed from: a */
    private static void m3075a(C2770w.c cVar, Context context, String str, Method method) throws Throwable {
        cVar.m3150a(C2789o.m3336a("012=gh-jfWdj'diLdidkHe0elWfi"), C2756i.class).m3160a(C2789o.m3336a("003!hcegfc"), C2751d.class).m3160a("SBSP", C2761n.class).m3160a(C2789o.m3336a("004Ehcelglfk"), C2753f.class).m3160a(C2789o.m3336a("015DelfjfkVde=dc+gf!djfc2hCdj3fdFdc"), FlyHandlerThread.class).m3160a(C2789o.m3336a("019IelfjfjdjdkUdNdc^cd[fi,i[gjQfcfOdiddGf7dj"), C2755h.class).m3160a(C2789o.m3336a("017:elfjeddk0eifei,gj6f9fidkXgDddYfFdj"), C2758k.class).m3160a(C2789o.m3336a("019+elfjel?fIdjdddi(cfKeddkAeefci9didkZe"), ServiceConnectionC2762o.class).m3160a(C2789o.m3336a("0178elfjeddkWeifeiEghfffi+f,djdd,f0dj"), C2757j.class).m3160a(C2789o.m3336a("017'elfjegTfi@fgdkdjehedDdggNff.dcSeh"), C2760m.class).m3160a(C2789o.m3336a("009QelfjfkSdeFdcMgfJdj"), C2759l.class).m3160a(C2789o.m3336a("003(hceged"), NetCommunicator.class).m3160a(C2789o.m3336a("004!hcegfcgh"), NetworkHelper.NetworkTimeOut.class).m3160a("NoVaDataException", FlyPersistence.NoValidDataException.class).m3160a(C2789o.m3336a("003=fkdkee"), BinderC2794t.class).m3158a(C2755h.class, C2755h.class).m3158a(C2757j.class, C2757j.class).m3158a(ServiceConnectionC2762o.class, C2763p.class).m3158a(C2760m.class, C2760m.class).m3158a(C2764q.class, C2764q.class).m3158a(C2756i.class, C2756i.class).m3158a(C2751d.class, C2751d.class).m3158a(C2753f.class, C2754g.class).m3158a(Context.class, C2750c.class).m3158a(PackageManager.class, C2752e.class).m3158a(C2761n.class, C2761n.class).m3158a(BinderC2794t.class, C2749b.class).m3161a("ss_sdh", f2993c).m3161a("ss_opSet", f2992b).m3161a("ss_suls", f2991a).m3161a(C2789o.m3336a("015?fifidh_cHdk@eif3ei*i:gl[d4dj_d=df"), context).m3161a(C2789o.m3336a("014,fifidhfiSid djJi4glXd?dj)dZdffi"), str).m3161a(C2789o.m3336a("012Zfifidhfi0idPdj^i'fcdidfJf"), Long.valueOf(System.currentTimeMillis())).m3161a(C2789o.m3336a("006;fifidhdfdc]j"), method).m3159a(C2789o.m3336a("016cVdkdfdfdkLedjWdlfidcehdl[c;dcTc"));
        cVar.m3152a();
    }
}
