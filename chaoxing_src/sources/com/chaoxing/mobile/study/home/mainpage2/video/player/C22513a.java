package com.chaoxing.mobile.study.home.mainpage2.video.player;

import android.content.Context;
import android.view.ViewGroup;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.study.home.mainpage2.video.player.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22513a {

    /* renamed from: c */
    public static MainZhiVideoPlayer f83051c;

    /* renamed from: a */
    public boolean f83052a;

    /* renamed from: b */
    public a f83053b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.video.player.a$a */
    public interface a {
        /* renamed from: a */
        void mo89895a();
    }

    /* renamed from: c */
    public static void m89896c() {
        C22513a holder;
        MainZhiVideoPlayer mainZhiVideoPlayer = f83051c;
        if (mainZhiVideoPlayer == null || (holder = mainZhiVideoPlayer.getHolder()) == null || !holder.m89901a()) {
            return;
        }
        f83051c.m89877g();
    }

    /* renamed from: d */
    public static void m89897d() {
        MainZhiVideoPlayer mainZhiVideoPlayer = f83051c;
        if (mainZhiVideoPlayer != null) {
            mainZhiVideoPlayer.m89877g();
            ViewGroup viewGroup = (ViewGroup) f83051c.getParent();
            if (viewGroup != null) {
                viewGroup.removeView(f83051c);
            }
            C22513a holder = f83051c.getHolder();
            if (holder != null) {
                holder.f83052a = false;
                a aVar = holder.f83053b;
                if (aVar != null) {
                    aVar.mo89895a();
                }
            }
            f83051c.setHolder(null);
            f83051c.setMainVideoCallback(null);
        }
    }

    /* renamed from: e */
    public static void m89898e(Context context) {
        MainZhiVideoPlayer mainZhiVideoPlayer = f83051c;
        if (mainZhiVideoPlayer == null || mainZhiVideoPlayer.getContext() != context) {
            return;
        }
        m89897d();
        f83051c.m89880j();
        f83051c = null;
    }

    /* renamed from: f */
    public static void m89899f() {
        C22513a holder;
        MainZhiVideoPlayer mainZhiVideoPlayer = f83051c;
        if (mainZhiVideoPlayer == null || (holder = mainZhiVideoPlayer.getHolder()) == null || !holder.m89901a()) {
            return;
        }
        f83051c.m89878h();
    }

    /* renamed from: h */
    public static void m89900h() {
        C22513a holder;
        MainZhiVideoPlayer mainZhiVideoPlayer = f83051c;
        if (mainZhiVideoPlayer == null || (holder = mainZhiVideoPlayer.getHolder()) == null || !holder.m89901a()) {
            return;
        }
        f83051c.m89876f();
    }

    /* renamed from: a */
    public boolean m89901a() {
        return this.f83052a;
    }

    /* renamed from: b */
    public MainZhiVideoPlayer m89902b(Context context) {
        if (f83051c == null) {
            f83051c = new MainZhiVideoPlayer(context);
        } else {
            m89897d();
            if (context != f83051c.getContext()) {
                f83051c.m89880j();
                f83051c = new MainZhiVideoPlayer(context);
            }
        }
        f83051c.setHolder(this);
        this.f83052a = true;
        return f83051c;
    }

    /* renamed from: g */
    public void m89903g(a callback) {
        this.f83053b = callback;
    }
}
