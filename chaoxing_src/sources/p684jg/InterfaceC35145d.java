package p684jg;

import androidx.lifecycle.LiveData;
import com.chaoxing.fanya.aphone.p212ui.course.microCourse.data.KnowledgeGraphNode;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.fanya.common.model.Knowledge;
import com.chaoxing.mobile.course.bean.StudentInClazzResult;
import com.chaoxing.mobile.fanya.CourseAuthority;
import com.chaoxing.mobile.fanya.HomeworkInfo;
import com.chaoxing.mobile.fanya.model.CourseBaseResponse;
import com.fanzhou.loader.Result;
import com.fanzhou.p294to.TDataListOld;
import de.C32518b;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p678j9.C35109t;
import p983ub.C40493b;
import retrofit2.InterfaceC39530d;
import t80.InterfaceC40240d;
import t80.InterfaceC40241e;
import t80.InterfaceC40242f;
import t80.InterfaceC40251o;
import t80.InterfaceC40256t;
import t80.InterfaceC40257u;
import t80.InterfaceC40261y;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: jg.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public interface InterfaceC35145d {
    @InterfaceC40242f
    /* renamed from: a */
    LiveData<C32518b<StudentInClazzResult>> m139440a(@InterfaceC40261y String url);

    @InterfaceC40242f
    /* renamed from: b */
    LiveData<C32518b<Result>> m139441b(@InterfaceC40261y String url);

    @InterfaceC40242f("course/phone/get-course-setting")
    /* renamed from: c */
    LiveData<C32518b<Result<CourseAuthority>>> m139442c(@InterfaceC40257u HashMap<String, String> map);

    @InterfaceC40242f
    /* renamed from: d */
    LiveData<C32518b<C40493b>> m139443d(@InterfaceC40261y String url);

    @InterfaceC40242f
    /* renamed from: e */
    LiveData<C32518b<Clazz>> m139444e(@InterfaceC40261y String url);

    @InterfaceC40242f
    /* renamed from: f */
    LiveData<C32518b<Course>> m139445f(@InterfaceC40261y String url);

    @InterfaceC40242f
    /* renamed from: g */
    LiveData<C32518b<Result>> m139446g(@InterfaceC40261y String url);

    @InterfaceC40242f
    /* renamed from: h */
    LiveData<C32518b<Result>> m139447h(@InterfaceC40261y String url);

    @InterfaceC40251o("ppt/taskAPI/addIosUnintForStu")
    @InterfaceC40241e
    /* renamed from: i */
    InterfaceC39530d<String> m139448i(@InterfaceC40240d Map<String, String> params);

    @InterfaceC40242f
    /* renamed from: j */
    LiveData<C32518b<Result>> m139449j(@InterfaceC40261y String url);

    @InterfaceC40242f
    /* renamed from: k */
    LiveData<C32518b<TDataListOld<HomeworkInfo>>> m139450k(@InterfaceC40261y String url);

    @InterfaceC40242f
    /* renamed from: l */
    LiveData<C32518b<Result>> m139451l(@InterfaceC40261y String url);

    @InterfaceC40242f
    /* renamed from: m */
    InterfaceC39530d<String> m139452m(@InterfaceC40261y String url);

    @InterfaceC40242f("course/phone/micro-course-node-info")
    /* renamed from: n */
    LiveData<C32518b<Result<String>>> m139453n(@InterfaceC40257u HashMap<String, String> map);

    @InterfaceC40242f
    /* renamed from: o */
    LiveData<C32518b<String>> m139454o(@InterfaceC40261y String url);

    @InterfaceC40242f
    /* renamed from: p */
    LiveData<C32518b<Result>> m139455p(@InterfaceC40261y String url);

    @InterfaceC40242f("study-knowledge/wk/preNext")
    /* renamed from: q */
    LiveData<C35109t<CourseBaseResponse<KnowledgeGraphNode>>> m139456q(@InterfaceC40257u HashMap<String, String> map);

    @InterfaceC40242f("phone/moocAnalysis/coursedetails-std-client")
    /* renamed from: r */
    LiveData<C32518b<Result>> m139457r(@InterfaceC40256t("courseId") String courseId, @InterfaceC40256t("classId") String clazzId, @InterfaceC40256t("cpi") String cpi, @InterfaceC40256t("view") String view);

    @InterfaceC40251o("job/myjobsnodesmap")
    @InterfaceC40241e
    /* renamed from: s */
    LiveData<C32518b<List<Knowledge>>> m139458s(@InterfaceC40240d Map<String, String> params);

    @InterfaceC40242f
    /* renamed from: t */
    LiveData<C32518b<Result>> m139459t(@InterfaceC40261y String url);

    @InterfaceC40242f("ppt/activeAPI/taskactivelist")
    /* renamed from: u */
    LiveData<C32518b<Result>> m139460u(@InterfaceC40256t("courseId") String courseId, @InterfaceC40256t("classId") String clazzId, @InterfaceC40256t("uid") String uid, @InterfaceC40256t("cpi") String cpi, @InterfaceC40257u HashMap<String, String> map);

    @InterfaceC40242f
    /* renamed from: v */
    LiveData<C32518b<Result<Integer>>> m139461v(@InterfaceC40261y String url);

    @InterfaceC40242f("ppt/beginsAPI/isupCrouse")
    /* renamed from: w */
    LiveData<C32518b<Result>> m139462w(@InterfaceC40256t("tpid") String tpid, @InterfaceC40256t("chartId") String chartId);

    @InterfaceC40242f
    /* renamed from: x */
    LiveData<C32518b<Result>> m139463x(@InterfaceC40261y String url);
}
