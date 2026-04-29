package eg;

import androidx.lifecycle.LiveData;
import com.chaoxing.mobile.chat.C8560b;
import com.chaoxing.mobile.conferencesw.CmdMeetRtcBroadcastScreenActivity;
import com.chaoxing.mobile.conferencesw.bean.ChannelTokenInfo;
import com.chaoxing.mobile.conferencesw.bean.CourseTeacherData;
import com.chaoxing.mobile.conferencesw.bean.LessonGroupData;
import com.chaoxing.mobile.conferencesw.bean.MeetExtend;
import com.chaoxing.mobile.conferencesw.bean.MeetRecordData;
import com.chaoxing.mobile.conferencesw.bean.MeetRoomBgData;
import com.chaoxing.mobile.conferencesw.bean.MeetingBean;
import com.chaoxing.mobile.conferencesw.bean.VirtureBgBean;
import com.chaoxing.study.common.httpclient.ResponseData2;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.fanzhou.p294to.TData;
import com.fanzhou.p294to.TDataListNew;
import com.fanzhou.p294to.TMsg;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.umeng.analytics.AnalyticsConfig;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import de.C32518b;
import java.util.HashMap;
import java.util.Map;
import okhttp3.MultipartBody;
import p678j9.C35109t;
import retrofit2.InterfaceC39530d;
import t80.InterfaceC40237a;
import t80.InterfaceC40239c;
import t80.InterfaceC40241e;
import t80.InterfaceC40242f;
import t80.InterfaceC40251o;
import t80.InterfaceC40256t;
import t80.InterfaceC40257u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: eg.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public interface InterfaceC32814d {

    /* renamed from: a */
    public static final String f126479a = "https://k.chaoxing.com/";

    /* renamed from: b */
    public static final String f126480b = "https://appswh.chaoxing.com/";

    /* renamed from: c */
    public static final String f126481c = "https://specialpack.chaoxing.com/";

    @InterfaceC40242f("res/html/gpoint.html")
    /* renamed from: A */
    LiveData<C32518b<TData<String>>> m133448A(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("meetcode") String meetcode, @InterfaceC40256t("meetid") int meetid, @InterfaceC40256t("createid") String createid, @InterfaceC40256t("join") int join, @InterfaceC40256t("out") int out);

    @InterfaceC40242f("apis/meet/checkJoinPwd")
    /* renamed from: B */
    LiveData<C32518b<TData<Map<String, Object>>>> m133449B(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("uuid") String uuid, @InterfaceC40256t("joinPwd") String joinPwd, @InterfaceC40256t("qrcode") String qrcode, @InterfaceC40256t("nextNotEnterPwd") int nextNotEnterPwd);

    @InterfaceC40242f("apis/meet/getMeeting")
    /* renamed from: C */
    LiveData<C32518b<TData<MeetingBean>>> m133450C(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("uuid") String uuid, @InterfaceC40256t("classid") String classid, @InterfaceC40256t("qrcode") String qrcode, @InterfaceC40256t(SocializeProtocolConstants.PROTOCOL_KEY_EXTEND) String ext, @InterfaceC40256t("from") String from);

    @InterfaceC40242f("apis/meet/getTeachers")
    /* renamed from: D */
    LiveData<C32518b<TData<CourseTeacherData>>> m133451D(@InterfaceC40256t("courseId") String courseId, @InterfaceC40256t("uuid") String uuid, @InterfaceC40256t("qrcode") String qrcode);

    @InterfaceC40242f("apis/record/pauseRecord")
    /* renamed from: E */
    LiveData<C32518b<TData<String>>> m133452E(@InterfaceC40256t("meet_uuid") String meet_uuid, @InterfaceC40256t("recoding_id") String recoding_id, @InterfaceC40256t("resourceId") String resourceId, @InterfaceC40256t("sid") String sid);

    @InterfaceC40251o("apis/record/continueRecord")
    @InterfaceC40241e
    /* renamed from: F */
    LiveData<C32518b<TData<MeetRecordData>>> m133453F(@InterfaceC40239c("viewMaxUid") int viewMaxUid, @InterfaceC40239c("meet_uuid") String meet_uuid, @InterfaceC40239c("recoding_id") String recoding_id, @InterfaceC40239c("openVideoPeople") String openVideoPeople, @InterfaceC40239c("openAudioPeople") String openAudioPeople, @InterfaceC40239c("tag") int tag);

    @InterfaceC40242f("apis/meet/endMeeting")
    /* renamed from: G */
    LiveData<C32518b<TData<String>>> m133454G(@InterfaceC40257u HashMap<String, String> map);

    @InterfaceC40242f("apis/feedback/pushLog")
    /* renamed from: H */
    LiveData<C32518b<TData<String>>> m133455H(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("version") String version, @InterfaceC40256t("type") int type, @InterfaceC40256t("objectId") String objectId, @InterfaceC40256t("systemVersion") String systemVersion, @InterfaceC40256t("deviceModel") String deviceModel, @InterfaceC40256t("feedBackIdStr") String feedBackIdStr, @InterfaceC40256t("description") String description, @InterfaceC40256t("reportType") String reportType);

    @InterfaceC40242f("apis/meet/getMeetRoomBg")
    /* renamed from: I */
    LiveData<C32518b<TData<MeetRoomBgData>>> m133456I(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("uuid") String uuid);

    @InterfaceC40251o("apis/meet/meetSet")
    @InterfaceC40241e
    /* renamed from: J */
    LiveData<C32518b<TData<String>>> m133457J(@InterfaceC40239c("puid") String puid, @InterfaceC40239c("uuid") String meetUUid, @InterfaceC40239c("params") String params, @InterfaceC40239c("activityId") long activityId, @InterfaceC40239c("groupId") long groupId);

    @InterfaceC40251o("apis/sensitive/superDunCheckImg")
    @InterfaceC40241e
    /* renamed from: K */
    LiveData<C32518b<TData<String>>> m133458K(@InterfaceC40239c("imgUrl") String imgUrl, @InterfaceC40239c("checkConUuid") String checkConUuid, @InterfaceC40239c("meetUuid") String meetUuid, @InterfaceC40239c("puid") String puid, @InterfaceC40239c("checkType") int checkType);

    @InterfaceC40242f("apis/meet/getVirtualBg")
    /* renamed from: L */
    LiveData<C32518b<TDataListNew<VirtureBgBean>>> m133459L(@InterfaceC40256t("puid") String puid);

    @InterfaceC40242f("apis/group/stopGroupActivity")
    /* renamed from: M */
    LiveData<C32518b<TData<String>>> m133460M(@InterfaceC40256t("meet_uuid") String meet_uuid, @InterfaceC40256t("classId") String classId, @InterfaceC40256t("activityId") String activityId);

    @InterfaceC40242f("apis/live/endLive")
    /* renamed from: a */
    InterfaceC39530d<TData<String>> m133461a(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("liveId") String liveId);

    @InterfaceC40242f("apis/rongke/getChannelMemberCount")
    /* renamed from: b */
    LiveData<C32518b<TData<String>>> m133462b(@InterfaceC40256t("channelCodes") String channelCodes, @InterfaceC40256t("activityId") String activityId);

    @InterfaceC40242f("apis/group/queryDetailGroup")
    /* renamed from: c */
    LiveData<C32518b<TData<LessonGroupData>>> m133463c(@InterfaceC40256t("meet_uuid") String meet_uuid, @InterfaceC40256t("meet_classId") String meet_classId, @InterfaceC40256t("activityId") String activityId, @InterfaceC40256t("type") int type);

    @InterfaceC40251o("apis/meet/shareScreenPointer")
    @InterfaceC40241e
    /* renamed from: d */
    LiveData<C32518b<TData<ContactPersonInfo>>> m133464d(@InterfaceC40239c(CmdMeetRtcBroadcastScreenActivity.f36995E) String shareUid, @InterfaceC40239c("uuid") String meetUUid, @InterfaceC40239c("isEnd") int isEnd, @InterfaceC40239c(RemoteMessageConst.Notification.CHANNEL_ID) String channelId, @InterfaceC40239c("openVideoPeople") String openVideoPeople, @InterfaceC40239c("tag") int tag, @InterfaceC40239c("groupId") String groupId, @InterfaceC40239c("activityId") String activityId);

    @InterfaceC40242f("apis/record/endRecord")
    /* renamed from: e */
    LiveData<C32518b<TData<String>>> m133465e(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("uuid") String uuid, @InterfaceC40256t("recoding_id") String recoding_id, @InterfaceC40256t("resourceId") String resourceId, @InterfaceC40256t("sid") String sid);

    @InterfaceC40242f("apis/meet/addVirtualBg")
    /* renamed from: f */
    LiveData<C32518b<TData<String>>> m133466f(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("url") String url);

    @InterfaceC40242f("apis/meet/getWatermarkInfo")
    /* renamed from: g */
    LiveData<C32518b<TDataListNew<String>>> m133467g(@InterfaceC40256t("uuid") String uuid, @InterfaceC40256t("puid") String puid, @InterfaceC40256t("name") String name, @InterfaceC40256t("fid") String fid, @InterfaceC40256t("schoolName") String schoolName, @InterfaceC40256t("phone") String phone, @InterfaceC40256t("aliasName") String aliasName);

    @InterfaceC40242f("apis/meet/meetSet")
    /* renamed from: h */
    LiveData<C32518b<TData<String>>> m133468h(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("uuid") String meetUUid, @InterfaceC40256t("type") String type, @InterfaceC40256t("value") int value);

    @InterfaceC40242f("apis/meet/getMeetingRoomid")
    /* renamed from: i */
    LiveData<C32518b<TData<String>>> m133469i(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("qrcode") String qrcode);

    @InterfaceC40242f("apis/meet/createMeeting")
    /* renamed from: j */
    LiveData<C32518b<TData<String>>> m133470j(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("title") String title, @InterfaceC40256t("type") int type, @InterfaceC40256t(AnalyticsConfig.RTD_START_TIME) long startTime, @InterfaceC40256t("endTime") long endTime, @InterfaceC40256t("uuid") String uuid);

    @InterfaceC40251o("apis/record/updateRecordLayout")
    @InterfaceC40241e
    /* renamed from: k */
    LiveData<C32518b<TData<String>>> m133471k(@InterfaceC40239c("puid") String puid, @InterfaceC40239c("uuid") String uuid, @InterfaceC40239c("recoding_id") String recoding_id, @InterfaceC40239c("resourceId") String resourceId, @InterfaceC40239c("sid") String sid, @InterfaceC40239c("viewMaxUid") String viewMaxUid, @InterfaceC40239c("viewMaxState") String viewMaxState, @InterfaceC40239c("openVideoPeople") String openVideoPeople, @InterfaceC40239c("openAudioPeople") String openAudioPeople, @InterfaceC40239c("tag") int tag);

    @InterfaceC40242f("apis/meet/getMeetOpenStatus")
    /* renamed from: l */
    LiveData<C32518b<TData<Boolean>>> m133472l(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("fid") String fid);

    @InterfaceC40251o("apis/record/queryRecord")
    @InterfaceC40241e
    /* renamed from: m */
    LiveData<C32518b<TData<String>>> m133473m(@InterfaceC40239c("puid") String puid, @InterfaceC40239c("uuid") String uuid, @InterfaceC40239c("recoding_id") String recoding_id, @InterfaceC40239c("resourceId") String resourceId, @InterfaceC40239c("sid") String sid, @InterfaceC40239c(CmdMeetRtcBroadcastScreenActivity.f36995E) String shareUid, @InterfaceC40239c("openVideoPeople") String openVideoPeople, @InterfaceC40239c("openAudioPeople") String openAudioPeople, @InterfaceC40239c("tag") int tag);

    @InterfaceC40242f("res/html/ypoint.html")
    /* renamed from: n */
    LiveData<C32518b<TData<String>>> m133474n(@InterfaceC40256t("meetid") int meetid, @InterfaceC40256t("meetcode") String meetcode, @InterfaceC40256t("puid") String puid, @InterfaceC40256t("level") int level);

    @InterfaceC40242f("board/apis/mainscreen/getChannelTokenInfo")
    /* renamed from: o */
    LiveData<C32518b<TMsg<ChannelTokenInfo>>> m133475o(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("myPuid") String myPuid, @InterfaceC40256t("channelCode") String channelCode);

    @InterfaceC40242f("apis/meet/addClientActiveLog")
    /* renamed from: p */
    LiveData<C32518b<TData<String>>> m133476p(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("idCode") String idCode, @InterfaceC40256t("type") int type);

    @InterfaceC40242f("apis/meet/getMeetingSetting")
    /* renamed from: q */
    LiveData<C32518b<TData<MeetExtend>>> m133477q(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("uuid") String meetUUid, @InterfaceC40256t("activityId") long activityId);

    @InterfaceC40242f("apis/meet/retainMeet")
    /* renamed from: r */
    LiveData<C32518b<TData<String>>> m133478r(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("qrcode") String qrcode, @InterfaceC40256t("uuid") String uuid, @InterfaceC40256t("type") int type);

    @InterfaceC40242f("apis/meet/updateMeetTeacher")
    /* renamed from: s */
    LiveData<C35109t<ResponseData2>> m133479s(@InterfaceC40256t("uuid") String uuid, @InterfaceC40256t("operatePuid") String operatePuid, @InterfaceC40256t("puid") String puid, @InterfaceC40256t("action") String action);

    @InterfaceC40251o("apis/log/uploadLog")
    /* renamed from: t */
    LiveData<C32518b<TData<String>>> m133480t(@InterfaceC40237a MultipartBody file);

    @InterfaceC40251o("apis/record/startRecord")
    @InterfaceC40241e
    /* renamed from: u */
    LiveData<C32518b<TData<MeetRecordData>>> m133481u(@InterfaceC40239c("puid") String puid, @InterfaceC40239c("uuid") String uuid, @InterfaceC40239c(CmdMeetRtcBroadcastScreenActivity.f36995E) String shareUid, @InterfaceC40239c("openVideoPeople") String openVideoPeople, @InterfaceC40239c("openAudioPeople") String openAudioPeople, @InterfaceC40239c("tag") int tag, @InterfaceC40239c("autoRecord") int autoRecord);

    @InterfaceC40242f("apis/meet/delVirtualBg")
    /* renamed from: v */
    LiveData<C32518b<TData<String>>> m133482v(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("url") String url);

    @InterfaceC40242f("board/apis/showrecord/checkBroadcastStatus")
    /* renamed from: w */
    LiveData<C32518b<TData<String>>> m133483w(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("mainScreenDeviceId") String mainScreenDeviceId, @InterfaceC40256t(C8560b.f28091a0) String requestUuid);

    @InterfaceC40242f("pc/meet/group/managerGroup")
    /* renamed from: x */
    LiveData<C32518b<TData<String>>> m133484x(@InterfaceC40256t("meet_uuid") String meet_uuid, @InterfaceC40256t("activityId") String activityId, @InterfaceC40256t("groupId") long groupId, @InterfaceC40256t("userAttendIds") String userAttendIds, @InterfaceC40256t("opt") int opt);

    @InterfaceC40242f("apis/sensitive/sendViolationNotice")
    /* renamed from: y */
    LiveData<C32518b<TData<String>>> m133485y(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("violationIdStr") String violationIdStr);

    @InterfaceC40242f("apis/meet/delClazzUser")
    /* renamed from: z */
    LiveData<C32518b<TData<String>>> m133486z(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("memberPuid") String memberPuid, @InterfaceC40256t("classId") String classId, @InterfaceC40256t("uuid") String uuid, @InterfaceC40256t("isBan") int isBan);
}
