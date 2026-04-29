package com.baidu.location.p139f;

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
import com.baidu.location.BDLocation;
import com.baidu.location.Jni;
import com.baidu.location.ServiceC4716f;
import com.baidu.location.indoor.C4814h;
import com.baidu.location.p135b.C4673b;
import com.baidu.location.p135b.C4675c;
import com.baidu.location.p135b.C4679e;
import com.baidu.location.p135b.C4683h;
import com.baidu.location.p135b.C4690o;
import com.baidu.location.p135b.C4696u;
import com.baidu.location.p135b.C4700y;
import com.baidu.location.p135b.C4701z;
import com.baidu.location.p143h.C4800c;
import com.baidu.location.p143h.C4803f;
import com.baidu.location.p143h.C4806i;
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
import m70.C37690b;

/* renamed from: com.baidu.location.f.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4764d {

    /* renamed from: A */
    private static int f11480A = 0;

    /* renamed from: B */
    private static int f11481B = 0;

    /* renamed from: C */
    private static int f11482C = 0;

    /* renamed from: D */
    private static long f11483D = 0;

    /* renamed from: R */
    private static String f11484R = null;

    /* renamed from: T */
    private static double f11485T = 100.0d;

    /* renamed from: W */
    private static float f11486W = -1.0f;

    /* renamed from: a */
    public static int f11487a = 0;

    /* renamed from: al */
    private static final Lock f11488al = new ReentrantLock();

    /* renamed from: b */
    public static String f11489b = "";

    /* renamed from: c */
    public static String f11490c = "";

    /* renamed from: f */
    private static C4764d f11491f = null;

    /* renamed from: j */
    private static Location f11492j = null;

    /* renamed from: k */
    private static int f11493k = -1;

    /* renamed from: u */
    private static int f11494u;

    /* renamed from: v */
    private static int f11495v;

    /* renamed from: w */
    private static int f11496w;

    /* renamed from: x */
    private static int f11497x;

    /* renamed from: y */
    private static int f11498y;

    /* renamed from: z */
    private static int f11499z;

    /* renamed from: ar */
    private BDLocation f11541ar;

    /* renamed from: av */
    private String f11545av;

    /* renamed from: g */
    private Context f11552g;

    /* renamed from: i */
    private Location f11554i;

    /* renamed from: n */
    private GpsStatus f11557n;

    /* renamed from: o */
    private c f11558o;

    /* renamed from: p */
    private boolean f11559p;

    /* renamed from: r */
    private boolean f11561r;

    /* renamed from: h */
    private LocationManager f11553h = null;

    /* renamed from: l */
    private f f11555l = null;

    /* renamed from: m */
    private h f11556m = null;

    /* renamed from: q */
    private d f11560q = null;

    /* renamed from: s */
    private GpsStatus.NmeaListener f11562s = null;

    /* renamed from: t */
    private OnNmeaMessageListener f11563t = null;

    /* renamed from: E */
    private long f11500E = 0;

    /* renamed from: F */
    private boolean f11501F = false;

    /* renamed from: G */
    private boolean f11502G = false;

    /* renamed from: H */
    private String f11503H = null;

    /* renamed from: I */
    private boolean f11504I = false;

    /* renamed from: J */
    private long f11505J = 0;

    /* renamed from: K */
    private long f11506K = 0;

    /* renamed from: L */
    private double f11507L = -1.0d;

    /* renamed from: M */
    private double f11508M = 0.0d;

    /* renamed from: N */
    private double f11509N = 0.0d;

    /* renamed from: O */
    private long f11510O = 0;

    /* renamed from: P */
    private long f11511P = 0;

    /* renamed from: Q */
    private long f11512Q = 0;

    /* renamed from: S */
    private e f11513S = null;

    /* renamed from: U */
    private long f11514U = 0;

    /* renamed from: V */
    private long f11515V = 0;

    /* renamed from: X */
    private a f11516X = null;

    /* renamed from: Y */
    private b f11517Y = null;

    /* renamed from: d */
    public ArrayList<ArrayList<Float>> f11550d = new ArrayList<>();

    /* renamed from: Z */
    private ArrayList<ArrayList<Float>> f11518Z = new ArrayList<>();

    /* renamed from: aa */
    private ArrayList<ArrayList<Float>> f11525aa = new ArrayList<>();

    /* renamed from: ab */
    private ArrayList<ArrayList<Float>> f11526ab = new ArrayList<>();

    /* renamed from: ac */
    private ArrayList<ArrayList<Float>> f11527ac = new ArrayList<>();

    /* renamed from: ad */
    private ArrayList<ArrayList<Float>> f11528ad = new ArrayList<>();

    /* renamed from: ae */
    private ArrayList<ArrayList<Float>> f11529ae = new ArrayList<>();

    /* renamed from: af */
    private ArrayList<ArrayList<Float>> f11530af = new ArrayList<>();

    /* renamed from: ag */
    private String f11531ag = null;

    /* renamed from: ah */
    private long f11532ah = 0;

    /* renamed from: ai */
    private ArrayList<Integer> f11533ai = new ArrayList<>();

    /* renamed from: aj */
    private final LinkedHashMap<String, Float> f11534aj = new LinkedHashMap<>();

    /* renamed from: ak */
    private long f11535ak = 0;

    /* renamed from: am */
    private String f11536am = null;

    /* renamed from: an */
    private String f11537an = null;

    /* renamed from: ao */
    private long f11538ao = 0;

    /* renamed from: ap */
    private long f11539ap = -1;

    /* renamed from: aq */
    private long f11540aq = -1;

    /* renamed from: as */
    private boolean f11542as = false;

    /* renamed from: at */
    private boolean f11543at = false;

    /* renamed from: au */
    private long f11544au = 0;

    /* renamed from: aw */
    private long f11546aw = 0;

    /* renamed from: ax */
    private boolean f11547ax = false;

    /* renamed from: ay */
    private boolean f11548ay = false;

    /* renamed from: az */
    private boolean f11549az = false;

    /* renamed from: aA */
    private StringBuilder f11519aA = new StringBuilder();

    /* renamed from: aB */
    private String f11520aB = "";

    /* renamed from: aC */
    private long f11521aC = -1;

    /* renamed from: aD */
    private long f11522aD = 0;

    /* renamed from: aE */
    private long f11523aE = 0;

    /* renamed from: aF */
    private boolean f11524aF = false;

    /* renamed from: e */
    public long f11551e = 0;

    @TargetApi(24)
    /* renamed from: com.baidu.location.f.d$a */
    public class a extends GnssMeasurementsEvent.Callback {

        /* renamed from: a */
        public int f11565a;

        @Override // android.location.GnssMeasurementsEvent.Callback
        public void onStatusChanged(int i11) {
            this.f11565a = i11;
        }

        @Override // android.location.GnssMeasurementsEvent.Callback
        public void onGnssMeasurementsReceived(GnssMeasurementsEvent gnssMeasurementsEvent) {
        }
    }

    @TargetApi(24)
    /* renamed from: com.baidu.location.f.d$b */
    public class b extends GnssNavigationMessage.Callback {

        /* renamed from: a */
        public int f11566a;

        private b() {
            this.f11566a = 0;
        }

        @Override // android.location.GnssNavigationMessage.Callback
        public void onGnssNavigationMessageReceived(GnssNavigationMessage gnssNavigationMessage) {
            C4701z.m13202a().m13203a(gnssNavigationMessage, C4764d.this.f11512Q != 0 ? C4764d.this.f11512Q : System.currentTimeMillis() / 1000);
        }

        @Override // android.location.GnssNavigationMessage.Callback
        public void onStatusChanged(int i11) {
            this.f11566a = i11;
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
            if (C4764d.this.f11553h == null || gnssStatus == null) {
                return;
            }
            C4764d.this.f11515V = System.currentTimeMillis();
            int satelliteCount = gnssStatus.getSatelliteCount();
            C4764d.this.f11527ac.clear();
            C4764d.this.f11528ad.clear();
            C4764d.this.f11529ae.clear();
            C4764d.this.f11530af.clear();
            int i11 = 0;
            int i12 = 0;
            int i13 = 0;
            for (int i14 = 0; i14 < satelliteCount; i14++) {
                i11++;
                ArrayList arrayList2 = new ArrayList();
                int constellationType = gnssStatus.getConstellationType(i14);
                arrayList2.add(Float.valueOf(gnssStatus.getAzimuthDegrees(i14)));
                arrayList2.add(Float.valueOf(gnssStatus.getElevationDegrees(i14)));
                arrayList2.add(Float.valueOf(gnssStatus.getCn0DbHz(i14)));
                if (gnssStatus.usedInFix(i14)) {
                    i12++;
                    arrayList2.add(fValueOf);
                    if (constellationType == 1) {
                        i13++;
                    }
                } else {
                    arrayList2.add(Float.valueOf(0.0f));
                }
                arrayList2.add(Float.valueOf(gnssStatus.getSvid(i14)));
                if (constellationType == 1) {
                    arrayList2.add(fValueOf);
                    arrayList = C4764d.this.f11527ac;
                } else {
                    if (constellationType == 5) {
                        arrayList2.add(Float.valueOf(2.0f));
                        C4764d.this.f11528ad.add(arrayList2);
                        C4764d.this.f11522aD = System.currentTimeMillis();
                    } else if (constellationType == 3) {
                        arrayList2.add(Float.valueOf(3.0f));
                        arrayList = C4764d.this.f11529ae;
                    } else if (constellationType == 6) {
                        arrayList2.add(Float.valueOf(4.0f));
                        arrayList = C4764d.this.f11530af;
                    }
                }
                arrayList.add(arrayList2);
            }
            ArrayList arrayList3 = new ArrayList();
            arrayList3.addAll(C4764d.this.f11527ac);
            arrayList3.addAll(C4764d.this.f11528ad);
            arrayList3.addAll(C4764d.this.f11529ae);
            arrayList3.addAll(C4764d.this.f11530af);
            C4764d.this.m13634b((ArrayList<ArrayList<Float>>) arrayList3);
            C4764d c4764d = C4764d.this;
            c4764d.f11518Z = c4764d.m13618a(true, false, false, false, true, -1.0f);
            C4764d c4764d2 = C4764d.this;
            C4764d.f11489b = c4764d2.m13614a((ArrayList<ArrayList<Float>>) c4764d2.f11518Z);
            C4764d c4764d3 = C4764d.this;
            c4764d3.f11525aa = c4764d3.m13618a(true, true, true, true, true, -1.0f);
            C4764d c4764d4 = C4764d.this;
            c4764d4.f11526ab = c4764d4.m13618a(true, true, true, true, false, -1.0f);
            C4764d c4764d5 = C4764d.this;
            C4764d.f11490c = c4764d5.m13614a((ArrayList<ArrayList<Float>>) c4764d5.f11526ab);
            if (C4675c.m12898a().f10666bZ == 1) {
                C4683h.m12968a().m12972a(C4764d.this.f11526ab);
            }
            C4764d.f11487a = i12;
            int unused = C4764d.f11494u = i13;
            int unused2 = C4764d.f11482C = i11;
            long unused3 = C4764d.f11483D = System.currentTimeMillis();
            C4764d c4764d6 = C4764d.this;
            int unused4 = C4764d.f11495v = c4764d6.m13617a((ArrayList<ArrayList<Float>>) c4764d6.f11529ae, true, -1.0f).size();
            C4764d c4764d7 = C4764d.this;
            int unused5 = C4764d.f11496w = c4764d7.m13617a((ArrayList<ArrayList<Float>>) c4764d7.f11530af, true, -1.0f).size();
            C4764d c4764d8 = C4764d.this;
            int unused6 = C4764d.f11497x = c4764d8.m13617a((ArrayList<ArrayList<Float>>) c4764d8.f11528ad, true, -1.0f).size();
            C4764d c4764d9 = C4764d.this;
            int unused7 = C4764d.f11498y = c4764d9.m13617a((ArrayList<ArrayList<Float>>) c4764d9.f11527ac, false, -1.0f).size();
            C4764d c4764d10 = C4764d.this;
            int unused8 = C4764d.f11499z = c4764d10.m13617a((ArrayList<ArrayList<Float>>) c4764d10.f11529ae, false, -1.0f).size();
            C4764d c4764d11 = C4764d.this;
            int unused9 = C4764d.f11480A = c4764d11.m13617a((ArrayList<ArrayList<Float>>) c4764d11.f11530af, false, -1.0f).size();
            C4764d c4764d12 = C4764d.this;
            int unused10 = C4764d.f11481B = c4764d12.m13617a((ArrayList<ArrayList<Float>>) c4764d12.f11528ad, false, -1.0f).size();
        }

        @Override // android.location.GnssStatus.Callback
        public void onStopped() {
            C4764d.this.m13653e((Location) null);
            C4764d.this.m13635b(false);
            C4764d.f11487a = 0;
            int unused = C4764d.f11494u = 0;
            int unused2 = C4764d.f11495v = 0;
            int unused3 = C4764d.f11496w = 0;
            int unused4 = C4764d.f11497x = 0;
            int unused5 = C4764d.f11498y = 0;
            int unused6 = C4764d.f11499z = 0;
            int unused7 = C4764d.f11480A = 0;
            int unused8 = C4764d.f11481B = 0;
            int unused9 = C4764d.f11482C = 0;
            int unused10 = C4764d.f11493k = -1;
            Location unused11 = C4764d.f11492j = null;
        }

        @Override // android.location.GnssStatus.Callback
        public void onStarted() {
        }

        @Override // android.location.GnssStatus.Callback
        public void onFirstFix(int i11) {
        }
    }

    /* renamed from: com.baidu.location.f.d$d */
    public class d implements GpsStatus.Listener {

        /* renamed from: b */
        private long f11570b;

        private d() {
            this.f11570b = 0L;
        }

        @Override // android.location.GpsStatus.Listener
        public void onGpsStatusChanged(int i11) {
            ArrayList arrayList;
            Float fValueOf = Float.valueOf(1.0f);
            if (C4764d.this.f11553h == null) {
                return;
            }
            int i12 = 0;
            if (i11 == 2) {
                C4764d.this.m13653e((Location) null);
                C4764d.this.m13635b(false);
                C4764d.f11487a = 0;
                int unused = C4764d.f11494u = 0;
                int unused2 = C4764d.f11495v = 0;
                int unused3 = C4764d.f11496w = 0;
                int unused4 = C4764d.f11497x = 0;
                return;
            }
            if (i11 == 4 && C4764d.this.f11502G) {
                try {
                    if (C4764d.this.f11557n == null) {
                        C4764d c4764d = C4764d.this;
                        c4764d.f11557n = c4764d.f11553h.getGpsStatus(null);
                    } else {
                        C4764d.this.f11553h.getGpsStatus(C4764d.this.f11557n);
                    }
                    C4764d.this.f11515V = System.currentTimeMillis();
                    C4764d.this.f11527ac.clear();
                    C4764d.this.f11528ad.clear();
                    C4764d.this.f11529ae.clear();
                    C4764d.this.f11530af.clear();
                    int i13 = 0;
                    for (GpsSatellite gpsSatellite : C4764d.this.f11557n.getSatellites()) {
                        ArrayList arrayList2 = new ArrayList();
                        int prn = gpsSatellite.getPrn();
                        arrayList2.add(Float.valueOf(gpsSatellite.getAzimuth()));
                        arrayList2.add(Float.valueOf(gpsSatellite.getElevation()));
                        arrayList2.add(Float.valueOf(gpsSatellite.getSnr()));
                        if (gpsSatellite.usedInFix()) {
                            i12++;
                            arrayList2.add(fValueOf);
                            if (prn >= 1 && prn <= 32) {
                                i13++;
                            }
                        } else {
                            arrayList2.add(Float.valueOf(0.0f));
                        }
                        arrayList2.add(Float.valueOf(prn));
                        if (prn >= 1 && prn <= 32) {
                            arrayList2.add(fValueOf);
                            arrayList = C4764d.this.f11527ac;
                        } else if (prn >= 201 && prn <= 261) {
                            arrayList2.add(Float.valueOf(2.0f));
                            arrayList = C4764d.this.f11528ad;
                        } else if (prn >= 65 && prn <= 96) {
                            arrayList2.add(Float.valueOf(3.0f));
                            arrayList = C4764d.this.f11529ae;
                        } else if (prn >= 301 && prn <= 336) {
                            arrayList2.add(Float.valueOf(4.0f));
                            arrayList = C4764d.this.f11530af;
                        }
                        arrayList.add(arrayList2);
                    }
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.addAll(C4764d.this.f11527ac);
                    arrayList3.addAll(C4764d.this.f11528ad);
                    arrayList3.addAll(C4764d.this.f11529ae);
                    arrayList3.addAll(C4764d.this.f11530af);
                    C4764d.this.m13634b((ArrayList<ArrayList<Float>>) arrayList3);
                    C4764d c4764d2 = C4764d.this;
                    c4764d2.f11518Z = c4764d2.m13618a(true, false, false, false, true, -1.0f);
                    C4764d c4764d3 = C4764d.this;
                    C4764d.f11489b = c4764d3.m13614a((ArrayList<ArrayList<Float>>) c4764d3.f11518Z);
                    C4764d c4764d4 = C4764d.this;
                    c4764d4.f11525aa = c4764d4.m13618a(true, true, true, true, true, -1.0f);
                    C4764d c4764d5 = C4764d.this;
                    c4764d5.f11526ab = c4764d5.m13618a(true, true, true, true, false, -1.0f);
                    C4764d c4764d6 = C4764d.this;
                    C4764d.f11490c = c4764d6.m13614a((ArrayList<ArrayList<Float>>) c4764d6.f11526ab);
                    if (C4675c.m12898a().f10666bZ == 1) {
                        C4683h.m12968a().m12972a(C4764d.this.f11526ab);
                    }
                    if (i13 > 0) {
                        int unused5 = C4764d.f11494u = i13;
                    }
                    if (i12 > 0 || System.currentTimeMillis() - this.f11570b > 100) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        this.f11570b = jCurrentTimeMillis;
                        C4764d.f11487a = i12;
                    }
                    long unused6 = C4764d.f11483D = System.currentTimeMillis();
                } catch (Exception unused7) {
                }
            }
        }
    }

    @NBSInstrumented
    /* renamed from: com.baidu.location.f.d$e */
    public static class e extends Handler {

        /* renamed from: a */
        WeakReference<C4764d> f11571a;

        /* renamed from: b */
        C4764d f11572b;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public e(C4764d c4764d) {
            this.f11571a = new WeakReference<>(c4764d);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int iM12971a;
            Location location;
            String str;
            NBSRunnableInstrumentation.preRunMethod(this);
            if (!ServiceC4716f.isServing) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            C4764d c4764d = this.f11571a.get();
            this.f11572b = c4764d;
            if (c4764d == null) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            int i11 = message.what;
            if (i11 != 1) {
                if (i11 != 3) {
                    if (i11 != 4) {
                        if (i11 == 5) {
                            c4764d.m13626a((String) message.obj);
                        }
                    } else {
                        location = (Location) message.obj;
                        str = "&og=2";
                    }
                } else {
                    location = (Location) message.obj;
                    str = "&og=1";
                }
                c4764d.m13628a(str, location);
            } else {
                Location location2 = (Location) message.obj;
                if (C4675c.m12898a().f10666bZ == 1) {
                    iM12971a = C4683h.m12968a().m12971a(location2);
                } else {
                    iM12971a = -1;
                }
                this.f11572b.m13619a(location2, iM12971a);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: com.baidu.location.f.d$f */
    public class f implements LocationListener {
        private f() {
        }

        @Override // android.location.LocationListener
        public void onStatusChanged(String str, int i11, Bundle bundle) {
            if (i11 == 0) {
                C4764d.this.m13653e((Location) null);
                C4764d.this.m13635b(false);
            } else if (i11 != 1) {
                if (i11 != 2) {
                    return;
                }
                C4764d.this.f11501F = false;
            } else {
                C4764d.this.f11500E = System.currentTimeMillis();
                C4764d.this.f11501F = true;
                C4764d.this.m13635b(false);
            }
        }

        @Override // android.location.LocationListener
        public void onLocationChanged(Location location) {
            if (location == null && C4806i.f11886f == 4) {
                return;
            }
            if (C4806i.m13907l()) {
                C4762c.m13598a().m13600a(location);
                return;
            }
            if (!C4806i.m13878a(location) && Math.abs(location.getLatitude()) <= 360.0d && Math.abs(location.getLongitude()) <= 360.0d) {
                C4764d.this.f11512Q = location.getTime() / 1000;
                C4764d.this.f11539ap = System.currentTimeMillis();
                if (C4764d.this.f11511P != 0) {
                    C4764d.this.f11510O = System.currentTimeMillis() - C4764d.this.f11511P;
                }
                C4764d.this.f11511P = System.currentTimeMillis();
                int i11 = C4764d.f11487a;
                if (i11 == 0) {
                    try {
                        i11 = location.getExtras().getInt("satellites");
                    } catch (Exception unused) {
                    }
                }
                if (i11 == 0 || C4690o.m13074c().m13103k()) {
                    System.currentTimeMillis();
                    long unused2 = C4764d.this.f11515V;
                }
                C4764d.this.m13635b(true);
                C4764d.this.m13653e(location);
                C4764d.this.f11501F = false;
            }
        }

        @Override // android.location.LocationListener
        public void onProviderDisabled(String str) {
            C4764d.this.m13653e((Location) null);
            C4764d.this.m13635b(false);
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
        public void onNmeaReceived(long j11, String str) {
            if (C4764d.this.f11513S != null) {
                C4764d.this.f11513S.sendMessage(C4764d.this.f11513S.obtainMessage(5, str));
            }
        }
    }

    /* renamed from: com.baidu.location.f.d$h */
    public class h implements LocationListener {

        /* renamed from: b */
        private long f11576b;

        private h() {
            this.f11576b = 0L;
        }

        @Override // android.location.LocationListener
        public void onLocationChanged(Location location) {
            if (!(C4764d.this.f11502G && C4806i.f11886f == 4) && location != null && TextUtils.equals(location.getProvider(), "gps") && System.currentTimeMillis() - this.f11576b >= 10000 && Math.abs(location.getLatitude()) <= 360.0d && Math.abs(location.getLongitude()) <= 360.0d && C4700y.m13189a(location, false)) {
                this.f11576b = System.currentTimeMillis();
                if (C4764d.this.f11513S != null) {
                    C4764d.this.f11551e = System.currentTimeMillis();
                    C4764d.this.f11513S.sendMessage(C4764d.this.f11513S.obtainMessage(4, location));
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
        public void onStatusChanged(String str, int i11, Bundle bundle) {
        }
    }

    /* renamed from: n */
    public synchronized String m13686n() {
        String str;
        str = "-2";
        try {
            if (Math.abs(System.currentTimeMillis() - this.f11532ah) < 3000) {
                String str2 = this.f11531ag;
                str = str2 == null ? "0" : str2;
            } else {
                str = "-1";
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        return "&gnsf=" + str;
    }

    /* renamed from: f */
    private int m13655f(Location location) {
        if (location == null) {
            return 0;
        }
        if (location.isFromMockProvider()) {
            return 100;
        }
        if (Math.abs(this.f11539ap - this.f11540aq) >= 3000) {
            this.f11540aq = -1L;
            this.f11543at = false;
            this.f11542as = false;
            this.f11541ar = null;
        } else if (this.f11541ar == null) {
            if (!this.f11542as) {
                return 200;
            }
            if (this.f11543at) {
                return 300;
            }
        } else if (!this.f11543at && this.f11542as) {
            return 400;
        }
        if (this.f11539ap > 0) {
            if (this.f11540aq == -1) {
                return 500;
            }
        }
        return 0;
    }

    /* renamed from: m */
    public static String m13671m() {
        long jCurrentTimeMillis = System.currentTimeMillis() - f11483D;
        if (jCurrentTimeMillis < 0 || jCurrentTimeMillis >= 3000) {
            return null;
        }
        return String.format(Locale.US, "&gsvn=%d&gsfn=%d", Integer.valueOf(f11482C), Integer.valueOf(f11487a));
    }

    /* renamed from: h */
    public Location m13681h() {
        if (this.f11554i != null && Math.abs(System.currentTimeMillis() - this.f11554i.getTime()) <= 60000) {
            return this.f11554i;
        }
        return null;
    }

    /* renamed from: i */
    public BDLocation m13682i() {
        if (this.f11541ar != null && Math.abs(System.currentTimeMillis() - this.f11540aq) <= 3000) {
            return this.f11541ar;
        }
        return null;
    }

    /* renamed from: l */
    public boolean m13685l() {
        return this.f11524aF;
    }

    private C4764d() throws ClassNotFoundException {
        this.f11559p = false;
        this.f11561r = false;
        this.f11545av = null;
        if (Build.VERSION.SDK_INT >= 24) {
            try {
                Class.forName("android.location.GnssStatus");
                this.f11559p = true;
            } catch (ClassNotFoundException unused) {
                this.f11559p = false;
            }
        }
        if (Build.VERSION.SDK_INT >= 28) {
            try {
                this.f11545av = Build.MANUFACTURER;
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
        this.f11561r = false;
    }

    /* renamed from: b */
    public static String m13632b(Location location) {
        String strM13613a = m13613a(location);
        if (strM13613a == null) {
            return strM13613a;
        }
        return strM13613a + "&g_tp=0";
    }

    /* renamed from: g */
    public String m13680g() {
        boolean z11;
        StringBuilder sb2;
        String str;
        if (this.f11554i == null) {
            return null;
        }
        String str2 = "{\"result\":{\"time\":\"" + C4806i.m13869a() + "\",\"error\":\"61\"},\"content\":{\"point\":{\"x\":\"%f\",\"y\":\"%f\"},\"radius\":\"%d\",\"d\":\"%f\",\"s\":\"%f\",\"n\":\"%d\"";
        int accuracy = (int) (this.f11554i.hasAccuracy() ? this.f11554i.getAccuracy() : 10.0f);
        float speed = (float) (this.f11554i.getSpeed() * 3.6d);
        if (!this.f11554i.hasSpeed()) {
            speed = -1.0f;
        }
        double[] dArrCoorEncrypt = new double[2];
        if (C4803f.m13851a().m13853a(this.f11554i.getLongitude(), this.f11554i.getLatitude())) {
            dArrCoorEncrypt = Jni.coorEncrypt(this.f11554i.getLongitude(), this.f11554i.getLatitude(), BDLocation.BDLOCATION_WGS84_TO_GCJ02);
            if (dArrCoorEncrypt[0] <= 0.0d && dArrCoorEncrypt[1] <= 0.0d) {
                dArrCoorEncrypt[0] = this.f11554i.getLongitude();
                dArrCoorEncrypt[1] = this.f11554i.getLatitude();
            }
            z11 = true;
        } else {
            dArrCoorEncrypt[0] = this.f11554i.getLongitude();
            double latitude = this.f11554i.getLatitude();
            dArrCoorEncrypt[1] = latitude;
            if (dArrCoorEncrypt[0] <= 0.0d && latitude <= 0.0d) {
                dArrCoorEncrypt[0] = this.f11554i.getLongitude();
                dArrCoorEncrypt[1] = this.f11554i.getLatitude();
            }
            z11 = false;
        }
        Locale locale = Locale.CHINA;
        String str3 = String.format(locale, str2, Double.valueOf(dArrCoorEncrypt[0]), Double.valueOf(dArrCoorEncrypt[1]), Integer.valueOf(accuracy), Float.valueOf(this.f11554i.getBearing()), Float.valueOf(speed), Integer.valueOf(f11487a));
        if (!z11) {
            str3 = str3 + ",\"in_cn\":\"0\"";
        }
        if (!C4806i.f11892l) {
            str3 = str3 + String.format(locale, ",\"is_mock\":%d", Integer.valueOf(m13655f(this.f11554i)));
        }
        if (this.f11554i.hasAltitude()) {
            sb2 = new StringBuilder();
            sb2.append(str3);
            str = String.format(locale, ",\"h\":%.2f}}", Double.valueOf(this.f11554i.getAltitude()));
        } else {
            sb2 = new StringBuilder();
            sb2.append(str3);
            str = "}}";
        }
        sb2.append(str);
        return sb2.toString();
    }

    /* renamed from: j */
    public boolean m13683j() {
        try {
            System.currentTimeMillis();
            if (f11487a == 0) {
                try {
                    this.f11554i.getExtras().getInt("satellites");
                } catch (Exception unused) {
                }
            }
            Location location = this.f11554i;
            if (location != null && location.getLatitude() != 0.0d) {
                if (this.f11554i.getLongitude() != 0.0d) {
                    return true;
                }
            }
            return false;
        } catch (Exception unused2) {
            Location location2 = this.f11554i;
            return (location2 == null || location2.getLatitude() == 0.0d || this.f11554i.getLongitude() == 0.0d) ? false : true;
        }
    }

    /* renamed from: k */
    public boolean m13684k() {
        if (!m13683j() || C4806i.m13907l() || System.currentTimeMillis() - this.f11505J > 10000) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!this.f11501F || jCurrentTimeMillis - this.f11500E >= 3000) {
            return this.f11504I;
        }
        return true;
    }

    /* renamed from: c */
    public static String m13642c(Location location) {
        String strM13613a = m13613a(location);
        if (strM13613a == null) {
            return strM13613a;
        }
        return strM13613a + f11484R;
    }

    /* renamed from: a */
    public static synchronized C4764d m13612a() {
        try {
            if (f11491f == null) {
                f11491f = new C4764d();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f11491f;
    }

    /* renamed from: b */
    public synchronized void m13675b() {
        if (ServiceC4716f.isServing) {
            Context serviceContext = ServiceC4716f.getServiceContext();
            this.f11552g = serviceContext;
            try {
                this.f11553h = (LocationManager) serviceContext.getSystemService("location");
            } catch (Exception unused) {
            }
            this.f11513S = new e(this);
        }
    }

    /* renamed from: e */
    public synchronized void m13678e() {
        e eVar;
        m13677d();
        if (this.f11553h == null) {
            return;
        }
        try {
            eVar = this.f11513S;
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        if (eVar == null) {
            this.f11553h = null;
            if (C4675c.m12898a().f10666bZ == 1) {
                C4683h.m12968a().m12974c();
            }
            return;
        } else {
            eVar.removeCallbacksAndMessages(null);
            this.f11553h = null;
            if (C4675c.m12898a().f10666bZ == 1 && C4683h.m12968a().m12973b()) {
                C4683h.m12968a().m12974c();
            }
            return;
        }
    }

    /* renamed from: f */
    public String m13679f() {
        Location location;
        if (!m13684k() || (location = this.f11554i) == null) {
            return null;
        }
        return String.format("%s&idgps_tp=%s", m13613a(location).replaceAll("ll", "idll").replaceAll("&d=", "&idd=").replaceAll("&s", "&ids="), this.f11554i.getProvider());
    }

    /* renamed from: a */
    public static String m13613a(Location location) {
        StringBuilder sb2;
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
        String str = f11486W < -0.01f ? String.format(Locale.CHINA, "&ll=%.5f|%.5f&s=%.1f&d=%.1f&ll_r=%d&ll_n=%d&ll_h=%.2f&ll_t=%d&ll_sn=%d|%d|%d|%d|%d&ll_asn=%d|%d|%d|%d|%d&ll_snr=%.1f", Double.valueOf(location.getLongitude()), Double.valueOf(location.getLatitude()), Float.valueOf(speed), Float.valueOf(bearing), Integer.valueOf(accuracy), Integer.valueOf(f11487a), Double.valueOf(altitude), Long.valueOf(location.getTime() / 1000), Integer.valueOf(f11487a), Integer.valueOf(f11494u), Integer.valueOf(f11495v), Integer.valueOf(f11496w), Integer.valueOf(f11497x), Integer.valueOf(f11482C), Integer.valueOf(f11498y), Integer.valueOf(f11499z), Integer.valueOf(f11480A), Integer.valueOf(f11481B), Double.valueOf(f11485T)) : String.format(Locale.CHINA, "&ll=%.5f|%.5f&s=%.1f&d=%.1f&ll_r=%d&ll_n=%d&ll_h=%.2f&ll_t=%d&ll_sn=%d|%d|%d|%d|%d&ll_asn=%d|%d|%d|%d|%d&ll_snr=%.1f&ll_bp=%.2f", Double.valueOf(location.getLongitude()), Double.valueOf(location.getLatitude()), Float.valueOf(speed), Float.valueOf(bearing), Integer.valueOf(accuracy), Integer.valueOf(f11487a), Double.valueOf(altitude), Long.valueOf(location.getTime() / 1000), Integer.valueOf(f11487a), Integer.valueOf(f11494u), Integer.valueOf(f11495v), Integer.valueOf(f11496w), Integer.valueOf(f11497x), Integer.valueOf(f11482C), Integer.valueOf(f11498y), Integer.valueOf(f11499z), Integer.valueOf(f11480A), Integer.valueOf(f11481B), Double.valueOf(f11485T), Float.valueOf(f11486W));
        try {
            if (f11493k != 2 || f11492j == null) {
                sb2 = new StringBuilder();
                sb2.append(str);
                sb2.append("&ll_fake=");
                sb2.append(f11493k);
            } else {
                sb2 = new StringBuilder();
                sb2.append(str);
                sb2.append(String.format(Locale.CHINA, "&ll_fake=%d|%.5f|%.5f|%d", Integer.valueOf(f11493k), Double.valueOf(f11492j.getLongitude()), Double.valueOf(f11492j.getLatitude()), Long.valueOf(f11492j.getTime() / 1000)));
            }
            return sb2.toString();
        } catch (Exception e11) {
            e11.printStackTrace();
            return str;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m13634b(ArrayList<ArrayList<Float>> arrayList) {
        String string;
        if (arrayList == null || arrayList.size() <= 0) {
            string = null;
        } else {
            StringBuilder sb2 = new StringBuilder(100);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll(this.f11527ac);
            sb2.append(C4800c.m13842g(arrayList2));
            sb2.append("|");
            sb2.append(C4800c.m13841f(arrayList2));
            sb2.append("|");
            sb2.append(C4800c.m13836a(arrayList2));
            sb2.append("|");
            sb2.append(C4800c.m13843h(arrayList2));
            sb2.append("|");
            sb2.append(C4800c.m13837b(arrayList2));
            sb2.append("|");
            sb2.append(C4800c.m13838c(arrayList2));
            sb2.append("|");
            sb2.append(C4800c.m13840e(arrayList2));
            sb2.append("|");
            sb2.append(C4800c.m13839d(arrayList2));
            string = sb2.toString();
        }
        this.f11531ag = string;
        this.f11532ah = System.currentTimeMillis();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m13653e(Location location) {
        if (this.f11513S == null || System.currentTimeMillis() - this.f11546aw <= 3000) {
            return;
        }
        this.f11513S.sendMessage(this.f11513S.obtainMessage(1, location));
    }

    /* renamed from: c */
    public void m13676c() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (this.f11502G) {
            return;
        }
        try {
            if (!this.f11559p) {
                d dVar = new d();
                this.f11560q = dVar;
                this.f11553h.addGpsStatusListener(dVar);
            } else if (C4806i.m13866a(this.f11552g, "android.permission.ACCESS_FINE_LOCATION") == 1) {
                c cVar = new c();
                this.f11558o = cVar;
                this.f11553h.registerGnssStatusCallback(cVar);
            }
            h hVar = new h();
            this.f11556m = hVar;
            this.f11553h.requestLocationUpdates("passive", C37690b.f138801s, 0.0f, hVar);
        } catch (Exception unused) {
        }
        try {
            this.f11555l = new f();
            try {
                if (C4806i.m13866a(this.f11552g, "android.permission.ACCESS_LOCATION_EXTRA_COMMANDS") == 1) {
                    this.f11553h.sendExtraCommand("gps", "force_xtra_injection", new Bundle());
                }
            } catch (Exception unused2) {
            }
            if (C4806i.m13866a(this.f11552g, "android.permission.ACCESS_FINE_LOCATION") == 1) {
                this.f11553h.requestLocationUpdates("gps", 1000L, 0.0f, this.f11555l);
                this.f11524aF = true;
            }
            if (this.f11559p && this.f11517Y == null && C4806i.f11828aC == 1 && new Random().nextDouble() < C4806i.f11827aB) {
                this.f11517Y = new b();
            }
            b bVar = this.f11517Y;
            if (bVar != null) {
                this.f11553h.registerGnssNavigationMessageCallback(bVar);
            }
            this.f11514U = System.currentTimeMillis();
            if (!C4806i.f11892l && C4806i.f11849aX == 1) {
                if (Build.VERSION.SDK_INT >= 24) {
                    OnNmeaMessageListener onNmeaMessageListener = new OnNmeaMessageListener() { // from class: com.baidu.location.f.d.1
                        @Override // android.location.OnNmeaMessageListener
                        public void onNmeaMessage(String str, long j11) {
                            if (C4764d.this.f11513S != null) {
                                C4764d.this.f11513S.sendMessage(C4764d.this.f11513S.obtainMessage(5, str));
                            }
                        }
                    };
                    this.f11563t = onNmeaMessageListener;
                    this.f11553h.addNmeaListener(onNmeaMessageListener);
                } else {
                    this.f11562s = new g();
                    Class.forName("android.location.LocationManager").getMethod("addNmeaListener", GpsStatus.NmeaListener.class).invoke(this.f11553h, this.f11562s);
                }
            }
            this.f11502G = true;
        } catch (Exception unused3) {
        }
    }

    /* renamed from: d */
    public void m13677d() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        c cVar;
        if (this.f11502G) {
            LocationManager locationManager = this.f11553h;
            if (locationManager != null) {
                try {
                    d dVar = this.f11560q;
                    if (dVar != null) {
                        locationManager.removeGpsStatusListener(dVar);
                        this.f11560q = null;
                    }
                    if (this.f11559p && (cVar = this.f11558o) != null) {
                        this.f11553h.unregisterGnssStatusCallback(cVar);
                        this.f11558o = null;
                    }
                    h hVar = this.f11556m;
                    if (hVar != null) {
                        this.f11553h.removeUpdates(hVar);
                        this.f11556m = null;
                    }
                } catch (Exception unused) {
                }
                try {
                    f fVar = this.f11555l;
                    if (fVar != null) {
                        this.f11553h.removeUpdates(fVar);
                        this.f11524aF = false;
                    }
                    OnNmeaMessageListener onNmeaMessageListener = this.f11563t;
                    if (onNmeaMessageListener != null) {
                        this.f11553h.removeNmeaListener(onNmeaMessageListener);
                    }
                    if (this.f11562s != null) {
                        Class.forName("android.location.LocationManager").getMethod("removeNmeaListener", GpsStatus.NmeaListener.class).invoke(this.f11553h, this.f11562s);
                    }
                    b bVar = this.f11517Y;
                    if (bVar != null) {
                        this.f11553h.unregisterGnssNavigationMessageCallback(bVar);
                    }
                    m13672a(0);
                } catch (Exception unused2) {
                }
            }
            C4806i.f11884d = 0;
            C4806i.f11901u = 0;
            this.f11555l = null;
            this.f11502G = false;
            m13635b(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public String m13614a(ArrayList<ArrayList<Float>> arrayList) {
        StringBuilder sb2 = new StringBuilder();
        if (arrayList.size() == 0) {
            return sb2.toString();
        }
        Iterator<ArrayList<Float>> it = arrayList.iterator();
        boolean z11 = true;
        while (it.hasNext()) {
            ArrayList<Float> next = it.next();
            if (next.size() == 6) {
                if (z11) {
                    z11 = false;
                } else {
                    sb2.append("|");
                }
                sb2.append(String.format("%.1f;", next.get(0)));
                sb2.append(String.format("%.1f;", next.get(1)));
                sb2.append(String.format("%.1f;", next.get(2)));
                sb2.append(String.format("%.0f;", next.get(3)));
                sb2.append(String.format("%.0f;", next.get(4)));
                sb2.append(String.format("%.0f", next.get(5)));
            }
        }
        return sb2.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m13635b(boolean z11) {
        this.f11504I = z11;
        f11486W = -1.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public ArrayList<ArrayList<Float>> m13617a(ArrayList<ArrayList<Float>> arrayList, boolean z11, float f11) {
        ArrayList<ArrayList<Float>> arrayList2 = new ArrayList<>();
        if (arrayList.size() <= 40 && arrayList.size() != 0) {
            Iterator<ArrayList<Float>> it = arrayList.iterator();
            while (it.hasNext()) {
                ArrayList<Float> next = it.next();
                if (next.size() == 6) {
                    float fFloatValue = next.get(3).floatValue();
                    float fFloatValue2 = next.get(2).floatValue();
                    if (!z11 || fFloatValue >= 1.0f) {
                        if (f11 <= 0.0f || fFloatValue2 >= f11) {
                            arrayList2.add(next);
                        }
                    }
                }
            }
        }
        return arrayList2;
    }

    /* renamed from: b */
    private boolean m13638b(String str) {
        int i11;
        if (str.indexOf("*") != -1 && str.indexOf("$") != -1 && str.indexOf("$") <= str.indexOf("*") && str.length() >= str.indexOf("*")) {
            byte[] bytes = str.substring(0, str.indexOf("*")).getBytes();
            int i12 = bytes[1];
            for (int i13 = 2; i13 < bytes.length; i13++) {
                i12 ^= bytes[i13];
            }
            String str2 = String.format("%02x", Integer.valueOf(i12));
            int iIndexOf = str.indexOf("*");
            if (iIndexOf != -1 && str.length() >= (i11 = iIndexOf + 3) && str2.equalsIgnoreCase(str.substring(iIndexOf + 1, i11))) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public ArrayList<ArrayList<Float>> m13618a(boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, float f11) {
        ArrayList<ArrayList<Float>> arrayList = new ArrayList<>();
        if (z11) {
            arrayList.addAll(m13617a(this.f11527ac, z15, f11));
        }
        if (z12) {
            arrayList.addAll(m13617a(this.f11528ad, z15, f11));
        }
        if (z13) {
            arrayList.addAll(m13617a(this.f11529ae, z15, f11));
        }
        if (z14) {
            arrayList.addAll(m13617a(this.f11530af, z15, f11));
        }
        return arrayList;
    }

    /* renamed from: a */
    public void m13672a(int i11) {
        a aVar;
        LocationManager locationManager;
        if (i11 != 0) {
            if (i11 == 2) {
                this.f11549az = false;
            } else if (i11 == 1) {
            }
            if (!this.f11548ay || this.f11549az || !this.f11559p || (aVar = this.f11516X) == null || (locationManager = this.f11553h) == null) {
                return;
            }
            try {
                locationManager.unregisterGnssMeasurementsCallback(aVar);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            this.f11516X = null;
            this.f11547ax = false;
            return;
        }
        this.f11549az = false;
        this.f11548ay = false;
        if (this.f11548ay) {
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
    public void m13619a(Location location, int i11) {
        if (location == null) {
            this.f11554i = null;
            return;
        }
        if (f11487a == 0) {
            try {
                location.getExtras().getInt("satellites");
            } catch (Exception unused) {
            }
        }
        if (this.f11561r && C4806i.m13876a(location.getSpeed(), 0.0f) && !C4806i.m13875a(this.f11508M, 0.0d) && System.currentTimeMillis() - this.f11509N < 2000.0d) {
            location.setSpeed((float) this.f11508M);
        }
        Location location2 = new Location(location);
        this.f11505J = System.currentTimeMillis();
        this.f11554i = location;
        int i12 = f11487a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f11554i.setTime(jCurrentTimeMillis);
        float speed = (float) (this.f11554i.getSpeed() * 3.6d);
        if (!this.f11554i.hasSpeed()) {
            speed = -1.0f;
        }
        if (i12 == 0) {
            try {
                i12 = this.f11554i.getExtras().getInt("satellites");
            } catch (Exception unused2) {
            }
        }
        this.f11503H = String.format(Locale.CHINA, "&ll=%.5f|%.5f&s=%.1f&d=%.1f&ll_n=%d&ll_t=%d", Double.valueOf(this.f11554i.getLongitude()), Double.valueOf(this.f11554i.getLatitude()), Float.valueOf(speed), Float.valueOf(this.f11554i.getBearing()), Integer.valueOf(i12), Long.valueOf(jCurrentTimeMillis));
        if (this.f11554i != null) {
            if (C4814h.m14010a().m14070e()) {
                C4814h.m14010a().m14065a(this.f11554i, this.f11518Z);
            }
            BDLocation bDLocation = new BDLocation(m13680g());
            C4679e.m12918a().m12927a(bDLocation, "gcj02", this.f11554i);
            Bundle extras = location.getExtras();
            if (extras == null) {
                extras = new Bundle();
            }
            extras.putInt("sat_num", i12);
            if (Math.abs(System.currentTimeMillis() - this.f11522aD) >= 3000) {
                extras.putBoolean("is_support_beidou", false);
            } else {
                extras.putBoolean("is_support_beidou", true);
            }
            bDLocation.setExtrainfo(extras);
            if (!C4814h.m14010a().m14071f()) {
                if (C4814h.m14010a().m14071f()) {
                    m13673a(bDLocation);
                } else {
                    m13673a(bDLocation);
                }
            }
            if (f11487a > 2 && C4700y.m13189a(this.f11554i, true) && "gps".equals(this.f11554i.getProvider())) {
                boolean zM13738j = C4768f.m13694a().m13738j();
                C4717a c4717aM13734f = C4768f.m13694a().m13734f();
                if (c4717aM13734f != null) {
                    C4696u.m13161a(new C4717a(c4717aM13734f));
                }
                C4696u.m13159a(System.currentTimeMillis());
                C4696u.m13160a(new Location(this.f11554i));
                C4696u.m13162a(C4673b.m12860a().m12878d());
                C4696u.m13164b(C4679e.m12918a().m12929c());
                if (!zM13738j) {
                    C4701z.m13202a().m13205b();
                }
            }
        }
        if ("gps".equals(location2.getProvider())) {
            C4701z.m13202a().m13204a(location2, f11487a);
        }
    }

    /* renamed from: a */
    public void m13673a(BDLocation bDLocation) {
        if (C4806i.f11892l || m13655f(this.f11554i) <= 0) {
            C4673b.m12860a().m12879d(bDLocation);
        } else {
            C4673b.m12860a().m12875c(bDLocation);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m13626a(String str) {
        if (TextUtils.isEmpty(str) || !m13638b(str)) {
            return;
        }
        if (str.startsWith("$GPGGA,")) {
            m13627a(str, 2, 4, 6);
        } else if (str.startsWith("$GPRMC,")) {
            m13627a(str, 3, 5, 2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00f2  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m13627a(String str, int i11, int i12, int i13) {
        if (TextUtils.isEmpty(str) || !m13638b(str)) {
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
        if (TextUtils.isEmpty(strArrSplit[i11].trim()) || strArrSplit[i11].trim().length() <= 2) {
            this.f11541ar = null;
        } else {
            try {
                double dDoubleValue = Double.valueOf(strArrSplit[i11].substring(0, 2)).doubleValue() + (Double.valueOf(strArrSplit[i11].substring(2)).doubleValue() / 60.0d);
                if (this.f11541ar == null) {
                    this.f11541ar = new BDLocation();
                }
                this.f11541ar.setLatitude(dDoubleValue);
            } catch (NumberFormatException unused) {
                this.f11543at = true;
            }
        }
        if (this.f11541ar == null || TextUtils.isEmpty(strArrSplit[i12].trim()) || strArrSplit[i12].trim().length() <= 3) {
            this.f11541ar = null;
        } else {
            try {
                this.f11541ar.setLongitude(Double.valueOf(strArrSplit[i12].substring(0, 3)).doubleValue() + (Double.valueOf(strArrSplit[i12].substring(3)).doubleValue() / 60.0d));
            } catch (NumberFormatException unused2) {
                this.f11543at = true;
            }
        }
        if (!TextUtils.isEmpty(strArrSplit[i13].trim())) {
            if (i13 == 2) {
                if (TextUtils.equals(strArrSplit[i13], ExifInterface.GPS_MEASUREMENT_INTERRUPTED)) {
                    this.f11542as = false;
                } else if (TextUtils.equals(strArrSplit[i13], ExifInterface.GPS_MEASUREMENT_IN_PROGRESS)) {
                    this.f11542as = true;
                }
            } else if (i13 == 6) {
                if (TextUtils.equals(strArrSplit[i13], "0")) {
                }
            }
        }
        if (this.f11541ar != null) {
            this.f11543at = false;
        }
        this.f11540aq = System.currentTimeMillis();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m13628a(String str, Location location) {
        if (location == null) {
            return;
        }
        String str2 = str + C4673b.m12860a().m12878d();
        boolean zM13738j = C4768f.m13694a().m13738j();
        C4717a c4717aM13734f = C4768f.m13694a().m13734f();
        if (c4717aM13734f != null) {
            C4696u.m13161a(new C4717a(c4717aM13734f));
        }
        C4696u.m13159a(System.currentTimeMillis());
        C4696u.m13160a(new Location(location));
        C4696u.m13162a(str2);
        C4696u.m13164b(C4679e.m12918a().m12929c());
        if (zM13738j) {
            return;
        }
        C4700y.m13184a(C4696u.m13165c(), (C4776k) null, C4696u.m13166d(), str2, C4696u.m13167e());
    }

    /* renamed from: a */
    public void m13674a(boolean z11) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (z11) {
            m13676c();
        } else {
            m13677d();
        }
    }

    /* renamed from: a */
    public static boolean m13629a(Location location, Location location2, boolean z11) {
        if (location == location2) {
            return false;
        }
        if (location == null || location2 == null) {
            return true;
        }
        float speed = location2.getSpeed();
        if (z11 && ((C4806i.f11901u == 3 || !C4803f.m13851a().m13853a(location2.getLongitude(), location2.getLatitude())) && speed < 5.0f)) {
            return true;
        }
        float fDistanceTo = location2.distanceTo(location);
        return speed > C4806i.f11809K ? fDistanceTo > C4806i.f11811M : speed > C4806i.f11808J ? fDistanceTo > C4806i.f11810L : fDistanceTo > 5.0f;
    }
}
