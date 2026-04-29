package com.baidu.platform.comapi.bmsdk;

import com.baidu.mapapi.map.BM3DModel;
import com.baidu.platform.comapi.bmsdk.p189ui.BmBaseUI;
import com.baidu.platform.comapi.bmsdk.p189ui.BmRichView;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class Bm3DModel extends BmDrawItem {

    /* renamed from: i */
    private C5143a f14606i;

    /* renamed from: j */
    private ArrayList<BmRichView> f14607j;

    /* renamed from: k */
    private String f14608k;

    /* renamed from: l */
    private BM3DModel f14609l;

    private static native boolean nativeAddRichView(long j11, long j12);

    private static native boolean nativeClearRichViews(long j11);

    private static native long nativeCreate();

    private static native boolean nativeLoad(long j11, String str, int i11);

    private static native boolean nativeLoadByPath(long j11, String str, String str2, int i11);

    private static native boolean nativeRemoveRichView(long j11, long j12);

    private static native boolean nativeSetAlwaysShowFront(long j11, boolean z11);

    private static native boolean nativeSetAnimationIndex(long j11, int i11);

    private static native boolean nativeSetAnimationIsEnable(long j11, boolean z11);

    private static native boolean nativeSetAnimationRepeatCount(long j11, int i11);

    private static native boolean nativeSetAnimationSpeed(long j11, float f11);

    private static native boolean nativeSetBuildingId(long j11, String str);

    private static native boolean nativeSetCollisionBehavior(long j11, int i11);

    private static native boolean nativeSetCollisionPriority(long j11, short s11);

    private static native boolean nativeSetFloorId(long j11, String str);

    private static native boolean nativeSetOffset(long j11, double d11, double d12, double d13);

    private static native boolean nativeSetPosition(long j11, double d11, double d12, double d13);

    private static native boolean nativeSetRotation(long j11, float f11, float f12, float f13);

    private static native boolean nativeSetScale(long j11, float f11);

    private static native boolean nativeSetScaleByLevel(long j11, boolean z11);

    /* renamed from: a */
    public void m16038a(BM3DModel bM3DModel) {
        this.f14609l = bM3DModel;
    }

    /* renamed from: b */
    public boolean m16044b(float f11) {
        return nativeSetAnimationSpeed(this.nativeInstance, f11);
    }

    /* renamed from: c */
    public boolean m16045c(float f11) {
        this.f14606i.m16189a(f11);
        return nativeSetScale(this.nativeInstance, f11);
    }

    /* renamed from: d */
    public boolean m16048d(boolean z11) {
        return nativeSetScaleByLevel(this.nativeInstance, z11);
    }

    /* renamed from: a */
    public boolean m16042a(String str, String str2, int i11) {
        return nativeLoadByPath(this.nativeInstance, str, str2, i11);
    }

    /* renamed from: b */
    public BmBaseUI m16043b(long j11) {
        if (j11 == 0) {
            return null;
        }
        Iterator<BmRichView> it = this.f14607j.iterator();
        while (it.hasNext()) {
            BmBaseUI bmBaseUIM16237a = it.next().m16237a(j11);
            if (bmBaseUIM16237a != null) {
                return bmBaseUIM16237a;
            }
        }
        return null;
    }

    /* renamed from: d */
    public boolean m16047d(int i11) {
        return nativeSetAnimationIndex(this.nativeInstance, i11);
    }

    /* renamed from: e */
    public boolean m16049e(int i11) {
        return nativeSetAnimationRepeatCount(this.nativeInstance, i11);
    }

    public Bm3DModel() {
        super(20, nativeCreate());
        this.f14607j = new ArrayList<>();
        this.f14608k = "";
        this.f14606i = new C5143a();
    }

    /* renamed from: a */
    public boolean m16041a(C5147b c5147b) {
        this.f14606i.m16191a(c5147b);
        return nativeSetPosition(this.nativeInstance, c5147b.f14668a, c5147b.f14669b, c5147b.f14670c);
    }

    /* renamed from: c */
    public boolean m16046c(boolean z11) {
        return nativeSetAnimationIsEnable(this.nativeInstance, z11);
    }

    /* renamed from: a */
    public boolean m16039a(double d11, double d12, double d13) {
        return nativeSetOffset(this.nativeInstance, d11, d12, d13);
    }

    /* renamed from: a */
    public boolean m16040a(float f11, float f12, float f13) {
        this.f14606i.m16190a(f11, f12, f13);
        return nativeSetRotation(this.nativeInstance, f11, f12, f13);
    }
}
