package ne;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LifecycleOwner;
import bw.C3030c;
import com.chaoxing.android.media.audioplayer.Audio;
import com.chaoxing.android.media.audioplayer.CxAudioPlayer;
import com.chaoxing.android.media.audioplayer.InterfaceC6366c;
import com.chaoxing.android.media.audioplayer.InterfaceC6367d;
import com.chaoxing.android.media.audioplayer.InterfaceC6376m;
import com.chaoxing.android.media.audioplayer.PlayException;
import com.chaoxing.android.media.audioplayer.p210ui.C6414o;
import com.chaoxing.android.media.audioplayer.p210ui.InterfaceC6418t;
import com.chaoxing.android.util.C6513c;
import com.chaoxing.android.util.StorageUnit;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.DialogC8106g;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.AttVoice;
import com.chaoxing.mobile.chat.manager.VoiceCallManager;
import com.chaoxing.mobile.clouddisk.CloudVideoObject;
import com.chaoxing.mobile.clouddisk.bean.CloudMediaResponse;
import com.chaoxing.mobile.note.bean.FileRelation;
import com.chaoxing.mobile.note.dao.C17333e;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.util.C26107m;
import com.fanzhou.util.C26117w;
import de.C32522f;
import ga.C33328b;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArraySet;
import org.apache.http.HttpHeaders;
import org.json.JSONObject;
import p011aa.C0117a;
import p047bk.C2987b;
import p1119yd.C41628a;
import p541ea.C32795a;
import p678j9.C35095f;
import p716kf.C35305a;
import p716kf.C35308d;
import p716kf.C35309e;
import p961t9.C40262a;
import p987uf.C40506e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ne.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C37911g {

    /* renamed from: i */
    public static final String f139950i = "AttachmentAudioPlayerHelper";

    /* renamed from: j */
    public static volatile C37911g f139951j;

    /* renamed from: a */
    public final Context f139952a;

    /* renamed from: b */
    public final C6414o f139953b;

    /* renamed from: c */
    public final Handler f139954c = new Handler(Looper.getMainLooper());

    /* renamed from: d */
    public List<Attachment> f139955d = new ArrayList();

    /* renamed from: e */
    public final Set<InterfaceC6418t> f139956e = new CopyOnWriteArraySet();

    /* renamed from: f */
    public final Set<InterfaceC6376m> f139957f = new CopyOnWriteArraySet();

    /* renamed from: g */
    public final InterfaceC6418t f139958g;

    /* renamed from: h */
    public final InterfaceC6376m f139959h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ne.g$a */
    public class a implements InterfaceC6367d {
        public a() {
        }

        @Override // com.chaoxing.android.media.audioplayer.InterfaceC6367d
        @NonNull
        /* renamed from: a */
        public InterfaceC6366c mo23161a(@NonNull Audio audio) {
            return new e(C37911g.this.f139952a, audio);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ne.g$b */
    public class b implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Activity f139961a;

        public b(final Activity val$activity) {
            this.f139961a = val$activity;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            this.f139961a.startActivity(C33328b.m135102b(this.f139961a));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ne.g$c */
    public class c implements InterfaceC6418t {
        public c() {
        }

        @Override // com.chaoxing.android.media.audioplayer.p210ui.InterfaceC6418t
        /* renamed from: a */
        public void mo23312a(C6414o client, int state) {
            Iterator it = C37911g.this.f139956e.iterator();
            while (it.hasNext()) {
                ((InterfaceC6418t) it.next()).mo23312a(client, state);
            }
            if (state == 0) {
                C37911g.this.f139955d.clear();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ne.g$d */
    public class d implements InterfaceC6376m {
        public d() {
        }

        @Override // com.chaoxing.android.media.audioplayer.InterfaceC6376m
        /* renamed from: a */
        public void mo23174a(@NonNull CxAudioPlayer player, int index, @NonNull Audio audio, int position, int duration) {
            Iterator it = C37911g.this.f139957f.iterator();
            while (it.hasNext()) {
                ((InterfaceC6376m) it.next()).mo23174a(player, index, audio, position, duration);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ne.g$e */
    public static class e implements InterfaceC6366c {

        /* renamed from: a */
        public final Context f139965a;

        /* renamed from: b */
        public final Audio f139966b;

        @Override // com.chaoxing.android.media.audioplayer.InterfaceC6366c
        @Nullable
        public Uri execute() throws Exception {
            Attachment attachment = (Attachment) this.f139966b.getObject();
            AttVoice att_voice = attachment.getAtt_voice();
            if (C0117a.m583e(att_voice.getObjectId2())) {
                String local_Path = att_voice.getLocal_Path();
                if (!C0117a.m583e(local_Path)) {
                    File file = new File(local_Path);
                    if (file.exists()) {
                        return Uri.fromFile(file);
                    }
                    throw new PlayException("暂时无法播放，请稍后再试!");
                }
                JSONObject jSONObject = new JSONObject(C35095f.m139230l(C21883s.m87231r5(att_voice.getObjectId())).m139277n().m139179k());
                if (jSONObject.optInt("result") != 1) {
                    String strOptString = jSONObject.optString("errorMsg");
                    throw new PlayException(C26117w.m106865q(strOptString) ? "暂时无法播放，请稍后再试!" : strOptString);
                }
                String strOptString2 = jSONObject.optString("msg");
                if (C0117a.m582d(strOptString2)) {
                    throw new PlayException("暂时无法播放，请稍后再试!");
                }
                Uri uriM155923s = C37911g.m155923s(this.f139965a, C37911g.m155922r(this.f139965a, attachment.getAtt_voice().getObjectId(), strOptString2));
                return uriM155923s == null ? Uri.parse(strOptString2) : uriM155923s;
            }
            C35309e.m140620e().m140628k(att_voice.getIsMirror());
            C35309e.m140620e().m140627j(att_voice.getFid());
            try {
                CloudMediaResponse cloudMediaResponse = (CloudMediaResponse) C40262a.m163448a(C35095f.m139230l(C35305a.m140477h(att_voice.getIsMirror() == 1 ? C2987b.m4497r(att_voice.getFid(), att_voice.getIsMirror(), att_voice.getMirrorConfig()) : "", AccountManager.m97946E().m97969F().getPuid(), "", att_voice.getObjectId2())).m139278o().m139190c(new C35308d()).m139209v().m139179k(), CloudMediaResponse.class);
                if (!cloudMediaResponse.getResult()) {
                    String msg = cloudMediaResponse.getMsg();
                    throw new PlayException(C26117w.m106865q(msg) ? "暂时无法播放，请稍后再试!" : msg);
                }
                boolean zM582d = C0117a.m582d(cloudMediaResponse.getData().getHd());
                CloudVideoObject data = cloudMediaResponse.getData();
                String sd2 = zM582d ? data.getSd() : data.getHd();
                if (C26117w.m106865q(sd2)) {
                    throw new PlayException("暂时无法播放，请稍后再试!");
                }
                Uri uriM155923s2 = C37911g.m155923s(this.f139965a, C37911g.m155922r(this.f139965a, attachment.getAtt_voice().getObjectId2(), sd2));
                return uriM155923s2 == null ? Uri.parse(sd2) : uriM155923s2;
            } catch (Exception e11) {
                e11.printStackTrace();
                throw new PlayException("获取播放地址失败（" + C41628a.m168537a(e11) + "）");
            }
        }

        public e(@NonNull Context context, @NonNull Audio audio) {
            this.f139965a = context.getApplicationContext();
            this.f139966b = audio;
        }
    }

    /* renamed from: s */
    public static Uri m155923s(Context appContext, FileRelation relation) {
        if (relation == null) {
            return null;
        }
        if (!C0117a.m582d(relation.getLocalUri())) {
            Uri uri = Uri.parse(relation.getLocalUri());
            if (C40506e.m164895d(appContext, uri)) {
                return uri;
            }
        }
        if (!C0117a.m582d(relation.getUrl())) {
            String strM4704m = C3030c.m4704m(relation.getUrl());
            if (!C0117a.m582d(strM4704m)) {
                File file = new File(strM4704m);
                if (file.exists()) {
                    return Uri.fromFile(file);
                }
            }
        }
        return null;
    }

    /* renamed from: t */
    public boolean m155933t(Attachment attachment) {
        Audio audioM23057F;
        if (attachment == null || attachment.getAttachmentType() != 26 || this.f139953b.m23289G() || (audioM23057F = this.f139953b.m23292J().m23057F()) == null) {
            return false;
        }
        return m155934u(attachment, (Attachment) audioM23057F.getObject());
    }

    /* renamed from: x */
    public void m155937x(Activity activity, List<Attachment> attachmentList, int playIndex) {
        m155938y(activity, attachmentList, playIndex, 0);
    }

    /* renamed from: D */
    public static C37911g m155910D(Context context) {
        if (f139951j == null) {
            synchronized (C37911g.class) {
                try {
                    if (f139951j == null) {
                        f139951j = new C37911g(context);
                    }
                } finally {
                }
            }
        }
        return f139951j;
    }

    /* renamed from: b */
    public static /* synthetic */ void m155912b(C37911g c37911g, InterfaceC6376m interfaceC6376m) {
        if (!c37911g.f139957f.contains(interfaceC6376m) || c37911g.f139953b.m23289G()) {
            return;
        }
        CxAudioPlayer cxAudioPlayerM23292J = c37911g.f139953b.m23292J();
        int iM23058G = cxAudioPlayerM23292J.m23058G();
        Audio audioM23057F = cxAudioPlayerM23292J.m23057F();
        if (iM23058G < 0 || audioM23057F == null) {
            return;
        }
        interfaceC6376m.mo23174a(cxAudioPlayerM23292J, iM23058G, audioM23057F, cxAudioPlayerM23292J.m23052A(), cxAudioPlayerM23292J.m23054C());
    }

    /* renamed from: c */
    public static /* synthetic */ void m155913c(C37911g c37911g, InterfaceC6418t interfaceC6418t) {
        if (!c37911g.f139956e.contains(interfaceC6418t) || c37911g.f139953b.m23289G()) {
            return;
        }
        C6414o c6414o = c37911g.f139953b;
        interfaceC6418t.mo23312a(c6414o, c6414o.m23285C());
    }

    /* renamed from: d */
    public static /* synthetic */ void m155914d(C37911g c37911g, InterfaceC6376m interfaceC6376m) {
        if (!c37911g.f139957f.contains(interfaceC6376m) || c37911g.f139953b.m23289G()) {
            return;
        }
        CxAudioPlayer cxAudioPlayerM23292J = c37911g.f139953b.m23292J();
        int iM23058G = cxAudioPlayerM23292J.m23058G();
        Audio audioM23057F = cxAudioPlayerM23292J.m23057F();
        if (iM23058G < 0 || audioM23057F == null) {
            return;
        }
        interfaceC6376m.mo23174a(cxAudioPlayerM23292J, iM23058G, audioM23057F, cxAudioPlayerM23292J.m23052A(), cxAudioPlayerM23292J.m23054C());
    }

    /* renamed from: e */
    public static /* synthetic */ void m155915e(C37911g c37911g, InterfaceC6418t interfaceC6418t) {
        if (!c37911g.f139956e.contains(interfaceC6418t) || c37911g.f139953b.m23289G()) {
            return;
        }
        C6414o c6414o = c37911g.f139953b;
        interfaceC6418t.mo23312a(c6414o, c6414o.m23285C());
    }

    /* renamed from: A */
    public void m155924A(@NonNull InterfaceC6418t listener) {
        this.f139956e.remove(listener);
    }

    /* renamed from: B */
    public void m155925B(@NonNull InterfaceC6376m listener) {
        this.f139957f.remove(listener);
    }

    /* renamed from: C */
    public final void m155926C(Activity activity) {
        DialogC8106g dialogC8106g = new DialogC8106g(activity);
        dialogC8106g.m31017B("播放音频需要显示悬浮球，请开启悬浮窗权限");
        dialogC8106g.setCancelable(false);
        dialogC8106g.m31028M("去开启", new b(activity));
        dialogC8106g.m31021F(R.string.cancel, null);
        dialogC8106g.show();
    }

    /* renamed from: l */
    public void m155927l(@NonNull LifecycleOwner owner, @NonNull final InterfaceC6418t listener) {
        C6513c.m23591b(owner, this.f139956e, listener);
        this.f139954c.post(new Runnable() { // from class: ne.d
            @Override // java.lang.Runnable
            public final void run() {
                C37911g.m155913c(this.f139942a, listener);
            }
        });
    }

    /* renamed from: m */
    public void m155928m(@NonNull final InterfaceC6418t listener) {
        this.f139956e.add(listener);
        this.f139954c.post(new Runnable() { // from class: ne.b
            @Override // java.lang.Runnable
            public final void run() {
                C37911g.m155915e(this.f139938a, listener);
            }
        });
    }

    /* renamed from: n */
    public void m155929n(@NonNull LifecycleOwner owner, @NonNull final InterfaceC6376m listener) {
        C6513c.m23591b(owner, this.f139957f, listener);
        this.f139954c.post(new Runnable() { // from class: ne.c
            @Override // java.lang.Runnable
            public final void run() {
                C37911g.m155914d(this.f139940a, listener);
            }
        });
    }

    /* renamed from: o */
    public void m155930o(@NonNull final InterfaceC6376m listener) {
        this.f139957f.add(listener);
        this.f139954c.post(new Runnable() { // from class: ne.f
            @Override // java.lang.Runnable
            public final void run() {
                C37911g.m155912b(this.f139948a, listener);
            }
        });
    }

    @NonNull
    /* renamed from: q */
    public C6414o m155932q() {
        return this.f139953b;
    }

    /* renamed from: u */
    public final boolean m155934u(Attachment o12, Attachment o22) {
        if (o12 == o22) {
            return true;
        }
        if (o12 != null && o22 != null && o12.getAttachmentType() == 26 && o22.getAttachmentType() == 26) {
            AttVoice att_voice = o12.getAtt_voice();
            AttVoice att_voice2 = o22.getAtt_voice();
            if (att_voice != null && att_voice2 != null) {
                if (att_voice.getObjectId2() != null) {
                    return Objects.equals(att_voice.getObjectId2(), att_voice2.getObjectId2());
                }
                if (att_voice.getObjectId() != null) {
                    return Objects.equals(att_voice.getObjectId(), att_voice2.getObjectId());
                }
                if (att_voice.getLocal_Path() != null) {
                    return Objects.equals(att_voice.getLocal_Path(), att_voice2.getLocal_Path());
                }
            }
        }
        return false;
    }

    /* renamed from: v */
    public boolean m155935v(Attachment attachment) {
        if (!this.f139953b.m23289G() && this.f139955d.size() == 1) {
            return m155934u(attachment, this.f139955d.get(0));
        }
        return false;
    }

    /* renamed from: w */
    public boolean m155936w(List<Attachment> attachmentList) {
        if (this.f139953b.m23289G() || attachmentList == null || attachmentList.size() != this.f139955d.size()) {
            return false;
        }
        for (int i11 = 0; i11 < attachmentList.size(); i11++) {
            if (!m155934u(attachmentList.get(i11), this.f139955d.get(i11))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: z */
    public final void m155939z(List<Attachment> attachmentList, int playIndex, int seekTo) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        this.f139955d.clear();
        this.f139955d.addAll(attachmentList);
        ArrayList arrayList = new ArrayList();
        for (Attachment attachment : attachmentList) {
            AttVoice att_voice = attachment.getAtt_voice();
            Audio audio = new Audio();
            audio.setTitle(att_voice.getTitleEdited() != 0 ? att_voice.getFileTitle() : "无标题");
            audio.setDuration(att_voice.getVoiceLength() * 1000);
            audio.setObject(attachment);
            arrayList.add(audio);
        }
        HashMap map = new HashMap();
        map.put("User-Agent", C26107m.f100226a);
        map.put(HttpHeaders.ACCEPT_LANGUAGE, C32522f.m132397d());
        this.f139953b.m23290H(CxAudioPlayer.m23051r0(this.f139952a).m23148I(this.f139953b.m23283A()).m23151L(this.f139953b.m23288F()).m23153N(null).m23150K(arrayList, playIndex).m23147H(map).m23152M(seekTo).m23159y(this.f139959h).m23146G(new a()).m23142C());
    }

    public C37911g(Context context) {
        c cVar = new c();
        this.f139958g = cVar;
        this.f139959h = new d();
        this.f139952a = context.getApplicationContext();
        C6414o c6414o = new C6414o(context.getApplicationContext());
        this.f139953b = c6414o;
        c6414o.m23294L(cVar);
    }

    /* renamed from: a */
    public static /* synthetic */ void m155911a(C37911g c37911g, List list, int i11, int i12, DialogInterface dialogInterface, int i13) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        c37911g.getClass();
        dialogInterface.dismiss();
        c37911g.m155939z(list, i11, i12);
    }

    /* renamed from: r */
    public static FileRelation m155922r(Context context, String objectId, String url) {
        if (C26117w.m106867s(objectId)) {
            FileRelation fileRelation = new FileRelation();
            fileRelation.setUrl(url);
            fileRelation.setCrc(UUID.randomUUID().toString());
            return fileRelation;
        }
        FileRelation fileRelationM67162j = C17333e.m67158m(context).m67162j(objectId);
        if (fileRelationM67162j == null) {
            FileRelation fileRelation2 = new FileRelation();
            fileRelation2.setUrl(url);
            fileRelation2.setCrc(objectId);
            return fileRelation2;
        }
        return fileRelationM67162j;
    }

    /* renamed from: p */
    public final long m155931p(List<Attachment> playlist) {
        Iterator<Attachment> it = playlist.iterator();
        long fileLength = 0;
        while (it.hasNext()) {
            AttVoice att_voice = it.next().getAtt_voice();
            if (!C26117w.m106867s(att_voice.getObjectId()) || !C26117w.m106867s(att_voice.getObjectId2())) {
                fileLength += att_voice.getFileLength();
            }
        }
        return fileLength;
    }

    /* renamed from: y */
    public void m155938y(Activity activity, final List<Attachment> attachmentList, final int playIndex, final int seekTo) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        if (!C33328b.m135101a(activity)) {
            m155926C(activity);
            return;
        }
        if (VoiceCallManager.m32820i0()) {
            C6518a.m23605j(activity, C8207R.string.on_voice_call).m23623s();
            return;
        }
        if (attachmentList.isEmpty()) {
            C6518a.m23606k(activity, "播放列表为空").m23623s();
            return;
        }
        if (m155931p(attachmentList) > StorageUnit.MEGABYTES.toBytez(5L) && C32795a.m133331a(activity)) {
            DialogC8106g dialogC8106g = new DialogC8106g(activity);
            dialogC8106g.setTitle(activity.getString(C8207R.string.comment_reminder));
            dialogC8106g.m31017B(activity.getString(C8207R.string.network_not_wifi_hint));
            dialogC8106g.setCancelable(false);
            dialogC8106g.m31021F(C8207R.string.cancel, null);
            dialogC8106g.m31026K(C8207R.string.f26861ok, new DialogInterface.OnClickListener() { // from class: ne.e
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i11) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
                    C37911g.m155911a(this.f139944a, attachmentList, playIndex, seekTo, dialogInterface, i11);
                }
            });
            dialogC8106g.show();
            return;
        }
        m155939z(attachmentList, playIndex, seekTo);
    }
}
