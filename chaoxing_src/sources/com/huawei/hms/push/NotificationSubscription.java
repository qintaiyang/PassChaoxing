package com.huawei.hms.push;

import android.app.Activity;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.text.TextUtils;
import com.bumptech.glide.manager.C5552f;
import com.huawei.hmf.tasks.Task;
import com.huawei.hmf.tasks.TaskCompletionSource;
import com.huawei.hmf.tasks.Tasks;
import com.huawei.hms.aaid.constant.ErrorEnum;
import com.huawei.hms.aaid.task.PushClientBuilder;
import com.huawei.hms.aaid.utils.BaseUtils;
import com.huawei.hms.api.Api;
import com.huawei.hms.api.HuaweiApiAvailability;
import com.huawei.hms.common.ApiException;
import com.huawei.hms.common.HuaweiApi;
import com.huawei.hms.common.internal.AbstractClientBuilder;
import com.huawei.hms.common.internal.Preconditions;
import com.huawei.hms.push.notification.SubscribedItem;
import com.huawei.hms.push.task.SubscribeNotificationTask;
import com.huawei.hms.push.utils.PushBiUtil;
import com.huawei.hms.support.api.entity.push.PushNaming;
import com.huawei.hms.support.api.entity.push.SubscribeNotificationReq;
import com.huawei.hms.support.log.HMSLog;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class NotificationSubscription {
    public static final int NOTIFICATION_SUBSCRIBE_REQUEST_CODE = 1001;

    /* renamed from: d */
    private static final String f103491d = "NotificationSubscription";

    /* renamed from: a */
    private Activity f103492a;

    /* renamed from: b */
    private Context f103493b;

    /* renamed from: c */
    private HuaweiApi<Api.ApiOptions.NoOptions> f103494c;

    /* renamed from: a */
    private Task<SubscribeResult> m110710a(List<String> list) {
        String strReportEntry = PushBiUtil.reportEntry(this.f103493b, PushNaming.SUBSCRIBE_NOTIFICATION);
        if (list == null || list.isEmpty() || list.size() > 3) {
            Context context = this.f103493b;
            ErrorEnum errorEnum = ErrorEnum.ERROR_ARGUMENTS_INVALID;
            PushBiUtil.reportExit(context, PushNaming.SUBSCRIBE_NOTIFICATION, strReportEntry, errorEnum);
            HMSLog.m112534e(f103491d, "Invalid entityIds: entityId list should not be empty or more than max size");
            return m110709a(errorEnum.toApiException());
        }
        if (Looper.getMainLooper() == Looper.myLooper()) {
            Context context2 = this.f103493b;
            ErrorEnum errorEnum2 = ErrorEnum.ERROR_MAIN_THREAD;
            PushBiUtil.reportExit(context2, PushNaming.SUBSCRIBE_NOTIFICATION, strReportEntry, errorEnum2);
            return m110709a(errorEnum2.toApiException());
        }
        if (!((NotificationManager) this.f103493b.getSystemService("notification")).areNotificationsEnabled()) {
            HMSLog.m112536i(f103491d, "App disabled notification");
            Context context3 = this.f103493b;
            ErrorEnum errorEnum3 = ErrorEnum.ERROR_NOTIFICATION_DISABLED;
            PushBiUtil.reportExit(context3, PushNaming.SUBSCRIBE_NOTIFICATION, strReportEntry, errorEnum3);
            return m110709a(errorEnum3.toApiException());
        }
        try {
            if (C27553v.m110838a(this.f103493b) != ErrorEnum.SUCCESS) {
                return m110709a(ErrorEnum.ERROR_NO_TOKEN.toApiException());
            }
            if (-1 != this.f103493b.getPackageManager().checkPermission(C5552f.f16373b, this.f103493b.getPackageName()) && C27535g.m110744a(this.f103493b) == -1) {
                HMSLog.m112534e(f103491d, "no network");
                return m110709a(ErrorEnum.ERROR_NO_NETWORK.toApiException());
            }
            Task taskDoWrite = this.f103494c.doWrite(new SubscribeNotificationTask(this.f103492a, PushNaming.SUBSCRIBE_NOTIFICATION, m110711b(list), strReportEntry));
            Tasks.await(taskDoWrite);
            return taskDoWrite;
        } catch (Exception e11) {
            if (e11.getCause() instanceof ApiException) {
                ApiException apiException = (ApiException) e11.getCause();
                PushBiUtil.reportExit(this.f103493b, PushNaming.SUBSCRIBE_NOTIFICATION, strReportEntry, apiException.getStatusCode());
                return m110709a(apiException);
            }
            Context context4 = this.f103493b;
            ErrorEnum errorEnum4 = ErrorEnum.ERROR_INTERNAL_ERROR;
            PushBiUtil.reportExit(context4, PushNaming.SUBSCRIBE_NOTIFICATION, strReportEntry, errorEnum4);
            return m110709a(errorEnum4.toApiException());
        }
    }

    public static SubscribeResult getSubscribeResult(Intent intent) {
        String stringExtra;
        if (intent == null) {
            return null;
        }
        try {
            stringExtra = intent.getStringExtra("errorMsg");
        } catch (Throwable unused) {
            HMSLog.m112534e(f103491d, "get subscribe result occurs exception");
        }
        if (TextUtils.isEmpty(stringExtra)) {
            String stringExtra2 = intent.getStringExtra("subscribedItems");
            if (!TextUtils.isEmpty(stringExtra2)) {
                List<SubscribedItem> listM110723a = C27530b.m110723a(stringExtra2);
                SubscribeResult subscribeResult = new SubscribeResult();
                subscribeResult.setSubscribedItems(listM110723a);
                return subscribeResult;
            }
            return null;
        }
        SubscribeResult subscribeResult2 = new SubscribeResult();
        subscribeResult2.setErrorMsg(stringExtra);
        HMSLog.m112534e(f103491d, "get subscribe error msg:" + stringExtra);
        return subscribeResult2;
    }

    /* renamed from: b */
    private SubscribeNotificationReq m110711b(List<String> list) {
        JSONArray jSONArray = new JSONArray();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next());
        }
        SubscribeNotificationReq subscribeNotificationReq = new SubscribeNotificationReq();
        subscribeNotificationReq.setEntityIds(jSONArray.toString());
        subscribeNotificationReq.setToken(BaseUtils.getLocalToken(this.f103493b, null));
        return subscribeNotificationReq;
    }

    public static NotificationSubscription getInstance(Activity activity) {
        return new NotificationSubscription(activity);
    }

    public Task<SubscribeResult> requestSubscribeNotification(List<String> list) {
        HMSLog.m112536i(f103491d, "invoke request subscribe notification");
        return m110710a(list);
    }

    private NotificationSubscription(Activity activity) {
        Preconditions.checkNotNull(activity);
        this.f103493b = activity.getApplicationContext();
        this.f103492a = activity;
        HuaweiApi<Api.ApiOptions.NoOptions> huaweiApi = new HuaweiApi<>(activity, (Api<Api.ApiOptions>) new Api(HuaweiApiAvailability.HMS_API_NAME_PUSH), (Api.ApiOptions) null, (AbstractClientBuilder) new PushClientBuilder());
        this.f103494c = huaweiApi;
        huaweiApi.setKitSdkVersion(61200300);
    }

    /* renamed from: a */
    private Task<SubscribeResult> m110709a(Exception exc) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        taskCompletionSource.setException(exc);
        return taskCompletionSource.getTask();
    }
}
