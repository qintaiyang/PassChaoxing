package cn.fly.tools.p053b;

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
import cn.fly.commons.C2802aa;
import cn.fly.commons.C2803ab;
import cn.fly.commons.C2858e;
import cn.fly.commons.C2870m;
import cn.fly.commons.CSCenter;
import cn.fly.tools.C2947c;
import cn.fly.tools.FlyLog;
import cn.fly.tools.utils.C2963DH;
import cn.fly.tools.utils.C3006g;
import cn.fly.tools.utils.Data;
import cn.fly.tools.utils.FileUtils;
import cn.fly.tools.utils.FlyPersistence;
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
import p179d1.InterfaceC5687r;

/* renamed from: cn.fly.tools.b.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C2939i implements InterfaceC2931a {

    /* renamed from: d */
    private Context f3987d;

    /* renamed from: e */
    private C2932b f3988e;

    /* renamed from: f */
    private volatile Set<String> f3989f = new HashSet();

    /* renamed from: a */
    private ConcurrentHashMap<String, Object> f3984a = new ConcurrentHashMap<>();

    /* renamed from: b */
    private ConcurrentHashMap<String, Integer> f3985b = new ConcurrentHashMap<>();

    /* renamed from: c */
    private ConcurrentHashMap<String, Long> f3986c = new ConcurrentHashMap<>();

    /* renamed from: cn.fly.tools.b.i$a */
    public static abstract class a<T> {

        /* renamed from: g */
        public T f4078g;

        /* renamed from: b */
        public abstract T mo4516b() throws Throwable;

        /* renamed from: a */
        public long mo4514a(T t9) {
            return 0L;
        }

        public a(T t9) {
            this.f4078g = t9;
        }
    }

    /* renamed from: h */
    private void m4509h(String str) {
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: K */
    public String mo4201K() {
        return m4510m(false);
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: L */
    public String mo4202L() {
        String lowerCase = mo4283i(false).toLowerCase();
        return (TextUtils.isEmpty(lowerCase) || C2870m.m3590a("004gRfm+gh").equals(lowerCase)) ? C2870m.m3590a("004g'fm@gh") : lowerCase.startsWith(C2870m.m3590a("004-hifkghfk")) ? C2870m.m3590a("004-hifkghfk") : lowerCase.startsWith(C2870m.m3590a("002Bjkgl")) ? C2870m.m3590a("002%jkgl") : lowerCase.startsWith(C2870m.m3590a("002=jngl")) ? C2870m.m3590a("002$jngl") : lowerCase.startsWith(C2870m.m3590a("002Xlhgl")) ? C2870m.m3590a("002Rlhgl") : lowerCase.startsWith(C2870m.m3590a("002Ljggl")) ? C2870m.m3590a("002Ijggl") : lowerCase.startsWith(C2870m.m3590a("0096hhIi_fi>hk4fmfm1kj")) ? C2870m.m3590a("009ChhXi4fi-hkPfmfm!kj") : lowerCase;
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: M */
    public int mo4203M() {
        return m4511n(true);
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: T */
    public String mo4210T() {
        return m4512o(true);
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: V */
    public ArrayList<HashMap<String, String>> mo4212V() {
        return m4513p(false);
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: c */
    public boolean mo4269c() {
        return ((Boolean) m4502b("pd0", new a<Boolean>(Boolean.FALSE) { // from class: cn.fly.tools.b.i.23
            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo4514a(Boolean bool) {
                return 604800000L;
            }

            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Boolean mo4516b() {
                return Boolean.valueOf(C2939i.this.f3988e.m4334H());
            }
        })).booleanValue();
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: d */
    public boolean mo4272d() {
        return ((Boolean) m4493a("dee", new a<Boolean>(Boolean.FALSE) { // from class: cn.fly.tools.b.i.34
            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Boolean mo4516b() {
                return Boolean.valueOf(C2939i.this.f3988e.m4339M());
            }
        })).booleanValue();
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: e */
    public boolean mo4274e() {
        return this.f3988e.m4338L();
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: f */
    public boolean mo4278f() {
        return ((Boolean) m4493a("ua0", new a<Boolean>(Boolean.FALSE) { // from class: cn.fly.tools.b.i.45
            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo4514a(Boolean bool) {
                return 180000L;
            }

            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Boolean mo4516b() {
                return Boolean.valueOf(C2939i.this.f3988e.m4337K());
            }
        })).booleanValue();
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: g */
    public boolean mo4280g() {
        return ((Boolean) m4493a("dee1", new a<Boolean>(Boolean.FALSE) { // from class: cn.fly.tools.b.i.56
            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo4514a(Boolean bool) {
                return 180000L;
            }

            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Boolean mo4516b() {
                return Boolean.valueOf(C2939i.this.f3988e.m4336J());
            }
        })).booleanValue();
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: i */
    public boolean mo4284i() {
        return ((Boolean) m4493a("wpy", new a<Boolean>(Boolean.FALSE) { // from class: cn.fly.tools.b.i.72
            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo4514a(Boolean bool) {
                return 180000L;
            }

            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Boolean mo4516b() {
                return Boolean.valueOf(C2939i.this.f3988e.m4340N());
            }
        })).booleanValue();
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: j */
    public String mo4285j() {
        return (String) m4502b("agi", new a<String>(null) { // from class: cn.fly.tools.b.i.73
            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo4514a(String str) {
                return 86400000L;
            }

            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String mo4516b() throws Throwable {
                return C2939i.this.f3988e.m4407t();
            }
        });
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: k */
    public String mo4287k() {
        return (String) m4502b("mvn", new a<String>(null) { // from class: cn.fly.tools.b.i.4
            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo4514a(String str) {
                return 604800000L;
            }

            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String mo4516b() throws Throwable {
                return C2939i.this.f3988e.m4332F();
            }
        });
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: l */
    public String mo4289l() {
        if (CSCenter.getInstance().isSystemInfoAvailable()) {
            return mo4287k();
        }
        String strM5017b = C3006g.m4981a().m5017b("mvn", "");
        if (TextUtils.isEmpty(strM5017b)) {
            strM5017b = CSCenter.getInstance().getROMVersion();
        }
        return TextUtils.isEmpty(strM5017b) ? "" : strM5017b;
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: m */
    public String mo4291m() {
        return (String) m4502b("mol", new a<String>(null) { // from class: cn.fly.tools.b.i.5
            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String mo4516b() throws Throwable {
                return C2939i.this.f3988e.m4384b();
            }
        });
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: n */
    public String mo4292n() {
        if (CSCenter.getInstance().isModelAvailable()) {
            return mo4291m();
        }
        String strM5017b = C3006g.m4981a().m5017b("mol", "");
        if (TextUtils.isEmpty(strM5017b)) {
            strM5017b = CSCenter.getInstance().getModel();
        }
        return TextUtils.isEmpty(strM5017b) ? "" : strM5017b;
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: o */
    public String mo4293o() {
        return (String) m4502b("mar", new a<String>(null) { // from class: cn.fly.tools.b.i.6
            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String mo4516b() throws Throwable {
                return C2939i.this.f3988e.m4387c();
            }
        });
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: p */
    public String mo4294p() {
        if (CSCenter.getInstance().isManufacturerAvailable()) {
            return mo4293o();
        }
        String strM5017b = C3006g.m4981a().m5017b("mar", "");
        if (TextUtils.isEmpty(strM5017b)) {
            strM5017b = CSCenter.getInstance().getManufacturer();
        }
        return TextUtils.isEmpty(strM5017b) ? "" : strM5017b;
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: v */
    public HashMap<String, Object> mo4300v() {
        return mo4279g(false);
    }

    /* renamed from: m */
    private String m4510m(boolean z9) {
        String lowerCase = mo4283i(z9).toLowerCase();
        return (TextUtils.isEmpty(lowerCase) || C2870m.m3590a("004gZfm8gh").equals(lowerCase)) ? C2870m.m3590a("004gSfm)gh") : (lowerCase.startsWith(C2870m.m3590a("002Gjkgl")) || lowerCase.startsWith(C2870m.m3590a("002Fjngl")) || lowerCase.startsWith(C2870m.m3590a("002Blhgl")) || lowerCase.startsWith(C2870m.m3590a("002Njggl"))) ? C2870m.m3590a("004ehii") : (lowerCase.startsWith(C2870m.m3590a("004.hifkghfk")) || "forbid".equals(lowerCase)) ? C2870m.m3590a("004Phifkghfk") : C2870m.m3590a("005'fmTkjh<fl");
    }

    /* renamed from: o */
    private String m4512o(boolean z9) {
        if (!CSCenter.getInstance().isIpAddressEnable()) {
            return CSCenter.getInstance().getIpAddress();
        }
        if (!z9) {
            return "0.0.0.0";
        }
        try {
            Enumeration<NetworkInterface> enumerationM4459a = C2935e.m4454a(this.f3987d).m4459a();
            while (enumerationM4459a.hasMoreElements()) {
                Enumeration<InetAddress> enumerationM4460a = C2935e.m4454a(this.f3987d).m4460a(enumerationM4459a.nextElement());
                while (enumerationM4460a.hasMoreElements()) {
                    InetAddress inetAddressNextElement = enumerationM4460a.nextElement();
                    if (!inetAddressNextElement.isLoopbackAddress() && (inetAddressNextElement instanceof Inet4Address)) {
                        return inetAddressNextElement.getHostAddress();
                    }
                }
            }
            return null;
        } catch (Throwable th) {
            FlyLog.getInstance().m4645w(th);
            return null;
        }
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: A */
    public String mo4191A() {
        return (String) m4502b("ole", new a<String>(null) { // from class: cn.fly.tools.b.i.15
            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo4514a(String str) {
                return 3600000L;
            }

            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String mo4516b() throws Throwable {
                return C2939i.this.f3988e.m4395h();
            }
        });
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: B */
    public String mo4192B() {
        return (String) m4502b("ocy", new a<String>(null) { // from class: cn.fly.tools.b.i.16
            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo4514a(String str) {
                return 3600000L;
            }

            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String mo4516b() throws Throwable {
                return C2939i.this.f3988e.m4397j();
            }
        });
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: C */
    public HashMap<String, Object> mo4193C() {
        return (HashMap) m4502b("cio0", new a<HashMap<String, Object>>(null) { // from class: cn.fly.tools.b.i.17
            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo4514a(HashMap<String, Object> map) {
                return 604800000L;
            }

            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public HashMap<String, Object> mo4516b() throws Throwable {
                return C2939i.this.f3988e.m4327A();
            }
        });
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: D */
    public String mo4194D() {
        return (String) m4502b("gabis", new a<String>(null) { // from class: cn.fly.tools.b.i.18
            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo4514a(String str) {
                return 604800000L;
            }

            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String mo4516b() throws Throwable {
                return C2939i.this.f3988e.m4383aw();
            }
        });
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: E */
    public ArrayList<ArrayList<String>> mo4195E() {
        return (ArrayList) m4502b("tdio", new a<ArrayList<ArrayList<String>>>(null) { // from class: cn.fly.tools.b.i.19
            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo4514a(ArrayList<ArrayList<String>> arrayList) {
                return 86400000L;
            }

            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public ArrayList<ArrayList<String>> mo4516b() throws Throwable {
                return C2939i.this.f3988e.m4328B();
            }
        });
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: F */
    public String mo4196F() {
        return (String) m4502b("qkl", new a<String>(null) { // from class: cn.fly.tools.b.i.20
            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo4514a(String str) {
                return "0".equals(str) ? 86400000L : 604800000L;
            }

            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String mo4516b() throws Throwable {
                return C2939i.this.f3988e.m4329C();
            }
        });
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: G */
    public HashMap<String, HashMap<String, Long>> mo4197G() {
        return (HashMap) m4502b("siio", new a<HashMap<String, HashMap<String, Long>>>(null) { // from class: cn.fly.tools.b.i.21
            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo4514a(HashMap<String, HashMap<String, Long>> map) {
                return 86400000L;
            }

            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public HashMap<String, HashMap<String, Long>> mo4516b() throws Throwable {
                return C2939i.this.f3988e.m4330D();
            }
        });
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: H */
    public HashMap<String, Long> mo4198H() {
        return (HashMap) m4502b("meio", new a<HashMap<String, Long>>(null) { // from class: cn.fly.tools.b.i.22
            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo4514a(HashMap<String, Long> map) {
                return 180000L;
            }

            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public HashMap<String, Long> mo4516b() throws Throwable {
                return C2939i.this.f3988e.m4331E();
            }
        });
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: I */
    public String mo4199I() {
        return (String) m4502b("ale", new a<String>(null) { // from class: cn.fly.tools.b.i.24
            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo4514a(String str) {
                return 600000L;
            }

            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String mo4516b() throws Throwable {
                return C2939i.this.f3988e.m4396i();
            }
        });
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: J */
    public String mo4200J() {
        return (String) m4502b("sse", new a<String>(null) { // from class: cn.fly.tools.b.i.25
            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo4514a(String str) {
                return 604800000L;
            }

            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String mo4516b() throws Throwable {
                return C2939i.this.f3988e.m4398k();
            }
        });
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: O */
    public String mo4205O() {
        return (String) m4502b("tize", new a<String>(null) { // from class: cn.fly.tools.b.i.28
            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo4514a(String str) {
                return 3600000L;
            }

            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String mo4516b() throws Throwable {
                return C2939i.this.f3988e.m4342P();
            }
        });
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: P */
    public String mo4206P() {
        return (String) m4502b("flvr", new a<String>(null) { // from class: cn.fly.tools.b.i.29
            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo4514a(String str) {
                return 3600000L;
            }

            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String mo4516b() throws Throwable {
                return C2939i.this.f3988e.m4343Q();
            }
        });
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: Q */
    public String mo4207Q() {
        return (String) m4502b("babd", new a<String>(null) { // from class: cn.fly.tools.b.i.30
            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo4514a(String str) {
                return 604800000L;
            }

            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String mo4516b() throws Throwable {
                return C2939i.this.f3988e.m4344R();
            }
        });
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: R */
    public String mo4208R() {
        return (String) m4502b("bfsp", new a<String>(null) { // from class: cn.fly.tools.b.i.31
            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo4514a(String str) {
                return 604800000L;
            }

            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String mo4516b() throws Throwable {
                return C2939i.this.f3988e.m4345S();
            }
        });
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: S */
    public String mo4209S() {
        return (String) m4502b("bopm", new a<String>(null) { // from class: cn.fly.tools.b.i.32
            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo4514a(String str) {
                return 604800000L;
            }

            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String mo4516b() throws Throwable {
                return C2939i.this.f3988e.m4346T();
            }
        });
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: W */
    public ArrayList<HashMap<String, String>> mo4213W() {
        ArrayList<HashMap<String, String>> arrayListM4356a;
        synchronized ("gsl") {
            arrayListM4356a = this.f3988e.m4356a(m4513p(false), 2);
        }
        return arrayListM4356a;
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: X */
    public String mo4214X() {
        return (String) m4502b("deky", new a<String>(null) { // from class: cn.fly.tools.b.i.35
            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo4514a(String str) {
                return 604800000L;
            }

            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String mo4516b() throws Throwable {
                return C2939i.this.f3988e.m4386b(false);
            }
        });
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: Y */
    public String mo4215Y() {
        return (String) m4502b("scph", new a<String>(null) { // from class: cn.fly.tools.b.i.36
            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo4514a(String str) {
                return 604800000L;
            }

            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String mo4516b() throws Throwable {
                return C2939i.this.f3988e.m4406s();
            }
        });
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: Z */
    public String mo4216Z() {
        return this.f3988e.m4385b(mo4236aa());
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: aA */
    public int mo4227aA() {
        return ((Integer) m4502b("hmpmst", new a<Integer>(-1) { // from class: cn.fly.tools.b.i.59
            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo4514a(Integer num) {
                return 180000L;
            }

            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Integer mo4516b() throws Throwable {
                return Integer.valueOf(C2939i.this.f3988e.m4373am());
            }
        })).intValue();
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: aB */
    public int mo4228aB() {
        return ((Integer) m4502b("hmepmst", new a<Integer>(-1) { // from class: cn.fly.tools.b.i.60
            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo4514a(Integer num) {
                return 180000L;
            }

            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Integer mo4516b() throws Throwable {
                return Integer.valueOf(C2939i.this.f3988e.m4375ao());
            }
        })).intValue();
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: aC */
    public String mo4229aC() {
        return (String) m4502b("gtinnerlangmt", new a<String>(null) { // from class: cn.fly.tools.b.i.61
            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo4514a(String str) {
                return 86400000L;
            }

            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String mo4516b() throws Throwable {
                return C2939i.this.f3988e.m4377aq();
            }
        });
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: aD */
    public int mo4230aD() {
        return ((Integer) m4502b("gtgramgendt", new a<Integer>(0) { // from class: cn.fly.tools.b.i.62
            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo4514a(Integer num) {
                return 86400000L;
            }

            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Integer mo4516b() throws Throwable {
                return Integer.valueOf(C2939i.this.f3988e.m4378ar());
            }
        })).intValue();
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: aE */
    public boolean mo4231aE() {
        return ((Boolean) m4493a("debbing", new a<Boolean>(Boolean.FALSE) { // from class: cn.fly.tools.b.i.63
            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo4514a(Boolean bool) {
                return 60000L;
            }

            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Boolean mo4516b() throws Throwable {
                return Boolean.valueOf(C2939i.this.f3988e.m4381au());
            }
        })).booleanValue();
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: aF */
    public ArrayList<HashMap<String, Object>> mo4232aF() {
        return (ArrayList) m4502b("gteacifo", new a<ArrayList<HashMap<String, Object>>>(null) { // from class: cn.fly.tools.b.i.65
            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo4514a(ArrayList<HashMap<String, Object>> arrayList) {
                return 180000L;
            }

            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public ArrayList<HashMap<String, Object>> mo4516b() throws Throwable {
                return C2939i.this.f3988e.m4380at();
            }
        });
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: aG */
    public boolean mo4233aG() {
        return ((Boolean) m4493a("gpsavlbmt", new a<Boolean>(Boolean.FALSE) { // from class: cn.fly.tools.b.i.69
            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Boolean mo4516b() throws Throwable {
                return Boolean.valueOf(C2939i.this.f3988e.m4382av());
            }
        })).booleanValue();
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: aH */
    public boolean mo4234aH() {
        return ((Boolean) m4493a("isaut", new a<Boolean>(Boolean.FALSE) { // from class: cn.fly.tools.b.i.70
            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo4514a(Boolean bool) {
                return 600000L;
            }

            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Boolean mo4516b() throws Throwable {
                return Boolean.valueOf(C2939i.this.f3988e.m4364ad());
            }
        })).booleanValue();
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: aI */
    public String mo4235aI() {
        return (String) m4502b("gtscrpch", new a<String>(null) { // from class: cn.fly.tools.b.i.71
            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo4514a(String str) {
                return 604800000L;
            }

            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String mo4516b() throws Throwable {
                return C2939i.this.f3988e.m4374an();
            }
        });
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: aa */
    public String mo4236aa() {
        return (String) m4502b("pne", new a<String>(null) { // from class: cn.fly.tools.b.i.37
            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String mo4516b() throws Throwable {
                return C2939i.this.f3988e.m4401n();
            }
        });
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: ab */
    public String mo4237ab() {
        return this.f3988e.m4402o();
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: ac */
    public int mo4238ac() {
        return this.f3988e.m4403p();
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: ad */
    public String mo4239ad() {
        return this.f3988e.m4404q();
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: ae */
    public boolean mo4240ae() {
        return ((Boolean) m4493a("imp", new a<Boolean>(Boolean.FALSE) { // from class: cn.fly.tools.b.i.38
            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Boolean mo4516b() throws Throwable {
                return Boolean.valueOf(C2939i.this.f3988e.m4349W());
            }
        })).booleanValue();
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: af */
    public String mo4241af() {
        return (String) m4493a("cpne", new a<String>(null) { // from class: cn.fly.tools.b.i.39
            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String mo4516b() throws Throwable {
                return C2939i.this.f3988e.m4350X();
            }
        });
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: ah */
    public Context mo4243ah() {
        return (Context) m4493a("galct", new a<Context>(null) { // from class: cn.fly.tools.b.i.40
            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Context mo4516b() throws Throwable {
                if (C2939i.this.f3987d != null) {
                    return C2939i.this.f3987d;
                }
                Context contextM4326w = C2932b.m4326w();
                if (contextM4326w != null) {
                    C2939i.this.f3987d = contextM4326w;
                }
                return contextM4326w;
            }
        });
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: ai */
    public String mo4244ai() {
        return this.f3988e.m4389d();
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: aj */
    public String mo4245aj() {
        return this.f3988e.m4391e();
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: ak */
    public long mo4246ak() {
        return this.f3988e.m4351Y();
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: al */
    public String mo4247al() {
        return (String) m4502b("dvcnm", new a<String>(null) { // from class: cn.fly.tools.b.i.42
            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo4514a(String str) {
                return 3600000L;
            }

            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String mo4516b() throws Throwable {
                return C2939i.this.f3988e.m4352Z();
            }
        });
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: am */
    public String mo4248am() {
        return (String) m4502b("cgrp", new a<String>(null) { // from class: cn.fly.tools.b.i.43
            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo4514a(String str) {
                return 604800000L;
            }

            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String mo4516b() throws Throwable {
                return C2939i.this.f3988e.m4361aa();
            }
        });
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: an */
    public String mo4249an() {
        return (String) m4502b("cinfo", new a<String>(null) { // from class: cn.fly.tools.b.i.44
            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo4514a(String str) {
                return 604800000L;
            }

            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String mo4516b() throws Throwable {
                return C2939i.this.f3988e.m4362ab();
            }
        });
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: ap */
    public String mo4251ap() {
        String strMo4250ao = C2933c.m4413a(this.f3987d).m4418d().mo4250ao();
        if (!TextUtils.isEmpty(strMo4250ao)) {
            try {
                return Base64.encodeToString(Data.AES128Encode(Data.MD5(C2963DH.SyncMtd.getManufacturerForFly()), strMo4250ao), 2);
            } catch (Throwable th) {
                FlyLog.getInstance().m4629d(th);
            }
        }
        return strMo4250ao;
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: aq */
    public HashMap<String, Object> mo4252aq() {
        return (HashMap) m4502b("alldmt", new a<HashMap<String, Object>>(null) { // from class: cn.fly.tools.b.i.47
            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo4514a(HashMap<String, Object> map) {
                return 86400000L;
            }

            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public HashMap<String, Object> mo4516b() throws Throwable {
                return C2939i.this.f3988e.m4365ae();
            }
        });
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: ar */
    public ApplicationInfo mo4253ar() {
        final boolean zM4607a = C2947c.m4607a("1009", this.f3987d.getPackageName());
        return (ApplicationInfo) m4503b("gtaif", new a<ApplicationInfo>(null) { // from class: cn.fly.tools.b.i.48
            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo4514a(ApplicationInfo applicationInfo) {
                return zM4607a ? 0L : 86400000L;
            }

            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public ApplicationInfo mo4516b() throws Throwable {
                return C2935e.m4454a(C2939i.this.f3987d).m4467d();
            }
        }, m4499a(zM4607a, "gtaif", mo4236aa()));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: as */
    public ArrayList<HashMap<String, Object>> mo4254as() {
        return (ArrayList) m4502b("gtwflok", new a<ArrayList<HashMap<String, Object>>>(null) { // from class: cn.fly.tools.b.i.49
            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo4514a(ArrayList<HashMap<String, Object>> arrayList) {
                return 180000L;
            }

            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public ArrayList<HashMap<String, Object>> mo4516b() throws Throwable {
                Boolean bool;
                if (!C2858e.m3506d() || !C2939i.this.mo4275e(C2870m.m3590a("036fgXfeflfmfkfefnSlh,flfhfkhkhkfkfmMgEfngfhmhfgikfikfjihggieggfjgnhehfheik")) || !C2939i.this.mo4275e(C2870m.m3590a("036fgIfeflfmfkfefnXlhQflfhfkhkhkfkfmAg)fnhfgfgfikgngnfjihggieggfjgnhehfheik"))) {
                    return null;
                }
                LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
                C2939i.this.f3988e.m4359a((BlockingQueue<Boolean>) linkedBlockingQueue);
                C2939i.this.f3988e.m4412z();
                try {
                    bool = (Boolean) linkedBlockingQueue.poll(20000L, TimeUnit.MILLISECONDS);
                } catch (Throwable th) {
                    FlyLog.getInstance().m4629d(th);
                    bool = null;
                }
                if (bool == null || !bool.booleanValue()) {
                    return null;
                }
                return C2939i.this.f3988e.m4411y();
            }
        });
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: at */
    public String mo4255at() {
        return (String) m4502b("gtdrd", new a<String>(null) { // from class: cn.fly.tools.b.i.51
            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo4514a(String str) {
                return 604800000L;
            }

            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String mo4516b() throws Throwable {
                return C2939i.this.f3988e.m4366af();
            }
        });
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: au */
    public long mo4256au() {
        return ((Long) m4502b("gtbdt", new a<Long>(0L) { // from class: cn.fly.tools.b.i.52
            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo4514a(Long l9) {
                return 3600000L;
            }

            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Long mo4516b() throws Throwable {
                return Long.valueOf(C2939i.this.f3988e.m4367ag());
            }
        })).longValue();
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: av */
    public double mo4257av() {
        return ((Double) m4502b("gtscnin", new a<Double>(Double.valueOf(0.0d)) { // from class: cn.fly.tools.b.i.53
            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo4514a(Double d10) {
                return 604800000L;
            }

            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Double mo4516b() throws Throwable {
                return Double.valueOf(C2939i.this.f3988e.m4368ah());
            }
        })).doubleValue();
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: aw */
    public int mo4258aw() {
        return ((Integer) m4502b("gtscnppi", new a<Integer>(0) { // from class: cn.fly.tools.b.i.54
            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo4514a(Integer num) {
                return 604800000L;
            }

            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Integer mo4516b() throws Throwable {
                return Integer.valueOf(C2939i.this.f3988e.m4369ai());
            }
        })).intValue();
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: ax */
    public boolean mo4259ax() {
        return ((Boolean) m4502b("ishmos", new a<Boolean>(Boolean.FALSE) { // from class: cn.fly.tools.b.i.55
            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo4514a(Boolean bool) {
                return 3600000L;
            }

            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Boolean mo4516b() throws Throwable {
                return Boolean.valueOf(C2939i.this.f3988e.m4370aj());
            }
        })).booleanValue();
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: ay */
    public String mo4260ay() {
        return (String) m4502b("gthmosv", new a<String>(null) { // from class: cn.fly.tools.b.i.57
            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo4514a(String str) {
                return 3600000L;
            }

            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String mo4516b() throws Throwable {
                return C2939i.this.f3988e.m4371ak();
            }
        });
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: az */
    public String mo4261az() {
        return (String) m4502b("gthmosdtlv", new a<String>(null) { // from class: cn.fly.tools.b.i.58
            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo4514a(String str) {
                return 3600000L;
            }

            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String mo4516b() throws Throwable {
                return C2939i.this.f3988e.m4372al();
            }
        });
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: b */
    public boolean mo4265b() {
        return ((Boolean) m4502b("cx0", new a<Boolean>(Boolean.FALSE) { // from class: cn.fly.tools.b.i.12
            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo4514a(Boolean bool) {
                return (bool == null || !bool.booleanValue()) ? 180000L : 86400000L;
            }

            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Boolean mo4516b() {
                return Boolean.valueOf(C2939i.this.f3988e.m4333G());
            }
        })).booleanValue();
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: c */
    public String mo4268c(boolean z9) {
        return m4504b(z9, true);
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: d */
    public String mo4271d(boolean z9) {
        return m4504b(z9, C2858e.m3511i());
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: e */
    public String mo4273e(boolean z9) {
        return m4506c(z9, true);
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: f */
    public String mo4277f(boolean z9) {
        return m4506c(z9, C2858e.m3511i());
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: g */
    public HashMap<String, Object> mo4279g(boolean z9) {
        return (HashMap) m4503b("crtwfo", new a<HashMap<String, Object>>(null) { // from class: cn.fly.tools.b.i.11
            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo4514a(HashMap<String, Object> map) {
                return 180000L;
            }

            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public HashMap<String, Object> mo4516b() throws Throwable {
                return C2939i.this.f3988e.m4410x();
            }
        }, z9);
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: h */
    public boolean mo4282h() {
        return ((Boolean) m4493a("uee", new a<Boolean>(Boolean.FALSE) { // from class: cn.fly.tools.b.i.67
            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo4514a(Boolean bool) {
                return 180000L;
            }

            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Boolean mo4516b() {
                return Boolean.valueOf(C2939i.this.f3988e.m4335I());
            }
        })).booleanValue();
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: i */
    public String mo4283i(boolean z9) {
        return m4507d(z9, C2858e.m3511i());
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: j */
    public boolean mo4286j(boolean z9) {
        String strM4510m = m4510m(z9);
        return C2870m.m3590a("004Jhifkghfk").equals(strM4510m) || C2870m.m3590a("004ehii").equals(strM4510m);
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: k */
    public String mo4288k(boolean z9) {
        return this.f3988e.m4386b(z9);
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: q */
    public String mo4295q() {
        return (String) m4502b("brd", new a<String>(null) { // from class: cn.fly.tools.b.i.7
            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String mo4516b() throws Throwable {
                return C2939i.this.f3988e.m4348V();
            }
        });
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: s */
    public String mo4297s() {
        return (String) m4502b("dte", new a<String>(null) { // from class: cn.fly.tools.b.i.8
            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo4514a(String str) {
                return 604800000L;
            }

            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String mo4516b() throws Throwable {
                return C2939i.this.f3988e.m4409v();
            }
        });
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: t */
    public Object mo4298t() {
        return m4502b("gtecloc", new a<Object>(null) { // from class: cn.fly.tools.b.i.9
            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: b */
            public Object mo4516b() throws Throwable {
                return C2939i.this.f3988e.m4376ap();
            }

            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a */
            public long mo4514a(Object obj) {
                return 180000L;
            }
        });
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: u */
    public ArrayList<HashMap<String, Object>> mo4299u() {
        return (ArrayList) m4502b("bsnbcl", new a<ArrayList<HashMap<String, Object>>>(null) { // from class: cn.fly.tools.b.i.10
            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo4514a(ArrayList<HashMap<String, Object>> arrayList) {
                return 180000L;
            }

            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public ArrayList<HashMap<String, Object>> mo4516b() throws Throwable {
                return C2939i.this.f3988e.m4408u();
            }
        });
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: w */
    public int mo4301w() {
        return ((Integer) m4502b("ovit", new a<Integer>(-1) { // from class: cn.fly.tools.b.i.13
            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo4514a(Integer num) {
                return 86400000L;
            }

            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Integer mo4516b() throws Throwable {
                return Integer.valueOf(C2939i.this.f3988e.m4393f());
            }
        })).intValue();
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: y */
    public String mo4303y() {
        return (String) m4502b("ovne", new a<String>(null) { // from class: cn.fly.tools.b.i.14
            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo4514a(String str) {
                return 86400000L;
            }

            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String mo4516b() throws Throwable {
                return C2939i.this.f3988e.m4394g();
            }
        });
    }

    public C2939i(Context context) {
        this.f3987d = context;
        this.f3988e = C2932b.m4305a(context);
        C3006g.m4981a();
        FlyLog.getInstance().m4628d("[DH] nml imp loaded", new Object[0]);
    }

    /* renamed from: c */
    private String m4506c(boolean z9, boolean z10) {
        return (String) m4495a("cne", new a<String>(null) { // from class: cn.fly.tools.b.i.3
            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo4514a(String str) {
                return 600000L;
            }

            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String mo4516b() throws Throwable {
                return C2939i.this.f3988e.m4400m();
            }
        }, z9, z10);
    }

    /* renamed from: d */
    private String m4507d(final boolean z9, boolean z10) {
        if (!z10) {
            FlyLog.getInstance().m4628d("net type W: forb as na=0 probably", new Object[0]);
        }
        String str = (String) m4495a("nte", new a<String>(null) { // from class: cn.fly.tools.b.i.26
            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo4514a(String str2) {
                return 180000L;
            }

            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String mo4516b() throws Throwable {
                return C2939i.this.f3988e.m4355a(z9);
            }
        }, z9, z10);
        return (str != null || z10) ? str : "forbid";
    }

    /* renamed from: g */
    private long m4508g(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        ApplicationInfo applicationInfoMo4218a = mo4218a(true, str, 0);
        String str2 = applicationInfoMo4218a != null ? applicationInfoMo4218a.sourceDir : null;
        if (TextUtils.isEmpty(str2)) {
            return 0L;
        }
        return new File(str2).lastModified();
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: N */
    public int mo4204N() {
        return m4511n(C2858e.m3511i());
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: U */
    public String mo4211U() {
        return m4512o(C2858e.m3511i());
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: ag */
    public boolean mo4242ag() {
        return C2802aa.m3083a();
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: ao */
    public String mo4250ao() {
        if (CSCenter.getInstance().isOaidEnable()) {
            String str = null;
            if (!C2858e.m3502a()) {
                return null;
            }
            return (String) m4502b("odmt", new a<String>(str) { // from class: cn.fly.tools.b.i.46
                @Override // cn.fly.tools.p053b.C2939i.a
                /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public long mo4514a(String str2) {
                    return TextUtils.isEmpty(str2) ? -1L : 604800000L;
                }

                @Override // cn.fly.tools.p053b.C2939i.a
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public String mo4516b() throws Throwable {
                    return C2939i.this.f3988e.m4363ac();
                }
            });
        }
        return CSCenter.getInstance().getOaid();
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: b */
    public String mo4264b(boolean z9) {
        HashMap<String, Object> mapMo4279g = mo4279g(z9);
        if (mapMo4279g != null) {
            return (String) mapMo4279g.get("bsmt");
        }
        return null;
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: e */
    public boolean mo4275e(String str) {
        try {
            return this.f3988e.m4390d(str);
        } catch (Throwable th) {
            FlyLog.getInstance().m4629d(th);
            return false;
        }
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: f */
    public long mo4276f(final String str) {
        return ((Long) m4502b("gtlstact-" + str, new a<Long>(-1L) { // from class: cn.fly.tools.b.i.68
            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo4514a(Long l9) {
                return 604800000L;
            }

            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Long mo4516b() throws Throwable {
                return Long.valueOf(FileUtils.getLATime(str));
            }
        })).longValue();
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: h */
    public String mo4281h(boolean z9) {
        return m4507d(z9, true);
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: r */
    public String mo4296r() {
        if (CSCenter.getInstance().isManufacturerAvailable()) {
            return mo4295q();
        }
        String strM4989a = C3006g.m4981a().m4989a("brd");
        if (TextUtils.isEmpty(strM4989a)) {
            strM4989a = CSCenter.getInstance().getBrand();
        }
        if (TextUtils.isEmpty(strM4989a)) {
            return "";
        }
        return strM4989a;
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: x */
    public int mo4302x() {
        if (CSCenter.getInstance().isSystemInfoAvailable()) {
            return mo4301w();
        }
        int iM4985a = C3006g.m4981a().m4985a("ovit", 0);
        if (iM4985a < 1 && (iM4985a = CSCenter.getInstance().getSystemVersionCode()) < 1) {
            return 0;
        }
        return iM4985a;
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: z */
    public String mo4304z() {
        if (CSCenter.getInstance().isSystemInfoAvailable()) {
            return mo4303y();
        }
        String strM5017b = C3006g.m4981a().m5017b("ovne", "");
        if (TextUtils.isEmpty(strM5017b)) {
            strM5017b = CSCenter.getInstance().getSystemVersionName();
        }
        if (TextUtils.isEmpty(strM5017b)) {
            return "";
        }
        return strM5017b;
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: a */
    public boolean mo4226a() {
        return ((Boolean) m4502b("ird", new a<Boolean>(Boolean.FALSE) { // from class: cn.fly.tools.b.i.1
            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo4514a(Boolean bool) {
                return (bool == null || !bool.booleanValue()) ? 180000L : 86400000L;
            }

            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Boolean mo4516b() {
                return Boolean.valueOf(C2939i.this.f3988e.m4360a());
            }
        })).booleanValue();
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: c */
    public String mo4267c(String str) {
        return this.f3988e.m4385b(str);
    }

    /* renamed from: b */
    private String m4504b(boolean z9, boolean z10) {
        return (String) m4495a("car", new a<String>(null) { // from class: cn.fly.tools.b.i.2
            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo4514a(String str) {
                return 600000L;
            }

            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String mo4516b() throws Throwable {
                return C2939i.this.f3988e.m4399l();
            }
        }, z9, z10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c */
    private <T> T m4505c(String str, a<T> aVar) throws FlyPersistence.NoValidDataException {
        Type typeM4496a = m4496a((a) aVar);
        int iM4487a = m4487a(typeM4496a);
        try {
            if (iM4487a == 1) {
                return (T) C3006g.m4981a().m5013a(str, (Class) ((GenericArrayType) typeM4496a).getGenericComponentType(), (Parcelable[]) aVar.f4078g);
            }
            if (iM4487a == 2 || iM4487a == 4) {
                return (T) C3006g.m4981a().m5015b(str, aVar.f4078g);
            }
            if (iM4487a == 3) {
                ParameterizedType parameterizedType = (ParameterizedType) typeM4496a;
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
                                return (T) C3006g.m4981a().m5018b(str, cls2);
                            }
                        }
                        return (T) C3006g.m4981a().m5020c(str, cls2);
                    }
                }
            } else if (iM4487a == 9) {
                Class<T> cls3 = (Class) typeM4496a;
                if (cls3 != null) {
                    if (cls3 == Integer.class) {
                        return (T) Integer.valueOf(C3006g.m4981a().m5014b(str, ((Integer) aVar.f4078g).intValue()));
                    }
                    if (cls3 == Long.class) {
                        return (T) Long.valueOf(C3006g.m4981a().m4986a(str, ((Long) aVar.f4078g).longValue()));
                    }
                    if (cls3 == Double.class) {
                        return (T) Double.valueOf(C3006g.m4981a().m4984a(str, ((Double) aVar.f4078g).doubleValue()));
                    }
                    if (cls3 == Boolean.class) {
                        return (T) Boolean.valueOf(C3006g.m4981a().m5012a(str, ((Boolean) aVar.f4078g).booleanValue()));
                    }
                    if (cls3 == String.class) {
                        return (T) C3006g.m4981a().m5019c(str, (String) aVar.f4078g);
                    }
                    if (Parcelable.class.isAssignableFrom(cls3)) {
                        return (T) C3006g.m4981a().m4988a(str, (Class<Class<T>>) cls3, (Class<T>) aVar.f4078g);
                    }
                    return (T) C3006g.m4981a().m5015b(str, aVar.f4078g);
                }
            } else {
                return (T) C3006g.m4981a().m5015b(str, aVar.f4078g);
            }
            return null;
        } catch (FlyPersistence.NoValidDataException e10) {
            throw e10;
        } catch (Throwable th) {
            FlyLog.getInstance().m4629d(th);
            return null;
        }
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: a */
    public String mo4222a(boolean z9) {
        HashMap<String, Object> mapMo4279g = mo4279g(z9);
        if (mapMo4279g != null) {
            return (String) mapMo4279g.get("ssmt");
        }
        return null;
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: b */
    public boolean mo4266b(String str) {
        return this.f3988e.m4392e(str);
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: d */
    public String mo4270d(String str) {
        return this.f3988e.m4388c(str);
    }

    /* renamed from: n */
    private int m4511n(boolean z9) {
        return ((Integer) m4495a("dtnttp", (a) new a<Integer>(-1) { // from class: cn.fly.tools.b.i.27
            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo4514a(Integer num) {
                return 180000L;
            }

            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Integer mo4516b() throws Throwable {
                return Integer.valueOf(C2939i.this.f3988e.m4347U());
            }
        }, false, z9)).intValue();
    }

    /* renamed from: p */
    private ArrayList<HashMap<String, String>> m4513p(boolean z9) {
        ArrayList<HashMap<String, String>> arrayList;
        synchronized ("gal") {
            arrayList = (ArrayList) m4503b("gal", new a<ArrayList<HashMap<String, String>>>(null) { // from class: cn.fly.tools.b.i.33
                @Override // cn.fly.tools.p053b.C2939i.a
                /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public long mo4514a(ArrayList<HashMap<String, String>> arrayList2) {
                    Calendar calendar = Calendar.getInstance();
                    long jM4489a = C2939i.this.m4489a(calendar) - calendar.getTimeInMillis();
                    if (jM4489a > 0) {
                        return jM4489a;
                    }
                    return 86400000L;
                }

                @Override // cn.fly.tools.p053b.C2939i.a
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public ArrayList<HashMap<String, String>> mo4516b() throws Throwable {
                    return C2939i.this.f3988e.m4405r();
                }
            }, z9);
        }
        return arrayList;
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: a */
    public ArrayList<HashMap<String, String>> mo4223a(boolean z9, boolean z10) {
        synchronized ("giafce") {
            try {
                ArrayList<HashMap<String, String>> arrayListM4513p = m4513p(z10);
                if (z9) {
                    return this.f3988e.m4356a(arrayListM4513p, 0);
                }
                return this.f3988e.m4356a(arrayListM4513p, 1);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: b */
    public ResolveInfo mo4262b(Intent intent, int i9) {
        return C2935e.m4454a(this.f3987d).m4464b(intent, i9);
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: l */
    public String mo4290l(boolean z9) {
        return (String) m4503b("gtdm", new a<String>(null) { // from class: cn.fly.tools.b.i.66
            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo4514a(String str) {
                return 604800000L;
            }

            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String mo4516b() throws Throwable {
                return C2803ab.m3100a().m3121g();
            }
        }, z9);
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: b */
    public Object mo4263b(boolean z9, int i9, String str, int i10) {
        return m4501b(z9, i9, str, i10, false);
    }

    /* renamed from: b */
    private PackageInfo m4501b(boolean z9, int i9, String str, int i10, boolean z10) {
        if (str.equals(C2963DH.SyncMtd.getPackageName())) {
            int i11 = (i10 == 0 || i10 == 1 || i10 == 128 || i10 == 64) ? InterfaceC5687r.f17577q1 : i10;
            PackageInfo packageInfoM4491a = m4491a(z9, i9, str, i11, z10);
            return (packageInfoM4491a == null && i11 == 193) ? m4491a(z9, i9, str, i10, z10) : packageInfoM4491a;
        }
        return m4491a(z9, i9, str, i10, z10);
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: a */
    public Location mo4220a(int i9, int i10, boolean z9) {
        List listMo4224a = mo4224a(i9, i10, z9, false);
        if (listMo4224a == null || listMo4224a.isEmpty()) {
            return null;
        }
        return (Location) listMo4224a.get(listMo4224a.size() - 1);
    }

    /* renamed from: b */
    private <T> T m4502b(String str, a<T> aVar) {
        return (T) m4503b(str, aVar, false);
    }

    /* renamed from: b */
    private <T> T m4503b(String str, a<T> aVar, boolean z9) {
        return (T) m4495a(str, (a) aVar, z9, true);
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: a */
    public String mo4221a(String str) {
        return this.f3988e.m4354a(str);
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: a */
    public List<ResolveInfo> mo4225a(Intent intent, int i9) {
        return C2935e.m4454a(this.f3987d).m4461a(intent, i9);
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: a */
    public PackageInfo mo4219a(boolean z9, int i9, String str, int i10) {
        return m4501b(z9, i9, str, i10, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0066  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private PackageInfo m4491a(boolean z9, final int i9, final String str, final int i10, final boolean z10) {
        boolean z11;
        final boolean zM4607a = C2947c.m4607a("1009", str);
        String str2 = "gpi-" + i9 + "-" + str + "-" + i10 + "-" + z10;
        a<PackageInfo> aVar = new a<PackageInfo>(null) { // from class: cn.fly.tools.b.i.41
            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo4514a(PackageInfo packageInfo) {
                if (zM4607a) {
                    return i9;
                }
                return 86400000L;
            }

            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public PackageInfo mo4516b() throws Throwable {
                return (PackageInfo) C2935e.m4454a(C2939i.this.f3987d).m4456a(str, i10, z10);
            }
        };
        if (!z9) {
            StringBuilder sb = new StringBuilder();
            sb.append("gpi-");
            sb.append(i9);
            sb.append("-");
            sb.append(str);
            sb.append("-");
            sb.append(i10);
            sb.append("-");
            sb.append(z10);
            z11 = m4499a(zM4607a, sb.toString(), str);
        }
        return (PackageInfo) m4503b(str2, aVar, z11);
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: a */
    public ApplicationInfo mo4217a(String str, int i9) {
        return mo4218a(false, str, i9);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x004b  */
    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ApplicationInfo mo4218a(boolean z9, final String str, final int i9) {
        boolean z10;
        final boolean zM4607a = C2947c.m4607a("1009", str);
        String str2 = "gtaiffce-" + str + "-" + i9;
        a<ApplicationInfo> aVar = new a<ApplicationInfo>(null) { // from class: cn.fly.tools.b.i.50
            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo4514a(ApplicationInfo applicationInfo) {
                return zM4607a ? 0L : 86400000L;
            }

            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public ApplicationInfo mo4516b() throws Throwable {
                return C2935e.m4454a(C2939i.this.f3987d).m4455a(str, i9);
            }
        };
        if (!z9) {
            StringBuilder sb = new StringBuilder();
            sb.append("gtaiffce-");
            sb.append(str);
            sb.append("-");
            sb.append(i9);
            z10 = m4499a(zM4607a, sb.toString(), str);
        }
        return (ApplicationInfo) m4503b(str2, aVar, z10);
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: a */
    public List mo4224a(final int i9, final int i10, final boolean z9, final boolean z10) {
        return (List) m4503b("gtelcmefce-" + i9 + "-" + i10 + "-" + z9, new a<List<Location>>(null) { // from class: cn.fly.tools.b.i.64
            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public long mo4514a(List<Location> list) {
                return 180000L;
            }

            @Override // cn.fly.tools.p053b.C2939i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public List<Location> mo4516b() throws Throwable {
                return C2939i.this.f3988e.m4358a(i9, i10, z9, z10);
            }
        }, z10);
    }

    /* renamed from: a */
    private boolean m4498a(Object obj) {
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
    private <T> T m4493a(String str, a<T> aVar) {
        return (T) m4494a(str, (a) aVar, false);
    }

    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0039: MOVE (r1 I:??[OBJECT, ARRAY]) = (r3 I:??[OBJECT, ARRAY]), block:B:15:0x0039 */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:64:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private <T> T m4494a(String str, a<T> aVar, boolean z9) {
        T tMo4516b;
        T t9;
        Object obj;
        T tMo4516b2 = null;
        String strM3590a = null;
        try {
        } catch (Throwable th) {
            th = th;
        }
        if (str == null) {
            m4509h("M|A, key: " + str);
            tMo4516b = aVar.mo4516b();
        } else {
            Integer num = this.f3985b.get(str);
            try {
                if (num != null) {
                    obj = this.f3984a.get(str);
                    if (obj == null && !z9) {
                        return aVar.f4078g;
                    }
                } else {
                    obj = null;
                }
                Long l9 = this.f3986c.get(str);
                boolean z10 = false;
                boolean z11 = l9 != null && System.currentTimeMillis() >= l9.longValue();
                if (!z11 && m4498a(obj) && !this.f3989f.contains(str)) {
                    z10 = true;
                }
                if (!z9 && obj != null && !z11 && !z10) {
                    m4509h("M|C, key: " + str);
                    tMo4516b = (T) obj;
                }
                StringBuilder sb = new StringBuilder();
                sb.append("M|A, key: ");
                sb.append(str);
                sb.append("|");
                if (z9) {
                    strM3590a = "FC";
                } else if (obj == null || z11) {
                    strM3590a = "NVC";
                } else if (z10) {
                    strM3590a = C2870m.m3590a("0020giil");
                }
                sb.append(strM3590a);
                m4509h(sb.toString());
                tMo4516b2 = aVar.mo4516b();
                this.f3989f.add(str);
                if (tMo4516b2 != null) {
                    this.f3984a.put(str, tMo4516b2);
                    if (aVar.mo4514a(tMo4516b2) > 0) {
                        this.f3986c.put(str, Long.valueOf(System.currentTimeMillis() + aVar.mo4514a(tMo4516b2)));
                    }
                }
                if (num == null) {
                    this.f3985b.put(str, 1);
                } else {
                    this.f3985b.put(str, Integer.valueOf(num.intValue() + 1));
                }
            } catch (Throwable th2) {
                th = th2;
                tMo4516b2 = t9;
                if (th instanceof PackageManager.NameNotFoundException) {
                    FlyLog.getInstance().m4644w("Exception: " + th.getClass().getName() + ": " + th.getMessage());
                } else {
                    FlyLog.getInstance().m4645w(th);
                }
                tMo4516b = tMo4516b2;
                if (tMo4516b != null) {
                }
            }
            tMo4516b = tMo4516b2;
        }
        return tMo4516b != null ? aVar.f4078g : tMo4516b;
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
    private <T> T m4495a(String str, a<T> aVar, boolean z9, boolean z10) throws Throwable {
        a<T> aVar2;
        Throwable th;
        T tMo4516b;
        Throwable th2;
        boolean z11;
        T tMo4516b2;
        long jMo4514a;
        T t9 = null;
        String strM3590a = null;
        t9 = null;
        try {
        } catch (Throwable th3) {
            aVar2 = aVar;
            th = th3;
        }
        if (TextUtils.isEmpty(str)) {
            try {
                m4509h("F|A, key: " + str);
                tMo4516b = aVar.mo4516b();
                aVar2 = aVar;
            } catch (Throwable th4) {
                th2 = th4;
                aVar2 = aVar;
                th = th2;
                if (th instanceof InvocationTargetException) {
                }
                tMo4516b = t9;
                if (tMo4516b != null) {
                }
            }
            return tMo4516b != null ? aVar2.f4078g : tMo4516b;
        }
        boolean z12 = false;
        if (z9) {
            tMo4516b = null;
        } else {
            z11 = true;
            try {
                tMo4516b = (T) m4505c(str, aVar);
                try {
                } catch (FlyPersistence.NoValidDataException unused) {
                    z11 = false;
                    z12 = true;
                    if (!z9) {
                    }
                    if (tMo4516b != null) {
                    }
                } catch (Throwable th5) {
                    th = th5;
                    try {
                        FlyLog.getInstance().m4629d(th);
                        z11 = false;
                        if (!z9) {
                        }
                    } catch (Throwable th6) {
                        th2 = th6;
                        aVar2 = aVar;
                        t9 = tMo4516b;
                        th = th2;
                        if (th instanceof InvocationTargetException) {
                        }
                        tMo4516b = t9;
                        if (tMo4516b != null) {
                        }
                    }
                    if (tMo4516b != null) {
                    }
                }
            } catch (FlyPersistence.NoValidDataException unused2) {
                tMo4516b = null;
            } catch (Throwable th7) {
                th = th7;
                tMo4516b = null;
            }
            if (m4498a(tMo4516b)) {
                if (this.f3989f.contains(str)) {
                }
                if ((!z9 || z12 || z11) && z10) {
                    try {
                        StringBuilder sb = new StringBuilder();
                        sb.append("F|A, key: ");
                        sb.append(str);
                        sb.append("|");
                        if (z9) {
                            strM3590a = "FC";
                        } else if (z12) {
                            strM3590a = "NVC";
                        } else if (z11) {
                            strM3590a = C2870m.m3590a("002Pgiil");
                        }
                        sb.append(strM3590a);
                        m4509h(sb.toString());
                        tMo4516b2 = aVar.mo4516b();
                        try {
                            this.f3989f.add(str);
                            jMo4514a = aVar.mo4514a(tMo4516b2);
                            long jCurrentTimeMillis = 0;
                            if (jMo4514a >= 0) {
                                if (jMo4514a > 0) {
                                    try {
                                        jCurrentTimeMillis = System.currentTimeMillis() + jMo4514a;
                                    } catch (Throwable th8) {
                                        th2 = th8;
                                        aVar2 = aVar;
                                        t9 = tMo4516b2;
                                        th = th2;
                                        if (th instanceof InvocationTargetException) {
                                        }
                                        tMo4516b = t9;
                                        if (tMo4516b != null) {
                                        }
                                    }
                                }
                                aVar2 = aVar;
                                try {
                                    m4497a(str, (String) tMo4516b2, jCurrentTimeMillis, (a<String>) aVar2);
                                } catch (Throwable th9) {
                                    th = th9;
                                    th = th;
                                    t9 = tMo4516b2;
                                    if (th instanceof InvocationTargetException) {
                                    }
                                    tMo4516b = t9;
                                    if (tMo4516b != null) {
                                    }
                                }
                            } else {
                                aVar2 = aVar;
                            }
                            tMo4516b = tMo4516b2;
                        } catch (Throwable th10) {
                            th = th10;
                            aVar2 = aVar;
                        }
                    } catch (Throwable th11) {
                        th = th11;
                        aVar2 = aVar;
                        th = th;
                        t9 = tMo4516b;
                        if (th instanceof InvocationTargetException) {
                        }
                        tMo4516b = t9;
                        if (tMo4516b != null) {
                        }
                    }
                } else {
                    aVar2 = aVar;
                    try {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("F|C, key: ");
                        sb2.append(str);
                        sb2.append("|");
                        sb2.append(z10 ? "AA" : "OC");
                        m4509h(sb2.toString());
                    } catch (Throwable th12) {
                        th = th12;
                        th = th;
                        t9 = tMo4516b;
                        if (th instanceof InvocationTargetException) {
                        }
                        tMo4516b = t9;
                        if (tMo4516b != null) {
                        }
                    }
                }
            }
            if (tMo4516b != null) {
            }
        }
        z11 = false;
        if (!z9) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append("F|A, key: ");
            sb3.append(str);
            sb3.append("|");
            if (z9) {
            }
            sb3.append(strM3590a);
            m4509h(sb3.toString());
            tMo4516b2 = aVar.mo4516b();
            this.f3989f.add(str);
            jMo4514a = aVar.mo4514a(tMo4516b2);
            long jCurrentTimeMillis2 = 0;
            if (jMo4514a >= 0) {
            }
            tMo4516b = tMo4516b2;
        } else {
            StringBuilder sb32 = new StringBuilder();
            sb32.append("F|A, key: ");
            sb32.append(str);
            sb32.append("|");
            if (z9) {
            }
            sb32.append(strM3590a);
            m4509h(sb32.toString());
            tMo4516b2 = aVar.mo4516b();
            this.f3989f.add(str);
            jMo4514a = aVar.mo4514a(tMo4516b2);
            long jCurrentTimeMillis22 = 0;
            if (jMo4514a >= 0) {
            }
            tMo4516b = tMo4516b2;
        }
        if (tMo4516b != null) {
        }
        if (th instanceof InvocationTargetException) {
            String name = th.getClass().getName();
            String message = th.getMessage();
            Throwable cause = th.getCause();
            if (cause != null) {
                name = cause.getClass().getName();
                message = cause.getMessage();
            }
            FlyLog.getInstance().m4644w("Exception: " + name + ": " + message);
        } else if (th instanceof PackageManager.NameNotFoundException) {
            FlyLog.getInstance().m4644w("Exception: " + th.getClass().getName() + ": " + th.getMessage());
        } else {
            FlyLog.getInstance().m4645w(th);
        }
        tMo4516b = t9;
        if (tMo4516b != null) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    private <T> void m4497a(String str, T t9, long j9, a<T> aVar) {
        try {
            Type typeM4496a = m4496a((a) aVar);
            int iM4487a = m4487a(typeM4496a);
            if (iM4487a == 1) {
                C3006g.m4981a().m5011a(str, (Parcelable[]) t9, j9);
                return;
            }
            if (iM4487a != 2 && iM4487a != 4) {
                if (iM4487a == 3) {
                    Class cls = (Class) ((ParameterizedType) typeM4496a).getRawType();
                    if (cls != List.class && cls != LinkedList.class && cls != ArrayList.class) {
                        if (cls == Map.class || cls == HashMap.class || cls == TreeMap.class || cls == Hashtable.class) {
                            C3006g.m4981a().m5009a(str, (Map) t9, j9);
                            return;
                        }
                        return;
                    }
                    C3006g.m4981a().m5007a(str, (List) t9, j9);
                    return;
                }
                if (iM4487a == 9) {
                    Class cls2 = (Class) typeM4496a;
                    if (cls2 != null) {
                        if (cls2 == Integer.class) {
                            C3006g.m4981a().m4999a(str, (Integer) t9, j9);
                            return;
                        }
                        if (cls2 == Long.class) {
                            C3006g.m4981a().m5001a(str, (Long) t9, j9);
                            return;
                        }
                        if (cls2 == Double.class) {
                            C3006g.m4981a().m4997a(str, (Double) t9, j9);
                            return;
                        }
                        if (cls2 == Boolean.class) {
                            C3006g.m4981a().m4995a(str, (Boolean) t9, j9);
                            return;
                        }
                        if (cls2 == String.class) {
                            C3006g.m4981a().m5005a(str, (String) t9, j9);
                            return;
                        } else if (Parcelable.class.isAssignableFrom(cls2)) {
                            C3006g.m4981a().m4993a(str, (Parcelable) t9, j9);
                            return;
                        } else {
                            C3006g.m4981a().m5003a(str, t9, j9);
                            return;
                        }
                    }
                    return;
                }
                C3006g.m4981a().m5003a(str, t9, j9);
                return;
            }
            C3006g.m4981a().m5003a(str, t9, j9);
        } catch (Throwable th) {
            FlyLog.getInstance().m4629d(th);
        }
    }

    /* renamed from: a */
    private <T> Type m4496a(a<T> aVar) {
        try {
            return ((ParameterizedType) aVar.getClass().getGenericSuperclass()).getActualTypeArguments()[0];
        } catch (Throwable th) {
            FlyLog.getInstance().m4629d(th);
            return null;
        }
    }

    /* renamed from: a */
    private int m4487a(Type type) {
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
        } catch (Throwable th) {
            FlyLog.getInstance().m4629d(th);
            return -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public long m4489a(Calendar calendar) {
        calendar.add(5, 1);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return calendar.getTimeInMillis();
    }

    /* renamed from: a */
    private boolean m4499a(boolean z9, String str, String str2) {
        String str3 = "sdir_able_" + (TextUtils.equals(str2, C2963DH.SyncMtd.getPackageName()) ? 1 : 0);
        if (C3006g.m4981a().m4985a(str3, -1) != z9) {
            C3006g.m4981a().m4998a(str3, Integer.valueOf(z9 ? 1 : 0));
            if (!z9) {
                return true;
            }
        }
        if (!z9 || TextUtils.isEmpty(str2)) {
            return false;
        }
        String str4 = "key_almdf-" + str + "-" + str2;
        long jM5022d = C3006g.m4981a().m5022d(str4);
        long jM4508g = m4508g(str2);
        if (jM4508g == jM5022d) {
            return false;
        }
        C3006g.m4981a().m5000a(str4, Long.valueOf(jM4508g));
        return true;
    }
}
