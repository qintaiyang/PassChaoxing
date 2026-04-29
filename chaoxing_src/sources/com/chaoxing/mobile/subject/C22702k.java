package com.chaoxing.mobile.subject;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.media.audioplayer.Audio;
import com.chaoxing.android.media.audioplayer.CxAudioPlayer;
import com.chaoxing.android.media.audioplayer.InterfaceC6366c;
import com.chaoxing.android.media.audioplayer.InterfaceC6367d;
import com.chaoxing.android.media.audioplayer.InterfaceC6372i;
import com.chaoxing.android.media.audioplayer.InterfaceC6374k;
import com.chaoxing.android.media.audioplayer.InterfaceC6376m;
import com.chaoxing.android.media.audioplayer.PlayException;
import com.chaoxing.android.media.audioplayer.p210ui.C6414o;
import com.chaoxing.android.media.audioplayer.p210ui.InterfaceC6415p;
import com.chaoxing.android.media.audioplayer.p210ui.InterfaceC6418t;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.DialogC8106g;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.subject.C22697f;
import com.chaoxing.mobile.subject.C22702k;
import com.chaoxing.mobile.subject.audioplayer.AudioContentResult;
import com.chaoxing.mobile.subject.audioplayer.AudioList;
import com.chaoxing.mobile.subject.audioplayer.ControlConfig;
import com.chaoxing.mobile.subject.audioplayer.PlayStatus;
import com.chaoxing.mobile.subject.audioplayer.SubjectAudioProfile;
import com.chaoxing.mobile.webapp.C23366y;
import com.fanzhou.util.C26107m;
import com.fanzhou.util.C26117w;
import de.C32522f;
import ga.C33328b;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.apache.http.HttpHeaders;
import org.json.JSONException;
import org.json.JSONObject;
import p011aa.C0117a;
import p1119yd.C41628a;
import p540e9.SharedPreferencesC32779b;
import p541ea.C32795a;
import p678j9.C35095f;
import p961t9.C40262a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.subject.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22702k {

    /* renamed from: i */
    public static final String f83840i = "SubjectAudioPlayerHelper";

    /* renamed from: j */
    public static volatile C22702k f83841j = null;

    /* renamed from: k */
    public static final String f83842k = "subject_audio_player";

    /* renamed from: l */
    public static final String f83843l = "loopMode";

    /* renamed from: m */
    public static final String f83844m = "position";

    /* renamed from: a */
    public final Context f83845a;

    /* renamed from: b */
    public final C6414o f83846b;

    /* renamed from: c */
    public AudioList f83847c;

    /* renamed from: d */
    public final InterfaceC6415p f83848d;

    /* renamed from: e */
    public final InterfaceC6418t f83849e;

    /* renamed from: f */
    public final InterfaceC6372i f83850f;

    /* renamed from: g */
    public final InterfaceC6376m f83851g;

    /* renamed from: h */
    public final InterfaceC6374k f83852h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.subject.k$a */
    public class a implements C22697f.b {
        public a() {
        }

        @Override // com.chaoxing.mobile.subject.C22697f.b
        /* renamed from: a */
        public void mo90930a(@Nullable String message, @Nullable Throwable tr2) {
            if (message != null) {
                message = "获取音频列表失败";
            }
            C6335d.m22919d().m23008u().mo22906d(C22702k.f83840i, message, tr2);
        }

        @Override // com.chaoxing.mobile.subject.C22697f.b
        /* renamed from: b */
        public void mo90931b(@NonNull String playerId, @NonNull List<SubjectAudioProfile> playlist) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
            C22702k.this.m90976x(playerId, playlist);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.subject.k$b */
    public class b implements InterfaceC6415p {
        public b() {
        }

        @Override // com.chaoxing.android.media.audioplayer.p210ui.InterfaceC6415p
        /* renamed from: a */
        public void mo23301a(C6414o client, Audio audio) {
            String sourceUrl = ((SubjectAudioProfile) audio.getObject()).getSourceUrl();
            if (sourceUrl != null) {
                C23366y.m93668b(C22702k.this.f83845a, sourceUrl);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.subject.k$c */
    public class c implements InterfaceC6418t {
        public c() {
        }

        @Override // com.chaoxing.android.media.audioplayer.p210ui.InterfaceC6418t
        /* renamed from: a */
        public void mo23312a(C6414o client, int state) {
            C22702k.this.m90973t(state);
            if (state == 0) {
                C22702k.this.f83847c = null;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.subject.k$d */
    public class d implements InterfaceC6372i {
        public d() {
        }

        @Override // com.chaoxing.android.media.audioplayer.InterfaceC6372i
        /* renamed from: a */
        public void mo23167a(@NonNull CxAudioPlayer player, int loopMode) {
            C22702k.m90964s(C22702k.this.f83845a, loopMode);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.subject.k$e */
    public class e implements InterfaceC6376m {
        public e() {
        }

        @Override // com.chaoxing.android.media.audioplayer.InterfaceC6376m
        /* renamed from: a */
        public void mo23174a(@NonNull CxAudioPlayer player, int index, @NonNull Audio audio, int position, int duration) {
            if (C22702k.this.f83847c == null || C22702k.this.f83847c.getRecordPosition() != 1) {
                return;
            }
            C22702k.m90963r(C22702k.this.f83845a, (SubjectAudioProfile) audio.getObject(), position);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.subject.k$f */
    public class f implements InterfaceC6374k {
        public f() {
        }

        @Override // com.chaoxing.android.media.audioplayer.InterfaceC6374k
        /* renamed from: c */
        public void mo23171c(@NonNull CxAudioPlayer player, int index, @NonNull Audio audio) {
            if (C22702k.this.f83847c == null || C22702k.this.f83847c.getRecordPosition() != 1) {
                return;
            }
            C22702k.m90963r(C22702k.this.f83845a, (SubjectAudioProfile) audio.getObject(), 0);
        }

        @Override // com.chaoxing.android.media.audioplayer.InterfaceC6374k
        /* renamed from: a */
        public void mo23169a(@NonNull CxAudioPlayer player, int index, @NonNull Audio audio) {
        }

        @Override // com.chaoxing.android.media.audioplayer.InterfaceC6374k
        /* renamed from: b */
        public void mo23170b(@NonNull CxAudioPlayer player, int index, @NonNull Audio audio) {
        }

        @Override // com.chaoxing.android.media.audioplayer.InterfaceC6374k
        /* renamed from: d */
        public void mo23172d(@NonNull CxAudioPlayer player, int index, @NonNull Audio audio) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.subject.k$g */
    public static class g implements InterfaceC6366c {

        /* renamed from: a */
        public final Audio f83859a;

        @Override // com.chaoxing.android.media.audioplayer.InterfaceC6366c
        @Nullable
        public Uri execute() throws Exception {
            String mediaInfoUrl = ((SubjectAudioProfile) this.f83859a.getObject()).getMediaInfoUrl();
            if (mediaInfoUrl == null) {
                throw new PlayException("获取播放地址失败（1001）");
            }
            try {
                AudioContentResult audioContentResult = (AudioContentResult) C40262a.m163448a(C35095f.m139230l(mediaInfoUrl).m139277n().m139179k(), AudioContentResult.class);
                if (audioContentResult.getResult() != 1) {
                    throw new PlayException(audioContentResult.getMsg());
                }
                if (audioContentResult.getData() == null || audioContentResult.getData().getMp3() == null) {
                    throw new PlayException("获取播放地址失败（1002）");
                }
                return Uri.parse(audioContentResult.getData().getMp3());
            } catch (Exception e11) {
                e11.printStackTrace();
                throw new PlayException("获取播放地址失败（" + C41628a.m168537a(e11) + "）");
            }
        }

        public g(@NonNull Audio audio) {
            this.f83859a = audio;
        }
    }

    /* renamed from: i */
    public static Map<String, String> m90960i() {
        HashMap map = new HashMap();
        map.put("User-Agent", C26107m.f100226a);
        map.put(HttpHeaders.ACCEPT_LANGUAGE, C32522f.m132397d());
        return map;
    }

    /* renamed from: k */
    public static int m90961k(@NonNull Context context, @NonNull SubjectAudioProfile audioProfile) {
        String string = SharedPreferencesC32779b.m133260k(context, f83842k).getString("position", null);
        if (string != null) {
            try {
                JSONObject jSONObject = new JSONObject(string);
                if (Objects.equals(jSONObject.optString("id"), audioProfile.getMediaId())) {
                    return jSONObject.optInt("position", 0);
                }
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
        return 0;
    }

    /* renamed from: l */
    public static int m90962l(@NonNull Context context) {
        int i11 = SharedPreferencesC32779b.m133260k(context, "AudioPlayer").getInt(f83843l, -1);
        if (i11 == -1) {
            return SharedPreferencesC32779b.m133260k(context, f83842k).getInt(f83843l, 0);
        }
        m90964s(context, i11);
        SharedPreferencesC32779b.m133260k(context, "AudioPlayer").edit().remove(f83843l).apply();
        return i11;
    }

    /* renamed from: r */
    public static void m90963r(Context context, SubjectAudioProfile audioProfile, int position) {
        if (position <= 0) {
            SharedPreferencesC32779b.m133260k(context, f83842k).edit().remove("position").apply();
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", audioProfile.getMediaId());
            jSONObject.put("position", position);
            SharedPreferencesC32779b.m133260k(context, f83842k).edit().putString("position", jSONObject.toString()).apply();
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: s */
    public static void m90964s(@NonNull Context context, int loopMode) {
        SharedPreferencesC32779b.m133260k(context, f83842k).edit().putInt(f83843l, loopMode).apply();
    }

    /* renamed from: w */
    public static List<Audio> m90965w(@NonNull List<SubjectAudioProfile> playlist) {
        ArrayList arrayList = new ArrayList();
        for (SubjectAudioProfile subjectAudioProfile : playlist) {
            Uri uri = !C26117w.m106865q(subjectAudioProfile.getMediaLocalPath()) ? Uri.parse(subjectAudioProfile.getMediaLocalPath()) : !C26117w.m106865q(subjectAudioProfile.getMediaPath()) ? Uri.parse(subjectAudioProfile.getMediaPath()) : null;
            Audio audio = new Audio();
            String mediaId = subjectAudioProfile.getMediaId();
            if (mediaId != null) {
                audio.setId(mediaId);
            }
            audio.setData(uri);
            audio.setTitle(subjectAudioProfile.getMediaTitle());
            audio.setDurationF(subjectAudioProfile.getDuration());
            audio.setObject(subjectAudioProfile);
            arrayList.add(audio);
        }
        return arrayList;
    }

    /* renamed from: y */
    public static C22702k m90966y(Context context) {
        if (f83841j == null) {
            synchronized (C22702k.class) {
                try {
                    if (f83841j == null) {
                        f83841j = new C22702k(context);
                    }
                } finally {
                }
            }
        }
        return f83841j;
    }

    /* renamed from: j */
    public C6414o m90967j() {
        return this.f83846b;
    }

    /* renamed from: m */
    public PlayStatus m90968m() {
        if (this.f83847c == null || this.f83846b.m23289G()) {
            return C22685a.m90923l(this.f83845a).m90924f();
        }
        CxAudioPlayer cxAudioPlayerM23292J = this.f83846b.m23292J();
        Audio audioM23057F = cxAudioPlayerM23292J.m23057F();
        return C22693b.m90946a(this.f83847c, audioM23057F != null ? ((SubjectAudioProfile) audioM23057F.getObject()).getMediaId() : null, cxAudioPlayerM23292J.m23064M(), cxAudioPlayerM23292J.m23055D());
    }

    /* renamed from: n */
    public final void m90969n() throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        List<Audio> listM90965w = m90965w(this.f83847c.getList());
        this.f83846b.m23290H(CxAudioPlayer.m23051r0(this.f83845a).m23153N(this.f83847c.getTitle()).m23150K(listM90965w, this.f83847c.getActiveIndex()).m23152M(this.f83847c.getRecordPosition() == 1 ? m90961k(this.f83845a, (SubjectAudioProfile) listM90965w.get(this.f83847c.getActiveIndex()).getObject()) : 0).m23147H(m90960i()).m23148I(m90962l(this.f83845a)).m23156v(this.f83850f).m23159y(this.f83851g).m23158x(this.f83852h).m23146G(new InterfaceC6367d() { // from class: com.chaoxing.mobile.subject.g
            @Override // com.chaoxing.android.media.audioplayer.InterfaceC6367d
            /* renamed from: a */
            public final InterfaceC6366c mo23161a(Audio audio) {
                return new C22702k.g(audio);
            }
        }).m23142C());
        String playlist = this.f83847c.getPlaylist();
        if (C0117a.m582d(playlist)) {
            return;
        }
        new C22697f(this.f83846b.m23292J().m23056E()).m90951d(playlist, new a());
    }

    /* renamed from: p */
    public void m90971p(PlayStatus status) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        if (status == null || this.f83846b.m23289G()) {
            C22685a.m90923l(this.f83845a).m90926h(status);
            return;
        }
        ControlConfig controlConfig = status.getControlConfig();
        if (controlConfig != null) {
            CxAudioPlayer cxAudioPlayerM23292J = this.f83846b.m23292J();
            if (controlConfig.getPlayState() != -1) {
                if (controlConfig.getPlayState() == 0) {
                    cxAudioPlayerM23292J.m23066O();
                } else if (controlConfig.getPlayState() == 1) {
                    if (!cxAudioPlayerM23292J.m23064M()) {
                        cxAudioPlayerM23292J.m23067P();
                    }
                } else if (controlConfig.getPlayState() == 2) {
                    cxAudioPlayerM23292J.m23104q0();
                }
            }
            int loopMode = controlConfig.getLoopMode();
            if (loopMode != -1) {
                if (loopMode == 0) {
                    this.f83846b.m23292J().m23090j0(0);
                } else if (loopMode == 1) {
                    this.f83846b.m23292J().m23090j0(1);
                } else if (loopMode == 2) {
                    this.f83846b.m23292J().m23090j0(2);
                }
            }
        }
    }

    /* renamed from: q */
    public final void m90972q(final Activity activity) {
        DialogC8106g dialogC8106g = new DialogC8106g(activity);
        dialogC8106g.m31017B("播放音频需要显示悬浮球，请开启悬浮窗权限");
        dialogC8106g.setCancelable(false);
        dialogC8106g.m31028M("去开启", new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.subject.h
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                Activity activity2 = activity;
                activity2.startActivity(C33328b.m135102b(activity2));
            }
        });
        dialogC8106g.m31021F(R.string.cancel, null);
        dialogC8106g.show();
    }

    /* renamed from: t */
    public void m90973t(int state) {
        int iM23055D;
        if (this.f83847c == null) {
            C22685a.m90923l(this.f83845a).m90927i(state);
            return;
        }
        if (this.f83846b.m23289G()) {
            iM23055D = 0;
        } else {
            Audio audioM23057F = this.f83846b.m23292J().m23057F();
            mediaId = audioM23057F != null ? ((SubjectAudioProfile) audioM23057F.getObject()).getMediaId() : null;
            iM23055D = this.f83846b.m23292J().m23055D();
        }
        C22693b.m90947b(this.f83845a, this.f83847c, mediaId, state, iM23055D);
    }

    /* renamed from: u */
    public final void m90974u(Activity activity) {
        DialogC8106g dialogC8106g = new DialogC8106g(activity);
        dialogC8106g.setTitle(activity.getString(C8207R.string.comment_reminder));
        dialogC8106g.m31017B(activity.getString(C8207R.string.network_not_wifi_hint));
        dialogC8106g.setCancelable(false);
        dialogC8106g.m31021F(C8207R.string.cancel, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.subject.i
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                C22702k.m90952a(this.f83838a, dialogInterface, i11);
            }
        });
        dialogC8106g.m31026K(C8207R.string.f26861ok, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.subject.j
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
                C22702k.m90954c(this.f83839a, dialogInterface, i11);
            }
        });
        dialogC8106g.show();
    }

    /* renamed from: v */
    public void m90975v() throws IllegalStateException {
        this.f83846b.m23297O();
        C22685a.m90923l(this.f83845a).m90928j();
    }

    /* renamed from: x */
    public final void m90976x(String playerId, List<SubjectAudioProfile> audioList) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        if (this.f83846b.m23289G() || !Objects.equals(playerId, this.f83846b.m23292J().m23056E())) {
            return;
        }
        List<Audio> listM90965w = m90965w(audioList);
        if (listM90965w.isEmpty()) {
            return;
        }
        boolean zM23064M = this.f83846b.m23292J().m23064M();
        this.f83846b.m23292J().m23069R(listM90965w);
        if (zM23064M) {
            return;
        }
        this.f83846b.m23292J().m23066O();
    }

    public C22702k(Context context) {
        b bVar = new b();
        this.f83848d = bVar;
        c cVar = new c();
        this.f83849e = cVar;
        this.f83850f = new d();
        this.f83851g = new e();
        this.f83852h = new f();
        this.f83845a = context.getApplicationContext();
        C6414o c6414o = new C6414o(context.getApplicationContext());
        this.f83846b = c6414o;
        c6414o.m23293K(bVar);
        c6414o.m23294L(cVar);
    }

    /* renamed from: a */
    public static /* synthetic */ void m90952a(C22702k c22702k, DialogInterface dialogInterface, int i11) {
        c22702k.getClass();
        dialogInterface.dismiss();
        c22702k.m90973t(0);
    }

    /* renamed from: c */
    public static /* synthetic */ void m90954c(C22702k c22702k, DialogInterface dialogInterface, int i11) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        c22702k.getClass();
        dialogInterface.dismiss();
        c22702k.m90969n();
    }

    /* renamed from: o */
    public void m90970o(@NonNull Activity activity, @NonNull AudioList audioList) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        if (audioList.getPlayerDisplayType() == 1) {
            if (!this.f83846b.m23289G()) {
                this.f83846b.m23297O();
            }
            C22685a.m90923l(activity).m90925g(audioList);
            return;
        }
        this.f83847c = audioList;
        if (!C33328b.m135101a(activity)) {
            m90973t(0);
            this.f83847c = null;
            m90972q(activity);
        } else if (audioList.getList().isEmpty()) {
            C6518a.m23606k(activity, "播放列表为空").m23623s();
            m90973t(0);
            this.f83847c = null;
        } else if (C32795a.m133331a(activity)) {
            m90974u(activity);
        } else {
            m90969n();
        }
    }
}
