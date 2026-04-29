package com.chaoxing.fanya.aphone.p212ui.course.microCourse;

import android.app.Application;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.chaoxing.fanya.aphone.p212ui.chapter.detail.persistence.C6957a;
import com.chaoxing.fanya.aphone.p212ui.course.microCourse.data.KnowledgeGraphNode;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.fanya.CourseAuthority;
import com.chaoxing.mobile.fanya.model.CourseBaseResponse;
import com.chaoxing.mobile.study.course.AbstractC22114a;
import com.chaoxing.mobile.study.course.InterfaceC22118e;
import com.fanzhou.loader.Result;
import de.C32518b;
import de.C32535s;
import ge.C33346i;
import java.io.IOException;
import java.util.HashMap;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;
import p678j9.C35095f;
import p678j9.C35109t;
import p684jg.InterfaceC35145d;
import p963tb.C40267b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.fanya.aphone.ui.course.microCourse.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public final class C7362n {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.microCourse.n$a */
    public static final class a extends AbstractC22114a<Result<CourseAuthority>> {
        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Result<CourseAuthority> mo25639c(String json) throws IOException {
            C35645f0.m144276p(json, "json");
            return new C6957a().m25765d(json);
        }

        public a(LifecycleOwner lifecycleOwner, InterfaceC22118e interfaceC22118e, Application application) {
            super(application, lifecycleOwner, interfaceC22118e);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.microCourse.n$b */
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
    /* renamed from: a */
    public final LiveData<C35109t<CourseBaseResponse<KnowledgeGraphNode>>> m27402a(@NotNull String cpi, @NotNull String courseId, @NotNull String clazzId, @NotNull String topicId) {
        C35645f0.m144276p(cpi, "cpi");
        C35645f0.m144276p(courseId, "courseId");
        C35645f0.m144276p(clazzId, "clazzId");
        C35645f0.m144276p(topicId, "topicId");
        HashMap<String, String> map = new HashMap<>();
        map.put("courseid", courseId);
        map.put("clazzid", clazzId);
        map.put("topicId", topicId);
        map.put("cpi", cpi);
        map.put("ut", "s");
        map.put("modelId", "0");
        LiveData<C35109t<CourseBaseResponse<KnowledgeGraphNode>>> liveDataM139456q = ((InterfaceC35145d) C35095f.m139223e(C40267b.f146630t).m140462o(InterfaceC35145d.class)).m139456q(map);
        C35645f0.m144275o(liveDataM139456q, "checkKnowledgeGraphPreOrNext(...)");
        return liveDataM139456q;
    }

    @NotNull
    /* renamed from: b */
    public final LiveData<C32518b<Result<CourseAuthority>>> m27403b(@NotNull String personId, @NotNull String courseId, @NotNull String clazzId, @NotNull String isMicroCourse, @NotNull String topicId, @Nullable LifecycleOwner lifecycleOwner, @Nullable InterfaceC22118e interfaceC22118e) {
        C35645f0.m144276p(personId, "personId");
        C35645f0.m144276p(courseId, "courseId");
        C35645f0.m144276p(clazzId, "clazzId");
        C35645f0.m144276p(isMicroCourse, "isMicroCourse");
        C35645f0.m144276p(topicId, "topicId");
        HashMap<String, String> map = new HashMap<>();
        map.put("courseId", courseId);
        map.put("clazzId", clazzId);
        map.put("cpi", personId);
        map.put("isMicroCourse", isMicroCourse);
        map.put("topicId", topicId);
        LiveData<C32518b<Result<CourseAuthority>>> liveDataM139442c = ((InterfaceC35145d) new C33346i().m135176k(new a(lifecycleOwner, interfaceC22118e, C8104e.m30969l().m30979m())).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC35145d.class)).m139442c(map);
        C35645f0.m144275o(liveDataM139442c, "getCourseAuthority(...)");
        return liveDataM139442c;
    }

    @NotNull
    /* renamed from: c */
    public final LiveData<C32518b<Result<String>>> m27404c(@NotNull String personId, @NotNull String courseId, @NotNull String clazzId, @NotNull String topicId, @Nullable LifecycleOwner lifecycleOwner, @Nullable InterfaceC22118e interfaceC22118e) {
        C35645f0.m144276p(personId, "personId");
        C35645f0.m144276p(courseId, "courseId");
        C35645f0.m144276p(clazzId, "clazzId");
        C35645f0.m144276p(topicId, "topicId");
        HashMap<String, String> map = new HashMap<>();
        map.put("courseId", courseId);
        map.put("clazzId", clazzId);
        map.put("topicId", topicId);
        map.put("cpi", personId);
        LiveData<C32518b<Result<String>>> liveDataM139453n = ((InterfaceC35145d) new C33346i().m135176k(new b(lifecycleOwner, interfaceC22118e, C8104e.m30969l().m30979m())).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC35145d.class)).m139453n(map);
        C35645f0.m144275o(liveDataM139453n, "getKnowledgeGraphData(...)");
        return liveDataM139453n;
    }
}
