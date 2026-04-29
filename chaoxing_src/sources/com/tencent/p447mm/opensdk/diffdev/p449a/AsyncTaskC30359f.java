package com.tencent.p447mm.opensdk.diffdev.p449a;

import android.os.AsyncTask;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.tencent.p447mm.opensdk.diffdev.OAuthErrCode;
import com.tencent.p447mm.opensdk.diffdev.OAuthListener;
import com.tencent.p447mm.opensdk.utils.Log;
import org.json.JSONObject;

@NBSInstrumented
/* renamed from: com.tencent.mm.opensdk.diffdev.a.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
final class AsyncTaskC30359f extends AsyncTask<Void, Void, a> {

    /* renamed from: k */
    private OAuthListener f115584k;

    /* renamed from: n */
    private String f115585n;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    /* renamed from: t */
    private int f115586t;
    private String url;

    /* renamed from: com.tencent.mm.opensdk.diffdev.a.f$a */
    public static class a {

        /* renamed from: m */
        public OAuthErrCode f115587m;

        /* renamed from: u */
        public String f115588u;

        /* renamed from: v */
        public int f115589v;

        /* JADX WARN: Removed duplicated region for block: B:14:0x004c A[Catch: Exception -> 0x0051, TryCatch #0 {Exception -> 0x0051, blocks: (B:9:0x001f, B:13:0x0049, B:19:0x0053, B:22:0x0064, B:15:0x004e, B:23:0x0067, B:14:0x004c, B:21:0x0061), top: B:32:0x001f }] */
        /* JADX WARN: Removed duplicated region for block: B:21:0x0061 A[Catch: Exception -> 0x0051, TryCatch #0 {Exception -> 0x0051, blocks: (B:9:0x001f, B:13:0x0049, B:19:0x0053, B:22:0x0064, B:15:0x004e, B:23:0x0067, B:14:0x004c, B:21:0x0061), top: B:32:0x001f }] */
        /* renamed from: b */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static a m122972b(byte[] bArr) {
            OAuthErrCode oAuthErrCode;
            String str;
            OAuthErrCode oAuthErrCode2;
            a aVar = new a();
            Log.m122978d("MicroMsg.SDK.NoopingResult", "star parse NoopingResult");
            if (bArr == null || bArr.length == 0) {
                Log.m122979e("MicroMsg.SDK.NoopingResult", "parse fail, buf is null");
                oAuthErrCode = OAuthErrCode.WechatAuth_Err_NetworkErr;
            } else {
                try {
                    try {
                        JSONObject jSONObject = new JSONObject(new String(bArr, "utf-8"));
                        int i11 = jSONObject.getInt("wx_errcode");
                        aVar.f115589v = i11;
                        Log.m122978d("MicroMsg.SDK.NoopingResult", String.format("nooping uuidStatusCode = %d", Integer.valueOf(i11)));
                        int i12 = aVar.f115589v;
                        if (i12 == 408) {
                            oAuthErrCode2 = OAuthErrCode.WechatAuth_Err_OK;
                        } else if (i12 != 500) {
                            switch (i12) {
                                case 402:
                                    oAuthErrCode2 = OAuthErrCode.WechatAuth_Err_Timeout;
                                    break;
                                case 403:
                                    oAuthErrCode2 = OAuthErrCode.WechatAuth_Err_Cancel;
                                    break;
                                case 404:
                                    break;
                                case 405:
                                    aVar.f115587m = OAuthErrCode.WechatAuth_Err_OK;
                                    aVar.f115588u = jSONObject.getString("wx_code");
                                    return aVar;
                                default:
                                    oAuthErrCode2 = OAuthErrCode.WechatAuth_Err_NormalErr;
                                    break;
                            }
                        }
                        aVar.f115587m = oAuthErrCode2;
                        return aVar;
                    } catch (Exception e11) {
                        str = String.format("parse json fail, ex = %s", e11.getMessage());
                        Log.m122979e("MicroMsg.SDK.NoopingResult", str);
                        oAuthErrCode = OAuthErrCode.WechatAuth_Err_NormalErr;
                        aVar.f115587m = oAuthErrCode;
                        return aVar;
                    }
                } catch (Exception e12) {
                    str = String.format("parse fail, build String fail, ex = %s", e12.getMessage());
                }
            }
            aVar.f115587m = oAuthErrCode;
            return aVar;
        }
    }

    public AsyncTaskC30359f(String str, OAuthListener oAuthListener) {
        this.f115585n = str;
        this.f115584k = oAuthListener;
        this.url = String.format("https://long.open.weixin.qq.com/connect/l/qrconnect?f=json&uuid=%s", str);
    }

    @Override // android.os.AsyncTask
    public final /* synthetic */ void onPostExecute(a aVar) {
        a aVar2 = aVar;
        this.f115584k.onAuthFinish(aVar2.f115587m, aVar2.f115588u);
    }

    @Override // android.os.AsyncTask
    public final /* synthetic */ a doInBackground(Void[] voidArr) {
        a aVar;
        OAuthErrCode oAuthErrCode;
        String str;
        NBSRunnableInstrumentation.preRunMethod(this);
        Thread.currentThread().setName("OpenSdkNoopingTask");
        String str2 = this.f115585n;
        if (str2 != null && str2.length() != 0) {
            Log.m122980i("MicroMsg.SDK.NoopingTask", "doInBackground start " + isCancelled());
            while (!isCancelled()) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(this.url);
                if (this.f115586t == 0) {
                    str = "";
                } else {
                    str = "&last=" + this.f115586t;
                }
                sb2.append(str);
                String string = sb2.toString();
                long jCurrentTimeMillis = System.currentTimeMillis();
                byte[] bArrM122971a = C30358e.m122971a(string);
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                a aVarM122972b = a.m122972b(bArrM122971a);
                Log.m122978d("MicroMsg.SDK.NoopingTask", String.format("nooping, url = %s, errCode = %s, uuidStatusCode = %d, time consumed = %d(ms)", string, aVarM122972b.f115587m.toString(), Integer.valueOf(aVarM122972b.f115589v), Long.valueOf(jCurrentTimeMillis2 - jCurrentTimeMillis)));
                OAuthErrCode oAuthErrCode2 = aVarM122972b.f115587m;
                if (oAuthErrCode2 == OAuthErrCode.WechatAuth_Err_OK) {
                    int i11 = aVarM122972b.f115589v;
                    this.f115586t = i11;
                    if (i11 == EnumC30360g.UUID_SCANED.getCode()) {
                        this.f115584k.onQrcodeScanned();
                    } else if (aVarM122972b.f115589v != EnumC30360g.UUID_KEEP_CONNECT.getCode() && aVarM122972b.f115589v == EnumC30360g.UUID_CONFIRM.getCode()) {
                        String str3 = aVarM122972b.f115588u;
                        if (str3 == null || str3.length() == 0) {
                            Log.m122979e("MicroMsg.SDK.NoopingTask", "nooping fail, confirm with an empty code!!!");
                            aVarM122972b.f115587m = OAuthErrCode.WechatAuth_Err_NormalErr;
                        }
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return aVarM122972b;
                    }
                } else {
                    Log.m122979e("MicroMsg.SDK.NoopingTask", String.format("nooping fail, errCode = %s, uuidStatusCode = %d", oAuthErrCode2.toString(), Integer.valueOf(aVarM122972b.f115589v)));
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return aVarM122972b;
                }
            }
            Log.m122980i("MicroMsg.SDK.NoopingTask", "IDiffDevOAuth.stopAuth / detach invoked");
            aVar = new a();
            oAuthErrCode = OAuthErrCode.WechatAuth_Err_Auth_Stopped;
        } else {
            Log.m122979e("MicroMsg.SDK.NoopingTask", "run fail, uuid is null");
            aVar = new a();
            oAuthErrCode = OAuthErrCode.WechatAuth_Err_NormalErr;
        }
        aVar.f115587m = oAuthErrCode;
        NBSRunnableInstrumentation.sufRunMethod(this);
        return aVar;
    }
}
