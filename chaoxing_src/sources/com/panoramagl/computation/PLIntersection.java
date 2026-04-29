package com.panoramagl.computation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class PLIntersection {
    private static final PLVector3 sAuxVector3 = new PLVector3();

    public static boolean checkLineBox(PLVector3[] pLVector3Arr, PLVector3 pLVector3, PLVector3 pLVector32, PLVector3[] pLVector3Arr2) {
        PLVector3 pLVector33 = pLVector3Arr[1];
        float f11 = pLVector33.f113206x;
        float f12 = pLVector3.f113206x;
        if (f11 >= f12 || pLVector3Arr[0].f113206x >= f12) {
            float f13 = pLVector32.f113206x;
            if (f11 <= f13 || pLVector3Arr[0].f113206x <= f13) {
                float f14 = pLVector33.f113207y;
                float f15 = pLVector3.f113207y;
                if (f14 >= f15 || pLVector3Arr[0].f113207y >= f15) {
                    float f16 = pLVector32.f113207y;
                    if (f14 <= f16 || pLVector3Arr[0].f113207y <= f16) {
                        float f17 = pLVector33.f113208z;
                        float f18 = pLVector3.f113208z;
                        if (f17 >= f18 || pLVector3Arr[0].f113208z >= f18) {
                            float f19 = pLVector32.f113208z;
                            if (f17 <= f19 || pLVector3Arr[0].f113208z <= f19) {
                                PLVector3 pLVector34 = pLVector3Arr[0];
                                float f21 = pLVector34.f113206x;
                                if (f21 > f12 && f21 < f13) {
                                    float f22 = pLVector34.f113207y;
                                    if (f22 > f15 && f22 < f16) {
                                        float f23 = pLVector34.f113208z;
                                        if (f23 > f18 && f23 < f19) {
                                            PLVector3 pLVector35 = pLVector3Arr2[0];
                                            if (pLVector35 != null) {
                                                pLVector35.setValues(pLVector34);
                                            } else {
                                                pLVector3Arr2[0] = pLVector34.clone();
                                            }
                                            return true;
                                        }
                                    }
                                }
                                if (!evalSideIntersection(f21 - f12, f11 - f12, pLVector3Arr, pLVector3Arr2, pLVector3, pLVector32, 1)) {
                                    float f24 = pLVector3Arr[0].f113207y;
                                    float f25 = pLVector3.f113207y;
                                    if (!evalSideIntersection(f24 - f25, pLVector3Arr[1].f113207y - f25, pLVector3Arr, pLVector3Arr2, pLVector3, pLVector32, 2)) {
                                        float f26 = pLVector3Arr[0].f113208z;
                                        float f27 = pLVector3.f113208z;
                                        if (!evalSideIntersection(f26 - f27, pLVector3Arr[1].f113208z - f27, pLVector3Arr, pLVector3Arr2, pLVector3, pLVector32, 3)) {
                                            float f28 = pLVector3Arr[0].f113206x;
                                            float f29 = pLVector32.f113206x;
                                            if (!evalSideIntersection(f28 - f29, pLVector3Arr[1].f113206x - f29, pLVector3Arr, pLVector3Arr2, pLVector3, pLVector32, 1)) {
                                                float f31 = pLVector3Arr[0].f113207y;
                                                float f32 = pLVector32.f113207y;
                                                if (!evalSideIntersection(f31 - f32, pLVector3Arr[1].f113207y - f32, pLVector3Arr, pLVector3Arr2, pLVector3, pLVector32, 2)) {
                                                    float f33 = pLVector3Arr[0].f113208z;
                                                    float f34 = pLVector32.f113208z;
                                                    if (!evalSideIntersection(f33 - f34, pLVector3Arr[1].f113208z - f34, pLVector3Arr, pLVector3Arr2, pLVector3, pLVector32, 3)) {
                                                        return false;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    private static boolean inBox(PLVector3[] pLVector3Arr, PLVector3 pLVector3, PLVector3 pLVector32, int i11) {
        if (i11 == 1) {
            PLVector3 pLVector33 = pLVector3Arr[0];
            float f11 = pLVector33.f113208z;
            if (f11 > pLVector3.f113208z && f11 < pLVector32.f113208z) {
                float f12 = pLVector33.f113207y;
                if (f12 > pLVector3.f113207y && f12 < pLVector32.f113207y) {
                    return true;
                }
            }
        }
        if (i11 == 2) {
            PLVector3 pLVector34 = pLVector3Arr[0];
            float f13 = pLVector34.f113208z;
            if (f13 > pLVector3.f113208z && f13 < pLVector32.f113208z) {
                float f14 = pLVector34.f113206x;
                if (f14 > pLVector3.f113206x && f14 < pLVector32.f113206x) {
                    return true;
                }
            }
        }
        if (i11 == 3) {
            PLVector3 pLVector35 = pLVector3Arr[0];
            float f15 = pLVector35.f113206x;
            if (f15 > pLVector3.f113206x && f15 < pLVector32.f113206x) {
                float f16 = pLVector35.f113207y;
                if (f16 > pLVector3.f113207y && f16 < pLVector32.f113207y) {
                    return true;
                }
            }
        }
        return false;
    }

    private static boolean getIntersection(float f11, float f12, PLVector3[] pLVector3Arr, PLVector3[] pLVector3Arr2) {
        if (f11 * f12 >= 0.0f || f11 == f12) {
            return false;
        }
        PLVector3 pLVector3Add = sAuxVector3.setValues(pLVector3Arr[1]).sub(pLVector3Arr[0], false).multf((-f11) / (f12 - f11), false).add(pLVector3Arr[0], false);
        PLVector3 pLVector3 = pLVector3Arr2[0];
        if (pLVector3 != null) {
            pLVector3.setValues(pLVector3Add);
        } else {
            pLVector3Arr2[0] = pLVector3Add.clone();
        }
        return true;
    }

    public static boolean checkLineTriangle(PLVector3[] pLVector3Arr, PLVector3 pLVector3, PLVector3 pLVector32, PLVector3 pLVector33, PLVector3[] pLVector3Arr2) {
        PLVector3 pLVector3CrossProduct = pLVector32.sub(pLVector3).crossProduct(pLVector33.sub(pLVector3));
        pLVector3CrossProduct.normalize();
        float fDot = pLVector3Arr[0].sub(pLVector3).dot(pLVector3CrossProduct);
        float fDot2 = pLVector3Arr[1].sub(pLVector3).dot(pLVector3CrossProduct);
        if (fDot * fDot2 >= 0.0f || fDot == fDot2) {
            return false;
        }
        PLVector3 pLVector34 = pLVector3Arr[0];
        PLVector3 pLVector3Add = pLVector34.add(pLVector3Arr[1].sub(pLVector34).multf((-fDot) / (fDot2 - fDot)));
        if (pLVector3CrossProduct.crossProduct(pLVector32.sub(pLVector3)).dot(pLVector3Add.sub(pLVector3)) < 0.0f || pLVector3CrossProduct.crossProduct(pLVector33.sub(pLVector32)).dot(pLVector3Add.sub(pLVector32)) < 0.0f || pLVector3CrossProduct.crossProduct(pLVector3.sub(pLVector33)).dot(pLVector3Add.sub(pLVector3)) < 0.0f) {
            return false;
        }
        PLVector3 pLVector35 = pLVector3Arr2[0];
        if (pLVector35 != null) {
            pLVector35.setValues(pLVector3Add);
        } else {
            pLVector3Arr2[0] = pLVector3Add;
        }
        return true;
    }

    private static boolean evalSideIntersection(float f11, float f12, PLVector3[] pLVector3Arr, PLVector3[] pLVector3Arr2, PLVector3 pLVector3, PLVector3 pLVector32, int i11) {
        if (!getIntersection(f11, f12, pLVector3Arr, pLVector3Arr2) || !inBox(pLVector3Arr2, pLVector3, pLVector32, i11)) {
            return false;
        }
        return true;
    }

    public static boolean checkLineBox(PLVector3[] pLVector3Arr, PLVector3 pLVector3, PLVector3 pLVector32, PLVector3 pLVector33, PLVector3 pLVector34, PLVector3[] pLVector3Arr2) {
        return checkLineBox(pLVector3Arr, pLVector3, pLVector34, pLVector3Arr2) || checkLineBox(pLVector3Arr, pLVector34, pLVector3, pLVector3Arr2) || checkLineBox(pLVector3Arr, pLVector32, pLVector33, pLVector3Arr2) || checkLineBox(pLVector3Arr, pLVector33, pLVector32, pLVector3Arr2) || checkLineBox(pLVector3Arr, pLVector3, pLVector33, pLVector3Arr2) || checkLineBox(pLVector3Arr, pLVector33, pLVector3, pLVector3Arr2) || checkLineBox(pLVector3Arr, pLVector3, pLVector32, pLVector3Arr2) || checkLineBox(pLVector3Arr, pLVector32, pLVector3, pLVector3Arr2);
    }
}
