package com.chaoxing.mobile.live;

import android.graphics.Color;
import android.text.SpannableStringBuilder;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.chat.util.SmileUtils;
import java.util.HashMap;
import java.util.Random;
import l70.AbstractC37394d;
import l70.C37396f;
import l70.InterfaceC37403m;
import m70.C37691c;
import m70.C37695g;
import master.flame.danmaku.controller.HandlerC37706c;
import master.flame.danmaku.controller.InterfaceC37709f;
import master.flame.danmaku.danmaku.model.android.DanmakuContext;
import master.flame.danmaku.p765ui.widget.DanmakuView;
import o70.AbstractC38110a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.live.p1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public final class C16679p1 {

    /* renamed from: e */
    public static final String[] f59447e = {"#E93B01", "#FF8B00", "#FFD200", "#A1DC37", "#2EDAF6", "#EF69C7", "#9B7BF2", "#2FCD8B", "#9ADF66"};

    /* renamed from: a */
    public DanmakuView f59448a;

    /* renamed from: b */
    public DanmakuContext f59449b = DanmakuContext.m155025e();

    /* renamed from: c */
    public AbstractC38110a f59450c = new a();

    /* renamed from: d */
    public final Random f59451d = new Random();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.p1$a */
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
    /* renamed from: com.chaoxing.mobile.live.p1$b */
    public class b implements HandlerC37706c.d {

        /* renamed from: a */
        public final /* synthetic */ long f59453a;

        public b(final long val$startTime) {
            this.f59453a = val$startTime;
        }

        @Override // master.flame.danmaku.controller.HandlerC37706c.d
        /* renamed from: v */
        public void mo64751v() {
            C16679p1.this.m64747r(this.f59453a);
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

    /* renamed from: k */
    public static synchronized C16679p1 m64731k(DanmakuView danmakuView) {
        return new C16679p1(danmakuView);
    }

    /* renamed from: b */
    public void m64732b(AbstractC37394d danmaku) {
        DanmakuView danmakuView;
        if (danmaku == null || (danmakuView = this.f59448a) == null) {
            return;
        }
        danmakuView.mo155006a(danmaku);
    }

    /* renamed from: c */
    public AbstractC37394d m64733c(CharSequence danmakuMsg) {
        return m64734d(danmakuMsg, -1L);
    }

    /* renamed from: d */
    public AbstractC37394d m64734d(CharSequence danmakuMsg, long time) {
        DanmakuContext danmakuContext = this.f59449b;
        AbstractC37394d abstractC37394dM154795f = danmakuContext.f138984A.m154795f(1, danmakuContext);
        if (abstractC37394dM154795f == null) {
            return null;
        }
        abstractC37394dM154795f.f137992I = this.f59449b.f139012y;
        String[] strArrSplit = danmakuMsg.toString().split("：");
        if (strArrSplit.length == 2 && C16605b.m64568e(strArrSplit[1])) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) strArrSplit[0]).append((CharSequence) "：").append((CharSequence) C16605b.m64567d(this.f59448a.getContext(), strArrSplit[1]));
            abstractC37394dM154795f.f137998c = spannableStringBuilder;
        } else {
            abstractC37394dM154795f.f137998c = SmileUtils.getSmiledText(this.f59448a.getContext(), danmakuMsg);
        }
        abstractC37394dM154795f.f138009n = 5;
        abstractC37394dM154795f.f138010o = (byte) 1;
        abstractC37394dM154795f.f138021z = true;
        if (time < 0) {
            DanmakuView danmakuView = this.f59448a;
            if (danmakuView != null) {
                abstractC37394dM154795f.m153625G(danmakuView.getCurrentTime() + 200);
            }
        } else {
            abstractC37394dM154795f.m153625G(time);
        }
        abstractC37394dM154795f.f138007l = C6514d.m23595d(this.f59448a.getContext(), 16.0f);
        abstractC37394dM154795f.f138002g = Color.parseColor(f59447e[this.f59451d.nextInt(9)]);
        abstractC37394dM154795f.f138005j = 0;
        return abstractC37394dM154795f;
    }

    /* renamed from: e */
    public long m64735e() {
        return this.f59448a.getCurrentTime();
    }

    /* renamed from: f */
    public void m64736f() {
        DanmakuView danmakuView = this.f59448a;
        if (danmakuView != null) {
            danmakuView.hide();
            this.f59448a.setVisibility(8);
        }
    }

    /* renamed from: g */
    public void m64737g(int maxLines) {
        m64738h(maxLines, -1L, this.f59450c);
    }

    /* renamed from: h */
    public void m64738h(int maxLines, final long startTime, AbstractC38110a parser) {
        HashMap map = new HashMap(1);
        map.put(1, Integer.valueOf(maxLines));
        HashMap map2 = new HashMap(2);
        Boolean bool = Boolean.TRUE;
        map2.put(1, bool);
        map2.put(5, bool);
        this.f59449b.m155034I(2, 3.0f).m155038M(false).m155050Y(1.5f).m155029D(new C37695g(), null).m155045T(map).m155077w(map2).m155033H(40);
        DanmakuView danmakuView = this.f59448a;
        if (danmakuView != null) {
            danmakuView.setCallback(new b(startTime));
            if (parser != null) {
                this.f59448a.mo155018p(parser, this.f59449b);
            } else {
                this.f59448a.mo155018p(this.f59450c, this.f59449b);
            }
            this.f59448a.mo155022w(true);
        }
    }

    /* renamed from: i */
    public void m64739i(int maxLines, AbstractC38110a parser) {
        m64738h(maxLines, -1L, parser);
    }

    /* renamed from: j */
    public boolean m64740j() {
        DanmakuView danmakuView = this.f59448a;
        return danmakuView != null && danmakuView.isShown();
    }

    /* renamed from: l */
    public void m64741l() {
        DanmakuView danmakuView = this.f59448a;
        if (danmakuView == null || !danmakuView.mo155015k()) {
            return;
        }
        this.f59448a.pause();
    }

    /* renamed from: m */
    public void m64742m() {
        DanmakuView danmakuView = this.f59448a;
        if (danmakuView != null) {
            danmakuView.release();
            this.f59448a = null;
        }
    }

    /* renamed from: n */
    public void m64743n() {
        DanmakuView danmakuView = this.f59448a;
        if (danmakuView != null && danmakuView.mo155015k() && this.f59448a.mo155021t()) {
            this.f59448a.resume();
        }
    }

    /* renamed from: o */
    public void m64744o(long time) {
        DanmakuView danmakuView = this.f59448a;
        if (danmakuView != null) {
            danmakuView.mo155019q(Long.valueOf(time));
        }
    }

    /* renamed from: p */
    public void m64745p(InterfaceC37709f.a onDanmakuClickListener) {
        DanmakuView danmakuView = this.f59448a;
        if (danmakuView != null) {
            danmakuView.setOnDanmakuClickListener(onDanmakuClickListener);
        }
    }

    /* renamed from: q */
    public void m64746q() {
        DanmakuView danmakuView = this.f59448a;
        if (danmakuView != null) {
            danmakuView.show();
            this.f59448a.setVisibility(0);
        }
    }

    /* renamed from: r */
    public final void m64747r(long time) {
        if (time == 0) {
            this.f59448a.start();
        } else {
            this.f59448a.mo155007b(time);
        }
    }

    public C16679p1(DanmakuView danmakuView) {
        this.f59448a = danmakuView;
    }
}
