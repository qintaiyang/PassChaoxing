package p837os;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.chaoxing.study.contacts.coursebean.ResponseResult;
import de.C32535s;
import ge.AbstractC33340c;
import java.io.IOException;
import ls.InterfaceC37556d;
import okhttp3.ResponseBody;
import p1119yd.C41628a;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;
import retrofit2.InterfaceC39534f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: os.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C38831a {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: os.a$a */
    public class a implements InterfaceC39534f<ResponseResult> {

        /* renamed from: a */
        public final /* synthetic */ MutableLiveData f141646a;

        public a(final MutableLiveData val$data) {
            this.f141646a = val$data;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<ResponseResult> call, Throwable t11) {
            String strM168537a = C41628a.m168537a(t11);
            ResponseResult responseResult = new ResponseResult();
            responseResult.setMsg(strM168537a);
            this.f141646a.setValue(responseResult);
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<ResponseResult> call, C39533e0<ResponseResult> response) {
            if (response.m160417g()) {
                this.f141646a.setValue(response.m160413a());
                return;
            }
            ResponseResult responseResult = new ResponseResult();
            responseResult.setMsg("网络异常");
            this.f141646a.setValue(responseResult);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: os.a$b */
    public class b extends AbstractC33340c<ResponseResult> {
        public b() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public ResponseResult mo879a(ResponseBody responseBody) throws IOException {
            ResponseResult responseResult = new ResponseResult();
            responseResult.setRawData(responseBody.string());
            return responseResult;
        }
    }

    /* renamed from: b */
    public LiveData<ResponseResult> m158601b(String puid) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        ((InterfaceC37556d) C32535s.m132430b().m135176k(new b()).m135168c("https://learn.chaoxing.com/").m160426g(InterfaceC37556d.class)).m154434c(puid, "1").mo160392i(new a(mutableLiveData));
        return mutableLiveData;
    }

    /* renamed from: a */
    public final ResponseResult m158600a(Throwable t11) {
        String strM168537a = C41628a.m168537a(t11);
        ResponseResult responseResult = new ResponseResult();
        responseResult.setMsg(strM168537a);
        return responseResult;
    }
}
