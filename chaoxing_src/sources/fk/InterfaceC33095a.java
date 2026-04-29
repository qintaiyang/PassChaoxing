package fk;

import androidx.lifecycle.LiveData;
import com.chaoxing.mobile.activity.EpubSharedNoteActivity;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.forward.C13436b;
import com.chaoxing.mobile.group.CooperateNoteReply;
import com.chaoxing.mobile.group.DynamicDataInfo;
import com.chaoxing.mobile.group.DynamicRecommend;
import com.chaoxing.mobile.group.PraiseResult;
import com.chaoxing.mobile.group.ReplyPosition;
import com.chaoxing.mobile.group.TDynamicRecommendData;
import com.chaoxing.mobile.group.TopicReply;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.NoteDraft;
import com.chaoxing.mobile.note.NoteInfo;
import com.chaoxing.mobile.note.bean.CooperateNoteMembers;
import com.chaoxing.mobile.note.bean.CooperateResource;
import com.chaoxing.mobile.note.bean.HeJiResult;
import com.chaoxing.mobile.note.bean.LessonPlan;
import com.chaoxing.mobile.note.bean.RecycleBean;
import com.chaoxing.mobile.note.bean.TDataDynamicList;
import com.chaoxing.mobile.note.bean.TDataPageOffListNew;
import com.chaoxing.mobile.note.bean.TShareNoteDataList;
import com.chaoxing.mobile.note.dao.C17342n;
import com.chaoxing.mobile.note.dao.C17346r;
import com.chaoxing.mobile.notify.bean.TListNewData;
import com.chaoxing.mobile.resource.C21091c;
import com.chaoxing.mobile.study.home.mainpage.bean.RecommendResponse4Note;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.fanzhou.p294to.TData;
import com.fanzhou.p294to.TDataList;
import com.fanzhou.p294to.TDataPageOffList;
import com.fanzhou.p294to.TMsg;
import com.umeng.analytics.pro.C30777bt;
import de.C32518b;
import hk.C33668q;
import java.util.HashMap;
import me.leolin.shortcutbadger.impl.OPPOHomeBader;
import okhttp3.RequestBody;
import p678j9.C35109t;
import p929rq.C39598f;
import t80.InterfaceC40237a;
import t80.InterfaceC40239c;
import t80.InterfaceC40240d;
import t80.InterfaceC40241e;
import t80.InterfaceC40242f;
import t80.InterfaceC40251o;
import t80.InterfaceC40256t;
import t80.InterfaceC40261y;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: fk.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public interface InterfaceC33095a {

    /* renamed from: a */
    public static final String f127309a = "https://commendyd.chaoxing.com/";

    /* renamed from: b */
    public static final String f127310b = "https://mobilelearn.chaoxing.com/";

    /* renamed from: c */
    public static final String f127311c = "https://exportyd.chaoxing.com/";

    /* renamed from: d */
    public static final String f127312d = "https://cooperateyd.chaoxing.com/";

    /* renamed from: e */
    public static final String f127313e = "https://rec2.chaoxing.com/";

    /* renamed from: f */
    public static final String f127314f = "https://data-xxt.aichaoxing.com/";

    /* renamed from: g */
    public static final String f127315g = "https://learn.chaoxing.com/";

    @InterfaceC40242f("apis/activity/getActivitys_all")
    /* renamed from: A */
    LiveData<C32518b<TDataDynamicList<DynamicDataInfo>>> m134403A(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("pageSize") int pageSize, @InterfaceC40256t("kw") String kw2, @InterfaceC40256t("maxW") int maxW, @InterfaceC40256t("index_updateTime") String index_updateTime, @InterfaceC40256t("index_Id") String index_Id);

    @InterfaceC40242f("apis/draft/clearNoteDraft")
    /* renamed from: B */
    LiveData<C32518b<TData<String>>> m134404B(@InterfaceC40256t("puid") String puid);

    @InterfaceC40251o("apis/note_note/updateNoteSort")
    @InterfaceC40241e
    /* renamed from: C */
    LiveData<C35109t<TData<String>>> m134405C(@InterfaceC40239c("puid") String puid, @InterfaceC40239c("cidStr") String cidStr, @InterfaceC40239c("notebookCid") String notebookCid);

    @InterfaceC40242f("apis/commend/randCommend")
    /* renamed from: D */
    LiveData<C32518b<TDataDynamicList<DynamicDataInfo>>> m134406D(@InterfaceC40256t("type") String type, @InterfaceC40256t("duration") String duration, @InterfaceC40256t(OPPOHomeBader.f139275e) String number, @InterfaceC40256t("tags") String tags, @InterfaceC40256t("tagnumber") String tagnumber, @InterfaceC40256t("client") int client, @InterfaceC40256t("maxW") int maxW, @InterfaceC40256t("unitPrivate") int unitPrivate);

    @InterfaceC40242f("apis/commend/queryCommend")
    /* renamed from: E */
    LiveData<C32518b<TDynamicRecommendData<DynamicRecommend>>> m134407E(@InterfaceC40256t("puid") String puid, @InterfaceC40256t(C13436b.f46174k) String cpuid, @InterfaceC40256t("pageSize") int pageSize, @InterfaceC40256t("page") int page, @InterfaceC40256t("keyword") String keyword, @InterfaceC40256t("maxW") int maxW, @InterfaceC40256t("type") String type, @InterfaceC40256t(C13436b.f46169f) String relationId, @InterfaceC40256t("tags") String tags);

    @InterfaceC40251o
    /* renamed from: F */
    LiveData<C32518b<TData<String>>> m134408F(@InterfaceC40261y String url, @InterfaceC40237a RequestBody build);

    @InterfaceC40251o("apis/cooperate/deleteCooperator")
    @InterfaceC40241e
    /* renamed from: G */
    LiveData<C32518b<TData<String>>> m134409G(@InterfaceC40239c("cid") String noteCid, @InterfaceC40239c("puid") String puid, @InterfaceC40239c("createrPuid") String createrPuid, @InterfaceC40239c("cidStr") String cidStr);

    @InterfaceC40242f("apis/activity/getActivitysMeRead")
    /* renamed from: H */
    LiveData<C32518b<TDataDynamicList<DynamicDataInfo>>> m134410H(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("pageSize") int pageSize, @InterfaceC40256t("kw") String kw2, @InterfaceC40256t("maxW") int maxW, @InterfaceC40256t("index_updateTime") String index_updateTime, @InterfaceC40256t("index_Id") String index_Id);

    @InterfaceC40242f("apis/export/richTextExport")
    /* renamed from: I */
    LiveData<C32518b<TData<CloudDiskFile1>>> m134411I(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("cid") String cid, @InterfaceC40256t("type") String type, @InterfaceC40256t("sync") String sync);

    @InterfaceC40242f("apis/cooperate/getCooperateResource")
    /* renamed from: J */
    LiveData<C32518b<TData<CooperateResource>>> m134412J(@InterfaceC40256t("cid") String noteCid);

    @InterfaceC40242f("apis/recyclebin/getNoteDetail")
    /* renamed from: K */
    LiveData<C32518b<TData<NoteInfo>>> m134413K(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("maxW") int maxW, @InterfaceC40256t("cid") String cid);

    @InterfaceC40242f("apis/draft/getNoteDraftList")
    /* renamed from: L */
    LiveData<C32518b<TDataList<NoteDraft>>> m134414L(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("kw") String kw2, @InterfaceC40256t("pageSize") int pageSize, @InterfaceC40256t("updateTime") long updateTime, @InterfaceC40256t("maxW") int maxW, @InterfaceC40256t("needCoopResource") int needCoopResource);

    @InterfaceC40242f("apis/draft/getMyNoteDraft")
    /* renamed from: M */
    LiveData<C32518b<TMsg<NoteInfo>>> m134415M(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("noteDraftCid") String noteDraftCid, @InterfaceC40256t("needCoopResource") int needCoopResource);

    @InterfaceC40242f("analysis/recommend")
    /* renamed from: N */
    LiveData<C32518b<TData<String>>> m134416N(@InterfaceC40256t(C39598f.f143720f) String cid, @InterfaceC40256t("rid") String rid, @InterfaceC40256t(C30777bt.f117964aN) String uid, @InterfaceC40256t("enc") String enc);

    @InterfaceC40251o("apis/cooperate/checkIsCooperator")
    @InterfaceC40241e
    /* renamed from: O */
    LiveData<C32518b<TData<HashMap<String, Integer>>>> m134417O(@InterfaceC40239c("cooperatorPuid") String cooperatorPuid, @InterfaceC40239c("cidStr") String cidStr);

    @InterfaceC40242f("apis/cmem/attentionCircle")
    /* renamed from: P */
    LiveData<C32518b<TMsg<String>>> m134418P(@InterfaceC40256t("circleId") String circleId, @InterfaceC40256t("uid") String uid, @InterfaceC40256t("attention") int attention);

    @InterfaceC40242f("apis/commend/queryCommend")
    /* renamed from: Q */
    LiveData<C32518b<TDataDynamicList<DynamicDataInfo>>> m134419Q(@InterfaceC40256t("puid") String puid, @InterfaceC40256t(C13436b.f46174k) String cpuid, @InterfaceC40256t("pageSize") int pageSize, @InterfaceC40256t("page") int page, @InterfaceC40256t("keyword") String keyword, @InterfaceC40256t("maxW") int maxW, @InterfaceC40256t("type") String type, @InterfaceC40256t(C13436b.f46169f) String relationId, @InterfaceC40256t("tags") String tags);

    @InterfaceC40242f("apis/relation/deleteCooperator")
    /* renamed from: R */
    LiveData<C32518b<TData<String>>> m134420R(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("resourceCid") String resourceCid, @InterfaceC40256t("cooperatorPuid") String cooperatorPuid);

    @InterfaceC40242f("apis/usersgroup/getGroupUsers")
    /* renamed from: S */
    LiveData<C32518b<TDataList<ContactPersonInfo>>> m134421S(@InterfaceC40256t("puid") String puid, @InterfaceC40256t(C17342n.f61941v) String usersGroupId, @InterfaceC40256t("page") int page, @InterfaceC40256t("pageSize") int pageSize);

    @InterfaceC40251o("apis/usersgroup/addUsersGroup")
    @InterfaceC40241e
    /* renamed from: T */
    LiveData<C32518b<TData<String>>> m134422T(@InterfaceC40240d HashMap<String, String> map);

    @InterfaceC40242f("")
    /* renamed from: U */
    LiveData<C32518b<TData<PraiseResult>>> m134423U(@InterfaceC40261y String url);

    @InterfaceC40251o("widget/apis/ppt/insertTeachplan")
    @InterfaceC40241e
    /* renamed from: V */
    LiveData<C32518b<TData<String>>> m134424V(@InterfaceC40239c("courseId") String courseId, @InterfaceC40239c("parentFolderId") String parentFolderId, @InterfaceC40239c("title") String title, @InterfaceC40239c("content") String content, @InterfaceC40239c("isPublic") int isPublic);

    @InterfaceC40242f("apis/activity/getActivitys_friendsGroup")
    /* renamed from: W */
    LiveData<C32518b<TDataDynamicList<DynamicDataInfo>>> m134425W(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("friendsGroupId") String friendsGroupId, @InterfaceC40256t("pageSize") int pageSize, @InterfaceC40256t("kw") String kw2, @InterfaceC40256t("maxW") int maxW, @InterfaceC40256t("index_updateTime") String index_updateTime, @InterfaceC40256t("index_Id") String index_Id);

    @InterfaceC40242f("comm/apis/reply/getCommonReply")
    /* renamed from: X */
    LiveData<C32518b<TDataPageOffListNew<CooperateNoteReply>>> m134426X(@InterfaceC40256t("sid1") String sid1, @InterfaceC40256t("sid2") String sid2, @InterfaceC40256t("puid") String puid, @InterfaceC40256t("offsetValue") String offsetValue, @InterfaceC40256t("page") int page, @InterfaceC40256t("pageSize") int pageSize, @InterfaceC40256t(C21091c.f77346c) int order, @InterfaceC40256t("enc") String enc, @InterfaceC40256t("userShard") int userShard, @InterfaceC40256t("productName") String productName, @InterfaceC40256t("maxW") int maxW, @InterfaceC40256t("fromReplyMe") int fromReplyMe);

    @InterfaceC40251o("widget/apis/ppt/updateTeachplan")
    @InterfaceC40241e
    /* renamed from: Y */
    LiveData<C32518b<TData<String>>> m134427Y(@InterfaceC40239c("id") String id2, @InterfaceC40239c("title") String title, @InterfaceC40239c("content") String content, @InterfaceC40239c("version") String version, @InterfaceC40239c("updateOrCover") int updateOrCover);

    @InterfaceC40242f("apis/invitation/getNoteReplysWithPoff")
    /* renamed from: Z */
    LiveData<C32518b<TDataList<TopicReply>>> m134428Z(@InterfaceC40256t("noteCid") String noteCid, @InterfaceC40256t("puid") String puid, @InterfaceC40256t("maxW") int maxW, @InterfaceC40256t("lastValue") String lastValue, @InterfaceC40256t("page") int page, @InterfaceC40256t("pageSize") int pageSize, @InterfaceC40256t(C21091c.f77346c) int order, @InterfaceC40256t("from") int from);

    @InterfaceC40251o("apis/draft/uploadNoteDraft")
    @InterfaceC40241e
    /* renamed from: a */
    LiveData<C32518b<TData<String>>> m134429a(@InterfaceC40239c("puid") String puid, @InterfaceC40239c("cid") String cid, @InterfaceC40239c("noteCid") String noteCid, @InterfaceC40239c("notebookCid") String notebookCid, @InterfaceC40239c("title") String title, @InterfaceC40239c("content") String content, @InterfaceC40239c("files_url") String files_url, @InterfaceC40239c("attachment") String attachment, @InterfaceC40239c("rtf_content") String rtf_content, @InterfaceC40239c("isRtf") int isRtf, @InterfaceC40239c("delete") int delete, @InterfaceC40239c("category") int category, @InterfaceC40239c("extension") String extension, @InterfaceC40239c(C17346r.f61989K) int isNewNote, @InterfaceC40239c(C17346r.f61987I) String coopResource, @InterfaceC40239c(C17346r.f61990L) int isCover);

    @InterfaceC40242f("apis/relation/checkIsCooperator")
    /* renamed from: a0 */
    LiveData<C32518b<TData<HashMap<String, Integer>>>> m134430a0(@InterfaceC40256t("cooperatorPuid") String cooperatorPuid, @InterfaceC40256t("resourceCid") String resourceCid, @InterfaceC40256t("resourceCids") String resourceCids);

    @InterfaceC40242f("apis/friend/updateFollowTopsign")
    /* renamed from: b */
    LiveData<C32518b<TMsg<String>>> m134431b(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("uid") String uid, @InterfaceC40256t("followedPuid") String followedPuid, @InterfaceC40256t("followedUid") String followedUid, @InterfaceC40256t("topsign") int topsign);

    @InterfaceC40242f("apis/note_note/getOpenedNote")
    /* renamed from: b0 */
    LiveData<C32518b<TData<NoteInfo>>> m134432b0(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("cid") String cid, @InterfaceC40256t("from") int from, @InterfaceC40256t("anonymous") int anonymous, @InterfaceC40256t("version") int version, @InterfaceC40256t("maxW") int maxW, @InterfaceC40256t("needCoopResource") int needCoopResource, @InterfaceC40256t("checkCooperate") int checkCooperate);

    @InterfaceC40242f("apis/cooperate/checkHasCooperateNotebook")
    /* renamed from: c */
    LiveData<C35109t<TData<String>>> m134433c(@InterfaceC40256t("puid") String puid);

    @InterfaceC40242f("apis/note_note/getNoteCollection")
    /* renamed from: c0 */
    LiveData<C32518b<TData<HeJiResult>>> m134434c0(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("cid") String cid, @InterfaceC40256t("maxW") int maxW);

    @InterfaceC40242f("apis/recyclebin/deleteResource")
    /* renamed from: d */
    LiveData<C32518b<TData<String>>> m134435d(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("cids") String cids, @InterfaceC40256t("clearData") int clearData);

    @InterfaceC40242f("apis/cooperate/generateOrCleanInviteSign")
    /* renamed from: d0 */
    LiveData<C32518b<TData<String>>> m134436d0(@InterfaceC40256t("cid") String noteCid, @InterfaceC40256t("method") String method, @InterfaceC40256t("puid") String puid);

    @InterfaceC40242f("apis/draft/getNoteDraft")
    /* renamed from: e */
    LiveData<C32518b<TData<NoteInfo>>> m134437e(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("maxW") int maxW, @InterfaceC40256t("noteCid") String noteCid, @InterfaceC40256t("category") int category);

    @InterfaceC40251o
    @InterfaceC40241e
    /* renamed from: e0 */
    LiveData<C32518b<TData<String>>> m134438e0(@InterfaceC40261y String url, @InterfaceC40240d HashMap<String, String> map);

    @InterfaceC40242f("apis/cooperate/getCooperators")
    /* renamed from: f */
    LiveData<C32518b<TData<CooperateNoteMembers>>> m134439f(@InterfaceC40256t("noteCid") String noteCid, @InterfaceC40256t("notebookCid") String notebookCid, @InterfaceC40256t("puid") String puid);

    @InterfaceC40242f("apis/activity/getActivitys_me")
    /* renamed from: f0 */
    LiveData<C32518b<TDataDynamicList<DynamicDataInfo>>> m134440f0(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("pageSize") int pageSize, @InterfaceC40256t("kw") String kw2, @InterfaceC40256t("maxW") int maxW, @InterfaceC40256t("index_updateTime") String index_updateTime, @InterfaceC40256t("index_Id") String index_Id);

    @InterfaceC40242f("apis/relation/addCooperator")
    /* renamed from: g */
    LiveData<C32518b<TData<String>>> m134441g(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("resourceCid") String resourceCid, @InterfaceC40256t("cooperatorPuids") String cooperatorPuids);

    @InterfaceC40242f("apis/invitation/setOrCancelReplyTop")
    /* renamed from: g0 */
    LiveData<C32518b<TData<String>>> m134442g0(@InterfaceC40256t("top") int top2, @InterfaceC40256t("puid") String puid, @InterfaceC40256t("replyUuid") String replyUuid, @InterfaceC40256t(C13436b.f46169f) String relationId);

    @InterfaceC40242f("apis/note_note/getNoteCollection2")
    /* renamed from: h */
    LiveData<C32518b<TData<HeJiResult>>> m134443h(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("cid") String cid, @InterfaceC40256t("maxW") int maxW, @InterfaceC40256t("anonymous") int anonymous);

    @InterfaceC40242f("apis/cooperate/getCooperateNotes")
    /* renamed from: h0 */
    LiveData<C32518b<TDataPageOffList<NoteInfo>>> m134444h0(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("updateTime") String updateTime, @InterfaceC40256t("pageSize") int pageSize, @InterfaceC40256t("maxW") int maxW, @InterfaceC40256t("kw") String kw2);

    @InterfaceC40242f("widget/apis/ppt/getTeachplanContent")
    /* renamed from: i */
    LiveData<C32518b<TData<LessonPlan>>> m134445i(@InterfaceC40256t("id") String id2);

    @InterfaceC40242f("apis/activity/getActivitys_unit")
    /* renamed from: i0 */
    LiveData<C32518b<TDataDynamicList<DynamicDataInfo>>> m134446i0(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("fid") String fid, @InterfaceC40256t("pageSize") int pageSize, @InterfaceC40256t("kw") String kw2, @InterfaceC40256t("maxW") int maxW, @InterfaceC40256t("index_updateTime") String index_updateTime, @InterfaceC40256t("index_Id") String index_Id);

    @InterfaceC40242f("apis/cooperate/getCooperateResourceInviteSign")
    /* renamed from: j */
    LiveData<C32518b<TData<CooperateResource>>> m134447j(@InterfaceC40256t("cid") String noteCid, @InterfaceC40256t("puid") String puid);

    @InterfaceC40242f("")
    /* renamed from: j0 */
    LiveData<C32518b<TDataDynamicList<DynamicDataInfo>>> m134448j0(@InterfaceC40261y String url);

    @InterfaceC40242f("apis/note_note/removeSpecialNote")
    /* renamed from: k */
    LiveData<C32518b<TData<String>>> m134449k(@InterfaceC40256t("puid") String puid, @InterfaceC40256t(EpubSharedNoteActivity.f26865a) String noteCids, @InterfaceC40256t("notebookCid") String notebookCid);

    @InterfaceC40251o
    @InterfaceC40241e
    /* renamed from: k0 */
    LiveData<C32518b<String>> m134450k0(@InterfaceC40261y String url, @InterfaceC40240d HashMap<String, String> map);

    @InterfaceC40242f("apis/activity/getActivitys_attention")
    /* renamed from: l */
    LiveData<C32518b<TDataDynamicList<DynamicDataInfo>>> m134451l(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("pageSize") int pageSize, @InterfaceC40256t("kw") String kw2, @InterfaceC40256t("maxW") int maxW, @InterfaceC40256t("index_updateTime") String index_updateTime, @InterfaceC40256t("index_Id") String index_Id, @InterfaceC40256t("queryPrivate") int queryPrivate, @InterfaceC40256t("unitPrivate") int unitPrivate);

    @InterfaceC40242f("analysis/recommends")
    /* renamed from: l0 */
    LiveData<C32518b<TData<String>>> m134452l0(@InterfaceC40256t(C39598f.f143720f) String cid, @InterfaceC40256t("rids") String rids, @InterfaceC40256t(C30777bt.f117964aN) String uid, @InterfaceC40256t("enc") String enc);

    @InterfaceC40242f("api/v1/recommend/related")
    /* renamed from: m */
    LiveData<C32518b<RecommendResponse4Note>> m134453m(@InterfaceC40256t("resourceId") String resourceId, @InterfaceC40256t("resourceType") String resourceType, @InterfaceC40256t("source") String source, @InterfaceC40256t("uid") String uid, @InterfaceC40256t("sn") String sn2);

    @InterfaceC40242f("comm/apis/reply/curReply")
    /* renamed from: m0 */
    LiveData<C32518b<TData<ReplyPosition>>> m134454m0(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("sid1") String sid1, @InterfaceC40256t(C33668q.f128739i) String replyId, @InterfaceC40256t("replyUuid") String replyUuid);

    @InterfaceC40242f("apis/note_note/searchNoteList")
    /* renamed from: n */
    LiveData<C32518b<TDataList<NoteInfo>>> m134455n(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("notebookCid") String notebookCid, @InterfaceC40256t("kw") String kw2, @InterfaceC40256t("page") int page, @InterfaceC40256t("pageSize") int pageSize, @InterfaceC40256t("maxW") int maxW);

    @InterfaceC40242f("apis/invitation/setOrCancelReplyChoice")
    /* renamed from: n0 */
    LiveData<C32518b<TData<String>>> m134456n0(@InterfaceC40256t("choice") int choice, @InterfaceC40256t("puid") String puid, @InterfaceC40256t("replyUuid") String replyUuid, @InterfaceC40256t(C13436b.f46169f) String relationId);

    @InterfaceC40242f("apis/activity/noteActivity")
    /* renamed from: o */
    LiveData<C32518b<TShareNoteDataList>> m134457o(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("fpuid") String fpuid, @InterfaceC40256t("notebookCid") String notebookCid, @InterfaceC40256t("friendsGroupId") String friendsGroupId, @InterfaceC40256t("kw") String kw2, @InterfaceC40256t("contSize") int contSize, @InterfaceC40256t("maxW") int maxW, @InterfaceC40256t("page") int page, @InterfaceC40256t("pageSize") int pageSize);

    @InterfaceC40242f("apis/note_note/getUpdateNote")
    /* renamed from: o0 */
    LiveData<C32518b<TMsg<DynamicDataInfo>>> m134458o0(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("resId") String resId, @InterfaceC40256t("type") int type, @InterfaceC40256t("maxW") int maxW);

    @InterfaceC40242f("apis/cooperate/getCooperateNotebooks")
    /* renamed from: p */
    LiveData<C32518b<TListNewData<NoteBook>>> m134459p(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("pageSize") int pageSize, @InterfaceC40256t("updateTime") String updateTime, @InterfaceC40256t("kw") String kw2);

    @InterfaceC40251o("apis/note_notebook/addNotebook")
    @InterfaceC40241e
    /* renamed from: q */
    LiveData<C32518b<TData<NoteBook>>> m134460q(@InterfaceC40239c("puid") String puid, @InterfaceC40239c("cid") String cid, @InterfaceC40239c("name") String name, @InterfaceC40239c("pcid") String pcid, @InterfaceC40239c("openedState") int openedState, @InterfaceC40239c("top") int top2, @InterfaceC40239c("sort") double sort, @InterfaceC40239c("delete") int delete, @InterfaceC40239c("friendsGroupIds") String friendsGroupIds, @InterfaceC40239c("circleGroupIds") String circleGroupIds, @InterfaceC40239c("version") int version, @InterfaceC40239c("introduce") String introduce, @InterfaceC40239c(C17342n.f61941v) String usersGroupId, @InterfaceC40239c(C17342n.f61942w) String deptIds, @InterfaceC40239c("tag") String tag, @InterfaceC40239c("logo") String logo, @InterfaceC40239c("authorname") String authorname, @InterfaceC40239c("category") String category);

    @InterfaceC40242f("apis/praise/cancelNotebookPraise")
    /* renamed from: r */
    LiveData<C32518b<TData<PraiseResult>>> m134461r(@InterfaceC40256t("puid") String puid, @InterfaceC40256t(C13436b.f46169f) String relationId);

    @InterfaceC40242f("apis/recyclebin/getResource")
    /* renamed from: s */
    LiveData<C32518b<TDataList<RecycleBean>>> m134462s(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("offsetValue") String offsetValue, @InterfaceC40256t("pageSize") int pageSize, @InterfaceC40256t("contSize") int contSize, @InterfaceC40256t("maxW") int maxW, @InterfaceC40256t("kw") String kw2);

    @InterfaceC40242f("pc/note_note/getNoteDetail")
    /* renamed from: t */
    LiveData<C32518b<String>> m134463t(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("cid") String cid, @InterfaceC40256t("needCoopResource") int needCoopResource, @InterfaceC40256t("checkCooperate") int checkCooperate);

    @InterfaceC40242f("apis/note_notebook/updateNoteBookCreator")
    /* renamed from: u */
    LiveData<C32518b<TData<String>>> m134464u(@InterfaceC40256t("cid") String noteCid, @InterfaceC40256t("puid") String puid, @InterfaceC40256t("toPuid") String toPuid);

    @InterfaceC40242f("api/v1/recommend/getvoiceurl")
    /* renamed from: v */
    LiveData<C32518b<String>> m134465v(@InterfaceC40256t("source") String source, @InterfaceC40256t("resourceId") String resourceId, @InterfaceC40256t("enc") String enc, @InterfaceC40256t("time") long time);

    @InterfaceC40242f("apis/recyclebin/restore")
    /* renamed from: w */
    LiveData<C32518b<TData<String>>> m134466w(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("cids") String cids);

    @InterfaceC40251o("apis/cooperate/addCooperator")
    @InterfaceC40241e
    /* renamed from: x */
    LiveData<C32518b<TData<String>>> m134467x(@InterfaceC40239c("cid") String noteCid, @InterfaceC40239c("puids") String puids, @InterfaceC40239c("createrPuid") String createrPuid, @InterfaceC40239c("cidStr") String cidStr);

    @InterfaceC40251o("apis/note_note/uploadNote")
    @InterfaceC40241e
    /* renamed from: y */
    LiveData<C32518b<TData<String>>> m134468y(@InterfaceC40239c("cid") String noteCid, @InterfaceC40239c("delete") int delete, @InterfaceC40239c("puid") String puid);

    @InterfaceC40242f("apis/praise/addNotebookPraise")
    /* renamed from: z */
    LiveData<C32518b<TData<PraiseResult>>> m134469z(@InterfaceC40256t("puid") String puid, @InterfaceC40256t(C13436b.f46169f) String relationId);
}
