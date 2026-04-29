package com.google.zxing.multi.qrcode.detector;

import com.google.zxing.C26985l;
import com.google.zxing.DecodeHintType;
import com.google.zxing.InterfaceC26986m;
import com.google.zxing.NotFoundException;
import com.google.zxing.qrcode.detector.C27066d;
import com.google.zxing.qrcode.detector.C27067e;
import com.google.zxing.qrcode.detector.FinderPatternFinder;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Map;
import p637hx.C33702b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class MultiFinderPatternFinder extends FinderPatternFinder {

    /* renamed from: j */
    public static final C27067e[] f101630j = new C27067e[0];

    /* renamed from: k */
    public static final C27066d[] f101631k = new C27066d[0];

    /* renamed from: l */
    public static final C27066d[][] f101632l = new C27066d[0][];

    /* renamed from: m */
    public static final float f101633m = 180.0f;

    /* renamed from: n */
    public static final float f101634n = 9.0f;

    /* renamed from: o */
    public static final float f101635o = 0.05f;

    /* renamed from: p */
    public static final float f101636p = 0.5f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class ModuleSizeComparator implements Comparator<C27066d>, Serializable {
        private ModuleSizeComparator() {
        }

        @Override // java.util.Comparator
        public int compare(C27066d c27066d, C27066d c27066d2) {
            double dM108950i = c27066d2.m108950i() - c27066d.m108950i();
            if (dM108950i < 0.0d) {
                return -1;
            }
            return dM108950i > 0.0d ? 1 : 0;
        }
    }

    /* renamed from: u */
    public C27067e[] m108626u(Map<DecodeHintType, ?> map) throws NotFoundException {
        boolean z11 = map != null && map.containsKey(DecodeHintType.TRY_HARDER);
        C33702b c33702bM108920m = m108920m();
        int iM136470k = c33702bM108920m.m136470k();
        int iM136474o = c33702bM108920m.m136474o();
        int i11 = (iM136470k * 3) / 388;
        if (i11 < 3 || z11) {
            i11 = 3;
        }
        int[] iArr = new int[5];
        for (int i12 = i11 - 1; i12 < iM136470k; i12 += i11) {
            FinderPatternFinder.m108908f(iArr);
            int i13 = 0;
            for (int i14 = 0; i14 < iM136474o; i14++) {
                if (c33702bM108920m.m136467f(i14, i12)) {
                    if ((i13 & 1) == 1) {
                        i13++;
                    }
                    iArr[i13] = iArr[i13] + 1;
                } else if ((i13 & 1) != 0) {
                    iArr[i13] = iArr[i13] + 1;
                } else if (i13 != 4) {
                    i13++;
                    iArr[i13] = iArr[i13] + 1;
                } else if (FinderPatternFinder.m108910j(iArr) && m108922o(iArr, i12, i14)) {
                    FinderPatternFinder.m108908f(iArr);
                    i13 = 0;
                } else {
                    FinderPatternFinder.m108909g(iArr);
                    i13 = 3;
                }
            }
            if (FinderPatternFinder.m108910j(iArr)) {
                m108922o(iArr, i12, iM136474o);
            }
        }
        C27066d[][] c27066dArrM108627v = m108627v();
        ArrayList arrayList = new ArrayList();
        for (C27066d[] c27066dArr : c27066dArrM108627v) {
            C26985l.m108619e(c27066dArr);
            arrayList.add(new C27067e(c27066dArr));
        }
        return arrayList.isEmpty() ? f101630j : (C27067e[]) arrayList.toArray(f101630j);
    }

    /* renamed from: v */
    public final C27066d[][] m108627v() throws NotFoundException {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3 = new ArrayList();
        for (C27066d c27066d : m108921n()) {
            if (c27066d.m108949h() >= 2) {
                arrayList3.add(c27066d);
            }
        }
        int size = arrayList3.size();
        int i11 = 3;
        if (size < 3) {
            throw NotFoundException.getNotFoundInstance();
        }
        char c11 = 1;
        if (size == 3) {
            return new C27066d[][]{(C27066d[]) arrayList3.toArray(f101631k)};
        }
        Collections.sort(arrayList3, new ModuleSizeComparator());
        ArrayList arrayList4 = new ArrayList();
        int i12 = 0;
        while (i12 < size - 2) {
            C27066d c27066d2 = (C27066d) arrayList3.get(i12);
            if (c27066d2 != null) {
                int i13 = i12 + 1;
                while (i13 < size - 1) {
                    C27066d c27066d3 = (C27066d) arrayList3.get(i13);
                    if (c27066d3 != null) {
                        float fM108950i = (c27066d2.m108950i() - c27066d3.m108950i()) / Math.min(c27066d2.m108950i(), c27066d3.m108950i());
                        float f11 = 0.05f;
                        float f12 = 0.5f;
                        if (Math.abs(c27066d2.m108950i() - c27066d3.m108950i()) > 0.5f && fM108950i >= 0.05f) {
                            break;
                        }
                        int i14 = i13 + 1;
                        while (i14 < size) {
                            C27066d c27066d4 = (C27066d) arrayList3.get(i14);
                            if (c27066d4 != null) {
                                float fM108950i2 = (c27066d3.m108950i() - c27066d4.m108950i()) / Math.min(c27066d3.m108950i(), c27066d4.m108950i());
                                if (Math.abs(c27066d3.m108950i() - c27066d4.m108950i()) > f12 && fM108950i2 >= f11) {
                                    arrayList2 = arrayList4;
                                    break;
                                }
                                C27066d[] c27066dArr = new C27066d[i11];
                                c27066dArr[0] = c27066d2;
                                c27066dArr[c11] = c27066d3;
                                c27066dArr[2] = c27066d4;
                                C26985l.m108619e(c27066dArr);
                                C27067e c27067e = new C27067e(c27066dArr);
                                float fM108618b = C26985l.m108618b(c27067e.m108952b(), c27067e.m108951a());
                                float fM108618b2 = C26985l.m108618b(c27067e.m108953c(), c27067e.m108951a());
                                float fM108618b3 = C26985l.m108618b(c27067e.m108952b(), c27067e.m108953c());
                                float fM108950i3 = (fM108618b + fM108618b3) / (c27066d2.m108950i() * 2.0f);
                                if (fM108950i3 > 180.0f || fM108950i3 < 9.0f || Math.abs((fM108618b - fM108618b3) / Math.min(fM108618b, fM108618b3)) >= 0.1f) {
                                    arrayList = arrayList4;
                                } else {
                                    double d11 = fM108618b;
                                    ArrayList arrayList5 = arrayList4;
                                    double d12 = fM108618b3;
                                    float fSqrt = (float) Math.sqrt((d11 * d11) + (d12 * d12));
                                    if (Math.abs((fM108618b2 - fSqrt) / Math.min(fM108618b2, fSqrt)) >= 0.1f) {
                                        arrayList = arrayList5;
                                    } else {
                                        arrayList = arrayList5;
                                        arrayList.add(c27066dArr);
                                    }
                                }
                            } else {
                                arrayList = arrayList4;
                            }
                            i14++;
                            arrayList4 = arrayList;
                            i11 = 3;
                            c11 = 1;
                            f11 = 0.05f;
                            f12 = 0.5f;
                        }
                        arrayList2 = arrayList4;
                    } else {
                        arrayList2 = arrayList4;
                    }
                    i13++;
                    arrayList4 = arrayList2;
                    i11 = 3;
                    c11 = 1;
                }
            }
            i12++;
            arrayList4 = arrayList4;
            i11 = 3;
            c11 = 1;
        }
        ArrayList arrayList6 = arrayList4;
        if (arrayList6.isEmpty()) {
            throw NotFoundException.getNotFoundInstance();
        }
        return (C27066d[][]) arrayList6.toArray(f101632l);
    }

    public MultiFinderPatternFinder(C33702b c33702b, InterfaceC26986m interfaceC26986m) {
        super(c33702b, interfaceC26986m);
    }
}
