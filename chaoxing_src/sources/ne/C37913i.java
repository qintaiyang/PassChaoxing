package ne;

import ae.C0133a;
import ai.C0148a;
import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.MutableContextWrapper;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.alibaba.android.arouter.launcher.C3731a;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.C6759c;
import com.chaoxing.core.FragmentContainerActivity;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.fanya.aphone.C6932e;
import com.chaoxing.fanya.aphone.p212ui.chapter.detail.p213ui.ChapterDetailActivity;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.libhtmleditor.p215ui.NewCommonHtmlEditorFragment;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.C16351k;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.bean.AttCourseDiscuss;
import com.chaoxing.mobile.attachment.bean.AttCourseInfo;
import com.chaoxing.mobile.attachment.bean.AttCourseVideo;
import com.chaoxing.mobile.attachment.bean.AttGroup;
import com.chaoxing.mobile.attachment.bean.AttOnlineFileBean;
import com.chaoxing.mobile.attachment.bean.ForwardCourse;
import com.chaoxing.mobile.attachment.bean.ForwardSetting;
import com.chaoxing.mobile.attachment.bean.GroupDiscussParm;
import com.chaoxing.mobile.attachment.model.AppDownLoadObj;
import com.chaoxing.mobile.attachment.model.AttBook;
import com.chaoxing.mobile.attachment.model.AttBuildSubjectFolder;
import com.chaoxing.mobile.attachment.model.AttChatCourse;
import com.chaoxing.mobile.attachment.model.AttChatGroup;
import com.chaoxing.mobile.attachment.model.AttClassQRCodeInfo;
import com.chaoxing.mobile.attachment.model.AttCourse;
import com.chaoxing.mobile.attachment.model.AttCourseCeyan;
import com.chaoxing.mobile.attachment.model.AttCourseCloneInfo;
import com.chaoxing.mobile.attachment.model.AttDataFolder;
import com.chaoxing.mobile.attachment.model.AttGroupInfo;
import com.chaoxing.mobile.attachment.model.AttMeeting;
import com.chaoxing.mobile.attachment.model.AttNote;
import com.chaoxing.mobile.attachment.model.AttNoteBook;
import com.chaoxing.mobile.attachment.model.AttNotice;
import com.chaoxing.mobile.attachment.model.AttNoticeFolder;
import com.chaoxing.mobile.attachment.model.AttRedPacket;
import com.chaoxing.mobile.attachment.model.AttRemind;
import com.chaoxing.mobile.attachment.model.AttResource;
import com.chaoxing.mobile.attachment.model.AttScheduleInfo;
import com.chaoxing.mobile.attachment.model.AttStudyRoom;
import com.chaoxing.mobile.attachment.model.AttSubject;
import com.chaoxing.mobile.attachment.model.AttTopic;
import com.chaoxing.mobile.attachment.model.AttTopicFolder;
import com.chaoxing.mobile.attachment.model.AttVideo;
import com.chaoxing.mobile.attachment.model.AttVoice;
import com.chaoxing.mobile.attachment.model.AttWebPage;
import com.chaoxing.mobile.attachment.model.AttWifiCard;
import com.chaoxing.mobile.attachment.model.MeetingNote;
import com.chaoxing.mobile.attachment.model.MicroCourse;
import com.chaoxing.mobile.attachment.model.UserForwordInfo;
import com.chaoxing.mobile.chat.ChatCourseInfo;
import com.chaoxing.mobile.chat.manager.C8717g0;
import com.chaoxing.mobile.chat.p217ui.ChattingActivity;
import com.chaoxing.mobile.chat.p217ui.CourseChatActivity;
import com.chaoxing.mobile.chat.p217ui.OnlineFileActivity;
import com.chaoxing.mobile.chat.p217ui.ShowLocationMapActivity;
import com.chaoxing.mobile.chat.util.C10014f0;
import com.chaoxing.mobile.clouddisk.C10355f0;
import com.chaoxing.mobile.clouddisk.CloudObject;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.bean.CloudParams;
import com.chaoxing.mobile.clouddisk.p219ui.CloudFragment;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.fanya.C12273g;
import com.chaoxing.mobile.fanya.C12274h;
import com.chaoxing.mobile.fanya.p229ui.CourseCloneMiddleActivity;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.group.C14177i;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.TopicFolder;
import com.chaoxing.mobile.group.TopicImage;
import com.chaoxing.mobile.group.branch.C14125v;
import com.chaoxing.mobile.group.p230ui.ContainerFragmentActivity;
import com.chaoxing.mobile.group.p230ui.JoinGroupMiddleActivity;
import com.chaoxing.mobile.group.p230ui.TopicBodyFragment;
import com.chaoxing.mobile.group.p230ui.TopicImageViewerActivity;
import com.chaoxing.mobile.group.p230ui.TopicListInFolderActivity;
import com.chaoxing.mobile.intelligentclassroom.C16180z0;
import com.chaoxing.mobile.live.C16622e;
import com.chaoxing.mobile.live.C16651j3;
import com.chaoxing.mobile.live.C16669n1;
import com.chaoxing.mobile.live.C16689r1;
import com.chaoxing.mobile.live.LiveException;
import com.chaoxing.mobile.live.LiveParams;
import com.chaoxing.mobile.live.LiveStatus;
import com.chaoxing.mobile.meeting.C17143j;
import com.chaoxing.mobile.mobileoa.schedule.C17267s;
import com.chaoxing.mobile.note.p238ui.NoteHeJiInfoActivity;
import com.chaoxing.mobile.note.p238ui.ShareNoteListActivity;
import com.chaoxing.mobile.note.p238ui.ShowNoteActivity;
import com.chaoxing.mobile.notify.p239ui.NoticeBodyActivity;
import com.chaoxing.mobile.notify.p239ui.NoticeListActivity;
import com.chaoxing.mobile.office.utils.C20077a2;
import com.chaoxing.mobile.office.utils.C20092f1;
import com.chaoxing.mobile.player.attachment.AttachmentVideoActivity;
import com.chaoxing.mobile.resource.C21233o;
import com.chaoxing.mobile.resource.C21234p;
import com.chaoxing.mobile.resource.FolderInfo;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.ResourceActivity;
import com.chaoxing.mobile.resource.p246ui.BuildSubjectFolderActivity;
import com.chaoxing.mobile.resource.p246ui.HisSubscripeDataFragment;
import com.chaoxing.mobile.resource.p246ui.ResourceSelectorFragment;
import com.chaoxing.mobile.rklive.C21727k1;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppCommonViewer;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.record.manager.C23913a;
import com.chaoxing.router.clouddisk.services.ICloudDiskService;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.model.Account;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.chaoxing.study.screencast.ClassCastScreenManager;
import com.chaoxing.study.screencast.controllerpanel.C24774e;
import com.chaoxing.study.screencast.controllerpanel.MediaData;
import com.chaoxing.webkit.WebLink;
import com.fanzhou.common.ImageObject;
import com.fanzhou.common.PreviewConfig;
import com.fanzhou.loader.DataParser;
import com.fanzhou.loader.Result;
import com.fanzhou.p294to.TData;
import com.fanzhou.util.C26117w;
import com.liulishuo.okdownload.core.download.C28841g;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import cu.C32300a;
import de.C32518b;
import hk.C33662k;
import hk.C33668q;
import ie.C33960f;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import nf.C37949f;
import nr.C38004i;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONException;
import org.json.JSONObject;
import p047bk.C2987b;
import p1063wv.C41243d;
import p1122yh.C41638e;
import p514df.C32578u;
import p514df.C32580v;
import p624he.C33627c;
import p716kf.C35305a;
import p716kf.C35309e;
import p770mj.C37762k;
import p774n2.C37850f;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ne.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C37913i {

    /* renamed from: a */
    public C21234p f139967a = new C21234p();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ne.i$a */
    public class a implements InterfaceC40499d<Result> {

        /* renamed from: a */
        public final /* synthetic */ Context f139968a;

        /* renamed from: b */
        public final /* synthetic */ AttGroupInfo f139969b;

        public a(final Context val$context, final AttGroupInfo val$attGroup) {
            this.f139968a = val$context;
            this.f139969b = val$attGroup;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Result result) {
            Group group = (Group) result.getData();
            if (result.getStatus() == 1 && group != null && group.getStatus_join() == 1) {
                C14125v.m54295j(this.f139968a, group);
                return;
            }
            Intent intent = new Intent(this.f139968a, (Class<?>) JoinGroupMiddleActivity.class);
            Bundle bundle = new Bundle();
            bundle.putParcelable("attGroupInfo", this.f139969b);
            intent.putExtras(bundle);
            if (!Activity.class.isInstance(this.f139968a)) {
                intent.addFlags(268435456);
            }
            this.f139968a.startActivity(intent);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: ne.i$b */
    public class b implements InterfaceC40498c<Result> {

        /* renamed from: a */
        public final /* synthetic */ AttGroupInfo f139970a;

        /* renamed from: b */
        public final /* synthetic */ Context f139971b;

        public b(final AttGroupInfo val$attGroup, final Context val$context) {
            this.f139970a = val$attGroup;
            this.f139971b = val$context;
        }

        /* renamed from: a */
        public Result m156007a() {
            String strM135959g;
            NBSRunnableInstrumentation.preRunMethod(this);
            Result result = new Result();
            try {
                strM135959g = C33627c.m135959g(C21883s.m86630C4(this.f139970a.getGroupId(), this.f139970a.getBbsId(), AccountManager.m97946E().m97969F().getPuid(), 256));
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            if (C26117w.m106867s(strM135959g)) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return result;
            }
            result.setRawData(strM135959g);
            DataParser.parseObject(this.f139971b, result, Group.class);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return result;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Result doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Result resultM156007a = m156007a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return resultM156007a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ne.i$c */
    public class c implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Context f139972a;

        /* renamed from: b */
        public final /* synthetic */ Attachment f139973b;

        public c(final Context val$mContext, final Attachment val$attachment) {
            this.f139972a = val$mContext;
            this.f139973b = val$attachment;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            C37913i.m155995p(this.f139972a, this.f139973b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ne.i$j */
    public class j implements C14177i.c {

        /* renamed from: a */
        public final /* synthetic */ C14177i f139974a;

        /* renamed from: b */
        public final /* synthetic */ Context f139975b;

        /* renamed from: c */
        public final /* synthetic */ String f139976c;

        /* renamed from: d */
        public final /* synthetic */ AttCourseCeyan f139977d;

        public j(final C14177i val$getGroupEncHelper, final Context val$finalContext, final String val$url, final AttCourseCeyan val$att_course_ceyan) {
            this.f139974a = val$getGroupEncHelper;
            this.f139975b = val$finalContext;
            this.f139976c = val$url;
            this.f139977d = val$att_course_ceyan;
        }

        @Override // com.chaoxing.mobile.group.C14177i.c
        public void onError(String error) {
            C37913i.m155949J(this.f139975b, this.f139976c, this.f139977d);
            this.f139974a.m54703a();
        }

        @Override // com.chaoxing.mobile.group.C14177i.c
        public void onStart() {
            this.f139974a.m54706e(this.f139975b);
        }

        @Override // com.chaoxing.mobile.group.C14177i.c
        public void onSuccess(String enc) {
            C37913i.m155949J(this.f139975b, this.f139976c + "&examEnc=" + enc, this.f139977d);
            this.f139974a.m54703a();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ne.i$k */
    public class k implements Observer<C32518b<CloudObject>> {

        /* renamed from: a */
        public final /* synthetic */ Context f139978a;

        /* renamed from: b */
        public final /* synthetic */ CloudDiskFile1 f139979b;

        public k(final Context val$context, final CloudDiskFile1 val$file) {
            this.f139978a = val$context;
            this.f139979b = val$file;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CloudObject> apiResponse) {
            if (apiResponse == null || apiResponse.m132375f()) {
                return;
            }
            if (!apiResponse.m132376g()) {
                apiResponse.m132373d();
                return;
            }
            CloudObject cloudObject = apiResponse.f125855c;
            if (cloudObject != null) {
                C37913i.m155989l0(this.f139978a, cloudObject.getHttp(), this.f139979b);
            }
        }
    }

    /* renamed from: L */
    public static void m155951L(Context context, Attachment mAttachment) {
        String strM107913D;
        AttChatCourse att_chat_course = mAttachment.getAtt_chat_course();
        LiveStatus liveStatus = (LiveStatus) att_chat_course.getLiveStatus(LiveStatus.class);
        if (liveStatus == null) {
            return;
        }
        if (liveStatus.getLivestatus() == 0 && att_chat_course.getLiveParams(LiveParams.class) != null) {
            if (TextUtils.equals(((LiveParams) att_chat_course.getLiveParams(LiveParams.class)).getPuid() + "", AccountManager.m97946E().m97969F().getPuid()) && C23913a.m97492h0() != null && C23913a.m97492h0().m97565n0() == 1) {
                C6518a.m23606k(C8104e.m30969l().m30979m(), "有录音正在进行，请稍后再试").m23623s();
                return;
            }
        }
        HashMap description = att_chat_course.getDescription();
        if (description == null || (strM107913D = C41243d.m166798a().m107913D(description)) == null) {
            return;
        }
        String m3u8Url = null;
        if (C16689r1.m64771c()) {
            if (liveStatus.getLivestatus() == 4) {
                C16689r1.m64774f(context);
                return;
            }
            if (C16689r1.m64770b() != 1) {
                C16689r1.m64774f(context);
                return;
            }
            LiveParams liveParams = (LiveParams) att_chat_course.getLiveParams(LiveParams.class);
            if (liveParams == null) {
                return;
            }
            if (liveParams.equals(C16622e.m64612a().m64616c().getLiveParams())) {
                CustomerDialog customerDialog = new CustomerDialog(context);
                customerDialog.m24879v("此直播正在观看").m24869N(C6759c.m24571b(C8207R.string.comment_ok), new d());
                customerDialog.show();
                return;
            } else {
                try {
                    C16622e.m64612a().m64616c().m63987C(liveParams, att_chat_course.getSubTitle());
                    return;
                } catch (LiveException e11) {
                    C6335d.m22919d().mo22908e(C16669n1.f59435a, (String) null, e11);
                    return;
                }
            }
        }
        if (liveStatus.getIsDelete() == 1) {
            CustomerDialog customerDialog2 = new CustomerDialog(context);
            customerDialog2.m24879v("该直播已删除").m24869N(C6759c.m24571b(C8207R.string.comment_ok), new e());
            customerDialog2.show();
            return;
        }
        if (liveStatus.getLivestatus() != 4) {
            LiveParams liveParams2 = (LiveParams) att_chat_course.getLiveParams(LiveParams.class);
            if (liveParams2 != null && liveParams2.getLivestatus() != 0 && liveParams2.getModeType() == 1) {
                if (C26117w.m106852d(liveParams2.getPuid() + "", AccountManager.m97946E().m97969F().getPuid())) {
                    CustomerDialog customerDialog3 = new CustomerDialog(context);
                    customerDialog3.m24879v("你正在其他设备开启直播");
                    customerDialog3.m24869N(C6759c.m24571b(C8207R.string.comment_ok), new h());
                    customerDialog3.show();
                    return;
                }
            }
            if (liveStatus.getLivestatus() == 1) {
                if (C26117w.m106852d(liveParams2.getPuid() + "", AccountManager.m97946E().m97969F().getPuid())) {
                    CustomerDialog customerDialog4 = new CustomerDialog(context);
                    customerDialog4.m24879v("你正在其他设备开启直播");
                    customerDialog4.m24869N(C6759c.m24571b(C8207R.string.comment_ok), new i());
                    customerDialog4.show();
                    return;
                }
            }
            if (context instanceof ChattingActivity) {
                EventBus.getDefault().post(new C32580v(context, strM107913D, att_chat_course, liveStatus.getLivestatus()));
                return;
            }
            try {
                LiveParams liveParams3 = (LiveParams) C41243d.m166798a().m107935r(new JSONObject(strM107913D).toString(), LiveParams.class);
                if (liveParams3 == null) {
                    return;
                }
                if (liveParams3.getIsYunShi() == 1) {
                    C21727k1.m86033i(context, liveParams3, att_chat_course.getSubTitle());
                    return;
                } else {
                    C16651j3.m64722p(context, strM107913D, att_chat_course.getSubTitle());
                    return;
                }
            } catch (Exception e12) {
                e12.printStackTrace();
                return;
            }
        }
        if (liveStatus.getIfreview() == 1) {
            CustomerDialog customerDialog5 = new CustomerDialog(context);
            customerDialog5.m24879v("此直播不支持回看").m24869N(C6759c.m24571b(C8207R.string.comment_ok), new f());
            customerDialog5.show();
            return;
        }
        if (liveStatus.getReviewCount() != 1) {
            LiveParams liveParams4 = (LiveParams) att_chat_course.getLiveParams(LiveParams.class);
            if (liveParams4 != null) {
                String strM87096i5 = C21883s.m87096i5(liveParams4.getStreamName());
                WebViewerParams webViewerParams = new WebViewerParams();
                webViewerParams.setUrl(strM87096i5);
                webViewerParams.setToolbarType(att_chat_course.getToolbarType());
                Intent intent = new Intent(context, (Class<?>) WebAppCommonViewer.class);
                intent.putExtra("webViewerParams", webViewerParams);
                intent.putExtra(C10883e.f36843a, C10883e.f36879s);
                if (!Activity.class.isInstance(context)) {
                    intent.addFlags(268435456);
                }
                context.startActivity(intent);
                return;
            }
            return;
        }
        if (att_chat_course.getLiveParams(LiveParams.class) != null && ((LiveParams) att_chat_course.getLiveParams(LiveParams.class)).getDownUrl() != null) {
            m3u8Url = ((LiveParams) att_chat_course.getLiveParams(LiveParams.class)).getDownUrl().getM3u8Url();
        }
        if (C26117w.m106865q(m3u8Url)) {
            CustomerDialog customerDialog6 = new CustomerDialog(context);
            customerDialog6.m24879v("此直播不支持回看").m24869N(C6759c.m24571b(C8207R.string.comment_ok), new g());
            customerDialog6.show();
            return;
        }
        try {
            LiveParams liveParams5 = (LiveParams) C41243d.m166798a().m107935r(new JSONObject(strM107913D).toString(), LiveParams.class);
            if (liveParams5 == null) {
                return;
            }
            if (liveParams5.getIsYunShi() == 1) {
                C21727k1.m86033i(context, liveParams5, att_chat_course.getSubTitle());
            } else {
                C16651j3.m64717k(context, strM107913D, att_chat_course.getSubTitle());
            }
        } catch (Exception e13) {
            e13.printStackTrace();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ne.i$d */
    public class d implements DialogInterface.OnClickListener {
        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ne.i$e */
    public class e implements DialogInterface.OnClickListener {
        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ne.i$f */
    public class f implements DialogInterface.OnClickListener {
        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ne.i$g */
    public class g implements DialogInterface.OnClickListener {
        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ne.i$h */
    public class h implements DialogInterface.OnClickListener {
        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ne.i$i */
    public class i implements DialogInterface.OnClickListener {
        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
        }
    }

    /* renamed from: C */
    public static void m155942C(Context context, Attachment attachment) {
        if (context instanceof MutableContextWrapper) {
            context = ((MutableContextWrapper) context).getBaseContext();
        }
        Context context2 = context;
        AttCourse att_course = attachment.getAtt_course();
        if (att_course == null) {
            return;
        }
        Clazz clazzM155982i = m155982i(att_course.getforwardCourse());
        String knowledgeId = att_course.getKnowledgeId();
        Course course = clazzM155982i.course;
        C6932e.m25636r(context2, knowledgeId, course.f23564id, course.isMirror, course.fid, ChapterDetailActivity.f21979P, clazzM155982i.f23564id);
    }

    /* renamed from: I */
    public static void m155948I(Context context, Attachment attachment) {
        if (attachment == null || attachment.getAtt_datafolder() == null) {
            return;
        }
        try {
            AttDataFolder att_datafolder = attachment.getAtt_datafolder();
            Resource resource = new Resource();
            resource.setCataid("100000017");
            resource.setCfid(att_datafolder.getFolderId());
            resource.setKey(att_datafolder.getFolderId() + "");
            resource.setId(att_datafolder.getFolderId() + "");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("cfid", att_datafolder.getFolderId());
            jSONObject.put("folderName", att_datafolder.getFolderName());
            jSONObject.put("pid", att_datafolder.getParentFid());
            jSONObject.put("shareType", att_datafolder.getShareType());
            AttGroup groupInfo = att_datafolder.getGroupInfo();
            resource.setContent(jSONObject.toString());
            FolderInfo folderInfo = new FolderInfo();
            folderInfo.setCfid(att_datafolder.getFolderId());
            folderInfo.setFolderName(att_datafolder.getFolderName());
            folderInfo.setFolderType(att_datafolder.getFolderType());
            folderInfo.setShareType(att_datafolder.getShareType());
            folderInfo.setPid(att_datafolder.getParentFid());
            resource.setContents(folderInfo);
            Group group = new Group();
            group.setId(groupInfo.getId());
            group.setBbsid(groupInfo.getBbsId());
            group.setName(groupInfo.getName());
            C14125v.m54300o(context, group, resource, 1, 0);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: J */
    public static void m155949J(Context context, String url, AttCourseCeyan att_course_ceyan) {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(url);
        webViewerParams.setToolbarType(att_course_ceyan.getToolbarType());
        Intent intent = new Intent(context, (Class<?>) WebAppCommonViewer.class);
        intent.putExtra("webViewerParams", webViewerParams);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    /* renamed from: M */
    public static void m155952M(Context context, Attachment attachment) {
        String str;
        if (attachment == null) {
            str = "";
        } else {
            str = attachment.getAtt_map_location().getLatitude() + "," + attachment.getAtt_map_location().getLongitude();
        }
        C6335d.m22919d().mo22935D("openLocationMap = " + str);
        Intent intent = new Intent(context, (Class<?>) ShowLocationMapActivity.class);
        intent.putExtra("mapLocation", attachment.getAtt_map_location());
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    /* renamed from: N */
    public static void m155953N(Context context, AttMeeting attMeeting) {
        if (attMeeting == null) {
            return;
        }
        C17143j.m66416b(context, attMeeting.getMeetingID());
    }

    /* renamed from: R */
    public static void m155957R(Context context, Attachment attachment) {
        if (context instanceof MutableContextWrapper) {
            context = ((MutableContextWrapper) context).getBaseContext();
        }
        AttNoteBook att_notebook = attachment.getAtt_notebook();
        if (att_notebook != null) {
            if (att_notebook.getCategory() == 5) {
                Intent intent = new Intent(context, (Class<?>) NoteHeJiInfoActivity.class);
                intent.putExtra("noteBook", C13449m.m51863x(att_notebook));
                context.startActivity(intent);
            } else {
                Intent intent2 = new Intent(context, (Class<?>) ShareNoteListActivity.class);
                intent2.putExtra("noteBookCid", att_notebook.getCid());
                intent2.putExtra("noteBookName", att_notebook.getName());
                if (!Activity.class.isInstance(context)) {
                    intent2.addFlags(268435456);
                }
                context.startActivity(intent2);
            }
        }
    }

    /* renamed from: S */
    public static void m155958S(Context context, Attachment attachment) {
        if (context instanceof MutableContextWrapper) {
            context = ((MutableContextWrapper) context).getBaseContext();
        }
        AttNotice att_notice = attachment.getAtt_notice();
        Intent intent = new Intent(context, (Class<?>) NoticeBodyActivity.class);
        intent.putExtra(C33668q.f128738h, att_notice.getId());
        intent.putExtra("idCode", att_notice.getIdCode());
        intent.putExtra("sourceType", att_notice.getSourceType());
        intent.putExtra("folderId", att_notice.getFolderId());
        if ("topicDiscuss".equals(att_notice.getTag())) {
            intent.putExtra(C10883e.f36843a, C10883e.f36818C);
        } else if ("homework".equals(att_notice.getTag())) {
            intent.putExtra(C10883e.f36843a, C10883e.f36816B);
            if (context instanceof CourseChatActivity) {
                intent.putExtra("clazzId", CourseChatActivity.f31743U2.classid);
            }
        }
        intent.putExtra(C10883e.f36845b, C10883e.f36891y);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    /* renamed from: T */
    public static void m155959T(Context context, Attachment attachment) {
        if (attachment == null || attachment.getAtt_noticefile() == null) {
            return;
        }
        AttNoticeFolder att_noticefile = attachment.getAtt_noticefile();
        Intent intent = new Intent(context, (Class<?>) NoticeListActivity.class);
        Bundle bundle = new Bundle();
        bundle.putInt("folderId", att_noticefile.getFileId());
        bundle.putString("folderName", att_noticefile.getName());
        bundle.putString("folder_uuid", att_noticefile.getUuid());
        bundle.putInt(C33662k.f128578o, att_noticefile.getFileId());
        bundle.putInt(C10883e.f36843a, C10883e.f36861j);
        intent.putExtras(bundle);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    /* renamed from: U */
    public static void m155960U(Context context, Attachment attachment) {
        try {
            AttOnlineFileBean attOnlineFileBean = attachment.getAttOnlineFileBean();
            if (attOnlineFileBean == null) {
                C6335d.m22919d().m23008u().mo22907e("AttachmentDelegate", "openOnlineFile bean null");
                return;
            }
            Intent intent = new Intent(context, (Class<?>) OnlineFileActivity.class);
            intent.putExtra("onlineFileInfo", attOnlineFileBean);
            if (!Activity.class.isInstance(context)) {
                intent.addFlags(268435456);
            }
            context.startActivity(intent);
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22908e("AttachmentDelegate", "openOnlineFile error", e11);
        }
    }

    /* renamed from: W */
    public static void m155962W(Context context, Attachment attachment) {
        if (context instanceof MutableContextWrapper) {
            context = ((MutableContextWrapper) context).getBaseContext();
        }
        AttRemind att_remind = attachment.getAtt_remind();
        C38004i.m156556g(context, Long.valueOf(att_remind.getCreatTime()), Long.valueOf(att_remind.getHappenTime()), att_remind.getRemindContent());
    }

    /* renamed from: X */
    public static void m155963X(Context context, Attachment attachment) {
        if (context instanceof MutableContextWrapper) {
            context = ((MutableContextWrapper) context).getBaseContext();
        }
        AttResource att_resource = attachment.getAtt_resource();
        FolderInfo folderInfo = (FolderInfo) C41243d.m166798a().m107935r(att_resource.getContent(), FolderInfo.class);
        if (folderInfo != null) {
            if (folderInfo.getFolderType() == 1) {
                AttBuildSubjectFolder attBuildSubjectFolder = new AttBuildSubjectFolder();
                attBuildSubjectFolder.setCreatorId(att_resource.getCreatorId());
                attBuildSubjectFolder.setContent(att_resource.getContent());
                m156000u(context, attBuildSubjectFolder);
                return;
            }
            Intent intentM84860Ha = ResourceSelectorFragment.m84860Ha(context, att_resource);
            if (intentM84860Ha != null) {
                if (!Activity.class.isInstance(context)) {
                    intentM84860Ha.addFlags(268435456);
                }
                context.startActivity(intentM84860Ha);
            }
        }
    }

    /* renamed from: b0 */
    public static void m155969b0(Context context, Attachment attachment) {
        if (context instanceof MutableContextWrapper) {
            context = ((MutableContextWrapper) context).getBaseContext();
        }
        m155992n(context, attachment);
    }

    /* renamed from: c0 */
    public static void m155971c0(Context context, Attachment attachment) {
        if (context instanceof MutableContextWrapper) {
            context = ((MutableContextWrapper) context).getBaseContext();
        }
        m155988l(context, attachment);
    }

    /* renamed from: d0 */
    public static void m155973d0(Context context, Attachment attachment) {
        if (context instanceof MutableContextWrapper) {
            context = ((MutableContextWrapper) context).getBaseContext();
        }
        AttTopic att_topic = attachment.getAtt_topic();
        if (att_topic != null) {
            Intent intentM59459xc = TopicBodyFragment.m59459xc(context, att_topic.getAtt_group(), att_topic, 2);
            if (!Activity.class.isInstance(context)) {
                intentM59459xc.addFlags(268435456);
            }
            context.startActivity(intentM59459xc);
        }
    }

    /* renamed from: e */
    public static void m155974e(Context context, Attachment attachment) {
        if (context instanceof MutableContextWrapper) {
            context = ((MutableContextWrapper) context).getBaseContext();
        }
        AttCourseCeyan att_course_ceyan = attachment.getAtt_course_ceyan();
        String url = att_course_ceyan.getUrl();
        if (TextUtils.isEmpty(url)) {
            return;
        }
        C14177i c14177iM54701d = C14177i.m54701d();
        c14177iM54701d.m54705c(context, url, new j(c14177iM54701d, context, url, att_course_ceyan));
    }

    /* renamed from: e0 */
    public static void m155975e0(Context context, Attachment attachment) {
        if (attachment == null || attachment.getAtt_topicfolder() == null) {
            return;
        }
        AttTopicFolder att_topicfolder = attachment.getAtt_topicfolder();
        TopicFolder topicFolder = new TopicFolder();
        topicFolder.setFolder_uuid(att_topicfolder.getFolder_uuid());
        topicFolder.setCircleId(att_topicfolder.getCircleId());
        topicFolder.setName(att_topicfolder.getName());
        Intent intent = new Intent(context, (Class<?>) TopicListInFolderActivity.class);
        Bundle bundle = new Bundle();
        Group group = new Group();
        AttGroup groupInfo = att_topicfolder.getGroupInfo();
        group.setId(groupInfo.getId());
        group.setBbsid(groupInfo.getBbsId());
        bundle.putParcelable("group", group);
        bundle.putInt("from", 10);
        bundle.putParcelable("folder", topicFolder);
        intent.putExtras(bundle);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    /* renamed from: g0 */
    public static void m155979g0(Context context, Attachment attachment) {
        if (context instanceof MutableContextWrapper) {
            context = ((MutableContextWrapper) context).getBaseContext();
        }
        if (attachment.getAtt_user() == null) {
            return;
        }
        UserForwordInfo att_user = attachment.getAtt_user();
        if (C26117w.m106865q(att_user.getUid()) && C26117w.m106865q(att_user.getPuid())) {
            C6518a.m23606k(context, "用户ID不存在").m23623s();
        } else {
            C37762k.m155293c(context, att_user.getUid(), att_user.getPuid());
        }
    }

    /* renamed from: h */
    public static Clazz m155980h(AttCourseVideo attCourseVideo) {
        Clazz clazz = new Clazz();
        Course course = new Course();
        course.f23564id = attCourseVideo.getCourseId();
        course.imageurl = attCourseVideo.getLogo();
        clazz.course = course;
        clazz.cpi = attCourseVideo.getCpi();
        clazz.f23564id = attCourseVideo.getClazzId();
        return clazz;
    }

    /* renamed from: i */
    public static Clazz m155982i(ForwardSetting forwardSetting) {
        Clazz clazz = new Clazz();
        Course course = new Course();
        if (forwardSetting != null) {
            ForwardCourse forwardCourse = forwardSetting.getCourse().getData().get(0);
            course.f23564id = forwardCourse.getId();
            course.imageurl = forwardCourse.getImageurl();
            course.name = forwardCourse.getName();
            course.teacherfactor = forwardCourse.getTeacherfactor();
            course.isMirror = forwardCourse.getIsMirror();
            course.fid = forwardCourse.getFid();
            clazz.course = course;
            clazz.f23564id = forwardSetting.getId();
            clazz.bbsid = forwardSetting.getBbsid();
            clazz.chatid = forwardSetting.getChatid();
            clazz.isretire = forwardSetting.getIsretire();
            clazz.isstart = forwardSetting.isstart();
            clazz.state = forwardSetting.getState();
        }
        return clazz;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: j */
    public static void m155984j(Context context, CloudDiskFile1 file) {
        if (context instanceof LifecycleOwner) {
            C37949f.m156301f().m156305e(file.getResid(), file.getObjectId(), file.getFid(), file.getIsMirror(), file.getMirrorConfig()).observe((LifecycleOwner) context, new k(context, file));
        }
    }

    /* renamed from: m0 */
    public static void m155991m0(Context mContext, Attachment attachment) {
        CustomerDialog customerDialog = new CustomerDialog(mContext);
        customerDialog.m24883z(C8207R.string.comment_no_wifi_message_without_size);
        customerDialog.m24862G(C8207R.string.cancel, null);
        customerDialog.m24867L(C8207R.string.continuation, new c(mContext, attachment));
        customerDialog.show();
    }

    /* renamed from: n0 */
    public static void m155993n0(Context context, Intent intent) {
        if (context instanceof MutableContextWrapper) {
            context = ((MutableContextWrapper) context).getBaseContext();
        }
        ComponentName component = intent.getComponent();
        if (component == null) {
            throw new IllegalArgumentException("intent must has a ComponentName with class is instance of Fragment");
        }
        intent.setClassName(component.getPackageName(), FragmentContainerActivity.class.getName());
        intent.putExtra(com.chaoxing.library.app.FragmentContainerActivity.f26332b, component.getClassName());
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    /* renamed from: o */
    public static void m155994o(Context context, WebViewerParams webViewerParams) {
        Intent intent = new Intent(context, (Class<?>) WebAppCommonViewer.class);
        intent.putExtra("webViewerParams", webViewerParams);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    /* renamed from: p */
    public static void m155995p(Context context, Attachment attachment) {
        Intent intent = new Intent(context, (Class<?>) AttachmentVideoActivity.class);
        intent.putExtra("videoAttachment", attachment);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    /* renamed from: r */
    public static void m155997r(Context context, Attachment attachment) {
        if (attachment == null) {
            C6335d.m22919d().mo22954v("openAttachment error ;attachment is null");
            return;
        }
        if (context instanceof MutableContextWrapper) {
            context = ((MutableContextWrapper) context).getBaseContext();
        }
        int attachmentType = attachment.getAttachmentType();
        if (attachmentType == 3 || attachmentType == 4 || attachmentType == 5 || attachmentType == 6) {
            AttSubject att_subject = attachment.getAtt_subject();
            if (att_subject != null) {
                if (att_subject.getCategory() == 0) {
                    m155969b0(context, attachment);
                    return;
                } else {
                    m155971c0(context, attachment);
                    return;
                }
            }
            return;
        }
        if (attachmentType == 18) {
            m155940A(context, attachment);
            return;
        }
        if (attachmentType == 7) {
            m156005z(context, attachment);
            return;
        }
        if (attachmentType == 22) {
            m155967a0(context, attachment);
            return;
        }
        if (attachmentType == 17) {
            m155943D(context, attachment);
            return;
        }
        if (attachmentType == 21) {
            m155947H(context, attachment);
            return;
        }
        if (attachmentType == 1) {
            m155973d0(context, attachment);
            return;
        }
        if (attachmentType == 30) {
            C41638e.m168611b().m168614d(context, attachment);
            return;
        }
        if (attachmentType == 20) {
            m155979g0(context, attachment);
            return;
        }
        if (attachmentType == 24) {
            m155996q(context, attachment);
            return;
        }
        if (attachmentType == 33) {
            m155952M(context, attachment);
            return;
        }
        if (attachmentType == 19) {
            m155961V(context, attachment);
            return;
        }
        if (attachmentType == 8) {
            m155958S(context, attachment);
            return;
        }
        if (attachmentType == 27) {
            m155962W(context, attachment);
            return;
        }
        if (attachmentType == 25) {
            m155985j0(context, attachment);
            return;
        }
        if (attachmentType == 34) {
            m155974e(context, attachment);
            return;
        }
        if (attachmentType == 37) {
            m155999t(context, attachment);
            return;
        }
        if (attachmentType == 36) {
            m155953N(context, attachment.getAtt_meeting());
            return;
        }
        if (attachmentType == 11) {
            m155963X(context, attachment);
            return;
        }
        if (attachmentType == 10) {
            m155957R(context, attachment);
            return;
        }
        if (attachmentType == 38) {
            m155941B(context, attachment);
            return;
        }
        if (attachmentType == 39) {
            m155998s(context, attachment);
            return;
        }
        if (attachmentType == 40) {
            m155945F(context, attachment);
            return;
        }
        if (attachmentType == 43) {
            m155987k0(context, attachment);
            return;
        }
        if (attachmentType == 44) {
            m156004y(context, attachment);
            return;
        }
        if (attachmentType == 45) {
            m155964Y(context, attachment);
            return;
        }
        if (attachmentType == 42) {
            m156003x(context, attachment);
            return;
        }
        if (attachmentType == 2) {
            m155956Q(context, attachment);
            return;
        }
        if (attachmentType == 15) {
            m156001v(context, attachment);
            return;
        }
        if (attachmentType == 46) {
            m155965Z(context, attachment);
            return;
        }
        if (attachmentType == 47) {
            m155975e0(context, attachment);
            return;
        }
        if (attachmentType == 52) {
            m155959T(context, attachment);
            return;
        }
        if (attachmentType == 48) {
            m155948I(context, attachment);
            return;
        }
        if (attachmentType == 29) {
            m155981h0(context, attachment);
            return;
        }
        if (attachmentType == 26) {
            m155983i0(attachment);
            return;
        }
        if (attachmentType == 23) {
            m156002w(context, attachment);
            return;
        }
        if (attachmentType == 41) {
            m155955P(context, attachment);
            return;
        }
        if (attachmentType == 50) {
            m155954O(context, attachment);
            return;
        }
        if (attachmentType == 53) {
            m155946G(context, attachment);
        } else if (attachmentType == 54) {
            m155944E(context, attachment);
        } else if (attachmentType == 101) {
            m155960U(context, attachment);
        }
    }

    /* renamed from: u */
    public static void m156000u(Context context, AttBuildSubjectFolder folder) {
        if (folder != null) {
            Resource resource = new Resource();
            resource.setCataid("100000017");
            resource.setContent(folder.getContent());
            resource.setOwner(folder.getCreatorId());
            resource.setCfid(-1L);
            BuildSubjectFolderActivity.m84074T4(context, resource);
        }
    }

    /* renamed from: A */
    public static void m155940A(Context context, Attachment attachment) {
        m155990m(context, attachment);
    }

    /* renamed from: B */
    public static void m155941B(Context context, Attachment attachment) {
        if (attachment.getAtt_cloudFolder() != null) {
            CloudDiskFile1 cloudDiskFile1 = (CloudDiskFile1) C0133a.m637b(C0133a.m642g(attachment.getAtt_cloudFolder()), CloudDiskFile1.class);
            if (cloudDiskFile1.getShareInfo() != null) {
                CloudParams cloudParams = new CloudParams();
                cloudParams.setFolder(cloudDiskFile1);
                cloudParams.setFolderEnable(0);
                cloudParams.setTitleClickAble(0);
                cloudParams.setFrom(CloudFragment.f35800l1);
                ((ICloudDiskService) C3731a.m9676j().m9692p(ICloudDiskService.class)).mo39768m(context, cloudParams);
            }
        }
    }

    /* renamed from: D */
    public static void m155943D(Context context, Attachment attachment) {
        AttCourse att_course = attachment.getAtt_course();
        if (att_course == null) {
            return;
        }
        Clazz clazzM155982i = m155982i(att_course.getforwardCourse());
        String knowledgeId = att_course.getKnowledgeId();
        Course course = clazzM155982i.course;
        C6932e.m25636r(context, knowledgeId, course.f23564id, course.isMirror, course.fid, ChapterDetailActivity.f21979P, clazzM155982i.f23564id);
    }

    /* renamed from: E */
    public static void m155944E(Context context, Attachment attachment) {
        AttCourseVideo att_course_video = attachment.getAtt_course_video();
        if (att_course_video == null) {
            return;
        }
        Clazz clazzM155980h = m155980h(att_course_video);
        String knowledgeId = att_course_video.getKnowledgeId();
        Course course = clazzM155980h.course;
        C6932e.m25636r(context, knowledgeId, course.f23564id, course.isMirror, course.fid, ChapterDetailActivity.f21979P, clazzM155980h.f23564id);
    }

    /* renamed from: F */
    public static void m155945F(Context context, Attachment attachment) {
        AttCourseCloneInfo attCourseCloneInfo = attachment.getAttCourseCloneInfo();
        Course course = new Course();
        course.f23564id = attCourseCloneInfo.getCourseId();
        course.name = attCourseCloneInfo.getCourseName();
        course.imageurl = attCourseCloneInfo.getCourseLogo();
        course.teacherfactor = attCourseCloneInfo.getCourseTeacher();
        Parcelable cloneJson = attCourseCloneInfo.getCloneJson();
        Intent intent = new Intent(context, (Class<?>) CourseCloneMiddleActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable("course", course);
        bundle.putParcelable("cloneData", cloneJson);
        intent.putExtras(bundle);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    /* renamed from: G */
    public static void m155946G(Context context, Attachment attachment) {
        int role;
        AttCourseDiscuss att_course_discuss = attachment.getAtt_course_discuss();
        if (att_course_discuss == null) {
            return;
        }
        ChatCourseInfo chatCourseInfo = CourseChatActivity.f31743U2;
        if (chatCourseInfo != null) {
            role = chatCourseInfo.getRole();
        } else {
            role = 4;
        }
        AttGroupInfo attGroupInfo = (AttGroupInfo) C0133a.m637b(C0133a.m642g(att_course_discuss), AttGroupInfo.class);
        Intent intent = new Intent(context, (Class<?>) JoinGroupMiddleActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable("attGroupInfo", attGroupInfo);
        bundle.putString("courseId", att_course_discuss.getCourseId());
        bundle.putString("classId", att_course_discuss.getClassId());
        bundle.putInt("role", role);
        intent.putExtras(bundle);
        context.startActivity(intent);
    }

    /* renamed from: H */
    public static void m155947H(Context context, Attachment attachment) {
        if (attachment.getAtt_lesson() != null) {
            String surl = attachment.getAtt_lesson().getSurl();
            if (C26117w.m106865q(surl)) {
                return;
            }
            WebViewerParams webViewerParams = new WebViewerParams();
            webViewerParams.setTitle("加入课程");
            webViewerParams.setUrl(surl);
            webViewerParams.setUseClientTool(1);
            Intent intent = new Intent(context, (Class<?>) WebAppViewerActivity.class);
            intent.putExtra("webViewerParams", webViewerParams);
            if (!Activity.class.isInstance(context)) {
                intent.addFlags(268435456);
            }
            context.startActivity(intent);
        }
    }

    /* renamed from: K */
    public static void m155950K(Context context, Attachment attachment) {
        String strM86750K4;
        AttGroupInfo att_group = attachment.getAtt_group();
        if (att_group == null) {
            return;
        }
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUseClientTool(1);
        if (!C26117w.m106865q(att_group.getShareUrl())) {
            strM86750K4 = att_group.getShareUrl();
        } else {
            strM86750K4 = C21883s.m86750K4(att_group.getInviteCode(), "{circleId:" + att_group.getGroupId() + C37850f.f139769d);
        }
        webViewerParams.setUrl(strM86750K4);
        Intent intent = new Intent(context, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    /* renamed from: O */
    public static void m155954O(Context context, Attachment attachment) {
        try {
            MeetingNote att_meeting_note = attachment.getAtt_meeting_note();
            if (att_meeting_note != null && !C33960f.m137127c(att_meeting_note.getShareurl())) {
                WebLink webLink = new WebLink();
                webLink.setTitle(att_meeting_note.getTitle());
                webLink.setUrl(att_meeting_note.getShareurl());
                webLink.setToolbarType(2);
                C32300a.m131644a().m131646b().mo4595a(context, webLink);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: P */
    public static void m155955P(Context context, Attachment attachment) {
        MicroCourse att_micro_course = attachment.getAtt_micro_course();
        if (att_micro_course == null) {
            return;
        }
        Intent intent = new Intent(context, (Class<?>) WebAppViewerActivity.class);
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(att_micro_course.getUrl());
        webViewerParams.setTitle(att_micro_course.getTitle());
        webViewerParams.setUseClientTool(1);
        webViewerParams.setUseClientTool(2);
        intent.putExtra("webViewerParams", webViewerParams);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    /* renamed from: Q */
    public static void m155956Q(Context context, Attachment attachment) {
        AttNote att_note = attachment.getAtt_note();
        if (att_note == null) {
            return;
        }
        C16351k.m63141b("openNote", "点击笔记，开始初始化页面");
        Intent intent = new Intent(context, (Class<?>) ShowNoteActivity.class);
        intent.putExtra(C10883e.f36843a, C10883e.f36891y);
        intent.putExtra("notebookCid", att_note.getNoteBookCid());
        intent.putExtra("notebookName", att_note.getNoteBookName());
        intent.putExtra(NewCommonHtmlEditorFragment.f25548R1, att_note.isCooperateNote());
        intent.putExtra("noteId", att_note.getCid());
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    /* renamed from: V */
    public static void m155961V(Context context, Attachment attachment) {
        AttRedPacket att_red_packet = attachment.getAtt_red_packet();
        if (att_red_packet == null) {
            return;
        }
        C10014f0.m38227f(context, att_red_packet.getId());
    }

    /* renamed from: Y */
    public static void m155964Y(Context context, Attachment attachment) {
        AttScheduleInfo att_schedule = attachment.getAtt_schedule();
        if (att_schedule != null) {
            C17267s.m66916j(context, att_schedule);
        }
    }

    /* renamed from: Z */
    public static void m155965Z(Context context, Attachment attachment) {
        C16180z0.m62528a(context, attachment.getAtt_shareTeacherScreen().getData());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static /* synthetic */ void m155966a(C32518b c32518b) {
        T t11;
        if (c32518b.m132376g() && (t11 = c32518b.f125855c) != 0 && ((TData) t11).getResult() == 1) {
            C6335d.m22919d().mo22909i("fetchUserStatisticCount", "fetchUserStatisticCount success");
        }
    }

    /* renamed from: a0 */
    public static void m155967a0(Context context, Attachment attachment) {
        AttStudyRoom att_bookroom = attachment.getAtt_bookroom();
        if (att_bookroom == null) {
            return;
        }
        Account accountM97969F = AccountManager.m97946E().m97969F();
        if (!C26117w.m106852d(accountM97969F.getUid(), att_bookroom.getUid()) && !C26117w.m106852d(accountM97969F.getPuid(), att_bookroom.getpUid())) {
            Intent intent = new Intent(context, (Class<?>) ContainerFragmentActivity.class);
            intent.putExtra("class", HisSubscripeDataFragment.class.getName());
            Bundle bundle = new Bundle();
            bundle.putString("name", att_bookroom.getUserName());
            bundle.putString("puid", att_bookroom.getpUid());
            bundle.putString("uid", att_bookroom.getUid());
            intent.putExtra("data", bundle);
            if (!Activity.class.isInstance(context)) {
                intent.addFlags(268435456);
            }
            context.startActivity(intent);
            return;
        }
        Intent intent2 = new Intent(context, (Class<?>) ResourceActivity.class);
        Bundle bundle2 = new Bundle();
        bundle2.putBoolean("isShowBackBtn", true);
        intent2.putExtra("args", bundle2);
        if (!Activity.class.isInstance(context)) {
            intent2.addFlags(268435456);
        }
        context.startActivity(intent2);
    }

    /* renamed from: f */
    public static void m155976f(Context context, AttChatCourse attChatCourse, boolean isTeacher) {
        if (attChatCourse.getGeneral() == null && !isTeacher) {
            new C12273g(context).m47379c(attChatCourse.getAid() + "", AccountManager.m97946E().m97969F().getPuid());
        }
    }

    /* renamed from: f0 */
    public static void m155977f0(Context context, AttChatCourse attChatCourse, boolean isTeacher) {
        String strReplace;
        String str;
        if (!CommonUtils.isFastClick()) {
            String url = attChatCourse.getUrl();
            if (TextUtils.isEmpty(url)) {
                return;
            }
            String uid = AccountManager.m97946E().m97969F().getUid();
            String puid = AccountManager.m97946E().m97969F().getPuid();
            if (url.contains("?")) {
                strReplace = url + "&";
            } else {
                strReplace = url + "?";
            }
            if (attChatCourse.getCourseInfo() != null) {
                String str2 = attChatCourse.getCourseInfo().classid;
                if (!C26117w.m106867s(str2) && !"0".equals(str2)) {
                    if (strReplace.contains("classId=&")) {
                        strReplace = strReplace.replace("classId=", "classId=" + str2);
                    } else if (!strReplace.contains("classId=")) {
                        strReplace = strReplace + "classId=" + str2 + "&";
                    }
                }
            }
            m155976f(context, attChatCourse, isTeacher);
            String strReplace2 = strReplace + "tid=" + uid + "&";
            if (!strReplace2.contains("uid=")) {
                strReplace2 = strReplace2 + "uid=" + puid;
            } else if (strReplace2.contains("uid=&")) {
                strReplace2 = strReplace2.replace("uid=&", "uid=" + puid + "&");
            }
            if (!strReplace2.contains("ut=")) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(strReplace2);
                sb2.append("&ut=");
                if (isTeacher) {
                    str = "t";
                } else {
                    str = "s";
                }
                sb2.append(str);
                strReplace2 = sb2.toString();
            }
            WebViewerParams webViewerParams = new WebViewerParams();
            webViewerParams.setUrl(strReplace2);
            webViewerParams.setToolbarType(attChatCourse.getToolbarType());
            webViewerParams.setUseClientTool(2);
            Intent intent = new Intent(context, (Class<?>) WebAppCommonViewer.class);
            intent.putExtra("webViewerParams", webViewerParams);
            intent.putExtra(C10883e.f36843a, C10883e.f36879s);
            ((Activity) context).startActivityForResult(intent, 65328);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: g */
    public static void m155978g(Context context, AttWebPage attWebPage) {
        if (C26117w.m106867s(attWebPage.getUrl())) {
            return;
        }
        try {
            C0148a.m757c().m758a(attWebPage.getUuid_isDataTrack(), attWebPage.getUrl()).observe((LifecycleOwner) context, new Observer() { // from class: ne.h
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    C37913i.m155966a((C32518b) obj);
                }
            });
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22955z("fetchUserStatisticCount", e11);
        }
    }

    /* renamed from: h0 */
    public static void m155981h0(Context context, Attachment attachment) {
        AttVideo att_video = attachment.getAtt_video();
        if (att_video == null || CommonUtils.isFastClick(1000L)) {
            return;
        }
        if (C33960f.m137135k(context) && ((!C26117w.m106867s(att_video.getObjectId()) || !C26117w.m106867s(att_video.getObjectId2())) && att_video.getFileLength() > C28841g.f108548g)) {
            m155991m0(context, attachment);
        } else {
            m155995p(context, attachment);
        }
    }

    /* renamed from: i0 */
    public static void m155983i0(Attachment attachment) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        AttVoice att_voice = attachment.getAtt_voice();
        if (att_voice == null) {
            return;
        }
        if (ClassCastScreenManager.m101093h().m101129m() == 1) {
            ArrayList arrayList = new ArrayList();
            String strM86847R2 = C21883s.m86847R2(att_voice.getObjectId2());
            C35309e.m140620e().m140628k(att_voice.getIsMirror());
            C35309e.m140620e().m140627j(att_voice.getFid());
            if (att_voice.getIsMirror() == 1) {
                strM86847R2 = C35305a.m140478i(C2987b.m4497r(att_voice.getFid(), att_voice.getIsMirror(), att_voice.getMirrorConfig()), AccountManager.m97946E().m97969F().getPuid(), "", att_voice.getObjectId2(), C35309e.m140620e().m140625h());
            }
            MediaData mediaData = new MediaData(null, strM86847R2, att_voice.getFileTitle());
            mediaData.setObjectId(att_voice.getObjectId2());
            mediaData.setDuration(att_voice.getVoiceLength() * 1000);
            arrayList.add(mediaData);
            C24774e.m101290s().m101301w(C8104e.m30969l().m30980n(), arrayList, 0);
            return;
        }
        Activity activityM30980n = C8104e.m30969l().m30980n();
        if (C37911g.m155910D(activityM30980n).m155935v(attachment)) {
            if (C37911g.m155910D(activityM30980n).m155933t(attachment)) {
                if (C37911g.m155910D(activityM30980n).m155932q().m23292J().m23064M()) {
                    C37911g.m155910D(activityM30980n).m155932q().m23292J().m23066O();
                    return;
                } else {
                    C37911g.m155910D(activityM30980n).m155932q().m23292J().m23067P();
                    return;
                }
            }
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(attachment);
            C37911g.m155910D(activityM30980n).m155937x(activityM30980n, arrayList2, 0);
            return;
        }
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(attachment);
        C37911g.m155910D(activityM30980n).m155937x(activityM30980n, arrayList3, 0);
    }

    /* renamed from: j0 */
    public static void m155985j0(Context context, Attachment attachment) {
        AttWebPage att_web = attachment.getAtt_web();
        if (att_web == null) {
            return;
        }
        if (att_web.getIsDataTrack() == 1) {
            m155978g(context, att_web);
        }
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(att_web.getUrl());
        if (att_web.getType() == 1) {
            webViewerParams.setTitle(C8104e.m30969l().m30979m().getString(C8207R.string.pcenter_wechat_group_public));
        } else {
            webViewerParams.setTitle(att_web.getTitle());
        }
        webViewerParams.setUseClientTool(att_web.getToolbarType());
        if (att_web.getToolbarType() == 0) {
            webViewerParams.setToolbarType(0);
        }
        webViewerParams.setShowCloseBtnOnForwardPage(1);
        Intent intent = new Intent(context, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    /* renamed from: k */
    public static Resource m155986k(Attachment attachment) {
        AttSubject att_subject;
        int attachmentType = attachment.getAttachmentType();
        if ((attachmentType == 3 || attachmentType == 4 || attachmentType == 5 || attachmentType == 6) && (att_subject = attachment.getAtt_subject()) != null) {
            try {
                Resource resource = new Resource();
                if (attachment.getAttachmentType() == 6) {
                    resource.setCataid("100000006");
                    resource.setCataName("期刊");
                } else if (attachment.getAttachmentType() == 4) {
                    resource.setCataid("100000005");
                    resource.setCataName("报纸");
                } else if (attachment.getAttachmentType() == 5) {
                    resource.setCataid("100000008");
                    resource.setCataName("网络阅读");
                } else {
                    resource.setCataid("100000001");
                    resource.setCataName("专题");
                }
                resource.setKey(att_subject.getSettings().getAid());
                JSONObject jSONObject = new JSONObject(C41243d.m166798a().m107913D(att_subject.getSettings()));
                String otherConfig = att_subject.getSettings().getOtherConfig();
                if (C26117w.m106865q(otherConfig)) {
                    jSONObject.remove("otherConfig");
                } else {
                    jSONObject.put("otherConfig", new JSONObject(otherConfig));
                }
                resource.setContent(jSONObject.toString());
                return resource;
            } catch (Exception e11) {
                e11.printStackTrace();
                return null;
            }
        }
        return null;
    }

    /* renamed from: k0 */
    public static void m155987k0(Context context, Attachment attachment) {
        AttWifiCard att_ClockIn = attachment.getAtt_ClockIn();
        if (att_ClockIn != null) {
            C20077a2.m79227O(context, att_ClockIn);
        }
    }

    /* renamed from: l */
    public static void m155988l(Context context, Attachment attachment) {
        AttSubject att_subject = attachment.getAtt_subject();
        if (att_subject != null && att_subject.getSettings() != null) {
            String chapterLink = att_subject.getChapterLink();
            String strM83841b = C21233o.m83841b(attachment, chapterLink);
            if (strM83841b != null) {
                chapterLink = strM83841b;
            }
            WebViewerParams webViewerParams = new WebViewerParams();
            webViewerParams.setUrl(chapterLink);
            webViewerParams.setTitle(att_subject.getChapterTitle());
            int toolbarType = att_subject.getSettings().getToolbarType();
            if (toolbarType == 0) {
                toolbarType = att_subject.getSettings().getUseClientTool();
            }
            if (toolbarType == 0) {
                webViewerParams.setToolbarType(0);
            }
            webViewerParams.setUseClientTool(toolbarType);
            webViewerParams.setShowCloseBtnOnForwardPage(1);
            Intent intent = new Intent(context, (Class<?>) WebAppViewerActivity.class);
            intent.putExtra("webViewerParams", webViewerParams);
            if (!Activity.class.isInstance(context)) {
                intent.addFlags(268435456);
            }
            context.startActivity(intent);
        }
    }

    /* renamed from: l0 */
    public static void m155989l0(Context context, String thumbnail, CloudDiskFile1 cloudDiskFile1) {
        if (C26117w.m106867s(thumbnail)) {
            return;
        }
        TopicImage topicImage = new TopicImage();
        PreviewConfig previewConfig = new PreviewConfig();
        ImageObject imageObject = new ImageObject();
        previewConfig.setEdit(1);
        previewConfig.setShowOpt(1);
        previewConfig.setJustShowOriginImg(1);
        imageObject.setNeedLoadUrl(1);
        imageObject.setPreviewName(cloudDiskFile1.getName());
        imageObject.setObjectId(cloudDiskFile1.getObjectId());
        imageObject.setResId(cloudDiskFile1.getResid());
        topicImage.setImageObject(imageObject);
        topicImage.setConfig(previewConfig);
        topicImage.setLitimg(ImageUrlBuilder.m98169l(thumbnail).m98180k(720).m98174e(720).m98171b());
        topicImage.setImgUrl(thumbnail);
        ArrayList arrayList = new ArrayList();
        arrayList.add(topicImage);
        TopicImageViewerActivity.m60135G5(context, arrayList, 0, true);
    }

    /* renamed from: m */
    public static void m155990m(Context context, Attachment attachment) {
        CloudDiskFile1 cloudDiskFile1M39518z = C10355f0.m39518z(attachment);
        if (C10355f0.m39466Y(cloudDiskFile1M39518z)) {
            m155984j(context, cloudDiskFile1M39518z);
            return;
        }
        CloudParams cloudParams = new CloudParams();
        cloudParams.setForbidDownload(cloudDiskFile1M39518z.getForbidDownload());
        cloudParams.setCloudDiskFile(cloudDiskFile1M39518z);
        ((ICloudDiskService) C3731a.m9676j().m9692p(ICloudDiskService.class)).mo39769n(context, cloudParams);
    }

    /* renamed from: n */
    public static void m155992n(Context context, Attachment attachment) {
        AttSubject att_subject = attachment.getAtt_subject();
        if (att_subject != null && att_subject.getSettings() != null) {
            if (attachment.getAttachmentType() != 4 && !C26117w.m106865q(att_subject.getSettings().getAid()) && !C26117w.m106865q(att_subject.getSettings().getAppurl())) {
                new C21234p().m83857i(context, null, m155986k(attachment));
                return;
            }
            WebViewerParams webViewerParams = new WebViewerParams();
            webViewerParams.setUrl(att_subject.getSubjectLink());
            webViewerParams.setTitle(att_subject.getSubjectTitle());
            int toolbarType = att_subject.getSettings().getToolbarType();
            if (toolbarType == 0) {
                toolbarType = att_subject.getSettings().getUseClientTool();
            }
            webViewerParams.setUseClientTool(toolbarType);
            if (toolbarType == 0) {
                webViewerParams.setToolbarType(0);
            }
            webViewerParams.setShowCloseBtnOnForwardPage(1);
            Intent intent = new Intent(context, (Class<?>) WebAppViewerActivity.class);
            intent.putExtra("webViewerParams", webViewerParams);
            if (!Activity.class.isInstance(context)) {
                intent.addFlags(268435456);
            }
            context.startActivity(intent);
        }
    }

    /* renamed from: q */
    public static void m155996q(Context context, Attachment attachment) {
        AppDownLoadObj att_appdownload = attachment.getAtt_appdownload();
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUseClientTool(1);
        webViewerParams.setUrl(att_appdownload.getDownloadUrl());
        Intent intent = new Intent(context, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    /* renamed from: s */
    public static void m155998s(Context context, Attachment attachment) {
        AttBook att_book = attachment.getAtt_book();
        if (att_book == null) {
            return;
        }
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(att_book.getBookUrl());
        webViewerParams.setTitle(att_book.getBookTitle());
        webViewerParams.setShowCloseBtnOnForwardPage(1);
        if (!C26117w.m106867s(att_book.getBookUrl())) {
            if (C20092f1.m79317c(context, att_book)) {
                C20092f1.m79318d(context, att_book);
                return;
            } else {
                m155994o(context, webViewerParams);
                return;
            }
        }
        m155994o(context, webViewerParams);
    }

    /* renamed from: t */
    public static void m155999t(Context context, Attachment attachment) {
        m156000u(context, attachment.getAtt_createSpecialResFile());
    }

    /* renamed from: v */
    public static void m156001v(Context context, Attachment attachment) {
        boolean zIsTeacher;
        AttChatCourse att_chat_course = attachment.getAtt_chat_course();
        if (att_chat_course != null) {
            ChatCourseInfo chatCourseInfo = CourseChatActivity.f31743U2;
            if (chatCourseInfo != null) {
                zIsTeacher = chatCourseInfo.isTeacher();
            } else {
                zIsTeacher = false;
            }
            AttCourseInfo courseInfo = att_chat_course.getCourseInfo();
            if (att_chat_course.getType() == 3 && att_chat_course.getGroup() != null) {
                GroupDiscussParm group = att_chat_course.getGroup();
                m155976f(context, att_chat_course, zIsTeacher);
                C14125v.m54296k(context, group.getGroupId(), group.getGroupbbsid(), null);
                return;
            }
            if (att_chat_course.getType() == 5) {
                EventBus.getDefault().post(new C32578u(att_chat_course));
                return;
            }
            if (att_chat_course.getType() == 4) {
                LiveStatus liveStatus = (LiveStatus) att_chat_course.getLiveStatus(LiveStatus.class);
                if (liveStatus == null) {
                    liveStatus = new LiveStatus();
                    liveStatus.setLivestatus(-1);
                }
                att_chat_course.setLiveStatus(liveStatus);
                m155951L(context, attachment);
                return;
            }
            if (!C26117w.m106867s(att_chat_course.getUrl())) {
                m155977f0(context, att_chat_course, zIsTeacher);
                return;
            }
            if (att_chat_course.getType() == 1 && courseInfo != null && !C26117w.m106867s(courseInfo.getCourseid())) {
                if (zIsTeacher) {
                    C12274h.m47382b(context, C41243d.m166798a().m107913D(courseInfo));
                } else {
                    C12274h.m47381a(context, C41243d.m166798a().m107913D(courseInfo));
                }
            }
        }
    }

    /* renamed from: w */
    public static void m156002w(Context context, Attachment attachment) {
        AttChatGroup att_chat_group = attachment.getAtt_chat_group();
        if (att_chat_group == null) {
            return;
        }
        C8717g0.m33233F1(context, att_chat_group.getGroupId(), att_chat_group.getGroupName(), att_chat_group.getListPic());
    }

    /* renamed from: x */
    public static void m156003x(Context context, Attachment attachment) {
        C17267s.m66912f(context, attachment);
    }

    /* renamed from: y */
    public static void m156004y(Context context, Attachment attachment) {
        AttClassQRCodeInfo att_class_qrcode_info = attachment.getAtt_class_qrcode_info();
        if (att_class_qrcode_info == null) {
            return;
        }
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(att_class_qrcode_info.getUrl());
        webViewerParams.setTitle(att_class_qrcode_info.getCourseName());
        webViewerParams.setShowCloseBtnOnForwardPage(1);
        Intent intent = new Intent(context, (Class<?>) WebAppCommonViewer.class);
        intent.putExtra("webViewerParams", webViewerParams);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    /* renamed from: z */
    public static void m156005z(Context context, Attachment attachment) {
        AttGroupInfo att_group = attachment.getAtt_group();
        if (att_group == null) {
            return;
        }
        C40496a.m164886b().mo31222a(new b(att_group, context)).mo31205b(new a(context, att_group));
    }
}
