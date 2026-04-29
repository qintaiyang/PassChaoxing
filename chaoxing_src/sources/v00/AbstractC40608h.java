package v00;

import com.rkcloud.conferenceengine.constants.RKConfErrorCode;
import com.rkcloud.conferenceengine.http.Empty;
import com.rkcloud.conferenceengine.http.RkStatusResponse;
import com.squareup.moshi.C30170x;
import java.io.IOException;
import kotlin.jvm.internal.C35645f0;
import l00.C37291c;
import okhttp3.Call;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: v00.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AbstractC40608h extends AbstractC40601a {
    /* renamed from: c */
    public abstract void mo164264c();

    @Override // okhttp3.Callback
    public void onFailure(Call call, IOException e11) {
        C35645f0.m144276p(call, "call");
        C35645f0.m144276p(e11, "e");
        RKConfErrorCode NO_NETWORK = RKConfErrorCode.NO_NETWORK;
        C35645f0.m144275o(NO_NETWORK, "NO_NETWORK");
        mo164263b(NO_NETWORK);
    }

    @Override // okhttp3.Callback
    public void onResponse(Call call, Response response) {
        C35645f0.m144276p(call, "call");
        C35645f0.m144276p(response, "response");
        ResponseBody responseBodyBody = response.body();
        String strString = responseBodyBody != null ? responseBodyBody.string() : null;
        if (strString == null) {
            RKConfErrorCode PARSE_RESULT_FAILED = RKConfErrorCode.PARSE_RESULT_FAILED;
            C35645f0.m144275o(PARSE_RESULT_FAILED, "PARSE_RESULT_FAILED");
            mo164263b(PARSE_RESULT_FAILED);
            return;
        }
        if (!response.isSuccessful()) {
            m165226a(response.code());
            C37291c.m153268j("HttpCallback", "onResponse: response " + response);
            return;
        }
        try {
            RkStatusResponse rkStatusResponse = (RkStatusResponse) C40609i.f148123a.m165241a().m122121d(C30170x.m122176m(RkStatusResponse.class, Empty.class)).m122037c(strString);
            if (rkStatusResponse == null) {
                RKConfErrorCode PARSE_RESULT_FAILED2 = RKConfErrorCode.PARSE_RESULT_FAILED;
                C35645f0.m144275o(PARSE_RESULT_FAILED2, "PARSE_RESULT_FAILED");
                mo164263b(PARSE_RESULT_FAILED2);
            } else if (rkStatusResponse.m121228c() == 0) {
                mo164264c();
            } else {
                m165226a(rkStatusResponse.m121228c());
            }
        } catch (Exception e11) {
            RKConfErrorCode PARSE_RESULT_FAILED3 = RKConfErrorCode.PARSE_RESULT_FAILED;
            C35645f0.m144275o(PARSE_RESULT_FAILED3, "PARSE_RESULT_FAILED");
            mo164263b(PARSE_RESULT_FAILED3);
            C37291c.m153263e("HttpCallback", "onResponse: ", e11);
        }
    }
}
