package com.chaoxing.android.media.audioplayer.p210ui;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.chaoxing.android.media.audioplayer.CxAudioPlayer;
import com.chaoxing.android.media.audioplayer.InterfaceC6378o;
import com.chaoxing.android.media.audioplayer.p210ui.AudioPlaybackForegroundService;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@RequiresApi(api = 26)
/* renamed from: com.chaoxing.android.media.audioplayer.ui.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6417s {

    /* renamed from: g */
    public static C6417s f19765g;

    /* renamed from: a */
    public final Context f19766a;

    /* renamed from: d */
    public AudioPlaybackForegroundService.BinderC6385b f19769d;

    /* renamed from: b */
    public final List<CxAudioPlayer> f19767b = new LinkedList();

    /* renamed from: c */
    public final AtomicBoolean f19768c = new AtomicBoolean(false);

    /* renamed from: e */
    public final ServiceConnection f19770e = new a();

    /* renamed from: f */
    public final InterfaceC6378o f19771f = new b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.media.audioplayer.ui.s$a */
    public class a implements ServiceConnection {
        public a() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            C6417s.this.f19769d = (AudioPlaybackForegroundService.BinderC6385b) iBinder;
            C6417s.this.m23310h();
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.media.audioplayer.ui.s$b */
    public class b implements InterfaceC6378o {
        public b() {
        }

        @Override // com.chaoxing.android.media.audioplayer.InterfaceC6378o
        /* renamed from: a */
        public void mo23176a(@NonNull CxAudioPlayer cxAudioPlayer) {
            C6417s.this.f19769d.m23194b(cxAudioPlayer);
            cxAudioPlayer.m23080c0(this);
            C6417s.this.f19767b.remove(cxAudioPlayer);
            CxAudioPlayer cxAudioPlayer2 = null;
            if (C6417s.this.f19767b.isEmpty()) {
                C6417s.this.f19766a.unbindService(C6417s.this.f19770e);
                C6417s.this.f19768c.set(false);
                C6417s.this.f19769d = null;
                return;
            }
            int size = C6417s.this.f19767b.size() - 1;
            while (true) {
                if (size < 0) {
                    break;
                }
                CxAudioPlayer cxAudioPlayer3 = (CxAudioPlayer) C6417s.this.f19767b.get(size);
                if (cxAudioPlayer3.m23064M()) {
                    cxAudioPlayer2 = cxAudioPlayer3;
                    break;
                }
                size--;
            }
            if (cxAudioPlayer2 == null) {
                cxAudioPlayer2 = (CxAudioPlayer) C6417s.this.f19767b.get(C6417s.this.f19767b.size() - 1);
            }
            C6417s.this.f19769d.m23193a(cxAudioPlayer2);
        }
    }

    /* renamed from: j */
    public static C6417s m23309j(@NonNull Context context) {
        if (f19765g == null) {
            synchronized (C6417s.class) {
                try {
                    if (f19765g == null) {
                        f19765g = new C6417s(context);
                    }
                } finally {
                }
            }
        }
        return f19765g;
    }

    /* renamed from: h */
    public final void m23310h() {
        Iterator<CxAudioPlayer> it = this.f19767b.iterator();
        while (it.hasNext()) {
            this.f19769d.m23193a(it.next());
        }
    }

    /* renamed from: i */
    public void m23311i(@NonNull CxAudioPlayer cxAudioPlayer) {
        cxAudioPlayer.m23110w(this.f19771f);
        this.f19767b.add(cxAudioPlayer);
        if (this.f19768c.compareAndSet(false, true)) {
            this.f19766a.bindService(new Intent(this.f19766a, (Class<?>) AudioPlaybackForegroundService.class), this.f19770e, 1);
        }
        if (this.f19769d != null) {
            m23310h();
        }
    }

    public C6417s(Context context) {
        this.f19766a = context.getApplicationContext();
    }
}
