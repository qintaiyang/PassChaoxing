package p866px;

import com.google.zxing.NotFoundException;
import com.google.zxing.oned.AbstractC27009q;
import p665ix.C34986a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: px.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class AbstractC39147a extends AbstractC27009q {

    /* renamed from: g */
    public static final float f142340g = 0.2f;

    /* renamed from: h */
    public static final float f142341h = 0.45f;

    /* renamed from: i */
    public static final float f142342i = 0.7916667f;

    /* renamed from: j */
    public static final float f142343j = 0.89285713f;

    /* renamed from: b */
    public final int[] f142345b;

    /* renamed from: e */
    public final int[] f142348e;

    /* renamed from: f */
    public final int[] f142349f;

    /* renamed from: a */
    public final int[] f142344a = new int[4];

    /* renamed from: c */
    public final float[] f142346c = new float[4];

    /* renamed from: d */
    public final float[] f142347d = new float[4];

    /* renamed from: i */
    public static void m159429i(int[] iArr, float[] fArr) {
        int i11 = 0;
        float f11 = fArr[0];
        for (int i12 = 1; i12 < iArr.length; i12++) {
            float f12 = fArr[i12];
            if (f12 < f11) {
                i11 = i12;
                f11 = f12;
            }
        }
        iArr[i11] = iArr[i11] - 1;
    }

    /* renamed from: p */
    public static void m159430p(int[] iArr, float[] fArr) {
        int i11 = 0;
        float f11 = fArr[0];
        for (int i12 = 1; i12 < iArr.length; i12++) {
            float f12 = fArr[i12];
            if (f12 > f11) {
                i11 = i12;
                f11 = f12;
            }
        }
        iArr[i11] = iArr[i11] + 1;
    }

    /* renamed from: q */
    public static boolean m159431q(int[] iArr) {
        float f11 = (iArr[0] + iArr[1]) / ((iArr[2] + r1) + iArr[3]);
        if (f11 >= 0.7916667f && f11 <= 0.89285713f) {
            int i11 = Integer.MAX_VALUE;
            int i12 = Integer.MIN_VALUE;
            for (int i13 : iArr) {
                if (i13 > i12) {
                    i12 = i13;
                }
                if (i13 < i11) {
                    i11 = i13;
                }
            }
            if (i12 < i11 * 10) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: r */
    public static int m159432r(int[] iArr, int[][] iArr2) throws NotFoundException {
        for (int i11 = 0; i11 < iArr2.length; i11++) {
            if (AbstractC27009q.m108681e(iArr, iArr2[i11], 0.45f) < 0.2f) {
                return i11;
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* renamed from: j */
    public final int[] m159433j() {
        return this.f142345b;
    }

    /* renamed from: k */
    public final int[] m159434k() {
        return this.f142344a;
    }

    /* renamed from: l */
    public final int[] m159435l() {
        return this.f142349f;
    }

    /* renamed from: m */
    public final float[] m159436m() {
        return this.f142347d;
    }

    /* renamed from: n */
    public final int[] m159437n() {
        return this.f142348e;
    }

    /* renamed from: o */
    public final float[] m159438o() {
        return this.f142346c;
    }

    public AbstractC39147a() {
        int[] iArr = new int[8];
        this.f142345b = iArr;
        this.f142348e = new int[iArr.length / 2];
        this.f142349f = new int[iArr.length / 2];
    }

    @Deprecated
    /* renamed from: h */
    public static int m159428h(int[] iArr) {
        return C34986a.m138945d(iArr);
    }
}
