package p716kf;

import com.chaoxing.study.account.AccountManager;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26117w;
import ie.C33960f;
import java.io.IOException;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import org.json.JSONException;
import org.json.JSONObject;
import p047bk.C2987b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kf.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C35308d implements Interceptor {

    /* renamed from: a */
    public String f133320a;

    /* renamed from: b */
    public int f133321b;

    /* renamed from: c */
    public String f133322c;

    public C35308d() {
        this.f133322c = AccountManager.m97946E().m97969F().getFid();
        this.f133321b = 0;
    }

    /* renamed from: a */
    public final String m140616a() {
        if (this.f133321b == 1) {
            String strM140624g = C35309e.m140620e().m140624g(this.f133322c, this.f133321b);
            return C33960f.m137127c(strM140624g) ? C35309e.m140620e().m140625h() : strM140624g;
        }
        C35309e.m140620e().m140628k(0);
        C35309e.m140620e().m140627j(AccountManager.m97946E().m97969F().getFid());
        C35309e.m140620e().m140626i(C2987b.m4496q("", 0));
        return C35309e.m140620e().m140625h();
    }

    /* renamed from: b */
    public Result m140617b(String str) {
        Result result = new Result();
        result.setStatus(0);
        result.setMessage("验证镜像cookie失败");
        if (C26117w.m106865q(str)) {
            return result;
        }
        try {
            result.setStatus("0".equals(new JSONObject(str).optString("status")) ? 1 : 0);
            result.setMessage("验证镜像cookie成功");
            return result;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return result;
        }
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        String strM140616a = m140616a();
        if (strM140616a != null) {
            Request request = chain.request();
            HttpUrl.Builder builderNewBuilder = request.url().newBuilder();
            builderNewBuilder.addQueryParameter("_token", strM140616a);
            return chain.proceed(request.newBuilder().url(builderNewBuilder.build()).build());
        }
        throw new IOException("获取token失败");
    }

    public C35308d(String fid, int isMirror) {
        this.f133322c = fid;
        this.f133321b = isMirror;
    }

    public C35308d(String fid, int isMirror, String mirrorConfig) {
        this.f133322c = fid;
        this.f133321b = isMirror;
        this.f133320a = mirrorConfig;
    }
}
