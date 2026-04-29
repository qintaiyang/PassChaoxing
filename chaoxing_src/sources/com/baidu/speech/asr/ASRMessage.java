package com.baidu.speech.asr;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class ASRMessage {
    private static final String TAG = "ASRMessage";
    public String mCommand;
    public byte[] mData;
    public boolean mIsVip;
    public int mLength;
    public int mOffset;
    public String mParam;

    public ASRMessage(String str, String str2, byte[] bArr, int i11, int i12) {
        this.mCommand = str;
        this.mParam = str2;
        this.mData = bArr;
        this.mOffset = i11;
        this.mLength = i12;
        this.mIsVip = false;
    }

    public ASRMessage(String str, String str2, byte[] bArr, int i11, int i12, boolean z11) {
        this.mCommand = str;
        this.mParam = str2;
        this.mData = bArr;
        this.mOffset = i11;
        this.mLength = i12;
        this.mIsVip = z11;
    }
}
