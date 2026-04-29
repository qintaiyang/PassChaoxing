package cn.fly.tools.utils;

import android.annotation.SuppressLint;
import android.content.Context;
import android.location.GnssStatus;
import android.os.Handler;
import cn.fly.FlySDK;
import cn.fly.commons.C2858e;
import cn.fly.commons.CSCenter;
import cn.fly.commons.p043a.C2797l;
import cn.fly.tools.FlyLog;
import cn.fly.tools.p053b.C2935e;
import cn.fly.tools.p053b.C2938h;
import cn.fly.tools.utils.C2963DH;
import cn.fly.tools.utils.ReflectHelper;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@SuppressLint({"MissingPermission"})
/* renamed from: cn.fly.tools.utils.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3004e {

    /* renamed from: a */
    private static C3004e f4396a;

    /* renamed from: j */
    private static final Object f4397j = new Object();

    /* renamed from: d */
    private volatile Object f4400d;

    /* renamed from: f */
    private volatile Class<?> f4402f;

    /* renamed from: g */
    private long f4403g;

    /* renamed from: h */
    private a f4404h;

    /* renamed from: i */
    private volatile Object f4405i;

    /* renamed from: b */
    private volatile List f4398b = new ArrayList();

    /* renamed from: c */
    private volatile List f4399c = new ArrayList();

    /* renamed from: e */
    private volatile Object f4401e = m4965g();

    /* renamed from: cn.fly.tools.utils.e$a */
    public interface a {
        /* renamed from: a */
        void mo3019a();
    }

    /* renamed from: a */
    public static C3004e m4950a() {
        if (f4396a == null) {
            synchronized (C3004e.class) {
                try {
                    if (f4396a == null) {
                        f4396a = new C3004e();
                    }
                } finally {
                }
            }
        }
        return f4396a;
    }

    /* renamed from: b */
    private Object m4957b(String str) {
        if (C2963DH.SyncMtd.getOSVersionIntForFly() <= 25) {
            return C2935e.m4454a(FlySDK.getContext()).m4465b(str);
        }
        try {
            return C2938h.m4472a(FlySDK.getContext(), str);
        } catch (Throwable unused) {
            return C2935e.m4454a(FlySDK.getContext()).m4465b(str);
        }
    }

    /* renamed from: e */
    private void m4962e() {
        if (C2858e.m3509g()) {
            try {
                if (C2963DH.SyncMtd.checkPermission(C2797l.m3050a("039efOedekelejedemWkg9ekegejgjgjejelNf@emgefefehjfmfmeihdfffhhjeigfhifegegdffhifh"))) {
                    if (this.f4400d == null) {
                        this.f4400d = C2963DH.SyncMtd.getSystemServiceSafe(C2797l.m3050a("008h_el+dejNejelHf"));
                    }
                    if (this.f4400d == null) {
                        return;
                    }
                    if (C2963DH.SyncMtd.getOSVersionIntForFly() < 31 && FlySDK.getContext().getApplicationInfo().targetSdkVersion < 31) {
                        C2797l.m3049a().m3059b().post(new Runnable() { // from class: cn.fly.tools.utils.e.1
                            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                            @Override // java.lang.Runnable
                            public void run() {
                                NBSRunnableInstrumentation.preRunMethod(this);
                                try {
                                    ReflectHelper.invokeInstanceMethod(C3004e.this.f4400d, C2797l.m3050a("020eUededje(k.gjfmIjej0ehgjgfejgj jgfg_ek"), new Object[]{C3004e.this.m4964f()}, new Class[]{Class.forName(C2797l.m3050a("026efXedekelejedemIhOel2dej3ejelPf<emje<kAgjfm[jejNehgj") + "$" + C2797l.m3050a("008(gfejgjRjgfgAek"))});
                                    FlyLog.getInstance().m4628d("[212] rg < 31", new Object[0]);
                                } catch (Throwable th) {
                                    FlyLog.getInstance().m4630d(th, "%s", "[cl]");
                                }
                                NBSRunnableInstrumentation.sufRunMethod(this);
                            }
                        });
                    } else if (C2963DH.SyncMtd.getOSVersionIntForFly() >= 31) {
                        ReflectHelper.invokeInstanceMethod(this.f4400d, C2797l.m3050a("026*ekUgNfkejgj.jg^ekjeCf$gjgjfm(jej7ehgjfe7ehh@gg@ed_fi"), new Object[]{m4966h(), C2797l.m3049a().m3059b()}, new Class[]{C3017r.m5049a(), Handler.class});
                        FlyLog.getInstance().m4628d("[212] rg >= 31", new Object[0]);
                    }
                }
            } catch (Throwable th) {
                FlyLog.getInstance().m4630d(th, "%s", "[212]");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public Object m4964f() throws Throwable {
        HashMap map = new HashMap();
        final int iIdentityHashCode = System.identityHashCode(map);
        map.put(C2797l.m3050a("018(el7fFjeKkVgjfm6jejJehgjfe9iefKfk.g5ed"), new ReflectHelper.InterfaceC2985a<Object[], Object>() { // from class: cn.fly.tools.utils.e.2
            @Override // cn.fly.tools.utils.ReflectHelper.InterfaceC2985a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public Object mo3646a(Object[] objArr) {
                if (objArr == null || ((Integer) objArr[0]).intValue() != 4) {
                    return null;
                }
                C3004e.this.m4967i();
                return null;
            }
        });
        map.put("equals", new ReflectHelper.InterfaceC2985a<Object[], Object>() { // from class: cn.fly.tools.utils.e.3
            @Override // cn.fly.tools.utils.ReflectHelper.InterfaceC2985a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public Object mo3646a(Object[] objArr) {
                if (objArr != null) {
                    Object obj = objArr[0];
                    if (obj != null) {
                        return Boolean.valueOf(obj.hashCode() == iIdentityHashCode);
                    }
                }
                return Boolean.FALSE;
            }
        });
        map.put(C2797l.m3050a("008ie4gj_i*feeled]g"), new ReflectHelper.InterfaceC2985a<Object[], Object>() { // from class: cn.fly.tools.utils.e.4
            @Override // cn.fly.tools.utils.ReflectHelper.InterfaceC2985a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public Object mo3646a(Object[] objArr) {
                return Integer.valueOf(iIdentityHashCode);
            }
        });
        return ReflectHelper.createProxy((Map<String, ReflectHelper.InterfaceC2985a<Object[], Object>>) map, (Class<?>[]) new Class[]{Class.forName(C2797l.m3050a("026efFedekelejedemUh1el(dej$ejelWf7emje5kJgjfm9jejUehgj") + "$" + C2797l.m3050a("008)gfejgj%jgfgCek"))});
    }

    /* renamed from: g */
    private Object m4965g() {
        HashMap map = new HashMap();
        final int iIdentityHashCode = System.identityHashCode(map);
        try {
            map.put(C2797l.m3050a("017.elYfFgfel-dej8ejel[fUfeXiefJfkLg,ed"), new ReflectHelper.InterfaceC2985a<Object[], Object>() { // from class: cn.fly.tools.utils.e.5
                @Override // cn.fly.tools.utils.ReflectHelper.InterfaceC2985a
                /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public Object mo3646a(Object[] objArr) {
                    if (objArr != null) {
                        try {
                            if (objArr.length > 0) {
                                FlyLog.getInstance().m4628d("[212] oncge" + objArr[0], new Object[0]);
                                Object obj = objArr[0];
                                if (obj instanceof List) {
                                    C3004e.this.f4399c.addAll((List) obj);
                                } else {
                                    C3004e.this.f4399c.add(objArr[0]);
                                }
                            }
                        } catch (Throwable th) {
                            try {
                                FlyLog.getInstance().m4629d(th);
                                synchronized (C3004e.f4397j) {
                                    C3004e.f4397j.notifyAll();
                                    return null;
                                }
                            } catch (Throwable th2) {
                                synchronized (C3004e.f4397j) {
                                    C3004e.f4397j.notifyAll();
                                    throw th2;
                                }
                            }
                        }
                    }
                    C3004e.this.m4968j();
                    synchronized (C3004e.f4397j) {
                        C3004e.f4397j.notifyAll();
                    }
                    return null;
                }
            });
            map.put("equals", new ReflectHelper.InterfaceC2985a<Object[], Object>() { // from class: cn.fly.tools.utils.e.6
                @Override // cn.fly.tools.utils.ReflectHelper.InterfaceC2985a
                /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public Object mo3646a(Object[] objArr) {
                    Object obj;
                    FlyLog.getInstance().m4628d("equals " + objArr, new Object[0]);
                    if (objArr == null || (obj = objArr[0]) == null) {
                        return Boolean.FALSE;
                    }
                    return Boolean.valueOf(obj.hashCode() == iIdentityHashCode);
                }
            });
            map.put(C2797l.m3050a("008ie@gjJi0feeledNg"), new ReflectHelper.InterfaceC2985a<Object[], Object>() { // from class: cn.fly.tools.utils.e.7
                @Override // cn.fly.tools.utils.ReflectHelper.InterfaceC2985a
                /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public Object mo3646a(Object[] objArr) {
                    FlyLog.getInstance().m4628d(C2797l.m3050a("008ieZgjNiXfeeled g"), new Object[0]);
                    return Integer.valueOf(iIdentityHashCode);
                }
            });
            return ReflectHelper.createProxy((Map<String, ReflectHelper.InterfaceC2985a<Object[], Object>>) map, (Class<?>[]) new Class[]{m4969k()});
        } catch (Throwable th) {
            FlyLog.getInstance().m4629d(th);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public void m4967i() {
        try {
            a aVar = this.f4404h;
            if (aVar != null) {
                aVar.mo3019a();
            }
        } catch (Throwable th) {
            FlyLog.getInstance().m4630d(th, "%s", "[cl]");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public void m4968j() {
        if (this.f4401e != null) {
            ReflectHelper.invokeInstanceMethod(this.f4400d, C2797l.m3050a("013Pek7g8egelee%g%fl*k5ed@ejgSgj"), new Object[]{this.f4401e}, new Class[]{m4969k()}, null);
        }
    }

    /* renamed from: k */
    private Class<?> m4969k() {
        if (this.f4402f == null) {
            try {
                this.f4402f = Class.forName(C2797l.m3050a("033efAedekelejedem_h%elVdej(ejelDf,emgfel)dej9ejel*fWgfejgj*jgfgWek"));
            } catch (Throwable unused) {
            }
        }
        return this.f4402f;
    }

    /* renamed from: c */
    public Object m4975c() {
        return m4957b(C2797l.m3050a("003Cfk?kWgj"));
    }

    private C3004e() {
    }

    /* renamed from: h */
    private GnssStatus.Callback m4966h() {
        if (C2963DH.SyncMtd.getOSVersionIntForFly() >= 31) {
            return new GnssStatus.Callback() { // from class: cn.fly.tools.utils.e.8
                @Override // android.location.GnssStatus.Callback
                public void onSatelliteStatusChanged(GnssStatus gnssStatus) {
                    super.onSatelliteStatusChanged(gnssStatus);
                    C3004e.this.m4967i();
                }
            };
        }
        return null;
    }

    /* renamed from: b */
    private void m4958b(Context context, String str, long j9) {
        if (C2858e.m3507e()) {
            try {
                C2935e.m4454a(context).m4462a(str, 1000L, 0.0f, this.f4401e);
                f4397j.wait(j9);
            } catch (Throwable th) {
                FlyLog.getInstance().m4629d(th);
            }
            m4968j();
        }
    }

    /* renamed from: a */
    public void m4971a(a aVar) {
        this.f4404h = aVar;
        m4962e();
    }

    /* renamed from: a */
    public List m4970a(Context context, int i9, int i10, boolean z9, boolean z10) {
        ArrayList arrayList = new ArrayList();
        if (CSCenter.getInstance().isLocationDataEnable()) {
            arrayList.addAll(m4953a(z10));
            if (!arrayList.isEmpty()) {
                return arrayList;
            }
            synchronized (f4397j) {
                try {
                    arrayList.addAll(m4953a(z10));
                    if (arrayList.isEmpty()) {
                        arrayList.addAll(m4952a(context, i9, i10, z9));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return arrayList;
        }
        arrayList.add(CSCenter.getInstance().getLocation());
        return arrayList;
    }

    /* renamed from: b */
    public Object m4974b() {
        return this.f4405i;
    }

    /* renamed from: a */
    private List m4952a(Context context, int i9, int i10, boolean z9) {
        Object objM4957b;
        Object objM4957b2;
        ArrayList arrayList = new ArrayList();
        try {
            if (C2963DH.SyncMtd.checkPermission(C2797l.m3050a("039ef0edekelejedemPkg.ekegejgjgjejel;fMemgefefehjfmfmeihdfffhhjeigfhifegegdffhifh")) || C2963DH.SyncMtd.checkPermission(C2797l.m3050a("041ef5edekelejedem^kgMekegejgjgjejel+fGemgefefehjfmfmeifehigehkfmhjeigfhifegegdffhifh"))) {
                if (this.f4400d == null) {
                    this.f4400d = C2963DH.SyncMtd.getSystemServiceSafe(C2797l.m3050a("008hOelXdejRejel%f"));
                }
                if (this.f4400d == null) {
                    return null;
                }
                synchronized (f4397j) {
                    if (i9 != 0) {
                        try {
                            if (m4955a(this.f4400d, C2797l.m3050a("003!fk:k4gj"))) {
                                m4954a(context, C2797l.m3050a("003Qfk8k2gj"), i9 * 1000);
                            }
                        } finally {
                        }
                    }
                    if (i10 != 0 && m4955a(this.f4400d, C2797l.m3050a("007fgjYghelekfi"))) {
                        m4954a(context, C2797l.m3050a("007fgjMghelekfi"), i10 * 1000);
                    }
                }
            }
            if (this.f4399c.isEmpty() && z9) {
                Object objM4957b3 = m4957b(C2797l.m3050a("003%fk%k+gj"));
                if (objM4957b3 != null) {
                    this.f4399c.add(objM4957b3);
                }
                if (this.f4399c.isEmpty() && (objM4957b2 = m4957b(C2797l.m3050a("007fgj)ghelekfi"))) != null) {
                    this.f4399c.add(objM4957b2);
                }
                if (this.f4399c.isEmpty() && (objM4957b = m4957b("passive")) != null) {
                    this.f4399c.add(objM4957b);
                }
            }
            if (!this.f4399c.isEmpty()) {
                for (Object obj : this.f4399c) {
                    if (obj != null) {
                        this.f4398b.add(ReflectHelper.newInstance(ReflectHelper.importClass(C2797l.m3050a("025efWedekelejedemPh+el(dej!ejelXf$emgfel6dej)ejelPf")), obj));
                        arrayList.add(ReflectHelper.newInstance(ReflectHelper.importClass(C2797l.m3050a("025efRedekelejedemShPel6dejCejel+fMemgfel%dej)ejel>f")), obj));
                    }
                }
                this.f4403g = System.currentTimeMillis();
                this.f4399c.clear();
            }
            return arrayList;
        } catch (Throwable th) {
            FlyLog.getInstance().m4629d(th);
            return arrayList;
        }
    }

    /* renamed from: a */
    private void m4954a(Context context, String str, long j9) {
        if (C2963DH.SyncMtd.getOSVersionIntForFly() <= 25) {
            m4958b(context, str, j9);
            return;
        }
        try {
            Object objM4473a = C2938h.m4473a(context, str, j9);
            if (objM4473a != null) {
                this.f4399c.add(objM4473a);
            }
        } catch (Throwable th) {
            FlyLog.getInstance().m4628d("[212] cur err " + th, new Object[0]);
            m4958b(context, str, j9);
        }
    }

    /* renamed from: a */
    private boolean m4955a(Object obj, String str) {
        return C2858e.m3507e() && ((Boolean) ReflectHelper.invokeInstanceMethodNoThrow(obj, C2797l.m3050a("0170ejgjhmekeleeejed2g=ekhjNfeNggThg(ed"), Boolean.FALSE, str)).booleanValue();
    }

    /* renamed from: a */
    private List m4953a(boolean z9) {
        ArrayList arrayList = new ArrayList();
        if (!z9) {
            try {
                if (!this.f4398b.isEmpty() && System.currentTimeMillis() - this.f4403g <= 180000) {
                    for (Object obj : this.f4398b) {
                        if (obj != null) {
                            arrayList.add(ReflectHelper.newInstance(ReflectHelper.importClass(C2797l.m3050a("025ef.edekelejedemDh:el7dejUejel+f@emgfel4dej-ejelUf")), obj));
                        }
                    }
                    return arrayList;
                }
            } catch (Throwable th) {
                FlyLog.getInstance().m4629d(th);
                return arrayList;
            }
        }
        this.f4398b.clear();
        return arrayList;
    }

    /* renamed from: a */
    public void m4972a(Object obj) {
        if (obj != null) {
            this.f4405i = obj;
        }
    }

    /* renamed from: a */
    public boolean m4973a(String str) {
        if (C2797l.m3050a("003*fkRk0gj").equalsIgnoreCase(str) && C2963DH.SyncMtd.checkPermission(C2797l.m3050a("039efRedekelejedem0kg1ekegejgjgjejel[fOemgefefehjfmfmeihdfffhhjeigfhifegegdffhifh"))) {
            return true;
        }
        if (C2797l.m3050a("007fgj.ghelekfi").equalsIgnoreCase(str) && C2963DH.SyncMtd.checkPermission(C2797l.m3050a("039efZedekelejedem(kg@ekegejgjgjejelPf0emgefefehjfmfmeihdfffhhjeigfhifegegdffhifh"))) {
            return true;
        }
        if (C2797l.m3050a("007fgj-ghelekfi").equalsIgnoreCase(str) && C2963DH.SyncMtd.checkPermission(C2797l.m3050a("041ef7edekelejedemUkg]ekegejgjgjejel'fUemgefefehjfmfmeifehigehkfmhjeigfhifegegdffhifh"))) {
            return true;
        }
        if ("passive".equalsIgnoreCase(str) && C2963DH.SyncMtd.checkPermission(C2797l.m3050a("039efRedekelejedem<kgVekegejgjgjejel!f?emgefefehjfmfmeihdfffhhjeigfhifegegdffhifh"))) {
            return true;
        }
        return "passive".equalsIgnoreCase(str) && C2963DH.SyncMtd.checkPermission(C2797l.m3050a("041efGedekelejedem^kgAekegejgjgjejel^f]emgefefehjfmfmeifehigehkfmhjeigfhifegegdffhifh"));
    }
}
