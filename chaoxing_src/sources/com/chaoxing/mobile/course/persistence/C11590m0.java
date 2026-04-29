package com.chaoxing.mobile.course.persistence;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.chaoxing.fanya.common.model.C7428a;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.fanya.common.model.Knowledge;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.course.bean.TeacherAssignClazz;
import com.chaoxing.mobile.note.TListData;
import com.chaoxing.mobile.study.course.AbstractC22114a;
import com.chaoxing.mobile.study.course.InterfaceC22118e;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26117w;
import de.C32518b;
import de.C32535s;
import ge.AbstractC33340c;
import ge.C33346i;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import ml.C37768e;
import okhttp3.MultipartBody;
import okhttp3.ResponseBody;
import p684jg.C35143b;
import p684jg.InterfaceC35144c;
import p684jg.InterfaceC35145d;
import p746lm.InterfaceC37478d;
import p963tb.C40267b;
import p963tb.C40268c;
import p983ub.C40492a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.course.persistence.m0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C11590m0 {

    /* renamed from: c */
    public static C11590m0 f39715c;

    /* renamed from: a */
    public C11573e f39716a = new C11573e();

    /* renamed from: b */
    public C37768e f39717b = C37768e.m155323q(C8104e.m30969l().m30979m());

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.m0$a */
    public class a extends AbstractC22114a<TListData<ContactPersonInfo>> {
        public a(Context context, LifecycleOwner owner, InterfaceC22118e callback) {
            super(context, owner, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public TListData<ContactPersonInfo> mo25639c(String json) throws IOException {
            return C11590m0.this.f39716a.m44447o(json);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.m0$b */
    public class b extends AbstractC33340c<Result> {
        public b() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Result mo879a(ResponseBody responseBody) throws IOException {
            return C11590m0.this.f39716a.m44437e(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.m0$c */
    public class c extends AbstractC33340c<Result<List<TeacherAssignClazz>>> {
        public c() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Result<List<TeacherAssignClazz>> mo879a(ResponseBody responseBody) throws IOException {
            return C11590m0.this.f39716a.m44436d(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.m0$d */
    public class d extends AbstractC22114a<Course> {
        public d(Context context, LifecycleOwner owner, InterfaceC22118e callback, boolean verify) {
            super(context, owner, callback, verify);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Course mo25639c(String json) throws IOException {
            return C11590m0.this.f39716a.m44441i(json);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.m0$e */
    public class e extends AbstractC22114a<Course> {
        public e(LifecycleOwner owner, InterfaceC22118e callback) {
            super(owner, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Course mo25639c(String json) throws IOException {
            return C11590m0.this.f39716a.m44448p(json);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.m0$f */
    public class f extends AbstractC22114a<Result> {
        public f(Context context, LifecycleOwner owner, InterfaceC22118e callback) {
            super(context, owner, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Result mo25639c(String json) throws IOException {
            return C11590m0.this.f39716a.m44446n(json);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.m0$g */
    public class g extends AbstractC22114a<Knowledge> {

        /* renamed from: c */
        public final /* synthetic */ C7428a f39724c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(Context context, LifecycleOwner owner, InterfaceC22118e callback, final C7428a val$gearKnowledge) {
            super(context, owner, callback);
            this.f39724c = val$gearKnowledge;
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Knowledge mo25639c(String json) throws IOException {
            return C11590m0.this.f39716a.m44434b(this.f39724c, json);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.m0$h */
    public class h extends AbstractC22114a<Result> {
        public h(Context context, LifecycleOwner owner, InterfaceC22118e callback) {
            super(context, owner, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Result mo25639c(String json) throws IOException {
            return C11590m0.this.f39716a.m44445m(json);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.m0$i */
    public class i extends AbstractC22114a<Result> {
        public i(Context context, LifecycleOwner owner, InterfaceC22118e callback) {
            super(context, owner, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Result mo25639c(String json) throws IOException {
            return C11590m0.this.f39716a.m44443k(json);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.m0$j */
    public class j extends AbstractC22114a<Result> {
        public j(Context context, LifecycleOwner owner, InterfaceC22118e callback) {
            super(context, owner, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Result mo25639c(String json) throws IOException {
            return C11590m0.this.f39716a.m44444l(json);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.m0$k */
    public class k extends AbstractC22114a<Result> {
        public k(Context context, LifecycleOwner owner, InterfaceC22118e callback) {
            super(context, owner, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Result mo25639c(String json) throws IOException {
            return C11590m0.this.f39716a.m44449q(json);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.m0$l */
    public class l extends AbstractC33340c<Result> {
        public l() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Result mo879a(ResponseBody responseBody) throws IOException {
            return C11590m0.this.f39716a.m44440h(responseBody.string());
        }
    }

    /* renamed from: i */
    public static C11590m0 m44589i() {
        if (f39715c == null) {
            synchronized (C11590m0.class) {
                try {
                    if (f39715c == null) {
                        f39715c = new C11590m0();
                    }
                } finally {
                }
            }
        }
        return f39715c;
    }

    /* renamed from: b */
    public LiveData<C32518b<Result>> m44590b(int type, String clazzId, int isprivate, String assigneds) {
        return ((InterfaceC35144c) new C33346i().m135176k(new b()).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC35144c.class)).m139423j(type, clazzId, isprivate, assigneds);
    }

    /* renamed from: c */
    public LiveData<C32518b<Result>> m44591c(String url) {
        return ((InterfaceC35144c) new C33346i().m135176k(new l()).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC35144c.class)).m139430q(url);
    }

    /* renamed from: e */
    public LiveData<C32518b<Knowledge>> m44593e(String courseId, String chapterId, LifecycleOwner owner, InterfaceC22118e callback) {
        String str = String.format(C40267b.f146614d + "gas/knowledge?id=%s&courseid=%s&fields=name,id,card.fields(id,title,cardorder,description)&view=json", chapterId, courseId);
        C7428a c7428a = new C7428a(Knowledge.class);
        if (C40268c.f146635b) {
            str.replace(C40267b.f146611a, C40267b.f146614d);
        }
        return ((InterfaceC37478d) new C33346i().m135176k(new g(C8104e.m30969l().m30979m(), owner, callback, c7428a)).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154098O0(str);
    }

    /* renamed from: g */
    public LiveData<C32518b<Course>> m44595g(String courseId, String personId, LifecycleOwner owner, boolean verify, InterfaceC22118e callback) {
        StringBuilder sb2 = new StringBuilder(C40492a.f147820b);
        sb2.append("course?id=");
        sb2.append(courseId);
        if (!C26117w.m106867s(personId)) {
            sb2.append("&personid=");
            sb2.append(personId);
        }
        sb2.append("&fields=");
        sb2.append("id,name,bulletformat,mappingcourseid,imageurl,teacherfactor,unfinishedJobcount,jobcount,state,knowledge.fields(id,optype,name,indexOrder,parentnodeid,status,layer,label,jobcount).ut(t).judgeTecherIsHidden(1)");
        sb2.append("&view=json");
        if (C40268c.f146635b) {
            sb2.replace(0, C40267b.f146611a.length(), C40267b.f146614d);
        }
        return ((InterfaceC35145d) new C33346i().m135176k(new d(C8104e.m30969l().m30979m(), owner, callback, verify)).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC35145d.class)).m139445f(sb2.toString());
    }

    /* renamed from: j */
    public LiveData<C32518b<Result>> m44597j(String apiUrl, HashMap<String, Object> map, LifecycleOwner owner, InterfaceC22118e callback) {
        return ((InterfaceC37478d) new C33346i().m135176k(new h(C8104e.m30969l().m30979m(), owner, callback)).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154083J0(apiUrl, map);
    }

    /* renamed from: k */
    public LiveData<C32518b<TListData<ContactPersonInfo>>> m44598k(String url, LifecycleOwner owner, InterfaceC22118e callback) {
        return ((InterfaceC35144c) new C33346i().m135176k(new a(C8104e.m30969l().m30979m(), owner, callback)).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC35144c.class)).m139425l(url);
    }

    /* renamed from: l */
    public LiveData<C32518b<Result>> m44599l(String apiUrl, HashMap<String, Object> map, LifecycleOwner owner, InterfaceC22118e callback) {
        return ((InterfaceC37478d) new C33346i().m135176k(new j(C8104e.m30969l().m30979m(), owner, callback)).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154083J0(apiUrl, map);
    }

    /* renamed from: m */
    public LiveData<C32518b<Result>> m44600m(String apiUrl, HashMap<String, Object> map, LifecycleOwner owner, InterfaceC22118e callback) {
        return ((InterfaceC37478d) new C33346i().m135176k(new f(C8104e.m30969l().m30979m(), owner, callback)).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154083J0(apiUrl, map);
    }

    /* renamed from: n */
    public LiveData<C32518b<Result>> m44601n(MultipartBody body, LifecycleOwner owner, InterfaceC22118e callback) {
        return ((InterfaceC37478d) new C33346i().m135176k(new k(C8104e.m30969l().m30979m(), owner, callback)).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154125a(body);
    }

    /* renamed from: d */
    public LiveData<C32518b<Result>> m44592d(String courseId, String chapterId, LifecycleOwner owner, InterfaceC22118e callback) {
        return ((InterfaceC37478d) new C33346i().m135176k(new i(C8104e.m30969l().m30979m(), owner, callback)).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154072F1(C40492a.m164799m(courseId, chapterId));
    }

    /* renamed from: f */
    public LiveData<C32518b<Result<List<TeacherAssignClazz>>>> m44594f(String courseId, int page, int pageSize) {
        return ((InterfaceC35144c) new C33346i().m135176k(new c()).m135169d(C32535s.a.f125887b, C40267b.f146614d).m160426g(InterfaceC35144c.class)).m139426m(courseId, page, pageSize, C37768e.m155323q(C8104e.m30969l().m30979m()).m155333p(AccountManager.m97946E().m97969F().getUid(), courseId), 1);
    }

    /* renamed from: h */
    public LiveData<C32518b<Course>> m44596h(String courseId, String unitId, String personId, LifecycleOwner owner, InterfaceC22118e callback) {
        return ((InterfaceC35145d) new C33346i().m135176k(new e(owner, callback)).m135169d(C32535s.a.f125886a, C40267b.f146629s).m160426g(InterfaceC35145d.class)).m139445f(C35143b.m139384i(courseId, unitId, personId));
    }
}
