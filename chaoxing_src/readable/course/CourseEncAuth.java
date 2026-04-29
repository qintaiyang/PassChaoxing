package com.chaoxing.mobile.course.persistence;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.fanya.aphone.p212ui.chapter.detail.persistence.C6957a;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.fanya.common.model.Knowledge;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.C8528c;
import com.chaoxing.mobile.clouddisk.bean.CloudMediaResponse;
import com.chaoxing.mobile.course.bean.CozeAuth;
import com.chaoxing.mobile.course.bean.StudentInClazzResult;
import com.chaoxing.mobile.fanya.CourseAuthority;
import com.chaoxing.mobile.fanya.HomeworkInfo;
import com.chaoxing.mobile.fanya.model.CourseBaseResponse;
import com.chaoxing.mobile.study.course.AbstractC22114a;
import com.chaoxing.mobile.study.course.InterfaceC22118e;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.model.Account;
import com.fanzhou.loader.Result;
import com.fanzhou.p294to.TDataListOld;
import com.fanzhou.util.C26104j;
import com.fanzhou.util.C26117w;
import de.C32518b;
import de.C32535s;
import ge.AbstractC33340c;
import ge.C33346i;
import ie.C33967m;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import okhttp3.ResponseBody;
import p047bk.C2986a;
import p1063wv.C41243d;
import p678j9.C35095f;
import p678j9.C35109t;
import p684jg.C35149h;
import p684jg.InterfaceC35144c;
import p684jg.InterfaceC35145d;
import p716kf.C35308d;
import p716kf.InterfaceC35306b;
import p951t.C40111a;
import p963tb.C40267b;
import p963tb.C40268c;
import p983ub.C40493b;
import retrofit2.InterfaceC39534f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.course.persistence.i0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C11582i0 {

    /* renamed from: b */
    public static C11582i0 f39642b;

    /* renamed from: a */
    public C11580h0 f39643a = new C11580h0();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.i0$a */
    public class a extends AbstractC22114a<Result> {
        public a(Context context, LifecycleOwner owner, InterfaceC22118e callback) {
            super(context, owner, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Result mo25639c(String json) throws IOException {
            return C11582i0.this.f39643a.m44487j(json);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.i0$b */
    public class b extends AbstractC22114a<Result> {
        public b(Context context, LifecycleOwner owner, InterfaceC22118e callback) {
            super(context, owner, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Result mo25639c(String json) throws IOException {
            return C11582i0.this.f39643a.m44478a(json);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.i0$c */
    public class c extends AbstractC22114a<Result> {
        public c(Context context, LifecycleOwner owner, InterfaceC22118e callback) {
            super(context, owner, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Result mo25639c(String json) throws IOException {
            return C11582i0.this.f39643a.m44478a(json);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.i0$d */
    public class d extends AbstractC22114a<TDataListOld<HomeworkInfo>> {
        public d(Context context, LifecycleOwner owner, InterfaceC22118e callback) {
            super(context, owner, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public TDataListOld<HomeworkInfo> mo25639c(String json) throws IOException {
            return C11582i0.this.f39643a.m44489l(json);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.i0$e */
    public class e extends AbstractC22114a<Result<Integer>> {
        public e(Context context, LifecycleOwner owner, InterfaceC22118e callback) {
            super(context, owner, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Result<Integer> mo25639c(String json) throws IOException {
            return C11582i0.this.f39643a.m44490m(json);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.i0$f */
    public class f extends AbstractC22114a<Result> {
        public f(Context context, LifecycleOwner owner, InterfaceC22118e callback) {
            super(context, owner, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Result mo25639c(String json) throws IOException {
            return C11582i0.this.f39643a.m44485h(json);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.i0$g */
    public class g extends AbstractC22114a<Result> {
        public g(Context context, LifecycleOwner owner, InterfaceC22118e callback) {
            super(context, owner, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Result mo25639c(String json) throws IOException {
            return C11582i0.this.f39643a.m44485h(json);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.i0$h */
    public class h extends AbstractC22114a<C40493b> {
        public h(Context context, LifecycleOwner owner, InterfaceC22118e callback) {
            super(context, owner, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public C40493b mo25639c(String json) throws IOException {
            return C11582i0.this.f39643a.m44488k(json);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.i0$i */
    public class i extends AbstractC33340c<CloudMediaResponse> {
        public i() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CloudMediaResponse mo879a(ResponseBody responseBody) throws IOException {
            return (CloudMediaResponse) C41243d.m166798a().m107935r(responseBody.string(), CloudMediaResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.i0$j */
    public class j extends AbstractC22114a<Result<CourseAuthority>> {
        public j(Context context, LifecycleOwner owner, InterfaceC22118e callback) {
            super(context, owner, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Result<CourseAuthority> mo25639c(String json) throws IOException {
            return new C6957a().m25765d(json);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.i0$k */
    public class k extends AbstractC33340c<Result> {

        /* renamed from: a */
        public final /* synthetic */ String f39654a;

        public k(final String val$url) {
            this.f39654a = val$url;
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Result mo879a(ResponseBody responseBody) throws IOException {
            String strString = responseBody.string();
            C6335d.m22919d().m23008u().mo22905d("studentCourse", "student_cookie_url_" + this.f39654a);
            C6335d.m22919d().m23008u().mo22905d("studentCourse", "student_cookie_response_data_" + strString);
            return C11582i0.this.f39643a.m44482e(strString);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.i0$l */
    public class l extends AbstractC33340c<Result> {
        public l() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Result mo879a(ResponseBody responseBody) throws IOException {
            return C11582i0.this.f39643a.m44479b(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.i0$m */
    public class m extends AbstractC22114a<StudentInClazzResult> {

        /* renamed from: c */
        public final /* synthetic */ String f39657c;

        /* renamed from: d */
        public final /* synthetic */ String f39658d;

        /* renamed from: e */
        public final /* synthetic */ String f39659e;

        /* renamed from: f */
        public final /* synthetic */ LifecycleOwner f39660f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(Context context, LifecycleOwner owner, InterfaceC22118e callback, boolean verify, final String val$url, final String val$clazzId, final String val$personId, final LifecycleOwner val$owner) {
            super(context, owner, callback, verify);
            this.f39657c = val$url;
            this.f39658d = val$clazzId;
            this.f39659e = val$personId;
            this.f39660f = val$owner;
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public StudentInClazzResult mo25639c(String json) throws IOException {
            C6335d.m22919d().m23008u().mo22905d("studentCourse", "student_in_clazz_url_" + this.f39657c);
            C6335d.m22919d().m23008u().mo22905d("studentCourse", "student_in_clazz_response_data_" + json);
            return C11582i0.this.f39643a.m44486i(json, this.f39658d, this.f39659e, this.f39660f);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.i0$n */
    public class n extends AbstractC22114a<Course> {

        /* renamed from: c */
        public final /* synthetic */ String f39662c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(Context context, LifecycleOwner owner, InterfaceC22118e callback, final String val$url) {
            super(context, owner, callback);
            this.f39662c = val$url;
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Course mo25639c(String json) throws IOException {
            C6335d.m22919d().m23008u().mo22905d("studentCourse", "knowledge_list_url" + this.f39662c);
            C6335d.m22919d().m23008u().mo22905d("studentCourse", "knowledge_list_response_data_" + json);
            return C11582i0.this.f39643a.m44480c(json);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.i0$o */
    public class o extends AbstractC22114a<Clazz> {

        /* renamed from: c */
        public final /* synthetic */ String f39664c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(Context context, LifecycleOwner owner, InterfaceC22118e callback, final String val$url) {
            super(context, owner, callback);
            this.f39664c = val$url;
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Clazz mo25639c(String json) throws IOException {
            C6335d.m22919d().m23008u().mo22905d("studentCourse", "knowledge_list2_url" + this.f39664c);
            C6335d.m22919d().m23008u().mo22905d("studentCourse", "knowledge_list2_data" + json);
            return C11582i0.this.f39643a.m44481d(json);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.i0$p */
    public class p extends AbstractC22114a<List<Knowledge>> {

        /* renamed from: c */
        public final /* synthetic */ List f39666c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(Context context, LifecycleOwner owner, InterfaceC22118e callback, final List val$knowledgeList) {
            super(context, owner, callback);
            this.f39666c = val$knowledgeList;
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public List<Knowledge> mo25639c(String json) throws IOException {
            C6335d.m22919d().m23008u().mo22905d("studentCourse", "job_status_response_data_" + json);
            return C11582i0.this.f39643a.m44484g(json, this.f39666c);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.i0$q */
    public class q implements InterfaceC22118e {

        /* renamed from: a */
        public final /* synthetic */ String f39668a;

        /* renamed from: b */
        public final /* synthetic */ String f39669b;

        /* renamed from: c */
        public final /* synthetic */ String f39670c;

        /* renamed from: d */
        public final /* synthetic */ String f39671d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC39534f f39672e;

        /* renamed from: f */
        public final /* synthetic */ LifecycleOwner f39673f;

        public q(final String val$courseId, final String val$clazzId, final String val$chapterId, final String val$personId, final InterfaceC39534f val$callback, final LifecycleOwner val$owner) {
            this.f39668a = val$courseId;
            this.f39669b = val$clazzId;
            this.f39670c = val$chapterId;
            this.f39671d = val$personId;
            this.f39672e = val$callback;
            this.f39673f = val$owner;
        }

        @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
        /* renamed from: a */
        public void mo25642a() {
            C11582i0.this.m44530v(this.f39668a, this.f39669b, this.f39670c, this.f39671d, this.f39672e, this.f39673f);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.i0$r */
    public class r extends AbstractC22114a<String> {

        /* renamed from: c */
        public final /* synthetic */ String f39675c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r(Context context, LifecycleOwner owner, InterfaceC22118e callback, final String val$url) {
            super(context, owner, callback);
            this.f39675c = val$url;
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public String mo25639c(String json) throws IOException {
            C6335d.m22919d().m23008u().mo22905d("studentCourse", "visit_status_url" + this.f39675c);
            C6335d.m22919d().m23008u().mo22905d("studentCourse", "visit_status_response_data_" + json);
            return json;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.i0$s */
    public class s extends AbstractC33340c<String> {
        public s() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public String mo879a(ResponseBody responseBody) throws IOException {
            return responseBody.string();
        }
    }

    /* renamed from: l */
    public static C11582i0 m44510l() {
        if (f39642b == null) {
            synchronized (C11582i0.class) {
                try {
                    if (f39642b == null) {
                        f39642b = new C11582i0();
                    }
                } finally {
                }
            }
        }
        return f39642b;
    }

    /* renamed from: d */
    public LiveData<C32518b<Result>> m44513d(String url, LifecycleOwner owner, InterfaceC22118e callback) {
        return ((InterfaceC35145d) new C33346i().m135176k(new g(C8104e.m30969l().m30979m(), owner, callback)).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC35145d.class)).m139463x(url);
    }

    /* renamed from: e */
    public LiveData<C35109t<CourseBaseResponse<CozeAuth>>> m44514e(String courseId, String clazzId, String ut2, boolean isStudent, LifecycleOwner lifecycleOwner, InterfaceC22118e callback) {
        String str = System.currentTimeMillis() + "";
        String strM106656b = C26104j.m106656b(courseId + "&" + isStudent + "&" + str + "2024!@#$qwePOi~");
        HashMap<String, String> map = new HashMap<>();
        map.put("ut", ut2);
        map.put("clazzId", clazzId);
        map.put("courseId", courseId);
        map.put("isStudent", isStudent + "");
        map.put("timestamp", str);
        map.put("needCheckPhoneSwitch", C40111a.f146200j);
        map.put("enc", strM106656b);
        return ((InterfaceC35144c) C35095f.m139223e(C40267b.f146614d).m140462o(InterfaceC35144c.class)).m139408G(map);
    }

    /* renamed from: f */
    public LiveData<C32518b<Result>> m44515f(String url, LifecycleOwner owner, InterfaceC22118e callback) {
        return ((InterfaceC35145d) new C33346i().m135176k(new b(C8104e.m30969l().m30979m(), owner, callback)).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC35145d.class)).m139441b(url);
    }

    /* renamed from: h */
    public LiveData<C32518b<Result<CourseAuthority>>> m44517h(String personId, String courseId, String clazzId, LifecycleOwner owner, InterfaceC22118e callback) {
        HashMap<String, String> map = new HashMap<>();
        map.put("courseId", courseId);
        map.put("clazzId", clazzId);
        map.put("cpi", personId);
        return ((InterfaceC35145d) new C33346i().m135176k(new j(C8104e.m30969l().m30979m(), owner, callback)).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC35145d.class)).m139442c(map);
    }

    /* renamed from: k */
    public LiveData<C32518b<C40493b>> m44520k(String url, LifecycleOwner owner, InterfaceC22118e callback) {
        return ((InterfaceC35145d) new C33346i().m135176k(new h(C8104e.m30969l().m30979m(), owner, callback)).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC35145d.class)).m139443d(url);
    }

    /* renamed from: m */
    public LiveData<C32518b<List<Knowledge>>> m44521m(String courseId, String clazzId, String personId, List<Knowledge> knowledgeList, LifecycleOwner owner, InterfaceC22118e callback) {
        String str = C40268c.f146635b ? C40267b.f146614d : C40267b.f146611a;
        String puid = AccountManager.m97946E().m97969F().getPuid();
        if (C26117w.m106867s(puid)) {
            puid = "";
        }
        StringBuilder sb2 = new StringBuilder();
        for (Knowledge knowledge : knowledgeList) {
            if (knowledge != null) {
                sb2.append(knowledge.f23564id);
                sb2.append(",");
            }
        }
        if (sb2.length() > 0) {
            sb2.deleteCharAt(sb2.length() - 1);
        }
        HashMap map = new HashMap();
        map.put("userid", puid);
        if (!C26117w.m106867s(personId)) {
            map.put("cpi", personId);
        }
        map.put("courseid", courseId);
        map.put("clazzid", clazzId);
        map.put("time", String.valueOf(System.currentTimeMillis()));
        map.put("nodes", sb2.toString());
        map.put("view", "json");
        return ((InterfaceC35145d) new C33346i().m135176k(new p(C8104e.m30969l().m30979m(), owner, callback, knowledgeList)).m135169d(C32535s.a.f125886a, str).m160426g(InterfaceC35145d.class)).m139458s(map);
    }

    /* renamed from: p */
    public LiveData<C32518b<Result>> m44524p(LifecycleOwner owner, String courseId, String classId, String personId, InterfaceC22118e callback) {
        return ((InterfaceC35145d) new C33346i().m135176k(new a(C8104e.m30969l().m30979m(), owner, callback)).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC35145d.class)).m139457r(courseId, classId, personId, "json");
    }

    /* renamed from: q */
    public LiveData<C32518b<TDataListOld<HomeworkInfo>>> m44525q(String url, LifecycleOwner owner, InterfaceC22118e callback) {
        return ((InterfaceC35145d) new C33346i().m135176k(new d(C8104e.m30969l().m30979m(), owner, callback)).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC35145d.class)).m139450k(url);
    }

    /* renamed from: r */
    public LiveData<C32518b<Result<Integer>>> m44526r(String url, LifecycleOwner owner, InterfaceC22118e callback) {
        return ((InterfaceC35145d) new C33346i().m135176k(new e(C8104e.m30969l().m30979m(), owner, callback)).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC35145d.class)).m139461v(url);
    }

    /* renamed from: t */
    public LiveData<C32518b<Result>> m44528t(String url, LifecycleOwner owner, InterfaceC22118e callback) {
        return ((InterfaceC35145d) new C33346i().m135176k(new f(C8104e.m30969l().m30979m(), owner, callback)).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC35145d.class)).m139446g(url);
    }

    /* renamed from: u */
    public LiveData<C32518b<Result>> m44529u(String url, LifecycleOwner owner, InterfaceC22118e callback) {
        return ((InterfaceC35145d) new C33346i().m135176k(new c(C8104e.m30969l().m30979m(), owner, callback)).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC35145d.class)).m139441b(url);
    }

    /* renamed from: b */
    public LiveData<C32518b<Result>> m44511b(int isMirror, String fid) {
        long jM137206m = C33967m.m137206m(C8104e.m30969l().m30979m(), "course", "last_update_cookie", 0L);
        C6335d.m22919d().m23008u().mo22905d("studentCourse", "cookie_lastTime_" + jM137206m);
        if (System.currentTimeMillis() - jM137206m > 1800000) {
            C40268c.f146638e = false;
            if (isMirror == 1) {
                return m44523o(fid);
            }
            return m44522n();
        }
        MutableLiveData mutableLiveData = new MutableLiveData();
        Result result = new Result();
        result.setStatus(1);
        mutableLiveData.setValue(C32518b.m132372k(result));
        return mutableLiveData;
    }

    /* renamed from: c */
    public LiveData<C32518b<StudentInClazzResult>> m44512c(String courseId, String clazzId, String personId, LifecycleOwner owner, InterfaceC22118e callback) {
        String strM139488a = C35149h.m139488a(courseId, clazzId, AccountManager.m97946E().m97969F().getPuid(), personId);
        return ((InterfaceC35145d) new C33346i().m135176k(new m(C8104e.m30969l().m30979m(), owner, callback, true, strM139488a, clazzId, personId, owner)).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC35145d.class)).m139440a(strM139488a);
    }

    /* renamed from: g */
    public LiveData<C32518b<CloudMediaResponse>> m44516g(String objectId) {
        return ((InterfaceC35306b) C32535s.m132430b().m135166a(new C35308d()).m135176k(new i()).m135168c(C2986a.f3175a).m160426g(InterfaceC35306b.class)).m140610x0(AccountManager.m97946E().m97969F().getPuid(), "", objectId);
    }

    /* renamed from: i */
    public LiveData<C32518b<Course>> m44518i(String personId, String courseId, LifecycleOwner owner, InterfaceC22118e callback) {
        String strM139489b = C35149h.m139489b(personId, courseId);
        return ((InterfaceC35145d) new C33346i().m135176k(new n(C8104e.m30969l().m30979m(), owner, callback, strM139489b)).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC35145d.class)).m139445f(strM139489b);
    }

    /* renamed from: j */
    public LiveData<C32518b<Clazz>> m44519j(String clazzId, String personId, LifecycleOwner owner, InterfaceC22118e callback) {
        String strM139490c = C35149h.m139490c(clazzId, personId);
        return ((InterfaceC35145d) new C33346i().m135176k(new o(C8104e.m30969l().m30979m(), owner, callback, strM139490c)).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC35145d.class)).m139444e(strM139490c);
    }

    /* renamed from: n */
    public LiveData<C32518b<Result>> m44522n() {
        return ((InterfaceC35145d) new C33346i().m135176k(new l()).m135169d(C32535s.a.f125886a, "https://passport2.chaoxing.com/").m160426g(InterfaceC35145d.class)).m139449j(C35149h.m139491d());
    }

    /* renamed from: o */
    public LiveData<C32518b<Result>> m44523o(String fid) {
        String strM139492e = C35149h.m139492e(fid);
        return ((InterfaceC35145d) new C33346i().m135176k(new k(strM139492e)).m135169d(C32535s.a.f125886a, "https://passport2.chaoxing.com/").m160426g(InterfaceC35145d.class)).m139455p(strM139492e);
    }

    /* renamed from: s */
    public void m44527s(String courseId, String clazzId, String fid, int isMirror, InterfaceC39534f<String> callback) {
        String str;
        Account accountM97969F = AccountManager.m97946E().m97969F();
        if (C26117w.m106867s(fid)) {
            fid = accountM97969F.getFid();
        }
        HashMap map = new HashMap();
        map.put("fid", fid);
        map.put("courseId", courseId);
        map.put("uid", accountM97969F.getPuid());
        if (C8528c.m32294a(fid) == null) {
            str = "false";
        } else {
            str = C40111a.f146200j;
        }
        map.put("isfidios", str);
        map.put("iscourseIos", isMirror + "");
        if (!C26117w.m106867s(clazzId)) {
            map.put("clazzIds", clazzId);
        }
        ((InterfaceC35145d) new C33346i().m135176k(new s()).m135169d(C32535s.a.f125886a, C40267b.f146621k).m160426g(InterfaceC35145d.class)).m139448i(map).mo160392i(callback);
    }

    /* renamed from: v */
    public void m44530v(String courseId, String clazzId, String chapterId, String personId, InterfaceC39534f<String> callback, LifecycleOwner owner) {
        String strM139493f = C35149h.m139493f(courseId, clazzId, chapterId, personId);
        ((InterfaceC35145d) new C33346i().m135176k(new r(C8104e.m30969l().m30979m(), owner, new q(courseId, clazzId, chapterId, personId, callback, owner), strM139493f)).m135169d(C32535s.a.f125888c, C40267b.f146619i).m160426g(InterfaceC35145d.class)).m139452m(strM139493f).mo160392i(callback);
    }
}
