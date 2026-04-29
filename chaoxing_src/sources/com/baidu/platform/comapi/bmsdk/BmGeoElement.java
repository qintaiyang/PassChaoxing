package com.baidu.platform.comapi.bmsdk;

import com.baidu.platform.comapi.bmsdk.style.BmLineStyle;
import com.baidu.platform.comapi.bmsdk.style.BmTrackStyle;
import com.baidu.platform.comapi.bmsdk.style.C5152a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class BmGeoElement extends BmObject {

    /* renamed from: a */
    static final /* synthetic */ boolean f14635a = true;

    /* renamed from: b */
    private final int f14636b;

    /* renamed from: c */
    private BmLineStyle f14637c;

    /* renamed from: d */
    private BmTrackStyle f14638d;

    /* renamed from: e */
    private List<C5147b> f14639e;

    /* renamed from: f */
    private String f14640f;

    /* renamed from: g */
    private int f14641g;

    public BmGeoElement() {
        super(70, nativeCreate(0));
        this.f14639e = new ArrayList();
        this.f14636b = 0;
    }

    private static native boolean nativeAddPoint(long j11, double d11, double d12, double d13);

    private static native boolean nativeAddStyleOption(long j11, long j12);

    private static native boolean nativeClearGradientColors(long j11);

    private static native long nativeCreate(int i11);

    private static native boolean nativeDelGradientColors(long j11, int i11);

    private static native boolean nativeRemoveStyleOption(long j11, long j12);

    private static native boolean nativeSetCoordChainHandle(long j11, long j12);

    private static native boolean nativeSetCoordChainType(long j11, int i11);

    private static native boolean nativeSetGradientColors(long j11, int i11, int[] iArr, int i12);

    private static native boolean nativeSetPoints(long j11, double[] dArr, int i11, int i12);

    private static native boolean nativeSetStyle(long j11, long j12);

    private static native boolean nativeSetTrackStyle(long j11, long j12);

    /* renamed from: a */
    public boolean m16122a(BmLineStyle bmLineStyle) {
        this.f14637c = bmLineStyle;
        return nativeSetStyle(this.nativeInstance, bmLineStyle.getNativeInstance());
    }

    /* renamed from: b */
    public boolean m16125b(List<C5147b> list) {
        double[] dArr;
        this.f14639e.clear();
        this.f14639e.addAll(list);
        int i11 = 0;
        if (list == null || list.size() <= 0) {
            dArr = null;
        } else {
            int size = list.size() * 3;
            dArr = new double[size];
            for (int i12 = 0; i12 < list.size(); i12++) {
                int i13 = i12 * 3;
                dArr[i13] = list.get(i12).f14668a;
                dArr[i13 + 1] = list.get(i12).f14669b;
                dArr[i13 + 2] = list.get(i12).f14670c;
                if (list.get(i12).f14670c < 0.0d) {
                    return false;
                }
            }
            i11 = size;
        }
        if (f14635a || dArr != null) {
            return nativeSetPoints(this.nativeInstance, dArr, i11, 3);
        }
        throw new AssertionError();
    }

    /* renamed from: a */
    public boolean m16123a(BmTrackStyle bmTrackStyle) {
        this.f14638d = bmTrackStyle;
        return nativeSetTrackStyle(this.nativeInstance, bmTrackStyle.getNativeInstance());
    }

    public BmGeoElement(int i11) {
        super(70, nativeCreate(i11));
        this.f14639e = new ArrayList();
        this.f14636b = i11;
    }

    /* renamed from: a */
    public boolean m16124a(List<C5147b> list) {
        double[] dArr;
        this.f14639e.clear();
        this.f14639e.addAll(list);
        int i11 = 0;
        if (list == null || list.size() <= 0) {
            dArr = null;
        } else {
            int size = list.size() * 2;
            dArr = new double[size];
            while (i11 < list.size()) {
                int i12 = i11 * 2;
                dArr[i12] = list.get(i11).f14668a;
                dArr[i12 + 1] = list.get(i11).f14669b;
                i11++;
            }
            i11 = size;
        }
        return nativeSetPoints(this.nativeInstance, dArr, i11, 2);
    }

    /* renamed from: a */
    public void m16120a(String str) {
        this.f14640f = str;
    }

    /* renamed from: a */
    public void m16119a(int i11) {
        this.f14641g = i11;
    }

    /* renamed from: a */
    public boolean m16121a(int i11, List<Integer> list) {
        int[] iArr;
        int i12 = 0;
        if (list == null || list.size() <= 0) {
            iArr = null;
        } else {
            iArr = new int[list.size()];
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                iArr[i12] = C5152a.m16216a(it.next().intValue());
                i12++;
            }
        }
        return nativeSetGradientColors(this.nativeInstance, i11, iArr, i12);
    }
}
