package z70;

import com.alibaba.fastjson2.InterfaceC3877j;
import com.landicorp.android.band.openmobileapi.FileViewProvider;
import com.landicorp.android.band.openmobileapi.SecureStorageProvider;
import com.landicorp.android.band.openmobileapi.service.security.arf.ASN1;
import com.landicorp.android.band.openmobileapi.util.ISO7816;
import com.landicorp.robert.comm.link.CommPackage;
import java.lang.reflect.Array;
import kotlin.p721io.encoding.Base64;
import net.lingala.zip4j.exception.ZipException;
import p501d1.InterfaceC32369r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: z70.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C41889a {

    /* renamed from: g */
    public static final byte[] f151992g = {ISO7816.SW1_63, InterfaceC3877j.a.f7790A0, 119, InterfaceC3877j.a.f7870z0, -14, 107, 111, -59, 48, 1, 103, 43, -2, -41, InterfaceC3877j.a.f7849p, 118, -54, -126, -55, InterfaceC3877j.a.f7792B0, -6, 89, InterfaceC3877j.a.f7836i0, InterfaceC3877j.a.f7822b0, InterfaceC3877j.a.f7853r, -44, ISO7816.INS_SEARCH_RECORD, InterfaceC3877j.a.f7857t, -100, -92, 114, -64, InterfaceC3877j.a.f7791B, -3, InterfaceC3877j.a.f7825d, ISO7816.INS_DISABLE_VERIF_REQ, 54, 63, -9, -52, 52, -91, SecureStorageProvider.INS_DELETE_ALL_SS_ENTRIES, -15, 113, InterfaceC3877j.a.f7813U, 49, 21, 4, InterfaceC3877j.a.f7809Q, 35, ISO7816.INS_ENVELOPE_C3, 24, -106, 5, -102, 7, 18, Byte.MIN_VALUE, ISO7816.INS_APPEND_RECORD, -21, 39, -78, 117, 9, FileViewProvider.FCP.FCPTAG_FILE_ID, ISO7816.INS_RESET_RETRY_CTR, 26, 27, 110, 90, ISO7816.INS_SEARCH_BINARY_A0, 82, 59, ISO7816.INS_UPDATE_BINARY_D6, -77, 41, -29, InterfaceC3877j.a.f7824c0, ISO7816.INS_GET_CHALLENGE, 83, ISO7816.INS_WRITE_BINARY_D1, 0, -19, ISO7816.INS_VERIFY_20, -4, -79, 91, 106, ISO7816.INS_GET_DATA_CB, InterfaceC3877j.a.f7801I, 57, InterfaceC3877j.a.f7850p0, 76, 88, -49, -48, InterfaceC3877j.a.f7814V, -86, -5, 67, 77, 51, -123, 69, -7, 2, Byte.MAX_VALUE, 80, 60, -97, InterfaceC3877j.a.f7843m, ASN1.TAG_ApplPath, InterfaceC3877j.a.f7833h, InterfaceC3877j.a.f7832g0, -113, InterfaceC3877j.a.f7823c, -99, 56, -11, InterfaceC3877j.a.f7799G, InterfaceC3877j.a.f7789A, -38, ISO7816.INS_VERIFY_21, 16, -1, -13, ISO7816.INS_WRITE_RECORD, -51, 12, 19, -20, 95, -105, 68, CommPackage.ETB, InterfaceC3877j.a.f7808P, InterfaceC3877j.a.f7841l, InterfaceC3877j.a.f7794C0, Base64.f133528k, 100, 93, 25, 115, 96, FileViewProvider.FCP.FCPTAG_TOTAL_FILE_SIZE, ASN1.TAG_ApplIdentifier, ISO7816.INS_UPDATE_RECORD_DC, ISO7816.INS_MANAGE_SECURITY_ENVIRONMENT, 42, InterfaceC3877j.a.f7819a, -120, ISO7816.INS_GENERATE_ASYMMETRIC_KEY_PAIR, -18, InterfaceC3877j.a.f7793C, 20, -34, 94, 11, ISO7816.INS_PUT_DATA_DB, SecureStorageProvider.INS_CREATE_SS_ENTRY, 50, 58, 10, 73, 6, ISO7816.INS_CHANGE_REF_DATA, 92, ISO7816.INS_ENVELOPE_C2, -45, InterfaceC3877j.a.f7851q, 98, InterfaceC3877j.a.f7821b, -107, SecureStorageProvider.INS_DELETE_SS_ENTRY, InterfaceC3877j.a.f7866x0, -25, InterfaceC3877j.a.f7810R, 55, InterfaceC3877j.a.f7858t0, -115, -43, 78, InterfaceC3877j.a.f7845n, 108, 86, -12, -22, 101, InterfaceC3877j.a.f7868y0, InterfaceC3877j.a.f7855s, 8, InterfaceC3877j.a.f7797E, InterfaceC3877j.a.f7864w0, 37, 46, 28, InterfaceC3877j.a.f7839k, InterfaceC3877j.a.f7867y, -58, -24, ISO7816.INS_UPDATE_RECORD_DD, 116, 31, 75, InterfaceC3877j.a.f7800H, -117, FileViewProvider.FCP.FCPTAG_LCS, ISO7816.INS_MANAGE_CHANNEL, 62, InterfaceC3877j.a.f7869z, 102, InterfaceC3877j.a.f7838j0, 3, -10, 14, ASN1.TAG_ApplTemplate, 53, 87, InterfaceC3877j.a.f7795D, ISO7816.INS_GENERAL_AUTHENTICATE_86, -63, 29, -98, -31, -8, -104, 17, InterfaceC3877j.a.f7856s0, -39, -114, -108, -101, 30, ISO7816.INS_GENERAL_AUTHENTICATE_87, -23, -50, 85, 40, -33, -116, ISO7816.INS_SEARCH_BINARY_A1, -119, 13, InterfaceC3877j.a.f7802J, -26, 66, 104, 65, -103, 45, 15, -80, 84, InterfaceC3877j.a.f7798F, 22};

    /* renamed from: h */
    public static final int[] f151993h = {1, 2, 4, 8, 16, 32, 64, 128, 27, 54, 108, 216, InterfaceC32369r.f125179X0, 77, InterfaceC32369r.f125147H0, 47, 94, 188, 99, 198, InterfaceC32369r.f125141E0, 53, 106, 212, InterfaceC32369r.f125201f1, 125, 250, 239, 197, 145};

    /* renamed from: i */
    public static final int[] f151994i = {-1520213050, -2072216328, -1720223762, -1921287178, 234025727, -1117033514, -1318096930, 1422247313, 1345335392, 50397442, -1452841010, 2099981142, 436141799, 1658312629, -424957107, -1703512340, 1170918031, -1652391393, 1086966153, -2021818886, 368769775, -346465870, -918075506, 200339707, -324162239, 1742001331, -39673249, -357585083, -1080255453, -140204973, -1770884380, 1539358875, -1028147339, 486407649, -1366060227, 1780885068, 1513502316, 1094664062, 49805301, 1338821763, 1546925160, -190470831, 887481809, 150073849, -1821281822, 1943591083, 1395732834, 1058346282, 201589768, 1388824469, 1696801606, 1589887901, 672667696, -1583966665, 251987210, -1248159185, 151455502, 907153956, -1686077413, 1038279391, 652995533, 1764173646, -843926913, -1619692054, 453576978, -1635548387, 1949051992, 773462580, 756751158, -1301385508, -296068428, -73359269, -162377052, 1295727478, 1641469623, -827083907, 2066295122, 1055122397, 1898917726, -1752923117, -179088474, 1758581177, 0, 753790401, 1612718144, 536673507, -927878791, -312779850, -1100322092, 1187761037, -641810841, 1262041458, -565556588, -733197160, -396863312, 1255133061, 1808847035, 720367557, -441800113, 385612781, -985447546, -682799718, 1429418854, -1803188975, -817543798, 284817897, 100794884, -2122350594, -263171936, 1144798328, -1163944155, -475486133, -212774494, -22830243, -1069531008, -1970303227, -1382903233, -1130521311, 1211644016, 83228145, -541279133, -1044990345, 1977277103, 1663115586, 806359072, 452984805, 250868733, 1842533055, 1288555905, 336333848, 890442534, 804056259, -513843266, -1567123659, -867941240, 957814574, 1472513171, -223893675, -2105639172, 1195195770, -1402706744, -413311558, 723065138, -1787595802, -1604296512, -1736343271, -783331426, 2145180835, 1713513028, 2116692564, -1416589253, -2088204277, -901364084, 703524551, -742868885, 1007948840, 2044649127, -497131844, 487262998, 1994120109, 1004593371, 1446130276, 1312438900, 503974420, -615954030, 168166924, 1814307912, -463709000, 1573044895, 1859376061, -273896381, -1503501628, -1466855111, -1533700815, 937747667, -1954973198, 854058965, 1137232011, 1496790894, -1217565222, -1936880383, 1691735473, -766620004, -525751991, -1267962664, -95005012, 133494003, 636152527, -1352309302, -1904575756, -374428089, 403179536, -709182865, -2005370640, 1864705354, 1915629148, 605822008, -240736681, -944458637, 1371981463, 602466507, 2094914977, -1670089496, 555687742, -582268010, -591544991, -2037675251, -2054518257, -1871679264, 1111375484, -994724495, -1436129588, -666351472, 84083462, 32962295, 302911004, -1553899070, 1597322602, -111716434, -793134743, -1853454825, 1489093017, 656219450, -1180787161, 954327513, 335083755, -1281845205, 856756514, -1150719534, 1893325225, -1987146233, -1483434957, -1231316179, 572399164, -1836611819, 552200649, 1238290055, -11184726, 2015897680, 2061492133, -1886614525, -123625127, -2138470135, 386731290, -624967835, 837215959, -968736124, -1201116976, -1019133566, -1332111063, 1999449434, 286199582, -877612933, -61582168, -692339859, 974525996};

    /* renamed from: a */
    public int f151995a;

    /* renamed from: b */
    public int[][] f151996b = null;

    /* renamed from: c */
    public int f151997c;

    /* renamed from: d */
    public int f151998d;

    /* renamed from: e */
    public int f151999e;

    /* renamed from: f */
    public int f152000f;

    /* renamed from: b */
    public final int[][] m169338b(byte[] bArr) throws ZipException {
        int length = bArr.length / 4;
        if ((length != 4 && length != 6 && length != 8) || length * 4 != bArr.length) {
            throw new ZipException("invalid key length (not 128/192/256)");
        }
        this.f151995a = length + 6;
        int i11 = 0;
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, length + 7, 4);
        int i12 = 0;
        while (i11 < bArr.length) {
            iArr[i12 >> 2][i12 & 3] = (bArr[i11] & 255) | ((bArr[i11 + 1] & 255) << 8) | ((bArr[i11 + 2] & 255) << 16) | (bArr[i11 + 3] << 24);
            i11 += 4;
            i12++;
        }
        int i13 = (this.f151995a + 1) << 2;
        for (int i14 = length; i14 < i13; i14++) {
            int i15 = i14 - 1;
            int iM169345i = iArr[i15 >> 2][i15 & 3];
            int i16 = i14 % length;
            if (i16 == 0) {
                iM169345i = m169345i(m169342f(iM169345i, 8)) ^ f151993h[(i14 / length) - 1];
            } else if (length > 6 && i16 == 4) {
                iM169345i = m169345i(iM169345i);
            }
            int i17 = i14 - length;
            iArr[i14 >> 2][i14 & 3] = iM169345i ^ iArr[i17 >> 2][i17 & 3];
        }
        return iArr;
    }

    /* renamed from: e */
    public int m169341e(byte[] bArr, byte[] bArr2) throws ZipException {
        return m169340d(bArr, 0, bArr2, 0);
    }

    /* renamed from: a */
    public final void m169337a(int[][] iArr) {
        int i11 = this.f151997c;
        char c11 = 0;
        int[] iArr2 = iArr[0];
        this.f151997c = i11 ^ iArr2[0];
        this.f151998d ^= iArr2[1];
        this.f151999e ^= iArr2[2];
        this.f152000f ^= iArr2[3];
        int i12 = 1;
        while (i12 < this.f151995a - 1) {
            int[] iArr3 = f151994i;
            int iM169342f = (((iArr3[this.f151997c & 255] ^ m169342f(iArr3[(this.f151998d >> 8) & 255], 24)) ^ m169342f(iArr3[(this.f151999e >> 16) & 255], 16)) ^ m169342f(iArr3[(this.f152000f >> 24) & 255], 8)) ^ iArr[i12][c11];
            int iM169342f2 = (((iArr3[this.f151998d & 255] ^ m169342f(iArr3[(this.f151999e >> 8) & 255], 24)) ^ m169342f(iArr3[(this.f152000f >> 16) & 255], 16)) ^ m169342f(iArr3[(this.f151997c >> 24) & 255], 8)) ^ iArr[i12][1];
            int iM169342f3 = (((iArr3[this.f151999e & 255] ^ m169342f(iArr3[(this.f152000f >> 8) & 255], 24)) ^ m169342f(iArr3[(this.f151997c >> 16) & 255], 16)) ^ m169342f(iArr3[(this.f151998d >> 24) & 255], 8)) ^ iArr[i12][2];
            int i13 = i12 + 1;
            int iM169342f4 = (((iArr3[this.f152000f & 255] ^ m169342f(iArr3[(this.f151997c >> 8) & 255], 24)) ^ m169342f(iArr3[(this.f151998d >> 16) & 255], 16)) ^ m169342f(iArr3[(this.f151999e >> 24) & 255], 8)) ^ iArr[i12][3];
            this.f151997c = (((m169342f(iArr3[(iM169342f2 >> 8) & 255], 24) ^ iArr3[iM169342f & 255]) ^ m169342f(iArr3[(iM169342f3 >> 16) & 255], 16)) ^ m169342f(iArr3[(iM169342f4 >> 24) & 255], 8)) ^ iArr[i13][0];
            this.f151998d = (((iArr3[iM169342f2 & 255] ^ m169342f(iArr3[(iM169342f3 >> 8) & 255], 24)) ^ m169342f(iArr3[(iM169342f4 >> 16) & 255], 16)) ^ m169342f(iArr3[(iM169342f >> 24) & 255], 8)) ^ iArr[i13][1];
            this.f151999e = (((iArr3[iM169342f3 & 255] ^ m169342f(iArr3[(iM169342f4 >> 8) & 255], 24)) ^ m169342f(iArr3[(iM169342f >> 16) & 255], 16)) ^ m169342f(iArr3[(iM169342f2 >> 24) & 255], 8)) ^ iArr[i13][2];
            i12 += 2;
            this.f152000f = (((iArr3[iM169342f4 & 255] ^ m169342f(iArr3[(iM169342f >> 8) & 255], 24)) ^ m169342f(iArr3[(iM169342f2 >> 16) & 255], 16)) ^ m169342f(iArr3[(iM169342f3 >> 24) & 255], 8)) ^ iArr[i13][3];
            c11 = 0;
        }
        int[] iArr4 = f151994i;
        int iM169342f5 = (((iArr4[this.f151997c & 255] ^ m169342f(iArr4[(this.f151998d >> 8) & 255], 24)) ^ m169342f(iArr4[(this.f151999e >> 16) & 255], 16)) ^ m169342f(iArr4[(this.f152000f >> 24) & 255], 8)) ^ iArr[i12][0];
        int iM169342f6 = (((iArr4[this.f151998d & 255] ^ m169342f(iArr4[(this.f151999e >> 8) & 255], 24)) ^ m169342f(iArr4[(this.f152000f >> 16) & 255], 16)) ^ m169342f(iArr4[(this.f151997c >> 24) & 255], 8)) ^ iArr[i12][1];
        int iM169342f7 = (((iArr4[this.f151999e & 255] ^ m169342f(iArr4[(this.f152000f >> 8) & 255], 24)) ^ m169342f(iArr4[(this.f151997c >> 16) & 255], 16)) ^ m169342f(iArr4[(this.f151998d >> 24) & 255], 8)) ^ iArr[i12][2];
        int i14 = i12 + 1;
        int iM169342f8 = iArr[i12][3] ^ (m169342f(iArr4[(this.f151999e >> 24) & 255], 8) ^ ((iArr4[this.f152000f & 255] ^ m169342f(iArr4[(this.f151997c >> 8) & 255], 24)) ^ m169342f(iArr4[(this.f151998d >> 16) & 255], 16)));
        byte[] bArr = f151992g;
        int i15 = (((bArr[iM169342f5 & 255] & 255) ^ ((bArr[(iM169342f6 >> 8) & 255] & 255) << 8)) ^ ((bArr[(iM169342f7 >> 16) & 255] & 255) << 16)) ^ (bArr[(iM169342f8 >> 24) & 255] << 24);
        int[] iArr5 = iArr[i14];
        this.f151997c = i15 ^ iArr5[0];
        this.f151998d = iArr5[1] ^ ((((bArr[iM169342f6 & 255] & 255) ^ ((bArr[(iM169342f7 >> 8) & 255] & 255) << 8)) ^ ((bArr[(iM169342f8 >> 16) & 255] & 255) << 16)) ^ (bArr[(iM169342f5 >> 24) & 255] << 24));
        this.f151999e = ((((bArr[iM169342f7 & 255] & 255) ^ ((bArr[(iM169342f8 >> 8) & 255] & 255) << 8)) ^ ((bArr[(iM169342f5 >> 16) & 255] & 255) << 16)) ^ (bArr[(iM169342f6 >> 24) & 255] << 24)) ^ iArr5[2];
        this.f152000f = ((((bArr[iM169342f8 & 255] & 255) ^ ((bArr[(iM169342f5 >> 8) & 255] & 255) << 8)) ^ ((bArr[(iM169342f6 >> 16) & 255] & 255) << 16)) ^ (bArr[(iM169342f7 >> 24) & 255] << 24)) ^ iArr5[3];
    }

    /* renamed from: d */
    public int m169340d(byte[] bArr, int i11, byte[] bArr2, int i12) throws ZipException {
        if (this.f151996b == null) {
            throw new ZipException("AES engine not initialised");
        }
        if (i11 + 16 > bArr.length) {
            throw new ZipException("input buffer too short");
        }
        if (i12 + 16 > bArr2.length) {
            throw new ZipException("output buffer too short");
        }
        m169343g(bArr, i11);
        m169337a(this.f151996b);
        m169344h(bArr2, i12);
        return 16;
    }

    /* renamed from: f */
    public final int m169342f(int i11, int i12) {
        return (i11 << (-i12)) | (i11 >>> i12);
    }

    /* renamed from: g */
    public final void m169343g(byte[] bArr, int i11) {
        int i12 = bArr[i11] & 255;
        this.f151997c = i12;
        int i13 = ((bArr[i11 + 1] & 255) << 8) | i12;
        this.f151997c = i13;
        int i14 = i13 | ((bArr[i11 + 2] & 255) << 16);
        this.f151997c = i14;
        this.f151997c = i14 | (bArr[i11 + 3] << 24);
        int i15 = bArr[i11 + 4] & 255;
        this.f151998d = i15;
        int i16 = ((bArr[i11 + 5] & 255) << 8) | i15;
        this.f151998d = i16;
        int i17 = i16 | ((bArr[i11 + 6] & 255) << 16);
        this.f151998d = i17;
        this.f151998d = i17 | (bArr[i11 + 7] << 24);
        int i18 = bArr[i11 + 8] & 255;
        this.f151999e = i18;
        int i19 = ((bArr[i11 + 9] & 255) << 8) | i18;
        this.f151999e = i19;
        int i21 = i19 | ((bArr[i11 + 10] & 255) << 16);
        this.f151999e = i21;
        this.f151999e = i21 | (bArr[i11 + 11] << 24);
        int i22 = bArr[i11 + 12] & 255;
        this.f152000f = i22;
        int i23 = ((bArr[i11 + 13] & 255) << 8) | i22;
        this.f152000f = i23;
        int i24 = i23 | ((bArr[i11 + 14] & 255) << 16);
        this.f152000f = i24;
        this.f152000f = (bArr[i11 + 15] << 24) | i24;
    }

    /* renamed from: h */
    public final void m169344h(byte[] bArr, int i11) {
        int i12 = this.f151997c;
        bArr[i11] = (byte) i12;
        bArr[i11 + 1] = (byte) (i12 >> 8);
        bArr[i11 + 2] = (byte) (i12 >> 16);
        bArr[i11 + 3] = (byte) (i12 >> 24);
        int i13 = this.f151998d;
        bArr[i11 + 4] = (byte) i13;
        bArr[i11 + 5] = (byte) (i13 >> 8);
        bArr[i11 + 6] = (byte) (i13 >> 16);
        bArr[i11 + 7] = (byte) (i13 >> 24);
        int i14 = this.f151999e;
        bArr[i11 + 8] = (byte) i14;
        bArr[i11 + 9] = (byte) (i14 >> 8);
        bArr[i11 + 10] = (byte) (i14 >> 16);
        bArr[i11 + 11] = (byte) (i14 >> 24);
        int i15 = this.f152000f;
        bArr[i11 + 12] = (byte) i15;
        bArr[i11 + 13] = (byte) (i15 >> 8);
        bArr[i11 + 14] = (byte) (i15 >> 16);
        bArr[i11 + 15] = (byte) (i15 >> 24);
    }

    /* renamed from: i */
    public final int m169345i(int i11) {
        byte[] bArr = f151992g;
        return (bArr[(i11 >> 24) & 255] << 24) | (bArr[i11 & 255] & 255) | ((bArr[(i11 >> 8) & 255] & 255) << 8) | ((bArr[(i11 >> 16) & 255] & 255) << 16);
    }

    public C41889a(byte[] bArr) throws ZipException {
        m169339c(bArr);
    }

    /* renamed from: c */
    public final void m169339c(byte[] bArr) throws ZipException {
        this.f151996b = m169338b(bArr);
    }
}
