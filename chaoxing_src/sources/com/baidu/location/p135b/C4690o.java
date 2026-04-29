package com.baidu.location.p135b;

import android.location.Location;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.baidu.location.Address;
import com.baidu.location.BDLocation;
import com.baidu.location.Poi;
import com.baidu.location.PoiRegion;
import com.baidu.location.ServiceC4716f;
import com.baidu.location.indoor.C4814h;
import com.baidu.location.p134a.C4669a;
import com.baidu.location.p135b.AbstractC4687l;
import com.baidu.location.p136c.C4703b;
import com.baidu.location.p138e.C4709a;
import com.baidu.location.p138e.C4712d;
import com.baidu.location.p139f.C4717a;
import com.baidu.location.p139f.C4758b;
import com.baidu.location.p139f.C4762c;
import com.baidu.location.p139f.C4764d;
import com.baidu.location.p139f.C4768f;
import com.baidu.location.p139f.C4776k;
import com.baidu.location.p143h.C4797b;
import com.baidu.location.p143h.C4806i;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.baidu.location.b.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4690o extends AbstractC4687l {

    /* renamed from: h */
    public static String f10993h = "0";

    /* renamed from: j */
    public static boolean f10994j;

    /* renamed from: k */
    private static C4690o f10995k;

    /* renamed from: B */
    private long f10997B;

    /* renamed from: F */
    private double f11001F;

    /* renamed from: G */
    private double f11002G;

    /* renamed from: g */
    public AbstractC4687l.c f11024g;

    /* renamed from: l */
    private boolean f11026l = true;

    /* renamed from: m */
    private String f11027m = null;

    /* renamed from: n */
    private BDLocation f11028n = null;

    /* renamed from: o */
    private BDLocation f11029o = null;

    /* renamed from: p */
    private Location f11030p = null;

    /* renamed from: q */
    private C4776k f11031q = null;

    /* renamed from: r */
    private C4717a f11032r = null;

    /* renamed from: s */
    private HashSet<String> f11033s = null;

    /* renamed from: t */
    private C4776k f11034t = null;

    /* renamed from: u */
    private C4717a f11035u = null;

    /* renamed from: v */
    private boolean f11036v = true;

    /* renamed from: w */
    private volatile boolean f11037w = false;

    /* renamed from: x */
    private boolean f11038x = false;

    /* renamed from: y */
    private long f11039y = 0;

    /* renamed from: z */
    private long f11040z = 0;

    /* renamed from: A */
    private Address f10996A = null;

    /* renamed from: C */
    private String f10998C = null;

    /* renamed from: D */
    private List<Poi> f10999D = null;

    /* renamed from: E */
    private PoiRegion f11000E = null;

    /* renamed from: H */
    private boolean f11003H = false;

    /* renamed from: I */
    private long f11004I = 0;

    /* renamed from: J */
    private long f11005J = 0;

    /* renamed from: K */
    private a f11006K = null;

    /* renamed from: L */
    private boolean f11007L = false;

    /* renamed from: M */
    private boolean f11008M = false;

    /* renamed from: N */
    private boolean f11009N = true;

    /* renamed from: i */
    public final Handler f11025i = new AbstractC4687l.b();

    /* renamed from: O */
    private boolean f11010O = false;

    /* renamed from: P */
    private boolean f11011P = false;

    /* renamed from: Q */
    private b f11012Q = null;

    /* renamed from: R */
    private boolean f11013R = false;

    /* renamed from: S */
    private int f11014S = 0;

    /* renamed from: T */
    private long f11015T = 0;

    /* renamed from: U */
    private boolean f11016U = false;

    /* renamed from: V */
    private String f11017V = null;

    /* renamed from: W */
    private boolean f11018W = false;

    /* renamed from: X */
    private boolean f11019X = false;

    /* renamed from: Y */
    private boolean f11020Y = false;

    /* renamed from: Z */
    private long f11021Z = 0;

    /* renamed from: aa */
    private Address f11022aa = null;

    /* renamed from: ab */
    private boolean f11023ab = true;

    /* renamed from: c */
    public static synchronized C4690o m13074c() {
        try {
            if (f10995k == null) {
                f10995k = new C4690o();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f10995k;
    }

    /* renamed from: o */
    private String[] m13088o() {
        boolean z11;
        String[] strArr = {"", "Location failed beacuse we can not get any loc information!"};
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("&apl=");
        int iM13882b = C4806i.m13882b(ServiceC4716f.getServiceContext());
        if (iM13882b == 1) {
            strArr[1] = "Location failed beacuse we can not get any loc information in airplane mode, you can turn it off and try again!!";
        }
        stringBuffer.append(iM13882b);
        String strM13895e = C4806i.m13895e(ServiceC4716f.getServiceContext());
        if (strM13895e.contains("per=0|0|")) {
            strArr[1] = "Location failed beacuse we can not get any loc information without any location permission!";
        }
        stringBuffer.append(strM13895e);
        if (Build.VERSION.SDK_INT >= 23) {
            stringBuffer.append("&loc=");
            int iM13888c = C4806i.m13888c(ServiceC4716f.getServiceContext());
            if (iM13888c == 0) {
                strArr[1] = "Location failed beacuse we can not get any loc information with the phone loc mode is off, you can turn it on and try again!";
                z11 = true;
            } else {
                z11 = false;
            }
            stringBuffer.append(iM13888c);
        } else {
            z11 = false;
        }
        stringBuffer.append("&lmd=");
        int iM13888c2 = C4806i.m13888c(ServiceC4716f.getServiceContext());
        if (iM13888c2 >= 0) {
            stringBuffer.append(iM13888c2);
        }
        String strM13736h = C4768f.m13694a().m13736h();
        String strM13744p = C4768f.m13694a().m13744p();
        stringBuffer.append(strM13744p);
        stringBuffer.append(strM13736h);
        stringBuffer.append(C4806i.m13898f(ServiceC4716f.getServiceContext()));
        if (iM13882b == 1) {
            C4681f.m12932a().m12933a(62, 7, "Location failed beacuse we can not get any loc information in airplane mode, you can turn it off and try again!!");
        } else if (strM13895e.contains("per=0|0|")) {
            C4681f.m12932a().m12933a(62, 4, "Location failed beacuse we can not get any loc information without any location permission!");
        } else if (z11) {
            C4681f.m12932a().m12933a(62, 5, "Location failed beacuse we can not get any loc information with the phone loc mode is off, you can turn it on and try again!");
        } else if (strM13736h != null && strM13744p != null && strM13736h.equals("&sim=1") && !strM13744p.equals("&wifio=1")) {
            C4681f.m12932a().m12933a(62, 6, "Location failed beacuse we can not get any loc information , you can insert a sim card or open wifi and try again!");
        } else if (!C4806i.m13907l()) {
            C4681f.m12932a().m12933a(62, 9, "Location failed beacuse we can not get any loc information!");
        }
        strArr[0] = stringBuffer.toString();
        return strArr;
    }

    /* renamed from: p */
    private void m13089p() {
        this.f11037w = false;
        this.f11008M = false;
        this.f11009N = false;
        this.f11003H = false;
        m13090q();
        if (this.f11023ab) {
            this.f11023ab = false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x009e  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Address m13091a(BDLocation bDLocation) {
        Address addressBuild;
        if (C4806i.f11885e.equals("all") || C4806i.f11887g || C4806i.f11889i) {
            float[] fArr = new float[2];
            Location.distanceBetween(this.f11002G, this.f11001F, bDLocation.getLatitude(), bDLocation.getLongitude(), fArr);
            float f11 = fArr[0];
            if (f11 >= 100.0d) {
                if (this.f10996A == null) {
                    addressBuild = System.currentTimeMillis() - this.f11021Z < 3000 ? this.f11022aa : null;
                } else if (f11 < 1000.0d) {
                    addressBuild = new Address.Builder().country(this.f10996A.country).countryCode(this.f10996A.countryCode).province(this.f10996A.province).city(this.f10996A.city).cityCode(this.f10996A.cityCode).district(this.f10996A.district).adcode(this.f10996A.adcode).town(this.f10996A.town).build();
                }
                this.f10998C = null;
                this.f10999D = null;
                this.f11000E = null;
                this.f11003H = true;
                this.f11025i.post(new Runnable() { // from class: com.baidu.location.b.o.1
                    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                    @Override // java.lang.Runnable
                    public void run() {
                        NBSRunnableInstrumentation.preRunMethod(this);
                        C4690o.this.m13084g(null);
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                });
                return addressBuild;
            }
            Address address = this.f10996A;
            if (address != null) {
                return address;
            }
        }
        return null;
    }

    /* renamed from: b */
    public void m13093b(Message message) {
        if (this.f11010O) {
            m13075c(message);
        }
    }

    /* renamed from: d */
    public void m13096d() {
        this.f11036v = true;
        this.f11037w = false;
        this.f11010O = true;
        m13086m();
    }

    /* renamed from: e */
    public void m13097e() {
        this.f11037w = false;
        this.f11038x = false;
        this.f11008M = false;
        this.f11009N = true;
        m13104l();
        this.f11010O = false;
    }

    /* renamed from: f */
    public String m13098f() {
        return this.f10998C;
    }

    /* renamed from: g */
    public List<Poi> m13099g() {
        return this.f10999D;
    }

    /* renamed from: h */
    public PoiRegion m13100h() {
        return this.f11000E;
    }

    /* renamed from: l */
    public void m13104l() {
        this.f11028n = null;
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
            if (C4690o.this.f11007L) {
                C4690o.this.f11007L = false;
                if (!C4690o.this.f11008M && !C4764d.m13612a().m13684k()) {
                    C4690o.this.m13092a(false, false);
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
            if (C4690o.this.f11013R) {
                C4690o.this.f11013R = false;
            }
            if (C4690o.this.f11038x) {
                C4690o.this.f11038x = false;
                C4690o.this.m13085h(null);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: c */
    private void m13075c(Message message) {
        if (C4806i.f11875ax && !C4806i.m13892d(ServiceC4716f.getServiceContext())) {
            BDLocation bDLocation = new BDLocation();
            bDLocation.setLocType(62);
            C4673b.m12860a().m12869a(bDLocation);
            return;
        }
        if (C4806i.m13885b()) {
            Log.d("baidu_location_service", "isInforbiddenTime on request location ...");
        }
        if (message.getData().getBoolean("isWaitingLocTag", false)) {
            f10994j = true;
        }
        if (C4814h.m14010a().m14071f()) {
            return;
        }
        C4762c.m13598a().m13603b();
        int iM12877d = C4673b.m12860a().m12877d(message);
        if (iM12877d == 1) {
            m13078d(message);
            return;
        }
        if (iM12877d == 2) {
            if (C4764d.m13612a().m13684k()) {
                m13081e(message);
            }
        } else {
            if (iM12877d != 3 && iM12877d != 4) {
                throw new IllegalArgumentException(String.format("this type %d is illegal", Integer.valueOf(iM12877d)));
            }
            m13084g(message);
        }
    }

    /* renamed from: d */
    private void m13078d(Message message) {
        if (C4764d.m13612a().m13684k()) {
            m13081e(message);
            C4695t.m13150a().m13154c();
        } else {
            m13084g(message);
            C4695t.m13150a().m13152b();
        }
    }

    /* renamed from: e */
    private void m13081e(Message message) {
        BDLocation bDLocation = new BDLocation(C4764d.m13612a().m13680g());
        Location locationM13681h = C4764d.m13612a().m13681h();
        if (locationM13681h != null && BDLocation.BDLOCATION_GNSS_PROVIDER_FROM_BAIDU_BEIDOU.equals(locationM13681h.getProvider())) {
            bDLocation.setGnssProvider(BDLocation.BDLOCATION_GNSS_PROVIDER_FROM_BAIDU_BEIDOU);
        }
        if (locationM13681h != null) {
            bDLocation.setExtrainfo(locationM13681h.getExtras());
        }
        if (C4806i.f11885e.equals("all") || C4806i.f11887g || C4806i.f11889i) {
            float[] fArr = new float[2];
            Location.distanceBetween(this.f11002G, this.f11001F, bDLocation.getLatitude(), bDLocation.getLongitude(), fArr);
            if (fArr[0] < 100.0f) {
                Address address = this.f10996A;
                if (address != null) {
                    bDLocation.setAddr(address);
                }
                String str = this.f10998C;
                if (str != null) {
                    bDLocation.setLocationDescribe(str);
                }
                List<Poi> list = this.f10999D;
                if (list != null) {
                    bDLocation.setPoiList(list);
                }
                PoiRegion poiRegion = this.f11000E;
                if (poiRegion != null) {
                    bDLocation.setPoiRegion(poiRegion);
                }
            } else {
                this.f11003H = true;
                m13084g(null);
            }
        }
        this.f11028n = bDLocation;
        this.f11029o = null;
        m13079d(bDLocation);
    }

    /* renamed from: f */
    private void m13083f(Message message) {
        b bVar;
        if (!C4768f.m13694a().m13739k()) {
            m13085h(message);
            return;
        }
        this.f11038x = true;
        if (this.f11012Q == null) {
            this.f11012Q = new b();
        }
        if (this.f11013R && (bVar = this.f11012Q) != null) {
            this.f11025i.removeCallbacks(bVar);
        }
        this.f11025i.postDelayed(this.f11012Q, 3500L);
        this.f11013R = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public void m13084g(Message message) {
        this.f11014S = 0;
        if (!this.f11036v) {
            m13083f(message);
            this.f11005J = SystemClock.uptimeMillis();
            return;
        }
        this.f11014S = 1;
        this.f11005J = SystemClock.uptimeMillis();
        if (C4768f.m13694a().m13726b(C4806i.f11857af)) {
            m13083f(message);
        } else {
            m13085h(message);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00cf  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m13085h(Message message) {
        Location locationM13605d;
        boolean zM13601a;
        String str;
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f11039y;
        if (!this.f11037w || jCurrentTimeMillis > 12000) {
            if (System.currentTimeMillis() - this.f11039y > 0 && System.currentTimeMillis() - this.f11039y < 1000) {
                if (this.f11028n != null) {
                    C4673b.m12860a().m12869a(this.f11028n);
                }
                m13089p();
                return;
            }
            this.f11037w = true;
            this.f11026l = m13067a(this.f11032r, this.f11033s);
            boolean zM13068a = m13068a(this.f11031q);
            boolean zM13907l = C4806i.m13907l();
            if (zM13907l) {
                locationM13605d = C4762c.m13598a().m13605d();
                zM13601a = C4762c.m13598a().m13601a(this.f11030p, locationM13605d);
            } else {
                locationM13605d = null;
                zM13601a = false;
            }
            if (!zM13068a && !this.f11026l && this.f11028n != null && !this.f11003H && !C4768f.m13694a().m13742n() && !zM13601a) {
                if (this.f11029o != null && System.currentTimeMillis() - this.f11040z > 30000) {
                    this.f11028n = this.f11029o;
                    this.f11029o = null;
                }
                if (C4695t.m13150a().m13155d()) {
                    this.f11028n.setDirection(C4695t.m13150a().m13156e());
                }
                if (this.f11028n.getLocType() == 62) {
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - this.f11015T;
                    if (jCurrentTimeMillis2 <= 0) {
                        jCurrentTimeMillis2 = 0;
                    }
                    if (this.f11028n.getLocType() == 61 || this.f11028n.getLocType() == 161 || this.f11028n.getLocType() == 160 || (this.f11028n.getLocType() == 62 && jCurrentTimeMillis2 < 15000)) {
                        C4673b.m12860a().m12869a(this.f11028n);
                        m13089p();
                        return;
                    }
                }
            }
            this.f11039y = System.currentTimeMillis();
            String strM13027a = m13027a((String) null);
            this.f11011P = false;
            if (strM13027a == null) {
                this.f11011P = true;
                this.f11015T = System.currentTimeMillis();
                String[] strArrM13088o = new String[2];
                try {
                    strArrM13088o = m13088o();
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
                long jCurrentTimeMillis3 = System.currentTimeMillis();
                if (jCurrentTimeMillis3 - this.f11004I > 60000) {
                    this.f11004I = jCurrentTimeMillis3;
                }
                String strM13745q = C4768f.m13694a().m13745q();
                if (strM13745q != null) {
                    str = strM13745q + m13030b() + strArrM13088o[0];
                } else {
                    str = "" + m13030b() + strArrM13088o[0];
                }
                if (this.f10947b != null && C4768f.m13694a().m13724b(this.f10947b) != null) {
                    str = C4768f.m13694a().m13724b(this.f10947b) + str;
                }
                String strM13824a = C4797b.m13822a().m13824a(true);
                if (strM13824a != null) {
                    str = str + strM13824a;
                }
            } else {
                str = strM13027a + C4806i.m13895e(ServiceC4716f.getServiceContext());
            }
            String strM12840b = C4669a.m12835a().m12840b();
            if (strM12840b != null) {
                str = str + "&ak=" + strM12840b + "&aks=lbs_locsdk";
            }
            if (zM13907l) {
                String strM13602b = C4762c.m13598a().m13602b(locationM13605d);
                if (strM13602b != null) {
                    str = str + strM13602b + "&per_c=1";
                }
                this.f11030p = locationM13605d;
            }
            if (this.f11027m != null) {
                str = str + this.f11027m;
                this.f11027m = null;
            }
            String str2 = str + C4679e.m12918a().m12929c();
            long jM13722b = this.f10946a != null ? C4768f.m13694a().m13722b(this.f10946a) : 0L;
            if (str2.length() > C4806i.f11839aN) {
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
            this.f11024g.m13031a(str2, jM13722b);
            this.f11032r = this.f10947b;
            this.f11033s = this.f10948c;
            this.f11031q = this.f10946a;
            if (!C4764d.m13612a().m13684k()) {
                m13087n();
            }
            if (C4712d.m13416a().m13432h()) {
                if (this.f11006K == null) {
                    this.f11006K = new a();
                }
                this.f11025i.postDelayed(this.f11006K, C4712d.m13416a().m13424a(C4758b.m13592a(C4768f.m13694a().m13735g())));
                this.f11007L = true;
            }
            if (this.f11036v) {
                this.f11036v = false;
                if (C4768f.m13694a().m13741m() && message != null && C4673b.m12860a().m12880e(message) < 1000 && C4712d.m13416a().m13428d()) {
                    C4712d.m13416a().m13433i();
                }
                C4703b.m13222a().m13229b();
            }
            int i11 = this.f11014S;
            if (i11 > 0) {
                if (i11 == 2) {
                    C4768f.m13694a().m13739k();
                }
                this.f11014S = 0;
            }
        }
    }

    /* renamed from: q */
    private void m13090q() {
        if (this.f11028n == null || !C4768f.m13694a().m13741m()) {
            return;
        }
        C4701z.m13202a().m13207d();
    }

    @Override // com.baidu.location.p135b.AbstractC4687l
    /* renamed from: a */
    public void mo13028a() {
        BDLocation bDLocation;
        a aVar = this.f11006K;
        if (aVar != null && this.f11007L) {
            this.f11007L = false;
            this.f11025i.removeCallbacks(aVar);
        }
        if (C4764d.m13612a().m13684k()) {
            BDLocation bDLocation2 = new BDLocation(C4764d.m13612a().m13680g());
            Location locationM13681h = C4764d.m13612a().m13681h();
            if (locationM13681h != null && BDLocation.BDLOCATION_GNSS_PROVIDER_FROM_BAIDU_BEIDOU.equals(locationM13681h.getProvider())) {
                bDLocation2.setGnssProvider(BDLocation.BDLOCATION_GNSS_PROVIDER_FROM_BAIDU_BEIDOU);
            }
            if (locationM13681h != null) {
                bDLocation2.setExtrainfo(locationM13681h.getExtras());
            }
            if (C4806i.f11885e.equals("all") || C4806i.f11887g || C4806i.f11889i) {
                float[] fArr = new float[2];
                Location.distanceBetween(this.f11002G, this.f11001F, bDLocation2.getLatitude(), bDLocation2.getLongitude(), fArr);
                if (fArr[0] < 100.0f) {
                    Address address = this.f10996A;
                    if (address != null) {
                        bDLocation2.setAddr(address);
                    }
                    String str = this.f10998C;
                    if (str != null) {
                        bDLocation2.setLocationDescribe(str);
                    }
                    List<Poi> list = this.f10999D;
                    if (list != null) {
                        bDLocation2.setPoiList(list);
                    }
                    PoiRegion poiRegion = this.f11000E;
                    if (poiRegion != null) {
                        bDLocation2.setPoiRegion(poiRegion);
                    }
                }
            }
            C4673b.m12860a().m12869a(bDLocation2);
        } else {
            if (this.f11008M) {
                m13089p();
                return;
            }
            if (C4712d.m13416a().m13428d() && C4712d.m13416a().m13429e()) {
                bDLocation = C4712d.m13416a().m13425a(C4768f.m13694a().m13734f(), C4768f.m13694a().m13749u(), null, C4712d.b.IS_NOT_MIX_MODE, C4712d.a.NEED_TO_LOG);
                if (bDLocation != null && bDLocation.getLocType() == 66) {
                    C4673b.m12860a().m12869a(bDLocation);
                }
            } else {
                bDLocation = null;
            }
            if (bDLocation == null || bDLocation.getLocType() == 67) {
                if (this.f11026l || this.f11028n == null) {
                    if (C4709a.m13290a().f11238a) {
                        bDLocation = C4709a.m13290a().m13304a(false);
                    } else if (bDLocation == null) {
                        bDLocation = new BDLocation();
                        bDLocation.setLocType(67);
                    }
                    if (bDLocation != null) {
                        C4673b.m12860a().m12869a(bDLocation);
                        if (bDLocation.getLocType() == 67 && !this.f11011P) {
                            C4681f.m12932a().m12933a(67, 3, "Offline location failed, please check the net (wifi/cell)!");
                        }
                        boolean z11 = (C4806i.f11885e.equals("all") && bDLocation.getAddrStr() == null) ? false : true;
                        if (C4806i.f11887g && bDLocation.getLocationDescribe() == null) {
                            z11 = false;
                        }
                        if (!((C4806i.f11889i && bDLocation.getPoiList() == null) ? false : z11)) {
                            bDLocation.setLocType(67);
                        }
                    }
                } else {
                    C4673b.m12860a().m12869a(this.f11028n);
                }
            }
            this.f11029o = null;
        }
        m13089p();
    }

    /* renamed from: b */
    public void m13094b(BDLocation bDLocation) {
        C4681f c4681fM12932a;
        int i11;
        String str;
        String strM13744p;
        BDLocation bDLocation2;
        String str2;
        BDLocation bDLocation3 = new BDLocation(bDLocation);
        if (bDLocation.hasAddr()) {
            Address address = bDLocation.getAddress();
            this.f10996A = address;
            if (address != null && (str2 = address.cityCode) != null) {
                f10993h = str2;
                this.f10997B = System.currentTimeMillis();
            }
            this.f11001F = bDLocation.getLongitude();
            this.f11002G = bDLocation.getLatitude();
        }
        if (bDLocation.getLocationDescribe() != null) {
            this.f10998C = bDLocation.getLocationDescribe();
            this.f11001F = bDLocation.getLongitude();
            this.f11002G = bDLocation.getLatitude();
        }
        if (bDLocation.getPoiList() != null) {
            this.f10999D = bDLocation.getPoiList();
            this.f11001F = bDLocation.getLongitude();
            this.f11002G = bDLocation.getLatitude();
        }
        if (bDLocation.getPoiRegion() != null) {
            this.f11000E = bDLocation.getPoiRegion();
            this.f11001F = bDLocation.getLongitude();
            this.f11002G = bDLocation.getLatitude();
        }
        boolean z11 = false;
        if (C4764d.m13612a().m13684k()) {
            BDLocation bDLocation4 = new BDLocation(C4764d.m13612a().m13680g());
            Location locationM13681h = C4764d.m13612a().m13681h();
            if (locationM13681h != null && BDLocation.BDLOCATION_GNSS_PROVIDER_FROM_BAIDU_BEIDOU.equals(locationM13681h.getProvider())) {
                bDLocation4.setGnssProvider(BDLocation.BDLOCATION_GNSS_PROVIDER_FROM_BAIDU_BEIDOU);
            }
            if (locationM13681h != null) {
                bDLocation4.setExtrainfo(locationM13681h.getExtras());
            }
            if (C4806i.f11885e.equals("all") || C4806i.f11887g || C4806i.f11889i) {
                float[] fArr = new float[2];
                Location.distanceBetween(this.f11002G, this.f11001F, bDLocation4.getLatitude(), bDLocation4.getLongitude(), fArr);
                if (fArr[0] < 100.0f) {
                    Address address2 = this.f10996A;
                    if (address2 != null) {
                        bDLocation4.setAddr(address2);
                    }
                    String str3 = this.f10998C;
                    if (str3 != null) {
                        bDLocation4.setLocationDescribe(str3);
                    }
                    List<Poi> list = this.f10999D;
                    if (list != null) {
                        bDLocation4.setPoiList(list);
                    }
                    PoiRegion poiRegion = this.f11000E;
                    if (poiRegion != null) {
                        bDLocation4.setPoiRegion(poiRegion);
                    }
                }
            }
            m13079d(bDLocation4);
            m13089p();
            return;
        }
        if (this.f11008M) {
            float[] fArr2 = new float[2];
            BDLocation bDLocation5 = this.f11028n;
            if (bDLocation5 != null) {
                Location.distanceBetween(bDLocation5.getLatitude(), this.f11028n.getLongitude(), bDLocation.getLatitude(), bDLocation.getLongitude(), fArr2);
            }
            if (fArr2[0] > 10.0f) {
                this.f11028n = bDLocation;
                if (!this.f11009N) {
                    this.f11009N = false;
                    C4673b.m12860a().m12869a(bDLocation);
                }
            } else if (bDLocation.getUserIndoorState() > -1) {
                this.f11028n = bDLocation;
                C4673b.m12860a().m12869a(bDLocation);
            }
            m13089p();
            return;
        }
        if (bDLocation.getLocType() == 167) {
            C4681f.m12932a().m12933a(167, 8, "NetWork location failed because baidu location service can not caculate the location!");
        } else if (bDLocation.getLocType() == 161) {
            int iM13888c = C4806i.m13888c(ServiceC4716f.getServiceContext());
            if (iM13888c == 0 || iM13888c == 2) {
                C4681f.m12932a().m12933a(161, 1, "NetWork location successful, open gps will be better!");
            } else if (bDLocation.getRadius() >= 100.0f && bDLocation.getNetworkLocationType() != null && bDLocation.getNetworkLocationType().equals("cl") && (strM13744p = C4768f.m13694a().m13744p()) != null && !strM13744p.equals("&wifio=1")) {
                C4681f.m12932a().m12933a(161, 2, "NetWork location successful, open wifi will be better!");
            }
        } else {
            int i12 = 160;
            if (bDLocation.getLocType() == 160) {
                c4681fM12932a = C4681f.m12932a();
                i11 = 10;
                str = "Coarse location successful, open Accurately locate permission will be better!";
            } else if (C4806i.m13907l()) {
                i12 = 62;
                if (bDLocation.getLocType() == 62) {
                    c4681fM12932a = C4681f.m12932a();
                    i11 = 11;
                    str = "Coarse location failed because we can not get any loc result";
                }
            }
            c4681fM12932a.m12933a(i12, i11, str);
        }
        String strM13723b = null;
        this.f11029o = null;
        if (bDLocation.getLocType() == 161 && "cl".equals(bDLocation.getNetworkLocationType()) && (bDLocation2 = this.f11028n) != null && bDLocation2.getLocType() == 161 && "wf".equals(this.f11028n.getNetworkLocationType()) && System.currentTimeMillis() - this.f11040z < 30000) {
            this.f11029o = bDLocation;
            z11 = true;
        }
        C4673b c4673bM12860a = C4673b.m12860a();
        if (z11) {
            c4673bM12860a.m12869a(this.f11028n);
        } else {
            c4673bM12860a.m12869a(bDLocation);
            this.f11040z = System.currentTimeMillis();
        }
        if (!C4806i.m13879a(bDLocation)) {
            this.f11028n = null;
        } else if (!z11) {
            this.f11028n = bDLocation;
        }
        int iM13868a = C4806i.m13868a(AbstractC4687l.f10945d, "ssid\":\"", "\"");
        if (iM13868a != Integer.MIN_VALUE && this.f11031q != null) {
            strM13723b = C4768f.m13694a().m13723b(iM13868a, this.f11031q);
        }
        this.f11027m = strM13723b;
        if (C4712d.m13416a().m13428d() && bDLocation.getLocType() == 161 && "cl".equals(bDLocation.getNetworkLocationType()) && m13065a(this.f11032r)) {
            C4712d.m13416a().m13425a(this.f11032r, null, bDLocation3, C4712d.b.IS_NOT_MIX_MODE, C4712d.a.NO_NEED_TO_LOG);
            this.f11035u = this.f11032r;
        }
        if (C4712d.m13416a().m13428d() && bDLocation.getLocType() == 161 && "wf".equals(bDLocation.getNetworkLocationType())) {
            C4712d.m13416a().m13425a(null, this.f11031q, bDLocation3, C4712d.b.IS_NOT_MIX_MODE, C4712d.a.NO_NEED_TO_LOG);
            this.f11034t = this.f11031q;
        }
        if (this.f11032r != null && this.f11031q != null) {
            C4709a.m13290a().m13305a(AbstractC4687l.f10945d, this.f11032r, this.f11031q, bDLocation3);
        }
        if (C4768f.m13694a().m13741m()) {
            C4712d.m13416a().m13433i();
            C4712d.m13416a().m13437m();
        }
        m13089p();
    }

    /* renamed from: i */
    public boolean m13101i() {
        return this.f11026l;
    }

    /* renamed from: j */
    public void m13102j() {
        if (!this.f11038x) {
            C4703b.m13222a().m13231d();
        } else {
            m13085h(null);
            this.f11038x = false;
        }
    }

    /* renamed from: k */
    public boolean m13103k() {
        return this.f11020Y;
    }

    private C4690o() {
        this.f11024g = null;
        this.f11024g = new AbstractC4687l.c();
        this.f10949e = new AbstractC4687l.a();
    }

    /* renamed from: d */
    private void m13079d(BDLocation bDLocation) {
        if (C4806i.f11892l || bDLocation.getMockGpsStrategy() <= 0) {
            C4673b.m12860a().m12869a(bDLocation);
        } else {
            C4673b.m12860a().m12875c(bDLocation);
        }
    }

    /* renamed from: e */
    private void m13082e(BDLocation bDLocation) {
        this.f11020Y = bDLocation != null && bDLocation.isInIndoorPark();
    }

    /* renamed from: m */
    private void m13086m() {
        try {
            String str = null;
            String strM13124a = C4693r.m13122a().m13124a("FirstLocAddr", (String) null);
            if (strM13124a != null) {
                String[] strArrSplit = new String(Base64.decode(strM13124a.getBytes(), 0)).split("_");
                if (strArrSplit.length == 2) {
                    this.f11021Z = Long.parseLong(strArrSplit[0]);
                    str = strArrSplit[1];
                }
                if (str != null) {
                    String[] strArrSplit2 = str.split(";");
                    if (strArrSplit2.length == 10) {
                        this.f11022aa = new Address.Builder().country(strArrSplit2[0]).countryCode(strArrSplit2[1]).province(strArrSplit2[2]).city(strArrSplit2[3]).cityCode(strArrSplit2[4]).district(strArrSplit2[5]).street(strArrSplit2[6]).streetNumber(strArrSplit2[7]).adcode(strArrSplit2[8]).town(strArrSplit2[9]).build();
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
    private boolean m13087n() {
        long jM13727c;
        boolean z11;
        boolean z12;
        double dRandom = Math.random();
        SystemClock.uptimeMillis();
        C4717a c4717aM13734f = C4768f.m13694a().m13734f();
        C4776k c4776kM13749u = C4768f.m13694a().m13749u();
        if (c4776kM13749u != null && c4776kM13749u.m13783a() > 0) {
            jM13727c = C4768f.m13694a().m13727c(c4776kM13749u);
        } else {
            jM13727c = 0;
        }
        if (c4717aM13734f != null && c4717aM13734f.m13487e() && (c4776kM13749u == null || c4776kM13749u.m13783a() == 0)) {
            z11 = true;
        } else {
            z11 = false;
        }
        BDLocation bDLocation = null;
        if (C4712d.m13416a().m13428d() && C4712d.m13416a().m13430f() && jM13727c < 60 && (z11 || (0.0d < dRandom && dRandom < C4712d.m13416a().m13439o()))) {
            BDLocation bDLocationM13425a = C4712d.m13416a().m13425a(C4768f.m13694a().m13734f(), C4768f.m13694a().m13749u(), null, C4712d.b.IS_MIX_MODE, C4712d.a.NEED_TO_LOG);
            if (bDLocationM13425a != null) {
                if (C4806i.f11885e.equals("all") && bDLocationM13425a.getAddrStr() == null) {
                    z12 = false;
                } else {
                    z12 = true;
                }
                if (C4806i.f11887g && bDLocationM13425a.getLocationDescribe() == null) {
                    z12 = false;
                }
                if (C4806i.f11889i && bDLocationM13425a.getPoiList() == null) {
                    z12 = false;
                }
                if (z12) {
                    bDLocation = bDLocationM13425a;
                }
            }
        }
        if (bDLocation != null && bDLocation.getLocType() == 66 && this.f11037w) {
            BDLocation bDLocation2 = new BDLocation(bDLocation);
            bDLocation2.setLocType(161);
            if (this.f11037w) {
                this.f11008M = true;
                C4673b.m12860a().m12869a(bDLocation2);
                this.f11028n = bDLocation2;
                return true;
            }
        }
        return false;
    }

    @Override // com.baidu.location.p135b.AbstractC4687l
    /* renamed from: a */
    public void mo13029a(Message message) {
        a aVar = this.f11006K;
        if (aVar != null && this.f11007L) {
            this.f11007L = false;
            this.f11025i.removeCallbacks(aVar);
        }
        BDLocation bDLocation = (BDLocation) message.obj;
        int i11 = message.arg1;
        if (bDLocation != null && bDLocation.getLocType() == 161) {
            m13071b(bDLocation.getTraffic());
            m13082e(bDLocation);
            if (i11 == 1) {
                C4679e.m12918a().m12927a(bDLocation, "gcj02", null);
            }
        }
        if (bDLocation != null && bDLocation.getLocType() == 167 && this.f11011P) {
            bDLocation.setLocType(62);
        }
        if (!this.f11016U && bDLocation != null && bDLocation.getLocType() == 161) {
            String cityCode = bDLocation.getCityCode();
            if (!TextUtils.isEmpty(cityCode)) {
                C4693r.m13122a().m13127b("mapcity", cityCode);
                C4675c.m12898a().m12908a(cityCode);
                this.f11016U = true;
            }
        }
        m13094b(bDLocation);
    }

    /* renamed from: c */
    public void m13095c(BDLocation bDLocation) {
        this.f11028n = new BDLocation(bDLocation);
    }

    /* renamed from: b */
    private void m13071b(String str) {
        this.f11019X = str != null && "subway".equals(str.toLowerCase());
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0046  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m13092a(boolean z11, boolean z12) {
        BDLocation bDLocationM13304a;
        if (C4712d.m13416a().m13428d() && C4712d.m13416a().m13431g()) {
            bDLocationM13304a = C4712d.m13416a().m13425a(C4768f.m13694a().m13734f(), C4768f.m13694a().m13749u(), null, C4712d.b.IS_NOT_MIX_MODE, C4712d.a.NEED_TO_LOG);
            if ((bDLocationM13304a == null || bDLocationM13304a.getLocType() == 67) && z11 && C4709a.m13290a().f11238a) {
            }
        } else {
            bDLocationM13304a = (z11 && C4709a.m13290a().f11238a) ? C4709a.m13290a().m13304a(false) : null;
        }
        if (bDLocationM13304a == null || bDLocationM13304a.getLocType() != 66) {
            return;
        }
        boolean z13 = (C4806i.f11885e.equals("all") && bDLocationM13304a.getAddrStr() == null) ? false : true;
        if (C4806i.f11887g && bDLocationM13304a.getLocationDescribe() == null) {
            z13 = false;
        }
        if (((C4806i.f11889i && bDLocationM13304a.getPoiList() == null) ? false : z13) || z12) {
            C4673b.m12860a().m12869a(bDLocationM13304a);
        }
    }

    /* renamed from: a */
    private boolean m13065a(C4717a c4717a) {
        if (c4717a == null) {
            return false;
        }
        if (this.f11035u == null) {
            return true;
        }
        return !c4717a.m13483a(r0);
    }

    /* renamed from: a */
    private boolean m13066a(C4717a c4717a, C4717a c4717a2) {
        if (c4717a2 == c4717a) {
            return false;
        }
        if (c4717a2 == null || c4717a == null) {
            return true;
        }
        return !c4717a.m13483a(c4717a2);
    }

    /* renamed from: a */
    private boolean m13067a(C4717a c4717a, HashSet<String> hashSet) {
        C4717a c4717aM13734f = C4768f.m13694a().m13734f();
        this.f10947b = c4717aM13734f;
        boolean zM13066a = m13066a(c4717a, c4717aM13734f);
        if (C4806i.f11832aG == 0) {
            return zM13066a;
        }
        boolean z11 = zM13066a || C4768f.m13694a().m13720a(c4717a, this.f10947b);
        HashSet<String> hashSetM13728c = C4768f.m13694a().m13728c(this.f10947b);
        this.f10948c = hashSetM13728c;
        return z11 || m13069a(hashSet, hashSetM13728c);
    }

    /* renamed from: a */
    private boolean m13068a(C4776k c4776k) {
        C4776k c4776kM13749u = C4768f.m13694a().m13749u();
        this.f10946a = c4776kM13749u;
        if (c4776k == c4776kM13749u) {
            return false;
        }
        if (c4776kM13749u == null || c4776k == null) {
            return true;
        }
        return !C4768f.m13694a().m13721a(this.f10946a, c4776k, C4806i.f11826aA);
    }

    /* renamed from: a */
    private boolean m13069a(HashSet<String> hashSet, HashSet<String> hashSet2) {
        if ((hashSet == null || hashSet.isEmpty()) && (hashSet2 == null || hashSet2.isEmpty())) {
            return false;
        }
        if (hashSet == null || hashSet.isEmpty() || hashSet2 == null || hashSet2.isEmpty()) {
            return true;
        }
        int size = hashSet.size();
        Iterator<String> it = hashSet.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            if (hashSet2.contains(it.next())) {
                i11++;
            }
        }
        return ((float) i11) < ((float) size) * C4806i.f11833aH;
    }
}
