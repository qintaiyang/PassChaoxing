package com.chaoxing.mobile.fanya.persistence;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import ax.C2815a;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.mobile.course.persistence.C11573e;
import com.chaoxing.mobile.fanya.model.CourseBaseResponse;
import com.chaoxing.mobile.study.course.AbstractC22114a;
import com.chaoxing.mobile.study.course.InterfaceC22118e;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.util.C26117w;
import de.C32518b;
import de.C32535s;
import ge.C33346i;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import ml.C37768e;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;
import p746lm.InterfaceC37478d;
import p963tb.C40267b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.fanya.persistence.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C12311e {

    /* renamed from: c */
    public static C12311e f42283c;

    /* renamed from: a */
    public final C11573e f42284a = new C11573e();

    /* renamed from: b */
    public Context f42285b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.persistence.e$a */
    public class a extends AbstractC22114a<Course> {
        public a(Context context, LifecycleOwner owner, InterfaceC22118e callback) {
            super(context, owner, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Course mo25639c(String json) throws IOException {
            return C12311e.this.m47546e(json);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.persistence.e$b */
    public class b extends C2815a<List<Clazz>> {
        public b() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.persistence.e$c */
    public class c extends AbstractC22114a<CourseBaseResponse> {
        public c(Context context, LifecycleOwner owner, InterfaceC22118e callback) {
            super(context, owner, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public CourseBaseResponse mo25639c(String json) throws IOException {
            return (CourseBaseResponse) C41243d.m166798a().m107935r(json, CourseBaseResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.persistence.e$d */
    public class d extends AbstractC22114a<CourseBaseResponse> {
        public d(Context context, LifecycleOwner owner, InterfaceC22118e callback) {
            super(context, owner, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public CourseBaseResponse mo25639c(String json) throws IOException {
            return (CourseBaseResponse) C41243d.m166798a().m107935r(json, CourseBaseResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.persistence.e$e */
    public class e extends AbstractC22114a<CourseBaseResponse> {
        public e(Context context, LifecycleOwner owner, InterfaceC22118e callback) {
            super(context, owner, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public CourseBaseResponse mo25639c(String json) throws IOException {
            return (CourseBaseResponse) C41243d.m166798a().m107935r(json, CourseBaseResponse.class);
        }
    }

    /* renamed from: d */
    public static C12311e m47543d(Context applicationContext) {
        if (f42283c == null) {
            synchronized (C12311e.class) {
                try {
                    if (f42283c == null) {
                        f42283c = new C12311e(applicationContext);
                    }
                } finally {
                }
            }
        }
        return f42283c;
    }

    /* renamed from: b */
    public LiveData<C32518b<CourseBaseResponse>> m47544b(String courseId, String classId, String isfiled, LifecycleOwner owner, InterfaceC22118e callback) {
        return ((InterfaceC37478d) new C33346i().m135176k(new c(this.f42285b, owner, callback)).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154195x0(courseId, classId, isfiled);
    }

    /* renamed from: c */
    public LiveData<C32518b<Course>> m47545c(String courseId, LifecycleOwner owner, InterfaceC22118e callback) {
        return ((InterfaceC37478d) new C33346i().m135176k(new a(this.f42285b, owner, callback)).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154161m(String.format(C40267b.f146614d + "gas/course?id=%s&userid=%s&personid=%s&fields=id,role,name,charge,bbsid,imageurl,chatid,teacherfactor,clazz.fields(id,name,chatid,bbsid,studentcount,invitecode,indexorder).rankid(2)&view=json", courseId, AccountManager.m97946E().m97969F().getPuid(), C37768e.m155323q(this.f42285b).m155333p(AccountManager.m97946E().m97969F().getUid(), courseId)));
    }

    /* renamed from: e */
    public final Course m47546e(String ss2) {
        Course course = null;
        if (C26117w.m106865q(ss2)) {
            return null;
        }
        try {
            JSONArray jSONArrayOptJSONArray = new JSONObject(ss2).optJSONArray("data");
            if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
                return null;
            }
            JSONObject jSONObject = (JSONObject) jSONArrayOptJSONArray.get(0);
            Course course2 = new Course();
            try {
                course2.f23564id = jSONObject.optString("id");
                course2.role = jSONObject.optInt("role");
                course2.bbsid = jSONObject.optString("bbsid");
                course2.name = jSONObject.optString("name");
                course2.charge = jSONObject.optInt("charge");
                course2.imageurl = jSONObject.optString("imageurl");
                course2.teacherfactor = jSONObject.optString("teacherfactor");
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("clazz");
                if (jSONObjectOptJSONObject != null) {
                    Collection<? extends Clazz> arrayList = (List) C41243d.m166798a().m107936s(jSONObjectOptJSONObject.optString("data"), new b().m2969g());
                    if (arrayList == null) {
                        arrayList = new ArrayList<>();
                    }
                    ArrayList<Clazz> arrayList2 = new ArrayList<>();
                    course2.clazzList = arrayList2;
                    arrayList2.addAll(arrayList);
                }
                return course2;
            } catch (JSONException e11) {
                e = e11;
                course = course2;
                e.printStackTrace();
                return course;
            }
        } catch (JSONException e12) {
            e = e12;
        }
    }

    /* renamed from: f */
    public LiveData<C32518b<CourseBaseResponse>> m47547f(String courseId, String classId, LifecycleOwner owner, InterfaceC22118e callback) {
        return ((InterfaceC37478d) new C33346i().m135176k(new e(this.f42285b, owner, callback)).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154164n(courseId, classId, C37768e.m155323q(this.f42285b).m155333p(AccountManager.m97946E().m97969F().getUid(), courseId));
    }

    /* renamed from: g */
    public LiveData<C32518b<CourseBaseResponse>> m47548g(String courseId, String classId, LifecycleOwner owner, InterfaceC22118e callback) {
        return ((InterfaceC37478d) new C33346i().m135176k(new d(this.f42285b, owner, callback)).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154107R0(courseId, classId, C37768e.m155323q(this.f42285b).m155333p(AccountManager.m97946E().m97969F().getUid(), courseId), 0);
    }

    public C12311e(Context context) {
        this.f42285b = context;
    }
}
