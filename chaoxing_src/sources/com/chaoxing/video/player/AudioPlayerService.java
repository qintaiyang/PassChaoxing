package com.chaoxing.video.player;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.IBinder;
import android.telephony.PhoneStateListener;
import android.telephony.TelephonyManager;
import android.view.SurfaceHolder;
import android.widget.RemoteViews;
import androidx.core.app.NotificationCompat;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.common.NotificationChannelInfo;
import com.chaoxing.video.database.SSVideoPlayListBean;
import com.chaoxing.video.document.AudioChannelInfo;
import com.chaoxing.video.document.VideoSeriesInfo;
import com.chaoxing.video.player.AbstractC24940j;
import com.chaoxing.video.player.C24941k;
import com.chaoxing.video.player.InterfaceC24934d;
import com.fanzhou.C25727R;
import ht.C33693h;
import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import p694jt.AbstractC35199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class AudioPlayerService extends Service implements C24941k.b, AbstractC24940j.b {

    /* renamed from: H */
    public static final int f94788H = 0;

    /* renamed from: I */
    public static final int f94789I = 1;

    /* renamed from: J */
    public static final int f94790J = 2;

    /* renamed from: K */
    public static final int f94791K = 50;

    /* renamed from: L */
    public static final int f94792L = 1;

    /* renamed from: M */
    public static final int f94793M = 2;

    /* renamed from: N */
    public static final int f94794N = 3;

    /* renamed from: O */
    public static final int f94795O = 4;

    /* renamed from: P */
    public static final int f94796P = 5;

    /* renamed from: Q */
    public static final String f94797Q = "com.chaoxing.video.player.AudioPlayerService";

    /* renamed from: C */
    public AudioChannelInfo f94800C;

    /* renamed from: E */
    public TelephonyManager f94802E;

    /* renamed from: G */
    public PhoneStateListener f94804G;

    /* renamed from: a */
    public Context f94805a;

    /* renamed from: b */
    public BinderC24913b f94806b;

    /* renamed from: c */
    public List<SSVideoPlayListBean> f94807c;

    /* renamed from: d */
    public C24941k f94808d;

    /* renamed from: e */
    public SSVideoPlayListBean f94809e;

    /* renamed from: f */
    public C33693h f94810f;

    /* renamed from: g */
    public int f94811g;

    /* renamed from: h */
    public int f94812h;

    /* renamed from: i */
    public int f94813i;

    /* renamed from: j */
    public int f94814j;

    /* renamed from: k */
    public int f94815k;

    /* renamed from: l */
    public int f94816l;

    /* renamed from: m */
    public int f94817m;

    /* renamed from: n */
    public int f94818n;

    /* renamed from: p */
    public InterfaceC24917f f94820p;

    /* renamed from: q */
    public InterfaceC24916e f94821q;

    /* renamed from: s */
    public String f94823s;

    /* renamed from: t */
    public AbstractC24940j f94824t;

    /* renamed from: x */
    public NotificationManager f94828x;

    /* renamed from: y */
    public Notification f94829y;

    /* renamed from: o */
    public int f94819o = 3;

    /* renamed from: r */
    public boolean f94822r = false;

    /* renamed from: u */
    public boolean f94825u = false;

    /* renamed from: v */
    public boolean f94826v = false;

    /* renamed from: w */
    public boolean f94827w = true;

    /* renamed from: z */
    public int f94830z = C25727R.drawable.video_view_play;

    /* renamed from: A */
    public boolean f94798A = true;

    /* renamed from: B */
    public boolean f94799B = true;

    /* renamed from: D */
    public String f94801D = UUID.randomUUID().toString();

    /* renamed from: F */
    public BroadcastReceiver f94803F = new C24912a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.video.player.AudioPlayerService$a */
    public class C24912a extends BroadcastReceiver {
        public C24912a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) throws IllegalStateException {
            String action = intent.getAction();
            boolean booleanExtra = intent.getBooleanExtra("isStop", false);
            if (action.equals(AbstractC35199a.f133013a)) {
                if (AudioPlayerService.this.f94806b.isPlaying()) {
                    AudioPlayerService.this.f94806b.pause();
                }
                if (booleanExtra) {
                    AudioPlayerService.this.stopSelf();
                    return;
                }
                return;
            }
            if (action.equals(AbstractC35199a.f133014b) && AudioPlayerService.this.f94806b.m101944N()) {
                AudioPlayerService.this.f94806b.play();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.video.player.AudioPlayerService$b */
    public class BinderC24913b extends InterfaceC24934d.b {
        /* renamed from: f0 */
        public void m101962f0() throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
            m101963g0(0);
        }

        public BinderC24913b() {
        }

        /* renamed from: G */
        public int m101937G() {
            return AudioPlayerService.this.f94818n;
        }

        /* renamed from: H */
        public InterfaceC24917f m101938H() {
            return AudioPlayerService.this.f94820p;
        }

        /* renamed from: I */
        public int m101939I(int currentItem) {
            if (AudioPlayerService.this.f94807c == null || AudioPlayerService.this.f94807c.size() <= 0 || currentItem > AudioPlayerService.this.f94807c.size()) {
                return 0;
            }
            return Integer.parseInt(((SSVideoPlayListBean) AudioPlayerService.this.f94807c.get(currentItem - 1)).getStrVideoName());
        }

        /* renamed from: J */
        public boolean m101940J() {
            return AudioPlayerService.this.f94818n > AudioPlayerService.this.f94817m;
        }

        /* renamed from: K */
        public boolean m101941K() {
            return AudioPlayerService.this.f94816l > 1;
        }

        /* renamed from: L */
        public boolean m101942L() {
            return AudioPlayerService.this.f94798A;
        }

        /* renamed from: M */
        public boolean m101943M() {
            return AudioPlayerService.this.f94825u;
        }

        /* renamed from: N */
        public boolean m101944N() {
            return AudioPlayerService.this.f94808d.m102142h();
        }

        /* renamed from: O */
        public void m101945O(int page) {
            AudioPlayerService.this.f94824t.m102129e(page);
        }

        /* renamed from: P */
        public void m101946P() {
            AudioPlayerService.this.f94825u = true;
            AudioPlayerService.this.f94824t.m102129e(AudioPlayerService.this.f94817m + 1);
        }

        /* renamed from: Q */
        public void m101947Q() {
            AudioPlayerService.this.f94825u = true;
            AudioPlayerService.this.f94824t.m102129e(AudioPlayerService.this.f94816l - 1);
        }

        /* renamed from: R */
        public void m101948R() {
            AudioPlayerService.this.f94808d.m102148n();
            if (AudioPlayerService.this.f94820p != null) {
                AudioPlayerService.this.f94820p.mo65820r3();
            }
            m101965k();
        }

        /* renamed from: S */
        public void m101949S() {
            AudioPlayerService.this.f94814j = 1;
            AudioPlayerService.this.f94813i = 0;
            AudioPlayerService.this.f94812h = 0;
            AudioPlayerService audioPlayerService = AudioPlayerService.this;
            audioPlayerService.f94814j = audioPlayerService.m101927Y(audioPlayerService.f94823s);
            AudioPlayerService audioPlayerService2 = AudioPlayerService.this;
            audioPlayerService2.f94815k = (audioPlayerService2.f94814j / 50) + (AudioPlayerService.this.f94814j % 50 != 0 ? 1 : 0);
            AudioPlayerService audioPlayerService3 = AudioPlayerService.this;
            audioPlayerService3.f94816l = audioPlayerService3.f94817m = audioPlayerService3.f94815k;
            AudioPlayerService.this.f94818n = 1;
            AudioPlayerService audioPlayerService4 = AudioPlayerService.this;
            audioPlayerService4.f94813i = audioPlayerService4.m101925W(audioPlayerService4.f94814j);
            AudioPlayerService.this.f94827w = true;
            AudioPlayerService.this.f94807c.clear();
            if (AudioPlayerService.this.f94824t != null) {
                AudioPlayerService.this.f94824t.m102129e(AudioPlayerService.this.f94815k);
            }
        }

        /* renamed from: T */
        public void m101950T(int position) throws IllegalStateException {
            AudioPlayerService.this.f94808d.m102149o(position);
        }

        /* renamed from: U */
        public void m101951U(AudioChannelInfo audioInfo) {
            AudioPlayerService.this.f94800C = audioInfo;
        }

        /* renamed from: V */
        public void m101952V(int currentEpisode) {
            AudioPlayerService.this.f94814j = currentEpisode;
        }

        /* renamed from: W */
        public void m101953W(int currentItem) {
            AudioPlayerService.this.f94813i = currentItem;
        }

        /* renamed from: X */
        public void m101954X(List<SSVideoPlayListBean> playList) {
            AudioPlayerService.this.f94807c = playList;
        }

        /* renamed from: Y */
        public void m101955Y(InterfaceC24916e playListChangedListener) {
            AudioPlayerService.this.f94821q = playListChangedListener;
        }

        /* renamed from: Z */
        public void m101956Z(AbstractC24940j playListLoader) {
            AudioPlayerService.this.f94824t = playListLoader;
            AudioPlayerService.this.f94824t.m102132i(AudioPlayerService.this);
        }

        /* renamed from: a0 */
        public void m101957a0(InterfaceC24917f playerActionListener) {
            AudioPlayerService.this.f94820p = playerActionListener;
        }

        /* renamed from: c0 */
        public void m101959c0(String seriesId) {
            AudioPlayerService.this.f94823s = seriesId;
        }

        /* renamed from: d0 */
        public void m101960d0(SurfaceHolder holder) {
            AudioPlayerService.this.f94808d.m102154t(holder);
        }

        /* renamed from: e0 */
        public void m101961e0() {
            AudioPlayerService.this.m101932e0();
        }

        /* renamed from: g0 */
        public void m101963g0(int itemIndex) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
            if (AudioPlayerService.this.f94807c == null || AudioPlayerService.this.f94807c.size() <= itemIndex) {
                return;
            }
            AudioPlayerService.this.f94813i = itemIndex;
            AudioPlayerService audioPlayerService = AudioPlayerService.this;
            audioPlayerService.f94814j = audioPlayerService.m101929a0(itemIndex);
            AudioPlayerService audioPlayerService2 = AudioPlayerService.this;
            audioPlayerService2.f94809e = (SSVideoPlayListBean) audioPlayerService2.f94807c.get(itemIndex);
            AudioPlayerService audioPlayerService3 = AudioPlayerService.this;
            audioPlayerService3.m101930b0(audioPlayerService3.f94809e);
            if (AudioPlayerService.this.f94820p != null) {
                AudioPlayerService.this.f94820p.mo65817l1(itemIndex);
            }
            m101961e0();
        }

        /* renamed from: h0 */
        public void m101964h0(int episode) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
            m101963g0(AudioPlayerService.this.m101925W(episode));
        }

        @Override // com.chaoxing.video.player.InterfaceC24934d
        public boolean isPlaying() {
            return AudioPlayerService.this.f94808d.m102143i();
        }

        /* renamed from: k */
        public void m101965k() {
            AudioPlayerService.this.m101923U();
        }

        /* renamed from: n */
        public int m101966n() {
            return AudioPlayerService.this.f94814j;
        }

        public void pause() throws IllegalStateException {
            AudioPlayerService.this.f94808d.m102144j();
            if (AudioPlayerService.this.f94820p != null) {
                AudioPlayerService.this.f94820p.mo65814T3();
            }
            AudioPlayerService.this.f94822r = true;
            m101965k();
        }

        public void play() throws IllegalStateException {
            AudioPlayerService.this.f94822r = false;
            AudioPlayerService.this.f94808d.m102145k();
            if (AudioPlayerService.this.f94820p != null) {
                AudioPlayerService.this.f94820p.mo65812C1();
            }
            m101961e0();
        }

        /* renamed from: r */
        public int m101967r() {
            return AudioPlayerService.this.f94813i;
        }

        /* renamed from: s */
        public SSVideoPlayListBean m101968s() {
            return AudioPlayerService.this.f94809e;
        }

        public void stop() {
            AudioPlayerService.this.m101902f0();
            if (AudioPlayerService.this.f94820p != null) {
                AudioPlayerService.this.f94820p.mo65820r3();
            }
            m101965k();
        }

        /* renamed from: t */
        public int m101969t() {
            return AudioPlayerService.this.f94811g;
        }

        /* renamed from: u */
        public List<SSVideoPlayListBean> m101970u() {
            return AudioPlayerService.this.f94807c;
        }

        /* renamed from: v */
        public AbstractC24940j m101971v() {
            return AudioPlayerService.this.f94824t;
        }

        @Override // com.chaoxing.video.player.InterfaceC24934d
        /* renamed from: y */
        public String mo101972y() {
            return AudioPlayerService.this.f94823s;
        }

        /* renamed from: b0 */
        public void m101958b0() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.video.player.AudioPlayerService$c */
    public class C24914c extends PhoneStateListener {
        public C24914c() {
        }

        @Override // android.telephony.PhoneStateListener
        public void onCallStateChanged(int state, String incomingNumber) throws IllegalStateException {
            if (state == 0) {
                if (AudioPlayerService.this.f94806b == null || !AudioPlayerService.this.f94806b.m101944N() || AudioPlayerService.this.f94799B) {
                    return;
                }
                AudioPlayerService.this.f94806b.play();
                return;
            }
            if (state == 1 || state == 2) {
                if (AudioPlayerService.this.f94806b == null || !AudioPlayerService.this.f94806b.isPlaying()) {
                    AudioPlayerService.this.f94799B = true;
                } else {
                    AudioPlayerService.this.f94806b.pause();
                    AudioPlayerService.this.f94799B = false;
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.video.player.AudioPlayerService$d */
    public interface InterfaceC24915d {
        /* renamed from: a */
        Notification m101973a(Context context);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.video.player.AudioPlayerService$e */
    public interface InterfaceC24916e {
        /* renamed from: T0 */
        void mo101868T0();

        /* renamed from: j4 */
        void mo101871j4();

        /* renamed from: x0 */
        void mo101875x0();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.video.player.AudioPlayerService$f */
    public interface InterfaceC24917f {
        /* renamed from: C1 */
        void mo65812C1();

        /* renamed from: K2 */
        void mo65813K2(int totalLength);

        /* renamed from: T3 */
        void mo65814T3();

        /* renamed from: f */
        void mo65815f();

        /* renamed from: l0 */
        void mo65816l0();

        /* renamed from: l1 */
        void mo65817l1(int episode);

        /* renamed from: n3 */
        void mo65818n3();

        void onCompleted();

        void onProgress(int progress);

        /* renamed from: p */
        void mo65819p();

        /* renamed from: r3 */
        void mo65820r3();
    }

    /* renamed from: T */
    public final boolean m101922T(List<SSVideoPlayListBean> tempList) {
        if (tempList == null) {
            return false;
        }
        this.f94807c.addAll(0, tempList);
        tempList.clear();
        return true;
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        this.f94820p = null;
        return super.onUnbind(intent);
    }

    /* renamed from: d0 */
    private void m101899d0() throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        if (this.f94813i + 1 < this.f94807c.size()) {
            m101931c0();
        } else if (this.f94806b.m101943M() || !this.f94806b.m101940J()) {
            this.f94806b.m101962f0();
        } else {
            this.f94826v = false;
            this.f94806b.m101946P();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f0 */
    public void m101902f0() {
        String str;
        C24941k c24941k = this.f94808d;
        if (c24941k != null) {
            c24941k.m102156v();
        }
        C33693h c33693h = this.f94810f;
        if (c33693h != null && (str = this.f94823s) != null) {
            c33693h.m136401n(str, this.f94814j, this.f94812h, 0);
        }
        m101923U();
    }

    /* renamed from: S */
    public final boolean m101921S(List<SSVideoPlayListBean> tempList) {
        if (tempList == null) {
            return false;
        }
        this.f94807c.addAll(tempList);
        tempList.clear();
        return true;
    }

    /* renamed from: U */
    public void m101923U() {
        this.f94828x.cancel(this.f94830z);
        this.f94829y = null;
    }

    /* renamed from: V */
    public Notification m101924V(Context context) {
        if (this.f94800C == null) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f94800C.getName());
        BinderC24913b binderC24913b = this.f94806b;
        sb2.append(String.format(" 第%d集", Integer.valueOf(binderC24913b.m101939I(binderC24913b.m101966n()))));
        String string = sb2.toString();
        NotificationCompat.Builder builder = new NotificationCompat.Builder(context, NotificationChannelInfo.CHANNEL_DEFAULT.getChannelId());
        Intent intent = new Intent(context, (Class<?>) AudioPlayerActivity3.class);
        intent.putExtra("audioInfo", this.f94800C);
        builder.setContentIntent(PendingIntent.getActivity(context, 0, intent, 134217728));
        RemoteViews remoteViews = new RemoteViews(getPackageName(), C25727R.layout.audio_notify);
        remoteViews.setImageViewResource(C25727R.id.ivNotifyIcon, getApplicationInfo().icon);
        remoteViews.setTextViewText(C25727R.id.tvNotifyTitle, getApplicationInfo().loadLabel(getPackageManager()));
        remoteViews.setTextViewText(C25727R.id.tvNotifyText, string);
        remoteViews.setImageViewResource(C25727R.id.ivNotifyCtrl, C25727R.drawable.video_view_pause);
        builder.setContent(remoteViews);
        Intent intent2 = new Intent(AbstractC35199a.f133013a);
        intent2.putExtra("isStop", true);
        remoteViews.setOnClickPendingIntent(C25727R.id.ivNotifyCtrl, PendingIntent.getBroadcast(context, 1, intent2, 134217728));
        builder.setSmallIcon(getApplicationInfo().icon);
        Notification notificationBuild = builder.build();
        notificationBuild.flags = 32;
        return notificationBuild;
    }

    /* renamed from: W */
    public final int m101925W(int episode) {
        return (episode - 1) - ((this.f94816l - 1) * 50);
    }

    /* renamed from: X */
    public final int m101926X() {
        C33693h c33693h;
        SSVideoPlayListBean sSVideoPlayListBeanM136395g;
        SSVideoPlayListBean sSVideoPlayListBean = this.f94809e;
        if (sSVideoPlayListBean == null || (c33693h = this.f94810f) == null) {
            return 0;
        }
        try {
            sSVideoPlayListBeanM136395g = c33693h.m136395g(sSVideoPlayListBean.getStrSeriesId());
        } catch (SQLException e11) {
            e11.printStackTrace();
            sSVideoPlayListBeanM136395g = null;
        }
        if (sSVideoPlayListBeanM136395g == null) {
            this.f94810f.m136400m(this.f94809e);
            return 0;
        }
        if (sSVideoPlayListBeanM136395g.getnCurrentPlay().intValue() == this.f94814j) {
            return sSVideoPlayListBeanM136395g.getnCurrentPlayTime().intValue();
        }
        return 0;
    }

    /* renamed from: Y */
    public final int m101927Y(String seriesId) {
        SSVideoPlayListBean sSVideoPlayListBeanM136395g;
        C33693h c33693h = this.f94810f;
        if (c33693h == null) {
            return 1;
        }
        try {
            sSVideoPlayListBeanM136395g = c33693h.m136395g(seriesId);
        } catch (SQLException e11) {
            e11.printStackTrace();
            sSVideoPlayListBeanM136395g = null;
        }
        if (sSVideoPlayListBeanM136395g != null) {
            int iIntValue = sSVideoPlayListBeanM136395g.getnCurrentPlay().intValue();
            if (iIntValue < 1) {
                return 1;
            }
            return iIntValue;
        }
        if (this.f94807c.isEmpty()) {
            return 1;
        }
        this.f94810f.m136400m(this.f94807c.get(0));
        return 1;
    }

    /* renamed from: a0 */
    public final int m101929a0(int itemIndex) {
        return ((this.f94816l - 1) * 50) + itemIndex + 1;
    }

    /* renamed from: c0 */
    public final void m101931c0() throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        this.f94806b.m101964h0(this.f94814j + 1);
        InterfaceC24917f interfaceC24917f = this.f94820p;
        if (interfaceC24917f != null) {
            interfaceC24917f.mo65819p();
        }
        m101933g0();
        this.f94826v = false;
        C6335d.m22919d().mo22907e("wsg", "playNextEpisode() >>>>>> ");
    }

    /* renamed from: e0 */
    public void m101932e0() {
        Context context = this.f94805a;
        if (context != null) {
            Notification notificationM101924V = m101924V(context);
            this.f94829y = notificationM101924V;
            if (notificationM101924V != null) {
                this.f94828x.notify(this.f94830z, notificationM101924V);
                startForeground(this.f94830z, this.f94829y);
            }
        }
    }

    /* renamed from: g0 */
    public void m101933g0() {
        if (this.f94829y != null) {
            m101923U();
            m101932e0();
        }
    }

    @Override // com.chaoxing.video.player.C24941k.b
    /* renamed from: l */
    public void mo101934l(int percent) throws IllegalStateException {
        int i11 = this.f94811g;
        if (i11 == 0) {
            return;
        }
        int i12 = percent - ((this.f94812h * 100) / i11);
        if (percent < 100 && i12 == 0) {
            this.f94808d.m102144j();
            InterfaceC24917f interfaceC24917f = this.f94820p;
            if (interfaceC24917f != null) {
                interfaceC24917f.mo65814T3();
                this.f94820p.mo65815f();
                return;
            }
            return;
        }
        if (i12 < 1 || this.f94808d.m102143i() || this.f94822r) {
            return;
        }
        this.f94808d.m102145k();
        InterfaceC24917f interfaceC24917f2 = this.f94820p;
        if (interfaceC24917f2 != null) {
            interfaceC24917f2.mo65812C1();
        }
    }

    @Override // com.chaoxing.video.player.C24941k.b
    /* renamed from: n */
    public void mo101935n() throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        InterfaceC24917f interfaceC24917f = this.f94820p;
        if (interfaceC24917f != null) {
            interfaceC24917f.onCompleted();
        }
        m101899d0();
    }

    @Override // android.app.Service
    public IBinder onBind(Intent arg0) {
        return this.f94806b;
    }

    @Override // com.chaoxing.video.player.C24941k.b
    public void onError() throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        m101930b0(this.f94809e);
    }

    @Override // com.chaoxing.video.player.C24941k.b
    public void onPrepared() throws IllegalStateException {
        this.f94811g = this.f94808d.m102141g();
        C6335d.m22919d().mo22935D("mediaTotalLength = " + this.f94811g);
        this.f94808d.m102149o(m101926X());
        InterfaceC24917f interfaceC24917f = this.f94820p;
        if (interfaceC24917f != null) {
            interfaceC24917f.mo65813K2(this.f94811g);
            InterfaceC24917f interfaceC24917f2 = this.f94820p;
            if (interfaceC24917f2 != null) {
                interfaceC24917f2.mo65812C1();
            }
        }
    }

    @Override // com.chaoxing.video.player.C24941k.b
    /* renamed from: y */
    public void mo101936y(int progress) {
        this.f94812h = progress;
        InterfaceC24917f interfaceC24917f = this.f94820p;
        if (interfaceC24917f != null) {
            interfaceC24917f.onProgress(progress);
        }
    }

    @Override // com.chaoxing.video.player.AbstractC24940j.b
    /* renamed from: A2 */
    public void mo101838A2(List<SSVideoPlayListBean> playList, VideoSeriesInfo seriesInfo, int totalPages, int nowPage) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        C6335d.m22919d().mo22935D("onPlayListOk");
        this.f94798A = false;
        InterfaceC24917f interfaceC24917f = this.f94820p;
        if (interfaceC24917f != null) {
            interfaceC24917f.mo65818n3();
        }
        this.f94818n = totalPages;
        if (nowPage >= this.f94817m) {
            if (m101921S(playList)) {
                if (this.f94827w) {
                    this.f94827w = false;
                    this.f94806b.m101964h0(this.f94814j);
                } else {
                    this.f94817m++;
                }
                InterfaceC24916e interfaceC24916e = this.f94821q;
                if (interfaceC24916e != null) {
                    interfaceC24916e.mo101868T0();
                }
            }
            if (this.f94826v) {
                m101931c0();
            }
        } else if (nowPage < this.f94816l && m101922T(playList)) {
            this.f94816l--;
            this.f94813i = m101925W(this.f94814j);
            InterfaceC24916e interfaceC24916e2 = this.f94821q;
            if (interfaceC24916e2 != null) {
                interfaceC24916e2.mo101871j4();
            }
        }
        this.f94825u = false;
    }

    /* renamed from: Z */
    public final String m101928Z(SSVideoPlayListBean videoBean) {
        if (videoBean.getStrVideoLocalPath() != null) {
            return videoBean.getStrVideoLocalPath();
        }
        return videoBean.getStrVideoRemoteUrl();
    }

    /* renamed from: b0 */
    public final void m101930b0(SSVideoPlayListBean videoBean) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        this.f94808d.m102155u(m101928Z(videoBean));
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        this.f94806b = new BinderC24913b();
        this.f94805a = this;
        this.f94810f = C33693h.m136388j(this);
        this.f94807c = new ArrayList();
        C24941k c24941k = new C24941k(this.f94805a);
        this.f94808d = c24941k;
        c24941k.m102151q(this);
        this.f94804G = new C24914c();
        try {
            TelephonyManager telephonyManager = (TelephonyManager) getSystemService("phone");
            this.f94802E = telephonyManager;
            telephonyManager.listen(this.f94804G, 32);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        this.f94828x = (NotificationManager) getSystemService("notification");
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(AbstractC35199a.f133013a);
        intentFilter.addAction(AbstractC35199a.f133014b);
        LocalBroadcastManager.getInstance(this).registerReceiver(this.f94803F, intentFilter);
    }

    @Override // android.app.Service
    public void onDestroy() {
        TelephonyManager telephonyManager;
        super.onDestroy();
        AbstractC24940j abstractC24940j = this.f94824t;
        if (abstractC24940j != null) {
            abstractC24940j.m102132i(null);
        }
        this.f94805a = null;
        PhoneStateListener phoneStateListener = this.f94804G;
        if (phoneStateListener != null && (telephonyManager = this.f94802E) != null) {
            telephonyManager.listen(phoneStateListener, 0);
            this.f94804G = null;
        }
        m101902f0();
        LocalBroadcastManager.getInstance(this).unregisterReceiver(this.f94803F);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        return super.onStartCommand(intent, flags, startId);
    }

    @Override // com.chaoxing.video.player.C24941k.b
    /* renamed from: J */
    public void mo101920J(int currentPosition) {
    }
}
