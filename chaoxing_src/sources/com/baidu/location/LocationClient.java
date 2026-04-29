package com.baidu.location;

import android.app.Notification;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.location.Location;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.WebView;
import anet.channel.util.ErrorConstant;
import com.baidu.lbsapi.auth.LBSAuthManager;
import com.baidu.location.LocationClientOption;
import com.baidu.location.LocationConst;
import com.baidu.location.p134a.C4669a;
import com.baidu.location.p135b.C4670a;
import com.baidu.location.p135b.C4682g;
import com.baidu.location.p135b.C4689n;
import com.baidu.location.p137d.C4708a;
import com.baidu.location.p139f.C4768f;
import com.baidu.location.p143h.C4806i;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class LocationClient implements C4682g.a {

    /* renamed from: B */
    private static String f10433B = null;
    public static final int CONNECT_HOT_SPOT_FALSE = 0;
    public static final int CONNECT_HOT_SPOT_TRUE = 1;
    public static final int CONNECT_HOT_SPOT_UNKNOWN = -1;
    public static final int LOC_DIAGNOSTIC_TYPE_BETTER_OPEN_FINE_PERMISSION = 10;
    public static final int LOC_DIAGNOSTIC_TYPE_BETTER_OPEN_GPS = 1;
    public static final int LOC_DIAGNOSTIC_TYPE_BETTER_OPEN_WIFI = 2;
    public static final int LOC_DIAGNOSTIC_TYPE_COARSE_FAIL = 11;
    public static final int LOC_DIAGNOSTIC_TYPE_FAIL_UNKNOWN = 9;
    public static final int LOC_DIAGNOSTIC_TYPE_NEED_CHECK_LOC_PERMISSION = 4;
    public static final int LOC_DIAGNOSTIC_TYPE_NEED_CHECK_NET = 3;
    public static final int LOC_DIAGNOSTIC_TYPE_NEED_CLOSE_FLYMODE = 7;
    public static final int LOC_DIAGNOSTIC_TYPE_NEED_INSERT_SIMCARD_OR_OPEN_WIFI = 6;
    public static final int LOC_DIAGNOSTIC_TYPE_NEED_OPEN_PHONE_LOC_SWITCH = 5;
    public static final int LOC_DIAGNOSTIC_TYPE_SERVER_FAIL = 8;

    /* renamed from: M */
    private static boolean f10434M;

    /* renamed from: A */
    private String f10435A;

    /* renamed from: C */
    private boolean f10436C;

    /* renamed from: D */
    private boolean f10437D;

    /* renamed from: E */
    private Boolean f10438E;

    /* renamed from: F */
    private Boolean f10439F;

    /* renamed from: G */
    private Boolean f10440G;

    /* renamed from: H */
    private boolean f10441H;

    /* renamed from: I */
    private C4682g f10442I;

    /* renamed from: J */
    private boolean f10443J;

    /* renamed from: K */
    private boolean f10444K;

    /* renamed from: L */
    private boolean f10445L;

    /* renamed from: N */
    private String f10446N;

    /* renamed from: O */
    private ServiceConnection f10447O;

    /* renamed from: a */
    private long f10448a;

    /* renamed from: b */
    private String f10449b;

    /* renamed from: c */
    private LocationClientOption f10450c;

    /* renamed from: d */
    private LocationClientOption f10451d;

    /* renamed from: e */
    private boolean f10452e;

    /* renamed from: f */
    private Context f10453f;

    /* renamed from: g */
    private Messenger f10454g;

    /* renamed from: h */
    private HandlerC4663a f10455h;

    /* renamed from: i */
    private final Messenger f10456i;

    /* renamed from: j */
    private ArrayList<BDLocationListener> f10457j;

    /* renamed from: k */
    private ArrayList<BDAbstractLocationListener> f10458k;

    /* renamed from: l */
    private BDLocation f10459l;

    /* renamed from: m */
    private BDLocation f10460m;

    /* renamed from: n */
    private boolean f10461n;

    /* renamed from: o */
    private boolean f10462o;

    /* renamed from: p */
    private boolean f10463p;

    /* renamed from: q */
    private boolean f10464q;

    /* renamed from: r */
    private RunnableC4664b f10465r;

    /* renamed from: s */
    private boolean f10466s;

    /* renamed from: t */
    private final Object f10467t;

    /* renamed from: u */
    private long f10468u;

    /* renamed from: v */
    private long f10469v;

    /* renamed from: w */
    private long f10470w;

    /* renamed from: x */
    private C4708a f10471x;

    /* renamed from: y */
    private BDLocationListener f10472y;

    /* renamed from: z */
    private String f10473z;

    @NBSInstrumented
    /* renamed from: com.baidu.location.LocationClient$a */
    public static class HandlerC4663a extends Handler {

        /* renamed from: a */
        private final WeakReference<LocationClient> f10476a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public HandlerC4663a(Looper looper, LocationClient locationClient) {
            super(looper);
            this.f10476a = new WeakReference<>(locationClient);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) throws RemoteException {
            String str;
            NBSRunnableInstrumentation.preRunMethod(this);
            LocationClient locationClient = this.f10476a.get();
            if (locationClient == null) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            int i11 = message.what;
            if (i11 != 21) {
                try {
                    if (i11 != 303) {
                        if (i11 != 406) {
                            if (i11 == 701) {
                                locationClient.m12785b((BDLocation) message.obj);
                            } else if (i11 == 708) {
                                locationClient.m12778a((String) message.obj);
                            } else if (i11 != 804) {
                                if (i11 == 1300) {
                                    locationClient.m12807f(message);
                                } else if (i11 == 1400) {
                                    locationClient.m12811g(message);
                                } else if (i11 == 26) {
                                    locationClient.m12772a(message, 26);
                                } else if (i11 == 27) {
                                    locationClient.m12818i(message);
                                } else if (i11 != 54) {
                                    if (i11 != 55) {
                                        if (i11 != 703) {
                                            if (i11 != 704) {
                                                switch (i11) {
                                                    case 1:
                                                        locationClient.m12791c();
                                                        break;
                                                    case 2:
                                                        locationClient.m12796d();
                                                        break;
                                                    case 3:
                                                        locationClient.m12792c(message);
                                                        break;
                                                    case 4:
                                                        locationClient.m12814h();
                                                        break;
                                                    case 5:
                                                        locationClient.m12802e(message);
                                                        break;
                                                    case 6:
                                                        locationClient.m12815h(message);
                                                        break;
                                                    case 7:
                                                        break;
                                                    case 8:
                                                        locationClient.m12797d(message);
                                                        break;
                                                    case 9:
                                                        locationClient.m12771a(message);
                                                        break;
                                                    case 10:
                                                        locationClient.m12784b(message);
                                                        break;
                                                    case 11:
                                                        locationClient.m12810g();
                                                        break;
                                                    case 12:
                                                        locationClient.m12769a();
                                                        break;
                                                    default:
                                                        super.handleMessage(message);
                                                        break;
                                                }
                                            } else {
                                                locationClient.m12779a(message.getData().getBoolean("removenotify"));
                                            }
                                        } else {
                                            Bundle data = message.getData();
                                            int i12 = data.getInt("id", 0);
                                            if (i12 > 0) {
                                                locationClient.m12770a(i12, (Notification) data.getParcelable("notification"));
                                            }
                                        }
                                    } else if (locationClient.f10450c.location_change_notify) {
                                        locationClient.f10466s = false;
                                    }
                                } else if (locationClient.f10450c.location_change_notify) {
                                    locationClient.f10466s = true;
                                }
                            } else {
                                Bundle data2 = message.getData();
                                data2.setClassLoader(BDLocation.class.getClassLoader());
                                BDLocation bDLocation = (BDLocation) data2.getParcelable(LocationConst.NaviVdrConst.KEY_VDR_LOCATION);
                                if (locationClient.f10458k != null) {
                                    Iterator it = locationClient.f10458k.iterator();
                                    while (it.hasNext()) {
                                        ((BDAbstractLocationListener) it.next()).onReceiveVdrLocation(bDLocation);
                                    }
                                }
                            }
                        } else {
                            Bundle data3 = message.getData();
                            byte[] byteArray = data3.getByteArray("mac");
                            if (byteArray != null) {
                                str = new String(byteArray, "UTF-8");
                            } else {
                                str = null;
                            }
                            int i13 = data3.getInt("hotspot", -1);
                            if (locationClient.f10458k != null) {
                                Iterator it2 = locationClient.f10458k.iterator();
                                while (it2.hasNext()) {
                                    ((BDAbstractLocationListener) it2.next()).onConnectHotSpotMessage(str, i13);
                                }
                            }
                        }
                    } else {
                        Bundle data4 = message.getData();
                        int i14 = data4.getInt("loctype");
                        int i15 = data4.getInt("diagtype");
                        byte[] byteArray2 = data4.getByteArray("diagmessage");
                        if (i14 > 0 && i15 > 0 && byteArray2 != null && locationClient.f10458k != null) {
                            Iterator it3 = locationClient.f10458k.iterator();
                            while (it3.hasNext()) {
                                ((BDAbstractLocationListener) it3.next()).onLocDiagnosticMessage(i14, i15, new String(byteArray2, "UTF-8"));
                            }
                        }
                    }
                } catch (Exception unused) {
                }
            } else {
                Bundle data5 = message.getData();
                data5.setClassLoader(BDLocation.class.getClassLoader());
                BDLocation bDLocation2 = (BDLocation) data5.getParcelable("locStr");
                if (locationClient.f10444K || !locationClient.f10443J || bDLocation2.getLocType() != 66) {
                    if (!locationClient.f10444K && locationClient.f10443J) {
                        locationClient.f10444K = true;
                    } else {
                        if (!locationClient.f10444K) {
                            locationClient.f10444K = true;
                        }
                        locationClient.m12772a(message, 21);
                    }
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public LocationClient(Context context) throws Exception {
        this.f10448a = 0L;
        this.f10449b = null;
        this.f10450c = new LocationClientOption();
        this.f10451d = new LocationClientOption();
        this.f10452e = false;
        this.f10453f = null;
        this.f10454g = null;
        this.f10457j = null;
        this.f10458k = null;
        this.f10459l = null;
        this.f10460m = null;
        this.f10461n = false;
        this.f10462o = false;
        this.f10463p = false;
        this.f10464q = false;
        this.f10465r = null;
        this.f10466s = false;
        this.f10467t = new Object();
        this.f10468u = 0L;
        this.f10469v = 0L;
        this.f10470w = -1L;
        this.f10471x = null;
        this.f10472y = null;
        this.f10473z = null;
        this.f10436C = false;
        this.f10437D = true;
        Boolean bool = Boolean.FALSE;
        this.f10438E = bool;
        this.f10439F = bool;
        this.f10440G = Boolean.TRUE;
        this.f10442I = null;
        this.f10443J = false;
        this.f10444K = false;
        this.f10445L = false;
        this.f10446N = null;
        this.f10447O = new ServiceConnection() { // from class: com.baidu.location.LocationClient.1
            @Override // android.content.ServiceConnection
            public void onServiceConnected(ComponentName componentName, IBinder iBinder) throws RemoteException {
                LocationClient.this.f10454g = new Messenger(iBinder);
                if (LocationClient.this.f10454g == null) {
                    return;
                }
                LocationClient.this.f10452e = true;
                if (LocationClient.this.f10437D) {
                    LocationClient.this.f10455h.obtainMessage(2).sendToTarget();
                    return;
                }
                try {
                    Message messageObtain = Message.obtain((Handler) null, 11);
                    messageObtain.replyTo = LocationClient.this.f10456i;
                    messageObtain.setData(LocationClient.this.m12805f());
                    LocationClient.this.f10454g.send(messageObtain);
                    LocationClient.this.f10452e = true;
                    if (LocationClient.this.f10450c != null) {
                        LocationClient.this.f10440G.getClass();
                        LocationClient.this.f10455h.obtainMessage(4).sendToTarget();
                    }
                } catch (Exception unused) {
                }
            }

            @Override // android.content.ServiceConnection
            public void onServiceDisconnected(ComponentName componentName) {
                LocationClient.this.f10454g = null;
                LocationClient.this.f10452e = false;
            }
        };
        m12801e();
        this.f10453f = context;
        this.f10450c = new LocationClientOption();
        this.f10455h = new HandlerC4663a(Looper.getMainLooper(), this);
        this.f10456i = new Messenger(this.f10455h);
    }

    /* renamed from: b */
    private void m12782b() {
        LBSAuthManager.getInstance(this.f10453f.getApplicationContext()).setPrivacyMode(f10434M);
        C4669a.m12835a().m12839a(this.f10453f, f10433B);
        C4669a.m12835a().m12838a(this.f10453f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public Bundle m12805f() {
        if (this.f10450c == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        bundle.putString("packName", this.f10449b);
        bundle.putString("prodName", this.f10450c.prodName);
        bundle.putString("coorType", this.f10450c.coorType);
        bundle.putString("addrType", this.f10450c.addrType);
        bundle.putBoolean("openGPS", this.f10450c.openGps);
        bundle.putBoolean("location_change_notify", this.f10450c.location_change_notify);
        bundle.putInt("scanSpan", this.f10450c.scanSpan);
        bundle.putBoolean("enableSimulateGps", this.f10450c.enableSimulateGps);
        bundle.putInt("timeOut", this.f10450c.timeOut);
        bundle.putInt("priority", this.f10450c.priority);
        bundle.putBoolean("map", this.f10438E.booleanValue());
        bundle.putBoolean("import", this.f10439F.booleanValue());
        bundle.putBoolean("needDirect", this.f10450c.mIsNeedDeviceDirect);
        bundle.putBoolean("isneedaptag", this.f10450c.isNeedAptag);
        bundle.putBoolean("isneedpoiregion", this.f10450c.isNeedPoiRegion);
        bundle.putBoolean("isneedregular", this.f10450c.isNeedRegular);
        bundle.putBoolean("isneedaptagd", this.f10450c.isNeedAptagd);
        bundle.putBoolean("isneedaltitude", this.f10450c.isNeedAltitude);
        bundle.putBoolean("isneednewrgc", this.f10450c.isNeedNewVersionRgc);
        bundle.putInt("autoNotifyMaxInterval", this.f10450c.m12833a());
        bundle.putInt("autoNotifyMinTimeInterval", this.f10450c.getAutoNotifyMinTimeInterval());
        bundle.putInt("autoNotifyMinDistance", this.f10450c.getAutoNotifyMinDistance());
        bundle.putFloat("autoNotifyLocSensitivity", this.f10450c.m12834b());
        bundle.putInt("wifitimeout", this.f10450c.wifiCacheTimeOut);
        bundle.putInt("wfnum", C4670a.m12845a().f10499b);
        bundle.putBoolean("ischeckper", C4670a.m12845a().f10498a);
        bundle.putFloat("wfsm", (float) C4670a.m12845a().f10500c);
        bundle.putDouble("gnmcrm", C4670a.m12845a().f10503f);
        bundle.putInt("gnmcon", C4670a.m12845a().f10504g);
        bundle.putInt("iupl", C4670a.m12845a().f10505h);
        bundle.putInt("lpcs", C4670a.m12845a().f10502e);
        bundle.putInt("hpdts", C4670a.m12845a().f10512o);
        bundle.putInt("oldts", C4670a.m12845a().f10513p);
        bundle.putBoolean("isEnableBeidouMode", this.f10450c.isEnableBeidouMode);
        bundle.putInt("onic", C4670a.m12845a().f10514q);
        bundle.putInt("nlcs", C4670a.m12845a().f10515r);
        bundle.putFloat("ncsr", C4670a.m12845a().f10516s);
        bundle.putFloat("cscr", C4670a.m12845a().f10517t);
        bundle.putString("connectBssid", this.f10446N);
        bundle.putInt("cls", C4670a.m12845a().f10518u);
        bundle.putIntArray("ocs", C4670a.m12845a().f10519v);
        bundle.putInt("topCellNumber", C4670a.m12845a().f10520w);
        bundle.putInt("locStrLength", C4670a.m12845a().f10521x);
        return bundle;
    }

    public void registerLocationListener(BDAbstractLocationListener bDAbstractLocationListener) {
        if (bDAbstractLocationListener == null) {
            throw new IllegalStateException("please set a non-null listener");
        }
        Message messageObtainMessage = this.f10455h.obtainMessage(1300);
        messageObtainMessage.obj = bDAbstractLocationListener;
        messageObtainMessage.sendToTarget();
    }

    public void start() {
        this.f10437D = false;
        if (C4806i.m13885b()) {
            return;
        }
        m12782b();
        C4670a.m12845a().m12851a(this.f10453f, this.f10451d, (String) null);
        new C4665c().start();
    }

    public void stop() {
        this.f10437D = true;
        this.f10455h.obtainMessage(2).sendToTarget();
        C4682g c4682g = this.f10442I;
        if (c4682g != null) {
            c4682g.m12958f();
            this.f10442I = null;
        }
    }

    public void unRegisterLocationListener(BDAbstractLocationListener bDAbstractLocationListener) {
        if (bDAbstractLocationListener == null) {
            throw new IllegalStateException("please set a non-null listener");
        }
        Message messageObtainMessage = this.f10455h.obtainMessage(1400);
        messageObtainMessage.obj = bDAbstractLocationListener;
        messageObtainMessage.sendToTarget();
    }

    @NBSInstrumented
    /* renamed from: com.baidu.location.LocationClient$b */
    public class RunnableC4664b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        private RunnableC4664b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            synchronized (LocationClient.this.f10467t) {
                try {
                    LocationClient.this.f10464q = false;
                    if (LocationClient.this.f10454g != null && LocationClient.this.f10456i != null) {
                        if (LocationClient.this.f10457j == null || LocationClient.this.f10457j.size() < 1) {
                            if (LocationClient.this.f10458k != null) {
                                if (LocationClient.this.f10458k.size() < 1) {
                                }
                            }
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            return;
                        }
                        if (LocationClient.this.f10462o) {
                            if (LocationClient.this.f10465r == null) {
                                LocationClient locationClient = LocationClient.this;
                                locationClient.f10465r = locationClient.new RunnableC4664b();
                            }
                            LocationClient.this.f10455h.postDelayed(LocationClient.this.f10465r, LocationClient.this.f10450c.scanSpan);
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            return;
                        }
                        LocationClient.this.f10455h.obtainMessage(4).sendToTarget();
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                } catch (Throwable th2) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    throw th2;
                }
            }
        }
    }

    /* renamed from: com.baidu.location.LocationClient$c */
    public class C4665c extends Thread {
        private C4665c() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                C4669a.m12835a().m12842d();
                if (LocationClient.this.f10440G.booleanValue()) {
                    if (LocationClient.this.f10442I == null) {
                        C4768f.m13694a().m13725b();
                        LocationClient.this.f10442I = new C4682g(LocationClient.this.f10453f, LocationClient.this.f10451d, LocationClient.this, null, false);
                    }
                    LocationClient locationClient = LocationClient.this;
                    locationClient.f10446N = locationClient.f10442I.m12959g();
                    if (LocationClient.this.f10451d.firstLocType == LocationClientOption.FirstLocType.ACCURACY_IN_FIRST_LOC) {
                        LocationClient.this.f10442I.m12956d();
                        LocationClient.this.f10442I.m12957e();
                    }
                }
                LocationClient.this.f10455h.obtainMessage(1).sendToTarget();
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    public LocationClient(Context context, LocationClientOption locationClientOption) throws Exception {
        this.f10448a = 0L;
        this.f10449b = null;
        this.f10450c = new LocationClientOption();
        this.f10451d = new LocationClientOption();
        this.f10452e = false;
        this.f10453f = null;
        this.f10454g = null;
        this.f10457j = null;
        this.f10458k = null;
        this.f10459l = null;
        this.f10460m = null;
        this.f10461n = false;
        this.f10462o = false;
        this.f10463p = false;
        this.f10464q = false;
        this.f10465r = null;
        this.f10466s = false;
        this.f10467t = new Object();
        this.f10468u = 0L;
        this.f10469v = 0L;
        this.f10470w = -1L;
        this.f10471x = null;
        this.f10472y = null;
        this.f10473z = null;
        this.f10436C = false;
        this.f10437D = true;
        Boolean bool = Boolean.FALSE;
        this.f10438E = bool;
        this.f10439F = bool;
        this.f10440G = Boolean.TRUE;
        this.f10442I = null;
        this.f10443J = false;
        this.f10444K = false;
        this.f10445L = false;
        this.f10446N = null;
        this.f10447O = new ServiceConnection() { // from class: com.baidu.location.LocationClient.1
            @Override // android.content.ServiceConnection
            public void onServiceConnected(ComponentName componentName, IBinder iBinder) throws RemoteException {
                LocationClient.this.f10454g = new Messenger(iBinder);
                if (LocationClient.this.f10454g == null) {
                    return;
                }
                LocationClient.this.f10452e = true;
                if (LocationClient.this.f10437D) {
                    LocationClient.this.f10455h.obtainMessage(2).sendToTarget();
                    return;
                }
                try {
                    Message messageObtain = Message.obtain((Handler) null, 11);
                    messageObtain.replyTo = LocationClient.this.f10456i;
                    messageObtain.setData(LocationClient.this.m12805f());
                    LocationClient.this.f10454g.send(messageObtain);
                    LocationClient.this.f10452e = true;
                    if (LocationClient.this.f10450c != null) {
                        LocationClient.this.f10440G.getClass();
                        LocationClient.this.f10455h.obtainMessage(4).sendToTarget();
                    }
                } catch (Exception unused) {
                }
            }

            @Override // android.content.ServiceConnection
            public void onServiceDisconnected(ComponentName componentName) {
                LocationClient.this.f10454g = null;
                LocationClient.this.f10452e = false;
            }
        };
        m12801e();
        this.f10453f = context;
        this.f10450c = locationClientOption;
        this.f10451d = new LocationClientOption(locationClientOption);
        this.f10455h = new HandlerC4663a(Looper.getMainLooper(), this);
        this.f10456i = new Messenger(this.f10455h);
    }

    /* renamed from: b */
    private void m12783b(int i11) {
        if (this.f10459l.getCoorType() == null) {
            this.f10459l.setCoorType(this.f10450c.coorType);
        }
        if (this.f10461n || ((this.f10450c.location_change_notify && this.f10459l.getLocType() == 61) || this.f10459l.getLocType() == 66 || this.f10459l.getLocType() == 67 || this.f10436C || this.f10459l.getLocType() == 161)) {
            if (this.f10463p || this.f10470w == -1 || System.currentTimeMillis() - this.f10470w >= getLocOption().getScanSpan() + ErrorConstant.ERROR_TNET_EXCEPTION) {
                ArrayList<BDLocationListener> arrayList = this.f10457j;
                if (arrayList != null) {
                    Iterator<BDLocationListener> it = arrayList.iterator();
                    while (it.hasNext()) {
                        it.next().onReceiveLocation(this.f10459l);
                    }
                }
                ArrayList<BDAbstractLocationListener> arrayList2 = this.f10458k;
                if (arrayList2 != null) {
                    Iterator<BDAbstractLocationListener> it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        it2.next().onReceiveLocation(this.f10459l);
                    }
                }
                this.f10470w = System.currentTimeMillis();
                if (this.f10463p) {
                    this.f10463p = false;
                }
            }
            if (this.f10459l.getLocType() == 66 || this.f10459l.getLocType() == 67) {
                return;
            }
            this.f10461n = false;
            this.f10469v = System.currentTimeMillis();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m12791c() {
        if (this.f10452e) {
            return;
        }
        if (this.f10440G.booleanValue()) {
            boolean zM13892d = C4806i.m13892d(this.f10453f);
            if (this.f10451d.isOnceLocation()) {
                zM13892d = true;
            }
            if (zM13892d) {
                try {
                    new Thread() { // from class: com.baidu.location.LocationClient.2
                        @Override // java.lang.Thread, java.lang.Runnable
                        public void run() {
                            try {
                                if (LocationClient.this.f10442I != null) {
                                    if (C4806i.m13901h(LocationClient.this.f10453f) > 0) {
                                        LocationClient.this.f10442I.m12953a();
                                    }
                                    LocationClient.this.f10442I.m12955c();
                                }
                            } catch (Exception e11) {
                                e11.printStackTrace();
                            }
                        }
                    }.start();
                } catch (Throwable unused) {
                }
            }
        }
        if (this.f10451d.isOnceLocation()) {
            return;
        }
        this.f10440G = Boolean.FALSE;
        this.f10449b = this.f10453f.getPackageName();
        this.f10473z = this.f10449b + "_bdls_v2.9";
        Intent intent = new Intent(this.f10453f, (Class<?>) ServiceC4716f.class);
        try {
            intent.putExtra("debug_dev", this.f10441H);
        } catch (Exception unused2) {
        }
        if (this.f10450c == null) {
            this.f10450c = new LocationClientOption();
        }
        intent.putExtra("cache_exception", this.f10450c.isIgnoreCacheException);
        intent.putExtra("kill_process", this.f10450c.isIgnoreKillProcess);
        intent.putExtra("auth_key", f10433B);
        intent.putExtra("cuid", LBSAuthManager.getInstance(this.f10453f).getCUID());
        try {
            this.f10453f.bindService(intent, this.f10447O, 1);
        } catch (Exception e11) {
            e11.printStackTrace();
            this.f10452e = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m12796d() throws RemoteException {
        if (!this.f10452e || this.f10454g == null) {
            return;
        }
        Message messageObtain = Message.obtain((Handler) null, 12);
        messageObtain.replyTo = this.f10456i;
        try {
            this.f10454g.send(messageObtain);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        try {
            this.f10453f.unbindService(this.f10447O);
            if (this.f10445L) {
                try {
                    this.f10453f.stopService(new Intent(this.f10453f, (Class<?>) ServiceC4716f.class));
                } catch (Exception unused) {
                }
                this.f10445L = false;
            }
        } catch (Exception unused2) {
        }
        synchronized (this.f10467t) {
            try {
                if (this.f10464q) {
                    this.f10455h.removeCallbacks(this.f10465r);
                    this.f10464q = false;
                }
            } catch (Exception unused3) {
            }
        }
        C4708a c4708a = this.f10471x;
        if (c4708a != null) {
            c4708a.m13287a();
        }
        this.f10454g = null;
        this.f10462o = false;
        this.f10436C = false;
        this.f10452e = false;
        this.f10443J = false;
        this.f10444K = false;
        this.f10470w = -1L;
        this.f10463p = false;
        this.f10440G = Boolean.TRUE;
    }

    /* renamed from: e */
    private void m12801e() throws Exception {
        if (f10434M) {
            return;
        }
        Log.e("baidu_location_Client", "The location function has been stopped because you do not agree with the privacy compliance policy. Please recheck the setAgreePrivacy interface");
        throw new Exception("The location function has been stopped because you do not agree with the privacy compliance policy. Please recheck the setAgreePrivacy interface");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public void m12810g() throws RemoteException {
        if (this.f10454g == null) {
            return;
        }
        Message messageObtain = Message.obtain((Handler) null, 22);
        try {
            messageObtain.replyTo = this.f10456i;
            this.f10454g.send(messageObtain);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public static BDLocation getBDLocationInCoorType(BDLocation bDLocation, String str) {
        BDLocation bDLocation2 = new BDLocation(bDLocation);
        double[] dArrCoorEncrypt = Jni.coorEncrypt(bDLocation.getLongitude(), bDLocation.getLatitude(), str);
        bDLocation2.setLatitude(dArrCoorEncrypt[1]);
        bDLocation2.setLongitude(dArrCoorEncrypt[0]);
        return bDLocation2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public void m12814h() throws RemoteException {
        int i11;
        LocationClientOption locationClientOption;
        if (this.f10454g == null) {
            return;
        }
        int iM13901h = C4806i.m13901h(this.f10453f);
        if ((System.currentTimeMillis() - this.f10468u > 3000 || (!((locationClientOption = this.f10450c) == null || locationClientOption.location_change_notify) || this.f10462o)) && iM13901h == 1) {
            if (!this.f10436C || System.currentTimeMillis() - this.f10469v > 20000 || this.f10462o) {
                Message messageObtain = Message.obtain((Handler) null, 22);
                if (this.f10462o) {
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("isWaitingLocTag", this.f10462o);
                    this.f10462o = false;
                    messageObtain.setData(bundle);
                }
                try {
                    messageObtain.replyTo = this.f10456i;
                    this.f10454g.send(messageObtain);
                    this.f10448a = System.currentTimeMillis();
                    this.f10461n = true;
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
        } else if (iM13901h < 1) {
            BDLocation bDLocation = new BDLocation();
            if (iM13901h == -1) {
                i11 = 69;
            } else if (iM13901h == -2) {
                i11 = 70;
            } else {
                if (iM13901h == 0) {
                    i11 = 71;
                }
                m12773a(bDLocation);
            }
            bDLocation.setLocType(i11);
            m12773a(bDLocation);
        }
        synchronized (this.f10467t) {
            try {
                LocationClientOption locationClientOption2 = this.f10450c;
                if (locationClientOption2 != null && locationClientOption2.scanSpan >= 1000 && !this.f10464q) {
                    if (this.f10465r == null) {
                        this.f10465r = new RunnableC4664b();
                    }
                    this.f10455h.postDelayed(this.f10465r, this.f10450c.scanSpan);
                    this.f10464q = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public void m12818i(Message message) {
        try {
            Bundle data = message.getData();
            data.setClassLoader(BDLocation.class.getClassLoader());
            BDLocation bDLocation = (BDLocation) data.getParcelable("locStr");
            if (this.f10472y != null) {
                LocationClientOption locationClientOption = this.f10450c;
                if (locationClientOption != null && locationClientOption.isDisableCache() && bDLocation.getLocType() == 65) {
                    return;
                }
                this.f10472y.onReceiveLocation(bDLocation);
            }
        } catch (Exception unused) {
        }
    }

    public static void setAgreePrivacy(boolean z11) {
        f10434M = z11;
    }

    public static void setKey(String str) {
        f10433B = str;
    }

    public void disableLocInForeground(boolean z11) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("removenotify", z11);
        Message messageObtainMessage = this.f10455h.obtainMessage(704);
        messageObtainMessage.setData(bundle);
        messageObtainMessage.sendToTarget();
    }

    public void enableLocInForeground(int i11, Notification notification) {
        if (i11 <= 0 || notification == null) {
            Log.e("baidu_location_Client", "can not startLocInForeground if the param is unlegal");
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putInt("id", i11);
        bundle.putParcelable("notification", notification);
        Message messageObtainMessage = this.f10455h.obtainMessage(703);
        messageObtainMessage.setData(bundle);
        messageObtainMessage.sendToTarget();
    }

    public String getAccessKey() {
        try {
            String strM12836b = C4669a.m12836b(this.f10453f);
            this.f10435A = strM12836b;
            if (TextUtils.isEmpty(strM12836b)) {
                throw new IllegalStateException("please setting key from Manifest.xml");
            }
            return String.format("KEY=%s", this.f10435A);
        } catch (Exception unused) {
            return null;
        }
    }

    public BDLocation getLastKnownLocation() {
        return this.f10459l;
    }

    public LocationClientOption getLocOption() {
        return this.f10450c;
    }

    public String getVersion() {
        return "9.5.7.1";
    }

    public boolean isStarted() {
        return this.f10452e;
    }

    public void onReceiveLightLocString(String str) {
        Message messageObtainMessage = this.f10455h.obtainMessage(708);
        messageObtainMessage.obj = str;
        messageObtainMessage.sendToTarget();
    }

    @Override // com.baidu.location.p135b.C4682g.a
    public void onReceiveLocation(BDLocation bDLocation) {
        if ((!this.f10444K || this.f10443J) && bDLocation != null) {
            Message messageObtainMessage = this.f10455h.obtainMessage(701);
            messageObtainMessage.obj = bDLocation;
            messageObtainMessage.sendToTarget();
        }
    }

    @Deprecated
    public void registerLocationListener(BDLocationListener bDLocationListener) {
        if (bDLocationListener == null) {
            throw new IllegalStateException("please set a non-null listener");
        }
        Message messageObtainMessage = this.f10455h.obtainMessage(5);
        messageObtainMessage.obj = bDLocationListener;
        messageObtainMessage.sendToTarget();
    }

    public void registerNotify(BDNotifyListener bDNotifyListener) {
        Message messageObtainMessage = this.f10455h.obtainMessage(9);
        messageObtainMessage.obj = bDNotifyListener;
        messageObtainMessage.sendToTarget();
    }

    public void registerNotifyLocationListener(BDLocationListener bDLocationListener) {
        Message messageObtainMessage = this.f10455h.obtainMessage(8);
        messageObtainMessage.obj = bDLocationListener;
        messageObtainMessage.sendToTarget();
    }

    public void removeNotifyEvent(BDNotifyListener bDNotifyListener) {
        Message messageObtainMessage = this.f10455h.obtainMessage(10);
        messageObtainMessage.obj = bDNotifyListener;
        messageObtainMessage.sendToTarget();
    }

    public boolean requestHotSpotState() throws RemoteException {
        if (this.f10454g != null && this.f10452e) {
            try {
                this.f10454g.send(Message.obtain((Handler) null, 406));
                return true;
            } catch (Exception unused) {
            }
        }
        return false;
    }

    public int requestLocation() {
        ArrayList<BDAbstractLocationListener> arrayList;
        if (this.f10454g == null || this.f10456i == null) {
            return 1;
        }
        ArrayList<BDLocationListener> arrayList2 = this.f10457j;
        if ((arrayList2 == null || arrayList2.size() < 1) && ((arrayList = this.f10458k) == null || arrayList.size() < 1)) {
            return 2;
        }
        if (System.currentTimeMillis() - this.f10448a < 1000) {
            return 6;
        }
        this.f10462o = true;
        this.f10463p = true;
        Message messageObtainMessage = this.f10455h.obtainMessage(4);
        messageObtainMessage.arg1 = 0;
        messageObtainMessage.sendToTarget();
        return 0;
    }

    public void requestNotifyLocation() {
        this.f10455h.obtainMessage(11).sendToTarget();
    }

    public int requestOfflineLocation() {
        ArrayList<BDAbstractLocationListener> arrayList;
        if (this.f10454g == null || this.f10456i == null) {
            return 1;
        }
        ArrayList<BDLocationListener> arrayList2 = this.f10457j;
        if ((arrayList2 == null || arrayList2.size() < 1) && ((arrayList = this.f10458k) == null || arrayList.size() < 1)) {
            return 2;
        }
        this.f10455h.obtainMessage(12).sendToTarget();
        return 0;
    }

    public void setLocOption(LocationClientOption locationClientOption) {
        if (locationClientOption == null) {
            locationClientOption = new LocationClientOption();
        }
        if (locationClientOption.m12833a() > 0) {
            locationClientOption.setScanSpan(0);
            locationClientOption.setLocationNotify(true);
        }
        this.f10451d = new LocationClientOption(locationClientOption);
        Message messageObtainMessage = this.f10455h.obtainMessage(3);
        messageObtainMessage.obj = locationClientOption;
        messageObtainMessage.sendToTarget();
    }

    public boolean startIndoorMode() throws RemoteException {
        boolean zM12780a = m12780a(110);
        if (zM12780a) {
            this.f10436C = true;
        }
        return zM12780a;
    }

    public boolean startVdr(ArrayList<String> arrayList) throws RemoteException {
        if (this.f10454g != null && this.f10452e && arrayList != null) {
            try {
                if (arrayList.size() == 1) {
                    String str = arrayList.get(0);
                    Message messageObtain = Message.obtain((Handler) null, 802);
                    Bundle bundle = new Bundle();
                    bundle.putByteArray("naviLinkList_gz", C4806i.m13881a(str.getBytes("UTF-8")));
                    messageObtain.setData(bundle);
                    this.f10454g.send(messageObtain);
                }
                return true;
            } catch (Exception unused) {
            }
        }
        return false;
    }

    public boolean stopIndoorMode() throws RemoteException {
        boolean zM12780a = m12780a(111);
        if (zM12780a) {
            this.f10436C = false;
        }
        return zM12780a;
    }

    @Deprecated
    public void unRegisterLocationListener(BDLocationListener bDLocationListener) {
        if (bDLocationListener == null) {
            throw new IllegalStateException("please set a non-null listener");
        }
        Message messageObtainMessage = this.f10455h.obtainMessage(6);
        messageObtainMessage.obj = bDLocationListener;
        messageObtainMessage.sendToTarget();
    }

    public boolean updateLocation(Location location) throws RemoteException {
        if (this.f10454g == null || this.f10456i == null || location == null) {
            return false;
        }
        try {
            Message messageObtain = Message.obtain((Handler) null, 57);
            messageObtain.obj = location;
            this.f10454g.send(messageObtain);
            return true;
        } catch (Exception e11) {
            e11.printStackTrace();
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m12784b(Message message) {
        Object obj;
        if (message == null || (obj = message.obj) == null) {
            return;
        }
        BDNotifyListener bDNotifyListener = (BDNotifyListener) obj;
        C4708a c4708a = this.f10471x;
        if (c4708a != null) {
            c4708a.m13289c(bDNotifyListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m12792c(Message message) throws RemoteException {
        Object obj;
        this.f10462o = false;
        if (message == null || (obj = message.obj) == null) {
            return;
        }
        LocationClientOption locationClientOption = (LocationClientOption) obj;
        if (this.f10450c.optionEquals(locationClientOption)) {
            return;
        }
        if (this.f10450c.scanSpan != locationClientOption.scanSpan) {
            try {
                synchronized (this.f10467t) {
                    try {
                        if (this.f10464q) {
                            this.f10455h.removeCallbacks(this.f10465r);
                            this.f10464q = false;
                        }
                        if (locationClientOption.scanSpan >= 1000 && !this.f10464q) {
                            if (this.f10465r == null) {
                                this.f10465r = new RunnableC4664b();
                            }
                            this.f10455h.postDelayed(this.f10465r, locationClientOption.scanSpan);
                            this.f10464q = true;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            } catch (Exception unused) {
            }
        }
        this.f10450c = new LocationClientOption(locationClientOption);
        if (this.f10454g != null && C4806i.m13901h(this.f10453f) >= 1) {
            try {
                Message messageObtain = Message.obtain((Handler) null, 15);
                messageObtain.replyTo = this.f10456i;
                messageObtain.setData(m12805f());
                this.f10454g.send(messageObtain);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m12797d(Message message) {
        Object obj;
        if (message == null || (obj = message.obj) == null) {
            return;
        }
        this.f10472y = (BDLocationListener) obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m12802e(Message message) {
        Object obj;
        if (message == null || (obj = message.obj) == null) {
            return;
        }
        BDLocationListener bDLocationListener = (BDLocationListener) obj;
        if (this.f10457j == null) {
            this.f10457j = new ArrayList<>();
        }
        if (this.f10457j.contains(bDLocationListener)) {
            return;
        }
        this.f10457j.add(bDLocationListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void m12807f(Message message) {
        Object obj;
        if (message == null || (obj = message.obj) == null) {
            return;
        }
        BDAbstractLocationListener bDAbstractLocationListener = (BDAbstractLocationListener) obj;
        if (this.f10458k == null) {
            this.f10458k = new ArrayList<>();
        }
        if (this.f10458k.contains(bDAbstractLocationListener)) {
            return;
        }
        this.f10458k.add(bDAbstractLocationListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public void m12811g(Message message) {
        Object obj;
        if (message == null || (obj = message.obj) == null) {
            return;
        }
        BDAbstractLocationListener bDAbstractLocationListener = (BDAbstractLocationListener) obj;
        ArrayList<BDAbstractLocationListener> arrayList = this.f10458k;
        if (arrayList == null || !arrayList.contains(bDAbstractLocationListener)) {
            return;
        }
        this.f10458k.remove(bDAbstractLocationListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public void m12815h(Message message) {
        Object obj;
        if (message == null || (obj = message.obj) == null) {
            return;
        }
        BDLocationListener bDLocationListener = (BDLocationListener) obj;
        ArrayList<BDLocationListener> arrayList = this.f10457j;
        if (arrayList == null || !arrayList.contains(bDLocationListener)) {
            return;
        }
        this.f10457j.remove(bDLocationListener);
    }

    public void disableAssistantLocation() {
        C4689n.m13041a().m13056b();
    }

    public void enableAssistantLocation(WebView webView) {
        C4689n.m13041a().m13055a(this.f10453f, webView, this);
    }

    public void restart() {
        stop();
        this.f10437D = false;
        this.f10455h.sendEmptyMessageDelayed(1, 1000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m12785b(BDLocation bDLocation) {
        if (this.f10437D) {
            return;
        }
        this.f10459l = bDLocation;
        if (!this.f10444K && bDLocation.getLocType() == 161) {
            this.f10443J = true;
            C4670a.m12845a().m12850a(bDLocation.getLatitude(), bDLocation.getLongitude(), bDLocation.getCoorType());
        }
        if (bDLocation == null || bDLocation.getLocType() != 161 || C4669a.m12835a().m12841c()) {
            ArrayList<BDLocationListener> arrayList = this.f10457j;
            if (arrayList != null) {
                Iterator<BDLocationListener> it = arrayList.iterator();
                while (it.hasNext()) {
                    it.next().onReceiveLocation(bDLocation);
                }
            }
            ArrayList<BDAbstractLocationListener> arrayList2 = this.f10458k;
            if (arrayList2 != null) {
                Iterator<BDAbstractLocationListener> it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    it2.next().onReceiveLocation(bDLocation);
                }
                return;
            }
            return;
        }
        if (this.f10460m == null) {
            BDLocation bDLocation2 = new BDLocation();
            this.f10460m = bDLocation2;
            bDLocation2.setLocType(505);
        }
        ArrayList<BDLocationListener> arrayList3 = this.f10457j;
        if (arrayList3 != null) {
            Iterator<BDLocationListener> it3 = arrayList3.iterator();
            while (it3.hasNext()) {
                it3.next().onReceiveLocation(this.f10460m);
            }
        }
        ArrayList<BDAbstractLocationListener> arrayList4 = this.f10458k;
        if (arrayList4 != null) {
            Iterator<BDAbstractLocationListener> it4 = arrayList4.iterator();
            while (it4.hasNext()) {
                it4.next().onReceiveLocation(this.f10460m);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m12769a() throws RemoteException {
        Message messageObtain = Message.obtain((Handler) null, 28);
        try {
            messageObtain.replyTo = this.f10456i;
            this.f10454g.send(messageObtain);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m12770a(int i11, Notification notification) {
        try {
            Intent intent = new Intent(this.f10453f, (Class<?>) ServiceC4716f.class);
            intent.putExtra("notification", notification);
            intent.putExtra("id", i11);
            intent.putExtra("command", 1);
            if (Build.VERSION.SDK_INT >= 26) {
                this.f10453f.startForegroundService(intent);
            } else {
                this.f10453f.startService(intent);
            }
            this.f10445L = true;
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m12771a(Message message) {
        Object obj;
        if (message == null || (obj = message.obj) == null) {
            return;
        }
        BDNotifyListener bDNotifyListener = (BDNotifyListener) obj;
        if (this.f10471x == null) {
            this.f10471x = new C4708a(this.f10453f, this);
        }
        this.f10471x.m13286a(bDNotifyListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m12772a(Message message, int i11) {
        if (this.f10452e) {
            try {
                Bundle data = message.getData();
                data.setClassLoader(BDLocation.class.getClassLoader());
                BDLocation bDLocation = (BDLocation) data.getParcelable("locStr");
                this.f10459l = bDLocation;
                if (bDLocation.getLocType() == 61) {
                    this.f10468u = System.currentTimeMillis();
                }
                if (this.f10459l.getLocType() == 61 || this.f10459l.getLocType() == 161) {
                    C4670a.m12845a().m12850a(this.f10459l.getLatitude(), this.f10459l.getLongitude(), this.f10459l.getCoorType());
                }
                m12783b(i11);
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: a */
    private void m12773a(BDLocation bDLocation) {
        ArrayList<BDLocationListener> arrayList = this.f10457j;
        if (arrayList != null) {
            Iterator<BDLocationListener> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().onReceiveLocation(bDLocation);
            }
        }
        ArrayList<BDAbstractLocationListener> arrayList2 = this.f10458k;
        if (arrayList2 != null) {
            Iterator<BDAbstractLocationListener> it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                it2.next().onReceiveLocation(bDLocation);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m12778a(String str) {
        ArrayList<BDAbstractLocationListener> arrayList = this.f10458k;
        if (arrayList != null) {
            Iterator<BDAbstractLocationListener> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().onReceiveLocString(str);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m12779a(boolean z11) {
        try {
            Intent intent = new Intent(this.f10453f, (Class<?>) ServiceC4716f.class);
            intent.putExtra("removenotify", z11);
            intent.putExtra("command", 2);
            this.f10453f.startService(intent);
            this.f10445L = true;
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    private boolean m12780a(int i11) throws RemoteException {
        if (this.f10454g != null && this.f10452e) {
            try {
                this.f10454g.send(Message.obtain((Handler) null, i11));
                return true;
            } catch (Exception unused) {
            }
        }
        return false;
    }
}
