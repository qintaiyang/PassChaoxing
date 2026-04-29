package com.landicorp.android.band.emv.bean;

import com.landicorp.util.BERTLV;
import com.landicorp.util.ByteUtils;
import com.landicorp.util.TlvUtils;
import java.util.Hashtable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class IC55FiledDecoder {
    public static String getScpIcc55(byte[] bArr, byte[] bArr2) {
        StringBuilder sb2 = new StringBuilder();
        Hashtable<String, BERTLV> tlv = TlvUtils.parseTLV(bArr);
        sb2.append(ByteUtils.byteArray2HexString(tlv.get("9f26").toBERTLVByteArray()));
        sb2.append(ByteUtils.byteArray2HexString(tlv.get("9f10").toBERTLVByteArray()));
        sb2.append(ByteUtils.byteArray2HexString(tlv.get("9f37").toBERTLVByteArray()));
        sb2.append(ByteUtils.byteArray2HexString(tlv.get("9f36").toBERTLVByteArray()));
        sb2.append(ByteUtils.byteArray2HexString(tlv.get("95").toBERTLVByteArray()));
        sb2.append(ByteUtils.byteArray2HexString(tlv.get("9a").toBERTLVByteArray()));
        sb2.append(ByteUtils.byteArray2HexString(tlv.get("82").toBERTLVByteArray()));
        sb2.append(ByteUtils.byteArray2HexString(tlv.get("9f1a").toBERTLVByteArray()));
        sb2.append(ByteUtils.byteArray2HexString(tlv.get("9f33").toBERTLVByteArray()));
        sb2.append(ByteUtils.byteArray2HexString(tlv.get("9f1e").toBERTLVByteArray()));
        sb2.append(ByteUtils.byteArray2HexString(bArr2));
        return sb2.toString();
    }

    public static String getTcicc55(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder();
        Hashtable<String, BERTLV> tlv = TlvUtils.parseTLV(bArr);
        sb2.append(ByteUtils.byteArray2HexString(tlv.get("9f27").toBERTLVByteArray()));
        sb2.append(ByteUtils.byteArray2HexString(tlv.get("9f36").toBERTLVByteArray()));
        sb2.append(ByteUtils.byteArray2HexString(tlv.get("9f37").toBERTLVByteArray()));
        sb2.append(ByteUtils.byteArray2HexString(tlv.get("95").toBERTLVByteArray()));
        sb2.append(ByteUtils.byteArray2HexString(tlv.get("9a").toBERTLVByteArray()));
        sb2.append(ByteUtils.byteArray2HexString(tlv.get("9c").toBERTLVByteArray()));
        return sb2.toString();
    }
}
