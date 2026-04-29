package z743z;

import com.iflytek.cloud.ErrorCode;
import com.iflytek.cloud.msc.util.log.DebugLog;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: z743z.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C41891a {

    /* renamed from: r */
    public static final Class<?>[] f152003r = null;

    /* renamed from: s */
    public static final Object[] f152004s = null;

    /* renamed from: t */
    public static final Object f152005t = new Object();

    /* renamed from: u */
    public static C41891a f152006u;

    /* renamed from: a */
    public Class<?> f152007a;

    /* renamed from: b */
    public Method f152008b;

    /* renamed from: c */
    public Method f152009c;

    /* renamed from: d */
    public Method f152010d;

    /* renamed from: e */
    public Method f152011e;

    /* renamed from: f */
    public Method f152012f;

    /* renamed from: g */
    public Method f152013g;

    /* renamed from: h */
    public Method f152014h;

    /* renamed from: i */
    public Method f152015i;

    /* renamed from: j */
    public Class<?> f152016j;

    /* renamed from: k */
    public Method f152017k;

    /* renamed from: l */
    public Class<?> f152018l;

    /* renamed from: m */
    public Method f152019m;

    /* renamed from: n */
    public Object f152020n;

    /* renamed from: o */
    public final a f152021o;

    /* renamed from: p */
    public Object f152022p;

    /* renamed from: q */
    public c f152023q;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: z743z.a$a */
    public class a implements InvocationHandler {
        public a() {
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            if (method.equals(C41891a.this.f152017k) && C41891a.this.f152023q != null) {
                C41891a.this.f152023q.mo169363a((byte[]) objArr[0], ((Integer) objArr[1]).intValue());
            }
            return null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: z743z.a$c */
    public interface c {
        /* renamed from: a */
        void mo169363a(byte[] bArr, int i11);
    }

    /* renamed from: c */
    public static C41891a m169351c(int i11, int i12, int i13) {
        C41891a c41891a;
        synchronized (f152005t) {
            try {
                if (f152006u == null) {
                    try {
                        f152006u = new C41891a(i11, i12, i13);
                    } catch (Throwable th2) {
                        DebugLog.LogE(th2);
                    }
                }
                c41891a = f152006u;
            } catch (Throwable th3) {
                throw th3;
            }
        }
        return c41891a;
    }

    /* renamed from: h */
    public static C41891a m169353h() {
        C41891a c41891a;
        synchronized (f152005t) {
            c41891a = f152006u;
        }
        return c41891a;
    }

    /* renamed from: a */
    public int m169354a(c cVar) {
        this.f152023q = cVar;
        try {
            return ((Integer) this.f152008b.invoke(this.f152020n, this.f152016j.cast(this.f152022p))).intValue();
        } catch (Throwable th2) {
            DebugLog.LogE(th2);
            return ErrorCode.ERROR_UNKNOWN;
        }
    }

    /* renamed from: d */
    public void m169355d() {
        try {
            this.f152015i.invoke(this.f152020n, f152004s);
        } catch (Throwable th2) {
            DebugLog.LogE(th2);
        }
        synchronized (f152005t) {
            f152006u = null;
        }
    }

    /* renamed from: e */
    public void m169356e(boolean z11) {
        try {
            this.f152019m.invoke(null, Boolean.valueOf(z11));
        } catch (Throwable th2) {
            DebugLog.LogE(th2);
        }
    }

    /* renamed from: f */
    public int m169357f() {
        try {
            return ((Integer) this.f152011e.invoke(this.f152020n, f152004s)).intValue();
        } catch (Throwable th2) {
            DebugLog.LogE(th2);
            return -1;
        }
    }

    /* renamed from: i */
    public c m169358i() {
        c cVar = this.f152023q;
        try {
            Object objInvoke = this.f152014h.invoke(this.f152020n, f152004s);
            if (this.f152022p.equals(objInvoke)) {
                return cVar;
            }
            DebugLog.LogD("Recorder getListener alsa listener unequal to current object: " + objInvoke);
            return null;
        } catch (Throwable th2) {
            DebugLog.LogE(th2);
            return null;
        }
    }

    /* renamed from: j */
    public int m169359j() {
        try {
            return ((Integer) this.f152013g.invoke(this.f152020n, f152004s)).intValue();
        } catch (Throwable th2) {
            DebugLog.LogE(th2);
            return -1;
        }
    }

    /* renamed from: k */
    public int m169360k() {
        try {
            return ((Integer) this.f152012f.invoke(this.f152020n, f152004s)).intValue();
        } catch (Throwable th2) {
            DebugLog.LogE(th2);
            return -1;
        }
    }

    /* renamed from: l */
    public boolean m169361l() {
        try {
            return ((Boolean) this.f152010d.invoke(this.f152020n, f152004s)).booleanValue();
        } catch (Throwable th2) {
            DebugLog.LogE(th2);
            return false;
        }
    }

    /* renamed from: m */
    public void m169362m() {
        try {
            this.f152009c.invoke(this.f152020n, f152004s);
        } catch (Throwable th2) {
            DebugLog.LogE(th2);
        }
    }

    public C41891a(int i11, int i12, int i13) throws IllegalAccessException, NoSuchMethodException, InstantiationException, ClassNotFoundException, IllegalArgumentException, NullPointerException, InvocationTargetException {
        this.f152007a = null;
        this.f152008b = null;
        this.f152009c = null;
        this.f152010d = null;
        this.f152011e = null;
        this.f152012f = null;
        this.f152013g = null;
        this.f152014h = null;
        this.f152015i = null;
        this.f152016j = null;
        this.f152017k = null;
        this.f152018l = null;
        this.f152019m = null;
        this.f152020n = null;
        a aVar = new a();
        this.f152021o = aVar;
        this.f152022p = null;
        this.f152023q = null;
        Class<?> cls = Class.forName("com.iflytek.alsa.AlsaRecorder$PcmListener");
        this.f152016j = cls;
        Class<?> cls2 = Integer.TYPE;
        this.f152017k = cls.getMethod("onPcmData", byte[].class, cls2);
        this.f152022p = Proxy.newProxyInstance(this.f152016j.getClassLoader(), new Class[]{this.f152016j}, aVar);
        Class<?> cls3 = Class.forName("com.iflytek.alsa.AlsaRecorder");
        this.f152007a = cls3;
        Object objInvoke = cls3.getMethod("createInstance", cls2, cls2, cls2).invoke(null, Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13));
        this.f152020n = objInvoke;
        if (objInvoke != null) {
            this.f152008b = this.f152007a.getMethod("startRecording", this.f152016j);
            Class<?> cls4 = this.f152007a;
            Class<?>[] clsArr = f152003r;
            this.f152009c = cls4.getMethod("stopRecording", clsArr);
            this.f152015i = this.f152007a.getMethod("destroy", clsArr);
            this.f152011e = this.f152007a.getMethod("getCardDevId", clsArr);
            this.f152014h = this.f152007a.getMethod("getListener", clsArr);
            this.f152013g = this.f152007a.getMethod("getPeriodSize", clsArr);
            this.f152012f = this.f152007a.getMethod("getSampleRate", clsArr);
            this.f152010d = this.f152007a.getMethod("isRecording", clsArr);
            Class<?> cls5 = Class.forName("com.iflytek.alsa.jni.AlsaJni");
            this.f152018l = cls5;
            this.f152019m = cls5.getMethod("showJniLog", Boolean.TYPE);
            return;
        }
        DebugLog.LogE("Recorder create alsa failed!");
        throw new NullPointerException("Recorder create alsa failed!");
    }
}
