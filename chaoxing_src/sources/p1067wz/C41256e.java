package p1067wz;

import android.view.MotionEvent;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: wz.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C41256e {

    /* renamed from: f */
    public static final int f149897f = 4;

    /* renamed from: g */
    public static final int f149898g = 200;

    /* renamed from: a */
    public final float[] f149899a = new float[4];

    /* renamed from: b */
    public final float[] f149900b = new float[4];

    /* renamed from: c */
    public final long[] f149901c = new long[4];

    /* renamed from: d */
    public float f149902d;

    /* renamed from: e */
    public float f149903e;

    /* renamed from: b */
    public final void m166949b(float f11, float f12, long j11) {
        long[] jArr = this.f149901c;
        int i11 = -1;
        int i12 = 0;
        while (i12 < 4) {
            long j12 = jArr[i12];
            if (j12 == 0) {
                break;
            }
            if (j12 < j11 - 200) {
                i11 = i12;
            }
            i12++;
        }
        if (i12 == 4 && i11 < 0) {
            i11 = 0;
        }
        if (i11 == i12) {
            i11--;
        }
        float[] fArr = this.f149899a;
        float[] fArr2 = this.f149900b;
        if (i11 >= 0) {
            int i13 = i11 + 1;
            int i14 = 3 - i11;
            System.arraycopy(fArr, i13, fArr, 0, i14);
            System.arraycopy(fArr2, i13, fArr2, 0, i14);
            System.arraycopy(jArr, i13, jArr, 0, i14);
            i12 -= i13;
        }
        fArr[i12] = f11;
        fArr2[i12] = f12;
        jArr[i12] = j11;
        int i15 = i12 + 1;
        if (i15 < 4) {
            jArr[i15] = 0;
        }
    }

    /* renamed from: c */
    public void m166950c() {
        this.f149901c[0] = 0;
    }

    /* renamed from: e */
    public void m166952e(int i11, float f11) {
        float[] fArr;
        float[] fArr2 = this.f149899a;
        float[] fArr3 = this.f149900b;
        long[] jArr = this.f149901c;
        int i12 = 0;
        float f12 = fArr2[0];
        float f13 = fArr3[0];
        long j11 = jArr[0];
        while (i12 < 4 && jArr[i12] != 0) {
            i12++;
        }
        int i13 = 1;
        float f14 = 0.0f;
        float f15 = 0.0f;
        while (i13 < i12) {
            int i14 = (int) (jArr[i13] - j11);
            if (i14 == 0) {
                fArr = fArr2;
            } else {
                float f16 = i14;
                float f17 = (fArr2[i13] - f12) / f16;
                fArr = fArr2;
                float f18 = i11;
                float f19 = f17 * f18;
                f14 = f14 == 0.0f ? f19 : (f14 + f19) * 0.5f;
                float f21 = ((fArr3[i13] - f13) / f16) * f18;
                f15 = f15 == 0.0f ? f21 : (f15 + f21) * 0.5f;
            }
            i13++;
            fArr2 = fArr;
        }
        this.f149903e = f14 < 0.0f ? Math.max(f14, -f11) : Math.min(f14, f11);
        this.f149902d = f15 < 0.0f ? Math.max(f15, -f11) : Math.min(f15, f11);
    }

    /* renamed from: f */
    public float m166953f() {
        return this.f149903e;
    }

    /* renamed from: g */
    public float m166954g() {
        return this.f149902d;
    }

    /* renamed from: a */
    public void m166948a(@NonNull MotionEvent motionEvent) {
        long eventTime = motionEvent.getEventTime();
        int historySize = motionEvent.getHistorySize();
        for (int i11 = 0; i11 < historySize; i11++) {
            m166949b(motionEvent.getHistoricalX(i11), motionEvent.getHistoricalY(i11), motionEvent.getHistoricalEventTime(i11));
        }
        m166949b(motionEvent.getX(), motionEvent.getY(), eventTime);
    }

    /* renamed from: d */
    public void m166951d(int i11) {
        m166952e(i11, Float.MAX_VALUE);
    }
}
