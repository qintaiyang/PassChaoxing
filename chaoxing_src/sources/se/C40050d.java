package se;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.view.View;
import android.widget.TextView;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.callback.IAttVoiceManager;
import com.chaoxing.mobile.attachment.model.AttCloudDiskFile;
import com.chaoxing.mobile.attachment.model.AttNote;
import com.chaoxing.mobile.attachment.view.AttachmentView;
import com.chaoxing.mobile.chat.manager.C8740k3;
import com.chaoxing.mobile.chat.p217ui.LargeCourseMessageActivity;
import com.chaoxing.mobile.clouddisk.C10355f0;
import com.chaoxing.mobile.player.attachment.AttachmentVideoActivity;
import com.chaoxing.mobile.util.C22796u;
import com.chaoxing.mobile.webapp.preload.task.C23293a;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.mine.C24702w;
import com.chaoxing.webkit.WebLink;
import cu.C32300a;
import java.util.Objects;
import ne.C37905a;
import ne.C37913i;
import ne.InterfaceC37917m;
import p862pp.C39124d;
import p899qv.C39327a;
import pe.InterfaceC38980a;
import pe.InterfaceC38981b;
import pe.InterfaceC38984e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: se.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C40050d implements InterfaceC38980a {
    @Override // pe.InterfaceC38980a
    /* renamed from: d */
    public boolean mo156038d() {
        return C39327a.f143035m;
    }

    @Override // pe.InterfaceC38980a
    /* renamed from: f */
    public boolean mo156040f(Context currentContext) {
        return currentContext instanceof LargeCourseMessageActivity;
    }

    @Override // pe.InterfaceC38980a
    /* renamed from: g */
    public void mo156041g(Attachment attachment) {
        if (attachment == null || attachment.getAtt_note() == null) {
            return;
        }
        AttNote att_note = attachment.getAtt_note();
        if (!Objects.equals(AccountManager.m97946E().m97969F().getUid(), att_note.getCreatorId()) && !Objects.equals(AccountManager.m97946E().m97969F().getPuid(), att_note.getCreatorId())) {
            C39124d.m159282d().m159283b(new C23293a(att_note.getCid(), 0, att_note.isCooperateNote()));
        } else if (att_note.isCooperateNote()) {
            C39124d.m159282d().m159283b(new C23293a(att_note.getCid(), 0, att_note.isCooperateNote()));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001e  */
    @Override // pe.InterfaceC38980a
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo156042h(AttachmentView attView) {
        InterfaceC37917m interfaceC37917m;
        if (attView != null) {
            Object context = attView.getContext();
            if (context instanceof InterfaceC37917m) {
                interfaceC37917m = (InterfaceC37917m) context;
            } else if (context instanceof ContextWrapper) {
                Object baseContext = ((ContextWrapper) context).getBaseContext();
                interfaceC37917m = baseContext instanceof InterfaceC37917m ? (InterfaceC37917m) baseContext : null;
            }
            if (interfaceC37917m == null || !interfaceC37917m.mo60523e4()) {
                return;
            }
            View attTitleView = attView.getAttTitleView();
            if (attTitleView instanceof TextView) {
                TextView textView = (TextView) attTitleView;
                C22796u.m91480g(textView, textView.getText().toString());
            }
        }
    }

    @Override // pe.InterfaceC38980a
    /* renamed from: m */
    public void mo156047m(Context context, String url, String title, int useClientTool) {
        WebLink webLink = new WebLink();
        webLink.setUrl(url);
        webLink.setTitle(title);
        webLink.setToolbarType(useClientTool);
        C32300a.m131644a().m131646b().mo4595a(context, webLink);
    }

    @Override // pe.InterfaceC38980a
    /* renamed from: n */
    public void mo156048n(Context context, Attachment attachment) {
        Intent intent = new Intent(context, (Class<?>) AttachmentVideoActivity.class);
        intent.putExtra("videoAttachment", attachment);
        context.startActivity(intent);
    }

    @Override // pe.InterfaceC38980a
    /* renamed from: a */
    public int mo156035a(Context context, AttCloudDiskFile attCloudDiskFile) {
        return C10355f0.m39440D(context, attCloudDiskFile);
    }

    @Override // pe.InterfaceC38980a
    /* renamed from: b */
    public int mo156036b(String redPacketId) {
        return C8740k3.m33515a(C8104e.m30969l().m30979m()).m33516b(redPacketId);
    }

    @Override // pe.InterfaceC38980a
    /* renamed from: c */
    public void mo156037c(TextView textView, String content) {
        C22796u.m91479f(textView, content);
    }

    @Override // pe.InterfaceC38980a
    /* renamed from: e */
    public void mo156039e(Context context, Attachment attachment) {
        C37913i.m155997r(context, attachment);
    }

    @Override // pe.InterfaceC38980a
    /* renamed from: i */
    public void mo156043i(Context context, Attachment attachment) {
        C37913i.m155969b0(context, attachment);
    }

    @Override // pe.InterfaceC38980a
    /* renamed from: j */
    public IAttVoiceManager mo156044j() {
        return C40049c.m162783j();
    }

    @Override // pe.InterfaceC38980a
    /* renamed from: k */
    public boolean mo156045k(Attachment attachment) {
        return C10355f0.m39454M(attachment);
    }

    @Override // pe.InterfaceC38980a
    /* renamed from: l */
    public void mo156046l(Context context, Attachment attachment) {
        C37913i.m155942C(context, attachment);
    }

    @Override // pe.InterfaceC38980a
    /* renamed from: o */
    public void mo156049o(Context context, String uid, String puid) {
        Intent intentM101054a = C24702w.m101054a(context, puid);
        if (!Activity.class.isInstance(context)) {
            intentM101054a.addFlags(268435456);
        }
        context.startActivity(intentM101054a);
    }

    @Override // pe.InterfaceC38980a
    /* renamed from: p */
    public InterfaceC38981b mo156050p() {
        return C40047a.m162777a();
    }

    @Override // pe.InterfaceC38980a
    /* renamed from: q */
    public Attachment mo156051q(Attachment attCloudDiskFile) {
        return C37905a.m155908b(attCloudDiskFile);
    }

    @Override // pe.InterfaceC38980a
    /* renamed from: r */
    public InterfaceC38984e mo156052r() {
        return C40048b.m162779c();
    }
}
