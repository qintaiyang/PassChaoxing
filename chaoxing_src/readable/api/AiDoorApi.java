package p684jg;

import androidx.lifecycle.LiveData;
import com.chaoxing.fanya.aphone.p212ui.course.TeacherCourseDataActivity;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.mobile.course.bean.AIAssistantImage;
import com.chaoxing.mobile.course.bean.ClassTopicStatusResponse;
import com.chaoxing.mobile.course.bean.CourseInfo;
import com.chaoxing.mobile.course.bean.CoursePrepareDescription;
import com.chaoxing.mobile.course.bean.CourseUnit;
import com.chaoxing.mobile.course.bean.CozeAuth;
import com.chaoxing.mobile.course.bean.DataFolderTeamResponse;
import com.chaoxing.mobile.course.bean.ResponseStatus;
import com.chaoxing.mobile.course.bean.TData;
import com.chaoxing.mobile.course.bean.TDataList;
import com.chaoxing.mobile.course.bean.TeacherAssignClazz;
import com.chaoxing.mobile.course.bean.TimeTipGreeting;
import com.chaoxing.mobile.fanya.ClassPPT;
import com.chaoxing.mobile.fanya.CourseAuthority;
import com.chaoxing.mobile.fanya.model.CourseBaseResponse;
import com.chaoxing.mobile.fanya.model.HasPermissionTeacherAndType;
import com.chaoxing.mobile.fanya.model.ManageClazzDataResp;
import com.chaoxing.mobile.note.TListData;
import com.chaoxing.mobile.study.model.Data;
import com.chaoxing.mobile.webapp.bean.CourseBottomPanel;
import com.chaoxing.study.common.httpclient.ResponseData2;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.fanzhou.loader.Result;
import com.meizu.cloud.pushsdk.notification.model.AdvanceSetting;
import de.C32518b;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p678j9.C35109t;
import retrofit2.InterfaceC39530d;
import t80.InterfaceC40239c;
import t80.InterfaceC40240d;
import t80.InterfaceC40241e;
import t80.InterfaceC40242f;
import t80.InterfaceC40251o;
import t80.InterfaceC40256t;
import t80.InterfaceC40257u;
import t80.InterfaceC40261y;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: jg.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public interface InterfaceC35144c {

    /* renamed from: a */
    public static final String f132709a = "https://robot-lc.chaoxing.com/";

    /* renamed from: b */
    public static final String f132710b = "https://jcztapi.chaoxing.com/";

    /* renamed from: c */
    public static final String f132711c = "https://task.chaoxing.com/";

    /* renamed from: d */
    public static final String f132712d = "https://jcxygl.chaoxing.com/";

    /* renamed from: e */
    public static final String f132713e = "https://sx.chaoxing.com/";

    /* renamed from: f */
    public static final String f132714f = "F0hZ~/@-4]Pv";

    @InterfaceC40242f("phone/data/mkdir-new")
    /* renamed from: A */
    LiveData<C32518b<Result>> m139402A(@InterfaceC40256t("courseId") String courseId, @InterfaceC40256t("cpi") String cpi, @InterfaceC40256t("dataName") String dataName, @InterfaceC40256t("rootId") String rootId, @InterfaceC40256t("shared") boolean shared, @InterfaceC40256t("classIds") String classIds, @InterfaceC40256t("personIds") String personIds, @InterfaceC40256t("openTeacherTeamAll") boolean openTeacherTeamAll);

    @InterfaceC40242f
    /* renamed from: B */
    InterfaceC39530d<String> m139403B(@InterfaceC40261y String bookJobFinishUrl);

    @InterfaceC40242f("phone/data/get-share-class")
    /* renamed from: C */
    LiveData<C32518b<List<Clazz>>> m139404C(@InterfaceC40256t("dataId") String dataId);

    @InterfaceC40242f("api/workexam/redpoint")
    /* renamed from: D */
    LiveData<C32518b<Result>> m139405D(@InterfaceC40256t("courseId") String courseId, @InterfaceC40256t("classId") String classId, @InterfaceC40256t("cpi") String cpi);

    @InterfaceC40251o("courseunit/delete-unit")
    @InterfaceC40241e
    /* renamed from: E */
    LiveData<C32518b<Data>> m139406E(@InterfaceC40239c("courseid") String courseid, @InterfaceC40239c("unitid") String unitid);

    @InterfaceC40242f("v1/api/doorChat/learnComp/mirrorCourse/check")
    /* renamed from: F */
    LiveData<C32518b<ResponseStatus<AIAssistantImage>>> m139407F(@InterfaceC40256t("unitId") String unitId, @InterfaceC40256t("mirrorCourseId") String mirrorCourseId, @InterfaceC40256t("enc") String enc);

    @InterfaceC40242f("RestfulAPI/get-ai-assistant-switch")
    /* renamed from: G */
    LiveData<C35109t<CourseBaseResponse<CozeAuth>>> m139408G(@InterfaceC40257u HashMap<String, String> map);

    @InterfaceC40242f("phone/data/folder-team-datalist")
    /* renamed from: H */
    LiveData<C32518b<Result<DataFolderTeamResponse>>> m139409H(@InterfaceC40256t("courseId") String courseId, @InterfaceC40256t("dataId") String dataId, @InterfaceC40256t("cpi") String cpi, @InterfaceC40256t("newFolder") boolean newFolder);

    @InterfaceC40242f("courseunit/units")
    /* renamed from: I */
    LiveData<C32518b<TDataList<CourseUnit>>> m139410I(@InterfaceC40256t("courseid") String coursed, @InterfaceC40256t("view") String view);

    @InterfaceC40242f("course/phone/getmymanageclazzdata")
    /* renamed from: J */
    LiveData<C32518b<Result<ManageClazzDataResp>>> m139411J(@InterfaceC40256t("courseId") String courseId, @InterfaceC40256t("cpi") String cpi, @InterfaceC40256t("isFiled") int isFiled, @InterfaceC40256t("getClazzType") String getClazzType);

    @InterfaceC40251o("phone/data/dataReNameNew")
    @InterfaceC40241e
    /* renamed from: K */
    LiveData<C32518b<Boolean>> m139412K(@InterfaceC40240d Map<String, Object> params);

    @InterfaceC40242f("updatecoursestate")
    /* renamed from: L */
    LiveData<C32518b<CourseBaseResponse>> m139413L(@InterfaceC40256t("courseid") String id2, @InterfaceC40256t("cpi") String cpi, @InterfaceC40256t("state") int state);

    @InterfaceC40242f
    /* renamed from: a */
    LiveData<C32518b<Data<Course>>> m139414a(@InterfaceC40261y String courseUrl);

    @InterfaceC40242f
    /* renamed from: b */
    LiveData<C32518b<List<CourseAuthority>>> m139415b(@InterfaceC40261y String apiUrl);

    @InterfaceC40251o("pub/fanya/checkMoocId")
    @InterfaceC40241e
    /* renamed from: c */
    LiveData<C35109t<DataModel<String>>> m139416c(@InterfaceC40239c("schoolid") String fid, @InterfaceC40239c("moocid") String courseId, @InterfaceC40239c(AdvanceSetting.CLEAR_NOTIFICATION) String cn2);

    @InterfaceC40242f("course/phone/square-course-info")
    /* renamed from: d */
    LiveData<C32518b<DataModel<CourseInfo>>> m139417d(@InterfaceC40256t("courseId") String courseId, @InterfaceC40256t("classId") String classId, @InterfaceC40256t("clazzNameFlag") boolean clazzNameFlag);

    @InterfaceC40242f("v1/front/mobileLearnComp/timeTip")
    /* renamed from: e */
    LiveData<C32518b<ResponseStatus<TimeTipGreeting>>> m139418e();

    @InterfaceC40242f("v1/front/mobileLearnComp/timeTip")
    /* renamed from: f */
    LiveData<C32518b<ResponseStatus<TimeTipGreeting>>> m139419f();

    @InterfaceC40242f("widget/apis/discuss/getDiscussStatus")
    /* renamed from: g */
    InterfaceC39530d<ClassTopicStatusResponse> m139420g(@InterfaceC40256t("classId") String classId, @InterfaceC40256t("activeId") String aid);

    @InterfaceC40242f("widget/teachingPlan/cloneTeachPlan?DB_STRATEGY=COURSEID&STRATEGY_PARA=courseId")
    /* renamed from: h */
    LiveData<C32518b<DataModel<ClassPPT>>> m139421h(@InterfaceC40256t("courseId") String courseId, @InterfaceC40256t("teachPlanId") String teachPlanId, @InterfaceC40256t("paid") String paid);

    @InterfaceC40242f("phone/data/folder-rename-new")
    /* renamed from: i */
    LiveData<C32518b<Result>> m139422i(@InterfaceC40256t("courseId") String courseId, @InterfaceC40256t("cpi") String cpi, @InterfaceC40256t("dataName") String dataName, @InterfaceC40256t("dataId") String dataId, @InterfaceC40256t("shared") boolean shared, @InterfaceC40256t("classIds") String classIds, @InterfaceC40256t("personIds") String personIds, @InterfaceC40256t("openTeacherTeamAll") boolean openTeacherTeamAll, @InterfaceC40256t("deletePersonIds") String deletePersonIds);

    @InterfaceC40242f("teachingClassManage/updateClassAssigned")
    /* renamed from: j */
    LiveData<C32518b<Result>> m139423j(@InterfaceC40256t("type") int type, @InterfaceC40256t("classId") String clazzId, @InterfaceC40256t("isprivate") int isprivate, @InterfaceC40256t("assigneds") String assigneds);

    @InterfaceC40242f("examApi/domainConfig")
    /* renamed from: k */
    InterfaceC39530d<DataModel<String>> m139424k(@InterfaceC40256t("domain") String domain, @InterfaceC40256t("t") String t11, @InterfaceC40256t("v") String v11, @InterfaceC40256t("enc") String enc);

    @InterfaceC40242f
    /* renamed from: l */
    LiveData<C32518b<TListData<ContactPersonInfo>>> m139425l(@InterfaceC40261y String url);

    @InterfaceC40242f("teachingClassPhoneManage/phone/getclazzmanage")
    /* renamed from: m */
    LiveData<C32518b<Result<List<TeacherAssignClazz>>>> m139426m(@InterfaceC40256t("courseId") String courseId, @InterfaceC40256t("page") int page, @InterfaceC40256t("pageSize") int pageSize, @InterfaceC40256t("cpi") String cpi, @InterfaceC40256t("getFileClazz") int getFileClazz);

    @InterfaceC40242f("v2/apis/class/getHasPermissionTeacherAndType")
    /* renamed from: n */
    LiveData<C32518b<DataModel<HasPermissionTeacherAndType>>> m139427n(@InterfaceC40256t("fid") String fid, @InterfaceC40256t("courseId") String courseId, @InterfaceC40256t("DB_STRATEGY") String DB_STRATEGY, @InterfaceC40256t("STRATEGY_PARA") String STRATEGY_PARA);

    @InterfaceC40251o("courseunit/rename-units")
    @InterfaceC40241e
    /* renamed from: o */
    LiveData<C32518b<Data>> m139428o(@InterfaceC40240d HashMap<String, Object> map);

    @InterfaceC40242f("examApi/domainConfig")
    /* renamed from: p */
    LiveData<C35109t<DataModel<String>>> m139429p(@InterfaceC40256t("domain") String domain, @InterfaceC40256t("t") String t11, @InterfaceC40256t("v") String v11, @InterfaceC40256t("enc") String enc);

    @InterfaceC40242f
    /* renamed from: q */
    LiveData<C32518b<Result>> m139430q(@InterfaceC40261y String url);

    @InterfaceC40242f("v2/apis/active/activePanelForClassSpace?DB_STRATEGY=RANDOM")
    /* renamed from: r */
    LiveData<C32518b<DataModel<CourseBottomPanel>>> m139431r(@InterfaceC40256t("courseId") String courseId, @InterfaceC40256t("classId") String clazzId, @InterfaceC40256t(TeacherCourseDataActivity.f23045c) String mappingCourse);

    @InterfaceC40242f("v1/api/doorChat/learnComp/check")
    /* renamed from: s */
    LiveData<C32518b<ResponseStatus<AIAssistantImage>>> m139432s(@InterfaceC40256t("unitId") String unitId, @InterfaceC40256t("courseId") String courseId, @InterfaceC40256t("enc") String enc);

    @InterfaceC40251o("apis/curriculum/updateAction")
    @InterfaceC40241e
    /* renamed from: t */
    LiveData<C35109t<ResponseData2>> m139433t(@InterfaceC40240d HashMap<String, String> map);

    @InterfaceC40251o("courseunit/new-unit")
    @InterfaceC40241e
    /* renamed from: u */
    LiveData<C32518b<TData<CourseUnit>>> m139434u(@InterfaceC40239c("courseid") String courseId, @InterfaceC40239c("name") String name);

    @InterfaceC40242f("courseapi/usetimes")
    /* renamed from: v */
    LiveData<C35109t<DataModel<List<CoursePrepareDescription>>>> m139435v(@InterfaceC40256t("courseIds") String courseId);

    @InterfaceC40251o("phone/data/mkdir")
    @InterfaceC40241e
    /* renamed from: w */
    LiveData<C32518b<Boolean>> m139436w(@InterfaceC40240d Map<String, Object> params);

    @InterfaceC40242f("v2/apis/active/activePanel?newVersion=1")
    /* renamed from: x */
    LiveData<C32518b<DataModel<CourseBottomPanel>>> m139437x(@InterfaceC40256t("courseId") String courseId, @InterfaceC40256t("classId") String clazzId);

    @InterfaceC40242f("phone/getgrouptask")
    /* renamed from: y */
    LiveData<C32518b<Result<Course>>> m139438y();

    @InterfaceC40251o("v2/apis/active/reNameById?DB_STRATEGY=PRIMARY_KEY&STRATEGY_PARA=activeId")
    @InterfaceC40241e
    /* renamed from: z */
    LiveData<C32518b<CourseBaseResponse>> m139439z(@InterfaceC40239c("activeId") String aid, @InterfaceC40239c("newName") String newName);
}
