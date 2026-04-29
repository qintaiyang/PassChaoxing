package cn.fly.commons.p079cc;

import android.content.Context;
import android.content.pm.PackageManager;
import cn.fly.commons.BinderC3393t;
import cn.fly.commons.C3388o;
import cn.fly.commons.p079cc.C3358l;
import cn.fly.commons.p079cc.C3369w;
import cn.fly.tools.FlyHandlerThread;
import cn.fly.tools.network.NetCommunicator;
import cn.fly.tools.network.NetworkHelper;
import cn.fly.tools.utils.FlyPersistence;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;

/* renamed from: cn.fly.commons.cc.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3347a {

    /* renamed from: a */
    private static final C3363q f4940a = new C3363q();

    /* renamed from: b */
    private static final C3355i f4941b = new C3355i();

    /* renamed from: c */
    private static final C3360n f4942c = new C3360n();

    /* renamed from: d */
    private static volatile C3358l f4943d;

    /* renamed from: e */
    private static volatile C3358l f4944e;

    /* renamed from: a */
    public static int m6640a() {
        return C3369w.m6711a();
    }

    static {
        try {
            f4943d = new C3358l(new C3358l.a() { // from class: cn.fly.commons.cc.a.1
                @Override // cn.fly.commons.p079cc.C3358l.a
                /* renamed from: a */
                public Object mo6647a(String str, ArrayList<Object> arrayList) {
                    try {
                        if (C3347a.f4944e != null) {
                            return C3347a.f4944e.m6666a(str, arrayList);
                        }
                        return null;
                    } catch (Throwable unused) {
                        return null;
                    }
                }
            });
            f4944e = new C3358l(new C3358l.a() { // from class: cn.fly.commons.cc.a.2
                @Override // cn.fly.commons.p079cc.C3358l.a
                /* renamed from: a */
                public Object mo6647a(String str, ArrayList<Object> arrayList) {
                    return str + "" + arrayList;
                }
            });
            f4943d.m6666a(PushConstants.PUSH_NOTIFICATION_CREATE_TIMES_TAMP, null);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public static void m6644a(Context context, byte[] bArr, String str, Method method) throws Throwable {
        m6645a(C3369w.m6714a(bArr), context, str, method);
    }

    /* renamed from: a */
    public static void m6642a(Context context, String str, String str2, Method method) throws Throwable {
        m6645a(C3369w.m6713a(str), context, str2, method);
    }

    /* renamed from: a */
    public static void m6643a(Context context, String str, String str2, HashMap<String, Object> map, HashMap<String, Object> map2) throws Throwable {
        C3369w.c cVarM6713a = C3369w.m6713a(str);
        cVarM6713a.m6721a("ss_dhMap", map).m6731a("ss_dataMaps", map2);
        m6645a(cVarM6713a, context, str2, (Method) null);
    }

    /* renamed from: a */
    public static LinkedList<Object> m6641a(Object obj, Object... objArr) throws Throwable {
        return ((C3371y) obj).mo6757b(objArr);
    }

    /* renamed from: a */
    private static void m6645a(C3369w.c cVar, Context context, String str, Method method) throws Throwable {
        cVar.m6720a(C3388o.m6899a("012=gh-jfWdj'diLdidkHe0elWfi"), C3355i.class).m6730a(C3388o.m6899a("003!hcegfc"), C3350d.class).m6730a("SBSP", C3360n.class).m6730a(C3388o.m6899a("004Ehcelglfk"), C3352f.class).m6730a(C3388o.m6899a("015DelfjfkVde=dc+gf!djfc2hCdj3fdFdc"), FlyHandlerThread.class).m6730a(C3388o.m6899a("019IelfjfjdjdkUdNdc^cd[fi,i[gjQfcfOdiddGf7dj"), C3354h.class).m6730a(C3388o.m6899a("017:elfjeddk0eifei,gj6f9fidkXgDddYfFdj"), C3357k.class).m6730a(C3388o.m6899a("019+elfjel?fIdjdddi(cfKeddkAeefci9didkZe"), ServiceConnectionC3361o.class).m6730a(C3388o.m6899a("0178elfjeddkWeifeiEghfffi+f,djdd,f0dj"), C3356j.class).m6730a(C3388o.m6899a("017'elfjegTfi@fgdkdjehedDdggNff.dcSeh"), C3359m.class).m6730a(C3388o.m6899a("009QelfjfkSdeFdcMgfJdj"), C3358l.class).m6730a(C3388o.m6899a("003(hceged"), NetCommunicator.class).m6730a(C3388o.m6899a("004!hcegfcgh"), NetworkHelper.NetworkTimeOut.class).m6730a("NoVaDataException", FlyPersistence.NoValidDataException.class).m6730a(C3388o.m6899a("003=fkdkee"), BinderC3393t.class).m6728a(C3354h.class, C3354h.class).m6728a(C3356j.class, C3356j.class).m6728a(ServiceConnectionC3361o.class, C3362p.class).m6728a(C3359m.class, C3359m.class).m6728a(C3363q.class, C3363q.class).m6728a(C3355i.class, C3355i.class).m6728a(C3350d.class, C3350d.class).m6728a(C3352f.class, C3353g.class).m6728a(Context.class, C3349c.class).m6728a(PackageManager.class, C3351e.class).m6728a(C3360n.class, C3360n.class).m6728a(BinderC3393t.class, C3348b.class).m6731a("ss_sdh", f4942c).m6731a("ss_opSet", f4941b).m6731a("ss_suls", f4940a).m6731a(C3388o.m6899a("015?fifidh_cHdk@eif3ei*i:gl[d4dj_d=df"), context).m6731a(C3388o.m6899a("014,fifidhfiSid djJi4glXd?dj)dZdffi"), str).m6731a(C3388o.m6899a("012Zfifidhfi0idPdj^i'fcdidfJf"), Long.valueOf(System.currentTimeMillis())).m6731a(C3388o.m6899a("006;fifidhdfdc]j"), method).m6729a(C3388o.m6899a("016cVdkdfdfdkLedjWdlfidcehdl[c;dcTc"));
        cVar.m6722a();
    }
}
