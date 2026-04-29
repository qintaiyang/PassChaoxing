package com.taobao.accs.internal;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.text.TextUtils;
import anet.channel.SessionCenter;
import com.taobao.accs.ACCSClient;
import com.taobao.accs.ACCSManager;
import com.taobao.accs.AccsClientConfig;
import com.taobao.accs.ErrorCode;
import com.taobao.accs.IAppReceiver;
import com.taobao.accs.ILoginInfo;
import com.taobao.accs.InterfaceC30178b;
import com.taobao.accs.InterfaceC30190c;
import com.taobao.accs.base.AccsAbstractDataListener;
import com.taobao.accs.base.AccsConnectStateListener;
import com.taobao.accs.base.TaoBaseService;
import com.taobao.accs.client.GlobalClientInfo;
import com.taobao.accs.common.Constants;
import com.taobao.accs.common.ThreadPoolExecutorFactory;
import com.taobao.accs.data.C30202g;
import com.taobao.accs.data.Message;
import com.taobao.accs.p438a.C30174a;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.BaseMonitor;
import com.taobao.accs.utl.C30255j;
import com.taobao.accs.utl.C30256k;
import com.taobao.accs.utl.C30257l;
import com.taobao.accs.utl.C30267v;
import com.taobao.accs.utl.UtilityImpl;
import com.umeng.analytics.pro.C30836f;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import org.android.agoo.common.Config;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class ACCSManagerImpl implements InterfaceC30178b {

    /* renamed from: c */
    private static String f114921c = "ACCSMgrImpl_";

    /* renamed from: b */
    private String f114923b;

    /* renamed from: d */
    private InterfaceC30190c f114924d;

    /* renamed from: a */
    private int f114922a = 0;

    /* renamed from: e */
    private Random f114925e = new Random();

    /* renamed from: f */
    private C30257l.b f114926f = new C30209a(this);

    @Override // com.taobao.accs.InterfaceC30178b
    /* renamed from: c */
    public void mo122230c(Context context, String str) {
        if (UtilityImpl.m122502d(context)) {
            return;
        }
        Intent intentM122347b = m122347b(context, 6);
        if (intentM122347b == null) {
            m122343a(context, 6, str, (String) null);
            return;
        }
        String strMo122252c = this.f114924d.mo122252c();
        if (TextUtils.isEmpty(strMo122252c)) {
            return;
        }
        intentM122347b.putExtra("appKey", strMo122252c);
        intentM122347b.putExtra(Constants.KEY_SERVICE_ID, str);
        if (UtilityImpl.isMainProcess(context)) {
            m122344a(context, Message.buildUnbindService(this.f114924d.mo122249b((String) null), this.f114923b, intentM122347b), 6, false);
        }
    }

    @Override // com.taobao.accs.InterfaceC30178b
    /* renamed from: e */
    public void mo122233e(Context context) {
        GlobalClientInfo.getInstance(context).clearLoginInfoImpl();
    }

    @Override // com.taobao.accs.InterfaceC30178b
    /* renamed from: b */
    public void mo122225b(Context context, String str) {
        if (UtilityImpl.m122502d(context) || UtilityImpl.m122502d(context)) {
            return;
        }
        Intent intentM122347b = m122347b(context, 5);
        if (intentM122347b == null) {
            m122343a(context, 5, str, (String) null);
            return;
        }
        String strMo122252c = this.f114924d.mo122252c();
        if (TextUtils.isEmpty(strMo122252c)) {
            return;
        }
        intentM122347b.putExtra("appKey", strMo122252c);
        intentM122347b.putExtra(Constants.KEY_SERVICE_ID, str);
        if (UtilityImpl.isMainProcess(context)) {
            Message messageBuildBindService = Message.buildBindService(this.f114924d.mo122249b((String) null), this.f114923b, intentM122347b);
            if (messageBuildBindService != null && messageBuildBindService.getNetPermanceMonitor() != null) {
                messageBuildBindService.getNetPermanceMonitor().setDataId(messageBuildBindService.dataId);
                messageBuildBindService.getNetPermanceMonitor().setMsgType(3);
                messageBuildBindService.getNetPermanceMonitor().setHost(messageBuildBindService.host.toString());
            }
            m122344a(context, messageBuildBindService, 5, false);
        }
        this.f114924d.mo122250b();
    }

    @Override // com.taobao.accs.InterfaceC30178b
    /* renamed from: d */
    public void mo122231d(Context context) {
        UtilityImpl.focusEnableService(context);
    }

    @Override // com.taobao.accs.InterfaceC30178b
    /* renamed from: e */
    public void mo122234e(Context context, String str) {
        GlobalClientInfo.getInstance(context).unregisterListener(str);
    }

    public ACCSManagerImpl(Context context, String str) {
        GlobalClientInfo.f114807a = context.getApplicationContext();
        this.f114923b = str;
        this.f114924d = new C30211c(str);
        if (C30267v.m122576e(context)) {
            C30257l.m122539a().m122543a(this.f114926f);
        }
        f114921c += this.f114923b;
    }

    @Override // com.taobao.accs.InterfaceC30178b
    /* renamed from: a */
    public void mo122213a(Context context, String str, String str2, String str3, IAppReceiver iAppReceiver) {
        if (context == null) {
            return;
        }
        ALog.m122468i(f114921c, "bindApp", "appKey", str);
        Message messageBuildParameterError = Message.buildParameterError(context.getPackageName(), 1);
        if (UtilityImpl.m122502d(context)) {
            ALog.m122467e(f114921c, "accs disabled, try enable", new Object[0]);
            UtilityImpl.focusEnableService(context);
        }
        if (TextUtils.isEmpty(str)) {
            this.f114924d.mo122244a(messageBuildParameterError, -14);
            return;
        }
        this.f114924d.mo122253c(str3);
        this.f114924d.mo122255d(str);
        if (iAppReceiver != null) {
            GlobalClientInfo.getInstance(context).setAppReceiver(this.f114923b, iAppReceiver);
        }
        UtilityImpl.enableService(context);
        Intent intentM122347b = m122347b(context, 1);
        if (intentM122347b == null) {
            return;
        }
        try {
            String str4 = GlobalClientInfo.getInstance(context).getPackageInfo().versionName;
            boolean z11 = UtilityImpl.m122498c(context) || UtilityImpl.m122491a(Constants.SP_FILE_NAME, context) || UtilityImpl.m122496b(Constants.SP_FILE_NAME, context) || Config.m158023a();
            if (z11) {
                ALog.m122465d(f114921c, "bindApp", "need force bind");
                intentM122347b.putExtra(Constants.KEY_FOUCE_BIND, true);
            }
            intentM122347b.putExtra("appKey", str);
            intentM122347b.putExtra(Constants.KEY_TTID, str3);
            intentM122347b.putExtra("appVersion", str4);
            if (TextUtils.isEmpty(str2)) {
                str2 = this.f114924d.mo122254d();
            }
            intentM122347b.putExtra("app_sercet", str2);
            if (UtilityImpl.isMainProcess(context)) {
                Message messageBuildBindApp = Message.buildBindApp(this.f114924d.mo122249b((String) null), this.f114923b, context, intentM122347b);
                if (messageBuildBindApp != null && messageBuildBindApp.getNetPermanceMonitor() != null) {
                    messageBuildBindApp.getNetPermanceMonitor().setDataId(messageBuildBindApp.dataId);
                    messageBuildBindApp.getNetPermanceMonitor().setMsgType(1);
                    messageBuildBindApp.getNetPermanceMonitor().setHost(messageBuildBindApp.host.toString());
                }
                m122344a(context, messageBuildBindApp, 1, z11);
            } else {
                ALog.m122471w(f114921c, "bindApp only allow in main process", new Object[0]);
            }
            this.f114924d.mo122250b();
        } catch (Throwable th2) {
            ALog.m122466e(f114921c, "bindApp exception", th2, new Object[0]);
        }
    }

    @Override // com.taobao.accs.InterfaceC30178b
    /* renamed from: d */
    public void mo122232d(Context context, String str) {
        GlobalClientInfo.getInstance(context).unRegisterService(str);
    }

    @Override // com.taobao.accs.InterfaceC30178b
    /* renamed from: c */
    public void mo122229c(Context context) {
        UtilityImpl.focusDisableService(context);
    }

    @Override // com.taobao.accs.InterfaceC30178b
    /* renamed from: c */
    public Map<String, Boolean> mo122228c() throws Exception {
        SessionCenter.getInstance(this.f114924d.mo122252c()).forceRecreateAccsSession();
        return mo122224b();
    }

    @Override // com.taobao.accs.InterfaceC30178b
    /* renamed from: b */
    public String mo122222b(Context context, String str, String str2, byte[] bArr, String str3, String str4) {
        return mo122223b(context, str, str2, bArr, str3, str4, null);
    }

    @Override // com.taobao.accs.InterfaceC30178b
    /* renamed from: b */
    public String mo122223b(Context context, String str, String str2, byte[] bArr, String str3, String str4, URL url) {
        return mo122221b(context, new ACCSManager.AccsRequest(str, str2, bArr, str3, str4, url, null));
    }

    @Override // com.taobao.accs.InterfaceC30178b
    /* renamed from: b */
    public String mo122221b(Context context, ACCSManager.AccsRequest accsRequest) {
        return mo122201a(context, accsRequest, (String) null, true);
    }

    @Override // com.taobao.accs.InterfaceC30178b
    /* renamed from: b */
    public boolean mo122227b(Context context) {
        return UtilityImpl.m122512i(context);
    }

    /* renamed from: b */
    private Intent m122347b(Context context, int i11) {
        if (i11 != 1 && UtilityImpl.m122502d(context)) {
            ALog.m122467e(f114921c, "getIntent null command:" + i11 + " accs enabled:" + UtilityImpl.m122502d(context), new Object[0]);
            return null;
        }
        Intent intent = new Intent();
        intent.setAction(Constants.ACTION_COMMAND);
        intent.setClassName(context.getPackageName(), C30255j.channelService);
        intent.putExtra("packageName", context.getPackageName());
        intent.putExtra("command", i11);
        intent.putExtra("appKey", this.f114924d.mo122252c());
        intent.putExtra(Constants.KEY_CONFIG_TAG, this.f114923b);
        return intent;
    }

    @Override // com.taobao.accs.InterfaceC30178b
    /* renamed from: b */
    public Map<String, Boolean> mo122224b() throws Exception {
        String strMo122249b = this.f114924d.mo122249b((String) null);
        HashMap map = new HashMap();
        map.put(strMo122249b, Boolean.FALSE);
        if (SessionCenter.getInstance(this.f114924d.mo122252c()).getThrowsException(strMo122249b, 60000L) != null) {
            map.put(strMo122249b, Boolean.TRUE);
        }
        ALog.m122465d(f114921c, "getChannelState " + map.toString(), new Object[0]);
        return map;
    }

    /* renamed from: a */
    private void m122344a(Context context, Message message, int i11, boolean z11) {
        this.f114924d.mo122241a();
        if (message == null) {
            ALog.m122467e(f114921c, "message is null", new Object[0]);
            this.f114924d.mo122244a(Message.buildParameterError(context.getPackageName(), i11), -2);
            return;
        }
        if (i11 == 1) {
            String packageName = message.getPackageName();
            if (this.f114924d.mo122257e(packageName) && !z11) {
                ALog.m122468i(f114921c, "isAppBinded", "package", packageName);
                this.f114924d.mo122244a(message, 200);
                return;
            }
        } else if (i11 != 2) {
            if (i11 == 3 && this.f114924d.mo122248a(message.getPackageName(), message.userinfo) && !z11) {
                ALog.m122468i(f114921c, message.getPackageName() + "/" + message.userinfo + " isUserBinded", "isForceBind", Boolean.valueOf(z11));
                this.f114924d.mo122244a(message, 200);
                return;
            }
        } else if (this.f114924d.mo122259f(message.getPackageName())) {
            ALog.m122468i(f114921c, message.getPackageName() + " isAppUnbinded", new Object[0]);
            this.f114924d.mo122244a(message, 200);
            return;
        }
        ALog.m122468i(f114921c, "sendControlMessage", "command", Integer.valueOf(i11));
        this.f114924d.mo122245a(message, true);
    }

    @Override // com.taobao.accs.InterfaceC30178b
    /* renamed from: b */
    public void mo122226b(AccsConnectStateListener accsConnectStateListener) {
        if (accsConnectStateListener != null) {
            this.f114924d.mo122251b(accsConnectStateListener);
        }
    }

    @Override // com.taobao.accs.InterfaceC30178b
    /* renamed from: a */
    public void mo122208a(Context context, String str) {
        mo122214a(context, str, false);
    }

    @Override // com.taobao.accs.InterfaceC30178b
    /* renamed from: a */
    public void mo122214a(Context context, String str, boolean z11) {
        try {
            ALog.m122468i(f114921c, "bindUser", "userId", str);
            if (UtilityImpl.m122502d(context)) {
                ALog.m122467e(f114921c, "accs disabled", new Object[0]);
                return;
            }
            Intent intentM122347b = m122347b(context, 3);
            if (intentM122347b == null) {
                ALog.m122467e(f114921c, "intent null", new Object[0]);
                m122343a(context, 3, (String) null, (String) null);
                return;
            }
            String strMo122252c = this.f114924d.mo122252c();
            if (TextUtils.isEmpty(strMo122252c)) {
                ALog.m122467e(f114921c, "appKey null", new Object[0]);
                return;
            }
            if (UtilityImpl.m122498c(context) || z11) {
                ALog.m122468i(f114921c, "force bind User", new Object[0]);
                intentM122347b.putExtra(Constants.KEY_FOUCE_BIND, true);
                z11 = true;
            }
            intentM122347b.putExtra("appKey", strMo122252c);
            intentM122347b.putExtra(Constants.KEY_USER_ID, str);
            if (UtilityImpl.isMainProcess(context)) {
                Message messageBuildBindUser = Message.buildBindUser(this.f114924d.mo122249b((String) null), this.f114923b, intentM122347b);
                if (messageBuildBindUser != null && messageBuildBindUser.getNetPermanceMonitor() != null) {
                    messageBuildBindUser.getNetPermanceMonitor().setDataId(messageBuildBindUser.dataId);
                    messageBuildBindUser.getNetPermanceMonitor().setMsgType(2);
                    messageBuildBindUser.getNetPermanceMonitor().setHost(messageBuildBindUser.host.toString());
                }
                m122344a(context, messageBuildBindUser, 3, z11);
            }
            this.f114924d.mo122250b();
        } catch (Throwable th2) {
            ALog.m122466e(f114921c, "bindUser", th2, new Object[0]);
        }
    }

    @Override // com.taobao.accs.InterfaceC30178b
    /* renamed from: a */
    public void mo122205a(Context context) {
        if (UtilityImpl.m122502d(context) || UtilityImpl.m122502d(context)) {
            return;
        }
        Intent intentM122347b = m122347b(context, 4);
        if (intentM122347b == null) {
            m122343a(context, 4, (String) null, (String) null);
            return;
        }
        String strMo122252c = this.f114924d.mo122252c();
        if (TextUtils.isEmpty(strMo122252c)) {
            return;
        }
        intentM122347b.putExtra("appKey", strMo122252c);
        if (UtilityImpl.isMainProcess(context)) {
            m122344a(context, Message.buildUnbindUser(this.f114924d.mo122249b((String) null), this.f114923b, intentM122347b), 4, false);
        }
    }

    @Override // com.taobao.accs.InterfaceC30178b
    /* renamed from: a */
    public String mo122202a(Context context, String str, String str2, byte[] bArr, String str3) {
        return mo122203a(context, str, str2, bArr, str3, (String) null);
    }

    @Override // com.taobao.accs.InterfaceC30178b
    /* renamed from: a */
    public String mo122203a(Context context, String str, String str2, byte[] bArr, String str3, String str4) {
        return mo122204a(context, str, str2, bArr, str3, str4, null);
    }

    @Override // com.taobao.accs.InterfaceC30178b
    /* renamed from: a */
    public String mo122204a(Context context, String str, String str2, byte[] bArr, String str3, String str4, URL url) {
        return mo122199a(context, new ACCSManager.AccsRequest(str, str2, bArr, str3, str4, url, null));
    }

    @Override // com.taobao.accs.InterfaceC30178b
    /* renamed from: a */
    public String mo122199a(Context context, ACCSManager.AccsRequest accsRequest) {
        boolean zM122502d;
        try {
            zM122502d = UtilityImpl.m122502d(context);
        } catch (Throwable th2) {
            C30256k.m122538a("accs", BaseMonitor.ALARM_POINT_REQ_ERROR, accsRequest.serviceId, "1", "data " + th2.toString());
            ALog.m122466e(f114921c, "sendData", th2, "dataid", accsRequest.dataId);
        }
        if (!UtilityImpl.isMainProcess(context)) {
            ALog.m122467e(f114921c, "sendData not in mainprocess", new Object[0]);
            return null;
        }
        if (!zM122502d && accsRequest != null) {
            if (TextUtils.isEmpty(this.f114924d.mo122252c())) {
                C30256k.m122538a("accs", BaseMonitor.ALARM_POINT_REQ_ERROR, accsRequest.serviceId, "1", "data appkey null");
                ALog.m122467e(f114921c, "sendData appkey null", new Object[0]);
                return null;
            }
            this.f114924d.mo122241a();
            Message messageBuildSendData = Message.buildSendData(this.f114924d.mo122249b((String) null), this.f114923b, this.f114924d.mo122256e(), context, context.getPackageName(), accsRequest);
            if (messageBuildSendData != null && messageBuildSendData.getNetPermanceMonitor() != null) {
                messageBuildSendData.getNetPermanceMonitor().onSend();
            }
            if (ALog.isPrintLog(ALog.Level.D) || "accs-impaas".equals(messageBuildSendData.serviceId)) {
                ALog.m122467e(f114921c, "sendMessage", "dataId", messageBuildSendData.getDataId());
            }
            this.f114924d.mo122245a(messageBuildSendData, true);
            return accsRequest.dataId;
        }
        if (zM122502d) {
            C30256k.m122538a("accs", BaseMonitor.ALARM_POINT_REQ_ERROR, accsRequest.serviceId, "1", "accs disable");
        } else {
            C30256k.m122538a("accs", BaseMonitor.ALARM_POINT_REQ_ERROR, "", "1", "data null");
        }
        ALog.m122467e(f114921c, "sendData dataInfo null or disable:" + zM122502d, new Object[0]);
        return null;
    }

    @Override // com.taobao.accs.InterfaceC30178b
    /* renamed from: a */
    public String mo122201a(Context context, ACCSManager.AccsRequest accsRequest, String str, boolean z11) {
        try {
        } catch (Throwable th2) {
            if (accsRequest != null) {
                C30256k.m122538a("accs", BaseMonitor.ALARM_POINT_REQ_ERROR, accsRequest.serviceId, "1", "request " + th2.toString());
                ALog.m122466e(f114921c, "sendRequest", th2, "dataId", accsRequest.dataId);
            }
        }
        if (accsRequest == null) {
            ALog.m122467e(f114921c, "sendRequest request null", new Object[0]);
            C30256k.m122538a("accs", BaseMonitor.ALARM_POINT_REQ_ERROR, null, "1", "request null");
            return null;
        }
        if (!UtilityImpl.isMainProcess(context)) {
            ALog.m122467e(f114921c, "sendRequest not in mainprocess", new Object[0]);
            return null;
        }
        if (UtilityImpl.m122502d(context)) {
            ALog.m122467e(f114921c, "sendRequest disable", new Object[0]);
            C30256k.m122538a("accs", BaseMonitor.ALARM_POINT_REQ_ERROR, accsRequest.serviceId, "1", "accs disable");
            return null;
        }
        if (TextUtils.isEmpty(this.f114924d.mo122252c())) {
            C30256k.m122538a("accs", BaseMonitor.ALARM_POINT_REQ_ERROR, accsRequest.serviceId, "1", "request appkey null");
            ALog.m122467e(f114921c, "sendRequest appkey null", new Object[0]);
            return null;
        }
        this.f114924d.mo122241a();
        Message messageBuildRequest = Message.buildRequest(context, this.f114924d.mo122249b((String) null), this.f114923b, "", str == null ? context.getPackageName() : str, Constants.TARGET_SERVICE_PRE, accsRequest, z11);
        if (messageBuildRequest != null && messageBuildRequest.getNetPermanceMonitor() != null) {
            messageBuildRequest.getNetPermanceMonitor().onSend();
        }
        this.f114924d.mo122245a(messageBuildRequest, true);
        return accsRequest.dataId;
    }

    @Override // com.taobao.accs.InterfaceC30178b
    /* renamed from: a */
    public String mo122200a(Context context, ACCSManager.AccsRequest accsRequest, TaoBaseService.ExtraInfo extraInfo) {
        try {
        } catch (Throwable th2) {
            C30256k.m122538a("accs", BaseMonitor.ALARM_POINT_REQ_ERROR, accsRequest.serviceId, "1", "push response " + th2.toString());
            ALog.m122466e(f114921c, "sendPushResponse dataid:" + accsRequest.dataId, th2, new Object[0]);
        }
        if (context != null && accsRequest != null) {
            C30256k.m122536a("accs", BaseMonitor.ALARM_POINT_REQ_ERROR, "push response total");
            if (UtilityImpl.m122502d(context)) {
                C30256k.m122538a("accs", BaseMonitor.ALARM_POINT_REQ_ERROR, accsRequest.serviceId, "1", "sendPushResponse accs disable");
                return null;
            }
            String strMo122252c = this.f114924d.mo122252c();
            if (TextUtils.isEmpty(strMo122252c)) {
                C30256k.m122538a("accs", BaseMonitor.ALARM_POINT_REQ_ERROR, accsRequest.serviceId, "1", "sendPushResponse appkey null");
                ALog.m122467e(f114921c, "sendPushResponse appkey null", new Object[0]);
                return null;
            }
            if (extraInfo == null) {
                extraInfo = new TaoBaseService.ExtraInfo();
            }
            extraInfo.connType = 1;
            extraInfo.fromHost = "https://" + AccsClientConfig.getConfigByTag(Config.m158027c(context)).getInappHost();
            extraInfo.fromPackage = context.getPackageName();
            ALog.m122468i(f114921c, "sendPushResponse", "isMainProcess", Boolean.valueOf(UtilityImpl.isMainProcess(context)));
            accsRequest.host = new URL(extraInfo.fromHost);
            if (UtilityImpl.isMainProcess(context)) {
                mo122201a(context, accsRequest, context.getPackageName(), false);
            } else {
                Intent intent = new Intent(Constants.ACTION_SEND);
                intent.setClassName(extraInfo.fromPackage, C30255j.msgService);
                intent.putExtra("packageName", context.getPackageName());
                intent.putExtra(Constants.KEY_SEND_REQDATA, accsRequest);
                intent.putExtra("appKey", strMo122252c);
                intent.putExtra(Constants.KEY_CONFIG_TAG, this.f114923b);
                C30174a.m122193a(context, intent);
            }
            return null;
        }
        ALog.m122467e(f114921c, "sendPushResponse input null", C30836f.f118331X, context, "response", accsRequest, "extraInfo", extraInfo);
        C30256k.m122538a("accs", BaseMonitor.ALARM_POINT_REQ_ERROR, "", "1", "sendPushResponse null");
        return null;
    }

    @Override // com.taobao.accs.InterfaceC30178b
    /* renamed from: a */
    public boolean mo122218a() {
        try {
            InterfaceC30190c interfaceC30190c = this.f114924d;
            if (interfaceC30190c != null) {
                return interfaceC30190c.mo122258f();
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // com.taobao.accs.InterfaceC30178b
    @Deprecated
    /* renamed from: a */
    public void mo122206a(Context context, int i11) {
        ACCSClient.setEnvironment(context, i11);
    }

    /* renamed from: a */
    private void m122343a(Context context, int i11, String str, String str2) {
        Intent intent = new Intent(Constants.ACTION_RECEIVE);
        intent.setPackage(context.getPackageName());
        intent.putExtra("command", i11);
        intent.putExtra(Constants.KEY_SERVICE_ID, str);
        intent.putExtra("dataId", str2);
        intent.putExtra("appKey", this.f114924d.mo122252c());
        intent.putExtra(Constants.KEY_CONFIG_TAG, this.f114923b);
        intent.putExtra(Constants.KEY_ERROR_CODE, i11 == 2 ? 200 : 300);
        C30202g.m122327a(context, intent);
    }

    @Override // com.taobao.accs.InterfaceC30178b
    /* renamed from: a */
    public void mo122209a(Context context, String str, int i11) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences(Constants.SP_FILE_NAME, 0).edit();
        if (!TextUtils.isEmpty(str)) {
            editorEdit.putString(Constants.KEY_PROXY_HOST, str);
        }
        editorEdit.putInt(Constants.KEY_PROXY_PORT, i11);
        editorEdit.apply();
    }

    @Override // com.taobao.accs.InterfaceC30178b
    /* renamed from: a */
    public void mo122212a(Context context, String str, String str2, IAppReceiver iAppReceiver) {
        GlobalClientInfo.getInstance(context).setAppReceiver(this.f114923b, iAppReceiver);
        if (!UtilityImpl.isMainProcess(context)) {
            ALog.m122465d(f114921c, "inapp only init in main process!", new Object[0]);
            return;
        }
        ALog.m122465d(f114921c, "startInAppConnection APPKEY:" + str, new Object[0]);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (!TextUtils.equals(this.f114924d.mo122252c(), str)) {
            this.f114924d.mo122253c(str2);
            this.f114924d.mo122255d(str);
        }
        this.f114924d.mo122241a();
    }

    @Override // com.taobao.accs.InterfaceC30178b
    /* renamed from: a */
    public void mo122207a(Context context, ILoginInfo iLoginInfo) {
        GlobalClientInfo.getInstance(context).setLoginInfoImpl(this.f114923b, iLoginInfo);
    }

    @Override // com.taobao.accs.InterfaceC30178b
    /* renamed from: a */
    public boolean mo122220a(String str) {
        return this.f114924d.mo122247a(str);
    }

    @Override // com.taobao.accs.InterfaceC30178b
    /* renamed from: a */
    public boolean mo122219a(int i11) {
        return ErrorCode.isChannelError(i11);
    }

    @Override // com.taobao.accs.InterfaceC30178b
    /* renamed from: a */
    public void mo122211a(Context context, String str, String str2) {
        GlobalClientInfo.getInstance(context).registerService(str, str2);
    }

    @Override // com.taobao.accs.InterfaceC30178b
    /* renamed from: a */
    public void mo122210a(Context context, String str, AccsAbstractDataListener accsAbstractDataListener) {
        GlobalClientInfo.getInstance(context).registerListener(str, accsAbstractDataListener);
    }

    @Override // com.taobao.accs.InterfaceC30178b
    /* renamed from: a */
    public void mo122216a(AccsConnectStateListener accsConnectStateListener) {
        if (accsConnectStateListener != null) {
            this.f114924d.mo122243a(accsConnectStateListener);
        }
    }

    @Override // com.taobao.accs.InterfaceC30178b
    /* renamed from: a */
    public void mo122217a(String str, String str2, String str3, short s11, String str4, Map<Integer, String> map) {
        this.f114924d.mo122245a(Message.buildPushAck(this.f114924d.mo122249b((String) null), this.f114923b, str, str2, str3, true, s11, str4, map), true);
    }

    @Override // com.taobao.accs.InterfaceC30178b
    /* renamed from: a */
    public void mo122215a(AccsClientConfig accsClientConfig) {
        this.f114924d.mo122242a(accsClientConfig);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m122345a(InterfaceC30190c interfaceC30190c) {
        ThreadPoolExecutorFactory.schedule(new RunnableC30210b(this, interfaceC30190c), this.f114925e.nextInt(6), TimeUnit.SECONDS);
    }
}
