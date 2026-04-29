package com.baidu.platform.comapi;

import android.content.Context;
import com.baidu.mapapi.OpenLogUtil;
import com.baidu.mapsdkplatform.comapi.commonutils.C4453b;
import com.baidu.platform.comapi.p155b.C4615a;
import com.baidu.platform.comjni.engine.MessageProxy;
import com.baidu.platform.comjni.engine.NAEngine;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.comapi.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
class C4614a {

    /* renamed from: a */
    static boolean f12870a;

    /* renamed from: b */
    private NAEngine f12871b;

    /* renamed from: a */
    public boolean m12751a(Context context) {
        f12870a = false;
        this.f12871b = new NAEngine();
        boolean zM13304a = NAEngine.m13304a(context, null);
        if (OpenLogUtil.isMapLogEnable()) {
            C4453b.m11573a().m11576a("initEngine isEngineSuccess = " + zM13304a);
        }
        if (zM13304a) {
            return zM13304a;
        }
        C4615a.m12754a().m12756a("engine_init_failed");
        return false;
    }

    /* renamed from: b */
    public boolean m12753b(Context context) {
        boolean zInitLongLinkClient = NAEngine.initLongLinkClient();
        if (zInitLongLinkClient) {
            return zInitLongLinkClient;
        }
        return false;
    }

    /* renamed from: b */
    public boolean m12752b() {
        f12870a = false;
        return true;
    }

    /* renamed from: a */
    public void m12750a() {
        if (f12870a) {
            m12752b();
        }
        MessageProxy.destroy();
        NAEngine.m13307c();
        if (this.f12871b != null) {
            this.f12871b = null;
        }
    }
}
