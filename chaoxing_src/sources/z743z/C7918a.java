package z743z;

import com.iflytek.cloud.msc.util.log.DebugLog;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: z743z.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C7918a {

    /* renamed from: r */
    public static final Class<?>[] f24711r = null;

    /* renamed from: s */
    public static final Object[] f24712s = null;

    /* renamed from: t */
    public static final Object f24713t = new Object();

    /* renamed from: u */
    public static C7918a f24714u;

    /* renamed from: a */
    public Class<?> f24715a;

    /* renamed from: b */
    public Method f24716b;

    /* renamed from: c */
    public Method f24717c;

    /* renamed from: d */
    public Method f24718d;

    /* renamed from: e */
    public Method f24719e;

    /* renamed from: f */
    public Method f24720f;

    /* renamed from: g */
    public Method f24721g;

    /* renamed from: h */
    public Method f24722h;

    /* renamed from: i */
    public Method f24723i;

    /* renamed from: j */
    public Class<?> f24724j;

    /* renamed from: k */
    public Method f24725k;

    /* renamed from: l */
    public Class<?> f24726l;

    /* renamed from: m */
    public Method f24727m;

    /* renamed from: n */
    public Object f24728n;

    /* renamed from: o */
    public final a f24729o;

    /* renamed from: p */
    public Object f24730p;

    /* renamed from: q */
    public c f24731q;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: z743z.a$a */
    public class a implements InvocationHandler {
        public a() {
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            if (method.equals(C7918a.this.f24725k) && C7918a.this.f24731q != null) {
                C7918a.this.f24731q.mo26200a((byte[]) objArr[0], ((Integer) objArr[1]).intValue());
            }
            return null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: z743z.a$c */
    public interface c {
        /* renamed from: a */
        void mo26200a(byte[] bArr, int i9);
    }

    /* renamed from: c */
    public static C7918a m26188c(int i9, int i10, int i11) {
        C7918a c7918a;
        synchronized (f24713t) {
            try {
                if (f24714u == null) {
                    try {
                        f24714u = new C7918a(i9, i10, i11);
                    } catch (Throwable th) {
                        DebugLog.LogE(th);
                    }
                }
                c7918a = f24714u;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c7918a;
    }

    /* renamed from: h */
    public static C7918a m26190h() {
        C7918a c7918a;
        synchronized (f24713t) {
            c7918a = f24714u;
        }
        return c7918a;
    }

    /* renamed from: a */
    public int m26191a(c cVar) {
        this.f24731q = cVar;
        try {
            return ((Integer) this.f24716b.invoke(this.f24728n, this.f24724j.cast(this.f24730p))).intValue();
        } catch (Throwable th) {
            DebugLog.LogE(th);
            return 20999;
        }
    }

    /* renamed from: d */
    public void m26192d() {
        try {
            this.f24723i.invoke(this.f24728n, f24712s);
        } catch (Throwable th) {
            DebugLog.LogE(th);
        }
        synchronized (f24713t) {
            f24714u = null;
        }
    }

    /* renamed from: e */
    public void m26193e(boolean z9) {
        try {
            this.f24727m.invoke(null, Boolean.valueOf(z9));
        } catch (Throwable th) {
            DebugLog.LogE(th);
        }
    }

    /* renamed from: f */
    public int m26194f() {
        try {
            return ((Integer) this.f24719e.invoke(this.f24728n, f24712s)).intValue();
        } catch (Throwable th) {
            DebugLog.LogE(th);
            return -1;
        }
    }

    /* renamed from: i */
    public c m26195i() {
        c cVar = this.f24731q;
        try {
            Object objInvoke = this.f24722h.invoke(this.f24728n, f24712s);
            if (this.f24730p.equals(objInvoke)) {
                return cVar;
            }
            DebugLog.LogD("Recorder getListener alsa listener unequal to current object: " + objInvoke);
            return null;
        } catch (Throwable th) {
            DebugLog.LogE(th);
            return null;
        }
    }

    /* renamed from: j */
    public int m26196j() {
        try {
            return ((Integer) this.f24721g.invoke(this.f24728n, f24712s)).intValue();
        } catch (Throwable th) {
            DebugLog.LogE(th);
            return -1;
        }
    }

    /* renamed from: k */
    public int m26197k() {
        try {
            return ((Integer) this.f24720f.invoke(this.f24728n, f24712s)).intValue();
        } catch (Throwable th) {
            DebugLog.LogE(th);
            return -1;
        }
    }

    /* renamed from: l */
    public boolean m26198l() {
        try {
            return ((Boolean) this.f24718d.invoke(this.f24728n, f24712s)).booleanValue();
        } catch (Throwable th) {
            DebugLog.LogE(th);
            return false;
        }
    }

    /* renamed from: m */
    public void m26199m() {
        try {
            this.f24717c.invoke(this.f24728n, f24712s);
        } catch (Throwable th) {
            DebugLog.LogE(th);
        }
    }

    public C7918a(int i9, int i10, int i11) throws IllegalAccessException, NoSuchMethodException, InstantiationException, ClassNotFoundException, IllegalArgumentException, NullPointerException, InvocationTargetException {
        this.f24715a = null;
        this.f24716b = null;
        this.f24717c = null;
        this.f24718d = null;
        this.f24719e = null;
        this.f24720f = null;
        this.f24721g = null;
        this.f24722h = null;
        this.f24723i = null;
        this.f24724j = null;
        this.f24725k = null;
        this.f24726l = null;
        this.f24727m = null;
        this.f24728n = null;
        a aVar = new a();
        this.f24729o = aVar;
        this.f24730p = null;
        this.f24731q = null;
        Class<?> cls = Class.forName("com.iflytek.alsa.AlsaRecorder$PcmListener");
        this.f24724j = cls;
        Class<?> cls2 = Integer.TYPE;
        this.f24725k = cls.getMethod("onPcmData", byte[].class, cls2);
        this.f24730p = Proxy.newProxyInstance(this.f24724j.getClassLoader(), new Class[]{this.f24724j}, aVar);
        Class<?> cls3 = Class.forName("com.iflytek.alsa.AlsaRecorder");
        this.f24715a = cls3;
        Object objInvoke = cls3.getMethod("createInstance", cls2, cls2, cls2).invoke(null, Integer.valueOf(i9), Integer.valueOf(i10), Integer.valueOf(i11));
        this.f24728n = objInvoke;
        if (objInvoke != null) {
            this.f24716b = this.f24715a.getMethod("startRecording", this.f24724j);
            Class<?> cls4 = this.f24715a;
            Class<?>[] clsArr = f24711r;
            this.f24717c = cls4.getMethod("stopRecording", clsArr);
            this.f24723i = this.f24715a.getMethod("destroy", clsArr);
            this.f24719e = this.f24715a.getMethod("getCardDevId", clsArr);
            this.f24722h = this.f24715a.getMethod("getListener", clsArr);
            this.f24721g = this.f24715a.getMethod("getPeriodSize", clsArr);
            this.f24720f = this.f24715a.getMethod("getSampleRate", clsArr);
            this.f24718d = this.f24715a.getMethod("isRecording", clsArr);
            Class<?> cls5 = Class.forName("com.iflytek.alsa.jni.AlsaJni");
            this.f24726l = cls5;
            this.f24727m = cls5.getMethod("showJniLog", Boolean.TYPE);
            return;
        }
        DebugLog.LogE("Recorder create alsa failed!");
        throw new NullPointerException("Recorder create alsa failed!");
    }
}
