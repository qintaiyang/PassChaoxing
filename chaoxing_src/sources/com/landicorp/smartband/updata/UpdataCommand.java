package com.landicorp.smartband.updata;

import android.util.Log;
import com.alibaba.fastjson2.InterfaceC3877j;
import com.landicorp.android.band.openmobileapi.FileViewProvider;
import com.landicorp.android.band.openmobileapi.SecureStorageProvider;
import com.landicorp.android.band.openmobileapi.service.security.arf.ASN1;
import com.landicorp.android.band.openmobileapi.util.ISO7816;
import com.landicorp.mpos.updata.TLV;
import com.landicorp.robert.comm.link.CommPackage;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import kotlin.p721io.encoding.Base64;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class UpdataCommand extends com.landicorp.mpos.updata.UpdataCommand {
    private static final String LOG_TAG = "UpdataCommand_1";
    static byte[] crc16_tab_h = {0, -63, FileViewProvider.FCP.FCPTAG_TOTAL_FILE_SIZE, InterfaceC3877j.a.f7832g0, 1, -64, Byte.MIN_VALUE, 65, 1, -64, Byte.MIN_VALUE, 65, 0, -63, FileViewProvider.FCP.FCPTAG_TOTAL_FILE_SIZE, InterfaceC3877j.a.f7832g0, 1, -64, Byte.MIN_VALUE, 65, 0, -63, FileViewProvider.FCP.FCPTAG_TOTAL_FILE_SIZE, InterfaceC3877j.a.f7832g0, 0, -63, FileViewProvider.FCP.FCPTAG_TOTAL_FILE_SIZE, InterfaceC3877j.a.f7832g0, 1, -64, Byte.MIN_VALUE, 65, 1, -64, Byte.MIN_VALUE, 65, 0, -63, FileViewProvider.FCP.FCPTAG_TOTAL_FILE_SIZE, InterfaceC3877j.a.f7832g0, 0, -63, FileViewProvider.FCP.FCPTAG_TOTAL_FILE_SIZE, InterfaceC3877j.a.f7832g0, 1, -64, Byte.MIN_VALUE, 65, 0, -63, FileViewProvider.FCP.FCPTAG_TOTAL_FILE_SIZE, InterfaceC3877j.a.f7832g0, 1, -64, Byte.MIN_VALUE, 65, 1, -64, Byte.MIN_VALUE, 65, 0, -63, FileViewProvider.FCP.FCPTAG_TOTAL_FILE_SIZE, InterfaceC3877j.a.f7832g0, 1, -64, Byte.MIN_VALUE, 65, 0, -63, FileViewProvider.FCP.FCPTAG_TOTAL_FILE_SIZE, InterfaceC3877j.a.f7832g0, 0, -63, FileViewProvider.FCP.FCPTAG_TOTAL_FILE_SIZE, InterfaceC3877j.a.f7832g0, 1, -64, Byte.MIN_VALUE, 65, 0, -63, FileViewProvider.FCP.FCPTAG_TOTAL_FILE_SIZE, InterfaceC3877j.a.f7832g0, 1, -64, Byte.MIN_VALUE, 65, 1, -64, Byte.MIN_VALUE, 65, 0, -63, FileViewProvider.FCP.FCPTAG_TOTAL_FILE_SIZE, InterfaceC3877j.a.f7832g0, 0, -63, FileViewProvider.FCP.FCPTAG_TOTAL_FILE_SIZE, InterfaceC3877j.a.f7832g0, 1, -64, Byte.MIN_VALUE, 65, 1, -64, Byte.MIN_VALUE, 65, 0, -63, FileViewProvider.FCP.FCPTAG_TOTAL_FILE_SIZE, InterfaceC3877j.a.f7832g0, 1, -64, Byte.MIN_VALUE, 65, 0, -63, FileViewProvider.FCP.FCPTAG_TOTAL_FILE_SIZE, InterfaceC3877j.a.f7832g0, 0, -63, FileViewProvider.FCP.FCPTAG_TOTAL_FILE_SIZE, InterfaceC3877j.a.f7832g0, 1, -64, Byte.MIN_VALUE, 65, 1, -64, Byte.MIN_VALUE, 65, 0, -63, FileViewProvider.FCP.FCPTAG_TOTAL_FILE_SIZE, InterfaceC3877j.a.f7832g0, 0, -63, FileViewProvider.FCP.FCPTAG_TOTAL_FILE_SIZE, InterfaceC3877j.a.f7832g0, 1, -64, Byte.MIN_VALUE, 65, 0, -63, FileViewProvider.FCP.FCPTAG_TOTAL_FILE_SIZE, InterfaceC3877j.a.f7832g0, 1, -64, Byte.MIN_VALUE, 65, 1, -64, Byte.MIN_VALUE, 65, 0, -63, FileViewProvider.FCP.FCPTAG_TOTAL_FILE_SIZE, InterfaceC3877j.a.f7832g0, 0, -63, FileViewProvider.FCP.FCPTAG_TOTAL_FILE_SIZE, InterfaceC3877j.a.f7832g0, 1, -64, Byte.MIN_VALUE, 65, 1, -64, Byte.MIN_VALUE, 65, 0, -63, FileViewProvider.FCP.FCPTAG_TOTAL_FILE_SIZE, InterfaceC3877j.a.f7832g0, 1, -64, Byte.MIN_VALUE, 65, 0, -63, FileViewProvider.FCP.FCPTAG_TOTAL_FILE_SIZE, InterfaceC3877j.a.f7832g0, 0, -63, FileViewProvider.FCP.FCPTAG_TOTAL_FILE_SIZE, InterfaceC3877j.a.f7832g0, 1, -64, Byte.MIN_VALUE, 65, 0, -63, FileViewProvider.FCP.FCPTAG_TOTAL_FILE_SIZE, InterfaceC3877j.a.f7832g0, 1, -64, Byte.MIN_VALUE, 65, 1, -64, Byte.MIN_VALUE, 65, 0, -63, FileViewProvider.FCP.FCPTAG_TOTAL_FILE_SIZE, InterfaceC3877j.a.f7832g0, 1, -64, Byte.MIN_VALUE, 65, 0, -63, FileViewProvider.FCP.FCPTAG_TOTAL_FILE_SIZE, InterfaceC3877j.a.f7832g0, 0, -63, FileViewProvider.FCP.FCPTAG_TOTAL_FILE_SIZE, InterfaceC3877j.a.f7832g0, 1, -64, Byte.MIN_VALUE, 65, 1, -64, Byte.MIN_VALUE, 65, 0, -63, FileViewProvider.FCP.FCPTAG_TOTAL_FILE_SIZE, InterfaceC3877j.a.f7832g0, 0, -63, FileViewProvider.FCP.FCPTAG_TOTAL_FILE_SIZE, InterfaceC3877j.a.f7832g0, 1, -64, Byte.MIN_VALUE, 65, 0, -63, FileViewProvider.FCP.FCPTAG_TOTAL_FILE_SIZE, InterfaceC3877j.a.f7832g0, 1, -64, Byte.MIN_VALUE, 65, 1, -64, Byte.MIN_VALUE, 65, 0, -63, FileViewProvider.FCP.FCPTAG_TOTAL_FILE_SIZE, InterfaceC3877j.a.f7832g0};
    static byte[] crc16_tab_l = {0, -64, -63, 1, ISO7816.INS_ENVELOPE_C3, 3, 2, ISO7816.INS_ENVELOPE_C2, -58, 6, 7, InterfaceC3877j.a.f7809Q, 5, -59, InterfaceC3877j.a.f7808P, 4, -52, 12, 13, -51, 15, -49, -50, 14, 10, -54, ISO7816.INS_GET_DATA_CB, 11, -55, 9, 8, InterfaceC3877j.a.f7810R, InterfaceC3877j.a.f7813U, 24, 25, -39, 27, ISO7816.INS_PUT_DATA_DB, -38, 26, 30, -34, -33, 31, ISO7816.INS_UPDATE_RECORD_DD, 29, 28, ISO7816.INS_UPDATE_RECORD_DC, 20, -44, -43, 21, -41, CommPackage.ETB, 22, ISO7816.INS_UPDATE_BINARY_D6, ISO7816.INS_WRITE_RECORD, 18, 19, -45, 17, ISO7816.INS_WRITE_BINARY_D1, -48, 16, InterfaceC3877j.a.f7822b0, 48, 49, -15, 51, -13, -14, 50, 54, -10, -9, 55, -11, 53, 52, -12, 60, -4, -3, Base64.f133528k, -1, 63, 62, -2, -6, 58, 59, -5, 57, -7, -8, 56, 40, -24, -23, 41, -21, 43, 42, -22, -18, 46, InterfaceC3877j.a.f7824c0, InterfaceC3877j.a.f7814V, 45, -19, -20, ISO7816.INS_RESET_RETRY_CTR, SecureStorageProvider.INS_DELETE_SS_ENTRY, ISO7816.INS_CHANGE_REF_DATA, 37, SecureStorageProvider.INS_DELETE_ALL_SS_ENTRIES, 39, -25, -26, ISO7816.INS_DISABLE_VERIF_REQ, ISO7816.INS_MANAGE_SECURITY_ENVIRONMENT, ISO7816.INS_APPEND_RECORD, -29, 35, -31, ISO7816.INS_VERIFY_21, ISO7816.INS_VERIFY_20, SecureStorageProvider.INS_CREATE_SS_ENTRY, ISO7816.INS_SEARCH_BINARY_A0, 96, ASN1.TAG_ApplTemplate, ISO7816.INS_SEARCH_BINARY_A1, ISO7816.SW1_63, InterfaceC3877j.a.f7833h, ISO7816.INS_SEARCH_RECORD, 98, 102, InterfaceC3877j.a.f7839k, InterfaceC3877j.a.f7841l, 103, -91, 101, 100, -92, 108, InterfaceC3877j.a.f7851q, InterfaceC3877j.a.f7853r, InterfaceC3877j.a.f7858t0, InterfaceC3877j.a.f7857t, 111, 110, InterfaceC3877j.a.f7855s, -86, 106, 107, InterfaceC3877j.a.f7849p, InterfaceC3877j.a.f7856s0, InterfaceC3877j.a.f7845n, InterfaceC3877j.a.f7843m, 104, InterfaceC3877j.a.f7864w0, InterfaceC3877j.a.f7793C, InterfaceC3877j.a.f7795D, InterfaceC3877j.a.f7866x0, InterfaceC3877j.a.f7798F, InterfaceC3877j.a.f7870z0, InterfaceC3877j.a.f7868y0, InterfaceC3877j.a.f7797E, InterfaceC3877j.a.f7801I, InterfaceC3877j.a.f7794C0, Byte.MAX_VALUE, InterfaceC3877j.a.f7802J, InterfaceC3877j.a.f7792B0, InterfaceC3877j.a.f7800H, InterfaceC3877j.a.f7799G, InterfaceC3877j.a.f7790A0, InterfaceC3877j.a.f7867y, 116, 117, InterfaceC3877j.a.f7869z, 119, InterfaceC3877j.a.f7791B, InterfaceC3877j.a.f7789A, 118, 114, -78, -77, 115, -79, 113, ISO7816.INS_MANAGE_CHANNEL, -80, 80, InterfaceC3877j.a.f7819a, InterfaceC3877j.a.f7821b, ASN1.TAG_ApplPath, InterfaceC3877j.a.f7825d, 83, 82, InterfaceC3877j.a.f7823c, -106, 86, 87, -105, 85, -107, -108, 84, -100, 92, 93, -99, 95, -97, -98, 94, 90, -102, -101, 91, -103, 89, 88, -104, -120, InterfaceC3877j.a.f7838j0, 73, -119, 75, -117, FileViewProvider.FCP.FCPTAG_LCS, InterfaceC3877j.a.f7850p0, 78, -114, -113, ASN1.TAG_ApplIdentifier, -115, 77, 76, -116, 68, ISO7816.INS_GET_CHALLENGE, -123, 69, ISO7816.INS_GENERAL_AUTHENTICATE_87, InterfaceC3877j.a.f7836i0, ISO7816.INS_GENERATE_ASYMMETRIC_KEY_PAIR, ISO7816.INS_GENERAL_AUTHENTICATE_86, -126, 66, 67, FileViewProvider.FCP.FCPTAG_FILE_ID, 65, FileViewProvider.FCP.FCPTAG_TOTAL_FILE_SIZE, Byte.MIN_VALUE, InterfaceC3877j.a.f7832g0};
    protected int m_writeAddressFlag;

    public UpdataCommand() {
        this.m_writeAddressFlag = 0;
    }

    public static int calcCrc16(byte[] bArr) {
        return calcCrc16(bArr, 0, bArr.length);
    }

    public static int hash32(byte[] bArr, int i11, int i12) {
        return 0;
    }

    public byte[] CMD_CompleteUpdate() {
        return new byte[]{-3, 3, 0, 0};
    }

    public byte[] CMD_CreatePack(byte[] bArr, int i11, int i12) {
        int length = bArr.length;
        byte[] bArr2 = new byte[length + 8];
        byte[] bArrLen2byte = len2byte((short) (bArr.length + 2));
        bArr2[0] = 76;
        bArr2[1] = 66;
        bArr2[2] = bArrLen2byte[0];
        bArr2[3] = bArrLen2byte[1];
        bArr2[4] = InterfaceC3877j.a.f7824c0;
        bArr2[5] = -1;
        System.arraycopy(bArr, i11, bArr2, 6, i12);
        bArr2[6 + i12] = 3;
        bArr2[i12 + 7] = CalcLRC(bArr2, 0, length + 7);
        return bArr2;
    }

    public byte[] CMD_LaunchUpdata(boolean z11, boolean z12) throws NoSuchAlgorithmException {
        Log.i(LOG_TAG, ">>> CMD_LaunchUpdata IsNeedReboot = " + z11 + " | IsSupportBreakpointTransmission = " + z12);
        byte[] bArr = this.m_firmwareReference;
        int iCalcCrc16 = calcCrc16(bArr, 0, bArr.length);
        byte[] bArrDigest = new byte[32];
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            messageDigest.update(this.m_firmwareReference);
            bArrDigest = messageDigest.digest();
            Log.i(LOG_TAG, "CRC16 = " + iCalcCrc16 + " | Hash32 = " + ((int) bArrDigest[0]) + "|" + ((int) bArrDigest[1]) + "|" + ((int) bArrDigest[2]));
        } catch (NoSuchAlgorithmException e11) {
            e11.printStackTrace();
            Log.e(LOG_TAG, "XXX CMD_LaunchUpdata calc SHA-256 failure.");
        }
        return CMD_LaunchUpdata(this.m_firmwareReference.length, iCalcCrc16, bArrDigest, z11, z12);
    }

    @Override // com.landicorp.mpos.updata.UpdataCommand
    public byte[] CMD_TransferData(byte[] bArr, int i11, int i12, int i13, boolean z11) {
        this.m_tlvCMDParser.EmptyTLVs();
        byte[] bArr2 = new byte[i12];
        System.arraycopy(bArr, i11, bArr2, 0, i12);
        TLV tlv = new TLV((short) -8381, i12, bArr2);
        TLV tlv2 = new TLV((short) -8380, 4, new byte[]{(byte) ((i13 >> 24) & 255), (byte) ((i13 >> 16) & 255), (byte) ((i13 >> 8) & 255), (byte) (i13 & 255)});
        this.m_tlvCMDParser.AddTLV(tlv);
        this.m_tlvCMDParser.AddTLV(tlv2);
        byte[] bArrToBuffer = this.m_tlvCMDParser.ToBuffer();
        int length = bArrToBuffer.length;
        byte[] bArr3 = new byte[length + 4];
        bArr3[0] = -3;
        bArr3[1] = 2;
        bArr3[2] = 0;
        bArr3[3] = 0;
        System.arraycopy(bArrToBuffer, 0, bArr3, 4, length);
        return bArr3;
    }

    public byte CalcLRC(byte[] bArr, int i11, int i12) {
        byte b11 = 0;
        while (i11 < i12) {
            b11 = (byte) (b11 ^ bArr[i11]);
            i11++;
        }
        return b11;
    }

    @Override // com.landicorp.mpos.updata.UpdataCommand
    public boolean RES_Parse(byte[] bArr, int i11, int i12) {
        if (i12 < 2) {
            return false;
        }
        short sMAKEWORD = TLV.MAKEWORD(bArr[1], bArr[0]);
        this.m_errorCode = sMAKEWORD;
        if (sMAKEWORD != this.RES_CODE_SUCCESS) {
            return true;
        }
        this.m_tlvRESParser.EmptyTLVs();
        int i13 = i12 - 2;
        return i13 <= 0 || this.m_tlvRESParser.AddTLV(bArr, 2, i13) > 0;
    }

    public static short byte2len(byte[] bArr, int i11, int i12) {
        if (bArr == null || i11 < 0 || i12 < 2) {
            return (short) 0;
        }
        byte b11 = bArr[i11];
        byte b12 = bArr[i11 + 1];
        return (short) ((((byte) (b11 / 16)) * 1000) + (((byte) (b11 % 16)) * 100) + (((byte) (b12 / 16)) * 10) + ((byte) (b12 % 16)));
    }

    public static int calcCrc16(byte[] bArr, int i11, int i12) {
        return calcCrc16(bArr, i11, i12, 65535);
    }

    public static byte[] len2byte(short s11) {
        return new byte[]{(byte) ((((byte) ((s11 / 1000) % 10)) * 16) + ((byte) ((s11 / 100) % 10))), (byte) ((((byte) ((s11 / 10) % 10)) * 16) + ((byte) (s11 % 10)))};
    }

    public void CMD_Reset(int i11, int i12) {
        this.m_firmwarePos = i11;
        this.m_writeAddressFlag = i12;
    }

    public byte[] RES_ParsePack(byte[] bArr, int i11, int i12) {
        if (i12 < 10) {
            return null;
        }
        int i13 = i11 + 1;
        if (bArr[i11] != 76) {
            return null;
        }
        int i14 = i11 + 2;
        if (bArr[i13] != 66) {
            return null;
        }
        short sByte2len = byte2len(bArr, i14, 2);
        int i15 = i11 + 5;
        if (bArr[i11 + 4] != 79) {
            return null;
        }
        byte b11 = bArr[i15];
        int i16 = i11 + 8;
        int i17 = sByte2len + 5;
        if (CalcLRC(bArr, 0, i17) != bArr[i17] || bArr[sByte2len + 4] != 3) {
            return null;
        }
        int i18 = sByte2len - 4;
        byte[] bArr2 = new byte[i18];
        System.arraycopy(bArr, i16, bArr2, 0, i18);
        return bArr2;
    }

    public UpdataCommand(byte[] bArr) {
        super(bArr);
        this.m_writeAddressFlag = 0;
    }

    public static int calcCrc16(byte[] bArr, int i11, int i12, int i13) {
        int i14 = (65280 & i13) >> 8;
        int i15 = i13 & 255;
        int i16 = 0;
        while (i16 < i12) {
            int i17 = (i15 ^ bArr[i11 + i16]) & 255;
            int i18 = i14 ^ crc16_tab_h[i17];
            i16++;
            i14 = crc16_tab_l[i17];
            i15 = i18;
        }
        return ((i14 & 255) << 8) | (i15 & 255);
    }

    public boolean RES_ParseResult(byte[] bArr, int i11, int i12) {
        byte[] bArrRES_ParsePack = RES_ParsePack(bArr, i11, i12);
        if (bArrRES_ParsePack == null) {
            return false;
        }
        return RES_Parse(bArrRES_ParsePack, 0, bArrRES_ParsePack.length);
    }

    public byte[] CMD_LaunchUpdata(int i11, int i12, byte[] bArr, boolean z11, boolean z12) {
        byte b11 = !z11 ? 1 : 0;
        byte b12 = !z12 ? 1 : 0;
        this.m_tlvCMDParser.EmptyTLVs();
        TLV tlv = new TLV((short) -8384, 4, new byte[]{(byte) ((i11 >> 24) & 255), (byte) ((i11 >> 16) & 255), (byte) ((i11 >> 8) & 255), (byte) (i11 & 255)});
        TLV tlv2 = new TLV((short) -8383, 2, new byte[]{(byte) ((i12 >> 8) & 255), (byte) (i12 & 255)});
        TLV tlv3 = new TLV((short) -8379, bArr.length, bArr);
        this.m_tlvCMDParser.AddTLV(tlv);
        this.m_tlvCMDParser.AddTLV(tlv2);
        this.m_tlvCMDParser.AddTLV(tlv3);
        byte[] bArrToBuffer = this.m_tlvCMDParser.ToBuffer();
        int length = bArrToBuffer.length;
        byte[] bArr2 = new byte[length + 4];
        bArr2[0] = -3;
        bArr2[1] = 1;
        bArr2[2] = b11;
        bArr2[3] = b12;
        System.arraycopy(bArrToBuffer, 0, bArr2, 4, length);
        return bArr2;
    }

    @Override // com.landicorp.mpos.updata.UpdataCommand
    public byte[] CMD_TransferData(int i11) {
        byte[] bArr = this.m_firmwareReference;
        int length = bArr.length;
        int i12 = this.m_firmwarePos;
        int i13 = length - i12;
        int i14 = i13 > i11 ? i11 : i13;
        boolean z11 = i13 <= i11;
        byte[] bArrCMD_TransferData = CMD_TransferData(bArr, i12, i14, this.m_writeAddressFlag, z11);
        this.m_firmwarePos += i14;
        this.m_writeAddressFlag++;
        if (z11) {
            this.m_firmwarePos = 0;
            this.m_writeAddressFlag = 0;
        }
        return bArrCMD_TransferData;
    }
}
