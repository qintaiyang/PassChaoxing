package com.baidu.sec.privacy.p200f;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.os.Bundle;
import android.os.Process;
import android.provider.Settings;
import android.text.TextUtils;
import com.alibaba.fastjson2.InterfaceC3877j;
import com.baidu.speech.utils.cuid.util.DeviceId;
import com.huawei.hms.feature.dynamic.p308f.C27341e;
import com.landicorp.android.band.openmobileapi.FileViewProvider;
import com.landicorp.android.band.openmobileapi.SecureStorageProvider;
import com.landicorp.android.band.openmobileapi.service.security.arf.ASN1;
import com.landicorp.android.band.openmobileapi.util.ISO7816;
import com.landicorp.robert.comm.link.CommPackage;
import java.io.ByteArrayInputStream;
import java.io.CharArrayWriter;
import java.io.File;
import java.io.FileReader;
import java.security.MessageDigest;
import java.security.PublicKey;
import java.security.cert.CertificateFactory;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import javax.crypto.Cipher;
import kotlin.p721io.encoding.Base64;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.sec.privacy.f.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C5334d {

    /* renamed from: a */
    public static int f15404a;

    /* renamed from: b */
    public final Context f15405b;

    /* renamed from: c */
    public PublicKey f15406c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.sec.privacy.f.d$a */
    public class a implements Comparator<c> {
        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(c cVar, c cVar2) {
            int i11 = cVar2.f15409c - cVar.f15409c;
            if (i11 == 0) {
                boolean z11 = cVar.f15408b;
                if (z11 && cVar2.f15408b) {
                    return 0;
                }
                if (z11) {
                    return -1;
                }
                if (cVar2.f15408b) {
                    return 1;
                }
            }
            return i11;
        }

        public a(C5334d c5334d) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.sec.privacy.f.d$b */
    public static class b {
        /* renamed from: a */
        public static byte[] m16897a(byte[] bArr) {
            return m16898a(bArr, bArr.length);
        }

        /* renamed from: a */
        public static byte[] m16898a(byte[] bArr, int i11) {
            byte b11;
            int i12;
            int i13 = (i11 / 4) * 3;
            if (i13 == 0) {
                return new byte[0];
            }
            byte[] bArr2 = new byte[i13];
            int i14 = i11;
            int i15 = 0;
            while (true) {
                byte b12 = bArr[i14 - 1];
                b11 = 10;
                if (b12 != 10 && b12 != 13 && b12 != 32 && b12 != 9) {
                    if (b12 != 61) {
                        break;
                    }
                    i15++;
                }
                i14--;
            }
            int i16 = 0;
            int i17 = 0;
            int i18 = 0;
            int i19 = 0;
            while (i16 < i14) {
                byte b13 = bArr[i16];
                if (b13 != b11 && b13 != 13 && b13 != 32 && b13 != 9) {
                    if (b13 >= 65 && b13 <= 90) {
                        i12 = b13 + InterfaceC3877j.a.f7802J;
                    } else if (b13 >= 97 && b13 <= 122) {
                        i12 = b13 + InterfaceC3877j.a.f7795D;
                    } else if (b13 >= 48 && b13 <= 57) {
                        i12 = b13 + 4;
                    } else if (b13 == 43) {
                        i12 = 62;
                    } else {
                        if (b13 != 47) {
                            return null;
                        }
                        i12 = 63;
                    }
                    i18 = ((byte) i12) | (i18 << 6);
                    if (i19 % 4 == 3) {
                        bArr2[i17] = (byte) ((16711680 & i18) >> 16);
                        int i21 = i17 + 2;
                        bArr2[i17 + 1] = (byte) ((65280 & i18) >> 8);
                        i17 += 3;
                        bArr2[i21] = (byte) (i18 & 255);
                    }
                    i19++;
                }
                i16++;
                b11 = 10;
            }
            if (i15 > 0) {
                int i22 = i18 << (i15 * 6);
                int i23 = i17 + 1;
                bArr2[i17] = (byte) ((i22 & 16711680) >> 16);
                if (i15 == 1) {
                    i17 += 2;
                    bArr2[i23] = (byte) ((i22 & 65280) >> 8);
                } else {
                    i17 = i23;
                }
            }
            byte[] bArr3 = new byte[i17];
            System.arraycopy(bArr2, 0, bArr3, 0, i17);
            return bArr3;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.sec.privacy.f.d$c */
    public static class c {

        /* renamed from: a */
        public ApplicationInfo f15407a;

        /* renamed from: b */
        public boolean f15408b;

        /* renamed from: c */
        public int f15409c;

        /* renamed from: d */
        public boolean f15410d;

        public /* synthetic */ c(a aVar) {
            this();
        }

        public c() {
            this.f15409c = 0;
            this.f15410d = false;
            this.f15408b = false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.sec.privacy.f.d$d */
    public static class d {

        /* renamed from: a */
        public String f15411a;

        /* renamed from: b */
        public String f15412b;

        /* renamed from: c */
        public int f15413c = 0;

        /* renamed from: a */
        public static boolean m16901a(int i11) {
            return i11 >= 14;
        }

        /* renamed from: b */
        public static boolean m16903b(String str) {
            return TextUtils.isEmpty(str);
        }

        /* renamed from: b */
        public boolean m16905b() {
            return m16901a(this.f15413c);
        }

        /* renamed from: c */
        public boolean m16906c() {
            return m16903b(this.f15412b);
        }

        /* renamed from: a */
        public static d m16899a(String str) {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            try {
                JSONObject jSONObject = new JSONObject(str);
                Iterator itKeys = jSONObject.keys();
                String str2 = "0";
                String strOptString = "0";
                while (itKeys.hasNext()) {
                    String str3 = (String) itKeys.next();
                    if (!C5334d.m16885d("ZGV2aWNlaWQ=").equals(str3) && !C5334d.m16885d("dmVy").equals(str3)) {
                        strOptString = jSONObject.optString(str3, "0");
                    }
                }
                String string = jSONObject.getString(C5334d.m16885d("ZGV2aWNlaWQ="));
                jSONObject.getInt(C5334d.m16885d("dmVy"));
                int length = TextUtils.isEmpty(strOptString) ? 0 : strOptString.length();
                if (!TextUtils.isEmpty(string)) {
                    d dVar = new d();
                    dVar.f15411a = string;
                    dVar.f15413c = length;
                    if (length >= 14) {
                        return dVar;
                    }
                    if (!TextUtils.isEmpty(strOptString)) {
                        str2 = strOptString;
                    }
                    dVar.f15412b = str2;
                    return dVar;
                }
            } catch (Exception e11) {
                C5333c.m16870a(e11);
            }
            return null;
        }

        /* renamed from: b */
        public static d m16902b(String str, String str2) {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            d dVar = new d();
            dVar.f15411a = str;
            int length = TextUtils.isEmpty(str2) ? 0 : str2.length();
            dVar.f15413c = length;
            if (length >= 14) {
                return dVar;
            }
            if (TextUtils.isEmpty(str2)) {
                str2 = "0";
            }
            dVar.f15412b = str2;
            return dVar;
        }

        /* renamed from: a */
        public String m16904a() {
            String str = this.f15412b;
            if (TextUtils.isEmpty(str)) {
                str = "0";
            }
            return this.f15411a + "|" + str;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.sec.privacy.f.d$e */
    public static final class e {
        /* renamed from: a */
        public static byte[] m16907a() {
            return new byte[]{48, -126, 3, ISO7816.SW1_63, 48, -126, 2, 75, ISO7816.INS_SEARCH_BINARY_A0, 3, 2, 1, 2, 2, 4, 106, InterfaceC3877j.a.f7833h, InterfaceC3877j.a.f7864w0, InterfaceC3877j.a.f7868y0, 48, 13, 6, 9, 42, ISO7816.INS_GENERAL_AUTHENTICATE_86, InterfaceC3877j.a.f7838j0, ISO7816.INS_GENERAL_AUTHENTICATE_86, -9, 13, 1, 1, 11, 5, 0, 48, ASN1.TAG_ApplTemplate, 49, 11, 48, 9, 6, 3, 85, 4, 6, 19, 2, ISO7816.SW1_63, 110, 49, 16, 48, 14, 6, 3, 85, 4, 8, 19, 7, 98, 101, InterfaceC3877j.a.f7856s0, 106, InterfaceC3877j.a.f7856s0, 110, 103, 49, 16, 48, 14, 6, 3, 85, 4, 7, 19, 7, 104, ASN1.TAG_ApplTemplate, InterfaceC3877j.a.f7856s0, 100, InterfaceC3877j.a.f7856s0, ASN1.TAG_ApplTemplate, 110, 49, 14, 48, 12, 6, 3, 85, 4, 10, 19, 5, 98, ASN1.TAG_ApplTemplate, InterfaceC3877j.a.f7856s0, 100, 117, 49, 14, 48, 12, 6, 3, 85, 4, 11, 19, 5, 98, ASN1.TAG_ApplTemplate, InterfaceC3877j.a.f7856s0, 100, 117, 49, 14, 48, 12, 6, 3, 85, 4, 3, 19, 5, 98, ASN1.TAG_ApplTemplate, InterfaceC3877j.a.f7856s0, 100, 117, 48, ISO7816.INS_VERIFY_20, CommPackage.ETB, 13, 49, 53, 49, 48, 50, 49, 48, 52, 51, 54, 51, 55, 90, 24, 15, 50, 48, 55, 48, 48, 55, 50, 52, 48, 52, 51, 54, 51, 55, 90, 48, ASN1.TAG_ApplTemplate, 49, 11, 48, 9, 6, 3, 85, 4, 6, 19, 2, ISO7816.SW1_63, 110, 49, 16, 48, 14, 6, 3, 85, 4, 8, 19, 7, 98, 101, InterfaceC3877j.a.f7856s0, 106, InterfaceC3877j.a.f7856s0, 110, 103, 49, 16, 48, 14, 6, 3, 85, 4, 7, 19, 7, 104, ASN1.TAG_ApplTemplate, InterfaceC3877j.a.f7856s0, 100, InterfaceC3877j.a.f7856s0, ASN1.TAG_ApplTemplate, 110, 49, 14, 48, 12, 6, 3, 85, 4, 10, 19, 5, 98, ASN1.TAG_ApplTemplate, InterfaceC3877j.a.f7856s0, 100, 117, 49, 14, 48, 12, 6, 3, 85, 4, 11, 19, 5, 98, ASN1.TAG_ApplTemplate, InterfaceC3877j.a.f7856s0, 100, 117, 49, 14, 48, 12, 6, 3, 85, 4, 3, 19, 5, 98, ASN1.TAG_ApplTemplate, InterfaceC3877j.a.f7856s0, 100, 117, 48, -126, 1, ISO7816.INS_MANAGE_SECURITY_ENVIRONMENT, 48, 13, 6, 9, 42, ISO7816.INS_GENERAL_AUTHENTICATE_86, InterfaceC3877j.a.f7838j0, ISO7816.INS_GENERAL_AUTHENTICATE_86, -9, 13, 1, 1, 1, 5, 0, 3, -126, 1, 15, 0, 48, -126, 1, 10, 2, -126, 1, 1, 0, -86, -91, -2, -41, Byte.MAX_VALUE, 37, -25, -33, 93, 51, InterfaceC3877j.a.f7791B, ISO7816.INS_VERIFY_20, InterfaceC3877j.a.f7857t, Base64.f133528k, 108, 37, InterfaceC3877j.a.f7794C0, 14, FileViewProvider.FCP.FCPTAG_FILE_ID, InterfaceC3877j.a.f7792B0, -55, -29, ISO7816.INS_MANAGE_SECURITY_ENVIRONMENT, InterfaceC3877j.a.f7808P, 84, InterfaceC3877j.a.f7800H, ISO7816.INS_WRITE_RECORD, InterfaceC3877j.a.f7792B0, InterfaceC3877j.a.f7833h, InterfaceC3877j.a.f7800H, SecureStorageProvider.INS_DELETE_ALL_SS_ENTRIES, ASN1.TAG_ApplTemplate, 54, 35, 0, -6, 83, 67, -116, 43, -24, 26, 88, -5, ISO7816.INS_VERIFY_21, 27, -105, 49, 76, InterfaceC3877j.a.f7797E, SecureStorageProvider.INS_CREATE_SS_ENTRY, InterfaceC3877j.a.f7856s0, -48, 67, 69, 102, InterfaceC3877j.a.f7821b, InterfaceC3877j.a.f7857t, 93, -103, -18, 17, 55, ASN1.TAG_ApplPath, -34, -80, InterfaceC3877j.a.f7867y, -13, InterfaceC3877j.a.f7851q, 6, 91, 10, 48, InterfaceC3877j.a.f7810R, -1, 45, 9, CommPackage.ETB, ISO7816.INS_MANAGE_SECURITY_ENVIRONMENT, 6, 103, 35, -51, 29, ISO7816.INS_GENERATE_ASYMMETRIC_KEY_PAIR, -19, -51, 20, -39, -43, -97, 75, CommPackage.ETB, ISO7816.INS_GET_CHALLENGE, -101, InterfaceC3877j.a.f7795D, InterfaceC3877j.a.f7869z, -107, InterfaceC3877j.a.f7843m, -13, InterfaceC3877j.a.f7795D, 80, 90, InterfaceC3877j.a.f7867y, -119, 51, -80, 118, Byte.MIN_VALUE, -12, -108, 98, -29, SecureStorageProvider.INS_DELETE_ALL_SS_ENTRIES, 60, -119, InterfaceC3877j.a.f7789A, 110, Base64.f133528k, 51, -22, 53, 66, -99, -45, -25, 111, ISO7816.INS_GENERAL_AUTHENTICATE_87, 25, InterfaceC3877j.a.f7793C, Byte.MAX_VALUE, 3, 51, -100, 57, InterfaceC3877j.a.f7839k, 116, -59, -117, InterfaceC3877j.a.f7850p0, InterfaceC3877j.a.f7795D, InterfaceC3877j.a.f7866x0, 59, 19, -8, InterfaceC3877j.a.f7825d, ISO7816.INS_VERIFY_21, -14, 76, -105, FileViewProvider.FCP.FCPTAG_TOTAL_FILE_SIZE, -23, 5, ISO7816.SW1_63, InterfaceC3877j.a.f7855s, 22, -99, 51, 78, -26, 77, -52, -29, InterfaceC3877j.a.f7866x0, 42, InterfaceC3877j.a.f7867y, 20, 2, 116, 111, InterfaceC3877j.a.f7867y, 2, -78, InterfaceC3877j.a.f7839k, -54, ASN1.TAG_ApplPath, 115, 82, 50, InterfaceC3877j.a.f7790A0, InterfaceC3877j.a.f7853r, 96, 20, InterfaceC3877j.a.f7813U, FileViewProvider.FCP.FCPTAG_LCS, InterfaceC3877j.a.f7856s0, 90, InterfaceC3877j.a.f7797E, InterfaceC3877j.a.f7864w0, -33, InterfaceC3877j.a.f7823c, 12, -15, ISO7816.INS_DISABLE_VERIF_REQ, ISO7816.INS_MANAGE_SECURITY_ENVIRONMENT, FileViewProvider.FCP.FCPTAG_FILE_ID, -116, 69, -54, -103, InterfaceC3877j.a.f7825d, ISO7816.INS_GET_CHALLENGE, 26, 94, InterfaceC3877j.a.f7841l, -98, -11, InterfaceC3877j.a.f7801I, 89, 48, InterfaceC3877j.a.f7799G, -51, 107, InterfaceC3877j.a.f7808P, 12, 114, InterfaceC3877j.a.f7795D, 119, 49, -31, InterfaceC3877j.a.f7802J, 113, -99, 3, InterfaceC3877j.a.f7839k, ASN1.TAG_ApplIdentifier, InterfaceC3877j.a.f7843m, -38, InterfaceC3877j.a.f7845n, -25, -38, 41, 110, -25, 29, 49, InterfaceC3877j.a.f7790A0, InterfaceC3877j.a.f7867y, -91, 77, -11, InterfaceC3877j.a.f7839k, 114, -63, 118, -22, -5, ISO7816.INS_GET_CHALLENGE, 19, 22, InterfaceC3877j.a.f7789A, InterfaceC3877j.a.f7869z, 78, 28, InterfaceC3877j.a.f7824c0, InterfaceC3877j.a.f7798F, 2, 3, 1, 0, 1, InterfaceC3877j.a.f7833h, ISO7816.INS_VERIFY_21, 48, 31, 48, 29, 6, 3, 85, 29, 14, 4, 22, 4, 20, -41, -108, ISO7816.INS_VERIFY_21, -126, -103, 35, 115, InterfaceC3877j.a.f7853r, ISO7816.SW1_63, 110, -39, 110, FileViewProvider.FCP.FCPTAG_FILE_ID, FileViewProvider.FCP.FCPTAG_LCS, InterfaceC3877j.a.f7798F, 87, -103, 30, 12, ISO7816.INS_GET_DATA_CB, 48, 13, 6, 9, 42, ISO7816.INS_GENERAL_AUTHENTICATE_86, InterfaceC3877j.a.f7838j0, ISO7816.INS_GENERAL_AUTHENTICATE_86, -9, 13, 1, 1, 11, 5, 0, 3, -126, 1, 1, 0, 0, -117, 0, SecureStorageProvider.INS_DELETE_SS_ENTRY, 51, 26, -4, -15, 86, Byte.MAX_VALUE, 14, -101, -48, InterfaceC3877j.a.f7866x0, 115, ISO7816.INS_GET_DATA_CB, InterfaceC3877j.a.f7793C, -22, 4, InterfaceC3877j.a.f7853r, 49, 106, -15, -44, -116, -105, 19, 65, SecureStorageProvider.INS_CREATE_SS_ENTRY, 65, 92, 21, 51, Base64.f133528k, -21, InterfaceC3877j.a.f7789A, InterfaceC3877j.a.f7836i0, 91, InterfaceC3877j.a.f7832g0, 75, InterfaceC3877j.a.f7793C, -48, 102, 17, -120, -23, InterfaceC3877j.a.f7799G, 51, CommPackage.ETB, -104, 107, 65, ISO7816.INS_APPEND_RECORD, InterfaceC3877j.a.f7858t0, -6, 46, -44, ISO7816.INS_WRITE_RECORD, InterfaceC3877j.a.f7791B, -54, -55, 63, 77, -54, -11, -51, 27, -1, 114, 86, -80, 28, InterfaceC3877j.a.f7841l, 29, -20, 49, -8, 57, -7, ISO7816.INS_APPEND_RECORD, Base64.f133528k, -108, -6, InterfaceC3877j.a.f7808P, 113, 45, SecureStorageProvider.INS_CREATE_SS_ENTRY, InterfaceC3877j.a.f7833h, 19, ISO7816.INS_ENVELOPE_C2, InterfaceC3877j.a.f7841l, 106, 91, 96, -48, 90, -59, 46, 104, 111, InterfaceC3877j.a.f7843m, 51, -39, 40, ISO7816.INS_UPDATE_RECORD_DC, -113, 86, -92, 25, 30, 94, -13, -15, InterfaceC3877j.a.f7809Q, 59, -21, InterfaceC3877j.a.f7821b, 104, -50, -3, ISO7816.INS_GENERAL_AUTHENTICATE_87, InterfaceC3877j.a.f7839k, -43, Base64.f133528k, InterfaceC3877j.a.f7856s0, -3, 57, 69, 51, -3, -31, InterfaceC3877j.a.f7856s0, -12, 19, 77, InterfaceC3877j.a.f7855s, -120, InterfaceC3877j.a.f7866x0, 108, -63, -126, 46, -43, 14, InterfaceC3877j.a.f7810R, 21, InterfaceC3877j.a.f7824c0, 63, -104, -7, 113, 57, 100, -9, -12, -101, 107, -77, -64, 91, -104, ISO7816.INS_ENVELOPE_C3, 0, -7, InterfaceC3877j.a.f7793C, -19, 75, 12, 111, Byte.MAX_VALUE, -115, ISO7816.INS_WRITE_RECORD, -99, InterfaceC3877j.a.f7821b, InterfaceC3877j.a.f7833h, InterfaceC3877j.a.f7800H, ISO7816.INS_UPDATE_BINARY_D6, InterfaceC3877j.a.f7801I, ISO7816.INS_VERIFY_20, ASN1.TAG_ApplPath, ISO7816.INS_GENERATE_ASYMMETRIC_KEY_PAIR, InterfaceC3877j.a.f7858t0, InterfaceC3877j.a.f7809Q, 10, 19, -49, -44, 59, 21, 31, ISO7816.INS_ENVELOPE_C3, -59, 83, -14, 43, 73, InterfaceC3877j.a.f7843m, InterfaceC3877j.a.f7864w0, -58, ISO7816.INS_WRITE_RECORD, 46, 66, 41, -2, InterfaceC3877j.a.f7797E, -6, ISO7816.INS_UPDATE_BINARY_D6, 103, 8, 4, 89, 110, ISO7816.INS_GENERAL_AUTHENTICATE_86, 68, -86, 62, InterfaceC3877j.a.f7799G, 13, -117, 35, -52, -6, 106, -91, 91, ISO7816.INS_ENVELOPE_C2, InterfaceC3877j.a.f7810R, -26, -41, InterfaceC3877j.a.f7825d, 68, -102, -43, -29, 113, 43, -126, FileViewProvider.FCP.FCPTAG_TOTAL_FILE_SIZE, InterfaceC3877j.a.f7868y0, ISO7816.INS_WRITE_BINARY_D1, ISO7816.INS_APPEND_RECORD, ISO7816.INS_SEARCH_BINARY_A0, -2, 78, ISO7816.INS_RESET_RETRY_CTR, -92, -38, ISO7816.INS_GET_CHALLENGE, -102, 73, -105, InterfaceC3877j.a.f7801I, 5, InterfaceC3877j.a.f7849p, -7, 56};
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.sec.privacy.f.d$f */
    public static final class f {
        /* renamed from: a */
        public static byte[] m16908a(byte[] bArr) {
            try {
                return MessageDigest.getInstance("SHA-1").digest(bArr);
            } catch (Exception e11) {
                C5334d.m16883b(e11);
                return new byte[0];
            }
        }
    }

    /* renamed from: b */
    public static void m16883b(Throwable th2) {
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0041 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m16893c() throws Throwable {
        Throwable th2;
        ByteArrayInputStream byteArrayInputStream = null;
        try {
            try {
                ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(e.m16907a());
                try {
                    this.f15406c = CertificateFactory.getInstance(C27341e.f103031b).generateCertificate(byteArrayInputStream2).getPublicKey();
                    byteArrayInputStream2.close();
                } catch (Exception e11) {
                    e = e11;
                    byteArrayInputStream = byteArrayInputStream2;
                    try {
                        m16883b(e);
                        if (byteArrayInputStream != null) {
                            byteArrayInputStream.close();
                        }
                    } catch (Throwable th3) {
                        byteArrayInputStream2 = byteArrayInputStream;
                        th2 = th3;
                        ByteArrayInputStream byteArrayInputStream3 = byteArrayInputStream2;
                        th = th2;
                        byteArrayInputStream = byteArrayInputStream3;
                        if (byteArrayInputStream != null) {
                            try {
                                byteArrayInputStream.close();
                            } catch (Exception e12) {
                                m16883b(e12);
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th4) {
                    th2 = th4;
                    ByteArrayInputStream byteArrayInputStream32 = byteArrayInputStream2;
                    th = th2;
                    byteArrayInputStream = byteArrayInputStream32;
                    if (byteArrayInputStream != null) {
                    }
                    throw th;
                }
            } catch (Exception e13) {
                m16883b(e13);
            }
        } catch (Exception e14) {
            e = e14;
        } catch (Throwable th5) {
            th = th5;
            if (byteArrayInputStream != null) {
            }
            throw th;
        }
    }

    static {
        new String(b.m16897a(new byte[]{77, InterfaceC3877j.a.f7868y0, 65, InterfaceC3877j.a.f7866x0, 77, 84, 73, InterfaceC3877j.a.f7864w0, 77, 68, 73, Base64.f133528k}));
        new String(b.m16897a(new byte[]{90, InterfaceC3877j.a.f7836i0, 108, 106, 100, 87, 82, ISO7816.INS_MANAGE_CHANNEL, 89, 87, 73, Base64.f133528k}));
    }

    /* renamed from: b */
    public static String m16882b(Context context) {
        d dVarM16876a = m16876a(context);
        return dVarM16876a != null ? dVarM16876a.m16904a() : "";
    }

    /* renamed from: d */
    public static String m16885d(String str) {
        return new String(b.m16897a(str.getBytes()));
    }

    /* renamed from: e */
    public final String m16894e(String str) {
        return "0";
    }

    /* renamed from: f */
    public final String m16895f(String str) {
        try {
            return Settings.System.getString(this.f15405b.getContentResolver(), str);
        } catch (Exception e11) {
            m16883b(e11);
            return null;
        }
    }

    public C5334d(Context context) throws Throwable {
        this.f15405b = context.getApplicationContext();
        m16893c();
    }

    /* renamed from: a */
    public static String m16879a(byte[] bArr) {
        if (bArr != null) {
            String str = "";
            for (byte b11 : bArr) {
                String hexString = Integer.toHexString(b11 & 255);
                str = hexString.length() == 1 ? str + "0" + hexString : str + hexString;
            }
            return str.toLowerCase();
        }
        throw new IllegalArgumentException("Argument b ( byte array ) is null! ");
    }

    /* renamed from: b */
    public final boolean m16892b(String str) {
        return this.f15405b.checkPermission(str, Process.myPid(), Process.myUid()) == 0;
    }

    /* renamed from: b */
    public final d m16891b() {
        return d.m16902b(m16895f("com.baidu.deviceid"), m16895f("bd_setting_i"));
    }

    /* renamed from: a */
    public final String[] m16890a(Signature[] signatureArr) {
        int length = signatureArr.length;
        String[] strArr = new String[length];
        for (int i11 = 0; i11 < length; i11++) {
            strArr[i11] = m16879a(f.m16908a(signatureArr[i11].toByteArray()));
        }
        return strArr;
    }

    /* renamed from: a */
    public static byte[] m16881a(byte[] bArr, PublicKey publicKey) throws Exception {
        Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
        cipher.init(2, publicKey);
        return cipher.doFinal(bArr);
    }

    /* renamed from: c */
    public static String m16884c(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return "";
    }

    /* renamed from: a */
    public final List<c> m16887a(Intent intent, boolean z11) throws PackageManager.NameNotFoundException {
        byte[] bArrM16881a;
        ArrayList arrayList = new ArrayList();
        PackageManager packageManager = this.f15405b.getPackageManager();
        List<ResolveInfo> listQueryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent, 0);
        if (listQueryBroadcastReceivers != null) {
            for (ResolveInfo resolveInfo : listQueryBroadcastReceivers) {
                ActivityInfo activityInfo = resolveInfo.activityInfo;
                if (activityInfo != null && activityInfo.applicationInfo != null) {
                    try {
                        ActivityInfo activityInfo2 = resolveInfo.activityInfo;
                        Bundle bundle = packageManager.getReceiverInfo(new ComponentName(activityInfo2.packageName, activityInfo2.name), 128).metaData;
                        if (bundle != null) {
                            String string = bundle.getString("galaxy_data");
                            if (!TextUtils.isEmpty(string)) {
                                byte[] bArrM16897a = b.m16897a(string.getBytes("utf-8"));
                                JSONObject jSONObject = new JSONObject(new String(bArrM16897a));
                                c cVar = new c(null);
                                cVar.f15409c = jSONObject.getInt("priority");
                                cVar.f15407a = resolveInfo.activityInfo.applicationInfo;
                                if (this.f15405b.getPackageName().equals(resolveInfo.activityInfo.applicationInfo.packageName)) {
                                    cVar.f15408b = true;
                                }
                                if (z11) {
                                    String string2 = bundle.getString("galaxy_sf");
                                    if (!TextUtils.isEmpty(string2)) {
                                        PackageInfo packageInfo = packageManager.getPackageInfo(resolveInfo.activityInfo.applicationInfo.packageName, 64);
                                        JSONArray jSONArray = jSONObject.getJSONArray("sigs");
                                        int length = jSONArray.length();
                                        String[] strArr = new String[length];
                                        for (int i11 = 0; i11 < length; i11++) {
                                            strArr[i11] = jSONArray.getString(i11);
                                        }
                                        if (m16889a(strArr, m16890a(packageInfo.signatures)) && (bArrM16881a = m16881a(b.m16897a(string2.getBytes()), this.f15406c)) != null && Arrays.equals(bArrM16881a, f.m16908a(bArrM16897a))) {
                                            cVar.f15410d = true;
                                        }
                                    }
                                }
                                arrayList.add(cVar);
                            }
                        }
                    } catch (Exception e11) {
                        m16883b(e11);
                    }
                }
            }
        }
        Collections.sort(arrayList, new a(this));
        return arrayList;
    }

    /* renamed from: a */
    public final boolean m16889a(String[] strArr, String[] strArr2) {
        if (strArr == null || strArr2 == null || strArr.length != strArr2.length) {
            return false;
        }
        HashSet hashSet = new HashSet();
        for (String str : strArr) {
            hashSet.add(str);
        }
        HashSet hashSet2 = new HashSet();
        for (String str2 : strArr2) {
            hashSet2.add(str2);
        }
        return hashSet.equals(hashSet2);
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0040 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m16877a(File file) throws Throwable {
        FileReader fileReader;
        FileReader fileReader2 = null;
        try {
            fileReader = new FileReader(file);
            try {
                try {
                    char[] cArr = new char[8192];
                    CharArrayWriter charArrayWriter = new CharArrayWriter();
                    while (true) {
                        int i11 = fileReader.read(cArr);
                        if (i11 > 0) {
                            charArrayWriter.write(cArr, 0, i11);
                        } else {
                            String string = charArrayWriter.toString();
                            try {
                                fileReader.close();
                                return string;
                            } catch (Exception e11) {
                                m16883b(e11);
                                return string;
                            }
                        }
                    }
                } catch (Exception e12) {
                    e = e12;
                    m16883b(e);
                    if (fileReader != null) {
                        try {
                            fileReader.close();
                        } catch (Exception e13) {
                            m16883b(e13);
                        }
                    }
                    return null;
                }
            } catch (Throwable th2) {
                th = th2;
                fileReader2 = fileReader;
                if (fileReader2 != null) {
                    try {
                        fileReader2.close();
                    } catch (Exception e14) {
                        m16883b(e14);
                    }
                }
                throw th;
            }
        } catch (Exception e15) {
            e = e15;
            fileReader = null;
        } catch (Throwable th3) {
            th = th3;
            if (fileReader2 != null) {
            }
            throw th;
        }
    }

    /* renamed from: a */
    public static d m16876a(Context context) {
        return new C5334d(context).m16886a();
    }

    /* renamed from: a */
    public final d m16886a() throws PackageManager.NameNotFoundException {
        List<c> listM16887a = m16887a(new Intent("com.baidu.intent.action.GALAXY").setPackage(this.f15405b.getPackageName()), true);
        boolean z11 = false;
        if (listM16887a == null || listM16887a.size() == 0) {
            for (int i11 = 0; i11 < 3; i11++) {
            }
        } else {
            boolean z12 = listM16887a.get(0).f15410d;
            if (!z12) {
                for (int i12 = 0; i12 < 3; i12++) {
                }
            }
            z11 = z12;
        }
        File file = new File(this.f15405b.getFilesDir(), "libcuid.so");
        d dVarM16899a = file.exists() ? d.m16899a(m16884c(m16877a(file))) : null;
        if (dVarM16899a == null) {
            f15404a |= 16;
            List<c> listM16887a2 = m16887a(new Intent("com.baidu.intent.action.GALAXY"), z11);
            if (listM16887a2 != null) {
                File filesDir = this.f15405b.getFilesDir();
                String name = "files".equals(filesDir.getName()) ? "files" : filesDir.getName();
                for (c cVar : listM16887a2) {
                    if (!cVar.f15408b) {
                        File file2 = new File(new File(cVar.f15407a.dataDir, name), "libcuid.so");
                        if (file2.exists() && (dVarM16899a = d.m16899a(m16884c(m16877a(file2)))) != null) {
                            break;
                        }
                    }
                }
            }
        }
        if (dVarM16899a == null) {
            dVarM16899a = d.m16899a(m16884c(m16895f("com.baidu.deviceid.v2")));
        }
        boolean zM16892b = m16892b("android.permission.READ_EXTERNAL_STORAGE");
        if (dVarM16899a == null && zM16892b) {
            f15404a |= 2;
        }
        if (dVarM16899a == null) {
            f15404a |= 8;
            dVarM16899a = m16891b();
        }
        if (dVarM16899a == null && zM16892b) {
            f15404a |= 1;
            m16894e("");
        }
        m16888a(dVarM16899a);
        return dVarM16899a;
    }

    /* renamed from: a */
    public final boolean m16888a(d dVar) {
        if (dVar == null) {
            return false;
        }
        if (dVar.m16905b()) {
            dVar.f15412b = DeviceId.CUIDInfo.I_FIXED;
            return true;
        }
        if (!dVar.m16906c()) {
            return false;
        }
        dVar.f15412b = "0";
        return true;
    }
}
