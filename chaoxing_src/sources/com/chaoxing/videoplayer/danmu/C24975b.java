package com.chaoxing.videoplayer.danmu;

import android.content.Context;
import android.graphics.Color;
import android.text.Spannable;
import com.chaoxing.android.util.C6514d;
import java.util.HashMap;
import l70.AbstractC37394d;
import l70.C37396f;
import l70.InterfaceC37403m;
import m70.C37691c;
import master.flame.danmaku.controller.HandlerC37706c;
import master.flame.danmaku.controller.InterfaceC37709f;
import master.flame.danmaku.danmaku.model.android.DanmakuContext;
import master.flame.danmaku.p765ui.widget.DanmakuView;
import o70.AbstractC38110a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.videoplayer.danmu.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C24975b {

    /* renamed from: e */
    public static C24975b f95243e;

    /* renamed from: a */
    public DanmakuView f95244a;

    /* renamed from: b */
    public DanmakuContext f95245b = DanmakuContext.m155025e();

    /* renamed from: c */
    public AbstractC38110a f95246c = new a();

    /* renamed from: d */
    public DanmuSetting f95247d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.videoplayer.danmu.b$a */
    public class a extends AbstractC38110a {
        public a() {
        }

        @Override // o70.AbstractC38110a
        /* renamed from: f */
        public InterfaceC37403m mo64728f() {
            return new C37691c();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.videoplayer.danmu.b$b */
    public class b implements HandlerC37706c.d {
        public b() {
        }

        @Override // master.flame.danmaku.controller.HandlerC37706c.d
        /* renamed from: v */
        public void mo64751v() {
            C24975b.this.m102422t(r0.f95247d.m102384c());
        }

        @Override // master.flame.danmaku.controller.HandlerC37706c.d
        /* renamed from: o */
        public void mo64748o(C37396f timer) {
        }

        @Override // master.flame.danmaku.controller.HandlerC37706c.d
        /* renamed from: u */
        public void mo64750u(AbstractC37394d danmaku) {
        }

        @Override // master.flame.danmaku.controller.HandlerC37706c.d
        /* renamed from: s */
        public void mo64749s() {
        }
    }

    /* renamed from: j */
    public void m102412j(Context context, DanmuSetting setting) {
        if (setting == null) {
            setting = new DanmuSetting();
        }
        this.f95247d = setting;
        HashMap map = new HashMap(1);
        map.put(1, Integer.valueOf(setting.m102382a()));
        HashMap map2 = new HashMap(2);
        Boolean bool = Boolean.TRUE;
        map2.put(1, bool);
        map2.put(5, bool);
        C24974a c24974a = new C24974a(context);
        if (setting.m102385d() != null) {
            c24974a.m102402m(setting.m102385d());
        }
        this.f95245b.m155034I(2, 3.0f).m155038M(false).m155050Y(1.5f).m155029D(c24974a, null).m155045T(map).m155077w(map2).m155033H(40);
        DanmakuView danmakuView = this.f95244a;
        if (danmakuView != null) {
            danmakuView.setCallback(new b());
            if (setting.m102383b() == null) {
                setting.m102387f(this.f95246c);
            }
            this.f95244a.mo155018p(setting.m102383b(), this.f95245b);
            this.f95244a.mo155022w(true);
        }
    }

    /* renamed from: d */
    public static AbstractC37394d m102404d(DanmakuContext danmakuContext, Context context, Spannable danmuMsg, long time) {
        AbstractC37394d abstractC37394dM154795f = danmakuContext.f138984A.m154795f(1, danmakuContext);
        if (abstractC37394dM154795f == null) {
            return null;
        }
        abstractC37394dM154795f.f137992I = danmakuContext.f139012y;
        abstractC37394dM154795f.f137998c = danmuMsg;
        abstractC37394dM154795f.f138009n = 5;
        abstractC37394dM154795f.f138010o = (byte) 1;
        abstractC37394dM154795f.f138021z = false;
        abstractC37394dM154795f.m153625G(time);
        abstractC37394dM154795f.f138007l = C6514d.m23595d(context, 18.0f);
        abstractC37394dM154795f.f138002g = Color.parseColor("#FFFFFF");
        abstractC37394dM154795f.f138005j = 0;
        return abstractC37394dM154795f;
    }

    /* renamed from: e */
    public static C24975b m102405e() {
        if (f95243e == null) {
            f95243e = new C24975b();
        }
        return f95243e;
    }

    /* renamed from: b */
    public void m102406b(AbstractC37394d danmaku) {
        DanmakuView danmakuView;
        if (danmaku == null || (danmakuView = this.f95244a) == null) {
            return;
        }
        danmakuView.mo155006a(danmaku);
    }

    /* renamed from: c */
    public AbstractC37394d m102407c(Spannable danmuMsg, long time) {
        DanmakuContext danmakuContext = this.f95245b;
        AbstractC37394d abstractC37394dM154795f = danmakuContext.f138984A.m154795f(1, danmakuContext);
        if (abstractC37394dM154795f == null) {
            return null;
        }
        abstractC37394dM154795f.f137992I = this.f95245b.f139012y;
        abstractC37394dM154795f.f137998c = danmuMsg;
        abstractC37394dM154795f.f138010o = (byte) 1;
        abstractC37394dM154795f.f138021z = false;
        if (time < 0) {
            DanmakuView danmakuView = this.f95244a;
            if (danmakuView != null) {
                abstractC37394dM154795f.m153625G(danmakuView.getCurrentTime() + 200);
            }
        } else {
            abstractC37394dM154795f.m153625G(time);
        }
        DanmakuView danmakuView2 = this.f95244a;
        if (danmakuView2 != null) {
            abstractC37394dM154795f.f138009n = 5;
            abstractC37394dM154795f.f138007l = C6514d.m23595d(danmakuView2.getContext(), 18.0f);
        }
        abstractC37394dM154795f.f138002g = Color.parseColor("#FFFFFF");
        abstractC37394dM154795f.f138005j = 0;
        return abstractC37394dM154795f;
    }

    /* renamed from: f */
    public DanmakuContext m102408f() {
        return this.f95245b;
    }

    /* renamed from: g */
    public DanmakuView m102409g() {
        return this.f95244a;
    }

    /* renamed from: h */
    public DanmuSetting m102410h() {
        return this.f95247d;
    }

    /* renamed from: i */
    public void m102411i() {
        DanmakuView danmakuView = this.f95244a;
        if (danmakuView != null) {
            danmakuView.hide();
            this.f95244a.setVisibility(8);
        }
    }

    /* renamed from: k */
    public void m102413k() {
        DanmakuView danmakuView = this.f95244a;
        if (danmakuView == null || !danmakuView.mo155015k()) {
            return;
        }
        this.f95244a.pause();
    }

    /* renamed from: l */
    public void m102414l(AbstractC38110a parser) {
        DanmakuView danmakuView = this.f95244a;
        if (danmakuView == null || !danmakuView.mo155015k()) {
            return;
        }
        this.f95244a.mo155018p(parser, m102408f());
    }

    /* renamed from: m */
    public void m102415m() {
        DanmakuView danmakuView = this.f95244a;
        if (danmakuView != null) {
            danmakuView.release();
            this.f95244a.mo155011f();
        }
    }

    /* renamed from: n */
    public void m102416n() {
        DanmakuView danmakuView = this.f95244a;
        if (danmakuView == null || !danmakuView.mo155015k()) {
            return;
        }
        this.f95244a.resume();
    }

    /* renamed from: o */
    public void m102417o(long time) {
        DanmakuView danmakuView = this.f95244a;
        if (danmakuView != null) {
            danmakuView.mo155019q(Long.valueOf(time));
        }
    }

    /* renamed from: p */
    public void m102418p(InterfaceC37709f.a listener) {
        DanmakuView danmakuView;
        if (listener == null || (danmakuView = this.f95244a) == null) {
            return;
        }
        danmakuView.setOnDanmakuClickListener(listener);
    }

    /* renamed from: q */
    public void m102419q(DanmakuView danmakuView) {
        this.f95244a = danmakuView;
    }

    /* renamed from: r */
    public void m102420r() {
        DanmakuView danmakuView = this.f95244a;
        if (danmakuView != null) {
            danmakuView.show();
            this.f95244a.setVisibility(0);
        }
    }

    /* renamed from: s */
    public void m102421s(long position) {
        DanmakuView danmakuView = this.f95244a;
        if (danmakuView != null) {
            danmakuView.mo155014j(Long.valueOf(position));
            this.f95244a.setVisibility(0);
        }
    }

    /* renamed from: t */
    public void m102422t(long time) {
        DanmakuView danmakuView = this.f95244a;
        if (danmakuView != null) {
            if (time == 0) {
                danmakuView.start();
            } else {
                danmakuView.mo155007b(time);
            }
        }
    }

    /* renamed from: u */
    public void m102423u() {
        DanmakuView danmakuView = this.f95244a;
        if (danmakuView != null) {
            danmakuView.stop();
        }
    }
}
