package com.baidu.platform.comapi;

import android.content.Context;
import com.baidu.mapapi.OpenLogUtil;
import com.baidu.mapsdkplatform.comapi.commonutils.C4979b;
import com.baidu.platform.comapi.p188b.C5141a;
import com.baidu.platform.comjni.engine.MessageProxy;
import com.baidu.platform.comjni.engine.NAEngine;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.comapi.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
class C5140a {

    /* renamed from: a */
    static boolean f14597a;

    /* renamed from: b */
    private NAEngine f14598b;

    /* renamed from: a */
    public boolean m16032a(Context context) {
        f14597a = false;
        this.f14598b = new NAEngine();
        boolean zM16585a = NAEngine.m16585a(context, null);
        if (OpenLogUtil.isMapLogEnable()) {
            C4979b.m14854a().m14857a("initEngine isEngineSuccess = " + zM16585a);
        }
        if (zM16585a) {
            return zM16585a;
        }
        C5141a.m16035a().m16037a("engine_init_failed");
        return false;
    }

    /* renamed from: b */
    public boolean m16034b(Context context) {
        boolean zInitLongLinkClient = NAEngine.initLongLinkClient();
        if (zInitLongLinkClient) {
            return zInitLongLinkClient;
        }
        return false;
    }

    /* renamed from: b */
    public boolean m16033b() {
        f14597a = false;
        return true;
    }

    /* renamed from: a */
    public void m16031a() {
        if (f14597a) {
            m16033b();
        }
        MessageProxy.destroy();
        NAEngine.m16588c();
        if (this.f14598b != null) {
            this.f14598b = null;
        }
    }
}
