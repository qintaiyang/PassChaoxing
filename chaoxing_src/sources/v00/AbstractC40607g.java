package v00;

import android.os.Handler;
import com.rkcloud.conferenceengine.constants.RKConfErrorCode;
import com.rkcloud.conferenceengine.http.Empty;
import com.rkcloud.conferenceengine.http.RkResponse;
import com.squareup.moshi.C30170x;
import java.io.IOException;
import kotlin.jvm.internal.C35645f0;
import l00.C37291c;
import okhttp3.Call;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: v00.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AbstractC40607g extends AbstractC40601a {

    /* renamed from: a */
    public final Handler f148122a;

    /* renamed from: c */
    public abstract void mo165232c();

    /* renamed from: e */
    public static final void m165231e(AbstractC40607g abstractC40607g) {
        RKConfErrorCode NO_NETWORK = RKConfErrorCode.NO_NETWORK;
        C35645f0.m144275o(NO_NETWORK, "NO_NETWORK");
        abstractC40607g.mo164263b(NO_NETWORK);
    }

    @Override // okhttp3.Callback
    public void onFailure(Call call, IOException e11) {
        C35645f0.m144276p(call, "call");
        C35645f0.m144276p(e11, "e");
        Handler handler = this.f148122a;
        if (handler != null) {
            handler.post(new Runnable() { // from class: v00.e
                @Override // java.lang.Runnable
                public final void run() {
                    AbstractC40607g.m165231e(this.f148119a);
                }
            });
        }
    }

    @Override // okhttp3.Callback
    public void onResponse(Call call, final Response response) {
        C35645f0.m144276p(call, "call");
        C35645f0.m144276p(response, "response");
        Handler handler = this.f148122a;
        if (handler != null) {
            handler.post(new Runnable() { // from class: v00.f
                @Override // java.lang.Runnable
                public final void run() throws IOException {
                    AbstractC40607g.m165230d(response, this);
                }
            });
        }
    }

    public AbstractC40607g(Handler handler) {
        this.f148122a = handler;
    }

    /* renamed from: d */
    public static final void m165230d(Response response, AbstractC40607g abstractC40607g) throws IOException {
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
            abstractC40607g.mo164263b(PARSE_RESULT_FAILED);
            return;
        }
        if (response.isSuccessful()) {
            try {
                RkResponse rkResponse = (RkResponse) C40609i.f148123a.m165241a().m122121d(C30170x.m122176m(RkResponse.class, Empty.class)).m122037c(strString);
                if (rkResponse == null) {
                    RKConfErrorCode PARSE_RESULT_FAILED2 = RKConfErrorCode.PARSE_RESULT_FAILED;
                    C35645f0.m144275o(PARSE_RESULT_FAILED2, "PARSE_RESULT_FAILED");
                    abstractC40607g.mo164263b(PARSE_RESULT_FAILED2);
                    return;
                } else if (rkResponse.m121222b() == 0) {
                    abstractC40607g.mo165232c();
                    return;
                } else {
                    abstractC40607g.m165226a(rkResponse.m121222b());
                    return;
                }
            } catch (Exception e11) {
                RKConfErrorCode PARSE_RESULT_FAILED3 = RKConfErrorCode.PARSE_RESULT_FAILED;
                C35645f0.m144275o(PARSE_RESULT_FAILED3, "PARSE_RESULT_FAILED");
                abstractC40607g.mo164263b(PARSE_RESULT_FAILED3);
                C37291c.m153263e("HttpCallback", "onResponse: ", e11);
                return;
            }
        }
        abstractC40607g.m165226a(response.code());
        C37291c.m153268j("HttpCallback", "onResponse: response " + response);
    }
}
