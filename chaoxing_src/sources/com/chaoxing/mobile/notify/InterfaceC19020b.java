package com.chaoxing.mobile.notify;

import androidx.lifecycle.LiveData;
import com.chaoxing.mobile.group.PraiseResult;
import com.chaoxing.mobile.notify.bean.PullFolderData;
import com.chaoxing.mobile.notify.bean.PullNoticeData;
import com.chaoxing.mobile.notify.bean.SyncDataInfo;
import com.chaoxing.mobile.notify.bean.TListDraft;
import com.chaoxing.mobile.notify.bean.UploadResult;
import com.fanzhou.p294to.TData;
import com.fanzhou.p294to.TDataList;
import de.C32518b;
import java.util.Map;
import retrofit2.InterfaceC39530d;
import t80.InterfaceC40240d;
import t80.InterfaceC40241e;
import t80.InterfaceC40242f;
import t80.InterfaceC40251o;
import t80.InterfaceC40256t;
import t80.InterfaceC40257u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.notify.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public interface InterfaceC19020b {
    @InterfaceC40242f("apis/notice/uploadFolder")
    /* renamed from: a */
    InterfaceC39530d<TData<UploadResult>> m74859a(@InterfaceC40257u Map<String, String> map);

    @InterfaceC40242f("apis/notice/pullFolderData")
    /* renamed from: b */
    InterfaceC39530d<TData<PullFolderData>> m74860b(@InterfaceC40257u Map<String, String> map);

    @InterfaceC40242f("apis/draft/getNoticeDrafts")
    /* renamed from: c */
    LiveData<C32518b<TData<TListDraft>>> m74861c(@InterfaceC40257u Map<String, String> map);

    @InterfaceC40242f("apis/draft/deleteNoticeDraftScheduled")
    /* renamed from: d */
    LiveData<C32518b<TData<String>>> m74862d(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("uuid") String uuid);

    @InterfaceC40242f("apis/notice/setNoticeUnread")
    /* renamed from: e */
    InterfaceC39530d<TData<String>> m74863e(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("sid") String sid, @InterfaceC40256t("noticeUUID") String noticeUUID);

    @InterfaceC40242f("apis/notice/addOrCancelPraise")
    /* renamed from: f */
    InterfaceC39530d<TData<PraiseResult>> m74864f(@InterfaceC40257u Map<String, String> map);

    @InterfaceC40242f("apis/notice/getDataChangeStatus")
    /* renamed from: g */
    LiveData<C32518b<TData<SyncDataInfo>>> m74865g(@InterfaceC40257u Map<String, String> map);

    @InterfaceC40242f("apis/notice/uploadNotice")
    /* renamed from: h */
    InterfaceC39530d<TData<UploadResult>> m74866h(@InterfaceC40257u Map<String, String> map);

    @InterfaceC40242f("apis/notice/pullNoticeData_v2")
    /* renamed from: i */
    InterfaceC39530d<TData<PullNoticeData>> m74867i(@InterfaceC40257u Map<String, String> map);

    @InterfaceC40242f("apis/notice/getFolderNotices")
    /* renamed from: j */
    LiveData<C32518b<TDataList<NoticeInfo>>> m74868j(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("folderUUID") String folderUUID, @InterfaceC40256t("kw") String kw2, @InterfaceC40256t("lastGetId") String lastGetId, @InterfaceC40256t("pageSize") String pageSize);

    @InterfaceC40251o("apis/draft/uploadNoticeDraft")
    @InterfaceC40241e
    /* renamed from: k */
    LiveData<C32518b<TData<String>>> m74869k(@InterfaceC40240d Map<String, String> map);

    @InterfaceC40242f("apis/draft/deleteNoticeDraft")
    /* renamed from: l */
    LiveData<C32518b<TData<String>>> m74870l(@InterfaceC40257u Map<String, String> map);
}
