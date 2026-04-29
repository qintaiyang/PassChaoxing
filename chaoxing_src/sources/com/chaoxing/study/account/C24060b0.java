package com.chaoxing.study.account;

import ae.C0133a;
import com.chaoxing.library.exception.IOMessageException;
import ie.C33960f;
import java.io.IOException;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.BufferedSource;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.study.account.b0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C24060b0 implements Interceptor {
    /* renamed from: a */
    public final void m98071a(BufferedSource bufferedSource) throws IOMessageException {
        SafetyFilterResponse safetyFilterResponse;
        String strMo157140K = bufferedSource.mo157158k().mo157140K();
        if (C33960f.m137137m(strMo157140K)) {
            try {
                safetyFilterResponse = (SafetyFilterResponse) C0133a.m637b(strMo157140K, SafetyFilterResponse.class);
            } catch (Throwable unused) {
                safetyFilterResponse = null;
            }
            if (safetyFilterResponse != null && C33960f.m137137m(safetyFilterResponse.getLocked_ip())) {
                throw new IOMessageException("[0401]登录状态异常 请联系客服");
            }
        }
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        ResponseBody responseBodyBody;
        Request request = chain.request();
        Response responseProceed = chain.proceed(request.newBuilder().url(request.url().newBuilder().addQueryParameter("cx_xxt_passport", "json").build()).build());
        if (responseProceed.isSuccessful() && (responseBodyBody = responseProceed.body()) != null) {
            BufferedSource bufferedSourceSource = responseBodyBody.source();
            bufferedSourceSource.request(Long.MAX_VALUE);
            m98071a(bufferedSourceSource.mo157158k().clone());
        }
        return responseProceed;
    }
}
