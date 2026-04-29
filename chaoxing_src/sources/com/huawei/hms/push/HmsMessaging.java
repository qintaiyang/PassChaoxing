package com.huawei.hms.push;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.huawei.hmf.tasks.Task;
import com.huawei.hmf.tasks.TaskCompletionSource;
import com.huawei.hmf.tasks.Tasks;
import com.huawei.hms.aaid.constant.ErrorEnum;
import com.huawei.hms.aaid.encrypt.PushEncrypter;
import com.huawei.hms.aaid.init.AutoInitHelper;
import com.huawei.hms.aaid.plugin.ProxyCenter;
import com.huawei.hms.aaid.task.PushClientBuilder;
import com.huawei.hms.aaid.utils.BaseUtils;
import com.huawei.hms.aaid.utils.PushPreferences;
import com.huawei.hms.android.HwBuildEx;
import com.huawei.hms.api.Api;
import com.huawei.hms.api.HuaweiApiAvailability;
import com.huawei.hms.common.ApiException;
import com.huawei.hms.common.HuaweiApi;
import com.huawei.hms.common.internal.AbstractClientBuilder;
import com.huawei.hms.common.internal.Preconditions;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.push.task.BaseVoidTask;
import com.huawei.hms.push.task.IntentCallable;
import com.huawei.hms.push.task.SendUpStreamTask;
import com.huawei.hms.push.task.SubscribeTask;
import com.huawei.hms.push.utils.PushBiUtil;
import com.huawei.hms.support.api.entity.push.EnableNotifyReq;
import com.huawei.hms.support.api.entity.push.PushNaming;
import com.huawei.hms.support.api.entity.push.SubscribeReq;
import com.huawei.hms.support.api.entity.push.UpSendMsgReq;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.JsonUtil;
import com.huawei.hms.utils.NetWorkUtil;
import com.vivo.push.PushClientConstants;
import io.agora.rtc2.internal.CommonUtility;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class HmsMessaging {
    public static final String DEFAULT_TOKEN_SCOPE = "HCM";

    /* renamed from: c */
    private static final Pattern f103485c = Pattern.compile("[\\u4e00-\\u9fa5\\w-_.~%]{1,900}");

    /* renamed from: a */
    private Context f103486a;

    /* renamed from: b */
    private HuaweiApi<Api.ApiOptions.NoOptions> f103487b;

    /* renamed from: a */
    private Task<Void> m110702a(String str, String str2) throws ApiException {
        String strReportEntry = PushBiUtil.reportEntry(this.f103486a, PushNaming.SUBSCRIBE);
        if (str == null || !f103485c.matcher(str).matches()) {
            PushBiUtil.reportExit(this.f103486a, PushNaming.SUBSCRIBE, strReportEntry, ErrorEnum.ERROR_ARGUMENTS_INVALID);
            HMSLog.m112534e("HmsMessaging", "Invalid topic: topic should match the format:[\\u4e00-\\u9fa5\\w-_.~%]{1,900}");
            throw new IllegalArgumentException("Invalid topic: topic should match the format:[\\u4e00-\\u9fa5\\w-_.~%]{1,900}");
        }
        if (ProxyCenter.getProxy() != null) {
            HMSLog.m112536i("HmsMessaging", "use proxy subscribe.");
            return TextUtils.equals(str2, "Sub") ? ProxyCenter.getProxy().subscribe(this.f103486a, str, strReportEntry) : ProxyCenter.getProxy().unsubscribe(this.f103486a, str, strReportEntry);
        }
        try {
            ErrorEnum errorEnumM110838a = C27553v.m110838a(this.f103486a);
            if (errorEnumM110838a != ErrorEnum.SUCCESS) {
                throw errorEnumM110838a.toApiException();
            }
            if (NetWorkUtil.getNetworkType(this.f103486a) == 0) {
                HMSLog.m112534e("HmsMessaging", "no network");
                throw ErrorEnum.ERROR_NO_NETWORK.toApiException();
            }
            SubscribeReq subscribeReq = new SubscribeReq(this.f103486a, str2, str);
            subscribeReq.setToken(BaseUtils.getLocalToken(this.f103486a, null));
            return AbstractC27532d.m110731b() ? this.f103487b.doWrite(new BaseVoidTask(PushNaming.SUBSCRIBE, JsonUtil.createJsonString(subscribeReq), strReportEntry)) : this.f103487b.doWrite(new SubscribeTask(PushNaming.SUBSCRIBE, JsonUtil.createJsonString(subscribeReq), strReportEntry));
        } catch (ApiException e11) {
            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
            taskCompletionSource.setException(e11);
            PushBiUtil.reportExit(this.f103486a, PushNaming.SUBSCRIBE, strReportEntry, e11.getStatusCode());
            return taskCompletionSource.getTask();
        } catch (Exception unused) {
            TaskCompletionSource taskCompletionSource2 = new TaskCompletionSource();
            ErrorEnum errorEnum = ErrorEnum.ERROR_INTERNAL_ERROR;
            taskCompletionSource2.setException(errorEnum.toApiException());
            PushBiUtil.reportExit(this.f103486a, PushNaming.SUBSCRIBE, strReportEntry, errorEnum);
            return taskCompletionSource2.getTask();
        }
    }

    public static synchronized HmsMessaging getInstance(Context context) {
        return new HmsMessaging(context);
    }

    public boolean isAutoInitEnabled() {
        return AutoInitHelper.isAutoInitEnabled(this.f103486a);
    }

    public void setAutoInitEnabled(boolean z11) {
        AutoInitHelper.setAutoInitEnabled(this.f103486a, z11);
    }

    public Task<Void> subscribe(String str) {
        HMSLog.m112536i("HmsMessaging", "invoke subscribe");
        return m110702a(str, "Sub");
    }

    public Task<Void> unsubscribe(String str) {
        HMSLog.m112536i("HmsMessaging", "invoke unsubscribe");
        return m110702a(str, "UnSub");
    }

    private HmsMessaging(Context context) {
        Preconditions.checkNotNull(context);
        this.f103486a = context;
        Api api = new Api(HuaweiApiAvailability.HMS_API_NAME_PUSH);
        if (context instanceof Activity) {
            this.f103487b = new HuaweiApi<>((Activity) context, (Api<Api.ApiOptions>) api, (Api.ApiOptions) null, (AbstractClientBuilder) new PushClientBuilder());
        } else {
            this.f103487b = new HuaweiApi<>(context, (Api<Api.ApiOptions>) api, (Api.ApiOptions) null, new PushClientBuilder());
        }
        this.f103487b.setKitSdkVersion(61200300);
    }

    public void send(RemoteMessage remoteMessage) {
        if (ProxyCenter.getProxy() == null) {
            HMSLog.m112536i("HmsMessaging", "send upstream message");
            m110704a(remoteMessage);
        } else {
            HMSLog.m112534e("HmsMessaging", "Operation(send) unsupported");
            throw new UnsupportedOperationException("Operation(send) unsupported");
        }
    }

    public Task<Void> turnOffPush() {
        if (ProxyCenter.getProxy() != null) {
            HMSLog.m112536i("HmsMessaging", "turn off for proxy");
            return ProxyCenter.getProxy().turnOff(this.f103486a, null);
        }
        HMSLog.m112536i("HmsMessaging", "invoke turnOffPush");
        return m110703a(false);
    }

    public Task<Void> turnOnPush() {
        if (ProxyCenter.getProxy() != null) {
            HMSLog.m112536i("HmsMessaging", "turn on for proxy");
            return ProxyCenter.getProxy().turnOn(this.f103486a, null);
        }
        HMSLog.m112536i("HmsMessaging", "invoke turnOnPush");
        return m110703a(true);
    }

    /* renamed from: a */
    private void m110704a(RemoteMessage remoteMessage) {
        String strReportEntry = PushBiUtil.reportEntry(this.f103486a, PushNaming.UPSEND_MSG);
        ErrorEnum errorEnumM110838a = C27553v.m110838a(this.f103486a);
        if (errorEnumM110838a == ErrorEnum.SUCCESS) {
            if (!TextUtils.isEmpty(remoteMessage.getTo())) {
                if (!TextUtils.isEmpty(remoteMessage.getMessageId())) {
                    if (!TextUtils.isEmpty(remoteMessage.getData())) {
                        UpSendMsgReq upSendMsgReq = new UpSendMsgReq();
                        upSendMsgReq.setPackageName(this.f103486a.getPackageName());
                        upSendMsgReq.setMessageId(remoteMessage.getMessageId());
                        upSendMsgReq.setTo(remoteMessage.getTo());
                        upSendMsgReq.setData(remoteMessage.getData());
                        upSendMsgReq.setMessageType(remoteMessage.getMessageType());
                        upSendMsgReq.setTtl(remoteMessage.getTtl());
                        upSendMsgReq.setCollapseKey(remoteMessage.getCollapseKey());
                        upSendMsgReq.setSendMode(remoteMessage.getSendMode());
                        upSendMsgReq.setReceiptMode(remoteMessage.getReceiptMode());
                        if (AbstractC27532d.m110731b()) {
                            this.f103487b.doWrite(new BaseVoidTask(PushNaming.UPSEND_MSG, JsonUtil.createJsonString(upSendMsgReq), strReportEntry));
                            return;
                        } else {
                            m110705a(upSendMsgReq, strReportEntry);
                            return;
                        }
                    }
                    HMSLog.m112534e("HmsMessaging", "Mandatory parameter 'data' missing");
                    PushBiUtil.reportExit(this.f103486a, PushNaming.UPSEND_MSG, strReportEntry, ErrorEnum.ERROR_ARGUMENTS_INVALID);
                    throw new IllegalArgumentException("Mandatory parameter 'data' missing");
                }
                HMSLog.m112534e("HmsMessaging", "Mandatory parameter 'message_id' missing");
                PushBiUtil.reportExit(this.f103486a, PushNaming.UPSEND_MSG, strReportEntry, ErrorEnum.ERROR_ARGUMENTS_INVALID);
                throw new IllegalArgumentException("Mandatory parameter 'message_id' missing");
            }
            HMSLog.m112534e("HmsMessaging", "Mandatory parameter 'to' missing");
            PushBiUtil.reportExit(this.f103486a, PushNaming.UPSEND_MSG, strReportEntry, ErrorEnum.ERROR_ARGUMENTS_INVALID);
            throw new IllegalArgumentException("Mandatory parameter 'to' missing");
        }
        HMSLog.m112534e("HmsMessaging", "Message sent failed:" + errorEnumM110838a.getExternalCode() + ':' + errorEnumM110838a.getMessage());
        PushBiUtil.reportExit(this.f103486a, PushNaming.UPSEND_MSG, strReportEntry, errorEnumM110838a);
        throw new UnsupportedOperationException(errorEnumM110838a.getMessage());
    }

    /* renamed from: a */
    private Task<Void> m110703a(boolean z11) {
        String strReportEntry = PushBiUtil.reportEntry(this.f103486a, PushNaming.SET_NOTIFY_FLAG);
        if (AbstractC27532d.m110734d(this.f103486a) && !AbstractC27532d.m110731b()) {
            if (HwBuildEx.VERSION.EMUI_SDK_INT < 12) {
                HMSLog.m112534e("HmsMessaging", "operation not available on Huawei device with EMUI lower than 5.1");
                TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                ErrorEnum errorEnum = ErrorEnum.ERROR_OPERATION_NOT_SUPPORTED;
                taskCompletionSource.setException(errorEnum.toApiException());
                PushBiUtil.reportExit(this.f103486a, PushNaming.SET_NOTIFY_FLAG, strReportEntry, errorEnum);
                return taskCompletionSource.getTask();
            }
            if (AbstractC27532d.m110730b(this.f103486a) < 90101310) {
                HMSLog.m112536i("HmsMessaging", "turn on/off with broadcast v1");
                Intent intentPutExtra = new Intent("com.huawei.intent.action.SELF_SHOW_FLAG").putExtra("enalbeFlag", PushEncrypter.encrypterOld(this.f103486a, this.f103486a.getPackageName() + "#" + z11));
                intentPutExtra.setPackage("android");
                return Tasks.callInBackground(new IntentCallable(this.f103486a, intentPutExtra, strReportEntry));
            }
            if (AbstractC27532d.m110730b(this.f103486a) < 110118300) {
                HMSLog.m112536i("HmsMessaging", "turn on/off with broadcast v2");
                new PushPreferences(this.f103486a, "push_notify_flag").saveBoolean("notify_msg_enable", !z11);
                Uri uri = Uri.parse(CommonUtility.PREFIX_URI + this.f103486a.getPackageName() + ".huawei.push.provider/push_notify_flag.xml");
                Intent intent = new Intent("com.huawei.android.push.intent.SDK_COMMAND");
                intent.putExtra("type", "enalbeFlag");
                intent.putExtra(PushClientConstants.TAG_PKG_NAME, this.f103486a.getPackageName());
                intent.putExtra("url", uri);
                intent.setPackage("android");
                return Tasks.callInBackground(new IntentCallable(this.f103486a, intent, strReportEntry));
            }
            HMSLog.m112536i("HmsMessaging", "turn on/off with broadcast v3");
            if (TextUtils.isEmpty(BaseUtils.getLocalToken(this.f103486a, null))) {
                TaskCompletionSource taskCompletionSource2 = new TaskCompletionSource();
                taskCompletionSource2.setException(ErrorEnum.ERROR_NO_TOKEN.toApiException());
                return taskCompletionSource2.getTask();
            }
            new PushPreferences(this.f103486a, "push_notify_flag").saveBoolean("notify_msg_enable", !z11);
            Intent intent2 = new Intent("com.huawei.intent.action.SELF_SHOW_FLAG");
            intent2.putExtra("enalbeFlag", z11);
            intent2.putExtra(RemoteMessageConst.DEVICE_TOKEN, BaseUtils.getLocalToken(this.f103486a, null));
            intent2.putExtra(PushClientConstants.TAG_PKG_NAME, this.f103486a.getPackageName());
            intent2.putExtra("uid", this.f103486a.getApplicationInfo().uid);
            intent2.setPackage("android");
            return Tasks.callInBackground(new IntentCallable(this.f103486a, intent2, strReportEntry));
        }
        HMSLog.m112536i("HmsMessaging", "turn on/off with AIDL");
        EnableNotifyReq enableNotifyReq = new EnableNotifyReq();
        enableNotifyReq.setPackageName(this.f103486a.getPackageName());
        enableNotifyReq.setEnable(z11);
        return this.f103487b.doWrite(new BaseVoidTask(PushNaming.SET_NOTIFY_FLAG, JsonUtil.createJsonString(enableNotifyReq), strReportEntry));
    }

    /* renamed from: a */
    private void m110705a(UpSendMsgReq upSendMsgReq, String str) {
        String str2;
        upSendMsgReq.setToken(BaseUtils.getLocalToken(this.f103486a, null));
        try {
            str2 = str;
        } catch (Exception e11) {
            e = e11;
            str2 = str;
        }
        try {
            this.f103487b.doWrite(new SendUpStreamTask(PushNaming.UPSEND_MSG, JsonUtil.createJsonString(upSendMsgReq), str2, upSendMsgReq.getPackageName(), upSendMsgReq.getMessageId()));
        } catch (Exception e12) {
            e = e12;
            Exception exc = e;
            if (exc.getCause() instanceof ApiException) {
                PushBiUtil.reportExit(this.f103486a, PushNaming.UPSEND_MSG, str2, ((ApiException) exc.getCause()).getStatusCode());
            } else {
                PushBiUtil.reportExit(this.f103486a, PushNaming.UPSEND_MSG, str2, ErrorEnum.ERROR_INTERNAL_ERROR);
            }
        }
    }
}
