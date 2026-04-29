package com.umeng.p465ut.p470b.p471a.p472a;

import android.annotation.SuppressLint;
import com.alibaba.fastjson2.InterfaceC3877j;
import com.landicorp.android.band.openmobileapi.service.security.arf.ASN1;
import com.landicorp.android.band.openmobileapi.util.ISO7816;
import java.io.UnsupportedEncodingException;
import kotlin.p721io.encoding.Base64;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.ut.b.a.a.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31511a {

    /* renamed from: d */
    static final /* synthetic */ boolean f120943d = true;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.umeng.ut.b.a.a.a$a */
    public static abstract class a {

        /* renamed from: a */
        public byte[] f120944a;

        /* renamed from: b */
        public int f120945b;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.umeng.ut.b.a.a.a$b */
    public static class b extends a {

        /* renamed from: b */
        private static final byte[] f120946b = {65, 66, 67, 68, 69, ISO7816.INS_GENERATE_ASYMMETRIC_KEY_PAIR, InterfaceC3877j.a.f7836i0, InterfaceC3877j.a.f7838j0, 73, InterfaceC3877j.a.f7850p0, 75, 76, 77, 78, ASN1.TAG_ApplIdentifier, 80, ASN1.TAG_ApplPath, 82, 83, 84, 85, 86, 87, 88, 89, 90, ASN1.TAG_ApplTemplate, 98, ISO7816.SW1_63, 100, 101, 102, 103, 104, InterfaceC3877j.a.f7856s0, 106, 107, 108, InterfaceC3877j.a.f7858t0, 110, 111, ISO7816.INS_MANAGE_CHANNEL, 113, 114, 115, 116, 117, 118, 119, InterfaceC3877j.a.f7864w0, InterfaceC3877j.a.f7866x0, InterfaceC3877j.a.f7868y0, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, InterfaceC3877j.a.f7824c0};

        /* renamed from: c */
        private static final byte[] f120947c = {65, 66, 67, 68, 69, ISO7816.INS_GENERATE_ASYMMETRIC_KEY_PAIR, InterfaceC3877j.a.f7836i0, InterfaceC3877j.a.f7838j0, 73, InterfaceC3877j.a.f7850p0, 75, 76, 77, 78, ASN1.TAG_ApplIdentifier, 80, ASN1.TAG_ApplPath, 82, 83, 84, 85, 86, 87, 88, 89, 90, ASN1.TAG_ApplTemplate, 98, ISO7816.SW1_63, 100, 101, 102, 103, 104, InterfaceC3877j.a.f7856s0, 106, 107, 108, InterfaceC3877j.a.f7858t0, 110, 111, ISO7816.INS_MANAGE_CHANNEL, 113, 114, 115, 116, 117, 118, 119, InterfaceC3877j.a.f7864w0, InterfaceC3877j.a.f7866x0, InterfaceC3877j.a.f7868y0, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 45, 95};

        /* renamed from: d */
        static final /* synthetic */ boolean f120948d = true;

        /* renamed from: c */
        int f120949c;
        private int count;

        /* renamed from: d */
        private final byte[] f120950d;

        /* renamed from: e */
        public final boolean f120951e;

        /* renamed from: e */
        private final byte[] f120952e;

        /* renamed from: f */
        public final boolean f120953f;

        /* renamed from: g */
        public final boolean f120954g;

        /* JADX WARN: Removed duplicated region for block: B:12:0x0050  */
        /* JADX WARN: Removed duplicated region for block: B:81:0x01c5  */
        /* JADX WARN: Removed duplicated region for block: B:87:0x01d2 A[ADDED_TO_REGION] */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public boolean m127274a(byte[] bArr, int i11, int i12, boolean z11) {
            int i13;
            int i14;
            int i15;
            int i16;
            byte b11;
            int i17;
            byte b12;
            boolean z12;
            byte b13;
            int i18;
            int i19;
            byte[] bArr2 = this.f120952e;
            byte[] bArr3 = this.f120944a;
            int i21 = this.count;
            int i22 = i12 + i11;
            int i23 = this.f120949c;
            int i24 = 0;
            if (i23 != 1) {
                if (i23 == 2 && (i19 = i11 + 1) <= i22) {
                    byte[] bArr4 = this.f120950d;
                    i14 = ((bArr4[1] & 255) << 8) | ((bArr4[0] & 255) << 16) | (bArr[i11] & 255);
                    this.f120949c = 0;
                    i13 = i19;
                } else {
                    i13 = i11;
                    i14 = -1;
                }
            } else if (i11 + 2 <= i22) {
                i13 = i11 + 2;
                i14 = (bArr[i11 + 1] & 255) | ((this.f120950d[0] & 255) << 16) | ((bArr[i11] & 255) << 8);
                this.f120949c = 0;
            }
            if (i14 != -1) {
                bArr3[0] = bArr2[(i14 >> 18) & 63];
                bArr3[1] = bArr2[(i14 >> 12) & 63];
                bArr3[2] = bArr2[(i14 >> 6) & 63];
                bArr3[3] = bArr2[i14 & 63];
                i21--;
                if (i21 == 0) {
                    if (this.f120954g) {
                        bArr3[4] = 13;
                        i18 = 5;
                    } else {
                        i18 = 4;
                    }
                    i15 = i18 + 1;
                    bArr3[i18] = 10;
                    i21 = 19;
                } else {
                    i15 = 4;
                }
            } else {
                i15 = 0;
            }
            while (true) {
                int i25 = i13 + 3;
                if (i25 > i22) {
                    break;
                }
                int i26 = ((bArr[i13 + 1] & 255) << 8) | ((bArr[i13] & 255) << 16) | (bArr[i13 + 2] & 255);
                bArr3[i15] = bArr2[(i26 >> 18) & 63];
                bArr3[i15 + 1] = bArr2[(i26 >> 12) & 63];
                bArr3[i15 + 2] = bArr2[(i26 >> 6) & 63];
                bArr3[i15 + 3] = bArr2[i26 & 63];
                int i27 = i15 + 4;
                i21--;
                if (i21 == 0) {
                    if (this.f120954g) {
                        bArr3[i27] = 13;
                        i27 = i15 + 5;
                    }
                    i15 = i27 + 1;
                    bArr3[i27] = 10;
                    i13 = i25;
                    i21 = 19;
                } else {
                    i15 = i27;
                    i13 = i25;
                }
            }
            if (z11) {
                int i28 = this.f120949c;
                if (i13 - i28 == i22 - 1) {
                    if (i28 > 0) {
                        b13 = this.f120950d[0];
                        i24 = 1;
                    } else {
                        byte b14 = bArr[i13];
                        i13++;
                        b13 = b14;
                    }
                    int i29 = (b13 & 255) << 4;
                    this.f120949c = i28 - i24;
                    bArr3[i15] = bArr2[(i29 >> 6) & 63];
                    int i31 = i15 + 2;
                    bArr3[i15 + 1] = bArr2[i29 & 63];
                    if (this.f120951e) {
                        bArr3[i31] = Base64.f133528k;
                        i31 = i15 + 4;
                        bArr3[i15 + 3] = Base64.f133528k;
                    }
                    if (this.f120953f) {
                        if (this.f120954g) {
                            bArr3[i31] = 13;
                            i31++;
                        }
                        i16 = i31 + 1;
                        bArr3[i31] = 10;
                        i15 = i16;
                        z12 = f120948d;
                        if (z12 && this.f120949c != 0) {
                            throw new AssertionError();
                        }
                        if (!z12 && i13 != i22) {
                            throw new AssertionError();
                        }
                    } else {
                        i15 = i31;
                        z12 = f120948d;
                        if (z12) {
                        }
                        if (!z12) {
                            throw new AssertionError();
                        }
                    }
                } else if (i13 - i28 == i22 - 2) {
                    if (i28 > 1) {
                        b11 = this.f120950d[0];
                        i24 = 1;
                    } else {
                        byte b15 = bArr[i13];
                        i13++;
                        b11 = b15;
                    }
                    int i32 = (b11 & 255) << 10;
                    if (i28 > 0) {
                        i17 = i24 + 1;
                        b12 = this.f120950d[i24];
                    } else {
                        i17 = i24;
                        b12 = bArr[i13];
                        i13++;
                    }
                    int i33 = i32 | ((b12 & 255) << 2);
                    this.f120949c = i28 - i17;
                    bArr3[i15] = bArr2[(i33 >> 12) & 63];
                    bArr3[i15 + 1] = bArr2[(i33 >> 6) & 63];
                    int i34 = i15 + 3;
                    bArr3[i15 + 2] = bArr2[i33 & 63];
                    if (this.f120951e) {
                        bArr3[i34] = Base64.f133528k;
                        i34 = i15 + 4;
                    }
                    if (this.f120953f) {
                        if (this.f120954g) {
                            bArr3[i34] = 13;
                            i34++;
                        }
                        i16 = i34 + 1;
                        bArr3[i34] = 10;
                        i15 = i16;
                        z12 = f120948d;
                        if (z12) {
                        }
                        if (!z12) {
                        }
                    } else {
                        i15 = i34;
                        z12 = f120948d;
                        if (z12) {
                        }
                        if (!z12) {
                        }
                    }
                } else {
                    if (this.f120953f && i15 > 0 && i21 != 19) {
                        if (this.f120954g) {
                            bArr3[i15] = 13;
                            i15++;
                        }
                        i16 = i15 + 1;
                        bArr3[i15] = 10;
                        i15 = i16;
                    }
                    z12 = f120948d;
                    if (z12) {
                    }
                    if (!z12) {
                    }
                }
            } else if (i13 == i22 - 1) {
                byte[] bArr5 = this.f120950d;
                int i35 = this.f120949c;
                this.f120949c = i35 + 1;
                bArr5[i35] = bArr[i13];
            } else if (i13 == i22 - 2) {
                byte[] bArr6 = this.f120950d;
                int i36 = this.f120949c;
                int i37 = i36 + 1;
                this.f120949c = i37;
                bArr6[i36] = bArr[i13];
                this.f120949c = i36 + 2;
                bArr6[i37] = bArr[i13 + 1];
            }
            this.f120945b = i15;
            this.count = i21;
            return true;
        }

        public b(int i11, byte[] bArr) {
            boolean z11;
            boolean z12;
            byte[] bArr2;
            int i12;
            this.f120944a = bArr;
            if ((i11 & 1) == 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            this.f120951e = z11;
            if ((i11 & 2) == 0) {
                z12 = true;
            } else {
                z12 = false;
            }
            this.f120953f = z12;
            this.f120954g = (i11 & 4) != 0;
            if ((i11 & 8) == 0) {
                bArr2 = f120946b;
            } else {
                bArr2 = f120947c;
            }
            this.f120952e = bArr2;
            this.f120950d = new byte[2];
            this.f120949c = 0;
            if (z12) {
                i12 = 19;
            } else {
                i12 = -1;
            }
            this.count = i12;
        }
    }

    /* renamed from: a */
    public static String m127271a(byte[] bArr, int i11) {
        try {
            return new String(m127272a(bArr, i11), "US-ASCII");
        } catch (UnsupportedEncodingException e11) {
            throw new AssertionError(e11);
        }
    }

    private C31511a() {
    }

    /* renamed from: a */
    public static byte[] m127272a(byte[] bArr, int i11) {
        return m127273a(bArr, 0, bArr.length, i11);
    }

    @SuppressLint({"Assert"})
    /* renamed from: a */
    public static byte[] m127273a(byte[] bArr, int i11, int i12, int i13) {
        b bVar = new b(i13, null);
        int i14 = (i12 / 3) * 4;
        if (bVar.f120951e) {
            if (i12 % 3 > 0) {
                i14 += 4;
            }
        } else {
            int i15 = i12 % 3;
            if (i15 == 1) {
                i14 += 2;
            } else if (i15 == 2) {
                i14 += 3;
            }
        }
        if (bVar.f120953f && i12 > 0) {
            i14 += (((i12 - 1) / 57) + 1) * (bVar.f120954g ? 2 : 1);
        }
        bVar.f120944a = new byte[i14];
        bVar.m127274a(bArr, i11, i12, true);
        if (f120943d || bVar.f120945b == i14) {
            return bVar.f120944a;
        }
        throw new AssertionError();
    }
}
