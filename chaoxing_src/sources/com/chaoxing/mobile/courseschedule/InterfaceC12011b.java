package com.chaoxing.mobile.courseschedule;

import androidx.lifecycle.LiveData;
import com.chaoxing.libhtmleditor.bean.EditorUpdateResponse;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.mobile.chat.C8560b;
import com.chaoxing.mobile.course.bean.Curriculum;
import com.chaoxing.mobile.course.bean.TData;
import com.chaoxing.mobile.course.bean.ZhiBoStatus;
import com.chaoxing.mobile.course.curriculum.bean.ChaoXingClass;
import com.chaoxing.mobile.course.curriculum.bean.TecentMeeting;
import com.chaoxing.mobile.study.api.Data;
import com.fanzhou.p294to.TMsg;
import com.umeng.analytics.AnalyticsConfig;
import de.C32518b;
import java.util.HashMap;
import t80.InterfaceC40239c;
import t80.InterfaceC40240d;
import t80.InterfaceC40241e;
import t80.InterfaceC40242f;
import t80.InterfaceC40251o;
import t80.InterfaceC40256t;
import t80.InterfaceC40261y;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.courseschedule.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public interface InterfaceC12011b {

    /* renamed from: a */
    public static final String f41301a = "https://kb.chaoxing.com/";

    /* renamed from: b */
    public static final String f41302b = "https://k.chaoxing.com/";

    @InterfaceC40251o("apis/curriculum/updateLessonConfig")
    @InterfaceC40241e
    /* renamed from: a */
    LiveData<C32518b<String>> m46277a(@InterfaceC40239c("puid") String puid, @InterfaceC40239c("lessonId") String lessonId, @InterfaceC40239c("lessonConfigUuid") String lessonConfigUuid, @InterfaceC40239c("courseNoteCid") String courseNoteCid, @InterfaceC40239c("curriculumId") String curriculumId);

    @InterfaceC40242f("apis/curriculum/getZhiboktStatus")
    /* renamed from: b */
    LiveData<C32518b<DataModel<ZhiBoStatus>>> m46278b(@InterfaceC40256t("lessonConfigUuid") String lessonConfigUuid, @InterfaceC40256t("lessonId") String lessonId, @InterfaceC40256t("curriculumId") String curriculumId);

    @InterfaceC40251o("apis/curriculum/updateLessonConfig")
    @InterfaceC40241e
    /* renamed from: c */
    LiveData<C32518b<String>> m46279c(@InterfaceC40239c("puid") String puid, @InterfaceC40239c("lessonId") String lessonId, @InterfaceC40239c("lessonConfigUuid") String lessonConfigUuid, @InterfaceC40239c("location") String location, @InterfaceC40239c("onlineLocation") String onlineLocation, @InterfaceC40239c(C8560b.f28103g0) String meetCode, @InterfaceC40239c("updateLocationType") int updateLocationType, @InterfaceC40239c("curriculumId") String curriculumId);

    @InterfaceC40242f("apis/curriculum/getSchedulePlugin")
    /* renamed from: d */
    LiveData<C32518b<Data<EditorUpdateResponse>>> m46280d(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("pluginVersion") String pluginVersion);

    @InterfaceC40242f
    /* renamed from: e */
    LiveData<C32518b<TData<String>>> m46281e(@InterfaceC40261y String url, @InterfaceC40256t("puid") String puid, @InterfaceC40256t("curriculumCode") String curriculumCode, @InterfaceC40256t("lessonCode") String lessonCode, @InterfaceC40256t("queryType") String queryType);

    @InterfaceC40242f("apis/curriculum/getLesson")
    /* renamed from: f */
    LiveData<C32518b<TMsg<Curriculum>>> m46282f(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("lessonConfigUuid") String lessonConfigUuid, @InterfaceC40256t("lessonId") String lessonId, @InterfaceC40256t("curriculumId") String curriculumId);

    @InterfaceC40251o("apis/meet/createOtherMeeting?meeting_type=0")
    @InterfaceC40241e
    /* renamed from: g */
    LiveData<C32518b<DataModel<TecentMeeting>>> m46283g(@InterfaceC40239c("isOAuth") int isOAuth, @InterfaceC40239c("title") String title, @InterfaceC40239c("puid") String puid, @InterfaceC40239c(AnalyticsConfig.RTD_START_TIME) long startTime, @InterfaceC40239c("endTime") long endTime, @InterfaceC40239c("fid") String fid);

    @InterfaceC40251o("apis/tencent/getTencentMeetingBind")
    @InterfaceC40241e
    /* renamed from: h */
    LiveData<C32518b<DataModel<String>>> m46284h(@InterfaceC40239c("puid") String puid, @InterfaceC40239c("fid") String fid);

    @InterfaceC40251o("apis/curriculum/updateLessonConfig")
    @InterfaceC40241e
    /* renamed from: i */
    LiveData<C32518b<DataModel>> m46285i(@InterfaceC40240d HashMap<String, String> map);

    @InterfaceC40251o("apis/curriculum/updateLessonConfig")
    @InterfaceC40241e
    /* renamed from: j */
    LiveData<C32518b<String>> m46286j(@InterfaceC40239c("puid") String puid, @InterfaceC40239c("lessonId") String lessonId, @InterfaceC40239c("lessonConfigUuid") String lessonConfigUuid, @InterfaceC40239c("teachPlanPPTObjectId") String teachPlanPPTObjectId, @InterfaceC40239c("teachPlanId") String teachPlanId, @InterfaceC40239c("teachPlanName") String teachPlanName, @InterfaceC40239c("curriculumId") String curriculumId);

    @InterfaceC40251o("apis/curriculum/createCXMeet")
    @InterfaceC40241e
    /* renamed from: k */
    LiveData<C32518b<DataModel<ChaoXingClass>>> m46287k(@InterfaceC40239c("courseId") String courseId, @InterfaceC40239c("classId") String classId, @InterfaceC40239c("title") String title, @InterfaceC40239c("puid") String puid);
}
