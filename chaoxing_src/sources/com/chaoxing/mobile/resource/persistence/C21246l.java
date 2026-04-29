package com.chaoxing.mobile.resource.persistence;

import androidx.lifecycle.LiveData;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.bean.SubjectList;
import com.chaoxing.mobile.resource.bean.SubjectResponse;
import com.chaoxing.mobile.resource.bean.SubjectResponse2;
import com.fanzhou.util.C26117w;
import de.C32518b;
import de.C32535s;
import ge.AbstractC33340c;
import java.io.IOException;
import okhttp3.MultipartBody;
import okhttp3.ResponseBody;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;
import p745ll.InterfaceC37474b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.resource.persistence.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C21246l {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.persistence.l$a */
    public class a extends AbstractC33340c<SubjectResponse<Resource>> {
        public a() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public SubjectResponse<Resource> mo879a(ResponseBody responseBody) throws IOException {
            String strString = responseBody.string();
            SubjectResponse<Resource> subjectResponse = new SubjectResponse<>();
            subjectResponse.setRawData(strString);
            C21246l.this.m83914k(subjectResponse);
            return subjectResponse;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.persistence.l$b */
    public class b extends AbstractC33340c<SubjectResponse<Resource>> {
        public b() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public SubjectResponse<Resource> mo879a(ResponseBody responseBody) throws IOException {
            String strString = responseBody.string();
            SubjectResponse<Resource> subjectResponse = new SubjectResponse<>();
            subjectResponse.setRawData(strString);
            C21246l.this.m83914k(subjectResponse);
            return subjectResponse;
        }
    }

    /* renamed from: b */
    public LiveData<C32518b<SubjectList>> m83905b(String id2) {
        return ((InterfaceC37474b) C32535s.m132431c("https://mooc1-api.chaoxing.com/").m160426g(InterfaceC37474b.class)).m154029l(String.format(InterfaceC37474b.f138359d, id2));
    }

    /* renamed from: d */
    public LiveData<C32518b<SubjectResponse>> m83907d(MultipartBody params) {
        return ((InterfaceC37474b) C32535s.m132434f("https://yz4.chaoxing.com/").m160426g(InterfaceC37474b.class)).m154025h(params);
    }

    /* renamed from: f */
    public LiveData<C32518b<SubjectResponse>> m83909f(String subjectId, String nodeId) {
        return ((InterfaceC37474b) C32535s.m132431c("https://mooc1-api.chaoxing.com/").m160426g(InterfaceC37474b.class)).m154026i(subjectId, nodeId);
    }

    /* renamed from: g */
    public LiveData<C32518b<String>> m83910g(String uid, String key, String cataid) {
        return ((InterfaceC37474b) C32535s.m132434f("https://apps.chaoxing.com/").m160426g(InterfaceC37474b.class)).m154021d(uid, key, cataid);
    }

    /* renamed from: h */
    public LiveData<C32518b<SubjectResponse2>> m83911h(MultipartBody params) {
        return ((InterfaceC37474b) C32535s.m132431c("https://mooc1-api.chaoxing.com/").m160426g(InterfaceC37474b.class)).m154027j(params);
    }

    /* renamed from: i */
    public LiveData<C32518b<SubjectResponse2>> m83912i(MultipartBody params) {
        return ((InterfaceC37474b) C32535s.m132431c("https://mooc1-api.chaoxing.com/").m160426g(InterfaceC37474b.class)).m154020c(params);
    }

    /* renamed from: j */
    public LiveData<C32518b<String>> m83913j(MultipartBody params) {
        return ((InterfaceC37474b) C32535s.m132434f("https://mooc1-api.chaoxing.com/").m160426g(InterfaceC37474b.class)).m154019b(params);
    }

    /* renamed from: l */
    public LiveData<C32518b<SubjectResponse>> m83915l(MultipartBody params) {
        return ((InterfaceC37474b) C32535s.m132431c("https://mooc1-api.chaoxing.com/").m160426g(InterfaceC37474b.class)).m154024g(params);
    }

    /* renamed from: m */
    public LiveData<C32518b<String>> m83916m(MultipartBody params) {
        return ((InterfaceC37474b) C32535s.m132431c("https://mooc1-api.chaoxing.com/").m160426g(InterfaceC37474b.class)).m154018a(params);
    }

    /* renamed from: c */
    public LiveData<C32518b<SubjectResponse<Resource>>> m83906c(MultipartBody params) {
        return ((InterfaceC37474b) C32535s.m132430b().m135176k(new a()).m135168c("https://mooc1-api.chaoxing.com/").m160426g(InterfaceC37474b.class)).m154023f(params);
    }

    /* renamed from: e */
    public LiveData<C32518b<SubjectResponse<Resource>>> m83908e(MultipartBody params) {
        return ((InterfaceC37474b) C32535s.m132430b().m135176k(new b()).m135168c("https://mooc1-api.chaoxing.com/").m160426g(InterfaceC37474b.class)).m154022e(params);
    }

    /* renamed from: k */
    public final void m83914k(SubjectResponse<Resource> response) {
        String rawData = response.getRawData();
        if (C26117w.m106865q(rawData)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(rawData);
            int iOptInt = jSONObject.optInt("result");
            if (iOptInt == 1) {
                response.setResult(iOptInt);
                response.setData((Resource) C41243d.m166798a().m107935r(rawData, Resource.class));
            } else {
                response.setResult(iOptInt);
                response.setErrorMsg(jSONObject.optString("errorMsg"));
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }
}
