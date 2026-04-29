package com.baidu.platform.comapi.bmsdk;

import com.baidu.platform.comapi.bmsdk.p189ui.BmBaseUI;
import com.baidu.platform.comapi.bmsdk.p189ui.BmRichView;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class BmBaseMarker extends BmDrawItem {

    /* renamed from: i */
    private double f14612i;

    /* renamed from: j */
    private double f14613j;

    /* renamed from: k */
    private double f14614k;

    /* renamed from: l */
    private int f14615l;

    /* renamed from: m */
    private int f14616m;

    /* renamed from: n */
    private int f14617n;

    /* renamed from: o */
    private float f14618o;

    /* renamed from: p */
    private float f14619p;

    /* renamed from: q */
    private float f14620q;

    /* renamed from: r */
    private float f14621r;

    /* renamed from: s */
    private String f14622s;

    /* renamed from: t */
    private String f14623t;

    /* renamed from: u */
    private String f14624u;

    /* renamed from: v */
    private ArrayList<BmRichView> f14625v;

    private BmBaseMarker() {
        super(3, 0L);
        this.f14612i = 0.0d;
        this.f14613j = 0.0d;
        this.f14614k = 0.0d;
        this.f14615l = 0;
        this.f14616m = 0;
        this.f14617n = 0;
        this.f14618o = 0.0f;
        this.f14619p = 1.0f;
        this.f14620q = 1.0f;
        this.f14621r = 1.0f;
        this.f14622s = "";
        this.f14623t = "";
        this.f14624u = "";
        this.f14625v = new ArrayList<>();
    }

    private static native boolean nativeAddRichView(long j11, long j12);

    private static native boolean nativeClearRichViews(long j11);

    private static native boolean nativeRemoveRichView(long j11, long j12);

    private static native boolean nativeSetBuildingId(long j11, String str);

    private static native boolean nativeSetCollisionBehavior(long j11, int i11);

    private static native boolean nativeSetCollisionPriority(long j11, short s11);

    private static native boolean nativeSetDrawFullscreenMaskFlag(long j11, boolean z11);

    private static native boolean nativeSetFixX(long j11, int i11);

    private static native boolean nativeSetFixY(long j11, int i11);

    private static native boolean nativeSetFloorId(long j11, String str);

    private static native boolean nativeSetFollowMapRotateAxis(long j11, int i11);

    private static native boolean nativeSetHeight(long j11, int i11);

    private static native boolean nativeSetId(long j11, String str);

    private static native boolean nativeSetIsFix(long j11, int i11);

    private static native boolean nativeSetLocated(long j11, int i11);

    private static native boolean nativeSetOffsetX(long j11, int i11, int i12);

    private static native boolean nativeSetOffsetY(long j11, int i11, int i12);

    private static native boolean nativeSetPerspective(long j11, int i11);

    private static native boolean nativeSetRotate(long j11, float f11);

    private static native boolean nativeSetRotateFeature(long j11, int i11);

    private static native boolean nativeSetScale(long j11, float f11);

    private static native boolean nativeSetScaleX(long j11, float f11);

    private static native boolean nativeSetScaleY(long j11, float f11);

    private static native boolean nativeSetTrackBy(long j11, int i11);

    private static native boolean nativeSetWidth(long j11, int i11);

    private static native boolean nativeSetX(long j11, double d11);

    private static native boolean nativeSetXYZ(long j11, double d11, double d12, double d13);

    private static native boolean nativeSetY(long j11, double d11);

    private static native boolean nativeSetZ(long j11, double d11);

    /* renamed from: a */
    public boolean m16074a(C5147b c5147b) {
        double d11 = c5147b.f14668a;
        this.f14612i = d11;
        double d12 = c5147b.f14669b;
        this.f14613j = d12;
        double d13 = c5147b.f14670c;
        this.f14614k = d13;
        return nativeSetXYZ(this.nativeInstance, d11, d12, d13);
    }

    /* renamed from: b */
    public boolean m16079b(int i11, EnumC5150d enumC5150d) {
        this.f14617n = i11;
        return nativeSetOffsetY(this.nativeInstance, i11, enumC5150d.m16192a());
    }

    /* renamed from: d */
    public boolean m16083d(float f11) {
        this.f14619p = f11;
        return nativeSetScaleX(this.nativeInstance, f11);
    }

    /* renamed from: e */
    public boolean m16086e(int i11) {
        return nativeSetFixX(this.nativeInstance, i11);
    }

    /* renamed from: c */
    public boolean m16082c(float f11) {
        this.f14619p = f11;
        this.f14620q = f11;
        return nativeSetScale(this.nativeInstance, f11);
    }

    /* renamed from: e */
    public boolean m16085e(float f11) {
        this.f14620q = f11;
        return nativeSetScaleY(this.nativeInstance, f11);
    }

    /* renamed from: f */
    public boolean m16087f(int i11) {
        return nativeSetFixY(this.nativeInstance, i11);
    }

    /* renamed from: g */
    public boolean m16088g(int i11) {
        return nativeSetFollowMapRotateAxis(this.nativeInstance, i11);
    }

    /* renamed from: h */
    public boolean m16089h(int i11) {
        return nativeSetIsFix(this.nativeInstance, i11);
    }

    /* renamed from: i */
    public boolean m16090i(int i11) {
        this.f14615l = i11;
        return nativeSetLocated(this.nativeInstance, i11);
    }

    /* renamed from: j */
    public boolean m16091j(int i11) {
        return m16073a(i11, EnumC5150d.NO_SCALE_DPI);
    }

    /* renamed from: k */
    public boolean m16092k(int i11) {
        return m16079b(i11, EnumC5150d.NO_SCALE_DPI);
    }

    /* renamed from: l */
    public boolean m16093l(int i11) {
        return nativeSetPerspective(this.nativeInstance, i11);
    }

    /* renamed from: b */
    public boolean m16078b(float f11) {
        this.f14618o = f11;
        return nativeSetRotate(this.nativeInstance, f11);
    }

    /* renamed from: d */
    public boolean m16084d(int i11) {
        return nativeSetCollisionBehavior(this.nativeInstance, i11);
    }

    /* renamed from: a */
    public boolean m16073a(int i11, EnumC5150d enumC5150d) {
        this.f14616m = i11;
        return nativeSetOffsetX(this.nativeInstance, i11, enumC5150d.m16192a());
    }

    /* renamed from: b */
    public boolean m16081b(short s11) {
        return nativeSetCollisionPriority(this.nativeInstance, s11);
    }

    /* renamed from: b */
    public boolean m16080b(BmRichView bmRichView) {
        this.f14625v.remove(bmRichView);
        return nativeRemoveRichView(this.nativeInstance, bmRichView.getNativeInstance());
    }

    /* renamed from: a */
    public boolean m16075a(BmRichView bmRichView) {
        this.f14625v.add(bmRichView);
        return nativeAddRichView(this.nativeInstance, bmRichView.getNativeInstance());
    }

    /* renamed from: b */
    public BmBaseUI m16077b(long j11) {
        if (j11 == 0) {
            return null;
        }
        Iterator<BmRichView> it = this.f14625v.iterator();
        while (it.hasNext()) {
            BmBaseUI bmBaseUIM16237a = it.next().m16237a(j11);
            if (bmBaseUIM16237a != null) {
                return bmBaseUIM16237a;
            }
        }
        return null;
    }

    /* renamed from: a */
    public boolean m16076a(String str) {
        return nativeSetId(this.nativeInstance, str);
    }

    public BmBaseMarker(int i11, long j11) {
        super(i11, j11);
        this.f14612i = 0.0d;
        this.f14613j = 0.0d;
        this.f14614k = 0.0d;
        this.f14615l = 0;
        this.f14616m = 0;
        this.f14617n = 0;
        this.f14618o = 0.0f;
        this.f14619p = 1.0f;
        this.f14620q = 1.0f;
        this.f14621r = 1.0f;
        this.f14622s = "";
        this.f14623t = "";
        this.f14624u = "";
        this.f14625v = new ArrayList<>();
    }
}
