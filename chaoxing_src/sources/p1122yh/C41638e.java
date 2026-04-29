package p1122yh;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.lib_calculator.C7649b;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.AttChatCourse;
import com.chaoxing.mobile.attachment.model.AttChatGroup;
import com.chaoxing.mobile.attachment.model.AttMission;
import com.chaoxing.mobile.chat.p217ui.ChattingActivity;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.live.C16622e;
import com.chaoxing.mobile.live.C16651j3;
import com.chaoxing.mobile.live.C16669n1;
import com.chaoxing.mobile.live.C16689r1;
import com.chaoxing.mobile.live.LiveException;
import com.chaoxing.mobile.live.LiveParams;
import com.chaoxing.mobile.live.LiveStatus;
import com.chaoxing.mobile.notify.p239ui.NoticeBodyActivity;
import com.chaoxing.mobile.rklive.C21727k1;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppCommonViewer;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.util.C26117w;
import hk.C33668q;
import java.util.HashMap;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONObject;
import p1063wv.C41243d;
import p514df.C32580v;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: yh.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C41638e {

    /* renamed from: a */
    public static final int f151126a = 2;

    /* renamed from: b */
    public static final int f151127b = 34;

    /* renamed from: c */
    public static final int f151128c = 17;

    /* renamed from: d */
    public static final int f151129d = 37;

    /* renamed from: e */
    public static C41638e f151130e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: yh.e$a */
    public class a implements DialogInterface.OnClickListener {
        public a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: yh.e$b */
    public class b implements DialogInterface.OnClickListener {
        public b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: yh.e$c */
    public class c implements DialogInterface.OnClickListener {
        public c() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: yh.e$d */
    public class d implements DialogInterface.OnClickListener {
        public d() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: yh.e$e */
    public class e implements DialogInterface.OnClickListener {
        public e() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
        }
    }

    /* renamed from: b */
    public static C41638e m168611b() {
        if (f151130e == null) {
            synchronized (C41638e.class) {
                try {
                    if (f151130e == null) {
                        f151130e = new C41638e();
                    }
                } finally {
                }
            }
        }
        return f151130e;
    }

    /* renamed from: d */
    public void m168614d(Context context, Attachment attachment) {
        if (attachment == null || attachment.getAtt_mission() == null || context == null) {
            return;
        }
        AttMission att_mission = attachment.getAtt_mission();
        int atype = att_mission.getAtype();
        if (atype != 2 && atype != 4 && atype != 14) {
            if (atype == 17) {
                m168613c(attachment, context);
                return;
            }
            if (atype != 23) {
                if (atype == 34) {
                    m168615e(att_mission, context);
                    return;
                } else {
                    if (atype != 37) {
                        return;
                    }
                    m168616f(attachment, context);
                    return;
                }
            }
        }
        m168612a(att_mission, context);
    }

    /* renamed from: a */
    public final void m168612a(final AttMission mission, Context context) {
        if (C26117w.m106867s(mission.getShareUrl())) {
            C6518a.m23606k(context, "活动链接不存在！").m23623s();
            return;
        }
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setTitle(mission.getTitle());
        webViewerParams.setUrl(mission.getShareUrl());
        webViewerParams.setUseClientTool(1);
        Intent intent = new Intent(context, (Class<?>) WebAppCommonViewer.class);
        intent.putExtra("webViewerParams", webViewerParams);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    /* renamed from: c */
    public final void m168613c(Attachment attachment, final Context context) {
        String strM107913D;
        AttChatCourse att_chat_course = attachment.getAtt_chat_course();
        if (att_chat_course != null) {
            LiveStatus liveStatus = (LiveStatus) att_chat_course.getLiveStatus(LiveStatus.class);
            if (liveStatus == null) {
                liveStatus = new LiveStatus();
                liveStatus.setLivestatus(-1);
            }
            HashMap description = att_chat_course.getDescription();
            if (description != null && (strM107913D = C41243d.m166798a().m107913D(description)) != null) {
                String m3u8Url = null;
                if (C16689r1.m64771c()) {
                    if (liveStatus.getLivestatus() == 4) {
                        C16689r1.m64774f(context);
                        return;
                    }
                    if (C16689r1.m64770b() == 1) {
                        LiveParams liveParams = (LiveParams) att_chat_course.getLiveParams(LiveParams.class);
                        if (liveParams != null) {
                            if (liveParams.equals(C16622e.m64612a().m64616c().getLiveParams())) {
                                CustomerDialog customerDialog = new CustomerDialog(context);
                                customerDialog.m24879v("此直播正在观看").m24869N(C7649b.f24733I, new a());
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
                        return;
                    }
                    C16689r1.m64774f(context);
                    return;
                }
                if (liveStatus.getLivestatus() == 4) {
                    if (liveStatus.getIfreview() == 1) {
                        CustomerDialog customerDialog2 = new CustomerDialog(context);
                        customerDialog2.m24879v("此直播不支持回看").m24869N(context.getString(C8207R.string.comment_ok), new b());
                        customerDialog2.show();
                        return;
                    }
                    if (liveStatus.getReviewCount() == 1) {
                        if (att_chat_course.getLiveParams(LiveParams.class) != null && ((LiveParams) att_chat_course.getLiveParams(LiveParams.class)).getDownUrl() != null) {
                            m3u8Url = ((LiveParams) att_chat_course.getLiveParams(LiveParams.class)).getDownUrl().getM3u8Url();
                        }
                        if (C26117w.m106865q(m3u8Url)) {
                            CustomerDialog customerDialog3 = new CustomerDialog(context);
                            customerDialog3.m24879v("此直播不支持回看").m24869N(C7649b.f24733I, new c());
                            customerDialog3.show();
                            return;
                        }
                        try {
                            LiveParams liveParams2 = (LiveParams) C41243d.m166798a().m107935r(new JSONObject(strM107913D).toString(), LiveParams.class);
                            if (liveParams2 != null) {
                                if (liveParams2.getIsYunShi() == 1) {
                                    C21727k1.m86033i(context, liveParams2, att_chat_course.getSubTitle());
                                    return;
                                } else {
                                    C16651j3.m64717k(context, strM107913D, att_chat_course.getSubTitle());
                                    return;
                                }
                            }
                            return;
                        } catch (Exception e12) {
                            e12.printStackTrace();
                            return;
                        }
                    }
                    LiveParams liveParams3 = (LiveParams) att_chat_course.getLiveParams(LiveParams.class);
                    if (liveParams3 != null) {
                        String strM87096i5 = C21883s.m87096i5(liveParams3.getStreamName());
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
                LiveParams liveParams4 = (LiveParams) att_chat_course.getLiveParams(LiveParams.class);
                if (liveParams4 != null && liveParams4.getLivestatus() != 0 && liveParams4.getModeType() == 1) {
                    if (C26117w.m106852d(liveParams4.getPuid() + "", AccountManager.m97946E().m97969F().getPuid())) {
                        CustomerDialog customerDialog4 = new CustomerDialog(context);
                        customerDialog4.m24879v("你正在其他设备开启直播");
                        customerDialog4.m24869N(context.getString(C8207R.string.comment_ok), new d());
                        customerDialog4.show();
                        return;
                    }
                }
                if (liveStatus.getLivestatus() == 1) {
                    if (C26117w.m106852d(liveParams4.getPuid() + "", AccountManager.m97946E().m97969F().getPuid())) {
                        CustomerDialog customerDialog5 = new CustomerDialog(context);
                        customerDialog5.m24879v("正在直播");
                        customerDialog5.m24869N(context.getString(C8207R.string.comment_ok), new e());
                        customerDialog5.show();
                        return;
                    }
                }
                if (context instanceof ChattingActivity) {
                    EventBus.getDefault().post(new C32580v(context, strM107913D, att_chat_course, liveStatus.getLivestatus()));
                    return;
                }
                try {
                    LiveParams liveParams5 = (LiveParams) C41243d.m166798a().m107935r(new JSONObject(strM107913D).toString(), LiveParams.class);
                    if (liveParams5 != null) {
                        if (liveParams5.getIsYunShi() == 1) {
                            C21727k1.m86033i(context, liveParams5, att_chat_course.getSubTitle());
                        } else {
                            C16651j3.m64722p(context, strM107913D, att_chat_course.getSubTitle());
                        }
                    }
                } catch (Exception e13) {
                    e13.printStackTrace();
                }
            }
        }
    }

    /* renamed from: e */
    public final void m168615e(final AttMission att_mission, Context context) {
        int noticeId = att_mission.getNoticeId();
        if (noticeId != 0) {
            Intent intent = new Intent(context, (Class<?>) NoticeBodyActivity.class);
            Bundle bundle = new Bundle();
            bundle.putInt(C33668q.f128738h, noticeId);
            intent.putExtras(bundle);
            if (!Activity.class.isInstance(context)) {
                intent.addFlags(268435456);
            }
            context.startActivity(intent);
        }
    }

    /* renamed from: f */
    public final void m168616f(Attachment attachment, Context context) {
        AttChatGroup att_chat_group = attachment.getAtt_chat_group();
        if (att_chat_group == null) {
            return;
        }
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUseClientTool(1);
        webViewerParams.setUrl(C21883s.m87318x2(att_chat_group.getGroupId(), att_chat_group.getGroupName(), att_chat_group.getListPic()));
        Intent intent = new Intent(context, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }
}
