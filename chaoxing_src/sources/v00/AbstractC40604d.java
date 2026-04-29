package v00;

import android.os.Handler;
import com.rkcloud.conferenceengine.constants.RKConfErrorCode;
import com.rkcloud.conferenceengine.http.RkResponse;
import com.squareup.moshi.C30170x;
import java.io.IOException;
import kotlin.jvm.internal.C35645f0;
import l00.C37291c;
import okhttp3.Call;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: v00.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AbstractC40604d extends AbstractC40601a {

    /* renamed from: a */
    public final Class f148117a;

    /* renamed from: b */
    public final Handler f148118b;

    /* renamed from: c */
    public abstract void mo165229c(Object obj);

    public AbstractC40604d(Class dataType, Handler handler) {
        C35645f0.m144276p(dataType, "dataType");
        this.f148117a = dataType;
        this.f148118b = handler;
    }

    /* renamed from: e */
    public static final void m165228e(AbstractC40604d abstractC40604d) {
        RKConfErrorCode NO_NETWORK = RKConfErrorCode.NO_NETWORK;
        C35645f0.m144275o(NO_NETWORK, "NO_NETWORK");
        abstractC40604d.mo164263b(NO_NETWORK);
    }

    @Override // okhttp3.Callback
    public void onFailure(Call call, IOException e11) {
        C35645f0.m144276p(call, "call");
        C35645f0.m144276p(e11, "e");
        Handler handler = this.f148118b;
        if (handler != null) {
            handler.post(new Runnable() { // from class: v00.c
                @Override // java.lang.Runnable
                public final void run() {
                    AbstractC40604d.m165228e(this.f148116a);
                }
            });
        }
    }

    @Override // okhttp3.Callback
    public void onResponse(Call call, final Response response) {
        C35645f0.m144276p(call, "call");
        C35645f0.m144276p(response, "response");
        Handler handler = this.f148118b;
        if (handler != null) {
            handler.post(new Runnable() { // from class: v00.b
                @Override // java.lang.Runnable
                public final void run() throws IOException {
                    AbstractC40604d.m165227d(response, this);
                }
            });
        }
    }

    /* renamed from: d */
    public static final void m165227d(Response response, AbstractC40604d abstractC40604d) throws IOException {
        String strString;
        ResponseBody responseBodyBody = response.body();
        if (responseBodyBody != null) {
            strString = responseBodyBody.string();
        } else {
            strString = null;
        }
        if (strString == null) {
            RKConfErrorCode PARSE_RESULT_FAILED = RKConfErrorCode.PARSE_RESULT_FAILED;
            C35645f0.m144275o(PARSE_RESULT_FAILED, "PARSE_RESULT_FAILED");
            abstractC40604d.mo164263b(PARSE_RESULT_FAILED);
            return;
        }
        if (response.isSuccessful()) {
            try {
                RkResponse rkResponse = (RkResponse) C40609i.f148123a.m165241a().m122121d(C30170x.m122176m(RkResponse.class, abstractC40604d.f148117a)).m122037c(strString);
                if (rkResponse == null) {
                    RKConfErrorCode PARSE_RESULT_FAILED2 = RKConfErrorCode.PARSE_RESULT_FAILED;
                    C35645f0.m144275o(PARSE_RESULT_FAILED2, "PARSE_RESULT_FAILED");
                    abstractC40604d.mo164263b(PARSE_RESULT_FAILED2);
                    return;
                } else {
                    if (rkResponse.m121222b() == 0) {
                        if (rkResponse.m121221a() != null) {
                            abstractC40604d.mo165229c(rkResponse.m121221a());
                            return;
                        } else {
                            abstractC40604d.mo164263b(AbstractC40610j.m165243a());
                            return;
                        }
                    }
                    abstractC40604d.m165226a(rkResponse.m121222b());
                    return;
                }
            } catch (Exception e11) {
                C37291c.m153263e("HttpCallback", "onResponse: ", e11);
                RKConfErrorCode PARSE_RESULT_FAILED3 = RKConfErrorCode.PARSE_RESULT_FAILED;
                C35645f0.m144275o(PARSE_RESULT_FAILED3, "PARSE_RESULT_FAILED");
                abstractC40604d.mo164263b(PARSE_RESULT_FAILED3);
                return;
            }
        }
        abstractC40604d.m165226a(response.code());
        C37291c.m153268j("HttpCallback", "onResponse: response " + response);
    }
}
