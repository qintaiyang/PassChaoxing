package org.android.agoo.control;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.text.TextUtils;
import android.util.Base64;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.taobao.accs.base.TaoBaseService;
import com.taobao.accs.client.C30191a;
import com.taobao.accs.common.Constants;
import com.taobao.accs.common.ThreadPoolExecutorFactory;
import com.taobao.accs.p438a.C30174a;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.C30255j;
import com.taobao.accs.utl.UTMini;
import com.taobao.accs.utl.UtilityImpl;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import javax.crypto.spec.SecretKeySpec;
import mt.C37811a;
import org.android.agoo.common.AgooConstants;
import org.android.agoo.common.C38283a;
import org.android.agoo.common.Config;
import org.android.agoo.common.MsgDO;
import org.android.agoo.message.MessageService;
import org.android.agoo.service.SendMessage;
import org.json.JSONArray;
import org.json.JSONObject;
import p929rq.C39598f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class AgooFactory {
    private static final String DEAL_MESSAGE = "accs.msgRecevie";
    private static final String TAG = "AgooFactory";
    private static Context mContext;
    protected NotifManager notifyManager = null;
    private MessageService messageService = null;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: org.android.agoo.control.AgooFactory$a */
    public static class ServiceConnectionC38284a implements ServiceConnection {

        /* renamed from: a */
        private Intent f141223a;

        /* renamed from: b */
        private String f141224b;

        /* renamed from: c */
        private SendMessage f141225c;

        /* renamed from: d */
        private ServiceConnection f141226d = this;

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            ALog.m122465d(AgooFactory.TAG, "MessageConnection disConnected", new Object[0]);
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            ALog.m122465d(AgooFactory.TAG, "MessageConnection conneted:" + componentName, new Object[0]);
            this.f141225c = SendMessage.Stub.asInterface(iBinder);
            ALog.m122465d(AgooFactory.TAG, "onConnected current tid:" + Thread.currentThread().getId(), new Object[0]);
            ALog.m122465d(AgooFactory.TAG, "MessageConnection sent:" + this.f141223a, new Object[0]);
            if (this.f141225c != null) {
                ThreadPoolExecutorFactory.execute(new RunnableC38291f(this));
            }
        }

        public ServiceConnectionC38284a(String str, Intent intent) {
            this.f141224b = str;
            this.f141223a = intent;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: org.android.agoo.control.AgooFactory$b */
    public class RunnableC38285b implements Runnable {

        /* renamed from: b */
        private String f141228b;

        /* renamed from: c */
        private Intent f141229c;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC38285b(String str, Intent intent) {
            this.f141228b = str;
            this.f141229c = intent;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                ALog.m122465d(AgooFactory.TAG, "running tid:" + Thread.currentThread().getId() + ",pack=" + this.f141228b, new Object[0]);
                AgooFactory.mContext.sendBroadcast(this.f141229c);
                StringBuilder sb2 = new StringBuilder();
                sb2.append("SendMessageRunnable for accs,pack=");
                sb2.append(this.f141228b);
                ALog.m122465d(AgooFactory.TAG, sb2.toString(), new Object[0]);
                try {
                    this.f141229c.setPackage(this.f141228b);
                    this.f141229c.setAction(AgooConstants.INTENT_FROM_AGOO_MESSAGE);
                    C30174a.m122193a(AgooFactory.mContext, this.f141229c);
                } catch (Throwable unused) {
                }
                Intent intent = new Intent(AgooConstants.BINDER_MSGRECEIVER_ACTION);
                intent.setPackage(this.f141228b);
                ALog.m122465d(AgooFactory.TAG, "this message pack:" + this.f141228b, new Object[0]);
                ALog.m122465d(AgooFactory.TAG, "start to service...", new Object[0]);
                boolean zBindService = AgooFactory.mContext.bindService(intent, new ServiceConnectionC38284a(this.f141229c.getStringExtra("id"), this.f141229c), 17);
                ALog.m122465d(AgooFactory.TAG, "start service ret:" + zBindService, new Object[0]);
                if (!zBindService) {
                    ALog.m122465d(AgooFactory.TAG, "SendMessageRunnable is error", new Object[0]);
                }
            } catch (Throwable th2) {
                ALog.m122467e(AgooFactory.TAG, "SendMessageRunnable is error,e=" + th2.toString(), new Object[0]);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    private static final boolean checkPackage(Context context, String str) {
        return context.getPackageManager().getApplicationInfo(str, 0) != null;
    }

    public void msgRecevie(byte[] bArr, String str) {
        msgRecevie(bArr, str, null);
    }

    public void saveMsg(byte[] bArr) {
        saveMsg(bArr, null);
    }

    private static Bundle getFlag(long j11, MsgDO msgDO) {
        Bundle bundle = new Bundle();
        try {
            char[] charArray = Long.toBinaryString(j11).toCharArray();
            if (charArray != null && 8 <= charArray.length) {
                if (8 <= charArray.length) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("");
                    sb2.append(Integer.parseInt("" + charArray[1] + charArray[2] + charArray[3] + charArray[4], 2));
                    bundle.putString(AgooConstants.MESSAGE_ENCRYPTED, sb2.toString());
                    if (charArray[6] == '1') {
                        bundle.putString(AgooConstants.MESSAGE_REPORT, "1");
                        msgDO.reportStr = "1";
                    }
                    if (charArray[7] == '1') {
                        bundle.putString("notify", "1");
                    }
                }
                if (9 <= charArray.length && charArray[8] == '1') {
                    bundle.putString(AgooConstants.MESSAGE_HAS_TEST, "1");
                }
                if (10 <= charArray.length && charArray[9] == '1') {
                    bundle.putString(AgooConstants.MESSAGE_DUPLICATE, "1");
                }
                if (11 <= charArray.length && charArray[10] == '1') {
                    bundle.putInt("popup", 1);
                }
            }
        } catch (Throwable unused) {
        }
        return bundle;
    }

    public static String parseEncryptedMsg(String str) {
        byte[] bArrM158038a;
        String str2 = null;
        try {
            String strM158019a = Config.m158019a(mContext);
            String strM158024b = Config.m158024b(mContext);
            String strM122513j = UtilityImpl.m122513j(mContext);
            if (TextUtils.isEmpty(strM158024b)) {
                ALog.m122467e(TAG, "getAppsign secret null", new Object[0]);
                bArrM158038a = null;
            } else {
                bArrM158038a = C38283a.m158038a(strM158024b.getBytes("utf-8"), (strM158019a + strM122513j).getBytes("utf-8"));
            }
            if (bArrM158038a == null || bArrM158038a.length <= 0) {
                ALog.m122467e(TAG, "aesDecrypt key is null!", new Object[0]);
            } else {
                str2 = new String(C38283a.m158037a(Base64.decode(str, 8), new SecretKeySpec(C38283a.m158036a(bArrM158038a), C37811a.f139583c), C38283a.m158036a(strM158019a.getBytes("utf-8"))), "utf-8");
            }
        } catch (Throwable th2) {
            ALog.m122466e(TAG, "parseEncryptedMsg failure: ", th2, new Object[0]);
        }
        return TextUtils.isEmpty(str2) ? parseEncryptedMsgByOldDid(str) : str2;
    }

    private static String parseEncryptedMsgByOldDid(String str) {
        byte[] bArrM158038a;
        try {
            String strM122501d = UtilityImpl.m122501d(Constants.SP_FILE_NAME, mContext);
            if (TextUtils.isEmpty(strM122501d) || TextUtils.equals(strM122501d, UtilityImpl.m122513j(mContext))) {
                return null;
            }
            String strM158019a = Config.m158019a(mContext);
            String strM158024b = Config.m158024b(mContext);
            if (TextUtils.isEmpty(strM158024b)) {
                ALog.m122467e(TAG, "oldDid getAppsign secret null", new Object[0]);
                bArrM158038a = null;
            } else {
                bArrM158038a = C38283a.m158038a(strM158024b.getBytes("utf-8"), (strM158019a + strM122501d).getBytes("utf-8"));
            }
            if (bArrM158038a != null && bArrM158038a.length > 0) {
                return new String(C38283a.m158037a(Base64.decode(str, 8), new SecretKeySpec(C38283a.m158036a(bArrM158038a), C37811a.f139583c), C38283a.m158036a(strM158019a.getBytes("utf-8"))), "utf-8");
            }
            ALog.m122467e(TAG, "oldDid aesDecrypt key is null!", new Object[0]);
            return null;
        } catch (Throwable th2) {
            ALog.m122466e(TAG, "oldDid parseEncryptedMsg failure: ", th2, new Object[0]);
            return null;
        }
    }

    private void sendMsgByBindService(String str, Intent intent) {
        try {
            if (ALog.isPrintLog(ALog.Level.D)) {
                ALog.m122465d(TAG, "onHandleMessage current tid:" + Thread.currentThread().getId(), new Object[0]);
            }
            ThreadPoolExecutorFactory.execute(new RunnableC38285b(str, intent));
        } catch (Throwable th2) {
            ALog.m122466e(TAG, "sendMsgByBindService error >>", th2, new Object[0]);
        }
    }

    private void sendMsgToBussiness(Context context, String str, Bundle bundle, boolean z11, String str2, TaoBaseService.ExtraInfo extraInfo) {
        Intent intent = new Intent();
        intent.setAction(AgooConstants.INTENT_FROM_AGOO_MESSAGE);
        intent.setPackage(str);
        intent.putExtras(bundle);
        intent.putExtra("type", "common-push");
        intent.putExtra(AgooConstants.MESSAGE_SOURCE, str2);
        intent.addFlags(32);
        try {
            Bundle bundle2 = new Bundle();
            bundle2.putSerializable(AgooConstants.MESSAGE_ACCS_EXTRA, extraInfo);
            intent.putExtra(AgooConstants.MESSAGE_AGOO_BUNDLE, bundle2);
        } catch (Throwable th2) {
            ALog.m122466e(TAG, "sendMsgToBussiness", th2, new Object[0]);
        }
        if (ALog.isPrintLog(ALog.Level.I)) {
            ALog.m122468i(TAG, "sendMsgToBussiness intent:" + bundle.toString() + ",utdid=" + C30255j.m122534b(context) + ",pack=" + str + ",agooFlag=" + z11, new Object[0]);
        }
        if (z11) {
            UTMini.getInstance().commitEvent(AgooConstants.AGOO_EVENT_ID, DEAL_MESSAGE, C30255j.m122534b(context), "agooMsg", "15");
            sendMsgByBindService(str, intent);
        } else {
            intent.setClassName(str, C30191a.m122262b());
            C30174a.m122193a(context, intent);
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:45|(2:47|(1:49)(4:51|33|65|82))(1:52)|50|53|77|54|(1:56)|61|(1:63)(1:64)|65|82) */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x020f, code lost:
    
        if (com.taobao.accs.utl.ALog.isPrintLog(com.taobao.accs.utl.ALog.Level.I) != false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0211, code lost:
    
        com.taobao.accs.utl.ALog.m122468i(org.android.agoo.control.AgooFactory.TAG, "agoo msg has no time", new java.lang.Object[0]);
     */
    /* JADX WARN: Removed duplicated region for block: B:75:0x02e5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Bundle msgReceiverPreHandler(byte[] bArr, String str, TaoBaseService.ExtraInfo extraInfo, boolean z11) {
        Bundle bundle;
        JSONArray jSONArray;
        int i11;
        String str2;
        StringBuilder sb2;
        boolean z12;
        String str3;
        int i12;
        String str4 = SocializeProtocolConstants.PROTOCOL_KEY_EXTEND;
        Bundle bundle2 = null;
        try {
            if (bArr != null) {
                try {
                    if (bArr.length > 0) {
                        String str5 = new String(bArr, "utf-8");
                        if (ALog.isPrintLog(ALog.Level.I)) {
                            ALog.m122468i(TAG, "msgRecevie,message--->[" + str5 + "],utdid=" + C30255j.m122534b(mContext), new Object[0]);
                        }
                        if (TextUtils.isEmpty(str5)) {
                            UTMini.getInstance().commitEvent(AgooConstants.AGOO_EVENT_ID, DEAL_MESSAGE, C30255j.m122534b(mContext), "message==null");
                            ALog.m122468i(TAG, "handleMessage message==null,utdid=" + C30255j.m122534b(mContext), new Object[0]);
                            return null;
                        }
                        JSONArray jSONArray2 = new JSONArray(str5);
                        int length = jSONArray2.length();
                        StringBuilder sb3 = new StringBuilder();
                        StringBuilder sb4 = new StringBuilder();
                        Bundle bundle3 = null;
                        String str6 = null;
                        int i13 = 0;
                        while (i13 < length) {
                            bundle3 = new Bundle();
                            bundle = bundle2;
                            JSONObject jSONObject = jSONArray2.getJSONObject(i13);
                            if (jSONObject == null) {
                                jSONArray = jSONArray2;
                                sb2 = sb4;
                                i12 = i13;
                                str2 = str4;
                                str3 = str5;
                                i11 = length;
                            } else {
                                MsgDO msgDO = new MsgDO();
                                jSONArray = jSONArray2;
                                String string = jSONObject.getString("p");
                                String string2 = str6;
                                String string3 = jSONObject.getString("i");
                                i11 = length;
                                String string4 = jSONObject.getString("b");
                                String str7 = str5;
                                long j11 = jSONObject.getLong(C39598f.f143720f);
                                if (!jSONObject.isNull(str4)) {
                                    string2 = jSONObject.getString(str4);
                                }
                                str2 = str4;
                                String str8 = string2;
                                int iOptInt = jSONObject.optInt("c", -1);
                                int i14 = i11 - 1;
                                msgDO.msgIds = string3;
                                msgDO.extData = str8;
                                msgDO.removePacks = string;
                                msgDO.messageSource = str;
                                if (TextUtils.isEmpty(string4)) {
                                    msgDO.errorCode = "11";
                                    this.notifyManager.handlerACKMessage(msgDO, extraInfo);
                                } else if (TextUtils.isEmpty(string)) {
                                    msgDO.errorCode = "12";
                                    this.notifyManager.handlerACKMessage(msgDO, extraInfo);
                                } else if (j11 == -1) {
                                    msgDO.errorCode = "13";
                                    this.notifyManager.handlerACKMessage(msgDO, extraInfo);
                                } else if (checkPackage(mContext, string)) {
                                    Bundle flag = getFlag(j11, msgDO);
                                    String string5 = flag.getString(AgooConstants.MESSAGE_ENCRYPTED);
                                    sb2 = sb4;
                                    if (!mContext.getPackageName().equals(string)) {
                                        z12 = true;
                                    } else if (TextUtils.equals(string5, Integer.toString(4))) {
                                        z12 = false;
                                    } else {
                                        ALog.m122467e(TAG, "msgRecevie msg encrypted flag not exist, cannot prase!!!", new Object[0]);
                                        UTMini.getInstance().commitEvent(AgooConstants.AGOO_EVENT_ID, DEAL_MESSAGE, C30255j.m122534b(mContext), "encrypted!=4", "15");
                                        msgDO.errorCode = "24";
                                        this.notifyManager.handlerACKMessage(msgDO, extraInfo);
                                        i12 = i13;
                                        str3 = str7;
                                        bundle3 = bundle3;
                                        str6 = str8;
                                    }
                                    bundle3.putAll(flag);
                                    String string6 = jSONObject.getString("t");
                                    if (!TextUtils.isEmpty(string6)) {
                                        bundle3.putString("time", string6);
                                    }
                                    bundle3.putLong(AgooConstants.MESSAGE_TRACE, System.currentTimeMillis());
                                    bundle3.putString("id", string3);
                                    bundle3.putString("body", string4);
                                    bundle3.putString("source", string);
                                    bundle3.putString(AgooConstants.MESSAGE_FROM_APPKEY, Config.m158019a(mContext));
                                    bundle3.putString(AgooConstants.MESSAGE_EXT, str8);
                                    str3 = str7;
                                    bundle3.putString(AgooConstants.MESSAGE_ORI, str3);
                                    bundle3.putInt("channel", iOptInt);
                                    if (z11) {
                                        bundle3 = bundle3;
                                        i12 = i13;
                                        sendMsgToBussiness(mContext, string, bundle3, z12, str, extraInfo);
                                    } else {
                                        bundle3 = bundle3;
                                        i12 = i13;
                                        bundle3.putString("type", "common-push");
                                        bundle3.putString(AgooConstants.MESSAGE_SOURCE, str);
                                    }
                                    str6 = str8;
                                } else {
                                    ALog.m122465d(TAG, "msgRecevie checkpackage is del,pack=" + string, new Object[0]);
                                    UTMini.getInstance().commitEvent(AgooConstants.AGOO_EVENT_ID, DEAL_MESSAGE, C30255j.m122534b(mContext), "deletePack", string);
                                    sb4.append(string);
                                    sb3.append(string3);
                                    if (i13 < i14) {
                                        sb4.append(",");
                                        sb3.append(",");
                                    }
                                }
                                sb2 = sb4;
                                i12 = i13;
                                str3 = str7;
                                bundle3 = bundle3;
                                str6 = str8;
                            }
                            i13 = i12 + 1;
                            jSONArray2 = jSONArray;
                            str5 = str3;
                            bundle2 = bundle;
                            sb4 = sb2;
                            length = i11;
                            str4 = str2;
                        }
                        StringBuilder sb5 = sb4;
                        if (sb5.length() > 0) {
                            MsgDO msgDO2 = new MsgDO();
                            msgDO2.msgIds = sb3.toString();
                            msgDO2.removePacks = sb5.toString();
                            msgDO2.errorCode = "10";
                            msgDO2.messageSource = str;
                            this.notifyManager.handlerACKMessage(msgDO2, extraInfo);
                        }
                        return bundle3;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    bundle = null;
                    if (ALog.isPrintLog(ALog.Level.E)) {
                        ALog.m122467e(TAG, "msgRecevie is error,e=" + th, new Object[0]);
                    }
                    return bundle;
                }
            }
            UTMini.getInstance().commitEvent(AgooConstants.AGOO_EVENT_ID, DEAL_MESSAGE, C30255j.m122534b(mContext), "data==null");
            ALog.m122468i(TAG, "handleMessage data==null,utdid=" + C30255j.m122534b(mContext), new Object[0]);
            return null;
        } catch (Throwable th3) {
            th = th3;
            if (ALog.isPrintLog(ALog.Level.E)) {
            }
            return bundle;
        }
    }

    public void msgRecevie(byte[] bArr, String str, TaoBaseService.ExtraInfo extraInfo) {
        try {
            if (ALog.isPrintLog(ALog.Level.I)) {
                ALog.m122468i(TAG, "into--[AgooFactory,msgRecevie]:messageSource=" + str, new Object[0]);
            }
            ThreadPoolExecutorFactory.execute(new RunnableC38287b(this, bArr, str, extraInfo));
        } catch (Throwable th2) {
            ALog.m122467e(TAG, "serviceImpl init task fail:" + th2.toString(), new Object[0]);
        }
    }

    public void reportCacheMsg() {
        try {
            ThreadPoolExecutorFactory.execute(new RunnableC38288c(this));
        } catch (Throwable th2) {
            ALog.m122467e(TAG, "reportCacheMsg fail:" + th2.toString(), new Object[0]);
        }
    }

    public void saveMsg(byte[] bArr, String str) {
        if (bArr == null || bArr.length <= 0) {
            return;
        }
        ThreadPoolExecutorFactory.execute(new RunnableC38286a(this, bArr, str));
    }

    public void updateMsg(byte[] bArr, boolean z11) {
        ThreadPoolExecutorFactory.execute(new RunnableC38289d(this, bArr, z11));
    }

    public void updateMsgStatus(String str, String str2) {
        try {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                if (ALog.isPrintLog(ALog.Level.I)) {
                    ALog.m122468i(TAG, "updateNotifyMsg begin,messageId=" + str + ",status=" + str2 + ",reportTimes=" + Config.m158031f(mContext), new Object[0]);
                }
                if (TextUtils.equals(str2, "8")) {
                    this.messageService.m158050a(str, "2");
                } else if (TextUtils.equals(str2, "9")) {
                    this.messageService.m158050a(str, "3");
                }
            }
        } catch (Throwable th2) {
            ALog.m122467e(TAG, "updateNotifyMsg e=" + th2.toString(), new Object[0]);
        }
    }

    public void updateNotifyMsg(String str, String str2) {
        ThreadPoolExecutorFactory.execute(new RunnableC38290e(this, str, str2));
    }

    public void init(Context context, NotifManager notifManager, MessageService messageService) {
        mContext = context.getApplicationContext();
        this.notifyManager = notifManager;
        if (notifManager == null) {
            this.notifyManager = new NotifManager();
        }
        this.notifyManager.init(mContext);
        this.messageService = messageService;
        if (messageService == null) {
            this.messageService = new MessageService();
        }
        this.messageService.m158049a(mContext);
    }
}
