package com.landicorp.android.band.unionpay;

import android.os.RemoteException;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.landicorp.android.band.openmobileapi.Channel;
import com.landicorp.android.band.openmobileapi.Reader;
import com.landicorp.android.band.openmobileapi.Session;
import com.landicorp.util.ByteUtils;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class LDUnionPayServiceAPI {
    private static final String TAG = "LDUnionPayServiceAPI";
    private String mBTCInfoStr;
    private String mBTCTAG1 = "1812";
    private String mBTCTAG2 = "0105";
    private String mBTCTAG3 = null;
    private String mBTCTAG4 = "0001";
    private String mBTCTAG5 = "03020000";
    private String mBTCTAG6 = "4C616B616C61";
    private String mBTCTAG7 = "424C57";
    private String mBTCTAG8 = HiAnalyticsConstant.KeyAndValue.NUMBER_01;
    private String mBTCTAG9 = "03";
    private Channel mCurrentChannel;
    private Session mCurrentSession;
    private String mProductBatchNum;
    private String mProductSE;
    private String mSeId;

    /* JADX WARN: Removed duplicated region for block: B:27:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String getCPLCInfo(Reader[] readerArr) throws RemoteException {
        Session sessionOpenSession;
        Channel channelOpenLogicalChannel;
        String str;
        String strByteArray2HexString = null;
        strByteArray2HexString = null;
        Channel channel = null;
        strByteArray2HexString = null;
        strByteArray2HexString = null;
        strByteArray2HexString = null;
        strByteArray2HexString = null;
        strByteArray2HexString = null;
        if (readerArr.length < 1) {
            return null;
        }
        try {
            sessionOpenSession = readerArr[0].openSession();
        } catch (Throwable unused) {
            sessionOpenSession = null;
            channelOpenLogicalChannel = null;
        }
        if (sessionOpenSession == null) {
            str = null;
            if (channel != null) {
                channel.close();
            }
            if (sessionOpenSession != null) {
                sessionOpenSession.close();
            }
            return str;
        }
        try {
            channelOpenLogicalChannel = sessionOpenSession.openLogicalChannel(null);
            if (channelOpenLogicalChannel != null) {
                try {
                    byte[] bArrTransmit = channelOpenLogicalChannel.transmit(new byte[]{Byte.MIN_VALUE, -54, -97, Byte.MAX_VALUE, 0});
                    if (bArrTransmit != null && bArrTransmit.length != 0 && bArrTransmit.length > 5) {
                        byte[] bArr = new byte[bArrTransmit.length - 5];
                        System.arraycopy(bArrTransmit, 3, bArr, 0, bArrTransmit.length - 5);
                        strByteArray2HexString = ByteUtils.byteArray2HexString(bArr);
                    }
                } catch (Throwable unused2) {
                }
            }
        } catch (Throwable unused3) {
            channelOpenLogicalChannel = null;
        }
        str = strByteArray2HexString;
        channel = channelOpenLogicalChannel;
        if (channel != null) {
        }
        if (sessionOpenSession != null) {
        }
        return str;
    }

    public Channel openLogicChannel(Reader[] readerArr, byte[] bArr) {
        if (readerArr.length < 1) {
            return null;
        }
        Reader reader = readerArr[0];
        Session session = this.mCurrentSession;
        if (session != null) {
            session.close();
            this.mCurrentSession = null;
            this.mCurrentChannel = null;
        }
        try {
            try {
                Session sessionOpenSession = reader.openSession();
                this.mCurrentSession = sessionOpenSession;
                this.mCurrentChannel = sessionOpenSession.openLogicalChannel(bArr);
            } catch (IOException unused) {
                Session session2 = this.mCurrentSession;
                if (session2 != null) {
                    session2.close();
                    this.mCurrentSession = null;
                    this.mCurrentChannel = null;
                }
            }
        } catch (Throwable unused2) {
        }
        return this.mCurrentChannel;
    }

    public boolean closeLogicChannel() {
        try {
            Session session = this.mCurrentSession;
            if (session != null) {
                session.close();
                this.mCurrentSession = null;
            }
            Channel channel = this.mCurrentChannel;
            if (channel == null) {
                return true;
            }
            channel.close();
            this.mCurrentChannel = null;
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public String getBTCInfo() throws RemoteException {
        return this.mBTCInfoStr;
    }

    public int init() throws RemoteException {
        if (this.mProductBatchNum == null) {
            return -1;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.mBTCTAG1);
        stringBuffer.append(this.mBTCTAG2);
        stringBuffer.append("02");
        stringBuffer.append(this.mProductBatchNum);
        String str = this.mSeId;
        if (str.length() < 20) {
            return -1;
        }
        stringBuffer.append(String.valueOf(str.substring(9, 10)) + str.substring(12, 19));
        stringBuffer.append(this.mBTCTAG4);
        stringBuffer.append(this.mBTCTAG5);
        stringBuffer.append(this.mBTCTAG6);
        stringBuffer.append(this.mBTCTAG7);
        stringBuffer.append(this.mBTCTAG8);
        stringBuffer.append(this.mBTCTAG9);
        this.mBTCInfoStr = stringBuffer.toString();
        return 0;
    }

    public void setBTCInfo(BTCInfo bTCInfo) {
        this.mBTCTAG1 = bTCInfo.getConstantMark();
        this.mBTCTAG2 = bTCInfo.getProtocalVersionNo();
        this.mBTCTAG4 = bTCInfo.getCosInfo();
        this.mBTCTAG5 = bTCInfo.getHardwareConfigurationFlag();
        this.mBTCTAG6 = bTCInfo.getCarrierIssuer();
        this.mBTCTAG7 = bTCInfo.getSecurityCarrierType();
        this.mBTCTAG8 = bTCInfo.getBusinessImplementationModel();
        this.mBTCTAG9 = bTCInfo.getSEManufacturer();
        this.mProductBatchNum = bTCInfo.getBatchNum();
        this.mSeId = bTCInfo.getSeId();
    }
}
