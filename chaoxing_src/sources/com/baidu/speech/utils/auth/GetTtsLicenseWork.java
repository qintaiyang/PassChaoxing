package com.baidu.speech.utils.auth;

import android.content.Context;
import com.baidu.speech.VoiceRecognitionService;
import com.baidu.speech.utils.LogUtil;
import com.baidu.speech.utils.Policy;
import com.baidu.speech.utils.Utility;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.UnsupportedEncodingException;
import java.util.concurrent.Callable;
import org.json.JSONObject;

@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class GetTtsLicenseWork implements Callable<Integer> {
    private static final String TAG = "GetTtsLicenseWork";
    private String appCode;
    private String authSN;
    private String licenseFilePath;
    private Context mContext;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.concurrent.Callable
    public Integer call() throws Exception {
        StringBuilder sb2;
        String str;
        NBSRunnableInstrumentation.preRunMethod(this);
        String url = UrlEnum.GETLICENSE_SERVER.getUrl();
        boolean z11 = SharedPreferencesUtils.getBoolean(this.mContext, "isRegister", false);
        String string = SharedPreferencesUtils.getString(this.mContext, "SN", "");
        if (z11 && string.equals(this.authSN)) {
            sb2 = new StringBuilder();
            sb2.append(url);
            str = "check?logid=";
        } else {
            sb2 = new StringBuilder();
            sb2.append(url);
            str = "register?logid=";
        }
        sb2.append(str);
        sb2.append(System.currentTimeMillis());
        String string2 = sb2.toString();
        LogUtil.m16921d(TAG, " isRegister:" + z11 + "  getlicense url:" + string2);
        HttpClientUtil httpClientUtil = new HttpClientUtil();
        GetLicenseHandler getLicenseHandler = new GetLicenseHandler(this.licenseFilePath, this.authSN);
        getLicenseHandler.setContext(this.mContext);
        httpClientUtil.post(string2, getEntity(), getLicenseHandler);
        Integer numValueOf = Integer.valueOf(getLicenseHandler.getStatusCode());
        NBSRunnableInstrumentation.sufRunMethod(this);
        return numValueOf;
    }

    public GetTtsLicenseWork(Context context, String str, String str2, String str3) {
        this.mContext = context;
        this.appCode = str;
        this.licenseFilePath = str2;
        this.authSN = str3;
    }

    private String getEntity() throws UnsupportedEncodingException {
        try {
            JSONObject jSONObject = new JSONObject();
            String strUid = Policy.uid(this.mContext);
            Context context = this.mContext;
            String strStringToMd5 = Utility.stringToMd5(this.appCode + strUid);
            int i11 = SharedPreferencesUtils.getInt(context, "getLicense_err_no");
            jSONObject.put(KeyEnum.CUID.getShortName(), strUid);
            jSONObject.put(KeyEnum.SIGN.getShortName(), strStringToMd5);
            jSONObject.put(KeyEnum.ID.getShortName(), this.appCode);
            jSONObject.put(KeyEnum.SERIAL_NUMBER.getShortName(), this.authSN);
            jSONObject.put(KeyEnum.APPNAME.getShortName(), Utility.getPackageName(context));
            jSONObject.put(KeyEnum.STA.getShortName(), Utility.getPlatform(context));
            jSONObject.put(KeyEnum.GETLICENSE_ERRNO.getShortName(), "" + i11);
            jSONObject.put(KeyEnum.VERSION.getAlias(), VoiceRecognitionService.VERSION_NAME);
            String string = jSONObject.toString();
            LogUtil.m16921d(TAG, "getLicense params: " + string);
            return string;
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Integer call() throws Exception {
        NBSRunnableInstrumentation.preRunMethod(this);
        Integer numCall = call();
        NBSRunnableInstrumentation.sufRunMethod(this);
        return numCall;
    }
}
