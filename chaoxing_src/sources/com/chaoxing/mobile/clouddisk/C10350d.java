package com.chaoxing.mobile.clouddisk;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.android.media.audioplayer.Audio;
import com.chaoxing.android.media.audioplayer.CxAudioPlayer;
import com.chaoxing.android.media.audioplayer.InterfaceC6366c;
import com.chaoxing.android.media.audioplayer.InterfaceC6367d;
import com.chaoxing.android.media.audioplayer.PlayException;
import com.chaoxing.android.media.audioplayer.p210ui.C6414o;
import com.chaoxing.android.media.audioplayer.p210ui.InterfaceC6418t;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.DialogC8106g;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.bean.CloudMediaResponse;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.util.C26107m;
import com.fanzhou.util.C26117w;
import de.C32522f;
import ga.C33328b;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import org.apache.http.HttpHeaders;
import p011aa.C0117a;
import p047bk.C2987b;
import p1119yd.C41628a;
import p541ea.C32795a;
import p678j9.C35095f;
import p716kf.C35305a;
import p716kf.C35308d;
import p716kf.C35309e;
import p961t9.C40262a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.clouddisk.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C10350d {

    /* renamed from: e */
    public static final String f34982e = "CloudAudioPlayerHelper";

    /* renamed from: f */
    public static volatile C10350d f34983f;

    /* renamed from: a */
    public final Context f34984a;

    /* renamed from: b */
    public final C6414o f34985b;

    /* renamed from: c */
    public List<CloudDiskFile1> f34986c;

    /* renamed from: d */
    public final InterfaceC6418t f34987d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.d$a */
    public class a implements InterfaceC6367d {
        public a() {
        }

        @Override // com.chaoxing.android.media.audioplayer.InterfaceC6367d
        @NonNull
        /* renamed from: a */
        public InterfaceC6366c mo23161a(@NonNull Audio audio) {
            return new d(audio);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.d$b */
    public class b implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Activity f34989a;

        public b(final Activity val$activity) {
            this.f34989a = val$activity;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            this.f34989a.startActivity(C33328b.m135102b(this.f34989a));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.d$c */
    public class c implements InterfaceC6418t {
        public c() {
        }

        @Override // com.chaoxing.android.media.audioplayer.p210ui.InterfaceC6418t
        /* renamed from: a */
        public void mo23312a(C6414o client, int state) {
            if (state == 0) {
                C10350d.this.f34986c = null;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.d$d */
    public static class d implements InterfaceC6366c {

        /* renamed from: a */
        public final Audio f34992a;

        @Override // com.chaoxing.android.media.audioplayer.InterfaceC6366c
        @Nullable
        public Uri execute() throws Exception {
            CloudDiskFile1 cloudDiskFile1 = (CloudDiskFile1) this.f34992a.getObject();
            String local_path = cloudDiskFile1.getLocal_path();
            if (!C0117a.m582d(local_path)) {
                return Uri.parse(local_path);
            }
            if (C0117a.m582d(cloudDiskFile1.getObjectId())) {
                throw new PlayException("暂时无法播放，请稍后再试!");
            }
            C35309e.m140620e().m140628k(cloudDiskFile1.getIsMirror());
            C35309e.m140620e().m140627j(cloudDiskFile1.getFid());
            try {
                CloudMediaResponse cloudMediaResponse = (CloudMediaResponse) C40262a.m163448a(C35095f.m139230l(C35305a.m140477h(cloudDiskFile1.getIsMirror() == 1 ? C2987b.m4497r(cloudDiskFile1.getFid(), cloudDiskFile1.getIsMirror(), cloudDiskFile1.getMirrorConfig()) : "", AccountManager.m97946E().m97969F().getPuid(), cloudDiskFile1.getResid(), cloudDiskFile1.getObjectId())).m139278o().m139190c(new C35308d()).m139209v().m139179k(), CloudMediaResponse.class);
                if (!cloudMediaResponse.getResult()) {
                    String msg = cloudMediaResponse.getMsg();
                    throw new PlayException(C26117w.m106865q(msg) ? "暂时无法播放，请稍后再试!" : msg);
                }
                boolean zM582d = C0117a.m582d(cloudMediaResponse.getData().getHd());
                CloudVideoObject data = cloudMediaResponse.getData();
                String sd2 = zM582d ? data.getSd() : data.getHd();
                if (sd2 != null) {
                    return Uri.parse(sd2);
                }
                throw new PlayException("暂时无法播放，请稍后再试!");
            } catch (Exception e11) {
                e11.printStackTrace();
                throw new PlayException("获取播放地址失败（" + C41628a.m168537a(e11) + "）");
            }
        }

        public d(@NonNull Audio audio) {
            this.f34992a = audio;
        }
    }

    /* renamed from: g */
    public boolean m39420g(CloudDiskFile1 cloudFile) {
        List<CloudDiskFile1> list;
        if (cloudFile == null || this.f34985b.m23289G() || (list = this.f34986c) == null || list.size() != 1) {
            return false;
        }
        return m39419f(cloudFile, this.f34986c.get(0));
    }

    /* renamed from: l */
    public static C10350d m39415l(Context context) {
        if (f34983f == null) {
            synchronized (C10350d.class) {
                try {
                    if (f34983f == null) {
                        f34983f = new C10350d(context);
                    }
                } finally {
                }
            }
        }
        return f34983f;
    }

    /* renamed from: d */
    public C6414o m39417d() {
        return this.f34985b;
    }

    /* renamed from: e */
    public boolean m39418e(CloudDiskFile1 cloudFile) {
        Audio audioM23057F;
        if (this.f34985b.m23289G() || cloudFile == null || (audioM23057F = this.f34985b.m23292J().m23057F()) == null) {
            return false;
        }
        return m39419f(cloudFile, (CloudDiskFile1) audioM23057F.getObject());
    }

    /* renamed from: f */
    public final boolean m39419f(CloudDiskFile1 o12, CloudDiskFile1 o22) {
        if (o12 == o22) {
            return true;
        }
        if (o12 == null || o22 == null) {
            return false;
        }
        return Objects.equals(o12.getObjectId(), o22.getObjectId());
    }

    /* renamed from: h */
    public boolean m39421h(List<CloudDiskFile1> cloudFileList) {
        if (this.f34985b.m23289G() || cloudFileList == null || cloudFileList.size() != this.f34986c.size()) {
            return false;
        }
        for (int i11 = 0; i11 < cloudFileList.size(); i11++) {
            if (!m39419f(cloudFileList.get(i11), this.f34986c.get(i11))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: j */
    public final void m39423j(List<CloudDiskFile1> cloudFileList, int playIndex) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        this.f34986c = new ArrayList(cloudFileList);
        ArrayList arrayList = new ArrayList();
        for (CloudDiskFile1 cloudDiskFile1 : cloudFileList) {
            Audio audio = new Audio();
            audio.setTitle(cloudDiskFile1.getName());
            audio.setDuration(cloudDiskFile1.getDuration() * 1000);
            audio.setObject(cloudDiskFile1);
            arrayList.add(audio);
        }
        HashMap map = new HashMap();
        map.put("User-Agent", C26107m.f100226a);
        map.put(HttpHeaders.ACCEPT_LANGUAGE, C32522f.m132397d());
        this.f34985b.m23290H(CxAudioPlayer.m23051r0(this.f34984a).m23153N(null).m23150K(arrayList, playIndex).m23147H(map).m23146G(new a()).m23142C());
    }

    /* renamed from: k */
    public final void m39424k(Activity activity) {
        DialogC8106g dialogC8106g = new DialogC8106g(activity);
        dialogC8106g.m31017B("播放音频需要显示悬浮球，请开启悬浮窗权限");
        dialogC8106g.setCancelable(false);
        dialogC8106g.m31028M("去开启", new b(activity));
        dialogC8106g.m31021F(R.string.cancel, null);
        dialogC8106g.show();
    }

    public C10350d(Context context) {
        c cVar = new c();
        this.f34987d = cVar;
        this.f34984a = context.getApplicationContext();
        C6414o c6414o = new C6414o(context);
        this.f34985b = c6414o;
        c6414o.m23294L(cVar);
    }

    /* renamed from: a */
    public static /* synthetic */ void m39413a(C10350d c10350d, List list, int i11, DialogInterface dialogInterface, int i12) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        c10350d.getClass();
        dialogInterface.dismiss();
        c10350d.m39423j(list, i11);
    }

    /* renamed from: c */
    public final double m39416c(List<CloudDiskFile1> playlist) {
        Iterator<CloudDiskFile1> it = playlist.iterator();
        double d11 = 0.0d;
        while (it.hasNext()) {
            try {
                d11 += Double.parseDouble(it.next().getSize());
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        return d11;
    }

    /* renamed from: i */
    public void m39422i(Activity activity, final List<CloudDiskFile1> playlist, final int playIndex) {
        if (!C33328b.m135101a(activity)) {
            m39424k(activity);
            return;
        }
        if (playlist != null && !playlist.isEmpty()) {
            if (m39416c(playlist) > 5242880.0d && C32795a.m133331a(activity)) {
                DialogC8106g dialogC8106g = new DialogC8106g(activity);
                dialogC8106g.setTitle(activity.getString(C8207R.string.comment_reminder));
                dialogC8106g.m31017B(activity.getString(C8207R.string.network_not_wifi_hint));
                dialogC8106g.setCancelable(false);
                dialogC8106g.m31021F(C8207R.string.cancel, null);
                dialogC8106g.m31026K(C8207R.string.f26861ok, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.clouddisk.c
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i11) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
                        C10350d.m39413a(this.f34965a, playlist, playIndex, dialogInterface, i11);
                    }
                });
                dialogC8106g.show();
                return;
            }
            m39423j(playlist, playIndex);
            return;
        }
        C6518a.m23606k(activity, "播放列表为空").m23623s();
    }
}
