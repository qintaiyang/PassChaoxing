package com.taobao.accs.net;

import android.text.TextUtils;
import anet.channel.IAuth;
import anet.channel.RequestCb;
import anet.channel.bytes.ByteArray;
import anet.channel.statist.RequestStatistic;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.taobao.accs.net.C30224k;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.UtilityImpl;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.taobao.accs.net.u */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
class C30234u implements RequestCb {

    /* renamed from: a */
    final /* synthetic */ IAuth.AuthCallback f115012a;

    /* renamed from: b */
    final /* synthetic */ C30224k.a f115013b;

    public C30234u(C30224k.a aVar, IAuth.AuthCallback authCallback) {
        this.f115013b = aVar;
        this.f115012a = authCallback;
    }

    @Override // anet.channel.RequestCb
    public void onFinish(int i11, String str, RequestStatistic requestStatistic) {
        if (i11 < 0) {
            ALog.m122467e(this.f115013b.f114990c, "auth onFinish", HiAnalyticsConstant.HaKey.BI_KEY_RESULT, Integer.valueOf(i11));
            this.f115012a.onAuthFail(i11, "onFinish auth fail");
        }
    }

    @Override // anet.channel.RequestCb
    public void onResponseCode(int i11, Map<String, List<String>> map) {
        ALog.m122467e(this.f115013b.f114990c, "auth", "httpStatusCode", Integer.valueOf(i11));
        if (i11 == 200) {
            this.f115012a.onAuthSuccess();
            if (this.f115013b.f114991d instanceof C30224k) {
                ((C30224k) this.f115013b.f114991d).m122414o();
            }
        } else {
            this.f115012a.onAuthFail(i11, "auth fail");
        }
        Map<String, String> mapM122485a = UtilityImpl.m122485a(map);
        ALog.m122465d(this.f115013b.f114990c, "auth", "header", mapM122485a);
        String str = mapM122485a.get("x-at");
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f115013b.f114991d.f114952k = str;
    }

    @Override // anet.channel.RequestCb
    public void onDataReceive(ByteArray byteArray, boolean z11) {
    }
}
