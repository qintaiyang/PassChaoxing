package cn.fly.tools.utils;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.net.NetworkRequest;
import android.text.TextUtils;
import cn.fly.commons.C3391r;
import cn.fly.commons.C3397x;
import cn.fly.commons.CSCenter;
import cn.fly.tools.FlyLog;
import cn.fly.tools.p086b.C3451e;
import cn.fly.tools.proguard.PublicMemberKeeper;
import cn.fly.tools.utils.C3479DH;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class NtFetcher implements PublicMemberKeeper {

    /* renamed from: a */
    private static NtFetcher f6050a;

    /* renamed from: b */
    private Context f6051b;

    /* renamed from: c */
    private BroadcastReceiver f6052c;

    /* renamed from: d */
    private String f6053d;

    /* renamed from: e */
    private Integer f6054e;

    /* renamed from: b */
    private boolean m8146b(int i11) {
        return i11 == 20;
    }

    /* renamed from: c */
    private boolean m8150c(int i11) {
        return i11 == 13;
    }

    /* renamed from: d */
    private boolean m8152d(int i11) {
        switch (i11) {
            case 3:
            case 5:
            case 6:
            case 8:
            case 9:
            case 10:
            case 12:
            case 13:
            case 14:
            case 15:
                return true;
            case 4:
            case 7:
            case 11:
            default:
                return false;
        }
    }

    public synchronized int getDtNtType() {
        try {
            if (this.f6054e == null) {
                this.f6054e = Integer.valueOf(m8151d());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f6054e.intValue();
    }

    public synchronized String getNtType(boolean z11) {
        if (TextUtils.isEmpty(this.f6053d) || z11) {
            this.f6053d = m8155g();
        }
        return this.f6053d;
    }

    @SuppressLint({"MissingPermission"})
    /* renamed from: a */
    private void m8140a() {
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) C3479DH.SyncMtd.getSystemServiceSafe("connectivity");
            if (C3479DH.SyncMtd.getOSVersionIntForFly() >= 26 && C3479DH.SyncMtd.checkPermission(C3397x.m6972b("039cdQcbcicjchcbck7ie(cicechehehchcj%dZckecdcdcfhdkdkcgdffhebfefgfihbcgdkebecebfh"))) {
                connectivityManager.registerDefaultNetworkCallback(m8145b());
            } else if (C3479DH.SyncMtd.getOSVersionIntForFly() < 21 || !C3479DH.SyncMtd.checkPermission(C3397x.m6972b("039cd>cbcicjchcbck3ieQcicechehehchcjDd+ckecdcdcfhdkdkcgdffhebfefgfihbcgdkebecebfh"))) {
                m8153e();
            } else {
                connectivityManager.registerNetworkCallback(new NetworkRequest.Builder().build(), m8145b());
            }
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
        }
    }

    @TargetApi(21)
    /* renamed from: b */
    private ConnectivityManager.NetworkCallback m8145b() {
        return new ConnectivityManager.NetworkCallback() { // from class: cn.fly.tools.utils.NtFetcher.1
            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onAvailable(Network network) {
                super.onAvailable(network);
                NtFetcher.this.m8149c();
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
                super.onCapabilitiesChanged(network, networkCapabilities);
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
                super.onLinkPropertiesChanged(network, linkProperties);
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onLosing(Network network, int i11) {
                super.onLosing(network, i11);
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onLost(Network network) {
                super.onLost(network);
                NtFetcher.this.m8149c();
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onUnavailable() {
                super.onUnavailable();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m8149c() {
        this.f6053d = m8155g();
        this.f6054e = Integer.valueOf(m8151d());
    }

    /* renamed from: d */
    private int m8151d() {
        if (C3479DH.SyncMtd.getSystemServiceSafe("phone") != null && C3479DH.SyncMtd.checkPermission(C3397x.m6972b("035cd4cbcicjchcbckNie*cicechehehchcj1d?ckfifhecekcgfkejfgdffhcgdkebecebfh"))) {
            return C3479DH.SyncMtd.getOSVersionIntForFly() >= 24 ? C3451e.m7745a(this.f6051b).m7757c() : C3451e.m7745a(this.f6051b).m7754b();
        }
        return -1;
    }

    /* renamed from: e */
    private void m8153e() {
        this.f6052c = new BroadcastReceiver() { // from class: cn.fly.tools.utils.NtFetcher.2
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                try {
                    if (intent.getAction().equalsIgnoreCase(C3397x.m6972b("036cd,cbcicjchcbckHdeh1ck5b)cjAddCckdcfgdfdffhdcebddfjddebhkcgdcejecdfhcfh"))) {
                        NtFetcher.this.m8149c();
                    }
                } catch (Throwable th2) {
                    FlyLog.getInstance().m7920d(th2);
                }
            }
        };
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(C3397x.m6972b("036cd-cbcicjchcbck-deh_ck>bOcjVddTckdcfgdfdffhdcebddfjddebhkcgdcejecdfhcfh"));
        C3391r.m6913a(this.f6052c, intentFilter);
    }

    /* renamed from: f */
    private void m8154f() {
        BroadcastReceiver broadcastReceiver = this.f6052c;
        if (broadcastReceiver != null) {
            C3391r.m6919a(broadcastReceiver);
            this.f6052c = null;
        }
    }

    /* renamed from: g */
    private String m8155g() {
        return (C3479DH.SyncMtd.checkPermission(C3397x.m6972b("035cdRcbcicjchcbck?ie,cicechehehchcj4dDckfifhecekcgfkejfgdffhcgdkebecebfh")) && CSCenter.getInstance().isPhoneStateDataEnable()) ? m8156h() : getNetworkTypeDesensitized();
    }

    public static NtFetcher getInstance(Context context) {
        if (f6050a == null) {
            synchronized (NtFetcher.class) {
                try {
                    if (f6050a == null) {
                        f6050a = new NtFetcher(context);
                    }
                } finally {
                }
            }
        }
        return f6050a;
    }

    /* renamed from: h */
    private String m8156h() {
        Object systemServiceSafe;
        NetworkInfo activeNetworkInfo;
        try {
            if (C3479DH.SyncMtd.checkPermission(C3397x.m6972b("039cdBcbcicjchcbck%ie'cicechehehchcjPdFckecdcdcfhdkdkcgdffhebfefgfihbcgdkebecebfh")) && (systemServiceSafe = C3479DH.SyncMtd.getSystemServiceSafe("connectivity")) != null && (activeNetworkInfo = ((ConnectivityManager) systemServiceSafe).getActiveNetworkInfo()) != null && activeNetworkInfo.isAvailable()) {
                int type = activeNetworkInfo.getType();
                if (type == 0) {
                    int iM7754b = C3451e.m7745a(this.f6051b).m7754b();
                    if (m8142a(iM7754b)) {
                        return C3397x.m6972b("002!ghhc");
                    }
                    if (m8150c(iM7754b)) {
                        return C3397x.m6972b("002_gkhc");
                    }
                    return C3397x.m6972b(m8152d(iM7754b) ? "002+iehc" : "002$gdhc");
                }
                if (type == 1) {
                    return C3397x.m6972b("004:efchdech");
                }
                switch (type) {
                    case 6:
                        return C3397x.m6972b("005Yefchce*cWdh");
                    case 7:
                        return C3397x.m6972b("009EeeSf^cf5eh$cjcj=hg");
                    case 8:
                        return C3397x.m6972b("005<cbcfcecedb");
                    case 9:
                        return C3397x.m6972b("008ehge]ci(deh");
                    default:
                        return String.valueOf(type);
                }
            }
        } catch (Throwable th2) {
            FlyLog.getInstance().m7936w(th2);
        }
        return C3397x.m6972b("004d:cjWde");
    }

    @SuppressLint({"MissingPermission"})
    public String getNetworkTypeDesensitized() {
        ConnectivityManager connectivityManager;
        NetworkInfo networkInfo = null;
        try {
            if (C3479DH.SyncMtd.checkPermission(C3397x.m6972b("039cd[cbcicjchcbck ieIcicechehehchcjSd!ckecdcdcfhdkdkcgdffhebfefgfihbcgdkebecebfh")) && (connectivityManager = (ConnectivityManager) C3479DH.SyncMtd.getSystemServiceSafe("connectivity")) != null) {
                NetworkInfo networkInfo2 = connectivityManager.getNetworkInfo(1);
                if (networkInfo2 != null && networkInfo2.getState() == NetworkInfo.State.CONNECTED) {
                    String strM6972b = C3397x.m6972b("004 efchdech");
                    FlyLog.getInstance().m7919d("networkInfo: " + networkInfo2, new Object[0]);
                    return strM6972b;
                }
                NetworkInfo networkInfo3 = connectivityManager.getNetworkInfo(0);
                if (networkInfo3 != null && networkInfo3.getState() == NetworkInfo.State.CONNECTED) {
                    String subtypeName = networkInfo3.getSubtypeName();
                    if (C3397x.m6972b("002Sdffi").equalsIgnoreCase(subtypeName)) {
                        String strM6972b2 = C3397x.m6972b("002Vghhc");
                        FlyLog.getInstance().m7919d("networkInfo: " + networkInfo3, new Object[0]);
                        return strM6972b2;
                    }
                    if (C3397x.m6972b("003Sedebfh").equalsIgnoreCase(subtypeName)) {
                        String strM6972b3 = C3397x.m6972b("002Pgkhc");
                        FlyLog.getInstance().m7919d("networkInfo: " + networkInfo3, new Object[0]);
                        return strM6972b3;
                    }
                    if (m8144a(subtypeName)) {
                        String strM6972b4 = C3397x.m6972b("002<iehc");
                        FlyLog.getInstance().m7919d("networkInfo: " + networkInfo3, new Object[0]);
                        return strM6972b4;
                    }
                    if (!m8148b(subtypeName)) {
                        FlyLog.getInstance().m7919d("networkInfo: " + networkInfo3, new Object[0]);
                        return subtypeName;
                    }
                    String strM6972b5 = C3397x.m6972b("002=gdhc");
                    FlyLog.getInstance().m7919d("networkInfo: " + networkInfo3, new Object[0]);
                    return strM6972b5;
                }
                NetworkInfo networkInfo4 = connectivityManager.getNetworkInfo(7);
                if (networkInfo4 != null && networkInfo4.getState() == NetworkInfo.State.CONNECTED) {
                    String strM6972b6 = C3397x.m6972b("009[eeGf*cf%ehFcjcj7hg");
                    FlyLog.getInstance().m7919d("networkInfo: " + networkInfo4, new Object[0]);
                    return strM6972b6;
                }
                NetworkInfo networkInfo5 = connectivityManager.getNetworkInfo(8);
                if (networkInfo5 != null && networkInfo5.getState() == NetworkInfo.State.CONNECTED) {
                    String strM6972b7 = C3397x.m6972b("005=cbcfcecedb");
                    FlyLog.getInstance().m7919d("networkInfo: " + networkInfo5, new Object[0]);
                    return strM6972b7;
                }
                NetworkInfo networkInfo6 = connectivityManager.getNetworkInfo(9);
                if (networkInfo6 != null && networkInfo6.getState() == NetworkInfo.State.CONNECTED) {
                    String strM6972b8 = C3397x.m6972b("008ehgeVci[deh");
                    FlyLog.getInstance().m7919d("networkInfo: " + networkInfo6, new Object[0]);
                    return strM6972b8;
                }
                networkInfo = connectivityManager.getNetworkInfo(6);
                if (networkInfo != null && networkInfo.getState() == NetworkInfo.State.CONNECTED) {
                    String strM6972b9 = C3397x.m6972b("005Kefchce=cAdh");
                    FlyLog.getInstance().m7919d("networkInfo: " + networkInfo, new Object[0]);
                    return strM6972b9;
                }
            }
            FlyLog.getInstance().m7919d("networkInfo: " + networkInfo, new Object[0]);
        } catch (Throwable th2) {
            try {
                FlyLog.getInstance().m7925e(th2);
                FlyLog.getInstance().m7919d("networkInfo: " + ((Object) null), new Object[0]);
            } catch (Throwable th3) {
                FlyLog.getInstance().m7919d("networkInfo: " + ((Object) null), new Object[0]);
                throw th3;
            }
        }
        return C3397x.m6972b("004d]cj[de");
    }

    public NtFetcher(Context context) {
        this.f6051b = context;
        m8140a();
    }

    /* renamed from: b */
    private boolean m8147b(Object obj) {
        Object serviceState;
        if (obj != null && C3479DH.SyncMtd.checkPermission(C3397x.m6972b("035cd2cbcicjchcbckXieQcicechehehchcjQdFckfifhecekcgfkejfgdffhcgdkebecebfh")) && C3479DH.SyncMtd.getOSVersionIntForFly() >= 26) {
            if (CSCenter.getInstance().isPhoneStateDataEnable()) {
                serviceState = ReflectHelper.invokeInstanceMethodNoThrow(obj, C3397x.m6972b("0154diUeh-dk+eYciccchBbeXdk(hche"), null, new Object[0]);
            } else {
                serviceState = CSCenter.getInstance().getServiceState();
            }
            if (serviceState != null && ((Integer) ReflectHelper.invokeInstanceMethodNoThrow(serviceState, C3397x.m6972b("010<di.eh0dfcidk<hche"), 0, new Object[0])).intValue() == 3) {
                return true;
            }
        }
        return false;
    }

    public void recycle() {
        m8154f();
    }

    /* renamed from: b */
    private boolean m8148b(String str) {
        return C3397x.m6972b("004Mddekfhdf").equalsIgnoreCase(str) | ((C3397x.m6972b("004Edcekgbec").equalsIgnoreCase(str) | C3397x.m6972b("004?fhekhcfh").equalsIgnoreCase(str)) | C3397x.m6972b("0042hcfkfidk").equalsIgnoreCase(str));
    }

    /* renamed from: a */
    private boolean m8142a(int i11) {
        Object systemServiceSafe = C3479DH.SyncMtd.getSystemServiceSafe("phone");
        if (systemServiceSafe == null) {
            return false;
        }
        if (m8143a(systemServiceSafe) || m8147b(systemServiceSafe)) {
            return true;
        }
        return m8146b(i11);
    }

    /* renamed from: a */
    private boolean m8143a(Object obj) {
        Object serviceState;
        if (obj != null && C3479DH.SyncMtd.checkPermission(C3397x.m6972b("035cd,cbcicjchcbckWieIcicechehehchcj^d;ckfifhecekcgfkejfgdffhcgdkebecebfh"))) {
            if (CSCenter.getInstance().isPhoneStateDataEnable()) {
                String manufacturerForFly = C3479DH.SyncMtd.getManufacturerForFly();
                serviceState = null;
                if (!TextUtils.isEmpty(manufacturerForFly) && ((manufacturerForFly.contains(C3397x.m6972b("006gBcf@c^ef[ePch")) || manufacturerForFly.contains(C3397x.m6972b("006'ejcf[cZefBe@ch")) || manufacturerForFly.contains(C3397x.m6972b("006[ejdjecfefhdd"))) && C3479DH.SyncMtd.getOSVersionIntForFly() >= 29)) {
                    serviceState = ReflectHelper.invokeInstanceMethodNoThrow(obj, C3397x.m6972b("015Sdi!eh(dk'e2ciccch,beMdkAhche"), null, new Object[0]);
                }
            } else {
                serviceState = CSCenter.getInstance().getServiceState();
            }
            if (serviceState != null && ((Integer) ReflectHelper.invokeInstanceMethodNoThrow(serviceState, C3397x.m6972b("016$di9eh ejefdfXehYefcjcidgebdb_ie"), 0, new Object[0])).intValue() == 20) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    private boolean m8144a(String str) {
        return C3397x.m6972b("005<ejdkfkecfk").equalsIgnoreCase(str) | (((((((C3397x.m6972b("006Kfhfjekfgcgeg").equalsIgnoreCase(str) | C3397x.m6972b("006>fhfjekfgcgec").equalsIgnoreCase(str)) | C3397x.m6972b("005]ejdkekfkec").equalsIgnoreCase(str)) | C3397x.m6972b("004Wejdkfkec").equalsIgnoreCase(str)) | C3397x.m6972b("005Tejdkdjfkec").equalsIgnoreCase(str)) | C3397x.m6972b("004Cdjgbebdk").equalsIgnoreCase(str)) | C3397x.m6972b("005Jfhejfifkek").equalsIgnoreCase(str)) | C3397x.m6972b("006Kfhfjekfgcgei").equalsIgnoreCase(str));
    }
}
