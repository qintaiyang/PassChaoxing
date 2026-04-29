package com.landicorp.android.band.bean;

import com.landicorp.util.ByteUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class LDConsumeRecordLKLDecorator {
    private String mAID;
    private int mAIDLen;
    private byte[] mAIDName;
    private List<byte[]> mAIDRecords;
    private String mData;
    private int mDataLen;
    private int mDataNum;
    private final String TAG = getClass().getSimpleName();
    private List<String> mEachData = new ArrayList();

    public String getAID() {
        return this.mAID;
    }

    public int getAIDLen() {
        return this.mAIDLen;
    }

    public byte[] getAIDName() {
        return this.mAIDName;
    }

    public List<byte[]> getAIDRecords() {
        return this.mAIDRecords;
    }

    public String getData() {
        return this.mData;
    }

    public int getDataLen() {
        return this.mDataLen;
    }

    public int getDataNum() {
        return this.mDataNum;
    }

    public List<String> getEachData() {
        return this.mEachData;
    }

    public LDConsumeRecordLKLDecorator(byte[] bArr, List<byte[]> list) {
        this.mAIDName = bArr;
        this.mAIDRecords = list;
        this.mAIDLen = bArr.length;
        this.mAID = ByteUtils.byteArray2HexString(bArr);
        this.mDataNum = list.size();
        StringBuffer stringBuffer = new StringBuffer();
        Iterator<byte[]> it = list.iterator();
        while (it.hasNext()) {
            String strByteArray2HexString = ByteUtils.byteArray2HexString(it.next());
            this.mEachData.add(strByteArray2HexString);
            stringBuffer.append(strByteArray2HexString);
        }
        String string = stringBuffer.toString();
        this.mData = string;
        this.mDataLen = ByteUtils.hex2byte(string).length;
    }
}
