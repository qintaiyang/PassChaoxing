package com.chaoxing.webkit.layer.video;

import android.content.Context;
import android.graphics.Rect;
import android.view.ViewGroup;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.webkit.layer.video.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25087b {

    /* renamed from: c */
    public static VideoView f95596c;

    /* renamed from: d */
    public static Rect f95597d = new Rect();

    /* renamed from: a */
    public boolean f95598a;

    /* renamed from: b */
    public a f95599b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.webkit.layer.video.b$a */
    public interface a {
        /* renamed from: a */
        void mo102819a();
    }

    /* renamed from: a */
    public static boolean m102808a() {
        VideoView videoView = f95596c;
        return videoView != null && videoView.m102792j();
    }

    /* renamed from: d */
    public static void m102809d() {
        C25087b videoViewHolder;
        VideoView videoView = f95596c;
        if (videoView == null || (videoViewHolder = videoView.getVideoViewHolder()) == null || !videoViewHolder.m102815b()) {
            return;
        }
        f95596c.m102794l();
    }

    /* renamed from: e */
    public static void m102810e(Context context) {
        C25087b videoViewHolder;
        VideoView videoView = f95596c;
        if (videoView == null || (videoViewHolder = videoView.getVideoViewHolder()) == null || !videoViewHolder.m102815b()) {
            return;
        }
        f95596c.m102795m(context);
    }

    /* renamed from: f */
    public static void m102811f() {
        C25087b videoViewHolder;
        VideoView videoView = f95596c;
        if (videoView == null || (videoViewHolder = videoView.getVideoViewHolder()) == null || !videoViewHolder.m102815b() || f95596c.getGlobalVisibleRect(f95597d)) {
            return;
        }
        f95596c.m102796n();
    }

    /* renamed from: g */
    public static void m102812g() {
        C25087b videoViewHolder;
        VideoView videoView = f95596c;
        if (videoView == null || (videoViewHolder = videoView.getVideoViewHolder()) == null || !videoViewHolder.m102815b()) {
            return;
        }
        f95596c.m102796n();
    }

    /* renamed from: h */
    public static void m102813h() {
        VideoView videoView = f95596c;
        if (videoView != null) {
            videoView.m102796n();
            ViewGroup viewGroup = (ViewGroup) f95596c.getParent();
            if (viewGroup != null) {
                viewGroup.removeView(f95596c);
            }
            C25087b videoViewHolder = f95596c.getVideoViewHolder();
            if (videoViewHolder != null) {
                videoViewHolder.m102817j(false);
            }
            f95596c.setVideoViewHolder(null);
            f95596c.setVideoViewListener(null);
        }
    }

    /* renamed from: i */
    public static void m102814i(Context context) {
        VideoView videoView = f95596c;
        if (videoView == null || videoView.getContext() != context) {
            return;
        }
        m102813h();
        f95596c.m102800r();
        f95596c = null;
    }

    /* renamed from: b */
    public boolean m102815b() {
        return this.f95598a;
    }

    /* renamed from: c */
    public VideoView m102816c(Context context) {
        if (f95596c == null) {
            f95596c = new VideoView(context);
        } else {
            m102813h();
            if (context != f95596c.getContext()) {
                f95596c.m102800r();
                f95596c = new VideoView(context);
            }
        }
        f95596c.setVideoViewHolder(this);
        m102817j(true);
        return f95596c;
    }

    /* renamed from: j */
    public void m102817j(boolean enable) {
        a aVar;
        this.f95598a = enable;
        if (enable || (aVar = this.f95599b) == null) {
            return;
        }
        aVar.mo102819a();
    }

    /* renamed from: k */
    public void m102818k(a callback) {
        this.f95599b = callback;
    }
}
