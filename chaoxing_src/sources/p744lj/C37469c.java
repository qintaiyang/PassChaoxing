package p744lj;

import android.content.Context;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.chaoxing.library.exception.MessageException;
import com.chaoxing.mobile.group.UserProfile;
import com.chaoxing.mobile.login.C16759g;
import com.chaoxing.mobile.login.InterfaceC16763k;
import com.chaoxing.mobile.login.personalInfo.PhoneEditResult;
import com.chaoxing.mobile.login.personalInfo.ReponseResult;
import com.chaoxing.mobile.login.personalInfo.UnitAccountData;
import com.chaoxing.mobile.main.branch.model.Integral;
import com.chaoxing.mobile.main.branch.model.ResponseResult;
import com.chaoxing.mobile.util.C22784o;
import com.fanzhou.p294to.TMsg;
import com.fanzhou.util.C26104j;
import de.C32518b;
import de.C32535s;
import ge.AbstractC33340c;
import ge.InterfaceC33338a;
import java.io.File;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.Map;
import okhttp3.MultipartBody;
import okhttp3.ResponseBody;
import p1119yd.C41628a;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;
import retrofit2.InterfaceC39534f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: lj.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C37469c {

    /* renamed from: a */
    public static String f138324a = "uWwjeEKsri";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: lj.c$a */
    public class a implements InterfaceC39534f<String> {

        /* renamed from: a */
        public final /* synthetic */ MutableLiveData f138325a;

        public a(final MutableLiveData val$uploadLiveData) {
            this.f138325a = val$uploadLiveData;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<String> call, Throwable t11) {
            this.f138325a.postValue("");
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<String> call, C39533e0<String> response) {
            String strM160413a = "";
            try {
                if (response.m160417g()) {
                    strM160413a = response.m160413a();
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            this.f138325a.postValue(strM160413a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: lj.c$b */
    public class b implements InterfaceC39534f<ResponseResult<Integral>> {

        /* renamed from: a */
        public final /* synthetic */ MutableLiveData f138327a;

        public b(final MutableLiveData val$data) {
            this.f138327a = val$data;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<ResponseResult<Integral>> call, Throwable t11) {
            this.f138327a.setValue(C37469c.this.m153969e(t11));
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<ResponseResult<Integral>> call, C39533e0<ResponseResult<Integral>> response) {
            if (response.m160417g()) {
                ResponseResult<Integral> responseResultM160413a = response.m160413a();
                if (responseResultM160413a == null) {
                    responseResultM160413a = new ResponseResult<>();
                }
                this.f138327a.setValue(responseResultM160413a);
                return;
            }
            ResponseResult responseResult = new ResponseResult();
            responseResult.setResult(0);
            responseResult.setErrorMsg("网络异常");
            this.f138327a.setValue(responseResult);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: lj.c$c */
    public class c implements InterfaceC39534f<TMsg<UserProfile>> {

        /* renamed from: a */
        public final /* synthetic */ MutableLiveData f138329a;

        public c(final MutableLiveData val$data) {
            this.f138329a = val$data;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<TMsg<UserProfile>> call, Throwable t11) {
            String strM168537a = C41628a.m168537a(t11);
            TMsg tMsg = new TMsg();
            tMsg.setResult(0);
            tMsg.setErrorMsg(strM168537a);
            this.f138329a.setValue(tMsg);
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<TMsg<UserProfile>> call, C39533e0<TMsg<UserProfile>> response) {
            if (response.m160417g()) {
                TMsg<UserProfile> tMsgM160413a = response.m160413a();
                if (tMsgM160413a == null) {
                    tMsgM160413a = new TMsg<>();
                    tMsgM160413a.setResult(0);
                }
                this.f138329a.setValue(tMsgM160413a);
                return;
            }
            TMsg tMsg = new TMsg();
            tMsg.setResult(0);
            tMsg.setErrorMsg("网络异常");
            this.f138329a.setValue(tMsg);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: lj.c$d */
    public class d implements InterfaceC39534f<ResponseResult<UnitAccountData>> {

        /* renamed from: a */
        public final /* synthetic */ MutableLiveData f138331a;

        public d(final MutableLiveData val$data) {
            this.f138331a = val$data;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<ResponseResult<UnitAccountData>> call, Throwable t11) {
            this.f138331a.setValue(C37469c.this.m153969e(t11));
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<ResponseResult<UnitAccountData>> call, C39533e0<ResponseResult<UnitAccountData>> response) {
            if (response.m160417g()) {
                ResponseResult<UnitAccountData> responseResultM160413a = response.m160413a();
                if (responseResultM160413a == null) {
                    responseResultM160413a = new ResponseResult<>();
                    responseResultM160413a.setResult(0);
                }
                this.f138331a.setValue(responseResultM160413a);
                return;
            }
            ResponseResult responseResult = new ResponseResult();
            responseResult.setResult(0);
            responseResult.setErrorMsg("网络异常");
            this.f138331a.setValue(responseResult);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: lj.c$e */
    public class e implements InterfaceC39534f<ResponseResult> {

        /* renamed from: a */
        public final /* synthetic */ MutableLiveData f138333a;

        public e(final MutableLiveData val$data) {
            this.f138333a = val$data;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<ResponseResult> call, Throwable t11) {
            this.f138333a.setValue(C37469c.this.m153969e(t11));
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<ResponseResult> call, C39533e0<ResponseResult> response) {
            if (!response.m160417g()) {
                this.f138333a.setValue(C37469c.this.m153969e(new MessageException("网络异常")));
                return;
            }
            ResponseResult responseResultM160413a = response.m160413a();
            if (responseResultM160413a == null) {
                responseResultM160413a = new ResponseResult();
                responseResultM160413a.setResult(0);
            }
            this.f138333a.setValue(responseResultM160413a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: lj.c$f */
    public class f extends AbstractC33340c<ResponseResult> {
        public f() {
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
    /* renamed from: lj.c$g */
    public class g implements InterfaceC39534f<ResponseResult> {

        /* renamed from: a */
        public final /* synthetic */ MutableLiveData f138336a;

        public g(final MutableLiveData val$data) {
            this.f138336a = val$data;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<ResponseResult> call, Throwable t11) {
            this.f138336a.setValue(C37469c.this.m153969e(t11));
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<ResponseResult> call, C39533e0<ResponseResult> response) {
            if (!response.m160417g()) {
                this.f138336a.setValue(C37469c.this.m153969e(new MessageException("网络异常")));
                return;
            }
            ResponseResult responseResultM160413a = response.m160413a();
            if (responseResultM160413a == null) {
                responseResultM160413a = new ResponseResult();
                responseResultM160413a.setResult(0);
            }
            this.f138336a.setValue(responseResultM160413a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: lj.c$h */
    public class h implements InterfaceC39534f<PhoneEditResult> {

        /* renamed from: a */
        public final /* synthetic */ MutableLiveData f138338a;

        public h(final MutableLiveData val$data) {
            this.f138338a = val$data;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<PhoneEditResult> call, Throwable t11) {
            String strM168537a = C41628a.m168537a(t11);
            PhoneEditResult phoneEditResult = new PhoneEditResult();
            phoneEditResult.setResult(0);
            phoneEditResult.setErrorMsg(strM168537a);
            this.f138338a.setValue(phoneEditResult);
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<PhoneEditResult> call, C39533e0<PhoneEditResult> response) {
            if (response.m160417g()) {
                PhoneEditResult phoneEditResultM160413a = response.m160413a();
                if (phoneEditResultM160413a == null) {
                    phoneEditResultM160413a = new PhoneEditResult();
                    phoneEditResultM160413a.setResult(0);
                }
                this.f138338a.setValue(phoneEditResultM160413a);
                return;
            }
            PhoneEditResult phoneEditResult = new PhoneEditResult();
            phoneEditResult.setResult(0);
            phoneEditResult.setErrorMsg("网络异常");
            this.f138338a.setValue(phoneEditResult);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: lj.c$i */
    public class i implements InterfaceC39534f<ReponseResult> {

        /* renamed from: a */
        public final /* synthetic */ MutableLiveData f138340a;

        public i(final MutableLiveData val$data) {
            this.f138340a = val$data;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<ReponseResult> call, Throwable t11) {
            String strM168537a = C41628a.m168537a(t11);
            ReponseResult reponseResult = new ReponseResult();
            reponseResult.setResult(0);
            reponseResult.setErrorMsg(strM168537a);
            this.f138340a.setValue(reponseResult);
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<ReponseResult> call, C39533e0<ReponseResult> response) {
            if (response.m160417g()) {
                ReponseResult reponseResultM160413a = response.m160413a();
                if (reponseResultM160413a == null) {
                    reponseResultM160413a = new ReponseResult();
                    reponseResultM160413a.setResult(0);
                }
                this.f138340a.setValue(reponseResultM160413a);
                return;
            }
            ReponseResult reponseResult = new ReponseResult();
            reponseResult.setResult(0);
            reponseResult.setErrorMsg("网络异常");
            this.f138340a.setValue(reponseResult);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: lj.c$j */
    public class j implements InterfaceC39534f<TMsg<String>> {

        /* renamed from: a */
        public final /* synthetic */ MutableLiveData f138342a;

        public j(final MutableLiveData val$data) {
            this.f138342a = val$data;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<TMsg<String>> call, Throwable t11) {
            String strM168537a = C41628a.m168537a(t11);
            TMsg tMsg = new TMsg();
            tMsg.setResult(0);
            tMsg.setErrorMsg(strM168537a);
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<TMsg<String>> call, C39533e0<TMsg<String>> response) {
            if (response.m160417g()) {
                TMsg<String> tMsgM160413a = response.m160413a();
                if (tMsgM160413a == null) {
                    tMsgM160413a = new TMsg<>();
                    tMsgM160413a.setResult(0);
                }
                this.f138342a.setValue(tMsgM160413a);
                return;
            }
            TMsg tMsg = new TMsg();
            tMsg.setResult(0);
            tMsg.setErrorMsg("网络异常");
            this.f138342a.setValue(tMsg);
        }
    }

    /* renamed from: b */
    public LiveData<ReponseResult> m153966b(Context context, String url) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        ((InterfaceC37468b) C32535s.m132431c("https://passport2-api.chaoxing.com/").m160426g(InterfaceC37468b.class)).m153961k(url).mo160392i(new i(mutableLiveData));
        return mutableLiveData;
    }

    /* renamed from: c */
    public LiveData<C32518b<ResponseResult>> m153967c(String puid, String fid, String accoutName) throws NoSuchAlgorithmException {
        return ((InterfaceC37468b) C32535s.m132434f("https://passport2.chaoxing.com/").m160426g(InterfaceC37468b.class)).m153958h(fid, accoutName, C26104j.m106659e(puid + fid + accoutName + f138324a));
    }

    /* renamed from: d */
    public LiveData<C32518b<String>> m153968d(String puid) throws NoSuchAlgorithmException {
        return ((InterfaceC37468b) C32535s.m132434f("https://passport2.chaoxing.com/").m160426g(InterfaceC37468b.class)).m153960j(C26104j.m106658d(puid + f138324a));
    }

    /* renamed from: f */
    public LiveData<ResponseResult> m153970f() {
        MutableLiveData mutableLiveData = new MutableLiveData();
        ((InterfaceC37468b) C32535s.m132430b().m135176k(new f()).m135168c("https://mooc1-api.chaoxing.com/").m160426g(InterfaceC37468b.class)).m153964n().mo160392i(new e(mutableLiveData));
        return mutableLiveData;
    }

    /* renamed from: g */
    public LiveData<ResponseResult<Integral>> m153971g() {
        MutableLiveData mutableLiveData = new MutableLiveData();
        ((InterfaceC37468b) C32535s.m132432d("https://rec.chaoxing.com/", true).m160426g(InterfaceC37468b.class)).m153951a().mo160392i(new b(mutableLiveData));
        return mutableLiveData;
    }

    /* renamed from: h */
    public LiveData<ResponseResult<UnitAccountData>> m153972h(String puid) throws NoSuchAlgorithmException {
        String strM106658d = C26104j.m106658d(puid + f138324a);
        MutableLiveData mutableLiveData = new MutableLiveData();
        ((InterfaceC37468b) C32535s.m132431c("https://passport2.chaoxing.com/").m160426g(InterfaceC37468b.class)).m153963m(puid, strM106658d, 1, 1).mo160392i(new d(mutableLiveData));
        return mutableLiveData;
    }

    /* renamed from: i */
    public LiveData<TMsg<UserProfile>> m153973i(String myPuid, String puid, String uid) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        ((InterfaceC37468b) C32535s.m132432d("https://useryd.chaoxing.com/", true).m160426g(InterfaceC37468b.class)).m153954d(myPuid, puid, uid).mo160392i(new c(mutableLiveData));
        return mutableLiveData;
    }

    /* renamed from: j */
    public LiveData<C32518b<ResponseResult>> m153974j(String id2, String puid) throws NoSuchAlgorithmException {
        return ((InterfaceC37468b) C32535s.m132434f("https://passport2.chaoxing.com/").m160426g(InterfaceC37468b.class)).m153955e(id2, C26104j.m106658d(puid + id2 + f138324a));
    }

    /* renamed from: k */
    public LiveData<C32518b<ResponseResult>> m153975k(long id2) {
        return ((InterfaceC37468b) C32535s.m132434f("https://passport2.chaoxing.com/").m160426g(InterfaceC37468b.class)).m153953c(id2);
    }

    /* renamed from: l */
    public LiveData<TMsg<String>> m153976l(String uid, String filePath, InterfaceC16763k listener) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        File file = new File(filePath);
        C16759g c16759g = new C16759g(filePath);
        c16759g.m64958a(listener);
        ((InterfaceC37468b) C32535s.m132432d("https://learn.chaoxing.com/", true).m160426g(InterfaceC37468b.class)).m153952b(new MultipartBody.Builder().setType(MultipartBody.FORM).addFormDataPart("file", file.getName(), c16759g).addFormDataPart("uid", uid).build()).mo160392i(new j(mutableLiveData));
        return mutableLiveData;
    }

    /* renamed from: m */
    public LiveData<PhoneEditResult> m153977m(Context context, String countrycode, String phone, String rcode) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        ((InterfaceC37468b) C32535s.m132431c("https://passport2-api.chaoxing.com/").m160426g(InterfaceC37468b.class)).m153956f(countrycode, phone, rcode).mo160392i(new h(mutableLiveData));
        return mutableLiveData;
    }

    /* renamed from: n */
    public LiveData<ResponseResult> m153978n(Map<String, String> map) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        ((InterfaceC37468b) C32535s.m132432d("https://learn.chaoxing.com/", true).m160426g(InterfaceC37468b.class)).m153957g(map).mo160392i(new g(mutableLiveData));
        return mutableLiveData;
    }

    /* renamed from: o */
    public LiveData<String> m153979o(String url, File file) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        if (file == null || !file.exists() || !file.isFile()) {
            mutableLiveData.postValue("");
            return mutableLiveData;
        }
        try {
            String strM91410j = C22784o.m91410j(file.getAbsolutePath());
            HashMap map = new HashMap();
            map.put("imageData", strM91410j);
            ((InterfaceC37468b) C32535s.m132429a().m135177l(2147483647L).m135180o(2147483647L).m135168c(InterfaceC33338a.f127875a).m160426g(InterfaceC37468b.class)).m153962l(url, map).mo160392i(new a(mutableLiveData));
            return mutableLiveData;
        } catch (Exception e11) {
            e11.printStackTrace();
            return mutableLiveData;
        }
    }

    /* renamed from: e */
    public final ResponseResult m153969e(Throwable t11) {
        String strM168537a = C41628a.m168537a(t11);
        ResponseResult responseResult = new ResponseResult();
        responseResult.setResult(0);
        responseResult.setErrorMsg(strM168537a);
        return responseResult;
    }
}
