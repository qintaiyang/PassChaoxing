package com.landicorp.mpos.updata;

import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class TLVParser {
    public Map<Short, TLV> m_tlvMap;

    public int AddTLV(byte[] bArr, int i11, int i12) {
        TLV tlv = new TLV();
        int i13 = 0;
        while (true) {
            int iToTLV = TLV.ToTLV(bArr, i11, i12, tlv);
            if (iToTLV <= 0) {
                return i13;
            }
            Log.i("TLVParser", "tlv.tag = " + ((int) tlv.tag));
            this.m_tlvMap.put(Short.valueOf(tlv.tag), tlv);
            i13++;
            i11 += iToTLV;
            i12 -= iToTLV;
            tlv = new TLV();
        }
    }

    public void EmptyTLVs() {
        this.m_tlvMap.clear();
    }

    public TLV GetTLV(short s11) {
        return this.m_tlvMap.get(Short.valueOf(s11));
    }

    public int TLVsCount() {
        return this.m_tlvMap.size();
    }

    public byte[] ToBuffer() {
        ArrayList arrayList = new ArrayList();
        Iterator<Map.Entry<Short, TLV>> it = this.m_tlvMap.entrySet().iterator();
        int length = 0;
        while (it.hasNext()) {
            byte[] bArrToBuffer = it.next().getValue().ToBuffer();
            length += bArrToBuffer.length;
            arrayList.add(bArrToBuffer);
        }
        byte[] bArr = new byte[length];
        int length2 = 0;
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            byte[] bArr2 = (byte[]) arrayList.get(i11);
            System.arraycopy(bArr2, 0, bArr, length2, bArr2.length);
            length2 += bArr2.length;
        }
        return bArr;
    }

    public TLVParser() {
        HashMap map = new HashMap();
        this.m_tlvMap = map;
        map.clear();
    }

    public void AddTLV(TLV tlv) {
        this.m_tlvMap.put(Short.valueOf(tlv.tag), tlv);
    }
}
