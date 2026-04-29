package com.chaoxing.mobile.sign.util;

import android.annotation.SuppressLint;
import android.content.Context;
import android.provider.Settings;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.GenericLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.baidu.location.BDAbstractLocationListener;
import com.baidu.location.BDLocation;
import com.baidu.location.LocationClient;
import com.baidu.location.LocationClientOption;
import com.baidu.mapapi.model.LatLng;
import com.chaoxing.android.log.AbstractC6346o;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.util.C22775j0;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class LocationUtils {

    /* renamed from: f */
    public static final boolean f81327f = true;

    /* renamed from: g */
    public static final String f81328g = "LocationUtils";

    /* renamed from: h */
    public static final String f81329h = "sp_my_location_data";

    /* renamed from: i */
    public static LocationUtils f81330i;

    /* renamed from: a */
    public BDLocation f81331a = null;

    /* renamed from: b */
    public Context f81332b;

    /* renamed from: c */
    public LocationClient f81333c;

    /* renamed from: d */
    public C22024b f81334d;

    /* renamed from: e */
    public InterfaceC22023a f81335e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.sign.util.LocationUtils$a */
    public interface InterfaceC22023a {
        /* renamed from: a */
        void mo37166a(BDLocation location);

        /* renamed from: b */
        void mo37167b(BDLocation location);

        /* renamed from: c */
        boolean mo37168c();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.sign.util.LocationUtils$b */
    public class C22024b extends BDAbstractLocationListener {
        public C22024b() {
        }

        @Override // com.baidu.location.BDAbstractLocationListener
        public void onReceiveLocation(BDLocation location) {
            if (location != null && location.getLocType() != 167 && location.getLocType() != 67) {
                C22775j0.m91371j(LocationUtils.this.f81332b, LocationUtils.f81329h, C41243d.m166798a().m107913D(new LatLng(location.getLatitude(), location.getLongitude())));
                if (LocationUtils.this.f81335e != null) {
                    LocationUtils.this.f81335e.mo37167b(location);
                }
                LocationUtils.this.f81331a = location;
                if (LocationUtils.this.f81335e != null && LocationUtils.this.f81335e.mo37168c()) {
                    LocationUtils.this.m87857m();
                }
            } else if (LocationUtils.this.f81335e != null) {
                LocationUtils.this.f81335e.mo37166a(location);
            }
            StringBuffer stringBuffer = new StringBuffer(256);
            stringBuffer.append("time : ");
            stringBuffer.append(location.getTime());
            stringBuffer.append("\nerror code : ");
            stringBuffer.append(location.getLocType());
            stringBuffer.append("\naltitude : ");
            stringBuffer.append(location.getAltitude());
            stringBuffer.append("\nlatitude : ");
            stringBuffer.append(location.getLatitude());
            stringBuffer.append("\nlontitude : ");
            stringBuffer.append(location.getLongitude());
            stringBuffer.append("\nradius : ");
            stringBuffer.append(location.getRadius());
            stringBuffer.append("\ncity : ");
            stringBuffer.append(location.getCity());
            if (location.getLocType() == 61) {
                stringBuffer.append("\nspeed : ");
                stringBuffer.append(location.getSpeed());
                stringBuffer.append("\nsatellite : ");
                stringBuffer.append(location.getSatelliteNumber());
            } else if (location.getLocType() == 161) {
                stringBuffer.append("\naddr : ");
                stringBuffer.append(location.getAddrStr());
            }
            C6335d.m22919d().m23008u().mo22909i("TAGLocation:", "LocationId=" + location.getLocationID() + "\nlocationInfo=" + location.toString() + "\n locationBuilder：：" + stringBuffer.toString());
            AbstractC6346o abstractC6346oM22919d = C6335d.m22919d();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("");
            sb2.append((Object) stringBuffer);
            abstractC6346oM22919d.mo22905d(LocationUtils.f81328g, sb2.toString());
        }
    }

    /* renamed from: j */
    public boolean m87854j() {
        try {
            return Settings.Secure.getInt(this.f81332b.getContentResolver(), "location_mode") != 0;
        } catch (Settings.SettingNotFoundException e11) {
            e11.printStackTrace();
            return false;
        }
    }

    /* renamed from: g */
    public static LocationUtils m87849g(Context context) {
        if (f81330i == null) {
            f81330i = new LocationUtils(context);
        }
        return f81330i;
    }

    /* renamed from: f */
    public final boolean m87851f(String permission) {
        return ContextCompat.checkSelfPermission(this.f81332b, permission) == 0;
    }

    /* renamed from: i */
    public final void m87853i() {
        LocationClientOption locationClientOption = new LocationClientOption();
        locationClientOption.setLocationMode(LocationClientOption.LocationMode.Battery_Saving);
        locationClientOption.setCoorType("bd09ll");
        locationClientOption.setScanSpan(3000);
        locationClientOption.setIsNeedAddress(true);
        locationClientOption.setOpenGps(true);
        locationClientOption.setOpenGnss(true);
        locationClientOption.setLocationNotify(true);
        locationClientOption.setIsNeedLocationDescribe(true);
        locationClientOption.setIsNeedLocationPoiList(true);
        locationClientOption.setIgnoreKillProcess(true);
        locationClientOption.SetIgnoreCacheException(false);
        locationClientOption.setEnableSimulateGps(false);
        locationClientOption.setEnableSimulateGnss(false);
        locationClientOption.setIsNeedAltitude(true);
        locationClientOption.setFirstLocType(LocationClientOption.FirstLocType.ACCURACY_IN_FIRST_LOC);
        locationClientOption.setTimeOut(25);
        this.f81333c.setLocOption(locationClientOption);
    }

    @SuppressLint({"RestrictedApi"})
    /* renamed from: k */
    public void m87855k(LifecycleOwner owner, InterfaceC22023a locatedListener) {
        this.f81335e = locatedListener;
        if (owner != null) {
            owner.getLifecycle().addObserver(new GenericLifecycleObserver() { // from class: com.chaoxing.mobile.sign.util.LocationUtils.1
                @Override // androidx.lifecycle.LifecycleEventObserver
                public void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        source.getLifecycle().removeObserver(this);
                        LocationUtils.this.f81335e = null;
                    }
                }
            });
        }
    }

    public LocationUtils(Context context) {
        this.f81332b = context.getApplicationContext();
    }

    /* renamed from: e */
    public boolean m87850e() {
        if (!m87854j()) {
            return false;
        }
        if (!m87851f("android.permission.ACCESS_FINE_LOCATION") && !m87851f("android.permission.ACCESS_COARSE_LOCATION")) {
            return false;
        }
        return true;
    }

    /* renamed from: h */
    public BDLocation m87852h() {
        C6335d.m22919d().mo22905d(f81328g, "get location");
        return this.f81331a;
    }

    /* renamed from: l */
    public void m87856l() {
        C6335d.m22919d().mo22905d(f81328g, "start monitor location");
        LocationClient locationClient = this.f81333c;
        if (locationClient == null) {
            try {
                this.f81333c = new LocationClient(this.f81332b);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        } else {
            C22024b c22024b = this.f81334d;
            if (c22024b != null) {
                if (locationClient != null) {
                    locationClient.unRegisterLocationListener(c22024b);
                }
                this.f81334d = null;
            }
        }
        if (this.f81333c != null) {
            m87853i();
            C22024b c22024b2 = new C22024b();
            this.f81334d = c22024b2;
            this.f81333c.registerLocationListener(c22024b2);
            if (!this.f81333c.isStarted()) {
                this.f81333c.start();
            }
            if (this.f81333c.isStarted()) {
                this.f81333c.requestLocation();
            } else {
                C6335d.m22919d().mo22905d("LocSDK3", "locClient is null or not started");
            }
        }
    }

    /* renamed from: m */
    public void m87857m() {
        C6335d.m22919d().mo22905d(f81328g, "stop monitor location");
        LocationClient locationClient = this.f81333c;
        if (locationClient != null && locationClient.isStarted()) {
            this.f81333c.stop();
        }
    }
}
