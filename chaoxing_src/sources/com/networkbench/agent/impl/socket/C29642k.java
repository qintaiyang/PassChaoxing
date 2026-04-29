package com.networkbench.agent.impl.socket;

import android.os.Build;
import com.networkbench.agent.impl.util.C29685b;
import com.networkbench.agent.impl.util.C29715z;
import java.lang.reflect.Method;
import java.security.NoSuchAlgorithmException;
import java.security.Provider;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLContextSpi;
import org.apache.harmony.security.fortress.Services;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.socket.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29642k extends Provider.Service {

    /* renamed from: a */
    public static final String f111988a = "SSLContext";

    /* renamed from: b */
    public static final String f111989b = "TLS";

    /* renamed from: c */
    public static final String[] f111990c = {"Default", "SSL", "TLSv1.1", "TLSv1.2", "SSLv3", "TLSv1", "TLS"};

    /* renamed from: d */
    private Provider.Service f111991d;

    /* renamed from: a */
    public static C29642k m119177a(Provider.Service service) {
        C29642k c29642k = new C29642k(service);
        try {
            C29715z.m120096a((Class<?>) Provider.Service.class, service, c29642k);
            return c29642k;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: b */
    public static boolean m119182b() throws NoSuchAlgorithmException {
        Provider providerM119183f = m119183f();
        int i11 = 0;
        if (providerM119183f == null) {
            return false;
        }
        boolean zM119185d = true;
        while (true) {
            String[] strArr = f111990c;
            if (i11 >= strArr.length) {
                return zM119185d;
            }
            Provider.Service service = providerM119183f.getService(f111988a, strArr[i11]);
            if (service != null && (service instanceof C29642k)) {
                zM119185d &= ((C29642k) service).m119185d();
            }
            i11++;
        }
    }

    /* renamed from: f */
    private static Provider m119183f() throws NoSuchAlgorithmException {
        try {
            SSLContext sSLContext = SSLContext.getInstance("TLS");
            if (sSLContext != null) {
                return sSLContext.getProvider();
            }
            return null;
        } catch (NoSuchAlgorithmException unused) {
            return null;
        }
    }

    /* renamed from: e */
    public Provider.Service m119186e() {
        return this.f111991d;
    }

    private C29642k(Provider.Service service) {
        super(service.getProvider(), service.getType(), service.getAlgorithm(), service.getClassName(), null, null);
        this.f111991d = service;
    }

    /* renamed from: a */
    public static boolean m119180a() {
        Provider providerM119183f;
        C29642k c29642kM119177a;
        int i11 = 0;
        if (!C29643l.m119190a() || (providerM119183f = m119183f()) == null) {
            return false;
        }
        boolean zM119184c = false;
        while (true) {
            String[] strArr = f111990c;
            if (i11 >= strArr.length) {
                return zM119184c;
            }
            Provider.Service service = providerM119183f.getService(f111988a, strArr[i11]);
            if (service != null && !(service instanceof C29642k) && (c29642kM119177a = m119177a(service)) != null) {
                zM119184c |= c29642kM119177a.m119184c();
            }
            i11++;
        }
    }

    /* renamed from: c */
    public boolean m119184c() {
        Provider provider = getProvider();
        if (provider == null) {
            return false;
        }
        try {
            if (Build.VERSION.SDK_INT <= 23) {
                synchronized (Services.class) {
                    m119179a(provider);
                }
                return true;
            }
            m119179a(provider);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: d */
    public boolean m119185d() {
        Provider provider = getProvider();
        if (provider != null && this.f111991d != null) {
            try {
                if (Build.VERSION.SDK_INT <= 23) {
                    synchronized (Services.class) {
                        m119181b(provider);
                    }
                    return true;
                }
                m119181b(provider);
                return true;
            } catch (Throwable th2) {
                C29685b.m119722a(th2);
                return false;
            }
        }
        C29685b.m119721a(provider);
        C29685b.m119721a(this.f111991d);
        return false;
    }

    @Override // java.security.Provider.Service
    public Object newInstance(Object obj) throws NoSuchAlgorithmException {
        Object objNewInstance = super.newInstance(obj);
        try {
            return m119178a(objNewInstance);
        } catch (ThreadDeath e11) {
            throw e11;
        } catch (Throwable th2) {
            th2.printStackTrace();
            return objNewInstance;
        }
    }

    /* renamed from: b */
    private void m119181b(Provider provider) throws Exception {
        provider.put(getType() + "" + getAlgorithm(), this.f111991d.getClassName());
        Method declaredMethod = Provider.class.getDeclaredMethod("removeService", Provider.Service.class);
        declaredMethod.setAccessible(true);
        declaredMethod.invoke(provider, this);
    }

    /* renamed from: a */
    private void m119179a(Provider provider) throws Exception {
        Method declaredMethod = Provider.class.getDeclaredMethod("putService", Provider.Service.class);
        declaredMethod.setAccessible(true);
        declaredMethod.invoke(provider, this);
    }

    /* renamed from: a */
    private Object m119178a(Object obj) {
        C29643l c29643lM119187a;
        boolean z11 = obj instanceof SSLContextSpi;
        C29685b.m119723a(z11);
        if (!z11 || (c29643lM119187a = C29643l.m119187a((SSLContextSpi) obj)) == null) {
            return obj;
        }
        C29685b.m119721a(c29643lM119187a);
        return c29643lM119187a;
    }
}
