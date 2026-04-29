package androidx.core.graphics;

import android.graphics.Path;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class PathParser {
    private static final String LOGTAG = "PathParser";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class ExtractFloatResult {
        int mEndPosition;
        boolean mEndWithNegOrDot;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class PathDataNode {
        private final float[] mParams;
        private char mType;

        public PathDataNode(char c11, float[] fArr) {
            this.mType = c11;
            this.mParams = fArr;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        public static void addCommand(Path path, float[] fArr, char c11, char c12, float[] fArr2) {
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
                    drawArc(path, f32, f33, fArr2[i14], fArr2[i15], fArr2[i12], fArr2[i12 + 1], fArr2[i12 + 2], fArr2[i12 + 3] != 0.0f, fArr2[i12 + 4] != 0.0f);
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
                            drawArc(path, f52, f51, fArr2[i39] + f32, fArr2[i41] + f33, fArr2[i13], fArr2[i13 + 1], fArr2[i13 + 2], fArr2[i13 + 3] != 0.0f, fArr2[i13 + 4] != 0.0f);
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

        private static void arcToBezier(Path path, double d11, double d12, double d13, double d14, double d15, double d16, double d17, double d18, double d19) {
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

        private static void drawArc(Path path, float f11, float f12, float f13, float f14, float f15, float f16, float f17, boolean z11, boolean z12) {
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
                Log.w("PathParser", " Points are coincident");
                return;
            }
            double d28 = (1.0d / d27) - 0.25d;
            if (d28 < 0.0d) {
                Log.w("PathParser", "Points are too far apart " + d27);
                float fSqrt = (float) (Math.sqrt(d27) / 1.99999d);
                drawArc(path, f11, f12, f13, f14, f15 * fSqrt, fSqrt * f16, f17, z11, z12);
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
            arcToBezier(path, (d32 * dCos) - (d33 * dSin), (d32 * dSin) + (d33 * dCos), d15, d17, d13, d14, radians, dAtan2, dAtan22);
        }

        @NonNull
        public float[] getParams() {
            return this.mParams;
        }

        public char getType() {
            return this.mType;
        }

        public void interpolatePathDataNode(@NonNull PathDataNode pathDataNode, @NonNull PathDataNode pathDataNode2, float f11) {
            this.mType = pathDataNode.mType;
            int i11 = 0;
            while (true) {
                float[] fArr = pathDataNode.mParams;
                if (i11 >= fArr.length) {
                    return;
                }
                this.mParams[i11] = (fArr[i11] * (1.0f - f11)) + (pathDataNode2.mParams[i11] * f11);
                i11++;
            }
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        @Deprecated
        public static void nodesToPath(@NonNull PathDataNode[] pathDataNodeArr, @NonNull Path path) {
            PathParser.nodesToPath(pathDataNodeArr, path);
        }

        public PathDataNode(PathDataNode pathDataNode) {
            this.mType = pathDataNode.mType;
            float[] fArr = pathDataNode.mParams;
            this.mParams = PathParser.copyOfRange(fArr, 0, fArr.length);
        }
    }

    public static boolean canMorph(@Nullable PathDataNode[] pathDataNodeArr, @Nullable PathDataNode[] pathDataNodeArr2) {
        if (pathDataNodeArr == null || pathDataNodeArr2 == null || pathDataNodeArr.length != pathDataNodeArr2.length) {
            return false;
        }
        for (int i11 = 0; i11 < pathDataNodeArr.length; i11++) {
            if (pathDataNodeArr[i11].mType != pathDataNodeArr2[i11].mType || pathDataNodeArr[i11].mParams.length != pathDataNodeArr2[i11].mParams.length) {
                return false;
            }
        }
        return true;
    }

    @NonNull
    public static PathDataNode[] deepCopyNodes(@NonNull PathDataNode[] pathDataNodeArr) {
        PathDataNode[] pathDataNodeArr2 = new PathDataNode[pathDataNodeArr.length];
        for (int i11 = 0; i11 < pathDataNodeArr.length; i11++) {
            pathDataNodeArr2[i11] = new PathDataNode(pathDataNodeArr[i11]);
        }
        return pathDataNodeArr2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0039 A[LOOP:0: B:3:0x0007->B:24:0x0039, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x003c A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void extract(String str, int i11, ExtractFloatResult extractFloatResult) {
        extractFloatResult.mEndWithNegOrDot = false;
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
                                extractFloatResult.mEndWithNegOrDot = true;
                                z11 = false;
                                z13 = true;
                                break;
                            }
                            z11 = false;
                            break;
                        case '.':
                            if (z12) {
                                extractFloatResult.mEndWithNegOrDot = true;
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
            extractFloatResult.mEndPosition = i12;
        }
        extractFloatResult.mEndPosition = i12;
    }

    private static float[] getFloats(String str) {
        if (str.charAt(0) == 'z' || str.charAt(0) == 'Z') {
            return new float[0];
        }
        try {
            float[] fArr = new float[str.length()];
            ExtractFloatResult extractFloatResult = new ExtractFloatResult();
            int length = str.length();
            int i11 = 1;
            int i12 = 0;
            while (i11 < length) {
                extract(str, i11, extractFloatResult);
                int i13 = extractFloatResult.mEndPosition;
                if (i11 < i13) {
                    fArr[i12] = Float.parseFloat(str.substring(i11, i13));
                    i12++;
                }
                i11 = extractFloatResult.mEndWithNegOrDot ? i13 : i13 + 1;
            }
            return copyOfRange(fArr, 0, i12);
        } catch (NumberFormatException e11) {
            throw new RuntimeException("error in parsing \"" + str + "\"", e11);
        }
    }

    public static void interpolatePathDataNodes(@NonNull PathDataNode[] pathDataNodeArr, float f11, @NonNull PathDataNode[] pathDataNodeArr2, @NonNull PathDataNode[] pathDataNodeArr3) {
        if (!interpolatePathDataNodes(pathDataNodeArr, pathDataNodeArr2, pathDataNodeArr3, f11)) {
            throw new IllegalArgumentException("Can't interpolate between two incompatible pathData");
        }
    }

    public static void nodesToPath(@NonNull PathDataNode[] pathDataNodeArr, @NonNull Path path) {
        float[] fArr = new float[6];
        char c11 = 'm';
        for (PathDataNode pathDataNode : pathDataNodeArr) {
            PathDataNode.addCommand(path, fArr, c11, pathDataNode.mType, pathDataNode.mParams);
            c11 = pathDataNode.mType;
        }
    }

    public static void updateNodes(@NonNull PathDataNode[] pathDataNodeArr, @NonNull PathDataNode[] pathDataNodeArr2) {
        for (int i11 = 0; i11 < pathDataNodeArr2.length; i11++) {
            pathDataNodeArr[i11].mType = pathDataNodeArr2[i11].mType;
            for (int i12 = 0; i12 < pathDataNodeArr2[i11].mParams.length; i12++) {
                pathDataNodeArr[i11].mParams[i12] = pathDataNodeArr2[i11].mParams[i12];
            }
        }
    }

    private static void addNode(ArrayList<PathDataNode> arrayList, char c11, float[] fArr) {
        arrayList.add(new PathDataNode(c11, fArr));
    }

    public static float[] copyOfRange(float[] fArr, int i11, int i12) {
        if (i11 > i12) {
            throw new IllegalArgumentException();
        }
        int length = fArr.length;
        if (i11 < 0 || i11 > length) {
            throw new ArrayIndexOutOfBoundsException();
        }
        int i13 = i12 - i11;
        int iMin = Math.min(i13, length - i11);
        float[] fArr2 = new float[i13];
        System.arraycopy(fArr, i11, fArr2, 0, iMin);
        return fArr2;
    }

    @NonNull
    public static PathDataNode[] createNodesFromPathData(@NonNull String str) {
        ArrayList arrayList = new ArrayList();
        int i11 = 1;
        int i12 = 0;
        while (i11 < str.length()) {
            int iNextStart = nextStart(str, i11);
            String strTrim = str.substring(i12, iNextStart).trim();
            if (!strTrim.isEmpty()) {
                addNode(arrayList, strTrim.charAt(0), getFloats(strTrim));
            }
            i12 = iNextStart;
            i11 = iNextStart + 1;
        }
        if (i11 - i12 == 1 && i12 < str.length()) {
            addNode(arrayList, str.charAt(i12), new float[0]);
        }
        return (PathDataNode[]) arrayList.toArray(new PathDataNode[0]);
    }

    @NonNull
    public static Path createPathFromPathData(@NonNull String str) {
        Path path = new Path();
        try {
            PathDataNode.nodesToPath(createNodesFromPathData(str), path);
            return path;
        } catch (RuntimeException e11) {
            throw new RuntimeException("Error in parsing " + str, e11);
        }
    }

    private PathParser() {
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @Deprecated
    public static boolean interpolatePathDataNodes(@NonNull PathDataNode[] pathDataNodeArr, @NonNull PathDataNode[] pathDataNodeArr2, @NonNull PathDataNode[] pathDataNodeArr3, float f11) {
        if (pathDataNodeArr.length == pathDataNodeArr2.length && pathDataNodeArr2.length == pathDataNodeArr3.length) {
            if (!canMorph(pathDataNodeArr2, pathDataNodeArr3)) {
                return false;
            }
            for (int i11 = 0; i11 < pathDataNodeArr.length; i11++) {
                pathDataNodeArr[i11].interpolatePathDataNode(pathDataNodeArr2[i11], pathDataNodeArr3[i11], f11);
            }
            return true;
        }
        throw new IllegalArgumentException("The nodes to be interpolated and resulting nodes must have the same length");
    }

    private static int nextStart(String str, int i11) {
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
