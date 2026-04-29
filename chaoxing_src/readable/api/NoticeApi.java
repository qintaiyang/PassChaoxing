package com.chaoxing.mobile.notify;

import androidx.lifecycle.LiveData;
import bf.C2967t;
import com.chaoxing.mobile.forward.C13436b;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.PraiseResult;
import com.chaoxing.mobile.group.ReplyPosition;
import com.chaoxing.mobile.group.TopicReply;
import com.chaoxing.mobile.note.NotePraiseUser;
import com.chaoxing.mobile.note.TListData;
import com.chaoxing.mobile.notify.bean.ExternalReadDetailsInfo;
import com.chaoxing.mobile.notify.bean.ExternalReadListInfo;
import com.chaoxing.mobile.notify.bean.Folders;
import com.chaoxing.mobile.notify.bean.NoticeDetailsPersonnel;
import com.chaoxing.mobile.notify.bean.NoticeReadInfo;
import com.chaoxing.mobile.notify.bean.NoticeReadResult;
import com.chaoxing.mobile.notify.bean.NoticeRecentReceiverDataInfo;
import com.chaoxing.mobile.notify.bean.NoticeSelectSenderInfoList;
import com.chaoxing.mobile.notify.bean.NoticeSendAuthInfo;
import com.chaoxing.mobile.notify.bean.PullFilter;
import com.chaoxing.mobile.notify.bean.TDataReaderList;
import com.chaoxing.mobile.notify.bean.TListNewData;
import com.chaoxing.mobile.notify.bean.TNoticeData;
import com.chaoxing.mobile.resource.C21091c;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.fanzhou.loader.Result;
import com.fanzhou.p294to.TData;
import com.fanzhou.p294to.TDataList;
import com.fanzhou.p294to.TMsg;
import de.C32518b;
import hk.C33666o;
import hk.C33668q;
import i90.C33936a;
import java.util.List;
import java.util.Map;
import okhttp3.MultipartBody;
import okhttp3.ResponseBody;
import p693js.C35198l;
import retrofit2.InterfaceC39530d;
import t80.InterfaceC40237a;
import t80.InterfaceC40239c;
import t80.InterfaceC40240d;
import t80.InterfaceC40241e;
import t80.InterfaceC40242f;
import t80.InterfaceC40251o;
import t80.InterfaceC40256t;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.notify.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public interface InterfaceC19019a {

    /* renamed from: a */
    public static final String f69639a = "https://structureyd.chaoxing.com/";

    /* renamed from: b */
    public static final String f69640b = "https://sharewh.chaoxing.com/";

    @InterfaceC40242f("apis/notice/getReplyPageNumber_v2")
    /* renamed from: A */
    LiveData<C32518b<TData<ReplyPosition>>> m74806A(@InterfaceC40256t("puid") String puid, @InterfaceC40256t(C33668q.f128738h) String noticeId, @InterfaceC40256t("idCode") String idCode, @InterfaceC40256t("noticeUUID") String noticeUUID, @InterfaceC40256t(C33668q.f128739i) String replyId, @InterfaceC40256t("from") String from);

    @InterfaceC40242f("apis/notice/cancelNoticeTop")
    /* renamed from: B */
    LiveData<C32518b<TData<NoticeInfo>>> m74807B(@InterfaceC40256t("puid") String puid, @InterfaceC40256t(C33668q.f128738h) String noticeId, @InterfaceC40256t("sid") String sid, @InterfaceC40256t("noticeUUID") String noticeUUID);

    @InterfaceC40242f("apis/notice/replyCancelTop")
    /* renamed from: C */
    LiveData<C32518b<TData<NoticeReplyTopResult>>> m74808C(@InterfaceC40256t("puid") String puid, @InterfaceC40256t(C33668q.f128739i) String replyId);

    @InterfaceC40242f("apis/notice/getSendOptions")
    /* renamed from: D */
    LiveData<C32518b<TData<NoticeSelectSenderInfoList>>> m74809D(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("name") String name);

    @InterfaceC40242f("apis/notice/addNoticeToFolder")
    /* renamed from: E */
    LiveData<C32518b<TData<Folders>>> m74810E(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("folder_uuid") String folder_uuid, @InterfaceC40256t("noticeIds") String noticeIds, @InterfaceC40256t("idCodes") String idCodes);

    @InterfaceC40242f("apis/notice/addOrCancelPraise")
    /* renamed from: F */
    LiveData<C32518b<TData<PraiseResult>>> m74811F(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("type") String type, @InterfaceC40256t(C13436b.f46169f) String relationId, @InterfaceC40256t(C33668q.f128740j) String isPraise);

    @InterfaceC40242f("apis/notice/getNotice")
    /* renamed from: G */
    InterfaceC39530d<TMsg<NoticeInfo>> m74812G(@InterfaceC40256t("sendTag") int sendTag, @InterfaceC40256t("puid") String puid, @InterfaceC40256t("id") String id2, @InterfaceC40256t("sid") String sid, @InterfaceC40256t("noticeUUID") String noticeUUID, @InterfaceC40256t("maxW") String maxW);

    @InterfaceC40251o("apis/notice/sendNoticeAttachment")
    @InterfaceC40241e
    /* renamed from: H */
    LiveData<C32518b<TData<NoticeInfo>>> m74813H(@InterfaceC40239c("puid") String puid, @InterfaceC40239c("uuid") String uuid, @InterfaceC40240d Map<String, String> map);

    @InterfaceC40242f("apis/notice/updateFolder")
    /* renamed from: I */
    LiveData<C32518b<TData<Folders>>> m74814I(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("folder_uuid") String folder_uuid, @InterfaceC40256t(C33936a.f129381c) String folder_name, @InterfaceC40256t("top") String top2);

    @InterfaceC40242f("apis/notice/setNoticeTop")
    /* renamed from: J */
    LiveData<C32518b<TData<NoticeInfo>>> m74815J(@InterfaceC40256t("puid") String puid, @InterfaceC40256t(C33668q.f128738h) String noticeId, @InterfaceC40256t("noticeUUID") String noticeUUID, @InterfaceC40256t("sid") String sid);

    @InterfaceC40242f("apis/notice/addOrCancelCollect")
    /* renamed from: K */
    LiveData<C32518b<TData>> m74816K(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("idCode") String noticeId, @InterfaceC40256t(C33666o.f128687U) String collect);

    @InterfaceC40242f("apis/notice/recallNotice")
    /* renamed from: L */
    LiveData<C32518b<TData<NoticeInfo>>> m74817L(@InterfaceC40256t("puid") String puid, @InterfaceC40256t(C33668q.f128738h) String noticeId, @InterfaceC40256t("noticeUUID") String noticeUUID, @InterfaceC40256t("sid") String sid);

    @InterfaceC40242f("apis/notice/folderOrder")
    /* renamed from: M */
    LiveData<C32518b<TData<Folders>>> m74818M(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("folderOrders") String folderOrders);

    @InterfaceC40242f("apis/notice/readNotice")
    /* renamed from: N */
    LiveData<C32518b<TData<NoticeReadResult>>> m74819N(@InterfaceC40256t("puid") String puid, @InterfaceC40256t(C33668q.f128738h) String noticeId, @InterfaceC40256t("sid") String sid, @InterfaceC40256t("uuid") String uuid);

    @InterfaceC40242f("apis/notice/addFilter")
    /* renamed from: O */
    LiveData<C32518b<TData<String>>> m74820O(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("folderId") String folderId, @InterfaceC40256t("rules") String rules);

    @InterfaceC40242f("apis/notice/getRecentReceivers")
    /* renamed from: P */
    LiveData<C32518b<TData<List<NotifyHistory>>>> m74821P(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("sourceType") int sourceType);

    @InterfaceC40251o("apis/notice/getUserConfig")
    @InterfaceC40241e
    /* renamed from: Q */
    InterfaceC39530d<ResponseBody> m74822Q(@InterfaceC40239c("puid") int puid);

    @InterfaceC40242f("apis/share/readLogTong")
    /* renamed from: R */
    LiveData<C32518b<TListNewData<ExternalReadListInfo>>> m74823R(@InterfaceC40256t("type") String type, @InterfaceC40256t("sid") String sid, @InterfaceC40256t("needCount") String needCount);

    @InterfaceC40242f("apis/notice/addOrUpdateRecentReceiver")
    /* renamed from: S */
    LiveData<C32518b<TData<NoticeRecentReceiverDataInfo>>> m74824S(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("sourceType") String sourceType, @InterfaceC40256t("recentReceiver") String recentReceiver, @InterfaceC40256t("toccRecentReceiver") String toccRecentReceiver);

    @InterfaceC40251o("apis/notice/delOrResRecycle")
    @InterfaceC40241e
    /* renamed from: T */
    LiveData<C32518b<TData<String>>> m74825T(@InterfaceC40239c("puid") String puid, @InterfaceC40239c("params") String params, @InterfaceC40239c("type") int type);

    @InterfaceC40251o("apis/notice/updateNotice")
    @InterfaceC40241e
    /* renamed from: U */
    LiveData<C32518b<TData<NoticeInfo>>> m74826U(@InterfaceC40239c("puid") String puid, @InterfaceC40240d Map<String, String> map);

    @InterfaceC40242f("apis/notice/getNotice")
    /* renamed from: V */
    LiveData<C32518b<TMsg<NoticeInfo>>> m74827V(@InterfaceC40256t("sendTag") int sendTag, @InterfaceC40256t("puid") String puid, @InterfaceC40256t("id") String id2, @InterfaceC40256t("sid") String sid, @InterfaceC40256t("noticeUUID") String noticeUUID, @InterfaceC40256t("s_noticeId") String s_noticeId, @InterfaceC40256t("maxW") String maxW, @InterfaceC40256t("updateTime") String updateTime);

    @InterfaceC40242f("apis/notice/addFolder")
    /* renamed from: W */
    LiveData<C32518b<TData<Folders>>> m74828W(@InterfaceC40256t("puid") String puid, @InterfaceC40256t(C33936a.f129381c) String folder_name, @InterfaceC40256t("rules") String rules, @InterfaceC40256t("keywordRule") String keywordRules);

    @InterfaceC40251o("apis/notice/sendNotice")
    /* renamed from: X */
    LiveData<C32518b<TData<NoticeInfo>>> m74829X(@InterfaceC40237a MultipartBody body);

    @InterfaceC40251o("active/publishActiveNotice")
    @InterfaceC40241e
    /* renamed from: Y */
    LiveData<C32518b<Result<String>>> m74830Y(@InterfaceC40239c("puid") String puid, @InterfaceC40239c("data") String data);

    @InterfaceC40242f("apis/notice/getFilters")
    /* renamed from: Z */
    LiveData<C32518b<TData<PullFilter>>> m74831Z(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("folderId") String folderId, @InterfaceC40256t("lastId") String lastId);

    @InterfaceC40242f("apis/notice/getSendNoticeParams")
    /* renamed from: a */
    LiveData<C32518b<TData<NoticeDetailsPersonnel>>> m74832a(@InterfaceC40256t("puid") String puid, @InterfaceC40256t(C33668q.f128738h) String noticeId, @InterfaceC40256t("idCode") String idCode, @InterfaceC40256t("noticeUUID") String noticeUUID);

    @InterfaceC40242f("apis/notice/getPraises_v2")
    /* renamed from: a0 */
    LiveData<C32518b<TDataList<NotePraiseUser>>> m74833a0(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("type") String type, @InterfaceC40256t(C13436b.f46169f) String relationId, @InterfaceC40256t("lastId") String lastId, @InterfaceC40256t("pageSize") String pageSize, @InterfaceC40256t(C21091c.f77346c) String order, @InterfaceC40256t("page") String page);

    @InterfaceC40242f("apis/notice/getNoticeSendAuth")
    /* renamed from: b */
    LiveData<C32518b<TData<List<NoticeSendAuthInfo>>>> m74834b(@InterfaceC40256t("puid") String puid, @InterfaceC40256t(C33668q.f128738h) String noticeId, @InterfaceC40256t("idCode") String idCode, @InterfaceC40256t("noticeUUID") String noticeUUID, @InterfaceC40256t("sourceType") String sourceType, @InterfaceC40256t("remindTypes") String remindTypes);

    @InterfaceC40242f("apis/notice/deleteNotice")
    /* renamed from: c */
    LiveData<C32518b<TMsg<String>>> m74835c(@InterfaceC40256t("puid") String puid, @InterfaceC40256t(C33668q.f128738h) String noticeId, @InterfaceC40256t("sendTag") String sendTag, @InterfaceC40256t("idCode") String idCode);

    @InterfaceC40242f("apis/notice/getFolders")
    /* renamed from: d */
    LiveData<C32518b<List<Folders>>> m74836d(@InterfaceC40256t("puid") String puid);

    @InterfaceC40242f("apis/notice/sendNoticeRemind")
    /* renamed from: e */
    LiveData<C32518b<TData<NoticeInfo>>> m74837e(@InterfaceC40256t("puid") String puid, @InterfaceC40256t(C33668q.f128738h) String noticeId, @InterfaceC40256t("idCode") String idCode, @InterfaceC40256t("noticeUUID") String noticeUUID, @InterfaceC40256t("send_msg_email") String send_msg_email, @InterfaceC40256t("send_msg_sms") String send_msg_sms, @InterfaceC40256t("send_msg_voice") String send_msg_voice, @InterfaceC40256t("send_msg_app") String send_msg_app, @InterfaceC40256t("send_msg_wx") String send_msg_wx, @InterfaceC40256t("puids") String puids, @InterfaceC40256t("un_puids") String un_puids);

    @InterfaceC40242f("apis/notice/getReaders_v2")
    /* renamed from: f */
    LiveData<C32518b<TDataReaderList>> m74838f(@InterfaceC40256t("puid") String puid, @InterfaceC40256t(C33668q.f128738h) String noticeId, @InterfaceC40256t("noticeUUID") String noticeUUID, @InterfaceC40256t("s_noticeId") String s_noticeId, @InterfaceC40256t("isread") String isread, @InterfaceC40256t("kw") String kw2, @InterfaceC40256t("lastId") String lastId, @InterfaceC40256t("pageSize") String pageSize, @InterfaceC40256t("page") String page);

    @InterfaceC40242f("apis/notice/getOtherReaders")
    /* renamed from: g */
    LiveData<C32518b<TListData<ContactPersonInfo>>> m74839g(@InterfaceC40256t("puid") String puid, @InterfaceC40256t(C33668q.f128738h) String noticeId, @InterfaceC40256t("sid") String sid, @InterfaceC40256t("kw") String kw2, @InterfaceC40256t("lastId") String lastId, @InterfaceC40256t("pageSize") String pageSize);

    @InterfaceC40251o("apis/notice/deleteFolderV2")
    @InterfaceC40241e
    /* renamed from: h */
    LiveData<C32518b<TData<Folders>>> m74840h(@InterfaceC40239c("puid") String puid, @InterfaceC40239c("folderUuids") String folderUuids, @InterfaceC40239c("noticeIds") String noticeIds);

    @InterfaceC40251o("apis/notice/sendNotice")
    @InterfaceC40241e
    /* renamed from: i */
    LiveData<C32518b<TData<NoticeInfo>>> m74841i(@InterfaceC40239c("puid") String puid, @InterfaceC40239c("uuid") String uuid, @InterfaceC40240d Map<String, String> map);

    @InterfaceC40242f("apis/notice/myNotices_v2")
    /* renamed from: j */
    LiveData<C32518b<TData<TNoticeData>>> m74842j(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("lastGetId") String lastGetId, @InterfaceC40256t("type") String type, @InterfaceC40256t("notice_type") String notice_type, @InterfaceC40256t("from") String from, @InterfaceC40256t("folderId") String folderId, @InterfaceC40256t("read") String read, @InterfaceC40256t("kw") String kw2, @InterfaceC40256t("tag") String tag, @InterfaceC40256t("pageSize") String pageSize, @InterfaceC40256t("page") String page, @InterfaceC40256t("mMaxW") String mMaxW, @InterfaceC40256t("contSize") String contSize);

    @InterfaceC40242f("apis/circle/myManageCircle")
    /* renamed from: k */
    LiveData<C32518b<TDataList<Group>>> m74843k(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("maxW") int maxW, @InterfaceC40256t("mems_magnitude") int mems_magnitude, @InterfaceC40256t("kw") String kw2, @InterfaceC40256t("page") int page, @InterfaceC40256t("pageSize") int pageSize);

    @InterfaceC40251o("apis/notice/sendNoticeAttachment")
    /* renamed from: l */
    LiveData<C32518b<TData<NoticeInfo>>> m74844l(@InterfaceC40237a MultipartBody body);

    @InterfaceC40242f("apis/notice/updateRecentReceiverTop")
    /* renamed from: m */
    LiveData<C32518b<TData<NoticeRecentReceiverDataInfo>>> m74845m(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("uuid") String uuid, @InterfaceC40256t(C2967t.f3099j) int operateType, @InterfaceC40256t("sourceType") int sourceType);

    @InterfaceC40242f("apis/notice/deleteRecentReceiver")
    /* renamed from: n */
    LiveData<C32518b<TData<String>>> m74846n(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("uuid") String uuid);

    @InterfaceC40242f("apis/notice/getNoticeSendAuth")
    /* renamed from: o */
    LiveData<C32518b<TData<NoticeSendAuthInfo>>> m74847o(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("sourceType") String sourceType, @InterfaceC40256t(C33668q.f128738h) String noticeId, @InterfaceC40256t("idCode") String idCode, @InterfaceC40256t("noticeUUID") String noticeUUID);

    @InterfaceC40242f("apis/notice/replyDelete_v2")
    /* renamed from: p */
    LiveData<C32518b<TData<String>>> m74848p(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("idCode") String idCode, @InterfaceC40256t(C33668q.f128739i) String replyId, @InterfaceC40256t("noticeUUID") String noticeUUID);

    @InterfaceC40242f("apis/share/readLogList")
    /* renamed from: q */
    LiveData<C32518b<TListNewData<ExternalReadDetailsInfo>>> m74849q(@InterfaceC40256t("type") String type, @InterfaceC40256t("sid") String sid, @InterfaceC40256t("browserType") String browserType, @InterfaceC40256t("offVal") String offVal, @InterfaceC40256t("pageSize") String pageSize);

    @InterfaceC40242f("apis/notice/getNoticeReadDetails")
    /* renamed from: r */
    LiveData<C32518b<TData<List<NoticeReadInfo>>>> m74850r(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("datas") String datas);

    @InterfaceC40251o("apis/notice/setUserConfig")
    @InterfaceC40241e
    /* renamed from: s */
    InterfaceC39530d<ResponseBody> m74851s(@InterfaceC40239c("puid") int puid, @InterfaceC40239c("mode") int mode);

    @InterfaceC40242f("apis/notice/deleteFilter")
    /* renamed from: t */
    LiveData<C32518b<TData<String>>> m74852t(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("folderId") String folderId, @InterfaceC40256t("filterId") String filterId);

    @InterfaceC40242f("apis/notice/replySetTop")
    /* renamed from: u */
    LiveData<C32518b<TData<NoticeReplyTopResult>>> m74853u(@InterfaceC40256t("puid") String puid, @InterfaceC40256t(C33668q.f128739i) String replyId);

    @InterfaceC40251o("notice/sendNotice")
    @InterfaceC40241e
    /* renamed from: v */
    LiveData<C32518b<Result<String>>> m74854v(@InterfaceC40239c("puid") String puid, @InterfaceC40239c("data") String data);

    @InterfaceC40242f("apis/notice/getReplys_v2")
    /* renamed from: w */
    LiveData<C32518b<TDataList<TopicReply>>> m74855w(@InterfaceC40256t("puid") String puid, @InterfaceC40256t(C33668q.f128738h) String noticeId, @InterfaceC40256t("sid") String sid, @InterfaceC40256t("noticeUUID") String noticeUUID, @InterfaceC40256t("lastValue") String lastValue, @InterfaceC40256t(C21091c.f77346c) String order, @InterfaceC40256t("maxW") String maxW, @InterfaceC40256t("from") String from, @InterfaceC40256t("page") String page);

    @InterfaceC40242f("apis/dept/getDeptInfo")
    /* renamed from: x */
    InterfaceC39530d<String> m74856x(@InterfaceC40256t(C35198l.f133005g) String deptid, @InterfaceC40256t("fid") String fid, @InterfaceC40256t("hasHidden") String hasHidden);

    @InterfaceC40242f("apis/notice/updateFolder_v2")
    /* renamed from: y */
    LiveData<C32518b<TData<Folders>>> m74857y(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("folderUUID") String folderUUID, @InterfaceC40256t("folderName") String folderName, @InterfaceC40256t("personRules") String personRules, @InterfaceC40256t("keywordRules") String keywordRules, @InterfaceC40256t("delFilterIds") String delFilterIds, @InterfaceC40256t("delKeywordFilterIds") String delKeywordFilterIds);

    @InterfaceC40242f("apis/notice/updateFilter")
    /* renamed from: z */
    LiveData<C32518b<TData<String>>> m74858z(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("folderId") String folderId, @InterfaceC40256t("keywordRule") String keywordRule);
}
