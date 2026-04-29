package p295o3;

import android.util.Log;
import com.bumptech.glide.disklrucache.C4880b;
import java.io.File;
import java.io.IOException;
import p275m3.InterfaceC6223b;
import p295o3.InterfaceC6315a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: o3.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6319e implements InterfaceC6315a {

    /* renamed from: f */
    public static final String f19492f = "DiskLruCacheWrapper";

    /* renamed from: g */
    public static final int f19493g = 1;

    /* renamed from: h */
    public static final int f19494h = 1;

    /* renamed from: i */
    public static C6319e f19495i;

    /* renamed from: b */
    public final File f19497b;

    /* renamed from: c */
    public final long f19498c;

    /* renamed from: e */
    public C4880b f19500e;

    /* renamed from: d */
    public final C6317c f19499d = new C6317c();

    /* renamed from: a */
    public final C6327m f19496a = new C6327m();

    @Override // p295o3.InterfaceC6315a
    public synchronized void clear() {
        try {
            try {
                m21081f().m14161l0();
            } catch (IOException e10) {
                if (Log.isLoggable(f19492f, 5)) {
                    Log.w(f19492f, "Unable to clear disk cache or disk cache cleared externally", e10);
                }
            }
        } finally {
            m21082g();
        }
    }

    /* renamed from: f */
    public final synchronized C4880b m21081f() throws IOException {
        try {
            if (this.f19500e == null) {
                this.f19500e = C4880b.m14155v0(this.f19497b, 1, 1, this.f19498c);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f19500e;
    }

    /* renamed from: g */
    public final synchronized void m21082g() {
        this.f19500e = null;
    }

    /* renamed from: d */
    public static InterfaceC6315a m21079d(File file, long j9) {
        return new C6319e(file, j9);
    }

    @Deprecated
    /* renamed from: e */
    public static synchronized InterfaceC6315a m21080e(File file, long j9) {
        try {
            if (f19495i == null) {
                f19495i = new C6319e(file, j9);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f19495i;
    }

    @Override // p295o3.InterfaceC6315a
    /* renamed from: a */
    public File mo21071a(InterfaceC6223b interfaceC6223b) {
        String strM21110b = this.f19496a.m21110b(interfaceC6223b);
        if (Log.isLoggable(f19492f, 2)) {
            Log.v(f19492f, "Get: Obtained: " + strM21110b + " for for Key: " + interfaceC6223b);
        }
        try {
            C4880b.e eVarM14164q0 = m21081f().m14164q0(strM21110b);
            if (eVarM14164q0 != null) {
                return eVarM14164q0.m14196b(0);
            }
            return null;
        } catch (IOException e10) {
            if (!Log.isLoggable(f19492f, 5)) {
                return null;
            }
            Log.w(f19492f, "Unable to get from disk cache", e10);
            return null;
        }
    }

    @Override // p295o3.InterfaceC6315a
    /* renamed from: b */
    public void mo21072b(InterfaceC6223b interfaceC6223b, InterfaceC6315a.b bVar) {
        String strM21110b = this.f19496a.m21110b(interfaceC6223b);
        this.f19499d.m21074a(strM21110b);
        try {
            if (Log.isLoggable(f19492f, 2)) {
                Log.v(f19492f, "Put: Obtained: " + strM21110b + " for for Key: " + interfaceC6223b);
            }
            try {
                C4880b c4880bM21081f = m21081f();
                if (c4880bM21081f.m14164q0(strM21110b) == null) {
                    C4880b.c cVarM14162n0 = c4880bM21081f.m14162n0(strM21110b);
                    if (cVarM14162n0 == null) {
                        throw new IllegalStateException("Had two simultaneous puts for: " + strM21110b);
                    }
                    try {
                        if (bVar.mo14512a(cVarM14162n0.m14177f(0))) {
                            cVarM14162n0.m14176e();
                        }
                        cVarM14162n0.m14175b();
                    } catch (Throwable th) {
                        cVarM14162n0.m14175b();
                        throw th;
                    }
                }
            } catch (IOException e10) {
                if (Log.isLoggable(f19492f, 5)) {
                    Log.w(f19492f, "Unable to put to disk cache", e10);
                }
            }
        } finally {
            this.f19499d.m21075b(strM21110b);
        }
    }

    @Override // p295o3.InterfaceC6315a
    /* renamed from: c */
    public void mo21073c(InterfaceC6223b interfaceC6223b) {
        try {
            m21081f().m14156A0(this.f19496a.m21110b(interfaceC6223b));
        } catch (IOException e10) {
            if (Log.isLoggable(f19492f, 5)) {
                Log.w(f19492f, "Unable to delete from disk cache", e10);
            }
        }
    }

    @Deprecated
    public C6319e(File file, long j9) {
        this.f19497b = file;
        this.f19498c = j9;
    }
}
