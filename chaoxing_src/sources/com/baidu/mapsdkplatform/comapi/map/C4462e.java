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
import com.baidu.mapsdkplatform.comapi.commonutils.C4453b;
import com.baidu.mapsdkplatform.comapi.commonutils.SysUpdateUtil;
import com.baidu.mapsdkplatform.comapi.util.SysUpdateObservable;
import com.baidu.platform.comapi.JNIInitializer;
import com.baidu.platform.comapi.logstatistics.C4633d;
import com.baidu.platform.comapi.longlink.BNLongLink;
import com.baidu.platform.comapi.util.C4711e;
import com.baidu.platform.comjni.engine.NAEngine;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mapsdkplatform.comapi.map.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4462e {

    /* renamed from: a */
    private static int f12347a;

    /* renamed from: b */
    private static Context f12348b = BMapManager.getContext();

    /* renamed from: a */
    public static void m11786a() {
        f12347a--;
        if (OpenLogUtil.isMapLogEnable()) {
            C4453b.m11573a().m11576a("BasicMap destroy mRef = " + f12347a);
        }
        if (f12347a == 0) {
            C4453b.m11573a().m11578c();
            C4633d.m12969b().m12971a();
            JNIInitializer.destroy();
        }
    }

    /* renamed from: b */
    public static int m11787b() {
        return f12347a;
    }

    /* renamed from: c */
    public static void m11788c() {
        if (f12347a == 0) {
            if (f12348b == null) {
                Context cachedContext = JNIInitializer.getCachedContext();
                f12348b = cachedContext;
                if (cachedContext == null) {
                    Log.e("BDMapSDK", "you have not supplyed the global app context info from SDKInitializer.initialize(Context) function.");
                    return;
                }
            }
            SysOSUtil.updateCuid();
            C4453b.m11573a().m11577b();
            JNIInitializer.attach((Application) f12348b, true, false, false, true);
            JNIInitializer.initEngine();
            JNIInitializer.initEngineResource(new AppResList());
            C4711e.m13281a();
            BNLongLink.initLongLink();
            NAEngine.m13306b();
            NAEngine.startRunningRequest();
            SysUpdateObservable.getInstance().addObserver(new SysUpdateUtil());
            SysUpdateObservable.getInstance().init("");
            C4711e.m13284d();
        }
        f12347a++;
        if (OpenLogUtil.isMapLogEnable()) {
            C4453b.m11573a().m11576a("BasicMap init mRef = " + f12347a);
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
