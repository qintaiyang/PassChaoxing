package p746lm;

import androidx.lifecycle.LiveData;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.fanya.common.model.Knowledge;
import com.chaoxing.fanya.model.CourseResourceDataListResponse;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.mobile.course.bean.CourseChat;
import com.chaoxing.mobile.course.bean.CourseData;
import com.chaoxing.mobile.course.bean.CourseMoocResponse;
import com.chaoxing.mobile.fanya.AuthoritySetting;
import com.chaoxing.mobile.fanya.ClassPPT;
import com.chaoxing.mobile.fanya.ClassTaskData;
import com.chaoxing.mobile.fanya.CourseAuthority;
import com.chaoxing.mobile.fanya.CourseManageItem;
import com.chaoxing.mobile.fanya.model.CourseBaseResponse;
import com.chaoxing.mobile.fanya.model.CourseWeight;
import com.chaoxing.mobile.fanya.model.StudentIntegral;
import com.chaoxing.mobile.fanya.model.SyncClazzRoom;
import com.chaoxing.mobile.fanya.model.TeacherCourseManageResponse;
import com.chaoxing.mobile.fanya.model.WeiXinSetting;
import com.chaoxing.mobile.main.Model.LastLive;
import com.chaoxing.mobile.resource.CourseQrCode;
import com.chaoxing.mobile.resource.bean.CourseUnitDataList;
import com.chaoxing.mobile.study.model.Data;
import com.chaoxing.study.common.httpclient.ResponseData2;
import com.fanzhou.loader.ListData;
import com.fanzhou.loader.Result;
import com.fanzhou.p294to.TData;
import com.networkbench.agent.impl.NBSSpanMetricUnit;
import com.rongkecloud.chat.p437db.table.ChatTableChatsProperty;
import com.umeng.analytics.pro.C30777bt;
import com.vivo.push.PushClientConstants;
import de.C32518b;
import ht.C33688c;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import ml.C37780q;
import okhttp3.MultipartBody;
import okhttp3.ResponseBody;
import p678j9.C35109t;
import retrofit2.InterfaceC39530d;
import t80.InterfaceC40237a;
import t80.InterfaceC40239c;
import t80.InterfaceC40240d;
import t80.InterfaceC40241e;
import t80.InterfaceC40242f;
import t80.InterfaceC40251o;
import t80.InterfaceC40255s;
import t80.InterfaceC40256t;
import t80.InterfaceC40257u;
import t80.InterfaceC40261y;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: lm.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public interface InterfaceC37478d {

    /* renamed from: a */
    public static final String f138362a = "https://appcd.chaoxing.com/";

    /* renamed from: b */
    public static final String f138363b = "https://study-api.chaoxing.com/";

    /* renamed from: c */
    public static final String f138364c = "https://mobilelearn.chaoxing.com/";

    /* renamed from: d */
    public static final String f138365d = "https://data-xxt.aichaoxing.com/";

    /* renamed from: e */
    public static final String f138366e = "https://ke.chaoxing.com/";

    /* renamed from: f */
    public static final String f138367f = "https://v1.chaoxing.com/";

    /* renamed from: g */
    public static final String f138368g = "https://cv-p.chaoxing.com/";

    /* renamed from: h */
    public static final String f138369h = "https://jcztapi.chaoxing.com/";

    /* renamed from: i */
    public static final String f138370i = "https://jczt.chaoxing.com/";

    @InterfaceC40242f("clazz/getinvitationcode")
    /* renamed from: A */
    LiveData<C32518b<DataModel<CourseQrCode>>> m154055A(@InterfaceC40256t("courseId") String courseId, @InterfaceC40256t("clazzId") String clazzId, @InterfaceC40256t("cpi") String cpi);

    @InterfaceC40242f("teachingClassPhoneManage/phone/remove-group-leader")
    /* renamed from: A0 */
    LiveData<C32518b<CourseBaseResponse>> m154056A0(@InterfaceC40256t("groupId") String groupId, @InterfaceC40256t("personId") String personId, @InterfaceC40256t("classId") String classId, @InterfaceC40256t("courseId") String courseId);

    @InterfaceC40251o("widget/teachingPlan/createPPTFolder")
    @InterfaceC40241e
    /* renamed from: A1 */
    LiveData<C32518b<CourseBaseResponse<ClassPPT>>> m154057A1(@InterfaceC40239c("courseId") String courseId, @InterfaceC40239c("name") String name, @InterfaceC40239c("shareType") int shareType, @InterfaceC40239c("parentFolderId") String parentFolderId);

    @InterfaceC40242f("course/phone/updatebelongfid")
    /* renamed from: B */
    LiveData<C35109t<ResponseData2>> m154058B(@InterfaceC40257u HashMap<String, String> map);

    @InterfaceC40242f("widget/teachingPlan/getFolderList")
    /* renamed from: B0 */
    LiveData<C32518b<ClassTaskData>> m154059B0(@InterfaceC40256t("courseId") String courseId, @InterfaceC40256t("page") int page, @InterfaceC40256t("pageSize") int pageSize, @InterfaceC40256t("folderId") String folderId);

    @InterfaceC40251o("widget/CWareDataController/overFeedback")
    @InterfaceC40241e
    /* renamed from: B1 */
    InterfaceC39530d<String> m154060B1(@InterfaceC40239c("courseId") String courseId, @InterfaceC40239c("classId") String classId, @InterfaceC40239c("activeId") String activeId, @InterfaceC40239c(ChatTableChatsProperty.CHAT_ID) String chatid);

    @InterfaceC40251o("teachingClassPhoneManage/phone/deleteStu")
    @InterfaceC40241e
    /* renamed from: C */
    LiveData<C32518b<CourseBaseResponse>> m154061C(@InterfaceC40239c("courseId") String courseId, @InterfaceC40239c("classId") String classId, @InterfaceC40239c("personId") String personId);

    @InterfaceC40251o("teachingClassPhoneManage/phone/updateGroup")
    @InterfaceC40241e
    /* renamed from: C0 */
    LiveData<C32518b<CourseBaseResponse>> m154062C0(@InterfaceC40239c("courseId") String courseId, @InterfaceC40239c("classId") String classId, @InterfaceC40239c("userId") String userId, @InterfaceC40239c("groupId") long groupId, @InterfaceC40239c("groupPlanId") String groupPlanId);

    @InterfaceC40251o("teachingClassPhoneManage/phone/disMissClsInnerGroup")
    @InterfaceC40241e
    /* renamed from: C1 */
    LiveData<C32518b<CourseBaseResponse>> m154063C1(@InterfaceC40239c("courseId") String courseId, @InterfaceC40239c("classId") String classId, @InterfaceC40239c("clsInnerGroupId") long clsInnerGroupId, @InterfaceC40239c("groupPlanId") String groupPlanId);

    @InterfaceC40242f
    /* renamed from: D */
    LiveData<C32518b<Result>> m154064D(@InterfaceC40261y String apiUrl);

    @InterfaceC40242f("teachingClassPhoneManage/phone/intoClassInvitecode")
    /* renamed from: D0 */
    LiveData<C32518b<CourseBaseResponse>> m154065D0(@InterfaceC40256t("classId") String classId, @InterfaceC40256t("type") int type);

    @InterfaceC40242f("teachingClassPhoneManage/phone/setgroupdefaultplan")
    /* renamed from: D1 */
    LiveData<C32518b<Result>> m154066D1(@InterfaceC40256t("courseId") String courseId, @InterfaceC40256t("clazzId") String classId, @InterfaceC40256t("cpi") String cpi, @InterfaceC40256t("groupPlanId") String clazzGroupPlanId, @InterfaceC40256t("defaultplan") String defaultplan);

    @InterfaceC40251o("v2/apis/active/createTeachPlanActive")
    @InterfaceC40241e
    /* renamed from: E */
    LiveData<C32518b<Result>> m154067E(@InterfaceC40239c("courseId") String courseId, @InterfaceC40239c("classId") String classId, @InterfaceC40239c("teachPlanData") String teachPlanData);

    @InterfaceC40242f
    /* renamed from: E0 */
    InterfaceC39530d<String> m154068E0(@InterfaceC40261y String url);

    @InterfaceC40251o("widget/teachingPlan/checkPPTInfo")
    @InterfaceC40241e
    /* renamed from: E1 */
    LiveData<C32518b<CourseBaseResponse>> m154069E1(@InterfaceC40239c("activeId") String activeId, @InterfaceC40239c("pptData") String pptData);

    @InterfaceC40242f("apis/synclassroom/overSynClassroom")
    /* renamed from: F */
    LiveData<C32518b<String>> m154070F(@InterfaceC40256t("synClassroomId") String synClassroomId);

    @InterfaceC40251o("mycourse/batchMove")
    @InterfaceC40241e
    /* renamed from: F0 */
    InterfaceC39530d<Result> m154071F0(@InterfaceC40240d Map<String, String> map);

    @InterfaceC40242f
    /* renamed from: F1 */
    LiveData<C32518b<Result>> m154072F1(@InterfaceC40261y String url);

    @InterfaceC40242f("widget/courseClassConfig/setPushToWeixin")
    /* renamed from: G */
    LiveData<C32518b<Data<WeiXinSetting>>> m154073G(@InterfaceC40256t("classId") String classId, @InterfaceC40256t("pushToWeixin") int pushToWeixin, @InterfaceC40256t("uid") String uid);

    @InterfaceC40242f("widget/teachingPlan/getPPTFileList")
    /* renamed from: G0 */
    LiveData<C32518b<ClassTaskData>> m154074G0(@InterfaceC40256t("courseId") String courseId, @InterfaceC40256t("classId") String classId, @InterfaceC40256t("page") int page, @InterfaceC40256t("pageSize") int pageSize, @InterfaceC40256t("parentFolderId") String parentFolderId, @InterfaceC40256t("withTeachplan") int withTeachplan);

    @InterfaceC40242f("classSpace/delSyncCourse")
    /* renamed from: G1 */
    LiveData<C32518b<TData<String>>> m154075G1(@InterfaceC40256t("chatId") String chatId, @InterfaceC40256t("courseid") String courseid, @InterfaceC40256t("enc") String enc);

    @InterfaceC40242f("apis/live/whetherExistNoClassRoomLiving")
    /* renamed from: H */
    InterfaceC39530d<LastLive> m154076H();

    @InterfaceC40251o
    @InterfaceC40241e
    /* renamed from: H0 */
    LiveData<C32518b<CourseBaseResponse>> m154077H0(@InterfaceC40261y String url, @InterfaceC40240d Map<String, Object> map);

    @InterfaceC40251o("widget/pptSource/copyPPTSource")
    @InterfaceC40241e
    /* renamed from: H1 */
    LiveData<C32518b<CourseBaseResponse>> m154078H1(@InterfaceC40239c("dcourseId") String dcourseId, @InterfaceC40239c("pptIds") String pptIds);

    @InterfaceC40242f
    /* renamed from: I */
    InterfaceC39530d<String> m154079I(@InterfaceC40261y String apiUrl);

    @InterfaceC40251o("phone/coursecontroller/create")
    @InterfaceC40241e
    /* renamed from: I0 */
    LiveData<C32518b<Result>> m154080I0(@InterfaceC40240d Map<String, String> map);

    @InterfaceC40251o("teachingClassManage/updateClassState")
    @InterfaceC40241e
    /* renamed from: I1 */
    LiveData<C32518b<CourseBaseResponse>> m154081I1(@InterfaceC40239c("courseId") String courseId, @InterfaceC40239c("classId") String classId, @InterfaceC40239c("isfiled") int isfiled);

    @InterfaceC40242f
    /* renamed from: J */
    LiveData<C32518b<Result>> m154082J(@InterfaceC40261y String apiUrl);

    @InterfaceC40251o
    @InterfaceC40241e
    /* renamed from: J0 */
    LiveData<C32518b<Result>> m154083J0(@InterfaceC40261y String url, @InterfaceC40240d Map<String, Object> map);

    @InterfaceC40242f
    /* renamed from: J1 */
    LiveData<C32518b<Result>> m154084J1(@InterfaceC40261y String apiUrl);

    @InterfaceC40242f("widget/active/getActiveInfo")
    /* renamed from: K */
    LiveData<C32518b<Result>> m154085K(@InterfaceC40256t("id") String activeId);

    @InterfaceC40251o("widget/teachingPlan/updatePPT")
    @InterfaceC40241e
    /* renamed from: K0 */
    LiveData<C32518b<CourseBaseResponse>> m154086K0(@InterfaceC40239c("activeId") String activeId, @InterfaceC40239c("pptData") String pptData);

    @InterfaceC40242f
    /* renamed from: K1 */
    LiveData<C32518b<Result>> m154087K1(@InterfaceC40261y String apiUrl);

    @InterfaceC40242f("widget/courseClassConfig/getCourseManageStatus")
    /* renamed from: L */
    LiveData<C32518b<CourseBaseResponse<SyncClazzRoom>>> m154088L(@InterfaceC40256t("courseId") String courseId, @InterfaceC40256t("uid") String uid);

    @InterfaceC40251o("widget/teachingPlan/fileSetTop")
    @InterfaceC40241e
    /* renamed from: L0 */
    LiveData<C32518b<CourseBaseResponse>> m154089L0(@InterfaceC40239c("courseId") String courseId, @InterfaceC40239c("activeId") String activeId, @InterfaceC40239c("topsign") int topsign, @InterfaceC40239c("parentFolderId") String parentFolderId);

    @InterfaceC40242f("teachingClassPhoneManage/phone/deletelazzcgroupplan")
    /* renamed from: L1 */
    LiveData<C32518b<Result>> m154090L1(@InterfaceC40256t("courseId") String courseId, @InterfaceC40256t("clazzId") String classId, @InterfaceC40256t("cpi") String cpi, @InterfaceC40256t("clazzGroupPlanId") String clazzGroupPlanId);

    @InterfaceC40251o("widget/CWareDataController/sortCPlans")
    @InterfaceC40241e
    /* renamed from: M */
    LiveData<C32518b<CourseBaseResponse>> m154091M(@InterfaceC40239c("sortmax") String sortmax, @InterfaceC40239c("sortmin") String sortmin, @InterfaceC40239c("cPlanids") String cPlanIds, @InterfaceC40239c("parentFolderId") String parentFolderId);

    @InterfaceC40242f("apis/active/common/endActive")
    /* renamed from: M0 */
    LiveData<C32518b<Result>> m154092M0(@InterfaceC40256t("activeId") String activeId);

    @InterfaceC40242f("widget/teachingPlan/getClassroonPlans")
    /* renamed from: M1 */
    LiveData<C32518b<ClassTaskData>> m154093M1(@InterfaceC40256t("courseId") String courseId, @InterfaceC40256t("classId") String classId, @InterfaceC40256t("puid") String puid, @InterfaceC40256t("page") int page, @InterfaceC40256t("pageSize") int pageSize, @InterfaceC40256t("ifPPTList") int ifPPTList);

    @InterfaceC40242f("teachingClassPhoneManage/phone/check-clazz-chat")
    /* renamed from: N */
    LiveData<C32518b<DataModel>> m154094N(@InterfaceC40256t("courseId") String courseId, @InterfaceC40256t("clazzId") String clazzId);

    @InterfaceC40251o("teachingClassPhoneManage/phone/create-clazz-chat")
    @InterfaceC40241e
    /* renamed from: N0 */
    LiveData<C32518b<DataModel<CourseChat>>> m154095N0(@InterfaceC40239c("courseId") String courseId, @InterfaceC40239c("clazzId") String clazzId, @InterfaceC40239c("groupChatName") String groupChatName, @InterfaceC40239c("cpi") String cpi);

    @InterfaceC40242f("teachingClassPhoneManage/phone/create-clazz-chatid")
    /* renamed from: N1 */
    LiveData<C32518b<Result>> m154096N1(@InterfaceC40256t("courseId") String courseId, @InterfaceC40256t(ChatTableChatsProperty.CHAT_ID) String chatId, @InterfaceC40256t("cpi") String cpi, @InterfaceC40256t("clazzName") String clazzName);

    @InterfaceC40242f("teachingClassPhoneManage/phone/deleteAssistantOrTeacher2")
    /* renamed from: O */
    InterfaceC39530d<CourseBaseResponse> m154097O(@InterfaceC40256t("courseId") String courseId, @InterfaceC40256t("teacherId") String teacherId);

    @InterfaceC40242f
    /* renamed from: O0 */
    LiveData<C32518b<Knowledge>> m154098O0(@InterfaceC40261y String url);

    @InterfaceC40242f
    /* renamed from: O1 */
    LiveData<C32518b<CourseResourceDataListResponse>> m154099O1(@InterfaceC40261y String url);

    @InterfaceC40242f("mycourse/phone/createcoufidlist")
    /* renamed from: P */
    LiveData<C32518b<DataModel<CourseUnitDataList>>> m154100P();

    @InterfaceC40242f("teachingClassPhoneManage/phone/creategourpplan")
    /* renamed from: P0 */
    LiveData<C32518b<Result>> m154101P0(@InterfaceC40256t("courseId") String courseId, @InterfaceC40256t("clazzId") String classId, @InterfaceC40256t("cpi") String cpi, @InterfaceC40256t("groupPlanName") String groupPlanName);

    @InterfaceC40251o("teachingClassPhoneManage/phone/updateGroup")
    @InterfaceC40241e
    /* renamed from: P1 */
    LiveData<C32518b<CourseBaseResponse>> m154102P1(@InterfaceC40239c("courseId") String courseId, @InterfaceC40239c("classId") String classId, @InterfaceC40239c("userId") String userId, @InterfaceC40239c("groupId") long groupId);

    @InterfaceC40251o("ppt/taskAPI/addIosUnint")
    @InterfaceC40241e
    /* renamed from: Q */
    InterfaceC39530d<Result> m154103Q(@InterfaceC40239c("fid") String fid, @InterfaceC40239c("courseId") String courseId, @InterfaceC40239c("uid") String uid, @InterfaceC40239c("isfidios") String isfidios, @InterfaceC40239c("iscourseIos") int iscourseIos, @InterfaceC40239c("clazzIds") String clazzIds);

    @InterfaceC40242f
    /* renamed from: Q0 */
    InterfaceC39530d<String> m154104Q0(@InterfaceC40261y String apiUrl);

    @InterfaceC40242f("teachingClassPhoneManage/phone/getteacherpower")
    /* renamed from: Q1 */
    LiveData<C35109t<DataModel<List<AuthoritySetting>>>> m154105Q1(@InterfaceC40256t("courseId") String courseId, @InterfaceC40256t("personId") String personId, @InterfaceC40256t("cpi") String cpi, @InterfaceC40256t("view") String view);

    @InterfaceC40242f
    /* renamed from: R */
    LiveData<C32518b<Course>> m154106R(@InterfaceC40261y String apiUrl);

    @InterfaceC40251o("teachingClassManage/updateClassFiled")
    @InterfaceC40241e
    /* renamed from: R0 */
    LiveData<C32518b<CourseBaseResponse>> m154107R0(@InterfaceC40239c("courseId") String courseId, @InterfaceC40239c("classId") String classId, @InterfaceC40239c("cpi") String cpi, @InterfaceC40239c("isfiled") int isfiled);

    @InterfaceC40251o("widget/teachingPlan/createPPT")
    @InterfaceC40241e
    /* renamed from: R1 */
    LiveData<C32518b<Result>> m154108R1(@InterfaceC40239c("courseId") String courseId, @InterfaceC40239c("classId") String classId, @InterfaceC40239c("pptData") String pptData, @InterfaceC40239c("fid") String fid);

    @InterfaceC40242f("scoreAnalysis/phone/getweights")
    /* renamed from: S */
    LiveData<C35109t<DataModel<CourseWeight>>> m154109S(@InterfaceC40256t("classId") String classId, @InterfaceC40256t("courseId") String courseId);

    @InterfaceC40242f("classSpace/getSyncClass")
    /* renamed from: S0 */
    LiveData<C32518b<Result<List<CourseData>>>> m154110S0(@InterfaceC40256t("chatId") String chatId, @InterfaceC40256t("enc") String enc);

    @InterfaceC40251o("teachingClassManage/assistantAuthSetting")
    @InterfaceC40241e
    /* renamed from: T */
    LiveData<C32518b<Result>> m154111T(@InterfaceC40239c("courseId") String courseId, @InterfaceC40239c("isPhoneAuthSetting") String isPhoneAuthSetting, @InterfaceC40239c("assistantIds") String assistantIds, @InterfaceC40239c("view") String view, @InterfaceC40240d Map<String, Object> map);

    @InterfaceC40242f("v2/apis/activePlan/getCourseWareList?DB_STRATEGY=COURSEID&STRATEGY_PARA=courseId")
    /* renamed from: T0 */
    LiveData<C32518b<ClassTaskData>> m154112T0(@InterfaceC40256t("courseId") String courseId, @InterfaceC40256t("classId") String classId, @InterfaceC40256t("page") int page, @InterfaceC40256t("pageSize") int pageSize, @InterfaceC40256t("parentFolderId") String parentFolderId);

    @InterfaceC40242f("inter/classSpace/addSycnClass")
    /* renamed from: U */
    LiveData<C32518b<String>> m154113U(@InterfaceC40256t("courseid") String courseId, @InterfaceC40256t("chatId") String chatId, @InterfaceC40256t("clazzid") String clazzid);

    @InterfaceC40242f("teachingClassPhoneManage/phone/courseManage-permissionSettings")
    /* renamed from: U0 */
    LiveData<C32518b<CourseAuthority>> m154114U0(@InterfaceC40256t("courseId") String courseId, @InterfaceC40256t("teacherId") String teacherId, @InterfaceC40256t("userid") String userid, @InterfaceC40256t("needBackStage") String needBackStage, @InterfaceC40256t("view") String json);

    @InterfaceC40242f("analysis/tab")
    /* renamed from: V */
    LiveData<C32518b<String>> m154115V(@InterfaceC40256t(C30777bt.f117964aN) String u11, @InterfaceC40256t(NBSSpanMetricUnit.Minute) String m11, @InterfaceC40256t("enc") String enc);

    @InterfaceC40242f("widget/courseClassConfig/setCourseManageStatus")
    /* renamed from: V0 */
    LiveData<C32518b<CourseBaseResponse<SyncClazzRoom>>> m154116V0(@InterfaceC40256t("courseId") String courseId, @InterfaceC40256t("uid") String uid, @InterfaceC40256t("status") int status);

    @InterfaceC40251o("phone/data/forwardData")
    @InterfaceC40241e
    /* renamed from: W */
    InterfaceC39530d<String> m154117W(@InterfaceC40239c("courseId") String courseId, @InterfaceC40239c("rootId") String rootId, @InterfaceC40239c("dataStr") String dataStr, @InterfaceC40239c("unitId") String unitId);

    @InterfaceC40251o("mycourse/createCataLog")
    @InterfaceC40241e
    /* renamed from: W0 */
    InterfaceC39530d<String> m154118W0(@InterfaceC40240d Map<String, String> map);

    @InterfaceC40251o("apis/active/common/saveActiveByBatch")
    @InterfaceC40241e
    /* renamed from: X */
    LiveData<C32518b<CourseBaseResponse>> m154119X(@InterfaceC40239c("activeIds") String activeIds, @InterfaceC40239c("courseId") String courseId, @InterfaceC40239c("classId") String classId, @InterfaceC40239c("isPPTLibrary") int isPPTLibrary, @InterfaceC40240d HashMap<String, String> saveData);

    @InterfaceC40242f
    /* renamed from: X0 */
    LiveData<C32518b<Result>> m154120X0(@InterfaceC40261y String url);

    @InterfaceC40242f("apis/active/courseintegral/changeScore")
    /* renamed from: Y */
    LiveData<C32518b<CourseBaseResponse>> m154121Y(@InterfaceC40256t("classid") String classid, @InterfaceC40256t("fid") String fid, @InterfaceC40256t("tid") String tid, @InterfaceC40256t("uid") String uid, @InterfaceC40256t(C33688c.d.f128924q) String score, @InterfaceC40256t("tag") String tag);

    @InterfaceC40251o("teachingClassPhoneManage/phone/createTeachingClass")
    @InterfaceC40241e
    /* renamed from: Y0 */
    LiveData<C32518b<Result>> m154122Y0(@InterfaceC40239c("courseId") String courseId, @InterfaceC40239c("teachingClassName") String teachingClassName, @InterfaceC40239c("onlyOneCls") String onlyOneCls);

    @InterfaceC40242f("v2/apis/activePlan/getTeachingPlanFolderList?DB_STRATEGY=COURSEID&STRATEGY_PARA=courseId")
    /* renamed from: Z */
    LiveData<C32518b<ClassTaskData>> m154123Z(@InterfaceC40256t("courseId") String courseId, @InterfaceC40256t("page") int page, @InterfaceC40256t("pageSize") int pageSize, @InterfaceC40256t("folderId") String folderId);

    @InterfaceC40242f
    /* renamed from: Z0 */
    LiveData<C32518b<Result>> m154124Z0(@InterfaceC40261y String apiUrl);

    @InterfaceC40251o("phone/uploadfile")
    /* renamed from: a */
    LiveData<C32518b<Result>> m154125a(@InterfaceC40237a MultipartBody params);

    @InterfaceC40242f("apis/synclassroom/getUserUnfinishedClassroomLive")
    /* renamed from: a0 */
    LiveData<C32518b<String>> m154126a0();

    @InterfaceC40251o("teachingClassPhoneManage/phone/disMissClsInnerGroup")
    @InterfaceC40241e
    /* renamed from: a1 */
    LiveData<C32518b<CourseBaseResponse>> m154127a1(@InterfaceC40239c("courseId") String courseId, @InterfaceC40239c("classId") String classId, @InterfaceC40239c("clsInnerGroupId") long clsInnerGroupId);

    @InterfaceC40242f
    /* renamed from: b */
    LiveData<C32518b<List<CourseAuthority>>> m154128b(@InterfaceC40261y String apiUrl);

    @InterfaceC40242f
    /* renamed from: b0 */
    InterfaceC39530d<Result> m154129b0(@InterfaceC40261y String apiUrl);

    @InterfaceC40242f("teachingClassPhoneManage/phone/deleteAssistantOrTeacher")
    /* renamed from: b1 */
    InterfaceC39530d<String> m154130b1(@InterfaceC40256t("courseId") String courseId, @InterfaceC40256t("userId") String userId);

    @InterfaceC40242f("widget/active/restartActive")
    /* renamed from: c */
    LiveData<C32518b<Result>> m154131c(@InterfaceC40256t("activePrimaryId") String activeId);

    @InterfaceC40242f("classSpace/addSyncClass")
    /* renamed from: c0 */
    LiveData<C32518b<String>> m154132c0(@InterfaceC40256t("chatId") String chatId, @InterfaceC40256t("courseid") String courseid);

    @InterfaceC40242f
    /* renamed from: c1 */
    InterfaceC39530d<CourseQrCode> m154133c1(@InterfaceC40261y String apiUrl);

    @InterfaceC40251o("phone/data/addztchapter")
    @InterfaceC40241e
    /* renamed from: d */
    LiveData<C32518b<String>> m154134d(@InterfaceC40239c("courseid") String courseid, @InterfaceC40239c("data") String data);

    @InterfaceC40251o("apis/active/resource/newResourceActive")
    @InterfaceC40241e
    /* renamed from: d0 */
    LiveData<C32518b<Result>> m154135d0(@InterfaceC40239c("courseId") String courseId, @InterfaceC40239c("classId") String classId, @InterfaceC40239c("resourceArray") String resourceArray);

    @InterfaceC40251o("mycourse/batchDelete")
    @InterfaceC40241e
    /* renamed from: d1 */
    InterfaceC39530d<String> m154136d1(@InterfaceC40240d Map<String, String> map);

    @InterfaceC40242f
    /* renamed from: e */
    LiveData<C32518b<String>> m154137e(@InterfaceC40261y String url);

    @InterfaceC40251o("teachingClassManage/updateRetire?")
    @InterfaceC40241e
    /* renamed from: e0 */
    LiveData<C32518b<CourseBaseResponse>> m154138e0(@InterfaceC40239c("courseId") String courseId, @InterfaceC40239c("classId") String classId, @InterfaceC40239c("retire") int retire);

    @InterfaceC40251o("widget/teachingPlan/updatePPTFolderStatus")
    @InterfaceC40241e
    /* renamed from: e1 */
    LiveData<C32518b<CourseBaseResponse<ClassPPT>>> m154139e1(@InterfaceC40239c("folderId") String folderId, @InterfaceC40239c("shareType") int shareType, @InterfaceC40239c("parentFolderId") String parentFolderId, @InterfaceC40239c("name") String name);

    @InterfaceC40242f("teachingClassPhoneManage/phone/deleteAssistantOrTeacher")
    /* renamed from: f */
    InterfaceC39530d<CourseBaseResponse> m154140f(@InterfaceC40256t("courseId") String courseId, @InterfaceC40256t("personId") String personId, @InterfaceC40256t("userId") String userId, @InterfaceC40256t("allowSelfDelete") int allowSelfDelete, @InterfaceC40256t("cpi") String cpi);

    @InterfaceC40242f
    /* renamed from: f0 */
    LiveData<C32518b<CourseBaseResponse>> m154141f0(@InterfaceC40261y String url);

    @InterfaceC40242f
    /* renamed from: f1 */
    InterfaceC39530d<Boolean> m154142f1(@InterfaceC40261y String apiUrl);

    @InterfaceC40251o("teachingClassPhoneManage/phone/updateClassFiled")
    @InterfaceC40241e
    /* renamed from: g */
    LiveData<C32518b<CourseBaseResponse>> m154143g(@InterfaceC40239c("courseId") String courseId, @InterfaceC40239c("classId") String classId, @InterfaceC40239c("isfiled") String isfiled);

    @InterfaceC40242f("mycourse/phone/updatecoufidlist")
    /* renamed from: g0 */
    LiveData<C35109t<ResponseData2<CourseUnitDataList>>> m154144g0(@InterfaceC40257u HashMap<String, String> map);

    @InterfaceC40251o("coursedata/update/update-read-count")
    @InterfaceC40241e
    /* renamed from: g1 */
    InterfaceC39530d<String> m154145g1(@InterfaceC40240d HashMap<String, Object> map);

    @InterfaceC40242f("teachingClassPhoneManage/phone/copygourpplan")
    /* renamed from: h */
    LiveData<C32518b<Result>> m154146h(@InterfaceC40256t("courseId") String courseId, @InterfaceC40256t("clazzId") String classId, @InterfaceC40256t("cpi") String cpi, @InterfaceC40256t("groupPlanName") String groupPlanName, @InterfaceC40256t("clazzGroupPlanId") String clazzGroupPlanId);

    @InterfaceC40242f("teaching/getCourseStatus")
    /* renamed from: h0 */
    LiveData<C32518b<CourseMoocResponse>> m154147h0(@InterfaceC40256t("courseId") String courseId);

    @InterfaceC40242f("teachingClassPhoneManage/phone/set-group-leader")
    /* renamed from: h1 */
    LiveData<C32518b<CourseBaseResponse>> m154148h1(@InterfaceC40256t("groupId") String groupId, @InterfaceC40256t("personId") String personId, @InterfaceC40256t("classId") String classId, @InterfaceC40256t("courseId") String courseId);

    @InterfaceC40251o("mycourse/cataLogReName")
    @InterfaceC40241e
    /* renamed from: i */
    InterfaceC39530d<String> m154149i(@InterfaceC40240d Map<String, String> map);

    @InterfaceC40242f("teaching/courseEdit")
    /* renamed from: i0 */
    LiveData<C32518b<CourseMoocResponse>> m154150i0(@InterfaceC40256t("courseId") String courseId, @InterfaceC40256t("status") int status);

    @InterfaceC40251o("teachingClassPhoneManage/phone/createClsInnerGroup")
    @InterfaceC40241e
    /* renamed from: i1 */
    LiveData<C32518b<Result>> m154151i1(@InterfaceC40239c("courseId") String courseId, @InterfaceC40239c("classId") String classId, @InterfaceC40239c("clsInnerGroupName") String clsInnerGroupName, @InterfaceC40239c("checkGroupName") int checkGroupName, @InterfaceC40239c("groupPlanId") String groupPlanId);

    @InterfaceC40251o("scoreAnalysis/phone/setWeights")
    @InterfaceC40241e
    /* renamed from: j */
    LiveData<C32518b<CourseBaseResponse>> m154152j(@InterfaceC40239c("courseId") String courseId, @InterfaceC40239c("classId") String classId, @InterfaceC40239c("analysisWeight") String analysisWeight, @InterfaceC40239c("flag") int flag);

    @InterfaceC40251o("teachingClassPhoneManage/phone/createClsInnerGroup")
    @InterfaceC40241e
    /* renamed from: j0 */
    LiveData<C32518b<Result>> m154153j0(@InterfaceC40239c("courseId") String courseId, @InterfaceC40239c("classId") String classId, @InterfaceC40239c("clsInnerGroupName") String clsInnerGroupName, @InterfaceC40239c("checkGroupName") int checkGroupName);

    @InterfaceC40242f("teachingClassPhoneManage/phone/fetchClsDetail_client")
    /* renamed from: j1 */
    LiveData<C32518b<Result>> m154154j1(@InterfaceC40256t("courseId") String courseId, @InterfaceC40256t("classId") String classId, @InterfaceC40256t("ut") String ut2);

    @InterfaceC40251o("phone/data/forwardData")
    @InterfaceC40241e
    /* renamed from: k */
    InterfaceC39530d<String> m154155k(@InterfaceC40239c("courseId") String courseId, @InterfaceC40239c("rootId") String rootId, @InterfaceC40239c("dataStr") String dataStr, @InterfaceC40239c("swiftcourse") boolean swiftcourse);

    @InterfaceC40242f
    /* renamed from: k0 */
    LiveData<C32518b<String>> m154156k0(@InterfaceC40261y String url);

    @InterfaceC40242f("punch-class/api/punch/{classId}/count")
    /* renamed from: k1 */
    LiveData<C32518b<String>> m154157k1(@InterfaceC40255s("classId") String classId);

    @InterfaceC40251o("course/phone/start-again")
    @InterfaceC40241e
    /* renamed from: l */
    LiveData<C32518b<Result>> m154158l(@InterfaceC40240d Map<String, String> map);

    @InterfaceC40242f("apis/notice/myNotices")
    /* renamed from: l0 */
    LiveData<C32518b<String>> m154159l0(@InterfaceC40256t("type") String type, @InterfaceC40256t("mMaxW") int mMaxW, @InterfaceC40256t("kw") String kw2, @InterfaceC40256t("tag") String tag, @InterfaceC40256t("page") int page, @InterfaceC40256t("pageSize") int pageSize, @InterfaceC40256t("puid") String puid);

    @InterfaceC40242f
    /* renamed from: l1 */
    LiveData<C32518b<Result<ListData>>> m154160l1(@InterfaceC40261y String url);

    @InterfaceC40242f
    /* renamed from: m */
    LiveData<C32518b<Course>> m154161m(@InterfaceC40261y String apiUrl);

    @InterfaceC40242f("teachingClassPhoneManage/phone/fetchClsDetail_client")
    /* renamed from: m0 */
    LiveData<C32518b<Result>> m154162m0(@InterfaceC40256t("courseId") String courseId, @InterfaceC40256t("classId") String classId, @InterfaceC40256t("ut") String ut2, @InterfaceC40256t("groupPlanId") String groupPlanId);

    @InterfaceC40251o("phone/data/forwardData")
    @InterfaceC40241e
    /* renamed from: m1 */
    InterfaceC39530d<String> m154163m1(@InterfaceC40239c("courseId") String courseId, @InterfaceC40239c("rootId") String rootId, @InterfaceC40239c("dataStr") String dataStr, @InterfaceC40239c("microTopicId") String microTopicId);

    @InterfaceC40251o("teachingClassManage/deleteClass")
    @InterfaceC40241e
    /* renamed from: n */
    LiveData<C32518b<CourseBaseResponse>> m154164n(@InterfaceC40239c("courseId") String courseId, @InterfaceC40239c("classId") String classId, @InterfaceC40239c("cpi") String cpi);

    @InterfaceC40242f("inter/classSpace/getSycnClass")
    /* renamed from: n0 */
    LiveData<C32518b<Result<List<CourseData>>>> m154165n0(@InterfaceC40256t("chatId") String chatId);

    @InterfaceC40242f
    /* renamed from: n1 */
    LiveData<C32518b<CourseQrCode>> m154166n1(@InterfaceC40261y String apiUrl);

    @InterfaceC40242f("teachingClassPhoneManage/phone/updategourpplanname")
    /* renamed from: o */
    LiveData<C32518b<Result>> m154167o(@InterfaceC40256t("courseId") String courseId, @InterfaceC40256t("clazzId") String classId, @InterfaceC40256t("cpi") String cpi, @InterfaceC40256t("groupPlanName") String groupPlanName, @InterfaceC40256t("clazzGroupPlanId") String clazzGroupPlanId);

    @InterfaceC40242f("v2/apis/integral/getIntegral?DB_STRATEGY=COURSEID&STRATEGY_PARA=courseId")
    /* renamed from: o0 */
    LiveData<C35109t<DataModel<List<StudentIntegral>>>> m154168o0(@InterfaceC40256t("courseId") String courseId, @InterfaceC40256t("classId") String classId, @InterfaceC40256t("uids") String uids);

    @InterfaceC40251o("mycourse/batchReOrder")
    @InterfaceC40241e
    /* renamed from: o1 */
    InterfaceC39530d<String> m154169o1(@InterfaceC40240d Map<String, String> map);

    @InterfaceC40251o("widget/teachingPlan/getPPTSameNameCount")
    @InterfaceC40241e
    /* renamed from: p */
    LiveData<C32518b<CourseBaseResponse>> m154170p(@InterfaceC40239c("courseId") String courseId, @InterfaceC40239c("pptData") String pptData, @InterfaceC40239c("parentFolderId") String parentFolderId);

    @InterfaceC40242f("v2/apis/active/getPPTActiveInfo")
    /* renamed from: p0 */
    LiveData<C32518b<Result>> m154171p0(@InterfaceC40256t("activeId") String activeId);

    @InterfaceC40242f("api/xxt/delXXTCourse")
    /* renamed from: p1 */
    InterfaceC39530d<CourseBaseResponse> m154172p1(@InterfaceC40256t("courseid") int courseId);

    @InterfaceC40251o("widget/CWareDataController/deleteCPlansById")
    @InterfaceC40241e
    /* renamed from: q */
    LiveData<C32518b<CourseBaseResponse>> m154173q(@InterfaceC40239c("cPlanIds") String cPlanIds);

    @InterfaceC40251o("widget/teachingPlan/movePPTFiles")
    @InterfaceC40241e
    /* renamed from: q0 */
    LiveData<C32518b<CourseBaseResponse>> m154174q0(@InterfaceC40239c("activeIds") String activeIds, @InterfaceC40239c("fromFileId") String fromFileId, @InterfaceC40239c("toFileId") String toFileId, @InterfaceC40239c("courseId") String courseId);

    @InterfaceC40242f
    /* renamed from: q1 */
    LiveData<C32518b<Result>> m154175q1(@InterfaceC40261y String apiUrl);

    @InterfaceC40242f("teachingClassPhoneManage/phone/getclazzgroupplan")
    /* renamed from: r */
    LiveData<C32518b<Result>> m154176r(@InterfaceC40256t("courseId") String courseId, @InterfaceC40256t("clazzId") String classId, @InterfaceC40256t("cpi") String cpi);

    @InterfaceC40242f("teachingClassPhoneManage/phone/getTeacher")
    /* renamed from: r0 */
    InterfaceC39530d<List<CourseManageItem>> m154177r0(@InterfaceC40256t("courseId") String courseId);

    @InterfaceC40242f("course/coursecopysingle")
    /* renamed from: r1 */
    LiveData<C32518b<CourseBaseResponse>> m154178r1(@InterfaceC40256t("newCourseId") String newCourseId, @InterfaceC40256t("userId") String userId, @InterfaceC40256t("stringDataIds") String stringDataIds, @InterfaceC40256t("enc") String enc, @InterfaceC40256t("copyType") String copyType);

    @InterfaceC40242f("widget/courseClassConfig/getClassConfig")
    /* renamed from: s */
    LiveData<C32518b<Data<WeiXinSetting>>> m154179s(@InterfaceC40256t("classId") String classId);

    @InterfaceC40251o("phone/data/forwardData")
    @InterfaceC40241e
    /* renamed from: s0 */
    InterfaceC39530d<String> m154180s0(@InterfaceC40239c("courseId") String courseId, @InterfaceC40239c("rootId") String rootId, @InterfaceC40239c("dataStr") String dataStr);

    @InterfaceC40242f
    /* renamed from: s1 */
    LiveData<C32518b<Result>> m154181s1(@InterfaceC40261y String apiUrl);

    @InterfaceC40242f
    /* renamed from: t */
    LiveData<C32518b<Result>> m154182t(@InterfaceC40261y String apiUrl);

    @InterfaceC40242f
    /* renamed from: t0 */
    InterfaceC39530d<String> m154183t0(@InterfaceC40261y String apiUrl);

    @InterfaceC40242f
    /* renamed from: t1 */
    LiveData<C32518b<String>> m154184t1(@InterfaceC40261y String url);

    @InterfaceC40242f("analysis/course/tab")
    /* renamed from: u */
    InterfaceC39530d<String> m154185u(@InterfaceC40256t(C30777bt.f117964aN) String puid, @InterfaceC40256t("sign") String sign, @InterfaceC40256t("description") String description, @InterfaceC40256t("enc") String enc, @InterfaceC40256t(C37780q.f139454l) String personid, @InterfaceC40256t("classid") String classid, @InterfaceC40256t("courseid") String courseid);

    @InterfaceC40251o("widget/score/api/changeAllScore")
    @InterfaceC40241e
    /* renamed from: u0 */
    LiveData<C32518b<CourseBaseResponse>> m154186u0(@InterfaceC40239c("userChoosed") String userChoosed, @InterfaceC40239c("courseId") String courseId, @InterfaceC40239c("classid") String classid, @InterfaceC40239c(C33688c.d.f128924q) String score, @InterfaceC40239c("DB_STRATEGY") String DB_STRATEGY, @InterfaceC40239c("STRATEGY_PARA") String STRATEGY_PARA, @InterfaceC40239c("tag") String tag);

    @InterfaceC40242f
    /* renamed from: u1 */
    LiveData<C32518b<Result>> m154187u1(@InterfaceC40261y String apiUrl);

    @InterfaceC40251o("v2/apis/activePlan/createCourseware?DB_STRATEGY=COURSEID&STRATEGY_PARA=courseId")
    @InterfaceC40241e
    /* renamed from: v */
    LiveData<C32518b<CourseBaseResponse>> m154188v(@InterfaceC40239c("courseId") String courseId, @InterfaceC40239c("classId") String classId, @InterfaceC40239c("pptData") String pptData, @InterfaceC40239c("fid") String fid, @InterfaceC40239c("isUpdate") String isUpdate, @InterfaceC40239c("parentFolderId") String parentFolderId);

    @InterfaceC40251o("teachingClassPhoneManage/phone/addClsMultiMember")
    @InterfaceC40241e
    /* renamed from: v0 */
    InterfaceC39530d<String> m154189v0(@InterfaceC40239c("classId") String classId, @InterfaceC40239c("courseId") String courseId, @InterfaceC40239c("memberType") String memberType, @InterfaceC40239c("memberInfo") String memberInfo);

    @InterfaceC40242f("teachingClassPhoneManage/phone/getTeacher")
    /* renamed from: v1 */
    LiveData<C32518b<TeacherCourseManageResponse>> m154190v1(@InterfaceC40256t("courseId") String courseId, @InterfaceC40256t("cpi") String cpi);

    @InterfaceC40242f
    /* renamed from: w */
    InterfaceC39530d<String> m154191w(@InterfaceC40261y String apiUrl);

    @InterfaceC40251o("apis/vclass/createVClass")
    @InterfaceC40241e
    /* renamed from: w0 */
    InterfaceC39530d<String> m154192w0(@InterfaceC40239c("puid") String puid, @InterfaceC40239c("uuid") String uuid, @InterfaceC40239c("type") int type, @InterfaceC40239c("title") String title, @InterfaceC40239c("infoData") String infoData);

    @InterfaceC40251o("teachingClassPhoneManage/phone/clsGroupSetting")
    @InterfaceC40241e
    /* renamed from: w1 */
    LiveData<C32518b<CourseBaseResponse>> m154193w1(@InterfaceC40239c("courseId") String courseId, @InterfaceC40239c("classId") String classId, @InterfaceC40239c("clsGroupName") String clsGroupName, @InterfaceC40239c("clsInnerGroupId") long clsInnerGroupId, @InterfaceC40239c("checkGroupName") int checkGroupName);

    @InterfaceC40251o("v2/apis/activePlan/createTeachingPlanFolder?DB_STRATEGY=COURSEID&STRATEGY_PARA=courseId")
    @InterfaceC40241e
    /* renamed from: x */
    LiveData<C32518b<CourseBaseResponse<ClassPPT>>> m154194x(@InterfaceC40239c("courseId") String courseId, @InterfaceC40239c("name") String name, @InterfaceC40239c("shareType") int shareType, @InterfaceC40239c("parentFolderId") String parentFolderId);

    @InterfaceC40251o("teachingClassPhoneManage/phone/updateClassFiled")
    @InterfaceC40241e
    /* renamed from: x0 */
    LiveData<C32518b<CourseBaseResponse>> m154195x0(@InterfaceC40239c("courseId") String courseId, @InterfaceC40239c("classId") String classId, @InterfaceC40239c("isfiled") String isfiled);

    @InterfaceC40242f
    /* renamed from: x1 */
    InterfaceC39530d<ResponseBody> m154196x1(@InterfaceC40261y String url);

    @InterfaceC40251o("teachingClassPhoneManage/phone/checkClazzNameExists")
    @InterfaceC40241e
    /* renamed from: y */
    LiveData<C32518b<CourseBaseResponse>> m154197y(@InterfaceC40239c("courseId") String courseId, @InterfaceC40239c("teachingClassName") String teachingClassName);

    @InterfaceC40242f
    /* renamed from: y0 */
    LiveData<C32518b<Result>> m154198y0(@InterfaceC40261y String apiUrl);

    @InterfaceC40251o("phone/coursecontroller/updateCourseCover_client?")
    @InterfaceC40241e
    /* renamed from: y1 */
    LiveData<C32518b<Result>> m154199y1(@InterfaceC40240d Map<String, String> map);

    @InterfaceC40242f
    /* renamed from: z */
    InterfaceC39530d<Result> m154200z(@InterfaceC40261y String apiUrl);

    @InterfaceC40251o
    @InterfaceC40241e
    /* renamed from: z0 */
    LiveData<C32518b<Result>> m154201z0(@InterfaceC40261y String cloneCourseUrl, @InterfaceC40240d Map<String, String> map);

    @InterfaceC40251o("teachingClassPhoneManage/phone/clsSetting")
    @InterfaceC40241e
    /* renamed from: z1 */
    LiveData<C32518b<Result>> m154202z1(@InterfaceC40239c("courseId") String courseId, @InterfaceC40239c("classId") String classId, @InterfaceC40239c(PushClientConstants.TAG_CLASS_NAME) String className, @InterfaceC40239c("onlyClassName") String onlyClassName);
}
