package com.baidu.p121b.p122a;

import com.alibaba.fastjson2.InterfaceC3877j;
import com.landicorp.android.band.openmobileapi.FileViewProvider;
import com.landicorp.android.band.openmobileapi.SecureStorageProvider;
import com.landicorp.android.band.openmobileapi.service.security.arf.ASN1;
import com.landicorp.android.band.openmobileapi.util.ISO7816;
import com.landicorp.robert.comm.link.CommPackage;
import kotlin.p721io.encoding.Base64;

/* renamed from: com.baidu.b.a.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4576d {
    /* renamed from: a */
    public static byte[] m12376a() {
        return new byte[]{-8, 55, 15, 115, InterfaceC3877j.a.f7850p0, -108, InterfaceC3877j.a.f7810R, ISO7816.INS_PUT_DATA_DB, InterfaceC3877j.a.f7810R, -80, InterfaceC3877j.a.f7839k, 107, 115, -78, 65, 82, -59, 2, -104, 65, 10, 21, 19, InterfaceC3877j.a.f7795D, InterfaceC3877j.a.f7789A, 114, -100, 1, 29, InterfaceC3877j.a.f7801I, InterfaceC3877j.a.f7838j0, InterfaceC3877j.a.f7838j0};
    }

    /* renamed from: b */
    public static byte[] m12377b() {
        return new byte[]{-102, 65, -58, ASN1.TAG_ApplIdentifier, SecureStorageProvider.INS_DELETE_ALL_SS_ENTRIES, ISO7816.INS_GENERAL_AUTHENTICATE_86, 9, -80, 45, ASN1.TAG_ApplIdentifier, 37, -12, ISO7816.INS_GENERATE_ASYMMETRIC_KEY_PAIR, -80, InterfaceC3877j.a.f7823c, 30};
    }

    /* renamed from: c */
    public static byte[] m12378c() {
        return new byte[]{InterfaceC3877j.a.f7813U, -59, -7, 54, -86, 73, InterfaceC3877j.a.f7798F, InterfaceC3877j.a.f7864w0, 54, ISO7816.INS_GET_CHALLENGE, -45, FileViewProvider.FCP.FCPTAG_FILE_ID, InterfaceC3877j.a.f7864w0, ISO7816.INS_SEARCH_BINARY_A1, 68, ISO7816.INS_GENERATE_ASYMMETRIC_KEY_PAIR};
    }

    /* renamed from: d */
    public static byte[] m12379d() {
        return new byte[]{InterfaceC3877j.a.f7866x0, InterfaceC3877j.a.f7869z, -64, -117, SecureStorageProvider.INS_CREATE_SS_ENTRY, 4, -8, -19, -11, 84, -123, InterfaceC3877j.a.f7802J, -29, InterfaceC3877j.a.f7791B, CommPackage.ETB, Byte.MAX_VALUE, 52, -54, InterfaceC3877j.a.f7790A0, 29, 10, -105, -19, 73, 56, 100, 42, 41, -13, 25, InterfaceC3877j.a.f7867y, InterfaceC3877j.a.f7795D};
    }

    /* renamed from: e */
    public static byte[] m12380e() {
        return new byte[]{10, 28, ISO7816.INS_GET_DATA_CB, -126, 11, InterfaceC3877j.a.f7821b, 68, -11, SecureStorageProvider.INS_DELETE_SS_ENTRY, 101, ASN1.TAG_ApplPath, 41, 59, -1, 98, -58, -25, InterfaceC3877j.a.f7808P, -55, ISO7816.INS_GENERATE_ASYMMETRIC_KEY_PAIR, 66, 51, -63, -79, ISO7816.INS_SEARCH_BINARY_A0, 37, ISO7816.INS_GENERATE_ASYMMETRIC_KEY_PAIR, 7, 108, 59, -79, InterfaceC3877j.a.f7802J};
    }

    /* renamed from: f */
    public static byte[] m12381f() {
        return new byte[]{-14, -21, -20, -77, ISO7816.INS_VERIFY_20, 107, -63, ISO7816.INS_CHANGE_REF_DATA, -44, -86, 57, -31, 102, 90, 4, 13, 91, 22, 84, 30, -86, 4, -106, ISO7816.INS_ENVELOPE_C2, 49, 108, Base64.f133528k, 48, -101, 90, InterfaceC3877j.a.f7823c, 88};
    }

    /* renamed from: g */
    public static byte[] m12382g() {
        return new byte[]{InterfaceC3877j.a.f7795D, 92, InterfaceC3877j.a.f7832g0, ISO7816.INS_SEARCH_BINARY_A0, InterfaceC3877j.a.f7870z0, 89, 39, 119, -7, 115, 0, 56, 80, 20, 16, -64, -23, -79, SecureStorageProvider.INS_CREATE_SS_ENTRY, -55, 2, InterfaceC3877j.a.f7790A0, -48, InterfaceC3877j.a.f7822b0, 14, ISO7816.INS_SEARCH_BINARY_A1, ISO7816.INS_SEARCH_BINARY_A0, ISO7816.INS_SEARCH_BINARY_A0, InterfaceC3877j.a.f7810R, InterfaceC3877j.a.f7843m, -55, 63};
    }

    /* renamed from: h */
    public static byte[] m12383h() {
        return new byte[]{-101, -5, InterfaceC3877j.a.f7855s, ISO7816.INS_GENERAL_AUTHENTICATE_86, -10, 77, -50, InterfaceC3877j.a.f7843m, 27, -103, -100, 67, 98, 89, -44, -92, FileViewProvider.FCP.FCPTAG_FILE_ID, 65, InterfaceC3877j.a.f7855s, InterfaceC3877j.a.f7789A, 1, 92, -103, -116, InterfaceC3877j.a.f7850p0, InterfaceC3877j.a.f7808P, 73, 78, 77, ISO7816.INS_UPDATE_BINARY_D6, 107, InterfaceC3877j.a.f7825d};
    }
}
