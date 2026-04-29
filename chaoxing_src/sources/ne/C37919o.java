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
import bw.C3030c;
import com.chaoxing.android.media.audioplayer.Audio;
import com.chaoxing.android.media.audioplayer.CxAudioPlayer;
import com.chaoxing.android.media.audioplayer.InterfaceC6366c;
import com.chaoxing.android.media.audioplayer.InterfaceC6367d;
import com.chaoxing.android.media.audioplayer.InterfaceC6378o;
import com.chaoxing.android.media.audioplayer.PlayException;
import com.chaoxing.android.media.audioplayer.p210ui.C6414o;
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
import java.util.List;
import java.util.UUID;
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
/* renamed from: ne.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C37919o {

    /* renamed from: f */
    public static final String f139985f = "NoteReadAudioPlayerHelper";

    /* renamed from: g */
    public static volatile C37919o f139986g;

    /* renamed from: a */
    public final Context f139987a;

    /* renamed from: b */
    public final C6414o f139988b;

    /* renamed from: c */
    public final Handler f139989c = new Handler(Looper.getMainLooper());

    /* renamed from: d */
    public List<Audio> f139990d = new ArrayList();

    /* renamed from: e */
    public final InterfaceC6378o f139991e = new b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ne.o$a */
    public class a implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Activity f139992a;

        public a(final Activity val$activity) {
            this.f139992a = val$activity;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            this.f139992a.startActivity(C33328b.m135102b(this.f139992a));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ne.o$b */
    public class b implements InterfaceC6378o {
        public b() {
        }

        @Override // com.chaoxing.android.media.audioplayer.InterfaceC6378o
        /* renamed from: a */
        public void mo23176a(@NonNull CxAudioPlayer player) {
            C37919o.this.f139990d.clear();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ne.o$c */
    public class c implements InterfaceC6367d {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: ne.o$c$a */
        public class a implements InterfaceC6366c {

            /* renamed from: a */
            public final /* synthetic */ Audio f139996a;

            public a(final Audio val$audio) {
                this.f139996a = val$audio;
            }

            @Override // com.chaoxing.android.media.audioplayer.InterfaceC6366c
            @Nullable
            public Uri execute() throws Exception {
                Attachment attachment = (Attachment) this.f139996a.getObject();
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
                    Uri uriM156024h = C37919o.m156024h(C37919o.this.f139987a, C37919o.m156023g(C37919o.this.f139987a, attachment.getAtt_voice().getObjectId(), strOptString2));
                    return uriM156024h == null ? Uri.parse(strOptString2) : uriM156024h;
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
                    Uri uriM156024h2 = C37919o.m156024h(C37919o.this.f139987a, C37919o.m156023g(C37919o.this.f139987a, attachment.getAtt_voice().getObjectId2(), sd2));
                    return uriM156024h2 == null ? Uri.parse(sd2) : uriM156024h2;
                } catch (Exception e11) {
                    e11.printStackTrace();
                    throw new PlayException("获取播放地址失败（" + C41628a.m168537a(e11) + "）");
                }
            }
        }

        public c() {
        }

        public /* synthetic */ c(C37919o c37919o, a aVar) {
            this();
        }

        @Override // com.chaoxing.android.media.audioplayer.InterfaceC6367d
        @NonNull
        /* renamed from: a */
        public InterfaceC6366c mo23161a(@NonNull Audio audio) {
            return new a(audio);
        }
    }

    /* renamed from: h */
    public static Uri m156024h(Context appContext, FileRelation relation) {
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

    /* renamed from: j */
    public final boolean m156028j(Audio o12, Audio o22) {
        if (o12 == o22) {
            return true;
        }
        if (o12 != null && o22 != null) {
            if (C26117w.m106852d(o12.getId(), o22.getId())) {
                return true;
            }
            if (o12.getData() != null && o22.getData() != null && C26117w.m106852d(o12.getData().toString(), o22.getData().toString())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: m */
    public void m156031m(Activity activity, List<Audio> audioList, int playIndex) {
        m156032n(activity, audioList, playIndex, 0);
    }

    /* renamed from: q */
    public static C37919o m156025q(Context context) {
        if (f139986g == null) {
            synchronized (C37919o.class) {
                try {
                    if (f139986g == null) {
                        f139986g = new C37919o(context);
                    }
                } finally {
                }
            }
        }
        return f139986g;
    }

    @NonNull
    /* renamed from: f */
    public C6414o m156026f() {
        return this.f139988b;
    }

    /* renamed from: i */
    public boolean m156027i(Audio attachment) {
        if (this.f139988b.m23289G()) {
            return false;
        }
        return m156028j(attachment, this.f139988b.m23292J().m23057F());
    }

    /* renamed from: k */
    public boolean m156029k(Audio attachment) {
        if (!this.f139988b.m23289G() && this.f139990d.size() == 1) {
            return m156028j(attachment, this.f139990d.get(0));
        }
        return false;
    }

    /* renamed from: l */
    public boolean m156030l(List<Audio> attachmentList) {
        if (this.f139988b.m23289G() || attachmentList == null || attachmentList.size() != this.f139990d.size()) {
            return false;
        }
        for (int i11 = 0; i11 < attachmentList.size(); i11++) {
            if (!m156028j(attachmentList.get(i11), this.f139990d.get(i11))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: o */
    public final void m156033o(List<Audio> audioList, int playIndex, int seekTo) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        this.f139990d.clear();
        this.f139990d.addAll(audioList);
        HashMap map = new HashMap();
        map.put("User-Agent", C26107m.f100226a);
        map.put(HttpHeaders.ACCEPT_LANGUAGE, C32522f.m132397d());
        this.f139988b.m23290H(CxAudioPlayer.m23051r0(this.f139987a).m23153N(null).m23150K(audioList, playIndex).m23147H(map).m23152M(seekTo).m23148I(this.f139988b.m23283A()).m23151L(this.f139988b.m23288F()).m23146G(new c(this, null)).m23140A(this.f139991e).m23142C());
    }

    /* renamed from: p */
    public final void m156034p(Activity activity) {
        DialogC8106g dialogC8106g = new DialogC8106g(activity);
        dialogC8106g.m31017B("播放音频需要显示悬浮球，请开启悬浮窗权限");
        dialogC8106g.setCancelable(false);
        dialogC8106g.m31028M("去开启", new a(activity));
        dialogC8106g.m31021F(R.string.cancel, null);
        dialogC8106g.show();
    }

    public C37919o(Context context) {
        this.f139987a = context.getApplicationContext();
        this.f139988b = new C6414o(context.getApplicationContext());
    }

    /* renamed from: a */
    public static /* synthetic */ void m156018a(C37919o c37919o, List list, int i11, int i12, DialogInterface dialogInterface, int i13) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        c37919o.getClass();
        dialogInterface.dismiss();
        c37919o.m156033o(list, i11, i12);
    }

    /* renamed from: g */
    public static FileRelation m156023g(Context context, String objectId, String url) {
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

    /* renamed from: n */
    public void m156032n(Activity activity, final List<Audio> audioList, final int playIndex, final int seekTo) {
        if (!C33328b.m135101a(activity)) {
            m156034p(activity);
            return;
        }
        if (VoiceCallManager.m32820i0()) {
            C6518a.m23605j(activity, C8207R.string.on_voice_call).m23623s();
            return;
        }
        if (audioList.isEmpty()) {
            C6518a.m23606k(activity, "播放列表为空").m23623s();
            return;
        }
        if (0 > StorageUnit.MEGABYTES.toBytez(5L) && C32795a.m133331a(activity)) {
            DialogC8106g dialogC8106g = new DialogC8106g(activity);
            dialogC8106g.setTitle(activity.getString(C8207R.string.comment_reminder));
            dialogC8106g.m31017B(activity.getString(C8207R.string.network_not_wifi_hint));
            dialogC8106g.setCancelable(false);
            dialogC8106g.m31021F(C8207R.string.cancel, null);
            dialogC8106g.m31026K(C8207R.string.f26861ok, new DialogInterface.OnClickListener() { // from class: ne.n
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i11) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
                    C37919o.m156018a(this.f139981a, audioList, playIndex, seekTo, dialogInterface, i11);
                }
            });
            dialogC8106g.show();
            return;
        }
        m156033o(audioList, playIndex, seekTo);
    }
}
