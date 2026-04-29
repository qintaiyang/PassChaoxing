package com.chaoxing.mobile.resource;

import ae.C0133a;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.lifecycle.LifecycleOwner;
import com.alibaba.android.arouter.launcher.C3731a;
import com.alibaba.android.arouter.utils.C3734b;
import com.chaoxing.aivoiceui.p209ui.C5993c;
import com.chaoxing.android.app.HubFragment;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.bookshelf.BookShelf;
import com.chaoxing.bookshelf.BookshelfActivity;
import com.chaoxing.bookshelf.BookshelfHelper;
import com.chaoxing.core.ChildFragment;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.document.Book;
import com.chaoxing.document.BookWeb;
import com.chaoxing.fanya.aphone.p212ui.course.StudentCourseActivity;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.fanya.common.model.ExcellentCourse;
import com.chaoxing.libhtmleditor.p215ui.NewCommonHtmlEditorFragment;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.C8528c;
import com.chaoxing.mobile.app.AppInfo;
import com.chaoxing.mobile.attachment.model.Region;
import com.chaoxing.mobile.attention.p216ui.SharedDataFragment;
import com.chaoxing.mobile.bookmark.BookMarkActivity;
import com.chaoxing.mobile.chat.ChatCourseInfo;
import com.chaoxing.mobile.chat.manager.C8683a;
import com.chaoxing.mobile.clouddisk.C10355f0;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.bean.CloudParams;
import com.chaoxing.mobile.clouddisk.p219ui.CloudDownCenterActivity;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.contentcenter.audio.p220ui.ContentCenterAudioActivity;
import com.chaoxing.mobile.contentcenter.video.p223ui.ContentCenterVideoActivity;
import com.chaoxing.mobile.courseschedule.p226ui.CourseScheduleFragment;
import com.chaoxing.mobile.fanya.C12265d;
import com.chaoxing.mobile.fanya.p229ui.TeacherCourseActivity;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.HomeGroupContainerActivity;
import com.chaoxing.mobile.group.branch.C14125v;
import com.chaoxing.mobile.group.p230ui.TopicBodyFragment;
import com.chaoxing.mobile.live.C16651j3;
import com.chaoxing.mobile.live.LiveParams;
import com.chaoxing.mobile.main.home.p233ui.MyApps;
import com.chaoxing.mobile.main.home.p233ui.MyJournals;
import com.chaoxing.mobile.main.home.p233ui.MyLibrary;
import com.chaoxing.mobile.main.home.p233ui.MyRss;
import com.chaoxing.mobile.main.home.p233ui.MySubjects;
import com.chaoxing.mobile.main.subscribemarket.p234ui.NpSubscribeMarketActivity;
import com.chaoxing.mobile.microvideo.p236ui.TittleVideoActivity;
import com.chaoxing.mobile.mobileoa.schedule.C17267s;
import com.chaoxing.mobile.note.C17387u;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.p238ui.NoteHeJiInfoActivity;
import com.chaoxing.mobile.note.p238ui.NoteListResultFragment;
import com.chaoxing.mobile.note.p238ui.ShareNoteListActivity;
import com.chaoxing.mobile.note.p238ui.ShowNoteActivity;
import com.chaoxing.mobile.notify.p239ui.CreateNoticeEditorActivity;
import com.chaoxing.mobile.notify.p239ui.NoticeBodyActivity;
import com.chaoxing.mobile.notify.p239ui.NoticeListActivity;
import com.chaoxing.mobile.office.utils.C20077a2;
import com.chaoxing.mobile.opencourse.p241ui.OpenCourseActivity;
import com.chaoxing.mobile.recent.C20740h;
import com.chaoxing.mobile.resource.p246ui.ResCourseTask;
import com.chaoxing.mobile.resource.p246ui.ResourceCommend4FolderFragment;
import com.chaoxing.mobile.rklive.C21727k1;
import com.chaoxing.mobile.rss.RssCataInfo;
import com.chaoxing.mobile.rss.RssChannelInfo;
import com.chaoxing.mobile.scan.CaptureISBNLoading;
import com.chaoxing.mobile.sign.p250ui.SignInfoActivity;
import com.chaoxing.mobile.statistic.YunPanAnalysis;
import com.chaoxing.mobile.study.home.invitecode.InviteCode;
import com.chaoxing.mobile.study.home.mainpage.p253ui.HomeMicroAppActivity;
import com.chaoxing.mobile.study.home.mainpage.p253ui.HomeMicroAppFragment;
import com.chaoxing.mobile.study.home.mainpage2.microread.MicroReadActivity;
import com.chaoxing.mobile.study.util.C22674c;
import com.chaoxing.mobile.webapp.C23296s;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.jsprotocal.book.AbstractC22902b;
import com.chaoxing.mobile.webapp.p260ui.WebAppCommonViewer;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerFragment;
import com.chaoxing.reader.CReader;
import com.chaoxing.router.clouddisk.services.ICloudDiskService;
import com.chaoxing.router.reader.bean.CBook;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.InterfaceC24110v;
import com.chaoxing.study.contacts.p267ui.ContactsFragment;
import com.chaoxing.study.contacts.p267ui.ContactsPersonActivity;
import com.chaoxing.video.document.AudioChannelInfo;
import com.chaoxing.video.document.VideoSeriesInfo;
import com.chaoxing.video.player.AudioPlayerActivity3;
import com.chaoxing.video.player.SsvideoPlayerActivity;
import com.chaoxing.webkit.WebLink;
import com.fanzhou.bookstore.p292ui.BookStoreActivity;
import com.fanzhou.scholarship.p293ui.ResourceChannelActivity;
import com.fanzhou.util.C26117w;
import com.taobao.accs.common.Constants;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import cu.C32300a;
import hk.C33668q;
import ie.C33960f;
import ie.C33964j;
import ie.C33968n;
import ie.InterfaceC33958d;
import java.io.File;
import java.security.NoSuchAlgorithmException;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import jm.C35165e;
import ml.C37772i;
import org.json.JSONException;
import org.json.JSONObject;
import p011aa.C0117a;
import p043b7.C2897h;
import p045b9.InterfaceC2922e;
import p045b9.InterfaceC2923f;
import p584ft.C33161u;
import p878q9.C39258a;
import p961t9.C40262a;
import p963tb.C40267b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.resource.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C21234p {

    /* renamed from: a */
    public int f78099a = -1;

    /* renamed from: b */
    public ChildFragment.InterfaceC6755a f78100b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.p$a */
    public class a implements InterfaceC24110v {

        /* renamed from: a */
        public final /* synthetic */ int f78101a;

        /* renamed from: b */
        public final /* synthetic */ LifecycleOwner f78102b;

        /* renamed from: c */
        public final /* synthetic */ Context f78103c;

        /* renamed from: d */
        public final /* synthetic */ Resource f78104d;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.resource.p$a$a, reason: collision with other inner class name */
        public class C42131a implements InterfaceC24110v {
            public C42131a() {
            }

            @Override // com.chaoxing.study.account.InterfaceC24110v
            /* renamed from: a */
            public void mo30046a() {
                a aVar = a.this;
                C21234p.this.m83865t(aVar.f78103c, aVar.f78104d);
            }
        }

        public a(final int val$finalLoginId1, final LifecycleOwner val$owner, final Context val$context, final Resource val$resource) {
            this.f78101a = val$finalLoginId1;
            this.f78102b = val$owner;
            this.f78103c = val$context;
            this.f78104d = val$resource;
        }

        @Override // com.chaoxing.study.account.InterfaceC24110v
        /* renamed from: a */
        public void mo30046a() {
            if (!AccountManager.m97946E().m98009Z(this.f78101a)) {
                AccountManager.m97946E().m98029q(this.f78101a);
            } else {
                AccountManager.m97946E().m98038u0(this.f78101a, this.f78102b, new C42131a());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.p$b */
    public class b implements DialogInterface.OnClickListener {
        public b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.p$c */
    public class c implements InterfaceC24110v {

        /* renamed from: a */
        public final /* synthetic */ int f78108a;

        /* renamed from: b */
        public final /* synthetic */ LifecycleOwner f78109b;

        /* renamed from: c */
        public final /* synthetic */ Context f78110c;

        /* renamed from: d */
        public final /* synthetic */ Resource f78111d;

        /* renamed from: e */
        public final /* synthetic */ ChatCourseInfo f78112e;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.resource.p$c$a */
        public class a implements InterfaceC24110v {
            public a() {
            }

            @Override // com.chaoxing.study.account.InterfaceC24110v
            /* renamed from: a */
            public void mo30046a() {
                c cVar = c.this;
                C21234p.this.m83861o(cVar.f78110c, cVar.f78111d, cVar.f78112e);
            }
        }

        public c(final int val$finalLoginId1, final LifecycleOwner val$owner, final Context val$context, final Resource val$resource, final ChatCourseInfo val$chatCourseInfo) {
            this.f78108a = val$finalLoginId1;
            this.f78109b = val$owner;
            this.f78110c = val$context;
            this.f78111d = val$resource;
            this.f78112e = val$chatCourseInfo;
        }

        @Override // com.chaoxing.study.account.InterfaceC24110v
        /* renamed from: a */
        public void mo30046a() {
            if (!AccountManager.m97946E().m98009Z(this.f78108a)) {
                AccountManager.m97946E().m98029q(this.f78108a);
            } else {
                AccountManager.m97946E().m98038u0(this.f78108a, this.f78109b, new a());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.p$d */
    public class d implements InterfaceC33958d {

        /* renamed from: a */
        public final /* synthetic */ ResCourseTask f78115a;

        /* renamed from: b */
        public final /* synthetic */ Context f78116b;

        public d(final ResCourseTask val$task, final Context val$context) {
            this.f78115a = val$task;
            this.f78116b = val$context;
        }

        @Override // ie.InterfaceC33958d
        public void run() throws Throwable {
            ResCourseTask resCourseTask = this.f78115a;
            if (resCourseTask == null || C26117w.m106867s(resCourseTask.getExtraInfo())) {
                return;
            }
            JSONObject jSONObject = new JSONObject(this.f78115a.getExtraInfo());
            String strOptString = jSONObject.optString("url");
            int iOptInt = jSONObject.optInt("toolbarType", 2);
            String strOptString2 = jSONObject.optString("content");
            Intent intent = new Intent(this.f78116b, (Class<?>) WebAppViewerActivity.class);
            WebViewerParams webViewerParams = new WebViewerParams();
            webViewerParams.setUseClientTool(iOptInt);
            if (!C26117w.m106867s(strOptString2)) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("data", strOptString2);
                webViewerParams.setPostFields(linkedHashMap);
            }
            webViewerParams.setUrl(strOptString);
            intent.putExtra("webViewerParams", webViewerParams);
            if (!Activity.class.isInstance(this.f78116b)) {
                intent.addFlags(268435456);
            }
            this.f78116b.startActivity(intent);
        }
    }

    /* renamed from: j */
    public void m83858j(Context context, AppInfo appInfo) {
        m83859k(context, appInfo, null, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: k */
    public final void m83859k(Context context, AppInfo appInfo, String referer, Map<String, String> analysisMap, Resource resource) {
        if (m83854e(appInfo.getAppId(), context.getString(C8207R.string.site_id_xiaozu))) {
            C14125v.m54296k(context, "9144", null, null);
            return;
        }
        if (m83854e(appInfo.getAppId(), context.getString(C8207R.string.site_id_scan))) {
            Intent intent = new Intent(context, (Class<?>) CaptureISBNLoading.class);
            intent.putExtra("CaptureIsbn", appInfo.getDescription());
            if (!Activity.class.isInstance(context)) {
                intent.addFlags(268435456);
            }
            context.startActivity(intent);
            return;
        }
        if (m83854e(appInfo.getAppId(), context.getString(C8207R.string.site_id_scholarship))) {
            Intent intent2 = new Intent(context, (Class<?>) ResourceChannelActivity.class);
            if (!Activity.class.isInstance(context)) {
                intent2.addFlags(268435456);
            }
            context.startActivity(intent2);
            return;
        }
        if (m83854e(appInfo.getAppId(), context.getString(C8207R.string.site_id_my_newspaper))) {
            Intent intent3 = new Intent(context, (Class<?>) NpSubscribeMarketActivity.class);
            if (!Activity.class.isInstance(context)) {
                intent3.addFlags(268435456);
            }
            context.startActivity(intent3);
            return;
        }
        if (m83854e(appInfo.getAppId(), context.getString(C8207R.string.site_id_my_video))) {
            Intent intent4 = new Intent(context, (Class<?>) ContentCenterVideoActivity.class);
            RssCataInfo rssCataInfo = new RssCataInfo();
            rssCataInfo.setCataName("视频");
            rssCataInfo.setResourceType(3);
            rssCataInfo.setCataId("-3");
            intent4.putExtra("cata", rssCataInfo);
            if (!Activity.class.isInstance(context)) {
                intent4.addFlags(268435456);
            }
            context.startActivity(intent4);
            return;
        }
        if (m83854e(appInfo.getAppId(), context.getString(C8207R.string.site_id_my_audio))) {
            Intent intent5 = new Intent(context, (Class<?>) ContentCenterAudioActivity.class);
            RssCataInfo rssCataInfo2 = new RssCataInfo();
            rssCataInfo2.setCataName("有声读物");
            rssCataInfo2.setResourceType(4);
            rssCataInfo2.setCataId("-4");
            intent5.putExtra("cata", rssCataInfo2);
            if (!Activity.class.isInstance(context)) {
                intent5.addFlags(268435456);
            }
            context.startActivity(intent5);
            return;
        }
        if (m83854e(appInfo.getAppId(), context.getString(C8207R.string.site_id_open_course))) {
            Intent intent6 = new Intent(context, (Class<?>) OpenCourseActivity.class);
            if (!Activity.class.isInstance(context)) {
                intent6.addFlags(268435456);
            }
            context.startActivity(intent6);
            return;
        }
        if (m83854e(appInfo.getAppId(), context.getString(C8207R.string.site_id_tittle_video))) {
            Intent intent7 = new Intent(context, (Class<?>) TittleVideoActivity.class);
            if (!Activity.class.isInstance(context)) {
                intent7.addFlags(268435456);
            }
            context.startActivity(intent7);
            return;
        }
        if (m83854e(appInfo.getAppId(), context.getString(C8207R.string.site_id_rss))) {
            Intent intent8 = new Intent(context, (Class<?>) MyRss.class);
            if (!Activity.class.isInstance(context)) {
                intent8.addFlags(268435456);
            }
            context.startActivity(intent8);
            return;
        }
        if (m83854e(appInfo.getAppId(), context.getString(C8207R.string.site_id_subject))) {
            Intent intent9 = new Intent(context, (Class<?>) MySubjects.class);
            if (!Activity.class.isInstance(context)) {
                intent9.addFlags(268435456);
            }
            context.startActivity(intent9);
            return;
        }
        if (m83854e(appInfo.getAppId(), context.getString(C8207R.string.site_id_journal))) {
            Intent intent10 = new Intent(context, (Class<?>) MyJournals.class);
            if (!Activity.class.isInstance(context)) {
                intent10.addFlags(268435456);
            }
            context.startActivity(intent10);
            return;
        }
        if (m83854e(appInfo.getAppId(), context.getString(C8207R.string.site_id_app))) {
            Intent intent11 = new Intent(context, (Class<?>) MyApps.class);
            if (!Activity.class.isInstance(context)) {
                intent11.addFlags(268435456);
            }
            context.startActivity(intent11);
            return;
        }
        if (m83854e(appInfo.getAppId(), context.getString(C8207R.string.site_id_library))) {
            Intent intent12 = new Intent(context, (Class<?>) MyLibrary.class);
            if (!Activity.class.isInstance(context)) {
                intent12.addFlags(268435456);
            }
            context.startActivity(intent12);
            return;
        }
        if (m83854e(appInfo.getAppId(), context.getString(C8207R.string.site_id_cloud_dick))) {
            C6518a.m23606k(context, context.getResources().getString(C8207R.string.string_resource_unsupported_resource)).m23623s();
            return;
        }
        if (m83854e(appInfo.getAppId(), context.getString(C8207R.string.site_id_best_library))) {
            C6518a.m23606k(context, context.getResources().getString(C8207R.string.string_resource_unsupported_resource)).m23623s();
            return;
        }
        if (m83854e(appInfo.getAppId(), context.getString(C8207R.string.site_id_sign))) {
            Intent intent13 = new Intent(context, (Class<?>) SignInfoActivity.class);
            if (!Activity.class.isInstance(context)) {
                intent13.addFlags(268435456);
            }
            context.startActivity(intent13);
            return;
        }
        if (m83854e(appInfo.getAppId(), context.getString(C8207R.string.site_id_shucheng))) {
            Intent intent14 = new Intent(context, (Class<?>) BookStoreActivity.class);
            if (!Activity.class.isInstance(context)) {
                intent14.addFlags(268435456);
            }
            context.startActivity(intent14);
            return;
        }
        if (m83854e(appInfo.getAppId(), context.getString(C8207R.string.site_id_my_bookshelf))) {
            Intent intent15 = new Intent(context, (Class<?>) BookShelf.class);
            intent15.putExtra("title", "书架");
            if (!Activity.class.isInstance(context)) {
                intent15.addFlags(268435456);
            }
            context.startActivity(intent15);
            return;
        }
        if (m83854e(appInfo.getAppId(), context.getString(C8207R.string.site_id_res_book_mark))) {
            Intent intent16 = new Intent(context, (Class<?>) BookMarkActivity.class);
            if (!Activity.class.isInstance(context)) {
                intent16.addFlags(268435456);
            }
            context.startActivity(intent16);
            return;
        }
        int iOptInt = 0;
        if (m83854e(appInfo.getAppId(), context.getString(C8207R.string.site_id_res_course))) {
            C21128g.m83502a(context, 0);
            return;
        }
        if (m83854e(appInfo.getAppId(), context.getString(C8207R.string.site_id_res_cloud))) {
            CloudParams cloudParams = new CloudParams();
            cloudParams.setFolderEnable(1);
            cloudParams.setTitleClickAble(0);
            cloudParams.setCloudType(0);
            ((ICloudDiskService) C3731a.m9676j().m9692p(ICloudDiskService.class)).mo39759b(context, cloudParams);
            return;
        }
        if (m83854e(appInfo.getAppId(), context.getString(C8207R.string.site_id_yunpan))) {
            CloudParams cloudParams2 = new CloudParams();
            cloudParams2.setFolderEnable(1);
            cloudParams2.setTitleClickAble(0);
            cloudParams2.setCloudType(0);
            ((ICloudDiskService) C3731a.m9676j().m9692p(ICloudDiskService.class)).mo39759b(context, cloudParams2);
            return;
        }
        if (m83854e(appInfo.getAppId(), context.getString(C8207R.string.site_id_res_down))) {
            BookshelfActivity.m23812U4(context, null);
            return;
        }
        if (m83854e(appInfo.getAppId(), context.getString(C8207R.string.site_id_res_myzhuanti))) {
            ResSubjectActivity.m82495T4(context);
            return;
        }
        if (m83854e(appInfo.getAppId(), context.getString(C8207R.string.site_id_res_tongzhi))) {
            Intent intent17 = new Intent(context, (Class<?>) NoticeListActivity.class);
            Bundle bundle = new Bundle();
            bundle.putInt("notice_type", 1);
            intent17.putExtras(bundle);
            intent17.putExtra(C10883e.f36843a, C10883e.f36826J);
            if (!Activity.class.isInstance(context)) {
                intent17.addFlags(268435456);
            }
            context.startActivity(intent17);
            return;
        }
        if (m83854e(appInfo.getAppId(), context.getString(C8207R.string.site_id_wifi_punch_clock))) {
            C20077a2.m79225M(context, appInfo.getWfwUnitConfig(), referer, appInfo.getName());
            return;
        }
        if (m83854e(appInfo.getAppId(), context.getString(C8207R.string.site_id_worklogs))) {
            C17387u.m67740b(context, context.getString(C8207R.string.site_id_worklogs), C17387u.f62349d);
            return;
        }
        if (m83854e(appInfo.getAppId(), context.getString(C8207R.string.site_id_customer_analysis))) {
            C17387u.m67740b(context, context.getString(C8207R.string.site_id_customer_analysis), C17387u.f62350e);
            return;
        }
        if (m83854e(appInfo.getAppId(), "tongxunlu")) {
            Intent intent18 = new Intent(context, (Class<?>) ContactsPersonActivity.class);
            if (!Activity.class.isInstance(context)) {
                intent18.addFlags(268435456);
            }
            context.startActivity(intent18);
            return;
        }
        if (m83854e(appInfo.getAppId(), "fatongzhi")) {
            Intent intent19 = new Intent(context, (Class<?>) CreateNoticeEditorActivity.class);
            if (resource != null && !C26117w.m106867s(resource.getExtInfo())) {
                try {
                    intent19.putExtra(Constants.KEY_SEND_TYPE, new JSONObject(resource.getExtInfo()).optInt(Constants.KEY_SEND_TYPE));
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
            if (!Activity.class.isInstance(context)) {
                intent19.addFlags(268435456);
            }
            context.startActivity(intent19);
            return;
        }
        if (m83854e(appInfo.getAppId(), context.getString(C8207R.string.site_id_my_download))) {
            BookshelfActivity.m23812U4(context, null);
            return;
        }
        if (m83854e(appInfo.getAppId(), context.getString(C8207R.string.site_id_metting_record))) {
            return;
        }
        if (m83854e(appInfo.getAppId(), context.getString(C8207R.string.site_id_kebiao))) {
            m83864r(context, 0);
            if (C35165e.m139664a(analysisMap)) {
                C35165e.m139673j();
                return;
            }
            return;
        }
        if (m83854e(appInfo.getAppId(), "teakebiao")) {
            m83864r(context, 1);
            if (C35165e.m139664a(analysisMap)) {
                C35165e.m139680q();
                return;
            }
            return;
        }
        if (m83854e(appInfo.getAppId(), "stukebiao")) {
            m83864r(context, 4);
            if (C35165e.m139664a(analysisMap)) {
                C35165e.m139679p();
                return;
            }
            return;
        }
        if (m83854e(appInfo.getAppId(), context.getString(C8207R.string.site_id_unitcloud))) {
            WfwUnitConfig wfwUnitConfig = appInfo.getWfwUnitConfig();
            String wfwfid = wfwUnitConfig != null ? wfwUnitConfig.getWfwfid() : "";
            String wfwUnitName = wfwUnitConfig == null ? "云盘" : wfwUnitConfig.getWfwUnitName();
            CloudParams cloudParams3 = new CloudParams();
            cloudParams3.setFolderEnable(1);
            cloudParams3.setTitleClickAble(0);
            cloudParams3.setCloudType(1);
            cloudParams3.setFid(wfwfid);
            cloudParams3.setTitle(wfwUnitName);
            ((ICloudDiskService) C3731a.m9676j().m9692p(ICloudDiskService.class)).mo39759b(context, cloudParams3);
            return;
        }
        if (Objects.equals(appInfo.getCataId(), "100000001") || Objects.equals(appInfo.getCataId(), "100000006") || Objects.equals(appInfo.getCataId(), "100000005")) {
            WebViewerParams webViewerParams = new WebViewerParams();
            webViewerParams.setReferer(referer);
            webViewerParams.setUseClientTool(2);
            webViewerParams.setUrl(m83855g(analysisMap, appInfo.getUrl()));
            webViewerParams.setTitle(appInfo.getName());
            webViewerParams.setShowCloseBtnOnForwardPage(1);
            HubFragment hubFragmentMo4108a1 = (!C5993c.m20589c().m20591d() && (context instanceof InterfaceC2923f) && (context instanceof InterfaceC2922e)) ? ((InterfaceC2923f) context).mo4108a1() : null;
            if (hubFragmentMo4108a1 != null) {
                hubFragmentMo4108a1.m22179j9(WebAppViewerFragment.m93488qa(webViewerParams));
                return;
            }
            Intent intent20 = new Intent(context, (Class<?>) WebAppCommonViewer.class);
            intent20.putExtra("webViewerParams", webViewerParams);
            if (!Activity.class.isInstance(context)) {
                intent20.addFlags(268435456);
            }
            context.startActivity(intent20);
            return;
        }
        if (m83854e(appInfo.getAppId(), "weidushu")) {
            MicroReadActivity.m89552T4(context);
            return;
        }
        if (m83854e(appInfo.getAppId(), "res_schedule")) {
            C17267s.m66911e(context);
            return;
        }
        if (m83854e(appInfo.getAppId(), "res_note_book")) {
            Bundle bundle2 = new Bundle();
            if (resource != null && !C26117w.m106867s(resource.getExtInfo())) {
                try {
                    iOptInt = new JSONObject(resource.getExtInfo()).optInt("newPage");
                } catch (JSONException e12) {
                    e12.printStackTrace();
                }
            }
            if (C5993c.m20589c().m20591d() || iOptInt != 0 || !(context instanceof InterfaceC2923f) || !(context instanceof InterfaceC2922e)) {
                C8107h.m31046a(context, NoteListResultFragment.class, bundle2);
                return;
            }
            HubFragment hubFragmentMo4108a12 = ((InterfaceC2923f) context).mo4108a1();
            if (hubFragmentMo4108a12 == null) {
                C8107h.m31046a(context, NoteListResultFragment.class, bundle2);
                return;
            } else {
                hubFragmentMo4108a12.m22179j9(NoteListResultFragment.m70737Sa(bundle2));
                return;
            }
        }
        if (m83854e(appInfo.getAppId(), "res_group_list")) {
            context.startActivity(new Intent(context, (Class<?>) HomeGroupContainerActivity.class));
            return;
        }
        if (m83854e(appInfo.getAppId(), "res_tongxunlu")) {
            Bundle bundle3 = new Bundle();
            bundle3.putInt(C10883e.f36843a, C10883e.f36883u);
            C8107h.m31046a(context, ContactsFragment.class, bundle3);
            return;
        }
        if (m83854e(appInfo.getAppId(), "res_shoujianxiang")) {
            Intent intent21 = new Intent(context, (Class<?>) NoticeListActivity.class);
            if (resource != null && !C26117w.m106867s(resource.getExtInfo())) {
                try {
                    intent21.putExtra("notice_type", new JSONObject(resource.getExtInfo()).optInt("notice_type"));
                } catch (Exception e13) {
                    e13.printStackTrace();
                }
            }
            intent21.putExtra(C10883e.f36843a, C10883e.f36883u);
            if (!(context instanceof Activity)) {
                intent21.addFlags(268435456);
            }
            context.startActivity(intent21);
            return;
        }
        if (m83854e(appInfo.getAppId(), context.getResources().getString(C8207R.string.site_id_res_ai))) {
            C32300a.m131644a().m131646b().mo4595a(context, new WebLink().setTitle("").setToolbarType(2).setUrl(C8683a.f28434g));
            return;
        }
        if (m83854e(appInfo.getAppId(), context.getResources().getString(C8207R.string.site_id_ai_voice))) {
            C2897h.m4022a().m4023b();
            return;
        }
        if (m83854e(appInfo.getAppId(), "ai_firefly")) {
            C2897h.m4022a().m4023b();
            return;
        }
        if (m83854e(appInfo.getAppId(), context.getResources().getString(C8207R.string.site_id_cloud_down_center))) {
            m83860n(context);
            return;
        }
        int useClientTool = appInfo.getUseClientTool();
        Intent intent22 = useClientTool == 2 ? new Intent(context, (Class<?>) WebAppCommonViewer.class) : new Intent(context, (Class<?>) WebAppViewerActivity.class);
        WebViewerParams webViewerParams2 = new WebViewerParams();
        webViewerParams2.setReferer(referer);
        webViewerParams2.setUseClientTool(useClientTool);
        webViewerParams2.setUrl(m83855g(analysisMap, appInfo.getUrl()));
        webViewerParams2.setTitle(appInfo.getName());
        webViewerParams2.setShowCloseBtnOnForwardPage(1);
        intent22.putExtra("webViewerParams", webViewerParams2);
        if (!Activity.class.isInstance(context)) {
            intent22.addFlags(268435456);
        }
        context.startActivity(intent22);
    }

    /* renamed from: c */
    public static int m83846c(Context context, final Resource resource) {
        if (resource == null) {
            return 0;
        }
        C20740h.m82046l().m82057k(context.getApplicationContext(), resource);
        return 1;
    }

    /* renamed from: f */
    public static Book m83847f(Resource resource, BookWeb bookWeb) throws NoSuchAlgorithmException {
        Book book = new Book();
        String uniqueID = bookWeb.getUniqueID();
        String remoteUrl = bookWeb.getRemoteUrl();
        String type = bookWeb.getType();
        if (type != null && type.contains("/path")) {
            type = type.replace("/path", "");
            if (remoteUrl.trim().toLowerCase().startsWith("http://")) {
                remoteUrl = remoteUrl.replaceFirst("http://", "book://");
            } else if (remoteUrl.trim().toLowerCase().startsWith("https://")) {
                remoteUrl = remoteUrl.replaceFirst("https://", "book://");
            }
            if (C26117w.m106871w(remoteUrl)) {
                remoteUrl = remoteUrl.replaceFirst("http://", "book://");
            }
        }
        if (C33960f.m137127c(uniqueID)) {
            uniqueID = C33964j.m137169c(remoteUrl);
        }
        book.ssid = uniqueID;
        book.title = bookWeb.getBookName();
        book.author = bookWeb.getAuthor();
        book.publisher = bookWeb.getPublisher();
        book.publishdate = bookWeb.getPublishdate();
        book.pageNum = bookWeb.getPageNum();
        book.startPage = bookWeb.getSpecifyPage();
        book.bookProtocol = remoteUrl;
        if (!C33960f.m137127c(remoteUrl) && remoteUrl.toLowerCase().trim().startsWith("http")) {
            book.pdzUrl = remoteUrl;
        }
        book.cover = bookWeb.getCoverUrl();
        book.bookType = Book.getBookType(C3734b.f7400h + type);
        book.book_source = 4;
        book.extras = C0133a.m642g(resource.getContent());
        return book;
    }

    /* renamed from: l */
    public static void m83848l(Context context, Book book, Resource resource) {
        Book bookM23872h = BookshelfHelper.m23872h(context, book.ssid);
        if (bookM23872h != null && bookM23872h.completed == 1) {
            BookshelfHelper.m23874j(context, book);
            return;
        }
        Object contents = resource.getContents();
        if (!(contents instanceof BookWeb)) {
            if (contents instanceof YunPan) {
                m83851v(context, (YunPan) contents, resource);
                return;
            }
            return;
        }
        BookWeb bookWeb = (BookWeb) contents;
        if ("epub".equalsIgnoreCase(bookWeb.getType())) {
            m83850s(context, resource, bookWeb);
            return;
        }
        String referenceUrl = bookWeb.getReferenceUrl();
        if (C33960f.m137127c(referenceUrl)) {
            return;
        }
        C22674c.m90872c(context, null, referenceUrl);
    }

    /* renamed from: m */
    public static void m83849m(Context context, Book book, File file) {
        try {
            int i11 = book.bookType;
            if (i11 < 6 || i11 > 11) {
                CBook cBookM134733n = C33161u.m134733n(context, book, file);
                if (cBookM134733n != null) {
                    CReader.openBook(context, cBookM134733n);
                    return;
                }
                return;
            }
            String strM134717F = C33161u.m134717F(i11);
            if (C26117w.m106865q(strM134717F)) {
                return;
            }
            C33161u.m134728Q(context, file, strM134717F);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    /* renamed from: v */
    public static void m83851v(Context context, YunPan yunPan, Resource resource) {
        CloudParams cloudParams = new CloudParams();
        CloudDiskFile1 cloudDiskFile1M39449H0 = C10355f0.m39449H0(yunPan);
        String name = cloudDiskFile1M39449H0.getName();
        if (C33960f.m137139o(resource.getDataName())) {
            name = resource.getDataName();
        }
        cloudDiskFile1M39449H0.setName(name);
        cloudParams.setForbidDownload(resource.getForbidDownload());
        cloudParams.setCloudDiskFile(cloudDiskFile1M39449H0);
        if (resource.getAnalysisMap() != null && !resource.getAnalysisMap().isEmpty()) {
            YunPanAnalysis yunPanAnalysis = new YunPanAnalysis();
            yunPanAnalysis.setBookFrom(resource.getSourceFrom());
            yunPanAnalysis.setExt(resource.getAnalysisMap().get(SocializeProtocolConstants.PROTOCOL_KEY_EXTEND));
            cloudParams.setAnalysisObject(yunPanAnalysis);
            String strRemove = resource.getAnalysisMap().remove("canStartClass");
            if (!C0117a.m582d(strRemove)) {
                try {
                    cloudParams.setCanStartClass(Integer.parseInt(strRemove));
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
        } else if (C33960f.m137137m(resource.getExtInfo())) {
            YunPanAnalysis yunPanAnalysis2 = new YunPanAnalysis();
            yunPanAnalysis2.setBookFrom(resource.getSourceFrom());
            yunPanAnalysis2.setExt(resource.getExtInfo());
            cloudParams.setAnalysisObject(yunPanAnalysis2);
        }
        ((ICloudDiskService) C3731a.m9676j().m9692p(ICloudDiskService.class)).mo39769n(context, cloudParams);
    }

    /* renamed from: y */
    public static Book m83852y(YunPan yunPan) {
        Book book = new Book();
        book.setTitle(yunPan.getName());
        book.setSsid(C33960f.m137137m(yunPan.getResid()) ? yunPan.getResid() : yunPan.getObjectId());
        book.setCover("");
        book.setBook_source(14);
        book.setExtras(C0133a.m642g(yunPan));
        book.setBookType(1);
        book.pdzUrl = "";
        book.bookProtocol = "";
        return book;
    }

    /* renamed from: g */
    public final String m83855g(Map<String, String> analysisMap, String url) {
        if (analysisMap == null || analysisMap.isEmpty()) {
            return url;
        }
        StringBuilder sb2 = new StringBuilder();
        int i11 = 0;
        if (url.contains("?")) {
            int iIndexOf = url.indexOf("?");
            String strSubstring = url.substring(0, iIndexOf);
            String strSubstring2 = url.substring(iIndexOf + 1);
            sb2.append(strSubstring);
            for (String str : analysisMap.keySet()) {
                if (i11 == 0) {
                    sb2.append("?" + str + "=" + analysisMap.get(str));
                } else {
                    sb2.append("&" + str + "=" + analysisMap.get(str));
                }
                i11++;
            }
            sb2.append("&" + strSubstring2);
        } else if (url.contains(C23296s.f85914c)) {
            int iIndexOf2 = url.indexOf("#");
            String strSubstring3 = url.substring(0, iIndexOf2);
            String strSubstring4 = url.substring(iIndexOf2);
            sb2.append(strSubstring3);
            for (String str2 : analysisMap.keySet()) {
                if (i11 == 0) {
                    sb2.append("?" + str2 + "=" + analysisMap.get(str2));
                } else {
                    sb2.append("&" + str2 + "=" + analysisMap.get(str2));
                }
                i11++;
            }
            sb2.append(strSubstring4);
        } else {
            sb2.append(url);
            for (String str3 : analysisMap.keySet()) {
                if (i11 == 0) {
                    sb2.append("?" + str3 + "=" + analysisMap.get(str3));
                } else {
                    sb2.append("&" + str3 + "=" + analysisMap.get(str3));
                }
                i11++;
            }
        }
        return sb2.toString();
    }

    /* renamed from: n */
    public final void m83860n(Context context) {
        CloudDownCenterActivity.m40207g5(context, "", null);
    }

    /* renamed from: o */
    public final void m83861o(final Context context, final Resource resource, ChatCourseInfo chatCourseInfo) {
        try {
            if (!Objects.equals(resource.getCataid(), "100000002")) {
                if (!Objects.equals(resource.getCataid(), "100000027")) {
                    C6518a.m23605j(context, C8207R.string.string_resource_unsupported_resource).m23623s();
                    return;
                }
                Object objM82675A = ResourceClassBridge.m82675A(resource);
                if (objM82675A instanceof ExcellentCourse) {
                    Intent intent = new Intent(context, (Class<?>) WebAppCommonViewer.class);
                    WebViewerParams webViewerParams = new WebViewerParams();
                    webViewerParams.setReferer(resource.getReferer());
                    webViewerParams.setUrl(((ExcellentCourse) objM82675A).getUrl());
                    webViewerParams.setUseClientTool(2);
                    intent.putExtra("webViewerParams", webViewerParams);
                    if (!Activity.class.isInstance(context)) {
                        intent.addFlags(268435456);
                    }
                    context.startActivity(intent);
                    return;
                }
                return;
            }
            if (resource.getKey().contains("tea")) {
                Course courseM82691j = ResourceClassBridge.m82691j(resource);
                if (courseM82691j.isMirror != 1) {
                    C40267b.m163477b(null, null, null, null, null, null);
                } else if (C26117w.m106852d("0", courseM82691j.fid) || C26117w.m106865q(courseM82691j.fid)) {
                    C8528c.m32295b();
                } else {
                    C8528c.m32296c(courseM82691j.fid);
                }
                if (courseM82691j.isCourseSquare != 1) {
                    Intent intent2 = new Intent(context, (Class<?>) TeacherCourseActivity.class);
                    C12265d.m47318b().m47322e("course", courseM82691j);
                    intent2.putExtra("chatCourseInfo", chatCourseInfo);
                    if (!Activity.class.isInstance(context)) {
                        intent2.addFlags(268435456);
                    }
                    context.startActivity(intent2);
                    return;
                }
                Intent intent3 = new Intent(context, (Class<?>) WebAppCommonViewer.class);
                WebViewerParams webViewerParams2 = new WebViewerParams();
                webViewerParams2.setUrl(courseM82691j.courseSquareUrl);
                webViewerParams2.setTitle(courseM82691j.name);
                webViewerParams2.setToolbarType(2);
                intent3.putExtra("webViewerParams", webViewerParams2);
                if (!Activity.class.isInstance(context)) {
                    intent3.addFlags(268435456);
                }
                context.startActivity(intent3);
                return;
            }
            Clazz clazzM82690i = ResourceClassBridge.m82690i(resource);
            Course course = clazzM82690i.course;
            if (course.isMirror != 1) {
                C40267b.m163477b(null, null, null, null, null, null);
            } else if (C26117w.m106852d("0", course.fid) || C26117w.m106865q(course.fid)) {
                C8528c.m32295b();
            } else {
                C8528c.m32296c(course.fid);
            }
            if (course.isCourseSquare != 1) {
                Intent intent4 = new Intent(context, (Class<?>) StudentCourseActivity.class);
                intent4.putExtra("clazz", (Parcelable) clazzM82690i);
                intent4.putExtra("knowledgeId", clazzM82690i.knowledgeId);
                intent4.putExtra("from", clazzM82690i.comeFrom);
                if (!Activity.class.isInstance(context)) {
                    intent4.addFlags(268435456);
                }
                context.startActivity(intent4);
                return;
            }
            Intent intent5 = new Intent(context, (Class<?>) WebAppCommonViewer.class);
            WebViewerParams webViewerParams3 = new WebViewerParams();
            webViewerParams3.setUrl(course.courseSquareUrl);
            webViewerParams3.setTitle(course.name);
            webViewerParams3.setToolbarType(2);
            intent5.putExtra("webViewerParams", webViewerParams3);
            if (!Activity.class.isInstance(context)) {
                intent5.addFlags(268435456);
            }
            context.startActivity(intent5);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    /* renamed from: p */
    public final void m83862p(Context context, ResCourseTask task) {
        C33968n.m137221b(new d(task, context));
    }

    /* renamed from: r */
    public final void m83864r(Context context, int roleType) {
        Bundle bundle = new Bundle();
        bundle.putInt(CourseScheduleFragment.f41319l1, roleType);
        C8107h.m31046a(context, CourseScheduleFragment.class, bundle);
    }

    /* renamed from: w */
    public void m83867w(int enterMarkType) {
        this.f78099a = enterMarkType;
    }

    /* renamed from: x */
    public void m83868x(ChildFragment.InterfaceC6755a onStartFragmentInChildListener) {
        this.f78100b = onStartFragmentInChildListener;
    }

    /* renamed from: s */
    public static void m83850s(Context context, Resource resource, BookWeb bookWeb) {
        try {
            Book bookM83847f = m83847f(resource, bookWeb);
            if (C33960f.m137137m(bookM83847f.bookProtocol) && C26117w.m106871w(bookM83847f.bookProtocol)) {
                bookM83847f.bookProtocol = AbstractC22902b.m91927G(bookM83847f.bookProtocol);
                File file = new File(C39258a.m159704f(context).getDirectory(), bookM83847f.ssid + Book.exts[bookM83847f.bookType]);
                File fileM134739t = C33161u.m134739t(context, bookM83847f);
                if (file.exists()) {
                    m83849m(context, bookM83847f, file);
                    return;
                } else if (fileM134739t.exists()) {
                    m83849m(context, bookM83847f, fileM134739t);
                    return;
                } else {
                    BookResourceDownloadActivity.m82184g5(context, bookM83847f);
                    return;
                }
            }
            String referenceUrl = bookWeb.getReferenceUrl();
            if (!C33960f.m137127c(referenceUrl)) {
                C22674c.m90872c(context, null, referenceUrl);
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    /* renamed from: d */
    public void m83853d(Context context, Resource resource) {
        if (Objects.equals(resource.getCataid(), "100000002")) {
            Resource resource2 = new Resource();
            resource2.setCataid(resource.getCataid());
            resource2.setKey(resource.getKey());
            resource2.setContent(resource.getContent());
            resource2.setExtInfo(resource.getExtInfo());
            resource2.setTopsign(0);
            if (resource2.getContents() instanceof Course) {
                Course course = (Course) resource2.getContents();
                course.clazzList = null;
                resource2.setContent(C0133a.m642g(course));
            }
            C20740h.m82046l().m82057k(context, resource2);
        }
    }

    /* renamed from: e */
    public final boolean m83854e(String s12, String s22) {
        if (!C33960f.m137129e(s12) && !C33960f.m137129e(s22)) {
            return s12.startsWith(s22);
        }
        return false;
    }

    /* renamed from: h */
    public final void m83856h(final Context context) {
        C21586v.m85230F().m85271Z(context.getApplicationContext(), null);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00bf A[Catch: all -> 0x007c, TRY_LEAVE, TryCatch #1 {all -> 0x007c, blocks: (B:32:0x0075, B:38:0x0082, B:40:0x008f, B:42:0x0097, B:44:0x00a1, B:46:0x00a9, B:48:0x00b3, B:50:0x00bb, B:52:0x00bf), top: B:57:0x0067 }] */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m83857i(final Context context, final LifecycleOwner owner, final Resource resource) {
        Throwable th2;
        int i11;
        int loginId;
        try {
            if (!C33960f.m137129e(resource.getCataid()) && !C33960f.m137129e(resource.getKey())) {
                int needLogin = 0;
                try {
                } catch (Throwable th3) {
                    th2 = th3;
                    th2.printStackTrace();
                    return;
                }
                try {
                    if (C21232n.m83839h(resource.getCataid())) {
                        Object objM82675A = ResourceClassBridge.m82675A(resource);
                        if (objM82675A instanceof AppInfo) {
                            needLogin = ((AppInfo) objM82675A).getNeedLogin();
                            loginId = ((AppInfo) objM82675A).getLoginId();
                        } else {
                            loginId = 0;
                        }
                    } else {
                        ResControl resControlM155399h = C37772i.m155397i(context).m155399h(resource.getCataid());
                        if (resControlM155399h != null) {
                            needLogin = resControlM155399h.getNeedLogin();
                            loginId = resControlM155399h.getLoginId();
                        } else {
                            if (!C21586v.m85230F().m85293w(context)) {
                                m83856h(context);
                                return;
                            }
                            i11 = 0;
                            if (needLogin != 1) {
                                if (owner != null) {
                                    AccountManager.m97946E().m98008Y0(owner, new a(i11, owner, context, resource));
                                    return;
                                } else {
                                    if (AccountManager.m97946E().m98012c0()) {
                                        AccountManager.m97946E().m97988O0();
                                        return;
                                    }
                                    if (!AccountManager.m97946E().m98009Z(i11)) {
                                        AccountManager.m97946E().m98029q(i11);
                                        return;
                                    } else if (!AccountManager.m97946E().m98014e0(i11)) {
                                        AccountManager.m97946E().m98036t0(i11);
                                        return;
                                    } else {
                                        m83865t(context, resource);
                                        return;
                                    }
                                }
                            }
                            m83865t(context, resource);
                            return;
                        }
                    }
                    if (needLogin != 1) {
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    th2.printStackTrace();
                    return;
                }
                i11 = loginId;
            }
        } catch (Throwable th5) {
            th = th5;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00aa A[Catch: all -> 0x0066, TRY_LEAVE, TryCatch #1 {all -> 0x0066, blocks: (B:27:0x005f, B:33:0x006c, B:35:0x007a, B:37:0x0082, B:39:0x008c, B:41:0x0094, B:43:0x009e, B:45:0x00a6, B:47:0x00aa), top: B:52:0x0050 }] */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m83863q(final Context context, final LifecycleOwner owner, final Resource resource, ChatCourseInfo chatCourseInfo) {
        Throwable th2;
        int i11;
        int loginId;
        try {
            int needLogin = 0;
            try {
            } catch (Throwable th3) {
                th2 = th3;
                th2.printStackTrace();
                return;
            }
            try {
                if (C21232n.m83839h(resource.getCataid())) {
                    Object objM82675A = ResourceClassBridge.m82675A(resource);
                    if (objM82675A instanceof AppInfo) {
                        needLogin = ((AppInfo) objM82675A).getNeedLogin();
                        loginId = ((AppInfo) objM82675A).getLoginId();
                    } else {
                        loginId = 0;
                    }
                } else {
                    ResControl resControlM155399h = C37772i.m155397i(context).m155399h(resource.getCataid());
                    if (resControlM155399h != null) {
                        needLogin = resControlM155399h.getNeedLogin();
                        loginId = resControlM155399h.getLoginId();
                    } else {
                        if (!C21586v.m85230F().m85293w(context)) {
                            m83856h(context);
                            return;
                        }
                        i11 = 0;
                        if (needLogin != 1) {
                            if (owner != null) {
                                AccountManager.m97946E().m98008Y0(owner, new c(i11, owner, context, resource, chatCourseInfo));
                                return;
                            } else {
                                if (AccountManager.m97946E().m98012c0()) {
                                    AccountManager.m97946E().m97988O0();
                                    return;
                                }
                                if (!AccountManager.m97946E().m98009Z(i11)) {
                                    AccountManager.m97946E().m98029q(i11);
                                    return;
                                } else if (!AccountManager.m97946E().m98014e0(i11)) {
                                    AccountManager.m97946E().m98036t0(i11);
                                    return;
                                } else {
                                    m83861o(context, resource, chatCourseInfo);
                                    return;
                                }
                            }
                        }
                        m83861o(context, resource, chatCourseInfo);
                        return;
                    }
                }
                if (needLogin != 1) {
                }
            } catch (Throwable th4) {
                th = th4;
                th2 = th;
                th2.printStackTrace();
                return;
            }
            i11 = loginId;
        } catch (Throwable th5) {
            th = th5;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: t */
    public final void m83865t(Context context, Resource resource) {
        LiveParams liveParams;
        String liveTitle;
        Intent intent;
        Intent intent2;
        try {
            if (C21232n.m83839h(resource.getCataid())) {
                Object objM82675A = ResourceClassBridge.m82675A(resource);
                if (objM82675A instanceof AppInfo) {
                    try {
                        m83859k(context, (AppInfo) objM82675A, resource.getReferer(), resource.getAnalysisMap(), resource);
                        return;
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } else {
                    return;
                }
            } else {
                try {
                    if (C21232n.m83832a(resource.getCataid())) {
                        Object objM82675A2 = ResourceClassBridge.m82675A(resource);
                        if (objM82675A2 instanceof RssChannelInfo) {
                            m83866u(context, (RssChannelInfo) objM82675A2, resource);
                            return;
                        }
                        return;
                    }
                    HubFragment hubFragmentMo4108a1 = null;
                    Book bookM83852y = null;
                    str = null;
                    String str = null;
                    if (Objects.equals(resource.getCataid(), "100000004")) {
                        Object contents = resource.getContents();
                        if (contents instanceof BookWeb) {
                            bookM83852y = m83847f(resource, (BookWeb) C0133a.m637b(resource.getContent(), BookWeb.class));
                        } else if (contents instanceof YunPan) {
                            bookM83852y = m83852y((YunPan) contents);
                        }
                        m83848l(context, bookM83852y, resource);
                        return;
                    }
                    if (Objects.equals(resource.getCataid(), C21232n.f78071J)) {
                        if (this.f78100b != null) {
                            this.f78100b.mo24543i7(SharedDataFragment.m32169v9(true));
                            return;
                        }
                        return;
                    }
                    if (Objects.equals(resource.getCataid(), "100000014")) {
                        if (this.f78100b != null) {
                            FolderInfo folderInfoM82702u = ResourceClassBridge.m82702u(resource);
                            this.f78100b.mo24543i7(ResourceCommend4FolderFragment.m84787O9(folderInfoM82702u.getFolderName(), folderInfoM82702u.getPid()));
                            return;
                        }
                        return;
                    }
                    if (!Objects.equals(resource.getCataid(), "100000013") && !Objects.equals(resource.getCataid(), "100000024")) {
                        if (Objects.equals(resource.getCataid(), "100000016")) {
                            Intent intent3 = new Intent(context, (Class<?>) SsvideoPlayerActivity.class);
                            Bundle bundle = new Bundle();
                            bundle.putInt("videoType", 1);
                            bundle.putBoolean("canTraceAfter", true);
                            bundle.putInt("moduleId", 6);
                            bundle.putString("from", "webapp");
                            bundle.putString("videoListString", resource.getContent());
                            intent3.putExtras(bundle);
                            context.startActivity(intent3);
                            return;
                        }
                        if (Objects.equals(resource.getCataid(), "100000015")) {
                            Object objM82696o = ResourceClassBridge.m82696o(resource);
                            if (objM82696o instanceof ResWeb) {
                                ResWeb resWeb = (ResWeb) objM82696o;
                                int toolbarType = resWeb.getToolbarType();
                                if (toolbarType == 2) {
                                    intent2 = new Intent(context, (Class<?>) WebAppCommonViewer.class);
                                } else {
                                    intent2 = new Intent(context, (Class<?>) WebAppViewerActivity.class);
                                }
                                String resUrl = resWeb.getResUrl();
                                String strM83842c = C21233o.m83842c(resWeb);
                                if (strM83842c != null) {
                                    resUrl = strM83842c;
                                }
                                WebViewerParams webViewerParams = new WebViewerParams();
                                webViewerParams.setReferer(resource.getReferer());
                                webViewerParams.setUseClientTool(toolbarType);
                                webViewerParams.setToolbarType(toolbarType);
                                webViewerParams.setUrl(m83855g(resource.getAnalysisMap(), resUrl));
                                webViewerParams.setTitle(resWeb.getResTitle());
                                webViewerParams.setShowCloseBtnOnForwardPage(1);
                                intent2.putExtra("webViewerParams", webViewerParams);
                                if (!Activity.class.isInstance(context)) {
                                    intent2.addFlags(268435456);
                                }
                                context.startActivity(intent2);
                                return;
                            }
                            return;
                        }
                        if (Objects.equals(resource.getCataid(), "100000018")) {
                            Object contents2 = resource.getContents();
                            if (contents2 instanceof Region) {
                                Region region = (Region) contents2;
                                int toolbarType2 = region.getToolbarType();
                                if (toolbarType2 == 2) {
                                    intent = new Intent(context, (Class<?>) WebAppCommonViewer.class);
                                } else {
                                    intent = new Intent(context, (Class<?>) WebAppViewerActivity.class);
                                }
                                WebViewerParams webViewerParams2 = new WebViewerParams();
                                webViewerParams2.setReferer(resource.getReferer());
                                webViewerParams2.setUseClientTool(toolbarType2);
                                webViewerParams2.setUrl(region.getAppUrl());
                                webViewerParams2.setTitle(region.getName());
                                webViewerParams2.setShowCloseBtnOnForwardPage(1);
                                intent.putExtra("webViewerParams", webViewerParams2);
                                if (!Activity.class.isInstance(context)) {
                                    intent.addFlags(268435456);
                                }
                                context.startActivity(intent);
                                return;
                            }
                            return;
                        }
                        if (!Objects.equals(resource.getCataid(), "100000019") && !Objects.equals(resource.getCataid(), "100000036")) {
                            int i11 = 0;
                            if (Objects.equals(resource.getCataid(), "100000020")) {
                                ResTopic resTopic = (ResTopic) ResourceClassBridge.m82675A(resource);
                                if (!C33960f.m137127c(resTopic.getId())) {
                                    i11 = Integer.parseInt(resTopic.getId());
                                }
                                Intent intentM59468zc = TopicBodyFragment.m59468zc(context, resTopic.getCircleId(), resTopic.getBbsid(), resTopic.getCircleName(), i11, resTopic.getUuid());
                                if (!Activity.class.isInstance(context)) {
                                    intentM59468zc.addFlags(268435456);
                                }
                                context.startActivity(intentM59468zc);
                                return;
                            }
                            if (Objects.equals(resource.getCataid(), "100000021")) {
                                if (resource.getAnalysisMap() != null && !resource.getAnalysisMap().isEmpty()) {
                                    str = resource.getAnalysisMap().get("_from_");
                                }
                                ResNote resNote = (ResNote) ResourceClassBridge.m82675A(resource);
                                Intent intent4 = new Intent(context, (Class<?>) ShowNoteActivity.class);
                                intent4.putExtra("uId", resNote.getCreaterId());
                                intent4.putExtra("noteId", resNote.getCid());
                                intent4.putExtra(NewCommonHtmlEditorFragment.f25548R1, resNote.isCooperateNote());
                                int i12 = this.f78099a;
                                if (i12 != -1) {
                                    intent4.putExtra("enterMarkType", i12);
                                    intent4.putExtra("isShowRecommend", true);
                                }
                                if (C33960f.m137137m(str)) {
                                    intent4.putExtra("analysisExt", str);
                                }
                                if (!Activity.class.isInstance(context)) {
                                    intent4.addFlags(268435456);
                                }
                                context.startActivity(intent4);
                                return;
                            }
                            if (Objects.equals(resource.getCataid(), "100000026")) {
                                ResMicroCourse resMicroCourse = (ResMicroCourse) resource.getContents();
                                if (resMicroCourse != null) {
                                    Intent intent5 = new Intent(context, (Class<?>) WebAppViewerActivity.class);
                                    WebViewerParams webViewerParams3 = new WebViewerParams();
                                    webViewerParams3.setReferer(resource.getReferer());
                                    webViewerParams3.setUseClientTool(2);
                                    webViewerParams3.setUrl(resMicroCourse.getUrl());
                                    webViewerParams3.setTitle(resMicroCourse.getTitle());
                                    webViewerParams3.setShowCloseBtnOnForwardPage(1);
                                    intent5.putExtra("webViewerParams", webViewerParams3);
                                    if (!Activity.class.isInstance(context)) {
                                        intent5.addFlags(268435456);
                                    }
                                    context.startActivity(intent5);
                                    return;
                                }
                                return;
                            }
                            if (Objects.equals(resource.getCataid(), "100000023")) {
                                Object objM82675A3 = ResourceClassBridge.m82675A(resource);
                                if (objM82675A3 != null) {
                                    NoteBook noteBook = (NoteBook) objM82675A3;
                                    if (noteBook.getCategory() == 5) {
                                        Intent intent6 = new Intent(context, (Class<?>) NoteHeJiInfoActivity.class);
                                        intent6.putExtra("noteBook", noteBook);
                                        context.startActivity(intent6);
                                        return;
                                    } else {
                                        Intent intent7 = new Intent(context, (Class<?>) ShareNoteListActivity.class);
                                        intent7.putExtra("noteBookCid", noteBook.getCid());
                                        intent7.putExtra("noteBookName", noteBook.getName());
                                        if (!Activity.class.isInstance(context)) {
                                            intent7.addFlags(268435456);
                                        }
                                        context.startActivity(intent7);
                                        return;
                                    }
                                }
                                return;
                            }
                            if (Objects.equals(resource.getCataid(), "100000002")) {
                                if (resource.getKey().contains("tea")) {
                                    Course courseM82691j = ResourceClassBridge.m82691j(resource);
                                    if (courseM82691j.isMirror == 1) {
                                        if (!C26117w.m106852d("0", courseM82691j.fid) && !C26117w.m106865q(courseM82691j.fid)) {
                                            C8528c.m32296c(courseM82691j.fid);
                                        } else {
                                            C8528c.m32295b();
                                        }
                                    } else {
                                        C40267b.m163477b(null, null, null, null, null, null);
                                    }
                                    if (courseM82691j.isCourseSquare == 1) {
                                        Intent intent8 = new Intent(context, (Class<?>) WebAppCommonViewer.class);
                                        WebViewerParams webViewerParams4 = new WebViewerParams();
                                        webViewerParams4.setUrl(courseM82691j.courseSquareUrl);
                                        webViewerParams4.setTitle(courseM82691j.name);
                                        webViewerParams4.setToolbarType(2);
                                        intent8.putExtra("webViewerParams", webViewerParams4);
                                        if (!Activity.class.isInstance(context)) {
                                            intent8.addFlags(268435456);
                                        }
                                        context.startActivity(intent8);
                                        return;
                                    }
                                    Intent intent9 = new Intent(context, (Class<?>) TeacherCourseActivity.class);
                                    C12265d.m47318b().m47322e("course", courseM82691j);
                                    if (!Activity.class.isInstance(context)) {
                                        intent9.addFlags(268435456);
                                    }
                                    context.startActivity(intent9);
                                    return;
                                }
                                Clazz clazzM82690i = ResourceClassBridge.m82690i(resource);
                                Course course = clazzM82690i.course;
                                if (course.isMirror == 1) {
                                    if (!C26117w.m106852d("0", course.fid) && !C26117w.m106865q(course.fid)) {
                                        C8528c.m32296c(course.fid);
                                    } else {
                                        C8528c.m32295b();
                                    }
                                } else {
                                    C40267b.m163477b(null, null, null, null, null, null);
                                }
                                if (course.isCourseSquare == 1) {
                                    Intent intent10 = new Intent(context, (Class<?>) WebAppCommonViewer.class);
                                    WebViewerParams webViewerParams5 = new WebViewerParams();
                                    webViewerParams5.setUrl(course.courseSquareUrl);
                                    webViewerParams5.setTitle(course.name);
                                    webViewerParams5.setToolbarType(2);
                                    intent10.putExtra("webViewerParams", webViewerParams5);
                                    if (!Activity.class.isInstance(context)) {
                                        intent10.addFlags(268435456);
                                    }
                                    context.startActivity(intent10);
                                    return;
                                }
                                Intent intent11 = new Intent(context, (Class<?>) StudentCourseActivity.class);
                                intent11.putExtra("clazz", (Parcelable) clazzM82690i);
                                intent11.putExtra("knowledgeId", clazzM82690i.knowledgeId);
                                intent11.putExtra("from", clazzM82690i.comeFrom);
                                if (!Activity.class.isInstance(context)) {
                                    intent11.addFlags(268435456);
                                }
                                context.startActivity(intent11);
                                return;
                            }
                            if (Objects.equals(resource.getCataid(), "100000032")) {
                                Course course2 = ResourceClassBridge.m82677C(resource).course;
                                if (course2.isMirror == 1) {
                                    C8528c.m32295b();
                                } else {
                                    C40267b.m163477b(null, null, null, null, null, null);
                                }
                                Intent intent12 = new Intent(context, (Class<?>) TeacherCourseActivity.class);
                                C12265d.m47318b().m47322e("course", course2);
                                if (!Activity.class.isInstance(context)) {
                                    intent12.addFlags(268435456);
                                }
                                context.startActivity(intent12);
                                return;
                            }
                            if (Objects.equals(resource.getCataid(), "100000033")) {
                                Object objM82675A4 = ResourceClassBridge.m82675A(resource);
                                if (objM82675A4 instanceof ResCourseTask) {
                                    m83862p(context, (ResCourseTask) objM82675A4);
                                    return;
                                }
                                return;
                            }
                            if (Objects.equals(resource.getCataid(), "100000027")) {
                                Object objM82675A5 = ResourceClassBridge.m82675A(resource);
                                if (objM82675A5 instanceof ExcellentCourse) {
                                    Intent intent13 = new Intent(context, (Class<?>) WebAppCommonViewer.class);
                                    WebViewerParams webViewerParams6 = new WebViewerParams();
                                    webViewerParams6.setReferer(resource.getReferer());
                                    webViewerParams6.setUrl(((ExcellentCourse) objM82675A5).getUrl());
                                    webViewerParams6.setUseClientTool(2);
                                    intent13.putExtra("webViewerParams", webViewerParams6);
                                    if (!Activity.class.isInstance(context)) {
                                        intent13.addFlags(268435456);
                                    }
                                    context.startActivity(intent13);
                                    return;
                                }
                                return;
                            }
                            if (Objects.equals(resource.getCataid(), "100000022")) {
                                Object objM82675A6 = ResourceClassBridge.m82675A(resource);
                                if ((objM82675A6 instanceof ResLive) && (liveParams = (LiveParams) C0133a.m637b(C0133a.m642g((ResLive) objM82675A6), LiveParams.class)) != null) {
                                    if (liveParams.getIsYunShi() == 1) {
                                        C21727k1.m86033i(context, liveParams, liveParams.getLiveTitle());
                                        return;
                                    }
                                    if (liveParams.getLivestatus() != 0 && liveParams.getModeType() == 1) {
                                        if (C26117w.m106852d(liveParams.getPuid() + "", AccountManager.m97946E().m97969F().getPuid())) {
                                            CustomerDialog customerDialog = new CustomerDialog(C8104e.m30969l().m30980n());
                                            customerDialog.m24879v("你正在其他设备开启直播");
                                            customerDialog.m24869N(context.getString(C8207R.string.comment_ok), new b());
                                            customerDialog.show();
                                            return;
                                        }
                                    }
                                    String strM642g = C0133a.m642g(liveParams);
                                    if (C33960f.m137127c(liveParams.getLiveTitle())) {
                                        liveTitle = liveParams.getViewerName();
                                    } else {
                                        liveTitle = liveParams.getLiveTitle();
                                    }
                                    C16651j3.m64722p(context, strM642g, liveTitle);
                                    return;
                                }
                                return;
                            }
                            if (Objects.equals(resource.getCataid(), "100000028")) {
                                ResNotice resNotice = (ResNotice) resource.getContents();
                                Intent intent14 = new Intent(context, (Class<?>) NoticeBodyActivity.class);
                                Bundle bundle2 = new Bundle();
                                bundle2.putString("noticetitle", resNotice.getTitle());
                                bundle2.putInt(C33668q.f128738h, resNotice.getId());
                                bundle2.putString("idCode", resNotice.getIdCode());
                                intent14.putExtras(bundle2);
                                if (!Activity.class.isInstance(context)) {
                                    intent14.addFlags(268435456);
                                }
                                context.startActivity(intent14);
                                return;
                            }
                            if (Objects.equals(resource.getCataid(), "100000031")) {
                                InviteCode inviteCode = (InviteCode) resource.getContents();
                                if (context instanceof InterfaceC2923f) {
                                    hubFragmentMo4108a1 = ((InterfaceC2923f) context).mo4108a1();
                                }
                                if (hubFragmentMo4108a1 != null) {
                                    if (inviteCode != null && !"000000".equals(inviteCode.getDwcode())) {
                                        hubFragmentMo4108a1.m22179j9(HomeMicroAppFragment.m88595u9(inviteCode, false));
                                        return;
                                    }
                                    return;
                                }
                                if (inviteCode != null && !"000000".equals(inviteCode.getDwcode())) {
                                    HomeMicroAppActivity.m88584T4(context, inviteCode, false);
                                    return;
                                }
                                return;
                            }
                            if (Objects.equals(resource.getCataid(), "100000034")) {
                                ResXyCourse resXyCourse = (ResXyCourse) resource.getContents();
                                WebLink webLink = new WebLink();
                                webLink.setUrl(resXyCourse.getResUrl());
                                webLink.setToolbarType(resXyCourse.getToolbarType());
                                C32300a.m131644a().m131646b().mo4595a(context, webLink);
                                return;
                            }
                            if (Objects.equals(resource.getCataid(), "100000035")) {
                                ResActive resActive = (ResActive) resource.getContents();
                                WebLink webLink2 = new WebLink();
                                webLink2.setUrl(resActive.getResUrl());
                                webLink2.setToolbarType(resActive.getToolbarType());
                                C32300a.m131644a().m131646b().mo4595a(context, webLink2);
                                return;
                            }
                            C6518a.m23605j(context, C8207R.string.string_resource_unsupported_resource).m23623s();
                            return;
                        }
                        Object objM82675A7 = ResourceClassBridge.m82675A(resource);
                        if (objM82675A7 instanceof YunPan) {
                            m83851v(context, (YunPan) objM82675A7, resource);
                            return;
                        }
                        return;
                    }
                    Object objM82675A8 = ResourceClassBridge.m82675A(resource);
                    if (objM82675A8 != null) {
                        Group group = (Group) C40262a.m163448a(C40262a.m163454g(objM82675A8), Group.class);
                        if (group.getIsFolder() == 1) {
                            C14125v.m54298m(context, group);
                            return;
                        } else {
                            C14125v.m54295j(context, group);
                            return;
                        }
                    }
                    return;
                } catch (Throwable th3) {
                    th = th3;
                }
            }
        } catch (Throwable th4) {
            th = th4;
        }
        th.printStackTrace();
    }

    /* renamed from: u */
    public final void m83866u(Context context, RssChannelInfo rssChannelInfo, Resource resource) {
        String appurl;
        if (resource.getCataid().equals("100000005")) {
            WebViewerParams webViewerParams = new WebViewerParams();
            webViewerParams.setReferer(resource.getReferer());
            webViewerParams.setTitle(rssChannelInfo.getChannel());
            if (C33960f.m137129e(rssChannelInfo.getAppurl())) {
                appurl = String.format("https://learn.chaoxing.com/webapp/scribe/index?skey=%s&stype=np", rssChannelInfo.getUuid());
            } else {
                appurl = rssChannelInfo.getAppurl();
            }
            webViewerParams.setUrl(appurl);
            webViewerParams.setUseClientTool(2);
            Intent intent = new Intent(context, (Class<?>) WebAppCommonViewer.class);
            intent.putExtra("webViewerParams", webViewerParams);
            if (!Activity.class.isInstance(context)) {
                intent.addFlags(268435456);
            }
            context.startActivity(intent);
            return;
        }
        if (resource.getCataid().equals("100000008")) {
            WebViewerParams webViewerParams2 = new WebViewerParams();
            webViewerParams2.setReferer(webViewerParams2.getReferer());
            webViewerParams2.setTitle(rssChannelInfo.getChannel());
            webViewerParams2.setUrl(String.format("https://learn.chaoxing.com/webapp/scribe/index?skey=%s&stype=rss", rssChannelInfo.getUuid()));
            webViewerParams2.setUseClientTool(2);
            Intent intent2 = new Intent(context, (Class<?>) WebAppCommonViewer.class);
            intent2.putExtra("webViewerParams", webViewerParams2);
            if (!Activity.class.isInstance(context)) {
                intent2.addFlags(268435456);
            }
            context.startActivity(intent2);
            return;
        }
        if (resource.getCataid().equals("100000011")) {
            VideoSeriesInfo videoSeriesInfo = new VideoSeriesInfo();
            videoSeriesInfo.setSerid(rssChannelInfo.getUuid());
            videoSeriesInfo.setTitle(rssChannelInfo.getChannel());
            Intent intent3 = new Intent(context, (Class<?>) SsvideoPlayerActivity.class);
            Bundle bundle = new Bundle();
            bundle.putSerializable("SeriesInfo", videoSeriesInfo);
            bundle.putInt("videoType", 1);
            bundle.putString("from", "subscription");
            bundle.putInt("resourceType", 3);
            bundle.putInt("moduleId", 3);
            intent3.putExtras(bundle);
            if (!Activity.class.isInstance(context)) {
                intent3.addFlags(268435456);
            }
            context.startActivity(intent3);
            return;
        }
        if (resource.getCataid().equals("100000012")) {
            AudioChannelInfo audioChannelInfo = new AudioChannelInfo();
            audioChannelInfo.setDxid(rssChannelInfo.getUuid());
            audioChannelInfo.setName(rssChannelInfo.getChannel());
            Intent intent4 = new Intent(context, (Class<?>) AudioPlayerActivity3.class);
            intent4.putExtra("audioInfo", audioChannelInfo);
            if (!Activity.class.isInstance(context)) {
                intent4.addFlags(268435456);
            }
            context.startActivity(intent4);
            return;
        }
        C6518a.m23605j(context, C8207R.string.string_resource_unsupported_resource).m23623s();
    }
}
