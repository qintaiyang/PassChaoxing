package com.huawei.hms.aaid;

import android.app.Activity;
import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import com.huawei.hmf.tasks.Task;
import com.huawei.hmf.tasks.TaskCompletionSource;
import com.huawei.hmf.tasks.Tasks;
import com.huawei.hms.aaid.constant.ErrorEnum;
import com.huawei.hms.aaid.entity.AAIDResult;
import com.huawei.hms.aaid.entity.DeleteTokenReq;
import com.huawei.hms.aaid.entity.TokenReq;
import com.huawei.hms.aaid.entity.TokenResult;
import com.huawei.hms.aaid.plugin.ProxyCenter;
import com.huawei.hms.aaid.task.PushClientBuilder;
import com.huawei.hms.aaid.utils.BaseUtils;
import com.huawei.hms.aaid.utils.PushPreferences;
import com.huawei.hms.api.Api;
import com.huawei.hms.api.HuaweiApiAvailability;
import com.huawei.hms.common.ApiException;
import com.huawei.hms.common.HuaweiApi;
import com.huawei.hms.common.internal.AbstractClientBuilder;
import com.huawei.hms.common.internal.Preconditions;
import com.huawei.hms.opendevice.AbstractC27515e;
import com.huawei.hms.opendevice.AbstractC27522l;
import com.huawei.hms.opendevice.C27512b;
import com.huawei.hms.opendevice.C27516f;
import com.huawei.hms.opendevice.C27517g;
import com.huawei.hms.opendevice.C27518h;
import com.huawei.hms.opendevice.C27519i;
import com.huawei.hms.opendevice.CallableC27511a;
import com.huawei.hms.support.log.HMSLog;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class HmsInstanceId {
    public static final String TAG = "HmsInstanceId";

    /* renamed from: a */
    private Context f102524a;

    /* renamed from: b */
    private PushPreferences f102525b;

    /* renamed from: c */
    private HuaweiApi<Api.ApiOptions.NoOptions> f102526c;

    /* renamed from: a */
    private void m109406a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (!AbstractC27515e.m110643e(this.f102524a)) {
            C27519i.m110653a(this.f102524a).removeKey("subjectId");
            return;
        }
        String string = C27519i.m110653a(this.f102524a).getString("subjectId");
        if (TextUtils.isEmpty(string)) {
            C27519i.m110653a(this.f102524a).saveString("subjectId", str);
            return;
        }
        if (string.contains(str)) {
            return;
        }
        C27519i.m110653a(this.f102524a).saveString("subjectId", string + "," + str);
    }

    public void deleteToken(String str, String str2) throws ApiException {
        m109407b();
        m109404a();
        DeleteTokenReq deleteTokenReqM110627a = C27512b.m110627a(this.f102524a, str, str2);
        deleteTokenReqM110627a.setMultiSender(false);
        m109405a(deleteTokenReqM110627a, 1);
    }

    @Deprecated
    public String getToken() {
        try {
            return getToken(null, null);
        } catch (Exception unused) {
            return null;
        }
    }

    public void deleteAAID() throws ApiException {
        m109407b();
        try {
            if (this.f102525b.containsKey("aaid")) {
                this.f102525b.removeKey("aaid");
                this.f102525b.removeKey("creationTime");
                if (C27512b.m110634d(this.f102524a)) {
                    if (ProxyCenter.getProxy() != null) {
                        HMSLog.m112536i(TAG, "use proxy delete all token after delete AaId.");
                        ProxyCenter.getProxy().deleteAllToken(this.f102524a);
                        return;
                    }
                    DeleteTokenReq deleteTokenReqM110625a = C27512b.m110625a(this.f102524a);
                    deleteTokenReqM110625a.setDeleteType(1);
                    deleteTokenReqM110625a.setMultiSender(false);
                    m109405a(deleteTokenReqM110625a, 1);
                    BaseUtils.deleteAllTokenCache(this.f102524a);
                }
            }
        } catch (ApiException e11) {
            throw e11;
        } catch (Exception unused) {
            throw ErrorEnum.ERROR_INTERNAL_ERROR.toApiException();
        }
    }

    public Task<AAIDResult> getAAID() {
        try {
            return Tasks.callInBackground(new CallableC27511a(this.f102524a.getApplicationContext()));
        } catch (Exception unused) {
            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
            taskCompletionSource.setException(ErrorEnum.ERROR_INTERNAL_ERROR.toApiException());
            return taskCompletionSource.getTask();
        }
    }

    public long getCreationTime() {
        try {
            if (!this.f102525b.containsKey("creationTime")) {
                getAAID();
            }
            return this.f102525b.getLong("creationTime");
        } catch (Exception unused) {
            return 0L;
        }
    }

    public String getId() {
        return C27512b.m110632b(this.f102524a);
    }

    public String getToken(String str, String str2) throws ApiException {
        m109407b();
        m109404a();
        TokenReq tokenReqM110630b = C27512b.m110630b(this.f102524a, null, str2);
        tokenReqM110630b.setAaid(getId());
        tokenReqM110630b.setMultiSender(false);
        C27519i.m110653a(this.f102524a).saveString(this.f102524a.getPackageName(), "1");
        return m109403a(tokenReqM110630b, 1);
    }

    private HmsInstanceId(Context context) {
        this.f102524a = context.getApplicationContext();
        this.f102525b = new PushPreferences(context, "aaid");
        Api api = new Api(HuaweiApiAvailability.HMS_API_NAME_PUSH);
        if (context instanceof Activity) {
            this.f102526c = new HuaweiApi<>((Activity) context, (Api<Api.ApiOptions>) api, (Api.ApiOptions) null, (AbstractClientBuilder) new PushClientBuilder());
        } else {
            this.f102526c = new HuaweiApi<>(context, (Api<Api.ApiOptions>) api, (Api.ApiOptions) null, new PushClientBuilder());
        }
        this.f102526c.setKitSdkVersion(61200300);
    }

    /* renamed from: b */
    private void m109407b() throws ApiException {
        if (Looper.getMainLooper() != Looper.myLooper()) {
        } else {
            throw ErrorEnum.ERROR_MAIN_THREAD.toApiException();
        }
    }

    public static HmsInstanceId getInstance(Context context) {
        Preconditions.checkNotNull(context);
        AbstractC27522l.m110677c(context);
        return new HmsInstanceId(context);
    }

    public void deleteToken(String str) throws ApiException {
        m109407b();
        m109404a();
        if (!TextUtils.isEmpty(str)) {
            String strM110633c = C27512b.m110633c(this.f102524a);
            if (!TextUtils.isEmpty(strM110633c)) {
                if (str.equals(strM110633c)) {
                    deleteToken(null, null);
                    return;
                }
                DeleteTokenReq deleteTokenReqM110626a = C27512b.m110626a(this.f102524a, str);
                deleteTokenReqM110626a.setMultiSender(true);
                m109405a(deleteTokenReqM110626a, 2);
                return;
            }
            throw ErrorEnum.ERROR_MISSING_PROJECT_ID.toApiException();
        }
        throw ErrorEnum.ERROR_ARGUMENTS_INVALID.toApiException();
    }

    public String getToken(String str) throws ApiException {
        m109407b();
        m109404a();
        if (!TextUtils.isEmpty(str)) {
            String strM110633c = C27512b.m110633c(this.f102524a);
            if (!TextUtils.isEmpty(strM110633c)) {
                if (str.equals(strM110633c)) {
                    return getToken(null, null);
                }
                TokenReq tokenReqM110629b = C27512b.m110629b(this.f102524a, str);
                tokenReqM110629b.setAaid(getId());
                tokenReqM110629b.setMultiSender(true);
                return m109403a(tokenReqM110629b, 2);
            }
            throw ErrorEnum.ERROR_MISSING_PROJECT_ID.toApiException();
        }
        throw ErrorEnum.ERROR_ARGUMENTS_INVALID.toApiException();
    }

    /* renamed from: a */
    private String m109403a(TokenReq tokenReq, int i11) throws ApiException {
        if (ProxyCenter.getProxy() != null) {
            HMSLog.m112536i(TAG, "use proxy get token, please check HmsMessageService.onNewToken receive result.");
            ProxyCenter.getProxy().getToken(this.f102524a, tokenReq.getSubjectId(), null);
            return null;
        }
        m109406a(tokenReq.getSubjectId());
        String strM110649a = C27518h.m110649a(this.f102524a, "push.gettoken");
        try {
            HMSLog.m112531d(TAG, "getToken req :" + tokenReq.toString());
            C27517g c27517g = new C27517g("push.gettoken", tokenReq, this.f102524a, strM110649a);
            c27517g.setApiLevel(i11);
            return ((TokenResult) Tasks.await(this.f102526c.doWrite(c27517g))).getToken();
        } catch (Exception e11) {
            if (e11.getCause() instanceof ApiException) {
                ApiException apiException = (ApiException) e11.getCause();
                C27518h.m110651a(this.f102524a, "push.gettoken", strM110649a, apiException.getStatusCode());
                throw apiException;
            }
            Context context = this.f102524a;
            ErrorEnum errorEnum = ErrorEnum.ERROR_INTERNAL_ERROR;
            C27518h.m110652a(context, "push.gettoken", strM110649a, errorEnum);
            throw errorEnum.toApiException();
        }
    }

    /* renamed from: a */
    private void m109405a(DeleteTokenReq deleteTokenReq, int i11) throws ApiException {
        String subjectId = deleteTokenReq.getSubjectId();
        if (ProxyCenter.getProxy() != null) {
            HMSLog.m112536i(TAG, "use proxy delete token");
            ProxyCenter.getProxy().deleteToken(this.f102524a, subjectId, null);
            return;
        }
        String strM110649a = C27518h.m110649a(this.f102524a, "push.deletetoken");
        try {
            String strM110657b = C27519i.m110653a(this.f102524a).m110657b(subjectId);
            if (!deleteTokenReq.isMultiSender() || (!TextUtils.isEmpty(strM110657b) && !strM110657b.equals(C27519i.m110653a(this.f102524a).m110657b(null)))) {
                deleteTokenReq.setToken(strM110657b);
                C27516f c27516f = new C27516f("push.deletetoken", deleteTokenReq, strM110649a);
                c27516f.setApiLevel(i11);
                Tasks.await(this.f102526c.doWrite(c27516f));
                C27519i.m110653a(this.f102524a).m110659c(subjectId);
                return;
            }
            C27519i.m110653a(this.f102524a).removeKey(subjectId);
            HMSLog.m112536i(TAG, "The local subject token is null");
        } catch (Exception e11) {
            if (e11.getCause() instanceof ApiException) {
                ApiException apiException = (ApiException) e11.getCause();
                C27518h.m110651a(this.f102524a, "push.deletetoken", strM110649a, apiException.getStatusCode());
                throw apiException;
            }
            Context context = this.f102524a;
            ErrorEnum errorEnum = ErrorEnum.ERROR_INTERNAL_ERROR;
            C27518h.m110652a(context, "push.deletetoken", strM110649a, errorEnum);
            throw errorEnum.toApiException();
        }
    }

    /* renamed from: a */
    private void m109404a() throws ApiException {
        if (BaseUtils.getProxyInit(this.f102524a) && ProxyCenter.getProxy() == null && !BaseUtils.isMainProc(this.f102524a)) {
            HMSLog.m112534e(TAG, "Operations in child processes are not supported.");
            throw ErrorEnum.ERROR_OPER_IN_CHILD_PROCESS.toApiException();
        }
    }
}
