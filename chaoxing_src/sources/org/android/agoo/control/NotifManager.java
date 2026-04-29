package org.android.agoo.control;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.taobao.accs.ACCSManager;
import com.taobao.accs.base.TaoBaseService;
import com.taobao.accs.client.GlobalConfig;
import com.taobao.accs.common.ThreadPoolExecutorFactory;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.BaseMonitor;
import com.taobao.accs.utl.C30255j;
import com.taobao.accs.utl.C30256k;
import com.taobao.accs.utl.UTMini;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.android.agoo.common.AgooConstants;
import org.android.agoo.common.Config;
import org.android.agoo.common.MsgDO;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class NotifManager {
    private static final String ACK_MESSAGE = "accs.ackMessage";
    private static final int EVENT_ID = 66001;
    private static final String TAG = "NotifManager";
    private Context mContext = null;

    private void reportMethod(MsgDO msgDO, TaoBaseService.ExtraInfo extraInfo) {
        try {
            if (msgDO == null) {
                ALog.m122467e(TAG, "reportMethod msg null", new Object[0]);
                return;
            }
            ACCSManager.AccsRequest accsRequest = new ACCSManager.AccsRequest(null, AgooConstants.AGOO_SERVICE_AGOOACK, convertMsgToBytes(msgDO), null, null, null, null);
            accsRequest.setTag(msgDO.msgIds);
            Context context = this.mContext;
            String strMo122200a = ACCSManager.getAccsInstance(context, Config.m158019a(context), Config.m158027c(this.mContext)).mo122200a(this.mContext, accsRequest, extraInfo);
            if (ALog.isPrintLog(ALog.Level.E)) {
                ALog.m122467e(TAG, AgooConstants.MESSAGE_REPORT, "dataId", strMo122200a, "status", msgDO.msgStatus, "errorcode", msgDO.errorCode);
            }
        } catch (Throwable th2) {
            C30256k.m122537a("accs", "error", th2.toString(), 0.0d);
        }
    }

    public void reportThirdPushToken(String str, String str2, boolean z11) {
        reportThirdPushToken(str, str2, null, z11);
    }

    private byte[] convertMsgToBytes(MsgDO msgDO) throws UnsupportedEncodingException {
        HashMap map = new HashMap();
        map.put("api", "agooReport");
        map.put("id", msgDO.msgIds + "@" + msgDO.messageSource);
        map.put(SocializeProtocolConstants.PROTOCOL_KEY_EXTEND, msgDO.extData);
        map.put("status", msgDO.msgStatus);
        if (!TextUtils.isEmpty(msgDO.errorCode)) {
            map.put("ec", msgDO.errorCode);
        }
        if (!TextUtils.isEmpty(msgDO.type)) {
            map.put("type", msgDO.type);
        }
        if (!TextUtils.isEmpty(msgDO.fromPkg)) {
            map.put("fromPkg", msgDO.fromPkg);
        }
        if (!TextUtils.isEmpty(msgDO.fromAppkey)) {
            map.put(AgooConstants.MESSAGE_FROM_APPKEY, msgDO.fromAppkey);
        }
        if (!TextUtils.isEmpty(msgDO.notifyEnable)) {
            map.put("notifyEnable", msgDO.notifyEnable);
        }
        if (!TextUtils.isEmpty(msgDO.extData)) {
            map.put(SocializeProtocolConstants.PROTOCOL_KEY_EXTEND, msgDO.extData);
        }
        map.put("isStartProc", Boolean.toString(msgDO.isStartProc));
        map.put("appkey", Config.m158019a(this.mContext));
        map.put("utdid", C30255j.m122534b(this.mContext));
        map.put("evokeAppStatus", String.valueOf(msgDO.evokeAppStatus));
        map.put("lastActiveTime", String.valueOf(msgDO.lastActiveTime));
        map.put("isGlobalClick", String.valueOf(msgDO.isGlobalClick));
        return new JSONObject((Map) map).toString().getBytes("UTF-8");
    }

    public void doUninstall(String str, boolean z11) {
        try {
            HashMap map = new HashMap();
            map.put("pack", str);
            map.put("appkey", Config.m158019a(this.mContext));
            map.put("utdid", C30255j.m122534b(this.mContext));
            ACCSManager.AccsRequest accsRequest = new ACCSManager.AccsRequest(null, "agooKick", new JSONObject((Map) map).toString().getBytes("UTF-8"), null, null, null, null);
            Context context = this.mContext;
            ACCSManager.getAccsInstance(context, Config.m158019a(context), Config.m158027c(this.mContext)).mo122200a(this.mContext, accsRequest, new TaoBaseService.ExtraInfo());
        } catch (Throwable th2) {
            ALog.m122466e(TAG, "[doUninstall] is error", th2, new Object[0]);
        }
    }

    public void handlerACKMessage(MsgDO msgDO, TaoBaseService.ExtraInfo extraInfo) {
        if (msgDO == null) {
            return;
        }
        if (TextUtils.isEmpty(msgDO.msgIds) && TextUtils.isEmpty(msgDO.removePacks) && TextUtils.isEmpty(msgDO.errorCode)) {
            UTMini.getInstance().commitEvent(AgooConstants.AGOO_EVENT_ID, ACK_MESSAGE, C30255j.m122534b(this.mContext), "handlerACKMessageRetuen", "msgids=" + msgDO.msgIds + ",removePacks=" + msgDO.removePacks + ",errorCode=" + msgDO.errorCode);
            return;
        }
        try {
            HashMap map = new HashMap();
            map.put("api", AgooConstants.AGOO_SERVICE_AGOOACK);
            map.put("id", msgDO.msgIds + "@" + msgDO.messageSource);
            if (!TextUtils.isEmpty(msgDO.removePacks)) {
                map.put("del_pack", msgDO.removePacks);
            }
            if (!TextUtils.isEmpty(msgDO.errorCode)) {
                map.put("ec", msgDO.errorCode);
            }
            if (!TextUtils.isEmpty(msgDO.type)) {
                map.put("type", msgDO.type);
            }
            if (!TextUtils.isEmpty(msgDO.extData)) {
                map.put(SocializeProtocolConstants.PROTOCOL_KEY_EXTEND, msgDO.extData);
            }
            map.put("appkey", Config.m158019a(this.mContext));
            map.put("utdid", C30255j.m122534b(this.mContext));
            byte[] bytes = new JSONObject((Map) map).toString().getBytes("UTF-8");
            UTMini.getInstance().commitEvent(AgooConstants.AGOO_EVENT_ID, ACK_MESSAGE, C30255j.m122534b(this.mContext), "handlerACKMessageSendData", msgDO.msgIds);
            C30256k.m122537a("accs", BaseMonitor.COUNT_AGOO_ACK, "handlerACKMessage", 0.0d);
            ACCSManager.AccsRequest accsRequest = new ACCSManager.AccsRequest(null, AgooConstants.AGOO_SERVICE_AGOOACK, bytes, null, null, null, null);
            accsRequest.setTag(msgDO.msgIds);
            Context context = this.mContext;
            ALog.m122468i(TAG, "handlerACKMessage,endRequest,dataId=" + ACCSManager.getAccsInstance(context, Config.m158019a(context), Config.m158027c(this.mContext)).mo122200a(this.mContext, accsRequest, extraInfo), new Object[0]);
        } catch (Throwable th2) {
            if (ALog.isPrintLog(ALog.Level.E)) {
                ALog.m122467e(TAG, "handlerACKMessage Throwable,msgIds=" + msgDO.msgIds + ",type=" + msgDO.type + ",e=" + th2.toString(), new Object[0]);
            }
            UTMini.getInstance().commitEvent(AgooConstants.AGOO_EVENT_ID, ACK_MESSAGE, C30255j.m122534b(this.mContext), "handlerACKMessageExceptionFailed", th2.toString());
        }
    }

    public void init(Context context) {
        this.mContext = context;
    }

    public void report(MsgDO msgDO, TaoBaseService.ExtraInfo extraInfo) {
        if (TextUtils.isEmpty(msgDO.reportStr)) {
            return;
        }
        try {
            if (Integer.parseInt(msgDO.reportStr) >= -1) {
                reportMethod(msgDO, extraInfo);
                if (msgDO.isFromCache) {
                    return;
                }
                C30256k.m122537a("accs", BaseMonitor.COUNT_AGOO_ACK, msgDO.msgStatus, 0.0d);
            }
        } catch (Throwable th2) {
            ALog.m122466e(TAG, "[report] is error", th2, new Object[0]);
        }
    }

    public void reportNotifyMessage(MsgDO msgDO) {
        if (msgDO != null) {
            try {
                C30256k.m122537a("accs", BaseMonitor.COUNT_AGOO_REPORT_ID, msgDO.msgIds, 0.0d);
                ACCSManager.AccsRequest accsRequest = new ACCSManager.AccsRequest(null, AgooConstants.AGOO_SERVICE_AGOOACK, convertMsgToBytes(msgDO), null, null, null, null);
                Context context = this.mContext;
                ACCSManager.getAccsInstance(context, Config.m158019a(context), Config.m158027c(this.mContext)).mo122200a(this.mContext, accsRequest, (TaoBaseService.ExtraInfo) null);
                if (ALog.isPrintLog(ALog.Level.E)) {
                    ALog.m122467e(TAG, "reportNotifyMessage", "dataId", accsRequest.dataId, "status", msgDO.msgStatus);
                }
                C30256k.m122537a("accs", BaseMonitor.COUNT_AGOO_CLICK, msgDO.msgStatus, 0.0d);
                C30256k.m122537a("accs", BaseMonitor.COUNT_AGOO_ACK, msgDO.msgStatus, 0.0d);
            } catch (Throwable th2) {
                ALog.m122466e(TAG, "[reportNotifyMessage] is error", th2, new Object[0]);
                C30256k.m122537a("accs", "error", th2.toString(), 0.0d);
            }
        }
    }

    public void reportThirdPushToken(String str, String str2, String str3, boolean z11) {
        ThreadPoolExecutorFactory.schedule(new RunnableC38297l(this, str2, str, str3, z11), GlobalConfig.getReportThirdTokenDelay(), TimeUnit.SECONDS);
        try {
            Class<?> cls = Class.forName("com.umeng.message.component.UmengMessageHandlerService");
            Intent intent = new Intent("com.umeng.message.action");
            intent.setPackage(this.mContext.getPackageName());
            intent.setClass(this.mContext, cls);
            intent.putExtra("um_command", "third_token");
            intent.putExtra("third_token", str);
            intent.putExtra("type", str2);
            cls.getMethod("enqueueWork", Context.class, Class.class, Intent.class).invoke(null, this.mContext, cls, intent);
        } catch (Throwable th2) {
            ALog.m122466e(TAG, "report push token error", th2, new Object[0]);
        }
    }

    public void reportThirdPushToken(String str, String str2) {
        reportThirdPushToken(str, str2, true);
    }

    public void pingApp(String str, String str2, String str3, int i11) {
    }
}
