package p222h0;

import android.graphics.Color;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p190e0.C5781d;
import p232i0.C6005i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: h0.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5964o implements InterfaceC5963n0<C5781d> {

    /* renamed from: a */
    public int f18628a;

    /* renamed from: e */
    public static float[] m20064e(float[] fArr, float[] fArr2) {
        if (fArr.length == 0) {
            return fArr2;
        }
        if (fArr2.length == 0) {
            return fArr;
        }
        int length = fArr.length + fArr2.length;
        float[] fArr3 = new float[length];
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12++) {
            float f10 = i10 < fArr.length ? fArr[i10] : Float.NaN;
            float f11 = i11 < fArr2.length ? fArr2[i11] : Float.NaN;
            if (Float.isNaN(f11) || f10 < f11) {
                fArr3[i12] = f10;
                i10++;
            } else if (Float.isNaN(f10) || f11 < f10) {
                fArr3[i12] = f11;
                i11++;
            } else {
                fArr3[i12] = f10;
                i10++;
                i11++;
                i9++;
            }
        }
        return i9 == 0 ? fArr3 : Arrays.copyOf(fArr3, length - i9);
    }

    /* renamed from: c */
    public final int m20066c(float f10, float f11, float[] fArr, int[] iArr) {
        if (iArr.length < 2 || f10 == fArr[0]) {
            return iArr[0];
        }
        for (int i9 = 1; i9 < fArr.length; i9++) {
            float f12 = fArr[i9];
            if (f12 >= f10 || i9 == fArr.length - 1) {
                int i10 = i9 - 1;
                float f13 = fArr[i10];
                float f14 = (f10 - f13) / (f12 - f13);
                int i11 = iArr[i9];
                int i12 = iArr[i10];
                return Color.argb((int) (f11 * 255.0f), C6005i.m20237l(Color.red(i12), Color.red(i11), f14), C6005i.m20237l(Color.green(i12), Color.green(i11), f14), C6005i.m20237l(Color.blue(i12), Color.blue(i11), f14));
            }
        }
        throw new IllegalArgumentException("Unreachable code.");
    }

    /* renamed from: d */
    public final int m20067d(float f10, int i9, float[] fArr, float[] fArr2) {
        float fM20236k;
        if (fArr2.length < 2 || f10 <= fArr[0]) {
            return Color.argb((int) (fArr2[0] * 255.0f), Color.red(i9), Color.green(i9), Color.blue(i9));
        }
        for (int i10 = 1; i10 < fArr.length; i10++) {
            float f11 = fArr[i10];
            if (f11 >= f10 || i10 == fArr.length - 1) {
                if (f11 <= f10) {
                    fM20236k = fArr2[i10];
                } else {
                    int i11 = i10 - 1;
                    float f12 = fArr[i11];
                    fM20236k = C6005i.m20236k(fArr2[i11], fArr2[i10], (f10 - f12) / (f11 - f12));
                }
                return Color.argb((int) (fM20236k * 255.0f), Color.red(i9), Color.green(i9), Color.blue(i9));
            }
        }
        throw new IllegalArgumentException("Unreachable code.");
    }

    /* renamed from: b */
    public final C5781d m20065b(C5781d c5781d, List<Float> list) {
        int i9 = this.f18628a * 4;
        if (list.size() <= i9) {
            return c5781d;
        }
        float[] fArrM19362b = c5781d.m19362b();
        int[] iArrM19361a = c5781d.m19361a();
        int size = (list.size() - i9) / 2;
        float[] fArr = new float[size];
        float[] fArr2 = new float[size];
        int i10 = 0;
        while (i9 < list.size()) {
            if (i9 % 2 == 0) {
                fArr[i10] = list.get(i9).floatValue();
            } else {
                fArr2[i10] = list.get(i9).floatValue();
                i10++;
            }
            i9++;
        }
        float[] fArrM20064e = m20064e(c5781d.m19362b(), fArr);
        int length = fArrM20064e.length;
        int[] iArr = new int[length];
        for (int i11 = 0; i11 < length; i11++) {
            float f10 = fArrM20064e[i11];
            int iBinarySearch = Arrays.binarySearch(fArrM19362b, f10);
            int iBinarySearch2 = Arrays.binarySearch(fArr, f10);
            if (iBinarySearch < 0 || iBinarySearch2 > 0) {
                if (iBinarySearch2 < 0) {
                    iBinarySearch2 = -(iBinarySearch2 + 1);
                }
                iArr[i11] = m20066c(f10, fArr2[iBinarySearch2], fArrM19362b, iArrM19361a);
            } else {
                iArr[i11] = m20067d(f10, iArrM19361a[iBinarySearch], fArr, fArr2);
            }
        }
        return new C5781d(fArrM20064e, iArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00d3  */
    @Override // p222h0.InterfaceC5963n0
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C5781d mo20014a(JsonReader jsonReader, float f10) throws IOException {
        ArrayList arrayList = new ArrayList();
        boolean z9 = jsonReader.mo6248l0() == JsonReader.Token.BEGIN_ARRAY;
        if (z9) {
            jsonReader.mo6244g();
        }
        while (jsonReader.mo6252p()) {
            arrayList.add(Float.valueOf((float) jsonReader.mo6256v()));
        }
        if (arrayList.size() == 4 && arrayList.get(0).floatValue() == 1.0f) {
            arrayList.set(0, Float.valueOf(0.0f));
            arrayList.add(Float.valueOf(1.0f));
            arrayList.add(arrayList.get(1));
            arrayList.add(arrayList.get(2));
            arrayList.add(arrayList.get(3));
            this.f18628a = 2;
        }
        if (z9) {
            jsonReader.mo6246i();
        }
        if (this.f18628a == -1) {
            this.f18628a = arrayList.size() / 4;
        }
        int i9 = this.f18628a;
        float[] fArr = new float[i9];
        int[] iArr = new int[i9];
        int i10 = 0;
        int i11 = 0;
        for (int i12 = 0; i12 < this.f18628a * 4; i12++) {
            int i13 = i12 / 4;
            double dFloatValue = arrayList.get(i12).floatValue();
            int i14 = i12 % 4;
            if (i14 != 0) {
                if (i14 == 1) {
                    i10 = (int) (dFloatValue * 255.0d);
                } else if (i14 == 2) {
                    i11 = (int) (dFloatValue * 255.0d);
                } else if (i14 == 3) {
                    iArr[i13] = Color.argb(255, i10, i11, (int) (dFloatValue * 255.0d));
                }
            } else if (i13 > 0) {
                float f11 = (float) dFloatValue;
                if (fArr[i13 - 1] >= f11) {
                    fArr[i13] = f11 + 0.01f;
                } else {
                    fArr[i13] = (float) dFloatValue;
                }
            }
        }
        return m20065b(new C5781d(fArr, iArr), arrayList);
    }

    public C5964o(int i9) {
        this.f18628a = i9;
    }
}
