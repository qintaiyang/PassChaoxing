package com.efs.sdk.base.core.config.remote;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.efs.sdk.base.IConfigRefreshAction;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.p280a.C25488a;
import com.efs.sdk.base.core.p280a.C25489b;
import com.efs.sdk.base.core.p280a.C25490c;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.core.util.NetworkUtil;
import com.efs.sdk.base.core.util.p286a.C25538c;
import com.efs.sdk.base.core.util.p286a.C25539d;
import com.efs.sdk.base.http.HttpResponse;
import com.tencent.connect.common.Constants;
import java.util.HashMap;
import uz.C40592d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.efs.sdk.base.core.config.remote.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C25519a implements IConfigRefreshAction {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.efs.sdk.base.core.config.remote.a$a */
    public static class a {

        /* renamed from: a */
        private static final C25519a f97188a = new C25519a();
    }

    /* renamed from: a */
    public static C25519a m104304a() {
        return a.f97188a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x00bc, code lost:
    
        com.efs.sdk.base.core.util.Log.m104359i("efs.config", "config request succ, config is:\n ".concat(java.lang.String.valueOf(r2)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00ca, code lost:
    
        return r2;
     */
    @Override // com.efs.sdk.base.IConfigRefreshAction
    @NonNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String refresh() {
        String str = "";
        if (!NetworkUtil.isConnected(ControllerCenter.getGlobalEnvStruct().mAppContext)) {
            Log.m104359i("efs.config", "Config refresh fail, network is disconnected.");
            return "";
        }
        String strM104321a = C25520b.m104308a().m104321a(true);
        C25490c c25490cM104250a = C25490c.m104250a();
        int i11 = 0;
        while (true) {
            if (i11 >= 3) {
                break;
            }
            C25488a c25488aM104239a = C25488a.m104239a();
            String strM104252b = c25490cM104250a.m104252b();
            if (c25488aM104239a.f97088a) {
                Log.m104359i("efs.px.api", "get config from server, wpkHeader is ".concat(String.valueOf(strM104252b)));
            }
            String str2 = strM104321a + "/apm_cc";
            if (c25488aM104239a.f97088a) {
                Log.m104359i("efs.px.api", "get config from server, url is ".concat(String.valueOf(str2)));
            }
            HashMap map = new HashMap(1);
            map.put("wpk-header", strM104252b);
            C25538c c25538cM104390a = new C25539d(str2).m104393a(map).m104391a(C25489b.m104246a()).m104390a();
            c25538cM104390a.f97275a.f97272e = C40592d.f148095f;
            HttpResponse httpResponseM104398a = c25538cM104390a.m104398a();
            if (httpResponseM104398a.succ) {
                str = httpResponseM104398a.data;
                break;
            }
            if (TextUtils.isEmpty(httpResponseM104398a.getBizCode()) || !Constants.DEFAULT_UIN.equals(httpResponseM104398a.getBizCode())) {
                break;
            }
            i11++;
        }
        return "";
    }
}
