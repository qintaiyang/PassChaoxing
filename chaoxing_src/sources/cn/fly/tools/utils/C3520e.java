package cn.fly.tools.utils;

import android.annotation.SuppressLint;
import android.content.Context;
import android.location.GnssStatus;
import android.os.Handler;
import cn.fly.FlySDK;
import cn.fly.commons.C3374e;
import cn.fly.commons.CSCenter;
import cn.fly.commons.p076a.C3313l;
import cn.fly.tools.FlyLog;
import cn.fly.tools.p086b.C3451e;
import cn.fly.tools.p086b.C3454h;
import cn.fly.tools.utils.C3479DH;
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
public class C3520e {

    /* renamed from: a */
    private static C3520e f6103a;

    /* renamed from: j */
    private static final Object f6104j = new Object();

    /* renamed from: d */
    private volatile Object f6107d;

    /* renamed from: f */
    private volatile Class<?> f6109f;

    /* renamed from: g */
    private long f6110g;

    /* renamed from: h */
    private a f6111h;

    /* renamed from: i */
    private volatile Object f6112i;

    /* renamed from: b */
    private volatile List f6105b = new ArrayList();

    /* renamed from: c */
    private volatile List f6106c = new ArrayList();

    /* renamed from: e */
    private volatile Object f6108e = m8256g();

    /* renamed from: cn.fly.tools.utils.e$a */
    public interface a {
        /* renamed from: a */
        void mo6310a();
    }

    /* renamed from: a */
    public static C3520e m8241a() {
        if (f6103a == null) {
            synchronized (C3520e.class) {
                try {
                    if (f6103a == null) {
                        f6103a = new C3520e();
                    }
                } finally {
                }
            }
        }
        return f6103a;
    }

    /* renamed from: b */
    private Object m8248b(String str) {
        if (C3479DH.SyncMtd.getOSVersionIntForFly() <= 25) {
            return C3451e.m7745a(FlySDK.getContext()).m7756b(str);
        }
        try {
            return C3454h.m7763a(FlySDK.getContext(), str);
        } catch (Throwable unused) {
            return C3451e.m7745a(FlySDK.getContext()).m7756b(str);
        }
    }

    /* renamed from: e */
    private void m8253e() {
        if (C3374e.m6800g()) {
            try {
                if (C3479DH.SyncMtd.checkPermission(C3313l.m6341a("039efOedekelejedemWkg9ekegejgjgjejelNf@emgefefehjfmfmeihdfffhhjeigfhifegegdffhifh"))) {
                    if (this.f6107d == null) {
                        this.f6107d = C3479DH.SyncMtd.getSystemServiceSafe(C3313l.m6341a("008h_el+dejNejelHf"));
                    }
                    if (this.f6107d == null) {
                        return;
                    }
                    if (C3479DH.SyncMtd.getOSVersionIntForFly() < 31 && FlySDK.getContext().getApplicationInfo().targetSdkVersion < 31) {
                        C3313l.m6340a().m6350b().post(new Runnable() { // from class: cn.fly.tools.utils.e.1
                            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                            @Override // java.lang.Runnable
                            public void run() {
                                NBSRunnableInstrumentation.preRunMethod(this);
                                try {
                                    ReflectHelper.invokeInstanceMethod(C3520e.this.f6107d, C3313l.m6341a("020eUededje(k.gjfmIjej0ehgjgfejgj jgfg_ek"), new Object[]{C3520e.this.m8255f()}, new Class[]{Class.forName(C3313l.m6341a("026efXedekelejedemIhOel2dej3ejelPf<emje<kAgjfm[jejNehgj") + "$" + C3313l.m6341a("008(gfejgjRjgfgAek"))});
                                    FlyLog.getInstance().m7919d("[212] rg < 31", new Object[0]);
                                } catch (Throwable th2) {
                                    FlyLog.getInstance().m7921d(th2, "%s", "[cl]");
                                }
                                NBSRunnableInstrumentation.sufRunMethod(this);
                            }
                        });
                    } else if (C3479DH.SyncMtd.getOSVersionIntForFly() >= 31) {
                        ReflectHelper.invokeInstanceMethod(this.f6107d, C3313l.m6341a("026*ekUgNfkejgj.jg^ekjeCf$gjgjfm(jej7ehgjfe7ehh@gg@ed_fi"), new Object[]{m8257h(), C3313l.m6340a().m6350b()}, new Class[]{C3533r.m8340a(), Handler.class});
                        FlyLog.getInstance().m7919d("[212] rg >= 31", new Object[0]);
                    }
                }
            } catch (Throwable th2) {
                FlyLog.getInstance().m7921d(th2, "%s", "[212]");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public Object m8255f() throws Throwable {
        HashMap map = new HashMap();
        final int iIdentityHashCode = System.identityHashCode(map);
        map.put(C3313l.m6341a("018(el7fFjeKkVgjfm6jejJehgjfe9iefKfk.g5ed"), new ReflectHelper.InterfaceC3501a<Object[], Object>() { // from class: cn.fly.tools.utils.e.2
            @Override // cn.fly.tools.utils.ReflectHelper.InterfaceC3501a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public Object mo6937a(Object[] objArr) {
                if (objArr == null || ((Integer) objArr[0]).intValue() != 4) {
                    return null;
                }
                C3520e.this.m8258i();
                return null;
            }
        });
        map.put("equals", new ReflectHelper.InterfaceC3501a<Object[], Object>() { // from class: cn.fly.tools.utils.e.3
            @Override // cn.fly.tools.utils.ReflectHelper.InterfaceC3501a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public Object mo6937a(Object[] objArr) {
                if (objArr != null) {
                    Object obj = objArr[0];
                    if (obj != null) {
                        return Boolean.valueOf(obj.hashCode() == iIdentityHashCode);
                    }
                }
                return Boolean.FALSE;
            }
        });
        map.put(C3313l.m6341a("008ie4gj_i*feeled]g"), new ReflectHelper.InterfaceC3501a<Object[], Object>() { // from class: cn.fly.tools.utils.e.4
            @Override // cn.fly.tools.utils.ReflectHelper.InterfaceC3501a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public Object mo6937a(Object[] objArr) {
                return Integer.valueOf(iIdentityHashCode);
            }
        });
        return ReflectHelper.createProxy((Map<String, ReflectHelper.InterfaceC3501a<Object[], Object>>) map, (Class<?>[]) new Class[]{Class.forName(C3313l.m6341a("026efFedekelejedemUh1el(dej$ejelWf7emje5kJgjfm9jejUehgj") + "$" + C3313l.m6341a("008)gfejgj%jgfgCek"))});
    }

    /* renamed from: g */
    private Object m8256g() {
        HashMap map = new HashMap();
        final int iIdentityHashCode = System.identityHashCode(map);
        try {
            map.put(C3313l.m6341a("017.elYfFgfel-dej8ejel[fUfeXiefJfkLg,ed"), new ReflectHelper.InterfaceC3501a<Object[], Object>() { // from class: cn.fly.tools.utils.e.5
                @Override // cn.fly.tools.utils.ReflectHelper.InterfaceC3501a
                /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public Object mo6937a(Object[] objArr) {
                    if (objArr != null) {
                        try {
                            if (objArr.length > 0) {
                                FlyLog.getInstance().m7919d("[212] oncge" + objArr[0], new Object[0]);
                                Object obj = objArr[0];
                                if (obj instanceof List) {
                                    C3520e.this.f6106c.addAll((List) obj);
                                } else {
                                    C3520e.this.f6106c.add(objArr[0]);
                                }
                            }
                        } catch (Throwable th2) {
                            try {
                                FlyLog.getInstance().m7920d(th2);
                                synchronized (C3520e.f6104j) {
                                    C3520e.f6104j.notifyAll();
                                    return null;
                                }
                            } catch (Throwable th3) {
                                synchronized (C3520e.f6104j) {
                                    C3520e.f6104j.notifyAll();
                                    throw th3;
                                }
                            }
                        }
                    }
                    C3520e.this.m8259j();
                    synchronized (C3520e.f6104j) {
                        C3520e.f6104j.notifyAll();
                    }
                    return null;
                }
            });
            map.put("equals", new ReflectHelper.InterfaceC3501a<Object[], Object>() { // from class: cn.fly.tools.utils.e.6
                @Override // cn.fly.tools.utils.ReflectHelper.InterfaceC3501a
                /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public Object mo6937a(Object[] objArr) {
                    Object obj;
                    FlyLog.getInstance().m7919d("equals " + objArr, new Object[0]);
                    if (objArr == null || (obj = objArr[0]) == null) {
                        return Boolean.FALSE;
                    }
                    return Boolean.valueOf(obj.hashCode() == iIdentityHashCode);
                }
            });
            map.put(C3313l.m6341a("008ie@gjJi0feeledNg"), new ReflectHelper.InterfaceC3501a<Object[], Object>() { // from class: cn.fly.tools.utils.e.7
                @Override // cn.fly.tools.utils.ReflectHelper.InterfaceC3501a
                /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public Object mo6937a(Object[] objArr) {
                    FlyLog.getInstance().m7919d(C3313l.m6341a("008ieZgjNiXfeeled g"), new Object[0]);
                    return Integer.valueOf(iIdentityHashCode);
                }
            });
            return ReflectHelper.createProxy((Map<String, ReflectHelper.InterfaceC3501a<Object[], Object>>) map, (Class<?>[]) new Class[]{m8260k()});
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public void m8258i() {
        try {
            a aVar = this.f6111h;
            if (aVar != null) {
                aVar.mo6310a();
            }
        } catch (Throwable th2) {
            FlyLog.getInstance().m7921d(th2, "%s", "[cl]");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public void m8259j() {
        if (this.f6108e != null) {
            ReflectHelper.invokeInstanceMethod(this.f6107d, C3313l.m6341a("013Pek7g8egelee%g%fl*k5ed@ejgSgj"), new Object[]{this.f6108e}, new Class[]{m8260k()}, null);
        }
    }

    /* renamed from: k */
    private Class<?> m8260k() {
        if (this.f6109f == null) {
            try {
                this.f6109f = Class.forName(C3313l.m6341a("033efAedekelejedem_h%elVdej(ejelDf,emgfel)dej9ejel*fWgfejgj*jgfgWek"));
            } catch (Throwable unused) {
            }
        }
        return this.f6109f;
    }

    /* renamed from: c */
    public Object m8266c() {
        return m8248b(C3313l.m6341a("003Cfk?kWgj"));
    }

    private C3520e() {
    }

    /* renamed from: h */
    private GnssStatus.Callback m8257h() {
        if (C3479DH.SyncMtd.getOSVersionIntForFly() >= 31) {
            return new GnssStatus.Callback() { // from class: cn.fly.tools.utils.e.8
                @Override // android.location.GnssStatus.Callback
                public void onSatelliteStatusChanged(GnssStatus gnssStatus) {
                    super.onSatelliteStatusChanged(gnssStatus);
                    C3520e.this.m8258i();
                }
            };
        }
        return null;
    }

    /* renamed from: b */
    private void m8249b(Context context, String str, long j11) {
        if (C3374e.m6798e()) {
            try {
                C3451e.m7745a(context).m7753a(str, 1000L, 0.0f, this.f6108e);
                f6104j.wait(j11);
            } catch (Throwable th2) {
                FlyLog.getInstance().m7920d(th2);
            }
            m8259j();
        }
    }

    /* renamed from: a */
    public void m8262a(a aVar) {
        this.f6111h = aVar;
        m8253e();
    }

    /* renamed from: a */
    public List m8261a(Context context, int i11, int i12, boolean z11, boolean z12) {
        ArrayList arrayList = new ArrayList();
        if (CSCenter.getInstance().isLocationDataEnable()) {
            arrayList.addAll(m8244a(z12));
            if (!arrayList.isEmpty()) {
                return arrayList;
            }
            synchronized (f6104j) {
                try {
                    arrayList.addAll(m8244a(z12));
                    if (arrayList.isEmpty()) {
                        arrayList.addAll(m8243a(context, i11, i12, z11));
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return arrayList;
        }
        arrayList.add(CSCenter.getInstance().getLocation());
        return arrayList;
    }

    /* renamed from: b */
    public Object m8265b() {
        return this.f6112i;
    }

    /* renamed from: a */
    private List m8243a(Context context, int i11, int i12, boolean z11) {
        Object objM8248b;
        Object objM8248b2;
        ArrayList arrayList = new ArrayList();
        try {
            if (C3479DH.SyncMtd.checkPermission(C3313l.m6341a("039ef0edekelejedemPkg.ekegejgjgjejel;fMemgefefehjfmfmeihdfffhhjeigfhifegegdffhifh")) || C3479DH.SyncMtd.checkPermission(C3313l.m6341a("041ef5edekelejedem^kgMekegejgjgjejel+fGemgefefehjfmfmeifehigehkfmhjeigfhifegegdffhifh"))) {
                if (this.f6107d == null) {
                    this.f6107d = C3479DH.SyncMtd.getSystemServiceSafe(C3313l.m6341a("008hOelXdejRejel%f"));
                }
                if (this.f6107d == null) {
                    return null;
                }
                synchronized (f6104j) {
                    if (i11 != 0) {
                        try {
                            if (m8246a(this.f6107d, C3313l.m6341a("003!fk:k4gj"))) {
                                m8245a(context, C3313l.m6341a("003Qfk8k2gj"), i11 * 1000);
                            }
                        } finally {
                        }
                    }
                    if (i12 != 0 && m8246a(this.f6107d, C3313l.m6341a("007fgjYghelekfi"))) {
                        m8245a(context, C3313l.m6341a("007fgjMghelekfi"), i12 * 1000);
                    }
                }
            }
            if (this.f6106c.isEmpty() && z11) {
                Object objM8248b3 = m8248b(C3313l.m6341a("003%fk%k+gj"));
                if (objM8248b3 != null) {
                    this.f6106c.add(objM8248b3);
                }
                if (this.f6106c.isEmpty() && (objM8248b2 = m8248b(C3313l.m6341a("007fgj)ghelekfi"))) != null) {
                    this.f6106c.add(objM8248b2);
                }
                if (this.f6106c.isEmpty() && (objM8248b = m8248b("passive")) != null) {
                    this.f6106c.add(objM8248b);
                }
            }
            if (!this.f6106c.isEmpty()) {
                for (Object obj : this.f6106c) {
                    if (obj != null) {
                        this.f6105b.add(ReflectHelper.newInstance(ReflectHelper.importClass(C3313l.m6341a("025efWedekelejedemPh+el(dej!ejelXf$emgfel6dej)ejelPf")), obj));
                        arrayList.add(ReflectHelper.newInstance(ReflectHelper.importClass(C3313l.m6341a("025efRedekelejedemShPel6dejCejel+fMemgfel%dej)ejel>f")), obj));
                    }
                }
                this.f6110g = System.currentTimeMillis();
                this.f6106c.clear();
            }
            return arrayList;
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
            return arrayList;
        }
    }

    /* renamed from: a */
    private void m8245a(Context context, String str, long j11) {
        if (C3479DH.SyncMtd.getOSVersionIntForFly() <= 25) {
            m8249b(context, str, j11);
            return;
        }
        try {
            Object objM7764a = C3454h.m7764a(context, str, j11);
            if (objM7764a != null) {
                this.f6106c.add(objM7764a);
            }
        } catch (Throwable th2) {
            FlyLog.getInstance().m7919d("[212] cur err " + th2, new Object[0]);
            m8249b(context, str, j11);
        }
    }

    /* renamed from: a */
    private boolean m8246a(Object obj, String str) {
        return C3374e.m6798e() && ((Boolean) ReflectHelper.invokeInstanceMethodNoThrow(obj, C3313l.m6341a("0170ejgjhmekeleeejed2g=ekhjNfeNggThg(ed"), Boolean.FALSE, str)).booleanValue();
    }

    /* renamed from: a */
    private List m8244a(boolean z11) {
        ArrayList arrayList = new ArrayList();
        if (!z11) {
            try {
                if (!this.f6105b.isEmpty() && System.currentTimeMillis() - this.f6110g <= 180000) {
                    for (Object obj : this.f6105b) {
                        if (obj != null) {
                            arrayList.add(ReflectHelper.newInstance(ReflectHelper.importClass(C3313l.m6341a("025ef.edekelejedemDh:el7dejUejel+f@emgfel4dej-ejelUf")), obj));
                        }
                    }
                    return arrayList;
                }
            } catch (Throwable th2) {
                FlyLog.getInstance().m7920d(th2);
                return arrayList;
            }
        }
        this.f6105b.clear();
        return arrayList;
    }

    /* renamed from: a */
    public void m8263a(Object obj) {
        if (obj != null) {
            this.f6112i = obj;
        }
    }

    /* renamed from: a */
    public boolean m8264a(String str) {
        if (C3313l.m6341a("003*fkRk0gj").equalsIgnoreCase(str) && C3479DH.SyncMtd.checkPermission(C3313l.m6341a("039efRedekelejedem0kg1ekegejgjgjejel[fOemgefefehjfmfmeihdfffhhjeigfhifegegdffhifh"))) {
            return true;
        }
        if (C3313l.m6341a("007fgj.ghelekfi").equalsIgnoreCase(str) && C3479DH.SyncMtd.checkPermission(C3313l.m6341a("039efZedekelejedem(kg@ekegejgjgjejelPf0emgefefehjfmfmeihdfffhhjeigfhifegegdffhifh"))) {
            return true;
        }
        if (C3313l.m6341a("007fgj-ghelekfi").equalsIgnoreCase(str) && C3479DH.SyncMtd.checkPermission(C3313l.m6341a("041ef7edekelejedemUkg]ekegejgjgjejel'fUemgefefehjfmfmeifehigehkfmhjeigfhifegegdffhifh"))) {
            return true;
        }
        if ("passive".equalsIgnoreCase(str) && C3479DH.SyncMtd.checkPermission(C3313l.m6341a("039efRedekelejedem<kgVekegejgjgjejel!f?emgefefehjfmfmeihdfffhhjeigfhifegegdffhifh"))) {
            return true;
        }
        return "passive".equalsIgnoreCase(str) && C3479DH.SyncMtd.checkPermission(C3313l.m6341a("041efGedekelejedem^kgAekegejgjgjejel^f]emgefefehjfmfmeifehigehkfmhjeigfhifegegdffhifh"));
    }
}
