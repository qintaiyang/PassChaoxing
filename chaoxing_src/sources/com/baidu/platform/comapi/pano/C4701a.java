package com.baidu.platform.comapi.pano;

import android.net.Uri;
import android.text.TextUtils;
import anet.channel.strategy.dispatch.DispatchConstants;
import com.baidu.mapapi.http.AsyncHttpClient;
import com.baidu.mapapi.http.HttpClient;
import com.baidu.mapsdkplatform.comjni.util.AppMD5;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p284n2.C6276i;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.comapi.pano.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4701a {

    /* renamed from: a */
    AsyncHttpClient f13485a = new AsyncHttpClient();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.platform.comapi.pano.a$a */
    public class a extends HttpClient.ProtoResultCallback {

        /* renamed from: a */
        final /* synthetic */ b f13486a;

        public a(b bVar) {
            this.f13486a = bVar;
        }

        @Override // com.baidu.mapapi.http.HttpClient.ProtoResultCallback
        public void onFailed(HttpClient.HttpStateError httpStateError) {
            this.f13486a.mo11492a(httpStateError);
        }

        @Override // com.baidu.mapapi.http.HttpClient.ProtoResultCallback
        public void onSuccess(String str) {
            this.f13486a.mo11493a((b) C4701a.this.m13238a(str));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.platform.comapi.pano.a$b */
    public interface b<T> {
        /* renamed from: a */
        void mo11492a(HttpClient.HttpStateError httpStateError);

        /* renamed from: a */
        void mo11493a(T t9);
    }

    /* renamed from: a */
    public void m13241a(String str, b<C4702b> bVar) {
        Uri.Builder builder = new Uri.Builder();
        if (HttpClient.isHttpsEnable) {
            builder.scheme("https");
        } else {
            builder.scheme("http");
        }
        builder.encodedAuthority("api.map.baidu.com");
        builder.path("/sdkproxy/lbs_androidsdk/pano/v1/");
        m13240a(builder, "qt", "poi");
        m13240a(builder, "uid", str);
        m13240a(builder, "action", "0");
        String authToken = HttpClient.getAuthToken();
        if (authToken == null) {
            bVar.mo11493a((b<C4702b>) new C4702b(PanoStateError.PANO_NO_TOKEN));
            return;
        }
        m13240a(builder, "token", authToken);
        this.f13485a.get(m13239a(builder), new a(bVar));
    }

    /* renamed from: a */
    private void m13240a(Uri.Builder builder, String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        builder.appendQueryParameter(str, str2);
    }

    /* renamed from: a */
    private String m13239a(Uri.Builder builder) {
        Uri.Builder builderBuildUpon = Uri.parse(builder.build().toString() + HttpClient.getPhoneInfo()).buildUpon();
        builderBuildUpon.appendQueryParameter(DispatchConstants.SIGN, AppMD5.getSignMD5String(builderBuildUpon.build().getEncodedQuery()));
        return builderBuildUpon.build().toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public C4702b m13238a(String str) {
        if (str != null && !str.equals("")) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(C6276i.f19320c);
                if (jSONObjectOptJSONObject == null) {
                    return new C4702b(PanoStateError.PANO_NOT_FOUND);
                }
                if (jSONObjectOptJSONObject.optInt(IjkMediaPlayer.OnNativeInvokeListener.ARG_ERROR) == 0) {
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("content");
                    if (jSONArrayOptJSONArray == null) {
                        return new C4702b(PanoStateError.PANO_NOT_FOUND);
                    }
                    C4702b c4702b = null;
                    for (int i9 = 0; i9 < jSONArrayOptJSONArray.length(); i9++) {
                        JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i9).optJSONObject("poiinfo");
                        if (jSONObjectOptJSONObject2 != null) {
                            c4702b = new C4702b(PanoStateError.PANO_NO_ERROR);
                            c4702b.m13244a(jSONObjectOptJSONObject2.optString("PID"));
                            c4702b.m13243a(jSONObjectOptJSONObject2.optInt("hasstreet"));
                        }
                    }
                    return c4702b;
                }
                return new C4702b(PanoStateError.PANO_UID_ERROR);
            } catch (JSONException e10) {
                e10.printStackTrace();
                return new C4702b(PanoStateError.PANO_NOT_FOUND);
            }
        }
        return new C4702b(PanoStateError.PANO_NOT_FOUND);
    }
}
