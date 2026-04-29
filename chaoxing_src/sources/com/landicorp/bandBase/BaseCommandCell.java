package com.landicorp.bandBase;

import android.annotation.SuppressLint;
import android.util.Log;
import com.landicorp.robert.comm.util.StringUtil;
import com.landicorp.util.BERTLV;
import com.landicorp.util.TlvUtils;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class BaseCommandCell {
    public static final String TAG_RAW_SEND_DATA = "RAW_SEND_DATA";
    protected String CMDID;
    protected Hashtable<String, BERTLV> mapRespData;
    protected byte[] respRawData;
    protected Byte ucP1;
    protected Byte ucP2;
    protected int communicationTimeOut = 30000;
    public OnErrorListener onErrorListener = null;
    protected String mCharsetName = "GBK";
    protected HashMap<String, String> map = new HashMap<>();

    private byte calLrc(byte[] bArr) {
        byte b11 = 0;
        for (byte b12 : bArr) {
            b11 = (byte) (b11 ^ b12);
        }
        return b11;
    }

    public void parseRespFrame(byte[] bArr) {
        if (bArr.length < 12) {
            this.onErrorListener.onError(65521, parseErrCodeDsc(65521));
            return;
        }
        if (Integer.parseInt(String.format("%02X%02X", Integer.valueOf(bArr[2] & 255), Integer.valueOf(bArr[3] & 255))) + 6 != bArr.length) {
            this.onErrorListener.onError(65522, parseErrCodeDsc(65522));
            return;
        }
        if (bArr[0] != 76 || bArr[1] != 66) {
            this.onErrorListener.onError(65522, parseErrCodeDsc(65522));
            return;
        }
        if (bArr[4] != 79) {
            this.onErrorListener.onError(65522, parseErrCodeDsc(65522));
            return;
        }
        if (bArr[bArr.length - 2] != 3) {
            this.onErrorListener.onError(65522, parseErrCodeDsc(65522));
            return;
        }
        byte b11 = bArr[bArr.length - 1];
        byte bCalLrc = (byte) (calLrc(bArr) ^ b11);
        if (b11 != bCalLrc) {
            System.out.println("Lrc Check Err Rev[" + ((int) b11) + "] != Cal[ " + ((int) bCalLrc) + "]");
        }
        if (!StringUtil.byte2HexStr(bArr).substring(12, 16).equalsIgnoreCase(this.CMDID)) {
            this.onErrorListener.onError(65524, parseErrCodeDsc(65524));
            return;
        }
        int i11 = ((bArr[8] & 255) * 256) + (bArr[9] & 255);
        if (i11 == 36865) {
            byte[] bArr2 = new byte[bArr.length - 12];
            System.arraycopy(bArr, 10, bArr2, 0, bArr.length - 12);
            this.respRawData = bArr2;
            processResponseDataNeedGoOn();
            return;
        }
        if (i11 != 36864) {
            this.onErrorListener.onError(i11, parseErrCodeDsc(i11));
            return;
        }
        byte[] bArr3 = new byte[bArr.length - 12];
        System.arraycopy(bArr, 10, bArr3, 0, bArr.length - 12);
        this.respRawData = bArr3;
        processResponseData();
    }

    public abstract void processResponseData();

    private String getRawData() {
        String str = "";
        for (Map.Entry<String, String> entry : this.map.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (key.equalsIgnoreCase(TAG_RAW_SEND_DATA)) {
                return value;
            }
            String str2 = String.valueOf(str) + key;
            if (value.length() / 2 < 128) {
                str2 = String.valueOf(str2) + String.format("%02X", Integer.valueOf(value.length() / 2));
            } else if (value.length() / 2 < 255) {
                str2 = String.valueOf(str2) + "81" + String.format("%02X", Integer.valueOf(value.length() / 2));
            } else if (value.length() / 2 < 65535) {
                str2 = String.valueOf(str2) + "82" + String.format("%02X%02X", Integer.valueOf(((value.length() / 2) / 256) % 256), Integer.valueOf((value.length() / 2) % 256));
            }
            str = String.valueOf(str2) + value;
        }
        return str;
    }

    public String parseErrCodeDsc(int i11) {
        switch (i11) {
            case 36353:
                break;
            case 36354:
                break;
            case 36355:
                break;
            case 36356:
                break;
            case 36357:
                break;
            case 36358:
                break;
            case 36368:
                break;
            case 36369:
                break;
            case 36370:
                break;
            case 36384:
                break;
            case 36386:
                break;
            case 36387:
                break;
            case 36432:
                break;
            case 36433:
                break;
            case 36435:
                break;
            case 36448:
                break;
            case 36449:
                break;
            case 36450:
                break;
            case 65521:
                break;
            case 65522:
                break;
            case 65523:
                break;
            case 65524:
                break;
        }
        return "帧格式错";
    }

    public Hashtable<String, BERTLV> parseRespDataToMap() {
        Hashtable<String, BERTLV> tlv = TlvUtils.parseTLV(this.respRawData);
        this.mapRespData = tlv;
        return tlv;
    }

    public void processResponseDataNeedGoOn() {
        Log.e("BaseCommandCell", "Nothing to Do");
    }

    public void setP1(Byte b11) {
        this.ucP1 = b11;
    }

    public void setP2(Byte b11) {
        this.ucP2 = b11;
    }

    public BaseCommandCell(String str) {
        this.CMDID = str;
    }

    @SuppressLint({"DefaultLocale"})
    public byte[] toBytes() {
        String rawData = getRawData();
        String str = "4C42" + String.format("%04d", Integer.valueOf((rawData.length() / 2) + 6)) + "2F00" + this.CMDID + String.format("%02x%02x", this.ucP1, this.ucP2) + rawData + "03";
        return StringUtil.hexStr2Bytes(String.valueOf(str) + StringUtil.byte2HexStr(new byte[]{calLrc(StringUtil.hexStr2Bytes(str))}));
    }

    public void processProgressMessage(String str) {
    }
}
