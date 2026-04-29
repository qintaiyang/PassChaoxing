package x10;

import android.graphics.Matrix;
import android.graphics.Path;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: x10.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C41277a {

    /* renamed from: a */
    public static final String f149973a = "PathParser";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: x10.a$b */
    public static class b {

        /* renamed from: a */
        public int f149974a;

        /* renamed from: b */
        public boolean f149975b;

        public b() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: x10.a$c */
    public static class c {

        /* renamed from: a */
        public char f149976a;

        /* renamed from: b */
        public float[] f149977b;

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* renamed from: a */
        public static void m167054a(Path path, float[] fArr, char c11, char c12, float[] fArr2) {
            int i11;
            int i12;
            float f11;
            float f12;
            float f13;
            float f14;
            float f15;
            float f16;
            float f17;
            float f18;
            float f19;
            float f21;
            float f22;
            float f23;
            float f24;
            Path path2 = path;
            float f25 = fArr[0];
            float f26 = fArr[1];
            float f27 = fArr[2];
            float f28 = fArr[3];
            float f29 = fArr[4];
            float f31 = fArr[5];
            switch (c12) {
                case 'A':
                case 'a':
                    i11 = 7;
                    break;
                case 'C':
                case 'c':
                    i11 = 6;
                    break;
                case 'H':
                case 'V':
                case 'h':
                case 'v':
                    i11 = 1;
                    break;
                case 'L':
                case 'M':
                case 'T':
                case 'l':
                case 'm':
                case 't':
                default:
                    i11 = 2;
                    break;
                case 'Q':
                case 'S':
                case 'q':
                case 's':
                    i11 = 4;
                    break;
                case 'Z':
                case 'z':
                    path2.close();
                    path2.moveTo(f29, f31);
                    f25 = f29;
                    f27 = f25;
                    f26 = f31;
                    f28 = f26;
                    i11 = 2;
                    break;
            }
            float f32 = f25;
            float f33 = f26;
            float f34 = f29;
            float f35 = f31;
            int i13 = 0;
            char c13 = c11;
            while (i13 < fArr2.length) {
                if (c12 == 'A') {
                    i12 = i13;
                    int i14 = i12 + 5;
                    int i15 = i12 + 6;
                    m167056c(path, f32, f33, fArr2[i14], fArr2[i15], fArr2[i12], fArr2[i12 + 1], fArr2[i12 + 2], fArr2[i12 + 3] != 0.0f, fArr2[i12 + 4] != 0.0f);
                    f27 = fArr2[i14];
                    f32 = f27;
                    f28 = fArr2[i15];
                    f33 = f28;
                } else if (c12 == 'C') {
                    i12 = i13;
                    int i16 = i12 + 2;
                    int i17 = i12 + 3;
                    int i18 = i12 + 4;
                    int i19 = i12 + 5;
                    path2.cubicTo(fArr2[i12], fArr2[i12 + 1], fArr2[i16], fArr2[i17], fArr2[i18], fArr2[i19]);
                    float f36 = fArr2[i18];
                    float f37 = fArr2[i19];
                    float f38 = fArr2[i16];
                    float f39 = fArr2[i17];
                    f32 = f36;
                    f33 = f37;
                    f28 = f39;
                    f27 = f38;
                } else if (c12 != 'H') {
                    if (c12 != 'Q') {
                        if (c12 == 'V') {
                            i12 = i13;
                            path2.lineTo(f32, fArr2[i12]);
                            f13 = fArr2[i12];
                        } else if (c12 != 'a') {
                            if (c12 == 'c') {
                                int i21 = i13 + 2;
                                int i22 = i13 + 3;
                                int i23 = i13 + 4;
                                int i24 = i13 + 5;
                                path2.rCubicTo(fArr2[i13], fArr2[i13 + 1], fArr2[i21], fArr2[i22], fArr2[i23], fArr2[i24]);
                                float f41 = fArr2[i21] + f32;
                                float f42 = fArr2[i22] + f33;
                                f32 += fArr2[i23];
                                f33 += fArr2[i24];
                                f27 = f41;
                                f28 = f42;
                            } else if (c12 != 'h') {
                                if (c12 != 'q') {
                                    if (c12 != 'v') {
                                        if (c12 != 'L') {
                                            if (c12 == 'M') {
                                                f18 = fArr2[i13];
                                                f19 = fArr2[i13 + 1];
                                                if (i13 > 0) {
                                                    path2.lineTo(f18, f19);
                                                } else {
                                                    path2.moveTo(f18, f19);
                                                    f32 = f18;
                                                    f34 = f32;
                                                    f33 = f19;
                                                }
                                            } else if (c12 == 'S') {
                                                if (c13 == 'c' || c13 == 's' || c13 == 'C' || c13 == 'S') {
                                                    f32 = (f32 * 2.0f) - f27;
                                                    f33 = (f33 * 2.0f) - f28;
                                                }
                                                float f43 = f32;
                                                float f44 = f33;
                                                int i25 = i13 + 1;
                                                int i26 = i13 + 2;
                                                int i27 = i13 + 3;
                                                path2.cubicTo(f43, f44, fArr2[i13], fArr2[i25], fArr2[i26], fArr2[i27]);
                                                f11 = fArr2[i13];
                                                f12 = fArr2[i25];
                                                f32 = fArr2[i26];
                                                f33 = fArr2[i27];
                                                i12 = i13;
                                            } else if (c12 == 'T') {
                                                if (c13 == 'q' || c13 == 't' || c13 == 'Q' || c13 == 'T') {
                                                    f32 = (f32 * 2.0f) - f27;
                                                    f33 = (f33 * 2.0f) - f28;
                                                }
                                                int i28 = i13 + 1;
                                                path2.quadTo(f32, f33, fArr2[i13], fArr2[i28]);
                                                float f45 = fArr2[i13];
                                                f13 = fArr2[i28];
                                                f27 = f32;
                                                f28 = f33;
                                                i12 = i13;
                                                f32 = f45;
                                            } else if (c12 == 'l') {
                                                int i29 = i13 + 1;
                                                path2.rLineTo(fArr2[i13], fArr2[i29]);
                                                f32 += fArr2[i13];
                                                f17 = fArr2[i29];
                                            } else if (c12 == 'm') {
                                                float f46 = fArr2[i13];
                                                f32 += f46;
                                                float f47 = fArr2[i13 + 1];
                                                f33 += f47;
                                                if (i13 > 0) {
                                                    path2.rLineTo(f46, f47);
                                                } else {
                                                    path2.rMoveTo(f46, f47);
                                                    f34 = f32;
                                                }
                                            } else if (c12 == 's') {
                                                if (c13 == 'c' || c13 == 's' || c13 == 'C' || c13 == 'S') {
                                                    f21 = f33 - f28;
                                                    f22 = f32 - f27;
                                                } else {
                                                    f22 = 0.0f;
                                                    f21 = 0.0f;
                                                }
                                                int i31 = i13 + 1;
                                                int i32 = i13 + 2;
                                                int i33 = i13 + 3;
                                                path2.rCubicTo(f22, f21, fArr2[i13], fArr2[i31], fArr2[i32], fArr2[i33]);
                                                f14 = fArr2[i13] + f32;
                                                f15 = fArr2[i31] + f33;
                                                f32 += fArr2[i32];
                                                f16 = fArr2[i33];
                                            } else if (c12 == 't') {
                                                if (c13 == 'q' || c13 == 't' || c13 == 'Q' || c13 == 'T') {
                                                    f23 = f32 - f27;
                                                    f24 = f33 - f28;
                                                } else {
                                                    f24 = 0.0f;
                                                    f23 = 0.0f;
                                                }
                                                int i34 = i13 + 1;
                                                path2.rQuadTo(f23, f24, fArr2[i13], fArr2[i34]);
                                                float f48 = f23 + f32;
                                                float f49 = f24 + f33;
                                                f32 += fArr2[i13];
                                                f33 += fArr2[i34];
                                                f28 = f49;
                                                f27 = f48;
                                            }
                                            f35 = f33;
                                        } else {
                                            int i35 = i13 + 1;
                                            path2.lineTo(fArr2[i13], fArr2[i35]);
                                            f18 = fArr2[i13];
                                            f19 = fArr2[i35];
                                        }
                                        f32 = f18;
                                        f33 = f19;
                                    } else {
                                        path2.rLineTo(0.0f, fArr2[i13]);
                                        f17 = fArr2[i13];
                                    }
                                    f33 += f17;
                                } else {
                                    int i36 = i13 + 1;
                                    int i37 = i13 + 2;
                                    int i38 = i13 + 3;
                                    path2.rQuadTo(fArr2[i13], fArr2[i36], fArr2[i37], fArr2[i38]);
                                    f14 = fArr2[i13] + f32;
                                    f15 = fArr2[i36] + f33;
                                    f32 += fArr2[i37];
                                    f16 = fArr2[i38];
                                }
                                f33 += f16;
                                f27 = f14;
                                f28 = f15;
                            } else {
                                path2.rLineTo(fArr2[i13], 0.0f);
                                f32 += fArr2[i13];
                            }
                            i12 = i13;
                        } else {
                            int i39 = i13 + 5;
                            int i41 = i13 + 6;
                            float f51 = f33;
                            i12 = i13;
                            float f52 = f32;
                            m167056c(path, f52, f51, fArr2[i39] + f32, fArr2[i41] + f33, fArr2[i13], fArr2[i13 + 1], fArr2[i13 + 2], fArr2[i13 + 3] != 0.0f, fArr2[i13 + 4] != 0.0f);
                            f32 = f52 + fArr2[i39];
                            f33 = f51 + fArr2[i41];
                            f27 = f32;
                            f28 = f33;
                        }
                        f33 = f13;
                    } else {
                        i12 = i13;
                        int i42 = i12 + 1;
                        int i43 = i12 + 2;
                        int i44 = i12 + 3;
                        path2.quadTo(fArr2[i12], fArr2[i42], fArr2[i43], fArr2[i44]);
                        f11 = fArr2[i12];
                        f12 = fArr2[i42];
                        f32 = fArr2[i43];
                        f33 = fArr2[i44];
                    }
                    f27 = f11;
                    f28 = f12;
                } else {
                    i12 = i13;
                    path2.lineTo(fArr2[i12], f33);
                    f32 = fArr2[i12];
                }
                i13 = i12 + i11;
                path2 = path;
                c13 = c12;
            }
            fArr[0] = f32;
            fArr[1] = f33;
            fArr[2] = f27;
            fArr[3] = f28;
            fArr[4] = f34;
            fArr[5] = f35;
        }

        /* renamed from: d */
        public static void m167057d(c[] cVarArr, Path path) {
            float[] fArr = new float[6];
            char c11 = 'm';
            for (c cVar : cVarArr) {
                m167054a(path, fArr, c11, cVar.f149976a, cVar.f149977b);
                c11 = cVar.f149976a;
            }
        }

        /* renamed from: b */
        public static void m167055b(Path path, double d11, double d12, double d13, double d14, double d15, double d16, double d17, double d18, double d19) {
            double d21 = d13;
            int iCeil = (int) Math.ceil(Math.abs((d19 * 4.0d) / 3.141592653589793d));
            double dCos = Math.cos(d17);
            double dSin = Math.sin(d17);
            double dCos2 = Math.cos(d18);
            double dSin2 = Math.sin(d18);
            double d22 = -d21;
            double d23 = d22 * dCos;
            double d24 = d14 * dSin;
            double d25 = (d23 * dSin2) - (d24 * dCos2);
            double d26 = d22 * dSin;
            double d27 = d14 * dCos;
            double d28 = (dSin2 * d26) + (dCos2 * d27);
            double d29 = d19 / iCeil;
            double d31 = d18;
            double d32 = d28;
            double d33 = d25;
            int i11 = 0;
            double d34 = d15;
            double d35 = d16;
            while (i11 < iCeil) {
                double d36 = d31 + d29;
                double dSin3 = Math.sin(d36);
                double dCos3 = Math.cos(d36);
                double d37 = (d11 + ((d21 * dCos) * dCos3)) - (d24 * dSin3);
                int i12 = i11;
                double d38 = d12 + (d13 * dSin * dCos3) + (d27 * dSin3);
                double d39 = (d23 * dSin3) - (d24 * dCos3);
                double d41 = (dSin3 * d26) + (dCos3 * d27);
                double d42 = d36 - d31;
                double dTan = Math.tan(d42 / 2.0d);
                double dSin4 = (Math.sin(d42) * (Math.sqrt(((dTan * 3.0d) * dTan) + 4.0d) - 1.0d)) / 3.0d;
                double d43 = d34 + (d33 * dSin4);
                path.rLineTo(0.0f, 0.0f);
                path.cubicTo((float) d43, (float) (d35 + (d32 * dSin4)), (float) (d37 - (dSin4 * d39)), (float) (d38 - (dSin4 * d41)), (float) d37, (float) d38);
                dSin = dSin;
                d29 = d29;
                d34 = d37;
                d26 = d26;
                d31 = d36;
                d32 = d41;
                dCos = dCos;
                d21 = d13;
                d35 = d38;
                i11 = i12 + 1;
                iCeil = iCeil;
                d33 = d39;
            }
        }

        /* renamed from: c */
        public static void m167056c(Path path, float f11, float f12, float f13, float f14, float f15, float f16, float f17, boolean z11, boolean z12) {
            double d11;
            double d12;
            double radians = Math.toRadians(f17);
            double dCos = Math.cos(radians);
            double dSin = Math.sin(radians);
            double d13 = f11;
            double d14 = f12;
            double d15 = f15;
            double d16 = ((d13 * dCos) + (d14 * dSin)) / d15;
            double d17 = f16;
            double d18 = (((-f11) * dSin) + (d14 * dCos)) / d17;
            double d19 = f14;
            double d21 = ((f13 * dCos) + (d19 * dSin)) / d15;
            double d22 = (((-f13) * dSin) + (d19 * dCos)) / d17;
            double d23 = d16 - d21;
            double d24 = d18 - d22;
            double d25 = (d16 + d21) / 2.0d;
            double d26 = (d18 + d22) / 2.0d;
            double d27 = (d23 * d23) + (d24 * d24);
            if (d27 == 0.0d) {
                return;
            }
            double d28 = (1.0d / d27) - 0.25d;
            if (d28 < 0.0d) {
                float fSqrt = (float) (Math.sqrt(d27) / 1.99999d);
                m167056c(path, f11, f12, f13, f14, f15 * fSqrt, fSqrt * f16, f17, z11, z12);
                return;
            }
            double dSqrt = Math.sqrt(d28);
            double d29 = d23 * dSqrt;
            double d31 = dSqrt * d24;
            if (z11 == z12) {
                d11 = d25 - d31;
                d12 = d26 + d29;
            } else {
                d11 = d25 + d31;
                d12 = d26 - d29;
            }
            double dAtan2 = Math.atan2(d18 - d12, d16 - d11);
            double dAtan22 = Math.atan2(d22 - d12, d21 - d11) - dAtan2;
            if (z12 != (dAtan22 >= 0.0d)) {
                dAtan22 = dAtan22 > 0.0d ? dAtan22 - 6.283185307179586d : dAtan22 + 6.283185307179586d;
            }
            double d32 = d11 * d15;
            double d33 = d12 * d17;
            m167055b(path, (d32 * dCos) - (d33 * dSin), (d32 * dSin) + (d33 * dCos), d15, d17, d13, d14, radians, dAtan2, dAtan22);
        }

        public c(char c11, float[] fArr) {
            this.f149976a = c11;
            this.f149977b = fArr;
        }
    }

    /* renamed from: b */
    public static float[] m167045b(@NonNull float[] fArr, int i11, int i12) {
        int i13 = i12 - i11;
        int iMin = Math.min(i13, fArr.length - i11);
        float[] fArr2 = new float[i13];
        System.arraycopy(fArr, i11, fArr2, 0, iMin);
        return fArr2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0039 A[LOOP:0: B:3:0x0007->B:24:0x0039, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x003c A[SYNTHETIC] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m167048e(String str, int i11, b bVar) {
        bVar.f149975b = false;
        boolean z11 = false;
        boolean z12 = false;
        boolean z13 = false;
        for (int i12 = i11; i12 < str.length(); i12++) {
            char cCharAt = str.charAt(i12);
            if (cCharAt == ' ') {
                z11 = false;
                z13 = true;
                if (z13) {
                }
            } else {
                if (cCharAt != 'E' && cCharAt != 'e') {
                    switch (cCharAt) {
                        case ',':
                            break;
                        case '-':
                            if (i12 != i11 && !z11) {
                                bVar.f149975b = true;
                                z11 = false;
                                z13 = true;
                                break;
                            }
                            z11 = false;
                            break;
                        case '.':
                            if (z12) {
                                bVar.f149975b = true;
                                z11 = false;
                                z13 = true;
                                break;
                            } else {
                                z11 = false;
                                z12 = true;
                                break;
                            }
                        default:
                            z11 = false;
                            break;
                    }
                } else {
                    z11 = true;
                }
                if (z13) {
                }
            }
            bVar.f149974a = i12;
        }
        bVar.f149974a = i12;
    }

    /* renamed from: f */
    public static float[] m167049f(String str) {
        int i11 = 1;
        if ((str.charAt(0) == 'z') || (str.charAt(0) == 'Z')) {
            return new float[0];
        }
        try {
            float[] fArr = new float[str.length()];
            b bVar = new b();
            int length = str.length();
            int i12 = 0;
            while (i11 < length) {
                m167048e(str, i11, bVar);
                int i13 = bVar.f149974a;
                if (i11 < i13) {
                    fArr[i12] = Float.parseFloat(str.substring(i11, i13));
                    i12++;
                }
                i11 = bVar.f149975b ? i13 : i13 + 1;
            }
            return m167045b(fArr, 0, i12);
        } catch (NumberFormatException e11) {
            throw new RuntimeException("error in parsing \"" + str + "\"", e11);
        }
    }

    /* renamed from: j */
    public static void m167053j(float f11, float f12, c[] cVarArr) {
        for (c cVar : cVarArr) {
            m167052i(f11, f12, cVar.f149976a, cVar.f149977b);
        }
    }

    /* renamed from: a */
    public static void m167044a(List<c> list, char c11, float[] fArr) {
        list.add(new c(c11, fArr));
    }

    /* renamed from: c */
    public static c[] m167046c(String str) {
        if (str == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int i11 = 1;
        int i12 = 0;
        while (i11 < str.length()) {
            int iM167050g = m167050g(str, i11);
            String strTrim = str.substring(i12, iM167050g).trim();
            if (strTrim.length() > 0) {
                m167044a(arrayList, strTrim.charAt(0), m167049f(strTrim));
            }
            i12 = iM167050g;
            i11 = iM167050g + 1;
        }
        if (i11 - i12 == 1 && i12 < str.length()) {
            m167044a(arrayList, str.charAt(i12), new float[0]);
        }
        return (c[]) arrayList.toArray(new c[0]);
    }

    /* renamed from: d */
    public static Path m167047d(String str) {
        Path path = new Path();
        c[] cVarArrM167046c = m167046c(str);
        if (cVarArrM167046c == null) {
            return null;
        }
        try {
            c.m167057d(cVarArrM167046c, path);
            return path;
        } catch (RuntimeException e11) {
            throw new RuntimeException("Error in parsing " + str, e11);
        }
    }

    /* renamed from: h */
    public static List<Path> m167051h(float f11, float f12, List<Path> list, List<String> list2) {
        Matrix matrix = new Matrix();
        matrix.setScale(f11, f12);
        ArrayList arrayList = new ArrayList();
        for (Path path : list) {
            Path path2 = new Path();
            path.transform(matrix, path2);
            arrayList.add(path2);
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b7  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m167052i(float f11, float f12, char c11, float[] fArr) {
        int i11;
        char c12 = 'Q';
        if (c11 == 'A') {
            i11 = 7;
        } else if (c11 == 'C') {
            i11 = 6;
        } else if (c11 == 'H') {
            i11 = 1;
        } else if (c11 == 'Q') {
            i11 = 4;
        } else if (c11 != 'V') {
            if (c11 != 'a') {
                if (c11 != 'c') {
                    if (c11 != 'h') {
                        if (c11 != 'q') {
                            if (c11 != 'v') {
                                i11 = 2;
                                if (c11 != 'L' && c11 != 'M' && (c11 == 'S' || (c11 != 'T' && c11 != 'l' && c11 != 'm' && c11 == 's'))) {
                                }
                            }
                        }
                    }
                }
            }
        }
        int i12 = 0;
        while (i12 < fArr.length) {
            if (c11 == 'A') {
                fArr[i12] = fArr[i12] * f11;
                int i13 = i12 + 1;
                fArr[i13] = fArr[i13] * f12;
                int i14 = i12 + 5;
                fArr[i14] = fArr[i14] * f11;
                int i15 = i12 + 6;
                fArr[i15] = fArr[i15] * f12;
            } else if (c11 == 'C') {
                fArr[i12] = fArr[i12] * f11;
                int i16 = i12 + 1;
                fArr[i16] = fArr[i16] * f12;
                int i17 = i12 + 2;
                fArr[i17] = fArr[i17] * f11;
                int i18 = i12 + 3;
                fArr[i18] = fArr[i18] * f12;
                int i19 = i12 + 4;
                fArr[i19] = fArr[i19] * f11;
                int i21 = i12 + 5;
                fArr[i21] = fArr[i21] * f12;
            } else if (c11 == 'H') {
                fArr[i12] = fArr[i12] * f11;
            } else if (c11 == c12) {
                fArr[i12] = fArr[i12] * f11;
                int i22 = i12 + 1;
                fArr[i22] = fArr[i22] * f12;
                int i23 = i12 + 2;
                fArr[i23] = fArr[i23] * f11;
                int i24 = i12 + 3;
                fArr[i24] = fArr[i24] * f12;
                fArr[i12] = fArr[i12] * f11;
                int i132 = i12 + 1;
                fArr[i132] = fArr[i132] * f12;
                int i142 = i12 + 5;
                fArr[i142] = fArr[i142] * f11;
                int i152 = i12 + 6;
                fArr[i152] = fArr[i152] * f12;
            } else if (c11 == 'V') {
                fArr[i12] = fArr[i12] * f12;
            } else {
                if (c11 != 'a') {
                    if (c11 != 'c') {
                        if (c11 != 'h') {
                            if (c11 != 'q') {
                                if (c11 != 'v') {
                                    if (c11 != 'L' && c11 != 'M') {
                                        if (c11 != 'S') {
                                            if (c11 != 'T' && c11 != 'l' && c11 != 'm') {
                                                if (c11 != 's') {
                                                    if (c11 != 't') {
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    fArr[i12] = fArr[i12] * f11;
                                    int i25 = i12 + 1;
                                    fArr[i25] = fArr[i25] * f12;
                                }
                            }
                            fArr[i12] = fArr[i12] * f11;
                            int i222 = i12 + 1;
                            fArr[i222] = fArr[i222] * f12;
                            int i232 = i12 + 2;
                            fArr[i232] = fArr[i232] * f11;
                            int i242 = i12 + 3;
                            fArr[i242] = fArr[i242] * f12;
                            fArr[i12] = fArr[i12] * f11;
                            int i1322 = i12 + 1;
                            fArr[i1322] = fArr[i1322] * f12;
                            int i1422 = i12 + 5;
                            fArr[i1422] = fArr[i1422] * f11;
                            int i1522 = i12 + 6;
                            fArr[i1522] = fArr[i1522] * f12;
                        }
                    }
                }
                fArr[i12] = fArr[i12] * f11;
                int i13222 = i12 + 1;
                fArr[i13222] = fArr[i13222] * f12;
                int i14222 = i12 + 5;
                fArr[i14222] = fArr[i14222] * f11;
                int i15222 = i12 + 6;
                fArr[i15222] = fArr[i15222] * f12;
            }
            i12 += i11;
            c12 = 'Q';
        }
    }

    /* renamed from: g */
    public static int m167050g(String str, int i11) {
        while (i11 < str.length()) {
            char cCharAt = str.charAt(i11);
            if (((cCharAt - 'A') * (cCharAt - 'Z') <= 0 || (cCharAt - 'a') * (cCharAt - 'z') <= 0) && cCharAt != 'e' && cCharAt != 'E') {
                break;
            }
            i11++;
        }
        return i11;
    }
}
