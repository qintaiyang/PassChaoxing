package com.alibaba.sdk.android.httpdns.p097f;

import com.alibaba.sdk.android.httpdns.RequestIpType;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.sdk.android.httpdns.f.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4325a {

    /* renamed from: a */
    private final Object f9107a = new Object();

    /* renamed from: a */
    private final b f9106a = new b(null);

    /* renamed from: a */
    private final HashMap<String, b> f9108a = new HashMap<>();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.sdk.android.httpdns.f.a$b */
    public static class b {

        /* renamed from: a */
        private final Object f9110a;

        /* renamed from: a */
        private final HashMap<String, CountDownLatch> f9111a;

        /* renamed from: a */
        private final HashSet<String> f9112a;

        /* renamed from: b */
        private final HashMap<String, CountDownLatch> f9113b;

        /* renamed from: b */
        private final HashSet<String> f9114b;

        /* renamed from: c */
        private final HashMap<String, CountDownLatch> f9115c;

        /* renamed from: c */
        private final HashSet<String> f9116c;

        private b() {
            this.f9112a = new HashSet<>();
            this.f9114b = new HashSet<>();
            this.f9116c = new HashSet<>();
            this.f9111a = new HashMap<>();
            this.f9113b = new HashMap<>();
            this.f9115c = new HashMap<>();
            this.f9110a = new Object();
        }

        /* renamed from: a */
        private CountDownLatch m11403a(String str, RequestIpType requestIpType) {
            HashMap<String, CountDownLatch> map;
            int i11 = a.f9109a[requestIpType.ordinal()];
            if (i11 == 1) {
                map = this.f9111a;
            } else if (i11 == 2) {
                map = this.f9113b;
            } else {
                if (i11 != 3) {
                    return null;
                }
                map = this.f9115c;
            }
            return map.get(str);
        }

        public /* synthetic */ b(a aVar) {
            this();
        }

        /* renamed from: b */
        private void m11405b(String str, HashMap<String, CountDownLatch> map) {
            map.put(str, new CountDownLatch(1));
        }

        /* renamed from: a */
        public void m11406a(String str, RequestIpType requestIpType) {
            HashMap<String, CountDownLatch> map;
            int i11 = a.f9109a[requestIpType.ordinal()];
            if (i11 == 1) {
                this.f9112a.remove(str);
                map = this.f9111a;
            } else if (i11 == 2) {
                this.f9114b.remove(str);
                map = this.f9113b;
            } else {
                if (i11 != 3) {
                    return;
                }
                this.f9116c.remove(str);
                map = this.f9115c;
            }
            m11404a(str, map);
        }

        /* renamed from: a */
        private void m11404a(String str, HashMap<String, CountDownLatch> map) {
            CountDownLatch countDownLatch = map.get(str);
            if (countDownLatch != null) {
                countDownLatch.countDown();
            }
        }

        /* renamed from: a */
        public boolean m11407a(String str, RequestIpType requestIpType) {
            if (requestIpType == RequestIpType.both) {
                if (this.f9116c.contains(str)) {
                    return false;
                }
                synchronized (this.f9110a) {
                    try {
                        if (this.f9116c.contains(str)) {
                            return false;
                        }
                        this.f9116c.add(str);
                        m11405b(str, this.f9115c);
                        return true;
                    } finally {
                    }
                }
            }
            if (requestIpType == RequestIpType.v4) {
                if (this.f9112a.contains(str)) {
                    return false;
                }
                synchronized (this.f9110a) {
                    try {
                        if (this.f9112a.contains(str)) {
                            return false;
                        }
                        this.f9112a.add(str);
                        m11405b(str, this.f9111a);
                        return true;
                    } finally {
                    }
                }
            }
            if (requestIpType != RequestIpType.v6 || this.f9114b.contains(str)) {
                return false;
            }
            synchronized (this.f9110a) {
                try {
                    if (this.f9114b.contains(str)) {
                        return false;
                    }
                    this.f9114b.add(str);
                    m11405b(str, this.f9113b);
                    return true;
                } finally {
                }
            }
        }

        /* renamed from: a */
        public boolean m11408a(String str, RequestIpType requestIpType, long j11, TimeUnit timeUnit) {
            CountDownLatch countDownLatchM11403a = m11403a(str, requestIpType);
            if (countDownLatchM11403a != null) {
                return countDownLatchM11403a.await(j11, timeUnit);
            }
            return true;
        }
    }

    /* renamed from: a */
    private b m11399a(String str) {
        b bVar;
        if (str == null || str.isEmpty()) {
            return this.f9106a;
        }
        b bVar2 = this.f9108a.get(str);
        if (bVar2 != null) {
            return bVar2;
        }
        synchronized (this.f9107a) {
            try {
                bVar = this.f9108a.get(str);
                if (bVar == null) {
                    bVar = new b(null);
                    this.f9108a.put(str, bVar);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return bVar;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.sdk.android.httpdns.f.a$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        static final /* synthetic */ int[] f9109a;

        static {
            int[] iArr = new int[RequestIpType.values().length];
            f9109a = iArr;
            try {
                iArr[RequestIpType.v4.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9109a[RequestIpType.v6.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f9109a[RequestIpType.both.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* renamed from: a */
    public void m11400a(String str, RequestIpType requestIpType, String str2) {
        m11399a(str2).m11406a(str, requestIpType);
    }

    /* renamed from: a */
    public boolean m11401a(String str, RequestIpType requestIpType, String str2) {
        return m11399a(str2).m11407a(str, requestIpType);
    }

    /* renamed from: a */
    public boolean m11402a(String str, RequestIpType requestIpType, String str2, long j11, TimeUnit timeUnit) {
        return m11399a(str2).m11408a(str, requestIpType, j11, timeUnit);
    }
}
