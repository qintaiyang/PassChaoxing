package com.baidu.location.indoor;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.location.Location;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import com.baidu.location.BDLocation;
import com.baidu.location.Jni;
import com.baidu.location.PoiRegion;
import com.baidu.location.ServiceC4716f;
import com.baidu.location.indoor.C4807a;
import com.baidu.location.indoor.C4812f;
import com.baidu.location.indoor.C4817k;
import com.baidu.location.indoor.C4819m;
import com.baidu.location.indoor.mapversion.p146a.C4821a;
import com.baidu.location.indoor.mapversion.p147b.C4822a;
import com.baidu.location.indoor.mapversion.p147b.C4823b;
import com.baidu.location.p135b.C4673b;
import com.baidu.location.p135b.C4679e;
import com.baidu.location.p135b.C4688m;
import com.baidu.location.p135b.C4695t;
import com.baidu.location.p135b.C4698w;
import com.baidu.location.p136c.C4702a;
import com.baidu.location.p139f.C4764d;
import com.baidu.location.p139f.C4768f;
import com.baidu.location.p139f.C4776k;
import com.baidu.location.p143h.AbstractC4804g;
import com.baidu.location.p143h.C4797b;
import com.baidu.location.p143h.C4801d;
import com.baidu.location.p143h.C4806i;
import com.googlecode.mp4parser.boxes.dece.BaseLocationBox;
import com.networkbench.agent.impl.NBSSpanMetricUnit;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import com.xiaomi.mipush.sdk.Constants;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.ConcurrentModificationException;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import org.json.JSONObject;
import p929rq.C39598f;

/* renamed from: com.baidu.location.indoor.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4814h implements SensorEventListener {

    /* renamed from: A */
    private int f12055A;

    /* renamed from: B */
    private int f12056B;

    /* renamed from: C */
    private C4811e<String> f12057C;

    /* renamed from: D */
    private int f12058D;

    /* renamed from: E */
    private C4811e<String> f12059E;

    /* renamed from: F */
    private double f12060F;

    /* renamed from: G */
    private double f12061G;

    /* renamed from: H */
    private double f12062H;

    /* renamed from: I */
    private boolean f12063I;

    /* renamed from: J */
    private boolean f12064J;

    /* renamed from: K */
    private List<i> f12065K;

    /* renamed from: L */
    private int f12066L;

    /* renamed from: M */
    private int f12067M;

    /* renamed from: N */
    private int f12068N;

    /* renamed from: O */
    private C4807a f12069O;

    /* renamed from: P */
    private String f12070P;

    /* renamed from: Q */
    private C4812f f12071Q;

    /* renamed from: R */
    private boolean f12072R;

    /* renamed from: S */
    private boolean f12073S;

    /* renamed from: T */
    private C4819m f12074T;

    /* renamed from: U */
    private C4819m.a f12075U;

    /* renamed from: V */
    private int f12076V;

    /* renamed from: W */
    private BDLocation f12077W;

    /* renamed from: X */
    private boolean f12078X;

    /* renamed from: Y */
    private boolean f12079Y;

    /* renamed from: Z */
    private boolean f12080Z;

    /* renamed from: a */
    public d f12081a;

    /* renamed from: aa */
    private boolean f12082aa;

    /* renamed from: ab */
    private boolean f12083ab;

    /* renamed from: ac */
    private Sensor f12084ac;

    /* renamed from: ad */
    private boolean f12085ad;

    /* renamed from: ae */
    private boolean f12086ae;

    /* renamed from: af */
    private c f12087af;

    /* renamed from: ag */
    private e f12088ag;

    /* renamed from: ah */
    private g f12089ah;

    /* renamed from: ai */
    private b f12090ai;

    /* renamed from: b */
    public SimpleDateFormat f12091b;

    /* renamed from: c */
    private int f12092c;

    /* renamed from: d */
    private boolean f12093d;

    /* renamed from: e */
    private int f12094e;

    /* renamed from: f */
    private boolean f12095f;

    /* renamed from: g */
    private long f12096g;

    /* renamed from: h */
    private volatile boolean f12097h;

    /* renamed from: i */
    private h f12098i;

    /* renamed from: j */
    private j f12099j;

    /* renamed from: k */
    private long f12100k;

    /* renamed from: l */
    private boolean f12101l;

    /* renamed from: m */
    private boolean f12102m;

    /* renamed from: n */
    private long f12103n;

    /* renamed from: o */
    private long f12104o;

    /* renamed from: p */
    private int f12105p;

    /* renamed from: q */
    private String f12106q;

    /* renamed from: r */
    private C4817k.b f12107r;

    /* renamed from: s */
    private int f12108s;

    /* renamed from: t */
    private int f12109t;

    /* renamed from: u */
    private String f12110u;

    /* renamed from: v */
    private String f12111v;

    /* renamed from: w */
    private C4815i f12112w;

    /* renamed from: x */
    private String f12113x;

    /* renamed from: y */
    private String f12114y;

    /* renamed from: z */
    private String f12115z;

    /* renamed from: com.baidu.location.indoor.h$a */
    public class a {
    }

    /* renamed from: com.baidu.location.indoor.h$b */
    public class b {

        /* renamed from: e */
        private ArrayList<Double> f12127e;

        /* renamed from: f */
        private ArrayList<String> f12128f;

        /* renamed from: i */
        private Map<String, Integer> f12131i;

        /* renamed from: a */
        public String f12123a = null;

        /* renamed from: g */
        private Map<String, Double> f12129g = null;

        /* renamed from: h */
        private int f12130h = 0;

        /* renamed from: b */
        public int f12124b = 0;

        /* renamed from: c */
        public String f12125c = null;

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public int m14078a(BDLocation bDLocation) {
            double dDoubleValue = 0.0d;
            Double dValueOf = Double.valueOf(0.0d);
            if (!bDLocation.getBuildingID().equals(this.f12125c)) {
                this.f12125c = bDLocation.getBuildingID();
                m14084a();
            }
            if (m14085b(bDLocation.getRetFields("p_floor")) != 0) {
                this.f12124b = 0;
                return 1;
            }
            try {
                if (this.f12128f.size() == 0) {
                    for (Map.Entry<String, Double> entry : this.f12129g.entrySet()) {
                        this.f12128f.add(entry.getKey());
                        this.f12127e.add(entry.getValue());
                    }
                } else {
                    ArrayList<String> arrayList = new ArrayList<>();
                    ArrayList arrayList2 = new ArrayList();
                    Iterator<String> it = this.f12128f.iterator();
                    while (it.hasNext()) {
                        arrayList.add(it.next());
                        arrayList2.add(dValueOf);
                    }
                    HashMap map = new HashMap();
                    for (Map.Entry<String, Double> entry2 : this.f12129g.entrySet()) {
                        String key = entry2.getKey();
                        Double value = entry2.getValue();
                        map.put(key, value);
                        if (!this.f12128f.contains(key)) {
                            arrayList.add(key);
                            arrayList2.add(value);
                        }
                    }
                    Iterator<Double> it2 = this.f12129g.values().iterator();
                    double dDoubleValue2 = 0.0d;
                    while (it2.hasNext()) {
                        dDoubleValue2 += it2.next().doubleValue();
                    }
                    for (int i11 = 0; i11 < arrayList.size(); i11++) {
                        arrayList2.set(i11, map.containsKey(arrayList.get(i11)) ? (Double) map.get(arrayList.get(i11)) : Double.valueOf((1.0d - dDoubleValue2) / (this.f12130h - map.size())));
                    }
                    ArrayList<Double> arrayList3 = new ArrayList<>();
                    for (int i12 = 0; i12 < arrayList.size(); i12++) {
                        arrayList3.add(dValueOf);
                    }
                    for (int i13 = 0; i13 < this.f12128f.size(); i13++) {
                        Double d11 = this.f12127e.get(i13);
                        ArrayList<Double> arrayListM14083a = m14083a(arrayList, this.f12128f.get(i13));
                        for (int i14 = 0; i14 < arrayList.size(); i14++) {
                            arrayList3.set(i14, Double.valueOf(arrayList3.get(i14).doubleValue() + (d11.doubleValue() * arrayListM14083a.get(i14).doubleValue() * ((Double) arrayList2.get(i14)).doubleValue())));
                        }
                    }
                    this.f12128f = arrayList;
                    this.f12127e = m14082a(arrayList3);
                }
                String str = null;
                for (int i15 = 0; i15 < this.f12128f.size(); i15++) {
                    if (this.f12127e.get(i15).doubleValue() > dDoubleValue) {
                        dDoubleValue = this.f12127e.get(i15).doubleValue();
                        str = this.f12128f.get(i15);
                    }
                }
                this.f12123a = str;
            } catch (Exception unused) {
                this.f12124b = 0;
            }
            this.f12124b = 1;
            return 0;
        }

        /* renamed from: b */
        private int m14085b(String str) {
            try {
                String[] strArrSplit = str.split(";");
                if (strArrSplit.length <= 1) {
                    return 1;
                }
                this.f12130h = Integer.parseInt(strArrSplit[0]);
                this.f12129g = new HashMap();
                for (int i11 = 1; i11 < strArrSplit.length; i11++) {
                    String[] strArrSplit2 = strArrSplit[i11].split(Constants.COLON_SEPARATOR);
                    this.f12129g.put(strArrSplit2[0], Double.valueOf(Double.parseDouble(strArrSplit2[1])));
                }
                return 0;
            } catch (Exception unused) {
                return 1;
            }
        }

        public b() {
            this.f12127e = null;
            this.f12128f = null;
            this.f12131i = null;
            this.f12127e = new ArrayList<>();
            this.f12128f = new ArrayList<>();
            this.f12131i = new HashMap();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public String m14086b() {
            return this.f12123a;
        }

        /* renamed from: a */
        private int m14080a(String str) {
            if (this.f12131i.containsKey(str)) {
                return this.f12131i.get(str).intValue();
            }
            int i11 = 1000;
            try {
                if (str.startsWith("F") || str.startsWith(C39598f.f143720f)) {
                    i11 = Integer.parseInt(str.substring(1)) - 1;
                } else if (str.startsWith(NBSSpanMetricUnit.Byte) || str.startsWith("b")) {
                    i11 = -Integer.parseInt(str.substring(1));
                }
            } catch (Exception unused) {
            }
            this.f12131i.put(str, Integer.valueOf(i11));
            return i11;
        }

        /* renamed from: a */
        private ArrayList<Double> m14082a(ArrayList<Double> arrayList) {
            ArrayList<Double> arrayList2 = new ArrayList<>();
            Double dValueOf = Double.valueOf(0.0d);
            Iterator<Double> it = arrayList.iterator();
            while (it.hasNext()) {
                dValueOf = Double.valueOf(dValueOf.doubleValue() + it.next().doubleValue());
            }
            Iterator<Double> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                arrayList2.add(Double.valueOf(it2.next().doubleValue() / dValueOf.doubleValue()));
            }
            return arrayList2;
        }

        /* renamed from: a */
        private ArrayList<Double> m14083a(ArrayList<String> arrayList, String str) {
            ArrayList<Double> arrayList2 = new ArrayList<>();
            double[] dArr = {180.0d, 10.0d, 1.0d};
            int iM14080a = m14080a(str);
            Iterator<String> it = arrayList.iterator();
            if (iM14080a == 1000) {
                while (it.hasNext()) {
                    arrayList2.add(Double.valueOf(it.next().equals(str) ? dArr[0] : dArr[2]));
                }
            } else {
                while (it.hasNext()) {
                    int iM14080a2 = m14080a(it.next());
                    int i11 = iM14080a2 == 1000 ? 2 : iM14080a > iM14080a2 ? iM14080a - iM14080a2 : iM14080a2 - iM14080a;
                    if (i11 > 2) {
                        i11 = 2;
                    }
                    arrayList2.add(Double.valueOf(dArr[i11]));
                }
            }
            return arrayList2;
        }

        /* renamed from: a */
        private void m14084a() {
            this.f12127e.clear();
            this.f12128f.clear();
            this.f12131i.clear();
        }
    }

    /* renamed from: com.baidu.location.indoor.h$c */
    public class c {

        /* renamed from: d */
        private float f12135d = -0.18181887f;

        /* renamed from: e */
        private float f12136e = -0.90904963f;

        /* renamed from: f */
        private float f12137f = -0.55321634f;

        /* renamed from: g */
        private float f12138g = -0.05259979f;

        /* renamed from: h */
        private float f12139h = 24.0f;

        /* renamed from: i */
        private float f12140i = 8.61f;

        /* renamed from: j */
        private float f12141j = 4.25f;

        /* renamed from: k */
        private float f12142k = 60.39f;

        /* renamed from: l */
        private float f12143l = 15.6f;

        /* renamed from: m */
        private float f12144m = 68.07f;

        /* renamed from: n */
        private float f12145n = 11.61f;

        /* renamed from: a */
        public ArrayList<ArrayList<Float>> f12132a = null;

        /* renamed from: b */
        public double[] f12133b = null;

        /* renamed from: a */
        public double m14087a(double d11, double d12, double d13, double d14) {
            double[] dArrM14088a = m14088a(d12, d13);
            double dAbs = Math.abs(d14 - dArrM14088a[0]);
            return dAbs > dArrM14088a[1] * 2.0d ? d11 + dAbs : d11;
        }

        public c() {
        }

        /* renamed from: a */
        public double[] m14088a(double d11, double d12) {
            return C4702a.m13211a().m13217a(d11, d12);
        }
    }

    @NBSInstrumented
    /* renamed from: com.baidu.location.indoor.h$d */
    public class d extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public d() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (!ServiceC4716f.isServing) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            int i11 = message.what;
            if (i11 == 21) {
                C4814h.this.m14015a(message);
            } else if (i11 == 41) {
                C4814h.this.m14046k();
            } else if (i11 != 801) {
                super.dispatchMessage(message);
            } else {
                C4814h.this.m14016a((BDLocation) message.obj);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: com.baidu.location.indoor.h$e */
    public class e {

        /* renamed from: b */
        private double f12148b = -1.0d;

        /* renamed from: c */
        private long f12149c = 0;

        /* renamed from: d */
        private long f12150d = 0;

        /* renamed from: e */
        private long f12151e = 0;

        /* renamed from: f */
        private long f12152f = 0;

        /* renamed from: g */
        private long f12153g = 0;

        /* renamed from: h */
        private long f12154h = 0;

        /* renamed from: i */
        private long f12155i = 0;

        /* renamed from: j */
        private long f12156j = 0;

        /* renamed from: k */
        private long f12157k = 0;

        /* renamed from: l */
        private double f12158l = 0.0d;

        /* renamed from: m */
        private double f12159m = 0.0d;

        /* renamed from: n */
        private double f12160n = 0.0d;

        /* renamed from: o */
        private double f12161o = 0.0d;

        /* renamed from: p */
        private int f12162p = 0;

        /* renamed from: q */
        private int f12163q = 0;

        /* renamed from: r */
        private C4776k f12164r = null;

        /* renamed from: s */
        private long f12165s = 0;

        /* renamed from: t */
        private int f12166t = 0;

        /* renamed from: u */
        private int f12167u = 0;

        /* renamed from: c */
        private boolean m14101c() {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - this.f12154h < 10000 && jCurrentTimeMillis - this.f12149c > 30000) {
                return false;
            }
            if (jCurrentTimeMillis - this.f12157k >= 10000) {
                return true;
            }
            long j11 = this.f12156j;
            return j11 == 0 || jCurrentTimeMillis - j11 <= 16000 || jCurrentTimeMillis - this.f12149c <= 30000;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: d */
        public void m14103d() {
            long jCurrentTimeMillis = System.currentTimeMillis();
            C4776k c4776kM13749u = C4768f.m13694a().m13749u();
            if (c4776kM13749u.f11639a == null) {
                return;
            }
            C4776k c4776k = this.f12164r;
            if (c4776k == null || !c4776kM13749u.m13784a(c4776k)) {
                if (jCurrentTimeMillis - this.f12165s < 10000) {
                    this.f12150d = jCurrentTimeMillis;
                }
                this.f12165s = jCurrentTimeMillis;
                this.f12164r = c4776kM13749u;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: e */
        public boolean m14105e() {
            if (this.f12167u == 1 || !m14101c() || this.f12148b > 25.0d || System.currentTimeMillis() - this.f12155i > 30000) {
                return false;
            }
            this.f12152f = System.currentTimeMillis();
            return true;
        }

        public e() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m14090a() {
            this.f12148b = -1.0d;
            this.f12149c = 0L;
            this.f12150d = 0L;
            this.f12152f = 0L;
            this.f12153g = 0L;
            this.f12154h = 0L;
            this.f12155i = 0L;
            this.f12156j = 0L;
            this.f12157k = 0L;
            this.f12158l = 0.0d;
            this.f12159m = 0.0d;
            this.f12162p = 0;
            this.f12163q = 0;
            this.f12164r = null;
            this.f12165s = 0L;
            this.f12166t = 0;
            this.f12167u = 0;
            this.f12151e = 0L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public boolean m14100b() {
            System.currentTimeMillis();
            if (C4814h.this.f12101l || this.f12162p < 3) {
                return false;
            }
            if (!C4768f.m13694a().m13744p().contains("&wifio") && C4814h.this.f12092c != 1) {
                return false;
            }
            this.f12167u = 1;
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m14091a(double d11, double d12, double d13, long j11) {
            this.f12156j = j11;
            this.f12167u = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m14092a(Location location, boolean z11) {
            this.f12157k = System.currentTimeMillis();
            double longitude = location.getLongitude();
            double latitude = location.getLatitude();
            double d11 = this.f12158l;
            if (d11 != 0.0d) {
                float[] fArr = new float[2];
                Location.distanceBetween(this.f12159m, d11, latitude, longitude, fArr);
                float f11 = fArr[0];
                if (f11 < 20.0f) {
                    this.f12162p++;
                } else {
                    this.f12162p = 0;
                }
                if (f11 < 5.0f) {
                    this.f12163q++;
                } else {
                    this.f12163q = 0;
                }
            }
            this.f12158l = longitude;
            this.f12159m = latitude;
            if (location.hasSpeed() && location.getSpeed() > 3.0f) {
                this.f12154h = System.currentTimeMillis();
            }
            if (location.getAccuracy() >= 50.0f || z11) {
                this.f12166t = 0;
            } else {
                this.f12166t++;
            }
            if (this.f12166t <= 10 || System.currentTimeMillis() - this.f12149c <= 30000) {
                return;
            }
            C4814h.this.m14069d();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public boolean m14095a(double d11, double d12, double d13) {
            if (!C4814h.this.f12088ag.m14101c()) {
                return true;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j11 = this.f12152f;
            if (j11 != 0 && jCurrentTimeMillis - j11 > 10000) {
                return true;
            }
            if (this.f12163q >= 5 && d13 < 15.0d && jCurrentTimeMillis - this.f12149c > 20000) {
                float[] fArr = new float[2];
                Location.distanceBetween(this.f12161o, this.f12160n, d12, d11, fArr);
                if (fArr[0] > 30.0f) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public boolean m14096a(BDLocation bDLocation, double d11, String str) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.f12155i = jCurrentTimeMillis;
            this.f12148b = d11;
            this.f12160n = bDLocation.getLongitude();
            this.f12161o = bDLocation.getLatitude();
            if (str.equals("wifi")) {
                this.f12149c = jCurrentTimeMillis;
            }
            if (str.equals("gps")) {
                this.f12151e = jCurrentTimeMillis;
            }
            if (m14105e()) {
                this.f12152f = jCurrentTimeMillis;
            }
            C4814h c4814h = C4814h.this;
            c4814h.f12093d = c4814h.m14064a(bDLocation.getLongitude(), bDLocation.getLatitude());
            if (C4814h.this.f12093d || C4814h.this.f12092c == 1) {
                this.f12153g = jCurrentTimeMillis;
            }
            long j11 = this.f12165s;
            if (j11 != 0 && jCurrentTimeMillis - j11 > 30000 && jCurrentTimeMillis - this.f12156j < 10000 && jCurrentTimeMillis - this.f12157k < 10000) {
                return false;
            }
            if (this.f12166t > 10 && jCurrentTimeMillis - this.f12149c > 30000) {
                return false;
            }
            if (jCurrentTimeMillis - this.f12153g > 10000 && jCurrentTimeMillis - this.f12149c > 30000) {
                return false;
            }
            long j12 = this.f12152f;
            return j12 == 0 || jCurrentTimeMillis - j12 <= 60000;
        }
    }

    /* renamed from: com.baidu.location.indoor.h$f */
    public static class f {

        /* renamed from: a */
        private static C4814h f12168a = new C4814h();
    }

    /* renamed from: com.baidu.location.indoor.h$g */
    public class g {

        /* renamed from: a */
        public int f12169a = 10;

        /* renamed from: c */
        private List<a> f12171c = Collections.synchronizedList(new ArrayList());

        /* renamed from: com.baidu.location.indoor.h$g$a */
        public class a {

            /* renamed from: a */
            public double f12172a;

            /* renamed from: b */
            public double f12173b;

            /* renamed from: c */
            public double f12174c;

            public a(double d11, double d12, double d13) {
                this.f12172a = d11;
                this.f12173b = d12;
                this.f12174c = d13;
            }
        }

        public g() {
        }

        /* renamed from: a */
        public void m14112a(BDLocation bDLocation) {
            this.f12171c.add(new a(bDLocation.getLongitude(), bDLocation.getLatitude(), C4814h.this.f12088ag.f12148b));
        }

        public String toString() {
            if (this.f12171c.size() == 0) {
                return "";
            }
            try {
                StringBuffer stringBuffer = new StringBuffer();
                double d11 = this.f12171c.get(0).f12172a;
                double d12 = this.f12171c.get(0).f12173b;
                stringBuffer.append(String.format("%.6f:%.6f:%.1f", Double.valueOf(d11), Double.valueOf(d12), Double.valueOf(this.f12171c.get(0).f12174c)));
                int size = (this.f12171c.size() > this.f12169a ? this.f12171c.size() - this.f12169a : 0) + 1;
                while (size < this.f12171c.size()) {
                    stringBuffer.append(String.format(";%.0f:%.0f:%.1f", Double.valueOf((this.f12171c.get(size).f12172a - d11) * 1000000.0d), Double.valueOf((this.f12171c.get(size).f12173b - d12) * 1000000.0d), Double.valueOf(this.f12171c.get(size).f12174c)));
                    size++;
                    d11 = d11;
                }
                return stringBuffer.toString();
            } catch (Exception e11) {
                e11.printStackTrace();
                return "";
            }
        }
    }

    /* renamed from: com.baidu.location.indoor.h$h */
    public class h extends Thread {

        /* renamed from: b */
        private volatile boolean f12177b = true;

        /* renamed from: c */
        private long f12178c = 0;

        /* renamed from: d */
        private long f12179d = 0;

        /* renamed from: e */
        private long f12180e = 0;

        public h() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws InterruptedException {
            C4814h c4814h;
            long j11;
            while (this.f12177b) {
                if (C4814h.this.f12092c != 1 || C4814h.this.f12093d) {
                    c4814h = C4814h.this;
                    j11 = 3000;
                } else {
                    c4814h = C4814h.this;
                    j11 = 5000;
                }
                c4814h.f12096g = j11;
                if (System.currentTimeMillis() - this.f12178c > C4814h.this.f12096g) {
                    C4768f.m13694a().m13719a(C4768f.m13694a().m13740l());
                    this.f12178c = System.currentTimeMillis();
                    C4814h.this.f12097h = false;
                }
                if (C4768f.m13694a().m13747s()) {
                    this.f12180e = 0L;
                } else {
                    long j12 = this.f12180e + 1;
                    this.f12180e = j12;
                    if (j12 >= 10) {
                        this.f12177b = false;
                        C4814h.this.m14069d();
                        return;
                    }
                }
                if (C4814h.this.f12101l && C4814h.this.f12088ag != null && System.currentTimeMillis() - C4814h.this.f12104o > 30000 && System.currentTimeMillis() - C4814h.this.f12088ag.f12152f > 30000) {
                    C4814h.m14010a().m14069d();
                }
                try {
                    Thread.sleep(1000L);
                } catch (InterruptedException unused) {
                    this.f12177b = false;
                    return;
                }
            }
        }
    }

    /* renamed from: com.baidu.location.indoor.h$i */
    public class i {

        /* renamed from: a */
        public int f12181a;

        /* renamed from: b */
        public double f12182b;

        /* renamed from: c */
        public double f12183c;

        /* renamed from: d */
        public int f12184d = 1;

        /* renamed from: e */
        public double f12185e;

        public i(int i11, double d11, double d12, double d13) {
            this.f12181a = i11;
            this.f12182b = d11;
            this.f12183c = d12;
            this.f12185e = d13;
        }

        public String toString() {
            double d11 = this.f12183c;
            double d12 = this.f12185e;
            Integer numValueOf = Integer.valueOf(this.f12184d);
            Double dValueOf = Double.valueOf(this.f12183c);
            Double dValueOf2 = Double.valueOf(this.f12182b);
            return d11 == d12 ? String.format("%d:%.1f:%.2f", numValueOf, dValueOf, dValueOf2) : String.format("%d:%.1f:%.2f:%.1f", numValueOf, dValueOf, dValueOf2, Double.valueOf(this.f12185e));
        }
    }

    /* renamed from: com.baidu.location.indoor.h$j */
    public class j extends AbstractC4804g {

        /* renamed from: b */
        private boolean f12188b = false;

        /* renamed from: c */
        private boolean f12189c = false;

        /* renamed from: d */
        private String f12190d = null;

        /* renamed from: e */
        private String f12191e = null;

        /* renamed from: f */
        private long f12192f = 0;

        /* renamed from: g */
        private a f12193g = null;

        /* renamed from: h */
        private long f12194h = 0;

        /* renamed from: i */
        private long f12195i = 0;

        /* renamed from: a */
        public void m14114a() {
            boolean z11;
            String str;
            if (this.f12188b) {
                this.f12189c = true;
                return;
            }
            if (C4814h.this.f12092c != 1 || C4814h.this.f12093d || System.currentTimeMillis() - this.f12192f >= 30000 || System.currentTimeMillis() - C4814h.this.f12088ag.f12149c <= 30000) {
                long jCurrentTimeMillis = System.currentTimeMillis() - this.f12194h;
                if (jCurrentTimeMillis >= 1000 || jCurrentTimeMillis <= 0) {
                    StringBuffer stringBuffer = new StringBuffer(1024);
                    String strM13724b = C4768f.m13694a().m13724b(C4768f.m13694a().m13734f());
                    String strM13679f = C4764d.m13612a().m13679f();
                    stringBuffer.append(C4764d.m13612a().m13686n());
                    C4814h.this.f12062H = 0.5d;
                    if (C4814h.this.f12071Q == null || C4814h.this.f12071Q.m13988d() == null || !C4814h.this.f12071Q.m13990f()) {
                        z11 = false;
                    } else {
                        stringBuffer.append("&bleand=");
                        stringBuffer.append(C4814h.this.f12071Q.m13988d());
                        stringBuffer.append("&bleand_et=");
                        stringBuffer.append(C4814h.this.f12071Q.m13989e());
                        z11 = true;
                    }
                    C4776k c4776kM13749u = C4768f.m13694a().m13749u();
                    String strM14012a = C4814h.this.m14012a(c4776kM13749u);
                    if (strM14012a == null) {
                        strM14012a = C4768f.m13694a().m13714a(C4814h.this.f12094e, true, c4776kM13749u, C4806i.f11876ay);
                    }
                    if (!z11) {
                        if (strM14012a == null || strM14012a.length() < 10) {
                            return;
                        }
                        String str2 = this.f12191e;
                        if (str2 != null && str2.equals(strM14012a)) {
                            return;
                        }
                    }
                    this.f12191e = strM14012a;
                    this.f12188b = true;
                    stringBuffer.append(strM13724b);
                    if (strM13679f != null) {
                        stringBuffer.append(strM13679f);
                    }
                    stringBuffer.append("&coor=gcj02");
                    stringBuffer.append("&lt=1");
                    if (strM14012a != null && !"null".equals(strM14012a) && !"".equals(strM14012a)) {
                        stringBuffer.append(strM14012a);
                    }
                    String strM14134d = C4817k.m14121a().m14134d();
                    if (C4814h.this.f12067M <= 2 && strM14134d != null) {
                        stringBuffer.append("&idsl=" + strM14134d);
                    }
                    int size = C4814h.this.f12065K.size();
                    stringBuffer.append(C4814h.this.m14011a(size));
                    C4814h.this.f12066L = size;
                    C4814h.m14062y(C4814h.this);
                    stringBuffer.append("&drsi=" + C4814h.this.f12067M);
                    stringBuffer.append("&drc=" + C4814h.this.f12108s);
                    if (C4814h.this.f12060F != 0.0d && C4814h.this.f12061G != 0.0d) {
                        stringBuffer.append("&lst_idl=" + String.format(Locale.CHINA, "%.5f:%.5f", Double.valueOf(C4814h.this.f12060F), Double.valueOf(C4814h.this.f12061G)));
                    }
                    C4814h.this.f12108s = 0;
                    stringBuffer.append("&idpfv=1");
                    stringBuffer.append("&iflxy=" + C4814h.this.f12089ah.toString());
                    C4814h.this.f12089ah.f12171c.clear();
                    C4814h.m14004C(C4814h.this);
                    if (C4814h.this.f12070P != null) {
                        stringBuffer.append(C4814h.this.f12070P);
                        C4814h.this.f12070P = null;
                    }
                    String strM12878d = C4673b.m12860a().m12878d();
                    if (strM12878d != null) {
                        stringBuffer.append(strM12878d);
                    }
                    stringBuffer.append(C4797b.m13822a().m13824a(true));
                    stringBuffer.append(C4679e.m12918a().m12929c());
                    stringBuffer.append(C4806i.m13895e(ServiceC4716f.getServiceContext()));
                    int iM13888c = C4806i.m13888c(ServiceC4716f.getServiceContext());
                    if (iM13888c >= 0) {
                        stringBuffer.append("&lmd=");
                        stringBuffer.append(iM13888c);
                    }
                    String string = stringBuffer.toString();
                    this.f12190d = string;
                    if (string.length() > C4806i.f11839aN) {
                        String[] strArrSplit = this.f12190d.split("&cl_list=");
                        if (strArrSplit.length == 2) {
                            String[] strArrSplit2 = strArrSplit[1].split("&", 2);
                            if (strArrSplit2.length == 2) {
                                str = strArrSplit[0] + "&cl_list=null&" + strArrSplit2[1];
                            } else {
                                str = strArrSplit[0] + "&cl_list=null";
                            }
                            this.f12190d = str;
                        }
                    }
                    ExecutorService executorServiceM13170b = C4698w.m13169a().m13170b();
                    if (executorServiceM13170b != null) {
                        m13859a(executorServiceM13170b, C4801d.f11733c);
                    } else {
                        m13863e(C4801d.f11733c);
                    }
                    this.f12192f = System.currentTimeMillis();
                }
            }
        }

        /* renamed from: c */
        public synchronized void m14115c() {
            if (this.f12188b) {
                return;
            }
            if (this.f12189c) {
                this.f12189c = false;
                m14114a();
            }
        }

        public j() {
            this.f11769dR = new HashMap();
        }

        /* JADX WARN: Code restructure failed: missing block: B:4:0x0006, code lost:
        
            r8 = r7.f11767dP;
         */
        @Override // com.baidu.location.p143h.AbstractC4804g
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void mo12653a(boolean z11) {
            String strM13034b;
            if (!z11 || strM13034b == null) {
                C4814h.m14058u(C4814h.this);
                C4814h.this.f12076V = 0;
                this.f12188b = false;
                if (C4814h.this.f12105p <= 40) {
                    return;
                } else {
                    C4814h.this.m14069d();
                }
            } else {
                try {
                    if (strM13034b.contains("enc3")) {
                        strM13034b = C4806i.m13896e(strM13034b);
                    } else if (strM13034b.contains("enc") && C4688m.m13032a().m13035b()) {
                        try {
                            JSONObject jSONObject = new JSONObject(strM13034b);
                            if (jSONObject.has("enc")) {
                                strM13034b = C4688m.m13032a().m13034b(jSONObject.getString("enc"));
                            }
                        } catch (Exception e11) {
                            e11.printStackTrace();
                        }
                    }
                    if (!C4814h.this.f12101l) {
                        this.f12188b = false;
                        return;
                    }
                    BDLocation bDLocation = new BDLocation(strM13034b);
                    if (bDLocation.getLocType() == 161 && bDLocation.getBuildingID() != null) {
                        C4814h.this.f12077W = new BDLocation(bDLocation);
                    }
                    String indoorLocationSurpportBuidlingName = bDLocation.getIndoorLocationSurpportBuidlingName();
                    if (indoorLocationSurpportBuidlingName != null && !C4814h.this.f12069O.m13918a(indoorLocationSurpportBuidlingName)) {
                        C4814h.this.f12069O.m13919a(indoorLocationSurpportBuidlingName, (C4807a.a) null);
                    }
                    if (C4814h.this.f12071Q != null) {
                        C4814h.this.f12071Q.m13985a(new C4812f.c() { // from class: com.baidu.location.indoor.h.j.1
                            @Override // com.baidu.location.indoor.C4812f.c
                            /* renamed from: a */
                            public void mo13991a(boolean z12, String str, String str2, String str3) {
                                if (z12) {
                                    C4814h.this.f12070P = "&ibuuid=" + str + "&ibname=" + str2 + "&ibfls=" + str3;
                                }
                            }
                        });
                    }
                    C4695t.m13150a().m13153b(true);
                    if (bDLocation.getBuildingName() != null) {
                        C4814h.this.f12114y = bDLocation.getBuildingName();
                    }
                    if (bDLocation.getFloor() != null) {
                        C4814h.this.f12103n = System.currentTimeMillis();
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        this.f12195i = jCurrentTimeMillis;
                        int i11 = (int) (jCurrentTimeMillis - this.f12194h);
                        if (i11 > 10000) {
                            C4814h.this.f12076V = 0;
                        } else if (i11 < 3000) {
                            C4814h.this.f12076V = 2;
                        } else {
                            C4814h.this.f12076V = 1;
                        }
                        if (bDLocation.getFloor().contains("-a")) {
                            C4814h.this.f12063I = true;
                            bDLocation.setFloor(bDLocation.getFloor().split(Constants.ACCEPT_TIME_SEPARATOR_SERVER)[0]);
                        } else {
                            C4814h.this.f12063I = false;
                        }
                        C4814h.this.f12057C.add(bDLocation.getFloor());
                    }
                } catch (Exception unused) {
                }
            }
            Map<String, Object> map = this.f11769dR;
            if (map != null) {
                map.clear();
            }
            this.f12188b = false;
        }

        @Override // com.baidu.location.p143h.AbstractC4804g
        /* renamed from: b */
        public void mo12654b() {
            if (C4814h.this.f12111v == null || C4814h.this.f12112w == null || !C4814h.this.f12111v.equals(C4814h.this.f12112w.m14117a())) {
                this.f12190d = "&nd_idf=1&indoor_polygon=1" + this.f12190d;
            }
            this.f11766dO = 1;
            if (C4688m.m13032a().m13035b()) {
                this.f12190d += "&enc=2";
            }
            String strM13748t = C4768f.m13694a().m13748t();
            if (strM13748t != null) {
                this.f11775dX = Jni.encodeTp4(strM13748t);
            }
            String strEncodeTp4 = Jni.encodeTp4(this.f12190d);
            this.f12190d = null;
            this.f11769dR.put(BaseLocationBox.TYPE, strEncodeTp4);
            this.f12194h = System.currentTimeMillis();
        }
    }

    private C4814h() {
        this.f12092c = 0;
        this.f12093d = false;
        this.f12094e = 32;
        this.f12096g = 3000L;
        this.f12097h = true;
        this.f12081a = null;
        this.f12098i = null;
        this.f12099j = null;
        this.f12100k = 0L;
        this.f12101l = false;
        this.f12102m = false;
        this.f12103n = 0L;
        this.f12104o = 0L;
        this.f12105p = 0;
        this.f12106q = null;
        this.f12108s = 0;
        this.f12109t = 0;
        this.f12110u = null;
        this.f12111v = null;
        this.f12112w = null;
        this.f12113x = null;
        this.f12114y = null;
        this.f12115z = null;
        this.f12055A = 0;
        this.f12056B = 5;
        this.f12057C = null;
        this.f12058D = 20;
        this.f12059E = null;
        this.f12060F = 0.0d;
        this.f12061G = 0.0d;
        this.f12062H = 0.4d;
        this.f12063I = false;
        this.f12064J = true;
        this.f12065K = Collections.synchronizedList(new ArrayList());
        this.f12066L = -1;
        this.f12067M = 0;
        this.f12068N = 0;
        this.f12070P = null;
        this.f12071Q = null;
        this.f12072R = false;
        this.f12073S = false;
        this.f12091b = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        this.f12076V = 2;
        this.f12077W = null;
        this.f12078X = false;
        this.f12079Y = false;
        this.f12080Z = false;
        this.f12082aa = false;
        this.f12083ab = false;
        this.f12084ac = null;
        this.f12085ad = false;
        this.f12086ae = false;
        this.f12087af = null;
        this.f12088ag = null;
        this.f12089ah = null;
        this.f12090ai = null;
        this.f12095f = false;
        this.f12081a = new d();
        try {
            C4822a.m14172a(ServiceC4716f.getServiceContext());
        } catch (Exception unused) {
        }
        try {
            C4823b.m14210a(ServiceC4716f.getServiceContext());
        } catch (Exception unused2) {
        }
        C4819m c4819m = new C4819m();
        this.f12074T = c4819m;
        c4819m.m14150a(1000L);
        this.f12075U = new C4819m.a() { // from class: com.baidu.location.indoor.h.1
            @Override // com.baidu.location.indoor.C4819m.a
            /* renamed from: a */
            public void mo14075a(BDLocation bDLocation) {
                String strM13680g;
                if (C4814h.this.m14071f()) {
                    if (C4814h.this.f12088ag != null && System.currentTimeMillis() - C4814h.this.f12088ag.f12149c > 20000 && System.currentTimeMillis() - C4814h.this.f12088ag.f12151e < 10000) {
                        bDLocation.setLocType(61);
                        bDLocation.setFloor(null);
                        bDLocation.setBuildingID(null);
                        bDLocation.setBuildingName(null);
                    }
                    BDLocation bDLocation2 = new BDLocation(bDLocation);
                    if (C4764d.m13612a().m13684k() && (strM13680g = C4764d.m13612a().m13680g()) != null) {
                        BDLocation bDLocation3 = new BDLocation(strM13680g);
                        if (bDLocation3.getSatelliteNumber() > 0 && bDLocation3.getSpeed() > 0.0f) {
                            bDLocation2.setLocType(61);
                            bDLocation2.setSatelliteNumber(bDLocation3.getSatelliteNumber());
                            bDLocation2.setSpeed(bDLocation3.getSpeed());
                            bDLocation2.setAltitude(bDLocation3.getAltitude());
                            bDLocation2.setDirection(bDLocation3.getDirection());
                        }
                    }
                    C4814h.this.m14017a(bDLocation2, 29);
                    C4814h.this.f12089ah.m14112a(bDLocation);
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (C4814h.this.f12088ag == null || jCurrentTimeMillis - C4814h.this.f12088ag.f12149c <= 30000 || jCurrentTimeMillis - C4814h.this.f12088ag.f12151e <= 30000) {
                    return;
                }
                C4814h.this.m14069d();
            }
        };
        this.f12107r = new C4817k.b() { // from class: com.baidu.location.indoor.h.2
            @Override // com.baidu.location.indoor.C4817k.b
            /* renamed from: a */
            public synchronized void mo14076a(double d11, double d12, double d13, long j11, String str) {
                try {
                    if (C4814h.this.f12101l) {
                        C4814h.this.f12062H = 0.4d;
                        C4814h.this.f12088ag.m14091a(d11, d12, d13, j11);
                        double[] dArrM14167a = C4821a.m14167a(C4814h.this.f12110u, d11, d12, d13, str);
                        if (dArrM14167a != null) {
                            double d14 = dArrM14167a[0];
                            if (d14 != -1.0d && d14 == 0.0d) {
                                C4814h.this.f12061G = dArrM14167a[2];
                                C4814h.this.f12060F = dArrM14167a[1];
                                if (C4814h.this.f12065K.size() > 50) {
                                    C4814h.this.f12065K.clear();
                                }
                                C4814h.this.f12065K.add(C4814h.this.new i(C4817k.m14121a().m14131b(), d11, d13, d12));
                                C4814h.m14039f(C4814h.this);
                                try {
                                    BDLocation bDLocation = new BDLocation();
                                    bDLocation.setLocType(161);
                                    bDLocation.setLatitude(dArrM14167a[2]);
                                    bDLocation.setLongitude(dArrM14167a[1]);
                                    bDLocation.setDirection((float) d13);
                                    bDLocation.setTime(C4814h.this.f12091b.format(new Date()));
                                    bDLocation.setFloor(C4814h.this.f12110u);
                                    bDLocation.setBuildingID(C4814h.this.f12111v);
                                    bDLocation.setBuildingName(C4814h.this.f12113x);
                                    bDLocation.setParkAvailable(C4814h.this.f12055A);
                                    bDLocation.setIndoorLocMode(true);
                                    if (C4814h.this.f12072R) {
                                        bDLocation.setRadius(8.0f);
                                    } else {
                                        bDLocation.setRadius(15.0f);
                                    }
                                    bDLocation.setFusionLocInfo(com.taobao.accs.common.Constants.SEND_TYPE_RES, dArrM14167a);
                                    bDLocation.setRadius((float) dArrM14167a[5]);
                                    bDLocation.setDirection((float) dArrM14167a[6]);
                                    bDLocation.setSpeed((float) dArrM14167a[8]);
                                    bDLocation.setNetworkLocationType("dr");
                                    BDLocation bDLocation2 = new BDLocation(bDLocation);
                                    bDLocation2.setNetworkLocationType("dr2");
                                    if (C4814h.this.f12074T == null || !C4814h.this.f12074T.m14153c()) {
                                        C4814h.this.m14017a(bDLocation2, 21);
                                    } else {
                                        C4814h.this.f12074T.m14151a(bDLocation2);
                                    }
                                    if (!C4814h.this.f12088ag.m14096a(bDLocation, dArrM14167a[5], "dr")) {
                                        C4814h.this.m14069d();
                                    }
                                } catch (Exception unused3) {
                                }
                            }
                        }
                    }
                } finally {
                }
            }
        };
        this.f12099j = new j();
        this.f12057C = new C4811e<>(this.f12056B);
        this.f12059E = new C4811e<>(this.f12058D);
        this.f12069O = new C4807a(ServiceC4716f.getServiceContext());
        this.f12087af = new c();
        this.f12088ag = new e();
        this.f12089ah = new g();
        this.f12090ai = new b();
    }

    /* renamed from: f */
    public static /* synthetic */ int m14039f(C4814h c4814h) {
        int i11 = c4814h.f12108s;
        c4814h.f12108s = i11 + 1;
        return i11;
    }

    /* renamed from: j */
    private void m14043j() {
        this.f12057C.clear();
        this.f12059E.clear();
        this.f12103n = 0L;
        this.f12105p = 0;
        this.f12055A = 0;
        this.f12109t = 0;
        this.f12110u = null;
        this.f12111v = null;
        this.f12113x = null;
        this.f12114y = null;
        this.f12115z = null;
        this.f12064J = true;
        this.f12062H = 0.4d;
        this.f12072R = false;
        this.f12073S = false;
        this.f12060F = 0.0d;
        this.f12061G = 0.0d;
        this.f12063I = false;
        this.f12067M = 0;
        this.f12108s = 0;
        this.f12106q = null;
        this.f12104o = 0L;
        this.f12088ag.m14090a();
        C4821a.m14170c();
        if (this.f12080Z) {
            C4822a.m14171a().m14198b();
        }
        this.f12082aa = false;
        this.f12080Z = false;
        C4695t.m13150a().m13153b(false);
        C4812f c4812f = this.f12071Q;
        if (c4812f != null) {
            c4812f.m13986b();
        }
    }

    /* renamed from: l */
    private String m14047l() {
        String str;
        C4811e<String> c4811e;
        b bVar = this.f12090ai;
        if (bVar.f12124b == 1 && bVar.f12123a != null) {
            return bVar.m14086b();
        }
        HashMap map = new HashMap();
        int size = this.f12057C.size();
        String str2 = "";
        for (int i11 = 0; i11 < size; i11++) {
            try {
                String str3 = this.f12057C.get(i11);
                str2 = str2 + str3 + "|";
                map.put(str3, map.containsKey(str3) ? Integer.valueOf(((Integer) map.get(str3)).intValue() + 1) : 1);
            } catch (Exception unused) {
                return this.f12110u;
            }
        }
        String str4 = null;
        int iIntValue = -1;
        for (String str5 : map.keySet()) {
            if (((Integer) map.get(str5)).intValue() > iIntValue) {
                iIntValue = ((Integer) map.get(str5)).intValue();
                str4 = str5;
            }
        }
        return (str4 == null || (str = this.f12110u) == null || str4.equals(str) || (c4811e = this.f12057C) == null || c4811e.size() != this.f12056B || (this.f12057C.get(size + (-3)).equals(str4) && this.f12057C.get(size + (-2)).equals(str4) && this.f12057C.get(size - 1).equals(str4))) ? str4 : this.f12110u;
    }

    /* renamed from: g */
    public String m14072g() {
        return this.f12110u;
    }

    /* renamed from: h */
    public String m14073h() {
        return this.f12111v;
    }

    /* renamed from: C */
    public static /* synthetic */ int m14004C(C4814h c4814h) {
        int i11 = c4814h.f12068N;
        c4814h.f12068N = i11 + 1;
        return i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k */
    public void m14046k() {
        if (this.f12101l) {
            this.f12097h = true;
            this.f12088ag.m14103d();
            this.f12099j.m14114a();
            this.f12100k = System.currentTimeMillis();
        }
    }

    /* renamed from: m */
    private void m14050m() {
        for (int i11 = this.f12066L; i11 >= 0 && this.f12065K.size() > 0; i11--) {
            this.f12065K.remove(0);
        }
        this.f12066L = -1;
    }

    /* renamed from: u */
    public static /* synthetic */ int m14058u(C4814h c4814h) {
        int i11 = c4814h.f12105p;
        c4814h.f12105p = i11 + 1;
        return i11;
    }

    /* renamed from: y */
    public static /* synthetic */ int m14062y(C4814h c4814h) {
        int i11 = c4814h.f12067M;
        c4814h.f12067M = i11 + 1;
        return i11;
    }

    /* renamed from: e */
    public boolean m14070e() {
        return this.f12101l;
    }

    /* renamed from: f */
    public boolean m14071f() {
        return this.f12101l && this.f12088ag.m14105e();
    }

    /* renamed from: i */
    public boolean m14074i() {
        return this.f12083ab;
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        if (sensorEvent.sensor.getType() != 6) {
            return;
        }
        final float[] fArr = (float[]) sensorEvent.values.clone();
        if (m14074i()) {
            try {
                this.f12081a.post(new Runnable() { // from class: com.baidu.location.indoor.h.4
                    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                    @Override // java.lang.Runnable
                    public void run() {
                        NBSRunnableInstrumentation.preRunMethod(this);
                        C4813g.m13997a(fArr[0], System.currentTimeMillis());
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                });
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
    }

    /* renamed from: c */
    public synchronized void m14068c() {
        try {
            if (this.f12101l) {
                return;
            }
            C4821a.m14169b();
            this.f12103n = System.currentTimeMillis();
            this.f12104o = System.currentTimeMillis();
            C4817k.m14121a().m14130a(this.f12107r);
            h hVar = new h();
            this.f12098i = hVar;
            hVar.start();
            this.f12102m = false;
            this.f12101l = true;
            if (this.f12071Q == null) {
                this.f12071Q = new C4812f(ServiceC4716f.getServiceContext());
            }
            this.f12067M = 0;
            this.f12108s = 0;
            C4695t.m13150a().m13153b(true);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: d */
    public synchronized void m14069d() {
        try {
            if (this.f12101l) {
                this.f12101l = false;
                C4817k.m14121a().m14132b(this.f12107r);
                C4819m c4819m = this.f12074T;
                if (c4819m != null && c4819m.m14153c()) {
                    this.f12074T.m14149a();
                }
                C4807a c4807a = this.f12069O;
                if (c4807a != null) {
                    c4807a.m13921c();
                }
                C4812f c4812f = this.f12071Q;
                if (c4812f != null) {
                    c4812f.m13987c();
                }
                h hVar = this.f12098i;
                if (hVar != null) {
                    hVar.f12177b = false;
                    this.f12098i.interrupt();
                    this.f12098i = null;
                }
                m14043j();
                this.f12102m = false;
                C4673b.m12860a().m12874c();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: a */
    public static C4814h m14010a() {
        return f.f12168a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public String m14011a(int i11) {
        if (this.f12065K.size() == 0) {
            return "&dr=0:0";
        }
        try {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("&dr=");
            this.f12065K.get(0).f12184d = 1;
            sb2.append(this.f12065K.get(0).toString());
            int i12 = this.f12065K.get(0).f12181a;
            for (int i13 = 1; i13 < this.f12065K.size() && i13 <= i11; i13++) {
                this.f12065K.get(i13).f12184d = this.f12065K.get(i13).f12181a - i12;
                sb2.append(";");
                sb2.append(this.f12065K.get(i13).toString());
                i12 = this.f12065K.get(i13).f12181a;
            }
            return sb2.toString();
        } catch (Exception e11) {
            e11.printStackTrace();
            return "&dr=0:0";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public String m14012a(C4776k c4776k) {
        String str;
        String strM13714a;
        StringBuilder sb2;
        int iM13783a = c4776k.m13783a();
        if (iM13783a <= this.f12094e) {
            strM13714a = C4768f.m13694a().m13714a(this.f12094e, true, c4776k, C4806i.f11876ay);
            str = "&aprk=0";
            if (strM13714a == null || "null".equals(strM13714a)) {
                return "&aprk=0";
            }
            sb2 = new StringBuilder();
        } else {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (int i11 = 0; i11 < iM13783a; i11++) {
                String lowerCase = c4776k.f11639a.get(i11).BSSID.replaceAll(Constants.COLON_SEPARATOR, "").toLowerCase();
                C4807a c4807a = this.f12069O;
                if (c4807a == null || !c4807a.m13920b(lowerCase)) {
                    arrayList2.add(c4776k.f11639a.get(i11));
                } else {
                    arrayList.add(c4776k.f11639a.get(i11));
                }
            }
            str = arrayList.size() > 0 ? "&aprk=3" : "";
            if ("".equals(str)) {
                C4807a c4807a2 = this.f12069O;
                str = (c4807a2 == null || !c4807a2.m13917a()) ? "&aprk=1" : "&aprk=2";
            }
            arrayList.addAll(arrayList2);
            c4776k.f11639a = arrayList;
            strM13714a = C4768f.m13694a().m13714a(this.f12094e, true, c4776k, C4806i.f11876ay);
            sb2 = new StringBuilder();
        }
        sb2.append(strM13714a);
        sb2.append(str);
        return sb2.toString();
    }

    /* renamed from: b */
    public synchronized void m14067b() {
        if (this.f12101l) {
            this.f12057C.clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m14015a(Message message) {
        boolean z11;
        C4815i c4815i;
        if (this.f12101l) {
            this.f12102m = false;
            BDLocation bDLocation = (BDLocation) message.obj;
            if (bDLocation.getLocType() == 161) {
                if (bDLocation.getFloor() != null && (bDLocation.getBuildingID() == null || "".equals(bDLocation.getBuildingID()))) {
                    bDLocation.setBuildingID("default");
                }
                m14050m();
                if (bDLocation.getIndoorSurpportPolygon() != null && bDLocation.getIndoorLocationSurpportBuidlingID() != null && ((c4815i = this.f12112w) == null || !c4815i.m14117a().equals(bDLocation.getBuildingID()))) {
                    String[] strArrSplit = bDLocation.getIndoorSurpportPolygon().split("\\|");
                    Location[] locationArr = new Location[strArrSplit.length];
                    for (int i11 = 0; i11 < strArrSplit.length; i11++) {
                        String[] strArrSplit2 = strArrSplit[i11].split(",");
                        Location location = new Location("gps");
                        location.setLatitude(Double.valueOf(strArrSplit2[1]).doubleValue());
                        location.setLongitude(Double.valueOf(strArrSplit2[0]).doubleValue());
                        locationArr[i11] = location;
                    }
                    this.f12112w = new C4815i(bDLocation.getIndoorLocationSurpportBuidlingID(), locationArr);
                }
                if (m14074i() && bDLocation.getLocType() == 161) {
                    if ("ble".equals(bDLocation.getNetworkLocationType())) {
                        C4813g.m13996a(bDLocation.getLongitude(), bDLocation.getLatitude(), bDLocation.getFloor(), bDLocation.getInOutStatus(), System.currentTimeMillis(), C4810d.m13948a().m13961d());
                        this.f12073S = true;
                    } else {
                        C4813g.m13996a(0.0d, 0.0d, bDLocation.getFloor(), bDLocation.getInOutStatus(), System.currentTimeMillis(), C4810d.m13948a().m13961d());
                        this.f12073S = false;
                    }
                }
                this.f12105p = 0;
                if (bDLocation.getBuildingID() == null || bDLocation.getFloor() == null) {
                    if (m14074i() && (z11 = this.f12073S)) {
                        double[] dArrM14168a = C4821a.m14168a(z11, bDLocation);
                        if (dArrM14168a != null) {
                            double d11 = dArrM14168a[0];
                            if (d11 != -1.0d && d11 == 0.0d) {
                                bDLocation.setLongitude(dArrM14168a[1]);
                                bDLocation.setLatitude(dArrM14168a[2]);
                                bDLocation.setFusionLocInfo(com.taobao.accs.common.Constants.SEND_TYPE_RES, dArrM14168a);
                                bDLocation.setRadius((float) dArrM14168a[5]);
                                bDLocation.setDirection((float) dArrM14168a[6]);
                                bDLocation.setSpeed((float) dArrM14168a[8]);
                                if (!this.f12088ag.m14096a(bDLocation, dArrM14168a[5], "wifi")) {
                                    m14069d();
                                    return;
                                }
                            }
                        }
                    }
                } else {
                    this.f12102m = true;
                    bDLocation.setIndoorLocMode(true);
                    if (bDLocation.getRetFields(SocializeProtocolConstants.PROTOCOL_KEY_REQUEST_TYPE) == null || !bDLocation.getRetFields(SocializeProtocolConstants.PROTOCOL_KEY_REQUEST_TYPE).equalsIgnoreCase("ble")) {
                        this.f12072R = false;
                    } else {
                        bDLocation.setRadius(8.0f);
                        bDLocation.setNetworkLocationType("ble");
                        this.f12072R = true;
                    }
                    this.f12111v = bDLocation.getBuildingID();
                    this.f12113x = bDLocation.getBuildingName();
                    this.f12115z = bDLocation.getNetworkLocationType();
                    this.f12055A = bDLocation.isParkAvailable();
                    this.f12090ai.m14078a(bDLocation);
                    String floor = bDLocation.getFloor();
                    String strM14047l = m14047l();
                    if (floor != null && strM14047l != null && !floor.equals(strM14047l)) {
                        return;
                    }
                    if (this.f12110u == null) {
                        this.f12110u = bDLocation.getFloor();
                    }
                    C4822a.m14171a().m14194a(bDLocation.getLongitude(), bDLocation.getLatitude());
                    m14021a(bDLocation.getBuildingName(), bDLocation.getFloor());
                    if (floor != null && strM14047l != null && !floor.equals(strM14047l)) {
                        return;
                    }
                    if (!floor.equalsIgnoreCase(this.f12110u) && this.f12080Z) {
                        this.f12088ag.m14090a();
                        C4821a.m14170c();
                        this.f12082aa = C4821a.m14165a(bDLocation.getFloor());
                    }
                    this.f12110u = bDLocation.getFloor();
                    double dM14133c = C4817k.m14121a().m14133c();
                    if (dM14133c >= 0.0d && bDLocation.getDirection() <= 0.0f) {
                        bDLocation.setDirection((float) dM14133c);
                    }
                    double[] dArrM14168a2 = C4821a.m14168a(this.f12073S, bDLocation);
                    if (dArrM14168a2 != null) {
                        double d12 = dArrM14168a2[0];
                        if (d12 != -1.0d && d12 == 0.0d) {
                            bDLocation.setLongitude(dArrM14168a2[1]);
                            bDLocation.setLatitude(dArrM14168a2[2]);
                            bDLocation.setFusionLocInfo(com.taobao.accs.common.Constants.SEND_TYPE_RES, dArrM14168a2);
                            bDLocation.setRadius((float) dArrM14168a2[5]);
                            bDLocation.setDirection((float) dArrM14168a2[6]);
                            bDLocation.setSpeed((float) dArrM14168a2[8]);
                            if (!this.f12088ag.m14096a(bDLocation, dArrM14168a2[5], "wifi")) {
                                m14069d();
                                return;
                            }
                        }
                    }
                }
                this.f12061G = bDLocation.getLatitude();
                this.f12060F = bDLocation.getLongitude();
            } else if (bDLocation.getLocType() == 63) {
                int i12 = this.f12105p + 1;
                this.f12105p = i12;
                if (i12 <= 10) {
                    return;
                } else {
                    m14069d();
                }
            } else {
                this.f12105p = 0;
            }
            if (this.f12102m) {
                if (bDLocation.getTime() == null) {
                    bDLocation.setTime(this.f12091b.format(new Date()));
                }
                BDLocation bDLocation2 = new BDLocation(bDLocation);
                bDLocation2.setNetworkLocationType(bDLocation2.getNetworkLocationType() + "2");
                C4819m c4819m = this.f12074T;
                if (c4819m == null || !c4819m.m14153c()) {
                    m14017a(bDLocation2, 21);
                } else {
                    this.f12074T.m14151a(bDLocation2);
                }
            }
            this.f12099j.m14115c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m14016a(BDLocation bDLocation) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m14017a(BDLocation bDLocation, int i11) {
        String strM14000b;
        Location locationM13681h;
        if (bDLocation == null) {
            return;
        }
        if (m14074i()) {
            int iM13994a = C4813g.m13994a(2);
            if (iM13994a == 1 || iM13994a == 2) {
                String str = C4813g.m14001b(2).split("_")[0];
                if (str != null && !"".equals(str)) {
                    bDLocation.setFloor(str.toUpperCase());
                }
                C4808b c4808bM13944b = C4809c.m13936a().m13944b();
                if (c4808bM13944b != null && c4808bM13944b.m13927d() == 1) {
                    strM14000b = C4813g.m14000b();
                    if (!"".equals(strM14000b) && !"unknow".equals(strM14000b)) {
                        bDLocation.setBuildingID(strM14000b);
                    }
                }
                if ((iM13994a != 2 || iM13994a == 0) && C4764d.m13612a().m13684k() && (locationM13681h = C4764d.m13612a().m13681h()) != null) {
                    double[] dArrCoorEncrypt = Jni.coorEncrypt(locationM13681h.getLongitude(), locationM13681h.getLatitude(), BDLocation.BDLOCATION_WGS84_TO_GCJ02);
                    bDLocation.setLongitude(dArrCoorEncrypt[0]);
                    bDLocation.setLatitude(dArrCoorEncrypt[1]);
                }
            } else {
                if (iM13994a == 0) {
                    strM14000b = null;
                    bDLocation.setFloor(null);
                    bDLocation.setBuildingID(strM14000b);
                }
                if (iM13994a != 2) {
                    double[] dArrCoorEncrypt2 = Jni.coorEncrypt(locationM13681h.getLongitude(), locationM13681h.getLatitude(), BDLocation.BDLOCATION_WGS84_TO_GCJ02);
                    bDLocation.setLongitude(dArrCoorEncrypt2[0]);
                    bDLocation.setLatitude(dArrCoorEncrypt2[1]);
                } else {
                    double[] dArrCoorEncrypt22 = Jni.coorEncrypt(locationM13681h.getLongitude(), locationM13681h.getLatitude(), BDLocation.BDLOCATION_WGS84_TO_GCJ02);
                    bDLocation.setLongitude(dArrCoorEncrypt22[0]);
                    bDLocation.setLatitude(dArrCoorEncrypt22[1]);
                }
            }
        }
        if (bDLocation.getNetworkLocationType().startsWith("vps")) {
            if (bDLocation.getLongitude() == -1.0d && bDLocation.getLatitude() == -1.0d) {
                bDLocation.setUserIndoorState(-1);
            } else {
                bDLocation.setUserIndoorState(1);
            }
            bDLocation.setIndoorNetworkState(this.f12076V);
            C4673b.m12860a().m12869a(bDLocation);
            return;
        }
        if (this.f12077W != null) {
            if (bDLocation.getAddrStr() == null && this.f12077W.getAddrStr() != null) {
                bDLocation.setAddr(this.f12077W.getAddress());
                bDLocation.setAddrStr(this.f12077W.getAddrStr());
            }
            if (bDLocation.getPoiList() == null && this.f12077W.getPoiList() != null) {
                bDLocation.setPoiList(this.f12077W.getPoiList());
            }
            if (bDLocation.getPoiRegion() == null && this.f12077W.getPoiRegion() != null) {
                bDLocation.setPoiRegion(new PoiRegion(this.f12077W.getPoiRegion()));
            }
            if (bDLocation.getLocationDescribe() == null && this.f12077W.getLocationDescribe() != null) {
                bDLocation.setLocationDescribe(this.f12077W.getLocationDescribe());
            }
            bDLocation.setNrlData(this.f12077W.getNrlResult());
            bDLocation.setIsInIndoorPark(this.f12077W.isInIndoorPark());
        }
        bDLocation.setTime(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US).format(new Date(System.currentTimeMillis())));
        if (bDLocation.getNetworkLocationType().contains("2")) {
            String networkLocationType = bDLocation.getNetworkLocationType();
            bDLocation.setNetworkLocationType(networkLocationType.substring(0, networkLocationType.length() - 1));
            bDLocation.setUserIndoorState(1);
            bDLocation.setIndoorNetworkState(this.f12076V);
            C4673b.m12860a().m12869a(bDLocation);
            BDLocation bDLocation2 = new BDLocation(bDLocation);
            bDLocation2.setRadius(this.f12072R ? 8.0f : 15.0f);
            Message messageObtainMessage = this.f12081a.obtainMessage(801);
            messageObtainMessage.obj = bDLocation2;
            messageObtainMessage.sendToTarget();
        }
    }

    /* renamed from: a */
    private void m14021a(final String str, final String str2) {
        String str3 = this.f12113x;
        if (str3 != null && str3.equals(str) && this.f12080Z) {
            return;
        }
        C4822a c4822aM14171a = C4822a.m14171a();
        c4822aM14171a.m14195a("gcj02");
        c4822aM14171a.m14196a(str, new C4822a.c() { // from class: com.baidu.location.indoor.h.3
            @Override // com.baidu.location.indoor.mapversion.p147b.C4822a.c
            /* renamed from: a */
            public void mo14077a(boolean z11, String str4) {
                C4814h.this.f12080Z = z11;
                if (z11) {
                    C4814h.this.f12082aa = C4821a.m14165a(str2);
                }
            }
        });
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0054, code lost:
    
        r2 = r4.f12292a;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean m14064a(double d11, double d12) {
        Map<String, C4823b.b> mapM14213d;
        if (!C4823b.m14209a().m14212c() || !C4823b.m14209a().m14211b() || (mapM14213d = C4823b.m14209a().m14213d()) == null) {
            return false;
        }
        String str = null;
        try {
            Iterator<String> it = mapM14213d.keySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                C4823b.b bVar = mapM14213d.get(it.next());
                if (d11 > bVar.f12296e && d11 < bVar.f12294c && d12 > bVar.f12297f && d12 < bVar.f12295d) {
                    break;
                }
            }
        } catch (ConcurrentModificationException | Exception e11) {
            e11.printStackTrace();
        }
        return str != null;
    }

    /* renamed from: a */
    public boolean m14065a(Location location, ArrayList<ArrayList<Float>> arrayList) {
        int size = arrayList.size();
        if (m14074i()) {
            double[] dArrCoorEncrypt = Jni.coorEncrypt(location.getLongitude(), location.getLatitude(), BDLocation.BDLOCATION_WGS84_TO_GCJ02);
            C4813g.m13995a(dArrCoorEncrypt[0], dArrCoorEncrypt[1], location.getAccuracy(), location.getSpeed(), location.getBearing(), location.getAltitude(), size, System.currentTimeMillis());
        }
        if (size == 0 || !C4764d.m13612a().m13684k() || (!this.f12101l && location.getSpeed() > 3.0f)) {
            return false;
        }
        double[] dArrCoorEncrypt2 = Jni.coorEncrypt(location.getLongitude(), location.getLatitude(), BDLocation.BDLOCATION_WGS84_TO_GCJ02);
        double d11 = dArrCoorEncrypt2[0];
        double d12 = dArrCoorEncrypt2[1];
        double accuracy = location.getAccuracy();
        location.getBearing();
        double altitude = location.getAltitude();
        location.getSpeed();
        boolean z11 = m14064a(d11, d12) || this.f12092c == 1;
        if (!this.f12101l && !z11) {
            return false;
        }
        try {
            this.f12088ag.m14092a(location, z11);
        } catch (Exception unused) {
        }
        if (this.f12088ag.m14100b()) {
            m14068c();
            return true;
        }
        if (!m14070e()) {
            return false;
        }
        if (this.f12088ag.m14095a(d11, d12, accuracy)) {
            C4821a.m14170c();
        }
        this.f12087af.m14087a(accuracy, d11, d12, altitude);
        return false;
    }

    /* renamed from: a */
    public boolean m14066a(Bundle bundle) {
        if (bundle == null) {
            return false;
        }
        this.f12092c = bundle.getInt("mode");
        return true;
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i11) {
    }
}
