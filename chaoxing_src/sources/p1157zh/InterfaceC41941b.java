package p1157zh;

import androidx.lifecycle.LiveData;
import bf.C2963p;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.group.CommModuleSetupBean;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.GroupManagerList;
import com.chaoxing.mobile.group.GroupMember;
import com.chaoxing.mobile.group.PraiseResult;
import com.chaoxing.mobile.group.RemindListBean;
import com.chaoxing.mobile.group.Topic;
import com.chaoxing.mobile.group.TopicBody;
import com.chaoxing.mobile.group.TopicEditResult;
import com.chaoxing.mobile.group.TopicReply;
import com.chaoxing.mobile.group.TopicTagsInfo;
import com.chaoxing.mobile.group.bean.GroupAdMapBean;
import com.chaoxing.mobile.group.bean.GroupAdMapList;
import com.chaoxing.mobile.group.bean.GroupAuthorityBean;
import com.chaoxing.mobile.group.bean.ScoreItem;
import com.chaoxing.mobile.group.bean.TGroupAuthority;
import com.chaoxing.mobile.group.bean.TPageOffTopicList;
import com.chaoxing.mobile.group.branch.TopicList;
import com.chaoxing.mobile.group.branch.TopicParseList;
import com.chaoxing.mobile.group.branch.TopicRecycleList;
import com.chaoxing.mobile.group.branch.TopicVideoTagList;
import com.chaoxing.mobile.group.module.MemberData;
import com.chaoxing.mobile.group.participate.TopicListLong;
import com.chaoxing.mobile.group.participate.ireply.TopicListReply;
import com.chaoxing.mobile.group.participate.replyme.TopicListReplyMe;
import com.chaoxing.mobile.group.zhi.bean.ReplyInfoBean;
import com.fanzhou.loader.Result;
import com.fanzhou.p294to.TData;
import com.fanzhou.p294to.TDataList;
import com.fanzhou.p294to.TDataListNew;
import com.fanzhou.p294to.TMsg;
import de.C32518b;
import et.C32902c;
import hk.C33668q;
import ht.C33688c;
import java.util.List;
import java.util.Map;
import okhttp3.MultipartBody;
import retrofit2.InterfaceC39530d;
import t80.InterfaceC40237a;
import t80.InterfaceC40239c;
import t80.InterfaceC40240d;
import t80.InterfaceC40241e;
import t80.InterfaceC40242f;
import t80.InterfaceC40251o;
import t80.InterfaceC40256t;
import t80.InterfaceC40257u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: zh.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public interface InterfaceC41941b {

    /* renamed from: a */
    public static final String f152302a = "https://x.chaoxing.com/";

    /* renamed from: b */
    public static final String f152303b = "https://lcyd.chaoxing.com/";

    @InterfaceC40242f("apis/topic_folder/batchMoveTopicFolder")
    /* renamed from: A */
    LiveData<C32518b<Result>> m169736A(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("bbsid") String bbsid, @InterfaceC40256t("folderIds") String folderIds, @InterfaceC40256t("pid") int pid);

    @InterfaceC40251o("apis/praise/addCommentPraise")
    @InterfaceC40241e
    /* renamed from: A0 */
    InterfaceC39530d<TData<String>> m169737A0(@InterfaceC40239c("puid") String puid, @InterfaceC40240d Map<String, Object> hashMap);

    @InterfaceC40251o("apis/recycle/getResource")
    /* renamed from: B */
    InterfaceC39530d<TData<TopicBody>> m169738B(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("resourceId") String resourceId);

    @InterfaceC40251o("apis/topic/deleteMyCheckRefuseTopic")
    @InterfaceC40241e
    /* renamed from: B0 */
    InterfaceC39530d<TData<String>> m169739B0(@InterfaceC40239c("puid") String puid, @InterfaceC40239c("uuids") String resourceIds);

    @InterfaceC40251o("apis/circle/updateCircleExtend")
    @InterfaceC40241e
    /* renamed from: C */
    InterfaceC39530d<TData<String>> m169740C(@InterfaceC40239c("puid") String puid, @InterfaceC40240d Map<String, Object> hashMap);

    @InterfaceC40242f("apis/invitation/getTopicReplys")
    /* renamed from: C0 */
    InterfaceC39530d<TDataList<TopicReply>> m169741C0(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("topicId") Long topicId, @InterfaceC40256t("uuid") String uuid, @InterfaceC40256t("maxW") int maxW, @InterfaceC40257u Map<String, Object> param);

    @InterfaceC40251o("apis/topic_folder/addTopicToFolderByBatch")
    @InterfaceC40241e
    /* renamed from: D */
    InterfaceC39530d<TData<String>> m169742D(@InterfaceC40239c("bbsid") String bbsid, @InterfaceC40239c("puid") String puid, @InterfaceC40239c("uuids") String uuids, @InterfaceC40239c("folder_uuid") String folder_uuid);

    @InterfaceC40251o("apis/recycle/clearInvitation")
    /* renamed from: D0 */
    InterfaceC39530d<TData<String>> m169743D0(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("bbsid") String bbsid);

    @InterfaceC40251o("apis/topic/updateCheckRefuseTopic")
    @InterfaceC40241e
    /* renamed from: E */
    InterfaceC39530d<TData<TopicEditResult>> m169744E(@InterfaceC40239c("uuid") String uuid, @InterfaceC40239c("puid") String puid, @InterfaceC40240d Map<String, Object> param);

    @InterfaceC40242f("apis/label/getLabelList")
    /* renamed from: E0 */
    InterfaceC39530d<TData<TopicVideoTagList>> m169745E0(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("bbsid") String bbsid, @InterfaceC40256t("getChild") String getChild);

    @InterfaceC40251o("apis/cmem/getManagerList")
    @InterfaceC40241e
    /* renamed from: F */
    InterfaceC39530d<TData<TopicParseList<GroupManagerList>>> m169746F(@InterfaceC40240d Map<String, Object> hashMap);

    @InterfaceC40251o("apis/remind/updateCheckRemind")
    @InterfaceC40241e
    /* renamed from: F0 */
    InterfaceC39530d<TData<String>> m169747F0(@InterfaceC40239c("puid") String puid, @InterfaceC40240d Map<String, Object> hashMap);

    @InterfaceC40251o("apis/label/deleteLabel")
    @InterfaceC40241e
    /* renamed from: G */
    InterfaceC39530d<TData<String>> m169748G(@InterfaceC40239c("puid") String puid, @InterfaceC40240d Map<String, Object> hashMap);

    @InterfaceC40251o("apis/draft/delDraftList")
    @InterfaceC40241e
    /* renamed from: G0 */
    InterfaceC39530d<TData<String>> m169749G0(@InterfaceC40239c("puid") String puid, @InterfaceC40240d Map<String, Object> hashMap);

    @InterfaceC40251o("apis/circle/deleteActivity")
    @InterfaceC40241e
    /* renamed from: H */
    LiveData<C32518b<TMsg<TData<String>>>> m169750H(@InterfaceC40240d Map<String, String> hashMap);

    @InterfaceC40251o("apis/draft/gelDraftList")
    @InterfaceC40241e
    /* renamed from: H0 */
    InterfaceC39530d<TData<TPageOffTopicList<Topic>>> m169751H0(@InterfaceC40239c("puid") String puid, @InterfaceC40240d Map<String, Object> param);

    @InterfaceC40251o("apis/comment/getCommentList")
    @InterfaceC40241e
    /* renamed from: I */
    InterfaceC39530d<TDataList<ReplyInfoBean>> m169752I(@InterfaceC40239c("puid") String puid, @InterfaceC40240d Map<String, Object> hashMap);

    @InterfaceC40242f("apis/topic/lockTopicRely")
    /* renamed from: I0 */
    LiveData<C32518b<Result>> m169753I0(@InterfaceC40256t("uuids") String uuids, @InterfaceC40256t("lockRely") int lockRely);

    @InterfaceC40251o("apis/comment/deleteComment")
    @InterfaceC40241e
    /* renamed from: J */
    InterfaceC39530d<TData<String>> m169754J(@InterfaceC40239c("puid") String puid, @InterfaceC40240d Map<String, Object> hashMap);

    @InterfaceC40251o("apis/circle/getGroupAuthority")
    @InterfaceC40241e
    /* renamed from: K */
    InterfaceC39530d<TData<TGroupAuthority<GroupAuthorityBean>>> m169755K(@InterfaceC40239c(C2963p.f3058e) String puid, @InterfaceC40240d Map<String, Object> hashMap);

    @InterfaceC40251o("apis/circle/insertOrUpdateGroupAuthority")
    @InterfaceC40241e
    /* renamed from: L */
    InterfaceC39530d<TData<String>> m169756L(@InterfaceC40239c(C2963p.f3058e) String puid, @InterfaceC40240d Map<String, Object> hashMap);

    @InterfaceC40251o("apis/praise/cancelCommentPraise")
    @InterfaceC40241e
    /* renamed from: M */
    InterfaceC39530d<TData<String>> m169757M(@InterfaceC40239c("puid") String puid, @InterfaceC40240d Map<String, Object> hashMap);

    @InterfaceC40251o("apis/recycle/clearTopicAndFolder")
    /* renamed from: N */
    InterfaceC39530d<TData<String>> m169758N(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("bbsid") String bbsid);

    @InterfaceC40251o("apis/cmem/quitCircle")
    @InterfaceC40241e
    /* renamed from: O */
    LiveData<C32518b<TData>> m169759O(@InterfaceC40240d Map<String, Object> map);

    @InterfaceC40251o("apis/label/getLabelList")
    @InterfaceC40241e
    /* renamed from: P */
    InterfaceC39530d<TDataListNew<TopicTagsInfo>> m169760P(@InterfaceC40239c("puid") String puid, @InterfaceC40239c("bbsid") String bbsid);

    @InterfaceC40251o("apis/circle/updateCircle")
    @InterfaceC40241e
    /* renamed from: Q */
    InterfaceC39530d<TData<String>> m169761Q(@InterfaceC40239c("puid") String puid, @InterfaceC40240d Map<String, Object> hashMap);

    @InterfaceC40251o("apis/data/updateData")
    @InterfaceC40241e
    /* renamed from: R */
    InterfaceC39530d<TData<String>> m169762R(@InterfaceC40239c("puid") String puid, @InterfaceC40240d Map<String, Object> hashMap);

    @InterfaceC40251o("apis/recycle/clearRecycleBin")
    /* renamed from: S */
    InterfaceC39530d<TData<String>> m169763S(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("bbsid") String bbsid);

    @InterfaceC40251o("apis/circle/sortCircleActivity")
    @InterfaceC40241e
    /* renamed from: T */
    LiveData<C32518b<TMsg<TData<String>>>> m169764T(@InterfaceC40240d Map<String, String> hashMap);

    @InterfaceC40251o("apis/recycle/recoveryTopic")
    /* renamed from: U */
    InterfaceC39530d<TData<String>> m169765U(@InterfaceC40256t("bbsid") String bbsid, @InterfaceC40256t("puid") String puid, @InterfaceC40256t("recycleId") String recycleId);

    @InterfaceC40251o("apis/lc/getExtendItem")
    @InterfaceC40241e
    /* renamed from: V */
    InterfaceC39530d<TData<TopicParseList<CommModuleSetupBean>>> m169766V(@InterfaceC40239c("puid") String puid, @InterfaceC40240d Map<String, Object> hashMap);

    @InterfaceC40251o("apis/reason/updateReason")
    @InterfaceC40241e
    /* renamed from: W */
    InterfaceC39530d<TData<TopicTagsInfo>> m169767W(@InterfaceC40239c("puid") String puid, @InterfaceC40240d Map<String, Object> hashMap);

    @InterfaceC40251o("apis/data/addData")
    @InterfaceC40241e
    /* renamed from: X */
    InterfaceC39530d<TData<String>> m169768X(@InterfaceC40239c("puid") String puid, @InterfaceC40240d Map<String, Object> hashMap);

    @InterfaceC40251o("apis/invitation/getReplys2")
    @InterfaceC40241e
    /* renamed from: Y */
    InterfaceC39530d<TDataList<TopicReply>> m169769Y(@InterfaceC40239c("puid") String puid, @InterfaceC40239c("uuid") String uuid, @InterfaceC40239c("maxW") int maxW, @InterfaceC40240d Map<String, String> hashMap);

    @InterfaceC40242f("apis/invitation/deleteReply")
    /* renamed from: Z */
    InterfaceC39530d<TData<String>> m169770Z(@InterfaceC40256t("topicId") String topicId, @InterfaceC40256t(C33668q.f128739i) String replyId, @InterfaceC40256t("uid") String maxW, @InterfaceC40257u Map<String, String> hashMap);

    @InterfaceC40251o("apis/pp/invitation_MyReplys")
    @InterfaceC40241e
    /* renamed from: a */
    LiveData<C32518b<TData<TopicListReply>>> m169771a(@InterfaceC40239c("uid") String puid, @InterfaceC40256t("maxW") int maxW, @InterfaceC40239c("bbsId") String bbsid, @InterfaceC40239c("lastValue") String mLastValue);

    @InterfaceC40251o("apis/pp/topic_getMyTopicListWithPoff")
    @InterfaceC40241e
    /* renamed from: a0 */
    LiveData<C32518b<TData<TopicListLong>>> m169772a0(@InterfaceC40239c("puid") String puid, @InterfaceC40239c("bbsid") String bbsid);

    @InterfaceC40251o("apis/lc/updateExtendItem")
    @InterfaceC40241e
    /* renamed from: b */
    InterfaceC39530d<TData<String>> m169773b(@InterfaceC40239c("puid") String puid, @InterfaceC40240d Map<String, Object> hashMap);

    @InterfaceC40242f("apis/statistic/getClickTrackStatistic")
    /* renamed from: b0 */
    LiveData<C32518b<TData>> m169774b0(@InterfaceC40256t("crossOrigin") String crossOrigin, @InterfaceC40256t("uuid") String uuid, @InterfaceC40256t("url") String url);

    @InterfaceC40251o("apis/label/addLabel")
    @InterfaceC40241e
    /* renamed from: c */
    InterfaceC39530d<TData<TopicTagsInfo>> m169775c(@InterfaceC40239c("puid") String puid, @InterfaceC40240d Map<String, Object> hashMap);

    @InterfaceC40251o("apis/recycle/getRecycleDataList")
    /* renamed from: c0 */
    LiveData<C32518b<TData<TopicRecycleList>>> m169776c0(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("bbsid") String bbsid, @InterfaceC40256t("lastValue") String lastValue);

    @InterfaceC40251o("apis/topic/getTopic")
    @InterfaceC40241e
    /* renamed from: d */
    InterfaceC39530d<TData<TopicBody>> m169777d(@InterfaceC40239c("puid") String puid, @InterfaceC40239c("maxW") int maxW, @InterfaceC40240d Map<String, Object> param);

    @InterfaceC40251o("apis/pp/invitation_getReplysToMeWithPoff")
    @InterfaceC40241e
    /* renamed from: d0 */
    LiveData<C32518b<TData<TopicListReplyMe>>> m169778d0(@InterfaceC40239c("puid") String puid, @InterfaceC40239c("bbsid") String bbsid, @InterfaceC40256t("lastValue") long mLastValue);

    @InterfaceC40251o("apis/topic/getMyCheckList")
    /* renamed from: e */
    InterfaceC39530d<TData<TopicParseList<Topic>>> m169779e(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("bbsid") String bbsid, @InterfaceC40256t("lastValue") String lastValue);

    @InterfaceC40242f("apis/circle/circleMems2")
    /* renamed from: e0 */
    LiveData<C32518b<TData<MemberData<GroupMember>>>> m169780e0(@InterfaceC40256t("bbsid") String bbsid, @InterfaceC40256t("circleId") String circleId, @InterfaceC40256t("puid") String puid, @InterfaceC40256t("lastJoinTime") String lastJoinTime, @InterfaceC40256t("lastId") String lastId, @InterfaceC40256t("page") int page, @InterfaceC40256t("pageSize") int pageSize);

    @InterfaceC40251o("apis/comment/addComment")
    @InterfaceC40241e
    /* renamed from: f */
    InterfaceC39530d<TData<String>> m169781f(@InterfaceC40239c("puid") String puid, @InterfaceC40240d Map<String, Object> hashMap);

    @InterfaceC40251o("apis/topic/deleteMyTopicByBatch")
    @InterfaceC40241e
    /* renamed from: f0 */
    InterfaceC39530d<TData<String>> m169782f0(@InterfaceC40239c("puid") String puid, @InterfaceC40239c("bbsid") String bbsid, @InterfaceC40239c("uuids") String resourceIds);

    @InterfaceC40251o("apis/topic/getMyCheckRefuseList")
    /* renamed from: g */
    InterfaceC39530d<TData<TopicParseList<Topic>>> m169783g(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("bbsid") String bbsid, @InterfaceC40256t("lastValue") String lastValue);

    @InterfaceC40251o("apis/recycle/getRecycleInvitationDataList")
    /* renamed from: g0 */
    LiveData<C32518b<TData<TopicRecycleList>>> m169784g0(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("bbsid") String bbsid, @InterfaceC40256t("lastValue") String lastValue);

    @InterfaceC40251o("apis/reason/getDelReasonList")
    /* renamed from: h */
    LiveData<C32518b<TData<TopicRecycleList>>> m169785h(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("bbsid") String bbsid, @InterfaceC40256t("lastValue") String lastValue);

    @InterfaceC40251o("apis/comment/commentSetTop")
    @InterfaceC40241e
    /* renamed from: h0 */
    InterfaceC39530d<TData<String>> m169786h0(@InterfaceC40239c("puid") String puid, @InterfaceC40240d Map<String, Object> hashMap);

    @InterfaceC40251o("apis/draft/addDraft")
    @InterfaceC40241e
    /* renamed from: i */
    InterfaceC39530d<TData<TopicEditResult>> m169787i(@InterfaceC40239c("puid") String puid, @InterfaceC40240d Map<String, Object> param);

    @InterfaceC40251o("apis/topic/deleteTopic")
    @InterfaceC40241e
    /* renamed from: i0 */
    InterfaceC39530d<TData<String>> m169788i0(@InterfaceC40239c("circleId") String circleId, @InterfaceC40239c("topicId") String topicId, @InterfaceC40239c("puid") String maxW, @InterfaceC40240d Map<String, String> hashMap);

    @InterfaceC40251o("apis/remind/getRemindList")
    @InterfaceC40241e
    /* renamed from: j */
    InterfaceC39530d<TData<TopicParseList<RemindListBean>>> m169789j(@InterfaceC40239c("puid") String puid, @InterfaceC40240d Map<String, Object> hashMap);

    @InterfaceC40251o("apis/recycle/recoveryInvitation")
    /* renamed from: j0 */
    InterfaceC39530d<TData<String>> m169790j0(@InterfaceC40256t("bbsid") String bbsid, @InterfaceC40256t("puid") String puid, @InterfaceC40256t("recycleId") String recycleId);

    @InterfaceC40251o("apis/remind/addCheckRemind")
    @InterfaceC40241e
    /* renamed from: k */
    InterfaceC39530d<TData<String>> m169791k(@InterfaceC40239c("puid") String puid, @InterfaceC40240d Map<String, Object> hashMap);

    @InterfaceC40251o("apis/topic/updateTopic")
    @InterfaceC40241e
    /* renamed from: k0 */
    InterfaceC39530d<TData<TopicEditResult>> m169792k0(@InterfaceC40239c("uuid") String uuid, @InterfaceC40239c("puid") String puid, @InterfaceC40240d Map<String, Object> param);

    @InterfaceC40251o("apis/label/updateLabelSort")
    @InterfaceC40241e
    /* renamed from: l */
    InterfaceC39530d<TData<String>> m169793l(@InterfaceC40239c("puid") String puid, @InterfaceC40240d Map<String, Object> hashMap);

    @InterfaceC40251o("apis/resControl/imageControlByGes")
    @InterfaceC40241e
    /* renamed from: l0 */
    LiveData<C32518b<Result>> m169794l0(@InterfaceC40239c("imgUrl") String imageUrl, @InterfaceC40239c("zoomTimes") float zoomTimes, @InterfaceC40239c("Xmove") float Xmove, @InterfaceC40239c("Ymove") float Ymove);

    @InterfaceC40251o("apis/recycle/recoveryTopicFolder")
    /* renamed from: m */
    InterfaceC39530d<TData<String>> m169795m(@InterfaceC40256t("bbsid") String bbsid, @InterfaceC40256t("puid") String puid, @InterfaceC40256t("recycleId") String recycleId);

    @InterfaceC40251o("apis/circle/addOrUpdateCircleActivity")
    @InterfaceC40241e
    /* renamed from: m0 */
    LiveData<C32518b<TMsg<TData<GroupAdMapBean>>>> m169796m0(@InterfaceC40240d Map<String, String> hashMap);

    @InterfaceC40251o("apis/circle/updateCircle")
    @InterfaceC40241e
    /* renamed from: n */
    LiveData<C32518b<TData>> m169797n(@InterfaceC40240d Map<String, Object> map);

    @InterfaceC40251o("apis/circle/checkCircleActivity")
    @InterfaceC40241e
    /* renamed from: n0 */
    LiveData<C32518b<TMsg<TData<String>>>> m169798n0(@InterfaceC40240d Map<String, String> hashMap);

    @InterfaceC40251o("apis/comment/commentCancelTop")
    @InterfaceC40241e
    /* renamed from: o */
    InterfaceC39530d<TData<String>> m169799o(@InterfaceC40239c("puid") String puid, @InterfaceC40240d Map<String, Object> hashMap);

    @InterfaceC40251o("apis/reason/delReason")
    @InterfaceC40241e
    /* renamed from: o0 */
    InterfaceC39530d<TData<String>> m169800o0(@InterfaceC40239c("puid") String puid, @InterfaceC40240d Map<String, Object> hashMap);

    @InterfaceC40251o("apis/recycle/deleteResource")
    @InterfaceC40241e
    /* renamed from: p */
    InterfaceC39530d<TData<String>> m169801p(@InterfaceC40239c("puid") String puid, @InterfaceC40239c("bbsid") String bbsid, @InterfaceC40239c("resourceIds") String resourceIds);

    @InterfaceC40251o("apis/label/updateLabel")
    @InterfaceC40241e
    /* renamed from: p0 */
    InterfaceC39530d<TData<TopicTagsInfo>> m169802p0(@InterfaceC40239c("puid") String puid, @InterfaceC40240d Map<String, Object> hashMap);

    @InterfaceC40251o("apis/circle/uploadCircleLogo")
    /* renamed from: q */
    LiveData<C32518b<Result>> m169803q(@InterfaceC40237a MultipartBody build);

    @InterfaceC40242f("apis/circle/getCircle")
    /* renamed from: q0 */
    LiveData<C32518b<TData<Group>>> m169804q0(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("bbsid") String bbsid, @InterfaceC40256t("maxW") int maxW, @InterfaceC40257u Map<String, Object> param);

    @InterfaceC40251o("apis/circle/updateCircleExtend")
    @InterfaceC40241e
    /* renamed from: r */
    LiveData<C32518b<TData>> m169805r(@InterfaceC40240d Map<String, Object> map);

    @InterfaceC40251o("apis/topic/deleteTopicByBatch")
    @InterfaceC40241e
    /* renamed from: r0 */
    InterfaceC39530d<TData<String>> m169806r0(@InterfaceC40239c("bbsid") String bbsid, @InterfaceC40239c("puid") String puid, @InterfaceC40239c("uuids") String uuids);

    @InterfaceC40251o("apis/remind/deleteCheckRemind")
    @InterfaceC40241e
    /* renamed from: s */
    InterfaceC39530d<TData<String>> m169807s(@InterfaceC40239c("puid") String puid, @InterfaceC40240d Map<String, Object> hashMap);

    @InterfaceC40242f("apis/praise/cancelPraise")
    /* renamed from: s0 */
    InterfaceC39530d<TData<PraiseResult>> m169808s0(@InterfaceC40256t("uuid") String uuid, @InterfaceC40256t("puid") String puid);

    @InterfaceC40251o("apis/topic/addTopic")
    @InterfaceC40241e
    /* renamed from: t */
    InterfaceC39530d<TData<TopicEditResult>> m169809t(@InterfaceC40239c("puid") String puid, @InterfaceC40240d Map<String, Object> param);

    @InterfaceC40251o("apis/comment/getTopCommentList")
    @InterfaceC40241e
    /* renamed from: t0 */
    InterfaceC39530d<TDataList<ReplyInfoBean>> m169810t0(@InterfaceC40239c("puid") String puid, @InterfaceC40240d Map<String, Object> hashMap);

    @InterfaceC40242f("apis/topic_folder/batchDeleteTopicFolder")
    /* renamed from: u */
    LiveData<C32518b<Result>> m169811u(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("bbsid") String bbsid, @InterfaceC40256t("folderIds") String folderIds, @InterfaceC40256t("delAll") int delAll);

    @InterfaceC40242f("apis/praise/addPraise")
    /* renamed from: u0 */
    InterfaceC39530d<TData<PraiseResult>> m169812u0(@InterfaceC40256t("uuid") String uuid, @InterfaceC40256t("puid") String puid);

    @InterfaceC40251o("apis/literacy/addLiteracyContent")
    /* renamed from: v */
    LiveData<C32518b<Result>> m169813v(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("content") String content);

    @InterfaceC40251o("apis/reason/addReason")
    @InterfaceC40241e
    /* renamed from: v0 */
    InterfaceC39530d<TData<TopicTagsInfo>> m169814v0(@InterfaceC40239c("puid") String puid, @InterfaceC40240d Map<String, Object> hashMap);

    @InterfaceC40251o("apis/circle/getCircleActivityList")
    @InterfaceC40241e
    /* renamed from: w */
    LiveData<C32518b<TMsg<TData<GroupAdMapList>>>> m169815w(@InterfaceC40240d Map<String, String> hashMap);

    @InterfaceC40251o("apis/score/addReplyScoreBatch")
    @InterfaceC40241e
    /* renamed from: w0 */
    InterfaceC39530d<TData<List<ScoreItem>>> m169816w0(@InterfaceC40239c("puid") int puid, @InterfaceC40239c("uuids") String uuids, @InterfaceC40239c(C33688c.d.f128924q) int score, @InterfaceC40239c("bbsid") String bbsid);

    @InterfaceC40251o("apis/topic/deleteMyCheckingTopic")
    @InterfaceC40241e
    /* renamed from: x */
    InterfaceC39530d<TData<String>> m169817x(@InterfaceC40239c("puid") String puid, @InterfaceC40239c("uuids") String resourceIds);

    @InterfaceC40251o("apis/reason/getReasonList")
    @InterfaceC40241e
    /* renamed from: x0 */
    InterfaceC39530d<TDataListNew<TopicTagsInfo>> m169818x0(@InterfaceC40240d Map<String, Object> hashMap);

    @InterfaceC40251o("apis/topic/getTopicListWithPoff")
    @InterfaceC40241e
    /* renamed from: y */
    InterfaceC39530d<TData<TopicList>> m169819y(@InterfaceC40239c("bbsid") String bbsid, @InterfaceC40239c("puid") String puid, @InterfaceC40239c("maxW") int maxW, @InterfaceC40240d Map<String, Object> param);

    @InterfaceC40251o(C32902c.c.f126783a)
    /* renamed from: y0 */
    InterfaceC39530d<TData<CloudDiskFile1>> m169820y0(@InterfaceC40237a MultipartBody build);

    @InterfaceC40251o("apis/circle/updateCircle")
    /* renamed from: z */
    LiveData<C32518b<Result>> m169821z(@InterfaceC40237a MultipartBody build);

    @InterfaceC40251o("apis/pp/topic_getMyTopicListWithPoff")
    /* renamed from: z0 */
    InterfaceC39530d<TData<TopicParseList<Topic>>> m169822z0(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("bbsid") String bbsid, @InterfaceC40256t("lastValue") String lastValue);
}
