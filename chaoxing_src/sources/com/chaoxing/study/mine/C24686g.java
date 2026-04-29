package com.chaoxing.study.mine;

import ae.C0133a;
import android.content.Context;
import android.database.sqlite.SQLiteException;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import com.chaoxing.android.file.UriFile;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.library.network.ApiDataEmptyException;
import com.chaoxing.library.network.ApiException;
import com.chaoxing.library.network.ServerException;
import com.chaoxing.library.network.Status;
import com.chaoxing.mobile.clouddisk.upload.C10818m;
import com.chaoxing.mobile.group.DynamicDataInfo;
import com.chaoxing.mobile.group.UserProfile;
import com.chaoxing.mobile.login.model.AttentionState;
import com.chaoxing.mobile.login.model.UserUnitClass;
import com.chaoxing.mobile.login.personalInfo.UnitAccountData;
import com.chaoxing.mobile.main.branch.model.ResponseResult;
import com.chaoxing.mobile.main.branch.model.UserUnit;
import com.chaoxing.mobile.note.bean.TDataDynamicList;
import com.chaoxing.mobile.resource.flower.UserFlower;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.model.Account;
import com.chaoxing.study.common.httpclient.ResponseData2;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.bean.ResponseCareUserBean;
import com.chaoxing.study.contacts.bean.TContactDataList;
import com.fanzhou.loader.DataParser;
import com.fanzhou.loader.Result;
import com.fanzhou.p294to.TData;
import com.fanzhou.p294to.TDataList;
import com.fanzhou.p294to.TMsg;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32518b;
import de.C32535s;
import ge.AbstractC33340c;
import ge.C33346i;
import ie.C33960f;
import ie.C33964j;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import l30.C37317b;
import ls.InterfaceC37554b;
import okhttp3.HttpUrl;
import okhttp3.MultipartBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.apache.http.entity.mime.content.ByteArrayBody;
import org.apache.http.entity.mime.content.ContentBody;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p047bk.C2986a;
import p1119yd.C41628a;
import p678j9.C35095f;
import p678j9.C35096g;
import p678j9.C35109t;
import p693js.C35189c;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;
import t80.InterfaceC40256t;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.study.mine.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C24686g {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.mine.g$a */
    public class a extends AbstractC33340c<UserStatistic> {
        public a() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public UserStatistic mo879a(ResponseBody responseBody) throws IOException {
            JSONArray jSONArrayOptJSONArray;
            UserStatistic userStatistic = new UserStatistic();
            String strString = responseBody.string();
            if (C33960f.m137127c(strString)) {
                throw new ApiDataEmptyException();
            }
            try {
                JSONObject jSONObjectOptJSONObject = new JSONObject(strString).optJSONObject("msg");
                return (jSONObjectOptJSONObject == null || (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("list")) == null || jSONArrayOptJSONArray.length() <= 0) ? userStatistic : (UserStatistic) C0133a.m637b(jSONArrayOptJSONArray.getJSONObject(0).toString(), UserStatistic.class);
            } catch (Exception e11) {
                e11.printStackTrace();
                throw new ApiException(C41628a.m168537a(e11));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.mine.g$b */
    public class b extends AbstractC33340c<Result<String>> {
        public b() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Result<String> mo879a(ResponseBody responseBody) throws IOException {
            Result<String> result = new Result<>();
            String strString = responseBody.string();
            if (strString == null) {
                result.setResult(0);
                result.setMessage(C41628a.m168537a(new ApiDataEmptyException()));
                return result;
            }
            try {
                JSONObject jSONObject = new JSONObject(strString);
                boolean zOptBoolean = jSONObject.optBoolean("status");
                result.setResult(zOptBoolean ? 1 : 0);
                if (!zOptBoolean) {
                    result.setMessage(jSONObject.optString("msg"));
                    return result;
                }
                String strOptString = jSONObject.optString("url");
                if (!C33960f.m137127c(strOptString)) {
                    result.setData(strOptString);
                    return result;
                }
                result.setResult(0);
                result.setMessage(C41628a.m168537a(new ApiDataEmptyException()));
                return result;
            } catch (JSONException e11) {
                e11.printStackTrace();
                return result;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.mine.g$c */
    public class c implements InterfaceC40499d<String> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f93949a;

        public c(final MediatorLiveData val$remarkLiveData) {
            this.f93949a = val$remarkLiveData;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(String remark) {
            this.f93949a.postValue(remark);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.mine.g$d */
    public class d implements InterfaceC40498c<String> {

        /* renamed from: a */
        public final /* synthetic */ Context f93951a;

        /* renamed from: b */
        public final /* synthetic */ String f93952b;

        public d(final Context val$appContext, final String val$puid) {
            this.f93951a = val$appContext;
            this.f93952b = val$puid;
        }

        /* renamed from: a */
        public String m101051a() throws SQLiteException {
            NBSRunnableInstrumentation.preRunMethod(this);
            String strM139883Z = C35189c.m139842N(this.f93951a).m139883Z(this.f93952b);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return strM139883Z;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ String doInBackground() throws SQLiteException {
            NBSRunnableInstrumentation.preRunMethod(this);
            String strM101051a = m101051a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return strM101051a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.mine.g$e */
    public class e extends AbstractC33340c<Result<String>> {

        /* renamed from: a */
        public final /* synthetic */ Result f93954a;

        public e(final Result val$result) {
            this.f93954a = val$result;
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Result<String> mo879a(ResponseBody responseBody) throws IOException {
            try {
                this.f93954a.setRawData(responseBody.string());
                DataParser.parseMsgObject(this.f93954a, String.class);
            } catch (Exception e11) {
                e11.printStackTrace();
                this.f93954a.setResult(0);
                this.f93954a.setMessage(C41628a.m168537a(e11));
            }
            return this.f93954a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.mine.g$f */
    public class f implements InterfaceC40498c<Void> {

        /* renamed from: a */
        public final /* synthetic */ HttpUrl f93956a;

        /* renamed from: b */
        public final /* synthetic */ MultipartBody f93957b;

        /* renamed from: c */
        public final /* synthetic */ MutableLiveData f93958c;

        public f(final HttpUrl val$url, final MultipartBody val$postBody, final MutableLiveData val$uploadLiveData) {
            this.f93956a = val$url;
            this.f93957b = val$postBody;
            this.f93958c = val$uploadLiveData;
        }

        /* renamed from: a */
        public Void m101053a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Result result = new Result();
            try {
                Response responseExecute = C35095f.m139232n(this.f93956a).m139280q(this.f93957b).m139277n().execute();
                if (responseExecute.isSuccessful()) {
                    JSONObject jSONObject = new JSONObject(responseExecute.body().string());
                    boolean zOptBoolean = jSONObject.optBoolean("status");
                    String strOptString = jSONObject.optString("msg");
                    String strOptString2 = jSONObject.optString("url");
                    result.setResult(zOptBoolean ? 1 : 0);
                    result.setMessage(strOptString);
                    result.setData(strOptString2);
                } else {
                    result.setResult(0);
                    result.setMessage(C41628a.m168537a(new ServerException(responseExecute.code())));
                }
            } catch (Exception e11) {
                e11.printStackTrace();
                result.setResult(0);
                result.setMessage(C41628a.m168537a(e11));
            }
            this.f93958c.postValue(result);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Void doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM101053a = m101053a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM101053a;
        }
    }

    /* renamed from: a */
    public LiveData<C32518b<TMsg<String>>> m101025a(String puid, String puids, int status) {
        return ((InterfaceC24679a) C32535s.m132434f(C2986a.f3178d).m160426g(InterfaceC24679a.class)).m101006a(puid, puids, status);
    }

    /* renamed from: b */
    public LiveData<C32518b<TData<String>>> m101026b(String myTuid, String fTuid, int type) {
        return ((InterfaceC37554b) C32535s.m132434f("https://im.chaoxing.com/").m160426g(InterfaceC37554b.class)).m154426f(myTuid, fTuid, type);
    }

    /* renamed from: c */
    public LiveData<C32518b<TData<ResponseCareUserBean>>> m101027c(String myTuid, String fTuid) {
        return ((InterfaceC37554b) C32535s.m132434f("https://im.chaoxing.com/").m160426g(InterfaceC37554b.class)).m154422b(myTuid, fTuid);
    }

    /* renamed from: e */
    public LiveData<C32518b<TContactDataList<ContactPersonInfo>>> m101029e(String puid, String uid, int isFollower, int topSign, int page, int pageSize) {
        return ((InterfaceC24679a) C32535s.m132434f("https://learn.chaoxing.com/").m160426g(InterfaceC24679a.class)).m101011f(puid, uid, isFollower, topSign, page, pageSize);
    }

    /* renamed from: f */
    public LiveData<C32518b<ResponseResult<AttentionState>>> m101030f(String followedPuid, String followedUid) {
        return ((InterfaceC24679a) C32535s.m132434f("https://learn.chaoxing.com/").m160426g(InterfaceC24679a.class)).m101020o(followedPuid, followedUid);
    }

    /* renamed from: g */
    public LiveData<C32518b<CourseUserRoles>> m101031g(String puid, String puid2) throws NoSuchAlgorithmException {
        return ((InterfaceC24679a) C32535s.m132431c("https://uc1-ans.chaoxing.com/").m160426g(InterfaceC24679a.class)).m101009d(puid, puid2, C33964j.m137169c(puid + puid2 + "mic^ruso&ke@y" + new SimpleDateFormat(C37317b.f137893b).format(new Date())));
    }

    /* renamed from: h */
    public LiveData<C32518b<ResponseResult<UnitAccountData>>> m101032h(String puid) throws NoSuchAlgorithmException {
        return ((InterfaceC24679a) C32535s.m132434f("https://passport2.chaoxing.com/").m160426g(InterfaceC24679a.class)).m101007b(puid, C33964j.m137169c(puid + "uWwjeEKsri"), 1, 1);
    }

    /* renamed from: i */
    public LiveData<C32518b<Result<String>>> m101033i(String puid) {
        return ((InterfaceC24679a) C32535s.m132429a().m135176k(new b()).m135168c("https://photo.chaoxing.com/").m160426g(InterfaceC24679a.class)).m101014i(puid, C33964j.m137169c(puid + "uWwjeEKsriwwewdf"));
    }

    /* renamed from: j */
    public LiveData<C32518b<TDataList<UserFlower>>> m101034j(String puid, String puids) {
        return ((InterfaceC24679a) C32535s.m132434f("https://floweryd.chaoxing.com/").m160426g(InterfaceC24679a.class)).m101018m(puid, puids);
    }

    /* renamed from: k */
    public LiveData<C32518b<TDataDynamicList<DynamicDataInfo>>> m101035k(String puid, String puids, int type, int order, int maxW, long indexUpdateTime, int indexId, int pageSize) {
        String str;
        InterfaceC24679a interfaceC24679a = (InterfaceC24679a) C32535s.m132434f(C2986a.f3178d).m160426g(InterfaceC24679a.class);
        String str2 = "";
        if (indexUpdateTime > 0) {
            str = indexUpdateTime + "";
        } else {
            str = "";
        }
        if (indexId > 0) {
            str2 = indexId + "";
        }
        return interfaceC24679a.m101015j(puid, puids, type, order, maxW, str, str2, pageSize);
    }

    /* renamed from: l */
    public LiveData<C32518b<TMsg<UserProfile>>> m101036l(String myPuid, String puid, String uid) {
        return ((InterfaceC24679a) C32535s.m132434f("https://useryd.chaoxing.com/").m160426g(InterfaceC24679a.class)).m101008c(myPuid, puid, uid);
    }

    /* renamed from: m */
    public LiveData<C32518b<ResponseResult<List<UserUnitClass>>>> m101037m(@InterfaceC40256t("userid") String puid) {
        return ((InterfaceC24679a) C32535s.m132431c("https://uc1-ans.chaoxing.com/").m160426g(InterfaceC24679a.class)).m101016k(puid);
    }

    /* renamed from: n */
    public LiveData<C32518b<ResponseResult<UserUnit>>> m101038n(String myPuid, String puid) {
        return ((InterfaceC24679a) C32535s.m132434f("https://useryd.chaoxing.com/").m160426g(InterfaceC24679a.class)).m101021p(myPuid, puid);
    }

    /* renamed from: p */
    public LiveData<C32518b<TData<StatisticCount>>> m101040p(String puid, String otherPuid) {
        return ((InterfaceC24679a) C32535s.m132434f("https://statisticyd.chaoxing.com/").m160426g(InterfaceC24679a.class)).m101010e(puid, otherPuid);
    }

    /* renamed from: q */
    public LiveData<String> m101041q(Context context, String puid) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        C40496a.m164887c().mo31222a(new d(context.getApplicationContext(), puid)).mo31205b(new c(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: r */
    public LiveData<C32518b<ResponseResult<String>>> m101042r(String puid, String fpuid, int signBan) {
        return ((InterfaceC24679a) C32535s.m132434f("https://useryd.chaoxing.com/").m160426g(InterfaceC24679a.class)).m101017l(puid, fpuid, signBan);
    }

    /* renamed from: u */
    public LiveData<C35109t<ResponseData2<String>>> m101045u(String puid, String param) {
        return ((InterfaceC24679a) C35095f.m139223e("https://useryd.chaoxing.com/").m140461n(C32535s.a.f125887b).m140462o(InterfaceC24679a.class)).m101019n(puid, param);
    }

    /* renamed from: v */
    public LiveData<C32518b<Result<String>>> m101046v(String url, UriFile uriFile) {
        Result result = new Result();
        C10818m c10818m = null;
        try {
            c10818m = new C10818m(uriFile, null);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        if (c10818m != null) {
            return ((InterfaceC24679a) new C33346i().m135176k(new e(result)).m135177l(2147483647L).m135180o(2147483647L).m135169d(C32535s.a.f125886a, C2986a.f3175a).m160426g(InterfaceC24679a.class)).m101022q(url, new MultipartBody.Builder().setType(MultipartBody.FORM).addFormDataPart("file", uriFile.getName(), c10818m).addFormDataPart("uid", AccountManager.m97946E().m97969F().getUid()).build());
        }
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        result.setMessage("上传失败");
        mediatorLiveData.postValue(new C32518b(Status.ERROR, 200, result, new Exception("上传失败")));
        return mediatorLiveData;
    }

    /* renamed from: w */
    public LiveData<Result<String>> m101047w(Context context, UriFile uriFile) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        Account accountM97969F = AccountManager.m97946E().m97969F();
        String puid = accountM97969F.getPuid();
        String email = accountM97969F.getEmail() != null ? accountM97969F.getEmail() : accountM97969F.getPhone() != null ? accountM97969F.getPhone() : "";
        C40496a.m164887c().mo31222a(new f(HttpUrl.parse("https://photo.chaoxing.com/banner/uploadApi.do").newBuilder().addQueryParameter("uid", puid).addQueryParameter("username", email).addQueryParameter("enccode", C33964j.m137169c(puid + email + "uWwjeEKsriwwewdf")).build(), new MultipartBody.Builder().setType(MultipartBody.FORM).addFormDataPart("mfile", uriFile.getName(), new C35096g(context, uriFile.getUri(), uriFile.getMimeType())).build(), mutableLiveData)).execute();
        return mutableLiveData;
    }

    /* renamed from: d */
    public final ContentBody m101028d(UriFile uriFile) throws IOException {
        try {
            FileInputStream fileInputStream = new FileInputStream(C8104e.m30969l().m30979m().getApplicationContext().getContentResolver().openFileDescriptor(uriFile.getUri(), "r").getFileDescriptor());
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[524288];
            while (true) {
                int i11 = fileInputStream.read(bArr);
                if (i11 != -1) {
                    byteArrayOutputStream.write(bArr, 0, i11);
                } else {
                    return new ByteArrayBody(byteArrayOutputStream.toByteArray(), uriFile.getName());
                }
            }
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: o */
    public LiveData<C32518b<UserStatistic>> m101039o(String puid) {
        return ((InterfaceC24679a) C32535s.m132430b().m135176k(new a()).m135168c("https://learn.chaoxing.com/").m160426g(InterfaceC24679a.class)).m101012g(puid);
    }

    /* renamed from: s */
    public String m101043s(Context context, String puid) {
        return C24680a0.m101023a(context, puid);
    }

    /* renamed from: t */
    public void m101044t(Context context, String puid, String homeBackground) {
        C24680a0.m101024b(context, puid, homeBackground);
    }
}
