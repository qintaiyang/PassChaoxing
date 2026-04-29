package com.landicorp.android.band.openmobileapi.service.security;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class CommandApdu {
    protected int mCla;
    protected byte[] mData;
    protected int mIns;
    protected int mLc;
    protected int mLe;
    protected boolean mLeUsed;
    protected int mP1;
    protected int mP2;

    public CommandApdu(int i11, int i12, int i13, int i14) {
        this.mLc = 0;
        this.mData = new byte[0];
        this.mLe = 0;
        this.mLeUsed = false;
        this.mCla = i11;
        this.mIns = i12;
        this.mP1 = i13;
        this.mP2 = i14;
    }

    public static boolean compareHeaders(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        if (bArr.length >= 4 && bArr3.length >= 4) {
            byte[] bArr4 = {(byte) (bArr[0] & bArr2[0]), (byte) (bArr[1] & bArr2[1]), (byte) (bArr[2] & bArr2[2]), (byte) (bArr[3] & bArr2[3])};
            if (bArr4[0] == bArr3[0] && bArr4[1] == bArr3[1] && bArr4[2] == bArr3[2] && bArr4[3] == bArr3[3]) {
                return true;
            }
        }
        return false;
    }

    public void setData(byte[] bArr) {
        this.mLc = bArr.length;
        this.mData = bArr;
    }

    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public CommandApdu m170485clone() {
        CommandApdu commandApdu = new CommandApdu();
        commandApdu.mCla = this.mCla;
        commandApdu.mIns = this.mIns;
        commandApdu.mP1 = this.mP1;
        commandApdu.mP2 = this.mP2;
        commandApdu.mLc = this.mLc;
        byte[] bArr = new byte[this.mData.length];
        commandApdu.mData = bArr;
        byte[] bArr2 = this.mData;
        System.arraycopy(bArr2, 0, bArr, 0, bArr2.length);
        commandApdu.mLe = this.mLe;
        commandApdu.mLeUsed = this.mLeUsed;
        return commandApdu;
    }

    public byte[] getData() {
        return this.mData;
    }

    public int getLc() {
        return this.mLc;
    }

    public int getLe() {
        return this.mLe;
    }

    public int getP1() {
        return this.mP1;
    }

    public int getP2() {
        return this.mP2;
    }

    public void setLe(int i11) {
        this.mLe = i11;
        this.mLeUsed = true;
    }

    public void setP1(int i11) {
        this.mP1 = i11;
    }

    public void setP2(int i11) {
        this.mP2 = i11;
    }

    public byte[] toBytes() {
        byte[] bArr = this.mData;
        int length = 4;
        int length2 = bArr.length != 0 ? bArr.length + 5 : 4;
        if (this.mLeUsed) {
            length2++;
        }
        byte[] bArr2 = new byte[length2];
        bArr2[0] = (byte) this.mCla;
        bArr2[1] = (byte) this.mIns;
        bArr2[2] = (byte) this.mP1;
        bArr2[3] = (byte) this.mP2;
        if (bArr.length != 0) {
            bArr2[4] = (byte) this.mLc;
            System.arraycopy(bArr, 0, bArr2, 5, bArr.length);
            length = 5 + this.mData.length;
        }
        if (this.mLeUsed) {
            bArr2[length] = (byte) (bArr2[length] + ((byte) this.mLe));
        }
        return bArr2;
    }

    public CommandApdu() {
        this.mCla = 0;
        this.mIns = 0;
        this.mP1 = 0;
        this.mP2 = 0;
        this.mLc = 0;
        this.mData = new byte[0];
        this.mLe = 0;
        this.mLeUsed = false;
    }

    public CommandApdu(int i11, int i12, int i13, int i14, byte[] bArr) {
        this.mP1 = 0;
        this.mP2 = 0;
        this.mLc = 0;
        this.mData = new byte[0];
        this.mLe = 0;
        this.mLeUsed = false;
        this.mCla = i11;
        this.mIns = i12;
        this.mLc = bArr.length;
        this.mP1 = i13;
        this.mP2 = i14;
        this.mData = bArr;
    }

    public CommandApdu(int i11, int i12, int i13, int i14, byte[] bArr, int i15) {
        this.mP1 = 0;
        this.mP2 = 0;
        this.mLc = 0;
        this.mData = new byte[0];
        this.mLe = 0;
        this.mLeUsed = false;
        this.mCla = i11;
        this.mIns = i12;
        this.mLc = bArr.length;
        this.mP1 = i13;
        this.mP2 = i14;
        this.mData = bArr;
        this.mLe = i15;
        this.mLeUsed = true;
    }

    public CommandApdu(int i11, int i12, int i13, int i14, int i15) {
        this.mLc = 0;
        this.mData = new byte[0];
        this.mCla = i11;
        this.mIns = i12;
        this.mP1 = i13;
        this.mP2 = i14;
        this.mLe = i15;
        this.mLeUsed = true;
    }
}
