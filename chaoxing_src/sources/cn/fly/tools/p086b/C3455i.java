package cn.fly.tools.p086b;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.location.Location;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Base64;
import cn.fly.commons.C3318aa;
import cn.fly.commons.C3319ab;
import cn.fly.commons.C3374e;
import cn.fly.commons.C3386m;
import cn.fly.commons.CSCenter;
import cn.fly.tools.C3463c;
import cn.fly.tools.FlyLog;
import cn.fly.tools.utils.C3479DH;
import cn.fly.tools.utils.C3522g;
import cn.fly.tools.utils.Data;
import cn.fly.tools.utils.FileUtils;
import cn.fly.tools.utils.FlyPersistence;
import com.chaoxing.mobile.office.utils.C20074a;
import com.umeng.analytics.pro.C30761bd;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* renamed from: cn.fly.tools.b.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3455i implements InterfaceC3447a {

    /* renamed from: d */
    private Context f5694d;

    /* renamed from: e */
    private C3448b f5695e;

    /* renamed from: f */
    private volatile Set<String> f5696f = new HashSet();

    /* renamed from: a */
    private ConcurrentHashMap<String, Object> f5691a = new ConcurrentHashMap<>();

    /* renamed from: b */
    private ConcurrentHashMap<String, Integer> f5692b = new ConcurrentHashMap<>();

    /* renamed from: c */
    private ConcurrentHashMap<String, Long> f5693c = new ConcurrentHashMap<>();

    /* renamed from: cn.fly.tools.b.i$a */
    public static abstract class a<T> {

        /* renamed from: g */
        public T f5785g;

        /* renamed from: b */
        public abstract T mo7807b() throws Throwable;

        /* renamed from: a */
        public long mo7805a(T t11) {
            return 0L;
        }

        public a(T t11) {
            this.f5785g = t11;
        }
    }

    /* renamed from: h */
    private void m7800h(String str) {
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: K */
    public String mo7492K() {
        return m7801m(false);
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: L */
    public String mo7493L() {
        String lowerCase = mo7574i(false).toLowerCase();
        return (TextUtils.isEmpty(lowerCase) || C3386m.m6881a("004gRfm+gh").equals(lowerCase)) ? C3386m.m6881a("004g'fm@gh") : lowerCase.startsWith(C3386m.m6881a("004-hifkghfk")) ? C3386m.m6881a("004-hifkghfk") : lowerCase.startsWith(C3386m.m6881a("002Bjkgl")) ? C3386m.m6881a("002%jkgl") : lowerCase.startsWith(C3386m.m6881a("002=jngl")) ? C3386m.m6881a("002$jngl") : lowerCase.startsWith(C3386m.m6881a("002Xlhgl")) ? C3386m.m6881a("002Rlhgl") : lowerCase.startsWith(C3386m.m6881a("002Ljggl")) ? C3386m.m6881a("002Ijggl") : lowerCase.startsWith(C3386m.m6881a("0096hhIi_fi>hk4fmfm1kj")) ? C3386m.m6881a("009ChhXi4fi-hkPfmfm!kj") : lowerCase;
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: M */
    public int mo7494M() {
        return m7802n(true);
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: T */
    public String mo7501T() {
        return m7803o(true);
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: V */
    public ArrayList<HashMap<String, String>> mo7503V() {
        return m7804p(false);
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: c */
    public boolean mo7560c() {
        return ((Boolean) m7793b("pd0", new a<Boolean>(Boolean.FALSE) { // from class: cn.fly.tools.b.i.23
            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo7805a(Boolean bool) {
                return C20074a.f73703d;
            }

            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Boolean mo7807b() {
                return Boolean.valueOf(C3455i.this.f5695e.m7625H());
            }
        })).booleanValue();
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: d */
    public boolean mo7563d() {
        return ((Boolean) m7784a("dee", new a<Boolean>(Boolean.FALSE) { // from class: cn.fly.tools.b.i.34
            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Boolean mo7807b() {
                return Boolean.valueOf(C3455i.this.f5695e.m7630M());
            }
        })).booleanValue();
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: e */
    public boolean mo7565e() {
        return this.f5695e.m7629L();
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: f */
    public boolean mo7569f() {
        return ((Boolean) m7784a("ua0", new a<Boolean>(Boolean.FALSE) { // from class: cn.fly.tools.b.i.45
            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo7805a(Boolean bool) {
                return 180000L;
            }

            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Boolean mo7807b() {
                return Boolean.valueOf(C3455i.this.f5695e.m7628K());
            }
        })).booleanValue();
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: g */
    public boolean mo7571g() {
        return ((Boolean) m7784a("dee1", new a<Boolean>(Boolean.FALSE) { // from class: cn.fly.tools.b.i.56
            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo7805a(Boolean bool) {
                return 180000L;
            }

            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Boolean mo7807b() {
                return Boolean.valueOf(C3455i.this.f5695e.m7627J());
            }
        })).booleanValue();
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: i */
    public boolean mo7575i() {
        return ((Boolean) m7784a("wpy", new a<Boolean>(Boolean.FALSE) { // from class: cn.fly.tools.b.i.72
            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo7805a(Boolean bool) {
                return 180000L;
            }

            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Boolean mo7807b() {
                return Boolean.valueOf(C3455i.this.f5695e.m7631N());
            }
        })).booleanValue();
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: j */
    public String mo7576j() {
        return (String) m7793b("agi", new a<String>(null) { // from class: cn.fly.tools.b.i.73
            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo7805a(String str) {
                return 86400000L;
            }

            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String mo7807b() throws Throwable {
                return C3455i.this.f5695e.m7698t();
            }
        });
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: k */
    public String mo7578k() {
        return (String) m7793b("mvn", new a<String>(null) { // from class: cn.fly.tools.b.i.4
            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo7805a(String str) {
                return C20074a.f73703d;
            }

            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String mo7807b() throws Throwable {
                return C3455i.this.f5695e.m7623F();
            }
        });
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: l */
    public String mo7580l() {
        if (CSCenter.getInstance().isSystemInfoAvailable()) {
            return mo7578k();
        }
        String strM8308b = C3522g.m8272a().m8308b("mvn", "");
        if (TextUtils.isEmpty(strM8308b)) {
            strM8308b = CSCenter.getInstance().getROMVersion();
        }
        return TextUtils.isEmpty(strM8308b) ? "" : strM8308b;
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: m */
    public String mo7582m() {
        return (String) m7793b("mol", new a<String>(null) { // from class: cn.fly.tools.b.i.5
            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String mo7807b() throws Throwable {
                return C3455i.this.f5695e.m7675b();
            }
        });
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: n */
    public String mo7583n() {
        if (CSCenter.getInstance().isModelAvailable()) {
            return mo7582m();
        }
        String strM8308b = C3522g.m8272a().m8308b("mol", "");
        if (TextUtils.isEmpty(strM8308b)) {
            strM8308b = CSCenter.getInstance().getModel();
        }
        return TextUtils.isEmpty(strM8308b) ? "" : strM8308b;
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: o */
    public String mo7584o() {
        return (String) m7793b("mar", new a<String>(null) { // from class: cn.fly.tools.b.i.6
            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String mo7807b() throws Throwable {
                return C3455i.this.f5695e.m7678c();
            }
        });
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: p */
    public String mo7585p() {
        if (CSCenter.getInstance().isManufacturerAvailable()) {
            return mo7584o();
        }
        String strM8308b = C3522g.m8272a().m8308b("mar", "");
        if (TextUtils.isEmpty(strM8308b)) {
            strM8308b = CSCenter.getInstance().getManufacturer();
        }
        return TextUtils.isEmpty(strM8308b) ? "" : strM8308b;
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: v */
    public HashMap<String, Object> mo7591v() {
        return mo7570g(false);
    }

    /* renamed from: m */
    private String m7801m(boolean z11) {
        String lowerCase = mo7574i(z11).toLowerCase();
        return (TextUtils.isEmpty(lowerCase) || C3386m.m6881a("004gZfm8gh").equals(lowerCase)) ? C3386m.m6881a("004gSfm)gh") : (lowerCase.startsWith(C3386m.m6881a("002Gjkgl")) || lowerCase.startsWith(C3386m.m6881a("002Fjngl")) || lowerCase.startsWith(C3386m.m6881a("002Blhgl")) || lowerCase.startsWith(C3386m.m6881a("002Njggl"))) ? C3386m.m6881a("004ehii") : (lowerCase.startsWith(C3386m.m6881a("004.hifkghfk")) || "forbid".equals(lowerCase)) ? C3386m.m6881a("004Phifkghfk") : C3386m.m6881a("005'fmTkjh<fl");
    }

    /* renamed from: o */
    private String m7803o(boolean z11) {
        if (!CSCenter.getInstance().isIpAddressEnable()) {
            return CSCenter.getInstance().getIpAddress();
        }
        if (!z11) {
            return "0.0.0.0";
        }
        try {
            Enumeration<NetworkInterface> enumerationM7750a = C3451e.m7745a(this.f5694d).m7750a();
            while (enumerationM7750a.hasMoreElements()) {
                Enumeration<InetAddress> enumerationM7751a = C3451e.m7745a(this.f5694d).m7751a(enumerationM7750a.nextElement());
                while (enumerationM7751a.hasMoreElements()) {
                    InetAddress inetAddressNextElement = enumerationM7751a.nextElement();
                    if (!inetAddressNextElement.isLoopbackAddress() && (inetAddressNextElement instanceof Inet4Address)) {
                        return inetAddressNextElement.getHostAddress();
                    }
                }
            }
            return null;
        } catch (Throwable th2) {
            FlyLog.getInstance().m7936w(th2);
            return null;
        }
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: A */
    public String mo7482A() {
        return (String) m7793b("ole", new a<String>(null) { // from class: cn.fly.tools.b.i.15
            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo7805a(String str) {
                return 3600000L;
            }

            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String mo7807b() throws Throwable {
                return C3455i.this.f5695e.m7686h();
            }
        });
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: B */
    public String mo7483B() {
        return (String) m7793b("ocy", new a<String>(null) { // from class: cn.fly.tools.b.i.16
            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo7805a(String str) {
                return 3600000L;
            }

            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String mo7807b() throws Throwable {
                return C3455i.this.f5695e.m7688j();
            }
        });
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: C */
    public HashMap<String, Object> mo7484C() {
        return (HashMap) m7793b("cio0", new a<HashMap<String, Object>>(null) { // from class: cn.fly.tools.b.i.17
            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo7805a(HashMap<String, Object> map) {
                return C20074a.f73703d;
            }

            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public HashMap<String, Object> mo7807b() throws Throwable {
                return C3455i.this.f5695e.m7618A();
            }
        });
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: D */
    public String mo7485D() {
        return (String) m7793b("gabis", new a<String>(null) { // from class: cn.fly.tools.b.i.18
            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo7805a(String str) {
                return C20074a.f73703d;
            }

            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String mo7807b() throws Throwable {
                return C3455i.this.f5695e.m7674aw();
            }
        });
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: E */
    public ArrayList<ArrayList<String>> mo7486E() {
        return (ArrayList) m7793b("tdio", new a<ArrayList<ArrayList<String>>>(null) { // from class: cn.fly.tools.b.i.19
            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo7805a(ArrayList<ArrayList<String>> arrayList) {
                return 86400000L;
            }

            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public ArrayList<ArrayList<String>> mo7807b() throws Throwable {
                return C3455i.this.f5695e.m7619B();
            }
        });
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: F */
    public String mo7487F() {
        return (String) m7793b("qkl", new a<String>(null) { // from class: cn.fly.tools.b.i.20
            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo7805a(String str) {
                if ("0".equals(str)) {
                    return 86400000L;
                }
                return C20074a.f73703d;
            }

            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String mo7807b() throws Throwable {
                return C3455i.this.f5695e.m7620C();
            }
        });
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: G */
    public HashMap<String, HashMap<String, Long>> mo7488G() {
        return (HashMap) m7793b("siio", new a<HashMap<String, HashMap<String, Long>>>(null) { // from class: cn.fly.tools.b.i.21
            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo7805a(HashMap<String, HashMap<String, Long>> map) {
                return 86400000L;
            }

            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public HashMap<String, HashMap<String, Long>> mo7807b() throws Throwable {
                return C3455i.this.f5695e.m7621D();
            }
        });
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: H */
    public HashMap<String, Long> mo7489H() {
        return (HashMap) m7793b("meio", new a<HashMap<String, Long>>(null) { // from class: cn.fly.tools.b.i.22
            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo7805a(HashMap<String, Long> map) {
                return 180000L;
            }

            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public HashMap<String, Long> mo7807b() throws Throwable {
                return C3455i.this.f5695e.m7622E();
            }
        });
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: I */
    public String mo7490I() {
        return (String) m7793b("ale", new a<String>(null) { // from class: cn.fly.tools.b.i.24
            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo7805a(String str) {
                return 600000L;
            }

            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String mo7807b() throws Throwable {
                return C3455i.this.f5695e.m7687i();
            }
        });
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: J */
    public String mo7491J() {
        return (String) m7793b("sse", new a<String>(null) { // from class: cn.fly.tools.b.i.25
            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo7805a(String str) {
                return C20074a.f73703d;
            }

            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String mo7807b() throws Throwable {
                return C3455i.this.f5695e.m7689k();
            }
        });
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: O */
    public String mo7496O() {
        return (String) m7793b("tize", new a<String>(null) { // from class: cn.fly.tools.b.i.28
            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo7805a(String str) {
                return 3600000L;
            }

            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String mo7807b() throws Throwable {
                return C3455i.this.f5695e.m7633P();
            }
        });
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: P */
    public String mo7497P() {
        return (String) m7793b("flvr", new a<String>(null) { // from class: cn.fly.tools.b.i.29
            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo7805a(String str) {
                return 3600000L;
            }

            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String mo7807b() throws Throwable {
                return C3455i.this.f5695e.m7634Q();
            }
        });
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: Q */
    public String mo7498Q() {
        return (String) m7793b("babd", new a<String>(null) { // from class: cn.fly.tools.b.i.30
            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo7805a(String str) {
                return C20074a.f73703d;
            }

            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String mo7807b() throws Throwable {
                return C3455i.this.f5695e.m7635R();
            }
        });
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: R */
    public String mo7499R() {
        return (String) m7793b("bfsp", new a<String>(null) { // from class: cn.fly.tools.b.i.31
            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo7805a(String str) {
                return C20074a.f73703d;
            }

            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String mo7807b() throws Throwable {
                return C3455i.this.f5695e.m7636S();
            }
        });
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: S */
    public String mo7500S() {
        return (String) m7793b("bopm", new a<String>(null) { // from class: cn.fly.tools.b.i.32
            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo7805a(String str) {
                return C20074a.f73703d;
            }

            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String mo7807b() throws Throwable {
                return C3455i.this.f5695e.m7637T();
            }
        });
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: W */
    public ArrayList<HashMap<String, String>> mo7504W() {
        ArrayList<HashMap<String, String>> arrayListM7647a;
        synchronized ("gsl") {
            arrayListM7647a = this.f5695e.m7647a(m7804p(false), 2);
        }
        return arrayListM7647a;
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: X */
    public String mo7505X() {
        return (String) m7793b("deky", new a<String>(null) { // from class: cn.fly.tools.b.i.35
            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo7805a(String str) {
                return C20074a.f73703d;
            }

            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String mo7807b() throws Throwable {
                return C3455i.this.f5695e.m7677b(false);
            }
        });
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: Y */
    public String mo7506Y() {
        return (String) m7793b("scph", new a<String>(null) { // from class: cn.fly.tools.b.i.36
            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo7805a(String str) {
                return C20074a.f73703d;
            }

            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String mo7807b() throws Throwable {
                return C3455i.this.f5695e.m7697s();
            }
        });
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: Z */
    public String mo7507Z() {
        return this.f5695e.m7676b(mo7527aa());
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: aA */
    public int mo7518aA() {
        return ((Integer) m7793b("hmpmst", new a<Integer>(-1) { // from class: cn.fly.tools.b.i.59
            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo7805a(Integer num) {
                return 180000L;
            }

            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Integer mo7807b() throws Throwable {
                return Integer.valueOf(C3455i.this.f5695e.m7664am());
            }
        })).intValue();
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: aB */
    public int mo7519aB() {
        return ((Integer) m7793b("hmepmst", new a<Integer>(-1) { // from class: cn.fly.tools.b.i.60
            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo7805a(Integer num) {
                return 180000L;
            }

            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Integer mo7807b() throws Throwable {
                return Integer.valueOf(C3455i.this.f5695e.m7666ao());
            }
        })).intValue();
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: aC */
    public String mo7520aC() {
        return (String) m7793b("gtinnerlangmt", new a<String>(null) { // from class: cn.fly.tools.b.i.61
            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo7805a(String str) {
                return 86400000L;
            }

            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String mo7807b() throws Throwable {
                return C3455i.this.f5695e.m7668aq();
            }
        });
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: aD */
    public int mo7521aD() {
        return ((Integer) m7793b("gtgramgendt", new a<Integer>(0) { // from class: cn.fly.tools.b.i.62
            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo7805a(Integer num) {
                return 86400000L;
            }

            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Integer mo7807b() throws Throwable {
                return Integer.valueOf(C3455i.this.f5695e.m7669ar());
            }
        })).intValue();
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: aE */
    public boolean mo7522aE() {
        return ((Boolean) m7784a("debbing", new a<Boolean>(Boolean.FALSE) { // from class: cn.fly.tools.b.i.63
            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo7805a(Boolean bool) {
                return 60000L;
            }

            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Boolean mo7807b() throws Throwable {
                return Boolean.valueOf(C3455i.this.f5695e.m7672au());
            }
        })).booleanValue();
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: aF */
    public ArrayList<HashMap<String, Object>> mo7523aF() {
        return (ArrayList) m7793b("gteacifo", new a<ArrayList<HashMap<String, Object>>>(null) { // from class: cn.fly.tools.b.i.65
            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo7805a(ArrayList<HashMap<String, Object>> arrayList) {
                return 180000L;
            }

            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public ArrayList<HashMap<String, Object>> mo7807b() throws Throwable {
                return C3455i.this.f5695e.m7671at();
            }
        });
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: aG */
    public boolean mo7524aG() {
        return ((Boolean) m7784a("gpsavlbmt", new a<Boolean>(Boolean.FALSE) { // from class: cn.fly.tools.b.i.69
            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Boolean mo7807b() throws Throwable {
                return Boolean.valueOf(C3455i.this.f5695e.m7673av());
            }
        })).booleanValue();
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: aH */
    public boolean mo7525aH() {
        return ((Boolean) m7784a("isaut", new a<Boolean>(Boolean.FALSE) { // from class: cn.fly.tools.b.i.70
            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo7805a(Boolean bool) {
                return 600000L;
            }

            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Boolean mo7807b() throws Throwable {
                return Boolean.valueOf(C3455i.this.f5695e.m7655ad());
            }
        })).booleanValue();
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: aI */
    public String mo7526aI() {
        return (String) m7793b("gtscrpch", new a<String>(null) { // from class: cn.fly.tools.b.i.71
            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo7805a(String str) {
                return C20074a.f73703d;
            }

            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String mo7807b() throws Throwable {
                return C3455i.this.f5695e.m7665an();
            }
        });
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: aa */
    public String mo7527aa() {
        return (String) m7793b("pne", new a<String>(null) { // from class: cn.fly.tools.b.i.37
            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String mo7807b() throws Throwable {
                return C3455i.this.f5695e.m7692n();
            }
        });
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: ab */
    public String mo7528ab() {
        return this.f5695e.m7693o();
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: ac */
    public int mo7529ac() {
        return this.f5695e.m7694p();
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: ad */
    public String mo7530ad() {
        return this.f5695e.m7695q();
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: ae */
    public boolean mo7531ae() {
        return ((Boolean) m7784a(C30761bd.f117864c, new a<Boolean>(Boolean.FALSE) { // from class: cn.fly.tools.b.i.38
            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Boolean mo7807b() throws Throwable {
                return Boolean.valueOf(C3455i.this.f5695e.m7640W());
            }
        })).booleanValue();
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: af */
    public String mo7532af() {
        return (String) m7784a("cpne", new a<String>(null) { // from class: cn.fly.tools.b.i.39
            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String mo7807b() throws Throwable {
                return C3455i.this.f5695e.m7641X();
            }
        });
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: ah */
    public Context mo7534ah() {
        return (Context) m7784a("galct", new a<Context>(null) { // from class: cn.fly.tools.b.i.40
            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Context mo7807b() throws Throwable {
                if (C3455i.this.f5694d != null) {
                    return C3455i.this.f5694d;
                }
                Context contextM7617w = C3448b.m7617w();
                if (contextM7617w != null) {
                    C3455i.this.f5694d = contextM7617w;
                }
                return contextM7617w;
            }
        });
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: ai */
    public String mo7535ai() {
        return this.f5695e.m7680d();
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: aj */
    public String mo7536aj() {
        return this.f5695e.m7682e();
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: ak */
    public long mo7537ak() {
        return this.f5695e.m7642Y();
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: al */
    public String mo7538al() {
        return (String) m7793b("dvcnm", new a<String>(null) { // from class: cn.fly.tools.b.i.42
            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo7805a(String str) {
                return 3600000L;
            }

            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String mo7807b() throws Throwable {
                return C3455i.this.f5695e.m7643Z();
            }
        });
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: am */
    public String mo7539am() {
        return (String) m7793b("cgrp", new a<String>(null) { // from class: cn.fly.tools.b.i.43
            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo7805a(String str) {
                return C20074a.f73703d;
            }

            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String mo7807b() throws Throwable {
                return C3455i.this.f5695e.m7652aa();
            }
        });
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: an */
    public String mo7540an() {
        return (String) m7793b("cinfo", new a<String>(null) { // from class: cn.fly.tools.b.i.44
            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo7805a(String str) {
                return C20074a.f73703d;
            }

            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String mo7807b() throws Throwable {
                return C3455i.this.f5695e.m7653ab();
            }
        });
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: ap */
    public String mo7542ap() {
        String strMo7541ao = C3449c.m7704a(this.f5694d).m7709d().mo7541ao();
        if (!TextUtils.isEmpty(strMo7541ao)) {
            try {
                return Base64.encodeToString(Data.AES128Encode(Data.MD5(C3479DH.SyncMtd.getManufacturerForFly()), strMo7541ao), 2);
            } catch (Throwable th2) {
                FlyLog.getInstance().m7920d(th2);
            }
        }
        return strMo7541ao;
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: aq */
    public HashMap<String, Object> mo7543aq() {
        return (HashMap) m7793b("alldmt", new a<HashMap<String, Object>>(null) { // from class: cn.fly.tools.b.i.47
            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo7805a(HashMap<String, Object> map) {
                return 86400000L;
            }

            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public HashMap<String, Object> mo7807b() throws Throwable {
                return C3455i.this.f5695e.m7656ae();
            }
        });
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: ar */
    public ApplicationInfo mo7544ar() {
        final boolean zM7898a = C3463c.m7898a("1009", this.f5694d.getPackageName());
        return (ApplicationInfo) m7794b("gtaif", new a<ApplicationInfo>(null) { // from class: cn.fly.tools.b.i.48
            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo7805a(ApplicationInfo applicationInfo) {
                return zM7898a ? 0L : 86400000L;
            }

            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public ApplicationInfo mo7807b() throws Throwable {
                return C3451e.m7745a(C3455i.this.f5694d).m7758d();
            }
        }, m7790a(zM7898a, "gtaif", mo7527aa()));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: as */
    public ArrayList<HashMap<String, Object>> mo7545as() {
        return (ArrayList) m7793b("gtwflok", new a<ArrayList<HashMap<String, Object>>>(null) { // from class: cn.fly.tools.b.i.49
            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo7805a(ArrayList<HashMap<String, Object>> arrayList) {
                return 180000L;
            }

            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public ArrayList<HashMap<String, Object>> mo7807b() throws Throwable {
                Boolean bool;
                if (!C3374e.m6797d() || !C3455i.this.mo7566e(C3386m.m6881a("036fgXfeflfmfkfefnSlh,flfhfkhkhkfkfmMgEfngfhmhfgikfikfjihggieggfjgnhehfheik")) || !C3455i.this.mo7566e(C3386m.m6881a("036fgIfeflfmfkfefnXlhQflfhfkhkhkfkfmAg)fnhfgfgfikgngnfjihggieggfjgnhehfheik"))) {
                    return null;
                }
                LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
                C3455i.this.f5695e.m7650a((BlockingQueue<Boolean>) linkedBlockingQueue);
                C3455i.this.f5695e.m7703z();
                try {
                    bool = (Boolean) linkedBlockingQueue.poll(20000L, TimeUnit.MILLISECONDS);
                } catch (Throwable th2) {
                    FlyLog.getInstance().m7920d(th2);
                    bool = null;
                }
                if (bool == null || !bool.booleanValue()) {
                    return null;
                }
                return C3455i.this.f5695e.m7702y();
            }
        });
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: at */
    public String mo7546at() {
        return (String) m7793b("gtdrd", new a<String>(null) { // from class: cn.fly.tools.b.i.51
            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo7805a(String str) {
                return C20074a.f73703d;
            }

            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String mo7807b() throws Throwable {
                return C3455i.this.f5695e.m7657af();
            }
        });
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: au */
    public long mo7547au() {
        return ((Long) m7793b("gtbdt", new a<Long>(0L) { // from class: cn.fly.tools.b.i.52
            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo7805a(Long l11) {
                return 3600000L;
            }

            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Long mo7807b() throws Throwable {
                return Long.valueOf(C3455i.this.f5695e.m7658ag());
            }
        })).longValue();
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: av */
    public double mo7548av() {
        return ((Double) m7793b("gtscnin", new a<Double>(Double.valueOf(0.0d)) { // from class: cn.fly.tools.b.i.53
            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo7805a(Double d11) {
                return C20074a.f73703d;
            }

            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Double mo7807b() throws Throwable {
                return Double.valueOf(C3455i.this.f5695e.m7659ah());
            }
        })).doubleValue();
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: aw */
    public int mo7549aw() {
        return ((Integer) m7793b("gtscnppi", new a<Integer>(0) { // from class: cn.fly.tools.b.i.54
            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo7805a(Integer num) {
                return C20074a.f73703d;
            }

            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Integer mo7807b() throws Throwable {
                return Integer.valueOf(C3455i.this.f5695e.m7660ai());
            }
        })).intValue();
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: ax */
    public boolean mo7550ax() {
        return ((Boolean) m7793b("ishmos", new a<Boolean>(Boolean.FALSE) { // from class: cn.fly.tools.b.i.55
            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo7805a(Boolean bool) {
                return 3600000L;
            }

            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Boolean mo7807b() throws Throwable {
                return Boolean.valueOf(C3455i.this.f5695e.m7661aj());
            }
        })).booleanValue();
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: ay */
    public String mo7551ay() {
        return (String) m7793b("gthmosv", new a<String>(null) { // from class: cn.fly.tools.b.i.57
            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo7805a(String str) {
                return 3600000L;
            }

            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String mo7807b() throws Throwable {
                return C3455i.this.f5695e.m7662ak();
            }
        });
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: az */
    public String mo7552az() {
        return (String) m7793b("gthmosdtlv", new a<String>(null) { // from class: cn.fly.tools.b.i.58
            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo7805a(String str) {
                return 3600000L;
            }

            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String mo7807b() throws Throwable {
                return C3455i.this.f5695e.m7663al();
            }
        });
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: b */
    public boolean mo7556b() {
        return ((Boolean) m7793b("cx0", new a<Boolean>(Boolean.FALSE) { // from class: cn.fly.tools.b.i.12
            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo7805a(Boolean bool) {
                return (bool == null || !bool.booleanValue()) ? 180000L : 86400000L;
            }

            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Boolean mo7807b() {
                return Boolean.valueOf(C3455i.this.f5695e.m7624G());
            }
        })).booleanValue();
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: c */
    public String mo7559c(boolean z11) {
        return m7795b(z11, true);
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: d */
    public String mo7562d(boolean z11) {
        return m7795b(z11, C3374e.m6802i());
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: e */
    public String mo7564e(boolean z11) {
        return m7797c(z11, true);
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: f */
    public String mo7568f(boolean z11) {
        return m7797c(z11, C3374e.m6802i());
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: g */
    public HashMap<String, Object> mo7570g(boolean z11) {
        return (HashMap) m7794b("crtwfo", new a<HashMap<String, Object>>(null) { // from class: cn.fly.tools.b.i.11
            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo7805a(HashMap<String, Object> map) {
                return 180000L;
            }

            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public HashMap<String, Object> mo7807b() throws Throwable {
                return C3455i.this.f5695e.m7701x();
            }
        }, z11);
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: h */
    public boolean mo7573h() {
        return ((Boolean) m7784a("uee", new a<Boolean>(Boolean.FALSE) { // from class: cn.fly.tools.b.i.67
            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo7805a(Boolean bool) {
                return 180000L;
            }

            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Boolean mo7807b() {
                return Boolean.valueOf(C3455i.this.f5695e.m7626I());
            }
        })).booleanValue();
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: i */
    public String mo7574i(boolean z11) {
        return m7798d(z11, C3374e.m6802i());
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: j */
    public boolean mo7577j(boolean z11) {
        String strM7801m = m7801m(z11);
        return C3386m.m6881a("004Jhifkghfk").equals(strM7801m) || C3386m.m6881a("004ehii").equals(strM7801m);
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: k */
    public String mo7579k(boolean z11) {
        return this.f5695e.m7677b(z11);
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: q */
    public String mo7586q() {
        return (String) m7793b("brd", new a<String>(null) { // from class: cn.fly.tools.b.i.7
            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String mo7807b() throws Throwable {
                return C3455i.this.f5695e.m7639V();
            }
        });
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: s */
    public String mo7588s() {
        return (String) m7793b("dte", new a<String>(null) { // from class: cn.fly.tools.b.i.8
            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo7805a(String str) {
                return C20074a.f73703d;
            }

            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String mo7807b() throws Throwable {
                return C3455i.this.f5695e.m7700v();
            }
        });
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: t */
    public Object mo7589t() {
        return m7793b("gtecloc", new a<Object>(null) { // from class: cn.fly.tools.b.i.9
            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: b */
            public Object mo7807b() throws Throwable {
                return C3455i.this.f5695e.m7667ap();
            }

            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a */
            public long mo7805a(Object obj) {
                return 180000L;
            }
        });
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: u */
    public ArrayList<HashMap<String, Object>> mo7590u() {
        return (ArrayList) m7793b("bsnbcl", new a<ArrayList<HashMap<String, Object>>>(null) { // from class: cn.fly.tools.b.i.10
            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo7805a(ArrayList<HashMap<String, Object>> arrayList) {
                return 180000L;
            }

            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public ArrayList<HashMap<String, Object>> mo7807b() throws Throwable {
                return C3455i.this.f5695e.m7699u();
            }
        });
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: w */
    public int mo7592w() {
        return ((Integer) m7793b("ovit", new a<Integer>(-1) { // from class: cn.fly.tools.b.i.13
            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo7805a(Integer num) {
                return 86400000L;
            }

            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Integer mo7807b() throws Throwable {
                return Integer.valueOf(C3455i.this.f5695e.m7684f());
            }
        })).intValue();
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: y */
    public String mo7594y() {
        return (String) m7793b("ovne", new a<String>(null) { // from class: cn.fly.tools.b.i.14
            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo7805a(String str) {
                return 86400000L;
            }

            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String mo7807b() throws Throwable {
                return C3455i.this.f5695e.m7685g();
            }
        });
    }

    public C3455i(Context context) {
        this.f5694d = context;
        this.f5695e = C3448b.m7596a(context);
        C3522g.m8272a();
        FlyLog.getInstance().m7919d("[DH] nml imp loaded", new Object[0]);
    }

    /* renamed from: c */
    private String m7797c(boolean z11, boolean z12) {
        return (String) m7786a("cne", new a<String>(null) { // from class: cn.fly.tools.b.i.3
            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo7805a(String str) {
                return 600000L;
            }

            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String mo7807b() throws Throwable {
                return C3455i.this.f5695e.m7691m();
            }
        }, z11, z12);
    }

    /* renamed from: d */
    private String m7798d(final boolean z11, boolean z12) {
        if (!z12) {
            FlyLog.getInstance().m7919d("net type W: forb as na=0 probably", new Object[0]);
        }
        String str = (String) m7786a("nte", new a<String>(null) { // from class: cn.fly.tools.b.i.26
            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo7805a(String str2) {
                return 180000L;
            }

            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String mo7807b() throws Throwable {
                return C3455i.this.f5695e.m7646a(z11);
            }
        }, z11, z12);
        return (str != null || z12) ? str : "forbid";
    }

    /* renamed from: g */
    private long m7799g(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        ApplicationInfo applicationInfoMo7509a = mo7509a(true, str, 0);
        String str2 = applicationInfoMo7509a != null ? applicationInfoMo7509a.sourceDir : null;
        if (TextUtils.isEmpty(str2)) {
            return 0L;
        }
        return new File(str2).lastModified();
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: N */
    public int mo7495N() {
        return m7802n(C3374e.m6802i());
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: U */
    public String mo7502U() {
        return m7803o(C3374e.m6802i());
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: ag */
    public boolean mo7533ag() {
        return C3318aa.m6374a();
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: ao */
    public String mo7541ao() {
        if (CSCenter.getInstance().isOaidEnable()) {
            String str = null;
            if (!C3374e.m6793a()) {
                return null;
            }
            return (String) m7793b("odmt", new a<String>(str) { // from class: cn.fly.tools.b.i.46
                @Override // cn.fly.tools.p086b.C3455i.a
                /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public long mo7805a(String str2) {
                    if (TextUtils.isEmpty(str2)) {
                        return -1L;
                    }
                    return C20074a.f73703d;
                }

                @Override // cn.fly.tools.p086b.C3455i.a
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public String mo7807b() throws Throwable {
                    return C3455i.this.f5695e.m7654ac();
                }
            });
        }
        return CSCenter.getInstance().getOaid();
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: b */
    public String mo7555b(boolean z11) {
        HashMap<String, Object> mapMo7570g = mo7570g(z11);
        if (mapMo7570g != null) {
            return (String) mapMo7570g.get("bsmt");
        }
        return null;
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: e */
    public boolean mo7566e(String str) {
        try {
            return this.f5695e.m7681d(str);
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
            return false;
        }
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: f */
    public long mo7567f(final String str) {
        return ((Long) m7793b("gtlstact-" + str, new a<Long>(-1L) { // from class: cn.fly.tools.b.i.68
            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo7805a(Long l11) {
                return C20074a.f73703d;
            }

            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Long mo7807b() throws Throwable {
                return Long.valueOf(FileUtils.getLATime(str));
            }
        })).longValue();
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: h */
    public String mo7572h(boolean z11) {
        return m7798d(z11, true);
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: r */
    public String mo7587r() {
        if (CSCenter.getInstance().isManufacturerAvailable()) {
            return mo7586q();
        }
        String strM8280a = C3522g.m8272a().m8280a("brd");
        if (TextUtils.isEmpty(strM8280a)) {
            strM8280a = CSCenter.getInstance().getBrand();
        }
        if (TextUtils.isEmpty(strM8280a)) {
            return "";
        }
        return strM8280a;
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: x */
    public int mo7593x() {
        if (CSCenter.getInstance().isSystemInfoAvailable()) {
            return mo7592w();
        }
        int iM8276a = C3522g.m8272a().m8276a("ovit", 0);
        if (iM8276a < 1 && (iM8276a = CSCenter.getInstance().getSystemVersionCode()) < 1) {
            return 0;
        }
        return iM8276a;
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: z */
    public String mo7595z() {
        if (CSCenter.getInstance().isSystemInfoAvailable()) {
            return mo7594y();
        }
        String strM8308b = C3522g.m8272a().m8308b("ovne", "");
        if (TextUtils.isEmpty(strM8308b)) {
            strM8308b = CSCenter.getInstance().getSystemVersionName();
        }
        if (TextUtils.isEmpty(strM8308b)) {
            return "";
        }
        return strM8308b;
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: a */
    public boolean mo7517a() {
        return ((Boolean) m7793b("ird", new a<Boolean>(Boolean.FALSE) { // from class: cn.fly.tools.b.i.1
            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo7805a(Boolean bool) {
                return (bool == null || !bool.booleanValue()) ? 180000L : 86400000L;
            }

            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Boolean mo7807b() {
                return Boolean.valueOf(C3455i.this.f5695e.m7651a());
            }
        })).booleanValue();
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: c */
    public String mo7558c(String str) {
        return this.f5695e.m7676b(str);
    }

    /* renamed from: b */
    private String m7795b(boolean z11, boolean z12) {
        return (String) m7786a("car", new a<String>(null) { // from class: cn.fly.tools.b.i.2
            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo7805a(String str) {
                return 600000L;
            }

            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String mo7807b() throws Throwable {
                return C3455i.this.f5695e.m7690l();
            }
        }, z11, z12);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c */
    private <T> T m7796c(String str, a<T> aVar) throws FlyPersistence.NoValidDataException {
        Type typeM7787a = m7787a((a) aVar);
        int iM7778a = m7778a(typeM7787a);
        try {
            if (iM7778a == 1) {
                return (T) C3522g.m8272a().m8304a(str, (Class) ((GenericArrayType) typeM7787a).getGenericComponentType(), (Parcelable[]) aVar.f5785g);
            }
            if (iM7778a == 2 || iM7778a == 4) {
                return (T) C3522g.m8272a().m8306b(str, aVar.f5785g);
            }
            if (iM7778a == 3) {
                ParameterizedType parameterizedType = (ParameterizedType) typeM7787a;
                Class cls = (Class) parameterizedType.getRawType();
                Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
                Type type = actualTypeArguments[0];
                if (actualTypeArguments.length == 2) {
                    type = actualTypeArguments[1];
                }
                if (type instanceof Class) {
                    Class cls2 = (Class) type;
                    if (Parcelable.class.isAssignableFrom(cls2)) {
                        if (cls != List.class && cls != LinkedList.class && cls != ArrayList.class) {
                            if (cls == Map.class || cls == HashMap.class || cls == TreeMap.class || cls == Hashtable.class) {
                                return (T) C3522g.m8272a().m8309b(str, cls2);
                            }
                        }
                        return (T) C3522g.m8272a().m8311c(str, cls2);
                    }
                }
            } else if (iM7778a == 9) {
                Class<T> cls3 = (Class) typeM7787a;
                if (cls3 != null) {
                    if (cls3 == Integer.class) {
                        return (T) Integer.valueOf(C3522g.m8272a().m8305b(str, ((Integer) aVar.f5785g).intValue()));
                    }
                    if (cls3 == Long.class) {
                        return (T) Long.valueOf(C3522g.m8272a().m8277a(str, ((Long) aVar.f5785g).longValue()));
                    }
                    if (cls3 == Double.class) {
                        return (T) Double.valueOf(C3522g.m8272a().m8275a(str, ((Double) aVar.f5785g).doubleValue()));
                    }
                    if (cls3 == Boolean.class) {
                        return (T) Boolean.valueOf(C3522g.m8272a().m8303a(str, ((Boolean) aVar.f5785g).booleanValue()));
                    }
                    if (cls3 == String.class) {
                        return (T) C3522g.m8272a().m8310c(str, (String) aVar.f5785g);
                    }
                    if (Parcelable.class.isAssignableFrom(cls3)) {
                        return (T) C3522g.m8272a().m8279a(str, (Class<Class<T>>) cls3, (Class<T>) aVar.f5785g);
                    }
                    return (T) C3522g.m8272a().m8306b(str, aVar.f5785g);
                }
            } else {
                return (T) C3522g.m8272a().m8306b(str, aVar.f5785g);
            }
            return null;
        } catch (FlyPersistence.NoValidDataException e11) {
            throw e11;
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
            return null;
        }
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: a */
    public String mo7513a(boolean z11) {
        HashMap<String, Object> mapMo7570g = mo7570g(z11);
        if (mapMo7570g != null) {
            return (String) mapMo7570g.get("ssmt");
        }
        return null;
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: b */
    public boolean mo7557b(String str) {
        return this.f5695e.m7683e(str);
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: d */
    public String mo7561d(String str) {
        return this.f5695e.m7679c(str);
    }

    /* renamed from: n */
    private int m7802n(boolean z11) {
        return ((Integer) m7786a("dtnttp", (a) new a<Integer>(-1) { // from class: cn.fly.tools.b.i.27
            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo7805a(Integer num) {
                return 180000L;
            }

            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Integer mo7807b() throws Throwable {
                return Integer.valueOf(C3455i.this.f5695e.m7638U());
            }
        }, false, z11)).intValue();
    }

    /* renamed from: p */
    private ArrayList<HashMap<String, String>> m7804p(boolean z11) {
        ArrayList<HashMap<String, String>> arrayList;
        synchronized ("gal") {
            arrayList = (ArrayList) m7794b("gal", new a<ArrayList<HashMap<String, String>>>(null) { // from class: cn.fly.tools.b.i.33
                @Override // cn.fly.tools.p086b.C3455i.a
                /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public long mo7805a(ArrayList<HashMap<String, String>> arrayList2) {
                    Calendar calendar = Calendar.getInstance();
                    long jM7780a = C3455i.this.m7780a(calendar) - calendar.getTimeInMillis();
                    if (jM7780a > 0) {
                        return jM7780a;
                    }
                    return 86400000L;
                }

                @Override // cn.fly.tools.p086b.C3455i.a
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public ArrayList<HashMap<String, String>> mo7807b() throws Throwable {
                    return C3455i.this.f5695e.m7696r();
                }
            }, z11);
        }
        return arrayList;
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: a */
    public ArrayList<HashMap<String, String>> mo7514a(boolean z11, boolean z12) {
        synchronized ("giafce") {
            try {
                ArrayList<HashMap<String, String>> arrayListM7804p = m7804p(z12);
                if (z11) {
                    return this.f5695e.m7647a(arrayListM7804p, 0);
                }
                return this.f5695e.m7647a(arrayListM7804p, 1);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: b */
    public ResolveInfo mo7553b(Intent intent, int i11) {
        return C3451e.m7745a(this.f5694d).m7755b(intent, i11);
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: l */
    public String mo7581l(boolean z11) {
        return (String) m7794b("gtdm", new a<String>(null) { // from class: cn.fly.tools.b.i.66
            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo7805a(String str) {
                return C20074a.f73703d;
            }

            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String mo7807b() throws Throwable {
                return C3319ab.m6391a().m6412g();
            }
        }, z11);
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: b */
    public Object mo7554b(boolean z11, int i11, String str, int i12) {
        return m7792b(z11, i11, str, i12, false);
    }

    /* renamed from: b */
    private PackageInfo m7792b(boolean z11, int i11, String str, int i12, boolean z12) {
        if (str.equals(C3479DH.SyncMtd.getPackageName())) {
            int i13 = (i12 == 0 || i12 == 1 || i12 == 128 || i12 == 64) ? 193 : i12;
            PackageInfo packageInfoM7782a = m7782a(z11, i11, str, i13, z12);
            return (packageInfoM7782a == null && i13 == 193) ? m7782a(z11, i11, str, i12, z12) : packageInfoM7782a;
        }
        return m7782a(z11, i11, str, i12, z12);
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: a */
    public Location mo7511a(int i11, int i12, boolean z11) {
        List listMo7515a = mo7515a(i11, i12, z11, false);
        if (listMo7515a == null || listMo7515a.isEmpty()) {
            return null;
        }
        return (Location) listMo7515a.get(listMo7515a.size() - 1);
    }

    /* renamed from: b */
    private <T> T m7793b(String str, a<T> aVar) {
        return (T) m7794b(str, aVar, false);
    }

    /* renamed from: b */
    private <T> T m7794b(String str, a<T> aVar, boolean z11) {
        return (T) m7786a(str, (a) aVar, z11, true);
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: a */
    public String mo7512a(String str) {
        return this.f5695e.m7645a(str);
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: a */
    public List<ResolveInfo> mo7516a(Intent intent, int i11) {
        return C3451e.m7745a(this.f5694d).m7752a(intent, i11);
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: a */
    public PackageInfo mo7510a(boolean z11, int i11, String str, int i12) {
        return m7792b(z11, i11, str, i12, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0066  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private PackageInfo m7782a(boolean z11, final int i11, final String str, final int i12, final boolean z12) {
        boolean z13;
        final boolean zM7898a = C3463c.m7898a("1009", str);
        String str2 = "gpi-" + i11 + Constants.ACCEPT_TIME_SEPARATOR_SERVER + str + Constants.ACCEPT_TIME_SEPARATOR_SERVER + i12 + Constants.ACCEPT_TIME_SEPARATOR_SERVER + z12;
        a<PackageInfo> aVar = new a<PackageInfo>(null) { // from class: cn.fly.tools.b.i.41
            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo7805a(PackageInfo packageInfo) {
                if (zM7898a) {
                    return i11;
                }
                return 86400000L;
            }

            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public PackageInfo mo7807b() throws Throwable {
                return (PackageInfo) C3451e.m7745a(C3455i.this.f5694d).m7747a(str, i12, z12);
            }
        };
        if (!z11) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("gpi-");
            sb2.append(i11);
            sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            sb2.append(str);
            sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            sb2.append(i12);
            sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            sb2.append(z12);
            z13 = m7790a(zM7898a, sb2.toString(), str);
        }
        return (PackageInfo) m7794b(str2, aVar, z13);
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: a */
    public ApplicationInfo mo7508a(String str, int i11) {
        return mo7509a(false, str, i11);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x004b  */
    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ApplicationInfo mo7509a(boolean z11, final String str, final int i11) {
        boolean z12;
        final boolean zM7898a = C3463c.m7898a("1009", str);
        String str2 = "gtaiffce-" + str + Constants.ACCEPT_TIME_SEPARATOR_SERVER + i11;
        a<ApplicationInfo> aVar = new a<ApplicationInfo>(null) { // from class: cn.fly.tools.b.i.50
            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo7805a(ApplicationInfo applicationInfo) {
                return zM7898a ? 0L : 86400000L;
            }

            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public ApplicationInfo mo7807b() throws Throwable {
                return C3451e.m7745a(C3455i.this.f5694d).m7746a(str, i11);
            }
        };
        if (!z11) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("gtaiffce-");
            sb2.append(str);
            sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            sb2.append(i11);
            z12 = m7790a(zM7898a, sb2.toString(), str);
        }
        return (ApplicationInfo) m7794b(str2, aVar, z12);
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: a */
    public List mo7515a(final int i11, final int i12, final boolean z11, final boolean z12) {
        return (List) m7794b("gtelcmefce-" + i11 + Constants.ACCEPT_TIME_SEPARATOR_SERVER + i12 + Constants.ACCEPT_TIME_SEPARATOR_SERVER + z11, new a<List<Location>>(null) { // from class: cn.fly.tools.b.i.64
            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo7805a(List<Location> list) {
                return 180000L;
            }

            @Override // cn.fly.tools.p086b.C3455i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public List<Location> mo7807b() throws Throwable {
                return C3455i.this.f5695e.m7649a(i11, i12, z11, z12);
            }
        }, z12);
    }

    /* renamed from: a */
    private boolean m7789a(Object obj) {
        if (obj == null) {
            return true;
        }
        if (obj instanceof Integer) {
            return ((Integer) obj).intValue() == -1;
        }
        if (obj instanceof Long) {
            return ((Long) obj).longValue() == -1;
        }
        if (obj instanceof Map) {
            return ((Map) obj).isEmpty();
        }
        if (obj instanceof Collection) {
            return ((Collection) obj).isEmpty();
        }
        return false;
    }

    /* renamed from: a */
    private <T> T m7784a(String str, a<T> aVar) {
        return (T) m7785a(str, (a) aVar, false);
    }

    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0039: MOVE (r1 I:??[OBJECT, ARRAY]) = (r3 I:??[OBJECT, ARRAY]), block:B:15:0x0039 */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:64:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private <T> T m7785a(String str, a<T> aVar, boolean z11) {
        T tMo7807b;
        T t11;
        Object obj;
        T tMo7807b2 = null;
        String strM6881a = null;
        try {
        } catch (Throwable th2) {
            th = th2;
        }
        if (str == null) {
            m7800h("M|A, key: " + str);
            tMo7807b = aVar.mo7807b();
        } else {
            Integer num = this.f5692b.get(str);
            try {
                if (num != null) {
                    obj = this.f5691a.get(str);
                    if (obj == null && !z11) {
                        return aVar.f5785g;
                    }
                } else {
                    obj = null;
                }
                Long l11 = this.f5693c.get(str);
                boolean z12 = false;
                boolean z13 = l11 != null && System.currentTimeMillis() >= l11.longValue();
                if (!z13 && m7789a(obj) && !this.f5696f.contains(str)) {
                    z12 = true;
                }
                if (!z11 && obj != null && !z13 && !z12) {
                    m7800h("M|C, key: " + str);
                    tMo7807b = (T) obj;
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append("M|A, key: ");
                sb2.append(str);
                sb2.append("|");
                if (z11) {
                    strM6881a = "FC";
                } else if (obj == null || z13) {
                    strM6881a = "NVC";
                } else if (z12) {
                    strM6881a = C3386m.m6881a("0020giil");
                }
                sb2.append(strM6881a);
                m7800h(sb2.toString());
                tMo7807b2 = aVar.mo7807b();
                this.f5696f.add(str);
                if (tMo7807b2 != null) {
                    this.f5691a.put(str, tMo7807b2);
                    if (aVar.mo7805a(tMo7807b2) > 0) {
                        this.f5693c.put(str, Long.valueOf(System.currentTimeMillis() + aVar.mo7805a(tMo7807b2)));
                    }
                }
                if (num == null) {
                    this.f5692b.put(str, 1);
                } else {
                    this.f5692b.put(str, Integer.valueOf(num.intValue() + 1));
                }
            } catch (Throwable th3) {
                th = th3;
                tMo7807b2 = t11;
                if (th instanceof PackageManager.NameNotFoundException) {
                    FlyLog.getInstance().m7935w("Exception: " + th.getClass().getName() + ": " + th.getMessage());
                } else {
                    FlyLog.getInstance().m7936w(th);
                }
                tMo7807b = tMo7807b2;
                if (tMo7807b != null) {
                }
            }
            tMo7807b = tMo7807b2;
        }
        return tMo7807b != null ? aVar.f5785g : tMo7807b;
    }

    /* JADX WARN: Removed duplicated region for block: B:112:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0063 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0182  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private <T> T m7786a(String str, a<T> aVar, boolean z11, boolean z12) throws Throwable {
        a<T> aVar2;
        Throwable th2;
        T tMo7807b;
        Throwable th3;
        boolean z13;
        T tMo7807b2;
        long jMo7805a;
        T t11 = null;
        String strM6881a = null;
        t11 = null;
        try {
        } catch (Throwable th4) {
            aVar2 = aVar;
            th2 = th4;
        }
        if (TextUtils.isEmpty(str)) {
            try {
                m7800h("F|A, key: " + str);
                tMo7807b = aVar.mo7807b();
                aVar2 = aVar;
            } catch (Throwable th5) {
                th3 = th5;
                aVar2 = aVar;
                th2 = th3;
                if (th2 instanceof InvocationTargetException) {
                }
                tMo7807b = t11;
                if (tMo7807b != null) {
                }
            }
            return tMo7807b != null ? aVar2.f5785g : tMo7807b;
        }
        boolean z14 = false;
        if (z11) {
            tMo7807b = null;
        } else {
            z13 = true;
            try {
                tMo7807b = (T) m7796c(str, aVar);
                try {
                } catch (FlyPersistence.NoValidDataException unused) {
                    z13 = false;
                    z14 = true;
                    if (!z11) {
                    }
                    if (tMo7807b != null) {
                    }
                } catch (Throwable th6) {
                    th = th6;
                    try {
                        FlyLog.getInstance().m7920d(th);
                        z13 = false;
                        if (!z11) {
                        }
                    } catch (Throwable th7) {
                        th3 = th7;
                        aVar2 = aVar;
                        t11 = tMo7807b;
                        th2 = th3;
                        if (th2 instanceof InvocationTargetException) {
                        }
                        tMo7807b = t11;
                        if (tMo7807b != null) {
                        }
                    }
                    if (tMo7807b != null) {
                    }
                }
            } catch (FlyPersistence.NoValidDataException unused2) {
                tMo7807b = null;
            } catch (Throwable th8) {
                th = th8;
                tMo7807b = null;
            }
            if (m7789a(tMo7807b)) {
                if (this.f5696f.contains(str)) {
                }
                if ((!z11 || z14 || z13) && z12) {
                    try {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("F|A, key: ");
                        sb2.append(str);
                        sb2.append("|");
                        if (z11) {
                            strM6881a = "FC";
                        } else if (z14) {
                            strM6881a = "NVC";
                        } else if (z13) {
                            strM6881a = C3386m.m6881a("002Pgiil");
                        }
                        sb2.append(strM6881a);
                        m7800h(sb2.toString());
                        tMo7807b2 = aVar.mo7807b();
                        try {
                            this.f5696f.add(str);
                            jMo7805a = aVar.mo7805a(tMo7807b2);
                            long jCurrentTimeMillis = 0;
                            if (jMo7805a >= 0) {
                                if (jMo7805a > 0) {
                                    try {
                                        jCurrentTimeMillis = System.currentTimeMillis() + jMo7805a;
                                    } catch (Throwable th9) {
                                        th3 = th9;
                                        aVar2 = aVar;
                                        t11 = tMo7807b2;
                                        th2 = th3;
                                        if (th2 instanceof InvocationTargetException) {
                                        }
                                        tMo7807b = t11;
                                        if (tMo7807b != null) {
                                        }
                                    }
                                }
                                aVar2 = aVar;
                                try {
                                    m7788a(str, (String) tMo7807b2, jCurrentTimeMillis, (a<String>) aVar2);
                                } catch (Throwable th10) {
                                    th = th10;
                                    th2 = th;
                                    t11 = tMo7807b2;
                                    if (th2 instanceof InvocationTargetException) {
                                    }
                                    tMo7807b = t11;
                                    if (tMo7807b != null) {
                                    }
                                }
                            } else {
                                aVar2 = aVar;
                            }
                            tMo7807b = tMo7807b2;
                        } catch (Throwable th11) {
                            th = th11;
                            aVar2 = aVar;
                        }
                    } catch (Throwable th12) {
                        th = th12;
                        aVar2 = aVar;
                        th2 = th;
                        t11 = tMo7807b;
                        if (th2 instanceof InvocationTargetException) {
                        }
                        tMo7807b = t11;
                        if (tMo7807b != null) {
                        }
                    }
                } else {
                    aVar2 = aVar;
                    try {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append("F|C, key: ");
                        sb3.append(str);
                        sb3.append("|");
                        sb3.append(z12 ? "AA" : "OC");
                        m7800h(sb3.toString());
                    } catch (Throwable th13) {
                        th = th13;
                        th2 = th;
                        t11 = tMo7807b;
                        if (th2 instanceof InvocationTargetException) {
                        }
                        tMo7807b = t11;
                        if (tMo7807b != null) {
                        }
                    }
                }
            }
            if (tMo7807b != null) {
            }
        }
        z13 = false;
        if (!z11) {
            StringBuilder sb22 = new StringBuilder();
            sb22.append("F|A, key: ");
            sb22.append(str);
            sb22.append("|");
            if (z11) {
            }
            sb22.append(strM6881a);
            m7800h(sb22.toString());
            tMo7807b2 = aVar.mo7807b();
            this.f5696f.add(str);
            jMo7805a = aVar.mo7805a(tMo7807b2);
            long jCurrentTimeMillis2 = 0;
            if (jMo7805a >= 0) {
            }
            tMo7807b = tMo7807b2;
        } else {
            StringBuilder sb222 = new StringBuilder();
            sb222.append("F|A, key: ");
            sb222.append(str);
            sb222.append("|");
            if (z11) {
            }
            sb222.append(strM6881a);
            m7800h(sb222.toString());
            tMo7807b2 = aVar.mo7807b();
            this.f5696f.add(str);
            jMo7805a = aVar.mo7805a(tMo7807b2);
            long jCurrentTimeMillis22 = 0;
            if (jMo7805a >= 0) {
            }
            tMo7807b = tMo7807b2;
        }
        if (tMo7807b != null) {
        }
        if (th2 instanceof InvocationTargetException) {
            String name = th2.getClass().getName();
            String message = th2.getMessage();
            Throwable cause = th2.getCause();
            if (cause != null) {
                name = cause.getClass().getName();
                message = cause.getMessage();
            }
            FlyLog.getInstance().m7935w("Exception: " + name + ": " + message);
        } else if (th2 instanceof PackageManager.NameNotFoundException) {
            FlyLog.getInstance().m7935w("Exception: " + th2.getClass().getName() + ": " + th2.getMessage());
        } else {
            FlyLog.getInstance().m7936w(th2);
        }
        tMo7807b = t11;
        if (tMo7807b != null) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    private <T> void m7788a(String str, T t11, long j11, a<T> aVar) {
        try {
            Type typeM7787a = m7787a((a) aVar);
            int iM7778a = m7778a(typeM7787a);
            if (iM7778a == 1) {
                C3522g.m8272a().m8302a(str, (Parcelable[]) t11, j11);
                return;
            }
            if (iM7778a != 2 && iM7778a != 4) {
                if (iM7778a == 3) {
                    Class cls = (Class) ((ParameterizedType) typeM7787a).getRawType();
                    if (cls != List.class && cls != LinkedList.class && cls != ArrayList.class) {
                        if (cls == Map.class || cls == HashMap.class || cls == TreeMap.class || cls == Hashtable.class) {
                            C3522g.m8272a().m8300a(str, (Map) t11, j11);
                            return;
                        }
                        return;
                    }
                    C3522g.m8272a().m8298a(str, (List) t11, j11);
                    return;
                }
                if (iM7778a == 9) {
                    Class cls2 = (Class) typeM7787a;
                    if (cls2 != null) {
                        if (cls2 == Integer.class) {
                            C3522g.m8272a().m8290a(str, (Integer) t11, j11);
                            return;
                        }
                        if (cls2 == Long.class) {
                            C3522g.m8272a().m8292a(str, (Long) t11, j11);
                            return;
                        }
                        if (cls2 == Double.class) {
                            C3522g.m8272a().m8288a(str, (Double) t11, j11);
                            return;
                        }
                        if (cls2 == Boolean.class) {
                            C3522g.m8272a().m8286a(str, (Boolean) t11, j11);
                            return;
                        }
                        if (cls2 == String.class) {
                            C3522g.m8272a().m8296a(str, (String) t11, j11);
                            return;
                        } else if (Parcelable.class.isAssignableFrom(cls2)) {
                            C3522g.m8272a().m8284a(str, (Parcelable) t11, j11);
                            return;
                        } else {
                            C3522g.m8272a().m8294a(str, t11, j11);
                            return;
                        }
                    }
                    return;
                }
                C3522g.m8272a().m8294a(str, t11, j11);
                return;
            }
            C3522g.m8272a().m8294a(str, t11, j11);
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
        }
    }

    /* renamed from: a */
    private <T> Type m7787a(a<T> aVar) {
        try {
            return ((ParameterizedType) aVar.getClass().getGenericSuperclass()).getActualTypeArguments()[0];
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
            return null;
        }
    }

    /* renamed from: a */
    private int m7778a(Type type) {
        if (type instanceof GenericArrayType) {
            return Parcelable.class.isAssignableFrom((Class) ((GenericArrayType) type).getGenericComponentType()) ? 1 : 2;
        }
        if (!(type instanceof ParameterizedType)) {
            return 9;
        }
        try {
            ParameterizedType parameterizedType = (ParameterizedType) type;
            Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
            Type type2 = actualTypeArguments[0];
            if (actualTypeArguments.length == 2) {
                type2 = actualTypeArguments[1];
            }
            if (type2 instanceof ParameterizedType) {
                ParameterizedType parameterizedType2 = (ParameterizedType) type2;
                Type[] actualTypeArguments2 = parameterizedType2.getActualTypeArguments();
                Type type3 = actualTypeArguments2[0];
                if (actualTypeArguments2.length == 2) {
                    Type type4 = actualTypeArguments2[1];
                }
                return 4;
            }
            if (type2 instanceof Class) {
                return Parcelable.class.isAssignableFrom((Class) type2) ? 3 : 4;
            }
            return -1;
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
            return -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public long m7780a(Calendar calendar) {
        calendar.add(5, 1);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return calendar.getTimeInMillis();
    }

    /* renamed from: a */
    private boolean m7790a(boolean z11, String str, String str2) {
        String str3 = "sdir_able_" + (TextUtils.equals(str2, C3479DH.SyncMtd.getPackageName()) ? 1 : 0);
        if (C3522g.m8272a().m8276a(str3, -1) != z11) {
            C3522g.m8272a().m8289a(str3, Integer.valueOf(z11 ? 1 : 0));
            if (!z11) {
                return true;
            }
        }
        if (!z11 || TextUtils.isEmpty(str2)) {
            return false;
        }
        String str4 = "key_almdf-" + str + Constants.ACCEPT_TIME_SEPARATOR_SERVER + str2;
        long jM8313d = C3522g.m8272a().m8313d(str4);
        long jM7799g = m7799g(str2);
        if (jM7799g == jM8313d) {
            return false;
        }
        C3522g.m8272a().m8291a(str4, Long.valueOf(jM7799g));
        return true;
    }
}
