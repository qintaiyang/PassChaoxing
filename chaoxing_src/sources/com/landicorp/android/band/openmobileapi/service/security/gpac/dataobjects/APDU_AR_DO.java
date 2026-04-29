package com.landicorp.android.band.openmobileapi.service.security.gpac.dataobjects;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class APDU_AR_DO extends BerTlv {
    public static final int _TAG = 208;
    private boolean mApduAllowed;
    private ArrayList<byte[]> mApduHeader;
    private ArrayList<byte[]> mFilterMask;

    public APDU_AR_DO(byte[] bArr, int i11, int i12) {
        super(bArr, 208, i11, i12);
        this.mApduAllowed = false;
        this.mApduHeader = new ArrayList<>();
        this.mFilterMask = new ArrayList<>();
    }

    @Override // com.landicorp.android.band.openmobileapi.service.security.gpac.dataobjects.BerTlv
    public void interpret() throws ParserException {
        this.mApduAllowed = false;
        this.mApduHeader.clear();
        this.mFilterMask.clear();
        byte[] rawData = getRawData();
        int valueIndex = getValueIndex();
        if (getValueLength() + valueIndex > rawData.length) {
            throw new ParserException("Not enough data for APDU_AR_DO!");
        }
        if (getValueLength() == 1) {
            this.mApduAllowed = rawData[valueIndex] == 1;
            return;
        }
        if (getValueLength() % 8 != 0) {
            throw new ParserException("Invalid length of APDU-AR-DO!");
        }
        this.mApduAllowed = true;
        for (int i11 = valueIndex; i11 < getValueLength() + valueIndex; i11 += 8) {
            byte[] bArr = {rawData[i11], rawData[i11 + 1], rawData[i11 + 2], rawData[i11 + 3]};
            byte[] bArr2 = {rawData[i11 + 4], rawData[i11 + 5], rawData[i11 + 6], rawData[i11 + 7]};
            this.mApduHeader.add(bArr);
            this.mFilterMask.add(bArr2);
        }
    }

    @Override // com.landicorp.android.band.openmobileapi.service.security.gpac.dataobjects.BerTlv
    public void build(ByteArrayOutputStream byteArrayOutputStream) throws IOException, DO_Exception {
        if (this.mApduHeader.size() != this.mFilterMask.size()) {
            throw new DO_Exception("APDU filter is invalid");
        }
        byteArrayOutputStream.write(getTag());
        if (this.mApduHeader.size() == 0) {
            byteArrayOutputStream.write(1);
            byteArrayOutputStream.write(this.mApduAllowed ? 1 : 0);
            return;
        }
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
        for (int i11 = 0; i11 < this.mApduHeader.size(); i11++) {
            byte[] bArr = this.mApduHeader.get(i11);
            byte[] bArr2 = this.mFilterMask.get(i11);
            if (bArr.length != 4 || bArr2.length != 4) {
                throw new DO_Exception("APDU filter is invalid!");
            }
            try {
                byteArrayOutputStream2.write(bArr);
                byteArrayOutputStream2.write(bArr2);
            } catch (IOException e11) {
                throw new DO_Exception("APDU Filter Memory IO problem! " + e11.getMessage());
            }
        }
        BerTlv.encodeLength(byteArrayOutputStream2.size(), byteArrayOutputStream);
        try {
            byteArrayOutputStream.write(byteArrayOutputStream2.toByteArray());
        } catch (IOException e12) {
            throw new DO_Exception("APDU Filter Memory IO problem! " + e12.getMessage());
        }
    }

    public ArrayList<byte[]> getApduHeaderList() {
        return this.mApduHeader;
    }

    public ArrayList<byte[]> getFilterMaskList() {
        return this.mFilterMask;
    }

    public boolean isApduAllowed() {
        return this.mApduAllowed;
    }

    public APDU_AR_DO(boolean z11) {
        super(null, 208, 0, 0);
        this.mApduAllowed = false;
        this.mApduHeader = new ArrayList<>();
        this.mFilterMask = new ArrayList<>();
        this.mApduAllowed = z11;
    }

    public APDU_AR_DO(ArrayList<byte[]> arrayList, ArrayList<byte[]> arrayList2) {
        super(null, 208, 0, 0);
        this.mApduAllowed = false;
        this.mApduHeader = new ArrayList<>();
        new ArrayList();
        this.mApduHeader = arrayList;
        this.mFilterMask = arrayList2;
    }
}
