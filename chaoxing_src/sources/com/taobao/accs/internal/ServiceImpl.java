package com.taobao.accs.internal;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Process;
import android.os.RemoteException;
import android.text.TextUtils;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.taobao.accs.ACCSManager;
import com.taobao.accs.client.C30191a;
import com.taobao.accs.client.GlobalClientInfo;
import com.taobao.accs.common.Constants;
import com.taobao.accs.common.ThreadPoolExecutorFactory;
import com.taobao.accs.data.C30202g;
import com.taobao.accs.data.Message;
import com.taobao.accs.net.AbstractC30214a;
import com.taobao.accs.net.C30224k;
import com.taobao.accs.net.C30235v;
import com.taobao.accs.p440ut.p441a.C30241c;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.BaseMonitor;
import com.taobao.accs.utl.C30256k;
import com.taobao.accs.utl.C30262q;
import com.taobao.accs.utl.UTMini;
import com.taobao.accs.utl.UtilityImpl;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.android.agoo.service.IMessageService;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class ServiceImpl extends AbstractC30212d {

    /* renamed from: b */
    private Service f114927b;

    /* renamed from: c */
    private Context f114928c;

    /* renamed from: d */
    private long f114929d;

    /* renamed from: e */
    private String f114930e;

    /* renamed from: f */
    private final IMessageService.Stub f114931f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.taobao.accs.internal.ServiceImpl$1 */
    class BinderC302081 extends IMessageService.Stub {
        @Override // org.android.agoo.service.IMessageService
        public boolean ping() throws RemoteException {
            return true;
        }

        @Override // org.android.agoo.service.IMessageService
        public void probe() throws RemoteException {
            ALog.m122465d("ServiceImpl", "ReceiverImpl probeTaoBao begin......messageServiceBinder [probe]", new Object[0]);
            ThreadPoolExecutorFactory.execute(new RunnableC30213e(this));
        }

        public BinderC302081() {
        }
    }

    /* renamed from: b */
    private void m122356b(Intent intent) {
        Message.ReqType reqType;
        URL url;
        Message messageBuildRequest;
        Message messageBuildUnbindUser;
        int intExtra = intent.getIntExtra("command", -1);
        ALog.m122468i("ServiceImpl", "handleCommand", "command", Integer.valueOf(intExtra));
        String stringExtra = intent.getStringExtra("packageName");
        String stringExtra2 = intent.getStringExtra(Constants.KEY_SERVICE_ID);
        String stringExtra3 = intent.getStringExtra(Constants.KEY_USER_ID);
        String stringExtra4 = intent.getStringExtra("appKey");
        String stringExtra5 = intent.getStringExtra(Constants.KEY_CONFIG_TAG);
        String stringExtra6 = intent.getStringExtra(Constants.KEY_TTID);
        intent.getStringExtra("sid");
        intent.getStringExtra(Constants.KEY_ANTI_BRUSH_COOKIE);
        if (intExtra == 201) {
            m122353a(Message.BuildPing(true, 0), true);
            m122358d();
        }
        if (intExtra <= 0 || TextUtils.isEmpty(stringExtra)) {
            return;
        }
        AbstractC30214a abstractC30214aM122364b = AbstractC30212d.m122364b(this.f114928c, stringExtra5, true);
        if (abstractC30214aM122364b == null) {
            ALog.m122467e("ServiceImpl", "no connection", Constants.KEY_CONFIG_TAG, stringExtra5, "command", Integer.valueOf(intExtra));
            return;
        }
        abstractC30214aM122364b.mo122367a();
        if (intExtra != 1) {
            if (intExtra == 2) {
                ALog.m122467e("ServiceImpl", "onHostStartCommand COMMAND_UNBIND_APP", new Object[0]);
                if (abstractC30214aM122364b.m122391j().m122272d(stringExtra)) {
                    Message messageBuildUnbindApp = Message.buildUnbindApp(abstractC30214aM122364b.mo122376b((String) null), stringExtra);
                    ALog.m122468i("ServiceImpl", stringExtra + " isAppUnbinded", new Object[0]);
                    abstractC30214aM122364b.m122380b(messageBuildUnbindApp, 200);
                    return;
                }
            } else if (intExtra == 5) {
                messageBuildUnbindUser = Message.buildBindService(abstractC30214aM122364b.mo122376b((String) null), stringExtra2);
            } else if (intExtra == 6) {
                messageBuildUnbindUser = Message.buildUnbindService(stringExtra, stringExtra2);
            } else if (intExtra == 3) {
                messageBuildUnbindUser = Message.buildBindUser(stringExtra, stringExtra3);
                if (abstractC30214aM122364b.m122391j().m122270b(stringExtra, stringExtra3) && !intent.getBooleanExtra(Constants.KEY_FOUCE_BIND, false)) {
                    ALog.m122468i("ServiceImpl", stringExtra + "/" + stringExtra3 + " isUserBinded", new Object[0]);
                    if (messageBuildUnbindUser != null) {
                        abstractC30214aM122364b.m122380b(messageBuildUnbindUser, 200);
                        return;
                    }
                    return;
                }
            } else if (intExtra == 4) {
                messageBuildUnbindUser = Message.buildUnbindUser(stringExtra);
            } else if (intExtra == 100) {
                byte[] byteArrayExtra = intent.getByteArrayExtra("data");
                String stringExtra7 = intent.getStringExtra("dataId");
                String stringExtra8 = intent.getStringExtra("target");
                String stringExtra9 = intent.getStringExtra(Constants.KEY_BUSINESSID);
                String stringExtra10 = intent.getStringExtra(Constants.KEY_EXT_TAG);
                try {
                    reqType = (Message.ReqType) intent.getSerializableExtra(Constants.KEY_SEND_TYPE);
                } catch (Exception unused) {
                    reqType = null;
                }
                if (byteArrayExtra != null) {
                    try {
                        url = new URL("https://" + ((C30235v) abstractC30214aM122364b).m122446p());
                    } catch (MalformedURLException e11) {
                        e11.printStackTrace();
                        url = null;
                    }
                    ACCSManager.AccsRequest accsRequest = new ACCSManager.AccsRequest(stringExtra3, stringExtra2, byteArrayExtra, stringExtra7, stringExtra8, url, stringExtra9);
                    accsRequest.setTag(stringExtra10);
                    if (reqType == null) {
                        messageBuildRequest = Message.buildSendData(abstractC30214aM122364b.mo122376b((String) null), stringExtra5, abstractC30214aM122364b.f114950i.getStoreId(), this.f114928c, stringExtra, accsRequest, false);
                    } else if (reqType == Message.ReqType.REQ) {
                        messageBuildRequest = Message.buildRequest(this.f114928c, abstractC30214aM122364b.mo122376b((String) null), stringExtra5, abstractC30214aM122364b.f114950i.getStoreId(), stringExtra, Constants.TARGET_SERVICE_PRE, accsRequest, false);
                    }
                    messageBuildUnbindUser = messageBuildRequest;
                }
            } else if (intExtra == 106) {
                intent.setAction(Constants.ACTION_RECEIVE);
                intent.putExtra("command", -1);
                C30202g.m122326a().m122337b(this.f114928c, intent);
                return;
            }
            messageBuildUnbindUser = null;
        } else {
            if (!stringExtra.equals(this.f114928c.getPackageName())) {
                ALog.m122467e("ServiceImpl", "handleCommand bindapp pkg error", new Object[0]);
                return;
            }
            messageBuildUnbindUser = Message.buildBindApp(this.f114928c, stringExtra5, stringExtra4, intent.getStringExtra("app_sercet"), stringExtra, stringExtra6, intent.getStringExtra("appVersion"));
            abstractC30214aM122364b.f114942a = stringExtra6;
            if (abstractC30214aM122364b.m122391j().m122271c(stringExtra) && !intent.getBooleanExtra(Constants.KEY_FOUCE_BIND, false)) {
                ALog.m122468i("ServiceImpl", stringExtra + " isAppBinded", new Object[0]);
                abstractC30214aM122364b.m122380b(messageBuildUnbindUser, 200);
                return;
            }
        }
        if (messageBuildUnbindUser == null) {
            ALog.m122467e("ServiceImpl", "message is null", new Object[0]);
            abstractC30214aM122364b.m122380b(Message.buildParameterError(stringExtra, intExtra), -2);
        } else {
            ALog.m122465d("ServiceImpl", "try send message", new Object[0]);
            if (messageBuildUnbindUser.getNetPermanceMonitor() != null) {
                messageBuildUnbindUser.getNetPermanceMonitor().onSend();
            }
            abstractC30214aM122364b.m122381b(messageBuildUnbindUser, true);
        }
    }

    @Override // com.taobao.accs.internal.AbstractC30212d, com.taobao.accs.base.IBaseService
    public boolean onUnbind(Intent intent) {
        return false;
    }

    /* renamed from: c */
    private void m122357c() {
        ConcurrentHashMap<String, AbstractC30214a> concurrentHashMap = AbstractC30212d.f114936a;
        if (concurrentHashMap == null || concurrentHashMap.size() == 0) {
            return;
        }
        Iterator<Map.Entry<String, AbstractC30214a>> it = AbstractC30212d.f114936a.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().mo122377b();
        }
    }

    /* renamed from: d */
    private void m122358d() {
        ConcurrentHashMap<String, AbstractC30214a> concurrentHashMap = AbstractC30212d.f114936a;
        if (concurrentHashMap == null || concurrentHashMap.size() == 0) {
            return;
        }
        Iterator<Map.Entry<String, AbstractC30214a>> it = AbstractC30212d.f114936a.entrySet().iterator();
        while (it.hasNext()) {
            C30241c c30241cMo122382c = it.next().getValue().mo122382c();
            if (c30241cMo122382c != null) {
                c30241cMo122382c.f115071h = this.f114929d;
                c30241cMo122382c.m122457a();
            }
        }
    }

    /* renamed from: e */
    private void m122359e() {
        ConcurrentHashMap<String, AbstractC30214a> concurrentHashMap = AbstractC30212d.f114936a;
        if (concurrentHashMap == null || concurrentHashMap.size() == 0) {
            return;
        }
        Iterator<Map.Entry<String, AbstractC30214a>> it = AbstractC30212d.f114936a.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().mo122386e();
        }
    }

    @Override // com.taobao.accs.internal.AbstractC30212d
    /* renamed from: a */
    public int mo122360a(Intent intent) {
        String action;
        Bundle extras;
        if (ALog.isPrintLog(ALog.Level.I)) {
            ALog.m122468i("ServiceImpl", "onHostStartCommand", CommonCode.Resolution.HAS_RESOLUTION_FROM_APK, intent);
        }
        try {
            if (ALog.isPrintLog(ALog.Level.D) && intent != null && (extras = intent.getExtras()) != null) {
                for (String str : extras.keySet()) {
                    ALog.m122465d("ServiceImpl", "onHostStartCommand", "key", str, " value", extras.get(str));
                }
            }
            int iM122553c = C30262q.m122553c();
            if (iM122553c > 3) {
                ALog.m122467e("ServiceImpl", "onHostStartCommand load SO fail 4 times, don't auto restart", new Object[0]);
                C30256k.m122537a("accs", BaseMonitor.COUNT_POINT_SOFAIL, UtilityImpl.m122479a(iM122553c), 0.0d);
            }
            action = intent == null ? null : intent.getAction();
        } finally {
            try {
                return 2;
            } finally {
            }
        }
        if (!TextUtils.isEmpty(action)) {
            m122352a(intent, action);
            return 2;
        }
        m122355b();
        m122354a(false, false);
        return 2;
    }

    public ServiceImpl(Service service) {
        super(service);
        this.f114927b = null;
        this.f114930e = "unknown";
        this.f114931f = new BinderC302081();
        this.f114927b = service;
        this.f114928c = service.getApplicationContext();
    }

    @Override // com.taobao.accs.internal.AbstractC30212d, com.taobao.accs.base.IBaseService
    public IBinder onBind(Intent intent) {
        String action = intent.getAction();
        ALog.m122465d("ServiceImpl", "accs probeTaoBao begin......action=" + action, new Object[0]);
        if (!TextUtils.isEmpty(action) && TextUtils.equals(action, "org.agoo.android.intent.action.PING_V4")) {
            UTMini.getInstance().commitEvent(66001, "probeChannelService", UtilityImpl.m122513j(this.f114928c), intent.getStringExtra("source"));
            return this.f114931f;
        }
        return null;
    }

    @Override // com.taobao.accs.internal.AbstractC30212d, com.taobao.accs.base.IBaseService
    public void onCreate() {
        super.onCreate();
        m122351a();
    }

    @Override // com.taobao.accs.internal.AbstractC30212d, com.taobao.accs.base.IBaseService
    public void onDestroy() {
        super.onDestroy();
        ALog.m122467e("ServiceImpl", "Service onDestroy", new Object[0]);
        UtilityImpl.m122486a(this.f114928c, Constants.SP_KEY_SERVICE_END, System.currentTimeMillis());
        this.f114927b = null;
        this.f114928c = null;
        m122359e();
        Process.killProcess(Process.myPid());
    }

    /* renamed from: a */
    private void m122351a() {
        ALog.m122465d("ServiceImpl", "init start", new Object[0]);
        GlobalClientInfo.getInstance(this.f114928c);
        C30191a.f114826f.incrementAndGet();
        this.f114929d = System.currentTimeMillis();
        this.f114930e = UtilityImpl.m122510h(this.f114928c);
        if (ALog.isPrintLog(ALog.Level.I)) {
            ALog.m122468i("ServiceImpl", "init", "sdkVersion", 221, "procStart", Integer.valueOf(C30191a.f114826f.intValue()));
        }
        UTMini.getInstance().commitEvent(66001, "START", UtilityImpl.m122509h(), "PROXY");
        long jM122515k = UtilityImpl.m122515k(this.f114928c);
        ALog.m122465d("ServiceImpl", "getServiceAliveTime", "aliveTime", Long.valueOf(jM122515k));
        if (jM122515k > 20000) {
            C30256k.m122537a("accs", BaseMonitor.COUNT_SERVICE_ALIVE, "", jM122515k / 1000);
        }
        UtilityImpl.m122486a(this.f114928c, Constants.SP_KEY_SERVICE_START, System.currentTimeMillis());
        UTMini.getInstance().commitEvent(66001, "NOTIFY", UtilityImpl.m122520o(this.f114928c));
    }

    /* renamed from: a */
    private void m122352a(Intent intent, String str) {
        ALog.m122465d("ServiceImpl", "handleAction", "action", str);
        try {
            if (!TextUtils.isEmpty(str) && "org.agoo.android.intent.action.PING_V4".equals(str)) {
                String stringExtra = intent.getStringExtra("source");
                ALog.m122468i("ServiceImpl", "org.agoo.android.intent.action.PING_V4,start channel by brothers", "serviceStart", Integer.valueOf(C30191a.f114826f.intValue()), "source" + stringExtra);
                C30256k.m122537a("accs", "startChannel", stringExtra, 0.0d);
                if (C30191a.m122263c()) {
                    C30256k.m122537a("accs", "createChannel", stringExtra, 0.0d);
                }
            }
            m122355b();
            if (TextUtils.equals(str, "android.intent.action.PACKAGE_REMOVED")) {
                return;
            }
            if (TextUtils.equals(str, "android.net.conn.CONNECTIVITY_CHANGE")) {
                String strM122510h = UtilityImpl.m122510h(this.f114928c);
                boolean zM122512i = UtilityImpl.m122512i(this.f114928c);
                ALog.m122468i("ServiceImpl", "network change:" + this.f114930e + " to " + strM122510h, new Object[0]);
                if (zM122512i) {
                    this.f114930e = strM122510h;
                    m122357c();
                    m122354a(true, false);
                    UTMini.getInstance().commitEvent(66001, "CONNECTIVITY_CHANGE", strM122510h, UtilityImpl.m122509h(), "0");
                }
                if (strM122510h.equals("unknown")) {
                    m122357c();
                    this.f114930e = strM122510h;
                    return;
                }
                return;
            }
            if (TextUtils.equals(str, "android.intent.action.BOOT_COMPLETED")) {
                m122354a(true, false);
                return;
            }
            if (TextUtils.equals(str, "android.intent.action.USER_PRESENT")) {
                ALog.m122465d("ServiceImpl", "action android.intent.action.USER_PRESENT", new Object[0]);
                m122354a(true, false);
            } else if (str.equals(Constants.ACTION_COMMAND)) {
                m122356b(intent);
            } else if (str.equals(Constants.ACTION_START_FROM_AGOO)) {
                ALog.m122468i("ServiceImpl", "ACTION_START_FROM_AGOO", new Object[0]);
            }
        } catch (Throwable th2) {
            ALog.m122466e("ServiceImpl", "handleAction", th2, new Object[0]);
        }
    }

    /* renamed from: b */
    private synchronized void m122355b() {
        ConcurrentHashMap<String, AbstractC30214a> concurrentHashMap = AbstractC30212d.f114936a;
        if (concurrentHashMap != null && concurrentHashMap.size() != 0) {
            for (Map.Entry<String, AbstractC30214a> entry : AbstractC30212d.f114936a.entrySet()) {
                AbstractC30214a value = entry.getValue();
                if (value == null) {
                    ALog.m122467e("ServiceImpl", "tryConnect connection null", "appkey", value.m122390i());
                    return;
                }
                ALog.m122468i("ServiceImpl", "tryConnect", "appkey", value.m122390i(), Constants.KEY_CONFIG_TAG, entry.getKey());
                if (value.m122393l() && TextUtils.isEmpty(value.f114950i.getAppSecret())) {
                    ALog.m122467e("ServiceImpl", "tryConnect secret is null", new Object[0]);
                } else {
                    value.mo122367a();
                }
            }
            return;
        }
        ALog.m122471w("ServiceImpl", "tryConnect no connections", new Object[0]);
    }

    /* renamed from: a */
    private void m122353a(Message message, boolean z11) {
        ConcurrentHashMap<String, AbstractC30214a> concurrentHashMap = AbstractC30212d.f114936a;
        if (concurrentHashMap == null || concurrentHashMap.size() == 0) {
            return;
        }
        Iterator<Map.Entry<String, AbstractC30214a>> it = AbstractC30212d.f114936a.entrySet().iterator();
        while (it.hasNext()) {
            AbstractC30214a value = it.next().getValue();
            if (value instanceof C30224k) {
                value.mo122373a(true, false);
            } else {
                value.m122381b(message, z11);
            }
        }
    }

    /* renamed from: a */
    private void m122354a(boolean z11, boolean z12) {
        ConcurrentHashMap<String, AbstractC30214a> concurrentHashMap = AbstractC30212d.f114936a;
        if (concurrentHashMap == null || concurrentHashMap.size() == 0) {
            return;
        }
        Iterator<Map.Entry<String, AbstractC30214a>> it = AbstractC30212d.f114936a.entrySet().iterator();
        while (it.hasNext()) {
            AbstractC30214a value = it.next().getValue();
            value.mo122373a(z11, z12);
            ALog.m122468i("ServiceImpl", "ping connection", "appkey", value.m122390i());
        }
    }
}
