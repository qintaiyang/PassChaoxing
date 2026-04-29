package com.baidu.mapsdkplatform.comapi.map;

import android.app.Application;
import android.content.Context;
import android.util.Log;
import com.baidu.mapapi.BMapManager;
import com.baidu.mapapi.OpenLogUtil;
import com.baidu.mapapi.common.BaiduMapSDKException;
import com.baidu.mapapi.common.SysOSUtil;
import com.baidu.mapsdkplatform.comapi.Initializer;
import com.baidu.mapsdkplatform.comapi.NativeLoader;
import com.baidu.mapsdkplatform.comapi.commonutils.C4979b;
import com.baidu.mapsdkplatform.comapi.commonutils.SysUpdateUtil;
import com.baidu.mapsdkplatform.comapi.util.SysUpdateObservable;
import com.baidu.platform.comapi.JNIInitializer;
import com.baidu.platform.comapi.logstatistics.C5159d;
import com.baidu.platform.comapi.longlink.BNLongLink;
import com.baidu.platform.comapi.util.C5237e;
import com.baidu.platform.comjni.engine.NAEngine;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mapsdkplatform.comapi.map.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4988e {

    /* renamed from: a */
    private static int f14074a;

    /* renamed from: b */
    private static Context f14075b = BMapManager.getContext();

    /* renamed from: a */
    public static void m15067a() {
        f14074a--;
        if (OpenLogUtil.isMapLogEnable()) {
            C4979b.m14854a().m14857a("BasicMap destroy mRef = " + f14074a);
        }
        if (f14074a == 0) {
            C4979b.m14854a().m14859c();
            C5159d.m16250b().m16252a();
            JNIInitializer.destroy();
        }
    }

    /* renamed from: b */
    public static int m15068b() {
        return f14074a;
    }

    /* renamed from: c */
    public static void m15069c() {
        if (f14074a == 0) {
            if (f14075b == null) {
                Context cachedContext = JNIInitializer.getCachedContext();
                f14075b = cachedContext;
                if (cachedContext == null) {
                    Log.e("BDMapSDK", "you have not supplyed the global app context info from SDKInitializer.initialize(Context) function.");
                    return;
                }
            }
            SysOSUtil.updateCuid();
            C4979b.m14854a().m14858b();
            JNIInitializer.attach((Application) f14075b, true, false, false, true);
            JNIInitializer.initEngine();
            JNIInitializer.initEngineResource(new AppResList());
            C5237e.m16562a();
            BNLongLink.initLongLink();
            NAEngine.m16587b();
            NAEngine.startRunningRequest();
            SysUpdateObservable.getInstance().addObserver(new SysUpdateUtil());
            SysUpdateObservable.getInstance().init("");
            C5237e.m16565d();
        }
        f14074a++;
        if (OpenLogUtil.isMapLogEnable()) {
            C4979b.m14854a().m14857a("BasicMap init mRef = " + f14074a);
        }
    }

    static {
        if (!Initializer.isInitialized()) {
            NativeLoader.getInstance().loadLibrary(com.baidu.mapapi.VersionInfo.getKitName());
        }
        if (com.baidu.mapapi.VersionInfo.getApiVersion().equals(VersionInfo.getApiVersion())) {
            NativeLoader.getInstance().loadLibrary(VersionInfo.getKitName());
            return;
        }
        throw new BaiduMapSDKException("the version of map is not match with base");
    }
}
