package cn.fly.commons.p046cc;

import android.content.Context;
import android.content.pm.PackageManager;
import cn.fly.commons.BinderC2877t;
import cn.fly.commons.C2872o;
import cn.fly.commons.p046cc.C2842l;
import cn.fly.commons.p046cc.C2853w;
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
public class C2831a {

    /* renamed from: a */
    private static final C2847q f3233a = new C2847q();

    /* renamed from: b */
    private static final C2839i f3234b = new C2839i();

    /* renamed from: c */
    private static final C2844n f3235c = new C2844n();

    /* renamed from: d */
    private static volatile C2842l f3236d;

    /* renamed from: e */
    private static volatile C2842l f3237e;

    /* renamed from: a */
    public static int m3349a() {
        return C2853w.m3420a();
    }

    static {
        try {
            f3236d = new C2842l(new C2842l.a() { // from class: cn.fly.commons.cc.a.1
                @Override // cn.fly.commons.p046cc.C2842l.a
                /* renamed from: a */
                public Object mo3356a(String str, ArrayList<Object> arrayList) {
                    try {
                        if (C2831a.f3237e != null) {
                            return C2831a.f3237e.m3375a(str, arrayList);
                        }
                        return null;
                    } catch (Throwable unused) {
                        return null;
                    }
                }
            });
            f3237e = new C2842l(new C2842l.a() { // from class: cn.fly.commons.cc.a.2
                @Override // cn.fly.commons.p046cc.C2842l.a
                /* renamed from: a */
                public Object mo3356a(String str, ArrayList<Object> arrayList) {
                    return str + "" + arrayList;
                }
            });
            f3236d.m3375a("tt", null);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public static void m3353a(Context context, byte[] bArr, String str, Method method) throws Throwable {
        m3354a(C2853w.m3423a(bArr), context, str, method);
    }

    /* renamed from: a */
    public static void m3351a(Context context, String str, String str2, Method method) throws Throwable {
        m3354a(C2853w.m3422a(str), context, str2, method);
    }

    /* renamed from: a */
    public static void m3352a(Context context, String str, String str2, HashMap<String, Object> map, HashMap<String, Object> map2) throws Throwable {
        C2853w.c cVarM3422a = C2853w.m3422a(str);
        cVarM3422a.m3430a("ss_dhMap", map).m3440a("ss_dataMaps", map2);
        m3354a(cVarM3422a, context, str2, (Method) null);
    }

    /* renamed from: a */
    public static LinkedList<Object> m3350a(Object obj, Object... objArr) throws Throwable {
        return ((C2855y) obj).mo3466b(objArr);
    }

    /* renamed from: a */
    private static void m3354a(C2853w.c cVar, Context context, String str, Method method) throws Throwable {
        cVar.m3429a(C2872o.m3608a("012=gh-jfWdj'diLdidkHe0elWfi"), C2839i.class).m3439a(C2872o.m3608a("003!hcegfc"), C2834d.class).m3439a("SBSP", C2844n.class).m3439a(C2872o.m3608a("004Ehcelglfk"), C2836f.class).m3439a(C2872o.m3608a("015DelfjfkVde=dc+gf!djfc2hCdj3fdFdc"), FlyHandlerThread.class).m3439a(C2872o.m3608a("019IelfjfjdjdkUdNdc^cd[fi,i[gjQfcfOdiddGf7dj"), C2838h.class).m3439a(C2872o.m3608a("017:elfjeddk0eifei,gj6f9fidkXgDddYfFdj"), C2841k.class).m3439a(C2872o.m3608a("019+elfjel?fIdjdddi(cfKeddkAeefci9didkZe"), ServiceConnectionC2845o.class).m3439a(C2872o.m3608a("0178elfjeddkWeifeiEghfffi+f,djdd,f0dj"), C2840j.class).m3439a(C2872o.m3608a("017'elfjegTfi@fgdkdjehedDdggNff.dcSeh"), C2843m.class).m3439a(C2872o.m3608a("009QelfjfkSdeFdcMgfJdj"), C2842l.class).m3439a(C2872o.m3608a("003(hceged"), NetCommunicator.class).m3439a(C2872o.m3608a("004!hcegfcgh"), NetworkHelper.NetworkTimeOut.class).m3439a("NoVaDataException", FlyPersistence.NoValidDataException.class).m3439a(C2872o.m3608a("003=fkdkee"), BinderC2877t.class).m3437a(C2838h.class, C2838h.class).m3437a(C2840j.class, C2840j.class).m3437a(ServiceConnectionC2845o.class, C2846p.class).m3437a(C2843m.class, C2843m.class).m3437a(C2847q.class, C2847q.class).m3437a(C2839i.class, C2839i.class).m3437a(C2834d.class, C2834d.class).m3437a(C2836f.class, C2837g.class).m3437a(Context.class, C2833c.class).m3437a(PackageManager.class, C2835e.class).m3437a(C2844n.class, C2844n.class).m3437a(BinderC2877t.class, C2832b.class).m3440a("ss_sdh", f3235c).m3440a("ss_opSet", f3234b).m3440a("ss_suls", f3233a).m3440a(C2872o.m3608a("015?fifidh_cHdk@eif3ei*i:gl[d4dj_d=df"), context).m3440a(C2872o.m3608a("014,fifidhfiSid djJi4glXd?dj)dZdffi"), str).m3440a(C2872o.m3608a("012Zfifidhfi0idPdj^i'fcdidfJf"), Long.valueOf(System.currentTimeMillis())).m3440a(C2872o.m3608a("006;fifidhdfdc]j"), method).m3438a(C2872o.m3608a("016cVdkdfdfdkLedjWdlfidcehdl[c;dcTc"));
        cVar.m3431a();
    }
}
