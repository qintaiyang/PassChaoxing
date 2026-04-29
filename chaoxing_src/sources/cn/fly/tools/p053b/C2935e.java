package cn.fly.tools.p053b;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Looper;
import android.text.TextUtils;
import cn.fly.commons.C2858e;
import cn.fly.commons.CSCenter;
import cn.fly.commons.p043a.C2797l;
import cn.fly.tools.FlyLog;
import cn.fly.tools.utils.C2963DH;
import cn.fly.tools.utils.C3004e;
import cn.fly.tools.utils.ReflectHelper;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.util.Enumeration;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: cn.fly.tools.b.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C2935e {

    /* renamed from: b */
    private static C2935e f3968b;

    /* renamed from: a */
    private Context f3969a;

    /* renamed from: c */
    private Object f3970c;

    /* renamed from: d */
    private PackageManager f3971d;

    /* renamed from: e */
    private ConcurrentHashMap<String, Object> f3972e = new ConcurrentHashMap<>();

    /* renamed from: f */
    private ConcurrentHashMap<String, Integer> f3973f = new ConcurrentHashMap<>();

    /* renamed from: g */
    private ConcurrentHashMap<String, Long> f3974g = new ConcurrentHashMap<>();

    /* renamed from: a */
    public static C2935e m4454a(Context context) {
        if (f3968b == null) {
            synchronized (C2935e.class) {
                try {
                    if (f3968b == null) {
                        f3968b = new C2935e(context);
                    }
                } finally {
                }
            }
        }
        return f3968b;
    }

    /* renamed from: b */
    public ResolveInfo m4464b(Intent intent, int i9) {
        if (C2858e.m3504b()) {
            return (ResolveInfo) ReflectHelper.invokeInstanceMethod(this.f3969a.getPackageManager(), C2797l.m3050a("015Bek:g)gjelWh$ee=g(ge+djXejeeejLjCfd"), new Object[]{intent, Integer.valueOf(i9)}, new Class[]{Intent.class, Integer.TYPE}, null);
        }
        return null;
    }

    /* renamed from: d */
    public ApplicationInfo m4467d() {
        return this.f3969a.getApplicationInfo();
    }

    private C2935e(Context context) {
        this.f3969a = context;
        FlyLog.getInstance().m4628d("[DH] def syi loaded", new Object[0]);
    }

    /* renamed from: c */
    public int m4466c() {
        if (C2963DH.SyncMtd.getOSVersionIntForFly() < 24 || !C2963DH.SyncMtd.checkPermission(C2797l.m3050a("035efPedekelejedem>kg(ekegejgjgjejel=fSemhkhjgegmeihmglhifhhjeifmgdgegdhj"))) {
            return -1;
        }
        if (CSCenter.getInstance().isPhoneStateDataEnable()) {
            if (this.f3970c == null) {
                this.f3970c = C2963DH.SyncMtd.getSystemServiceSafe(C2797l.m3050a("005ki6elRfg"));
            }
            return ((Integer) ReflectHelper.invokeInstanceMethodNoThrow(this.f3970c, C2797l.m3050a("018 fk3gjOgm eje fh%gjEghelekfigdfd,kg"), -1, new Object[0])).intValue();
        }
        return CSCenter.getInstance().getNetworkType();
    }

    /* renamed from: b */
    public Object m4465b(String str) {
        Object systemServiceSafe;
        if (C2858e.m3508f() && C3004e.m4950a().m4973a(str) && (systemServiceSafe = C2963DH.SyncMtd.getSystemServiceSafe(C2797l.m3050a("008h5el=dej ejel0f"))) != null) {
            return ReflectHelper.invokeInstanceMethodNoThrow(systemServiceSafe, C2797l.m3050a("0205fk]gj@gf6e)gj%jDjd*f>elgh:fBgfel!dejWejelVf"), null, str);
        }
        return null;
    }

    /* renamed from: a */
    public String m4457a(String str) {
        return m4458a(str, "");
    }

    /* renamed from: a */
    public String m4458a(String str, String str2) {
        Object objInvokeStaticMethodNoThrow = ReflectHelper.invokeStaticMethodNoThrow(ReflectHelper.importClassNoThrow(C2797l.m3050a("027efWedekelejedemelgjemfmfdgj]jgHeghmekel0kg+ekUjCej0gRgj"), null), C2797l.m3050a("003)fkPgj"), str2, str);
        return objInvokeStaticMethodNoThrow != null ? String.valueOf(objInvokeStaticMethodNoThrow) : str2;
    }

    /* renamed from: b */
    public int m4463b() {
        if (!C2933c.m4413a(this.f3969a).m4418d().mo4275e(C2797l.m3050a("035efKedekelejedem+kg?ekegejgjgjejel?f2emhkhjgegmeihmglhifhhjeifmgdgegdhj"))) {
            return -1;
        }
        if (CSCenter.getInstance().isPhoneStateDataEnable()) {
            if (this.f3970c == null) {
                this.f3970c = C2963DH.SyncMtd.getSystemServiceSafe(C2797l.m3050a("005kiMel>fg"));
            }
            return ((Integer) ReflectHelper.invokeInstanceMethodNoThrow(this.f3970c, C2797l.m3050a("014Cfk0gjKfh;gj]ghelekfigdfd7kg"), -1, new Object[0])).intValue();
        }
        return CSCenter.getInstance().getNetworkType();
    }

    /* renamed from: a */
    public Enumeration<NetworkInterface> m4459a() {
        try {
            return NetworkInterface.getNetworkInterfaces();
        } catch (Throwable th) {
            FlyLog.getInstance().m4645w(th);
            return null;
        }
    }

    /* renamed from: a */
    public List<ResolveInfo> m4461a(Intent intent, int i9) {
        if (C2858e.m3504b()) {
            return (List) ReflectHelper.invokeInstanceMethod(this.f3969a.getPackageManager(), C2797l.m3050a("019Eefeh1gHekfdff'fjgfjPfmIg-ekeeejVdg.gj"), new Object[]{intent, Integer.valueOf(i9)}, new Class[]{Intent.class, Integer.TYPE}, null);
        }
        return null;
    }

    /* renamed from: a */
    public Object m4456a(String str, int i9, boolean z9) throws Throwable {
        if (this.f3971d == null) {
            this.f3971d = this.f3969a.getPackageManager();
        }
        Class cls = Integer.TYPE;
        if (z9) {
            return C2963DH.SyncMtd.invokeInstanceMethod(this.f3971d, C2797l.m3050a("014'fkQgj3hm$ed]fi'eGfk)g.ffKfWfgel"), new Object[]{str, Integer.valueOf(i9)}, new Class[]{String.class, cls});
        }
        boolean zEquals = str.equals(C2963DH.SyncMtd.getPackageName());
        if (!zEquals && !C2858e.m3504b()) {
            return null;
        }
        if (C2963DH.SyncMtd.getOSVersionIntForFly() > 25 && !zEquals) {
            Object objM4590a = C2940j.m4590a(this.f3969a, str, i9);
            return objM4590a == null ? C2963DH.SyncMtd.invokeInstanceMethod(this.f3971d, C2797l.m3050a("014,fk3gj3hmAed8fi=eBfkYgPffDfQfgel"), new Object[]{str, Integer.valueOf(i9)}, new Class[]{String.class, cls}) : objM4590a;
        }
        return C2963DH.SyncMtd.invokeInstanceMethod(this.f3971d, C2797l.m3050a("014'fkBgjUhm>edHfi]eOfk6gWffHf[fgel"), new Object[]{str, Integer.valueOf(i9)}, new Class[]{String.class, cls});
    }

    /* renamed from: a */
    public void m4462a(String str, long j9, float f10, Object obj) {
        if (C2858e.m3507e()) {
            try {
                if (C3004e.m4950a().m4973a(str)) {
                    Object systemServiceSafe = C2963DH.SyncMtd.getSystemServiceSafe(C2797l.m3050a("008hUelTdejXejelVf"));
                    Class<?> cls = Class.forName(C2797l.m3050a("033efGedekelejedem_hZel4dejOejelGfJemgfel9dej0ejel?fVgfejgj$jgfg,ek"));
                    if (systemServiceSafe != null) {
                        ReflectHelper.invokeInstanceMethod(systemServiceSafe, C2797l.m3050a("022Yek2gVefeh.g0gj)jXgfel,dej[ejel=fQflHk9ed'ejgLgj"), new Object[]{str, Long.valueOf(j9), Float.valueOf(f10), obj, C2797l.m3049a().m3061c()}, new Class[]{String.class, Long.TYPE, Float.TYPE, cls, Looper.class});
                    }
                }
            } catch (Throwable th) {
                FlyLog.getInstance().m4645w(th);
            }
        }
    }

    /* renamed from: a */
    public Enumeration<InetAddress> m4460a(NetworkInterface networkInterface) {
        return (Enumeration) ReflectHelper.invokeInstanceMethodNoThrow(networkInterface, C2797l.m3050a("016Ffk-gj>ffCfgj9geededekAgXgjgjCg(gj"), null, new Object[0]);
    }

    /* renamed from: a */
    public ApplicationInfo m4455a(String str, int i9) throws PackageManager.NameNotFoundException {
        if (this.f3971d == null) {
            this.f3971d = this.f3969a.getPackageManager();
        }
        if (TextUtils.equals(str, this.f3969a.getPackageName()) || C2858e.m3504b()) {
            return this.f3971d.getApplicationInfo(str, i9);
        }
        return null;
    }
}
