package com.landicorp.android.band.emv.bean;

import com.landicorp.android.band.interfaces.LDTransferProtocol;
import com.landicorp.util.ByteUtils;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class LDCardHolderAuthenticationData implements LDTransferProtocol {
    private LDCardHolderAuthMethod mAuthMethod;
    private String mCredentialNO;
    private byte mCredentialType;
    private String mCurrencyCode;
    private String mExpireDate;
    private String mOfflineBalance;
    private String mPan;
    private String mPanSN;
    private byte[] mSecondTrackData;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum LDCardHolderAuthMethod {
        LD_CARDHOLDER_AUTH_METHOD_NO_AUTH(0),
        LD_CARDHOLDER_AUTH_METHOD_PIN(1),
        LD_CARDHOLDER_AUTH_METHOD_CREDENTIAL(2);

        private int mValue;

        public static LDCardHolderAuthMethod valueOf(int i11) {
            LDCardHolderAuthMethod lDCardHolderAuthMethod = LD_CARDHOLDER_AUTH_METHOD_NO_AUTH;
            if (i11 != 0) {
                if (i11 == 1) {
                    return LD_CARDHOLDER_AUTH_METHOD_PIN;
                }
                if (i11 == 2) {
                    return LD_CARDHOLDER_AUTH_METHOD_CREDENTIAL;
                }
            }
            return lDCardHolderAuthMethod;
        }

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static LDCardHolderAuthMethod[] valuesCustom() {
            LDCardHolderAuthMethod[] lDCardHolderAuthMethodArrValuesCustom = values();
            int length = lDCardHolderAuthMethodArrValuesCustom.length;
            LDCardHolderAuthMethod[] lDCardHolderAuthMethodArr = new LDCardHolderAuthMethod[length];
            System.arraycopy(lDCardHolderAuthMethodArrValuesCustom, 0, lDCardHolderAuthMethodArr, 0, length);
            return lDCardHolderAuthMethodArr;
        }

        public int getValue() {
            return this.mValue;
        }

        public void setValue(int i11) {
            this.mValue = i11;
        }

        LDCardHolderAuthMethod(int i11) {
            this.mValue = i11;
        }
    }

    @Override // com.landicorp.android.band.interfaces.LDTransferProtocol
    public byte[] toLandiBytes() {
        return null;
    }

    public LDCardHolderAuthMethod getAuthMethod() {
        return this.mAuthMethod;
    }

    public String getCredentialNO() {
        return this.mCredentialNO;
    }

    public byte getCredentialType() {
        return this.mCredentialType;
    }

    public String getCurrencyCode() {
        return this.mCurrencyCode;
    }

    public String getExpireDate() {
        return this.mExpireDate;
    }

    public String getOfflineBalance() {
        return this.mOfflineBalance;
    }

    public String getPan() {
        return this.mPan;
    }

    public String getPanSN() {
        return this.mPanSN;
    }

    public byte[] getSecondTrackData() {
        return this.mSecondTrackData;
    }

    public void setCurrencyCode(String str) {
        this.mCurrencyCode = str;
    }

    public void setSecondTrackData(byte[] bArr) {
        this.mSecondTrackData = bArr;
    }

    @Override // com.landicorp.android.band.interfaces.LDTransferProtocol
    public void generateFromLandiBytes(byte[] bArr) throws Exception {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        LDCardHolderAuthMethod lDCardHolderAuthMethodValueOf = LDCardHolderAuthMethod.valueOf(byteBufferWrap.get());
        this.mAuthMethod = lDCardHolderAuthMethodValueOf;
        if (lDCardHolderAuthMethodValueOf == LDCardHolderAuthMethod.LD_CARDHOLDER_AUTH_METHOD_CREDENTIAL) {
            byte b11 = byteBufferWrap.get();
            byte[] bArr2 = new byte[byteBufferWrap.get()];
            byteBufferWrap.get(bArr2);
            this.mCredentialType = b11;
            this.mCredentialNO = ByteUtils.byteArray2HexString(bArr2);
        }
        byte[] bArr3 = new byte[byteBufferWrap.get()];
        byteBufferWrap.get(bArr3);
        String strByteArray2HexString = ByteUtils.byteArray2HexString(bArr3);
        this.mPan = strByteArray2HexString;
        this.mPan = strByteArray2HexString.toUpperCase().replace("F", "");
        byte[] bArr4 = new byte[byteBufferWrap.get()];
        byteBufferWrap.get(bArr4);
        this.mPanSN = ByteUtils.byteArray2HexString(bArr4);
        byte[] bArr5 = new byte[byteBufferWrap.get()];
        byteBufferWrap.get(bArr5);
        this.mExpireDate = ByteUtils.byteArray2HexString(bArr5);
        byte[] bArr6 = new byte[byteBufferWrap.get()];
        byteBufferWrap.get(bArr6);
        this.mOfflineBalance = ByteUtils.byteArray2HexString(bArr6);
        byte[] bArr7 = new byte[byteBufferWrap.get()];
        byteBufferWrap.get(bArr7);
        this.mSecondTrackData = bArr7;
        byte[] bArr8 = new byte[byteBufferWrap.get()];
        byteBufferWrap.get(bArr8);
        this.mCurrencyCode = ByteUtils.byteArray2HexString(bArr8);
    }
}
