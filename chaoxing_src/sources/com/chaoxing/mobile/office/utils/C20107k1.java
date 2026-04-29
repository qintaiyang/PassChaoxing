package com.chaoxing.mobile.office.utils;

import android.content.Context;
import com.baidu.location.BDAbstractLocationListener;
import com.baidu.location.BDLocation;
import com.baidu.location.LocationClient;
import com.baidu.location.LocationClientOption;
import com.chaoxing.android.log.C6335d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.office.utils.k1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C20107k1 {

    /* renamed from: e */
    public static final String f73829e = "PunchLocationHelper";

    /* renamed from: f */
    public static final boolean f73830f = false;

    /* renamed from: g */
    public static volatile C20107k1 f73831g = null;

    /* renamed from: h */
    public static final int f73832h = 3;

    /* renamed from: a */
    public LocationClient f73833a;

    /* renamed from: b */
    public a f73834b;

    /* renamed from: c */
    public int f73835c = 1;

    /* renamed from: d */
    public boolean f73836d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.utils.k1$a */
    public interface a {
        /* renamed from: a */
        void mo78315a(BDLocation location);

        /* renamed from: b */
        void mo78316b(BDLocation location);

        /* renamed from: c */
        boolean mo78317c();

        /* renamed from: d */
        void mo78318d(BDLocation location, boolean closeExactLocationPermission);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.utils.k1$b */
    public class b extends BDAbstractLocationListener {
        public b() {
        }

        @Override // com.baidu.location.BDAbstractLocationListener
        public void onReceiveLocation(BDLocation location) {
            if (location != null && location.getLocType() != 167 && location.getLocType() != 67) {
                if (C20107k1.this.f73836d) {
                    C20107k1.m79356c(C20107k1.this);
                }
                if (C20107k1.this.f73834b != null) {
                    if (!C20107k1.this.f73836d) {
                        if (location.getLocType() == 62) {
                            C20107k1.this.f73834b.mo78318d(location, true);
                        } else {
                            C20107k1.this.f73834b.mo78316b(location);
                        }
                        C20107k1.this.m79363j();
                    } else if (C20107k1.this.f73835c >= 3) {
                        if (location.getLocType() == 62) {
                            C20107k1.this.f73834b.mo78318d(location, true);
                        } else {
                            C20107k1.this.f73834b.mo78316b(location);
                        }
                        C20107k1.this.m79363j();
                    }
                }
            } else if (C20107k1.this.f73834b != null) {
                C20107k1.this.f73834b.mo78315a(location);
                if (C20107k1.this.f73834b.mo78317c()) {
                    C20107k1.this.m79363j();
                }
            }
            if (C20086d1.m79259b(location)) {
                StringBuilder sb2 = new StringBuilder(256);
                sb2.append("time : ");
                sb2.append(location.getTime());
                sb2.append("\nerror code : ");
                sb2.append(location.getLocType());
                sb2.append("\naltitude : ");
                sb2.append(location.getAltitude());
                sb2.append("\nlatitude : ");
                sb2.append(location.getLatitude());
                sb2.append("\nlontitude : ");
                sb2.append(location.getLongitude());
                sb2.append("\nradius : ");
                sb2.append(location.getRadius());
                sb2.append("\ncity : ");
                sb2.append(location.getCity());
                sb2.append("\nadCode:");
                sb2.append(location.getAdCode());
                if (location.getLocType() == 61) {
                    sb2.append("\nspeed : ");
                    sb2.append(location.getSpeed());
                    sb2.append("\nsatellite : ");
                    sb2.append(location.getSatelliteNumber());
                } else if (location.getLocType() == 161) {
                    sb2.append("\naddr : ");
                    sb2.append(location.getAddrStr());
                }
                sb2.append("\nmockGnssProbility");
                sb2.append(location.getMockGnssProbability());
                C6335d.m22919d().m23008u().mo22909i("TAGLocation:", "LocationId=" + location.getLocationID() + "\nlocationInfo=" + location.toString() + "\n locationBuilder：：" + sb2.toString());
            }
        }

        @Override // com.baidu.location.BDAbstractLocationListener
        public void onConnectHotSpotMessage(String connectWifiMac, int hotSpotState) {
            super.onConnectHotSpotMessage(connectWifiMac, hotSpotState);
        }

        @Override // com.baidu.location.BDAbstractLocationListener
        public void onLocDiagnosticMessage(int locType, int diagnosticType, String diagnosticMessage) {
            super.onLocDiagnosticMessage(locType, diagnosticType, diagnosticMessage);
        }
    }

    /* renamed from: c */
    public static /* synthetic */ int m79356c(C20107k1 c20107k1) {
        int i11 = c20107k1.f73835c;
        c20107k1.f73835c = i11 + 1;
        return i11;
    }

    /* renamed from: e */
    public static C20107k1 m79358e(Context context) {
        if (f73831g == null) {
            synchronized (C20107k1.class) {
                try {
                    if (f73831g == null) {
                        f73831g = new C20107k1(context);
                    }
                } finally {
                }
            }
        }
        return f73831g;
    }

    /* renamed from: f */
    public final void m79359f() {
        LocationClientOption locationClientOption = new LocationClientOption();
        locationClientOption.setLocationMode(LocationClientOption.LocationMode.Hight_Accuracy);
        locationClientOption.setFirstLocType(LocationClientOption.FirstLocType.ACCURACY_IN_FIRST_LOC);
        locationClientOption.setCoorType("bd09ll");
        locationClientOption.setScanSpan(1000);
        locationClientOption.setIsNeedAddress(true);
        locationClientOption.setOpenGps(true);
        locationClientOption.setLocationNotify(true);
        locationClientOption.setIsNeedLocationDescribe(true);
        locationClientOption.setIsNeedLocationPoiList(true);
        locationClientOption.setIgnoreKillProcess(true);
        locationClientOption.SetIgnoreCacheException(false);
        locationClientOption.setEnableSimulateGps(false);
        locationClientOption.setIsNeedAltitude(true);
        locationClientOption.setEnableSimulateGnss(false);
        locationClientOption.setWifiCacheTimeOut(10000);
        locationClientOption.disableCache(true);
        this.f73833a.setLocOption(locationClientOption);
    }

    /* renamed from: g */
    public void m79360g(a locatedListener) {
        this.f73834b = locatedListener;
    }

    /* renamed from: h */
    public void m79361h(a locatedListener, boolean detectCheatOpen) {
        this.f73834b = locatedListener;
        this.f73836d = detectCheatOpen;
    }

    /* renamed from: i */
    public void m79362i() {
        LocationClient locationClient = this.f73833a;
        if (locationClient != null) {
            if (!locationClient.isStarted()) {
                this.f73833a.start();
            }
            if (this.f73833a.isStarted()) {
                this.f73833a.requestLocation();
            }
        }
    }

    /* renamed from: j */
    public void m79363j() {
        LocationClient locationClient = this.f73833a;
        if (locationClient != null && locationClient.isStarted()) {
            this.f73833a.stop();
        }
        m79361h(null, false);
        this.f73835c = 1;
        this.f73836d = false;
    }

    public C20107k1(Context context) {
        try {
            this.f73833a = new LocationClient(context.getApplicationContext());
            m79359f();
            this.f73833a.registerLocationListener(new b());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }
}
