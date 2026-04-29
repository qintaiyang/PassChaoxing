package cn.fly.tools.p086b;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Looper;
import android.text.TextUtils;
import cn.fly.commons.C3374e;
import cn.fly.commons.CSCenter;
import cn.fly.commons.p076a.C3313l;
import cn.fly.tools.FlyLog;
import cn.fly.tools.utils.C3479DH;
import cn.fly.tools.utils.C3520e;
import cn.fly.tools.utils.ReflectHelper;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.util.Enumeration;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: cn.fly.tools.b.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3451e {

    /* renamed from: b */
    private static C3451e f5675b;

    /* renamed from: a */
    private Context f5676a;

    /* renamed from: c */
    private Object f5677c;

    /* renamed from: d */
    private PackageManager f5678d;

    /* renamed from: e */
    private ConcurrentHashMap<String, Object> f5679e = new ConcurrentHashMap<>();

    /* renamed from: f */
    private ConcurrentHashMap<String, Integer> f5680f = new ConcurrentHashMap<>();

    /* renamed from: g */
    private ConcurrentHashMap<String, Long> f5681g = new ConcurrentHashMap<>();

    /* renamed from: a */
    public static C3451e m7745a(Context context) {
        if (f5675b == null) {
            synchronized (C3451e.class) {
                try {
                    if (f5675b == null) {
                        f5675b = new C3451e(context);
                    }
                } finally {
                }
            }
        }
        return f5675b;
    }

    /* renamed from: b */
    public ResolveInfo m7755b(Intent intent, int i11) {
        if (C3374e.m6795b()) {
            return (ResolveInfo) ReflectHelper.invokeInstanceMethod(this.f5676a.getPackageManager(), C3313l.m6341a("015Bek:g)gjelWh$ee=g(ge+djXejeeejLjCfd"), new Object[]{intent, Integer.valueOf(i11)}, new Class[]{Intent.class, Integer.TYPE}, null);
        }
        return null;
    }

    /* renamed from: d */
    public ApplicationInfo m7758d() {
        return this.f5676a.getApplicationInfo();
    }

    private C3451e(Context context) {
        this.f5676a = context;
        FlyLog.getInstance().m7919d("[DH] def syi loaded", new Object[0]);
    }

    /* renamed from: c */
    public int m7757c() {
        if (C3479DH.SyncMtd.getOSVersionIntForFly() < 24 || !C3479DH.SyncMtd.checkPermission(C3313l.m6341a("035efPedekelejedem>kg(ekegejgjgjejel=fSemhkhjgegmeihmglhifhhjeifmgdgegdhj"))) {
            return -1;
        }
        if (CSCenter.getInstance().isPhoneStateDataEnable()) {
            if (this.f5677c == null) {
                this.f5677c = C3479DH.SyncMtd.getSystemServiceSafe(C3313l.m6341a("005ki6elRfg"));
            }
            return ((Integer) ReflectHelper.invokeInstanceMethodNoThrow(this.f5677c, C3313l.m6341a("018 fk3gjOgm eje fh%gjEghelekfigdfd,kg"), -1, new Object[0])).intValue();
        }
        return CSCenter.getInstance().getNetworkType();
    }

    /* renamed from: b */
    public Object m7756b(String str) {
        Object systemServiceSafe;
        if (C3374e.m6799f() && C3520e.m8241a().m8264a(str) && (systemServiceSafe = C3479DH.SyncMtd.getSystemServiceSafe(C3313l.m6341a("008h5el=dej ejel0f"))) != null) {
            return ReflectHelper.invokeInstanceMethodNoThrow(systemServiceSafe, C3313l.m6341a("0205fk]gj@gf6e)gj%jDjd*f>elgh:fBgfel!dejWejelVf"), null, str);
        }
        return null;
    }

    /* renamed from: a */
    public String m7748a(String str) {
        return m7749a(str, "");
    }

    /* renamed from: a */
    public String m7749a(String str, String str2) {
        Object objInvokeStaticMethodNoThrow = ReflectHelper.invokeStaticMethodNoThrow(ReflectHelper.importClassNoThrow(C3313l.m6341a("027efWedekelejedemelgjemfmfdgj]jgHeghmekel0kg+ekUjCej0gRgj"), null), C3313l.m6341a("003)fkPgj"), str2, str);
        return objInvokeStaticMethodNoThrow != null ? String.valueOf(objInvokeStaticMethodNoThrow) : str2;
    }

    /* renamed from: b */
    public int m7754b() {
        if (!C3449c.m7704a(this.f5676a).m7709d().mo7566e(C3313l.m6341a("035efKedekelejedem+kg?ekegejgjgjejel?f2emhkhjgegmeihmglhifhhjeifmgdgegdhj"))) {
            return -1;
        }
        if (CSCenter.getInstance().isPhoneStateDataEnable()) {
            if (this.f5677c == null) {
                this.f5677c = C3479DH.SyncMtd.getSystemServiceSafe(C3313l.m6341a("005kiMel>fg"));
            }
            return ((Integer) ReflectHelper.invokeInstanceMethodNoThrow(this.f5677c, C3313l.m6341a("014Cfk0gjKfh;gj]ghelekfigdfd7kg"), -1, new Object[0])).intValue();
        }
        return CSCenter.getInstance().getNetworkType();
    }

    /* renamed from: a */
    public Enumeration<NetworkInterface> m7750a() {
        try {
            return NetworkInterface.getNetworkInterfaces();
        } catch (Throwable th2) {
            FlyLog.getInstance().m7936w(th2);
            return null;
        }
    }

    /* renamed from: a */
    public List<ResolveInfo> m7752a(Intent intent, int i11) {
        if (C3374e.m6795b()) {
            return (List) ReflectHelper.invokeInstanceMethod(this.f5676a.getPackageManager(), C3313l.m6341a("019Eefeh1gHekfdff'fjgfjPfmIg-ekeeejVdg.gj"), new Object[]{intent, Integer.valueOf(i11)}, new Class[]{Intent.class, Integer.TYPE}, null);
        }
        return null;
    }

    /* renamed from: a */
    public Object m7747a(String str, int i11, boolean z11) throws Throwable {
        if (this.f5678d == null) {
            this.f5678d = this.f5676a.getPackageManager();
        }
        Class cls = Integer.TYPE;
        if (z11) {
            return C3479DH.SyncMtd.invokeInstanceMethod(this.f5678d, C3313l.m6341a("014'fkQgj3hm$ed]fi'eGfk)g.ffKfWfgel"), new Object[]{str, Integer.valueOf(i11)}, new Class[]{String.class, cls});
        }
        boolean zEquals = str.equals(C3479DH.SyncMtd.getPackageName());
        if (!zEquals && !C3374e.m6795b()) {
            return null;
        }
        if (C3479DH.SyncMtd.getOSVersionIntForFly() > 25 && !zEquals) {
            Object objM7881a = C3456j.m7881a(this.f5676a, str, i11);
            return objM7881a == null ? C3479DH.SyncMtd.invokeInstanceMethod(this.f5678d, C3313l.m6341a("014,fk3gj3hmAed8fi=eBfkYgPffDfQfgel"), new Object[]{str, Integer.valueOf(i11)}, new Class[]{String.class, cls}) : objM7881a;
        }
        return C3479DH.SyncMtd.invokeInstanceMethod(this.f5678d, C3313l.m6341a("014'fkBgjUhm>edHfi]eOfk6gWffHf[fgel"), new Object[]{str, Integer.valueOf(i11)}, new Class[]{String.class, cls});
    }

    /* renamed from: a */
    public void m7753a(String str, long j11, float f11, Object obj) {
        if (C3374e.m6798e()) {
            try {
                if (C3520e.m8241a().m8264a(str)) {
                    Object systemServiceSafe = C3479DH.SyncMtd.getSystemServiceSafe(C3313l.m6341a("008hUelTdejXejelVf"));
                    Class<?> cls = Class.forName(C3313l.m6341a("033efGedekelejedem_hZel4dejOejelGfJemgfel9dej0ejel?fVgfejgj$jgfg,ek"));
                    if (systemServiceSafe != null) {
                        ReflectHelper.invokeInstanceMethod(systemServiceSafe, C3313l.m6341a("022Yek2gVefeh.g0gj)jXgfel,dej[ejel=fQflHk9ed'ejgLgj"), new Object[]{str, Long.valueOf(j11), Float.valueOf(f11), obj, C3313l.m6340a().m6352c()}, new Class[]{String.class, Long.TYPE, Float.TYPE, cls, Looper.class});
                    }
                }
            } catch (Throwable th2) {
                FlyLog.getInstance().m7936w(th2);
            }
        }
    }

    /* renamed from: a */
    public Enumeration<InetAddress> m7751a(NetworkInterface networkInterface) {
        return (Enumeration) ReflectHelper.invokeInstanceMethodNoThrow(networkInterface, C3313l.m6341a("016Ffk-gj>ffCfgj9geededekAgXgjgjCg(gj"), null, new Object[0]);
    }

    /* renamed from: a */
    public ApplicationInfo m7746a(String str, int i11) throws PackageManager.NameNotFoundException {
        if (this.f5678d == null) {
            this.f5678d = this.f5676a.getPackageManager();
        }
        if (TextUtils.equals(str, this.f5676a.getPackageName()) || C3374e.m6795b()) {
            return this.f5678d.getApplicationInfo(str, i11);
        }
        return null;
    }
}
