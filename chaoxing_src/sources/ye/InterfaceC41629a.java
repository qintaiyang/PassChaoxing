package ye;

import androidx.core.app.NotificationCompat;
import androidx.lifecycle.LiveData;
import bf.C2964q;
import com.chaoxing.fanya.common.model.OpenClassInfo;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.chat.C8560b;
import com.chaoxing.mobile.chat.MessageSpecies;
import com.chaoxing.mobile.chat.bean.ChatAppBean;
import com.chaoxing.mobile.chat.bean.ChatGroupPublicBean;
import com.chaoxing.mobile.chat.bean.ClientInfoBean;
import com.chaoxing.mobile.chat.bean.CodeData;
import com.chaoxing.mobile.chat.bean.CustomerServiceInfo;
import com.chaoxing.mobile.chat.bean.DataChatRecord;
import com.chaoxing.mobile.chat.bean.DeviceDetectResponse;
import com.chaoxing.mobile.chat.bean.GroupChatInfo;
import com.chaoxing.mobile.chat.bean.LoginReportResponse;
import com.chaoxing.mobile.chat.bean.MissionStatusBean;
import com.chaoxing.mobile.chat.bean.SendMessageToSelfResponse;
import com.chaoxing.mobile.chat.bean.SettingPermissionSuBean;
import com.chaoxing.mobile.chat.bean.TopBean;
import com.chaoxing.mobile.chat.manager.C8683a;
import com.chaoxing.mobile.chat.widget.C10256w;
import com.chaoxing.mobile.group.TTopicDataList;
import com.chaoxing.mobile.group.bean.PariseItem;
import com.chaoxing.study.common.httpclient.ResponseData2;
import com.chaoxing.study.common.httpclient.ResponseMsg;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.fanzhou.loader.Result;
import com.fanzhou.p294to.TData;
import com.fanzhou.p294to.TDataList;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.networkbench.agent.impl.harvest.ConfigurationName;
import com.rongkecloud.chat.p437db.table.ChatTableChatsProperty;
import com.tencent.open.SocialConstants;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import de.C32518b;
import java.util.List;
import java.util.Map;
import me.C37737b;
import okhttp3.MultipartBody;
import okhttp3.ResponseBody;
import p502d2.C32378c;
import p678j9.C35109t;
import retrofit2.InterfaceC39530d;
import t80.InterfaceC40237a;
import t80.InterfaceC40239c;
import t80.InterfaceC40240d;
import t80.InterfaceC40241e;
import t80.InterfaceC40242f;
import t80.InterfaceC40251o;
import t80.InterfaceC40256t;
import t80.InterfaceC40257u;
import t80.InterfaceC40259w;
import t80.InterfaceC40261y;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ye.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public interface InterfaceC41629a {

    /* renamed from: a */
    public static final String f151104a = "https://cv-p.chaoxing.com/";

    /* renamed from: b */
    public static final String f151105b = "https://vspace.chaoxing.com/";

    /* renamed from: c */
    public static final String f151106c = "https://gpt.chaoxing.com/";

    /* renamed from: d */
    public static final String f151107d = "https://k.chaoxing.com/";

    /* renamed from: e */
    public static final String f151108e = "https://appswh.chaoxing.com/";

    /* renamed from: f */
    public static final String f151109f = "https://jcuc.chaoxing.com";

    /* renamed from: g */
    public static final String f151110g = "https://detect.chaoxing.com/";

    @InterfaceC40242f("apis/chatapp/getChatApps")
    /* renamed from: A */
    LiveData<C32518b<TDataList<ChatAppBean>>> m168538A(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("chatId") String chatId);

    @InterfaceC40242f("classSpace/exitClassSpace")
    /* renamed from: B */
    LiveData<C32518b<String>> m168539B(@InterfaceC40256t("chatId") String chatId);

    @InterfaceC40251o("apis/message/updateSessionTop")
    @InterfaceC40241e
    /* renamed from: C */
    InterfaceC39530d<ResponseData2<String>> m168540C(@InterfaceC40239c("puid") String puid, @InterfaceC40239c("operateArrayStr") String operateArrayStr);

    @InterfaceC40242f("apis/im/updatetChatGroupsInfo")
    /* renamed from: D */
    InterfaceC39530d<TData<String>> m168541D(@InterfaceC40256t("groupid") String groupid, @InterfaceC40256t("groupname") String groupname, @InterfaceC40256t(SocialConstants.PARAM_APP_DESC) String desc, @InterfaceC40256t("maxusers") String maxusers);

    @InterfaceC40242f("apis/other/ignoreLogin")
    /* renamed from: E */
    LiveData<C35109t<ResponseMsg<String>>> m168542E(@InterfaceC40256t("versionAUa") String versionAUa, @InterfaceC40256t("versionBUa") String versionBUa);

    @InterfaceC40242f("apis/dept/creatUnitDeptChatGroups")
    /* renamed from: F */
    InterfaceC39530d<String> m168543F(@InterfaceC40257u Map<String, String> map);

    @InterfaceC40251o("openai/v1/chat/completions")
    @InterfaceC40241e
    /* renamed from: G */
    LiveData<C32518b<String>> m168544G(@InterfaceC40239c(C8683a.f28430c) String openai, @InterfaceC40239c("imUsername") String imUsername, @InterfaceC40239c("puid") String puid, @InterfaceC40239c("fid") String fid);

    @InterfaceC40242f("liveAPI/allLivingByChatId")
    /* renamed from: H */
    InterfaceC39530d<String> m168545H(@InterfaceC40256t("chatId") String chatId);

    @InterfaceC40242f("apis/im/updatetChatGroupName")
    /* renamed from: I */
    InterfaceC39530d<TData<String>> m168546I(@InterfaceC40256t("groupid") String groupid, @InterfaceC40256t("groupname") String groupname);

    @InterfaceC40251o("classSpace/addChat")
    @InterfaceC40241e
    /* renamed from: J */
    InterfaceC39530d<String> m168547J(@InterfaceC40240d Map<String, Object> map);

    @InterfaceC40242f("api/detect/offline")
    /* renamed from: K */
    InterfaceC39530d<String> m168548K(@InterfaceC40256t("product") String product, @InterfaceC40256t("deviceId") String deviceId);

    @InterfaceC40242f("classSpace/updExitSwitch")
    /* renamed from: L */
    LiveData<C32518b<String>> m168549L(@InterfaceC40256t("chatId") String chatId, @InterfaceC40256t("exitSwitch") String exitSwitch);

    @InterfaceC40242f("apis/im/muteChatGroup")
    /* renamed from: M */
    InterfaceC39530d<TData<String>> m168550M(@InterfaceC40256t("id") String groupid, @InterfaceC40256t(NotificationCompat.GROUP_KEY_SILENT) String silent, @InterfaceC40256t("sendCmd") String sendCmd);

    @InterfaceC40242f("api/class/c/setting/permission/su")
    /* renamed from: N */
    LiveData<C32518b<CodeData<SettingPermissionSuBean>>> m168551N(@InterfaceC40256t("sid") String sid, @InterfaceC40256t("air") String air, @InterfaceC40256t("time") String time);

    @InterfaceC40251o("apis/im/sendMsgForClent")
    @InterfaceC40241e
    /* renamed from: O */
    LiveData<C35109t<ResponseData2<SendMessageToSelfResponse>>> m168552O(@InterfaceC40239c("msg") String msg, @InterfaceC40239c(SocializeProtocolConstants.PROTOCOL_KEY_EXTEND) String ext, @InterfaceC40239c("type") String type);

    @InterfaceC40251o("classSpace/delSpaceUser")
    @InterfaceC40241e
    /* renamed from: P */
    InterfaceC39530d<String> m168553P(@InterfaceC40240d Map<String, Object> map);

    @InterfaceC40242f("api/detect/login")
    /* renamed from: Q */
    InterfaceC39530d<LoginReportResponse> m168554Q(@InterfaceC40256t("product") String product, @InterfaceC40256t("appName") String appName, @InterfaceC40256t(C10256w.f34820B) String deviceName, @InterfaceC40256t("huanxinId") String huanxinId);

    @InterfaceC40251o("apis/message/getClientInfo")
    @InterfaceC40241e
    /* renamed from: R */
    InterfaceC39530d<TData<ClientInfoBean>> m168555R(@InterfaceC40239c("puid") String puid, @InterfaceC40239c("myPuid") String myPuid);

    @InterfaceC40242f("apis/meet/getTokens")
    /* renamed from: S */
    InterfaceC39530d<String> m168556S(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("channel") String channel);

    @InterfaceC40251o("apis/im/addUsersToGroupBatchV2")
    @InterfaceC40241e
    /* renamed from: T */
    InterfaceC39530d<TData<String>> m168557T(@InterfaceC40239c("groupid") String groupid, @InterfaceC40239c("vs") String vs2, @InterfaceC40240d Map<String, Object> map);

    @InterfaceC40242f("apis/message/getChatRoomHistory")
    /* renamed from: U */
    LiveData<C32518b<DataChatRecord>> m168558U(@InterfaceC40256t(RemoteMessageConst.MSGID) String msgId, @InterfaceC40256t("last_msg_time") long last_msg_time, @InterfaceC40256t("pageSize") int pageSize);

    @InterfaceC40242f("ppt/activeAPI/courseactivelist")
    /* renamed from: V */
    LiveData<C32518b<MissionStatusBean>> m168559V(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("status") String status, @InterfaceC40256t("page") String page, @InterfaceC40256t("pageSize") String pageSize);

    @InterfaceC40242f("apis/groupnotice/getNewLastAnnounce")
    /* renamed from: W */
    LiveData<C32518b<TData<ChatGroupPublicBean>>> m168560W(@InterfaceC40256t("chatId") String chatId);

    @InterfaceC40251o("board/apis/showrecord/updateStuShowRecord")
    @InterfaceC40241e
    /* renamed from: X */
    InterfaceC39530d<String> m168561X(@InterfaceC40239c("puid") String puid, @InterfaceC40239c("status") int status, @InterfaceC40239c("meetUuid") String meetUuid, @InterfaceC40239c(C8560b.f28091a0) String requestUuid, @InterfaceC40239c("deviceId") String deviceId);

    @InterfaceC40242f("apis/groupnotice/pullLastAnnounce")
    /* renamed from: Y */
    LiveData<C32518b<TData<ChatGroupPublicBean>>> m168562Y(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("chatId") String chatId);

    @InterfaceC40242f("classSpace/disableClassSpace")
    /* renamed from: Z */
    LiveData<C32518b<String>> m168563Z(@InterfaceC40256t("chatId") String chatId);

    @InterfaceC40259w
    @InterfaceC40242f
    /* renamed from: a */
    InterfaceC39530d<ResponseBody> m168564a(@InterfaceC40261y String fileUrl);

    @InterfaceC40251o("apis/im/addUsersToGroupBatchFor104V2")
    @InterfaceC40241e
    /* renamed from: a0 */
    InterfaceC39530d<TData<String>> m168565a0(@InterfaceC40239c("groupid") String groupid, @InterfaceC40239c("vs") String vs2, @InterfaceC40240d Map<String, Object> map);

    @InterfaceC40251o("apis/message/addClientInfo")
    @InterfaceC40241e
    /* renamed from: b */
    InterfaceC39530d<String> m168566b(@InterfaceC40239c("puid") String puid, @InterfaceC40239c("device") String device, @InterfaceC40239c("clientVersion") String clientVersion, @InterfaceC40239c(C32378c.f125370m) int apiVersion);

    @InterfaceC40251o("apis/message/getSpecies")
    @InterfaceC40241e
    /* renamed from: b0 */
    LiveData<C32518b<TDataList<MessageSpecies>>> m168567b0(@InterfaceC40239c("puid") String puid, @InterfaceC40239c("sign") String sign, @InterfaceC40239c("version") String version, @InterfaceC40239c("fid") String fid);

    @InterfaceC40242f("classSpace/chatTransfer")
    /* renamed from: c */
    LiveData<C32518b<TData<String>>> m168568c(@InterfaceC40256t("chatId") String chatId, @InterfaceC40256t("userId") String userId);

    @InterfaceC40242f("api/detect/logout")
    /* renamed from: c0 */
    InterfaceC39530d<String> m168569c0(@InterfaceC40256t("product") String product, @InterfaceC40256t("huanxinId") String huanxinId, @InterfaceC40256t("version") long version);

    @InterfaceC40251o("apis/im/sendMsgImage")
    /* renamed from: d */
    LiveData<C35109t<ResponseData2<SendMessageToSelfResponse>>> m168570d(@InterfaceC40237a MultipartBody build);

    @InterfaceC40242f("classSpace/getExitSwitch")
    /* renamed from: d0 */
    LiveData<C32518b<String>> m168571d0(@InterfaceC40256t("chatId") String chatId);

    @InterfaceC40242f("apis/message/getSessionTopList")
    /* renamed from: e */
    InterfaceC39530d<ResponseData2<List<TopBean>>> m168572e(@InterfaceC40256t("puid") String puid);

    @InterfaceC40251o("apis/im/syncChatGroupAdmin")
    @InterfaceC40241e
    /* renamed from: e0 */
    LiveData<C32518b<TData<String>>> m168573e0(@InterfaceC40239c("id") String groupId);

    @InterfaceC40242f("apis/im/addUser2Chatgroup4C")
    /* renamed from: f */
    InterfaceC39530d<TData<String>> m168574f(@InterfaceC40256t("groupid") String groupid);

    @InterfaceC40242f("apis/dept/creatCustomDeptChatGroups")
    /* renamed from: f0 */
    InterfaceC39530d<String> m168575f0(@InterfaceC40257u Map<String, String> map);

    @InterfaceC40242f("apis/im/delUsersToGroupBatch")
    /* renamed from: g */
    InterfaceC39530d<TData<String>> m168576g(@InterfaceC40256t("groupid") String groupid, @InterfaceC40256t(C2964q.f3067f) String members);

    @InterfaceC40242f("api/detect/heart")
    /* renamed from: g0 */
    InterfaceC39530d<LoginReportResponse> m168577g0(@InterfaceC40256t("product") String product, @InterfaceC40256t("appName") String appName, @InterfaceC40256t(C10256w.f34820B) String deviceName, @InterfaceC40256t("huanxinId") String huanxinId, @InterfaceC40256t("version") long version);

    @InterfaceC40242f("courseapi/helloinfo")
    /* renamed from: h */
    InterfaceC39530d<TData<List<Attachment>>> m168578h(@InterfaceC40256t(ChatTableChatsProperty.CHAT_ID) String chatid);

    @InterfaceC40251o("board/apis/showrecord/checkPopStatus")
    @InterfaceC40241e
    /* renamed from: h0 */
    InterfaceC39530d<String> m168579h0(@InterfaceC40239c("puid") String puid, @InterfaceC40239c("deviceId") String deviceId, @InterfaceC40239c(C8560b.f28091a0) String requestUuid);

    @InterfaceC40251o("classSpace/addSpaceUser")
    @InterfaceC40241e
    /* renamed from: i */
    InterfaceC39530d<String> m168580i(@InterfaceC40240d Map<String, Object> map);

    @InterfaceC40251o("apis/robot/getAnswerByRobot")
    @InterfaceC40241e
    /* renamed from: i0 */
    InterfaceC39530d<String> m168581i0(@InterfaceC40239c("questionContent") String questionContent, @InterfaceC40239c("userPuid") String userPuid, @InterfaceC40239c("groupId") String groupId, @InterfaceC40239c("name") String name, @InterfaceC40239c("atToInfo") String atToInfo, @InterfaceC40239c("robotUid") String robotUid, @InterfaceC40239c("robotId") String robotId);

    @InterfaceC40242f("classSpace/updChatName")
    /* renamed from: j */
    InterfaceC39530d<String> m168582j(@InterfaceC40256t("chatId") String chatId, @InterfaceC40256t("name") String name);

    @InterfaceC40242f("apis/im/delUsersToGroupBatchFor104")
    /* renamed from: k */
    InterfaceC39530d<TData<String>> m168583k(@InterfaceC40256t("groupid") String groupid, @InterfaceC40256t(C2964q.f3067f) String members);

    @InterfaceC40251o("apis/im/creatChatGroups")
    @InterfaceC40241e
    /* renamed from: l */
    InterfaceC39530d<String> m168584l(@InterfaceC40240d Map<String, Object> map);

    @InterfaceC40242f("apis/circle/getCirclesByGroupChat")
    /* renamed from: m */
    LiveData<C32518b<TDataList<GroupChatInfo>>> m168585m(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("groupChatIds") String groupChatIds);

    @InterfaceC40242f("visit/doarchive/student")
    /* renamed from: n */
    InterfaceC39530d<String> m168586n(@InterfaceC40256t("clazzid") String clazzid);

    @InterfaceC40242f("apis/message/myPraiseListWithPoff")
    /* renamed from: o */
    LiveData<C35109t<TTopicDataList<PariseItem>>> m168587o(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("lastValue") String lastValue, @InterfaceC40256t("pageSize") int pageSize);

    @InterfaceC40242f("courseapi/msg-list")
    /* renamed from: p */
    InterfaceC39530d<String> m168588p(@InterfaceC40256t("clazzid") String clazzid, @InterfaceC40256t(ConfigurationName.CELLINFO_LIMIT) String limit, @InterfaceC40256t("offset") String offset);

    @InterfaceC40242f("api/detect/devices")
    /* renamed from: q */
    InterfaceC39530d<DeviceDetectResponse> m168589q(@InterfaceC40256t("product") String product);

    @InterfaceC40251o("openai/v1/chat/completions2")
    @InterfaceC40241e
    /* renamed from: r */
    LiveData<C32518b<String>> m168590r(@InterfaceC40239c(C8683a.f28430c) String openai, @InterfaceC40239c("imUsername") String imUsername, @InterfaceC40239c("puid") String puid, @InterfaceC40239c("fid") String fid, @InterfaceC40239c("chatId") String chatId, @InterfaceC40239c("chatType") String chatType, @InterfaceC40239c(RemoteMessageConst.MSGID) String msgId, @InterfaceC40239c("msgType") String msgType, @InterfaceC40239c(SocializeProtocolConstants.PROTOCOL_KEY_EXTEND) String ext);

    @InterfaceC40242f("apis/user/searchUserByPhoenOrIncode")
    /* renamed from: s */
    InterfaceC39530d<TDataList<ContactPersonInfo>> m168591s(@InterfaceC40256t("kw") String kw2, @InterfaceC40256t("page") int page, @InterfaceC40256t("pageSize") int pageSize);

    @InterfaceC40242f("apis/im/dissolveChatGroup")
    /* renamed from: t */
    LiveData<C32518b<TData<String>>> m168592t(@InterfaceC40256t("cgid") String cgid);

    @InterfaceC40242f("ppt/beginsAPI/isupCrouse")
    /* renamed from: u */
    InterfaceC39530d<Result<OpenClassInfo>> m168593u(@InterfaceC40256t("tpid") String tpid, @InterfaceC40256t("chartId") String chartId);

    @InterfaceC40242f("apis/circle/circleGroupChat2")
    /* renamed from: v */
    InterfaceC39530d<String> m168594v(@InterfaceC40257u Map<String, String> map);

    @InterfaceC40242f("v1/api/robotQA/robotList")
    /* renamed from: w */
    LiveData<C32518b<TData<List<CustomerServiceInfo>>>> m168595w(@InterfaceC40256t("uid") String uid, @InterfaceC40256t(C37737b.f139172f) String appId, @InterfaceC40256t("enc") String enc);

    @InterfaceC40251o("teachingClassManage/updateClassFiled")
    @InterfaceC40241e
    /* renamed from: x */
    InterfaceC39530d<String> m168596x(@InterfaceC40239c("courseId") String courseId, @InterfaceC40239c("classId") String classId, @InterfaceC40239c("isfiled") String isfiled);

    @InterfaceC40251o("board/apis/showrecord/deleteShowScreenRecord")
    @InterfaceC40241e
    /* renamed from: y */
    InterfaceC39530d<String> m168597y(@InterfaceC40239c("puid") String puid, @InterfaceC40239c("meetUuid") String meetUuid, @InterfaceC40239c("qrcode") String qrcode);

    @InterfaceC40251o("apis/message/updateMessageChat")
    @InterfaceC40241e
    /* renamed from: z */
    LiveData<C32518b<TData<String>>> m168598z(@InterfaceC40240d Map<String, String> map);
}
