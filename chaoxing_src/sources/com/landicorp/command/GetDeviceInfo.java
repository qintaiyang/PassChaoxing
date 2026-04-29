package com.landicorp.command;

import com.landicorp.bandBase.BaseCommandCell;
import com.landicorp.bandBase.BasicReaderListeners;
import com.landicorp.util.BERTLV;
import java.io.UnsupportedEncodingException;
import java.util.Hashtable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class GetDeviceInfo extends BaseCommandCell {
    public BasicReaderListeners.GetDeviceInfoListener onGetDeviceInfoListener;

    public GetDeviceInfo() {
        super(MPosTag.TAG_PRODUCT_TYPE);
        this.onGetDeviceInfoListener = null;
        setP1((byte) 0);
        setP2((byte) 0);
    }

    @Override // com.landicorp.bandBase.BaseCommandCell
    public void processResponseData() {
        Hashtable<String, BERTLV> respDataToMap = parseRespDataToMap();
        BandDeviceInfo bandDeviceInfo = new BandDeviceInfo();
        BERTLV bertlv = respDataToMap.get(MPosTag.TAG_KSN);
        if (bertlv != null) {
            try {
                bandDeviceInfo.pinpadSN = new String(bertlv.getValueBytes(), "US-ASCII");
            } catch (UnsupportedEncodingException e11) {
                e11.printStackTrace();
            }
        }
        BERTLV bertlv2 = respDataToMap.get(MPosTag.TAG_DEVICE_SN);
        if (bertlv2 != null) {
            try {
                bandDeviceInfo.terminalSn = new String(bertlv2.getValueBytes(), "US-ASCII");
            } catch (UnsupportedEncodingException e12) {
                e12.printStackTrace();
            }
        }
        BERTLV bertlv3 = respDataToMap.get(MPosTag.TAG_SOFTWARE_VER_USER);
        if (bertlv3 != null) {
            try {
                if (bertlv3.getValueBytes() != null) {
                    bandDeviceInfo.userSoftVer = new String(bertlv3.getValueBytes(), "US-ASCII");
                }
            } catch (UnsupportedEncodingException e13) {
                e13.printStackTrace();
            }
        }
        BERTLV bertlv4 = respDataToMap.get(MPosTag.TAG_SOFTWARE_VER_CTRL);
        if (bertlv4 != null) {
            try {
                bandDeviceInfo.ctrlSoftVer = new String(bertlv4.getValueBytes(), "US-ASCII");
            } catch (UnsupportedEncodingException e14) {
                e14.printStackTrace();
            }
        }
        BERTLV bertlv5 = respDataToMap.get(MPosTag.TAG_SOFTWARE_VER_BOOT);
        if (bertlv5 != null) {
            try {
                bandDeviceInfo.bootSoftVer = new String(bertlv5.getValueBytes(), "US-ASCII");
            } catch (UnsupportedEncodingException e15) {
                e15.printStackTrace();
            }
        }
        BERTLV bertlv6 = respDataToMap.get(MPosTag.TAG_CLIENT_SN);
        if (bertlv6 != null) {
            try {
                bandDeviceInfo.clientSN = new String(bertlv6.getValueBytes(), "US-ASCII");
            } catch (UnsupportedEncodingException e16) {
                e16.printStackTrace();
            }
        }
        BERTLV bertlv7 = respDataToMap.get(MPosTag.TAG_SCRIPT_FILE_INFO);
        if (bertlv7 != null) {
            try {
                bandDeviceInfo.cardScriptVersion = new String(bertlv7.getValueBytes(), "US-ASCII");
            } catch (UnsupportedEncodingException e17) {
                e17.printStackTrace();
            }
        }
        BERTLV bertlv8 = respDataToMap.get(MPosTag.TAG_BAND_ALLCATION);
        if (bertlv8 != null) {
            try {
                bandDeviceInfo.bandAllocation = new String(bertlv8.getValueBytes(), "US-ASCII");
            } catch (UnsupportedEncodingException e18) {
                e18.printStackTrace();
            }
        }
        BERTLV bertlv9 = respDataToMap.get(MPosTag.TAG_CUSTOM_DEV_TYPE);
        if (bertlv9 != null) {
            try {
                bandDeviceInfo.customDevType = new String(bertlv9.getValueBytes(), "US-ASCII");
            } catch (UnsupportedEncodingException e19) {
                e19.printStackTrace();
            }
        }
        BERTLV bertlv10 = respDataToMap.get(MPosTag.TAG_DEVICE_ELECTRICITY_PERCENT);
        if (bertlv10 != null && bertlv10.getValueBytes() != null && bertlv10.getValueBytes().length > 0) {
            bandDeviceInfo.electPercent = String.valueOf((int) bertlv10.getValueBytes()[0]);
        }
        BERTLV bertlv11 = respDataToMap.get(MPosTag.TAG_ABILITY);
        if (bertlv11 != null && bertlv11.getValueBytes() != null && bertlv11.getValueBytes().length > 0) {
            bandDeviceInfo.bandCapability = new BandCapability(bertlv11.getValueBytes());
        }
        if (bandDeviceInfo.bandCapability == null) {
            bandDeviceInfo.bandCapability = new BandCapability(new byte[4]);
        }
        BasicReaderListeners.GetDeviceInfoListener getDeviceInfoListener = this.onGetDeviceInfoListener;
        if (getDeviceInfoListener != null) {
            getDeviceInfoListener.onGetDeviceInfoSucc(bandDeviceInfo);
        }
    }
}
