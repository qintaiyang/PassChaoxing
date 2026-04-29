package p860pj;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.chaoxing.mobile.main.branch.model.ResponseResult;
import com.chaoxing.mobile.main.branch.model.WXNoticeResult;
import com.chaoxing.mobile.settings.GrayApkInfoResponse;
import com.chaoxing.mobile.settings.loader.SetPwdResult;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import de.C32535s;
import ge.AbstractC33340c;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import okhttp3.ResponseBody;
import p1119yd.C41628a;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;
import retrofit2.InterfaceC39534f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: pj.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C38998b {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: pj.b$a */
    public class a implements InterfaceC39534f<ResponseResult> {

        /* renamed from: a */
        public final /* synthetic */ MutableLiveData f142005a;

        public a(final MutableLiveData val$data) {
            this.f142005a = val$data;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<ResponseResult> call, Throwable t11) {
            String strM168537a = C41628a.m168537a(t11);
            ResponseResult responseResult = new ResponseResult();
            responseResult.setMsg(strM168537a);
            this.f142005a.setValue(responseResult);
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<ResponseResult> call, C39533e0<ResponseResult> response) {
            if (response.m160417g()) {
                this.f142005a.setValue(response.m160413a());
                return;
            }
            ResponseResult responseResult = new ResponseResult();
            responseResult.setMsg("网络异常");
            this.f142005a.setValue(responseResult);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: pj.b$b */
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

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: pj.b$c */
    public class c implements InterfaceC39534f<ResponseResult> {

        /* renamed from: a */
        public final /* synthetic */ MutableLiveData f142008a;

        public c(final MutableLiveData val$data) {
            this.f142008a = val$data;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<ResponseResult> call, Throwable t11) {
            String strM168537a = C41628a.m168537a(t11);
            ResponseResult responseResult = new ResponseResult();
            responseResult.setMsg(strM168537a);
            this.f142008a.setValue(responseResult);
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<ResponseResult> call, C39533e0<ResponseResult> response) {
            if (response.m160417g()) {
                this.f142008a.setValue(response.m160413a());
                return;
            }
            ResponseResult responseResult = new ResponseResult();
            responseResult.setMsg("网络异常");
            this.f142008a.setValue(responseResult);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: pj.b$d */
    public class d extends AbstractC33340c<ResponseResult> {
        public d() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public ResponseResult mo879a(ResponseBody responseBody) throws IOException {
            ResponseResult responseResult = new ResponseResult();
            responseResult.setRawData(responseBody.string());
            return responseResult;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: pj.b$e */
    public class e implements InterfaceC39534f<ResponseResult<WXNoticeResult>> {

        /* renamed from: a */
        public final /* synthetic */ MutableLiveData f142011a;

        public e(final MutableLiveData val$data) {
            this.f142011a = val$data;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<ResponseResult<WXNoticeResult>> call, Throwable t11) {
            String strM168537a = C41628a.m168537a(t11);
            ResponseResult responseResult = new ResponseResult();
            responseResult.setMsg(strM168537a);
            this.f142011a.setValue(responseResult);
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<ResponseResult<WXNoticeResult>> call, C39533e0<ResponseResult<WXNoticeResult>> response) {
            if (response.m160417g()) {
                ResponseResult<WXNoticeResult> responseResultM160413a = response.m160413a();
                if (responseResultM160413a == null) {
                    responseResultM160413a = new ResponseResult<>();
                    responseResultM160413a.setResult(0);
                }
                this.f142011a.setValue(responseResultM160413a);
                return;
            }
            ResponseResult responseResult = new ResponseResult();
            responseResult.setMsg("网络异常");
            this.f142011a.setValue(responseResult);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: pj.b$f */
    public class f implements InterfaceC39534f<ResponseResult<WXNoticeResult>> {

        /* renamed from: a */
        public final /* synthetic */ MutableLiveData f142013a;

        public f(final MutableLiveData val$data) {
            this.f142013a = val$data;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<ResponseResult<WXNoticeResult>> call, Throwable t11) {
            String strM168537a = C41628a.m168537a(t11);
            ResponseResult responseResult = new ResponseResult();
            responseResult.setMsg(strM168537a);
            this.f142013a.setValue(responseResult);
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<ResponseResult<WXNoticeResult>> call, C39533e0<ResponseResult<WXNoticeResult>> response) {
            if (response.m160417g()) {
                ResponseResult<WXNoticeResult> responseResultM160413a = response.m160413a();
                if (responseResultM160413a == null) {
                    responseResultM160413a = new ResponseResult<>();
                    responseResultM160413a.setResult(0);
                }
                this.f142013a.setValue(responseResultM160413a);
                return;
            }
            ResponseResult responseResult = new ResponseResult();
            responseResult.setMsg("网络异常");
            this.f142013a.setValue(responseResult);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: pj.b$g */
    public class g implements InterfaceC39534f<SetPwdResult> {

        /* renamed from: a */
        public final /* synthetic */ MutableLiveData f142015a;

        public g(final MutableLiveData val$data) {
            this.f142015a = val$data;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<SetPwdResult> call, Throwable t11) {
            String strM168537a = C41628a.m168537a(t11);
            SetPwdResult setPwdResult = new SetPwdResult();
            setPwdResult.setErrorMsg(strM168537a);
            this.f142015a.setValue(setPwdResult);
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<SetPwdResult> call, C39533e0<SetPwdResult> response) {
            if (response.m160417g()) {
                SetPwdResult setPwdResultM160413a = response.m160413a();
                if (setPwdResultM160413a == null) {
                    setPwdResultM160413a = new SetPwdResult();
                }
                this.f142015a.setValue(setPwdResultM160413a);
                return;
            }
            SetPwdResult setPwdResult = new SetPwdResult();
            setPwdResult.setErrorMsg("网络异常");
            this.f142015a.setValue(setPwdResult);
        }
    }

    /* renamed from: b */
    public String m159028b(String account, String newPwd, String oldPwd, String deviceUniqueCode, String fid) throws UnsupportedEncodingException {
        String strM106886C = C26119y.m106886C("edm48g02w", newPwd);
        String strM106886C2 = C26119y.m106886C("edm48g02w", oldPwd);
        try {
            deviceUniqueCode = URLEncoder.encode(deviceUniqueCode, "UTF-8");
        } catch (UnsupportedEncodingException e11) {
            e11.printStackTrace();
        }
        String str = String.format(InterfaceC38997a.f142004e, account, strM106886C2, strM106886C, deviceUniqueCode);
        if (C26117w.m106865q(fid)) {
            return str;
        }
        return str + "&schoolid=" + fid;
    }

    /* renamed from: c */
    public LiveData<ResponseResult<WXNoticeResult>> m159029c(String puid) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        ((InterfaceC38997a) C32535s.m132432d(InterfaceC38997a.f142000a, true).m160426g(InterfaceC38997a.class)).m159024b(puid).mo160392i(new e(mutableLiveData));
        return mutableLiveData;
    }

    /* renamed from: d */
    public LiveData<ResponseResult> m159030d(String puid) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        ((InterfaceC38997a) C32535s.m132430b().m135176k(new b()).m135168c("https://learn.chaoxing.com/").m160426g(InterfaceC38997a.class)).m159025c(puid).mo160392i(new a(mutableLiveData));
        return mutableLiveData;
    }

    /* renamed from: e */
    public LiveData<ResponseResult> m159031e(String puid, int status) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        ((InterfaceC38997a) C32535s.m132430b().m135176k(new d()).m135168c("https://learn.chaoxing.com/").m160426g(InterfaceC38997a.class)).m159026d(puid, status).mo160392i(new c(mutableLiveData));
        return mutableLiveData;
    }

    /* renamed from: f */
    public LiveData<SetPwdResult> m159032f(String account, String newPwd, String oldPwd, String deviceUniqueCode, String fid) throws UnsupportedEncodingException {
        MutableLiveData mutableLiveData = new MutableLiveData();
        ((InterfaceC38997a) C32535s.m132431c("https://passport2-api.chaoxing.com/").m160426g(InterfaceC38997a.class)).setPassword(m159028b(account, newPwd, oldPwd, deviceUniqueCode, fid)).mo160392i(new g(mutableLiveData));
        return mutableLiveData;
    }

    /* renamed from: g */
    public LiveData<ResponseResult<WXNoticeResult>> m159033g(String puid, int state) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        ((InterfaceC38997a) C32535s.m132432d(InterfaceC38997a.f142000a, true).m160426g(InterfaceC38997a.class)).m159023a(puid, state).mo160392i(new f(mutableLiveData));
        return mutableLiveData;
    }

    /* renamed from: a */
    public final GrayApkInfoResponse m159027a(Throwable t11) {
        String strM168537a = C41628a.m168537a(t11);
        GrayApkInfoResponse grayApkInfoResponse = new GrayApkInfoResponse();
        grayApkInfoResponse.setErrorMsg(strM168537a);
        return grayApkInfoResponse;
    }
}
