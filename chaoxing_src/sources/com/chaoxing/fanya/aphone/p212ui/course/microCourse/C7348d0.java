package com.chaoxing.fanya.aphone.p212ui.course.microCourse;

import ae.C0133a;
import android.app.Application;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.chaoxing.fanya.aphone.p212ui.course.microCourse.data.KnowledgeGraphNode;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.fanya.CourseAuthority;
import com.chaoxing.mobile.fanya.model.CourseBaseResponse;
import com.chaoxing.mobile.study.course.AbstractC22114a;
import com.chaoxing.mobile.study.course.InterfaceC22118e;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26117w;
import de.C32518b;
import de.C32535s;
import ge.C33346i;
import java.io.IOException;
import java.util.HashMap;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;
import p678j9.C35095f;
import p678j9.C35109t;
import p684jg.InterfaceC35145d;
import p746lm.InterfaceC37478d;
import p951t.C40111a;
import p963tb.C40267b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.fanya.aphone.ui.course.microCourse.d0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public final class C7348d0 {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.microCourse.d0$a */
    public static final class a extends AbstractC22114a<CourseAuthority> {

        /* renamed from: c */
        public final /* synthetic */ C7348d0 f23412c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(LifecycleOwner lifecycleOwner, InterfaceC22118e interfaceC22118e, C7348d0 c7348d0, Application application) {
            super(application, lifecycleOwner, interfaceC22118e);
            this.f23412c = c7348d0;
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public CourseAuthority mo25639c(String json) throws IOException {
            C35645f0.m144276p(json, "json");
            return this.f23412c.m27397f(json);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.microCourse.d0$b */
    public static final class b extends AbstractC22114a<Result<String>> {
        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Result<String> mo25639c(String json) throws IOException {
            C35645f0.m144276p(json, "json");
            Result<String> result = new Result<>();
            JSONObject jSONObject = new JSONObject(json);
            if (jSONObject.optInt("result") == 1) {
                result.setStatus(1);
                result.setResult(1);
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                result.setData(jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("nodeId") : null);
            }
            return result;
        }

        public b(LifecycleOwner lifecycleOwner, InterfaceC22118e interfaceC22118e, Application application) {
            super(application, lifecycleOwner, interfaceC22118e);
        }
    }

    @NotNull
    /* renamed from: b */
    public final LiveData<C35109t<CourseBaseResponse<KnowledgeGraphNode>>> m27393b(@NotNull String cpi, @NotNull String courseId, @NotNull String clazzId, @NotNull String topicId) {
        C35645f0.m144276p(cpi, "cpi");
        C35645f0.m144276p(courseId, "courseId");
        C35645f0.m144276p(clazzId, "clazzId");
        C35645f0.m144276p(topicId, "topicId");
        HashMap<String, String> map = new HashMap<>();
        map.put("courseid", courseId);
        map.put("clazzid", clazzId);
        map.put("topicId", topicId);
        map.put("cpi", cpi);
        map.put("ut", "t");
        map.put("modelId", "0");
        LiveData<C35109t<CourseBaseResponse<KnowledgeGraphNode>>> liveDataM139456q = ((InterfaceC35145d) C35095f.m139223e(C40267b.f146630t).m140462o(InterfaceC35145d.class)).m139456q(map);
        C35645f0.m144275o(liveDataM139456q, "checkKnowledgeGraphPreOrNext(...)");
        return liveDataM139456q;
    }

    /* renamed from: c */
    public final CourseAuthority m27394c() {
        CourseAuthority courseAuthority = new CourseAuthority();
        courseAuthority.setPaperlibrary(1);
        courseAuthority.setActivity(1);
        courseAuthority.setExamine(1);
        courseAuthority.setCourseData(1);
        courseAuthority.setQbank(1);
        courseAuthority.setPiyueexam(1);
        courseAuthority.setFetchQbankQuestion(1);
        courseAuthority.setPiyuework(1);
        courseAuthority.setClazzManage(1);
        courseAuthority.setEditchapter(1);
        courseAuthority.setEditCoursedata(1);
        courseAuthority.setEditwork(1);
        courseAuthority.setEditExamRelation(1);
        courseAuthority.setTeamteacherManage(1);
        courseAuthority.setNotice(1);
        courseAuthority.setScoreWeightManage(1);
        courseAuthority.setHomework(1);
        courseAuthority.setEditQbankQuestion(1);
        courseAuthority.setEditWorkRelation(1);
        courseAuthority.setCoursereuse(1);
        courseAuthority.setWorklibrary(1);
        courseAuthority.setEditexam(1);
        courseAuthority.setDownloadCoursedata(1);
        courseAuthority.setEditexam(1);
        courseAuthority.setCourseManage(1);
        courseAuthority.setCourseset(1);
        courseAuthority.setInformation(1);
        courseAuthority.setAllowedUsePpt(1);
        courseAuthority.setStatistics(1);
        courseAuthority.setDiscuss(1);
        courseAuthority.setAllowedExportQuestion(1);
        return courseAuthority;
    }

    @NotNull
    /* renamed from: d */
    public final LiveData<C32518b<CourseAuthority>> m27395d(@NotNull String personId, @NotNull String courseId, @NotNull String clazzId, @NotNull String isMicroCourse, @NotNull String topicId, @Nullable LifecycleOwner lifecycleOwner, @Nullable InterfaceC22118e interfaceC22118e) {
        C35645f0.m144276p(personId, "personId");
        C35645f0.m144276p(courseId, "courseId");
        C35645f0.m144276p(clazzId, "clazzId");
        C35645f0.m144276p(isMicroCourse, "isMicroCourse");
        C35645f0.m144276p(topicId, "topicId");
        HashMap map = new HashMap();
        map.put("courseId", courseId);
        map.put("clazzId", clazzId);
        map.put("cpi", personId);
        map.put("isMicroCourse", isMicroCourse);
        map.put("topicId", topicId);
        LiveData<C32518b<CourseAuthority>> liveDataM154114U0 = ((InterfaceC37478d) new C33346i().m135176k(new a(lifecycleOwner, interfaceC22118e, this, C8104e.m30969l().m30979m())).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154114U0(courseId, "", AccountManager.m97946E().m97969F().getPuid(), C40111a.f146200j, "json");
        C35645f0.m144275o(liveDataM154114U0, "getCourseAuthorityUrl(...)");
        return liveDataM154114U0;
    }

    @NotNull
    /* renamed from: e */
    public final LiveData<C32518b<Result<String>>> m27396e(@NotNull String personId, @NotNull String courseId, @NotNull String clazzId, @NotNull String topicId, @Nullable LifecycleOwner lifecycleOwner, @Nullable InterfaceC22118e interfaceC22118e) {
        C35645f0.m144276p(personId, "personId");
        C35645f0.m144276p(courseId, "courseId");
        C35645f0.m144276p(clazzId, "clazzId");
        C35645f0.m144276p(topicId, "topicId");
        HashMap<String, String> map = new HashMap<>();
        map.put("courseId", courseId);
        map.put("clazzId", clazzId);
        map.put("topicId", topicId);
        map.put("cpi", personId);
        map.put("ut", "t");
        LiveData<C32518b<Result<String>>> liveDataM139453n = ((InterfaceC35145d) new C33346i().m135176k(new b(lifecycleOwner, interfaceC22118e, C8104e.m30969l().m30979m())).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC35145d.class)).m139453n(map);
        C35645f0.m144275o(liveDataM139453n, "getKnowledgeGraphData(...)");
        return liveDataM139453n;
    }

    /* renamed from: f */
    public final CourseAuthority m27397f(String str) {
        if (C26117w.m106865q(str)) {
            return m27394c();
        }
        try {
            if (new JSONObject(str).optBoolean("status")) {
                CourseAuthority courseAuthority = (CourseAuthority) C0133a.m637b(str, CourseAuthority.class);
                if (courseAuthority == null) {
                    return m27394c();
                }
                return courseAuthority;
            }
            return m27394c();
        } catch (JSONException e11) {
            e11.printStackTrace();
            return m27394c();
        }
    }
}
