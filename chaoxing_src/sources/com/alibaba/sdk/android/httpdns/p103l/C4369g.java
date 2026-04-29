package com.alibaba.sdk.android.httpdns.p103l;

import com.alibaba.sdk.android.httpdns.RequestIpType;
import com.alibaba.sdk.android.httpdns.p092a.C4310a;
import com.alibaba.sdk.android.httpdns.p093b.C4311a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.sdk.android.httpdns.l.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4369g {

    /* renamed from: a */
    private final ConcurrentHashMap<String, C4311a> f9285a = new ConcurrentHashMap<>();

    /* renamed from: b */
    private final ConcurrentHashMap<String, C4311a> f9286b = new ConcurrentHashMap<>();

    /* renamed from: c */
    private final ConcurrentHashMap<String, C4310a> f9287c = new ConcurrentHashMap<>();

    /* renamed from: d */
    private final ConcurrentHashMap<String, C4310a> f9288d = new ConcurrentHashMap<>();

    /* renamed from: e */
    private final ConcurrentHashMap<String, C4310a> f9289e = new ConcurrentHashMap<>();

    /* renamed from: a */
    public C4310a m11595a(String str, RequestIpType requestIpType) {
        C4310a c4310aM11592a = m11592a(str, requestIpType, m11594b(str, requestIpType));
        m11593a(str, requestIpType, c4310aM11592a);
        return c4310aM11592a;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.sdk.android.httpdns.l.g$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        static final /* synthetic */ int[] f9290a;

        static {
            int[] iArr = new int[RequestIpType.values().length];
            f9290a = iArr;
            try {
                iArr[RequestIpType.v6.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9290a[RequestIpType.v4.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f9290a[RequestIpType.both.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* renamed from: a */
    private C4310a m11592a(String str, RequestIpType requestIpType, C4310a c4310a) {
        C4311a c4311a;
        int i11 = a.f9290a[requestIpType.ordinal()];
        if (i11 == 1) {
            c4311a = this.f9286b.get(str);
            if (c4311a != null) {
                if (c4310a == null) {
                    c4310a = new C4310a(str);
                }
                c4310a.m11323a(c4311a);
            }
        } else if (i11 != 2) {
            C4311a c4311a2 = this.f9285a.get(str);
            C4311a c4311a3 = this.f9286b.get(str);
            if (c4311a2 != null && c4311a3 != null) {
                if (c4310a == null) {
                    c4310a = new C4310a(str);
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(c4311a2);
                arrayList.add(c4311a3);
                c4310a.m11324a(arrayList);
                return c4310a;
            }
        } else {
            c4311a = this.f9285a.get(str);
            if (c4311a != null) {
                if (c4310a == null) {
                    c4310a = new C4310a(str);
                }
                c4310a.m11323a(c4311a);
            }
        }
        return c4310a;
    }

    /* renamed from: b */
    private C4310a m11594b(String str, RequestIpType requestIpType) {
        ConcurrentHashMap<String, C4310a> concurrentHashMap;
        int i11 = a.f9290a[requestIpType.ordinal()];
        if (i11 == 1) {
            concurrentHashMap = this.f9288d;
        } else if (i11 == 2) {
            concurrentHashMap = this.f9287c;
        } else {
            if (i11 != 3) {
                return null;
            }
            concurrentHashMap = this.f9289e;
        }
        return concurrentHashMap.get(str);
    }

    /* renamed from: a */
    public C4311a m11596a(String str, RequestIpType requestIpType, String[] strArr) {
        int i11 = a.f9290a[requestIpType.ordinal()];
        if (i11 == 1) {
            C4311a c4311a = this.f9286b.get(str);
            if (c4311a == null) {
                return null;
            }
            c4311a.m11336a(strArr);
            return c4311a;
        }
        if (i11 != 2) {
            throw new IllegalStateException("type should be v4 or b6");
        }
        C4311a c4311a2 = this.f9285a.get(str);
        if (c4311a2 == null) {
            return null;
        }
        c4311a2.m11336a(strArr);
        return c4311a2;
    }

    /* renamed from: a */
    public C4311a m11597a(String str, String str2, RequestIpType requestIpType, String str3, String str4, String[] strArr, int i11, String str5) {
        C4311a c4311a;
        C4311a c4311aM11328a;
        ConcurrentHashMap<String, C4311a> concurrentHashMap;
        int i12 = a.f9290a[requestIpType.ordinal()];
        if (i12 == 1) {
            c4311a = this.f9286b.get(str2);
            if (c4311a == null) {
                c4311aM11328a = C4311a.m11328a(str, str2, requestIpType, str3, str4, strArr, i11, str5);
                concurrentHashMap = this.f9286b;
                concurrentHashMap.put(str2, c4311aM11328a);
                return c4311aM11328a;
            }
            c4311a.m11349d(str);
            c4311a.m11343b(System.currentTimeMillis());
            c4311a.m11336a(strArr);
            c4311a.m11332a(i11);
            c4311a.m11344b(str3);
            c4311a.m11335a(false);
            c4311a.m11351e(str5);
            return c4311a;
        }
        if (i12 != 2) {
            throw new IllegalStateException("type should be v4 or b6");
        }
        c4311a = this.f9285a.get(str2);
        if (c4311a == null) {
            c4311aM11328a = C4311a.m11328a(str, str2, requestIpType, str3, str4, strArr, i11, str5);
            concurrentHashMap = this.f9285a;
            concurrentHashMap.put(str2, c4311aM11328a);
            return c4311aM11328a;
        }
        c4311a.m11349d(str);
        c4311a.m11343b(System.currentTimeMillis());
        c4311a.m11336a(strArr);
        c4311a.m11332a(i11);
        c4311a.m11344b(str3);
        c4311a.m11335a(false);
        c4311a.m11351e(str5);
        return c4311a;
    }

    /* renamed from: a */
    public HashMap<String, RequestIpType> m11598a() {
        HashMap<String, RequestIpType> map = new HashMap<>();
        for (C4311a c4311a : this.f9285a.values()) {
            if (c4311a.m11338a() != null && c4311a.m11338a().length > 0) {
                map.put(c4311a.m11346c(), RequestIpType.v4);
            }
        }
        for (C4311a c4311a2 : this.f9286b.values()) {
            if (c4311a2.m11338a() != null && c4311a2.m11338a().length > 0) {
                map.put(c4311a2.m11346c(), map.get(c4311a2.m11346c()) == null ? RequestIpType.v6 : RequestIpType.both);
            }
        }
        return map;
    }

    /* renamed from: a */
    public List<C4311a> m11599a() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f9285a.values());
        arrayList.addAll(this.f9286b.values());
        this.f9285a.clear();
        this.f9286b.clear();
        this.f9287c.clear();
        this.f9288d.clear();
        this.f9289e.clear();
        return arrayList;
    }

    /* renamed from: a */
    public List<C4311a> m11600a(List<String> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            C4311a c4311aRemove = this.f9285a.remove(it.next());
            if (c4311aRemove != null) {
                arrayList.add(c4311aRemove);
            }
        }
        Iterator<String> it2 = list.iterator();
        while (it2.hasNext()) {
            C4311a c4311aRemove2 = this.f9286b.remove(it2.next());
            if (c4311aRemove2 != null) {
                arrayList.add(c4311aRemove2);
            }
        }
        for (String str : list) {
            this.f9287c.remove(str);
            this.f9288d.remove(str);
            this.f9289e.remove(str);
        }
        return arrayList;
    }

    /* renamed from: a */
    public void m11601a(C4311a c4311a) {
        ConcurrentHashMap<String, C4311a> concurrentHashMap;
        if (c4311a.m11339b() == RequestIpType.v4.ordinal()) {
            concurrentHashMap = this.f9285a;
        } else if (c4311a.m11339b() != RequestIpType.v6.ordinal()) {
            return;
        } else {
            concurrentHashMap = this.f9286b;
        }
        concurrentHashMap.put(c4311a.m11346c(), c4311a);
    }

    /* renamed from: a */
    private void m11593a(String str, RequestIpType requestIpType, C4310a c4310a) {
        ConcurrentHashMap<String, C4310a> concurrentHashMap;
        if (c4310a != null) {
            int i11 = a.f9290a[requestIpType.ordinal()];
            if (i11 == 1) {
                concurrentHashMap = this.f9288d;
            } else if (i11 == 2) {
                concurrentHashMap = this.f9287c;
            } else if (i11 != 3) {
                return;
            } else {
                concurrentHashMap = this.f9289e;
            }
            concurrentHashMap.put(str, c4310a);
        }
    }
}
