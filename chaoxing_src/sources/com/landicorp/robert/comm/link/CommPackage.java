package com.landicorp.robert.comm.link;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class CommPackage {
    public static final byte ACK = 65;
    public static final int BIT_ETX_ERROR = -10;
    public static final int BIT_INVAILEDCHAR_ERROR = -7;
    public static final int BIT_INVALID_DATA = -11;
    public static final int BIT_LENGTH_ERROR = -6;
    public static final int BIT_LRC_ERROR = -9;
    public static final int BIT_STX_ERROR = -8;
    public static final byte CANCEL = 67;
    public static final byte[] COMMPACKTYPE = {65, 78, 68, 80, 67, 83, 77};
    public static final byte DATA = 68;
    public static final byte ETB = 23;
    public static final byte ETX = 3;
    public static final int FRAME_DATA_ERROR = -9;
    public static final int FRAME_ETX_ERROR = -5;
    public static final int FRAME_IGNORE_ERROR = -6;
    public static final int FRAME_LENGTH_ERROR = -2;
    public static final int FRAME_LRC_ERROR = -4;
    public static final int FRAME_NOT_OVER = -10;
    public static final int FRAME_NUMBER_ERROR = -7;
    public static final int FRAME_PROTOCOL_ERROR = -8;
    public static final int FRAME_REPEAT = -11;
    public static final int FRAME_STX_ERROR = -1;
    public static final int FRAME_SUCCESS = 0;
    public static final int FRAME_TYPE_ERROR = -3;
    public static final byte MESSAGE = 77;
    public static final byte NAK = 78;
    public static final byte PARAMATER = 80;
    public static final byte SHUTDOWN = 83;
    public static final byte STX = 2;
    private byte[] frameData;
    private byte frameETX;
    private byte frameLRC;
    private int frameLength;
    private short frameNumber;
    private byte frameSTX;
    private byte frameType;
    private int mError;
    private byte[] packData;

    public CommPackage() {
        this.frameSTX = (byte) 2;
        this.frameETX = (byte) 0;
        this.frameNumber = (short) 0;
        this.frameLength = 0;
        this.frameType = (byte) 0;
        this.frameLRC = (byte) 0;
        this.frameData = null;
        this.packData = null;
        this.mError = 0;
    }

    public static byte CalcLRC(byte[] bArr, int i11, int i12) {
        int i13 = i12 + i11;
        byte b11 = 0;
        while (i11 < bArr.length && i11 < i13) {
            b11 = (byte) (b11 ^ bArr[i11]);
            i11++;
        }
        return b11;
    }

    public int analyseCommData(byte[] bArr) {
        int i11 = 0;
        while (true) {
            if (i11 >= bArr.length) {
                i11 = -1;
                break;
            }
            if (bArr[i11] == 2) {
                break;
            }
            i11++;
        }
        if (i11 < 0) {
            return -1;
        }
        if (bArr.length >= i11 + 8) {
            int i12 = i11 + 1;
            this.frameSTX = bArr[i11];
            int i13 = i11 + 2;
            byte b11 = bArr[i12];
            this.frameType = b11;
            if (b11 != 65 && b11 != 78 && b11 != 68 && b11 != 80 && b11 != 67 && b11 != 83 && b11 != 77) {
                return -3;
            }
            short s11 = (short) ((bArr[i13] << 8) & 65280);
            this.frameNumber = s11;
            this.frameNumber = (short) (s11 | ((short) (bArr[i11 + 3] & 255)));
            int i14 = i11 + 5;
            short s12 = (short) ((bArr[i11 + 4] << 8) & 65280);
            this.frameLength = s12;
            int i15 = i11 + 6;
            int i16 = ((short) (bArr[i14] & 255)) | s12;
            this.frameLength = i16;
            if (i16 >= 0 && i16 + i15 + 2 <= bArr.length) {
                byte[] bArr2 = new byte[i16];
                this.frameData = bArr2;
                System.arraycopy(bArr, i15, bArr2, 0, i16);
                int i17 = this.frameLength;
                int i18 = i15 + i17;
                this.frameLRC = bArr[i18];
                byte b12 = bArr[i18 + 1];
                this.frameETX = b12;
                return b12 == 23 ? CalcLRC(bArr, i12, i17 + 6) == 0 ? -10 : -4 : b12 == 3 ? 0 : -5;
            }
        }
        return -2;
    }

    public int GetLastError() {
        return this.mError;
    }

    public byte[] createCommPack(byte[] bArr, byte b11, short s11, boolean z11) {
        this.frameType = b11;
        this.frameNumber = s11;
        if (bArr != null) {
            this.frameData = bArr;
            this.frameLength = (short) bArr.length;
        } else {
            this.frameData = null;
            this.frameLength = 0;
        }
        if (z11) {
            this.frameETX = (byte) 3;
        } else {
            this.frameETX = ETB;
        }
        byte b12 = (byte) (((byte) (b11 ^ ((s11 >> 8) & 255))) ^ (s11 & 255));
        int i11 = this.frameLength;
        byte b13 = (byte) (((byte) (b12 ^ ((i11 >> 8) & 255))) ^ (i11 & 255));
        this.frameLRC = b13;
        byte[] bArr2 = this.frameData;
        if (bArr2 != null) {
            this.frameLRC = (byte) (b13 ^ CalcLRC(bArr2, 0, bArr2.length));
        }
        int i12 = this.frameLength;
        byte[] bArr3 = new byte[i12 + 8];
        this.packData = bArr3;
        bArr3[0] = this.frameSTX;
        bArr3[1] = this.frameType;
        short s12 = this.frameNumber;
        bArr3[2] = (byte) ((s12 >> 8) & 255);
        bArr3[3] = (byte) (s12 & 255);
        bArr3[4] = (byte) ((i12 >> 8) & 255);
        bArr3[5] = (byte) (i12 & 255);
        byte[] bArr4 = this.frameData;
        int length = 6;
        if (bArr4 != null) {
            System.arraycopy(bArr4, 0, bArr3, 6, bArr4.length);
            length = 6 + this.frameData.length;
        }
        byte[] bArr5 = this.packData;
        bArr5[length] = this.frameLRC;
        bArr5[length + 1] = this.frameETX;
        return bArr5;
    }

    public byte getETX() {
        return this.frameETX;
    }

    public byte[] getFrameData() {
        return this.frameData;
    }

    public byte getFrameLRC() {
        return this.frameLRC;
    }

    public int getFrameLength() {
        return this.frameLength;
    }

    public short getFrameNumber() {
        return this.frameNumber;
    }

    public byte getFrameType() {
        return this.frameType;
    }

    public byte[] getPackData() {
        byte[] bArr;
        if (this.frameETX == 3 && (bArr = this.packData) != null && bArr.length >= 2) {
            bArr[bArr.length - 2] = getFrameLRC();
        }
        return this.packData;
    }

    public byte getSTX() {
        return this.frameSTX;
    }

    public byte[] rePackData() {
        return createCommPack(this.frameData, this.frameType, this.frameNumber, this.frameETX == 3);
    }

    public void setFrameData(byte[] bArr) {
        this.frameData = bArr;
        if (bArr != null) {
            this.frameLength = (short) bArr.length;
        }
    }

    public void setFrameLRC(byte b11) {
        this.frameLRC = b11;
    }

    public void setFrameType(byte b11) {
        this.frameType = b11;
    }

    public CommPackage(byte[] bArr, byte b11, short s11, boolean z11) {
        this.frameSTX = (byte) 2;
        this.frameETX = (byte) 0;
        this.frameNumber = (short) 0;
        this.frameLength = 0;
        this.frameType = (byte) 0;
        this.frameLRC = (byte) 0;
        this.frameData = null;
        this.packData = null;
        this.mError = 0;
        createCommPack(bArr, b11, s11, z11);
    }

    public CommPackage(byte[] bArr) {
        this.frameSTX = (byte) 2;
        this.frameETX = (byte) 0;
        this.frameNumber = (short) 0;
        this.frameLength = 0;
        this.frameType = (byte) 0;
        this.frameLRC = (byte) 0;
        this.frameData = null;
        this.packData = null;
        this.mError = 0;
        this.mError = analyseCommData(bArr);
    }
}
