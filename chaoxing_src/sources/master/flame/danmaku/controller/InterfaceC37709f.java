package master.flame.danmaku.controller;

import android.view.View;
import l70.AbstractC37394d;
import l70.InterfaceC37403m;
import master.flame.danmaku.controller.HandlerC37706c;
import master.flame.danmaku.danmaku.model.android.DanmakuContext;
import o70.AbstractC38110a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: master.flame.danmaku.controller.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public interface InterfaceC37709f {

    /* renamed from: H0 */
    public static final int f138978H0 = 0;

    /* renamed from: I0 */
    public static final int f138979I0 = 1;

    /* renamed from: J0 */
    public static final int f138980J0 = 2;

    /* renamed from: K0 */
    public static final int f138981K0 = 3;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: master.flame.danmaku.controller.f$a */
    public interface a {
        /* renamed from: a */
        boolean mo63944a(InterfaceC37709f interfaceC37709f);

        /* renamed from: b */
        boolean mo63945b(InterfaceC37403m interfaceC37403m);

        /* renamed from: c */
        boolean mo63946c(InterfaceC37403m interfaceC37403m);
    }

    /* renamed from: a */
    void mo155006a(AbstractC37394d abstractC37394d);

    /* renamed from: b */
    void mo155007b(long j11);

    /* renamed from: c */
    void mo155008c(AbstractC37394d abstractC37394d, boolean z11);

    /* renamed from: d */
    void mo155009d(boolean z11);

    /* renamed from: e */
    boolean mo155010e();

    /* renamed from: f */
    void mo155011f();

    /* renamed from: g */
    void mo155012g(boolean z11);

    DanmakuContext getConfig();

    long getCurrentTime();

    InterfaceC37403m getCurrentVisibleDanmakus();

    int getHeight();

    a getOnDanmakuClickListener();

    View getView();

    int getWidth();

    float getXOff();

    float getYOff();

    /* renamed from: h */
    long mo155013h();

    void hide();

    boolean isHardwareAccelerated();

    boolean isShown();

    /* renamed from: j */
    void mo155014j(Long l11);

    /* renamed from: k */
    boolean mo155015k();

    /* renamed from: l */
    void mo155016l();

    /* renamed from: m */
    void mo155017m();

    /* renamed from: p */
    void mo155018p(AbstractC38110a abstractC38110a, DanmakuContext danmakuContext);

    void pause();

    /* renamed from: q */
    void mo155019q(Long l11);

    /* renamed from: r */
    void mo155020r(a aVar, float f11, float f12);

    void release();

    void resume();

    void setCallback(HandlerC37706c.d dVar);

    void setDrawingThreadType(int i11);

    void setOnDanmakuClickListener(a aVar);

    void setVisibility(int i11);

    void show();

    void start();

    void stop();

    /* renamed from: t */
    boolean mo155021t();

    void toggle();

    /* renamed from: w */
    void mo155022w(boolean z11);
}
