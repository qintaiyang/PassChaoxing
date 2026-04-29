package cn.fly.tools.p037a;

import android.content.Context;
import android.util.Base64;
import cn.fly.commons.C2792r;
import cn.fly.commons.C2798x;
import cn.fly.tools.utils.ReflectHelper;
import cn.fly.tools.utils.ResHelper;
import java.io.File;
import java.io.FileOutputStream;
import java.lang.reflect.Method;

/* renamed from: cn.fly.tools.a.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class C2837b implements InterfaceC2836a {

    /* renamed from: a */
    private static final String f3552a = C2798x.m3412b("014=ckehgegdegiegcgiEc]ehcbgfccie");

    /* renamed from: j */
    private static volatile boolean f3553j = false;

    /* renamed from: b */
    private Method f3554b = null;

    /* renamed from: c */
    private Method f3555c = null;

    /* renamed from: d */
    private Method f3556d = null;

    /* renamed from: e */
    private Method f3557e = null;

    /* renamed from: f */
    private Method f3558f = null;

    /* renamed from: g */
    private Method f3559g = null;

    /* renamed from: h */
    private Method f3560h = null;

    /* renamed from: i */
    private boolean f3561i = false;

    /* renamed from: b */
    public static boolean m3820b(Context context) {
        if (!f3553j) {
            try {
                File file = new File(context.getFilesDir(), f3552a);
                if (file.exists()) {
                    f3553j = file.delete();
                }
            } catch (Throwable unused) {
            }
        }
        return f3553j;
    }

    /* renamed from: a */
    public boolean m3821a(Context context) {
        try {
            ResHelper.deleteFileAndFolder(new File(context.getFilesDir(), C2798x.m3412b("014<ckehgegdegiegcgi9c ehcbgfccge")));
        } catch (Throwable unused) {
        }
        try {
            File file = new File(context.getFilesDir(), f3552a);
            FileOutputStream fileOutputStream = null;
            if (!file.exists()) {
                byte[] bArrDecode = Base64.decode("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", 2);
                try {
                    FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                    try {
                        fileOutputStream2.write(bArrDecode);
                        C2792r.m3361a(fileOutputStream2);
                        file.setReadOnly();
                    } catch (Throwable th) {
                        th = th;
                        fileOutputStream = fileOutputStream2;
                        C2792r.m3361a(fileOutputStream);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
            Class cls = (Class) ReflectHelper.invokeInstanceMethod(ReflectHelper.newInstance(ReflectHelper.importClass(C2798x.m3412b("021=cb3cf-ccchdgckehdbehUhe4ceckekXe^dhfbch3fe")), new Object[]{file}), C2798x.m3412b("009fMcjHcScbdc;fc>eheh"), new Object[]{C2798x.m3412b("026b'cjceckcecbck*bch6ckeechAdBcb3e5cickejcheich8d;cb(e*ci"), null}, new Class[]{String.class, ClassLoader.class});
            Method declaredMethod = cls.getDeclaredMethod(C2798x.m3412b("014e8dhNe ce[ih?chcj[d:ehejecfkdd"), String[].class);
            this.f3554b = declaredMethod;
            declaredMethod.setAccessible(true);
            Method declaredMethod2 = cls.getDeclaredMethod(C2798x.m3412b("010JchRd[cccjdg;e>ejecfkdd"), Class.class, Object.class, String.class, Class[].class, Object[].class);
            this.f3555c = declaredMethod2;
            declaredMethod2.setAccessible(true);
            Method declaredMethod3 = cls.getDeclaredMethod(C2798x.m3412b("010SchJd*cccjdg?e2ejecfkdd"), String.class, Object.class, String.class, Class[].class, Object[].class);
            this.f3556d = declaredMethod3;
            declaredMethod3.setAccessible(true);
            Method declaredMethod4 = cls.getDeclaredMethod(C2798x.m3412b("012deZefejddVd[ehLhcdbe"), String.class);
            this.f3557e = declaredMethod4;
            declaredMethod4.setAccessible(true);
            Method declaredMethod5 = cls.getDeclaredMethod(C2798x.m3412b("012deFefejdd!d=eh$hcdbe"), String.class, Class[].class, Object[].class);
            this.f3558f = declaredMethod5;
            declaredMethod5.setAccessible(true);
            Method declaredMethod6 = cls.getDeclaredMethod(C2798x.m3412b("009<di%ehUejfbchUefYcb"), String.class, String.class, Object.class);
            this.f3559g = declaredMethod6;
            declaredMethod6.setAccessible(true);
            Method declaredMethod7 = cls.getDeclaredMethod(C2798x.m3412b("007Adi^eh=ejdcOf1fc"), String.class);
            this.f3560h = declaredMethod7;
            declaredMethod7.setAccessible(true);
            this.f3561i = true;
        } catch (Throwable unused2) {
            this.f3561i = false;
        }
        return this.f3561i;
    }

    @Override // cn.fly.tools.p037a.InterfaceC2836a
    /* renamed from: b */
    public Class mo3819b(String str) throws Throwable {
        Method method = this.f3560h;
        if (method != null) {
            return (Class) method.invoke(null, str);
        }
        throw new Throwable("gHC is null");
    }

    @Override // cn.fly.tools.p037a.InterfaceC2836a
    /* renamed from: a */
    public <T> T mo3814a(Class cls, Object obj, String str, Class[] clsArr, Object[] objArr, Class<?> cls2) throws Throwable {
        Method method = this.f3555c;
        if (method != null) {
            return (T) method.invoke(null, cls, obj, str, clsArr, objArr);
        }
        throw new Throwable("IHA is null");
    }

    @Override // cn.fly.tools.p037a.InterfaceC2836a
    /* renamed from: a */
    public <T> T mo3816a(String str, Object obj, String str2, Class[] clsArr, Object[] objArr, Class<?> cls) throws Throwable {
        Method method = this.f3556d;
        if (method != null) {
            return (T) method.invoke(null, str, obj, str2, clsArr, objArr);
        }
        throw new Throwable("IHABC is null");
    }

    @Override // cn.fly.tools.p037a.InterfaceC2836a
    /* renamed from: a */
    public <T> T mo3815a(String str) throws Throwable {
        Method method = this.f3557e;
        if (method != null) {
            return (T) method.invoke(null, str);
        }
        throw new Throwable("nHI is null");
    }

    @Override // cn.fly.tools.p037a.InterfaceC2836a
    /* renamed from: a */
    public <T> T mo3817a(String str, String str2, Object obj, Class<?> cls) throws Throwable {
        Method method = this.f3559g;
        if (method != null) {
            return (T) method.invoke(null, str, str2, obj);
        }
        throw new Throwable("gHF is null");
    }

    @Override // cn.fly.tools.p037a.InterfaceC2836a
    /* renamed from: a */
    public <T> T mo3818a(String str, Class[] clsArr, Object[] objArr) throws Throwable {
        Method method = this.f3558f;
        if (method != null) {
            return (T) method.invoke(null, str, clsArr, objArr);
        }
        throw new Throwable("nHIByParams is null");
    }
}
