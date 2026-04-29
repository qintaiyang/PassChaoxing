package com.huawei.hms.scankit.p319p;

import java.util.Map;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.e2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27616e2 {

    /* renamed from: g */
    private static final int[] f104098g = {210, 236, 264, IjkMediaMeta.FF_PROFILE_H264_HIGH_444_PREDICTIVE, 270, 280};

    /* renamed from: h */
    private static final int[] f104099h = {21, 25, 29, 33, 37, 41};

    /* renamed from: a */
    private final C27751s f104100a;

    /* renamed from: b */
    private InterfaceC27785v6 f104101b;

    /* renamed from: c */
    private C27637g3 f104102c;

    /* renamed from: d */
    private C27637g3 f104103d;

    /* renamed from: e */
    private C27637g3 f104104e;

    /* renamed from: f */
    private C27637g3 f104105f;

    /* renamed from: a */
    public final C27637g3[] m111289a(Map<EnumC27685l1, ?> map) throws C27573a {
        InterfaceC27785v6 interfaceC27785v6 = map == null ? null : (InterfaceC27785v6) map.get(EnumC27685l1.f104406j);
        this.f104101b = interfaceC27785v6;
        return new C27647h3(this.f104100a, interfaceC27785v6).m111399a(map);
    }

    public C27616e2(C27751s c27751s) {
        this.f104100a = c27751s;
    }

    /* renamed from: b */
    private float m111285b(int i11, int i12, C27751s c27751s) throws C27573a {
        int iM111981c = c27751s.m111981c();
        int[] iArr = new int[5];
        for (int i13 = 0; i13 < 5; i13++) {
            iArr[i13] = 0;
        }
        int i14 = i11;
        while (i14 >= 0 && c27751s.m111980b(i12, i14)) {
            iArr[2] = iArr[2] + 1;
            i14--;
        }
        if (i14 >= 0) {
            while (i14 >= 0 && !c27751s.m111980b(i12, i14)) {
                iArr[1] = iArr[1] + 1;
                i14--;
            }
            if (i14 >= 0) {
                while (i14 >= 0 && c27751s.m111980b(i12, i14)) {
                    iArr[0] = iArr[0] + 1;
                    i14--;
                }
                int i15 = i11 + 1;
                while (i15 < iM111981c && c27751s.m111980b(i12, i15)) {
                    iArr[2] = iArr[2] + 1;
                    i15++;
                }
                if (i15 != iM111981c) {
                    while (i15 < iM111981c && !c27751s.m111980b(i12, i15)) {
                        iArr[3] = iArr[3] + 1;
                        i15++;
                    }
                    if (i15 != iM111981c) {
                        while (i15 < iM111981c && c27751s.m111980b(i12, i15)) {
                            iArr[4] = iArr[4] + 1;
                            i15++;
                        }
                        return ((((iArr[0] + iArr[1]) + iArr[2]) + iArr[3]) + iArr[4]) / 6.0f;
                    }
                    throw C27573a.m110993a();
                }
                throw C27573a.m110993a();
            }
            throw C27573a.m110993a();
        }
        throw C27573a.m110993a();
    }

    /* renamed from: a */
    public final int m111287a(C27637g3[] c27637g3Arr, C27637g3 c27637g3) throws C27573a {
        this.f104102c = c27637g3Arr[0];
        this.f104103d = c27637g3Arr[1];
        C27637g3 c27637g32 = c27637g3Arr[2];
        this.f104104e = c27637g32;
        if (c27637g3 == null) {
            this.f104105f = new C27637g3((c27637g32.m112153b() - this.f104103d.m112153b()) + this.f104102c.m112153b(), (this.f104104e.m112154c() - this.f104103d.m112154c()) + this.f104102c.m112154c(), 6.0f);
        } else {
            this.f104105f = c27637g3;
        }
        float fM111286a = m111286a(this.f104103d, this.f104104e, this.f104102c, this.f104100a);
        if (fM111286a >= 1.0f) {
            int iM111282a = m111282a(this.f104103d, this.f104104e, this.f104102c, fM111286a);
            if (iM111282a < 0 || iM111282a > 7) {
                throw C27573a.m110993a();
            }
            return iM111282a;
        }
        throw C27573a.m110993a();
    }

    /* renamed from: a */
    public final C27666j2 m111288a(int i11) throws C27573a {
        C27751s c27751sM111306a;
        int i12 = i11 - 1;
        double d11 = f104098g[i12];
        float fCos = (float) ((Math.cos(0.7853981633974483d) * d11) + 300.0d);
        float fCos2 = (float) (300.0d - (d11 * Math.cos(0.7853981633974483d)));
        C27751s c27751sM111284a = m111284a(this.f104100a, m111283a(this.f104103d, this.f104104e, this.f104102c, this.f104105f, new C27776u6(fCos2, fCos2), new C27776u6(fCos, fCos2), new C27776u6(fCos2, fCos), new C27776u6(fCos, fCos)), 600);
        int i13 = f104099h[i12];
        C27751s c27751s = new C27751s(i13, i13);
        switch (i11) {
            case 1:
                c27751sM111306a = C27622e8.m111306a(c27751s, c27751sM111284a, i13, 300.0d);
                break;
            case 2:
                c27751sM111306a = C27652h8.m111419a(c27751s, c27751sM111284a, i13, 300.0d);
                break;
            case 3:
                c27751sM111306a = C27642g8.m111376a(c27751s, c27751sM111284a, i13, 300.0d);
                break;
            case 4:
                c27751sM111306a = C27612d8.m111254a(c27751s, c27751sM111284a, i13, 300.0d);
                break;
            case 5:
                c27751sM111306a = C27602c8.m111191a(c27751s, c27751sM111284a, i13, 300.0d);
                break;
            case 6:
                c27751sM111306a = C27632f8.m111339a(c27751s, c27751sM111284a, i13, 300.0d);
                break;
            default:
                throw C27573a.m110993a();
        }
        return new C27666j2(c27751sM111306a, new C27776u6[]{this.f104102c, this.f104103d, this.f104104e, this.f104105f});
    }

    /* renamed from: a */
    private static C27610d6 m111283a(C27776u6 c27776u6, C27776u6 c27776u62, C27776u6 c27776u63, C27776u6 c27776u64, C27776u6 c27776u65, C27776u6 c27776u66, C27776u6 c27776u67, C27776u6 c27776u68) throws C27573a {
        return C27610d6.m111235a(c27776u65.m112153b(), c27776u65.m112154c(), c27776u66.m112153b(), c27776u66.m112154c(), c27776u68.m112153b(), c27776u68.m112154c(), c27776u67.m112153b(), c27776u67.m112154c(), c27776u6.m112153b(), c27776u6.m112154c(), c27776u62.m112153b(), c27776u62.m112154c(), c27776u64.m112153b(), c27776u64.m112154c(), c27776u63.m112153b(), c27776u63.m112154c());
    }

    /* renamed from: a */
    private static C27751s m111284a(C27751s c27751s, C27610d6 c27610d6, int i11) throws C27573a {
        return AbstractC27755s3.m112004a().mo112006a(c27751s, i11, i11, c27610d6, false);
    }

    /* renamed from: a */
    private static int m111282a(C27776u6 c27776u6, C27776u6 c27776u62, C27776u6 c27776u63, float f11) throws C27573a {
        float fM112149a = ((C27776u6.m112149a(c27776u6, c27776u62) / f11) + (C27776u6.m112149a(c27776u6, c27776u63) / f11)) / 2.0f;
        if (fM112149a >= 28.1f && fM112149a <= 31.1f) {
            return 1;
        }
        if (fM112149a >= 31.7f && fM112149a <= 34.7f) {
            return 2;
        }
        if (fM112149a >= 35.9f && fM112149a <= 38.9f) {
            return 3;
        }
        if (fM112149a >= 41.7f && fM112149a <= 44.7f) {
            return 4;
        }
        if (fM112149a >= 46.3f && fM112149a <= 49.3f) {
            return 5;
        }
        if (fM112149a < 54.4f || fM112149a > 57.4f) {
            return Math.round((fM112149a - 25.0f) / 4.0f);
        }
        return 6;
    }

    /* renamed from: a */
    public final float m111286a(C27776u6 c27776u6, C27776u6 c27776u62, C27776u6 c27776u63, C27751s c27751s) throws C27573a {
        return (((((m111281a((int) c27776u6.m112153b(), (int) c27776u6.m112154c(), c27751s) + m111281a((int) c27776u62.m112153b(), (int) c27776u62.m112154c(), c27751s)) + m111281a((int) c27776u63.m112153b(), (int) c27776u63.m112154c(), c27751s)) + m111285b((int) c27776u6.m112154c(), (int) c27776u6.m112153b(), c27751s)) + m111285b((int) c27776u62.m112154c(), (int) c27776u62.m112153b(), c27751s)) + m111285b((int) c27776u63.m112154c(), (int) c27776u63.m112153b(), c27751s)) / 6.0f;
    }

    /* renamed from: a */
    private float m111281a(int i11, int i12, C27751s c27751s) throws C27573a {
        int iM111984e = c27751s.m111984e();
        int[] iArr = new int[5];
        for (int i13 = 0; i13 < 5; i13++) {
            iArr[i13] = 0;
        }
        int i14 = i11;
        while (i14 >= 0 && c27751s.m111980b(i14, i12)) {
            iArr[2] = iArr[2] + 1;
            i14--;
        }
        if (i14 >= 0) {
            while (i14 >= 0 && !c27751s.m111980b(i14, i12)) {
                iArr[1] = iArr[1] + 1;
                i14--;
            }
            if (i14 >= 0) {
                while (i14 >= 0 && c27751s.m111980b(i14, i12)) {
                    iArr[0] = iArr[0] + 1;
                    i14--;
                }
                int i15 = i11 + 1;
                while (i15 < iM111984e && c27751s.m111980b(i15, i12)) {
                    iArr[2] = iArr[2] + 1;
                    i15++;
                }
                if (i15 != iM111984e) {
                    while (i15 < iM111984e && !c27751s.m111980b(i15, i12)) {
                        iArr[3] = iArr[3] + 1;
                        i15++;
                    }
                    if (i15 != iM111984e) {
                        while (i15 < iM111984e && c27751s.m111980b(i15, i12)) {
                            iArr[4] = iArr[4] + 1;
                            i15++;
                        }
                        return ((((iArr[0] + iArr[1]) + iArr[2]) + iArr[3]) + iArr[4]) / 6.0f;
                    }
                    throw C27573a.m110993a();
                }
                throw C27573a.m110993a();
            }
            throw C27573a.m110993a();
        }
        throw C27573a.m110993a();
    }
}
