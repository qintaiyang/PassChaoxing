package se;

import ae.C0133a;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.media.audioplayer.p210ui.C6414o;
import com.chaoxing.android.media.audioplayer.p210ui.InterfaceC6418t;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.callback.IAttVoiceManager;
import com.chaoxing.mobile.attachment.model.AttVoice;
import com.chaoxing.mobile.attachment.view.ViewAttachmentNewVoice;
import com.chaoxing.mobile.chat.manager.C8700c4;
import com.chaoxing.mobile.clouddisk.CloudVideoObject;
import com.chaoxing.mobile.clouddisk.bean.CloudMediaResponse;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.dao.C17337i;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.screencast.ClassCastScreenManager;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32535s;
import ge.AbstractC33340c;
import ie.C33960f;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import ne.C37911g;
import okhttp3.ResponseBody;
import p047bk.C2987b;
import p716kf.C35308d;
import p716kf.InterfaceC35306b;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import pe.InterfaceC38986g;
import pe.InterfaceC38987h;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;
import retrofit2.InterfaceC39534f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: se.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C40049c implements IAttVoiceManager {

    /* renamed from: e */
    public static volatile C40049c f145980e;

    /* renamed from: a */
    public final Context f145981a;

    /* renamed from: b */
    public final HashSet<C40051e> f145982b = new HashSet<>();

    /* renamed from: c */
    public final Set<InterfaceC38987h> f145983c = new LinkedHashSet();

    /* renamed from: d */
    public final InterfaceC6418t f145984d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: se.c$a */
    public class a implements InterfaceC6418t {
        public a() {
        }

        @Override // com.chaoxing.android.media.audioplayer.p210ui.InterfaceC6418t
        /* renamed from: a */
        public void mo23312a(C6414o client, int state) {
            Iterator it = C40049c.this.f145983c.iterator();
            while (it.hasNext()) {
                ((InterfaceC38987h) it.next()).onChanged();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: se.c$b */
    public class b implements InterfaceC40498c<Object> {

        /* renamed from: a */
        public final /* synthetic */ String f145986a;

        /* renamed from: b */
        public final /* synthetic */ Attachment f145987b;

        public b(final String val$currentId, final Attachment val$attachmentVoice) {
            this.f145986a = val$currentId;
            this.f145987b = val$attachmentVoice;
        }

        @Override // p985ud.InterfaceC40498c
        public Object doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Note noteM67335w = C17337i.m67293t(C40049c.this.f145981a).m67335w(this.f145986a);
            if (noteM67335w != null) {
                ArrayList<Attachment> attachment = noteM67335w.getAttachment();
                Iterator<Attachment> it = attachment.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Attachment next = it.next();
                    if (this.f145987b.compareTo(next)) {
                        next.getAtt_voice().setFileTitle(this.f145987b.getAtt_voice().getFileTitle());
                        next.getAtt_voice().setTitleEdited(1);
                        noteM67335w.setAttachment(attachment);
                        C17337i.m67293t(C40049c.this.f145981a).m67295F(noteM67335w);
                        break;
                    }
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: se.c$c */
    public class c implements InterfaceC39534f<CloudMediaResponse> {

        /* renamed from: a */
        public final /* synthetic */ AttVoice f145989a;

        public c(final AttVoice val$attVoice) {
            this.f145989a = val$attVoice;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<CloudMediaResponse> call, C39533e0<CloudMediaResponse> response) {
            if (response.m160417g()) {
                C40049c.this.m162785p(response, this.f145989a);
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<CloudMediaResponse> call, Throwable t11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: se.c$d */
    public class d extends AbstractC33340c<CloudMediaResponse> {
        public d() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CloudMediaResponse mo879a(ResponseBody responseBody) throws IOException {
            return (CloudMediaResponse) C0133a.m637b(responseBody.string(), CloudMediaResponse.class);
        }
    }

    /* renamed from: j */
    public static C40049c m162783j() {
        if (f145980e == null) {
            synchronized (C40049c.class) {
                try {
                    if (f145980e == null) {
                        f145980e = new C40049c();
                    }
                } finally {
                }
            }
        }
        return f145980e;
    }

    @Override // com.chaoxing.mobile.attachment.callback.IAttVoiceManager
    /* renamed from: a */
    public int mo31786a(Attachment attachment, int from, String id2) {
        return C8700c4.m33018k(this.f145981a).m33026l(attachment, from, id2);
    }

    @Override // com.chaoxing.mobile.attachment.callback.IAttVoiceManager
    /* renamed from: b */
    public void mo31787b(Attachment attachment, String id2, int from) {
        C8700c4.m33018k(this.f145981a).m33029q(attachment, id2, from);
    }

    @Override // com.chaoxing.mobile.attachment.callback.IAttVoiceManager
    /* renamed from: d */
    public IAttVoiceManager.VoicePlayStatus mo31789d(Attachment attachmentVoice) {
        return C37911g.m155910D(this.f145981a).m155933t(attachmentVoice) ? C37911g.m155910D(this.f145981a).m155932q().m23292J().m23064M() ? IAttVoiceManager.VoicePlayStatus.PLAY : IAttVoiceManager.VoicePlayStatus.PAUSE : IAttVoiceManager.VoicePlayStatus.STOP;
    }

    @Override // com.chaoxing.mobile.attachment.callback.IAttVoiceManager
    /* renamed from: f */
    public void mo31790f(Attachment attachmentVoice) throws IllegalStateException {
        C37911g.m155910D(this.f145981a).m155932q().m23297O();
    }

    @Override // com.chaoxing.mobile.attachment.callback.IAttVoiceManager
    /* renamed from: h */
    public void mo31791h(InterfaceC38987h listener) {
        this.f145983c.add(listener);
    }

    @Override // com.chaoxing.mobile.attachment.callback.IAttVoiceManager
    /* renamed from: l */
    public void mo31792l(InterfaceC38986g listener) {
        C40051e c40051e = new C40051e(listener);
        this.f145982b.add(c40051e);
        C8700c4.m33018k(this.f145981a).m33025j(c40051e);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00a5  */
    @Override // com.chaoxing.mobile.attachment.callback.IAttVoiceManager
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo31793m(ViewAttachmentNewVoice view, Attachment attachmentVoice) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        if (C37911g.m155910D(this.f145981a).m155933t(attachmentVoice) && C37911g.m155910D(this.f145981a).m155932q().m23292J().m23064M()) {
            C37911g.m155910D(this.f145981a).m155932q().m23292J().m23066O();
            return;
        }
        if (ClassCastScreenManager.m101093h().m101129m() == 1) {
            m162784k(attachmentVoice);
            return;
        }
        ArrayList arrayList = new ArrayList();
        List<Attachment> playList = view.getPlayList();
        if (playList.isEmpty()) {
            playList.add(attachmentVoice);
        }
        int i11 = 0;
        for (int i12 = 0; i12 < playList.size(); i12++) {
            Attachment attachment = playList.get(i12);
            if (attachment.getAttachmentType() == 26) {
                arrayList.add(attachment);
                AttVoice att_voice = attachment.getAtt_voice();
                if (att_voice == null || att_voice.getObjectId2() == null) {
                    if (att_voice != null && att_voice.getObjectId() != null && Objects.equals(att_voice.getObjectId(), attachmentVoice.getAtt_voice().getObjectId())) {
                        i11 = i12;
                    }
                } else if (Objects.equals(att_voice.getObjectId2(), attachmentVoice.getAtt_voice().getObjectId2())) {
                }
            }
        }
        if (!C37911g.m155910D(this.f145981a).m155936w(arrayList)) {
            C37911g.m155910D(this.f145981a).m155937x((Activity) view.getContext(), arrayList, i11);
            return;
        }
        if (!C37911g.m155910D(this.f145981a).m155933t(attachmentVoice)) {
            C37911g.m155910D(this.f145981a).m155937x((Activity) view.getContext(), arrayList, i11);
        } else if (C37911g.m155910D(this.f145981a).m155932q().m23292J().m23064M()) {
            C37911g.m155910D(this.f145981a).m155932q().m23292J().m23066O();
        } else {
            C37911g.m155910D(this.f145981a).m155932q().m23292J().m23067P();
        }
    }

    @Override // com.chaoxing.mobile.attachment.callback.IAttVoiceManager
    /* renamed from: n */
    public void mo31794n(InterfaceC38986g listener) {
        Iterator<C40051e> it = this.f145982b.iterator();
        while (it.hasNext()) {
            C40051e next = it.next();
            if (next.m162787a() == listener) {
                it.remove();
                C8700c4.m33018k(this.f145981a).m33028p(next);
            }
        }
    }

    @Override // com.chaoxing.mobile.attachment.callback.IAttVoiceManager
    /* renamed from: o */
    public void mo31795o(InterfaceC38987h listener) {
        this.f145983c.remove(listener);
    }

    public C40049c() {
        a aVar = new a();
        this.f145984d = aVar;
        Application applicationM30979m = C8104e.m30969l().m30979m();
        this.f145981a = applicationM30979m;
        C37911g.m155910D(applicationM30979m).m155928m(aVar);
    }

    @Override // com.chaoxing.mobile.attachment.callback.IAttVoiceManager
    /* renamed from: c */
    public void mo31788c(String currentId, Attachment attachmentVoice) {
        C40496a.m164886b().mo31222a(new b(currentId, attachmentVoice)).execute();
    }

    /* renamed from: k */
    public final void m162784k(Attachment mAttachmentVoice) {
        AttVoice att_voice = mAttachmentVoice.getAtt_voice();
        if (att_voice == null) {
            C6335d.m22919d().m23008u().mo22935D("getVoiceUrl error");
            return;
        }
        int isMirror = att_voice.getIsMirror();
        String mirrorConfig = att_voice.getMirrorConfig();
        String fid = att_voice.getFid();
        ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d(fid, isMirror, mirrorConfig)).m135176k(new d()).m135168c(C2987b.m4497r(fid, isMirror, mirrorConfig)).m160426g(InterfaceC35306b.class)).m140551b0(AccountManager.m97946E().m97969F().getPuid(), "", att_voice.getObjectId2()).mo160392i(new c(att_voice));
    }

    /* renamed from: p */
    public final void m162785p(C39533e0<CloudMediaResponse> response, AttVoice data) {
        CloudMediaResponse cloudMediaResponseM160413a = response.m160413a();
        if (cloudMediaResponseM160413a != null && cloudMediaResponseM160413a.getResult()) {
            if (cloudMediaResponseM160413a.getData() != null) {
                CloudVideoObject data2 = cloudMediaResponseM160413a.getData();
                String hd2 = data2.getHd();
                if (C33960f.m137129e(hd2)) {
                    hd2 = data2.getSd();
                }
                if (C33960f.m137129e(hd2)) {
                    C6518a.m23606k(this.f145981a, "获取音频地址出错！").m23623s();
                    return;
                } else {
                    ClassCastScreenManager.m101093h().m101133q(this.f145981a, hd2, data.getFileTitle());
                    return;
                }
            }
            C6518a.m23606k(this.f145981a, "获取音频地址出错！").m23623s();
            return;
        }
        C6518a.m23606k(this.f145981a, "获取音频地址出错！").m23623s();
    }
}
