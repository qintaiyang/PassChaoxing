package com.chaoxing.android.media.audioplayer.p210ui;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.os.Binder;
import android.os.IBinder;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.chaoxing.android.media.audioplayer.Audio;
import com.chaoxing.android.media.audioplayer.C6363R;
import com.chaoxing.android.media.audioplayer.CxAudioPlayer;
import com.chaoxing.android.media.audioplayer.InterfaceC6374k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@RequiresApi(api = 26)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AudioPlaybackForegroundService extends Service {

    /* renamed from: e */
    public static final String f19640e = "cx-audio-player";

    /* renamed from: f */
    public static final String f19641f = "Audio Player";

    /* renamed from: c */
    public boolean f19644c;

    /* renamed from: a */
    public final BinderC6385b f19642a = new BinderC6385b();

    /* renamed from: b */
    public final int f19643b = 65281;

    /* renamed from: d */
    public final InterfaceC6374k f19645d = new C6384a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.media.audioplayer.ui.AudioPlaybackForegroundService$a */
    public class C6384a implements InterfaceC6374k {
        public C6384a() {
        }

        @Override // com.chaoxing.android.media.audioplayer.InterfaceC6374k
        /* renamed from: a */
        public void mo23169a(@NonNull CxAudioPlayer cxAudioPlayer, int i11, @NonNull Audio audio) {
            AudioPlaybackForegroundService.this.m23186e(audio.getTitle());
        }

        @Override // com.chaoxing.android.media.audioplayer.InterfaceC6374k
        /* renamed from: b */
        public void mo23170b(@NonNull CxAudioPlayer cxAudioPlayer, int i11, @NonNull Audio audio) {
        }

        @Override // com.chaoxing.android.media.audioplayer.InterfaceC6374k
        /* renamed from: c */
        public void mo23171c(@NonNull CxAudioPlayer cxAudioPlayer, int i11, @NonNull Audio audio) {
        }

        @Override // com.chaoxing.android.media.audioplayer.InterfaceC6374k
        /* renamed from: d */
        public void mo23172d(@NonNull CxAudioPlayer cxAudioPlayer, int i11, @NonNull Audio audio) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.media.audioplayer.ui.AudioPlaybackForegroundService$b */
    public class BinderC6385b extends Binder {
        public BinderC6385b() {
        }

        /* renamed from: a */
        public void m23193a(@NonNull CxAudioPlayer cxAudioPlayer) {
            AudioPlaybackForegroundService.this.m23189h(cxAudioPlayer);
        }

        /* renamed from: b */
        public void m23194b(@NonNull CxAudioPlayer cxAudioPlayer) {
            cxAudioPlayer.m23076Y(AudioPlaybackForegroundService.this.f19645d);
            AudioPlaybackForegroundService.this.m23191j();
        }
    }

    /* renamed from: j */
    public final void m23191j() {
        stopForeground(1);
        this.f19644c = false;
    }

    /* renamed from: e */
    public final void m23186e(String str) {
        if (this.f19644c) {
            m23192k(str);
        } else {
            m23190i(str);
            this.f19644c = true;
        }
    }

    /* renamed from: h */
    public final void m23189h(CxAudioPlayer cxAudioPlayer) {
        cxAudioPlayer.m23099o(this.f19645d);
        Audio audioM23057F = cxAudioPlayer.m23057F();
        m23186e(audioM23057F != null ? audioM23057F.getTitle() : null);
    }

    /* renamed from: i */
    public final void m23190i(String str) {
        NotificationManager notificationManager = (NotificationManager) getSystemService("notification");
        NotificationChannel notificationChannelM23248a = C6402c.m23248a(f19640e, f19641f, 4);
        notificationChannelM23248a.setLockscreenVisibility(1);
        notificationChannelM23248a.setName(f19641f);
        notificationChannelM23248a.setDescription(getString(C6363R.string.cx_audio_player_audio_play));
        notificationChannelM23248a.setSound(null, null);
        notificationChannelM23248a.enableVibration(false);
        notificationChannelM23248a.enableLights(false);
        notificationManager.createNotificationChannel(notificationChannelM23248a);
        PendingIntent activity = PendingIntent.getActivity(getApplicationContext(), 0, getApplication().getPackageManager().getLaunchIntentForPackage(getPackageName()), 67108864);
        C6401b.m23247a();
        startForeground(65281, C6411l.m23257a(getApplicationContext(), f19640e).setContentTitle(getString(C6363R.string.cx_audio_player_playing)).setContentText(str).setSmallIcon(m23188g()).setContentIntent(activity).build());
    }

    @Override // android.app.Service
    @Nullable
    public IBinder onBind(Intent intent) {
        return this.f19642a;
    }

    /* renamed from: f */
    public final Bitmap m23187f(Drawable drawable) {
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
        drawable.draw(canvas);
        return bitmapCreateBitmap;
    }

    /* renamed from: g */
    public final Icon m23188g() {
        try {
            return Icon.createWithBitmap(m23187f(getApplicationContext().getPackageManager().getApplicationIcon(getPackageName())));
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: k */
    public final void m23192k(String str) {
        PendingIntent activity = PendingIntent.getActivity(getApplicationContext(), 0, getApplication().getPackageManager().getLaunchIntentForPackage(getPackageName()), 67108864);
        C6401b.m23247a();
        ((NotificationManager) getSystemService("notification")).notify(65281, C6411l.m23257a(getApplicationContext(), f19640e).setSmallIcon(m23188g()).setContentTitle(getString(C6363R.string.cx_audio_player_playing)).setContentText(str).setContentIntent(activity).build());
    }
}
