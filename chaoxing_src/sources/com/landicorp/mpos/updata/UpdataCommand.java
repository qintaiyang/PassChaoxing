package com.landicorp.mpos.updata;

import com.landicorp.android.band.openmobileapi.util.ISO7816;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class UpdataCommand {
    private static final String LOG_TAG = "UpdataCommand_0";
    protected int[] CRC32;
    public short RES_CODE_SUCCESS;
    protected boolean init;
    protected short m_errorCode;
    protected int m_firmwarePos;
    protected byte[] m_firmwareReference;
    protected TLVParser m_tlvCMDParser;
    protected TLVParser m_tlvRESParser;

    public UpdataCommand() {
        this.RES_CODE_SUCCESS = (short) -28672;
        this.m_tlvCMDParser = new TLVParser();
        this.m_tlvRESParser = new TLVParser();
        this.m_firmwareReference = null;
        this.m_firmwarePos = 0;
        this.CRC32 = new int[256];
        this.init = false;
        init_table();
    }

    public byte[] CMD_LaunchUpdata(int i11, int i12) {
        this.m_tlvCMDParser.EmptyTLVs();
        TLV tlv = new TLV((short) -8384, 4, new byte[]{(byte) ((i11 >> 24) & 255), (byte) ((i11 >> 16) & 255), (byte) ((i11 >> 8) & 255), (byte) (i11 & 255)});
        TLV tlv2 = new TLV((short) -8383, 4, new byte[]{(byte) ((i12 >> 24) & 255), (byte) ((i12 >> 16) & 255), (byte) ((i12 >> 8) & 255), (byte) (i12 & 255)});
        this.m_tlvCMDParser.AddTLV(tlv);
        this.m_tlvCMDParser.AddTLV(tlv2);
        byte[] bArrToBuffer = this.m_tlvCMDParser.ToBuffer();
        int length = bArrToBuffer.length;
        byte[] bArr = new byte[length + 7];
        bArr[0] = -1;
        bArr[1] = ISO7816.INS_SEARCH_BINARY_A0;
        bArr[2] = 0;
        bArr[3] = 0;
        bArr[4] = (byte) ((length >> 8) & 255);
        bArr[5] = (byte) (length & 255);
        System.arraycopy(bArrToBuffer, 0, bArr, 6, length);
        bArr[6 + length] = 0;
        return bArr;
    }

    public void CMD_Reset() {
        this.m_firmwarePos = 0;
    }

    public byte[] CMD_TransferData(byte[] bArr, int i11, int i12, int i13, boolean z11) {
        this.m_tlvCMDParser.EmptyTLVs();
        byte[] bArr2 = new byte[i12];
        System.arraycopy(bArr, i11, bArr2, 0, i12);
        TLV tlv = new TLV((short) -8381, i12, bArr2);
        TLV tlv2 = new TLV((short) -8380, 4, new byte[]{(byte) ((i13 >> 24) & 255), (byte) ((i13 >> 16) & 255), (byte) ((i13 >> 8) & 255), (byte) (i13 & 255)});
        int iCalcCRC32 = CalcCRC32(bArr, i11, i12);
        TLV tlv3 = new TLV((short) -8383, 4, new byte[]{(byte) ((iCalcCRC32 >> 24) & 255), (byte) ((iCalcCRC32 >> 16) & 255), (byte) ((iCalcCRC32 >> 8) & 255), (byte) (iCalcCRC32 & 255)});
        this.m_tlvCMDParser.AddTLV(tlv);
        this.m_tlvCMDParser.AddTLV(tlv2);
        this.m_tlvCMDParser.AddTLV(tlv3);
        byte[] bArrToBuffer = this.m_tlvCMDParser.ToBuffer();
        int length = bArrToBuffer.length;
        byte[] bArr3 = new byte[length + 7];
        bArr3[0] = -1;
        bArr3[1] = ISO7816.INS_SEARCH_BINARY_A0;
        bArr3[2] = 1;
        bArr3[3] = z11 ? (byte) 1 : (byte) 0;
        bArr3[4] = (byte) ((length >> 8) & 255);
        bArr3[5] = (byte) (length & 255);
        System.arraycopy(bArrToBuffer, 0, bArr3, 6, length);
        bArr3[6 + length] = 0;
        return bArr3;
    }

    public int CalcCRC32(byte[] bArr, int i11, int i12) {
        return TA_uiCalCRC32(-1, bArr, i11, i12);
    }

    public boolean RES_Parse(byte[] bArr, int i11, int i12) {
        if (i12 < 2) {
            return false;
        }
        int i13 = i11 + i12;
        short sMAKEWORD = TLV.MAKEWORD(bArr[i13 - 1], bArr[i13 - 2]);
        this.m_errorCode = sMAKEWORD;
        if (sMAKEWORD != this.RES_CODE_SUCCESS) {
            return true;
        }
        this.m_tlvRESParser.EmptyTLVs();
        int i14 = i12 - 2;
        return i14 <= 0 || this.m_tlvRESParser.AddTLV(bArr, 0, i14) > 0;
    }

    public int TA_uiCalCRC32(int i11, byte[] bArr, int i12, int i13) {
        if (i11 != -1) {
            i11 = ~i11;
        }
        if (!this.init) {
            init_table();
            this.init = true;
        }
        for (int i14 = 0; i14 < i13; i14++) {
            int i15 = ((byte) ((i11 & 255) ^ bArr[i14 + i12])) & 255;
            i11 = ((i11 >> 8) & 16777215) ^ this.CRC32[i15];
        }
        return ~i11;
    }

    public void init_table() {
        for (int i11 = 0; i11 < 256; i11++) {
            int i12 = i11;
            for (int i13 = 0; i13 < 8; i13++) {
                i12 = (i12 & 1) != 0 ? ((i12 >> 1) & Integer.MAX_VALUE) ^ (-306674912) : (i12 >> 1) & Integer.MAX_VALUE;
            }
            this.CRC32[i11] = i12;
        }
    }

    public short RES_ErrorCode() {
        return this.m_errorCode;
    }

    public TLV RES_GetTLV(short s11) {
        return this.m_tlvRESParser.GetTLV(s11);
    }

    public int RES_GetTLVCount() {
        return this.m_tlvRESParser.TLVsCount();
    }

    public boolean RES_IsSuccess() {
        return this.m_errorCode == this.RES_CODE_SUCCESS;
    }

    public UpdataCommand(byte[] bArr) {
        this.RES_CODE_SUCCESS = (short) -28672;
        this.m_tlvCMDParser = new TLVParser();
        this.m_tlvRESParser = new TLVParser();
        this.CRC32 = new int[256];
        this.init = false;
        this.m_firmwareReference = bArr;
        this.m_firmwarePos = 0;
        init_table();
    }

    public byte[] CMD_LaunchUpdata() {
        byte[] bArr = this.m_firmwareReference;
        return CMD_LaunchUpdata(this.m_firmwareReference.length, CalcCRC32(bArr, 0, bArr.length));
    }

    public byte[] CMD_TransferData(int i11) {
        byte[] bArr = this.m_firmwareReference;
        int length = bArr.length;
        int i12 = this.m_firmwarePos;
        int i13 = length - i12;
        int i14 = i13 > i11 ? i11 : i13;
        boolean z11 = i13 <= i11;
        byte[] bArrCMD_TransferData = CMD_TransferData(bArr, i12, i14, i12, z11);
        this.m_firmwarePos += i14;
        if (z11) {
            this.m_firmwarePos = 0;
        }
        return bArrCMD_TransferData;
    }
}
