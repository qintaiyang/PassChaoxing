package com.huawei.hms.scankit.p319p;

import android.os.Bundle;
import android.util.SparseArray;
import com.huawei.hms.feature.DynamicModuleInitializer;
import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import com.huawei.hms.hmsscankit.DetailRect;
import com.huawei.hms.p317ml.scan.HmsScan;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.huawei.hms.utils.FileUtil;
import com.xiaomi.mipush.sdk.Constants;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.TimeZone;
import java.util.Timer;
import java.util.TimerTask;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import p064cb.C3173d;
import p1136yw.C41784a;
import p774n2.C37850f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.w3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27791w3 extends AbstractC27773u3 {

    /* renamed from: h */
    private volatile String f104834h;

    /* renamed from: i */
    private volatile String f104835i;

    /* renamed from: j */
    private boolean f104836j;

    /* renamed from: k */
    private volatile long f104837k;

    /* renamed from: l */
    public d f104838l;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.scankit.p.w3$a */
    public class a extends SimpleDateFormat {
        public a(String str) {
            super(str);
            setTimeZone(TimeZone.getTimeZone(C41784a.f151568a));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.scankit.p.w3$b */
    public class b extends SimpleDateFormat {
        public b(String str) {
            super(str);
            setTimeZone(TimeZone.getTimeZone(C41784a.f151568a));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.scankit.p.w3$c */
    public static class c {

        /* renamed from: a */
        private int f104841a;

        /* renamed from: b */
        private String f104842b;

        /* renamed from: c */
        private String f104843c;

        /* renamed from: d */
        private long f104844d;

        /* renamed from: e */
        private long f104845e;

        /* renamed from: f */
        private String f104846f;

        /* renamed from: g */
        private String f104847g;

        /* renamed from: h */
        private boolean f104848h;

        /* renamed from: i */
        private int f104849i;

        /* renamed from: j */
        private boolean f104850j;

        public /* synthetic */ c(long j11, String str, String str2, boolean z11, int i11, int i12, a aVar) {
            this(j11, str, str2, z11, i11, i12);
        }

        private c(long j11, String str, String str2, boolean z11, int i11, int i12) {
            this.f104844d = j11;
            this.f104842b = str;
            this.f104843c = str2;
            this.f104848h = z11;
            this.f104849i = i11;
            this.f104841a = i12;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public c m112238b(String str) {
            this.f104847g = str;
            return this;
        }

        /* renamed from: a */
        public c m112248a(int i11) {
            this.f104841a = i11;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public c m112230a(long j11) {
            this.f104845e = j11;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public c m112235a(boolean z11) {
            this.f104850j = z11;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public c m112234a(String str) {
            this.f104846f = str;
            return this;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.scankit.p.w3$d */
    public class d {

        /* renamed from: a */
        private String f104851a = d.class.getSimpleName();

        /* renamed from: b */
        public Timer f104852b = new Timer();

        /* renamed from: c */
        private volatile boolean f104853c = true;

        /* renamed from: d */
        private List<c> f104854d = new ArrayList(10);

        /* renamed from: e */
        private List<c> f104855e = new ArrayList(10);

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.huawei.hms.scankit.p.w3$d$a */
        public class a extends TimerTask {
            public a() {
            }

            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                try {
                    d.this.f104853c = true;
                    d.this.m112249a();
                } catch (Exception unused) {
                    C27718o4.m111792b(d.this.f104851a, "onLog Exception");
                }
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.huawei.hms.scankit.p.w3$d$b */
        public class b {

            /* renamed from: a */
            private StringBuilder f104858a;

            /* renamed from: b */
            private AtomicInteger[] f104859b;

            /* renamed from: c */
            private String[] f104860c;

            /* renamed from: d */
            private long[] f104861d;

            private b() {
                this.f104858a = new StringBuilder(100);
                this.f104859b = new AtomicInteger[]{new AtomicInteger(), new AtomicInteger(), new AtomicInteger(), new AtomicInteger(), new AtomicInteger(), new AtomicInteger(), new AtomicInteger()};
                this.f104860c = new String[]{"lt10K:", "lt100K:", "lt1M:", "lt3M:", "lt10M:", "lt40M:", "gt40M:"};
                this.f104861d = new long[]{FileUtil.LOCAL_REPORT_FILE_MAX_SIZE, 102400, 1048576, 3145728, C3173d.f3844a, 41943040, Long.MAX_VALUE};
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* renamed from: a */
            public String m112257a() {
                StringBuilder sb2 = this.f104858a;
                sb2.delete(0, sb2.length());
                this.f104858a.append("{");
                for (int i11 = 0; i11 < this.f104859b.length; i11++) {
                    this.f104858a.append(this.f104860c[i11]);
                    this.f104858a.append(this.f104859b[i11]);
                    this.f104858a.append(",");
                }
                this.f104858a.replace(r0.length() - 1, this.f104858a.length(), C37850f.f139769d);
                return this.f104858a.toString();
            }

            public /* synthetic */ b(d dVar, a aVar) {
                this();
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* renamed from: a */
            public void m112259a(int i11) {
                int i12 = 0;
                while (true) {
                    AtomicInteger[] atomicIntegerArr = this.f104859b;
                    if (i12 >= atomicIntegerArr.length) {
                        return;
                    }
                    if (i11 <= this.f104861d[i12]) {
                        atomicIntegerArr[i12].addAndGet(1);
                        return;
                    }
                    i12++;
                }
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.huawei.hms.scankit.p.w3$d$c */
        public class c {

            /* renamed from: a */
            private StringBuilder f104863a;

            /* renamed from: b */
            private SparseArray<AtomicInteger> f104864b;

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            /* renamed from: com.huawei.hms.scankit.p.w3$d$c$a */
            public class a extends SparseArray<AtomicInteger> {
                public a() {
                    put(0, new AtomicInteger());
                }
            }

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            /* renamed from: com.huawei.hms.scankit.p.w3$d$c$b */
            public class b extends AtomicInteger {
                public b() {
                    addAndGet(1);
                }
            }

            private c() {
                this.f104863a = new StringBuilder(60);
                this.f104864b = new a();
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* renamed from: a */
            public void m112263a(int i11) {
                if (this.f104864b.get(i11) == null) {
                    this.f104864b.put(i11, new b());
                } else {
                    this.f104864b.get(i11).addAndGet(1);
                }
            }

            public /* synthetic */ c(d dVar, a aVar) {
                this();
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* renamed from: a */
            public String m112261a() {
                StringBuilder sb2 = this.f104863a;
                sb2.delete(0, sb2.length());
                this.f104863a.append("{");
                for (int i11 = 0; i11 < this.f104864b.size(); i11++) {
                    this.f104863a.append(this.f104864b.keyAt(i11));
                    this.f104863a.append(Constants.COLON_SEPARATOR);
                    this.f104863a.append(this.f104864b.valueAt(i11));
                    this.f104863a.append(",");
                }
                this.f104863a.replace(r0.length() - 1, this.f104863a.length(), C37850f.f139769d);
                return this.f104863a.toString();
            }
        }

        public d() {
        }

        /* renamed from: b */
        public void m112256b() {
            Timer timer = this.f104852b;
            if (timer != null) {
                timer.cancel();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m112250a(c cVar) {
            if (this.f104854d.size() > 100) {
                return;
            }
            synchronized (this) {
                try {
                    this.f104854d.add(cVar);
                    if (this.f104853c) {
                        this.f104853c = false;
                        this.f104852b.schedule(new a(), 1000L);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m112249a() {
            if (this.f104854d.size() > 0) {
                synchronized (this) {
                    List<c> list = this.f104854d;
                    List<c> list2 = this.f104855e;
                    this.f104854d = list2;
                    this.f104855e = list;
                    list2.clear();
                }
                m112253a(this.f104855e);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r24v2, types: [java.lang.Boolean] */
        /* renamed from: a */
        private void m112253a(List<c> list) {
            HashSet<String> hashSet = new HashSet();
            Iterator<c> it = list.iterator();
            while (it.hasNext()) {
                hashSet.add(it.next().f104843c);
            }
            for (String str : hashSet) {
                a aVar = null;
                c cVar = new c(this, aVar);
                b bVar = new b(this, aVar);
                String str2 = "";
                long j11 = Long.MIN_VALUE;
                long j12 = 0;
                long j13 = 0;
                long j14 = 0;
                long j15 = 0;
                long j16 = Long.MAX_VALUE;
                String str3 = "";
                String str4 = str3;
                for (c cVar2 : list) {
                    str2 = cVar2.f104842b;
                    str3 = cVar2.f104846f;
                    str4 = cVar2.f104847g;
                    ?? ValueOf = Boolean.valueOf(cVar2.f104848h);
                    j13 += cVar2.f104845e - cVar2.f104844d;
                    cVar.m112263a(cVar2.f104841a);
                    bVar.m112259a(cVar2.f104849i);
                    j12++;
                    if (cVar2.f104850j) {
                        j15++;
                    }
                    if (cVar2.f104841a != 0) {
                        j14++;
                    }
                    if (cVar2.f104845e - cVar2.f104844d < j16) {
                        j16 = cVar2.f104845e - cVar2.f104844d;
                    }
                    if (cVar2.f104845e - cVar2.f104844d > j11) {
                        j11 = cVar2.f104845e - cVar2.f104844d;
                    }
                    aVar = ValueOf;
                }
                LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<>();
                C27791w3.this.m112143g();
                linkedHashMap.putAll(C27791w3.this.f104762b);
                linkedHashMap.put("result", cVar.m112261a());
                linkedHashMap.put("imgSizeHistogram", bVar.m112257a());
                linkedHashMap.put("callTime", str2);
                linkedHashMap.put(HiAnalyticsConstant.HaKey.BI_KEY_TRANSID, str);
                if (j12 != 0) {
                    j13 /= j12;
                }
                linkedHashMap.put(WiseOpenHianalyticsData.UNION_COSTTIME, String.valueOf(j13));
                linkedHashMap.put("allCnt", String.valueOf(j12));
                linkedHashMap.put("failCnt", String.valueOf(j14));
                linkedHashMap.put("codeCnt", String.valueOf(j15));
                linkedHashMap.put("scanType", str3);
                linkedHashMap.put("sceneType", str4);
                linkedHashMap.put("min", String.valueOf(j16));
                linkedHashMap.put("max", String.valueOf(j11));
                linkedHashMap.put("algPhotoMode", String.valueOf(aVar));
                C27578a4.m111023b().m111027b("60001", linkedHashMap);
            }
        }
    }

    /* renamed from: a */
    public void m112228a(String str) {
        this.f104762b.put("algapi", str);
    }

    /* renamed from: a */
    public c m112227a(boolean z11, int i11) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            if (this.f104836j) {
                return new c(jCurrentTimeMillis, new a("yyyyMMddHHmmss.SSS").format(Long.valueOf(jCurrentTimeMillis)), UUID.randomUUID().toString(), z11, i11, 0, null);
            }
            if (jCurrentTimeMillis - this.f104837k > 1500) {
                String str = new b("yyyyMMddHHmmss.SSS").format(Long.valueOf(jCurrentTimeMillis));
                String string = UUID.randomUUID().toString();
                if (jCurrentTimeMillis - this.f104837k > 1500) {
                    this.f104834h = str;
                    this.f104835i = string;
                    this.f104837k = jCurrentTimeMillis;
                }
            }
            return new c(jCurrentTimeMillis, this.f104834h, this.f104835i, z11, i11, 0, null);
        } catch (Exception unused) {
            C27718o4.m111792b("HaLog6001", "exception happens");
            return new c(jCurrentTimeMillis, this.f104834h, this.f104835i, z11, i11, 0, null);
        }
    }

    public C27791w3(Bundle bundle, String str) {
        super(bundle, DynamicModuleInitializer.getContext().getApplicationContext());
        this.f104836j = false;
        this.f104838l = new d();
        this.f104762b.put("apiName", str);
        if (DetailRect.PHOTO_MODE.equals(str)) {
            this.f104836j = true;
        }
    }

    /* renamed from: a */
    public void m112229a(HmsScan[] hmsScanArr, c cVar) {
        try {
            String str = AbstractC27773u3.f104757d;
            String strM112136b = AbstractC27773u3.f104758e;
            if (m112142a()) {
                boolean z11 = false;
                int i11 = 0;
                z11 = false;
                if (hmsScanArr != null && hmsScanArr.length > 0) {
                    int length = hmsScanArr.length;
                    while (i11 < length) {
                        HmsScan hmsScan = hmsScanArr[i11];
                        String strM112133a = AbstractC27773u3.m112133a(hmsScan.scanType);
                        i11++;
                        strM112136b = AbstractC27773u3.m112136b(hmsScan.scanTypeForm);
                        str = strM112133a;
                    }
                    z11 = true;
                }
                this.f104838l.m112250a(cVar.m112230a(System.currentTimeMillis()).m112235a(z11).m112234a(str).m112238b(strM112136b));
                this.f104837k = cVar.f104845e;
            }
        } catch (NullPointerException unused) {
            C27718o4.m111792b("HaLog60001", "nullPoint");
        } catch (Exception unused2) {
            C27718o4.m111792b("HaLog60001", "logEnd Exception");
        }
    }
}
