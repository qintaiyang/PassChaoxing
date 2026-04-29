package com.chaoxing.mobile.librarys.common;

import ae.C0133a;
import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.lifecycle.GenericLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.chaoxing.android.media.audioplayer.Audio;
import com.chaoxing.android.media.audioplayer.CxAudioPlayer;
import com.chaoxing.android.media.audioplayer.InterfaceC6376m;
import com.chaoxing.android.media.audioplayer.p210ui.C6414o;
import com.chaoxing.android.media.audioplayer.p210ui.InterfaceC6418t;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.AttVideo;
import com.chaoxing.mobile.clouddisk.CloudVideoObject;
import com.chaoxing.mobile.clouddisk.bean.CloudMediaResponse;
import com.chaoxing.mobile.editor.bean.PlayVoiceAttachment;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.util.C26117w;
import de.C32535s;
import fj.InterfaceC33088a;
import fj.InterfaceC33091d;
import ge.AbstractC33340c;
import ie.C33960f;
import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import ne.C37911g;
import ne.C37923s;
import okhttp3.ResponseBody;
import p047bk.C2987b;
import p716kf.C35308d;
import p716kf.InterfaceC35306b;
import p990uj.InterfaceC40540w;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;
import retrofit2.InterfaceC39534f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class VoiceVedioCallBackImpl implements InterfaceC40540w {

    /* renamed from: b */
    public Context f58416b;

    /* renamed from: c */
    public final Set<InterfaceC33091d> f58417c = new LinkedHashSet();

    /* renamed from: d */
    public final Set<InterfaceC33088a> f58418d = new LinkedHashSet();

    /* renamed from: e */
    public final InterfaceC6418t f58419e;

    /* renamed from: f */
    public final InterfaceC6376m f58420f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.librarys.common.VoiceVedioCallBackImpl$a */
    public class C16357a implements InterfaceC6418t {
        public C16357a() {
        }

        @Override // com.chaoxing.android.media.audioplayer.p210ui.InterfaceC6418t
        /* renamed from: a */
        public void mo23312a(C6414o client, int state) {
            Iterator it = VoiceVedioCallBackImpl.this.f58417c.iterator();
            while (it.hasNext()) {
                ((InterfaceC33091d) it.next()).onChanged();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.librarys.common.VoiceVedioCallBackImpl$b */
    public class C16358b implements InterfaceC6376m {
        public C16358b() {
        }

        @Override // com.chaoxing.android.media.audioplayer.InterfaceC6376m
        /* renamed from: a */
        public void mo23174a(@NonNull CxAudioPlayer player, int index, @NonNull Audio audio, int position, int duration) {
            Iterator it = VoiceVedioCallBackImpl.this.f58418d.iterator();
            while (it.hasNext()) {
                ((InterfaceC33088a) it.next()).mo29675a((Attachment) audio.getObject(), position, duration);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.librarys.common.VoiceVedioCallBackImpl$c */
    public class C16359c implements InterfaceC39534f<CloudMediaResponse> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC40540w.b f58425a;

        public C16359c(final InterfaceC40540w.b val$loadUrlListener) {
            this.f58425a = val$loadUrlListener;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<CloudMediaResponse> call, Throwable t11) {
            InterfaceC40540w.b bVar = this.f58425a;
            if (bVar != null) {
                bVar.m164939b("获取音频地址出错！");
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<CloudMediaResponse> call, C39533e0<CloudMediaResponse> response) {
            if (response.m160417g()) {
                VoiceVedioCallBackImpl.this.m63180q(response, this.f58425a);
                return;
            }
            InterfaceC40540w.b bVar = this.f58425a;
            if (bVar != null) {
                bVar.m164939b("获取音频地址出错！");
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.librarys.common.VoiceVedioCallBackImpl$d */
    public class C16360d extends AbstractC33340c<CloudMediaResponse> {
        public C16360d() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CloudMediaResponse mo879a(ResponseBody responseBody) throws IOException {
            return (CloudMediaResponse) C0133a.m637b(responseBody.string(), CloudMediaResponse.class);
        }
    }

    @Override // p990uj.InterfaceC40540w
    /* renamed from: a */
    public void mo63167a(Attachment attachment) {
        if (attachment != null && C37911g.m155910D(this.f58416b).m155933t(attachment)) {
            C37911g.m155910D(this.f58416b).m155932q().m23295M();
        }
    }

    @Override // p990uj.InterfaceC40540w
    /* renamed from: b */
    public Attachment mo63168b() {
        if (C37911g.m155910D(this.f58416b).m155932q().m23289G()) {
            return null;
        }
        return (Attachment) C37911g.m155910D(this.f58416b).m155932q().m23292J().m23057F().getObject();
    }

    @Override // p990uj.InterfaceC40540w
    /* renamed from: c */
    public boolean mo63169c() {
        return C37911g.m155910D(this.f58416b).m155932q().m23289G();
    }

    @Override // p990uj.InterfaceC40540w
    @SuppressLint({"RestrictedApi"})
    /* renamed from: d */
    public void mo63170d(@NonNull LifecycleOwner owner, final InterfaceC33088a listener) {
        if (owner != null) {
            owner.getLifecycle().addObserver(new GenericLifecycleObserver() { // from class: com.chaoxing.mobile.librarys.common.VoiceVedioCallBackImpl.3
                @Override // androidx.lifecycle.LifecycleEventObserver
                public void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        VoiceVedioCallBackImpl.this.f58418d.remove(listener);
                    }
                }
            });
        }
        this.f58418d.add(listener);
    }

    @Override // p990uj.InterfaceC40540w
    /* renamed from: e */
    public void mo63171e(InterfaceC33088a listener) {
        this.f58418d.remove(listener);
    }

    @Override // p990uj.InterfaceC40540w
    /* renamed from: f */
    public void mo63172f(InterfaceC33091d listener) {
        this.f58417c.remove(listener);
    }

    @Override // p990uj.InterfaceC40540w
    /* renamed from: g */
    public int mo63173g(Attachment attachment) {
        if (C37911g.m155910D(this.f58416b).m155933t(attachment)) {
            return C37911g.m155910D(this.f58416b).m155932q().m23292J().m23064M() ? 1 : 2;
        }
        return 0;
    }

    @Override // p990uj.InterfaceC40540w
    /* renamed from: i */
    public void mo63175i(Attachment attachment) throws IllegalStateException {
        if (attachment != null && C37911g.m155910D(this.f58416b).m155933t(attachment)) {
            C37911g.m155910D(this.f58416b).m155932q().m23292J().m23066O();
        }
    }

    @Override // p990uj.InterfaceC40540w
    /* renamed from: j */
    public void mo63176j(Attachment attachment, long time) throws IllegalStateException {
        if (C37911g.m155910D(this.f58416b).m155933t(attachment)) {
            C37911g.m155910D(this.f58416b).m155932q().m23292J().m23082e0((int) (time * 1000));
        }
    }

    @Override // p990uj.InterfaceC40540w
    /* renamed from: l */
    public void mo63178l(InterfaceC33091d listener) {
        this.f58417c.add(listener);
    }

    public VoiceVedioCallBackImpl(Context context) {
        C16357a c16357a = new C16357a();
        this.f58419e = c16357a;
        C16358b c16358b = new C16358b();
        this.f58420f = c16358b;
        this.f58416b = context.getApplicationContext();
        C37911g.m155910D(context).m155928m(c16357a);
        C37911g.m155910D(context).m155930o(c16358b);
    }

    @Override // p990uj.InterfaceC40540w
    /* renamed from: h */
    public void mo63174h(Attachment attachment, InterfaceC40540w.b loadUrlListener) {
        m63179p(attachment, loadUrlListener);
    }

    @Override // p990uj.InterfaceC40540w
    /* renamed from: k */
    public List<PlayVoiceAttachment> mo63177k() {
        return C37923s.m156062b();
    }

    /* renamed from: p */
    public final void m63179p(Attachment mAttachment, InterfaceC40540w.b loadUrlListener) {
        AttVideo att_video = mAttachment.getAtt_video();
        int isMirror = att_video.getIsMirror();
        String mirrorConfig = att_video.getMirrorConfig();
        String fid = att_video.getFid();
        ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d(fid, isMirror, mirrorConfig)).m135176k(new C16360d()).m135168c(C2987b.m4497r(fid, isMirror, mirrorConfig)).m160426g(InterfaceC35306b.class)).m140551b0(AccountManager.m97946E().m97969F().getPuid(), "", att_video.getObjectId2()).mo160392i(new C16359c(loadUrlListener));
    }

    /* renamed from: q */
    public final void m63180q(C39533e0<CloudMediaResponse> response, InterfaceC40540w.b loadUrlListener) {
        CloudMediaResponse cloudMediaResponseM160413a = response.m160413a();
        if (cloudMediaResponseM160413a != null && cloudMediaResponseM160413a.getResult() && cloudMediaResponseM160413a.getData() != null) {
            CloudVideoObject data = cloudMediaResponseM160413a.getData();
            String hd2 = data.getHd();
            if (C33960f.m137129e(hd2)) {
                hd2 = data.getSd();
            }
            if (!C26117w.m106867s(hd2)) {
                if (loadUrlListener != null) {
                    loadUrlListener.m164938a(hd2);
                    return;
                }
                return;
            }
        }
        if (loadUrlListener != null) {
            loadUrlListener.m164939b("获取音频地址出错！");
        }
    }
}
