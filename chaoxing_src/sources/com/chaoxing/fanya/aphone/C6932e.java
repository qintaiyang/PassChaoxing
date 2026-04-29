package com.chaoxing.fanya.aphone;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.Nullable;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import ax.C2815a;
import com.chaoxing.fanya.aphone.p212ui.chapter.detail.bean.ClazzParams;
import com.chaoxing.fanya.aphone.p212ui.chapter.detail.bean.CourseParams;
import com.chaoxing.fanya.aphone.p212ui.chapter.detail.p213ui.ChapterDetailActivity;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.mobile.C8528c;
import com.chaoxing.mobile.study.course.AbstractC22114a;
import com.chaoxing.mobile.study.course.InterfaceC22118e;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.model.UnitConfigInfo;
import com.fanzhou.util.C26117w;
import com.rongkecloud.chat.p437db.table.ChatTableChatsProperty;
import de.C32518b;
import de.C32535s;
import ge.C33346i;
import ie.C33960f;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import ml.C37768e;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p011aa.C0117a;
import p1063wv.C41243d;
import p808ob.InterfaceC38124a;
import p963tb.C40267b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.fanya.aphone.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6932e {

    /* renamed from: a */
    public static final String f21831a = "sp_clazz_course";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.e$a */
    public class a extends AbstractC22114a<Course> {

        /* renamed from: c */
        public final /* synthetic */ Context f21832c;

        /* renamed from: d */
        public final /* synthetic */ String f21833d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context, LifecycleOwner owner, InterfaceC22118e callback, boolean verify, final Context val$context, final String val$personId) {
            super(context, owner, callback, verify);
            this.f21832c = val$context;
            this.f21833d = val$personId;
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Course mo25639c(String json) throws IOException {
            return C6932e.m25638t((LifecycleOwner) this.f21832c, this.f21833d, json);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.e$b */
    public class b extends C2815a<List<Clazz>> {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.e$c */
    public class c implements Observer<C32518b<Course>> {

        /* renamed from: a */
        public final /* synthetic */ Observer f21834a;

        public c(final Observer val$observer) {
            this.f21834a = val$observer;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Course> apiResponse) {
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    this.f21834a.onChanged(apiResponse.f125855c);
                } else if (apiResponse.m132373d()) {
                    this.f21834a.onChanged(null);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.e$d */
    public class d implements InterfaceC22118e {

        /* renamed from: a */
        public final /* synthetic */ Context f21835a;

        /* renamed from: b */
        public final /* synthetic */ String f21836b;

        /* renamed from: c */
        public final /* synthetic */ Observer f21837c;

        public d(final Context val$context, final String val$courseId, final Observer val$observer) {
            this.f21835a = val$context;
            this.f21836b = val$courseId;
            this.f21837c = val$observer;
        }

        @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
        /* renamed from: a */
        public void mo25642a() {
            C6932e.m25628j(this.f21835a, this.f21836b, this.f21837c);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.e$e */
    public class e extends AbstractC22114a<Course> {

        /* renamed from: c */
        public final /* synthetic */ Context f21838c;

        /* renamed from: d */
        public final /* synthetic */ String f21839d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Context context, LifecycleOwner owner, InterfaceC22118e callback, final Context val$context, final String val$personId) {
            super(context, owner, callback);
            this.f21838c = val$context;
            this.f21839d = val$personId;
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Course mo25639c(String json) throws IOException {
            return C6932e.m25638t((LifecycleOwner) this.f21838c, this.f21839d, json);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.e$f */
    public class f implements Observer<C32518b<Clazz>> {

        /* renamed from: a */
        public final /* synthetic */ Observer f21840a;

        public f(final Observer val$observer) {
            this.f21840a = val$observer;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Clazz> apiResponse) {
            if (apiResponse.m132375f()) {
                return;
            }
            if (apiResponse.m132376g()) {
                this.f21840a.onChanged(apiResponse.f125855c);
            } else {
                apiResponse.m132373d();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.e$g */
    public class g implements InterfaceC22118e {

        /* renamed from: a */
        public final /* synthetic */ Context f21841a;

        /* renamed from: b */
        public final /* synthetic */ String f21842b;

        /* renamed from: c */
        public final /* synthetic */ LifecycleOwner f21843c;

        /* renamed from: d */
        public final /* synthetic */ Observer f21844d;

        public g(final Context val$context, final String val$clazzId, final LifecycleOwner val$owner, final Observer val$observer) {
            this.f21841a = val$context;
            this.f21842b = val$clazzId;
            this.f21843c = val$owner;
            this.f21844d = val$observer;
        }

        @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
        /* renamed from: a */
        public void mo25642a() {
            C6932e.m25624f(this.f21841a, this.f21842b, this.f21843c, this.f21844d);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.e$i */
    public class i extends C2815a<List<Course>> {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.e$j */
    public class j implements Observer<C32518b<Course>> {

        /* renamed from: a */
        public final /* synthetic */ Observer f21845a;

        public j(final Observer val$observer) {
            this.f21845a = val$observer;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Course> apiResponse) {
            if (apiResponse.m132375f()) {
                return;
            }
            if (apiResponse.m132376g()) {
                this.f21845a.onChanged(apiResponse.f125855c);
            } else {
                apiResponse.m132373d();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.e$k */
    public class k implements InterfaceC22118e {

        /* renamed from: a */
        public final /* synthetic */ Context f21846a;

        /* renamed from: b */
        public final /* synthetic */ String f21847b;

        /* renamed from: c */
        public final /* synthetic */ LifecycleOwner f21848c;

        /* renamed from: d */
        public final /* synthetic */ Observer f21849d;

        public k(final Context val$context, final String val$courseId, final LifecycleOwner val$owner, final Observer val$observer) {
            this.f21846a = val$context;
            this.f21847b = val$courseId;
            this.f21848c = val$owner;
            this.f21849d = val$observer;
        }

        @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
        /* renamed from: a */
        public void mo25642a() {
            C6932e.m25629k(this.f21846a, this.f21847b, this.f21848c, this.f21849d);
        }
    }

    /* renamed from: k */
    public static void m25629k(Context context, String courseId, LifecycleOwner owner, Observer<Course> observer) {
        m25630l(context, courseId, owner, false, observer);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.e$h */
    public class h extends AbstractC22114a<Clazz> {
        public h(Context context, LifecycleOwner owner, InterfaceC22118e callback) {
            super(context, owner, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Clazz mo25639c(String json) throws IOException {
            return C6932e.m25637s(json);
        }
    }

    /* renamed from: c */
    public static Clazz m25621c(ClazzParams clazzParams) {
        if (clazzParams == null) {
            return null;
        }
        Clazz clazz = new Clazz();
        clazz.f23564id = clazzParams.getId();
        clazz.name = clazzParams.getName();
        clazz.bbsid = clazzParams.getBbsId();
        clazz.chatid = clazzParams.getChatid();
        clazz.isfiled = clazzParams.getIsFiled();
        clazz.state = clazzParams.getClazzState();
        return clazz;
    }

    /* renamed from: d */
    public static ArrayList<Clazz> m25622d(Course mCourse) {
        ArrayList<Clazz> arrayList = new ArrayList<>();
        if (mCourse != null) {
            Iterator<Clazz> it = mCourse.clazzList.iterator();
            while (it.hasNext()) {
                Clazz next = it.next();
                Clazz clazz = new Clazz();
                clazz.f23564id = next.f23564id;
                clazz.name = next.name;
                clazz.chatid = next.chatid;
                clazz.bbsid = next.bbsid;
                arrayList.add(clazz);
            }
        }
        return arrayList;
    }

    /* renamed from: e */
    public static ClazzParams m25623e(Clazz clazz) {
        if (clazz == null) {
            return null;
        }
        ClazzParams clazzParams = new ClazzParams();
        clazzParams.setBbsId(clazz.bbsid);
        clazzParams.setChatid(clazz.chatid);
        clazzParams.setId(clazz.f23564id);
        clazzParams.setName(clazz.name);
        clazzParams.setIsFiled(clazz.isfiled);
        clazzParams.setClazzState(clazz.state);
        return clazzParams;
    }

    /* renamed from: g */
    public static Course m25625g(CourseParams courseParams) {
        if (courseParams == null) {
            return null;
        }
        Course course = new Course();
        course.f23564id = courseParams.getCourseId();
        course.name = courseParams.getCourseName();
        course.isMirror = courseParams.getMirror();
        course.app = courseParams.getApp();
        return course;
    }

    /* renamed from: h */
    public static Course m25626h(Course originalCourse) {
        if (originalCourse == null) {
            return null;
        }
        Course course = new Course();
        course.f23564id = originalCourse.f23564id;
        course.name = originalCourse.name;
        course.app = originalCourse.app;
        course.bulletformat = originalCourse.bulletformat;
        course.imageurl = originalCourse.imageurl;
        course.teacherfactor = originalCourse.teacherfactor;
        course.role = originalCourse.role;
        return course;
    }

    /* renamed from: i */
    public static Course m25627i(String courseId) {
        Course course = new Course();
        course.f23564id = courseId;
        return course;
    }

    /* renamed from: l */
    public static void m25630l(Context context, String courseId, LifecycleOwner owner, boolean verify, Observer<Course> observer) {
        m25631m(context, courseId, "", 0, owner, verify, observer);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: m */
    public static void m25631m(Context context, String courseId, String fid, int isMirror, LifecycleOwner owner, boolean verify, Observer<Course> observer) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        String strM155333p = C37768e.m155323q(context).m155333p(AccountManager.m97946E().m97969F().getUid(), courseId);
        if (isMirror == 1) {
            if (C26117w.m106852d("0", fid) || C26117w.m106865q(fid)) {
                C8528c.m32295b();
            } else {
                C8528c.m32296c(fid);
            }
        }
        ((InterfaceC38124a) new C33346i().m135176k(new a(context, owner, new k(context, courseId, owner, observer), verify, context, strM155333p)).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC38124a.class)).m156929a(String.format(C40267b.f146614d + "gas/course?id=%s&userid=%s&personid=%s&fields=id,charge,name,teacherfactor,bbsid,role,imageurl,clazz.fields(id,name,chatid,bbsid,studentcount,invitecode).rankid(2)&view=json", courseId, puid, strM155333p)).observe((LifecycleOwner) context, new j(observer));
    }

    /* renamed from: n */
    public static CourseParams m25632n(Course course) {
        if (course == null) {
            return null;
        }
        CourseParams courseParams = new CourseParams();
        courseParams.setCourseId(course.f23564id);
        courseParams.setCourseName(course.name);
        courseParams.setMirror(course.isMirror);
        courseParams.setFid(course.fid);
        courseParams.setApp(course.app);
        return courseParams;
    }

    /* renamed from: p */
    public static Course m25634p(Course originalCourse) {
        if (originalCourse == null) {
            return null;
        }
        Course course = new Course();
        course.f23564id = originalCourse.f23564id;
        course.app = originalCourse.app;
        course.name = originalCourse.name;
        course.bulletformat = originalCourse.bulletformat;
        course.imageurl = originalCourse.imageurl;
        course.teacherfactor = originalCourse.teacherfactor;
        course.role = originalCourse.role;
        course.clazzList = originalCourse.clazzList;
        return course;
    }

    /* renamed from: r */
    public static void m25636r(Context context, String chapterId, String courseId, int isMirror, String fid, String from, String clazzId) {
        try {
            Intent intent = new Intent(context, (Class<?>) ChapterDetailActivity.class);
            intent.putExtra("knowledgeId", chapterId);
            intent.putExtra("clazzId", clazzId);
            intent.putExtra("courseId", courseId);
            intent.putExtra("comefrom", from);
            intent.putExtra("isMirror", isMirror);
            intent.putExtra("fid", fid);
            if (!Activity.class.isInstance(context)) {
                intent.addFlags(268435456);
            }
            context.startActivity(intent);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: s */
    public static Clazz m25637s(String ss2) {
        List list;
        Clazz clazz = null;
        if (C26117w.m106865q(ss2)) {
            return null;
        }
        try {
            JSONArray jSONArrayOptJSONArray = new JSONObject(ss2).optJSONArray("data");
            if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
                return null;
            }
            JSONObject jSONObject = (JSONObject) jSONArrayOptJSONArray.get(0);
            Clazz clazz2 = new Clazz();
            try {
                clazz2.f23564id = jSONObject.optString("id");
                clazz2.chatid = jSONObject.optString(ChatTableChatsProperty.CHAT_ID);
                clazz2.bbsid = jSONObject.optString("bbsid");
                clazz2.name = jSONObject.optString("name");
                clazz2.isfiled = jSONObject.optInt("isfiled");
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("course");
                if (jSONObjectOptJSONObject == null || (list = (List) C41243d.m166798a().m107936s(jSONObjectOptJSONObject.optString("data"), new i().m2969g())) == null || list.size() <= 0) {
                    return clazz2;
                }
                clazz2.course = (Course) list.get(0);
                return clazz2;
            } catch (JSONException e11) {
                e = e11;
                clazz = clazz2;
                e.printStackTrace();
                return clazz;
            }
        } catch (JSONException e12) {
            e = e12;
        }
    }

    /* renamed from: t */
    public static Course m25638t(LifecycleOwner owner, String personId, String ss2) {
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
                course2.description = jSONObject.optString("description");
                course2.imageurl = jSONObject.optString("imageurl");
                course2.infocontent = jSONObject.optString("infocontent");
                course2.charge = jSONObject.optInt("charge");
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

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: f */
    public static void m25624f(Context context, String clazzId, LifecycleOwner owner, Observer<Clazz> observer) {
        AccountManager.m97946E().m97969F().getPuid();
        ((InterfaceC38124a) new C33346i().m135176k(new h(context, owner, new g(context, clazzId, owner, observer))).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC38124a.class)).m156933e(String.format(C40267b.f146614d + "gas/clazz?id=%s&personid=%s&fields=id,bbsid,chatid,name,isfiled,course.fields(id,name,teacherfactor,imageurl,belongschoolid,description)&view=json", clazzId, C37768e.m155323q(context).m155333p(AccountManager.m97946E().m97969F().getUid(), clazzId))).observe((LifecycleOwner) context, new f(observer));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: j */
    public static void m25628j(Context context, String courseId, Observer<Course> observer) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        String strM155333p = C37768e.m155323q(context).m155333p(AccountManager.m97946E().m97969F().getUid(), courseId);
        ((InterfaceC38124a) new C33346i().m135176k(new e(context, null, new d(context, courseId, observer), context, strM155333p)).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC38124a.class)).m156929a(String.format(C40267b.f146614d + "gas/course?id=%s&userid=%s&personid=%s&fields=role,bbsid,teacherfactor,id,infocontent,name,imageurl&isteachcourse=true&view=json", courseId, puid, strM155333p)).observe((LifecycleOwner) context, new c(observer));
    }

    /* renamed from: o */
    public static CourseParams m25633o(String id2, String name, int isMirror, String fid) {
        if (C26117w.m106867s(id2)) {
            return null;
        }
        CourseParams courseParams = new CourseParams();
        courseParams.setCourseId(id2);
        courseParams.setCourseName(name);
        courseParams.setMirror(isMirror);
        return courseParams;
    }

    /* renamed from: q */
    public static boolean m25635q(String fid) {
        if (C0117a.m582d(fid) && AccountManager.m97946E().m97997T() != null) {
            fid = AccountManager.m97946E().m97997T().getFid() + "";
        }
        List<UnitConfigInfo> unitConfigInfos = AccountManager.m97946E().m97969F().getUnitConfigInfos();
        if (C33960f.m137141q(unitConfigInfos)) {
            Iterator<UnitConfigInfo> it = unitConfigInfos.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                UnitConfigInfo next = it.next();
                if (next.getMirror() != null) {
                    if (Objects.equals(fid, next.getFid() + "")) {
                        if (next.getMirror().getIsnewmooc() == 1) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }
}
