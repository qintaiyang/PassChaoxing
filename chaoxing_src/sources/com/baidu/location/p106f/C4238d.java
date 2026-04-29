package com.baidu.location.p106f;

import android.annotation.TargetApi;
import android.content.Context;
import android.location.GnssMeasurementsEvent;
import android.location.GnssNavigationMessage;
import android.location.GnssStatus;
import android.location.GpsSatellite;
import android.location.GpsStatus;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.location.OnNmeaMessageListener;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import androidx.exifinterface.media.ExifInterface;
import com.alipay.sdk.app.PayTask;
import com.baidu.location.BDLocation;
import com.baidu.location.Jni;
import com.baidu.location.ServiceC4190f;
import com.baidu.location.indoor.C4288h;
import com.baidu.location.p102b.C4147b;
import com.baidu.location.p102b.C4149c;
import com.baidu.location.p102b.C4153e;
import com.baidu.location.p102b.C4157h;
import com.baidu.location.p102b.C4164o;
import com.baidu.location.p102b.C4170u;
import com.baidu.location.p102b.C4174y;
import com.baidu.location.p102b.C4175z;
import com.baidu.location.p110h.C4274c;
import com.baidu.location.p110h.C4277f;
import com.baidu.location.p110h.C4280i;
import com.baidu.platform.comapi.map.MapController;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Random;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: com.baidu.location.f.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4238d {

    /* renamed from: A */
    private static int f9753A = 0;

    /* renamed from: B */
    private static int f9754B = 0;

    /* renamed from: C */
    private static int f9755C = 0;

    /* renamed from: D */
    private static long f9756D = 0;

    /* renamed from: R */
    private static String f9757R = null;

    /* renamed from: T */
    private static double f9758T = 100.0d;

    /* renamed from: W */
    private static float f9759W = -1.0f;

    /* renamed from: a */
    public static int f9760a = 0;

    /* renamed from: al */
    private static final Lock f9761al = new ReentrantLock();

    /* renamed from: b */
    public static String f9762b = "";

    /* renamed from: c */
    public static String f9763c = "";

    /* renamed from: f */
    private static C4238d f9764f = null;

    /* renamed from: j */
    private static Location f9765j = null;

    /* renamed from: k */
    private static int f9766k = -1;

    /* renamed from: u */
    private static int f9767u;

    /* renamed from: v */
    private static int f9768v;

    /* renamed from: w */
    private static int f9769w;

    /* renamed from: x */
    private static int f9770x;

    /* renamed from: y */
    private static int f9771y;

    /* renamed from: z */
    private static int f9772z;

    /* renamed from: ar */
    private BDLocation f9814ar;

    /* renamed from: av */
    private String f9818av;

    /* renamed from: g */
    private Context f9825g;

    /* renamed from: i */
    private Location f9827i;

    /* renamed from: n */
    private GpsStatus f9830n;

    /* renamed from: o */
    private c f9831o;

    /* renamed from: p */
    private boolean f9832p;

    /* renamed from: r */
    private boolean f9834r;

    /* renamed from: h */
    private LocationManager f9826h = null;

    /* renamed from: l */
    private f f9828l = null;

    /* renamed from: m */
    private h f9829m = null;

    /* renamed from: q */
    private d f9833q = null;

    /* renamed from: s */
    private GpsStatus.NmeaListener f9835s = null;

    /* renamed from: t */
    private OnNmeaMessageListener f9836t = null;

    /* renamed from: E */
    private long f9773E = 0;

    /* renamed from: F */
    private boolean f9774F = false;

    /* renamed from: G */
    private boolean f9775G = false;

    /* renamed from: H */
    private String f9776H = null;

    /* renamed from: I */
    private boolean f9777I = false;

    /* renamed from: J */
    private long f9778J = 0;

    /* renamed from: K */
    private long f9779K = 0;

    /* renamed from: L */
    private double f9780L = -1.0d;

    /* renamed from: M */
    private double f9781M = 0.0d;

    /* renamed from: N */
    private double f9782N = 0.0d;

    /* renamed from: O */
    private long f9783O = 0;

    /* renamed from: P */
    private long f9784P = 0;

    /* renamed from: Q */
    private long f9785Q = 0;

    /* renamed from: S */
    private e f9786S = null;

    /* renamed from: U */
    private long f9787U = 0;

    /* renamed from: V */
    private long f9788V = 0;

    /* renamed from: X */
    private a f9789X = null;

    /* renamed from: Y */
    private b f9790Y = null;

    /* renamed from: d */
    public ArrayList<ArrayList<Float>> f9823d = new ArrayList<>();

    /* renamed from: Z */
    private ArrayList<ArrayList<Float>> f9791Z = new ArrayList<>();

    /* renamed from: aa */
    private ArrayList<ArrayList<Float>> f9798aa = new ArrayList<>();

    /* renamed from: ab */
    private ArrayList<ArrayList<Float>> f9799ab = new ArrayList<>();

    /* renamed from: ac */
    private ArrayList<ArrayList<Float>> f9800ac = new ArrayList<>();

    /* renamed from: ad */
    private ArrayList<ArrayList<Float>> f9801ad = new ArrayList<>();

    /* renamed from: ae */
    private ArrayList<ArrayList<Float>> f9802ae = new ArrayList<>();

    /* renamed from: af */
    private ArrayList<ArrayList<Float>> f9803af = new ArrayList<>();

    /* renamed from: ag */
    private String f9804ag = null;

    /* renamed from: ah */
    private long f9805ah = 0;

    /* renamed from: ai */
    private ArrayList<Integer> f9806ai = new ArrayList<>();

    /* renamed from: aj */
    private final LinkedHashMap<String, Float> f9807aj = new LinkedHashMap<>();

    /* renamed from: ak */
    private long f9808ak = 0;

    /* renamed from: am */
    private String f9809am = null;

    /* renamed from: an */
    private String f9810an = null;

    /* renamed from: ao */
    private long f9811ao = 0;

    /* renamed from: ap */
    private long f9812ap = -1;

    /* renamed from: aq */
    private long f9813aq = -1;

    /* renamed from: as */
    private boolean f9815as = false;

    /* renamed from: at */
    private boolean f9816at = false;

    /* renamed from: au */
    private long f9817au = 0;

    /* renamed from: aw */
    private long f9819aw = 0;

    /* renamed from: ax */
    private boolean f9820ax = false;

    /* renamed from: ay */
    private boolean f9821ay = false;

    /* renamed from: az */
    private boolean f9822az = false;

    /* renamed from: aA */
    private StringBuilder f9792aA = new StringBuilder();

    /* renamed from: aB */
    private String f9793aB = "";

    /* renamed from: aC */
    private long f9794aC = -1;

    /* renamed from: aD */
    private long f9795aD = 0;

    /* renamed from: aE */
    private long f9796aE = 0;

    /* renamed from: aF */
    private boolean f9797aF = false;

    /* renamed from: e */
    public long f9824e = 0;

    @TargetApi(24)
    /* renamed from: com.baidu.location.f.d$a */
    public class a extends GnssMeasurementsEvent.Callback {

        /* renamed from: a */
        public int f9838a;

        @Override // android.location.GnssMeasurementsEvent.Callback
        public void onStatusChanged(int i9) {
            this.f9838a = i9;
        }

        @Override // android.location.GnssMeasurementsEvent.Callback
        public void onGnssMeasurementsReceived(GnssMeasurementsEvent gnssMeasurementsEvent) {
        }
    }

    @TargetApi(24)
    /* renamed from: com.baidu.location.f.d$b */
    public class b extends GnssNavigationMessage.Callback {

        /* renamed from: a */
        public int f9839a;

        private b() {
            this.f9839a = 0;
        }

        @Override // android.location.GnssNavigationMessage.Callback
        public void onGnssNavigationMessageReceived(GnssNavigationMessage gnssNavigationMessage) {
            C4175z.m9921a().m9922a(gnssNavigationMessage, C4238d.this.f9785Q != 0 ? C4238d.this.f9785Q : System.currentTimeMillis() / 1000);
        }

        @Override // android.location.GnssNavigationMessage.Callback
        public void onStatusChanged(int i9) {
            this.f9839a = i9;
        }
    }

    @TargetApi(24)
    /* renamed from: com.baidu.location.f.d$c */
    public class c extends GnssStatus.Callback {
        private c() {
        }

        @Override // android.location.GnssStatus.Callback
        public void onSatelliteStatusChanged(GnssStatus gnssStatus) {
            ArrayList arrayList;
            Float fValueOf = Float.valueOf(1.0f);
            if (C4238d.this.f9826h == null || gnssStatus == null) {
                return;
            }
            C4238d.this.f9788V = System.currentTimeMillis();
            int satelliteCount = gnssStatus.getSatelliteCount();
            C4238d.this.f9800ac.clear();
            C4238d.this.f9801ad.clear();
            C4238d.this.f9802ae.clear();
            C4238d.this.f9803af.clear();
            int i9 = 0;
            int i10 = 0;
            int i11 = 0;
            for (int i12 = 0; i12 < satelliteCount; i12++) {
                i9++;
                ArrayList arrayList2 = new ArrayList();
                int constellationType = gnssStatus.getConstellationType(i12);
                arrayList2.add(Float.valueOf(gnssStatus.getAzimuthDegrees(i12)));
                arrayList2.add(Float.valueOf(gnssStatus.getElevationDegrees(i12)));
                arrayList2.add(Float.valueOf(gnssStatus.getCn0DbHz(i12)));
                if (gnssStatus.usedInFix(i12)) {
                    i10++;
                    arrayList2.add(fValueOf);
                    if (constellationType == 1) {
                        i11++;
                    }
                } else {
                    arrayList2.add(Float.valueOf(0.0f));
                }
                arrayList2.add(Float.valueOf(gnssStatus.getSvid(i12)));
                if (constellationType == 1) {
                    arrayList2.add(fValueOf);
                    arrayList = C4238d.this.f9800ac;
                } else {
                    if (constellationType == 5) {
                        arrayList2.add(Float.valueOf(2.0f));
                        C4238d.this.f9801ad.add(arrayList2);
                        C4238d.this.f9795aD = System.currentTimeMillis();
                    } else if (constellationType == 3) {
                        arrayList2.add(Float.valueOf(3.0f));
                        arrayList = C4238d.this.f9802ae;
                    } else if (constellationType == 6) {
                        arrayList2.add(Float.valueOf(4.0f));
                        arrayList = C4238d.this.f9803af;
                    }
                }
                arrayList.add(arrayList2);
            }
            ArrayList arrayList3 = new ArrayList();
            arrayList3.addAll(C4238d.this.f9800ac);
            arrayList3.addAll(C4238d.this.f9801ad);
            arrayList3.addAll(C4238d.this.f9802ae);
            arrayList3.addAll(C4238d.this.f9803af);
            C4238d.this.m10353b((ArrayList<ArrayList<Float>>) arrayList3);
            C4238d c4238d = C4238d.this;
            c4238d.f9791Z = c4238d.m10337a(true, false, false, false, true, -1.0f);
            C4238d c4238d2 = C4238d.this;
            C4238d.f9762b = c4238d2.m10333a((ArrayList<ArrayList<Float>>) c4238d2.f9791Z);
            C4238d c4238d3 = C4238d.this;
            c4238d3.f9798aa = c4238d3.m10337a(true, true, true, true, true, -1.0f);
            C4238d c4238d4 = C4238d.this;
            c4238d4.f9799ab = c4238d4.m10337a(true, true, true, true, false, -1.0f);
            C4238d c4238d5 = C4238d.this;
            C4238d.f9763c = c4238d5.m10333a((ArrayList<ArrayList<Float>>) c4238d5.f9799ab);
            if (C4149c.m9617a().f8939bZ == 1) {
                C4157h.m9687a().m9691a(C4238d.this.f9799ab);
            }
            C4238d.f9760a = i10;
            int unused = C4238d.f9767u = i11;
            int unused2 = C4238d.f9755C = i9;
            long unused3 = C4238d.f9756D = System.currentTimeMillis();
            C4238d c4238d6 = C4238d.this;
            int unused4 = C4238d.f9768v = c4238d6.m10336a((ArrayList<ArrayList<Float>>) c4238d6.f9802ae, true, -1.0f).size();
            C4238d c4238d7 = C4238d.this;
            int unused5 = C4238d.f9769w = c4238d7.m10336a((ArrayList<ArrayList<Float>>) c4238d7.f9803af, true, -1.0f).size();
            C4238d c4238d8 = C4238d.this;
            int unused6 = C4238d.f9770x = c4238d8.m10336a((ArrayList<ArrayList<Float>>) c4238d8.f9801ad, true, -1.0f).size();
            C4238d c4238d9 = C4238d.this;
            int unused7 = C4238d.f9771y = c4238d9.m10336a((ArrayList<ArrayList<Float>>) c4238d9.f9800ac, false, -1.0f).size();
            C4238d c4238d10 = C4238d.this;
            int unused8 = C4238d.f9772z = c4238d10.m10336a((ArrayList<ArrayList<Float>>) c4238d10.f9802ae, false, -1.0f).size();
            C4238d c4238d11 = C4238d.this;
            int unused9 = C4238d.f9753A = c4238d11.m10336a((ArrayList<ArrayList<Float>>) c4238d11.f9803af, false, -1.0f).size();
            C4238d c4238d12 = C4238d.this;
            int unused10 = C4238d.f9754B = c4238d12.m10336a((ArrayList<ArrayList<Float>>) c4238d12.f9801ad, false, -1.0f).size();
        }

        @Override // android.location.GnssStatus.Callback
        public void onStopped() {
            C4238d.this.m10372e((Location) null);
            C4238d.this.m10354b(false);
            C4238d.f9760a = 0;
            int unused = C4238d.f9767u = 0;
            int unused2 = C4238d.f9768v = 0;
            int unused3 = C4238d.f9769w = 0;
            int unused4 = C4238d.f9770x = 0;
            int unused5 = C4238d.f9771y = 0;
            int unused6 = C4238d.f9772z = 0;
            int unused7 = C4238d.f9753A = 0;
            int unused8 = C4238d.f9754B = 0;
            int unused9 = C4238d.f9755C = 0;
            int unused10 = C4238d.f9766k = -1;
            Location unused11 = C4238d.f9765j = null;
        }

        @Override // android.location.GnssStatus.Callback
        public void onStarted() {
        }

        @Override // android.location.GnssStatus.Callback
        public void onFirstFix(int i9) {
        }
    }

    /* renamed from: com.baidu.location.f.d$d */
    public class d implements GpsStatus.Listener {

        /* renamed from: b */
        private long f9843b;

        private d() {
            this.f9843b = 0L;
        }

        @Override // android.location.GpsStatus.Listener
        public void onGpsStatusChanged(int i9) {
            ArrayList arrayList;
            Float fValueOf = Float.valueOf(1.0f);
            if (C4238d.this.f9826h == null) {
                return;
            }
            int i10 = 0;
            if (i9 == 2) {
                C4238d.this.m10372e((Location) null);
                C4238d.this.m10354b(false);
                C4238d.f9760a = 0;
                int unused = C4238d.f9767u = 0;
                int unused2 = C4238d.f9768v = 0;
                int unused3 = C4238d.f9769w = 0;
                int unused4 = C4238d.f9770x = 0;
                return;
            }
            if (i9 == 4 && C4238d.this.f9775G) {
                try {
                    if (C4238d.this.f9830n == null) {
                        C4238d c4238d = C4238d.this;
                        c4238d.f9830n = c4238d.f9826h.getGpsStatus(null);
                    } else {
                        C4238d.this.f9826h.getGpsStatus(C4238d.this.f9830n);
                    }
                    C4238d.this.f9788V = System.currentTimeMillis();
                    C4238d.this.f9800ac.clear();
                    C4238d.this.f9801ad.clear();
                    C4238d.this.f9802ae.clear();
                    C4238d.this.f9803af.clear();
                    int i11 = 0;
                    for (GpsSatellite gpsSatellite : C4238d.this.f9830n.getSatellites()) {
                        ArrayList arrayList2 = new ArrayList();
                        int prn = gpsSatellite.getPrn();
                        arrayList2.add(Float.valueOf(gpsSatellite.getAzimuth()));
                        arrayList2.add(Float.valueOf(gpsSatellite.getElevation()));
                        arrayList2.add(Float.valueOf(gpsSatellite.getSnr()));
                        if (gpsSatellite.usedInFix()) {
                            i10++;
                            arrayList2.add(fValueOf);
                            if (prn >= 1 && prn <= 32) {
                                i11++;
                            }
                        } else {
                            arrayList2.add(Float.valueOf(0.0f));
                        }
                        arrayList2.add(Float.valueOf(prn));
                        if (prn >= 1 && prn <= 32) {
                            arrayList2.add(fValueOf);
                            arrayList = C4238d.this.f9800ac;
                        } else if (prn >= 201 && prn <= 261) {
                            arrayList2.add(Float.valueOf(2.0f));
                            arrayList = C4238d.this.f9801ad;
                        } else if (prn >= 65 && prn <= 96) {
                            arrayList2.add(Float.valueOf(3.0f));
                            arrayList = C4238d.this.f9802ae;
                        } else if (prn >= 301 && prn <= 336) {
                            arrayList2.add(Float.valueOf(4.0f));
                            arrayList = C4238d.this.f9803af;
                        }
                        arrayList.add(arrayList2);
                    }
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.addAll(C4238d.this.f9800ac);
                    arrayList3.addAll(C4238d.this.f9801ad);
                    arrayList3.addAll(C4238d.this.f9802ae);
                    arrayList3.addAll(C4238d.this.f9803af);
                    C4238d.this.m10353b((ArrayList<ArrayList<Float>>) arrayList3);
                    C4238d c4238d2 = C4238d.this;
                    c4238d2.f9791Z = c4238d2.m10337a(true, false, false, false, true, -1.0f);
                    C4238d c4238d3 = C4238d.this;
                    C4238d.f9762b = c4238d3.m10333a((ArrayList<ArrayList<Float>>) c4238d3.f9791Z);
                    C4238d c4238d4 = C4238d.this;
                    c4238d4.f9798aa = c4238d4.m10337a(true, true, true, true, true, -1.0f);
                    C4238d c4238d5 = C4238d.this;
                    c4238d5.f9799ab = c4238d5.m10337a(true, true, true, true, false, -1.0f);
                    C4238d c4238d6 = C4238d.this;
                    C4238d.f9763c = c4238d6.m10333a((ArrayList<ArrayList<Float>>) c4238d6.f9799ab);
                    if (C4149c.m9617a().f8939bZ == 1) {
                        C4157h.m9687a().m9691a(C4238d.this.f9799ab);
                    }
                    if (i11 > 0) {
                        int unused5 = C4238d.f9767u = i11;
                    }
                    if (i10 > 0 || System.currentTimeMillis() - this.f9843b > 100) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        this.f9843b = jCurrentTimeMillis;
                        C4238d.f9760a = i10;
                    }
                    long unused6 = C4238d.f9756D = System.currentTimeMillis();
                } catch (Exception unused7) {
                }
            }
        }
    }

    @NBSInstrumented
    /* renamed from: com.baidu.location.f.d$e */
    public static class e extends Handler {

        /* renamed from: a */
        WeakReference<C4238d> f9844a;

        /* renamed from: b */
        C4238d f9845b;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public e(C4238d c4238d) {
            this.f9844a = new WeakReference<>(c4238d);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int iM9690a;
            Location location;
            String str;
            NBSRunnableInstrumentation.preRunMethod(this);
            if (!ServiceC4190f.isServing) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            C4238d c4238d = this.f9844a.get();
            this.f9845b = c4238d;
            if (c4238d == null) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            int i9 = message.what;
            if (i9 != 1) {
                if (i9 != 3) {
                    if (i9 != 4) {
                        if (i9 == 5) {
                            c4238d.m10345a((String) message.obj);
                        }
                    } else {
                        location = (Location) message.obj;
                        str = "&og=2";
                    }
                } else {
                    location = (Location) message.obj;
                    str = "&og=1";
                }
                c4238d.m10347a(str, location);
            } else {
                Location location2 = (Location) message.obj;
                if (C4149c.m9617a().f8939bZ == 1) {
                    iM9690a = C4157h.m9687a().m9690a(location2);
                } else {
                    iM9690a = -1;
                }
                this.f9845b.m10338a(location2, iM9690a);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: com.baidu.location.f.d$f */
    public class f implements LocationListener {
        private f() {
        }

        @Override // android.location.LocationListener
        public void onStatusChanged(String str, int i9, Bundle bundle) {
            if (i9 == 0) {
                C4238d.this.m10372e((Location) null);
                C4238d.this.m10354b(false);
            } else if (i9 != 1) {
                if (i9 != 2) {
                    return;
                }
                C4238d.this.f9774F = false;
            } else {
                C4238d.this.f9773E = System.currentTimeMillis();
                C4238d.this.f9774F = true;
                C4238d.this.m10354b(false);
            }
        }

        @Override // android.location.LocationListener
        public void onLocationChanged(Location location) {
            if (location == null && C4280i.f10159f == 4) {
                return;
            }
            if (C4280i.m10626l()) {
                C4236c.m10317a().m10319a(location);
                return;
            }
            if (!C4280i.m10597a(location) && Math.abs(location.getLatitude()) <= 360.0d && Math.abs(location.getLongitude()) <= 360.0d) {
                C4238d.this.f9785Q = location.getTime() / 1000;
                C4238d.this.f9812ap = System.currentTimeMillis();
                if (C4238d.this.f9784P != 0) {
                    C4238d.this.f9783O = System.currentTimeMillis() - C4238d.this.f9784P;
                }
                C4238d.this.f9784P = System.currentTimeMillis();
                int i9 = C4238d.f9760a;
                if (i9 == 0) {
                    try {
                        i9 = location.getExtras().getInt("satellites");
                    } catch (Exception unused) {
                    }
                }
                if (i9 == 0 || C4164o.m9793c().m9822k()) {
                    System.currentTimeMillis();
                    long unused2 = C4238d.this.f9788V;
                }
                C4238d.this.m10354b(true);
                C4238d.this.m10372e(location);
                C4238d.this.f9774F = false;
            }
        }

        @Override // android.location.LocationListener
        public void onProviderDisabled(String str) {
            C4238d.this.m10372e((Location) null);
            C4238d.this.m10354b(false);
        }

        @Override // android.location.LocationListener
        public void onProviderEnabled(String str) {
        }
    }

    /* renamed from: com.baidu.location.f.d$g */
    public class g implements GpsStatus.NmeaListener {
        private g() {
        }

        @Override // android.location.GpsStatus.NmeaListener
        public void onNmeaReceived(long j9, String str) {
            if (C4238d.this.f9786S != null) {
                C4238d.this.f9786S.sendMessage(C4238d.this.f9786S.obtainMessage(5, str));
            }
        }
    }

    /* renamed from: com.baidu.location.f.d$h */
    public class h implements LocationListener {

        /* renamed from: b */
        private long f9849b;

        private h() {
            this.f9849b = 0L;
        }

        @Override // android.location.LocationListener
        public void onLocationChanged(Location location) {
            if (!(C4238d.this.f9775G && C4280i.f10159f == 4) && location != null && TextUtils.equals(location.getProvider(), "gps") && System.currentTimeMillis() - this.f9849b >= 10000 && Math.abs(location.getLatitude()) <= 360.0d && Math.abs(location.getLongitude()) <= 360.0d && C4174y.m9908a(location, false)) {
                this.f9849b = System.currentTimeMillis();
                if (C4238d.this.f9786S != null) {
                    C4238d.this.f9824e = System.currentTimeMillis();
                    C4238d.this.f9786S.sendMessage(C4238d.this.f9786S.obtainMessage(4, location));
                }
            }
        }

        @Override // android.location.LocationListener
        public void onProviderDisabled(String str) {
        }

        @Override // android.location.LocationListener
        public void onProviderEnabled(String str) {
        }

        @Override // android.location.LocationListener
        public void onStatusChanged(String str, int i9, Bundle bundle) {
        }
    }

    /* renamed from: n */
    public synchronized String m10405n() {
        String str;
        str = "-2";
        try {
            if (Math.abs(System.currentTimeMillis() - this.f9805ah) < PayTask.f7964j) {
                String str2 = this.f9804ag;
                str = str2 == null ? "0" : str2;
            } else {
                str = "-1";
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return "&gnsf=" + str;
    }

    /* renamed from: f */
    private int m10374f(Location location) {
        if (location == null) {
            return 0;
        }
        if (location.isFromMockProvider()) {
            return 100;
        }
        if (Math.abs(this.f9812ap - this.f9813aq) >= PayTask.f7964j) {
            this.f9813aq = -1L;
            this.f9816at = false;
            this.f9815as = false;
            this.f9814ar = null;
        } else if (this.f9814ar == null) {
            if (!this.f9815as) {
                return 200;
            }
            if (this.f9816at) {
                return 300;
            }
        } else if (!this.f9816at && this.f9815as) {
            return 400;
        }
        if (this.f9812ap > 0) {
            if (this.f9813aq == -1) {
                return 500;
            }
        }
        return 0;
    }

    /* renamed from: m */
    public static String m10390m() {
        long jCurrentTimeMillis = System.currentTimeMillis() - f9756D;
        if (jCurrentTimeMillis < 0 || jCurrentTimeMillis >= PayTask.f7964j) {
            return null;
        }
        return String.format(Locale.US, "&gsvn=%d&gsfn=%d", Integer.valueOf(f9755C), Integer.valueOf(f9760a));
    }

    /* renamed from: h */
    public Location m10400h() {
        if (this.f9827i != null && Math.abs(System.currentTimeMillis() - this.f9827i.getTime()) <= 60000) {
            return this.f9827i;
        }
        return null;
    }

    /* renamed from: i */
    public BDLocation m10401i() {
        if (this.f9814ar != null && Math.abs(System.currentTimeMillis() - this.f9813aq) <= PayTask.f7964j) {
            return this.f9814ar;
        }
        return null;
    }

    /* renamed from: l */
    public boolean m10404l() {
        return this.f9797aF;
    }

    private C4238d() throws ClassNotFoundException {
        this.f9832p = false;
        this.f9834r = false;
        this.f9818av = null;
        if (Build.VERSION.SDK_INT >= 24) {
            try {
                Class.forName("android.location.GnssStatus");
                this.f9832p = true;
            } catch (ClassNotFoundException unused) {
                this.f9832p = false;
            }
        }
        if (Build.VERSION.SDK_INT >= 28) {
            try {
                this.f9818av = Build.MANUFACTURER;
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        this.f9834r = false;
    }

    /* renamed from: b */
    public static String m10351b(Location location) {
        String strM10332a = m10332a(location);
        if (strM10332a == null) {
            return strM10332a;
        }
        return strM10332a + "&g_tp=0";
    }

    /* renamed from: g */
    public String m10399g() {
        boolean z9;
        StringBuilder sb;
        String str;
        if (this.f9827i == null) {
            return null;
        }
        String str2 = "{\"result\":{\"time\":\"" + C4280i.m10588a() + "\",\"error\":\"61\"},\"content\":{\"point\":{\"x\":\"%f\",\"y\":\"%f\"},\"radius\":\"%d\",\"d\":\"%f\",\"s\":\"%f\",\"n\":\"%d\"";
        int accuracy = (int) (this.f9827i.hasAccuracy() ? this.f9827i.getAccuracy() : 10.0f);
        float speed = (float) (this.f9827i.getSpeed() * 3.6d);
        if (!this.f9827i.hasSpeed()) {
            speed = -1.0f;
        }
        double[] dArrCoorEncrypt = new double[2];
        if (C4277f.m10570a().m10572a(this.f9827i.getLongitude(), this.f9827i.getLatitude())) {
            dArrCoorEncrypt = Jni.coorEncrypt(this.f9827i.getLongitude(), this.f9827i.getLatitude(), BDLocation.BDLOCATION_WGS84_TO_GCJ02);
            if (dArrCoorEncrypt[0] <= 0.0d && dArrCoorEncrypt[1] <= 0.0d) {
                dArrCoorEncrypt[0] = this.f9827i.getLongitude();
                dArrCoorEncrypt[1] = this.f9827i.getLatitude();
            }
            z9 = true;
        } else {
            dArrCoorEncrypt[0] = this.f9827i.getLongitude();
            double latitude = this.f9827i.getLatitude();
            dArrCoorEncrypt[1] = latitude;
            if (dArrCoorEncrypt[0] <= 0.0d && latitude <= 0.0d) {
                dArrCoorEncrypt[0] = this.f9827i.getLongitude();
                dArrCoorEncrypt[1] = this.f9827i.getLatitude();
            }
            z9 = false;
        }
        Locale locale = Locale.CHINA;
        String str3 = String.format(locale, str2, Double.valueOf(dArrCoorEncrypt[0]), Double.valueOf(dArrCoorEncrypt[1]), Integer.valueOf(accuracy), Float.valueOf(this.f9827i.getBearing()), Float.valueOf(speed), Integer.valueOf(f9760a));
        if (!z9) {
            str3 = str3 + ",\"in_cn\":\"0\"";
        }
        if (!C4280i.f10165l) {
            str3 = str3 + String.format(locale, ",\"is_mock\":%d", Integer.valueOf(m10374f(this.f9827i)));
        }
        if (this.f9827i.hasAltitude()) {
            sb = new StringBuilder();
            sb.append(str3);
            str = String.format(locale, ",\"h\":%.2f}}", Double.valueOf(this.f9827i.getAltitude()));
        } else {
            sb = new StringBuilder();
            sb.append(str3);
            str = "}}";
        }
        sb.append(str);
        return sb.toString();
    }

    /* renamed from: j */
    public boolean m10402j() {
        try {
            System.currentTimeMillis();
            if (f9760a == 0) {
                try {
                    this.f9827i.getExtras().getInt("satellites");
                } catch (Exception unused) {
                }
            }
            Location location = this.f9827i;
            if (location != null && location.getLatitude() != 0.0d) {
                if (this.f9827i.getLongitude() != 0.0d) {
                    return true;
                }
            }
            return false;
        } catch (Exception unused2) {
            Location location2 = this.f9827i;
            return (location2 == null || location2.getLatitude() == 0.0d || this.f9827i.getLongitude() == 0.0d) ? false : true;
        }
    }

    /* renamed from: k */
    public boolean m10403k() {
        if (!m10402j() || C4280i.m10626l() || System.currentTimeMillis() - this.f9778J > 10000) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!this.f9774F || jCurrentTimeMillis - this.f9773E >= PayTask.f7964j) {
            return this.f9777I;
        }
        return true;
    }

    /* renamed from: c */
    public static String m10361c(Location location) {
        String strM10332a = m10332a(location);
        if (strM10332a == null) {
            return strM10332a;
        }
        return strM10332a + f9757R;
    }

    /* renamed from: a */
    public static synchronized C4238d m10331a() {
        try {
            if (f9764f == null) {
                f9764f = new C4238d();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f9764f;
    }

    /* renamed from: b */
    public synchronized void m10394b() {
        if (ServiceC4190f.isServing) {
            Context serviceContext = ServiceC4190f.getServiceContext();
            this.f9825g = serviceContext;
            try {
                this.f9826h = (LocationManager) serviceContext.getSystemService(MapController.LOCATION_LAYER_TAG);
            } catch (Exception unused) {
            }
            this.f9786S = new e(this);
        }
    }

    /* renamed from: e */
    public synchronized void m10397e() {
        e eVar;
        m10396d();
        if (this.f9826h == null) {
            return;
        }
        try {
            eVar = this.f9786S;
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        if (eVar == null) {
            this.f9826h = null;
            if (C4149c.m9617a().f8939bZ == 1) {
                C4157h.m9687a().m9693c();
            }
            return;
        } else {
            eVar.removeCallbacksAndMessages(null);
            this.f9826h = null;
            if (C4149c.m9617a().f8939bZ == 1 && C4157h.m9687a().m9692b()) {
                C4157h.m9687a().m9693c();
            }
            return;
        }
    }

    /* renamed from: f */
    public String m10398f() {
        Location location;
        if (!m10403k() || (location = this.f9827i) == null) {
            return null;
        }
        return String.format("%s&idgps_tp=%s", m10332a(location).replaceAll("ll", "idll").replaceAll("&d=", "&idd=").replaceAll("&s", "&ids="), this.f9827i.getProvider());
    }

    /* renamed from: a */
    public static String m10332a(Location location) {
        StringBuilder sb;
        if (location == null) {
            return null;
        }
        float speed = (float) (location.getSpeed() * 3.6d);
        if (!location.hasSpeed()) {
            speed = -1.0f;
        }
        int accuracy = (int) (location.hasAccuracy() ? location.getAccuracy() : -1.0f);
        double altitude = location.hasAltitude() ? location.getAltitude() : 555.0d;
        float bearing = location.hasBearing() ? location.getBearing() : -1.0f;
        String str = f9759W < -0.01f ? String.format(Locale.CHINA, "&ll=%.5f|%.5f&s=%.1f&d=%.1f&ll_r=%d&ll_n=%d&ll_h=%.2f&ll_t=%d&ll_sn=%d|%d|%d|%d|%d&ll_asn=%d|%d|%d|%d|%d&ll_snr=%.1f", Double.valueOf(location.getLongitude()), Double.valueOf(location.getLatitude()), Float.valueOf(speed), Float.valueOf(bearing), Integer.valueOf(accuracy), Integer.valueOf(f9760a), Double.valueOf(altitude), Long.valueOf(location.getTime() / 1000), Integer.valueOf(f9760a), Integer.valueOf(f9767u), Integer.valueOf(f9768v), Integer.valueOf(f9769w), Integer.valueOf(f9770x), Integer.valueOf(f9755C), Integer.valueOf(f9771y), Integer.valueOf(f9772z), Integer.valueOf(f9753A), Integer.valueOf(f9754B), Double.valueOf(f9758T)) : String.format(Locale.CHINA, "&ll=%.5f|%.5f&s=%.1f&d=%.1f&ll_r=%d&ll_n=%d&ll_h=%.2f&ll_t=%d&ll_sn=%d|%d|%d|%d|%d&ll_asn=%d|%d|%d|%d|%d&ll_snr=%.1f&ll_bp=%.2f", Double.valueOf(location.getLongitude()), Double.valueOf(location.getLatitude()), Float.valueOf(speed), Float.valueOf(bearing), Integer.valueOf(accuracy), Integer.valueOf(f9760a), Double.valueOf(altitude), Long.valueOf(location.getTime() / 1000), Integer.valueOf(f9760a), Integer.valueOf(f9767u), Integer.valueOf(f9768v), Integer.valueOf(f9769w), Integer.valueOf(f9770x), Integer.valueOf(f9755C), Integer.valueOf(f9771y), Integer.valueOf(f9772z), Integer.valueOf(f9753A), Integer.valueOf(f9754B), Double.valueOf(f9758T), Float.valueOf(f9759W));
        try {
            if (f9766k != 2 || f9765j == null) {
                sb = new StringBuilder();
                sb.append(str);
                sb.append("&ll_fake=");
                sb.append(f9766k);
            } else {
                sb = new StringBuilder();
                sb.append(str);
                sb.append(String.format(Locale.CHINA, "&ll_fake=%d|%.5f|%.5f|%d", Integer.valueOf(f9766k), Double.valueOf(f9765j.getLongitude()), Double.valueOf(f9765j.getLatitude()), Long.valueOf(f9765j.getTime() / 1000)));
            }
            return sb.toString();
        } catch (Exception e10) {
            e10.printStackTrace();
            return str;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m10353b(ArrayList<ArrayList<Float>> arrayList) {
        String string;
        if (arrayList == null || arrayList.size() <= 0) {
            string = null;
        } else {
            StringBuilder sb = new StringBuilder(100);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll(this.f9800ac);
            sb.append(C4274c.m10561g(arrayList2));
            sb.append("|");
            sb.append(C4274c.m10560f(arrayList2));
            sb.append("|");
            sb.append(C4274c.m10555a(arrayList2));
            sb.append("|");
            sb.append(C4274c.m10562h(arrayList2));
            sb.append("|");
            sb.append(C4274c.m10556b(arrayList2));
            sb.append("|");
            sb.append(C4274c.m10557c(arrayList2));
            sb.append("|");
            sb.append(C4274c.m10559e(arrayList2));
            sb.append("|");
            sb.append(C4274c.m10558d(arrayList2));
            string = sb.toString();
        }
        this.f9804ag = string;
        this.f9805ah = System.currentTimeMillis();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m10372e(Location location) {
        if (this.f9786S == null || System.currentTimeMillis() - this.f9819aw <= PayTask.f7964j) {
            return;
        }
        this.f9786S.sendMessage(this.f9786S.obtainMessage(1, location));
    }

    /* renamed from: c */
    public void m10395c() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (this.f9775G) {
            return;
        }
        try {
            if (!this.f9832p) {
                d dVar = new d();
                this.f9833q = dVar;
                this.f9826h.addGpsStatusListener(dVar);
            } else if (C4280i.m10585a(this.f9825g, "android.permission.ACCESS_FINE_LOCATION") == 1) {
                c cVar = new c();
                this.f9831o = cVar;
                this.f9826h.registerGnssStatusCallback(cVar);
            }
            h hVar = new h();
            this.f9829m = hVar;
            this.f9826h.requestLocationUpdates("passive", 9000L, 0.0f, hVar);
        } catch (Exception unused) {
        }
        try {
            this.f9828l = new f();
            try {
                if (C4280i.m10585a(this.f9825g, "android.permission.ACCESS_LOCATION_EXTRA_COMMANDS") == 1) {
                    this.f9826h.sendExtraCommand("gps", "force_xtra_injection", new Bundle());
                }
            } catch (Exception unused2) {
            }
            if (C4280i.m10585a(this.f9825g, "android.permission.ACCESS_FINE_LOCATION") == 1) {
                this.f9826h.requestLocationUpdates("gps", 1000L, 0.0f, this.f9828l);
                this.f9797aF = true;
            }
            if (this.f9832p && this.f9790Y == null && C4280i.f10101aC == 1 && new Random().nextDouble() < C4280i.f10100aB) {
                this.f9790Y = new b();
            }
            b bVar = this.f9790Y;
            if (bVar != null) {
                this.f9826h.registerGnssNavigationMessageCallback(bVar);
            }
            this.f9787U = System.currentTimeMillis();
            if (!C4280i.f10165l && C4280i.f10122aX == 1) {
                if (Build.VERSION.SDK_INT >= 24) {
                    OnNmeaMessageListener onNmeaMessageListener = new OnNmeaMessageListener() { // from class: com.baidu.location.f.d.1
                        @Override // android.location.OnNmeaMessageListener
                        public void onNmeaMessage(String str, long j9) {
                            if (C4238d.this.f9786S != null) {
                                C4238d.this.f9786S.sendMessage(C4238d.this.f9786S.obtainMessage(5, str));
                            }
                        }
                    };
                    this.f9836t = onNmeaMessageListener;
                    this.f9826h.addNmeaListener(onNmeaMessageListener);
                } else {
                    this.f9835s = new g();
                    Class.forName("android.location.LocationManager").getMethod("addNmeaListener", GpsStatus.NmeaListener.class).invoke(this.f9826h, this.f9835s);
                }
            }
            this.f9775G = true;
        } catch (Exception unused3) {
        }
    }

    /* renamed from: d */
    public void m10396d() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        c cVar;
        if (this.f9775G) {
            LocationManager locationManager = this.f9826h;
            if (locationManager != null) {
                try {
                    d dVar = this.f9833q;
                    if (dVar != null) {
                        locationManager.removeGpsStatusListener(dVar);
                        this.f9833q = null;
                    }
                    if (this.f9832p && (cVar = this.f9831o) != null) {
                        this.f9826h.unregisterGnssStatusCallback(cVar);
                        this.f9831o = null;
                    }
                    h hVar = this.f9829m;
                    if (hVar != null) {
                        this.f9826h.removeUpdates(hVar);
                        this.f9829m = null;
                    }
                } catch (Exception unused) {
                }
                try {
                    f fVar = this.f9828l;
                    if (fVar != null) {
                        this.f9826h.removeUpdates(fVar);
                        this.f9797aF = false;
                    }
                    OnNmeaMessageListener onNmeaMessageListener = this.f9836t;
                    if (onNmeaMessageListener != null) {
                        this.f9826h.removeNmeaListener(onNmeaMessageListener);
                    }
                    if (this.f9835s != null) {
                        Class.forName("android.location.LocationManager").getMethod("removeNmeaListener", GpsStatus.NmeaListener.class).invoke(this.f9826h, this.f9835s);
                    }
                    b bVar = this.f9790Y;
                    if (bVar != null) {
                        this.f9826h.unregisterGnssNavigationMessageCallback(bVar);
                    }
                    m10391a(0);
                } catch (Exception unused2) {
                }
            }
            C4280i.f10157d = 0;
            C4280i.f10174u = 0;
            this.f9828l = null;
            this.f9775G = false;
            m10354b(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public String m10333a(ArrayList<ArrayList<Float>> arrayList) {
        StringBuilder sb = new StringBuilder();
        if (arrayList.size() == 0) {
            return sb.toString();
        }
        Iterator<ArrayList<Float>> it = arrayList.iterator();
        boolean z9 = true;
        while (it.hasNext()) {
            ArrayList<Float> next = it.next();
            if (next.size() == 6) {
                if (z9) {
                    z9 = false;
                } else {
                    sb.append("|");
                }
                sb.append(String.format("%.1f;", next.get(0)));
                sb.append(String.format("%.1f;", next.get(1)));
                sb.append(String.format("%.1f;", next.get(2)));
                sb.append(String.format("%.0f;", next.get(3)));
                sb.append(String.format("%.0f;", next.get(4)));
                sb.append(String.format("%.0f", next.get(5)));
            }
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m10354b(boolean z9) {
        this.f9777I = z9;
        f9759W = -1.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public ArrayList<ArrayList<Float>> m10336a(ArrayList<ArrayList<Float>> arrayList, boolean z9, float f10) {
        ArrayList<ArrayList<Float>> arrayList2 = new ArrayList<>();
        if (arrayList.size() <= 40 && arrayList.size() != 0) {
            Iterator<ArrayList<Float>> it = arrayList.iterator();
            while (it.hasNext()) {
                ArrayList<Float> next = it.next();
                if (next.size() == 6) {
                    float fFloatValue = next.get(3).floatValue();
                    float fFloatValue2 = next.get(2).floatValue();
                    if (!z9 || fFloatValue >= 1.0f) {
                        if (f10 <= 0.0f || fFloatValue2 >= f10) {
                            arrayList2.add(next);
                        }
                    }
                }
            }
        }
        return arrayList2;
    }

    /* renamed from: b */
    private boolean m10357b(String str) {
        int i9;
        if (str.indexOf("*") != -1 && str.indexOf("$") != -1 && str.indexOf("$") <= str.indexOf("*") && str.length() >= str.indexOf("*")) {
            byte[] bytes = str.substring(0, str.indexOf("*")).getBytes();
            int i10 = bytes[1];
            for (int i11 = 2; i11 < bytes.length; i11++) {
                i10 ^= bytes[i11];
            }
            String str2 = String.format("%02x", Integer.valueOf(i10));
            int iIndexOf = str.indexOf("*");
            if (iIndexOf != -1 && str.length() >= (i9 = iIndexOf + 3) && str2.equalsIgnoreCase(str.substring(iIndexOf + 1, i9))) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public ArrayList<ArrayList<Float>> m10337a(boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, float f10) {
        ArrayList<ArrayList<Float>> arrayList = new ArrayList<>();
        if (z9) {
            arrayList.addAll(m10336a(this.f9800ac, z13, f10));
        }
        if (z10) {
            arrayList.addAll(m10336a(this.f9801ad, z13, f10));
        }
        if (z11) {
            arrayList.addAll(m10336a(this.f9802ae, z13, f10));
        }
        if (z12) {
            arrayList.addAll(m10336a(this.f9803af, z13, f10));
        }
        return arrayList;
    }

    /* renamed from: a */
    public void m10391a(int i9) {
        a aVar;
        LocationManager locationManager;
        if (i9 != 0) {
            if (i9 == 2) {
                this.f9822az = false;
            } else if (i9 == 1) {
            }
            if (!this.f9821ay || this.f9822az || !this.f9832p || (aVar = this.f9789X) == null || (locationManager = this.f9826h) == null) {
                return;
            }
            try {
                locationManager.unregisterGnssMeasurementsCallback(aVar);
            } catch (Exception e10) {
                e10.printStackTrace();
            }
            this.f9789X = null;
            this.f9820ax = false;
            return;
        }
        this.f9822az = false;
        this.f9821ay = false;
        if (this.f9821ay) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0151, code lost:
    
        r0.setGnssProvider(com.baidu.location.BDLocation.BDLOCATION_GNSS_PROVIDER_FROM_BAIDU_BEIDOU);
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m10338a(Location location, int i9) {
        if (location == null) {
            this.f9827i = null;
            return;
        }
        if (f9760a == 0) {
            try {
                location.getExtras().getInt("satellites");
            } catch (Exception unused) {
            }
        }
        if (this.f9834r && C4280i.m10595a(location.getSpeed(), 0.0f) && !C4280i.m10594a(this.f9781M, 0.0d) && System.currentTimeMillis() - this.f9782N < 2000.0d) {
            location.setSpeed((float) this.f9781M);
        }
        Location location2 = new Location(location);
        this.f9778J = System.currentTimeMillis();
        this.f9827i = location;
        int i10 = f9760a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f9827i.setTime(jCurrentTimeMillis);
        float speed = (float) (this.f9827i.getSpeed() * 3.6d);
        if (!this.f9827i.hasSpeed()) {
            speed = -1.0f;
        }
        if (i10 == 0) {
            try {
                i10 = this.f9827i.getExtras().getInt("satellites");
            } catch (Exception unused2) {
            }
        }
        this.f9776H = String.format(Locale.CHINA, "&ll=%.5f|%.5f&s=%.1f&d=%.1f&ll_n=%d&ll_t=%d", Double.valueOf(this.f9827i.getLongitude()), Double.valueOf(this.f9827i.getLatitude()), Float.valueOf(speed), Float.valueOf(this.f9827i.getBearing()), Integer.valueOf(i10), Long.valueOf(jCurrentTimeMillis));
        if (this.f9827i != null) {
            if (C4288h.m10729a().m10789e()) {
                C4288h.m10729a().m10784a(this.f9827i, this.f9791Z);
            }
            BDLocation bDLocation = new BDLocation(m10399g());
            C4153e.m9637a().m9646a(bDLocation, "gcj02", this.f9827i);
            Bundle extras = location.getExtras();
            if (extras == null) {
                extras = new Bundle();
            }
            extras.putInt("sat_num", i10);
            if (Math.abs(System.currentTimeMillis() - this.f9795aD) >= PayTask.f7964j) {
                extras.putBoolean("is_support_beidou", false);
            } else {
                extras.putBoolean("is_support_beidou", true);
            }
            bDLocation.setExtrainfo(extras);
            if (!C4288h.m10729a().m10790f()) {
                if (C4288h.m10729a().m10790f()) {
                    m10392a(bDLocation);
                } else {
                    m10392a(bDLocation);
                }
            }
            if (f9760a > 2 && C4174y.m9908a(this.f9827i, true) && "gps".equals(this.f9827i.getProvider())) {
                boolean zM10457j = C4242f.m10413a().m10457j();
                C4191a c4191aM10453f = C4242f.m10413a().m10453f();
                if (c4191aM10453f != null) {
                    C4170u.m9880a(new C4191a(c4191aM10453f));
                }
                C4170u.m9878a(System.currentTimeMillis());
                C4170u.m9879a(new Location(this.f9827i));
                C4170u.m9881a(C4147b.m9579a().m9597d());
                C4170u.m9883b(C4153e.m9637a().m9648c());
                if (!zM10457j) {
                    C4175z.m9921a().m9924b();
                }
            }
        }
        if ("gps".equals(location2.getProvider())) {
            C4175z.m9921a().m9923a(location2, f9760a);
        }
    }

    /* renamed from: a */
    public void m10392a(BDLocation bDLocation) {
        if (C4280i.f10165l || m10374f(this.f9827i) <= 0) {
            C4147b.m9579a().m9598d(bDLocation);
        } else {
            C4147b.m9579a().m9594c(bDLocation);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m10345a(String str) {
        if (TextUtils.isEmpty(str) || !m10357b(str)) {
            return;
        }
        if (str.startsWith("$GPGGA,")) {
            m10346a(str, 2, 4, 6);
        } else if (str.startsWith("$GPRMC,")) {
            m10346a(str, 3, 5, 2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00f2  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m10346a(String str, int i9, int i10, int i11) {
        if (TextUtils.isEmpty(str) || !m10357b(str)) {
            return;
        }
        String[] strArrSplit = str.split(",");
        if (str.startsWith("$GPGGA,")) {
            if (strArrSplit.length < 7) {
                return;
            }
        } else if (str.startsWith("$GPRMC,") && strArrSplit.length < 6) {
            return;
        }
        if (TextUtils.isEmpty(strArrSplit[i9].trim()) || strArrSplit[i9].trim().length() <= 2) {
            this.f9814ar = null;
        } else {
            try {
                double dDoubleValue = Double.valueOf(strArrSplit[i9].substring(0, 2)).doubleValue() + (Double.valueOf(strArrSplit[i9].substring(2)).doubleValue() / 60.0d);
                if (this.f9814ar == null) {
                    this.f9814ar = new BDLocation();
                }
                this.f9814ar.setLatitude(dDoubleValue);
            } catch (NumberFormatException unused) {
                this.f9816at = true;
            }
        }
        if (this.f9814ar == null || TextUtils.isEmpty(strArrSplit[i10].trim()) || strArrSplit[i10].trim().length() <= 3) {
            this.f9814ar = null;
        } else {
            try {
                this.f9814ar.setLongitude(Double.valueOf(strArrSplit[i10].substring(0, 3)).doubleValue() + (Double.valueOf(strArrSplit[i10].substring(3)).doubleValue() / 60.0d));
            } catch (NumberFormatException unused2) {
                this.f9816at = true;
            }
        }
        if (!TextUtils.isEmpty(strArrSplit[i11].trim())) {
            if (i11 == 2) {
                if (TextUtils.equals(strArrSplit[i11], ExifInterface.GPS_MEASUREMENT_INTERRUPTED)) {
                    this.f9815as = false;
                } else if (TextUtils.equals(strArrSplit[i11], ExifInterface.GPS_MEASUREMENT_IN_PROGRESS)) {
                    this.f9815as = true;
                }
            } else if (i11 == 6) {
                if (TextUtils.equals(strArrSplit[i11], "0")) {
                }
            }
        }
        if (this.f9814ar != null) {
            this.f9816at = false;
        }
        this.f9813aq = System.currentTimeMillis();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m10347a(String str, Location location) {
        if (location == null) {
            return;
        }
        String str2 = str + C4147b.m9579a().m9597d();
        boolean zM10457j = C4242f.m10413a().m10457j();
        C4191a c4191aM10453f = C4242f.m10413a().m10453f();
        if (c4191aM10453f != null) {
            C4170u.m9880a(new C4191a(c4191aM10453f));
        }
        C4170u.m9878a(System.currentTimeMillis());
        C4170u.m9879a(new Location(location));
        C4170u.m9881a(str2);
        C4170u.m9883b(C4153e.m9637a().m9648c());
        if (zM10457j) {
            return;
        }
        C4174y.m9903a(C4170u.m9884c(), (C4250k) null, C4170u.m9885d(), str2, C4170u.m9886e());
    }

    /* renamed from: a */
    public void m10393a(boolean z9) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (z9) {
            m10395c();
        } else {
            m10396d();
        }
    }

    /* renamed from: a */
    public static boolean m10348a(Location location, Location location2, boolean z9) {
        if (location == location2) {
            return false;
        }
        if (location == null || location2 == null) {
            return true;
        }
        float speed = location2.getSpeed();
        if (z9 && ((C4280i.f10174u == 3 || !C4277f.m10570a().m10572a(location2.getLongitude(), location2.getLatitude())) && speed < 5.0f)) {
            return true;
        }
        float fDistanceTo = location2.distanceTo(location);
        return speed > C4280i.f10082K ? fDistanceTo > C4280i.f10084M : speed > C4280i.f10081J ? fDistanceTo > C4280i.f10083L : fDistanceTo > 5.0f;
    }
}
