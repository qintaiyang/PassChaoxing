package com.landicorp.android.band.openmobileapi.util;

import com.alibaba.fastjson2.InterfaceC3877j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class CommandApdu {
    private byte mCla;
    private byte[] mData;
    private byte mIns;
    private Integer mLe;
    private byte mP1;
    private byte mP2;

    private CommandApdu() {
    }

    private void setCla(byte b11) throws IllegalArgumentException {
        if (b11 != -1) {
            this.mCla = b11;
            return;
        }
        throw new IllegalArgumentException("Invalid value of CLA (" + Integer.toHexString(b11) + ")");
    }

    public CommandApdu(byte b11, byte b12, byte b13, byte b14) throws IllegalArgumentException {
        setCla(b11);
        setIns(b12);
        setP1(b13);
        setP2(b14);
    }

    private void setData(byte[] bArr) throws IllegalArgumentException {
        if (bArr == null) {
            throw new IllegalArgumentException("Data must not be null.");
        }
        if (bArr.length > 65535) {
            throw new IllegalArgumentException("Data too long.");
        }
        if (bArr.length == 0) {
            throw new IllegalArgumentException("Data must not be empty.");
        }
        byte[] bArr2 = new byte[bArr.length];
        this.mData = bArr2;
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
    }

    private void setIns(byte b11) throws IllegalArgumentException {
        int i11 = b11 & InterfaceC3877j.a.f7822b0;
        if (i11 != 96 && i11 != 144) {
            this.mIns = b11;
            return;
        }
        throw new IllegalArgumentException("Invalid value of INS (" + Integer.toHexString(b11) + "). 0x6X and 0x9X are not valid values");
    }

    private void setLe(int i11) throws IllegalArgumentException {
        if (i11 >= 0 && i11 <= 65536) {
            this.mLe = Integer.valueOf(i11);
            return;
        }
        throw new IllegalArgumentException("Invalid value for le parameter (" + i11 + ").");
    }

    private void setP1(byte b11) {
        this.mP1 = b11;
    }

    private void setP2(byte b11) {
        this.mP2 = b11;
    }

    public CommandApdu cloneWithLe(int i11) {
        byte[] bArr = this.mData;
        return bArr == null ? new CommandApdu(this.mCla, this.mIns, this.mP1, this.mP2, (byte) i11) : new CommandApdu(this.mCla, this.mIns, this.mP1, this.mP2, bArr, (byte) i11);
    }

    public boolean isExtendedLength() {
        Integer num = this.mLe;
        if (num != null && num.intValue() > 256) {
            return true;
        }
        byte[] bArr = this.mData;
        return bArr != null && bArr.length > 255;
    }

    public byte[] toByteArray() {
        Integer num;
        Integer num2;
        if (!isExtendedLength()) {
            byte[] bArr = this.mData;
            if (bArr == null && this.mLe == null) {
                return new byte[]{this.mCla, this.mIns, this.mP1, this.mP2};
            }
            if (bArr == null && (num2 = this.mLe) != null) {
                return new byte[]{this.mCla, this.mIns, this.mP1, this.mP2, (byte) (num2.intValue() & 255)};
            }
            if (bArr != null && this.mLe == null) {
                byte[] bArr2 = new byte[bArr.length + 5];
                bArr2[0] = this.mCla;
                bArr2[1] = this.mIns;
                bArr2[2] = this.mP1;
                bArr2[3] = this.mP2;
                bArr2[4] = (byte) (bArr.length & 255);
                System.arraycopy(bArr, 0, bArr2, 5, bArr.length);
                return bArr2;
            }
            int length = bArr.length;
            byte[] bArr3 = new byte[length + 6];
            bArr3[0] = this.mCla;
            bArr3[1] = this.mIns;
            bArr3[2] = this.mP1;
            bArr3[3] = this.mP2;
            bArr3[4] = (byte) (bArr.length & 255);
            System.arraycopy(bArr, 0, bArr3, 5, bArr.length);
            bArr3[length + 5] = (byte) (this.mLe.intValue() & 255);
            return bArr3;
        }
        byte[] bArr4 = this.mData;
        if (bArr4 == null && (num = this.mLe) != null) {
            return new byte[]{this.mCla, this.mIns, this.mP1, this.mP2, 0, (byte) ((num.intValue() >> 8) & 255), (byte) (this.mLe.intValue() & 255)};
        }
        if (bArr4 != null && this.mLe == null) {
            byte[] bArr5 = new byte[bArr4.length + 7];
            bArr5[0] = this.mCla;
            bArr5[1] = this.mIns;
            bArr5[2] = this.mP1;
            bArr5[3] = this.mP2;
            bArr5[4] = 0;
            bArr5[5] = (byte) ((bArr4.length >> 8) & 255);
            bArr5[6] = (byte) (bArr4.length & 255);
            System.arraycopy(bArr4, 0, bArr5, 7, bArr4.length);
            return bArr5;
        }
        int length2 = bArr4.length;
        byte[] bArr6 = new byte[length2 + 9];
        bArr6[0] = this.mCla;
        bArr6[1] = this.mIns;
        bArr6[2] = this.mP1;
        bArr6[3] = this.mP2;
        bArr6[4] = 0;
        bArr6[5] = (byte) ((bArr4.length >> 8) & 255);
        bArr6[6] = (byte) (bArr4.length & 255);
        System.arraycopy(bArr4, 0, bArr6, 7, bArr4.length);
        bArr6[length2 + 7] = (byte) ((this.mLe.intValue() >> 8) & 255);
        bArr6[length2 + 8] = (byte) (this.mLe.intValue() & 255);
        return bArr6;
    }

    public CommandApdu(byte b11, byte b12, byte b13, byte b14, int i11) throws IllegalArgumentException {
        setCla(b11);
        setIns(b12);
        setP1(b13);
        setP2(b14);
        setLe(i11);
    }

    public CommandApdu(byte b11, byte b12, byte b13, byte b14, byte[] bArr) throws IllegalArgumentException {
        setCla(b11);
        setIns(b12);
        setP1(b13);
        setP2(b14);
        setData(bArr);
    }

    public CommandApdu(byte b11, byte b12, byte b13, byte b14, byte[] bArr, int i11) throws IllegalArgumentException {
        setCla(b11);
        setIns(b12);
        setP1(b13);
        setP2(b14);
        setData(bArr);
        setLe(i11);
    }

    public CommandApdu(byte[] bArr) throws IllegalArgumentException {
        if (bArr.length >= 4) {
            setCla(bArr[0]);
            setIns(bArr[1]);
            setP1(bArr[2]);
            setP2(bArr[3]);
            if (bArr.length != 4) {
                if (bArr.length == 5) {
                    setLe(bArr[4] & 255);
                    return;
                }
                int i11 = bArr[4];
                if (i11 != 0) {
                    int i12 = i11 & 255;
                    if (i12 != 0) {
                        if (bArr.length != i12 + 5) {
                            if (bArr.length == i12 + 6) {
                                setLe(bArr[bArr.length - 1] & 255);
                            } else {
                                throw new IllegalArgumentException("Unexpected value of Lc (" + i12 + ")");
                            }
                        }
                        byte[] bArr2 = new byte[i12];
                        this.mData = bArr2;
                        System.arraycopy(bArr, 5, bArr2, 0, i12);
                        return;
                    }
                    throw new IllegalArgumentException("Lc can't be 0");
                }
                if (bArr.length == 7) {
                    setLe(((bArr[5] & 255) << 8) + (bArr[6] & 255));
                    return;
                }
                if (bArr.length > 7) {
                    int i13 = ((bArr[5] & 255) << 8) + (bArr[6] & 255);
                    if (i13 != 0) {
                        if (bArr.length != i13 + 7) {
                            if (bArr.length == i13 + 9) {
                                setLe(((bArr[bArr.length - 2] & 255) << 8) + (bArr[bArr.length - 1] & 255));
                            } else {
                                throw new IllegalArgumentException("Unexpected value of Lc (" + i13 + ")--- 9 -" + bArr.length);
                            }
                        }
                        byte[] bArr3 = new byte[i13];
                        this.mData = bArr3;
                        System.arraycopy(bArr, 7, bArr3, 0, i13);
                        return;
                    }
                    throw new IllegalArgumentException("Lc can't be 0");
                }
                throw new IllegalArgumentException("Unexpected value of Lc or Le" + bArr.length);
            }
            return;
        }
        throw new IllegalArgumentException("Invalid length for command (" + bArr.length + ").");
    }
}
