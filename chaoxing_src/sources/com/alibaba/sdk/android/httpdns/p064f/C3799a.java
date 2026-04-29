package com.alibaba.sdk.android.httpdns.p064f;

import com.alibaba.sdk.android.httpdns.RequestIpType;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.sdk.android.httpdns.f.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3799a {

    /* renamed from: a */
    private final Object f7380a = new Object();

    /* renamed from: a */
    private final b f7379a = new b(null);

    /* renamed from: a */
    private final HashMap<String, b> f7381a = new HashMap<>();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.sdk.android.httpdns.f.a$b */
    public static class b {

        /* renamed from: a */
        private final Object f7383a;

        /* renamed from: a */
        private final HashMap<String, CountDownLatch> f7384a;

        /* renamed from: a */
        private final HashSet<String> f7385a;

        /* renamed from: b */
        private final HashMap<String, CountDownLatch> f7386b;

        /* renamed from: b */
        private final HashSet<String> f7387b;

        /* renamed from: c */
        private final HashMap<String, CountDownLatch> f7388c;

        /* renamed from: c */
        private final HashSet<String> f7389c;

        private b() {
            this.f7385a = new HashSet<>();
            this.f7387b = new HashSet<>();
            this.f7389c = new HashSet<>();
            this.f7384a = new HashMap<>();
            this.f7386b = new HashMap<>();
            this.f7388c = new HashMap<>();
            this.f7383a = new Object();
        }

        /* renamed from: a */
        private CountDownLatch m8121a(String str, RequestIpType requestIpType) {
            HashMap<String, CountDownLatch> map;
            int i9 = a.f7382a[requestIpType.ordinal()];
            if (i9 == 1) {
                map = this.f7384a;
            } else if (i9 == 2) {
                map = this.f7386b;
            } else {
                if (i9 != 3) {
                    return null;
                }
                map = this.f7388c;
            }
            return map.get(str);
        }

        public /* synthetic */ b(a aVar) {
            this();
        }

        /* renamed from: b */
        private void m8123b(String str, HashMap<String, CountDownLatch> map) {
            map.put(str, new CountDownLatch(1));
        }

        /* renamed from: a */
        public void m8124a(String str, RequestIpType requestIpType) {
            HashMap<String, CountDownLatch> map;
            int i9 = a.f7382a[requestIpType.ordinal()];
            if (i9 == 1) {
                this.f7385a.remove(str);
                map = this.f7384a;
            } else if (i9 == 2) {
                this.f7387b.remove(str);
                map = this.f7386b;
            } else {
                if (i9 != 3) {
                    return;
                }
                this.f7389c.remove(str);
                map = this.f7388c;
            }
            m8122a(str, map);
        }

        /* renamed from: a */
        private void m8122a(String str, HashMap<String, CountDownLatch> map) {
            CountDownLatch countDownLatch = map.get(str);
            if (countDownLatch != null) {
                countDownLatch.countDown();
            }
        }

        /* renamed from: a */
        public boolean m8125a(String str, RequestIpType requestIpType) {
            if (requestIpType == RequestIpType.both) {
                if (this.f7389c.contains(str)) {
                    return false;
                }
                synchronized (this.f7383a) {
                    try {
                        if (this.f7389c.contains(str)) {
                            return false;
                        }
                        this.f7389c.add(str);
                        m8123b(str, this.f7388c);
                        return true;
                    } finally {
                    }
                }
            }
            if (requestIpType == RequestIpType.v4) {
                if (this.f7385a.contains(str)) {
                    return false;
                }
                synchronized (this.f7383a) {
                    try {
                        if (this.f7385a.contains(str)) {
                            return false;
                        }
                        this.f7385a.add(str);
                        m8123b(str, this.f7384a);
                        return true;
                    } finally {
                    }
                }
            }
            if (requestIpType != RequestIpType.v6 || this.f7387b.contains(str)) {
                return false;
            }
            synchronized (this.f7383a) {
                try {
                    if (this.f7387b.contains(str)) {
                        return false;
                    }
                    this.f7387b.add(str);
                    m8123b(str, this.f7386b);
                    return true;
                } finally {
                }
            }
        }

        /* renamed from: a */
        public boolean m8126a(String str, RequestIpType requestIpType, long j9, TimeUnit timeUnit) {
            CountDownLatch countDownLatchM8121a = m8121a(str, requestIpType);
            if (countDownLatchM8121a != null) {
                return countDownLatchM8121a.await(j9, timeUnit);
            }
            return true;
        }
    }

    /* renamed from: a */
    private b m8117a(String str) {
        b bVar;
        if (str == null || str.isEmpty()) {
            return this.f7379a;
        }
        b bVar2 = this.f7381a.get(str);
        if (bVar2 != null) {
            return bVar2;
        }
        synchronized (this.f7380a) {
            try {
                bVar = this.f7381a.get(str);
                if (bVar == null) {
                    bVar = new b(null);
                    this.f7381a.put(str, bVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return bVar;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.sdk.android.httpdns.f.a$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        static final /* synthetic */ int[] f7382a;

        static {
            int[] iArr = new int[RequestIpType.values().length];
            f7382a = iArr;
            try {
                iArr[RequestIpType.v4.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f7382a[RequestIpType.v6.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f7382a[RequestIpType.both.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* renamed from: a */
    public void m8118a(String str, RequestIpType requestIpType, String str2) {
        m8117a(str2).m8124a(str, requestIpType);
    }

    /* renamed from: a */
    public boolean m8119a(String str, RequestIpType requestIpType, String str2) {
        return m8117a(str2).m8125a(str, requestIpType);
    }

    /* renamed from: a */
    public boolean m8120a(String str, RequestIpType requestIpType, String str2, long j9, TimeUnit timeUnit) {
        return m8117a(str2).m8126a(str, requestIpType, j9, timeUnit);
    }
}
