package com.baidu.location.indoor;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.location.Location;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import com.alipay.sdk.app.PayTask;
import com.baidu.location.BDLocation;
import com.baidu.location.Jni;
import com.baidu.location.PoiRegion;
import com.baidu.location.ServiceC4190f;
import com.baidu.location.indoor.C4281a;
import com.baidu.location.indoor.C4286f;
import com.baidu.location.indoor.C4291k;
import com.baidu.location.indoor.C4293m;
import com.baidu.location.indoor.mapversion.p113a.C4295a;
import com.baidu.location.indoor.mapversion.p114b.C4296a;
import com.baidu.location.indoor.mapversion.p114b.C4297b;
import com.baidu.location.p102b.C4147b;
import com.baidu.location.p102b.C4153e;
import com.baidu.location.p102b.C4162m;
import com.baidu.location.p102b.C4169t;
import com.baidu.location.p102b.C4172w;
import com.baidu.location.p103c.C4176a;
import com.baidu.location.p106f.C4238d;
import com.baidu.location.p106f.C4242f;
import com.baidu.location.p106f.C4250k;
import com.baidu.location.p110h.AbstractC4278g;
import com.baidu.location.p110h.C4271b;
import com.baidu.location.p110h.C4275d;
import com.baidu.location.p110h.C4280i;
import com.baidu.platform.comapi.map.MapController;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.IOException;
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
import p284n2.C6273f;
import tv.danmaku.ijk.media.player.IMediaPlayer;

/* renamed from: com.baidu.location.indoor.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4288h implements SensorEventListener {

    /* renamed from: A */
    private int f10328A;

    /* renamed from: B */
    private int f10329B;

    /* renamed from: C */
    private C4285e<String> f10330C;

    /* renamed from: D */
    private int f10331D;

    /* renamed from: E */
    private C4285e<String> f10332E;

    /* renamed from: F */
    private double f10333F;

    /* renamed from: G */
    private double f10334G;

    /* renamed from: H */
    private double f10335H;

    /* renamed from: I */
    private boolean f10336I;

    /* renamed from: J */
    private boolean f10337J;

    /* renamed from: K */
    private List<i> f10338K;

    /* renamed from: L */
    private int f10339L;

    /* renamed from: M */
    private int f10340M;

    /* renamed from: N */
    private int f10341N;

    /* renamed from: O */
    private C4281a f10342O;

    /* renamed from: P */
    private String f10343P;

    /* renamed from: Q */
    private C4286f f10344Q;

    /* renamed from: R */
    private boolean f10345R;

    /* renamed from: S */
    private boolean f10346S;

    /* renamed from: T */
    private C4293m f10347T;

    /* renamed from: U */
    private C4293m.a f10348U;

    /* renamed from: V */
    private int f10349V;

    /* renamed from: W */
    private BDLocation f10350W;

    /* renamed from: X */
    private boolean f10351X;

    /* renamed from: Y */
    private boolean f10352Y;

    /* renamed from: Z */
    private boolean f10353Z;

    /* renamed from: a */
    public d f10354a;

    /* renamed from: aa */
    private boolean f10355aa;

    /* renamed from: ab */
    private boolean f10356ab;

    /* renamed from: ac */
    private Sensor f10357ac;

    /* renamed from: ad */
    private boolean f10358ad;

    /* renamed from: ae */
    private boolean f10359ae;

    /* renamed from: af */
    private c f10360af;

    /* renamed from: ag */
    private e f10361ag;

    /* renamed from: ah */
    private g f10362ah;

    /* renamed from: ai */
    private b f10363ai;

    /* renamed from: b */
    public SimpleDateFormat f10364b;

    /* renamed from: c */
    private int f10365c;

    /* renamed from: d */
    private boolean f10366d;

    /* renamed from: e */
    private int f10367e;

    /* renamed from: f */
    private boolean f10368f;

    /* renamed from: g */
    private long f10369g;

    /* renamed from: h */
    private volatile boolean f10370h;

    /* renamed from: i */
    private h f10371i;

    /* renamed from: j */
    private j f10372j;

    /* renamed from: k */
    private long f10373k;

    /* renamed from: l */
    private boolean f10374l;

    /* renamed from: m */
    private boolean f10375m;

    /* renamed from: n */
    private long f10376n;

    /* renamed from: o */
    private long f10377o;

    /* renamed from: p */
    private int f10378p;

    /* renamed from: q */
    private String f10379q;

    /* renamed from: r */
    private C4291k.b f10380r;

    /* renamed from: s */
    private int f10381s;

    /* renamed from: t */
    private int f10382t;

    /* renamed from: u */
    private String f10383u;

    /* renamed from: v */
    private String f10384v;

    /* renamed from: w */
    private C4289i f10385w;

    /* renamed from: x */
    private String f10386x;

    /* renamed from: y */
    private String f10387y;

    /* renamed from: z */
    private String f10388z;

    /* renamed from: com.baidu.location.indoor.h$a */
    public class a {
    }

    /* renamed from: com.baidu.location.indoor.h$b */
    public class b {

        /* renamed from: e */
        private ArrayList<Double> f10400e;

        /* renamed from: f */
        private ArrayList<String> f10401f;

        /* renamed from: i */
        private Map<String, Integer> f10404i;

        /* renamed from: a */
        public String f10396a = null;

        /* renamed from: g */
        private Map<String, Double> f10402g = null;

        /* renamed from: h */
        private int f10403h = 0;

        /* renamed from: b */
        public int f10397b = 0;

        /* renamed from: c */
        public String f10398c = null;

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public int m10797a(BDLocation bDLocation) {
            double dDoubleValue = 0.0d;
            Double dValueOf = Double.valueOf(0.0d);
            if (!bDLocation.getBuildingID().equals(this.f10398c)) {
                this.f10398c = bDLocation.getBuildingID();
                m10803a();
            }
            if (m10804b(bDLocation.getRetFields("p_floor")) != 0) {
                this.f10397b = 0;
                return 1;
            }
            try {
                if (this.f10401f.size() == 0) {
                    for (Map.Entry<String, Double> entry : this.f10402g.entrySet()) {
                        this.f10401f.add(entry.getKey());
                        this.f10400e.add(entry.getValue());
                    }
                } else {
                    ArrayList<String> arrayList = new ArrayList<>();
                    ArrayList arrayList2 = new ArrayList();
                    Iterator<String> it = this.f10401f.iterator();
                    while (it.hasNext()) {
                        arrayList.add(it.next());
                        arrayList2.add(dValueOf);
                    }
                    HashMap map = new HashMap();
                    for (Map.Entry<String, Double> entry2 : this.f10402g.entrySet()) {
                        String key = entry2.getKey();
                        Double value = entry2.getValue();
                        map.put(key, value);
                        if (!this.f10401f.contains(key)) {
                            arrayList.add(key);
                            arrayList2.add(value);
                        }
                    }
                    Iterator<Double> it2 = this.f10402g.values().iterator();
                    double dDoubleValue2 = 0.0d;
                    while (it2.hasNext()) {
                        dDoubleValue2 += it2.next().doubleValue();
                    }
                    for (int i9 = 0; i9 < arrayList.size(); i9++) {
                        arrayList2.set(i9, map.containsKey(arrayList.get(i9)) ? (Double) map.get(arrayList.get(i9)) : Double.valueOf((1.0d - dDoubleValue2) / (this.f10403h - map.size())));
                    }
                    ArrayList<Double> arrayList3 = new ArrayList<>();
                    for (int i10 = 0; i10 < arrayList.size(); i10++) {
                        arrayList3.add(dValueOf);
                    }
                    for (int i11 = 0; i11 < this.f10401f.size(); i11++) {
                        Double d10 = this.f10400e.get(i11);
                        ArrayList<Double> arrayListM10802a = m10802a(arrayList, this.f10401f.get(i11));
                        for (int i12 = 0; i12 < arrayList.size(); i12++) {
                            arrayList3.set(i12, Double.valueOf(arrayList3.get(i12).doubleValue() + (d10.doubleValue() * arrayListM10802a.get(i12).doubleValue() * ((Double) arrayList2.get(i12)).doubleValue())));
                        }
                    }
                    this.f10401f = arrayList;
                    this.f10400e = m10801a(arrayList3);
                }
                String str = null;
                for (int i13 = 0; i13 < this.f10401f.size(); i13++) {
                    if (this.f10400e.get(i13).doubleValue() > dDoubleValue) {
                        dDoubleValue = this.f10400e.get(i13).doubleValue();
                        str = this.f10401f.get(i13);
                    }
                }
                this.f10396a = str;
            } catch (Exception unused) {
                this.f10397b = 0;
            }
            this.f10397b = 1;
            return 0;
        }

        /* renamed from: b */
        private int m10804b(String str) {
            try {
                String[] strArrSplit = str.split(C6273f.f19308b);
                if (strArrSplit.length <= 1) {
                    return 1;
                }
                this.f10403h = Integer.parseInt(strArrSplit[0]);
                this.f10402g = new HashMap();
                for (int i9 = 1; i9 < strArrSplit.length; i9++) {
                    String[] strArrSplit2 = strArrSplit[i9].split(":");
                    this.f10402g.put(strArrSplit2[0], Double.valueOf(Double.parseDouble(strArrSplit2[1])));
                }
                return 0;
            } catch (Exception unused) {
                return 1;
            }
        }

        public b() {
            this.f10400e = null;
            this.f10401f = null;
            this.f10404i = null;
            this.f10400e = new ArrayList<>();
            this.f10401f = new ArrayList<>();
            this.f10404i = new HashMap();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public String m10805b() {
            return this.f10396a;
        }

        /* renamed from: a */
        private int m10799a(String str) {
            if (this.f10404i.containsKey(str)) {
                return this.f10404i.get(str).intValue();
            }
            int i9 = 1000;
            try {
                if (str.startsWith("F") || str.startsWith("f")) {
                    i9 = Integer.parseInt(str.substring(1)) - 1;
                } else if (str.startsWith("B") || str.startsWith("b")) {
                    i9 = -Integer.parseInt(str.substring(1));
                }
            } catch (Exception unused) {
            }
            this.f10404i.put(str, Integer.valueOf(i9));
            return i9;
        }

        /* renamed from: a */
        private ArrayList<Double> m10801a(ArrayList<Double> arrayList) {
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
        private ArrayList<Double> m10802a(ArrayList<String> arrayList, String str) {
            ArrayList<Double> arrayList2 = new ArrayList<>();
            double[] dArr = {180.0d, 10.0d, 1.0d};
            int iM10799a = m10799a(str);
            Iterator<String> it = arrayList.iterator();
            if (iM10799a == 1000) {
                while (it.hasNext()) {
                    arrayList2.add(Double.valueOf(it.next().equals(str) ? dArr[0] : dArr[2]));
                }
            } else {
                while (it.hasNext()) {
                    int iM10799a2 = m10799a(it.next());
                    int i9 = iM10799a2 == 1000 ? 2 : iM10799a > iM10799a2 ? iM10799a - iM10799a2 : iM10799a2 - iM10799a;
                    if (i9 > 2) {
                        i9 = 2;
                    }
                    arrayList2.add(Double.valueOf(dArr[i9]));
                }
            }
            return arrayList2;
        }

        /* renamed from: a */
        private void m10803a() {
            this.f10400e.clear();
            this.f10401f.clear();
            this.f10404i.clear();
        }
    }

    /* renamed from: com.baidu.location.indoor.h$c */
    public class c {

        /* renamed from: d */
        private float f10408d = -0.18181887f;

        /* renamed from: e */
        private float f10409e = -0.90904963f;

        /* renamed from: f */
        private float f10410f = -0.55321634f;

        /* renamed from: g */
        private float f10411g = -0.05259979f;

        /* renamed from: h */
        private float f10412h = 24.0f;

        /* renamed from: i */
        private float f10413i = 8.61f;

        /* renamed from: j */
        private float f10414j = 4.25f;

        /* renamed from: k */
        private float f10415k = 60.39f;

        /* renamed from: l */
        private float f10416l = 15.6f;

        /* renamed from: m */
        private float f10417m = 68.07f;

        /* renamed from: n */
        private float f10418n = 11.61f;

        /* renamed from: a */
        public ArrayList<ArrayList<Float>> f10405a = null;

        /* renamed from: b */
        public double[] f10406b = null;

        /* renamed from: a */
        public double m10806a(double d10, double d11, double d12, double d13) {
            double[] dArrM10807a = m10807a(d11, d12);
            double dAbs = Math.abs(d13 - dArrM10807a[0]);
            return dAbs > dArrM10807a[1] * 2.0d ? d10 + dAbs : d10;
        }

        public c() {
        }

        /* renamed from: a */
        public double[] m10807a(double d10, double d11) {
            return C4176a.m9930a().m9936a(d10, d11);
        }
    }

    @NBSInstrumented
    /* renamed from: com.baidu.location.indoor.h$d */
    public class d extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public d() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (!ServiceC4190f.isServing) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            int i9 = message.what;
            if (i9 == 21) {
                C4288h.this.m10734a(message);
            } else if (i9 == 41) {
                C4288h.this.m10765k();
            } else if (i9 != 801) {
                super.dispatchMessage(message);
            } else {
                C4288h.this.m10735a((BDLocation) message.obj);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: com.baidu.location.indoor.h$e */
    public class e {

        /* renamed from: b */
        private double f10421b = -1.0d;

        /* renamed from: c */
        private long f10422c = 0;

        /* renamed from: d */
        private long f10423d = 0;

        /* renamed from: e */
        private long f10424e = 0;

        /* renamed from: f */
        private long f10425f = 0;

        /* renamed from: g */
        private long f10426g = 0;

        /* renamed from: h */
        private long f10427h = 0;

        /* renamed from: i */
        private long f10428i = 0;

        /* renamed from: j */
        private long f10429j = 0;

        /* renamed from: k */
        private long f10430k = 0;

        /* renamed from: l */
        private double f10431l = 0.0d;

        /* renamed from: m */
        private double f10432m = 0.0d;

        /* renamed from: n */
        private double f10433n = 0.0d;

        /* renamed from: o */
        private double f10434o = 0.0d;

        /* renamed from: p */
        private int f10435p = 0;

        /* renamed from: q */
        private int f10436q = 0;

        /* renamed from: r */
        private C4250k f10437r = null;

        /* renamed from: s */
        private long f10438s = 0;

        /* renamed from: t */
        private int f10439t = 0;

        /* renamed from: u */
        private int f10440u = 0;

        /* renamed from: c */
        private boolean m10820c() {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - this.f10427h < 10000 && jCurrentTimeMillis - this.f10422c > 30000) {
                return false;
            }
            if (jCurrentTimeMillis - this.f10430k >= 10000) {
                return true;
            }
            long j9 = this.f10429j;
            return j9 == 0 || jCurrentTimeMillis - j9 <= 16000 || jCurrentTimeMillis - this.f10422c <= 30000;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: d */
        public void m10822d() {
            long jCurrentTimeMillis = System.currentTimeMillis();
            C4250k c4250kM10468u = C4242f.m10413a().m10468u();
            if (c4250kM10468u.f9912a == null) {
                return;
            }
            C4250k c4250k = this.f10437r;
            if (c4250k == null || !c4250kM10468u.m10503a(c4250k)) {
                if (jCurrentTimeMillis - this.f10438s < 10000) {
                    this.f10423d = jCurrentTimeMillis;
                }
                this.f10438s = jCurrentTimeMillis;
                this.f10437r = c4250kM10468u;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: e */
        public boolean m10824e() {
            if (this.f10440u == 1 || !m10820c() || this.f10421b > 25.0d || System.currentTimeMillis() - this.f10428i > 30000) {
                return false;
            }
            this.f10425f = System.currentTimeMillis();
            return true;
        }

        public e() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m10809a() {
            this.f10421b = -1.0d;
            this.f10422c = 0L;
            this.f10423d = 0L;
            this.f10425f = 0L;
            this.f10426g = 0L;
            this.f10427h = 0L;
            this.f10428i = 0L;
            this.f10429j = 0L;
            this.f10430k = 0L;
            this.f10431l = 0.0d;
            this.f10432m = 0.0d;
            this.f10435p = 0;
            this.f10436q = 0;
            this.f10437r = null;
            this.f10438s = 0L;
            this.f10439t = 0;
            this.f10440u = 0;
            this.f10424e = 0L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public boolean m10819b() {
            System.currentTimeMillis();
            if (C4288h.this.f10374l || this.f10435p < 3) {
                return false;
            }
            if (!C4242f.m10413a().m10463p().contains("&wifio") && C4288h.this.f10365c != 1) {
                return false;
            }
            this.f10440u = 1;
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m10810a(double d10, double d11, double d12, long j9) {
            this.f10429j = j9;
            this.f10440u = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m10811a(Location location, boolean z9) {
            this.f10430k = System.currentTimeMillis();
            double longitude = location.getLongitude();
            double latitude = location.getLatitude();
            double d10 = this.f10431l;
            if (d10 != 0.0d) {
                float[] fArr = new float[2];
                Location.distanceBetween(this.f10432m, d10, latitude, longitude, fArr);
                float f10 = fArr[0];
                if (f10 < 20.0f) {
                    this.f10435p++;
                } else {
                    this.f10435p = 0;
                }
                if (f10 < 5.0f) {
                    this.f10436q++;
                } else {
                    this.f10436q = 0;
                }
            }
            this.f10431l = longitude;
            this.f10432m = latitude;
            if (location.hasSpeed() && location.getSpeed() > 3.0f) {
                this.f10427h = System.currentTimeMillis();
            }
            if (location.getAccuracy() >= 50.0f || z9) {
                this.f10439t = 0;
            } else {
                this.f10439t++;
            }
            if (this.f10439t <= 10 || System.currentTimeMillis() - this.f10422c <= 30000) {
                return;
            }
            C4288h.this.m10788d();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public boolean m10814a(double d10, double d11, double d12) {
            if (!C4288h.this.f10361ag.m10820c()) {
                return true;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j9 = this.f10425f;
            if (j9 != 0 && jCurrentTimeMillis - j9 > 10000) {
                return true;
            }
            if (this.f10436q >= 5 && d12 < 15.0d && jCurrentTimeMillis - this.f10422c > 20000) {
                float[] fArr = new float[2];
                Location.distanceBetween(this.f10434o, this.f10433n, d11, d10, fArr);
                if (fArr[0] > 30.0f) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public boolean m10815a(BDLocation bDLocation, double d10, String str) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.f10428i = jCurrentTimeMillis;
            this.f10421b = d10;
            this.f10433n = bDLocation.getLongitude();
            this.f10434o = bDLocation.getLatitude();
            if (str.equals("wifi")) {
                this.f10422c = jCurrentTimeMillis;
            }
            if (str.equals("gps")) {
                this.f10424e = jCurrentTimeMillis;
            }
            if (m10824e()) {
                this.f10425f = jCurrentTimeMillis;
            }
            C4288h c4288h = C4288h.this;
            c4288h.f10366d = c4288h.m10783a(bDLocation.getLongitude(), bDLocation.getLatitude());
            if (C4288h.this.f10366d || C4288h.this.f10365c == 1) {
                this.f10426g = jCurrentTimeMillis;
            }
            long j9 = this.f10438s;
            if (j9 != 0 && jCurrentTimeMillis - j9 > 30000 && jCurrentTimeMillis - this.f10429j < 10000 && jCurrentTimeMillis - this.f10430k < 10000) {
                return false;
            }
            if (this.f10439t > 10 && jCurrentTimeMillis - this.f10422c > 30000) {
                return false;
            }
            if (jCurrentTimeMillis - this.f10426g > 10000 && jCurrentTimeMillis - this.f10422c > 30000) {
                return false;
            }
            long j10 = this.f10425f;
            return j10 == 0 || jCurrentTimeMillis - j10 <= 60000;
        }
    }

    /* renamed from: com.baidu.location.indoor.h$f */
    public static class f {

        /* renamed from: a */
        private static C4288h f10441a = new C4288h();
    }

    /* renamed from: com.baidu.location.indoor.h$g */
    public class g {

        /* renamed from: a */
        public int f10442a = 10;

        /* renamed from: c */
        private List<a> f10444c = Collections.synchronizedList(new ArrayList());

        /* renamed from: com.baidu.location.indoor.h$g$a */
        public class a {

            /* renamed from: a */
            public double f10445a;

            /* renamed from: b */
            public double f10446b;

            /* renamed from: c */
            public double f10447c;

            public a(double d10, double d11, double d12) {
                this.f10445a = d10;
                this.f10446b = d11;
                this.f10447c = d12;
            }
        }

        public g() {
        }

        /* renamed from: a */
        public void m10831a(BDLocation bDLocation) {
            this.f10444c.add(new a(bDLocation.getLongitude(), bDLocation.getLatitude(), C4288h.this.f10361ag.f10421b));
        }

        public String toString() {
            if (this.f10444c.size() == 0) {
                return "";
            }
            try {
                StringBuffer stringBuffer = new StringBuffer();
                double d10 = this.f10444c.get(0).f10445a;
                double d11 = this.f10444c.get(0).f10446b;
                stringBuffer.append(String.format("%.6f:%.6f:%.1f", Double.valueOf(d10), Double.valueOf(d11), Double.valueOf(this.f10444c.get(0).f10447c)));
                int size = (this.f10444c.size() > this.f10442a ? this.f10444c.size() - this.f10442a : 0) + 1;
                while (size < this.f10444c.size()) {
                    stringBuffer.append(String.format(";%.0f:%.0f:%.1f", Double.valueOf((this.f10444c.get(size).f10445a - d10) * 1000000.0d), Double.valueOf((this.f10444c.get(size).f10446b - d11) * 1000000.0d), Double.valueOf(this.f10444c.get(size).f10447c)));
                    size++;
                    d10 = d10;
                }
                return stringBuffer.toString();
            } catch (Exception e10) {
                e10.printStackTrace();
                return "";
            }
        }
    }

    /* renamed from: com.baidu.location.indoor.h$h */
    public class h extends Thread {

        /* renamed from: b */
        private volatile boolean f10450b = true;

        /* renamed from: c */
        private long f10451c = 0;

        /* renamed from: d */
        private long f10452d = 0;

        /* renamed from: e */
        private long f10453e = 0;

        public h() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws InterruptedException {
            C4288h c4288h;
            long j9;
            while (this.f10450b) {
                if (C4288h.this.f10365c != 1 || C4288h.this.f10366d) {
                    c4288h = C4288h.this;
                    j9 = PayTask.f7964j;
                } else {
                    c4288h = C4288h.this;
                    j9 = 5000;
                }
                c4288h.f10369g = j9;
                if (System.currentTimeMillis() - this.f10451c > C4288h.this.f10369g) {
                    C4242f.m10413a().m10438a(C4242f.m10413a().m10459l());
                    this.f10451c = System.currentTimeMillis();
                    C4288h.this.f10370h = false;
                }
                if (C4242f.m10413a().m10466s()) {
                    this.f10453e = 0L;
                } else {
                    long j10 = this.f10453e + 1;
                    this.f10453e = j10;
                    if (j10 >= 10) {
                        this.f10450b = false;
                        C4288h.this.m10788d();
                        return;
                    }
                }
                if (C4288h.this.f10374l && C4288h.this.f10361ag != null && System.currentTimeMillis() - C4288h.this.f10377o > 30000 && System.currentTimeMillis() - C4288h.this.f10361ag.f10425f > 30000) {
                    C4288h.m10729a().m10788d();
                }
                try {
                    Thread.sleep(1000L);
                } catch (InterruptedException unused) {
                    this.f10450b = false;
                    return;
                }
            }
        }
    }

    /* renamed from: com.baidu.location.indoor.h$i */
    public class i {

        /* renamed from: a */
        public int f10454a;

        /* renamed from: b */
        public double f10455b;

        /* renamed from: c */
        public double f10456c;

        /* renamed from: d */
        public int f10457d = 1;

        /* renamed from: e */
        public double f10458e;

        public i(int i9, double d10, double d11, double d12) {
            this.f10454a = i9;
            this.f10455b = d10;
            this.f10456c = d11;
            this.f10458e = d12;
        }

        public String toString() {
            double d10 = this.f10456c;
            double d11 = this.f10458e;
            Integer numValueOf = Integer.valueOf(this.f10457d);
            Double dValueOf = Double.valueOf(this.f10456c);
            Double dValueOf2 = Double.valueOf(this.f10455b);
            return d10 == d11 ? String.format("%d:%.1f:%.2f", numValueOf, dValueOf, dValueOf2) : String.format("%d:%.1f:%.2f:%.1f", numValueOf, dValueOf, dValueOf2, Double.valueOf(this.f10458e));
        }
    }

    /* renamed from: com.baidu.location.indoor.h$j */
    public class j extends AbstractC4278g {

        /* renamed from: b */
        private boolean f10461b = false;

        /* renamed from: c */
        private boolean f10462c = false;

        /* renamed from: d */
        private String f10463d = null;

        /* renamed from: e */
        private String f10464e = null;

        /* renamed from: f */
        private long f10465f = 0;

        /* renamed from: g */
        private a f10466g = null;

        /* renamed from: h */
        private long f10467h = 0;

        /* renamed from: i */
        private long f10468i = 0;

        /* renamed from: a */
        public void m10833a() {
            boolean z9;
            String str;
            if (this.f10461b) {
                this.f10462c = true;
                return;
            }
            if (C4288h.this.f10365c != 1 || C4288h.this.f10366d || System.currentTimeMillis() - this.f10465f >= 30000 || System.currentTimeMillis() - C4288h.this.f10361ag.f10422c <= 30000) {
                long jCurrentTimeMillis = System.currentTimeMillis() - this.f10467h;
                if (jCurrentTimeMillis >= 1000 || jCurrentTimeMillis <= 0) {
                    StringBuffer stringBuffer = new StringBuffer(1024);
                    String strM10443b = C4242f.m10413a().m10443b(C4242f.m10413a().m10453f());
                    String strM10398f = C4238d.m10331a().m10398f();
                    stringBuffer.append(C4238d.m10331a().m10405n());
                    C4288h.this.f10335H = 0.5d;
                    if (C4288h.this.f10344Q == null || C4288h.this.f10344Q.m10707d() == null || !C4288h.this.f10344Q.m10709f()) {
                        z9 = false;
                    } else {
                        stringBuffer.append("&bleand=");
                        stringBuffer.append(C4288h.this.f10344Q.m10707d());
                        stringBuffer.append("&bleand_et=");
                        stringBuffer.append(C4288h.this.f10344Q.m10708e());
                        z9 = true;
                    }
                    C4250k c4250kM10468u = C4242f.m10413a().m10468u();
                    String strM10731a = C4288h.this.m10731a(c4250kM10468u);
                    if (strM10731a == null) {
                        strM10731a = C4242f.m10413a().m10433a(C4288h.this.f10367e, true, c4250kM10468u, C4280i.f10149ay);
                    }
                    if (!z9) {
                        if (strM10731a == null || strM10731a.length() < 10) {
                            return;
                        }
                        String str2 = this.f10464e;
                        if (str2 != null && str2.equals(strM10731a)) {
                            return;
                        }
                    }
                    this.f10464e = strM10731a;
                    this.f10461b = true;
                    stringBuffer.append(strM10443b);
                    if (strM10398f != null) {
                        stringBuffer.append(strM10398f);
                    }
                    stringBuffer.append("&coor=gcj02");
                    stringBuffer.append("&lt=1");
                    if (strM10731a != null && !"null".equals(strM10731a) && !"".equals(strM10731a)) {
                        stringBuffer.append(strM10731a);
                    }
                    String strM10853d = C4291k.m10840a().m10853d();
                    if (C4288h.this.f10340M <= 2 && strM10853d != null) {
                        stringBuffer.append("&idsl=" + strM10853d);
                    }
                    int size = C4288h.this.f10338K.size();
                    stringBuffer.append(C4288h.this.m10730a(size));
                    C4288h.this.f10339L = size;
                    C4288h.m10781y(C4288h.this);
                    stringBuffer.append("&drsi=" + C4288h.this.f10340M);
                    stringBuffer.append("&drc=" + C4288h.this.f10381s);
                    if (C4288h.this.f10333F != 0.0d && C4288h.this.f10334G != 0.0d) {
                        stringBuffer.append("&lst_idl=" + String.format(Locale.CHINA, "%.5f:%.5f", Double.valueOf(C4288h.this.f10333F), Double.valueOf(C4288h.this.f10334G)));
                    }
                    C4288h.this.f10381s = 0;
                    stringBuffer.append("&idpfv=1");
                    stringBuffer.append("&iflxy=" + C4288h.this.f10362ah.toString());
                    C4288h.this.f10362ah.f10444c.clear();
                    C4288h.m10723C(C4288h.this);
                    if (C4288h.this.f10343P != null) {
                        stringBuffer.append(C4288h.this.f10343P);
                        C4288h.this.f10343P = null;
                    }
                    String strM9597d = C4147b.m9579a().m9597d();
                    if (strM9597d != null) {
                        stringBuffer.append(strM9597d);
                    }
                    stringBuffer.append(C4271b.m10541a().m10543a(true));
                    stringBuffer.append(C4153e.m9637a().m9648c());
                    stringBuffer.append(C4280i.m10614e(ServiceC4190f.getServiceContext()));
                    int iM10607c = C4280i.m10607c(ServiceC4190f.getServiceContext());
                    if (iM10607c >= 0) {
                        stringBuffer.append("&lmd=");
                        stringBuffer.append(iM10607c);
                    }
                    String string = stringBuffer.toString();
                    this.f10463d = string;
                    if (string.length() > C4280i.f10112aN) {
                        String[] strArrSplit = this.f10463d.split("&cl_list=");
                        if (strArrSplit.length == 2) {
                            String[] strArrSplit2 = strArrSplit[1].split("&", 2);
                            if (strArrSplit2.length == 2) {
                                str = strArrSplit[0] + "&cl_list=null&" + strArrSplit2[1];
                            } else {
                                str = strArrSplit[0] + "&cl_list=null";
                            }
                            this.f10463d = str;
                        }
                    }
                    ExecutorService executorServiceM9889b = C4172w.m9888a().m9889b();
                    if (executorServiceM9889b != null) {
                        m10578a(executorServiceM9889b, C4275d.f10006c);
                    } else {
                        m10582e(C4275d.f10006c);
                    }
                    this.f10465f = System.currentTimeMillis();
                }
            }
        }

        /* renamed from: c */
        public synchronized void m10834c() {
            if (this.f10461b) {
                return;
            }
            if (this.f10462c) {
                this.f10462c = false;
                m10833a();
            }
        }

        public j() {
            this.f10042dR = new HashMap();
        }

        /* JADX WARN: Code restructure failed: missing block: B:4:0x0006, code lost:
        
            r8 = r7.f10040dP;
         */
        @Override // com.baidu.location.p110h.AbstractC4278g
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void mo9372a(boolean z9) {
            String strM9753b;
            if (!z9 || strM9753b == null) {
                C4288h.m10777u(C4288h.this);
                C4288h.this.f10349V = 0;
                this.f10461b = false;
                if (C4288h.this.f10378p <= 40) {
                    return;
                } else {
                    C4288h.this.m10788d();
                }
            } else {
                try {
                    if (strM9753b.contains("enc3")) {
                        strM9753b = C4280i.m10615e(strM9753b);
                    } else if (strM9753b.contains("enc") && C4162m.m9751a().m9754b()) {
                        try {
                            JSONObject jSONObject = new JSONObject(strM9753b);
                            if (jSONObject.has("enc")) {
                                strM9753b = C4162m.m9751a().m9753b(jSONObject.getString("enc"));
                            }
                        } catch (Exception e10) {
                            e10.printStackTrace();
                        }
                    }
                    if (!C4288h.this.f10374l) {
                        this.f10461b = false;
                        return;
                    }
                    BDLocation bDLocation = new BDLocation(strM9753b);
                    if (bDLocation.getLocType() == 161 && bDLocation.getBuildingID() != null) {
                        C4288h.this.f10350W = new BDLocation(bDLocation);
                    }
                    String indoorLocationSurpportBuidlingName = bDLocation.getIndoorLocationSurpportBuidlingName();
                    if (indoorLocationSurpportBuidlingName != null && !C4288h.this.f10342O.m10637a(indoorLocationSurpportBuidlingName)) {
                        C4288h.this.f10342O.m10638a(indoorLocationSurpportBuidlingName, (C4281a.a) null);
                    }
                    if (C4288h.this.f10344Q != null) {
                        C4288h.this.f10344Q.m10704a(new C4286f.c() { // from class: com.baidu.location.indoor.h.j.1
                            @Override // com.baidu.location.indoor.C4286f.c
                            /* renamed from: a */
                            public void mo10710a(boolean z10, String str, String str2, String str3) {
                                if (z10) {
                                    C4288h.this.f10343P = "&ibuuid=" + str + "&ibname=" + str2 + "&ibfls=" + str3;
                                }
                            }
                        });
                    }
                    C4169t.m9869a().m9872b(true);
                    if (bDLocation.getBuildingName() != null) {
                        C4288h.this.f10387y = bDLocation.getBuildingName();
                    }
                    if (bDLocation.getFloor() != null) {
                        C4288h.this.f10376n = System.currentTimeMillis();
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        this.f10468i = jCurrentTimeMillis;
                        int i9 = (int) (jCurrentTimeMillis - this.f10467h);
                        if (i9 > 10000) {
                            C4288h.this.f10349V = 0;
                        } else if (i9 < 3000) {
                            C4288h.this.f10349V = 2;
                        } else {
                            C4288h.this.f10349V = 1;
                        }
                        if (bDLocation.getFloor().contains("-a")) {
                            C4288h.this.f10336I = true;
                            bDLocation.setFloor(bDLocation.getFloor().split("-")[0]);
                        } else {
                            C4288h.this.f10336I = false;
                        }
                        C4288h.this.f10330C.add(bDLocation.getFloor());
                    }
                } catch (Exception unused) {
                }
            }
            Map<String, Object> map = this.f10042dR;
            if (map != null) {
                map.clear();
            }
            this.f10461b = false;
        }

        @Override // com.baidu.location.p110h.AbstractC4278g
        /* renamed from: b */
        public void mo9373b() {
            if (C4288h.this.f10384v == null || C4288h.this.f10385w == null || !C4288h.this.f10384v.equals(C4288h.this.f10385w.m10836a())) {
                this.f10463d = "&nd_idf=1&indoor_polygon=1" + this.f10463d;
            }
            this.f10039dO = 1;
            if (C4162m.m9751a().m9754b()) {
                this.f10463d += "&enc=2";
            }
            String strM10467t = C4242f.m10413a().m10467t();
            if (strM10467t != null) {
                this.f10048dX = Jni.encodeTp4(strM10467t);
            }
            String strEncodeTp4 = Jni.encodeTp4(this.f10463d);
            this.f10463d = null;
            this.f10042dR.put("bloc", strEncodeTp4);
            this.f10467h = System.currentTimeMillis();
        }
    }

    private C4288h() {
        this.f10365c = 0;
        this.f10366d = false;
        this.f10367e = 32;
        this.f10369g = PayTask.f7964j;
        this.f10370h = true;
        this.f10354a = null;
        this.f10371i = null;
        this.f10372j = null;
        this.f10373k = 0L;
        this.f10374l = false;
        this.f10375m = false;
        this.f10376n = 0L;
        this.f10377o = 0L;
        this.f10378p = 0;
        this.f10379q = null;
        this.f10381s = 0;
        this.f10382t = 0;
        this.f10383u = null;
        this.f10384v = null;
        this.f10385w = null;
        this.f10386x = null;
        this.f10387y = null;
        this.f10388z = null;
        this.f10328A = 0;
        this.f10329B = 5;
        this.f10330C = null;
        this.f10331D = 20;
        this.f10332E = null;
        this.f10333F = 0.0d;
        this.f10334G = 0.0d;
        this.f10335H = 0.4d;
        this.f10336I = false;
        this.f10337J = true;
        this.f10338K = Collections.synchronizedList(new ArrayList());
        this.f10339L = -1;
        this.f10340M = 0;
        this.f10341N = 0;
        this.f10343P = null;
        this.f10344Q = null;
        this.f10345R = false;
        this.f10346S = false;
        this.f10364b = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        this.f10349V = 2;
        this.f10350W = null;
        this.f10351X = false;
        this.f10352Y = false;
        this.f10353Z = false;
        this.f10355aa = false;
        this.f10356ab = false;
        this.f10357ac = null;
        this.f10358ad = false;
        this.f10359ae = false;
        this.f10360af = null;
        this.f10361ag = null;
        this.f10362ah = null;
        this.f10363ai = null;
        this.f10368f = false;
        this.f10354a = new d();
        try {
            C4296a.m10891a(ServiceC4190f.getServiceContext());
        } catch (Exception unused) {
        }
        try {
            C4297b.m10929a(ServiceC4190f.getServiceContext());
        } catch (Exception unused2) {
        }
        C4293m c4293m = new C4293m();
        this.f10347T = c4293m;
        c4293m.m10869a(1000L);
        this.f10348U = new C4293m.a() { // from class: com.baidu.location.indoor.h.1
            @Override // com.baidu.location.indoor.C4293m.a
            /* renamed from: a */
            public void mo10794a(BDLocation bDLocation) {
                String strM10399g;
                if (C4288h.this.m10790f()) {
                    if (C4288h.this.f10361ag != null && System.currentTimeMillis() - C4288h.this.f10361ag.f10422c > 20000 && System.currentTimeMillis() - C4288h.this.f10361ag.f10424e < 10000) {
                        bDLocation.setLocType(61);
                        bDLocation.setFloor(null);
                        bDLocation.setBuildingID(null);
                        bDLocation.setBuildingName(null);
                    }
                    BDLocation bDLocation2 = new BDLocation(bDLocation);
                    if (C4238d.m10331a().m10403k() && (strM10399g = C4238d.m10331a().m10399g()) != null) {
                        BDLocation bDLocation3 = new BDLocation(strM10399g);
                        if (bDLocation3.getSatelliteNumber() > 0 && bDLocation3.getSpeed() > 0.0f) {
                            bDLocation2.setLocType(61);
                            bDLocation2.setSatelliteNumber(bDLocation3.getSatelliteNumber());
                            bDLocation2.setSpeed(bDLocation3.getSpeed());
                            bDLocation2.setAltitude(bDLocation3.getAltitude());
                            bDLocation2.setDirection(bDLocation3.getDirection());
                        }
                    }
                    C4288h.this.m10736a(bDLocation2, 29);
                    C4288h.this.f10362ah.m10831a(bDLocation);
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (C4288h.this.f10361ag == null || jCurrentTimeMillis - C4288h.this.f10361ag.f10422c <= 30000 || jCurrentTimeMillis - C4288h.this.f10361ag.f10424e <= 30000) {
                    return;
                }
                C4288h.this.m10788d();
            }
        };
        this.f10380r = new C4291k.b() { // from class: com.baidu.location.indoor.h.2
            @Override // com.baidu.location.indoor.C4291k.b
            /* renamed from: a */
            public synchronized void mo10795a(double d10, double d11, double d12, long j9, String str) {
                try {
                    if (C4288h.this.f10374l) {
                        C4288h.this.f10335H = 0.4d;
                        C4288h.this.f10361ag.m10810a(d10, d11, d12, j9);
                        double[] dArrM10886a = C4295a.m10886a(C4288h.this.f10383u, d10, d11, d12, str);
                        if (dArrM10886a != null) {
                            double d13 = dArrM10886a[0];
                            if (d13 != -1.0d && d13 == 0.0d) {
                                C4288h.this.f10334G = dArrM10886a[2];
                                C4288h.this.f10333F = dArrM10886a[1];
                                if (C4288h.this.f10338K.size() > 50) {
                                    C4288h.this.f10338K.clear();
                                }
                                C4288h.this.f10338K.add(C4288h.this.new i(C4291k.m10840a().m10850b(), d10, d12, d11));
                                C4288h.m10758f(C4288h.this);
                                try {
                                    BDLocation bDLocation = new BDLocation();
                                    bDLocation.setLocType(161);
                                    bDLocation.setLatitude(dArrM10886a[2]);
                                    bDLocation.setLongitude(dArrM10886a[1]);
                                    bDLocation.setDirection((float) d12);
                                    bDLocation.setTime(C4288h.this.f10364b.format(new Date()));
                                    bDLocation.setFloor(C4288h.this.f10383u);
                                    bDLocation.setBuildingID(C4288h.this.f10384v);
                                    bDLocation.setBuildingName(C4288h.this.f10386x);
                                    bDLocation.setParkAvailable(C4288h.this.f10328A);
                                    bDLocation.setIndoorLocMode(true);
                                    if (C4288h.this.f10345R) {
                                        bDLocation.setRadius(8.0f);
                                    } else {
                                        bDLocation.setRadius(15.0f);
                                    }
                                    bDLocation.setFusionLocInfo("res", dArrM10886a);
                                    bDLocation.setRadius((float) dArrM10886a[5]);
                                    bDLocation.setDirection((float) dArrM10886a[6]);
                                    bDLocation.setSpeed((float) dArrM10886a[8]);
                                    bDLocation.setNetworkLocationType("dr");
                                    BDLocation bDLocation2 = new BDLocation(bDLocation);
                                    bDLocation2.setNetworkLocationType("dr2");
                                    if (C4288h.this.f10347T == null || !C4288h.this.f10347T.m10872c()) {
                                        C4288h.this.m10736a(bDLocation2, 21);
                                    } else {
                                        C4288h.this.f10347T.m10870a(bDLocation2);
                                    }
                                    if (!C4288h.this.f10361ag.m10815a(bDLocation, dArrM10886a[5], "dr")) {
                                        C4288h.this.m10788d();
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
        this.f10372j = new j();
        this.f10330C = new C4285e<>(this.f10329B);
        this.f10332E = new C4285e<>(this.f10331D);
        this.f10342O = new C4281a(ServiceC4190f.getServiceContext());
        this.f10360af = new c();
        this.f10361ag = new e();
        this.f10362ah = new g();
        this.f10363ai = new b();
    }

    /* renamed from: f */
    public static /* synthetic */ int m10758f(C4288h c4288h) {
        int i9 = c4288h.f10381s;
        c4288h.f10381s = i9 + 1;
        return i9;
    }

    /* renamed from: j */
    private void m10762j() {
        this.f10330C.clear();
        this.f10332E.clear();
        this.f10376n = 0L;
        this.f10378p = 0;
        this.f10328A = 0;
        this.f10382t = 0;
        this.f10383u = null;
        this.f10384v = null;
        this.f10386x = null;
        this.f10387y = null;
        this.f10388z = null;
        this.f10337J = true;
        this.f10335H = 0.4d;
        this.f10345R = false;
        this.f10346S = false;
        this.f10333F = 0.0d;
        this.f10334G = 0.0d;
        this.f10336I = false;
        this.f10340M = 0;
        this.f10381s = 0;
        this.f10379q = null;
        this.f10377o = 0L;
        this.f10361ag.m10809a();
        C4295a.m10889c();
        if (this.f10353Z) {
            C4296a.m10890a().m10917b();
        }
        this.f10355aa = false;
        this.f10353Z = false;
        C4169t.m9869a().m9872b(false);
        C4286f c4286f = this.f10344Q;
        if (c4286f != null) {
            c4286f.m10705b();
        }
    }

    /* renamed from: l */
    private String m10766l() {
        String str;
        C4285e<String> c4285e;
        b bVar = this.f10363ai;
        if (bVar.f10397b == 1 && bVar.f10396a != null) {
            return bVar.m10805b();
        }
        HashMap map = new HashMap();
        int size = this.f10330C.size();
        String str2 = "";
        for (int i9 = 0; i9 < size; i9++) {
            try {
                String str3 = this.f10330C.get(i9);
                str2 = str2 + str3 + "|";
                map.put(str3, map.containsKey(str3) ? Integer.valueOf(((Integer) map.get(str3)).intValue() + 1) : 1);
            } catch (Exception unused) {
                return this.f10383u;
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
        return (str4 == null || (str = this.f10383u) == null || str4.equals(str) || (c4285e = this.f10330C) == null || c4285e.size() != this.f10329B || (this.f10330C.get(size + (-3)).equals(str4) && this.f10330C.get(size + (-2)).equals(str4) && this.f10330C.get(size - 1).equals(str4))) ? str4 : this.f10383u;
    }

    /* renamed from: g */
    public String m10791g() {
        return this.f10383u;
    }

    /* renamed from: h */
    public String m10792h() {
        return this.f10384v;
    }

    /* renamed from: C */
    public static /* synthetic */ int m10723C(C4288h c4288h) {
        int i9 = c4288h.f10341N;
        c4288h.f10341N = i9 + 1;
        return i9;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k */
    public void m10765k() {
        if (this.f10374l) {
            this.f10370h = true;
            this.f10361ag.m10822d();
            this.f10372j.m10833a();
            this.f10373k = System.currentTimeMillis();
        }
    }

    /* renamed from: m */
    private void m10769m() {
        for (int i9 = this.f10339L; i9 >= 0 && this.f10338K.size() > 0; i9--) {
            this.f10338K.remove(0);
        }
        this.f10339L = -1;
    }

    /* renamed from: u */
    public static /* synthetic */ int m10777u(C4288h c4288h) {
        int i9 = c4288h.f10378p;
        c4288h.f10378p = i9 + 1;
        return i9;
    }

    /* renamed from: y */
    public static /* synthetic */ int m10781y(C4288h c4288h) {
        int i9 = c4288h.f10340M;
        c4288h.f10340M = i9 + 1;
        return i9;
    }

    /* renamed from: e */
    public boolean m10789e() {
        return this.f10374l;
    }

    /* renamed from: f */
    public boolean m10790f() {
        return this.f10374l && this.f10361ag.m10824e();
    }

    /* renamed from: i */
    public boolean m10793i() {
        return this.f10356ab;
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        if (sensorEvent.sensor.getType() != 6) {
            return;
        }
        final float[] fArr = (float[]) sensorEvent.values.clone();
        if (m10793i()) {
            try {
                this.f10354a.post(new Runnable() { // from class: com.baidu.location.indoor.h.4
                    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                    @Override // java.lang.Runnable
                    public void run() {
                        NBSRunnableInstrumentation.preRunMethod(this);
                        C4287g.m10716a(fArr[0], System.currentTimeMillis());
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                });
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* renamed from: c */
    public synchronized void m10787c() {
        try {
            if (this.f10374l) {
                return;
            }
            C4295a.m10888b();
            this.f10376n = System.currentTimeMillis();
            this.f10377o = System.currentTimeMillis();
            C4291k.m10840a().m10849a(this.f10380r);
            h hVar = new h();
            this.f10371i = hVar;
            hVar.start();
            this.f10375m = false;
            this.f10374l = true;
            if (this.f10344Q == null) {
                this.f10344Q = new C4286f(ServiceC4190f.getServiceContext());
            }
            this.f10340M = 0;
            this.f10381s = 0;
            C4169t.m9869a().m9872b(true);
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: d */
    public synchronized void m10788d() {
        try {
            if (this.f10374l) {
                this.f10374l = false;
                C4291k.m10840a().m10851b(this.f10380r);
                C4293m c4293m = this.f10347T;
                if (c4293m != null && c4293m.m10872c()) {
                    this.f10347T.m10868a();
                }
                C4281a c4281a = this.f10342O;
                if (c4281a != null) {
                    c4281a.m10640c();
                }
                C4286f c4286f = this.f10344Q;
                if (c4286f != null) {
                    c4286f.m10706c();
                }
                h hVar = this.f10371i;
                if (hVar != null) {
                    hVar.f10450b = false;
                    this.f10371i.interrupt();
                    this.f10371i = null;
                }
                m10762j();
                this.f10375m = false;
                C4147b.m9579a().m9593c();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: a */
    public static C4288h m10729a() {
        return f.f10441a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public String m10730a(int i9) {
        if (this.f10338K.size() == 0) {
            return "&dr=0:0";
        }
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("&dr=");
            this.f10338K.get(0).f10457d = 1;
            sb.append(this.f10338K.get(0).toString());
            int i10 = this.f10338K.get(0).f10454a;
            for (int i11 = 1; i11 < this.f10338K.size() && i11 <= i9; i11++) {
                this.f10338K.get(i11).f10457d = this.f10338K.get(i11).f10454a - i10;
                sb.append(C6273f.f19308b);
                sb.append(this.f10338K.get(i11).toString());
                i10 = this.f10338K.get(i11).f10454a;
            }
            return sb.toString();
        } catch (Exception e10) {
            e10.printStackTrace();
            return "&dr=0:0";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public String m10731a(C4250k c4250k) {
        String str;
        String strM10433a;
        StringBuilder sb;
        int iM10502a = c4250k.m10502a();
        if (iM10502a <= this.f10367e) {
            strM10433a = C4242f.m10413a().m10433a(this.f10367e, true, c4250k, C4280i.f10149ay);
            str = "&aprk=0";
            if (strM10433a == null || "null".equals(strM10433a)) {
                return "&aprk=0";
            }
            sb = new StringBuilder();
        } else {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (int i9 = 0; i9 < iM10502a; i9++) {
                String lowerCase = c4250k.f9912a.get(i9).BSSID.replaceAll(":", "").toLowerCase();
                C4281a c4281a = this.f10342O;
                if (c4281a == null || !c4281a.m10639b(lowerCase)) {
                    arrayList2.add(c4250k.f9912a.get(i9));
                } else {
                    arrayList.add(c4250k.f9912a.get(i9));
                }
            }
            str = arrayList.size() > 0 ? "&aprk=3" : "";
            if ("".equals(str)) {
                C4281a c4281a2 = this.f10342O;
                str = (c4281a2 == null || !c4281a2.m10636a()) ? "&aprk=1" : "&aprk=2";
            }
            arrayList.addAll(arrayList2);
            c4250k.f9912a = arrayList;
            strM10433a = C4242f.m10413a().m10433a(this.f10367e, true, c4250k, C4280i.f10149ay);
            sb = new StringBuilder();
        }
        sb.append(strM10433a);
        sb.append(str);
        return sb.toString();
    }

    /* renamed from: b */
    public synchronized void m10786b() {
        if (this.f10374l) {
            this.f10330C.clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m10734a(Message message) throws Throwable {
        boolean z9;
        C4289i c4289i;
        if (this.f10374l) {
            this.f10375m = false;
            BDLocation bDLocation = (BDLocation) message.obj;
            if (bDLocation.getLocType() == 161) {
                if (bDLocation.getFloor() != null && (bDLocation.getBuildingID() == null || "".equals(bDLocation.getBuildingID()))) {
                    bDLocation.setBuildingID(MapController.DEFAULT_LAYER_TAG);
                }
                m10769m();
                if (bDLocation.getIndoorSurpportPolygon() != null && bDLocation.getIndoorLocationSurpportBuidlingID() != null && ((c4289i = this.f10385w) == null || !c4289i.m10836a().equals(bDLocation.getBuildingID()))) {
                    String[] strArrSplit = bDLocation.getIndoorSurpportPolygon().split("\\|");
                    Location[] locationArr = new Location[strArrSplit.length];
                    for (int i9 = 0; i9 < strArrSplit.length; i9++) {
                        String[] strArrSplit2 = strArrSplit[i9].split(",");
                        Location location = new Location("gps");
                        location.setLatitude(Double.valueOf(strArrSplit2[1]).doubleValue());
                        location.setLongitude(Double.valueOf(strArrSplit2[0]).doubleValue());
                        locationArr[i9] = location;
                    }
                    this.f10385w = new C4289i(bDLocation.getIndoorLocationSurpportBuidlingID(), locationArr);
                }
                if (m10793i() && bDLocation.getLocType() == 161) {
                    if ("ble".equals(bDLocation.getNetworkLocationType())) {
                        C4287g.m10715a(bDLocation.getLongitude(), bDLocation.getLatitude(), bDLocation.getFloor(), bDLocation.getInOutStatus(), System.currentTimeMillis(), C4284d.m10667a().m10680d());
                        this.f10346S = true;
                    } else {
                        C4287g.m10715a(0.0d, 0.0d, bDLocation.getFloor(), bDLocation.getInOutStatus(), System.currentTimeMillis(), C4284d.m10667a().m10680d());
                        this.f10346S = false;
                    }
                }
                this.f10378p = 0;
                if (bDLocation.getBuildingID() == null || bDLocation.getFloor() == null) {
                    if (m10793i() && (z9 = this.f10346S)) {
                        double[] dArrM10887a = C4295a.m10887a(z9, bDLocation);
                        if (dArrM10887a != null) {
                            double d10 = dArrM10887a[0];
                            if (d10 != -1.0d && d10 == 0.0d) {
                                bDLocation.setLongitude(dArrM10887a[1]);
                                bDLocation.setLatitude(dArrM10887a[2]);
                                bDLocation.setFusionLocInfo("res", dArrM10887a);
                                bDLocation.setRadius((float) dArrM10887a[5]);
                                bDLocation.setDirection((float) dArrM10887a[6]);
                                bDLocation.setSpeed((float) dArrM10887a[8]);
                                if (!this.f10361ag.m10815a(bDLocation, dArrM10887a[5], "wifi")) {
                                    m10788d();
                                    return;
                                }
                            }
                        }
                    }
                } else {
                    this.f10375m = true;
                    bDLocation.setIndoorLocMode(true);
                    if (bDLocation.getRetFields("tp") == null || !bDLocation.getRetFields("tp").equalsIgnoreCase("ble")) {
                        this.f10345R = false;
                    } else {
                        bDLocation.setRadius(8.0f);
                        bDLocation.setNetworkLocationType("ble");
                        this.f10345R = true;
                    }
                    this.f10384v = bDLocation.getBuildingID();
                    this.f10386x = bDLocation.getBuildingName();
                    this.f10388z = bDLocation.getNetworkLocationType();
                    this.f10328A = bDLocation.isParkAvailable();
                    this.f10363ai.m10797a(bDLocation);
                    String floor = bDLocation.getFloor();
                    String strM10766l = m10766l();
                    if (floor != null && strM10766l != null && !floor.equals(strM10766l)) {
                        return;
                    }
                    if (this.f10383u == null) {
                        this.f10383u = bDLocation.getFloor();
                    }
                    C4296a.m10890a().m10913a(bDLocation.getLongitude(), bDLocation.getLatitude());
                    m10740a(bDLocation.getBuildingName(), bDLocation.getFloor());
                    if (floor != null && strM10766l != null && !floor.equals(strM10766l)) {
                        return;
                    }
                    if (!floor.equalsIgnoreCase(this.f10383u) && this.f10353Z) {
                        this.f10361ag.m10809a();
                        C4295a.m10889c();
                        this.f10355aa = C4295a.m10884a(bDLocation.getFloor());
                    }
                    this.f10383u = bDLocation.getFloor();
                    double dM10852c = C4291k.m10840a().m10852c();
                    if (dM10852c >= 0.0d && bDLocation.getDirection() <= 0.0f) {
                        bDLocation.setDirection((float) dM10852c);
                    }
                    double[] dArrM10887a2 = C4295a.m10887a(this.f10346S, bDLocation);
                    if (dArrM10887a2 != null) {
                        double d11 = dArrM10887a2[0];
                        if (d11 != -1.0d && d11 == 0.0d) {
                            bDLocation.setLongitude(dArrM10887a2[1]);
                            bDLocation.setLatitude(dArrM10887a2[2]);
                            bDLocation.setFusionLocInfo("res", dArrM10887a2);
                            bDLocation.setRadius((float) dArrM10887a2[5]);
                            bDLocation.setDirection((float) dArrM10887a2[6]);
                            bDLocation.setSpeed((float) dArrM10887a2[8]);
                            if (!this.f10361ag.m10815a(bDLocation, dArrM10887a2[5], "wifi")) {
                                m10788d();
                                return;
                            }
                        }
                    }
                }
                this.f10334G = bDLocation.getLatitude();
                this.f10333F = bDLocation.getLongitude();
            } else if (bDLocation.getLocType() == 63) {
                int i10 = this.f10378p + 1;
                this.f10378p = i10;
                if (i10 <= 10) {
                    return;
                } else {
                    m10788d();
                }
            } else {
                this.f10378p = 0;
            }
            if (this.f10375m) {
                if (bDLocation.getTime() == null) {
                    bDLocation.setTime(this.f10364b.format(new Date()));
                }
                BDLocation bDLocation2 = new BDLocation(bDLocation);
                bDLocation2.setNetworkLocationType(bDLocation2.getNetworkLocationType() + "2");
                C4293m c4293m = this.f10347T;
                if (c4293m == null || !c4293m.m10872c()) {
                    m10736a(bDLocation2, 21);
                } else {
                    this.f10347T.m10870a(bDLocation2);
                }
            }
            this.f10372j.m10834c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m10735a(BDLocation bDLocation) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m10736a(BDLocation bDLocation, int i9) {
        String strM10719b;
        Location locationM10400h;
        if (bDLocation == null) {
            return;
        }
        if (m10793i()) {
            int iM10713a = C4287g.m10713a(2);
            if (iM10713a == 1 || iM10713a == 2) {
                String str = C4287g.m10720b(2).split("_")[0];
                if (str != null && !"".equals(str)) {
                    bDLocation.setFloor(str.toUpperCase());
                }
                C4282b c4282bM10663b = C4283c.m10655a().m10663b();
                if (c4282bM10663b != null && c4282bM10663b.m10646d() == 1) {
                    strM10719b = C4287g.m10719b();
                    if (!"".equals(strM10719b) && !"unknow".equals(strM10719b)) {
                        bDLocation.setBuildingID(strM10719b);
                    }
                }
                if ((iM10713a != 2 || iM10713a == 0) && C4238d.m10331a().m10403k() && (locationM10400h = C4238d.m10331a().m10400h()) != null) {
                    double[] dArrCoorEncrypt = Jni.coorEncrypt(locationM10400h.getLongitude(), locationM10400h.getLatitude(), BDLocation.BDLOCATION_WGS84_TO_GCJ02);
                    bDLocation.setLongitude(dArrCoorEncrypt[0]);
                    bDLocation.setLatitude(dArrCoorEncrypt[1]);
                }
            } else {
                if (iM10713a == 0) {
                    strM10719b = null;
                    bDLocation.setFloor(null);
                    bDLocation.setBuildingID(strM10719b);
                }
                if (iM10713a != 2) {
                    double[] dArrCoorEncrypt2 = Jni.coorEncrypt(locationM10400h.getLongitude(), locationM10400h.getLatitude(), BDLocation.BDLOCATION_WGS84_TO_GCJ02);
                    bDLocation.setLongitude(dArrCoorEncrypt2[0]);
                    bDLocation.setLatitude(dArrCoorEncrypt2[1]);
                } else {
                    double[] dArrCoorEncrypt22 = Jni.coorEncrypt(locationM10400h.getLongitude(), locationM10400h.getLatitude(), BDLocation.BDLOCATION_WGS84_TO_GCJ02);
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
            bDLocation.setIndoorNetworkState(this.f10349V);
            C4147b.m9579a().m9588a(bDLocation);
            return;
        }
        if (this.f10350W != null) {
            if (bDLocation.getAddrStr() == null && this.f10350W.getAddrStr() != null) {
                bDLocation.setAddr(this.f10350W.getAddress());
                bDLocation.setAddrStr(this.f10350W.getAddrStr());
            }
            if (bDLocation.getPoiList() == null && this.f10350W.getPoiList() != null) {
                bDLocation.setPoiList(this.f10350W.getPoiList());
            }
            if (bDLocation.getPoiRegion() == null && this.f10350W.getPoiRegion() != null) {
                bDLocation.setPoiRegion(new PoiRegion(this.f10350W.getPoiRegion()));
            }
            if (bDLocation.getLocationDescribe() == null && this.f10350W.getLocationDescribe() != null) {
                bDLocation.setLocationDescribe(this.f10350W.getLocationDescribe());
            }
            bDLocation.setNrlData(this.f10350W.getNrlResult());
            bDLocation.setIsInIndoorPark(this.f10350W.isInIndoorPark());
        }
        bDLocation.setTime(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US).format(new Date(System.currentTimeMillis())));
        if (bDLocation.getNetworkLocationType().contains("2")) {
            String networkLocationType = bDLocation.getNetworkLocationType();
            bDLocation.setNetworkLocationType(networkLocationType.substring(0, networkLocationType.length() - 1));
            bDLocation.setUserIndoorState(1);
            bDLocation.setIndoorNetworkState(this.f10349V);
            C4147b.m9579a().m9588a(bDLocation);
            BDLocation bDLocation2 = new BDLocation(bDLocation);
            bDLocation2.setRadius(this.f10345R ? 8.0f : 15.0f);
            Message messageObtainMessage = this.f10354a.obtainMessage(IMediaPlayer.MEDIA_INFO_NOT_SEEKABLE);
            messageObtainMessage.obj = bDLocation2;
            messageObtainMessage.sendToTarget();
        }
    }

    /* renamed from: a */
    private void m10740a(final String str, final String str2) throws IOException {
        String str3 = this.f10386x;
        if (str3 != null && str3.equals(str) && this.f10353Z) {
            return;
        }
        C4296a c4296aM10890a = C4296a.m10890a();
        c4296aM10890a.m10914a("gcj02");
        c4296aM10890a.m10915a(str, new C4296a.c() { // from class: com.baidu.location.indoor.h.3
            @Override // com.baidu.location.indoor.mapversion.p114b.C4296a.c
            /* renamed from: a */
            public void mo10796a(boolean z9, String str4) {
                C4288h.this.f10353Z = z9;
                if (z9) {
                    C4288h.this.f10355aa = C4295a.m10884a(str2);
                }
            }
        });
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0054, code lost:
    
        r2 = r4.f10565a;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean m10783a(double d10, double d11) {
        Map<String, C4297b.b> mapM10932d;
        if (!C4297b.m10928a().m10931c() || !C4297b.m10928a().m10930b() || (mapM10932d = C4297b.m10928a().m10932d()) == null) {
            return false;
        }
        String str = null;
        try {
            Iterator<String> it = mapM10932d.keySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                C4297b.b bVar = mapM10932d.get(it.next());
                if (d10 > bVar.f10569e && d10 < bVar.f10567c && d11 > bVar.f10570f && d11 < bVar.f10568d) {
                    break;
                }
            }
        } catch (ConcurrentModificationException | Exception e10) {
            e10.printStackTrace();
        }
        return str != null;
    }

    /* renamed from: a */
    public boolean m10784a(Location location, ArrayList<ArrayList<Float>> arrayList) {
        int size = arrayList.size();
        if (m10793i()) {
            double[] dArrCoorEncrypt = Jni.coorEncrypt(location.getLongitude(), location.getLatitude(), BDLocation.BDLOCATION_WGS84_TO_GCJ02);
            C4287g.m10714a(dArrCoorEncrypt[0], dArrCoorEncrypt[1], location.getAccuracy(), location.getSpeed(), location.getBearing(), location.getAltitude(), size, System.currentTimeMillis());
        }
        if (size == 0 || !C4238d.m10331a().m10403k() || (!this.f10374l && location.getSpeed() > 3.0f)) {
            return false;
        }
        double[] dArrCoorEncrypt2 = Jni.coorEncrypt(location.getLongitude(), location.getLatitude(), BDLocation.BDLOCATION_WGS84_TO_GCJ02);
        double d10 = dArrCoorEncrypt2[0];
        double d11 = dArrCoorEncrypt2[1];
        double accuracy = location.getAccuracy();
        location.getBearing();
        double altitude = location.getAltitude();
        location.getSpeed();
        boolean z9 = m10783a(d10, d11) || this.f10365c == 1;
        if (!this.f10374l && !z9) {
            return false;
        }
        try {
            this.f10361ag.m10811a(location, z9);
        } catch (Exception unused) {
        }
        if (this.f10361ag.m10819b()) {
            m10787c();
            return true;
        }
        if (!m10789e()) {
            return false;
        }
        if (this.f10361ag.m10814a(d10, d11, accuracy)) {
            C4295a.m10889c();
        }
        this.f10360af.m10806a(accuracy, d10, d11, altitude);
        return false;
    }

    /* renamed from: a */
    public boolean m10785a(Bundle bundle) {
        if (bundle == null) {
            return false;
        }
        this.f10365c = bundle.getInt("mode");
        return true;
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i9) {
    }
}
