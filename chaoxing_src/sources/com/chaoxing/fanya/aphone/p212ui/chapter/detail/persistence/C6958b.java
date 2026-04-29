package com.chaoxing.fanya.aphone.p212ui.chapter.detail.persistence;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.chaoxing.fanya.aphone.p212ui.chapter.detail.bean.Course2;
import com.chaoxing.fanya.aphone.p212ui.chapter.detail.bean.Knowledge2;
import com.chaoxing.mobile.course.bean.StudentInClazzResult;
import com.chaoxing.mobile.course.persistence.C11580h0;
import com.chaoxing.mobile.fanya.CourseAuthority;
import com.chaoxing.mobile.study.course.AbstractC22114a;
import com.chaoxing.mobile.study.course.InterfaceC22118e;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.loader.Result;
import com.fanzhou.loader.SimpleData;
import com.fanzhou.util.C26117w;
import de.C32518b;
import de.C32535s;
import ge.AbstractC33340c;
import ge.C33346i;
import ie.C33960f;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import okhttp3.ResponseBody;
import p879qb.InterfaceC39266a;
import p963tb.C40267b;
import p963tb.C40268c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.fanya.aphone.ui.chapter.detail.persistence.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6958b {

    /* renamed from: a */
    public Context f21936a;

    /* renamed from: b */
    public C6957a f21937b = new C6957a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.chapter.detail.persistence.b$a */
    public class a extends AbstractC22114a<String> {
        public a(Context context, LifecycleOwner owner, InterfaceC22118e callback) {
            super(context, owner, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public String mo25639c(String ss2) throws IOException {
            return ss2;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.chapter.detail.persistence.b$b */
    public class b extends AbstractC22114a<Result<CourseAuthority>> {
        public b(Context context, LifecycleOwner owner, InterfaceC22118e callback) {
            super(context, owner, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Result<CourseAuthority> mo25639c(String json) throws IOException {
            return C6958b.this.f21937b.m25765d(json);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.chapter.detail.persistence.b$c */
    public class c extends AbstractC22114a<StudentInClazzResult> {

        /* renamed from: c */
        public final /* synthetic */ String f21940c;

        /* renamed from: d */
        public final /* synthetic */ String f21941d;

        /* renamed from: e */
        public final /* synthetic */ LifecycleOwner f21942e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Context context, LifecycleOwner owner, InterfaceC22118e callback, boolean verify, final String val$classId, final String val$personId, final LifecycleOwner val$owner) {
            super(context, owner, callback, verify);
            this.f21940c = val$classId;
            this.f21941d = val$personId;
            this.f21942e = val$owner;
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public StudentInClazzResult mo25639c(String json) throws IOException {
            return new C11580h0().m44486i(json, this.f21940c, this.f21941d, this.f21942e);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.chapter.detail.persistence.b$d */
    public class d extends AbstractC22114a<Course2> {
        public d(Context context, LifecycleOwner owner, InterfaceC22118e callback) {
            super(context, owner, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Course2 mo25639c(String json) throws IOException {
            return C6958b.this.f21937b.m25766e(json);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.chapter.detail.persistence.b$e */
    public class e extends AbstractC22114a<Course2> {

        /* renamed from: c */
        public final /* synthetic */ String f21945c;

        /* renamed from: d */
        public final /* synthetic */ LifecycleOwner f21946d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Context context, LifecycleOwner owner, InterfaceC22118e callback, boolean verify, final String val$personId, final LifecycleOwner val$owner) {
            super(context, owner, callback, verify);
            this.f21945c = val$personId;
            this.f21946d = val$owner;
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Course2 mo25639c(String json) throws IOException {
            return C6958b.this.f21937b.m25767f(this.f21945c, this.f21946d, json);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.chapter.detail.persistence.b$f */
    public class f extends AbstractC22114a<List<Knowledge2>> {

        /* renamed from: c */
        public final /* synthetic */ List f21948c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Context context, LifecycleOwner owner, InterfaceC22118e callback, final List val$knowledgeList) {
            super(context, owner, callback);
            this.f21948c = val$knowledgeList;
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public List<Knowledge2> mo25639c(String json) throws IOException {
            return C6958b.this.f21937b.m25764c(json, this.f21948c);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.chapter.detail.persistence.b$g */
    public class g extends AbstractC22114a<Knowledge2> {
        public g(Context context, LifecycleOwner owner, InterfaceC22118e callback) {
            super(context, owner, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Knowledge2 mo25639c(String json) throws IOException {
            return C6958b.this.f21937b.m25762a(json);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.chapter.detail.persistence.b$h */
    public class h extends AbstractC22114a<Boolean> {
        public h(Context context, LifecycleOwner owner, InterfaceC22118e callback) {
            super(context, owner, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Boolean mo25639c(String json) throws IOException {
            return Boolean.TRUE;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.chapter.detail.persistence.b$i */
    public class i extends AbstractC22114a<Boolean> {

        /* renamed from: c */
        public final /* synthetic */ String f21952c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(Context context, LifecycleOwner owner, InterfaceC22118e callback, final String val$chapterId) {
            super(context, owner, callback);
            this.f21952c = val$chapterId;
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Boolean mo25639c(String json) throws IOException {
            return C6958b.this.f21937b.m25763b(json, this.f21952c);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.chapter.detail.persistence.b$j */
    public class j extends AbstractC33340c<SimpleData> {
        public j() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public SimpleData mo879a(ResponseBody responseBody) throws IOException {
            return C6958b.this.f21937b.m25768g(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.chapter.detail.persistence.b$k */
    public class k extends AbstractC22114a<Boolean> {
        public k(Context context, LifecycleOwner owner, InterfaceC22118e callback) {
            super(context, owner, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Boolean mo25639c(String json) throws IOException {
            return Boolean.TRUE;
        }
    }

    /* renamed from: b */
    public LiveData<C32518b<Boolean>> m25770b(String url, final String chapterId, LifecycleOwner owner, InterfaceC22118e callback) {
        return ((InterfaceC39266a) new C33346i().m135176k(new i(this.f21936a, owner, callback, chapterId)).m135169d(C32535s.a.f125886a, C40267b.f146611a).m160426g(InterfaceC39266a.class)).m159760g(url);
    }

    /* renamed from: d */
    public LiveData<C32518b<SimpleData>> m25772d(String url) {
        return ((InterfaceC39266a) new C33346i().m135176k(new j()).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC39266a.class)).m159762i(url);
    }

    /* renamed from: e */
    public LiveData<C32518b<String>> m25773e(String baseUrl, String url, LifecycleOwner owner, InterfaceC22118e callback) {
        return ((InterfaceC39266a) new C33346i().m135176k(new a(this.f21936a, owner, callback)).m135169d(C32535s.a.f125886a, baseUrl).m160426g(InterfaceC39266a.class)).m159765l(url);
    }

    /* renamed from: f */
    public LiveData<C32518b<Knowledge2>> m25774f(String url, LifecycleOwner owner, InterfaceC22118e callback) {
        return ((InterfaceC39266a) new C33346i().m135176k(new g(this.f21936a, owner, callback)).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC39266a.class)).m159766m(url);
    }

    /* renamed from: g */
    public LiveData<C32518b<List<Knowledge2>>> m25775g(String courseId, String clazzId, List<Knowledge2> knowledgeList, String personId, LifecycleOwner owner, InterfaceC22118e callback) {
        String str = C40268c.f146635b ? C40267b.f146614d : C40267b.f146611a;
        String puid = AccountManager.m97946E().m97969F().getPuid();
        if (C26117w.m106867s(puid)) {
            puid = "";
        }
        StringBuilder sb2 = new StringBuilder();
        for (Knowledge2 knowledge2 : knowledgeList) {
            if (knowledge2 != null) {
                sb2.append(knowledge2.f21929id);
                sb2.append(",");
            }
        }
        if (sb2.length() > 0) {
            sb2.deleteCharAt(sb2.length() - 1);
        }
        HashMap map = new HashMap();
        map.put("userid", puid);
        map.put("courseid", courseId);
        if (!C26117w.m106867s(personId)) {
            map.put("cpi", personId);
        }
        map.put("clazzid", clazzId);
        map.put("time", String.valueOf(System.currentTimeMillis()));
        map.put("nodes", sb2.toString());
        map.put("view", "json");
        return ((InterfaceC39266a) new C33346i().m135176k(new f(this.f21936a, owner, callback, knowledgeList)).m135169d(C32535s.a.f125886a, str).m160426g(InterfaceC39266a.class)).m159758e(map);
    }

    /* renamed from: h */
    public LiveData<C32518b<Course2>> m25776h(String url, LifecycleOwner owner, InterfaceC22118e callback) {
        return ((InterfaceC39266a) new C33346i().m135176k(new d(this.f21936a, owner, callback)).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC39266a.class)).m159763j(url);
    }

    /* renamed from: i */
    public LiveData<C32518b<Course2>> m25777i(String personId, String url, LifecycleOwner owner, InterfaceC22118e callback) {
        return ((InterfaceC39266a) new C33346i().m135176k(new e(this.f21936a, owner, callback, true, personId, owner)).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC39266a.class)).m159763j(url);
    }

    /* renamed from: j */
    public LiveData<C32518b<Result<CourseAuthority>>> m25778j(String courseId, String clazzId, String personId, LifecycleOwner owner, InterfaceC22118e callback) {
        HashMap<String, String> map = new HashMap<>();
        map.put("courseId", courseId);
        map.put("clazzId", clazzId);
        map.put("cpi", personId);
        return ((InterfaceC39266a) new C33346i().m135176k(new b(this.f21936a, owner, callback)).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC39266a.class)).m159756c(map);
    }

    /* renamed from: k */
    public LiveData<C32518b<Boolean>> m25779k(String url, LifecycleOwner owner, InterfaceC22118e callback) {
        return ((InterfaceC39266a) new C33346i().m135176k(new k(this.f21936a, owner, callback)).m135169d(C32535s.a.f125888c, C40267b.f146614d).m160426g(InterfaceC39266a.class)).m159764k(url);
    }

    /* renamed from: l */
    public LiveData<C32518b<Boolean>> m25780l(String url, LifecycleOwner owner, InterfaceC22118e callback) {
        return ((InterfaceC39266a) new C33346i().m135176k(new h(this.f21936a, owner, callback)).m135169d(C32535s.a.f125888c, C40267b.f146611a).m160426g(InterfaceC39266a.class)).m159761h(url);
    }

    public C6958b(Context appContext) {
        this.f21936a = appContext;
    }

    /* renamed from: c */
    public LiveData<C32518b<StudentInClazzResult>> m25771c(String puid, String personId, String courseId, String classId, LifecycleOwner owner, InterfaceC22118e callback) {
        String str;
        if (C33960f.m137127c(personId)) {
            str = String.format(C40267b.f146614d + "gas/clazzperson?courseid=%s&clazzid=%s&userid=%s&view=json&fields=clazzid,clazzname", courseId, classId, puid);
        } else {
            str = String.format(C40267b.f146614d + "gas/clazzperson?courseid=%s&clazzid=%s&userid=%s&personid=%s&view=json&fields=clazzid,clazzname", courseId, classId, puid, personId);
        }
        return ((InterfaceC39266a) new C33346i().m135176k(new c(this.f21936a, owner, callback, true, classId, personId, owner)).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC39266a.class)).m159754a(str);
    }
}
