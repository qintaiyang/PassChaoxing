package com.networkbench.agent.impl.harvest;

import android.text.TextUtils;
import com.networkbench.agent.impl.NBSAgent;
import com.networkbench.agent.impl.floatbtnmanager.C29360h;
import com.networkbench.agent.impl.floatbtnmanager.C29365m;
import com.networkbench.agent.impl.floatbtnmanager.C29368p;
import com.networkbench.agent.impl.floatbtnmanager.InterfaceC29364l;
import com.networkbench.agent.impl.harvest.p406a.AbstractC29415h;
import com.networkbench.agent.impl.harvest.p406a.C29418k;
import com.networkbench.agent.impl.harvest.p406a.C29419l;
import com.networkbench.agent.impl.harvest.p406a.EnumC29425r;
import com.networkbench.agent.impl.harvest.p409c.AbstractC29433c;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.util.C29677ab;
import com.networkbench.agent.impl.util.C29682ag;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.agent.impl.util.Logger;
import com.vivo.push.PushClientConstants;
import java.io.File;
import me.C37737b;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class HarvestConnection {
    public static final int HOST_ERROR = 8888;
    public static final String INIT_SP_TAG = "initresult";
    private static final String TAG = "NBSAgent.HarvestConnection";
    private String actionDefinerUrl;
    private String applicationToken;
    private String collectorHost;
    private ConnectInformation connectInformation;
    private HarvestConnectionInterface connectionInterface;
    private HarvestSoc harvestSoc;
    private String resourceHost;
    private boolean useSsl;
    private static final InterfaceC29242e log = C29243f.m117462a();
    private static final String DEFAULT_HOST_REDIRECT_NAME = "redirect.networkbench.com";
    public static String[] redirectHostList = {DEFAULT_HOST_REDIRECT_NAME, "tyrd1.networkbench.com", "tyrd2.networkbench.com", "tyrd1.tingyun.com", "tyrd2.tingyun.com"};
    private static int redirectHostIndex = 1;
    public static boolean isRedirectSuccess = false;
    public static String redirectHost = DEFAULT_HOST_REDIRECT_NAME;
    public static boolean IsCertEnabled = true;
    private static boolean isSoDisable = true;

    public AbstractC29433c getRedirectHost() {
        AbstractC29433c abstractC29433cSendDataStr = null;
        try {
            abstractC29433cSendDataStr = this.connectionInterface.sendDataStr(null, C29419l.m118432a(EnumC29425r.REDIRECT, redirectHost, this.useSsl));
        } catch (Exception e11) {
            log.mo117455a("send init info failed", e11);
        }
        if (abstractC29433cSendDataStr != null && !abstractC29433cSendDataStr.m118495o()) {
            this.harvestSoc.setSocketInfo(abstractC29433cSendDataStr);
        }
        if (abstractC29433cSendDataStr != null && abstractC29433cSendDataStr.m118488h() && !TextUtils.isEmpty(redirectHost)) {
            isRedirectSuccess = true;
        }
        if (abstractC29433cSendDataStr != null && abstractC29433cSendDataStr.m118488h()) {
            return abstractC29433cSendDataStr;
        }
        String redirectResult = getRedirectResult();
        if (TextUtils.isEmpty(redirectResult)) {
            redirectHost = m118328a();
            return abstractC29433cSendDataStr;
        }
        AbstractC29415h abstractC29415hM118432a = C29419l.m118432a(EnumC29425r.REDIRECT, redirectHost, this.useSsl);
        if (abstractC29433cSendDataStr == null) {
            return abstractC29433cSendDataStr;
        }
        abstractC29433cSendDataStr.m118472a(200);
        return abstractC29415hM118432a.mo118344a(redirectResult, abstractC29415hM118432a.mo118420b());
    }

    public AbstractC29433c getResponse(String str, EnumC29425r enumC29425r) {
        try {
            return this.connectionInterface.sendDataStr(str, C29419l.m118432a(enumC29425r, this.collectorHost, this.useSsl));
        } catch (Exception e11) {
            log.mo117455a("send init info failed", e11);
            return null;
        }
    }

    public AbstractC29433c sendData(String str) {
        return getResponse(str, EnumC29425r.METIRC_DATA);
    }

    /* renamed from: a */
    public static String m118328a() {
        String[] strArr = redirectHostList;
        if (strArr == null || strArr.length == 0) {
            return redirectHost;
        }
        int length = redirectHostIndex % strArr.length;
        redirectHostIndex = length + 1;
        return strArr[length];
    }

    private String getHttpScheme(String str) {
        if (str.startsWith("http")) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.useSsl ? "https://" : "http://");
        sb2.append(str);
        return sb2.toString();
    }

    private String getRedirectResult() {
        String strM119487c = new C29677ab(C29705p.m119822v().m119833K()).m119487c(INIT_SP_TAG);
        return !TextUtils.isEmpty(strM119487c) ? strM119487c : "";
    }

    public static boolean isSoDisable() {
        return isSoDisable;
    }

    private void showUploadActionDefinerLog(int i11, InterfaceC29364l interfaceC29364l) {
        if (i11 != 200) {
            switch (i11) {
                case 500:
                    log.mo117461e("statusCode is 500, dc error");
                    break;
                case 501:
                    log.mo117461e("statusCode is 501, token error");
                    break;
                case 502:
                    log.mo117461e("statusCode is 502, appid error");
                    break;
                case 503:
                    log.mo117461e("statusCode is 503, bitmap error");
                    break;
                default:
                    log.mo117454a("upload ActionDefiner statusCode:" + i11);
                    break;
            }
        } else {
            log.mo117454a("upload ActionDefiner success");
        }
        interfaceC29364l.mo118107a(i11);
    }

    public void getActionDefinerHost() {
        try {
            this.actionDefinerUrl = this.connectionInterface.sendDataGet(C29419l.m118432a(EnumC29425r.ACTION_SELECTED, redirectHost, this.useSsl)).m118491k();
        } catch (Exception e11) {
            log.mo117461e("getActionDefinerHost error:" + e11);
        }
    }

    public String getApplicationToken() {
        return this.applicationToken;
    }

    public ConnectInformation getConnectInformation() {
        return this.connectInformation;
    }

    public C29418k getLogTrackDataProcess() {
        AbstractC29415h abstractC29415hM118432a = C29419l.m118432a(EnumC29425r.LOG_TASK_URL, this.collectorHost, this.useSsl);
        if (abstractC29415hM118432a instanceof C29418k) {
            return (C29418k) abstractC29415hM118432a;
        }
        throw new RuntimeException("error result is not instance of LogTaskUrl");
    }

    public void getResourceBmp() {
        try {
            String strM118491k = this.connectionInterface.sendDataGet(C29419l.m118432a(EnumC29425r.RESOURE_HOST, redirectHost, this.useSsl)).m118491k();
            this.resourceHost = strM118491k;
            if (TextUtils.isEmpty(strM118491k)) {
                return;
            }
            new C29360h(getHttpScheme(this.resourceHost), C29705p.m119822v().m119833K()).m118179a();
        } catch (Exception e11) {
            log.mo117461e("getResourceHost error:" + e11);
        }
    }

    public void sendActionDefinerData(InterfaceC29364l interfaceC29364l, C29368p c29368p, String str) {
        try {
            if (TextUtils.isEmpty(this.actionDefinerUrl)) {
                log.mo117454a("sendActionDefinerData report url is empty");
                interfaceC29364l.mo118107a(HOST_ERROR);
                return;
            }
            Logger.debug(TAG, "selectInfo appId:" + c29368p.m118210a() + ", acName:" + c29368p.m118212b() + ", token:" + c29368p.m118220f() + ", filePart:" + c29368p.m118224h() + ", actionFetures:" + str);
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.actionDefinerUrl);
            sb2.append("/mobile/operate/api/produceAppData");
            String httpScheme = getHttpScheme(sb2.toString());
            InterfaceC29242e interfaceC29242e = log;
            StringBuilder sb3 = new StringBuilder();
            sb3.append("action definer url:");
            sb3.append(httpScheme);
            interfaceC29242e.mo117454a(sb3.toString());
            HttpMultiPart httpMultiPart = new HttpMultiPart(httpScheme, "utf-8");
            httpMultiPart.addFormField(C37737b.f139172f, c29368p.m118210a());
            httpMultiPart.addFormField(PushClientConstants.TAG_CLASS_NAME, "");
            httpMultiPart.addFormField("methodName", "");
            httpMultiPart.addFormField("optTypeId", "64");
            httpMultiPart.addFormField("vcName", "");
            httpMultiPart.addFormField("acName", c29368p.m118212b());
            httpMultiPart.addFormField("token", c29368p.m118220f());
            httpMultiPart.addFilePart("files", new File(c29368p.m118224h()));
            httpMultiPart.addFormField("features", str);
            String strFinish = httpMultiPart.finish();
            interfaceC29242e.mo117456a("upload bitmap result is : ", strFinish);
            if (TextUtils.isEmpty(strFinish)) {
                return;
            }
            JSONObject jSONObject = new JSONObject(strFinish);
            int i11 = jSONObject.getInt("status");
            String string = jSONObject.getString("message");
            showUploadActionDefinerLog(i11, interfaceC29364l);
            interfaceC29242e.mo117454a("upload info statusCode:" + i11 + ", message:" + string);
        } catch (Exception e11) {
            log.mo117455a("error process part", e11);
        }
    }

    public AbstractC29433c sendConnect() {
        if (!isSoDisable) {
            return this.harvestSoc.sendConnect(this.connectInformation);
        }
        ConnectInformation connectInformation = this.connectInformation;
        if (connectInformation == null) {
            throw new IllegalArgumentException();
        }
        AbstractC29433c response = getResponse(connectInformation.toJsonString(), EnumC29425r.INIT_MOBILE);
        if (response != null && response.m118490j().f111207s != -1) {
            return response;
        }
        redirectHost = m118328a();
        return response;
    }

    public AbstractC29433c sendData(String str, EnumC29425r enumC29425r) {
        return getResponse(str, enumC29425r);
    }

    public AbstractC29433c sendTransactionSpanData(String str) {
        return getResponse(str, EnumC29425r.TRANSACTION_SPAN_DATA);
    }

    public void sendVisualInfo(InterfaceC29364l interfaceC29364l, C29365m c29365m, String str) {
        try {
            if (TextUtils.isEmpty(this.actionDefinerUrl)) {
                log.mo117454a("sendActionDefinerData report url is empty");
                interfaceC29364l.mo118107a(HOST_ERROR);
                return;
            }
            InterfaceC29242e interfaceC29242e = log;
            interfaceC29242e.mo117454a("selectInfo appId:" + c29365m.m118186a() + ", name:" + c29365m.m118188b() + ", features:" + c29365m.m118190c() + ", token:" + c29365m.m118192d() + ", filePart:" + c29365m.m118194e() + ", actionFetures:" + str);
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.actionDefinerUrl);
            sb2.append("/mobile/api/ux/page/uploadVisualInfo");
            String httpScheme = getHttpScheme(sb2.toString());
            StringBuilder sb3 = new StringBuilder();
            sb3.append("action definer url:");
            sb3.append(httpScheme);
            interfaceC29242e.mo117454a(sb3.toString());
            HttpMultiPart httpMultiPart = new HttpMultiPart(httpScheme, "utf-8");
            httpMultiPart.addFormField(C37737b.f139172f, c29365m.m118186a());
            httpMultiPart.addFormField("name", c29365m.m118188b());
            httpMultiPart.addFormField("features", c29365m.m118190c());
            httpMultiPart.addFormField("token", c29365m.m118192d());
            httpMultiPart.addFilePart("files", new File(c29365m.m118194e()));
            String strFinish = httpMultiPart.finish();
            interfaceC29242e.mo117456a("upload bitmap result is : ", strFinish);
            if (TextUtils.isEmpty(strFinish)) {
                return;
            }
            JSONObject jSONObject = new JSONObject(strFinish);
            int i11 = jSONObject.getInt("status");
            String string = jSONObject.getString("message");
            showUploadActionDefinerLog(i11, interfaceC29364l);
            interfaceC29242e.mo117454a("upload info statusCode:" + i11 + ", message:" + string);
        } catch (Exception e11) {
            log.mo117455a("error process part", e11);
        }
    }

    public void setApplicationToken(String str) {
        this.applicationToken = str;
    }

    public void setCollectorHost(String str) {
        this.collectorHost = str;
    }

    public void setConnectInformation(ConnectInformation connectInformation) {
        this.connectInformation = connectInformation;
    }

    public void setSoDisable(boolean z11) {
        isSoDisable = z11;
    }

    public void useSsl(boolean z11) {
        this.useSsl = z11;
    }

    public HarvestConnection() {
        if (C29705p.m119822v().m119840R()) {
            this.useSsl = true;
        }
        isSoDisable = true;
        this.harvestSoc = new HarvestSoc();
        this.connectionInterface = new HarvestURLConnection(C29682ag.m119665i(), NBSAgent.getDeviceInformation().initUserHeaderValue(), C29705p.m119822v().m119823A());
    }

    public AbstractC29433c sendData(byte[] bArr) {
        return getResponse(bArr, EnumC29425r.VIDEO_CAPTURE);
    }

    public AbstractC29433c sendDataPb(String str, int i11, String str2, String str3) {
        return HarvestSoc.sendDataInfo(str, i11, str2, str3);
    }

    public AbstractC29433c getResponse(byte[] bArr, EnumC29425r enumC29425r) {
        if (bArr == null) {
            return null;
        }
        try {
            return this.connectionInterface.sendDataOutputStream(bArr, C29419l.m118432a(enumC29425r, this.collectorHost, this.useSsl));
        } catch (Exception e11) {
            log.mo117455a("send init info failed", e11);
            return null;
        }
    }
}
