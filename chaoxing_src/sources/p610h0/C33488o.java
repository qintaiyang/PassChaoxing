package p610h0;

import android.graphics.Color;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p531e0.C32673d;
import p641i0.C33738i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: h0.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C33488o implements InterfaceC33487n0<C32673d> {

    /* renamed from: a */
    public int f128222a;

    /* renamed from: e */
    public static float[] m135617e(float[] fArr, float[] fArr2) {
        if (fArr.length == 0) {
            return fArr2;
        }
        if (fArr2.length == 0) {
            return fArr;
        }
        int length = fArr.length + fArr2.length;
        float[] fArr3 = new float[length];
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        for (int i14 = 0; i14 < length; i14++) {
            float f11 = i12 < fArr.length ? fArr[i12] : Float.NaN;
            float f12 = i13 < fArr2.length ? fArr2[i13] : Float.NaN;
            if (Float.isNaN(f12) || f11 < f12) {
                fArr3[i14] = f11;
                i12++;
            } else if (Float.isNaN(f11) || f12 < f11) {
                fArr3[i14] = f12;
                i13++;
            } else {
                fArr3[i14] = f11;
                i12++;
                i13++;
                i11++;
            }
        }
        return i11 == 0 ? fArr3 : Arrays.copyOf(fArr3, length - i11);
    }

    /* renamed from: c */
    public final int m135619c(float f11, float f12, float[] fArr, int[] iArr) {
        if (iArr.length < 2 || f11 == fArr[0]) {
            return iArr[0];
        }
        for (int i11 = 1; i11 < fArr.length; i11++) {
            float f13 = fArr[i11];
            if (f13 >= f11 || i11 == fArr.length - 1) {
                int i12 = i11 - 1;
                float f14 = fArr[i12];
                float f15 = (f11 - f14) / (f13 - f14);
                int i13 = iArr[i11];
                int i14 = iArr[i12];
                return Color.argb((int) (f12 * 255.0f), C33738i.m136666l(Color.red(i14), Color.red(i13), f15), C33738i.m136666l(Color.green(i14), Color.green(i13), f15), C33738i.m136666l(Color.blue(i14), Color.blue(i13), f15));
            }
        }
        throw new IllegalArgumentException("Unreachable code.");
    }

    /* renamed from: d */
    public final int m135620d(float f11, int i11, float[] fArr, float[] fArr2) {
        float fM136665k;
        if (fArr2.length < 2 || f11 <= fArr[0]) {
            return Color.argb((int) (fArr2[0] * 255.0f), Color.red(i11), Color.green(i11), Color.blue(i11));
        }
        for (int i12 = 1; i12 < fArr.length; i12++) {
            float f12 = fArr[i12];
            if (f12 >= f11 || i12 == fArr.length - 1) {
                if (f12 <= f11) {
                    fM136665k = fArr2[i12];
                } else {
                    int i13 = i12 - 1;
                    float f13 = fArr[i13];
                    fM136665k = C33738i.m136665k(fArr2[i13], fArr2[i12], (f11 - f13) / (f12 - f13));
                }
                return Color.argb((int) (fM136665k * 255.0f), Color.red(i11), Color.green(i11), Color.blue(i11));
            }
        }
        throw new IllegalArgumentException("Unreachable code.");
    }

    /* renamed from: b */
    public final C32673d m135618b(C32673d c32673d, List<Float> list) {
        int i11 = this.f128222a * 4;
        if (list.size() <= i11) {
            return c32673d;
        }
        float[] fArrM132844b = c32673d.m132844b();
        int[] iArrM132843a = c32673d.m132843a();
        int size = (list.size() - i11) / 2;
        float[] fArr = new float[size];
        float[] fArr2 = new float[size];
        int i12 = 0;
        while (i11 < list.size()) {
            if (i11 % 2 == 0) {
                fArr[i12] = list.get(i11).floatValue();
            } else {
                fArr2[i12] = list.get(i11).floatValue();
                i12++;
            }
            i11++;
        }
        float[] fArrM135617e = m135617e(c32673d.m132844b(), fArr);
        int length = fArrM135617e.length;
        int[] iArr = new int[length];
        for (int i13 = 0; i13 < length; i13++) {
            float f11 = fArrM135617e[i13];
            int iBinarySearch = Arrays.binarySearch(fArrM132844b, f11);
            int iBinarySearch2 = Arrays.binarySearch(fArr, f11);
            if (iBinarySearch < 0 || iBinarySearch2 > 0) {
                if (iBinarySearch2 < 0) {
                    iBinarySearch2 = -(iBinarySearch2 + 1);
                }
                iArr[i13] = m135619c(f11, fArr2[iBinarySearch2], fArrM132844b, iArrM132843a);
            } else {
                iArr[i13] = m135620d(f11, iArrM132843a[iBinarySearch], fArr, fArr2);
            }
        }
        return new C32673d(fArrM135617e, iArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00d3  */
    @Override // p610h0.InterfaceC33487n0
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C32673d mo135567a(JsonReader jsonReader, float f11) throws IOException {
        ArrayList arrayList = new ArrayList();
        boolean z11 = jsonReader.mo9536l0() == JsonReader.Token.BEGIN_ARRAY;
        if (z11) {
            jsonReader.mo9532g();
        }
        while (jsonReader.mo9540p()) {
            arrayList.add(Float.valueOf((float) jsonReader.mo9544v()));
        }
        if (arrayList.size() == 4 && arrayList.get(0).floatValue() == 1.0f) {
            arrayList.set(0, Float.valueOf(0.0f));
            arrayList.add(Float.valueOf(1.0f));
            arrayList.add(arrayList.get(1));
            arrayList.add(arrayList.get(2));
            arrayList.add(arrayList.get(3));
            this.f128222a = 2;
        }
        if (z11) {
            jsonReader.mo9534i();
        }
        if (this.f128222a == -1) {
            this.f128222a = arrayList.size() / 4;
        }
        int i11 = this.f128222a;
        float[] fArr = new float[i11];
        int[] iArr = new int[i11];
        int i12 = 0;
        int i13 = 0;
        for (int i14 = 0; i14 < this.f128222a * 4; i14++) {
            int i15 = i14 / 4;
            double dFloatValue = arrayList.get(i14).floatValue();
            int i16 = i14 % 4;
            if (i16 != 0) {
                if (i16 == 1) {
                    i12 = (int) (dFloatValue * 255.0d);
                } else if (i16 == 2) {
                    i13 = (int) (dFloatValue * 255.0d);
                } else if (i16 == 3) {
                    iArr[i15] = Color.argb(255, i12, i13, (int) (dFloatValue * 255.0d));
                }
            } else if (i15 > 0) {
                float f12 = (float) dFloatValue;
                if (fArr[i15 - 1] >= f12) {
                    fArr[i15] = f12 + 0.01f;
                } else {
                    fArr[i15] = (float) dFloatValue;
                }
            }
        }
        return m135618b(new C32673d(fArr, iArr), arrayList);
    }

    public C33488o(int i11) {
        this.f128222a = i11;
    }
}
