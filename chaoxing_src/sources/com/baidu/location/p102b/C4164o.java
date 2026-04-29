package com.baidu.location.p102b;

import android.location.Location;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.alipay.sdk.app.PayTask;
import com.baidu.location.Address;
import com.baidu.location.BDLocation;
import com.baidu.location.Poi;
import com.baidu.location.PoiRegion;
import com.baidu.location.ServiceC4190f;
import com.baidu.location.indoor.C4288h;
import com.baidu.location.p101a.C4143a;
import com.baidu.location.p102b.AbstractC4161l;
import com.baidu.location.p103c.C4177b;
import com.baidu.location.p105e.C4183a;
import com.baidu.location.p105e.C4186d;
import com.baidu.location.p106f.C4191a;
import com.baidu.location.p106f.C4232b;
import com.baidu.location.p106f.C4236c;
import com.baidu.location.p106f.C4238d;
import com.baidu.location.p106f.C4242f;
import com.baidu.location.p106f.C4250k;
import com.baidu.location.p110h.C4271b;
import com.baidu.location.p110h.C4280i;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import p284n2.C6273f;
import p352t4.C7255b;

/* renamed from: com.baidu.location.b.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4164o extends AbstractC4161l {

    /* renamed from: h */
    public static String f9266h = "0";

    /* renamed from: j */
    public static boolean f9267j;

    /* renamed from: k */
    private static C4164o f9268k;

    /* renamed from: B */
    private long f9270B;

    /* renamed from: F */
    private double f9274F;

    /* renamed from: G */
    private double f9275G;

    /* renamed from: g */
    public AbstractC4161l.c f9297g;

    /* renamed from: l */
    private boolean f9299l = true;

    /* renamed from: m */
    private String f9300m = null;

    /* renamed from: n */
    private BDLocation f9301n = null;

    /* renamed from: o */
    private BDLocation f9302o = null;

    /* renamed from: p */
    private Location f9303p = null;

    /* renamed from: q */
    private C4250k f9304q = null;

    /* renamed from: r */
    private C4191a f9305r = null;

    /* renamed from: s */
    private HashSet<String> f9306s = null;

    /* renamed from: t */
    private C4250k f9307t = null;

    /* renamed from: u */
    private C4191a f9308u = null;

    /* renamed from: v */
    private boolean f9309v = true;

    /* renamed from: w */
    private volatile boolean f9310w = false;

    /* renamed from: x */
    private boolean f9311x = false;

    /* renamed from: y */
    private long f9312y = 0;

    /* renamed from: z */
    private long f9313z = 0;

    /* renamed from: A */
    private Address f9269A = null;

    /* renamed from: C */
    private String f9271C = null;

    /* renamed from: D */
    private List<Poi> f9272D = null;

    /* renamed from: E */
    private PoiRegion f9273E = null;

    /* renamed from: H */
    private boolean f9276H = false;

    /* renamed from: I */
    private long f9277I = 0;

    /* renamed from: J */
    private long f9278J = 0;

    /* renamed from: K */
    private a f9279K = null;

    /* renamed from: L */
    private boolean f9280L = false;

    /* renamed from: M */
    private boolean f9281M = false;

    /* renamed from: N */
    private boolean f9282N = true;

    /* renamed from: i */
    public final Handler f9298i = new AbstractC4161l.b();

    /* renamed from: O */
    private boolean f9283O = false;

    /* renamed from: P */
    private boolean f9284P = false;

    /* renamed from: Q */
    private b f9285Q = null;

    /* renamed from: R */
    private boolean f9286R = false;

    /* renamed from: S */
    private int f9287S = 0;

    /* renamed from: T */
    private long f9288T = 0;

    /* renamed from: U */
    private boolean f9289U = false;

    /* renamed from: V */
    private String f9290V = null;

    /* renamed from: W */
    private boolean f9291W = false;

    /* renamed from: X */
    private boolean f9292X = false;

    /* renamed from: Y */
    private boolean f9293Y = false;

    /* renamed from: Z */
    private long f9294Z = 0;

    /* renamed from: aa */
    private Address f9295aa = null;

    /* renamed from: ab */
    private boolean f9296ab = true;

    /* renamed from: c */
    public static synchronized C4164o m9793c() {
        try {
            if (f9268k == null) {
                f9268k = new C4164o();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f9268k;
    }

    /* renamed from: o */
    private String[] m9807o() {
        boolean z9;
        String[] strArr = {"", "Location failed beacuse we can not get any loc information!"};
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("&apl=");
        int iM10601b = C4280i.m10601b(ServiceC4190f.getServiceContext());
        if (iM10601b == 1) {
            strArr[1] = "Location failed beacuse we can not get any loc information in airplane mode, you can turn it off and try again!!";
        }
        stringBuffer.append(iM10601b);
        String strM10614e = C4280i.m10614e(ServiceC4190f.getServiceContext());
        if (strM10614e.contains("per=0|0|")) {
            strArr[1] = "Location failed beacuse we can not get any loc information without any location permission!";
        }
        stringBuffer.append(strM10614e);
        if (Build.VERSION.SDK_INT >= 23) {
            stringBuffer.append("&loc=");
            int iM10607c = C4280i.m10607c(ServiceC4190f.getServiceContext());
            if (iM10607c == 0) {
                strArr[1] = "Location failed beacuse we can not get any loc information with the phone loc mode is off, you can turn it on and try again!";
                z9 = true;
            } else {
                z9 = false;
            }
            stringBuffer.append(iM10607c);
        } else {
            z9 = false;
        }
        stringBuffer.append("&lmd=");
        int iM10607c2 = C4280i.m10607c(ServiceC4190f.getServiceContext());
        if (iM10607c2 >= 0) {
            stringBuffer.append(iM10607c2);
        }
        String strM10455h = C4242f.m10413a().m10455h();
        String strM10463p = C4242f.m10413a().m10463p();
        stringBuffer.append(strM10463p);
        stringBuffer.append(strM10455h);
        stringBuffer.append(C4280i.m10617f(ServiceC4190f.getServiceContext()));
        if (iM10601b == 1) {
            C4155f.m9651a().m9652a(62, 7, "Location failed beacuse we can not get any loc information in airplane mode, you can turn it off and try again!!");
        } else if (strM10614e.contains("per=0|0|")) {
            C4155f.m9651a().m9652a(62, 4, "Location failed beacuse we can not get any loc information without any location permission!");
        } else if (z9) {
            C4155f.m9651a().m9652a(62, 5, "Location failed beacuse we can not get any loc information with the phone loc mode is off, you can turn it on and try again!");
        } else if (strM10455h != null && strM10463p != null && strM10455h.equals("&sim=1") && !strM10463p.equals("&wifio=1")) {
            C4155f.m9651a().m9652a(62, 6, "Location failed beacuse we can not get any loc information , you can insert a sim card or open wifi and try again!");
        } else if (!C4280i.m10626l()) {
            C4155f.m9651a().m9652a(62, 9, "Location failed beacuse we can not get any loc information!");
        }
        strArr[0] = stringBuffer.toString();
        return strArr;
    }

    /* renamed from: p */
    private void m9808p() {
        this.f9310w = false;
        this.f9281M = false;
        this.f9282N = false;
        this.f9276H = false;
        m9809q();
        if (this.f9296ab) {
            this.f9296ab = false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x009e  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Address m9810a(BDLocation bDLocation) {
        Address addressBuild;
        if (C4280i.f10158e.equals("all") || C4280i.f10160g || C4280i.f10162i) {
            float[] fArr = new float[2];
            Location.distanceBetween(this.f9275G, this.f9274F, bDLocation.getLatitude(), bDLocation.getLongitude(), fArr);
            float f10 = fArr[0];
            if (f10 >= 100.0d) {
                if (this.f9269A == null) {
                    addressBuild = System.currentTimeMillis() - this.f9294Z < PayTask.f7964j ? this.f9295aa : null;
                } else if (f10 < 1000.0d) {
                    addressBuild = new Address.Builder().country(this.f9269A.country).countryCode(this.f9269A.countryCode).province(this.f9269A.province).city(this.f9269A.city).cityCode(this.f9269A.cityCode).district(this.f9269A.district).adcode(this.f9269A.adcode).town(this.f9269A.town).build();
                }
                this.f9271C = null;
                this.f9272D = null;
                this.f9273E = null;
                this.f9276H = true;
                this.f9298i.post(new Runnable() { // from class: com.baidu.location.b.o.1
                    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                    @Override // java.lang.Runnable
                    public void run() {
                        NBSRunnableInstrumentation.preRunMethod(this);
                        C4164o.this.m9803g(null);
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                });
                return addressBuild;
            }
            Address address = this.f9269A;
            if (address != null) {
                return address;
            }
        }
        return null;
    }

    /* renamed from: b */
    public void m9812b(Message message) {
        if (this.f9283O) {
            m9794c(message);
        }
    }

    /* renamed from: d */
    public void m9815d() {
        this.f9309v = true;
        this.f9310w = false;
        this.f9283O = true;
        m9805m();
    }

    /* renamed from: e */
    public void m9816e() {
        this.f9310w = false;
        this.f9311x = false;
        this.f9281M = false;
        this.f9282N = true;
        m9823l();
        this.f9283O = false;
    }

    /* renamed from: f */
    public String m9817f() {
        return this.f9271C;
    }

    /* renamed from: g */
    public List<Poi> m9818g() {
        return this.f9272D;
    }

    /* renamed from: h */
    public PoiRegion m9819h() {
        return this.f9273E;
    }

    /* renamed from: l */
    public void m9823l() {
        this.f9301n = null;
    }

    @NBSInstrumented
    /* renamed from: com.baidu.location.b.o$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        private a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C4164o.this.f9280L) {
                C4164o.this.f9280L = false;
                if (!C4164o.this.f9281M && !C4238d.m10331a().m10403k()) {
                    C4164o.this.m9811a(false, false);
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    @NBSInstrumented
    /* renamed from: com.baidu.location.b.o$b */
    public class b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        private b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C4164o.this.f9286R) {
                C4164o.this.f9286R = false;
            }
            if (C4164o.this.f9311x) {
                C4164o.this.f9311x = false;
                C4164o.this.m9804h(null);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: c */
    private void m9794c(Message message) {
        if (C4280i.f10148ax && !C4280i.m10611d(ServiceC4190f.getServiceContext())) {
            BDLocation bDLocation = new BDLocation();
            bDLocation.setLocType(62);
            C4147b.m9579a().m9588a(bDLocation);
            return;
        }
        if (C4280i.m10604b()) {
            Log.d("baidu_location_service", "isInforbiddenTime on request location ...");
        }
        if (message.getData().getBoolean("isWaitingLocTag", false)) {
            f9267j = true;
        }
        if (C4288h.m10729a().m10790f()) {
            return;
        }
        C4236c.m10317a().m10322b();
        int iM9596d = C4147b.m9579a().m9596d(message);
        if (iM9596d == 1) {
            m9797d(message);
            return;
        }
        if (iM9596d == 2) {
            if (C4238d.m10331a().m10403k()) {
                m9800e(message);
            }
        } else {
            if (iM9596d != 3 && iM9596d != 4) {
                throw new IllegalArgumentException(String.format("this type %d is illegal", Integer.valueOf(iM9596d)));
            }
            m9803g(message);
        }
    }

    /* renamed from: d */
    private void m9797d(Message message) {
        if (C4238d.m10331a().m10403k()) {
            m9800e(message);
            C4169t.m9869a().m9873c();
        } else {
            m9803g(message);
            C4169t.m9869a().m9871b();
        }
    }

    /* renamed from: e */
    private void m9800e(Message message) {
        BDLocation bDLocation = new BDLocation(C4238d.m10331a().m10399g());
        Location locationM10400h = C4238d.m10331a().m10400h();
        if (locationM10400h != null && BDLocation.BDLOCATION_GNSS_PROVIDER_FROM_BAIDU_BEIDOU.equals(locationM10400h.getProvider())) {
            bDLocation.setGnssProvider(BDLocation.BDLOCATION_GNSS_PROVIDER_FROM_BAIDU_BEIDOU);
        }
        if (locationM10400h != null) {
            bDLocation.setExtrainfo(locationM10400h.getExtras());
        }
        if (C4280i.f10158e.equals("all") || C4280i.f10160g || C4280i.f10162i) {
            float[] fArr = new float[2];
            Location.distanceBetween(this.f9275G, this.f9274F, bDLocation.getLatitude(), bDLocation.getLongitude(), fArr);
            if (fArr[0] < 100.0f) {
                Address address = this.f9269A;
                if (address != null) {
                    bDLocation.setAddr(address);
                }
                String str = this.f9271C;
                if (str != null) {
                    bDLocation.setLocationDescribe(str);
                }
                List<Poi> list = this.f9272D;
                if (list != null) {
                    bDLocation.setPoiList(list);
                }
                PoiRegion poiRegion = this.f9273E;
                if (poiRegion != null) {
                    bDLocation.setPoiRegion(poiRegion);
                }
            } else {
                this.f9276H = true;
                m9803g(null);
            }
        }
        this.f9301n = bDLocation;
        this.f9302o = null;
        m9798d(bDLocation);
    }

    /* renamed from: f */
    private void m9802f(Message message) {
        b bVar;
        if (!C4242f.m10413a().m10458k()) {
            m9804h(message);
            return;
        }
        this.f9311x = true;
        if (this.f9285Q == null) {
            this.f9285Q = new b();
        }
        if (this.f9286R && (bVar = this.f9285Q) != null) {
            this.f9298i.removeCallbacks(bVar);
        }
        this.f9298i.postDelayed(this.f9285Q, 3500L);
        this.f9286R = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public void m9803g(Message message) {
        this.f9287S = 0;
        if (!this.f9309v) {
            m9802f(message);
            this.f9278J = SystemClock.uptimeMillis();
            return;
        }
        this.f9287S = 1;
        this.f9278J = SystemClock.uptimeMillis();
        if (C4242f.m10413a().m10445b(C4280i.f10130af)) {
            m9802f(message);
        } else {
            m9804h(message);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00cf  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m9804h(Message message) {
        Location locationM10324d;
        boolean zM10320a;
        String str;
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f9312y;
        if (!this.f9310w || jCurrentTimeMillis > 12000) {
            if (System.currentTimeMillis() - this.f9312y > 0 && System.currentTimeMillis() - this.f9312y < 1000) {
                if (this.f9301n != null) {
                    C4147b.m9579a().m9588a(this.f9301n);
                }
                m9808p();
                return;
            }
            this.f9310w = true;
            this.f9299l = m9786a(this.f9305r, this.f9306s);
            boolean zM9787a = m9787a(this.f9304q);
            boolean zM10626l = C4280i.m10626l();
            if (zM10626l) {
                locationM10324d = C4236c.m10317a().m10324d();
                zM10320a = C4236c.m10317a().m10320a(this.f9303p, locationM10324d);
            } else {
                locationM10324d = null;
                zM10320a = false;
            }
            if (!zM9787a && !this.f9299l && this.f9301n != null && !this.f9276H && !C4242f.m10413a().m10461n() && !zM10320a) {
                if (this.f9302o != null && System.currentTimeMillis() - this.f9313z > 30000) {
                    this.f9301n = this.f9302o;
                    this.f9302o = null;
                }
                if (C4169t.m9869a().m9874d()) {
                    this.f9301n.setDirection(C4169t.m9869a().m9875e());
                }
                if (this.f9301n.getLocType() == 62) {
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - this.f9288T;
                    if (jCurrentTimeMillis2 <= 0) {
                        jCurrentTimeMillis2 = 0;
                    }
                    if (this.f9301n.getLocType() == 61 || this.f9301n.getLocType() == 161 || this.f9301n.getLocType() == 160 || (this.f9301n.getLocType() == 62 && jCurrentTimeMillis2 < C7255b.f22713a)) {
                        C4147b.m9579a().m9588a(this.f9301n);
                        m9808p();
                        return;
                    }
                }
            }
            this.f9312y = System.currentTimeMillis();
            String strM9746a = m9746a((String) null);
            this.f9284P = false;
            if (strM9746a == null) {
                this.f9284P = true;
                this.f9288T = System.currentTimeMillis();
                String[] strArrM9807o = new String[2];
                try {
                    strArrM9807o = m9807o();
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
                long jCurrentTimeMillis3 = System.currentTimeMillis();
                if (jCurrentTimeMillis3 - this.f9277I > 60000) {
                    this.f9277I = jCurrentTimeMillis3;
                }
                String strM10464q = C4242f.m10413a().m10464q();
                if (strM10464q != null) {
                    str = strM10464q + m9749b() + strArrM9807o[0];
                } else {
                    str = "" + m9749b() + strArrM9807o[0];
                }
                if (this.f9220b != null && C4242f.m10413a().m10443b(this.f9220b) != null) {
                    str = C4242f.m10413a().m10443b(this.f9220b) + str;
                }
                String strM10543a = C4271b.m10541a().m10543a(true);
                if (strM10543a != null) {
                    str = str + strM10543a;
                }
            } else {
                str = strM9746a + C4280i.m10614e(ServiceC4190f.getServiceContext());
            }
            String strM9559b = C4143a.m9554a().m9559b();
            if (strM9559b != null) {
                str = str + "&ak=" + strM9559b + "&aks=lbs_locsdk";
            }
            if (zM10626l) {
                String strM10321b = C4236c.m10317a().m10321b(locationM10324d);
                if (strM10321b != null) {
                    str = str + strM10321b + "&per_c=1";
                }
                this.f9303p = locationM10324d;
            }
            if (this.f9300m != null) {
                str = str + this.f9300m;
                this.f9300m = null;
            }
            String str2 = str + C4153e.m9637a().m9648c();
            long jM10441b = this.f9219a != null ? C4242f.m10413a().m10441b(this.f9219a) : 0L;
            if (str2.length() > C4280i.f10112aN) {
                String[] strArrSplit = str2.split("&cl_list=");
                if (strArrSplit.length == 2) {
                    String[] strArrSplit2 = strArrSplit[1].split("&", 2);
                    if (strArrSplit2.length == 2) {
                        str2 = strArrSplit[0] + "&cl_list=null&" + strArrSplit2[1];
                    } else {
                        str2 = strArrSplit[0] + "&cl_list=null";
                    }
                }
            }
            this.f9297g.m9750a(str2, jM10441b);
            this.f9305r = this.f9220b;
            this.f9306s = this.f9221c;
            this.f9304q = this.f9219a;
            if (!C4238d.m10331a().m10403k()) {
                m9806n();
            }
            if (C4186d.m10135a().m10151h()) {
                if (this.f9279K == null) {
                    this.f9279K = new a();
                }
                this.f9298i.postDelayed(this.f9279K, C4186d.m10135a().m10143a(C4232b.m10311a(C4242f.m10413a().m10454g())));
                this.f9280L = true;
            }
            if (this.f9309v) {
                this.f9309v = false;
                if (C4242f.m10413a().m10460m() && message != null && C4147b.m9579a().m9599e(message) < 1000 && C4186d.m10135a().m10147d()) {
                    C4186d.m10135a().m10152i();
                }
                C4177b.m9941a().m9948b();
            }
            int i9 = this.f9287S;
            if (i9 > 0) {
                if (i9 == 2) {
                    C4242f.m10413a().m10458k();
                }
                this.f9287S = 0;
            }
        }
    }

    /* renamed from: q */
    private void m9809q() {
        if (this.f9301n == null || !C4242f.m10413a().m10460m()) {
            return;
        }
        C4175z.m9921a().m9926d();
    }

    @Override // com.baidu.location.p102b.AbstractC4161l
    /* renamed from: a */
    public void mo9747a() {
        BDLocation bDLocation;
        a aVar = this.f9279K;
        if (aVar != null && this.f9280L) {
            this.f9280L = false;
            this.f9298i.removeCallbacks(aVar);
        }
        if (C4238d.m10331a().m10403k()) {
            BDLocation bDLocation2 = new BDLocation(C4238d.m10331a().m10399g());
            Location locationM10400h = C4238d.m10331a().m10400h();
            if (locationM10400h != null && BDLocation.BDLOCATION_GNSS_PROVIDER_FROM_BAIDU_BEIDOU.equals(locationM10400h.getProvider())) {
                bDLocation2.setGnssProvider(BDLocation.BDLOCATION_GNSS_PROVIDER_FROM_BAIDU_BEIDOU);
            }
            if (locationM10400h != null) {
                bDLocation2.setExtrainfo(locationM10400h.getExtras());
            }
            if (C4280i.f10158e.equals("all") || C4280i.f10160g || C4280i.f10162i) {
                float[] fArr = new float[2];
                Location.distanceBetween(this.f9275G, this.f9274F, bDLocation2.getLatitude(), bDLocation2.getLongitude(), fArr);
                if (fArr[0] < 100.0f) {
                    Address address = this.f9269A;
                    if (address != null) {
                        bDLocation2.setAddr(address);
                    }
                    String str = this.f9271C;
                    if (str != null) {
                        bDLocation2.setLocationDescribe(str);
                    }
                    List<Poi> list = this.f9272D;
                    if (list != null) {
                        bDLocation2.setPoiList(list);
                    }
                    PoiRegion poiRegion = this.f9273E;
                    if (poiRegion != null) {
                        bDLocation2.setPoiRegion(poiRegion);
                    }
                }
            }
            C4147b.m9579a().m9588a(bDLocation2);
        } else {
            if (this.f9281M) {
                m9808p();
                return;
            }
            if (C4186d.m10135a().m10147d() && C4186d.m10135a().m10148e()) {
                bDLocation = C4186d.m10135a().m10144a(C4242f.m10413a().m10453f(), C4242f.m10413a().m10468u(), null, C4186d.b.IS_NOT_MIX_MODE, C4186d.a.NEED_TO_LOG);
                if (bDLocation != null && bDLocation.getLocType() == 66) {
                    C4147b.m9579a().m9588a(bDLocation);
                }
            } else {
                bDLocation = null;
            }
            if (bDLocation == null || bDLocation.getLocType() == 67) {
                if (this.f9299l || this.f9301n == null) {
                    if (C4183a.m10009a().f9511a) {
                        bDLocation = C4183a.m10009a().m10023a(false);
                    } else if (bDLocation == null) {
                        bDLocation = new BDLocation();
                        bDLocation.setLocType(67);
                    }
                    if (bDLocation != null) {
                        C4147b.m9579a().m9588a(bDLocation);
                        if (bDLocation.getLocType() == 67 && !this.f9284P) {
                            C4155f.m9651a().m9652a(67, 3, "Offline location failed, please check the net (wifi/cell)!");
                        }
                        boolean z9 = (C4280i.f10158e.equals("all") && bDLocation.getAddrStr() == null) ? false : true;
                        if (C4280i.f10160g && bDLocation.getLocationDescribe() == null) {
                            z9 = false;
                        }
                        if (!((C4280i.f10162i && bDLocation.getPoiList() == null) ? false : z9)) {
                            bDLocation.setLocType(67);
                        }
                    }
                } else {
                    C4147b.m9579a().m9588a(this.f9301n);
                }
            }
            this.f9302o = null;
        }
        m9808p();
    }

    /* renamed from: b */
    public void m9813b(BDLocation bDLocation) {
        C4155f c4155fM9651a;
        int i9;
        String str;
        String strM10463p;
        BDLocation bDLocation2;
        String str2;
        BDLocation bDLocation3 = new BDLocation(bDLocation);
        if (bDLocation.hasAddr()) {
            Address address = bDLocation.getAddress();
            this.f9269A = address;
            if (address != null && (str2 = address.cityCode) != null) {
                f9266h = str2;
                this.f9270B = System.currentTimeMillis();
            }
            this.f9274F = bDLocation.getLongitude();
            this.f9275G = bDLocation.getLatitude();
        }
        if (bDLocation.getLocationDescribe() != null) {
            this.f9271C = bDLocation.getLocationDescribe();
            this.f9274F = bDLocation.getLongitude();
            this.f9275G = bDLocation.getLatitude();
        }
        if (bDLocation.getPoiList() != null) {
            this.f9272D = bDLocation.getPoiList();
            this.f9274F = bDLocation.getLongitude();
            this.f9275G = bDLocation.getLatitude();
        }
        if (bDLocation.getPoiRegion() != null) {
            this.f9273E = bDLocation.getPoiRegion();
            this.f9274F = bDLocation.getLongitude();
            this.f9275G = bDLocation.getLatitude();
        }
        boolean z9 = false;
        if (C4238d.m10331a().m10403k()) {
            BDLocation bDLocation4 = new BDLocation(C4238d.m10331a().m10399g());
            Location locationM10400h = C4238d.m10331a().m10400h();
            if (locationM10400h != null && BDLocation.BDLOCATION_GNSS_PROVIDER_FROM_BAIDU_BEIDOU.equals(locationM10400h.getProvider())) {
                bDLocation4.setGnssProvider(BDLocation.BDLOCATION_GNSS_PROVIDER_FROM_BAIDU_BEIDOU);
            }
            if (locationM10400h != null) {
                bDLocation4.setExtrainfo(locationM10400h.getExtras());
            }
            if (C4280i.f10158e.equals("all") || C4280i.f10160g || C4280i.f10162i) {
                float[] fArr = new float[2];
                Location.distanceBetween(this.f9275G, this.f9274F, bDLocation4.getLatitude(), bDLocation4.getLongitude(), fArr);
                if (fArr[0] < 100.0f) {
                    Address address2 = this.f9269A;
                    if (address2 != null) {
                        bDLocation4.setAddr(address2);
                    }
                    String str3 = this.f9271C;
                    if (str3 != null) {
                        bDLocation4.setLocationDescribe(str3);
                    }
                    List<Poi> list = this.f9272D;
                    if (list != null) {
                        bDLocation4.setPoiList(list);
                    }
                    PoiRegion poiRegion = this.f9273E;
                    if (poiRegion != null) {
                        bDLocation4.setPoiRegion(poiRegion);
                    }
                }
            }
            m9798d(bDLocation4);
            m9808p();
            return;
        }
        if (this.f9281M) {
            float[] fArr2 = new float[2];
            BDLocation bDLocation5 = this.f9301n;
            if (bDLocation5 != null) {
                Location.distanceBetween(bDLocation5.getLatitude(), this.f9301n.getLongitude(), bDLocation.getLatitude(), bDLocation.getLongitude(), fArr2);
            }
            if (fArr2[0] > 10.0f) {
                this.f9301n = bDLocation;
                if (!this.f9282N) {
                    this.f9282N = false;
                    C4147b.m9579a().m9588a(bDLocation);
                }
            } else if (bDLocation.getUserIndoorState() > -1) {
                this.f9301n = bDLocation;
                C4147b.m9579a().m9588a(bDLocation);
            }
            m9808p();
            return;
        }
        if (bDLocation.getLocType() == 167) {
            C4155f.m9651a().m9652a(167, 8, "NetWork location failed because baidu location service can not caculate the location!");
        } else if (bDLocation.getLocType() == 161) {
            int iM10607c = C4280i.m10607c(ServiceC4190f.getServiceContext());
            if (iM10607c == 0 || iM10607c == 2) {
                C4155f.m9651a().m9652a(161, 1, "NetWork location successful, open gps will be better!");
            } else if (bDLocation.getRadius() >= 100.0f && bDLocation.getNetworkLocationType() != null && bDLocation.getNetworkLocationType().equals("cl") && (strM10463p = C4242f.m10413a().m10463p()) != null && !strM10463p.equals("&wifio=1")) {
                C4155f.m9651a().m9652a(161, 2, "NetWork location successful, open wifi will be better!");
            }
        } else {
            int i10 = 160;
            if (bDLocation.getLocType() == 160) {
                c4155fM9651a = C4155f.m9651a();
                i9 = 10;
                str = "Coarse location successful, open Accurately locate permission will be better!";
            } else if (C4280i.m10626l()) {
                i10 = 62;
                if (bDLocation.getLocType() == 62) {
                    c4155fM9651a = C4155f.m9651a();
                    i9 = 11;
                    str = "Coarse location failed because we can not get any loc result";
                }
            }
            c4155fM9651a.m9652a(i10, i9, str);
        }
        String strM10442b = null;
        this.f9302o = null;
        if (bDLocation.getLocType() == 161 && "cl".equals(bDLocation.getNetworkLocationType()) && (bDLocation2 = this.f9301n) != null && bDLocation2.getLocType() == 161 && "wf".equals(this.f9301n.getNetworkLocationType()) && System.currentTimeMillis() - this.f9313z < 30000) {
            this.f9302o = bDLocation;
            z9 = true;
        }
        C4147b c4147bM9579a = C4147b.m9579a();
        if (z9) {
            c4147bM9579a.m9588a(this.f9301n);
        } else {
            c4147bM9579a.m9588a(bDLocation);
            this.f9313z = System.currentTimeMillis();
        }
        if (!C4280i.m10598a(bDLocation)) {
            this.f9301n = null;
        } else if (!z9) {
            this.f9301n = bDLocation;
        }
        int iM10587a = C4280i.m10587a(AbstractC4161l.f9218d, "ssid\":\"", "\"");
        if (iM10587a != Integer.MIN_VALUE && this.f9304q != null) {
            strM10442b = C4242f.m10413a().m10442b(iM10587a, this.f9304q);
        }
        this.f9300m = strM10442b;
        if (C4186d.m10135a().m10147d() && bDLocation.getLocType() == 161 && "cl".equals(bDLocation.getNetworkLocationType()) && m9784a(this.f9305r)) {
            C4186d.m10135a().m10144a(this.f9305r, null, bDLocation3, C4186d.b.IS_NOT_MIX_MODE, C4186d.a.NO_NEED_TO_LOG);
            this.f9308u = this.f9305r;
        }
        if (C4186d.m10135a().m10147d() && bDLocation.getLocType() == 161 && "wf".equals(bDLocation.getNetworkLocationType())) {
            C4186d.m10135a().m10144a(null, this.f9304q, bDLocation3, C4186d.b.IS_NOT_MIX_MODE, C4186d.a.NO_NEED_TO_LOG);
            this.f9307t = this.f9304q;
        }
        if (this.f9305r != null && this.f9304q != null) {
            C4183a.m10009a().m10024a(AbstractC4161l.f9218d, this.f9305r, this.f9304q, bDLocation3);
        }
        if (C4242f.m10413a().m10460m()) {
            C4186d.m10135a().m10152i();
            C4186d.m10135a().m10156m();
        }
        m9808p();
    }

    /* renamed from: i */
    public boolean m9820i() {
        return this.f9299l;
    }

    /* renamed from: j */
    public void m9821j() {
        if (!this.f9311x) {
            C4177b.m9941a().m9950d();
        } else {
            m9804h(null);
            this.f9311x = false;
        }
    }

    /* renamed from: k */
    public boolean m9822k() {
        return this.f9293Y;
    }

    private C4164o() {
        this.f9297g = null;
        this.f9297g = new AbstractC4161l.c();
        this.f9222e = new AbstractC4161l.a();
    }

    /* renamed from: d */
    private void m9798d(BDLocation bDLocation) {
        if (C4280i.f10165l || bDLocation.getMockGpsStrategy() <= 0) {
            C4147b.m9579a().m9588a(bDLocation);
        } else {
            C4147b.m9579a().m9594c(bDLocation);
        }
    }

    /* renamed from: e */
    private void m9801e(BDLocation bDLocation) {
        this.f9293Y = bDLocation != null && bDLocation.isInIndoorPark();
    }

    /* renamed from: m */
    private void m9805m() {
        try {
            String str = null;
            String strM9843a = C4167r.m9841a().m9843a("FirstLocAddr", (String) null);
            if (strM9843a != null) {
                String[] strArrSplit = new String(Base64.decode(strM9843a.getBytes(), 0)).split("_");
                if (strArrSplit.length == 2) {
                    this.f9294Z = Long.parseLong(strArrSplit[0]);
                    str = strArrSplit[1];
                }
                if (str != null) {
                    String[] strArrSplit2 = str.split(C6273f.f19308b);
                    if (strArrSplit2.length == 10) {
                        this.f9295aa = new Address.Builder().country(strArrSplit2[0]).countryCode(strArrSplit2[1]).province(strArrSplit2[2]).city(strArrSplit2[3]).cityCode(strArrSplit2[4]).district(strArrSplit2[5]).street(strArrSplit2[6]).streetNumber(strArrSplit2[7]).adcode(strArrSplit2[8]).town(strArrSplit2[9]).build();
                    }
                }
            }
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x008d  */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean m9806n() {
        long jM10446c;
        boolean z9;
        boolean z10;
        double dRandom = Math.random();
        SystemClock.uptimeMillis();
        C4191a c4191aM10453f = C4242f.m10413a().m10453f();
        C4250k c4250kM10468u = C4242f.m10413a().m10468u();
        if (c4250kM10468u != null && c4250kM10468u.m10502a() > 0) {
            jM10446c = C4242f.m10413a().m10446c(c4250kM10468u);
        } else {
            jM10446c = 0;
        }
        if (c4191aM10453f != null && c4191aM10453f.m10206e() && (c4250kM10468u == null || c4250kM10468u.m10502a() == 0)) {
            z9 = true;
        } else {
            z9 = false;
        }
        BDLocation bDLocation = null;
        if (C4186d.m10135a().m10147d() && C4186d.m10135a().m10149f() && jM10446c < 60 && (z9 || (0.0d < dRandom && dRandom < C4186d.m10135a().m10158o()))) {
            BDLocation bDLocationM10144a = C4186d.m10135a().m10144a(C4242f.m10413a().m10453f(), C4242f.m10413a().m10468u(), null, C4186d.b.IS_MIX_MODE, C4186d.a.NEED_TO_LOG);
            if (bDLocationM10144a != null) {
                if (C4280i.f10158e.equals("all") && bDLocationM10144a.getAddrStr() == null) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                if (C4280i.f10160g && bDLocationM10144a.getLocationDescribe() == null) {
                    z10 = false;
                }
                if (C4280i.f10162i && bDLocationM10144a.getPoiList() == null) {
                    z10 = false;
                }
                if (z10) {
                    bDLocation = bDLocationM10144a;
                }
            }
        }
        if (bDLocation != null && bDLocation.getLocType() == 66 && this.f9310w) {
            BDLocation bDLocation2 = new BDLocation(bDLocation);
            bDLocation2.setLocType(161);
            if (this.f9310w) {
                this.f9281M = true;
                C4147b.m9579a().m9588a(bDLocation2);
                this.f9301n = bDLocation2;
                return true;
            }
        }
        return false;
    }

    @Override // com.baidu.location.p102b.AbstractC4161l
    /* renamed from: a */
    public void mo9748a(Message message) {
        a aVar = this.f9279K;
        if (aVar != null && this.f9280L) {
            this.f9280L = false;
            this.f9298i.removeCallbacks(aVar);
        }
        BDLocation bDLocation = (BDLocation) message.obj;
        int i9 = message.arg1;
        if (bDLocation != null && bDLocation.getLocType() == 161) {
            m9790b(bDLocation.getTraffic());
            m9801e(bDLocation);
            if (i9 == 1) {
                C4153e.m9637a().m9646a(bDLocation, "gcj02", null);
            }
        }
        if (bDLocation != null && bDLocation.getLocType() == 167 && this.f9284P) {
            bDLocation.setLocType(62);
        }
        if (!this.f9289U && bDLocation != null && bDLocation.getLocType() == 161) {
            String cityCode = bDLocation.getCityCode();
            if (!TextUtils.isEmpty(cityCode)) {
                C4167r.m9841a().m9846b("mapcity", cityCode);
                C4149c.m9617a().m9627a(cityCode);
                this.f9289U = true;
            }
        }
        m9813b(bDLocation);
    }

    /* renamed from: c */
    public void m9814c(BDLocation bDLocation) {
        this.f9301n = new BDLocation(bDLocation);
    }

    /* renamed from: b */
    private void m9790b(String str) {
        this.f9292X = str != null && "subway".equals(str.toLowerCase());
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0046  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m9811a(boolean z9, boolean z10) {
        BDLocation bDLocationM10023a;
        if (C4186d.m10135a().m10147d() && C4186d.m10135a().m10150g()) {
            bDLocationM10023a = C4186d.m10135a().m10144a(C4242f.m10413a().m10453f(), C4242f.m10413a().m10468u(), null, C4186d.b.IS_NOT_MIX_MODE, C4186d.a.NEED_TO_LOG);
            if ((bDLocationM10023a == null || bDLocationM10023a.getLocType() == 67) && z9 && C4183a.m10009a().f9511a) {
            }
        } else {
            bDLocationM10023a = (z9 && C4183a.m10009a().f9511a) ? C4183a.m10009a().m10023a(false) : null;
        }
        if (bDLocationM10023a == null || bDLocationM10023a.getLocType() != 66) {
            return;
        }
        boolean z11 = (C4280i.f10158e.equals("all") && bDLocationM10023a.getAddrStr() == null) ? false : true;
        if (C4280i.f10160g && bDLocationM10023a.getLocationDescribe() == null) {
            z11 = false;
        }
        if (((C4280i.f10162i && bDLocationM10023a.getPoiList() == null) ? false : z11) || z10) {
            C4147b.m9579a().m9588a(bDLocationM10023a);
        }
    }

    /* renamed from: a */
    private boolean m9784a(C4191a c4191a) {
        if (c4191a == null) {
            return false;
        }
        if (this.f9308u == null) {
            return true;
        }
        return !c4191a.m10202a(r0);
    }

    /* renamed from: a */
    private boolean m9785a(C4191a c4191a, C4191a c4191a2) {
        if (c4191a2 == c4191a) {
            return false;
        }
        if (c4191a2 == null || c4191a == null) {
            return true;
        }
        return !c4191a.m10202a(c4191a2);
    }

    /* renamed from: a */
    private boolean m9786a(C4191a c4191a, HashSet<String> hashSet) {
        C4191a c4191aM10453f = C4242f.m10413a().m10453f();
        this.f9220b = c4191aM10453f;
        boolean zM9785a = m9785a(c4191a, c4191aM10453f);
        if (C4280i.f10105aG == 0) {
            return zM9785a;
        }
        boolean z9 = zM9785a || C4242f.m10413a().m10439a(c4191a, this.f9220b);
        HashSet<String> hashSetM10447c = C4242f.m10413a().m10447c(this.f9220b);
        this.f9221c = hashSetM10447c;
        return z9 || m9788a(hashSet, hashSetM10447c);
    }

    /* renamed from: a */
    private boolean m9787a(C4250k c4250k) {
        C4250k c4250kM10468u = C4242f.m10413a().m10468u();
        this.f9219a = c4250kM10468u;
        if (c4250k == c4250kM10468u) {
            return false;
        }
        if (c4250kM10468u == null || c4250k == null) {
            return true;
        }
        return !C4242f.m10413a().m10440a(this.f9219a, c4250k, C4280i.f10099aA);
    }

    /* renamed from: a */
    private boolean m9788a(HashSet<String> hashSet, HashSet<String> hashSet2) {
        if ((hashSet == null || hashSet.isEmpty()) && (hashSet2 == null || hashSet2.isEmpty())) {
            return false;
        }
        if (hashSet == null || hashSet.isEmpty() || hashSet2 == null || hashSet2.isEmpty()) {
            return true;
        }
        int size = hashSet.size();
        Iterator<String> it = hashSet.iterator();
        int i9 = 0;
        while (it.hasNext()) {
            if (hashSet2.contains(it.next())) {
                i9++;
            }
        }
        return ((float) i9) < ((float) size) * C4280i.f10106aH;
    }
}
