package p800o3;

import android.util.Log;
import com.bumptech.glide.disklrucache.C5406b;
import java.io.File;
import java.io.IOException;
import p758m3.InterfaceC37612b;
import p800o3.InterfaceC38072a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: o3.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C38076e implements InterfaceC38072a {

    /* renamed from: f */
    public static final String f140613f = "DiskLruCacheWrapper";

    /* renamed from: g */
    public static final int f140614g = 1;

    /* renamed from: h */
    public static final int f140615h = 1;

    /* renamed from: i */
    public static C38076e f140616i;

    /* renamed from: b */
    public final File f140618b;

    /* renamed from: c */
    public final long f140619c;

    /* renamed from: e */
    public C5406b f140621e;

    /* renamed from: d */
    public final C38074c f140620d = new C38074c();

    /* renamed from: a */
    public final C38084m f140617a = new C38084m();

    @Override // p800o3.InterfaceC38072a
    public synchronized void clear() {
        try {
            try {
                m156784f().m17431l0();
            } catch (IOException e11) {
                if (Log.isLoggable(f140613f, 5)) {
                    Log.w(f140613f, "Unable to clear disk cache or disk cache cleared externally", e11);
                }
            }
        } finally {
            m156785g();
        }
    }

    /* renamed from: f */
    public final synchronized C5406b m156784f() throws IOException {
        try {
            if (this.f140621e == null) {
                this.f140621e = C5406b.m17425v0(this.f140618b, 1, 1, this.f140619c);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f140621e;
    }

    /* renamed from: g */
    public final synchronized void m156785g() {
        this.f140621e = null;
    }

    /* renamed from: d */
    public static InterfaceC38072a m156782d(File file, long j11) {
        return new C38076e(file, j11);
    }

    @Deprecated
    /* renamed from: e */
    public static synchronized InterfaceC38072a m156783e(File file, long j11) {
        try {
            if (f140616i == null) {
                f140616i = new C38076e(file, j11);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f140616i;
    }

    @Override // p800o3.InterfaceC38072a
    /* renamed from: a */
    public File mo156774a(InterfaceC37612b interfaceC37612b) {
        String strM156813b = this.f140617a.m156813b(interfaceC37612b);
        if (Log.isLoggable(f140613f, 2)) {
            Log.v(f140613f, "Get: Obtained: " + strM156813b + " for for Key: " + interfaceC37612b);
        }
        try {
            C5406b.e eVarM17434q0 = m156784f().m17434q0(strM156813b);
            if (eVarM17434q0 != null) {
                return eVarM17434q0.m17466b(0);
            }
            return null;
        } catch (IOException e11) {
            if (!Log.isLoggable(f140613f, 5)) {
                return null;
            }
            Log.w(f140613f, "Unable to get from disk cache", e11);
            return null;
        }
    }

    @Override // p800o3.InterfaceC38072a
    /* renamed from: b */
    public void mo156775b(InterfaceC37612b interfaceC37612b, InterfaceC38072a.b bVar) {
        String strM156813b = this.f140617a.m156813b(interfaceC37612b);
        this.f140620d.m156777a(strM156813b);
        try {
            if (Log.isLoggable(f140613f, 2)) {
                Log.v(f140613f, "Put: Obtained: " + strM156813b + " for for Key: " + interfaceC37612b);
            }
            try {
                C5406b c5406bM156784f = m156784f();
                if (c5406bM156784f.m17434q0(strM156813b) == null) {
                    C5406b.c cVarM17432n0 = c5406bM156784f.m17432n0(strM156813b);
                    if (cVarM17432n0 == null) {
                        throw new IllegalStateException("Had two simultaneous puts for: " + strM156813b);
                    }
                    try {
                        if (bVar.mo17782a(cVarM17432n0.m17447f(0))) {
                            cVarM17432n0.m17446e();
                        }
                        cVarM17432n0.m17445b();
                    } catch (Throwable th2) {
                        cVarM17432n0.m17445b();
                        throw th2;
                    }
                }
            } catch (IOException e11) {
                if (Log.isLoggable(f140613f, 5)) {
                    Log.w(f140613f, "Unable to put to disk cache", e11);
                }
            }
        } finally {
            this.f140620d.m156778b(strM156813b);
        }
    }

    @Override // p800o3.InterfaceC38072a
    /* renamed from: c */
    public void mo156776c(InterfaceC37612b interfaceC37612b) {
        try {
            m156784f().m17426A0(this.f140617a.m156813b(interfaceC37612b));
        } catch (IOException e11) {
            if (Log.isLoggable(f140613f, 5)) {
                Log.w(f140613f, "Unable to delete from disk cache", e11);
            }
        }
    }

    @Deprecated
    public C38076e(File file, long j11) {
        this.f140618b = file;
        this.f140619c = j11;
    }
}
