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
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.alipay.sdk.app.PayTask;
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
import com.baidu.mapframework.open.aidl.InterfaceC4437a;
import com.baidu.mapframework.open.aidl.InterfaceC4438b;
import com.baidu.mapsdkplatform.comapi.util.CoordTrans;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.baidu.platform.comapi.verify.SignUtils;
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
import p179d1.C5684o;
import p188dw.C5775b;
import p234i2.AbstractC6021e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mapapi.utils.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4433a {

    /* renamed from: A */
    private static double f12039A = 0.0d;

    /* renamed from: B */
    private static double f12040B = 0.0d;

    /* renamed from: C */
    private static double f12041C = 0.0d;

    /* renamed from: D */
    private static double f12042D = 0.0d;

    /* renamed from: E */
    private static double f12043E = 0.0d;

    /* renamed from: F */
    private static int f12044F = 0;

    /* renamed from: G */
    private static boolean f12045G = false;

    /* renamed from: H */
    private static String f12046H = null;

    /* renamed from: I */
    private static int f12047I = 0;

    /* renamed from: J */
    private static int f12048J = 0;

    /* renamed from: K */
    private static int f12049K = 0;

    /* renamed from: L */
    private static int f12050L = 0;

    /* renamed from: M */
    private static int f12051M = 0;

    /* renamed from: a */
    private static final String f12053a = "com.baidu.mapapi.utils.a";

    /* renamed from: b */
    private static InterfaceC4437a f12054b = null;

    /* renamed from: c */
    private static IComOpenClient f12055c = null;

    /* renamed from: d */
    public static int f12056d = -1;

    /* renamed from: e */
    private static int f12057e;

    /* renamed from: f */
    private static String f12058f;

    /* renamed from: g */
    private static String f12059g;

    /* renamed from: h */
    private static String f12060h;

    /* renamed from: q */
    private static String f12069q;

    /* renamed from: r */
    private static RouteParaOption.EBusStrategyType f12070r;

    /* renamed from: y */
    private static Thread f12077y;

    /* renamed from: z */
    private static int f12078z;

    /* renamed from: i */
    private static List<DispathcPoiData> f12061i = new ArrayList();

    /* renamed from: j */
    private static LatLng f12062j = null;

    /* renamed from: k */
    private static LatLng f12063k = null;

    /* renamed from: l */
    private static String f12064l = null;

    /* renamed from: m */
    private static String f12065m = null;

    /* renamed from: n */
    private static String f12066n = null;

    /* renamed from: o */
    private static String f12067o = null;

    /* renamed from: p */
    private static String f12068p = null;

    /* renamed from: s */
    private static String f12071s = null;

    /* renamed from: t */
    private static String f12072t = null;

    /* renamed from: u */
    private static LatLng f12073u = null;

    /* renamed from: v */
    private static int f12074v = 0;

    /* renamed from: w */
    private static boolean f12075w = false;

    /* renamed from: x */
    private static boolean f12076x = false;

    /* renamed from: N */
    static ServiceConnection f12052N = new b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapapi.utils.a$a */
    public static class a extends InterfaceC4438b.a {

        /* renamed from: a */
        final /* synthetic */ int f12079a;

        public a(int i9) {
            this.f12079a = i9;
        }

        @Override // com.baidu.mapframework.open.aidl.InterfaceC4438b
        /* renamed from: a */
        public void mo11487a(IBinder iBinder) throws RemoteException {
            Log.d(C4433a.f12053a, "onClientReady");
            if (C4433a.f12055c != null) {
                IComOpenClient unused = C4433a.f12055c = null;
            }
            IComOpenClient unused2 = C4433a.f12055c = IComOpenClient.AbstractBinderC4436a.m11498b(iBinder);
            C4433a.m11454a(this.f12079a);
            boolean unused3 = C4433a.f12075w = true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.baidu.mapapi.utils.a$c */
    public static class c implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Context f12081a;

        /* renamed from: b */
        final /* synthetic */ int f12082b;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public c(Context context, int i9) {
            this.f12081a = context;
            this.f12082b = i9;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            long jCurrentTimeMillis = System.currentTimeMillis();
            do {
                if (System.currentTimeMillis() - jCurrentTimeMillis > PayTask.f7964j) {
                    C4433a.m11482j(this.f12081a);
                    C4433a.m11450a(this.f12082b, this.f12081a);
                }
            } while (!C4433a.f12077y.isInterrupted());
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: f */
    private static void m11474f(Context context) {
        Thread thread = f12077y;
        if (thread != null) {
            thread.interrupt();
        }
        StringBuilder sb = new StringBuilder();
        sb.append("baidumap://map/walknavi?");
        if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
            f12062j = CoordTrans.gcjToBaidu(f12062j);
            f12063k = CoordTrans.gcjToBaidu(f12063k);
        }
        if (f12062j == null || f12063k == null) {
            return;
        }
        sb.append("origin=");
        sb.append(f12062j.latitude);
        sb.append(",");
        sb.append(f12062j.longitude);
        if (!TextUtils.isEmpty(f12064l)) {
            sb.append("&origin_uid=");
            sb.append(f12064l);
        }
        sb.append("&destination=");
        sb.append(f12063k.latitude);
        sb.append(",");
        sb.append(f12063k.longitude);
        if (!TextUtils.isEmpty(f12065m)) {
            sb.append("&destination_uid=");
            sb.append(f12065m);
        }
        sb.append("&src=");
        sb.append("sdk_[" + f12058f + "]");
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(sb.toString()));
        intent.setFlags(C5684o.f17438p);
        context.startActivity(intent);
    }

    /* renamed from: g */
    private static void m11476g(Context context) {
        Thread thread = f12077y;
        if (thread != null) {
            thread.interrupt();
        }
        StringBuilder sb = new StringBuilder();
        sb.append("baidumap://map/walknavi?");
        if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
            f12062j = CoordTrans.gcjToBaidu(f12062j);
            f12063k = CoordTrans.gcjToBaidu(f12063k);
        }
        if (f12062j == null || f12063k == null) {
            return;
        }
        sb.append("origin=");
        sb.append(f12062j.latitude);
        sb.append(",");
        sb.append(f12062j.longitude);
        if (!TextUtils.isEmpty(f12064l)) {
            sb.append("&origin_uid=");
            sb.append(f12064l);
        }
        sb.append("&destination=");
        sb.append(f12063k.latitude);
        sb.append(",");
        sb.append(f12063k.longitude);
        if (!TextUtils.isEmpty(f12065m)) {
            sb.append("&destination_uid=");
            sb.append(f12065m);
        }
        sb.append("&mode=");
        sb.append("walking_ar");
        sb.append("&src=");
        sb.append("sdk_[" + f12058f + "]");
        Log.e("test", sb.toString());
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(sb.toString()));
        intent.setFlags(C5684o.f17438p);
        context.startActivity(intent);
    }

    /* renamed from: h */
    private static void m11478h(Context context) {
        Thread thread = f12077y;
        if (thread != null) {
            thread.interrupt();
        }
        StringBuilder sb = new StringBuilder();
        sb.append("baidumap://map/place/detail?");
        sb.append("uid=");
        sb.append(f12071s);
        sb.append("&show_type=");
        sb.append("detail_page");
        sb.append("&src=");
        sb.append("sdk_[" + f12058f + "]");
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(sb.toString()));
        intent.setFlags(C5684o.f17438p);
        context.startActivity(intent);
    }

    /* renamed from: i */
    private static void m11480i(Context context) {
        Thread thread = f12077y;
        if (thread != null) {
            thread.interrupt();
        }
        StringBuilder sb = new StringBuilder();
        sb.append("baidumap://map/nearbysearch?");
        if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
            f12073u = CoordTrans.gcjToBaidu(f12073u);
        }
        sb.append("center=");
        sb.append(f12073u.latitude);
        sb.append(",");
        sb.append(f12073u.longitude);
        sb.append("&query=");
        sb.append(f12072t);
        sb.append("&radius=");
        sb.append(f12074v);
        sb.append("&src=");
        sb.append("sdk_[" + f12058f + "]");
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(sb.toString()));
        intent.setFlags(C5684o.f17438p);
        context.startActivity(intent);
    }

    /* renamed from: j */
    public static void m11482j(Context context) {
        if (f12076x) {
            context.unbindService(f12052N);
            f12076x = false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapapi.utils.a$b */
    public static class b implements ServiceConnection {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.baidu.mapapi.utils.a$b$a */
        public class a extends InterfaceC4438b.a {
            public a() {
            }

            @Override // com.baidu.mapframework.open.aidl.InterfaceC4438b
            /* renamed from: a */
            public void mo11487a(IBinder iBinder) throws RemoteException {
                Log.d(C4433a.f12053a, "onClientReady");
                if (C4433a.f12055c != null) {
                    IComOpenClient unused = C4433a.f12055c = null;
                }
                IComOpenClient unused2 = C4433a.f12055c = IComOpenClient.AbstractBinderC4436a.m11498b(iBinder);
                if (!C4433a.f12075w) {
                    C4433a.m11454a(C4433a.f12056d);
                }
                boolean unused3 = C4433a.f12075w = true;
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            if (C4433a.f12077y != null) {
                C4433a.f12077y.interrupt();
            }
            Log.d(C4433a.f12053a, "onServiceConnected " + componentName);
            try {
                if (C4433a.f12054b != null) {
                    InterfaceC4437a unused = C4433a.f12054b = null;
                }
                InterfaceC4437a unused2 = C4433a.f12054b = InterfaceC4437a.a.m11501b(iBinder);
                C4433a.f12054b.mo11499a(new a());
            } catch (RemoteException e10) {
                Log.d(C4433a.f12053a, "getComOpenClient ", e10);
                if (C4433a.f12054b != null) {
                    InterfaceC4437a unused3 = C4433a.f12054b = null;
                }
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            Log.d(C4433a.f12053a, "onServiceDisconnected " + componentName);
            if (C4433a.f12054b != null) {
                InterfaceC4437a unused = C4433a.f12054b = null;
                boolean unused2 = C4433a.f12076x = false;
            }
        }
    }

    /* renamed from: c */
    private static void m11468c(Context context, int i9) {
        Thread thread = f12077y;
        if (thread != null) {
            thread.interrupt();
        }
        if (i9 == 101) {
            i9 = 3;
        }
        if (i9 == 102) {
            i9 = 4;
        }
        String[] strArr = {"driving", "transit", "walking", "neweng", "truck"};
        StringBuilder sb = new StringBuilder();
        sb.append("baidumap://map/direction?");
        sb.append("origin=");
        if (f12062j != null && SDKInitializer.getCoordType() == CoordType.GCJ02) {
            f12062j = CoordTrans.gcjToBaidu(f12062j);
        }
        if (!TextUtils.isEmpty(f12066n) && f12062j != null) {
            sb.append("name:");
            sb.append(f12066n);
            sb.append("|latlng:");
            sb.append(f12062j.latitude);
            sb.append(",");
            sb.append(f12062j.longitude);
        } else if (TextUtils.isEmpty(f12066n)) {
            LatLng latLng = f12062j;
            if (latLng != null) {
                sb.append(latLng.latitude);
                sb.append(",");
                sb.append(f12062j.longitude);
            }
        } else {
            sb.append(f12066n);
        }
        if (!TextUtils.isEmpty(f12064l)) {
            sb.append("&origin_uid=");
            sb.append(f12064l);
        }
        sb.append("&destination=");
        if (f12063k != null && SDKInitializer.getCoordType() == CoordType.GCJ02) {
            f12063k = CoordTrans.gcjToBaidu(f12063k);
        }
        if (!TextUtils.isEmpty(f12067o) && f12063k != null) {
            sb.append("name:");
            sb.append(f12067o);
            sb.append("|latlng:");
            sb.append(f12063k.latitude);
            sb.append(",");
            sb.append(f12063k.longitude);
        } else if (TextUtils.isEmpty(f12067o)) {
            LatLng latLng2 = f12063k;
            if (latLng2 != null) {
                sb.append(latLng2.latitude);
                sb.append(",");
                sb.append(f12063k.longitude);
            }
        } else {
            sb.append(f12067o);
        }
        if (!TextUtils.isEmpty(f12065m)) {
            sb.append("&destination_uid=");
            sb.append(f12065m);
        }
        sb.append("&mode=");
        sb.append(strArr[i9]);
        sb.append("&target=");
        sb.append("1");
        sb.append("&src=");
        sb.append("sdk_[" + f12058f + "]");
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(sb.toString()));
        intent.setFlags(C5684o.f17438p);
        context.startActivity(intent);
    }

    /* renamed from: d */
    private static void m11471d(Context context) {
        Thread thread = f12077y;
        if (thread != null) {
            thread.interrupt();
        }
        StringBuilder sb = new StringBuilder();
        sb.append("baidumap://map/bikenavi?");
        if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
            f12062j = CoordTrans.gcjToBaidu(f12062j);
            f12063k = CoordTrans.gcjToBaidu(f12063k);
        }
        if (f12062j == null || f12063k == null) {
            return;
        }
        sb.append("origin=");
        sb.append(f12062j.latitude);
        sb.append(",");
        sb.append(f12062j.longitude);
        if (!TextUtils.isEmpty(f12064l)) {
            sb.append("&origin_uid=");
            sb.append(f12064l);
        }
        sb.append("&destination=");
        sb.append(f12063k.latitude);
        sb.append(",");
        sb.append(f12063k.longitude);
        if (!TextUtils.isEmpty(f12065m)) {
            sb.append("&destination_uid=");
            sb.append(f12065m);
        }
        sb.append("&src=");
        sb.append("sdk_[" + f12058f + "]");
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(sb.toString()));
        intent.setFlags(C5684o.f17438p);
        context.startActivity(intent);
    }

    /* renamed from: e */
    private static void m11473e(Context context) {
        Thread thread = f12077y;
        if (thread != null) {
            thread.interrupt();
        }
        StringBuilder sb = new StringBuilder();
        sb.append("baidumap://map/navi?");
        if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
            f12062j = CoordTrans.gcjToBaidu(f12062j);
            f12063k = CoordTrans.gcjToBaidu(f12063k);
        }
        sb.append("origin=");
        sb.append(f12062j.latitude);
        sb.append(",");
        sb.append(f12062j.longitude);
        if (!TextUtils.isEmpty(f12064l)) {
            sb.append("&origin_uid=");
            sb.append(f12064l);
        }
        sb.append("&location=");
        sb.append(f12063k.latitude);
        sb.append(",");
        sb.append(f12063k.longitude);
        if (!TextUtils.isEmpty(f12065m)) {
            sb.append("&destination_uid=");
            sb.append(f12065m);
        }
        sb.append("&src=");
        sb.append("sdk_[" + f12058f + "]");
        if (!TextUtils.isEmpty(f12068p)) {
            sb.append("&viaPoints=");
            sb.append(f12068p);
        }
        sb.append("&type=");
        sb.append(f12069q);
        sb.append("&mode=");
        sb.append("driving");
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(sb.toString()));
        intent.setFlags(C5684o.f17438p);
        context.startActivity(intent);
    }

    /* renamed from: k */
    private static boolean m11484k() {
        String str;
        String strMo11495a;
        try {
            str = f12053a;
            Log.d(str, "callDispatchTakeOutRouteRidingNavi");
            strMo11495a = f12055c.mo11495a("map.android.baidu.mainmap");
        } catch (RemoteException e10) {
            Log.d(f12053a, "callDispatchTakeOut exception", e10);
        }
        if (strMo11495a == null) {
            Log.d(str, "callDispatchTakeOut com not found");
            return false;
        }
        Bundle bundle = new Bundle();
        bundle.putString(TypedValues.AttributesType.S_TARGET, "bikenavi_page");
        Bundle bundle2 = new Bundle();
        bundle2.putString("coord_type", "bd09ll");
        StringBuffer stringBuffer = new StringBuffer();
        if (f12066n != null) {
            stringBuffer.append("name:" + f12066n + "|");
        }
        CoordType coordType = SDKInitializer.getCoordType();
        CoordType coordType2 = CoordType.GCJ02;
        if (coordType == coordType2) {
            f12062j = CoordTrans.gcjToBaidu(f12062j);
        }
        stringBuffer.append(String.format("latlng:%f,%f", Double.valueOf(f12062j.latitude), Double.valueOf(f12062j.longitude)));
        if (!TextUtils.isEmpty(f12064l)) {
            stringBuffer.append("|");
            stringBuffer.append("origin_uid:");
            stringBuffer.append(f12064l);
        }
        StringBuffer stringBuffer2 = new StringBuffer();
        if (f12067o != null) {
            stringBuffer2.append("name:" + f12067o + "|");
        }
        if (SDKInitializer.getCoordType() == coordType2) {
            f12063k = CoordTrans.gcjToBaidu(f12063k);
        }
        stringBuffer2.append(String.format("latlng:%f,%f", Double.valueOf(f12063k.latitude), Double.valueOf(f12063k.longitude)));
        if (!TextUtils.isEmpty(f12065m)) {
            stringBuffer2.append("|");
            stringBuffer2.append("destination_uid:");
            stringBuffer2.append(f12065m);
        }
        bundle2.putString("origin", stringBuffer.toString());
        bundle2.putString("destination", stringBuffer2.toString());
        bundle.putBundle("base_params", bundle2);
        Bundle bundle3 = new Bundle();
        bundle3.putString("launch_from", "sdk_[" + f12058f + "]");
        bundle.putBundle("ext_params", bundle3);
        return f12055c.mo11496a("map.android.baidu.mainmap", strMo11495a, bundle);
    }

    /* renamed from: l */
    private static boolean m11485l() {
        String str;
        String strMo11495a;
        try {
            str = f12053a;
            Log.d(str, "callDispatchTakeOutRouteNavi");
            strMo11495a = f12055c.mo11495a("map.android.baidu.mainmap");
        } catch (Exception e10) {
            Log.d(f12053a, "callDispatchTakeOut exception", e10);
        }
        if (strMo11495a == null) {
            Log.d(str, "callDispatchTakeOut com not found");
            return false;
        }
        Bundle bundle = new Bundle();
        bundle.putString(TypedValues.AttributesType.S_TARGET, "walknavi_page");
        Bundle bundle2 = new Bundle();
        bundle2.putString("coord_type", "bd09ll");
        StringBuffer stringBuffer = new StringBuffer();
        if (f12066n != null) {
            stringBuffer.append("name:" + f12066n + "|");
        }
        CoordType coordType = SDKInitializer.getCoordType();
        CoordType coordType2 = CoordType.GCJ02;
        if (coordType == coordType2) {
            f12062j = CoordTrans.gcjToBaidu(f12062j);
        }
        stringBuffer.append(String.format("latlng:%f,%f", Double.valueOf(f12062j.latitude), Double.valueOf(f12062j.longitude)));
        if (!TextUtils.isEmpty(f12064l)) {
            stringBuffer.append("|");
            stringBuffer.append("origin_uid:");
            stringBuffer.append(f12064l);
        }
        StringBuffer stringBuffer2 = new StringBuffer();
        if (f12067o != null) {
            stringBuffer2.append("name:" + f12067o + "|");
        }
        if (SDKInitializer.getCoordType() == coordType2) {
            f12063k = CoordTrans.gcjToBaidu(f12063k);
        }
        stringBuffer2.append(String.format("latlng:%f,%f", Double.valueOf(f12063k.latitude), Double.valueOf(f12063k.longitude)));
        if (!TextUtils.isEmpty(f12065m)) {
            stringBuffer2.append("|");
            stringBuffer2.append("destination_uid:");
            stringBuffer2.append(f12065m);
        }
        bundle2.putString("origin", stringBuffer.toString());
        bundle2.putString("destination", stringBuffer2.toString());
        bundle.putBundle("base_params", bundle2);
        Bundle bundle3 = new Bundle();
        bundle3.putString("launch_from", "sdk_[" + f12058f + "]");
        bundle.putBundle("ext_params", bundle3);
        return f12055c.mo11496a("map.android.baidu.mainmap", strMo11495a, bundle);
    }

    /* renamed from: b */
    public static boolean m11465b(Context context, int i9) {
        try {
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        if (!SignUtils.verifySign(context)) {
            Log.d(f12053a, "package sign verify failed");
            return false;
        }
        f12075w = false;
        switch (i9) {
            case 0:
                f12056d = 0;
                break;
            case 1:
                f12056d = 1;
                break;
            case 2:
                f12056d = 2;
                break;
            case 3:
                f12056d = 3;
                break;
            case 4:
                f12056d = 4;
                break;
            case 5:
                f12056d = 5;
                break;
            case 6:
                f12056d = 6;
                break;
            case 7:
                f12056d = 7;
                break;
            case 8:
                f12056d = 8;
                break;
            case 9:
                f12056d = 9;
                break;
            default:
                switch (i9) {
                    case 101:
                        f12056d = 101;
                        break;
                    case 102:
                        f12056d = 102;
                        break;
                    case 103:
                        f12056d = 103;
                        break;
                    case 104:
                        f12056d = 104;
                        break;
                }
        }
        if (i9 == 9) {
            f12076x = false;
        }
        InterfaceC4437a interfaceC4437a = f12054b;
        if (interfaceC4437a != null && f12076x) {
            if (f12055c != null) {
                f12075w = true;
                return m11454a(i9);
            }
            interfaceC4437a.mo11499a(new a(i9));
        } else {
            m11451a(context, i9);
        }
        return true;
    }

    /* renamed from: m */
    public static String m11486m() {
        return AppTools.getBaiduMapToken();
    }

    /* renamed from: j */
    private static boolean m11483j() {
        String str;
        String strMo11495a;
        try {
            str = f12053a;
            Log.d(str, "callDispatchTakeOutRouteNavi");
            strMo11495a = f12055c.mo11495a("map.android.baidu.mainmap");
        } catch (RemoteException e10) {
            Log.d(f12053a, "callDispatchTakeOut exception", e10);
        }
        if (strMo11495a != null) {
            Bundle bundle = new Bundle();
            bundle.putString(TypedValues.AttributesType.S_TARGET, "navigation_page");
            Bundle bundle2 = new Bundle();
            bundle2.putString("coord_type", "bd09ll");
            StringBuffer stringBuffer = new StringBuffer();
            if (f12066n != null) {
                stringBuffer.append("name:" + f12066n + "|");
            }
            CoordType coordType = SDKInitializer.getCoordType();
            CoordType coordType2 = CoordType.GCJ02;
            if (coordType == coordType2) {
                f12062j = CoordTrans.gcjToBaidu(f12062j);
            }
            stringBuffer.append(String.format("latlng:%f,%f", Double.valueOf(f12062j.latitude), Double.valueOf(f12062j.longitude)));
            if (!TextUtils.isEmpty(f12064l)) {
                stringBuffer.append("|");
                stringBuffer.append("origin_uid:");
                stringBuffer.append(f12064l);
            }
            StringBuffer stringBuffer2 = new StringBuffer();
            if (f12067o != null) {
                stringBuffer2.append("name:" + f12067o + "|");
            }
            if (SDKInitializer.getCoordType() == coordType2) {
                f12063k = CoordTrans.gcjToBaidu(f12063k);
            }
            stringBuffer2.append(String.format("latlng:%f,%f", Double.valueOf(f12063k.latitude), Double.valueOf(f12063k.longitude)));
            if (!TextUtils.isEmpty(f12065m)) {
                stringBuffer2.append("|");
                stringBuffer2.append("destination_uid:");
                stringBuffer2.append(f12065m);
            }
            bundle2.putString("origin", stringBuffer.toString());
            bundle2.putString("destination", stringBuffer2.toString());
            if (!TextUtils.isEmpty(f12068p)) {
                bundle2.putString("viaPoints", f12068p);
            }
            if (!TextUtils.isEmpty(f12069q)) {
                bundle2.putString("type", f12069q);
            }
            bundle.putBundle("base_params", bundle2);
            Bundle bundle3 = new Bundle();
            bundle3.putString("launch_from", "sdk_[" + f12058f + "]");
            bundle.putBundle("ext_params", bundle3);
            return f12055c.mo11496a("map.android.baidu.mainmap", strMo11495a, bundle);
        }
        Log.d(str, "callDispatchTakeOut com not found");
        return false;
    }

    /* renamed from: a */
    public static boolean m11457a(RouteParaOption routeParaOption, Context context, int i9) {
        m11464b(routeParaOption, context, i9);
        return m11465b(context, i9);
    }

    /* renamed from: a */
    public static boolean m11456a(PoiParaOption poiParaOption, Context context, int i9) {
        m11463b(poiParaOption, context, i9);
        return m11465b(context, i9);
    }

    /* renamed from: a */
    public static boolean m11455a(NaviParaOption naviParaOption, Context context, int i9) throws JSONException {
        m11462b(naviParaOption, context, i9);
        return m11465b(context, i9);
    }

    /* renamed from: a */
    public static boolean m11458a(List<DispathcPoiData> list, Context context, int i9) {
        m11453a(list, context);
        return m11465b(context, i9);
    }

    /* renamed from: h */
    private static boolean m11479h() {
        try {
            String str = f12053a;
            Log.d(str, "callDispatchTakeOutPoiNearbySearch");
            String strMo11495a = f12055c.mo11495a("map.android.baidu.mainmap");
            if (strMo11495a != null) {
                Bundle bundle = new Bundle();
                bundle.putString(TypedValues.AttributesType.S_TARGET, "poi_search_page");
                Bundle bundle2 = new Bundle();
                String str2 = f12072t;
                if (str2 != null) {
                    bundle2.putString("search_key", str2);
                } else {
                    bundle2.putString("search_key", "");
                }
                LatLng latLng = f12073u;
                if (latLng != null) {
                    bundle2.putInt("center_pt_x", (int) CoordUtil.ll2mc(latLng).getLongitudeE6());
                    bundle2.putInt("center_pt_y", (int) CoordUtil.ll2mc(f12073u).getLatitudeE6());
                } else {
                    bundle2.putString("search_key", "");
                }
                int i9 = f12074v;
                if (i9 != 0) {
                    bundle2.putInt("search_radius", i9);
                } else {
                    bundle2.putInt("search_radius", 1000);
                }
                bundle2.putBoolean("is_direct_search", true);
                bundle2.putBoolean("is_direct_area_search", true);
                bundle.putBundle("base_params", bundle2);
                Bundle bundle3 = new Bundle();
                bundle3.putString("launch_from", "sdk_[" + f12058f + "]");
                bundle.putBundle("ext_params", bundle3);
                return f12055c.mo11496a("map.android.baidu.mainmap", strMo11495a, bundle);
            }
            Log.d(str, "callDispatchTakeOut com not found");
            return false;
        } catch (RemoteException e10) {
            Log.d(f12053a, "callDispatchTakeOut exception", e10);
            return false;
        }
    }

    /* renamed from: a */
    public static boolean m11454a(int i9) {
        if (i9 != 101 && i9 != 102) {
            switch (i9) {
                case 0:
                case 1:
                case 2:
                    break;
                case 3:
                    return m11477g();
                case 4:
                    return m11479h();
                case 5:
                    return m11483j();
                case 6:
                    return m11475f();
                case 7:
                    return m11485l();
                case 8:
                    return m11484k();
                default:
                    return false;
            }
        }
        return m11481i();
    }

    /* renamed from: i */
    private static boolean m11481i() {
        String str;
        String strMo11495a;
        try {
            str = f12053a;
            Log.d(str, "callDispatchTakeOutRoute");
            strMo11495a = f12055c.mo11495a("map.android.baidu.mainmap");
        } catch (RemoteException e10) {
            Log.d(f12053a, "callDispatchTakeOut exception", e10);
        }
        if (strMo11495a != null) {
            Bundle bundle = new Bundle();
            bundle.putString(TypedValues.AttributesType.S_TARGET, "route_search_page");
            Bundle bundle2 = new Bundle();
            if (f12057e == 102) {
                f12057e = 7;
            }
            bundle2.putInt("route_type", f12057e);
            bundle2.putInt("bus_strategy", f12070r.ordinal());
            bundle2.putInt("cross_city_bus_strategy", 5);
            if (f12062j != null) {
                bundle2.putInt("start_type", 1);
                bundle2.putInt("start_longitude", (int) CoordUtil.ll2mc(f12062j).getLongitudeE6());
                bundle2.putInt("start_latitude", (int) CoordUtil.ll2mc(f12062j).getLatitudeE6());
            } else {
                bundle2.putInt("start_type", 2);
                bundle2.putInt("start_longitude", 0);
                bundle2.putInt("start_latitude", 0);
            }
            String str2 = f12066n;
            if (str2 != null) {
                bundle2.putString("start_keyword", str2);
            } else {
                bundle2.putString("start_keyword", "地图上的点");
            }
            bundle2.putString("start_uid", f12064l);
            if (f12063k != null) {
                bundle2.putInt("end_type", 1);
                bundle2.putInt("end_longitude", (int) CoordUtil.ll2mc(f12063k).getLongitudeE6());
                bundle2.putInt("end_latitude", (int) CoordUtil.ll2mc(f12063k).getLatitudeE6());
            } else {
                bundle2.putInt("end_type", 2);
                bundle2.putInt("end_longitude", 0);
                bundle2.putInt("end_latitude", 0);
            }
            String str3 = f12067o;
            if (str3 != null) {
                bundle2.putString("end_keyword", str3);
            } else {
                bundle2.putString("end_keyword", "地图上的点");
            }
            bundle2.putString("end_uid", f12065m);
            bundle.putBundle("base_params", bundle2);
            Bundle bundle3 = new Bundle();
            bundle3.putString("launch_from", "sdk_[" + f12058f + "]");
            bundle.putBundle("ext_params", bundle3);
            return f12055c.mo11496a("map.android.baidu.mainmap", strMo11495a, bundle);
        }
        Log.d(str, "callDispatchTakeOut com not found");
        return false;
    }

    /* renamed from: a */
    public static void m11450a(int i9, Context context) {
        if (i9 != 0 && i9 != 1 && i9 != 2) {
            if (i9 == 3) {
                m11478h(context);
                return;
            }
            if (i9 == 4) {
                m11480i(context);
                return;
            }
            if (i9 == 5) {
                m11473e(context);
                return;
            }
            if (i9 == 7) {
                m11474f(context);
                return;
            }
            if (i9 == 8) {
                m11471d(context);
                return;
            }
            if (i9 != 9) {
                switch (i9) {
                    case 103:
                        m11461b(context);
                        break;
                    case 104:
                        m11467c(context);
                        break;
                }
                return;
            }
            m11476g(context);
            return;
        }
        m11468c(context, i9);
    }

    /* renamed from: f */
    private static boolean m11475f() throws JSONException {
        List<DispathcPoiData> list = f12061i;
        if (list != null && list.size() > 0) {
            try {
                String str = f12053a;
                Log.d(str, "callDispatchPoiToBaiduMap");
                String strMo11495a = f12055c.mo11495a("map.android.baidu.mainmap");
                if (strMo11495a != null) {
                    Bundle bundle = new Bundle();
                    bundle.putString(TypedValues.AttributesType.S_TARGET, "favorite_page");
                    Bundle bundle2 = new Bundle();
                    JSONArray jSONArray = new JSONArray();
                    int i9 = 0;
                    for (int i10 = 0; i10 < f12061i.size(); i10++) {
                        if (f12061i.get(i10).name != null && !f12061i.get(i10).name.equals("") && f12061i.get(i10).f12087pt != null) {
                            JSONObject jSONObject = new JSONObject();
                            try {
                                jSONObject.put("name", f12061i.get(i10).name);
                                GeoPoint geoPointLl2mc = CoordUtil.ll2mc(f12061i.get(i10).f12087pt);
                                jSONObject.put(MapBundleKey.MapObjKey.OBJ_SL_PTX, geoPointLl2mc.getLongitudeE6());
                                jSONObject.put(MapBundleKey.MapObjKey.OBJ_SL_PTY, geoPointLl2mc.getLatitudeE6());
                                jSONObject.put("addr", f12061i.get(i10).addr);
                                jSONObject.put("uid", f12061i.get(i10).uid);
                                i9++;
                                jSONArray.put(jSONObject);
                            } catch (JSONException e10) {
                                e10.printStackTrace();
                            }
                        }
                    }
                    if (i9 == 0) {
                        return false;
                    }
                    bundle2.putString(AbstractC6021e.f18737m, jSONArray.toString());
                    bundle2.putString(TypedValues.TransitionType.S_FROM, f12059g);
                    bundle2.putString("pkg", f12058f);
                    bundle2.putString("cls", f12060h);
                    bundle2.putInt(C5775b.c.f18062d, i9);
                    bundle.putBundle("base_params", bundle2);
                    Bundle bundle3 = new Bundle();
                    bundle3.putString("launch_from", "sdk_[" + f12058f + "]");
                    bundle.putBundle("ext_params", bundle3);
                    return f12055c.mo11496a("map.android.baidu.mainmap", strMo11495a, bundle);
                }
                Log.d(str, "callDispatchPoiToBaiduMap com not found");
            } catch (RemoteException e11) {
                Log.d(f12053a, "callDispatchPoiToBaiduMap exception", e11);
            }
        }
        return false;
    }

    /* renamed from: g */
    private static boolean m11477g() {
        try {
            String str = f12053a;
            Log.d(str, "callDispatchTakeOutPoiDetials");
            String strMo11495a = f12055c.mo11495a("map.android.baidu.mainmap");
            if (strMo11495a != null) {
                Bundle bundle = new Bundle();
                bundle.putString(TypedValues.AttributesType.S_TARGET, "request_poi_detail_page");
                Bundle bundle2 = new Bundle();
                String str2 = f12071s;
                if (str2 != null) {
                    bundle2.putString("uid", str2);
                } else {
                    bundle2.putString("uid", "");
                }
                bundle.putBundle("base_params", bundle2);
                Bundle bundle3 = new Bundle();
                bundle3.putString("launch_from", "sdk_[" + f12058f + "]");
                bundle.putBundle("ext_params", bundle3);
                return f12055c.mo11496a("map.android.baidu.mainmap", strMo11495a, bundle);
            }
            Log.d(str, "callDispatchTakeOut com not found");
            return false;
        } catch (RemoteException e10) {
            Log.d(f12053a, "callDispatchTakeOut exception", e10);
            return false;
        }
    }

    /* renamed from: b */
    private static void m11461b(Context context) {
        Thread thread = f12077y;
        if (thread != null) {
            thread.interrupt();
        }
        StringBuilder sb = new StringBuilder();
        sb.append("baidumap://map/navi?");
        if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
            f12062j = CoordTrans.gcjToBaidu(f12062j);
            f12063k = CoordTrans.gcjToBaidu(f12063k);
        }
        sb.append("origin=");
        sb.append(f12062j.latitude);
        sb.append(",");
        sb.append(f12062j.longitude);
        if (!TextUtils.isEmpty(f12064l)) {
            sb.append("&origin_uid=");
            sb.append(f12064l);
        }
        sb.append("&location=");
        sb.append(f12063k.latitude);
        sb.append(",");
        sb.append(f12063k.longitude);
        if (!TextUtils.isEmpty(f12065m)) {
            sb.append("&destination_uid=");
            sb.append(f12065m);
        }
        sb.append("&src=");
        sb.append("sdk_[" + f12058f + "]");
        if (!TextUtils.isEmpty(f12068p)) {
            sb.append("&viaPoints=");
            sb.append(f12068p);
        }
        sb.append("&type=");
        sb.append(f12069q);
        sb.append("&mode=");
        sb.append("neweng");
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(sb.toString()));
        intent.setFlags(C5684o.f17438p);
        context.startActivity(intent);
    }

    /* renamed from: a */
    private static void m11451a(Context context, int i9) {
        Intent intent = new Intent();
        String strM11486m = m11486m();
        if (strM11486m == null) {
            return;
        }
        intent.putExtra("api_token", strM11486m);
        intent.setAction("com.baidu.map.action.OPEN_SERVICE");
        intent.setPackage("com.baidu.BaiduMap");
        if (i9 != 9) {
            f12076x = context.bindService(intent, f12052N, 1);
        }
        if (f12076x) {
            Thread thread = new Thread(new c(context, i9));
            f12077y = thread;
            thread.setDaemon(true);
            f12077y.start();
            return;
        }
        Log.e("baidumapsdk", "bind service failed，call openapi");
        m11450a(i9, context);
    }

    /* renamed from: a */
    private static void m11452a(TruckNaviOption truckNaviOption) throws JSONException {
        f12078z = 0;
        f12039A = 0.0d;
        f12040B = 0.0d;
        f12041C = 0.0d;
        f12042D = 0.0d;
        f12043E = 0.0d;
        f12044F = 0;
        f12045G = false;
        f12046H = null;
        f12047I = 0;
        f12048J = 0;
        f12049K = 0;
        f12050L = 0;
        f12051M = 0;
        if (truckNaviOption.getNaviRoutePolicy() != null) {
            f12069q = truckNaviOption.getNaviRoutePolicy();
        }
        JSONArray wayPoint = truckNaviOption.getWayPoint();
        if (wayPoint != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("viaPoints", wayPoint);
                try {
                    f12068p = URLEncoder.encode(jSONObject.toString(), "utf-8");
                } catch (UnsupportedEncodingException e10) {
                    e10.printStackTrace();
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        f12078z = truckNaviOption.getTruckType();
        f12039A = truckNaviOption.getHeight();
        f12040B = truckNaviOption.getWidth();
        f12041C = truckNaviOption.getWeight();
        f12042D = truckNaviOption.getLength();
        f12043E = truckNaviOption.getAxleWeight();
        f12044F = truckNaviOption.getAxleCount();
        f12045G = truckNaviOption.getIsTrailer();
        f12046H = truckNaviOption.getPlateNumber();
        f12047I = truckNaviOption.getPlateColor();
        f12048J = truckNaviOption.getDisplacement();
        f12049K = truckNaviOption.getPowerType();
        f12050L = truckNaviOption.getEmissionLimit();
        f12051M = truckNaviOption.getLoadWeight();
    }

    /* renamed from: c */
    private static void m11467c(Context context) {
        Thread thread = f12077y;
        if (thread != null) {
            thread.interrupt();
        }
        StringBuilder sb = new StringBuilder();
        sb.append("baidumap://map/truck/navigation?");
        if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
            f12063k = CoordTrans.gcjToBaidu(f12063k);
        }
        sb.append("location=");
        sb.append(f12063k.latitude);
        sb.append(",");
        sb.append(f12063k.longitude);
        if (!TextUtils.isEmpty(f12064l)) {
            sb.append("&origin_uid=");
            sb.append(f12064l);
        }
        if (!TextUtils.isEmpty(f12065m)) {
            sb.append("&destination_uid=");
            sb.append(f12065m);
        }
        sb.append("&src=");
        sb.append("sdk_[" + f12058f + "]");
        if (!TextUtils.isEmpty(f12068p)) {
            sb.append("&viaPoints=");
            sb.append(f12068p);
        }
        sb.append("&type=");
        sb.append(f12069q);
        int i9 = f12078z;
        if (i9 > 0 && i9 <= 4) {
            sb.append("&truck_type=");
            sb.append(f12078z);
            double d10 = f12039A;
            if (d10 > 0.0d && d10 <= 10.0d) {
                sb.append("&height=");
                sb.append(f12039A);
                double d11 = f12040B;
                if (d11 > 0.0d && d11 <= 5.0d) {
                    sb.append("&width=");
                    sb.append(f12040B);
                    double d12 = f12041C;
                    if (d12 > 0.0d && d12 <= 100.0d) {
                        sb.append("&weight=");
                        sb.append(f12041C);
                        double d13 = f12042D;
                        if (d13 > 0.0d && d13 <= 25.0d) {
                            sb.append("&length=");
                            sb.append(f12042D);
                            double d14 = f12043E;
                            if (d14 >= 0.0d && d14 <= 100.0d) {
                                sb.append("&axle_weight=");
                                sb.append(f12043E);
                            }
                            int i10 = f12044F;
                            if (i10 > 1 && i10 <= 8) {
                                sb.append("&axle_count=");
                                sb.append(f12044F);
                                if (f12045G) {
                                    sb.append("&is_trailer=");
                                    sb.append(1);
                                } else {
                                    sb.append("&is_trailer=");
                                    sb.append(0);
                                }
                                if (!TextUtils.isEmpty(f12046H)) {
                                    if (f12046H.length() != 7 && f12046H.length() != 8) {
                                        throw new IllegalArgumentException("BDMapSDKException: plateNumber error Please fill in the correct license plate");
                                    }
                                    sb.append("&plate_number=");
                                    sb.append(f12046H);
                                    int i11 = f12047I;
                                    if (i11 >= 0 && i11 <= 4) {
                                        sb.append("&plate_color=");
                                        sb.append(f12047I);
                                    }
                                    if (f12048J > 0) {
                                        sb.append("&displacement=");
                                        sb.append(f12048J);
                                    }
                                    int i12 = f12049K;
                                    if (i12 > 0 && i12 <= 4) {
                                        sb.append("&power_type=");
                                        sb.append(f12049K);
                                        int i13 = f12050L;
                                        if (i13 >= 0 && i13 <= 6) {
                                            sb.append("&emission_limit=");
                                            sb.append(f12050L);
                                            int i14 = f12051M;
                                            if (i14 > 0 && i14 <= 100) {
                                                sb.append("&load_weight=");
                                                sb.append(f12051M);
                                                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(sb.toString()));
                                                intent.setFlags(C5684o.f17438p);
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
    private static void m11464b(RouteParaOption routeParaOption, Context context, int i9) {
        f12066n = null;
        f12062j = null;
        f12067o = null;
        f12063k = null;
        f12064l = null;
        f12065m = null;
        f12058f = context.getPackageName();
        if (routeParaOption.getStartPoint() != null) {
            f12062j = routeParaOption.getStartPoint();
        }
        if (routeParaOption.getEndPoint() != null) {
            f12063k = routeParaOption.getEndPoint();
        }
        if (routeParaOption.getStartName() != null) {
            f12066n = routeParaOption.getStartName();
        }
        if (routeParaOption.getEndName() != null) {
            f12067o = routeParaOption.getEndName();
        }
        if (!TextUtils.isEmpty(routeParaOption.getStartPoiId())) {
            f12064l = routeParaOption.getStartPoiId();
        }
        if (!TextUtils.isEmpty(routeParaOption.getEndPoiId())) {
            f12065m = routeParaOption.getEndPoiId();
        }
        if (routeParaOption.getBusStrategyType() != null) {
            f12070r = routeParaOption.getBusStrategyType();
        }
        if (i9 == 0) {
            f12057e = 0;
            return;
        }
        if (i9 == 1) {
            f12057e = 1;
            return;
        }
        if (i9 == 2) {
            f12057e = 2;
        } else if (i9 == 101) {
            f12057e = 101;
        } else {
            if (i9 != 102) {
                return;
            }
            f12057e = 102;
        }
    }

    /* renamed from: a */
    private static void m11453a(List<DispathcPoiData> list, Context context) {
        f12058f = context.getPackageName();
        f12059g = m11449a(context);
        f12060h = "";
        List<DispathcPoiData> list2 = f12061i;
        if (list2 != null) {
            list2.clear();
        }
        Iterator<DispathcPoiData> it = list.iterator();
        while (it.hasNext()) {
            f12061i.add(it.next());
        }
    }

    /* renamed from: b */
    private static void m11463b(PoiParaOption poiParaOption, Context context, int i9) {
        f12071s = null;
        f12072t = null;
        f12073u = null;
        f12074v = 0;
        f12058f = context.getPackageName();
        if (poiParaOption.getUid() != null) {
            f12071s = poiParaOption.getUid();
        }
        if (poiParaOption.getKey() != null) {
            f12072t = poiParaOption.getKey();
        }
        if (poiParaOption.getCenter() != null) {
            f12073u = poiParaOption.getCenter();
        }
        if (poiParaOption.getRadius() != 0) {
            f12074v = poiParaOption.getRadius();
        }
    }

    /* renamed from: a */
    public static String m11449a(Context context) throws PackageManager.NameNotFoundException {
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
    private static void m11462b(NaviParaOption naviParaOption, Context context, int i9) throws JSONException {
        f12058f = context.getPackageName();
        f12066n = null;
        f12062j = null;
        f12067o = null;
        f12063k = null;
        f12068p = null;
        f12064l = null;
        f12065m = null;
        if (naviParaOption.getStartPoint() != null) {
            f12062j = naviParaOption.getStartPoint();
        }
        if (naviParaOption.getEndPoint() != null) {
            f12063k = naviParaOption.getEndPoint();
        }
        if (naviParaOption.getStartName() != null) {
            f12066n = naviParaOption.getStartName();
        }
        if (naviParaOption.getEndName() != null) {
            f12067o = naviParaOption.getEndName();
        }
        if (!TextUtils.isEmpty(naviParaOption.getStartUid())) {
            f12064l = naviParaOption.getStartUid();
        }
        if (!TextUtils.isEmpty(naviParaOption.getEndUid())) {
            f12065m = naviParaOption.getEndUid();
        }
        if (naviParaOption.getNaviRoutePolicy() != null) {
            f12069q = naviParaOption.getNaviRoutePolicy();
        }
        JSONArray wayPoint = naviParaOption.getWayPoint();
        if (wayPoint != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("viaPoints", wayPoint);
                try {
                    f12068p = URLEncoder.encode(jSONObject.toString(), "utf-8");
                } catch (UnsupportedEncodingException e10) {
                    e10.printStackTrace();
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        if (naviParaOption instanceof TruckNaviOption) {
            m11452a((TruckNaviOption) naviParaOption);
        }
    }
}
