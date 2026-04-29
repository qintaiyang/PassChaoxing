package com.baidu.platform.comapi.pano;

import android.net.Uri;
import android.text.TextUtils;
import com.baidu.mapapi.http.AsyncHttpClient;
import com.baidu.mapapi.http.HttpClient;
import com.baidu.mapsdkplatform.comjni.util.AppMD5;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.comapi.pano.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5227a {

    /* renamed from: a */
    AsyncHttpClient f15212a = new AsyncHttpClient();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.platform.comapi.pano.a$a */
    public class a extends HttpClient.ProtoResultCallback {

        /* renamed from: a */
        final /* synthetic */ b f15213a;

        public a(b bVar) {
            this.f15213a = bVar;
        }

        @Override // com.baidu.mapapi.http.HttpClient.ProtoResultCallback
        public void onFailed(HttpClient.HttpStateError httpStateError) {
            this.f15213a.mo14773a(httpStateError);
        }

        @Override // com.baidu.mapapi.http.HttpClient.ProtoResultCallback
        public void onSuccess(String str) {
            this.f15213a.mo14774a((b) C5227a.this.m16519a(str));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.platform.comapi.pano.a$b */
    public interface b<T> {
        /* renamed from: a */
        void mo14773a(HttpClient.HttpStateError httpStateError);

        /* renamed from: a */
        void mo14774a(T t11);
    }

    /* renamed from: a */
    public void m16522a(String str, b<C5228b> bVar) {
        Uri.Builder builder = new Uri.Builder();
        if (HttpClient.isHttpsEnable) {
            builder.scheme("https");
        } else {
            builder.scheme("http");
        }
        builder.encodedAuthority("api.map.baidu.com");
        builder.path("/sdkproxy/lbs_androidsdk/pano/v1/");
        m16521a(builder, "qt", "poi");
        m16521a(builder, "uid", str);
        m16521a(builder, "action", "0");
        String authToken = HttpClient.getAuthToken();
        if (authToken == null) {
            bVar.mo14774a((b<C5228b>) new C5228b(PanoStateError.PANO_NO_TOKEN));
            return;
        }
        m16521a(builder, "token", authToken);
        this.f15212a.get(m16520a(builder), new a(bVar));
    }

    /* renamed from: a */
    private void m16521a(Uri.Builder builder, String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        builder.appendQueryParameter(str, str2);
    }

    /* renamed from: a */
    private String m16520a(Uri.Builder builder) {
        Uri.Builder builderBuildUpon = Uri.parse(builder.build().toString() + HttpClient.getPhoneInfo()).buildUpon();
        builderBuildUpon.appendQueryParameter("sign", AppMD5.getSignMD5String(builderBuildUpon.build().getEncodedQuery()));
        return builderBuildUpon.build().toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public C5228b m16519a(String str) {
        if (str != null && !str.equals("")) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("result");
                if (jSONObjectOptJSONObject == null) {
                    return new C5228b(PanoStateError.PANO_NOT_FOUND);
                }
                if (jSONObjectOptJSONObject.optInt("error") == 0) {
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("content");
                    if (jSONArrayOptJSONArray == null) {
                        return new C5228b(PanoStateError.PANO_NOT_FOUND);
                    }
                    C5228b c5228b = null;
                    for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
                        JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i11).optJSONObject("poiinfo");
                        if (jSONObjectOptJSONObject2 != null) {
                            c5228b = new C5228b(PanoStateError.PANO_NO_ERROR);
                            c5228b.m16525a(jSONObjectOptJSONObject2.optString("PID"));
                            c5228b.m16524a(jSONObjectOptJSONObject2.optInt("hasstreet"));
                        }
                    }
                    return c5228b;
                }
                return new C5228b(PanoStateError.PANO_UID_ERROR);
            } catch (JSONException e11) {
                e11.printStackTrace();
                return new C5228b(PanoStateError.PANO_NOT_FOUND);
            }
        }
        return new C5228b(PanoStateError.PANO_NOT_FOUND);
    }
}
