package org.android.agoo.control;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Messenger;
import android.text.TextUtils;
import anet.channel.appmonitor.AppMonitor;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.taobao.accs.base.TaoBaseService;
import com.taobao.accs.client.C30191a;
import com.taobao.accs.common.Constants;
import com.taobao.accs.common.ThreadPoolExecutorFactory;
import com.taobao.accs.p440ut.monitor.NetPerformanceMonitor;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.BaseMonitor;
import com.taobao.accs.utl.C30255j;
import com.taobao.accs.utl.C30256k;
import com.taobao.accs.utl.C30265t;
import com.taobao.accs.utl.C30267v;
import com.taobao.accs.utl.UTMini;
import com.taobao.accs.utl.UtilityImpl;
import org.android.agoo.common.AgooConstants;
import org.android.agoo.common.Config;
import org.android.agoo.common.MsgDO;
import org.android.agoo.huawei.HuaweiRcvService;
import org.android.agoo.intent.IntentUtil;
import org.android.agoo.message.MessageService;
import org.android.agoo.xiaomi.MiPushBroadcastReceiver;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class BaseIntentService extends Service {
    private static final String TAG = "BaseIntentService";
    private static boolean isBinded = false;
    private static final String msgStatus = "4";
    private AgooFactory agooFactory;
    private MessageService messageService;
    private NotifManager notifyManager;
    private Context mContext = null;
    private Messenger messenger = new Messenger(new HandlerC38292g(this));

    private final String getTrace(Context context, long j11) {
        String str = TextUtils.isEmpty(null) ? "unknow" : null;
        String str2 = TextUtils.isEmpty(null) ? "unknow" : null;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("appkey");
        stringBuffer.append("|");
        stringBuffer.append(j11);
        stringBuffer.append("|");
        stringBuffer.append(System.currentTimeMillis());
        stringBuffer.append("|");
        stringBuffer.append(str);
        stringBuffer.append("|");
        stringBuffer.append(str2);
        return stringBuffer.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x0397 A[Catch: all -> 0x0257, Exception -> 0x03a2, TRY_LEAVE, TryCatch #15 {Exception -> 0x03a2, blocks: (B:115:0x037b, B:117:0x0397), top: B:157:0x037b, outer: #13 }] */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0199 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00d5 A[Catch: all -> 0x0120, TryCatch #1 {all -> 0x0120, blocks: (B:33:0x00cd, B:35:0x00d5, B:39:0x0129, B:41:0x0153, B:43:0x015d, B:45:0x0170, B:50:0x0193, B:54:0x01ae, B:53:0x01a3, B:46:0x017c, B:32:0x00b2), top: B:132:0x00b2 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0153 A[Catch: all -> 0x0120, TryCatch #1 {all -> 0x0120, blocks: (B:33:0x00cd, B:35:0x00d5, B:39:0x0129, B:41:0x0153, B:43:0x015d, B:45:0x0170, B:50:0x0193, B:54:0x01ae, B:53:0x01a3, B:46:0x017c, B:32:0x00b2), top: B:132:0x00b2 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01ae A[Catch: all -> 0x0120, TRY_LEAVE, TryCatch #1 {all -> 0x0120, blocks: (B:33:0x00cd, B:35:0x00d5, B:39:0x0129, B:41:0x0153, B:43:0x015d, B:45:0x0170, B:50:0x0193, B:54:0x01ae, B:53:0x01a3, B:46:0x017c, B:32:0x00b2), top: B:132:0x00b2 }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0229 A[Catch: all -> 0x0257, TryCatch #13 {all -> 0x0257, blocks: (B:68:0x0221, B:70:0x0229, B:72:0x0231, B:75:0x025a, B:76:0x0264, B:78:0x026c, B:114:0x0336, B:115:0x037b, B:117:0x0397, B:121:0x03ac, B:120:0x03a3, B:93:0x02c6, B:95:0x02ce, B:67:0x0205), top: B:154:0x0205, inners: #15 }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0264 A[Catch: all -> 0x0257, TryCatch #13 {all -> 0x0257, blocks: (B:68:0x0221, B:70:0x0229, B:72:0x0231, B:75:0x025a, B:76:0x0264, B:78:0x026c, B:114:0x0336, B:115:0x037b, B:117:0x0397, B:121:0x03ac, B:120:0x03a3, B:93:0x02c6, B:95:0x02ce, B:67:0x0205), top: B:154:0x0205, inners: #15 }] */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void handleRemoteMessage(Context context, Intent intent) {
        String str;
        String str2;
        String str3;
        Context context2;
        Object obj;
        TaoBaseService.ExtraInfo extraInfo;
        String stringExtra;
        Object obj2;
        String stringExtra2;
        int i11;
        String encryptedMsg;
        String str4;
        CharSequence charSequence;
        int i12;
        ?? IsEmpty;
        String stringExtra3;
        String str5;
        String name;
        NetPerformanceMonitor netPerformanceMonitor;
        try {
            String stringExtra4 = intent.getStringExtra("id");
            String stringExtra5 = intent.getStringExtra("body");
            String stringExtra6 = intent.getStringExtra("type");
            String stringExtra7 = intent.getStringExtra(AgooConstants.MESSAGE_SOURCE);
            String stringExtra8 = intent.getStringExtra(AgooConstants.MESSAGE_REPORT);
            String stringExtra9 = intent.getStringExtra(AgooConstants.MESSAGE_ENCRYPTED);
            String stringExtra10 = intent.getStringExtra(AgooConstants.MESSAGE_EXT);
            String stringExtra11 = intent.getStringExtra(AgooConstants.MESSAGE_ORI);
            try {
                str3 = "messageId=";
                context2 = context;
            } catch (Throwable th2) {
                th = th2;
                str3 = "messageId=";
                context2 = context;
            }
            try {
                getTrace(context2, intent.getLongExtra(AgooConstants.MESSAGE_TRACE, -1L));
                Bundle bundleExtra = intent.getBundleExtra(AgooConstants.MESSAGE_AGOO_BUNDLE);
                extraInfo = bundleExtra != null ? (TaoBaseService.ExtraInfo) bundleExtra.getSerializable(AgooConstants.MESSAGE_ACCS_EXTRA) : null;
                try {
                    stringExtra = intent.getStringExtra("source");
                } catch (Throwable th3) {
                    th = th3;
                    obj = AgooConstants.MESSAGE_FROM_APPKEY;
                    stringExtra = null;
                    try {
                        StringBuilder sb2 = new StringBuilder();
                        obj2 = "source";
                        sb2.append("_trace,t=");
                        sb2.append(th);
                        ALog.m122467e(TAG, sb2.toString(), new Object[0]);
                        stringExtra2 = null;
                        if (ALog.isPrintLog(ALog.Level.I)) {
                        }
                        MsgDO msgDO = new MsgDO();
                        msgDO.msgIds = stringExtra4;
                        msgDO.extData = stringExtra10;
                        msgDO.messageSource = stringExtra7;
                        msgDO.msgStatus = "4";
                        msgDO.reportStr = stringExtra8;
                        msgDO.fromPkg = stringExtra;
                        msgDO.fromAppkey = stringExtra2;
                        msgDO.isStartProc = C30191a.m122263c();
                        msgDO.notifyEnable = C30255j.m122535c(this.mContext);
                        if (!TextUtils.isEmpty(stringExtra5)) {
                        }
                        if (!TextUtils.isEmpty(encryptedMsg)) {
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        str = BaseMonitor.COUNT_AGOO_ARRIVE;
                        str2 = "accs";
                        C30256k.m122537a(str2, str, "arrive_exception" + th.toString(), 0.0d);
                        return;
                    }
                }
                try {
                    if (TextUtils.isEmpty(stringExtra)) {
                        stringExtra = "oldsdk";
                    }
                    stringExtra2 = intent.getStringExtra(AgooConstants.MESSAGE_FROM_APPKEY);
                    obj = AgooConstants.MESSAGE_FROM_APPKEY;
                    obj2 = "source";
                } catch (Throwable th5) {
                    th = th5;
                    obj = AgooConstants.MESSAGE_FROM_APPKEY;
                    StringBuilder sb22 = new StringBuilder();
                    obj2 = "source";
                    sb22.append("_trace,t=");
                    sb22.append(th);
                    ALog.m122467e(TAG, sb22.toString(), new Object[0]);
                    stringExtra2 = null;
                    if (ALog.isPrintLog(ALog.Level.I)) {
                    }
                    MsgDO msgDO2 = new MsgDO();
                    msgDO2.msgIds = stringExtra4;
                    msgDO2.extData = stringExtra10;
                    msgDO2.messageSource = stringExtra7;
                    msgDO2.msgStatus = "4";
                    msgDO2.reportStr = stringExtra8;
                    msgDO2.fromPkg = stringExtra;
                    msgDO2.fromAppkey = stringExtra2;
                    msgDO2.isStartProc = C30191a.m122263c();
                    msgDO2.notifyEnable = C30255j.m122535c(this.mContext);
                    if (!TextUtils.isEmpty(stringExtra5)) {
                    }
                    if (!TextUtils.isEmpty(encryptedMsg)) {
                    }
                }
            } catch (Throwable th6) {
                th = th6;
                obj = AgooConstants.MESSAGE_FROM_APPKEY;
                extraInfo = null;
                stringExtra = null;
                StringBuilder sb222 = new StringBuilder();
                obj2 = "source";
                sb222.append("_trace,t=");
                sb222.append(th);
                ALog.m122467e(TAG, sb222.toString(), new Object[0]);
                stringExtra2 = null;
                if (ALog.isPrintLog(ALog.Level.I)) {
                }
                MsgDO msgDO22 = new MsgDO();
                msgDO22.msgIds = stringExtra4;
                msgDO22.extData = stringExtra10;
                msgDO22.messageSource = stringExtra7;
                msgDO22.msgStatus = "4";
                msgDO22.reportStr = stringExtra8;
                msgDO22.fromPkg = stringExtra;
                msgDO22.fromAppkey = stringExtra2;
                msgDO22.isStartProc = C30191a.m122263c();
                msgDO22.notifyEnable = C30255j.m122535c(this.mContext);
                if (!TextUtils.isEmpty(stringExtra5)) {
                }
                if (!TextUtils.isEmpty(encryptedMsg)) {
                }
            }
            if (ALog.isPrintLog(ALog.Level.I)) {
                i11 = 4;
            } else {
                i11 = 4;
                ALog.m122468i(TAG, "handleRemoteMessage", "message", stringExtra5, obj2, stringExtra7, RemoteMessageConst.MSGID, stringExtra4, "utdid", C30255j.m122534b(context2), "fromPkg", stringExtra, obj, stringExtra2);
            }
            MsgDO msgDO222 = new MsgDO();
            msgDO222.msgIds = stringExtra4;
            msgDO222.extData = stringExtra10;
            msgDO222.messageSource = stringExtra7;
            msgDO222.msgStatus = "4";
            msgDO222.reportStr = stringExtra8;
            msgDO222.fromPkg = stringExtra;
            msgDO222.fromAppkey = stringExtra2;
            msgDO222.isStartProc = C30191a.m122263c();
            msgDO222.notifyEnable = C30255j.m122535c(this.mContext);
            if (!TextUtils.isEmpty(stringExtra5)) {
                encryptedMsg = stringExtra5;
            } else {
                if (!Integer.toString(i11).equals(stringExtra9)) {
                    ALog.m122467e(TAG, "msg encrypted flag not exist~~", new Object[0]);
                    try {
                        msgDO222.errorCode = "24";
                        this.notifyManager.report(msgDO222, extraInfo);
                        return;
                    } catch (Throwable unused) {
                        return;
                    }
                }
                ALog.m122468i(TAG, "message is encrypted, attemp to decrypt msg", new Object[0]);
                encryptedMsg = AgooFactory.parseEncryptedMsg(stringExtra5);
                if (TextUtils.isEmpty(encryptedMsg)) {
                    msgDO222.errorCode = "22";
                    this.notifyManager.handlerACKMessage(msgDO222, extraInfo);
                    return;
                }
            }
            if (!TextUtils.isEmpty(encryptedMsg)) {
                try {
                    msgDO222.errorCode = "21";
                    this.notifyManager.report(msgDO222, extraInfo);
                } catch (Throwable unused2) {
                }
                ALog.m122467e(TAG, "handleMessage--->[null]", new Object[0]);
                return;
            }
            intent.putExtra("body", encryptedMsg);
            try {
                this.notifyManager.report(msgDO222, extraInfo);
                this.messageService.m158051a(stringExtra4, stringExtra11, "0");
                UTMini uTMini = UTMini.getInstance();
                StringBuilder sb3 = new StringBuilder();
                str4 = str3;
                try {
                    sb3.append(str4);
                    sb3.append(msgDO222.msgIds);
                    uTMini.commitEvent(UTMini.EVENTID_AGOO, UTMini.PAGE_AGOO, BaseMonitor.COUNT_AGOO_ARRIVE_ID, (Object) null, (Object) null, null, sb3.toString());
                    str = BaseMonitor.COUNT_AGOO_ARRIVE;
                    str2 = "accs";
                    try {
                        C30256k.m122537a(str2, str, "arrive", 0.0d);
                    } catch (Throwable th7) {
                        th = th7;
                        try {
                            ALog.m122467e(TAG, "report message Throwable--->t=" + th.toString(), new Object[0]);
                            if (!this.messageService.m158053a(stringExtra4)) {
                            }
                        } catch (Throwable th8) {
                            th = th8;
                            C30256k.m122537a(str2, str, "arrive_exception" + th.toString(), 0.0d);
                            return;
                        }
                    }
                } catch (Throwable th9) {
                    th = th9;
                    str = BaseMonitor.COUNT_AGOO_ARRIVE;
                    str2 = "accs";
                }
            } catch (Throwable th10) {
                th = th10;
                str = BaseMonitor.COUNT_AGOO_ARRIVE;
                str2 = "accs";
                str4 = str3;
            }
            if (!this.messageService.m158053a(stringExtra4)) {
                if (ALog.isPrintLog(ALog.Level.I)) {
                    ALog.m122468i(TAG, "handleRemoteMessage hasMessageDuplicate,messageId=" + stringExtra4 + ",utdid=" + C30255j.m122534b(context2), new Object[0]);
                }
                C30256k.m122537a(str2, str, "arrive_dup", 0.0d);
                return;
            }
            if (ALog.isPrintLog(ALog.Level.I)) {
                ALog.m122468i(TAG, "handleMessage--->[" + encryptedMsg + "],[" + stringExtra7 + "]", new Object[0]);
            }
            try {
                String stringExtra12 = intent.getStringExtra(AgooConstants.MESSAGE_DUPLICATE);
                if (TextUtils.isEmpty(stringExtra12)) {
                    charSequence = "1";
                } else {
                    charSequence = "1";
                    try {
                        if (TextUtils.equals(stringExtra12, charSequence) && this.messageService.m158054a(stringExtra4, encryptedMsg.hashCode())) {
                            C30256k.m122537a(str2, str, "arrive_dupbody", 0.0d);
                            return;
                        }
                    } catch (Throwable th11) {
                        th = th11;
                        if (ALog.isPrintLog(ALog.Level.E)) {
                            ALog.m122467e(TAG, "hasMessageDuplicate message,e=" + th.toString(), new Object[0]);
                        }
                        i12 = Integer.parseInt(intent.getStringExtra("notify"));
                        stringExtra3 = intent.getStringExtra(AgooConstants.MESSAGE_HAS_TEST);
                        IsEmpty = TextUtils.isEmpty(stringExtra3);
                        if (IsEmpty == 0) {
                        }
                        str5 = TAG;
                        stringExtra3 = stringExtra6;
                        name = getClass().getName();
                        this.messageService.m158052a(stringExtra4, encryptedMsg, stringExtra3, i12);
                        UTMini.getInstance().commitEvent(UTMini.EVENTID_AGOO, UTMini.PAGE_AGOO, BaseMonitor.COUNT_AGOO_ARRIVE_REAL_ID, (Object) null, (Object) null, null, str4 + msgDO222.msgIds);
                        C30256k.m122537a(str2, str, "arrive_real_" + name, 0.0d);
                        try {
                            intent.getExtras().setClassLoader(NetPerformanceMonitor.class.getClassLoader());
                            netPerformanceMonitor = (NetPerformanceMonitor) intent.getExtras().getSerializable(Constants.KEY_MONIROT);
                            if (netPerformanceMonitor != null) {
                            }
                        } catch (Exception e11) {
                            ALog.m122466e(str5, "get NetPerformanceMonitor Error:", e11, new Object[0]);
                        }
                        onMessage(context, intent);
                    }
                }
            } catch (Throwable th12) {
                th = th12;
                charSequence = "1";
            }
            try {
                i12 = Integer.parseInt(intent.getStringExtra("notify"));
            } catch (Throwable unused3) {
                i12 = -1;
            }
            try {
                stringExtra3 = intent.getStringExtra(AgooConstants.MESSAGE_HAS_TEST);
                IsEmpty = TextUtils.isEmpty(stringExtra3);
            } catch (Throwable unused4) {
                stringExtra10 = "";
                IsEmpty = TAG;
                stringExtra3 = stringExtra6;
            }
            if (IsEmpty == 0 || !TextUtils.equals(stringExtra3, charSequence)) {
                str5 = TAG;
                stringExtra3 = stringExtra6;
                name = getClass().getName();
                this.messageService.m158052a(stringExtra4, encryptedMsg, stringExtra3, i12);
                UTMini.getInstance().commitEvent(UTMini.EVENTID_AGOO, UTMini.PAGE_AGOO, BaseMonitor.COUNT_AGOO_ARRIVE_REAL_ID, (Object) null, (Object) null, null, str4 + msgDO222.msgIds);
                C30256k.m122537a(str2, str, "arrive_real_" + name, 0.0d);
                intent.getExtras().setClassLoader(NetPerformanceMonitor.class.getClassLoader());
                netPerformanceMonitor = (NetPerformanceMonitor) intent.getExtras().getSerializable(Constants.KEY_MONIROT);
                if (netPerformanceMonitor != null) {
                    netPerformanceMonitor.onToAgooTime();
                    AppMonitor.getInstance().commitStat(netPerformanceMonitor);
                }
                onMessage(context, intent);
            }
            stringExtra3 = stringExtra6;
            try {
                this.messageService.m158052a(stringExtra4, encryptedMsg, stringExtra3, i12);
                C30256k.m122537a(str2, str, "arrive_test", 0.0d);
            } catch (Throwable unused5) {
                stringExtra10 = "";
                IsEmpty = TAG;
                name = stringExtra10;
                str5 = IsEmpty;
                this.messageService.m158052a(stringExtra4, encryptedMsg, stringExtra3, i12);
                UTMini.getInstance().commitEvent(UTMini.EVENTID_AGOO, UTMini.PAGE_AGOO, BaseMonitor.COUNT_AGOO_ARRIVE_REAL_ID, (Object) null, (Object) null, null, str4 + msgDO222.msgIds);
                C30256k.m122537a(str2, str, "arrive_real_" + name, 0.0d);
                intent.getExtras().setClassLoader(NetPerformanceMonitor.class.getClassLoader());
                netPerformanceMonitor = (NetPerformanceMonitor) intent.getExtras().getSerializable(Constants.KEY_MONIROT);
                if (netPerformanceMonitor != null) {
                }
                onMessage(context, intent);
            }
        } catch (Throwable th13) {
            th = th13;
            str = BaseMonitor.COUNT_AGOO_ARRIVE;
            str2 = "accs";
        }
    }

    public abstract void onError(Context context, String str);

    public abstract void onMessage(Context context, Intent intent);

    public abstract void onRegistered(Context context, String str);

    private final void handleRemovePackage(Context context, Intent intent) {
        if (intent == null || context == null) {
            return;
        }
        Uri data = intent.getData();
        String schemeSpecificPart = data != null ? data.getSchemeSpecificPart() : null;
        if (TextUtils.isEmpty(schemeSpecificPart)) {
            return;
        }
        boolean booleanExtra = intent.getBooleanExtra("android.intent.extra.REPLACING", false);
        if (ALog.isPrintLog(ALog.Level.D)) {
            ALog.m122465d(TAG, "handleRemovePackage---->[replacing:" + booleanExtra + "],uninstallPack=" + schemeSpecificPart, new Object[0]);
        }
        if (booleanExtra) {
            return;
        }
        this.notifyManager.doUninstall(schemeSpecificPart, booleanExtra);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i11, int i12) {
        ThreadPoolExecutorFactory.execute(new RunnableC38296k(this, intent));
        return 2;
    }

    public static void runIntentInService(Context context, Intent intent, String str) {
        try {
            intent.setClassName(context, str);
            context.startService(intent);
        } catch (Throwable th2) {
            ALog.m122470w(TAG, "runIntentInService", th2, new Object[0]);
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        getApplication();
        if (C30265t.m122564b() && C30267v.m122571a(this) && !isBinded) {
            isBinded = true;
            getApplicationContext().bindService(new Intent(getApplication(), getClass()), new ServiceConnectionC38294i(this), 1);
        }
        return this.messenger.getBinder();
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        ThreadPoolExecutorFactory.execute(new RunnableC38295j(this));
    }

    public void onHandleIntent(Intent intent) {
        this.mContext = getApplicationContext();
        if (intent != null) {
            String action = intent.getAction();
            if (!TextUtils.isEmpty(action)) {
                String agooCommand = IntentUtil.getAgooCommand(this.mContext);
                String thirdPushCommand = IntentUtil.getThirdPushCommand(this.mContext);
                ALog.m122468i(TAG, "onHandleIntent,action=" + action + ",agooCommand=" + agooCommand + ",mipushCommand=" + thirdPushCommand, new Object[0]);
                try {
                    if (TextUtils.equals(action, agooCommand)) {
                        String stringExtra = intent.getStringExtra("command");
                        ALog.m122465d(TAG, "actionCommand --->[" + stringExtra + "]", new Object[0]);
                        if (TextUtils.equals(stringExtra, AgooConstants.AGOO_COMMAND_MESSAGE_READED) || TextUtils.equals(stringExtra, AgooConstants.AGOO_COMMAND_MESSAGE_DELETED)) {
                            onUserCommand(this.mContext, intent);
                        }
                    } else if (TextUtils.equals(action, thirdPushCommand)) {
                        String stringExtra2 = intent.getStringExtra("command");
                        String stringExtra3 = intent.getStringExtra(AgooConstants.THIRD_PUSH_ID);
                        if (TextUtils.equals(stringExtra2, AgooConstants.AGOO_COMMAND_MIPUSHID_REPORT)) {
                            this.notifyManager.reportThirdPushToken(stringExtra3, MiPushBroadcastReceiver.MI_TOKEN, false);
                        } else if (TextUtils.equals(stringExtra2, AgooConstants.AGOO_COMMAND_HUAWEIPUSHID_REPORT)) {
                            ALog.m122465d(TAG, "HW_TOKEN report begin..regid=" + stringExtra3, new Object[0]);
                            this.notifyManager.reportThirdPushToken(stringExtra3, HuaweiRcvService.HUAWEI_TOKEN, false);
                        } else if (TextUtils.equals(stringExtra2, AgooConstants.AGOO_COMMAND_GCMIPUSHID_REPORT)) {
                            ALog.m122468i(TAG, "GCM_TOKEN report begin..regid=" + stringExtra3, new Object[0]);
                            this.notifyManager.reportThirdPushToken(stringExtra3, AgooConstants.MESSAGE_SYSTEM_SOURCE_GCM, false);
                        }
                    } else if (action.equals(AgooConstants.INTENT_FROM_AGOO_MESSAGE)) {
                        handleRemoteMessage(this.mContext, intent);
                    } else if ("android.intent.action.PACKAGE_REMOVED".equals(action)) {
                        handleRemovePackage(this.mContext, intent);
                    } else if (TextUtils.equals(action, AgooConstants.INTENT_FROM_AGOO_REPORT) || TextUtils.equals(action, "android.net.conn.CONNECTIVITY_CHANGE") || TextUtils.equals(action, "android.intent.action.BOOT_COMPLETED") || TextUtils.equals(action, "android.intent.action.PACKAGE_ADDED") || TextUtils.equals(action, "android.intent.action.PACKAGE_REPLACED") || TextUtils.equals(action, "android.intent.action.USER_PRESENT") || TextUtils.equals(action, "android.intent.action.ACTION_POWER_CONNECTED") || TextUtils.equals(action, "android.intent.action.ACTION_POWER_DISCONNECTED")) {
                        try {
                            ALog.m122468i(TAG, "is report cache msg,Config.isReportCacheMsg(mContext)=" + Config.m158029d(this.mContext), new Object[0]);
                            if (Config.m158029d(this.mContext) && UtilityImpl.m122512i(this.mContext)) {
                                Config.m158030e(this.mContext);
                                this.agooFactory.reportCacheMsg();
                                this.messageService.m158048a();
                            }
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            if (ALog.isPrintLog(ALog.Level.I)) {
                                ALog.m122468i(TAG, "is clear all msg=" + Config.m158026b(this.mContext, jCurrentTimeMillis), new Object[0]);
                            }
                            if (Config.m158026b(this.mContext, jCurrentTimeMillis)) {
                                Config.m158021a(this.mContext, jCurrentTimeMillis);
                                this.messageService.m158048a();
                            }
                        } catch (Throwable th2) {
                            ALog.m122466e(TAG, "reportCacheMsg", th2, new Object[0]);
                        }
                    }
                } finally {
                    try {
                    } finally {
                    }
                }
            }
        }
    }

    public void onUserCommand(Context context, Intent intent) {
    }
}
