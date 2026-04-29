package cn.fly.tools.p086b;

import android.app.AppOpsManager;
import android.content.Context;
import android.os.CancellationSignal;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import cn.fly.FlySDK;
import cn.fly.commons.C3374e;
import cn.fly.commons.C3386m;
import cn.fly.commons.p076a.C3313l;
import cn.fly.tools.FlyLog;
import cn.fly.tools.p085a.C3440f;
import cn.fly.tools.utils.C3479DH;
import cn.fly.tools.utils.C3520e;
import cn.fly.tools.utils.ReflectHelper;
import cn.fly.tools.utils.ResHelper;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;

/* renamed from: cn.fly.tools.b.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3454h {

    /* renamed from: cn.fly.tools.b.h$a */
    public static class a {

        /* renamed from: a */
        private final Object f5690a;

        /* renamed from: a */
        public float m7766a() {
            return ((Float) ReflectHelper.invokeInstanceMethodNoThrow(this.f5690a, C3386m.m6881a("011;glVhk0hf(ee<fifl1fe=ge"), Float.valueOf(0.0f), new Object[0])).floatValue();
        }

        /* renamed from: a */
        public float m7767a(Object obj) {
            if (obj == null) {
                return 0.0f;
            }
            try {
                return ((Float) ReflectHelper.invokeInstanceMethod(this.f5690a, C3386m.m6881a("010?fefkhkUkfgehBhefm"), new Object[]{obj}, new Class[]{Class.forName(C3386m.m6881a("025fgGfeflfmfkfefnTi*fmAefkGfkfm$gOfnhgfm[efkUfkfmBg"))})).floatValue();
            } catch (Throwable th2) {
                FlyLog.getInstance().m7920d(th2);
                return 0.0f;
            }
        }

        /* renamed from: b */
        public double m7768b() {
            return ((Double) ReflectHelper.invokeInstanceMethodNoThrow(this.f5690a, C3386m.m6881a("011Kgl?hkMhg5fkTfk!k7fifePh"), Double.valueOf(0.0d), new Object[0])).doubleValue();
        }

        /* renamed from: c */
        public double m7769c() {
            return ((Double) ReflectHelper.invokeInstanceMethodNoThrow(this.f5690a, C3386m.m6881a("012WglDhkEhgfm gBglfk;k@fifeIh"), Double.valueOf(0.0d), new Object[0])).doubleValue();
        }

        /* renamed from: d */
        public long m7770d() {
            return ((Long) ReflectHelper.invokeInstanceMethodNoThrow(this.f5690a, C3386m.m6881a("007GglBhk$hefkfh7h"), 0L, new Object[0])).longValue();
        }

        /* renamed from: e */
        public String m7771e() {
            return (String) ReflectHelper.invokeInstanceMethodNoThrow(this.f5690a, C3386m.m6881a("011FglIhkIinflfmfffkfe)hXfl"), null, new Object[0]);
        }

        /* renamed from: f */
        public double m7772f() {
            return ((Double) ReflectHelper.invokeInstanceMethodNoThrow(this.f5690a, C3386m.m6881a("011IglHhk7hfWikUfkAk^fife(h"), Double.valueOf(0.0d), new Object[0])).doubleValue();
        }

        /* renamed from: g */
        public float m7773g() {
            return ((Float) ReflectHelper.invokeInstanceMethodNoThrow(this.f5690a, C3386m.m6881a("0102gl@hkWhlFhf+flfk,gOgl"), Float.valueOf(0.0f), new Object[0])).floatValue();
        }

        /* renamed from: h */
        public float m7774h() {
            return ((Float) ReflectHelper.invokeInstanceMethodNoThrow(this.f5690a, C3386m.m6881a("008%gl[hkMgnZlhhAfe"), Float.valueOf(0.0f), new Object[0])).floatValue();
        }

        public a(Object obj) {
            this.f5690a = obj;
        }

        /* renamed from: l */
        private long m7765l() {
            if (C3479DH.SyncMtd.getOSVersionIntForFly() >= 17) {
                try {
                    long jLongValue = ((Long) ReflectHelper.invokeInstanceMethodNoThrow(this.f5690a, "getElapsedRealtimeNanos", -1L, new Object[0])).longValue();
                    long millis = TimeUnit.NANOSECONDS.toMillis(SystemClock.elapsedRealtimeNanos() - jLongValue);
                    if (millis >= 0) {
                        return millis;
                    }
                } catch (Throwable th2) {
                    FlyLog.getInstance().m7920d(th2);
                }
            }
            return -1L;
        }

        /* renamed from: i */
        public boolean m7775i() {
            if (C3479DH.SyncMtd.getOSVersionIntForFly() < 26) {
                return false;
            }
            return ((Boolean) ReflectHelper.invokeInstanceMethodNoThrow(this.f5690a, C3386m.m6881a("019jfXhkim2h;fl;kUfkRefi9hfIee^fiflKfe'ge"), Boolean.FALSE, new Object[0])).booleanValue();
        }

        /* renamed from: j */
        public float m7776j() {
            if (C3479DH.SyncMtd.getOSVersionIntForFly() < 26) {
                return 0.0f;
            }
            return ((Float) ReflectHelper.invokeInstanceMethodNoThrow(this.f5690a, C3386m.m6881a("025IglRhk1imZhIfl=kYfk_efiWhfPeeKfifl5fe*geje@hkh:flhk"), Float.valueOf(0.0f), new Object[0])).floatValue();
        }

        /* renamed from: k */
        public long m7777k() {
            long jM7770d = m7770d();
            try {
                long jM7765l = m7765l();
                if (jM7765l != -1) {
                    long caliSysTime = ResHelper.getCaliSysTime() - jM7765l;
                    if (Math.abs(caliSysTime - jM7770d) > 600000) {
                        return caliSysTime;
                    }
                }
                return jM7770d;
            } catch (Throwable th2) {
                FlyLog.getInstance().m7920d(th2);
                return jM7770d;
            }
        }
    }

    /* renamed from: a */
    public static Object m7763a(Context context, String str) throws Throwable {
        Object obj;
        String str2;
        int i11;
        Object objM7472a;
        Parcel parcel;
        Parcel parcel2;
        IBinder iBinder;
        if (!C3374e.m6799f() || !C3520e.m8241a().m8264a(str) || C3479DH.SyncMtd.getOSVersionIntForFly() < 23) {
            return null;
        }
        C3440f c3440fM7455a = C3440f.m7455a(context);
        if (C3479DH.SyncMtd.getOSVersionIntForFly() >= 31) {
            Object objM7471a = c3440fM7455a.m7471a(C3386m.m6881a("036fg[feflfmfkfefn-i5fmFefk>fkfm(g.fnhgRfDhk@k@hgfm_efkLfkfmBg7ilDhAfgfi'h6hk+k") + "$" + C3386m.m6881a("007>hlfifk=i]fe@hJfl"));
            if (objM7471a != null) {
                obj = null;
                str2 = "$";
                i11 = 31;
                objM7472a = c3440fM7455a.m7472a(C3386m.m6881a("036fg1feflfmfkfefn%iPfmAefk!fkfm9g5fnhgSfUhkZk;hgfmDefkNfkfm$gDilGh!fgfi_hQhk1k") + "$" + C3386m.m6881a("007Dhlfifk+i?fe+hLfl"), objM7471a, C3386m.m6881a("005+hhfifkKi*fe"), (Class[]) null, (Object[]) null, c3440fM7455a.m7475b(C3386m.m6881a("036fg1feflfmfkfefn3iDfm9efk[fkfm7g%fnhg,fZhk7kRhgfm efk$fkfm:gQilPhEfgfi3hThk$k")), (Class<?>) null);
            } else {
                obj = null;
                str2 = "$";
                i11 = 31;
                objM7472a = null;
            }
        } else {
            obj = null;
            str2 = "$";
            i11 = 31;
            objM7472a = c3440fM7455a.m7472a(C3386m.m6881a("032fg*feflfmfkfefn3i,fm%efk<fkfmKgMfnhgfmGefk<fkfm)gNil+hDfgfiBhNhk'k"), (Object) null, C3386m.m6881a("028eWfl hfkhXieflfmfhhn+hl(fl!hefkh[feinflfmfffkfe%h8fl"), new Class[]{String.class, Long.TYPE, Float.TYPE, Boolean.TYPE}, new Object[]{str, 0, 0, Boolean.TRUE}, c3440fM7455a.m7475b(C3386m.m6881a("036fg'feflfmfkfefn)iOfm1efk8fkfmQg'fnhg%f6hk_kFhgfmEefkOfkfm>gIil_hXfgfiIh[hk+k")), (Class<?>) null);
        }
        Object obj2 = objM7472a;
        String str3 = C3386m.m6881a("033fgWfeflfmfkfefn=i;fm:efk.fkfm,gPfngghgfmKefk%fkfmYgNje!fgf[gl!hXfl") + str2 + C3386m.m6881a("0047gnLk'fihh");
        String strM6881a = C3386m.m6881a("027^heilhfgignhfgfheggijgifjgl[hk9hgAf2hkXk%hgfm4efkKfkfm5g");
        Class<?> cls = Integer.TYPE;
        int iIntValue = ((Integer) c3440fM7455a.m7473a(str3, strM6881a, null, cls, -1)).intValue();
        IBinder iBinder2 = (IBinder) c3440fM7455a.m7472a(C3386m.m6881a("025fg7feflfmfkfefnfmhkfngn>h6flfffk@eh@jeDfgfPglThPfl"), (Object) null, C3386m.m6881a("010^gl0hk!gn8hOflfffk?eh"), new Class[]{String.class}, new Object[]{C3386m.m6881a("008iSfm+efkQfkfm;g")}, IBinder.class, (Class<?>) null);
        if (obj2 == null || iBinder2 == null) {
            return obj;
        }
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(C3386m.m6881a("033fgYfeflfmfkfefnAi6fm efkAfkfm*gEfngghgfm,efkZfkfm2gEjeVfgf%gl]h<fl"));
            if (C3479DH.SyncMtd.getOSVersionIntForFly() >= i11) {
                parcelObtain.writeString(str);
                parcelObtain.writeTypedObject((Parcelable) obj2, 0);
                iBinder = iBinder2;
                parcel = parcelObtain;
                parcel2 = parcelObtain2;
            } else {
                parcelObtain.writeInt(1);
                iBinder = iBinder2;
                parcel2 = parcelObtain2;
                parcel = parcelObtain;
                try {
                    c3440fM7455a.m7470a(obj2.getClass(), obj2, C3386m.m6881a("013Mhiflfk%khKhefmin2fOfl9ehi"), new Class[]{Parcel.class, cls}, new Object[]{parcelObtain, 0}, (Class<?>) null, (Class<?>) null);
                } catch (Throwable th2) {
                    th = th2;
                    C3440f.m7455a(context).m7476b(context);
                    parcel2.recycle();
                    parcel.recycle();
                    throw th;
                }
            }
            parcel.writeString(context.getPackageName());
            if (C3479DH.SyncMtd.getOSVersionIntForFly() >= 30) {
                parcel.writeString(context.getAttributionTag());
            }
            iBinder.transact(iIntValue, parcel, parcel2, 0);
            parcel2.readException();
            Object typedObject = parcel2.readTypedObject(m7762a());
            C3440f.m7455a(context).m7476b(context);
            parcel2.recycle();
            parcel.recycle();
            return typedObject;
        } catch (Throwable th3) {
            th = th3;
            parcel = parcelObtain;
            parcel2 = parcelObtain2;
        }
    }

    /* renamed from: a */
    private static Parcelable.Creator<?> m7762a() throws Throwable {
        return (Parcelable.Creator) ReflectHelper.getStaticField(ReflectHelper.importClass(C3386m.m6881a("025fg?feflfmfkfefn7iVfmPefk<fkfmUgXfnhgfm;efkHfkfmCg")), C3386m.m6881a("0071gfilikhfheijil"));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v9, types: [android.os.Parcel] */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    /* renamed from: a */
    public static Object m7764a(Context context, String str, long j11) throws Throwable {
        ?? r22;
        char c11;
        char c12;
        Object objM7472a;
        Parcel parcel;
        Object objCreateProxy;
        Object objM7474a;
        CountDownLatch countDownLatch;
        Object[] objArr;
        char c13;
        Parcel parcel2;
        if (!C3374e.m6798e() || !C3520e.m8241a().m8264a(str) || C3479DH.SyncMtd.getOSVersionIntForFly() < 23) {
            return null;
        }
        C3440f c3440fM7455a = C3440f.m7455a(context);
        final CountDownLatch countDownLatch2 = new CountDownLatch(1);
        final Object[] objArr2 = new Object[1];
        Class<?> clsM7475b = C3440f.m7455a(FlySDK.getContext()).m7475b(C3386m.m6881a("032fgTfeflfmfkfefnEi:fm*efk!fkfm4g!fnhgfmRefk!fkfmHg=ilBh;fgfi9hFhkNk"));
        int oSVersionIntForFly = C3479DH.SyncMtd.getOSVersionIntForFly();
        Class cls = Long.TYPE;
        if (oSVersionIntForFly >= 31) {
            Object objM7474a2 = c3440fM7455a.m7474a(C3386m.m6881a("032fg8feflfmfkfefnNi2fmXefkCfkfmAg5fnhgfmNefk2fkfm]g2ilWhOfgfi@hEhk3k") + "$" + C3386m.m6881a("0076hlfifk%iVfe-hXfl"), new Class[]{cls}, new Object[]{0L});
            if (objM7474a2 != null) {
                c11 = 2;
                r22 = 31;
                c12 = 0;
                objM7472a = c3440fM7455a.m7472a(C3386m.m6881a("032fgAfeflfmfkfefn<iSfm efk7fkfm)gPfnhgfmSefk'fkfm(g=ilKh@fgfi1h=hkLk") + "$" + C3386m.m6881a("007?hlfifk)i2fe>h2fl"), objM7474a2, C3386m.m6881a("005(hhfifkYiIfe"), (Class[]) null, (Object[]) null, clsM7475b, (Class<?>) null);
            } else {
                r22 = 31;
                c11 = 2;
                c12 = 0;
                objM7472a = null;
            }
        } else {
            r22 = 31;
            c11 = 2;
            c12 = 0;
            objM7472a = c3440fM7455a.m7472a(C3386m.m6881a("032fg0feflfmfkfefn6iLfm<efkYfkfmIg8fnhgfm,efkWfkfm[gYilGhZfgfi?hZhk)k"), (Object) null, C3386m.m6881a("028e_fl1hfkhQieflfmfhhnXhl2flDhefkh8feinflfmfffkfeQh3fl"), new Class[]{String.class, cls, Float.TYPE, Boolean.TYPE}, new Object[]{str, 0, 0, Boolean.TRUE}, clsM7475b, (Class<?>) null);
        }
        Object obj = objM7472a;
        String strM6881a = C3386m.m6881a("025fg5feflfmfkfefnfmhkfngn0hNflfffkTehKjeSfgfWgl-hPfl");
        String strM6881a2 = C3386m.m6881a("0102glNhk-gnIhYflfffk?eh");
        Class[] clsArr = new Class[1];
        clsArr[c12] = String.class;
        Object[] objArr3 = new Object[1];
        objArr3[c12] = C3386m.m6881a("008i>fmRefkCfkfmEg");
        IBinder iBinder = (IBinder) c3440fM7455a.m7472a(strM6881a, (Object) null, strM6881a2, clsArr, objArr3, IBinder.class, (Class<?>) null);
        if (obj == null || iBinder == null) {
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(C3386m.m6881a("033fg8feflfmfkfefn=i fmLefkTfkfm0gYfngghgfm?efk(fkfmZgVje4fgf)gl5hGfl"));
            try {
                if (C3479DH.SyncMtd.getOSVersionIntForFly() >= r22) {
                    parcelObtain.writeString(str);
                    parcelObtain.writeTypedObject((Parcelable) obj, 0);
                    Consumer consumer = new Consumer() { // from class: cn.fly.tools.b.h.1
                        @Override // java.util.function.Consumer
                        public void accept(Object obj2) {
                            try {
                                objArr2[0] = obj2;
                            } finally {
                                try {
                                } finally {
                                }
                            }
                        }
                    };
                    String str2 = C3386m.m6881a("032fgGfeflfmfkfefnBi9fm0efk8fkfm7g>fnhgfm6efkNfkfmWg2jeJfgfIglUhNfl") + "$" + C3386m.m6881a("027>kf-hk*gffiflfl*hgk^hgfmVefkHfkfm,gGhefl(fg=hk+l-fmfl$k");
                    Class clsM7892a = C3460n.m7892a();
                    Class[] clsArr2 = new Class[3];
                    clsArr2[0] = Executor.class;
                    clsArr2[1] = clsM7892a;
                    clsArr2[c11] = CancellationSignal.class;
                    Object[] objArr4 = new Object[3];
                    objArr4[0] = Executors.newSingleThreadExecutor();
                    objArr4[1] = consumer;
                    objArr4[c11] = null;
                    Object objM7474a3 = c3440fM7455a.m7474a(str2, clsArr2, objArr4);
                    try {
                        try {
                            parcel2 = parcelObtain2;
                        } catch (Throwable th2) {
                            th = th2;
                            parcelObtain2 = parcelObtain;
                            parcel = parcelObtain2;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        parcelObtain2 = parcelObtain;
                        parcel = parcelObtain2;
                    }
                    try {
                        String str3 = (String) c3440fM7455a.m7470a(AppOpsManager.class, (Object) null, C3386m.m6881a("012kSfmil^hehOfkffLhQflggfe"), new Class[]{Object.class}, new Object[]{consumer}, String.class, (Class<?>) null);
                        if (TextUtils.isEmpty(str3)) {
                            countDownLatch = countDownLatch2;
                            parcelObtain2 = parcelObtain;
                            objArr = objArr2;
                        } else {
                            parcelObtain.writeStrongInterface((IInterface) objM7474a3);
                            parcelObtain.writeString(context.getPackageName());
                            parcelObtain.writeString(context.getAttributionTag());
                            parcelObtain.writeString(str3);
                            objArr = objArr2;
                            parcelObtain2 = parcelObtain;
                            countDownLatch = countDownLatch2;
                            iBinder.transact(((Integer) c3440fM7455a.m7473a(C3386m.m6881a("033fg@feflfmfkfefnEiCfm)efkUfkfmVgWfngghgfm7efk[fkfm:g(jeTfgf!glSh5fl") + "$" + C3386m.m6881a("0048gn9kYfihh"), C3386m.m6881a("030AheilhfgignhfgfheggijgifjglRhkWgffiflflLhgk@hgfm6efkTfkfmAg"), null, Integer.TYPE, -1)).intValue(), parcelObtain2, parcel2, 0);
                        }
                        c13 = 0;
                        r22 = parcel2;
                        r22.readException();
                        countDownLatch.await(j11, TimeUnit.MILLISECONDS);
                        Object obj2 = objArr[c13];
                        r22.recycle();
                        parcelObtain2.recycle();
                        C3440f.m7455a(context).m7476b(context);
                        return obj2;
                    } catch (Throwable th4) {
                        th = th4;
                        parcelObtain2 = parcelObtain;
                        parcel = parcel2;
                        parcel.recycle();
                        parcelObtain2.recycle();
                        C3440f.m7455a(context).m7476b(context);
                        throw th;
                    }
                }
                Parcel parcel3 = parcelObtain2;
                parcelObtain.writeInt(1);
                try {
                    c3440fM7455a.m7470a(obj.getClass(), obj, C3386m.m6881a("013)hiflfk2kh(hefminLf+fl<ehi"), new Class[]{Parcel.class, Integer.TYPE}, new Object[]{parcelObtain, 0}, (Class<?>) null, (Class<?>) null);
                    HashMap map = new HashMap();
                    final int iIdentityHashCode = System.identityHashCode(map);
                    try {
                        map.put(C3386m.m6881a("017[fmBgThgfm4efkKfkfm(g7gfBjfg8gl<hLfe"), new ReflectHelper.InterfaceC3501a<Object[], Object>() { // from class: cn.fly.tools.b.h.2
                            @Override // cn.fly.tools.utils.ReflectHelper.InterfaceC3501a
                            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                            public Object mo6937a(Object[] objArr5) {
                                if (objArr5 != null) {
                                    try {
                                        if (objArr5.length > 0) {
                                            FlyLog.getInstance().m7919d("[212] oncge" + objArr5[0], new Object[0]);
                                            Object obj3 = objArr5[0];
                                            if (!(obj3 instanceof List) || ((List) obj3).size() <= 0) {
                                                objArr2[0] = objArr5[0];
                                            } else {
                                                objArr2[0] = ((List) objArr5[0]).get(r5.size() - 1);
                                            }
                                        }
                                    } finally {
                                        try {
                                        } finally {
                                        }
                                    }
                                }
                                return null;
                            }
                        });
                        map.put("equals", new ReflectHelper.InterfaceC3501a<Object[], Object>() { // from class: cn.fly.tools.b.h.3
                            @Override // cn.fly.tools.utils.ReflectHelper.InterfaceC3501a
                            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                            public Object mo6937a(Object[] objArr5) {
                                if (objArr5 != null) {
                                    Object obj3 = objArr5[0];
                                    if (obj3 != null) {
                                        return Boolean.valueOf(obj3.hashCode() == iIdentityHashCode);
                                    }
                                }
                                return Boolean.FALSE;
                            }
                        });
                        map.put(C3386m.m6881a("008jf?hk*j^gffmfe+h"), new ReflectHelper.InterfaceC3501a<Object[], Object>() { // from class: cn.fly.tools.b.h.4
                            @Override // cn.fly.tools.utils.ReflectHelper.InterfaceC3501a
                            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                            public Object mo6937a(Object[] objArr5) {
                                return Integer.valueOf(iIdentityHashCode);
                            }
                        });
                        objCreateProxy = ReflectHelper.createProxy((Map<String, ReflectHelper.InterfaceC3501a<Object[], Object>>) map, (Class<?>[]) new Class[]{Class.forName(C3386m.m6881a("033fg<feflfmfkfefnTi5fmCefk;fkfm8g%fnhgfmKefkXfkfmWgWhgfkhk?khgh9fl"))});
                    } catch (Throwable th5) {
                        FlyLog.getInstance().m7920d(th5);
                        objCreateProxy = null;
                    }
                    if (C3479DH.SyncMtd.getOSVersionIntForFly() >= 30) {
                        objM7474a = c3440fM7455a.m7474a(C3386m.m6881a("032fg'feflfmfkfefn2i3fmDefk*fkfm)gLfnhgfm8efkXfkfmVgNjeFfgf+glDhAfl") + "$" + C3386m.m6881a("025Ohgfm^efk!fkfm9gJhgfkhkJkhgh*flhefl.fg=hk9lNfmflAk"), new Class[]{Class.forName(C3386m.m6881a("032fgSfeflfmfkfefnRi]fm3efk5fkfmZgCfnhgfmMefk@fkfm_g=je>fgf'gl*h_fl")), Class.forName(C3386m.m6881a("033fgUfeflfmfkfefn2i_fmPefk;fkfm<g7fnhgfmJefk%fkfm=g)hgfkhk@khghTfl"))}, new Object[]{C3479DH.SyncMtd.getSystemServiceSafe(C3386m.m6881a("008i(fm_efkBfkfmUg")), objCreateProxy});
                        c3440fM7455a.m7470a(objM7474a.getClass(), objM7474a, C3386m.m6881a("0085flYhTglfkhk7khSfl"), new Class[]{Executor.class}, new Object[]{Executors.newSingleThreadExecutor()}, (Class<?>) null, (Class<?>) null);
                    } else {
                        objM7474a = c3440fM7455a.m7474a(C3386m.m6881a("032fg?feflfmfkfefnIiGfm!efkPfkfm'g.fnhgfmZefk+fkfm-g^je2fgf'glUh8fl") + "$" + C3386m.m6881a("017ThgfkhkFkhgh+flheflLfgChk)l'fmflTk"), new Class[]{Class.forName(C3386m.m6881a("032fgJfeflfmfkfefnOi3fmBefk<fkfm0gDfnhgfmYefkGfkfmQgMjeEfgf'glPhTfl")), Class.forName(C3386m.m6881a("033fgVfeflfmfkfefnCi%fm_efk(fkfmQgIfnhgfmRefkQfkfm9g$hgfkhkKkhgh^fl")), Looper.class}, new Object[]{C3479DH.SyncMtd.getSystemServiceSafe(C3386m.m6881a("008iNfmTefk^fkfmQg")), objCreateProxy, C3313l.m6340a().m6352c()});
                    }
                    parcelObtain2 = parcelObtain;
                    parcelObtain2.writeStrongBinder((IBinder) objM7474a);
                    parcelObtain2.writeInt(0);
                    parcelObtain2.writeString(context.getPackageName());
                    countDownLatch = countDownLatch2;
                    objArr = objArr2;
                    c13 = 0;
                    iBinder.transact(((Integer) c3440fM7455a.m7473a(C3386m.m6881a("033fgTfeflfmfkfefnSiDfmRefk.fkfm'g8fngghgfm6efkLfkfm%g7je[fgf%glWhFfl") + "$" + C3386m.m6881a("004FgnUk1fihh"), C3386m.m6881a("034+heilhfgignhfgfheggijgifjfl^hLfgfiIhChkOkHhgfmFefk6fkfm<gUgmVl+fe=fkhAhk"), null, Integer.TYPE, -1)).intValue(), parcelObtain2, parcel3, 0);
                    r22 = parcel3;
                    r22.readException();
                    countDownLatch.await(j11, TimeUnit.MILLISECONDS);
                    Object obj22 = objArr[c13];
                    r22.recycle();
                    parcelObtain2.recycle();
                    C3440f.m7455a(context).m7476b(context);
                    return obj22;
                } catch (Throwable th6) {
                    th = th6;
                    parcelObtain2 = parcelObtain;
                    parcel = parcel3;
                    parcel.recycle();
                    parcelObtain2.recycle();
                    C3440f.m7455a(context).m7476b(context);
                    throw th;
                }
            } catch (Throwable th7) {
                th = th7;
                parcel = r22;
            }
        } catch (Throwable th8) {
            th = th8;
            parcel = parcelObtain2;
            parcelObtain2 = parcelObtain;
        }
    }
}
