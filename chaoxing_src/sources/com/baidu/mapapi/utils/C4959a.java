package com.baidu.mapapi.utils;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.baidu.mapapi.CoordType;
import com.baidu.mapapi.SDKInitializer;
import com.baidu.mapapi.common.AppTools;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.navi.NaviParaOption;
import com.baidu.mapapi.navi.TruckNaviOption;
import com.baidu.mapapi.utils.poi.DispathcPoiData;
import com.baidu.mapapi.utils.poi.PoiParaOption;
import com.baidu.mapapi.utils.route.RouteParaOption;
import com.baidu.mapframework.open.aidl.IComOpenClient;
import com.baidu.mapframework.open.aidl.InterfaceC4963a;
import com.baidu.mapframework.open.aidl.InterfaceC4964b;
import com.baidu.mapsdkplatform.comapi.util.CoordTrans;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.baidu.platform.comapi.verify.SignUtils;
import com.ksyun.media.streamer.logstats.StatsConstant;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p1133ys.C41761b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mapapi.utils.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4959a {

    /* renamed from: A */
    private static double f13766A = 0.0d;

    /* renamed from: B */
    private static double f13767B = 0.0d;

    /* renamed from: C */
    private static double f13768C = 0.0d;

    /* renamed from: D */
    private static double f13769D = 0.0d;

    /* renamed from: E */
    private static double f13770E = 0.0d;

    /* renamed from: F */
    private static int f13771F = 0;

    /* renamed from: G */
    private static boolean f13772G = false;

    /* renamed from: H */
    private static String f13773H = null;

    /* renamed from: I */
    private static int f13774I = 0;

    /* renamed from: J */
    private static int f13775J = 0;

    /* renamed from: K */
    private static int f13776K = 0;

    /* renamed from: L */
    private static int f13777L = 0;

    /* renamed from: M */
    private static int f13778M = 0;

    /* renamed from: a */
    private static final String f13780a = "com.baidu.mapapi.utils.a";

    /* renamed from: b */
    private static InterfaceC4963a f13781b = null;

    /* renamed from: c */
    private static IComOpenClient f13782c = null;

    /* renamed from: d */
    public static int f13783d = -1;

    /* renamed from: e */
    private static int f13784e;

    /* renamed from: f */
    private static String f13785f;

    /* renamed from: g */
    private static String f13786g;

    /* renamed from: h */
    private static String f13787h;

    /* renamed from: q */
    private static String f13796q;

    /* renamed from: r */
    private static RouteParaOption.EBusStrategyType f13797r;

    /* renamed from: y */
    private static Thread f13804y;

    /* renamed from: z */
    private static int f13805z;

    /* renamed from: i */
    private static List<DispathcPoiData> f13788i = new ArrayList();

    /* renamed from: j */
    private static LatLng f13789j = null;

    /* renamed from: k */
    private static LatLng f13790k = null;

    /* renamed from: l */
    private static String f13791l = null;

    /* renamed from: m */
    private static String f13792m = null;

    /* renamed from: n */
    private static String f13793n = null;

    /* renamed from: o */
    private static String f13794o = null;

    /* renamed from: p */
    private static String f13795p = null;

    /* renamed from: s */
    private static String f13798s = null;

    /* renamed from: t */
    private static String f13799t = null;

    /* renamed from: u */
    private static LatLng f13800u = null;

    /* renamed from: v */
    private static int f13801v = 0;

    /* renamed from: w */
    private static boolean f13802w = false;

    /* renamed from: x */
    private static boolean f13803x = false;

    /* renamed from: N */
    static ServiceConnection f13779N = new b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapapi.utils.a$a */
    public static class a extends InterfaceC4964b.a {

        /* renamed from: a */
        final /* synthetic */ int f13806a;

        public a(int i11) {
            this.f13806a = i11;
        }

        @Override // com.baidu.mapframework.open.aidl.InterfaceC4964b
        /* renamed from: a */
        public void mo14768a(IBinder iBinder) throws RemoteException {
            Log.d(C4959a.f13780a, "onClientReady");
            if (C4959a.f13782c != null) {
                IComOpenClient unused = C4959a.f13782c = null;
            }
            IComOpenClient unused2 = C4959a.f13782c = IComOpenClient.AbstractBinderC4962a.m14779b(iBinder);
            C4959a.m14735a(this.f13806a);
            boolean unused3 = C4959a.f13802w = true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.baidu.mapapi.utils.a$c */
    public static class c implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Context f13808a;

        /* renamed from: b */
        final /* synthetic */ int f13809b;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public c(Context context, int i11) {
            this.f13808a = context;
            this.f13809b = i11;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            long jCurrentTimeMillis = System.currentTimeMillis();
            do {
                if (System.currentTimeMillis() - jCurrentTimeMillis > 3000) {
                    C4959a.m14763j(this.f13808a);
                    C4959a.m14731a(this.f13809b, this.f13808a);
                }
            } while (!C4959a.f13804y.isInterrupted());
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: f */
    private static void m14755f(Context context) {
        Thread thread = f13804y;
        if (thread != null) {
            thread.interrupt();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("baidumap://map/walknavi?");
        if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
            f13789j = CoordTrans.gcjToBaidu(f13789j);
            f13790k = CoordTrans.gcjToBaidu(f13790k);
        }
        if (f13789j == null || f13790k == null) {
            return;
        }
        sb2.append("origin=");
        sb2.append(f13789j.latitude);
        sb2.append(",");
        sb2.append(f13789j.longitude);
        if (!TextUtils.isEmpty(f13791l)) {
            sb2.append("&origin_uid=");
            sb2.append(f13791l);
        }
        sb2.append("&destination=");
        sb2.append(f13790k.latitude);
        sb2.append(",");
        sb2.append(f13790k.longitude);
        if (!TextUtils.isEmpty(f13792m)) {
            sb2.append("&destination_uid=");
            sb2.append(f13792m);
        }
        sb2.append("&src=");
        sb2.append("sdk_[" + f13785f + "]");
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(sb2.toString()));
        intent.setFlags(268435456);
        context.startActivity(intent);
    }

    /* renamed from: g */
    private static void m14757g(Context context) {
        Thread thread = f13804y;
        if (thread != null) {
            thread.interrupt();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("baidumap://map/walknavi?");
        if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
            f13789j = CoordTrans.gcjToBaidu(f13789j);
            f13790k = CoordTrans.gcjToBaidu(f13790k);
        }
        if (f13789j == null || f13790k == null) {
            return;
        }
        sb2.append("origin=");
        sb2.append(f13789j.latitude);
        sb2.append(",");
        sb2.append(f13789j.longitude);
        if (!TextUtils.isEmpty(f13791l)) {
            sb2.append("&origin_uid=");
            sb2.append(f13791l);
        }
        sb2.append("&destination=");
        sb2.append(f13790k.latitude);
        sb2.append(",");
        sb2.append(f13790k.longitude);
        if (!TextUtils.isEmpty(f13792m)) {
            sb2.append("&destination_uid=");
            sb2.append(f13792m);
        }
        sb2.append("&mode=");
        sb2.append("walking_ar");
        sb2.append("&src=");
        sb2.append("sdk_[" + f13785f + "]");
        Log.e("test", sb2.toString());
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(sb2.toString()));
        intent.setFlags(268435456);
        context.startActivity(intent);
    }

    /* renamed from: h */
    private static void m14759h(Context context) {
        Thread thread = f13804y;
        if (thread != null) {
            thread.interrupt();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("baidumap://map/place/detail?");
        sb2.append("uid=");
        sb2.append(f13798s);
        sb2.append("&show_type=");
        sb2.append("detail_page");
        sb2.append("&src=");
        sb2.append("sdk_[" + f13785f + "]");
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(sb2.toString()));
        intent.setFlags(268435456);
        context.startActivity(intent);
    }

    /* renamed from: i */
    private static void m14761i(Context context) {
        Thread thread = f13804y;
        if (thread != null) {
            thread.interrupt();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("baidumap://map/nearbysearch?");
        if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
            f13800u = CoordTrans.gcjToBaidu(f13800u);
        }
        sb2.append("center=");
        sb2.append(f13800u.latitude);
        sb2.append(",");
        sb2.append(f13800u.longitude);
        sb2.append("&query=");
        sb2.append(f13799t);
        sb2.append("&radius=");
        sb2.append(f13801v);
        sb2.append("&src=");
        sb2.append("sdk_[" + f13785f + "]");
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(sb2.toString()));
        intent.setFlags(268435456);
        context.startActivity(intent);
    }

    /* renamed from: j */
    public static void m14763j(Context context) {
        if (f13803x) {
            context.unbindService(f13779N);
            f13803x = false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapapi.utils.a$b */
    public static class b implements ServiceConnection {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.baidu.mapapi.utils.a$b$a */
        public class a extends InterfaceC4964b.a {
            public a() {
            }

            @Override // com.baidu.mapframework.open.aidl.InterfaceC4964b
            /* renamed from: a */
            public void mo14768a(IBinder iBinder) throws RemoteException {
                Log.d(C4959a.f13780a, "onClientReady");
                if (C4959a.f13782c != null) {
                    IComOpenClient unused = C4959a.f13782c = null;
                }
                IComOpenClient unused2 = C4959a.f13782c = IComOpenClient.AbstractBinderC4962a.m14779b(iBinder);
                if (!C4959a.f13802w) {
                    C4959a.m14735a(C4959a.f13783d);
                }
                boolean unused3 = C4959a.f13802w = true;
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            if (C4959a.f13804y != null) {
                C4959a.f13804y.interrupt();
            }
            Log.d(C4959a.f13780a, "onServiceConnected " + componentName);
            try {
                if (C4959a.f13781b != null) {
                    InterfaceC4963a unused = C4959a.f13781b = null;
                }
                InterfaceC4963a unused2 = C4959a.f13781b = InterfaceC4963a.a.m14782b(iBinder);
                C4959a.f13781b.mo14780a(new a());
            } catch (RemoteException e11) {
                Log.d(C4959a.f13780a, "getComOpenClient ", e11);
                if (C4959a.f13781b != null) {
                    InterfaceC4963a unused3 = C4959a.f13781b = null;
                }
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            Log.d(C4959a.f13780a, "onServiceDisconnected " + componentName);
            if (C4959a.f13781b != null) {
                InterfaceC4963a unused = C4959a.f13781b = null;
                boolean unused2 = C4959a.f13803x = false;
            }
        }
    }

    /* renamed from: c */
    private static void m14749c(Context context, int i11) {
        Thread thread = f13804y;
        if (thread != null) {
            thread.interrupt();
        }
        if (i11 == 101) {
            i11 = 3;
        }
        if (i11 == 102) {
            i11 = 4;
        }
        String[] strArr = {"driving", "transit", "walking", "neweng", "truck"};
        StringBuilder sb2 = new StringBuilder();
        sb2.append("baidumap://map/direction?");
        sb2.append("origin=");
        if (f13789j != null && SDKInitializer.getCoordType() == CoordType.GCJ02) {
            f13789j = CoordTrans.gcjToBaidu(f13789j);
        }
        if (!TextUtils.isEmpty(f13793n) && f13789j != null) {
            sb2.append("name:");
            sb2.append(f13793n);
            sb2.append("|latlng:");
            sb2.append(f13789j.latitude);
            sb2.append(",");
            sb2.append(f13789j.longitude);
        } else if (TextUtils.isEmpty(f13793n)) {
            LatLng latLng = f13789j;
            if (latLng != null) {
                sb2.append(latLng.latitude);
                sb2.append(",");
                sb2.append(f13789j.longitude);
            }
        } else {
            sb2.append(f13793n);
        }
        if (!TextUtils.isEmpty(f13791l)) {
            sb2.append("&origin_uid=");
            sb2.append(f13791l);
        }
        sb2.append("&destination=");
        if (f13790k != null && SDKInitializer.getCoordType() == CoordType.GCJ02) {
            f13790k = CoordTrans.gcjToBaidu(f13790k);
        }
        if (!TextUtils.isEmpty(f13794o) && f13790k != null) {
            sb2.append("name:");
            sb2.append(f13794o);
            sb2.append("|latlng:");
            sb2.append(f13790k.latitude);
            sb2.append(",");
            sb2.append(f13790k.longitude);
        } else if (TextUtils.isEmpty(f13794o)) {
            LatLng latLng2 = f13790k;
            if (latLng2 != null) {
                sb2.append(latLng2.latitude);
                sb2.append(",");
                sb2.append(f13790k.longitude);
            }
        } else {
            sb2.append(f13794o);
        }
        if (!TextUtils.isEmpty(f13792m)) {
            sb2.append("&destination_uid=");
            sb2.append(f13792m);
        }
        sb2.append("&mode=");
        sb2.append(strArr[i11]);
        sb2.append("&target=");
        sb2.append("1");
        sb2.append("&src=");
        sb2.append("sdk_[" + f13785f + "]");
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(sb2.toString()));
        intent.setFlags(268435456);
        context.startActivity(intent);
    }

    /* renamed from: d */
    private static void m14752d(Context context) {
        Thread thread = f13804y;
        if (thread != null) {
            thread.interrupt();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("baidumap://map/bikenavi?");
        if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
            f13789j = CoordTrans.gcjToBaidu(f13789j);
            f13790k = CoordTrans.gcjToBaidu(f13790k);
        }
        if (f13789j == null || f13790k == null) {
            return;
        }
        sb2.append("origin=");
        sb2.append(f13789j.latitude);
        sb2.append(",");
        sb2.append(f13789j.longitude);
        if (!TextUtils.isEmpty(f13791l)) {
            sb2.append("&origin_uid=");
            sb2.append(f13791l);
        }
        sb2.append("&destination=");
        sb2.append(f13790k.latitude);
        sb2.append(",");
        sb2.append(f13790k.longitude);
        if (!TextUtils.isEmpty(f13792m)) {
            sb2.append("&destination_uid=");
            sb2.append(f13792m);
        }
        sb2.append("&src=");
        sb2.append("sdk_[" + f13785f + "]");
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(sb2.toString()));
        intent.setFlags(268435456);
        context.startActivity(intent);
    }

    /* renamed from: e */
    private static void m14754e(Context context) {
        Thread thread = f13804y;
        if (thread != null) {
            thread.interrupt();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("baidumap://map/navi?");
        if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
            f13789j = CoordTrans.gcjToBaidu(f13789j);
            f13790k = CoordTrans.gcjToBaidu(f13790k);
        }
        sb2.append("origin=");
        sb2.append(f13789j.latitude);
        sb2.append(",");
        sb2.append(f13789j.longitude);
        if (!TextUtils.isEmpty(f13791l)) {
            sb2.append("&origin_uid=");
            sb2.append(f13791l);
        }
        sb2.append("&location=");
        sb2.append(f13790k.latitude);
        sb2.append(",");
        sb2.append(f13790k.longitude);
        if (!TextUtils.isEmpty(f13792m)) {
            sb2.append("&destination_uid=");
            sb2.append(f13792m);
        }
        sb2.append("&src=");
        sb2.append("sdk_[" + f13785f + "]");
        if (!TextUtils.isEmpty(f13795p)) {
            sb2.append("&viaPoints=");
            sb2.append(f13795p);
        }
        sb2.append("&type=");
        sb2.append(f13796q);
        sb2.append("&mode=");
        sb2.append("driving");
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(sb2.toString()));
        intent.setFlags(268435456);
        context.startActivity(intent);
    }

    /* renamed from: k */
    private static boolean m14765k() {
        String str;
        String strMo14776a;
        try {
            str = f13780a;
            Log.d(str, "callDispatchTakeOutRouteRidingNavi");
            strMo14776a = f13782c.mo14776a("map.android.baidu.mainmap");
        } catch (RemoteException e11) {
            Log.d(f13780a, "callDispatchTakeOut exception", e11);
        }
        if (strMo14776a == null) {
            Log.d(str, "callDispatchTakeOut com not found");
            return false;
        }
        Bundle bundle = new Bundle();
        bundle.putString("target", "bikenavi_page");
        Bundle bundle2 = new Bundle();
        bundle2.putString("coord_type", "bd09ll");
        StringBuffer stringBuffer = new StringBuffer();
        if (f13793n != null) {
            stringBuffer.append("name:" + f13793n + "|");
        }
        CoordType coordType = SDKInitializer.getCoordType();
        CoordType coordType2 = CoordType.GCJ02;
        if (coordType == coordType2) {
            f13789j = CoordTrans.gcjToBaidu(f13789j);
        }
        stringBuffer.append(String.format("latlng:%f,%f", Double.valueOf(f13789j.latitude), Double.valueOf(f13789j.longitude)));
        if (!TextUtils.isEmpty(f13791l)) {
            stringBuffer.append("|");
            stringBuffer.append("origin_uid:");
            stringBuffer.append(f13791l);
        }
        StringBuffer stringBuffer2 = new StringBuffer();
        if (f13794o != null) {
            stringBuffer2.append("name:" + f13794o + "|");
        }
        if (SDKInitializer.getCoordType() == coordType2) {
            f13790k = CoordTrans.gcjToBaidu(f13790k);
        }
        stringBuffer2.append(String.format("latlng:%f,%f", Double.valueOf(f13790k.latitude), Double.valueOf(f13790k.longitude)));
        if (!TextUtils.isEmpty(f13792m)) {
            stringBuffer2.append("|");
            stringBuffer2.append("destination_uid:");
            stringBuffer2.append(f13792m);
        }
        bundle2.putString("origin", stringBuffer.toString());
        bundle2.putString(C41761b.f151458f, stringBuffer2.toString());
        bundle.putBundle("base_params", bundle2);
        Bundle bundle3 = new Bundle();
        bundle3.putString("launch_from", "sdk_[" + f13785f + "]");
        bundle.putBundle("ext_params", bundle3);
        return f13782c.mo14777a("map.android.baidu.mainmap", strMo14776a, bundle);
    }

    /* renamed from: l */
    private static boolean m14766l() {
        String str;
        String strMo14776a;
        try {
            str = f13780a;
            Log.d(str, "callDispatchTakeOutRouteNavi");
            strMo14776a = f13782c.mo14776a("map.android.baidu.mainmap");
        } catch (Exception e11) {
            Log.d(f13780a, "callDispatchTakeOut exception", e11);
        }
        if (strMo14776a == null) {
            Log.d(str, "callDispatchTakeOut com not found");
            return false;
        }
        Bundle bundle = new Bundle();
        bundle.putString("target", "walknavi_page");
        Bundle bundle2 = new Bundle();
        bundle2.putString("coord_type", "bd09ll");
        StringBuffer stringBuffer = new StringBuffer();
        if (f13793n != null) {
            stringBuffer.append("name:" + f13793n + "|");
        }
        CoordType coordType = SDKInitializer.getCoordType();
        CoordType coordType2 = CoordType.GCJ02;
        if (coordType == coordType2) {
            f13789j = CoordTrans.gcjToBaidu(f13789j);
        }
        stringBuffer.append(String.format("latlng:%f,%f", Double.valueOf(f13789j.latitude), Double.valueOf(f13789j.longitude)));
        if (!TextUtils.isEmpty(f13791l)) {
            stringBuffer.append("|");
            stringBuffer.append("origin_uid:");
            stringBuffer.append(f13791l);
        }
        StringBuffer stringBuffer2 = new StringBuffer();
        if (f13794o != null) {
            stringBuffer2.append("name:" + f13794o + "|");
        }
        if (SDKInitializer.getCoordType() == coordType2) {
            f13790k = CoordTrans.gcjToBaidu(f13790k);
        }
        stringBuffer2.append(String.format("latlng:%f,%f", Double.valueOf(f13790k.latitude), Double.valueOf(f13790k.longitude)));
        if (!TextUtils.isEmpty(f13792m)) {
            stringBuffer2.append("|");
            stringBuffer2.append("destination_uid:");
            stringBuffer2.append(f13792m);
        }
        bundle2.putString("origin", stringBuffer.toString());
        bundle2.putString(C41761b.f151458f, stringBuffer2.toString());
        bundle.putBundle("base_params", bundle2);
        Bundle bundle3 = new Bundle();
        bundle3.putString("launch_from", "sdk_[" + f13785f + "]");
        bundle.putBundle("ext_params", bundle3);
        return f13782c.mo14777a("map.android.baidu.mainmap", strMo14776a, bundle);
    }

    /* renamed from: b */
    public static boolean m14746b(Context context, int i11) {
        try {
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        if (!SignUtils.verifySign(context)) {
            Log.d(f13780a, "package sign verify failed");
            return false;
        }
        f13802w = false;
        switch (i11) {
            case 0:
                f13783d = 0;
                break;
            case 1:
                f13783d = 1;
                break;
            case 2:
                f13783d = 2;
                break;
            case 3:
                f13783d = 3;
                break;
            case 4:
                f13783d = 4;
                break;
            case 5:
                f13783d = 5;
                break;
            case 6:
                f13783d = 6;
                break;
            case 7:
                f13783d = 7;
                break;
            case 8:
                f13783d = 8;
                break;
            case 9:
                f13783d = 9;
                break;
            default:
                switch (i11) {
                    case 101:
                        f13783d = 101;
                        break;
                    case 102:
                        f13783d = 102;
                        break;
                    case 103:
                        f13783d = 103;
                        break;
                    case 104:
                        f13783d = 104;
                        break;
                }
        }
        if (i11 == 9) {
            f13803x = false;
        }
        InterfaceC4963a interfaceC4963a = f13781b;
        if (interfaceC4963a != null && f13803x) {
            if (f13782c != null) {
                f13802w = true;
                return m14735a(i11);
            }
            interfaceC4963a.mo14780a(new a(i11));
        } else {
            m14732a(context, i11);
        }
        return true;
    }

    /* renamed from: m */
    public static String m14767m() {
        return AppTools.getBaiduMapToken();
    }

    /* renamed from: j */
    private static boolean m14764j() {
        String str;
        String strMo14776a;
        try {
            str = f13780a;
            Log.d(str, "callDispatchTakeOutRouteNavi");
            strMo14776a = f13782c.mo14776a("map.android.baidu.mainmap");
        } catch (RemoteException e11) {
            Log.d(f13780a, "callDispatchTakeOut exception", e11);
        }
        if (strMo14776a != null) {
            Bundle bundle = new Bundle();
            bundle.putString("target", "navigation_page");
            Bundle bundle2 = new Bundle();
            bundle2.putString("coord_type", "bd09ll");
            StringBuffer stringBuffer = new StringBuffer();
            if (f13793n != null) {
                stringBuffer.append("name:" + f13793n + "|");
            }
            CoordType coordType = SDKInitializer.getCoordType();
            CoordType coordType2 = CoordType.GCJ02;
            if (coordType == coordType2) {
                f13789j = CoordTrans.gcjToBaidu(f13789j);
            }
            stringBuffer.append(String.format("latlng:%f,%f", Double.valueOf(f13789j.latitude), Double.valueOf(f13789j.longitude)));
            if (!TextUtils.isEmpty(f13791l)) {
                stringBuffer.append("|");
                stringBuffer.append("origin_uid:");
                stringBuffer.append(f13791l);
            }
            StringBuffer stringBuffer2 = new StringBuffer();
            if (f13794o != null) {
                stringBuffer2.append("name:" + f13794o + "|");
            }
            if (SDKInitializer.getCoordType() == coordType2) {
                f13790k = CoordTrans.gcjToBaidu(f13790k);
            }
            stringBuffer2.append(String.format("latlng:%f,%f", Double.valueOf(f13790k.latitude), Double.valueOf(f13790k.longitude)));
            if (!TextUtils.isEmpty(f13792m)) {
                stringBuffer2.append("|");
                stringBuffer2.append("destination_uid:");
                stringBuffer2.append(f13792m);
            }
            bundle2.putString("origin", stringBuffer.toString());
            bundle2.putString(C41761b.f151458f, stringBuffer2.toString());
            if (!TextUtils.isEmpty(f13795p)) {
                bundle2.putString("viaPoints", f13795p);
            }
            if (!TextUtils.isEmpty(f13796q)) {
                bundle2.putString("type", f13796q);
            }
            bundle.putBundle("base_params", bundle2);
            Bundle bundle3 = new Bundle();
            bundle3.putString("launch_from", "sdk_[" + f13785f + "]");
            bundle.putBundle("ext_params", bundle3);
            return f13782c.mo14777a("map.android.baidu.mainmap", strMo14776a, bundle);
        }
        Log.d(str, "callDispatchTakeOut com not found");
        return false;
    }

    /* renamed from: a */
    public static boolean m14738a(RouteParaOption routeParaOption, Context context, int i11) {
        m14745b(routeParaOption, context, i11);
        return m14746b(context, i11);
    }

    /* renamed from: a */
    public static boolean m14737a(PoiParaOption poiParaOption, Context context, int i11) {
        m14744b(poiParaOption, context, i11);
        return m14746b(context, i11);
    }

    /* renamed from: a */
    public static boolean m14736a(NaviParaOption naviParaOption, Context context, int i11) {
        m14743b(naviParaOption, context, i11);
        return m14746b(context, i11);
    }

    /* renamed from: a */
    public static boolean m14739a(List<DispathcPoiData> list, Context context, int i11) {
        m14734a(list, context);
        return m14746b(context, i11);
    }

    /* renamed from: h */
    private static boolean m14760h() {
        try {
            String str = f13780a;
            Log.d(str, "callDispatchTakeOutPoiNearbySearch");
            String strMo14776a = f13782c.mo14776a("map.android.baidu.mainmap");
            if (strMo14776a != null) {
                Bundle bundle = new Bundle();
                bundle.putString("target", "poi_search_page");
                Bundle bundle2 = new Bundle();
                String str2 = f13799t;
                if (str2 != null) {
                    bundle2.putString("search_key", str2);
                } else {
                    bundle2.putString("search_key", "");
                }
                LatLng latLng = f13800u;
                if (latLng != null) {
                    bundle2.putInt("center_pt_x", (int) CoordUtil.ll2mc(latLng).getLongitudeE6());
                    bundle2.putInt("center_pt_y", (int) CoordUtil.ll2mc(f13800u).getLatitudeE6());
                } else {
                    bundle2.putString("search_key", "");
                }
                int i11 = f13801v;
                if (i11 != 0) {
                    bundle2.putInt("search_radius", i11);
                } else {
                    bundle2.putInt("search_radius", 1000);
                }
                bundle2.putBoolean("is_direct_search", true);
                bundle2.putBoolean("is_direct_area_search", true);
                bundle.putBundle("base_params", bundle2);
                Bundle bundle3 = new Bundle();
                bundle3.putString("launch_from", "sdk_[" + f13785f + "]");
                bundle.putBundle("ext_params", bundle3);
                return f13782c.mo14777a("map.android.baidu.mainmap", strMo14776a, bundle);
            }
            Log.d(str, "callDispatchTakeOut com not found");
            return false;
        } catch (RemoteException e11) {
            Log.d(f13780a, "callDispatchTakeOut exception", e11);
            return false;
        }
    }

    /* renamed from: a */
    public static boolean m14735a(int i11) {
        if (i11 != 101 && i11 != 102) {
            switch (i11) {
                case 0:
                case 1:
                case 2:
                    break;
                case 3:
                    return m14758g();
                case 4:
                    return m14760h();
                case 5:
                    return m14764j();
                case 6:
                    return m14756f();
                case 7:
                    return m14766l();
                case 8:
                    return m14765k();
                default:
                    return false;
            }
        }
        return m14762i();
    }

    /* renamed from: i */
    private static boolean m14762i() {
        String str;
        String strMo14776a;
        try {
            str = f13780a;
            Log.d(str, "callDispatchTakeOutRoute");
            strMo14776a = f13782c.mo14776a("map.android.baidu.mainmap");
        } catch (RemoteException e11) {
            Log.d(f13780a, "callDispatchTakeOut exception", e11);
        }
        if (strMo14776a != null) {
            Bundle bundle = new Bundle();
            bundle.putString("target", "route_search_page");
            Bundle bundle2 = new Bundle();
            if (f13784e == 102) {
                f13784e = 7;
            }
            bundle2.putInt("route_type", f13784e);
            bundle2.putInt("bus_strategy", f13797r.ordinal());
            bundle2.putInt("cross_city_bus_strategy", 5);
            if (f13789j != null) {
                bundle2.putInt("start_type", 1);
                bundle2.putInt("start_longitude", (int) CoordUtil.ll2mc(f13789j).getLongitudeE6());
                bundle2.putInt("start_latitude", (int) CoordUtil.ll2mc(f13789j).getLatitudeE6());
            } else {
                bundle2.putInt("start_type", 2);
                bundle2.putInt("start_longitude", 0);
                bundle2.putInt("start_latitude", 0);
            }
            String str2 = f13793n;
            if (str2 != null) {
                bundle2.putString("start_keyword", str2);
            } else {
                bundle2.putString("start_keyword", "地图上的点");
            }
            bundle2.putString("start_uid", f13791l);
            if (f13790k != null) {
                bundle2.putInt(StatsConstant.END_TYPE, 1);
                bundle2.putInt("end_longitude", (int) CoordUtil.ll2mc(f13790k).getLongitudeE6());
                bundle2.putInt("end_latitude", (int) CoordUtil.ll2mc(f13790k).getLatitudeE6());
            } else {
                bundle2.putInt(StatsConstant.END_TYPE, 2);
                bundle2.putInt("end_longitude", 0);
                bundle2.putInt("end_latitude", 0);
            }
            String str3 = f13794o;
            if (str3 != null) {
                bundle2.putString("end_keyword", str3);
            } else {
                bundle2.putString("end_keyword", "地图上的点");
            }
            bundle2.putString("end_uid", f13792m);
            bundle.putBundle("base_params", bundle2);
            Bundle bundle3 = new Bundle();
            bundle3.putString("launch_from", "sdk_[" + f13785f + "]");
            bundle.putBundle("ext_params", bundle3);
            return f13782c.mo14777a("map.android.baidu.mainmap", strMo14776a, bundle);
        }
        Log.d(str, "callDispatchTakeOut com not found");
        return false;
    }

    /* renamed from: a */
    public static void m14731a(int i11, Context context) {
        if (i11 != 0 && i11 != 1 && i11 != 2) {
            if (i11 == 3) {
                m14759h(context);
                return;
            }
            if (i11 == 4) {
                m14761i(context);
                return;
            }
            if (i11 == 5) {
                m14754e(context);
                return;
            }
            if (i11 == 7) {
                m14755f(context);
                return;
            }
            if (i11 == 8) {
                m14752d(context);
                return;
            }
            if (i11 != 9) {
                switch (i11) {
                    case 103:
                        m14742b(context);
                        break;
                    case 104:
                        m14748c(context);
                        break;
                }
                return;
            }
            m14757g(context);
            return;
        }
        m14749c(context, i11);
    }

    /* renamed from: f */
    private static boolean m14756f() {
        List<DispathcPoiData> list = f13788i;
        if (list != null && list.size() > 0) {
            try {
                String str = f13780a;
                Log.d(str, "callDispatchPoiToBaiduMap");
                String strMo14776a = f13782c.mo14776a("map.android.baidu.mainmap");
                if (strMo14776a != null) {
                    Bundle bundle = new Bundle();
                    bundle.putString("target", "favorite_page");
                    Bundle bundle2 = new Bundle();
                    JSONArray jSONArray = new JSONArray();
                    int i11 = 0;
                    for (int i12 = 0; i12 < f13788i.size(); i12++) {
                        if (f13788i.get(i12).name != null && !f13788i.get(i12).name.equals("") && f13788i.get(i12).f13814pt != null) {
                            JSONObject jSONObject = new JSONObject();
                            try {
                                jSONObject.put("name", f13788i.get(i12).name);
                                GeoPoint geoPointLl2mc = CoordUtil.ll2mc(f13788i.get(i12).f13814pt);
                                jSONObject.put(MapBundleKey.MapObjKey.OBJ_SL_PTX, geoPointLl2mc.getLongitudeE6());
                                jSONObject.put(MapBundleKey.MapObjKey.OBJ_SL_PTY, geoPointLl2mc.getLatitudeE6());
                                jSONObject.put("addr", f13788i.get(i12).addr);
                                jSONObject.put("uid", f13788i.get(i12).uid);
                                i11++;
                                jSONArray.put(jSONObject);
                            } catch (JSONException e11) {
                                e11.printStackTrace();
                            }
                        }
                    }
                    if (i11 == 0) {
                        return false;
                    }
                    bundle2.putString("data", jSONArray.toString());
                    bundle2.putString("from", f13786g);
                    bundle2.putString("pkg", f13785f);
                    bundle2.putString("cls", f13787h);
                    bundle2.putInt("count", i11);
                    bundle.putBundle("base_params", bundle2);
                    Bundle bundle3 = new Bundle();
                    bundle3.putString("launch_from", "sdk_[" + f13785f + "]");
                    bundle.putBundle("ext_params", bundle3);
                    return f13782c.mo14777a("map.android.baidu.mainmap", strMo14776a, bundle);
                }
                Log.d(str, "callDispatchPoiToBaiduMap com not found");
            } catch (RemoteException e12) {
                Log.d(f13780a, "callDispatchPoiToBaiduMap exception", e12);
            }
        }
        return false;
    }

    /* renamed from: g */
    private static boolean m14758g() {
        try {
            String str = f13780a;
            Log.d(str, "callDispatchTakeOutPoiDetials");
            String strMo14776a = f13782c.mo14776a("map.android.baidu.mainmap");
            if (strMo14776a != null) {
                Bundle bundle = new Bundle();
                bundle.putString("target", "request_poi_detail_page");
                Bundle bundle2 = new Bundle();
                String str2 = f13798s;
                if (str2 != null) {
                    bundle2.putString("uid", str2);
                } else {
                    bundle2.putString("uid", "");
                }
                bundle.putBundle("base_params", bundle2);
                Bundle bundle3 = new Bundle();
                bundle3.putString("launch_from", "sdk_[" + f13785f + "]");
                bundle.putBundle("ext_params", bundle3);
                return f13782c.mo14777a("map.android.baidu.mainmap", strMo14776a, bundle);
            }
            Log.d(str, "callDispatchTakeOut com not found");
            return false;
        } catch (RemoteException e11) {
            Log.d(f13780a, "callDispatchTakeOut exception", e11);
            return false;
        }
    }

    /* renamed from: b */
    private static void m14742b(Context context) {
        Thread thread = f13804y;
        if (thread != null) {
            thread.interrupt();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("baidumap://map/navi?");
        if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
            f13789j = CoordTrans.gcjToBaidu(f13789j);
            f13790k = CoordTrans.gcjToBaidu(f13790k);
        }
        sb2.append("origin=");
        sb2.append(f13789j.latitude);
        sb2.append(",");
        sb2.append(f13789j.longitude);
        if (!TextUtils.isEmpty(f13791l)) {
            sb2.append("&origin_uid=");
            sb2.append(f13791l);
        }
        sb2.append("&location=");
        sb2.append(f13790k.latitude);
        sb2.append(",");
        sb2.append(f13790k.longitude);
        if (!TextUtils.isEmpty(f13792m)) {
            sb2.append("&destination_uid=");
            sb2.append(f13792m);
        }
        sb2.append("&src=");
        sb2.append("sdk_[" + f13785f + "]");
        if (!TextUtils.isEmpty(f13795p)) {
            sb2.append("&viaPoints=");
            sb2.append(f13795p);
        }
        sb2.append("&type=");
        sb2.append(f13796q);
        sb2.append("&mode=");
        sb2.append("neweng");
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(sb2.toString()));
        intent.setFlags(268435456);
        context.startActivity(intent);
    }

    /* renamed from: a */
    private static void m14732a(Context context, int i11) {
        Intent intent = new Intent();
        String strM14767m = m14767m();
        if (strM14767m == null) {
            return;
        }
        intent.putExtra("api_token", strM14767m);
        intent.setAction("com.baidu.map.action.OPEN_SERVICE");
        intent.setPackage("com.baidu.BaiduMap");
        if (i11 != 9) {
            f13803x = context.bindService(intent, f13779N, 1);
        }
        if (f13803x) {
            Thread thread = new Thread(new c(context, i11));
            f13804y = thread;
            thread.setDaemon(true);
            f13804y.start();
            return;
        }
        Log.e("baidumapsdk", "bind service failed，call openapi");
        m14731a(i11, context);
    }

    /* renamed from: a */
    private static void m14733a(TruckNaviOption truckNaviOption) {
        f13805z = 0;
        f13766A = 0.0d;
        f13767B = 0.0d;
        f13768C = 0.0d;
        f13769D = 0.0d;
        f13770E = 0.0d;
        f13771F = 0;
        f13772G = false;
        f13773H = null;
        f13774I = 0;
        f13775J = 0;
        f13776K = 0;
        f13777L = 0;
        f13778M = 0;
        if (truckNaviOption.getNaviRoutePolicy() != null) {
            f13796q = truckNaviOption.getNaviRoutePolicy();
        }
        JSONArray wayPoint = truckNaviOption.getWayPoint();
        if (wayPoint != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("viaPoints", wayPoint);
                try {
                    f13795p = URLEncoder.encode(jSONObject.toString(), "utf-8");
                } catch (UnsupportedEncodingException e11) {
                    e11.printStackTrace();
                }
            } catch (Exception e12) {
                e12.printStackTrace();
            }
        }
        f13805z = truckNaviOption.getTruckType();
        f13766A = truckNaviOption.getHeight();
        f13767B = truckNaviOption.getWidth();
        f13768C = truckNaviOption.getWeight();
        f13769D = truckNaviOption.getLength();
        f13770E = truckNaviOption.getAxleWeight();
        f13771F = truckNaviOption.getAxleCount();
        f13772G = truckNaviOption.getIsTrailer();
        f13773H = truckNaviOption.getPlateNumber();
        f13774I = truckNaviOption.getPlateColor();
        f13775J = truckNaviOption.getDisplacement();
        f13776K = truckNaviOption.getPowerType();
        f13777L = truckNaviOption.getEmissionLimit();
        f13778M = truckNaviOption.getLoadWeight();
    }

    /* renamed from: c */
    private static void m14748c(Context context) {
        Thread thread = f13804y;
        if (thread != null) {
            thread.interrupt();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("baidumap://map/truck/navigation?");
        if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
            f13790k = CoordTrans.gcjToBaidu(f13790k);
        }
        sb2.append("location=");
        sb2.append(f13790k.latitude);
        sb2.append(",");
        sb2.append(f13790k.longitude);
        if (!TextUtils.isEmpty(f13791l)) {
            sb2.append("&origin_uid=");
            sb2.append(f13791l);
        }
        if (!TextUtils.isEmpty(f13792m)) {
            sb2.append("&destination_uid=");
            sb2.append(f13792m);
        }
        sb2.append("&src=");
        sb2.append("sdk_[" + f13785f + "]");
        if (!TextUtils.isEmpty(f13795p)) {
            sb2.append("&viaPoints=");
            sb2.append(f13795p);
        }
        sb2.append("&type=");
        sb2.append(f13796q);
        int i11 = f13805z;
        if (i11 > 0 && i11 <= 4) {
            sb2.append("&truck_type=");
            sb2.append(f13805z);
            double d11 = f13766A;
            if (d11 > 0.0d && d11 <= 10.0d) {
                sb2.append("&height=");
                sb2.append(f13766A);
                double d12 = f13767B;
                if (d12 > 0.0d && d12 <= 5.0d) {
                    sb2.append("&width=");
                    sb2.append(f13767B);
                    double d13 = f13768C;
                    if (d13 > 0.0d && d13 <= 100.0d) {
                        sb2.append("&weight=");
                        sb2.append(f13768C);
                        double d14 = f13769D;
                        if (d14 > 0.0d && d14 <= 25.0d) {
                            sb2.append("&length=");
                            sb2.append(f13769D);
                            double d15 = f13770E;
                            if (d15 >= 0.0d && d15 <= 100.0d) {
                                sb2.append("&axle_weight=");
                                sb2.append(f13770E);
                            }
                            int i12 = f13771F;
                            if (i12 > 1 && i12 <= 8) {
                                sb2.append("&axle_count=");
                                sb2.append(f13771F);
                                if (f13772G) {
                                    sb2.append("&is_trailer=");
                                    sb2.append(1);
                                } else {
                                    sb2.append("&is_trailer=");
                                    sb2.append(0);
                                }
                                if (!TextUtils.isEmpty(f13773H)) {
                                    if (f13773H.length() != 7 && f13773H.length() != 8) {
                                        throw new IllegalArgumentException("BDMapSDKException: plateNumber error Please fill in the correct license plate");
                                    }
                                    sb2.append("&plate_number=");
                                    sb2.append(f13773H);
                                    int i13 = f13774I;
                                    if (i13 >= 0 && i13 <= 4) {
                                        sb2.append("&plate_color=");
                                        sb2.append(f13774I);
                                    }
                                    if (f13775J > 0) {
                                        sb2.append("&displacement=");
                                        sb2.append(f13775J);
                                    }
                                    int i14 = f13776K;
                                    if (i14 > 0 && i14 <= 4) {
                                        sb2.append("&power_type=");
                                        sb2.append(f13776K);
                                        int i15 = f13777L;
                                        if (i15 >= 0 && i15 <= 6) {
                                            sb2.append("&emission_limit=");
                                            sb2.append(f13777L);
                                            int i16 = f13778M;
                                            if (i16 > 0 && i16 <= 100) {
                                                sb2.append("&load_weight=");
                                                sb2.append(f13778M);
                                                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(sb2.toString()));
                                                intent.setFlags(268435456);
                                                context.startActivity(intent);
                                                return;
                                            }
                                            throw new IllegalArgumentException("BDMapSDKException: loadWeight Must be between 1 and 100");
                                        }
                                        throw new IllegalArgumentException("BDMapSDKException: emissionLimit Must be between 0 and 6");
                                    }
                                    throw new IllegalArgumentException("BDMapSDKException: powerType Must be between 1 and 4");
                                }
                                throw new IllegalArgumentException("BDMapSDKException: plateNumber Can not be null");
                            }
                            throw new IllegalArgumentException("BDMapSDKException: axleCount Must be between 2 and 8");
                        }
                        throw new IllegalArgumentException("BDMapSDKException: length Must be between 1 and 25");
                    }
                    throw new IllegalArgumentException("BDMapSDKException: weight Must be between 1 and 100");
                }
                throw new IllegalArgumentException("BDMapSDKException: width Must be between 1 and 5");
            }
            throw new IllegalArgumentException("BDMapSDKException: height Must be between 1 and 10");
        }
        throw new IllegalArgumentException("BDMapSDKException: truckType Must be between 1 and 4");
    }

    /* renamed from: b */
    private static void m14745b(RouteParaOption routeParaOption, Context context, int i11) {
        f13793n = null;
        f13789j = null;
        f13794o = null;
        f13790k = null;
        f13791l = null;
        f13792m = null;
        f13785f = context.getPackageName();
        if (routeParaOption.getStartPoint() != null) {
            f13789j = routeParaOption.getStartPoint();
        }
        if (routeParaOption.getEndPoint() != null) {
            f13790k = routeParaOption.getEndPoint();
        }
        if (routeParaOption.getStartName() != null) {
            f13793n = routeParaOption.getStartName();
        }
        if (routeParaOption.getEndName() != null) {
            f13794o = routeParaOption.getEndName();
        }
        if (!TextUtils.isEmpty(routeParaOption.getStartPoiId())) {
            f13791l = routeParaOption.getStartPoiId();
        }
        if (!TextUtils.isEmpty(routeParaOption.getEndPoiId())) {
            f13792m = routeParaOption.getEndPoiId();
        }
        if (routeParaOption.getBusStrategyType() != null) {
            f13797r = routeParaOption.getBusStrategyType();
        }
        if (i11 == 0) {
            f13784e = 0;
            return;
        }
        if (i11 == 1) {
            f13784e = 1;
            return;
        }
        if (i11 == 2) {
            f13784e = 2;
        } else if (i11 == 101) {
            f13784e = 101;
        } else {
            if (i11 != 102) {
                return;
            }
            f13784e = 102;
        }
    }

    /* renamed from: a */
    private static void m14734a(List<DispathcPoiData> list, Context context) {
        f13785f = context.getPackageName();
        f13786g = m14730a(context);
        f13787h = "";
        List<DispathcPoiData> list2 = f13788i;
        if (list2 != null) {
            list2.clear();
        }
        Iterator<DispathcPoiData> it = list.iterator();
        while (it.hasNext()) {
            f13788i.add(it.next());
        }
    }

    /* renamed from: b */
    private static void m14744b(PoiParaOption poiParaOption, Context context, int i11) {
        f13798s = null;
        f13799t = null;
        f13800u = null;
        f13801v = 0;
        f13785f = context.getPackageName();
        if (poiParaOption.getUid() != null) {
            f13798s = poiParaOption.getUid();
        }
        if (poiParaOption.getKey() != null) {
            f13799t = poiParaOption.getKey();
        }
        if (poiParaOption.getCenter() != null) {
            f13800u = poiParaOption.getCenter();
        }
        if (poiParaOption.getRadius() != 0) {
            f13801v = poiParaOption.getRadius();
        }
    }

    /* renamed from: a */
    public static String m14730a(Context context) throws PackageManager.NameNotFoundException {
        PackageManager packageManager;
        ApplicationInfo applicationInfo = null;
        try {
            packageManager = context.getPackageManager();
            try {
                applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 0);
            } catch (PackageManager.NameNotFoundException unused) {
            }
        } catch (PackageManager.NameNotFoundException unused2) {
            packageManager = null;
        }
        return (String) packageManager.getApplicationLabel(applicationInfo);
    }

    /* renamed from: b */
    private static void m14743b(NaviParaOption naviParaOption, Context context, int i11) {
        f13785f = context.getPackageName();
        f13793n = null;
        f13789j = null;
        f13794o = null;
        f13790k = null;
        f13795p = null;
        f13791l = null;
        f13792m = null;
        if (naviParaOption.getStartPoint() != null) {
            f13789j = naviParaOption.getStartPoint();
        }
        if (naviParaOption.getEndPoint() != null) {
            f13790k = naviParaOption.getEndPoint();
        }
        if (naviParaOption.getStartName() != null) {
            f13793n = naviParaOption.getStartName();
        }
        if (naviParaOption.getEndName() != null) {
            f13794o = naviParaOption.getEndName();
        }
        if (!TextUtils.isEmpty(naviParaOption.getStartUid())) {
            f13791l = naviParaOption.getStartUid();
        }
        if (!TextUtils.isEmpty(naviParaOption.getEndUid())) {
            f13792m = naviParaOption.getEndUid();
        }
        if (naviParaOption.getNaviRoutePolicy() != null) {
            f13796q = naviParaOption.getNaviRoutePolicy();
        }
        JSONArray wayPoint = naviParaOption.getWayPoint();
        if (wayPoint != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("viaPoints", wayPoint);
                try {
                    f13795p = URLEncoder.encode(jSONObject.toString(), "utf-8");
                } catch (UnsupportedEncodingException e11) {
                    e11.printStackTrace();
                }
            } catch (Exception e12) {
                e12.printStackTrace();
            }
        }
        if (naviParaOption instanceof TruckNaviOption) {
            m14733a((TruckNaviOption) naviParaOption);
        }
    }
}
