package com.alibaba.sdk.android.httpdns.p070l;

import com.alibaba.sdk.android.httpdns.RequestIpType;
import com.alibaba.sdk.android.httpdns.p059a.C3784a;
import com.alibaba.sdk.android.httpdns.p060b.C3785a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.sdk.android.httpdns.l.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3843g {

    /* renamed from: a */
    private final ConcurrentHashMap<String, C3785a> f7558a = new ConcurrentHashMap<>();

    /* renamed from: b */
    private final ConcurrentHashMap<String, C3785a> f7559b = new ConcurrentHashMap<>();

    /* renamed from: c */
    private final ConcurrentHashMap<String, C3784a> f7560c = new ConcurrentHashMap<>();

    /* renamed from: d */
    private final ConcurrentHashMap<String, C3784a> f7561d = new ConcurrentHashMap<>();

    /* renamed from: e */
    private final ConcurrentHashMap<String, C3784a> f7562e = new ConcurrentHashMap<>();

    /* renamed from: a */
    public C3784a m8313a(String str, RequestIpType requestIpType) {
        C3784a c3784aM8310a = m8310a(str, requestIpType, m8312b(str, requestIpType));
        m8311a(str, requestIpType, c3784aM8310a);
        return c3784aM8310a;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.sdk.android.httpdns.l.g$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        static final /* synthetic */ int[] f7563a;

        static {
            int[] iArr = new int[RequestIpType.values().length];
            f7563a = iArr;
            try {
                iArr[RequestIpType.v6.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f7563a[RequestIpType.v4.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f7563a[RequestIpType.both.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* renamed from: a */
    private C3784a m8310a(String str, RequestIpType requestIpType, C3784a c3784a) {
        C3785a c3785a;
        int i9 = a.f7563a[requestIpType.ordinal()];
        if (i9 == 1) {
            c3785a = this.f7559b.get(str);
            if (c3785a != null) {
                if (c3784a == null) {
                    c3784a = new C3784a(str);
                }
                c3784a.m8041a(c3785a);
            }
        } else if (i9 != 2) {
            C3785a c3785a2 = this.f7558a.get(str);
            C3785a c3785a3 = this.f7559b.get(str);
            if (c3785a2 != null && c3785a3 != null) {
                if (c3784a == null) {
                    c3784a = new C3784a(str);
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(c3785a2);
                arrayList.add(c3785a3);
                c3784a.m8042a(arrayList);
                return c3784a;
            }
        } else {
            c3785a = this.f7558a.get(str);
            if (c3785a != null) {
                if (c3784a == null) {
                    c3784a = new C3784a(str);
                }
                c3784a.m8041a(c3785a);
            }
        }
        return c3784a;
    }

    /* renamed from: b */
    private C3784a m8312b(String str, RequestIpType requestIpType) {
        ConcurrentHashMap<String, C3784a> concurrentHashMap;
        int i9 = a.f7563a[requestIpType.ordinal()];
        if (i9 == 1) {
            concurrentHashMap = this.f7561d;
        } else if (i9 == 2) {
            concurrentHashMap = this.f7560c;
        } else {
            if (i9 != 3) {
                return null;
            }
            concurrentHashMap = this.f7562e;
        }
        return concurrentHashMap.get(str);
    }

    /* renamed from: a */
    public C3785a m8314a(String str, RequestIpType requestIpType, String[] strArr) {
        int i9 = a.f7563a[requestIpType.ordinal()];
        if (i9 == 1) {
            C3785a c3785a = this.f7559b.get(str);
            if (c3785a == null) {
                return null;
            }
            c3785a.m8054a(strArr);
            return c3785a;
        }
        if (i9 != 2) {
            throw new IllegalStateException("type should be v4 or b6");
        }
        C3785a c3785a2 = this.f7558a.get(str);
        if (c3785a2 == null) {
            return null;
        }
        c3785a2.m8054a(strArr);
        return c3785a2;
    }

    /* renamed from: a */
    public C3785a m8315a(String str, String str2, RequestIpType requestIpType, String str3, String str4, String[] strArr, int i9, String str5) {
        C3785a c3785a;
        C3785a c3785aM8046a;
        ConcurrentHashMap<String, C3785a> concurrentHashMap;
        int i10 = a.f7563a[requestIpType.ordinal()];
        if (i10 == 1) {
            c3785a = this.f7559b.get(str2);
            if (c3785a == null) {
                c3785aM8046a = C3785a.m8046a(str, str2, requestIpType, str3, str4, strArr, i9, str5);
                concurrentHashMap = this.f7559b;
                concurrentHashMap.put(str2, c3785aM8046a);
                return c3785aM8046a;
            }
            c3785a.m8067d(str);
            c3785a.m8061b(System.currentTimeMillis());
            c3785a.m8054a(strArr);
            c3785a.m8050a(i9);
            c3785a.m8062b(str3);
            c3785a.m8053a(false);
            c3785a.m8069e(str5);
            return c3785a;
        }
        if (i10 != 2) {
            throw new IllegalStateException("type should be v4 or b6");
        }
        c3785a = this.f7558a.get(str2);
        if (c3785a == null) {
            c3785aM8046a = C3785a.m8046a(str, str2, requestIpType, str3, str4, strArr, i9, str5);
            concurrentHashMap = this.f7558a;
            concurrentHashMap.put(str2, c3785aM8046a);
            return c3785aM8046a;
        }
        c3785a.m8067d(str);
        c3785a.m8061b(System.currentTimeMillis());
        c3785a.m8054a(strArr);
        c3785a.m8050a(i9);
        c3785a.m8062b(str3);
        c3785a.m8053a(false);
        c3785a.m8069e(str5);
        return c3785a;
    }

    /* renamed from: a */
    public HashMap<String, RequestIpType> m8316a() {
        HashMap<String, RequestIpType> map = new HashMap<>();
        for (C3785a c3785a : this.f7558a.values()) {
            if (c3785a.m8056a() != null && c3785a.m8056a().length > 0) {
                map.put(c3785a.m8064c(), RequestIpType.v4);
            }
        }
        for (C3785a c3785a2 : this.f7559b.values()) {
            if (c3785a2.m8056a() != null && c3785a2.m8056a().length > 0) {
                map.put(c3785a2.m8064c(), map.get(c3785a2.m8064c()) == null ? RequestIpType.v6 : RequestIpType.both);
            }
        }
        return map;
    }

    /* renamed from: a */
    public List<C3785a> m8317a() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f7558a.values());
        arrayList.addAll(this.f7559b.values());
        this.f7558a.clear();
        this.f7559b.clear();
        this.f7560c.clear();
        this.f7561d.clear();
        this.f7562e.clear();
        return arrayList;
    }

    /* renamed from: a */
    public List<C3785a> m8318a(List<String> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            C3785a c3785aRemove = this.f7558a.remove(it.next());
            if (c3785aRemove != null) {
                arrayList.add(c3785aRemove);
            }
        }
        Iterator<String> it2 = list.iterator();
        while (it2.hasNext()) {
            C3785a c3785aRemove2 = this.f7559b.remove(it2.next());
            if (c3785aRemove2 != null) {
                arrayList.add(c3785aRemove2);
            }
        }
        for (String str : list) {
            this.f7560c.remove(str);
            this.f7561d.remove(str);
            this.f7562e.remove(str);
        }
        return arrayList;
    }

    /* renamed from: a */
    public void m8319a(C3785a c3785a) {
        ConcurrentHashMap<String, C3785a> concurrentHashMap;
        if (c3785a.m8057b() == RequestIpType.v4.ordinal()) {
            concurrentHashMap = this.f7558a;
        } else if (c3785a.m8057b() != RequestIpType.v6.ordinal()) {
            return;
        } else {
            concurrentHashMap = this.f7559b;
        }
        concurrentHashMap.put(c3785a.m8064c(), c3785a);
    }

    /* renamed from: a */
    private void m8311a(String str, RequestIpType requestIpType, C3784a c3784a) {
        ConcurrentHashMap<String, C3784a> concurrentHashMap;
        if (c3784a != null) {
            int i9 = a.f7563a[requestIpType.ordinal()];
            if (i9 == 1) {
                concurrentHashMap = this.f7561d;
            } else if (i9 == 2) {
                concurrentHashMap = this.f7560c;
            } else if (i9 != 3) {
                return;
            } else {
                concurrentHashMap = this.f7562e;
            }
            concurrentHashMap.put(str, c3784a);
        }
    }
}
