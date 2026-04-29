package com.chaoxing.videoplayer.playermanager;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Message;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.view.Surface;
import com.chaoxing.videoplayer.cache2.VideoCache;
import de.C32522f;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import p502d2.C32377b;
import p838ot.InterfaceC38833b;
import pt.C39134c;
import tt.C40350a;
import tt.C40352c;
import tv.danmaku.ijk.media.player.IMediaPlayer;
import tv.danmaku.ijk.media.player.IjkLibLoader;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;
import yt.C41764b;
import yt.C41770h;
import yt.C41772j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.videoplayer.playermanager.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25001c implements InterfaceC25000b {

    /* renamed from: d */
    public static int f95345d = 1;

    /* renamed from: e */
    public static IjkLibLoader f95346e;

    /* renamed from: a */
    public IjkMediaPlayer f95347a;

    /* renamed from: b */
    public List<C40352c> f95348b;

    /* renamed from: c */
    public Surface f95349c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.videoplayer.playermanager.c$a */
    public class a implements IjkMediaPlayer.OnNativeInvokeListener {
        @Override // tv.danmaku.ijk.media.player.IjkMediaPlayer.OnNativeInvokeListener
        public boolean onNativeInvoke(int i11, Bundle bundle) {
            return true;
        }

        public a() {
        }
    }

    @Override // com.chaoxing.videoplayer.playermanager.InterfaceC25000b
    /* renamed from: b */
    public void mo102562b(float speed, boolean soundTouch) {
        if (speed > 0.0f) {
            try {
                IjkMediaPlayer ijkMediaPlayer = this.f95347a;
                if (ijkMediaPlayer != null) {
                    ijkMediaPlayer.setSpeed(speed);
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            if (soundTouch) {
                C40352c c40352c = new C40352c(4, "soundtouch", 1);
                List<C40352c> listM102573l = m102573l();
                if (listM102573l != null) {
                    listM102573l.add(c40352c);
                } else {
                    listM102573l = new ArrayList<>();
                    listM102573l.add(c40352c);
                }
                m102577q(listM102573l);
            }
        }
    }

    @Override // com.chaoxing.videoplayer.playermanager.InterfaceC25000b
    /* renamed from: f */
    public int mo102566f() {
        return -1;
    }

    @Override // com.chaoxing.videoplayer.playermanager.InterfaceC25000b
    /* renamed from: h */
    public boolean mo102568h() {
        return true;
    }

    /* renamed from: o */
    public final void m102576o(Context context, Uri uri) throws IOException {
        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = null;
        try {
            try {
                parcelFileDescriptorOpenFileDescriptor = context.getApplicationContext().getContentResolver().openFileDescriptor(uri, "r");
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    this.f95347a.setDataSource(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                }
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    parcelFileDescriptorOpenFileDescriptor.close();
                }
            } catch (Throwable th2) {
                try {
                    th2.printStackTrace();
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        parcelFileDescriptorOpenFileDescriptor.close();
                    }
                } catch (Throwable th3) {
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        try {
                            parcelFileDescriptorOpenFileDescriptor.close();
                        } catch (IOException e11) {
                            e11.printStackTrace();
                        }
                    }
                    throw th3;
                }
            }
        } catch (IOException e12) {
            e12.printStackTrace();
        }
    }

    /* renamed from: k */
    public static IjkLibLoader m102570k() {
        return f95346e;
    }

    /* renamed from: p */
    public static void m102571p(IjkLibLoader ijkLibLoader) {
        f95346e = ijkLibLoader;
    }

    @Override // com.chaoxing.videoplayer.playermanager.InterfaceC25000b
    /* renamed from: a */
    public IMediaPlayer mo102561a() {
        return this.f95347a;
    }

    @Override // com.chaoxing.videoplayer.playermanager.InterfaceC25000b
    /* renamed from: c */
    public void mo102563c(float speed, boolean soundTouch) {
        try {
            IjkMediaPlayer ijkMediaPlayer = this.f95347a;
            if (ijkMediaPlayer != null) {
                ijkMediaPlayer.setSpeed(speed);
                this.f95347a.setOption(4, "soundtouch", soundTouch ? 1L : 0L);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.chaoxing.videoplayer.playermanager.InterfaceC25000b
    /* renamed from: d */
    public void mo102564d(Message msg) {
        IjkMediaPlayer ijkMediaPlayer;
        Object obj = msg.obj;
        if (obj == null && (ijkMediaPlayer = this.f95347a) != null) {
            ijkMediaPlayer.setSurface(null);
            return;
        }
        Surface surface = (Surface) obj;
        this.f95349c = surface;
        if (this.f95347a == null || !surface.isValid()) {
            return;
        }
        this.f95347a.setSurface(surface);
    }

    @Override // com.chaoxing.videoplayer.playermanager.InterfaceC25000b
    /* renamed from: e */
    public long mo102565e() {
        IjkMediaPlayer ijkMediaPlayer = this.f95347a;
        if (ijkMediaPlayer != null) {
            return ijkMediaPlayer.getTcpSpeed();
        }
        return 0L;
    }

    @Override // com.chaoxing.videoplayer.playermanager.InterfaceC25000b
    /* renamed from: g */
    public void mo102567g(boolean needMute) {
        IjkMediaPlayer ijkMediaPlayer = this.f95347a;
        if (ijkMediaPlayer != null) {
            if (needMute) {
                ijkMediaPlayer.setVolume(0.0f, 0.0f);
            } else {
                ijkMediaPlayer.setVolume(1.0f, 1.0f);
            }
        }
    }

    @Override // com.chaoxing.videoplayer.playermanager.InterfaceC25000b
    public long getCurrentPosition() {
        IjkMediaPlayer ijkMediaPlayer = this.f95347a;
        if (ijkMediaPlayer != null) {
            return ijkMediaPlayer.getCurrentPosition();
        }
        return 0L;
    }

    @Override // com.chaoxing.videoplayer.playermanager.InterfaceC25000b
    public long getDuration() {
        IjkMediaPlayer ijkMediaPlayer = this.f95347a;
        if (ijkMediaPlayer != null) {
            return ijkMediaPlayer.getDuration();
        }
        return 0L;
    }

    @Override // com.chaoxing.videoplayer.playermanager.InterfaceC25000b
    public int getVideoHeight() {
        IjkMediaPlayer ijkMediaPlayer = this.f95347a;
        if (ijkMediaPlayer != null) {
            return ijkMediaPlayer.getVideoHeight();
        }
        return 0;
    }

    @Override // com.chaoxing.videoplayer.playermanager.InterfaceC25000b
    public int getVideoSarDen() {
        IjkMediaPlayer ijkMediaPlayer = this.f95347a;
        if (ijkMediaPlayer != null) {
            return ijkMediaPlayer.getVideoSarDen();
        }
        return 1;
    }

    @Override // com.chaoxing.videoplayer.playermanager.InterfaceC25000b
    public int getVideoSarNum() {
        IjkMediaPlayer ijkMediaPlayer = this.f95347a;
        if (ijkMediaPlayer != null) {
            return ijkMediaPlayer.getVideoSarNum();
        }
        return 1;
    }

    @Override // com.chaoxing.videoplayer.playermanager.InterfaceC25000b
    public int getVideoWidth() {
        IjkMediaPlayer ijkMediaPlayer = this.f95347a;
        if (ijkMediaPlayer != null) {
            return ijkMediaPlayer.getVideoWidth();
        }
        return 0;
    }

    @Override // com.chaoxing.videoplayer.playermanager.InterfaceC25000b
    /* renamed from: i */
    public void mo102569i(Context context, Message message, List<C40352c> optionModelList, InterfaceC38833b cacheManager) throws Throwable {
        IjkMediaPlayer ijkMediaPlayer = f95346e == null ? new IjkMediaPlayer() : new IjkMediaPlayer(f95346e);
        this.f95347a = ijkMediaPlayer;
        ijkMediaPlayer.setAudioStreamType(3);
        this.f95347a.setOnNativeInvokeListener(new a());
        C40350a c40350a = (C40350a) message.obj;
        String strM163848d = c40350a.m163848d();
        try {
            if (C41772j.m168987g()) {
                C41764b.m168903h("enable mediaCodec");
                this.f95347a.setOption(4, "mediacodec", 1L);
                this.f95347a.setOption(4, "mediacodec-auto-rotate", 1L);
                this.f95347a.setOption(4, "mediacodec-handle-resolution-change", 1L);
            }
            this.f95347a.setOption(4, "start-on-prepared", 0L);
            this.f95347a.setOption(4, "enable-accurate-seek", 1L);
            this.f95347a.setOption(1, "fflags", "fastseek");
            this.f95347a.setOption(1, "analyzeduration", 1L);
            this.f95347a.setOption(1, "dns_cache_clear", 1L);
            this.f95347a.setOption(4, "soundtouch", 1L);
            this.f95347a.setOption(1, C32377b.f125348b, C32522f.m132401h());
            VideoCache videoCacheM163849e = c40350a.m163849e();
            C39134c.m159355l(this.f95347a, videoCacheM163849e);
            if (m102572j(videoCacheM163849e) && cacheManager != null && m102575n(strM163848d)) {
                this.f95347a.setDataSource(context, Uri.parse("ijkio:cache:ffio:" + strM163848d));
            } else if (TextUtils.isEmpty(strM163848d)) {
                this.f95347a.setDataSource(strM163848d, c40350a.m163845a());
            } else {
                Uri uri = Uri.parse(strM163848d);
                if (uri.getScheme().equals("android.resource")) {
                    this.f95347a.setDataSource(C41770h.m168976a(context, uri));
                } else if ("content".equals(uri.getScheme())) {
                    m102576o(context, uri);
                } else {
                    this.f95347a.setDataSource(strM163848d, c40350a.m163845a());
                }
            }
            this.f95347a.setLooping(c40350a.m163850f());
            if (c40350a.m163847c() != 1.0f && c40350a.m163847c() > 0.0f) {
                this.f95347a.setSpeed(c40350a.m163847c());
            }
            IjkMediaPlayer.native_setLogLevel(f95345d);
            m102574m(this.f95347a, optionModelList);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.chaoxing.videoplayer.playermanager.InterfaceC25000b
    public boolean isPlaying() {
        IjkMediaPlayer ijkMediaPlayer = this.f95347a;
        if (ijkMediaPlayer != null) {
            return ijkMediaPlayer.isPlaying();
        }
        return false;
    }

    /* renamed from: j */
    public final boolean m102572j(VideoCache videoCache) {
        return (videoCache == null || videoCache.getCacheConfig() == null || !videoCache.getCacheConfig().enableCache()) ? false : true;
    }

    /* renamed from: l */
    public List<C40352c> m102573l() {
        return this.f95348b;
    }

    /* renamed from: m */
    public final void m102574m(IjkMediaPlayer ijkMediaPlayer, List<C40352c> optionModelList) {
        if (optionModelList == null || optionModelList.size() <= 0) {
            return;
        }
        for (C40352c c40352c : optionModelList) {
            if (c40352c.m163924e() == 0) {
                ijkMediaPlayer.setOption(c40352c.m163920a(), c40352c.m163921b(), c40352c.m163922c());
            } else {
                ijkMediaPlayer.setOption(c40352c.m163920a(), c40352c.m163921b(), c40352c.m163923d());
            }
        }
    }

    /* renamed from: n */
    public final boolean m102575n(String url) {
        return url.contains("https") || url.contains("http");
    }

    @Override // com.chaoxing.videoplayer.playermanager.InterfaceC25000b
    public void pause() throws IllegalStateException {
        IjkMediaPlayer ijkMediaPlayer = this.f95347a;
        if (ijkMediaPlayer != null) {
            ijkMediaPlayer.pause();
        }
    }

    /* renamed from: q */
    public void m102577q(List<C40352c> optionModelList) {
        this.f95348b = optionModelList;
    }

    @Override // com.chaoxing.videoplayer.playermanager.InterfaceC25000b
    public void release() {
        try {
            IjkMediaPlayer ijkMediaPlayer = this.f95347a;
            if (ijkMediaPlayer != null) {
                ijkMediaPlayer.release();
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.chaoxing.videoplayer.playermanager.InterfaceC25000b
    public void releaseSurface() {
        Surface surface = this.f95349c;
        if (surface != null) {
            surface.release();
            this.f95349c = null;
        }
    }

    @Override // com.chaoxing.videoplayer.playermanager.InterfaceC25000b
    public void seekTo(long time) throws IllegalStateException {
        IjkMediaPlayer ijkMediaPlayer = this.f95347a;
        if (ijkMediaPlayer != null) {
            ijkMediaPlayer.seekTo(time);
        }
    }

    @Override // com.chaoxing.videoplayer.playermanager.InterfaceC25000b
    public void start() {
        try {
            IjkMediaPlayer ijkMediaPlayer = this.f95347a;
            if (ijkMediaPlayer != null) {
                ijkMediaPlayer.start();
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.chaoxing.videoplayer.playermanager.InterfaceC25000b
    public void stop() throws IllegalStateException {
        IjkMediaPlayer ijkMediaPlayer = this.f95347a;
        if (ijkMediaPlayer != null) {
            ijkMediaPlayer.stop();
        }
    }
}
