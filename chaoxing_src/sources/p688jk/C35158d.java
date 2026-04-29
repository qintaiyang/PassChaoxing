package p688jk;

import android.R;
import android.app.Activity;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.AttChatCourse;
import com.chaoxing.mobile.attachment.model.AttNoteVideo;
import com.chaoxing.mobile.chat.PopupItemButton;
import com.chaoxing.mobile.clouddisk.C10355f0;
import com.chaoxing.mobile.clouddisk.C10365p;
import com.chaoxing.mobile.clouddisk.C10400s;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.fanya.C12265d;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.forward.SourceData;
import com.chaoxing.mobile.group.p230ui.GroupReportActivity;
import com.chaoxing.mobile.live.LiveStatus;
import com.chaoxing.mobile.note.C17351f;
import com.chaoxing.mobile.notify.NoticeInfo;
import com.chaoxing.mobile.notify.p239ui.NoticeBatchEditActivity;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.Iterator;
import ne.C37914j;
import org.json.JSONException;
import org.json.JSONObject;
import p1028vv.C40808a;
import p1028vv.C40809b;
import p540e9.C32778a;
import p961t9.C40262a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: jk.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C35158d {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: jk.d$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f132757a;

        /* renamed from: b */
        public final /* synthetic */ Attachment f132758b;

        /* renamed from: c */
        public final /* synthetic */ Context f132759c;

        public a(final PopupWindow val$pw, final Attachment val$attachment, final Context val$context) {
            this.f132757a = val$pw;
            this.f132758b = val$attachment;
            this.f132759c = val$context;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            PopupWindow popupWindow = this.f132757a;
            if (popupWindow != null && popupWindow.isShowing()) {
                this.f132757a.dismiss();
            }
            if (!C17351f.m67383s(this.f132758b)) {
                C35158d.m139525j(this.f132759c, this.f132758b);
                NBSActionInstrumentation.onClickEventExit();
            } else {
                C6518a.m23605j(this.f132759c, C8207R.string.attachment_forbidedownload_tip).m23623s();
                NBSActionInstrumentation.onClickEventExit();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: jk.d$b */
    public class b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f132760a;

        /* renamed from: b */
        public final /* synthetic */ Attachment f132761b;

        /* renamed from: c */
        public final /* synthetic */ Context f132762c;

        public b(final PopupWindow val$pw, final Attachment val$attachment, final Context val$context) {
            this.f132760a = val$pw;
            this.f132761b = val$attachment;
            this.f132762c = val$context;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            PopupWindow popupWindow = this.f132760a;
            if (popupWindow != null && popupWindow.isShowing()) {
                this.f132760a.dismiss();
            }
            if (C17351f.m67383s(this.f132761b)) {
                C6518a.m23605j(this.f132762c, C8207R.string.attachment_forbidedownload_tip).m23623s();
                NBSActionInstrumentation.onClickEventExit();
            } else {
                C35158d.m139521f(this.f132762c, this.f132761b);
                NBSActionInstrumentation.onClickEventExit();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: jk.d$c */
    public class c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f132763a;

        /* renamed from: b */
        public final /* synthetic */ Attachment f132764b;

        /* renamed from: c */
        public final /* synthetic */ Context f132765c;

        public c(final PopupWindow val$pw, final Attachment val$attachment, final Context val$context) {
            this.f132763a = val$pw;
            this.f132764b = val$attachment;
            this.f132765c = val$context;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            PopupWindow popupWindow = this.f132763a;
            if (popupWindow != null && popupWindow.isShowing()) {
                this.f132763a.dismiss();
            }
            if (C17351f.m67383s(this.f132764b)) {
                C6518a.m23605j(this.f132765c, C8207R.string.attachment_forbidedownload_tip).m23623s();
                NBSActionInstrumentation.onClickEventExit();
            } else {
                C35158d.m139519d(this.f132765c, this.f132764b);
                NBSActionInstrumentation.onClickEventExit();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: jk.d$d */
    public class d implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f132766a;

        /* renamed from: b */
        public final /* synthetic */ Context f132767b;

        /* renamed from: c */
        public final /* synthetic */ Attachment f132768c;

        public d(final PopupWindow val$pw, final Context val$context, final Attachment val$attachment) {
            this.f132766a = val$pw;
            this.f132767b = val$context;
            this.f132768c = val$attachment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            PopupWindow popupWindow = this.f132766a;
            if (popupWindow != null && popupWindow.isShowing()) {
                this.f132766a.dismiss();
            }
            C35158d.m139524i(this.f132767b, this.f132768c);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: jk.d$e */
    public class e implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f132769a;

        /* renamed from: b */
        public final /* synthetic */ Context f132770b;

        /* renamed from: c */
        public final /* synthetic */ NoticeInfo f132771c;

        public e(final PopupWindow val$pw, final Context val$context, final NoticeInfo val$noticeInfo) {
            this.f132769a = val$pw;
            this.f132770b = val$context;
            this.f132771c = val$noticeInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            PopupWindow popupWindow = this.f132769a;
            if (popupWindow != null && popupWindow.isShowing()) {
                this.f132769a.dismiss();
            }
            C35158d.m139527l(this.f132770b, this.f132771c);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: jk.d$f */
    public class f implements C10365p.a {

        /* renamed from: a */
        public final /* synthetic */ Context f132772a;

        /* renamed from: b */
        public final /* synthetic */ Attachment f132773b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: jk.d$f$a */
        public class a implements C10400s.h0 {
            public a() {
            }

            @Override // com.chaoxing.mobile.clouddisk.C10400s.h0
            /* renamed from: a */
            public void mo34947a(int code, String message) {
                C6518a.m23606k(f.this.f132772a, message).m23623s();
            }
        }

        public f(final Context val$context, final Attachment val$attachment) {
            this.f132772a = val$context;
            this.f132773b = val$attachment;
        }

        @Override // com.chaoxing.mobile.clouddisk.C10365p.a
        /* renamed from: a */
        public void mo34946a(CloudDiskFile1 chooseFolder, CloudDiskFile1 rootFolder) {
            C10400s.m39658n(this.f132772a).m39680s(this.f132772a, this.f132773b, chooseFolder, chooseFolder, new a());
        }

        @Override // com.chaoxing.mobile.clouddisk.C10365p.a
        public void onCancel() {
        }
    }

    /* renamed from: c */
    public static boolean m139518c(Attachment attachment) {
        if (attachment == null) {
            return false;
        }
        int attachmentType = attachment.getAttachmentType();
        if (attachmentType != 26 || attachment.getAtt_voice() == null) {
            return attachmentType == 18 && C10355f0.m39454M(attachment);
        }
        return true;
    }

    /* renamed from: d */
    public static void m139519d(Context context, Attachment attachment) {
        m139520e(context, attachment, false);
    }

    /* renamed from: g */
    public static PopupWindow m139522g(NoticeInfo noticeInfo, View view, Attachment attachment, int y11, Context context, boolean showReport) {
        Attachment attachmentM156009a;
        try {
            if (!C26119y.m106919e0(context) && attachment != null && y11 >= 0 && attachment.getAttachmentType() != 19) {
                if (attachment.getAttachmentType() == 26) {
                    if (C26117w.m106867s(attachment.getAtt_voice().getObjectId2()) && C26117w.m106867s(attachment.getAtt_voice().getObjectId())) {
                        return null;
                    }
                } else if (attachment.getAttachmentType() == 29) {
                    if (C26117w.m106867s(attachment.getAtt_video().getObjectId2()) && C26117w.m106867s(attachment.getAtt_video().getObjectId())) {
                        return null;
                    }
                } else if (attachment.getAttachmentType() == 39 && (attachment.getAtt_book().getBookType() == 4 || attachment.getAtt_book().getBookType() == 5 || attachment.getAtt_book().getBookType() == 6)) {
                    C6518a.m23606k(context, "不支持转发").m23623s();
                    return null;
                }
                if (attachment.getAttachmentType() != 51) {
                    return m139526k(noticeInfo, view, attachment, y11, context, showReport);
                }
                AttNoteVideo att_noteVideo = attachment.getAtt_noteVideo();
                if (att_noteVideo != null) {
                    String subObjectJsonString = att_noteVideo.getSubObjectJsonString();
                    if (!C26117w.m106867s(subObjectJsonString) && (attachmentM156009a = C37914j.m156009a(subObjectJsonString)) != null) {
                        return m139526k(noticeInfo, view, attachmentM156009a, y11, context, showReport);
                    }
                }
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        return null;
    }

    /* renamed from: k */
    public static PopupWindow m139526k(NoticeInfo noticeInfo, View rootview, Attachment attachment, int y11, Context context, boolean showReport) {
        TextView textView;
        try {
            if (C26119y.m106919e0(context)) {
                return null;
            }
            int attachmentType = attachment.getAttachmentType();
            ArrayList arrayList = new ArrayList();
            arrayList.add(PopupItemButton.BUTTON_COPY);
            arrayList.add(PopupItemButton.BUTTON_FORWARD);
            if (attachmentType == 18 || attachmentType == 26 || attachmentType == 29) {
                arrayList.add(PopupItemButton.BUTTON_SAVE_TO_CLOUD);
            }
            if (attachmentType == 18) {
                arrayList.add(PopupItemButton.BUTTON_BATCH_EDIT);
            }
            if (showReport && m139518c(attachment)) {
                arrayList.add(PopupItemButton.BUTTON_REPORT);
            }
            View viewInflate = LayoutInflater.from(context).inflate(C8207R.layout.pw_toolbar_1_notice, (ViewGroup) null);
            LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(C8207R.id.llItems);
            PopupWindow popupWindow = new PopupWindow(viewInflate, -2, -2, true);
            popupWindow.setBackgroundDrawable(new ColorDrawable(context.getResources().getColor(R.color.transparent)));
            popupWindow.setOutsideTouchable(true);
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                PopupItemButton popupItemButton = (PopupItemButton) arrayList.get(i11);
                if (i11 == 0) {
                    textView = (TextView) viewInflate.findViewById(C8207R.id.tv1);
                } else {
                    View viewInflate2 = LayoutInflater.from(context).inflate(C8207R.layout.pw_toolbar_item_notice, (ViewGroup) null);
                    TextView textView2 = (TextView) viewInflate2.findViewById(C8207R.id.tv2);
                    linearLayout.addView(viewInflate2);
                    textView = textView2;
                }
                int i12 = g.f132775a[popupItemButton.ordinal()];
                if (i12 == 1) {
                    textView.setText(C8207R.string.save_to_cloud);
                    textView.setOnClickListener(new a(popupWindow, attachment, context));
                } else if (i12 == 2) {
                    textView.setText(C8207R.string.forward_shard);
                    textView.setOnClickListener(new b(popupWindow, attachment, context));
                } else if (i12 == 3) {
                    textView.setText(C8207R.string.topiclist_code_Copy);
                    textView.setOnClickListener(new c(popupWindow, attachment, context));
                } else if (i12 == 4) {
                    textView.setText(C8207R.string.topic_Report);
                    textView.setOnClickListener(new d(popupWindow, context, attachment));
                } else if (i12 == 5) {
                    textView.setText(C8207R.string.common_batch_edit);
                    textView.setOnClickListener(new e(popupWindow, context, noticeInfo));
                }
            }
            popupWindow.showAtLocation(rootview, 49, 0, y11);
            C6778g.m24682d().m24684b(popupWindow);
            return popupWindow;
        } catch (Throwable th2) {
            th2.printStackTrace();
            return null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: jk.d$g */
    public static /* synthetic */ class g {

        /* renamed from: a */
        public static final /* synthetic */ int[] f132775a;

        static {
            int[] iArr = new int[PopupItemButton.values().length];
            f132775a = iArr;
            try {
                iArr[PopupItemButton.BUTTON_SAVE_TO_CLOUD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f132775a[PopupItemButton.BUTTON_FORWARD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f132775a[PopupItemButton.BUTTON_COPY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f132775a[PopupItemButton.BUTTON_REPORT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f132775a[PopupItemButton.BUTTON_BATCH_EDIT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* renamed from: h */
    public static void m139523h(Context context, String type, String sourceIdstr, String sourceContent) {
        Intent intent = new Intent(context, (Class<?>) GroupReportActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("uid", AccountManager.m97946E().m97969F().getUid());
        bundle.putString("puid", AccountManager.m97946E().m97969F().getPuid());
        bundle.putString("type", type);
        bundle.putString("sourceIdstr", sourceIdstr);
        bundle.putString("sourceContent", sourceContent);
        intent.putExtra("args", bundle);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    /* renamed from: j */
    public static void m139525j(Context context, final Attachment attachment) {
        C10365p.m39541a(context, new f(context, attachment));
    }

    /* renamed from: l */
    public static void m139527l(Context context, NoticeInfo info) {
        Intent intent = new Intent(context, (Class<?>) NoticeBatchEditActivity.class);
        if (info != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<Attachment> it = info.getList_attachment().iterator();
            while (it.hasNext()) {
                Attachment next = it.next();
                if (next.getAttachmentType() == 18) {
                    arrayList.add(next);
                }
            }
            C12265d.m47318b().m47322e("NoticeCloudAttachments", arrayList);
        }
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    /* renamed from: e */
    public static void m139520e(Context context, Attachment attachment, boolean isBatch) {
        C32778a.m133243c(context).m133251i(ClipData.newPlainText("attachment", "不支持在此处粘贴附件"));
        C40809b c40809bM165757d = C40809b.m165757d();
        C40808a c40808aM165747f = C40808a.m165747f(C40262a.m163454g(attachment));
        c40808aM165747f.m165755i("attachment");
        if (isBatch) {
            c40809bM165757d.m165766j(c40808aM165747f);
        } else {
            c40809bM165757d.m165765i(c40808aM165747f);
        }
        C6518a.m23605j(context, C8207R.string.copy_success_tip).m23623s();
    }

    /* renamed from: f */
    public static void m139521f(Context context, Attachment attachment) {
        LiveStatus liveStatus;
        AttChatCourse att_chat_course = attachment.getAtt_chat_course();
        if (att_chat_course != null && att_chat_course.getType() == 4 && ((liveStatus = (LiveStatus) att_chat_course.getLiveStatus(LiveStatus.class)) == null || liveStatus.getForward() == 0)) {
            C6518a.m23606k(context, "该直播不允许转发").m23623s();
            return;
        }
        SourceData sourceData = new SourceData();
        sourceData.setSourceType(9);
        sourceData.setChatAttachment(attachment);
        C13449m.m51823M(context, sourceData);
    }

    /* renamed from: i */
    public static void m139524i(Context context, Attachment attachment) {
        String objectId;
        if (attachment.getAttachmentType() == 26) {
            objectId = attachment.getAtt_voice().getObjectId2();
        } else {
            objectId = attachment.getAtt_clouddisk().getObjectId();
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("puid", AccountManager.m97946E().m97969F().getPuid());
            jSONObject.put("objectid", objectId);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        m139523h(context, "recording", objectId, jSONObject.toString());
    }
}
