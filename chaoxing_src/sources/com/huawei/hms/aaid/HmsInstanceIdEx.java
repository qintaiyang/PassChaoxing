package com.huawei.hms.aaid;

import android.app.Activity;
import android.content.Context;
import com.huawei.hmf.tasks.Task;
import com.huawei.hmf.tasks.TaskCompletionSource;
import com.huawei.hms.aaid.constant.ErrorEnum;
import com.huawei.hms.aaid.entity.TokenReq;
import com.huawei.hms.aaid.entity.TokenResult;
import com.huawei.hms.aaid.plugin.ProxyCenter;
import com.huawei.hms.aaid.task.PushClientBuilder;
import com.huawei.hms.aaid.utils.PushPreferences;
import com.huawei.hms.api.Api;
import com.huawei.hms.api.HuaweiApiAvailability;
import com.huawei.hms.common.ApiException;
import com.huawei.hms.common.HuaweiApi;
import com.huawei.hms.common.internal.AbstractClientBuilder;
import com.huawei.hms.common.internal.Preconditions;
import com.huawei.hms.opendevice.C27512b;
import com.huawei.hms.opendevice.C27517g;
import com.huawei.hms.opendevice.C27518h;
import com.huawei.hms.support.log.HMSLog;
import java.util.UUID;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class HmsInstanceIdEx {
    public static final String TAG = "HmsInstanceIdEx";

    /* renamed from: a */
    private Context f102527a;

    /* renamed from: b */
    private PushPreferences f102528b;

    /* renamed from: c */
    private HuaweiApi<Api.ApiOptions.NoOptions> f102529c;

    /* renamed from: a */
    private String m109409a(String str) {
        return "creationTime" + str;
    }

    /* renamed from: a */
    private Task<TokenResult> m109408a(Exception exc) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        taskCompletionSource.setException(exc);
        return taskCompletionSource.getTask();
    }

    public void deleteAAID(String str) throws ApiException {
        if (str == null) {
            throw ErrorEnum.ERROR_ARGUMENTS_INVALID.toApiException();
        }
        try {
            if (this.f102528b.containsKey(str)) {
                this.f102528b.removeKey(str);
                this.f102528b.removeKey(m109409a(str));
            }
        } catch (RuntimeException unused) {
            throw ErrorEnum.ERROR_INTERNAL_ERROR.toApiException();
        } catch (Exception unused2) {
            throw ErrorEnum.ERROR_INTERNAL_ERROR.toApiException();
        }
    }

    public String getAAId(String str) throws ApiException {
        if (str == null) {
            throw ErrorEnum.ERROR_ARGUMENTS_INVALID.toApiException();
        }
        try {
            if (this.f102528b.containsKey(str)) {
                return this.f102528b.getString(str);
            }
            String string = UUID.randomUUID().toString();
            this.f102528b.saveString(str, string);
            this.f102528b.saveLong(m109409a(str), Long.valueOf(System.currentTimeMillis()));
            return string;
        } catch (RuntimeException unused) {
            throw ErrorEnum.ERROR_INTERNAL_ERROR.toApiException();
        } catch (Exception unused2) {
            throw ErrorEnum.ERROR_INTERNAL_ERROR.toApiException();
        }
    }

    public long getCreationTime(String str) throws ApiException {
        if (str == null) {
            throw ErrorEnum.ERROR_ARGUMENTS_INVALID.toApiException();
        }
        try {
            if (!this.f102528b.containsKey(m109409a(str))) {
                getAAId(str);
            }
            return this.f102528b.getLong(m109409a(str));
        } catch (RuntimeException unused) {
            throw ErrorEnum.ERROR_INTERNAL_ERROR.toApiException();
        } catch (Exception unused2) {
            throw ErrorEnum.ERROR_INTERNAL_ERROR.toApiException();
        }
    }

    private HmsInstanceIdEx(Context context) {
        this.f102528b = null;
        this.f102527a = context;
        this.f102528b = new PushPreferences(context, "aaid");
        Api api = new Api(HuaweiApiAvailability.HMS_API_NAME_PUSH);
        if (context instanceof Activity) {
            this.f102529c = new HuaweiApi<>((Activity) context, (Api<Api.ApiOptions>) api, (Api.ApiOptions) null, (AbstractClientBuilder) new PushClientBuilder());
        } else {
            this.f102529c = new HuaweiApi<>(context, (Api<Api.ApiOptions>) api, (Api.ApiOptions) null, new PushClientBuilder());
        }
        this.f102529c.setKitSdkVersion(61200300);
    }

    public static HmsInstanceIdEx getInstance(Context context) {
        Preconditions.checkNotNull(context);
        return new HmsInstanceIdEx(context);
    }

    public Task<TokenResult> getToken() {
        if (ProxyCenter.getProxy() != null) {
            try {
                HMSLog.m112536i(TAG, "use proxy get token, please check HmsMessageService.onNewToken receive result.");
                ProxyCenter.getProxy().getToken(this.f102527a, null, null);
                TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                taskCompletionSource.setResult(new TokenResult());
                return taskCompletionSource.getTask();
            } catch (ApiException e11) {
                return m109408a(e11);
            } catch (Exception unused) {
                return m109408a(ErrorEnum.ERROR_INTERNAL_ERROR.toApiException());
            }
        }
        String strM110649a = C27518h.m110649a(this.f102527a, "push.gettoken");
        try {
            TokenReq tokenReqM110630b = C27512b.m110630b(this.f102527a, null, null);
            tokenReqM110630b.setAaid(HmsInstanceId.getInstance(this.f102527a).getId());
            return this.f102529c.doWrite(new C27517g("push.gettoken", tokenReqM110630b, this.f102527a, strM110649a));
        } catch (RuntimeException unused2) {
            Context context = this.f102527a;
            ErrorEnum errorEnum = ErrorEnum.ERROR_INTERNAL_ERROR;
            C27518h.m110652a(context, "push.gettoken", strM110649a, errorEnum);
            return m109408a(errorEnum.toApiException());
        } catch (Exception unused3) {
            Context context2 = this.f102527a;
            ErrorEnum errorEnum2 = ErrorEnum.ERROR_INTERNAL_ERROR;
            C27518h.m110652a(context2, "push.gettoken", strM110649a, errorEnum2);
            return m109408a(errorEnum2.toApiException());
        }
    }
}
