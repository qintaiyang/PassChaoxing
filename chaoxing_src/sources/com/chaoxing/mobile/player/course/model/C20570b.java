package com.chaoxing.mobile.player.course.model;

import ae.C0133a;
import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import ax.C2815a;
import com.alibaba.android.arouter.utils.C3734b;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.note.InterfaceC17299a;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.player.course.p243db.CoursePlayRecordNew;
import com.chaoxing.mobile.player.p244db.PlayerDatabase;
import com.chaoxing.mobile.player.p244db.PlayerDatabaseNew;
import com.chaoxing.mobile.study.course.AbstractC22114a;
import com.chaoxing.mobile.study.course.C22117d;
import com.chaoxing.mobile.study.course.InterfaceC22118e;
import com.chaoxing.videoplayer.model.LanguageData;
import com.chaoxing.videoplayer.model.LanguageItem;
import com.fanzhou.loader.Result;
import com.fanzhou.p294to.TData;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32518b;
import de.C32535s;
import ge.AbstractC33340c;
import ge.C33346i;
import ie.C33960f;
import ie.C33964j;
import ie.C33969o;
import io.reactivex.AbstractC34882z;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import java.util.concurrent.Callable;
import okhttp3.ResponseBody;
import org.json.JSONException;
import org.json.JSONObject;
import p047bk.C2986a;
import p1063wv.C41243d;
import p1119yd.C41628a;
import p961t9.C40262a;
import p963tb.C40266a;
import p963tb.C40267b;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;
import retrofit2.InterfaceC39534f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.player.course.model.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C20570b {

    /* renamed from: a */
    public MutableLiveData<Result> f75644a = new MutableLiveData<>();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.player.course.model.b$a */
    public class a implements Callable<Boolean> {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Context val$context;
        final /* synthetic */ CoursePlayRecordNew val$record;

        @Override // java.util.concurrent.Callable
        public /* bridge */ /* synthetic */ Boolean call() throws Exception {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolCall = call();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolCall;
        }

        public a(final Context val$context, final CoursePlayRecordNew val$record) {
            this.val$context = val$context;
            this.val$record = val$record;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public Boolean call() throws Exception {
            NBSRunnableInstrumentation.preRunMethod(this);
            C20570b.this.m81431h(this.val$context).mo81717h().mo902d(this.val$record);
            Boolean bool = Boolean.TRUE;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return bool;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.player.course.model.b$b */
    public class b implements Callable<Boolean> {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Context val$context;
        final /* synthetic */ CoursePlayRecordNew val$record;

        @Override // java.util.concurrent.Callable
        public /* bridge */ /* synthetic */ Boolean call() throws Exception {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolCall = call();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolCall;
        }

        public b(final Context val$context, final CoursePlayRecordNew val$record) {
            this.val$context = val$context;
            this.val$record = val$record;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public Boolean call() throws Exception {
            NBSRunnableInstrumentation.preRunMethod(this);
            C20570b.this.m81431h(this.val$context).mo81717h().mo903e(this.val$record);
            Boolean bool = Boolean.TRUE;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return bool;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.model.b$c */
    public class c extends AbstractC33340c<LanguageData> {
        public c() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public LanguageData mo879a(ResponseBody responseBody) throws IOException {
            return C20570b.this.m81442s(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.model.b$d */
    public class d extends C2815a<List<LanguageItem>> {
        public d() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.model.b$e */
    public class e extends AbstractC33340c<Result<NextPlayerVideo>> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.player.course.model.b$e$a */
        public class a extends C2815a<DataModel<NextPlayerVideo>> {
            public a() {
            }
        }

        public e() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Result<NextPlayerVideo> mo879a(ResponseBody responseBody) throws IOException {
            Result<NextPlayerVideo> result = new Result<>();
            String strString = responseBody.string();
            C6335d.m22919d().m23008u().mo22905d("coursePlayer_next_video_", strString);
            if (C33960f.m137137m(strString)) {
                DataModel dataModel = (DataModel) C0133a.m638c(strString, new a().m2969g());
                result.setRawData(strString);
                if (dataModel != null) {
                    result.setResult(dataModel.getResult());
                    if (dataModel.getResult() == 1) {
                        result.setMessage(dataModel.getMsg());
                    } else {
                        result.setMessage(dataModel.getErrorMsg());
                    }
                    result.setData((NextPlayerVideo) dataModel.getData());
                }
            }
            return result;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.model.b$f */
    public class f extends AbstractC33340c<Result<NextPlayerVideo>> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.player.course.model.b$f$a */
        public class a extends C2815a<DataModel<NextPlayerVideo>> {
            public a() {
            }
        }

        public f() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Result<NextPlayerVideo> mo879a(ResponseBody responseBody) throws IOException {
            Result<NextPlayerVideo> result = new Result<>();
            String strString = responseBody.string();
            if (C33960f.m137137m(strString)) {
                C6335d.m22919d().m23008u().mo22905d("coursePlayer_note_mark_video_", strString);
                DataModel dataModel = (DataModel) C0133a.m638c(strString, new a().m2969g());
                result.setRawData(strString);
                if (dataModel != null) {
                    result.setResult(dataModel.getResult());
                    if (dataModel.getResult() == 1) {
                        result.setMessage(dataModel.getMsg());
                    } else {
                        result.setMessage(dataModel.getErrorMsg());
                    }
                    result.setData((NextPlayerVideo) dataModel.getData());
                }
            }
            return result;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.model.b$g */
    public class g implements InterfaceC39534f<Result> {

        /* renamed from: a */
        public final /* synthetic */ Context f75651a;

        /* renamed from: b */
        public final /* synthetic */ LifecycleOwner f75652b;

        /* renamed from: c */
        public final /* synthetic */ InterfaceC22118e f75653c;

        public g(final Context val$context, final LifecycleOwner val$owner, final InterfaceC22118e val$callback) {
            this.f75651a = val$context;
            this.f75652b = val$owner;
            this.f75653c = val$callback;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<Result> call, Throwable t11) {
            String strM137222a = C33969o.m137222a(this.f75651a.getApplicationContext(), t11);
            Result result = new Result();
            result.setStatus(0);
            result.setMessage(strM137222a);
            C20570b.this.f75644a.setValue(result);
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<Result> call, C39533e0<Result> response) throws NoSuchAlgorithmException {
            if (response.m160417g()) {
                Result resultM160413a = response.m160413a();
                if (resultM160413a == null) {
                    resultM160413a = new Result();
                }
                if (resultM160413a.getStatus() == 1) {
                    if (resultM160413a.getData() != null) {
                        String str = (String) resultM160413a.getData();
                        if (!C26117w.m106865q(str)) {
                            String strM81437n = C20570b.this.m81437n(this.f75651a, str);
                            if (!new File(strM81437n).exists()) {
                                C20570b.this.m81438o(this.f75651a, str, strM81437n, this.f75652b, this.f75653c);
                                return;
                            } else {
                                resultM160413a.setData(strM81437n);
                                C20570b.this.f75644a.setValue(resultM160413a);
                                return;
                            }
                        }
                        return;
                    }
                    return;
                }
                C20570b.this.f75644a.setValue(resultM160413a);
                return;
            }
            Result result = new Result();
            result.setStatus(0);
            result.setMessage("网络异常");
            C20570b.this.f75644a.setValue(result);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.model.b$h */
    public class h extends AbstractC22114a<Result> {
        public h(Context context, LifecycleOwner owner, InterfaceC22118e callback) {
            super(context, owner, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Result mo25639c(String json) throws IOException {
            return C20572d.m81454a(json);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.model.b$i */
    public class i implements InterfaceC39534f<ResponseBody> {

        /* renamed from: a */
        public final /* synthetic */ String f75656a;

        /* renamed from: b */
        public final /* synthetic */ Context f75657b;

        public i(final String val$filePath, final Context val$context) {
            this.f75656a = val$filePath;
            this.f75657b = val$context;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<ResponseBody> call, Throwable t11) {
            String strM137222a = C33969o.m137222a(this.f75657b.getApplicationContext(), t11);
            Result result = new Result();
            result.setStatus(0);
            result.setMessage(strM137222a);
            C20570b.this.f75644a.setValue(result);
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<ResponseBody> call, C39533e0<ResponseBody> response) throws IOException {
            if (response.m160417g()) {
                C20570b.this.m81445v(response.m160413a(), this.f75656a);
                Result result = new Result();
                result.setStatus(1);
                result.setData(this.f75656a);
                C20570b.this.f75644a.setValue(result);
                return;
            }
            Result result2 = new Result();
            result2.setStatus(0);
            result2.setMessage("网络异常");
            C20570b.this.f75644a.setValue(result2);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.model.b$j */
    public class j implements InterfaceC39534f<Result> {

        /* renamed from: a */
        public final /* synthetic */ MutableLiveData f75659a;

        /* renamed from: b */
        public final /* synthetic */ Context f75660b;

        public j(final MutableLiveData val$data, final Context val$context) {
            this.f75659a = val$data;
            this.f75660b = val$context;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<Result> call, Throwable t11) {
            String strM137222a = C33969o.m137222a(this.f75660b, t11);
            Result result = new Result();
            result.setStatus(0);
            result.setMessage(strM137222a);
            this.f75659a.setValue(result);
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<Result> call, C39533e0<Result> response) {
            if (response.m160417g()) {
                this.f75659a.setValue(response.m160413a());
                return;
            }
            Result result = new Result();
            result.setStatus(0);
            this.f75659a.setValue(result);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.model.b$k */
    public class k extends AbstractC22114a<Result> {
        public k(Context context, LifecycleOwner owner, InterfaceC22118e callback, boolean verify) {
            super(context, owner, callback, verify);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Result mo25639c(String json) throws IOException {
            return C20572d.m81455b(json);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.model.b$l */
    public class l implements InterfaceC39534f<Result> {
        public l() {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<Result> call, Throwable t11) {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<Result> call, C39533e0<Result> response) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.model.b$m */
    public class m extends AbstractC22114a<Result> {
        public m(Context context, LifecycleOwner owner, InterfaceC22118e callback) {
            super(context, owner, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Result mo25639c(String json) throws IOException {
            Result result = new Result();
            result.setData(json);
            return result;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.model.b$n */
    public class n implements InterfaceC39534f<CourseDotRes> {

        /* renamed from: a */
        public final /* synthetic */ MutableLiveData f75665a;

        /* renamed from: b */
        public final /* synthetic */ String f75666b;

        /* renamed from: c */
        public final /* synthetic */ Context f75667c;

        public n(final MutableLiveData val$data, final String val$finalUrl, final Context val$context) {
            this.f75665a = val$data;
            this.f75666b = val$finalUrl;
            this.f75667c = val$context;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<CourseDotRes> call, Throwable t11) {
            C6335d.m22919d().m23008u().mo22905d("dot_commit_server_fail", t11.getMessage());
            String strM137222a = C33969o.m137222a(this.f75667c, t11);
            CourseDotRes courseDotRes = new CourseDotRes();
            courseDotRes.setResult(0);
            courseDotRes.setErrorMsg(strM137222a);
            courseDotRes.setReportUrl(this.f75666b);
            this.f75665a.setValue(courseDotRes);
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<CourseDotRes> call, C39533e0<CourseDotRes> response) {
            if (response.m160417g()) {
                if (response.m160414b() == 203) {
                    CourseDotRes courseDotResM160413a = response.m160413a();
                    if (courseDotResM160413a == null) {
                        courseDotResM160413a = new CourseDotRes();
                        courseDotResM160413a.setResult(response.m160414b());
                    }
                    courseDotResM160413a.setResult(203);
                    this.f75665a.setValue(courseDotResM160413a);
                    return;
                }
                CourseDotRes courseDotRes = new CourseDotRes();
                courseDotRes.setResult(1);
                this.f75665a.setValue(courseDotRes);
                return;
            }
            CourseDotRes courseDotRes2 = new CourseDotRes();
            courseDotRes2.setReportUrl(this.f75666b);
            courseDotRes2.setResult(0);
            courseDotRes2.setErrorMsg("网络异常");
            this.f75665a.setValue(courseDotRes2);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.model.b$o */
    public class o extends AbstractC22114a<CourseDotRes> {
        public o(Context context, LifecycleOwner owner, InterfaceC22118e callback, boolean verify) {
            super(context, owner, callback, verify);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public CourseDotRes mo25639c(String rawData) throws IOException {
            return (CourseDotRes) C40262a.m163448a(rawData, CourseDotRes.class);
        }
    }

    /* renamed from: f */
    public LiveData<C32518b<Result<NextPlayerVideo>>> m81429f(String clazzId, String courseId, String knowledgeId, String cardId, String cpi, String aid, int isPhone) {
        return ((InterfaceC20569a) new C33346i().m135176k(new e()).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC20569a.class)).m81423h(clazzId, courseId, knowledgeId, cardId, cpi, aid, isPhone);
    }

    /* renamed from: g */
    public LiveData<CourseDotRes> m81430g(Context context, String url, LifecycleOwner owner, InterfaceC22118e callback) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        C6335d.m22919d().m23008u().mo22905d("dot_commit_server_url", url);
        ((InterfaceC20569a) new C33346i().m135176k(new o(C8104e.m30969l().m30979m(), owner, callback, true)).m135169d(C32535s.a.f125888c, C40267b.f146614d).m160426g(InterfaceC20569a.class)).m81421f(url).mo160392i(new n(mutableLiveData, url, context));
        return mutableLiveData;
    }

    /* renamed from: j */
    public LiveData<C32518b<LanguageData>> m81433j(String objectId) {
        return ((InterfaceC20569a) new C33346i().m135176k(new c()).m135169d(C32535s.a.f125886a, InterfaceC20569a.f75643b).m160426g(InterfaceC20569a.class)).m81422g(objectId);
    }

    /* renamed from: k */
    public LiveData<C32518b<Result<NextPlayerVideo>>> m81434k(Attachment attachment) {
        return ((InterfaceC20569a) new C33346i().m135176k(new f()).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC20569a.class)).m81420e(attachment.getAtt_course_video().getCourseId(), attachment.getAtt_course_video().getClazzId(), attachment.getAtt_course_video().getKnowledgeId(), attachment.getAtt_course_video().getCpi(), attachment.getAtt_course_video().getMid());
    }

    /* renamed from: l */
    public LiveData<C32518b<TData<NoteBook>>> m81435l() {
        return ((InterfaceC17299a) C32535s.m132434f(C2986a.f3177c).m160426g(InterfaceC17299a.class)).m66985c(C21883s.m87200p4("13", ""));
    }

    /* renamed from: q */
    public AbstractC34882z<Boolean> m81440q(Context context, CoursePlayRecordNew record) {
        return AbstractC34882z.fromCallable(new a(context, record));
    }

    /* renamed from: r */
    public LiveData<Result> m81441r(Context context, String url, LifecycleOwner owner, InterfaceC22118e callback) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        ((InterfaceC20569a) new C33346i().m135176k(new k(context, owner, callback, true)).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC20569a.class)).m81418c(url).mo160392i(new j(mutableLiveData, context));
        return mutableLiveData;
    }

    /* renamed from: s */
    public final LanguageData m81442s(String json) {
        LanguageData languageData = new LanguageData();
        if (C33960f.m137137m(json)) {
            try {
                List<LanguageItem> list = (List) C41243d.m166798a().m107936s(json, new d().m2969g());
                languageData.setResult(1);
                languageData.setData(list);
                return languageData;
            } catch (Throwable th2) {
                languageData.setMsg(C41628a.m168537a(th2));
            }
        }
        return languageData;
    }

    /* renamed from: t */
    public final void m81443t(Result<NextPlayerVideo> result, String res) {
        if (C33960f.m137137m(res)) {
            try {
                JSONObject jSONObject = new JSONObject(res);
                if (jSONObject.optInt("result") == 1) {
                    result.setMessage(jSONObject.optString("msg"));
                    if (jSONObject.optString("data") != null) {
                        result.setData((NextPlayerVideo) C0133a.m637b(jSONObject.optString("data"), NextPlayerVideo.class));
                    }
                } else {
                    result.setMessage(jSONObject.optString("errorMsg"));
                }
                result.setRawData(res);
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: u */
    public void m81444u(Context context, String url, LifecycleOwner owner, InterfaceC22118e callback) {
        ((InterfaceC20569a) new C33346i().m135176k(new m(context, owner, callback)).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC20569a.class)).m81419d(url).mo160392i(new l());
    }

    /* renamed from: w */
    public AbstractC34882z<Boolean> m81446w(Context context, CoursePlayRecordNew record) {
        return AbstractC34882z.fromCallable(new b(context, record));
    }

    /* renamed from: h */
    public PlayerDatabaseNew m81431h(Context context) {
        return PlayerDatabaseNew.m81716i(context.getApplicationContext());
    }

    /* renamed from: i */
    public PlayerDatabase m81432i(Context context) {
        return PlayerDatabase.m81713i(context.getApplicationContext());
    }

    /* renamed from: m */
    public CoursePlayRecordNew m81436m(Context context, String courseId, String classId, String videoId, String chapterId, String puid) {
        CoursePlayRecordNew coursePlayRecordNewMo900b = m81431h(context).mo81717h().mo900b(courseId, classId, videoId, chapterId, puid);
        if (coursePlayRecordNewMo900b == null) {
            return (CoursePlayRecordNew) C40262a.m163448a(C40262a.m163454g(m81432i(context).mo81714h().mo894a(videoId, chapterId, puid)), CoursePlayRecordNew.class);
        }
        return coursePlayRecordNewMo900b;
    }

    /* renamed from: n */
    public final String m81437n(Context context, String url) throws NoSuchAlgorithmException {
        return C40266a.m163475a(context).getAbsolutePath() + File.separator + C33964j.m137169c(url) + url.substring(url.lastIndexOf(C3734b.f7400h), url.length());
    }

    /* renamed from: o */
    public final void m81438o(Context context, String url, String filePath, LifecycleOwner owner, InterfaceC22118e callback) {
        ((InterfaceC20569a) C32535s.m132429a().m135166a(new C22117d(context, owner, callback)).m135168c(C40267b.f146614d).m160426g(InterfaceC20569a.class)).m81416a(url).mo160392i(new i(filePath, context));
    }

    /* renamed from: p */
    public LiveData<Result> m81439p(Context context, String mid, LifecycleOwner owner, InterfaceC22118e callback) {
        if (C26117w.m106865q(mid)) {
            return this.f75644a;
        }
        ((InterfaceC20569a) new C33346i().m135176k(new h(context, owner, callback)).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC20569a.class)).m81417b(mid, "json").mo160392i(new g(context, owner, callback));
        return this.f75644a;
    }

    /* renamed from: v */
    public final void m81445v(ResponseBody body, String filePath) throws IOException {
        try {
            InputStream inputStreamByteStream = body.byteStream();
            File file = new File(filePath);
            if (!file.getParentFile().exists()) {
                file.getParentFile().mkdirs();
            }
            if (!file.exists()) {
                file.createNewFile();
            }
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            byte[] bArr = new byte[1024];
            while (true) {
                int i11 = inputStreamByteStream.read(bArr);
                if (i11 != -1) {
                    fileOutputStream.write(bArr, 0, i11);
                } else {
                    inputStreamByteStream.close();
                    fileOutputStream.close();
                    return;
                }
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }
}
