package com.tencent.p447mm.opensdk.diffdev.p449a;

import android.os.AsyncTask;
import android.util.Base64;
import com.huawei.hms.feature.dynamic.InterfaceC27329b;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.tencent.p447mm.opensdk.diffdev.OAuthErrCode;
import com.tencent.p447mm.opensdk.diffdev.OAuthListener;
import com.tencent.p447mm.opensdk.utils.Log;
import org.json.JSONObject;

@NBSInstrumented
/* renamed from: com.tencent.mm.opensdk.diffdev.a.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class AsyncTaskC30357d extends AsyncTask<Void, Void, a> {

    /* renamed from: h */
    private static String f115572h = "https://open.weixin.qq.com/connect/sdk/qrconnect?appid=%s&noncestr=%s&timestamp=%s&scope=%s&signature=%s";
    private String appId;

    /* renamed from: i */
    private String f115573i;

    /* renamed from: j */
    private String f115574j;

    /* renamed from: k */
    private OAuthListener f115575k;

    /* renamed from: l */
    private AsyncTaskC30359f f115576l;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
    private String scope;
    private String signature;

    /* renamed from: com.tencent.mm.opensdk.diffdev.a.d$a */
    public static class a {

        /* renamed from: m */
        public OAuthErrCode f115577m;

        /* renamed from: n */
        public String f115578n;

        /* renamed from: o */
        public String f115579o;

        /* renamed from: p */
        public String f115580p;

        /* renamed from: q */
        public int f115581q;

        /* renamed from: r */
        public String f115582r;

        /* renamed from: s */
        public byte[] f115583s;

        /* renamed from: a */
        public static a m122970a(byte[] bArr) {
            OAuthErrCode oAuthErrCode;
            String str;
            a aVar = new a();
            if (bArr != null && bArr.length != 0) {
                try {
                } catch (Exception e11) {
                    str = String.format("parse fail, build String fail, ex = %s", e11.getMessage());
                }
                try {
                    JSONObject jSONObject = new JSONObject(new String(bArr, "utf-8"));
                    int i11 = jSONObject.getInt(InterfaceC27329b.f102986h);
                    if (i11 != 0) {
                        Log.m122979e("MicroMsg.SDK.GetQRCodeResult", String.format("resp errcode = %d", Integer.valueOf(i11)));
                        aVar.f115577m = OAuthErrCode.WechatAuth_Err_NormalErr;
                        aVar.f115581q = i11;
                        aVar.f115582r = jSONObject.optString("errmsg");
                        return aVar;
                    }
                    String string = jSONObject.getJSONObject("qrcode").getString("qrcodebase64");
                    if (string == null || string.length() == 0) {
                        Log.m122979e("MicroMsg.SDK.GetQRCodeResult", "parse fail, qrcodeBase64 is null");
                    } else {
                        byte[] bArrDecode = Base64.decode(string, 0);
                        if (bArrDecode != null && bArrDecode.length != 0) {
                            aVar.f115577m = OAuthErrCode.WechatAuth_Err_OK;
                            aVar.f115583s = bArrDecode;
                            aVar.f115578n = jSONObject.getString("uuid");
                            String string2 = jSONObject.getString("appname");
                            aVar.f115579o = string2;
                            Log.m122978d("MicroMsg.SDK.GetQRCodeResult", String.format("parse succ, save in memory, uuid = %s, appname = %s, imgBufLength = %d", aVar.f115578n, string2, Integer.valueOf(aVar.f115583s.length)));
                            return aVar;
                        }
                        Log.m122979e("MicroMsg.SDK.GetQRCodeResult", "parse fail, qrcodeBuf is null");
                    }
                    aVar.f115577m = OAuthErrCode.WechatAuth_Err_JsonDecodeErr;
                    return aVar;
                } catch (Exception e12) {
                    str = String.format("parse json fail, ex = %s", e12.getMessage());
                    Log.m122979e("MicroMsg.SDK.GetQRCodeResult", str);
                    oAuthErrCode = OAuthErrCode.WechatAuth_Err_NormalErr;
                    aVar.f115577m = oAuthErrCode;
                    return aVar;
                }
            }
            Log.m122979e("MicroMsg.SDK.GetQRCodeResult", "parse fail, buf is null");
            oAuthErrCode = OAuthErrCode.WechatAuth_Err_NetworkErr;
            aVar.f115577m = oAuthErrCode;
            return aVar;
        }

        private a() {
        }
    }

    public AsyncTaskC30357d(String str, String str2, String str3, String str4, String str5, OAuthListener oAuthListener) {
        this.appId = str;
        this.scope = str2;
        this.f115573i = str3;
        this.f115574j = str4;
        this.signature = str5;
        this.f115575k = oAuthListener;
    }

    /* renamed from: a */
    public final boolean m122969a() {
        Log.m122980i("MicroMsg.SDK.GetQRCodeTask", "cancelTask");
        AsyncTaskC30359f asyncTaskC30359f = this.f115576l;
        return asyncTaskC30359f == null ? cancel(true) : asyncTaskC30359f.cancel(true);
    }

    @Override // android.os.AsyncTask
    public final /* synthetic */ void onPostExecute(a aVar) {
        a aVar2 = aVar;
        OAuthErrCode oAuthErrCode = aVar2.f115577m;
        if (oAuthErrCode != OAuthErrCode.WechatAuth_Err_OK) {
            Log.m122979e("MicroMsg.SDK.GetQRCodeTask", String.format("onPostExecute, get qrcode fail, OAuthErrCode = %s", oAuthErrCode));
            this.f115575k.onAuthFinish(aVar2.f115577m, null);
            return;
        }
        Log.m122978d("MicroMsg.SDK.GetQRCodeTask", "onPostExecute, get qrcode success imgBufSize = " + aVar2.f115583s.length);
        this.f115575k.onAuthGotQrcode(aVar2.f115580p, aVar2.f115583s);
        AsyncTaskC30359f asyncTaskC30359f = new AsyncTaskC30359f(aVar2.f115578n, this.f115575k);
        this.f115576l = asyncTaskC30359f;
        asyncTaskC30359f.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
    }

    @Override // android.os.AsyncTask
    public final /* synthetic */ a doInBackground(Void[] voidArr) {
        NBSRunnableInstrumentation.preRunMethod(this);
        Thread.currentThread().setName("OpenSdkGetQRCodeTask");
        Log.m122980i("MicroMsg.SDK.GetQRCodeTask", "doInBackground");
        String str = String.format(f115572h, this.appId, this.f115573i, this.f115574j, this.scope, this.signature);
        long jCurrentTimeMillis = System.currentTimeMillis();
        byte[] bArrM122971a = C30358e.m122971a(str);
        Log.m122978d("MicroMsg.SDK.GetQRCodeTask", String.format("doInBackground, url = %s, time consumed = %d(ms)", str, Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis)));
        a aVarM122970a = a.m122970a(bArrM122971a);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return aVarM122970a;
    }
}
