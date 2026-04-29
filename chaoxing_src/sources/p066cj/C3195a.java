package p066cj;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.chaoxing.libhtmleditor.p215ui.NewCommonHtmlEditorFragment;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.bean.RemindBean;
import com.chaoxing.mobile.attachment.model.AttNote;
import com.chaoxing.mobile.attachment.model.AttNotice;
import com.chaoxing.mobile.attachment.model.AttTopic;
import com.chaoxing.mobile.chat.util.C10029n;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.forward.SourceData;
import com.chaoxing.mobile.group.p230ui.TopicBodyFragment;
import com.chaoxing.mobile.live.C16651j3;
import com.chaoxing.mobile.live.LiveParams;
import com.chaoxing.mobile.note.p238ui.ShowNoteActivity;
import com.chaoxing.mobile.notify.p239ui.NoticeBodyActivity;
import com.chaoxing.mobile.rklive.C21727k1;
import com.fanzhou.util.C26117w;
import hk.C33668q;
import ie.C33960f;
import mr.InterfaceC37804a;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: cj.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C3195a implements InterfaceC37804a {
    @Override // mr.InterfaceC37804a
    /* renamed from: b */
    public void mo5545b(Context context, String attachmentJsonString) {
        Attachment attachment;
        if (C33960f.m137134j(1000L) || C26117w.m106867s(attachmentJsonString) || (attachment = (Attachment) C41243d.m166798a().m107935r(attachmentJsonString, Attachment.class)) == null) {
            return;
        }
        int attachmentType = attachment.getAttachmentType();
        if (attachmentType == 1) {
            m5549f(context, attachment.getAtt_topic());
        } else if (attachmentType == 2) {
            m5550g(context, attachment.getAtt_note());
        } else {
            if (attachmentType != 8) {
                return;
            }
            m5548e(context, attachment.getAtt_notice());
        }
    }

    @Override // mr.InterfaceC37804a
    /* renamed from: c */
    public void mo5546c(Context context, RemindBean reminder) {
        SourceData sourceData = new SourceData();
        sourceData.setSourceType(27);
        sourceData.setReminder(reminder);
        C13449m.m51823M(context, sourceData);
    }

    /* renamed from: e */
    public final void m5548e(Context context, AttNotice att_notice) {
        if (att_notice == null) {
            return;
        }
        Intent intent = new Intent(context, (Class<?>) NoticeBodyActivity.class);
        Bundle bundle = new Bundle();
        bundle.putInt(C33668q.f128738h, att_notice.getId());
        bundle.putString("idCode", att_notice.getIdCode());
        intent.putExtras(bundle);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    /* renamed from: f */
    public final void m5549f(Context context, AttTopic att_topic) {
        if (att_topic == null) {
            return;
        }
        TopicBodyFragment.m59469zd(context, att_topic.getAtt_group().getId(), "", "", att_topic.getId());
    }

    /* renamed from: g */
    public final void m5550g(Context context, AttNote att_note) {
        if (att_note == null) {
            return;
        }
        Intent intent = new Intent(context, (Class<?>) ShowNoteActivity.class);
        intent.putExtra("notebookCid", att_note.getNoteBookCid());
        intent.putExtra("notebookName", att_note.getNoteBookName());
        intent.putExtra(NewCommonHtmlEditorFragment.f25548R1, att_note.isCooperateNote());
        intent.putExtra("noteId", att_note.getCid());
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    @Override // mr.InterfaceC37804a
    /* renamed from: a */
    public void mo5544a(Context context, String liveJson) {
        String liveTitle;
        LiveParams liveParams = (LiveParams) C41243d.m166798a().m107935r(liveJson, LiveParams.class);
        if (liveParams == null) {
            return;
        }
        if (liveParams.getIsYunShi() == 1) {
            C21727k1.m86033i(context, liveParams, liveParams.getLiveTitle());
            return;
        }
        if (TextUtils.isEmpty(liveParams.getLiveTitle())) {
            liveTitle = liveParams.getViewerName();
        } else {
            liveTitle = liveParams.getLiveTitle();
        }
        C16651j3.m64722p(context, liveJson, liveTitle);
    }

    @Override // mr.InterfaceC37804a
    /* renamed from: d */
    public void mo5547d(Context context, String localUrl) {
        C10029n.m38291b(context, localUrl);
    }
}
