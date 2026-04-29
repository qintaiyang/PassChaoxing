package com.landicorp.tms_for_noack;

import com.iflytek.cloud.ErrorCode;
import com.xiaomi.mipush.sdk.Constants;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.TimeoutException;
import kotlin.C35467d2;
import org.apache.http.HttpHeaders;
import p865pv.C39136a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class L_FrameUtil {
    private static /* synthetic */ int[] $SWITCH_TABLE$com$landicorp$tms_for_noack$L_FrameUtil$FrameState = null;
    public static final int BIT_ETX_ERROR = -10;
    public static final int BIT_INVAILEDCHAR_ERROR = -7;
    public static final int BIT_INVALID_DATA = -11;
    public static final int BIT_LENGTH_ERROR = -6;
    public static final int BIT_LRC_ERROR = -9;
    public static final int BIT_STX_ERROR = -8;
    public static final String DEBUG_TAG = "FRAMEUTIL";
    private static final byte ETB = 23;
    private static final byte ETX = 3;
    public static final int FRAME_DATA_ERROR = -14;
    public static final int FRAME_ETX_ERROR = -5;
    public static final int FRAME_IGNORE_ERROR = -11;
    public static final int FRAME_LENGTH_ERROR = -2;
    public static final int FRAME_LRC_ERROR = -4;
    public static final int FRAME_NOT_OVER = 1;
    public static final int FRAME_NUMBER_ERROR = -12;
    public static final short FRAME_NUMBER_INCRESE_FACTOR = 8;
    public static final int FRAME_PROTOCOL_ERROR = -13;
    public static final int FRAME_REPEAT = 11;
    public static final int FRAME_STX_ERROR = -1;
    public static final int FRAME_SUB = 12;
    public static final int FRAME_TYPE_ERROR = -3;
    private static final byte STX = 2;
    public static final int SUCCESS = 0;
    private static byte commProtocol;
    private static int maxFrameSize;
    private static int recvFrameNumber;
    private static int sendFrameNumber;
    private static final List<Byte> FrameExtensionList = new ArrayList();
    private static Queue<L_CommFrame> separateFrameQueue = new LinkedList();
    private static boolean bHavnotRecvDataFlag = true;
    private static int subFrameBeginNum = 0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum FrameState {
        STX,
        FRAMETYPE,
        FRAMENUMBER_HI,
        FRAMENUMBER_LO,
        FRAMELENGTH_HI,
        FRAMELENGTH_LO,
        FRAMEDATA,
        FRAMELRC,
        FRAMEETX;

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static FrameState[] valuesCustom() {
            FrameState[] frameStateArrValuesCustom = values();
            int length = frameStateArrValuesCustom.length;
            FrameState[] frameStateArr = new FrameState[length];
            System.arraycopy(frameStateArrValuesCustom, 0, frameStateArr, 0, length);
            return frameStateArr;
        }
    }

    public static int Bit2Frame(int[] iArr, int i11, List<Byte> list) {
        int i12;
        int[] iArr2 = new int[11];
        int i13 = i11 % 11;
        int i14 = i13 != 0 ? i11 - i13 : 0;
        if (i14 == 0 || i14 % 11 != 0) {
            return -6;
        }
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        while (i15 < i14) {
            System.arraycopy(iArr, i15, iArr2, 0, 11);
            int i18 = 0;
            byte b11 = 0;
            while (true) {
                if (i18 >= 11) {
                    break;
                }
                if (i18 == 0 && iArr2[i18] != 0) {
                    i16 = -8;
                    break;
                }
                if (i18 != 9) {
                    if (i18 == 10 && iArr2[i18] != 1) {
                        i16 = -10;
                        break;
                    }
                    if (iArr2[i18] == 1) {
                        i17++;
                        b11 = (byte) (b11 | (1 << (i18 - 1)));
                    }
                    i18++;
                } else {
                    int i19 = i17 % 2;
                    if (i19 == 0 && (i12 = iArr2[i18]) != 0 && i19 == 1 && i12 != 1) {
                        i16 = -9;
                        break;
                    }
                    i18++;
                }
            }
            if (i16 != 0) {
                break;
            }
            list.add(Byte.valueOf(b11));
            i15 += 11;
        }
        if (i16 != 0) {
            L_BluetoothLog.m114704e("FRAMEUTIL", "BIT2FRAME FAILED:" + i16 + " " + i15);
        }
        if (i16 == 0 || i15 >= 50) {
            return i16;
        }
        return -11;
    }

    public static void resetRecvDataFlag() {
        bHavnotRecvDataFlag = true;
        subFrameBeginNum = 0;
    }

    public static /* synthetic */ int[] $SWITCH_TABLE$com$landicorp$tms_for_noack$L_FrameUtil$FrameState() {
        int[] iArr = $SWITCH_TABLE$com$landicorp$tms_for_noack$L_FrameUtil$FrameState;
        if (iArr != null) {
            return iArr;
        }
        int[] iArr2 = new int[FrameState.valuesCustom().length];
        try {
            iArr2[FrameState.FRAMEDATA.ordinal()] = 7;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr2[FrameState.FRAMEETX.ordinal()] = 9;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr2[FrameState.FRAMELENGTH_HI.ordinal()] = 5;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr2[FrameState.FRAMELENGTH_LO.ordinal()] = 6;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr2[FrameState.FRAMELRC.ordinal()] = 8;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr2[FrameState.FRAMENUMBER_HI.ordinal()] = 3;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr2[FrameState.FRAMENUMBER_LO.ordinal()] = 4;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr2[FrameState.FRAMETYPE.ordinal()] = 2;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr2[FrameState.STX.ordinal()] = 1;
        } catch (NoSuchFieldError unused9) {
        }
        $SWITCH_TABLE$com$landicorp$tms_for_noack$L_FrameUtil$FrameState = iArr2;
        return iArr2;
    }

    public static BitSet Frame2Bit(List<Byte> list) {
        BitSet bitSet = new BitSet();
        new Byte((byte) 0);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            Byte b11 = list.get(i12);
            bitSet.set(i11, false);
            int i13 = 0;
            for (int i14 = 0; i14 < 8; i14++) {
                i11++;
                if (((1 << i14) & b11.byteValue()) != 0) {
                    bitSet.set(i11, true);
                    i13++;
                } else {
                    bitSet.set(i11, false);
                }
            }
            int i15 = i11 + 1;
            if (i13 % 2 == 0) {
                bitSet.set(i15, false);
            } else {
                bitSet.set(i15, true);
            }
            bitSet.set(i11 + 2, true);
            i11 += 3;
        }
        return bitSet;
    }

    public static List<L_CommFrame> PackFrame(L_CommData l_CommData) {
        short size;
        List<Byte> listSubList;
        int size2;
        short size3;
        ArrayList arrayList = new ArrayList();
        if (getCommProtocol() == 0) {
            L_BluetoothLog.m114708w("FrameUtil", "old protocol");
            byte type = l_CommData.getType();
            if (type == 68) {
                size3 = l_CommData.getData() != null ? (short) l_CommData.getData().size() : (short) 0;
                L_BluetoothLog.m114703d("FRAMEUTIL", "PackFrame Data Lenght=" + ((int) size3));
            } else {
                if (type == 83) {
                    L_BluetoothLog.m114703d("FRAMEUTIL", "PackFrame ShutDown");
                    if (l_CommData.getData() != null) {
                        L_BluetoothLog.m114704e("FRAMEUTIL", "Data and type not match");
                        return null;
                    }
                } else if (type == 67) {
                    L_BluetoothLog.m114703d("FRAMEUTIL", "PackFrame Cancel");
                    if (l_CommData.getData() != null) {
                        L_BluetoothLog.m114704e("FRAMEUTIL", "Data and type not match");
                        return null;
                    }
                } else if (type == 65 || type == 78) {
                    L_BluetoothLog.m114703d("FRAMEUTIL", "PackFrame Command");
                    if (l_CommData.getData() != null) {
                        L_BluetoothLog.m114704e("FRAMEUTIL", "Data and type not match");
                        return null;
                    }
                } else if (type == 80) {
                    size3 = l_CommData.getData() != null ? (short) l_CommData.getData().size() : (short) 0;
                    L_BluetoothLog.m114703d("FRAMEUTIL", "PackFrame Paramater Length=" + ((int) size3));
                }
                size3 = 0;
            }
            if (type != 65 && type != 78) {
                L_BluetoothLog.m114704e("LRC", "Clear Frame Queue");
                separateFrameQueue.clear();
            }
            L_CommFrame l_CommFrame = new L_CommFrame();
            l_CommFrame.setSTX((byte) 2);
            l_CommFrame.setFrameType(type);
            l_CommFrame.setFrameNumber(ErrorCode.ERROR_AITALK_ALREADY_STARTED);
            l_CommFrame.setFrameLength(size3);
            byte bByteValue = (byte) (((byte) (((byte) (((byte) (type ^ ((byte) 90))) ^ ((byte) 90))) ^ ((byte) ((size3 >> 8) & 255)))) ^ ((byte) (size3 & 255)));
            l_CommFrame.setFrameData(l_CommData.getData());
            if (l_CommData.getData() != null) {
                for (int i11 = 0; i11 < l_CommData.getData().size(); i11++) {
                    bByteValue = (byte) (bByteValue ^ l_CommData.getData().get(i11).byteValue());
                }
            }
            l_CommFrame.setFrameLRC(bByteValue);
            l_CommFrame.setETX((byte) 3);
            l_CommFrame.setFrameExtension(FrameExtensionList);
            arrayList.add(l_CommFrame);
            return arrayList;
        }
        if (getCommProtocol() != 1) {
            return null;
        }
        L_BluetoothLog.m114708w("FrameUtil", "new protocol");
        byte type2 = l_CommData.getType();
        short sendFrameNumber2 = (short) (getSendFrameNumber() + 8);
        setSendFrameNumber(sendFrameNumber2);
        L_BluetoothLog.m114704e("LRC", "firstFrameNum = " + ((int) sendFrameNumber2));
        if (type2 == 68) {
            size = l_CommData.getData() != null ? (short) l_CommData.getData().size() : (short) 0;
            L_BluetoothLog.m114703d("FRAMEUTIL", "PackFrame DATA Length=" + ((int) size));
        } else {
            if (type2 == 83) {
                L_BluetoothLog.m114706i("LRC", "++ sendFrameNum(S) = " + getSendFrameNumber());
                L_BluetoothLog.m114703d("FRAMEUTIL", "PackFrame ShutDown");
            } else if (type2 == 67) {
                L_BluetoothLog.m114706i("LRC", "++ sendFrameNum(C) = " + getSendFrameNumber());
                L_BluetoothLog.m114703d("FRAMEUTIL", "PackFrame Cancel");
            } else if (type2 == 65 || type2 == 78) {
                L_BluetoothLog.m114704e("LRC", "=============ACK/NAK=============");
                sendFrameNumber2 = (short) getRecvFrameNumber();
                L_BluetoothLog.m114703d("FRAMEUTIL", "PackFrame Command");
            } else {
                if (type2 != 80) {
                    return null;
                }
                size = l_CommData.getData() != null ? (short) l_CommData.getData().size() : (short) 0;
                L_BluetoothLog.m114703d("FRAMEUTIL", "PackFrame Paramater Lenght=" + ((int) size));
            }
            size = 0;
        }
        L_BluetoothLog.m114703d("FRAMEUTIL", "before pack data remainderLen:" + ((int) size));
        int size4 = size;
        int i12 = sendFrameNumber2;
        int i13 = 0;
        do {
            if (size4 > 0) {
                if (size4 - getMaxFrameSize() >= 0) {
                    listSubList = l_CommData.getData().subList(i13, getMaxFrameSize() + i13);
                    size2 = listSubList.size();
                } else {
                    listSubList = l_CommData.getData().subList(i13, i13 + size4);
                    size2 = listSubList.size();
                }
                i13 += size2;
                size4 -= listSubList.size();
            } else {
                listSubList = null;
            }
            L_BluetoothLog.m114703d("FRAMEUTIL", "remainder data length:" + size4);
            L_CommFrame l_CommFrame2 = new L_CommFrame();
            l_CommFrame2.setSTX((byte) 2);
            l_CommFrame2.setFrameType(type2);
            l_CommFrame2.setFrameNumber(i12);
            i12++;
            if (listSubList != null) {
                l_CommFrame2.setFrameLength((short) listSubList.size());
            } else {
                l_CommFrame2.setFrameLength((short) 0);
            }
            l_CommFrame2.setFrameData(listSubList);
            l_CommFrame2.setETX((byte) 23);
            l_CommFrame2.setFrameExtension(FrameExtensionList);
            L_BluetoothLog.m114703d("LRC", "======SUB LRC=====");
            byte frameType = l_CommFrame2.getFrameType();
            L_BluetoothLog.m114703d("LRC", "LRC ^ Type:" + ((int) type2) + " LRC =" + ((int) frameType));
            byte frameNumber = (byte) (frameType ^ ((byte) ((l_CommFrame2.getFrameNumber() >> 8) & 255)));
            L_BluetoothLog.m114703d("LRC", "LRC ^ Num:" + ((int) ((byte) ((l_CommFrame2.getFrameNumber() >> 8) & 255))) + " LRC =" + ((int) frameNumber));
            byte frameNumber2 = (byte) (frameNumber ^ ((byte) (l_CommFrame2.getFrameNumber() & 255)));
            L_BluetoothLog.m114703d("LRC", "LRC ^ Num:" + ((int) ((byte) (l_CommFrame2.getFrameNumber() & 255))) + " LRC =" + ((int) frameNumber2));
            byte frameLength = (byte) (frameNumber2 ^ ((byte) ((l_CommFrame2.getFrameLength() >> 8) & 255)));
            L_BluetoothLog.m114703d("LRC", "LRC ^ Type:" + ((int) ((byte) ((l_CommFrame2.getFrameLength() >> 8) & 255))) + " LRC =" + ((int) frameLength));
            byte frameLength2 = (byte) (frameLength ^ ((byte) (l_CommFrame2.getFrameLength() & 255)));
            L_BluetoothLog.m114703d("LRC", "LRC ^ Type:" + ((int) ((byte) (l_CommFrame2.getFrameLength() & 255))) + " LRC =" + ((int) frameLength2));
            if (l_CommFrame2.getFrameData() != null) {
                L_BluetoothLog.m114708w("FRAMEUTIL", "commFrame:byteSize = [" + l_CommFrame2.getFrameData().size() + "]");
                for (int i14 = 0; i14 < l_CommFrame2.getFrameData().size(); i14++) {
                    frameLength2 = (byte) (frameLength2 ^ l_CommFrame2.getFrameData().get(i14).byteValue());
                }
            }
            L_BluetoothLog.m114703d("LRC", "LRC = " + ((int) frameLength2));
            l_CommFrame2.setFrameLRC(frameLength2);
            L_BluetoothLog.m114704e("FRAMEUTIL", "send framNumber:" + getSendFrameNumber() + " except receive framNumber:" + ((int) ((byte) (getSendFrameNumber() + 1))));
            arrayList.add(l_CommFrame2);
        } while (size4 > 0);
        ((L_CommFrame) arrayList.get(arrayList.size() - 1)).setETX((byte) 3);
        L_BluetoothLog.m114703d("LRC", "======LRC=====");
        byte b11 = type2;
        L_BluetoothLog.m114703d("LRC", "LRC ^ " + ((int) type2) + " LRC =" + ((int) b11));
        byte b12 = (byte) ((sendFrameNumber2 >> 8) & 255);
        byte b13 = (byte) (b11 ^ b12);
        L_BluetoothLog.m114703d("LRC", "LRC ^ framNumber:" + ((int) b12) + " LRC =" + ((int) b13));
        byte b14 = (byte) (sendFrameNumber2 & 255);
        byte b15 = (byte) (b13 ^ b14);
        L_BluetoothLog.m114703d("LRC", "LRC ^ framNumber:" + ((int) b14) + " LRC =" + ((int) b15));
        byte b16 = (byte) ((size >> 8) & 255);
        byte b17 = (byte) (b15 ^ b16);
        L_BluetoothLog.m114703d("LRC", "LRC ^ len:" + ((int) b16) + " LRC =" + ((int) b17));
        byte b18 = (byte) (size & 255);
        byte bByteValue2 = (byte) (b17 ^ b18);
        L_BluetoothLog.m114703d("LRC", "LRC ^len:" + ((int) b18) + " LRC =" + ((int) bByteValue2));
        for (int i15 = 0; i15 < size; i15++) {
            bByteValue2 = (byte) (l_CommData.getData().get(i15).byteValue() ^ bByteValue2);
        }
        L_BluetoothLog.m114703d("LRC", "LRC = " + ((int) bByteValue2));
        ((L_CommFrame) arrayList.get(arrayList.size() + (-1))).setFrameLRC(bByteValue2);
        return arrayList;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01df A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01e5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static L_CommData UnPackBluetoothFrame(InputStream inputStream, long j11) throws L_FrameParseException, InterruptedException, TimeoutException, IOException {
        byte b11;
        short s11;
        short s12;
        long j12 = j11;
        ArrayList arrayList = new ArrayList();
        FrameState frameState = FrameState.STX;
        L_CommFrame l_CommFrame = new L_CommFrame();
        long jCurrentTimeMillis = System.currentTimeMillis();
        byte b12 = 0;
        short s13 = 0;
        short s14 = 0;
        while (System.currentTimeMillis() - jCurrentTimeMillis <= j12) {
            byte[] bArr = new byte[65543];
            int iBluetoothReadMsg = bluetoothReadMsg(inputStream, bArr, 65543, (int) j12);
            L_BluetoothLog.m114703d("FRAMEUTIL", "receive data");
            int i11 = 0;
            while (iBluetoothReadMsg > 0) {
                switch ($SWITCH_TABLE$com$landicorp$tms_for_noack$L_FrameUtil$FrameState()[frameState.ordinal()]) {
                    case 1:
                        L_BluetoothLog.m114703d("FRAMEUTIL", "STX");
                        byte b13 = bArr[i11];
                        if (b13 != 2) {
                            L_FrameParseException l_FrameParseException = new L_FrameParseException("STX is wrong!");
                            l_FrameParseException.setErrorType(-1);
                            throw l_FrameParseException;
                        }
                        l_CommFrame.setSTX(b13);
                        frameState = FrameState.FRAMETYPE;
                        if (frameState != FrameState.FRAMELRC || s13 != 0) {
                            i11++;
                            iBluetoothReadMsg--;
                        }
                        j12 = j11;
                    case 2:
                        L_BluetoothLog.m114703d("FRAMEUTIL", "FRAMETYPE");
                        byte b14 = bArr[i11];
                        if (b14 != 80 && b14 != 83 && b14 != 65 && b14 != 78 && b14 != 77 && b14 != 68 && b14 != 67) {
                            L_FrameParseException l_FrameParseException2 = new L_FrameParseException("FrameType is wrong!");
                            l_FrameParseException2.setErrorType(-3);
                            throw l_FrameParseException2;
                        }
                        L_BluetoothLog.m114703d("FRAMEUTIL", "FRAMETYPE=" + ((int) bArr[i11]));
                        byte b15 = bArr[i11];
                        b11 = (byte) (b12 ^ b15);
                        l_CommFrame.setFrameType(b15);
                        frameState = FrameState.FRAMENUMBER_HI;
                        b12 = b11;
                        if (frameState != FrameState.FRAMELRC) {
                            i11++;
                            iBluetoothReadMsg--;
                        }
                        j12 = j11;
                        break;
                    case 3:
                        L_BluetoothLog.m114703d("FRAMEUTIL", "FRAMENUMBER_HI");
                        byte b16 = bArr[i11];
                        b11 = (byte) (b12 ^ b16);
                        s11 = (short) (b16 << 8);
                        frameState = FrameState.FRAMENUMBER_LO;
                        s14 = s11;
                        b12 = b11;
                        if (frameState != FrameState.FRAMELRC) {
                        }
                        j12 = j11;
                        break;
                    case 4:
                        L_BluetoothLog.m114703d("FRAMEUTIL", "FRAMENUMBER_LO");
                        s11 = (short) ((bArr[i11] & 255) | s14);
                        if (s11 < 0) {
                            L_FrameParseException l_FrameParseException3 = new L_FrameParseException("FrameNumber is wrong!");
                            l_FrameParseException3.setErrorType(-12);
                            throw l_FrameParseException3;
                        }
                        L_BluetoothLog.m114703d("FRAMEUTIL", "RcvFrameNumber=" + ((int) s11));
                        b11 = (byte) (bArr[i11] ^ b12);
                        l_CommFrame.setFrameNumber(s11);
                        frameState = FrameState.FRAMELENGTH_HI;
                        s14 = s11;
                        b12 = b11;
                        if (frameState != FrameState.FRAMELRC) {
                        }
                        j12 = j11;
                        break;
                    case 5:
                        L_BluetoothLog.m114703d("FRAMEUTIL", "FRAMELENGTH_HI");
                        byte b17 = bArr[i11];
                        b11 = (byte) (b12 ^ b17);
                        s12 = (short) (b17 << 8);
                        frameState = FrameState.FRAMELENGTH_LO;
                        s13 = s12;
                        b12 = b11;
                        if (frameState != FrameState.FRAMELRC) {
                        }
                        j12 = j11;
                        break;
                    case 6:
                        L_BluetoothLog.m114703d("FRAMEUTIL", "FRAMELENGTH_LO");
                        s12 = (short) ((bArr[i11] & 255) | s13);
                        if (s12 < 0 || s12 > 2048) {
                            L_FrameParseException l_FrameParseException4 = new L_FrameParseException("FrameLength is wrong!");
                            l_FrameParseException4.setErrorType(-2);
                            throw l_FrameParseException4;
                        }
                        L_BluetoothLog.m114703d("FRAMEUTIL", "frameLength=" + ((int) s12));
                        b11 = (byte) (bArr[i11] ^ b12);
                        l_CommFrame.setFrameLength(s12);
                        frameState = FrameState.FRAMEDATA;
                        s13 = s12;
                        b12 = b11;
                        if (frameState != FrameState.FRAMELRC) {
                        }
                        j12 = j11;
                        break;
                    case 7:
                        if (arrayList.size() < s13) {
                            byte b18 = bArr[i11];
                            b12 = (byte) (b12 ^ b18);
                            arrayList.add(Byte.valueOf(b18));
                        }
                        if (arrayList.size() == s13) {
                            L_BluetoothLog.m114703d("FRAMEUTIL", "FRAMEDATA");
                            l_CommFrame.setFrameData(arrayList);
                            frameState = FrameState.FRAMELRC;
                        }
                        if (frameState != FrameState.FRAMELRC) {
                        }
                        j12 = j11;
                        break;
                    case 8:
                        L_BluetoothLog.m114703d("FRAMEUTIL", "FRAMELRC");
                        byte b19 = bArr[i11];
                        L_BluetoothLog.m114704e("FRAMEUTIL", "offset:" + i11);
                        if (b12 != b19) {
                            L_FrameParseException l_FrameParseException5 = new L_FrameParseException("FrameLRC is wrong! calcLRC:" + ((int) b12) + " compareLRC:" + ((int) b19));
                            l_FrameParseException5.setErrorType(-4);
                            throw l_FrameParseException5;
                        }
                        l_CommFrame.setFrameLRC(b19);
                        frameState = FrameState.FRAMEETX;
                        if (frameState != FrameState.FRAMELRC) {
                        }
                        j12 = j11;
                        break;
                    case 9:
                        L_BluetoothLog.m114703d("FRAMEUTIL", "FRAMEETX");
                        byte b21 = bArr[i11];
                        if (b21 != 3) {
                            L_FrameParseException l_FrameParseException6 = new L_FrameParseException("ETX is wrong!");
                            l_FrameParseException6.setErrorType(-5);
                            throw l_FrameParseException6;
                        }
                        l_CommFrame.setETX(b21);
                        L_CommData l_CommData = new L_CommData(l_CommFrame.getFrameType(), l_CommFrame.getFrameData());
                        l_CommData.setFrameNum(l_CommFrame.getFrameNumber());
                        return l_CommData;
                    default:
                        if (frameState != FrameState.FRAMELRC) {
                        }
                        j12 = j11;
                        break;
                }
            }
        }
        L_BluetoothLog.m114703d("FRAMEUTIL", HttpHeaders.TIMEOUT);
        throw new TimeoutException("Unpack frame timeout");
    }

    public static int UnPackFrame(List<Byte> list, L_CommData l_CommData) {
        boolean z11;
        short sendFrameNumber2;
        short s11;
        short s12;
        char c11;
        boolean z12;
        int i11;
        L_CommFrame l_CommFrame;
        byte b11 = 77;
        if (getCommProtocol() == 0) {
            if (list.size() < 2) {
                return -2;
            }
            if (2 != list.get(0).byteValue()) {
                return -1;
            }
            byte bByteValue = list.get(1).byteValue();
            if (65 != bByteValue && 68 != bByteValue && 80 != bByteValue && 67 != bByteValue && 83 != bByteValue && 77 != bByteValue && 78 != bByteValue) {
                return -3;
            }
            byte b12 = bByteValue;
            if (list.size() < 8) {
                return bByteValue != 77 ? -2 : -11;
            }
            byte bByteValue2 = (byte) (list.get(2).byteValue() ^ b12);
            list.get(2).byteValue();
            byte bByteValue3 = (byte) (list.get(3).byteValue() ^ bByteValue2);
            list.get(3).byteValue();
            byte bByteValue4 = (byte) (bByteValue3 ^ list.get(4).byteValue());
            short sByteValue = (short) (list.get(4).byteValue() << 8);
            byte bByteValue5 = (byte) (bByteValue4 ^ list.get(5).byteValue());
            short sByteValue2 = (short) (sByteValue | (list.get(5).byteValue() & 255));
            L_BluetoothLog.m114703d("FRAMEUTIL", C39136a.f142301d + ((int) sByteValue2));
            if (65 == bByteValue || 67 == bByteValue || 83 == bByteValue || 78 == bByteValue) {
                if (sByteValue2 != 0) {
                    if (bByteValue != 77) {
                        return -2;
                    }
                    L_BluetoothLog.m114704e("FRAMEUTIL", "type is MESSAGE,ignore the error");
                    return -11;
                }
            } else if (sByteValue2 != list.size() - 8) {
                if (bByteValue == 77) {
                    L_BluetoothLog.m114704e("FRAMEUTIL", "type is MESSAGE,ignore the error");
                    return -11;
                }
                L_BluetoothLog.m114703d("FRAMEUTIL", "PACKLIST SIZE=" + list.size() + "Length=" + ((int) sByteValue2));
                return -2;
            }
            ArrayList arrayList = new ArrayList();
            int i12 = 6;
            while (i12 < sByteValue2 + 6) {
                bByteValue5 = (byte) (bByteValue5 ^ list.get(i12).byteValue());
                arrayList.add(list.get(i12));
                i12++;
            }
            int i13 = i12 + 1;
            if (bByteValue5 != list.get(i12).byteValue()) {
                if (bByteValue != 77) {
                    return -4;
                }
                L_BluetoothLog.m114704e("FRAMEUTIL", "type is MESSAGE,ignore the error");
                return -11;
            }
            if (3 != list.get(i13).byteValue()) {
                if (bByteValue != 77) {
                    return -5;
                }
                L_BluetoothLog.m114704e("FRAMEUTIL", "type is MESSAGE,ignore the error");
                return -11;
            }
            if (bByteValue == 68) {
                L_BluetoothLog.m114703d("FRAMEUTIL", "Receive Data");
                l_CommData.setType(bByteValue);
                l_CommData.setData(arrayList);
            } else if (bByteValue == 67) {
                L_BluetoothLog.m114703d("FRAMEUTIL", "Receive Cancel");
                l_CommData.setType(bByteValue);
                l_CommData.setData(null);
            } else if (bByteValue == 83) {
                L_BluetoothLog.m114703d("FRAMEUTIL", "Receive ShutDown");
                l_CommData.setType(bByteValue);
                l_CommData.setData(null);
            } else if (bByteValue == 65 || bByteValue == 78) {
                L_BluetoothLog.m114703d("FRAMEUTIL", "Receive Command or NAK");
                l_CommData.setType(bByteValue);
                l_CommData.setData(null);
            } else if (bByteValue == 80) {
                L_BluetoothLog.m114703d("FRAMEUTIL", "Receive Paramater");
                l_CommData.setType(bByteValue);
                l_CommData.setData(arrayList);
            } else if (bByteValue == 77) {
                L_BluetoothLog.m114703d("FRAMEUTIL", "Receive Message");
                l_CommData.setType(bByteValue);
                l_CommData.setData(arrayList);
            } else {
                l_CommData.setType(bByteValue);
                l_CommData.setData(arrayList);
            }
            return 0;
        }
        if (getCommProtocol() != 1) {
            return -13;
        }
        L_CommFrame l_CommFrame2 = new L_CommFrame();
        if (list.size() < 2) {
            L_BluetoothLog.m114704e("WAV2CMD", "Unpack FRAME_LENGTH_ERROR");
            return -2;
        }
        if (2 != list.get(0).byteValue()) {
            L_BluetoothLog.m114704e("WAV2CMD", "Unpack FRAME_STX_ERROR");
            return -1;
        }
        l_CommFrame2.setSTX((byte) 2);
        byte bByteValue6 = list.get(1).byteValue();
        if (65 != bByteValue6 && 68 != bByteValue6 && 80 != bByteValue6 && 67 != bByteValue6 && 83 != bByteValue6 && 77 != bByteValue6 && 78 != bByteValue6) {
            L_BluetoothLog.m114704e("WAV2CMD", "Unpack FRAME_TYPE_ERROR");
            return -3;
        }
        l_CommFrame2.setFrameType(bByteValue6);
        if (list.size() < 8) {
            if (bByteValue6 != 77) {
                L_BluetoothLog.m114704e("WAV2CMD", "Unpack FRAME_TYPE_ERROR [2]");
                return -2;
            }
            L_BluetoothLog.m114704e("WAV2CMD", "Unpack FRAME_IGNORE_ERROR");
            return -11;
        }
        int iByteValue = ((list.get(2).byteValue() << 8) & 65280) | (list.get(3).byteValue() & 255);
        L_BluetoothLog.m114704e("FRAMEUTIL", "current FrameNumber:" + iByteValue + " expect FrameNumber:" + getRecvFrameNumber());
        if (65 == bByteValue6) {
            if (((short) (iByteValue - getSendFrameNumber())) == 1) {
                sendFrameNumber2 = (short) iByteValue;
                s12 = sendFrameNumber2;
                z11 = true;
                c11 = 1;
                z12 = false;
                s11 = 0;
            } else if (((short) (getSendFrameNumber() - iByteValue)) == 0) {
                L_BluetoothLog.m114704e("FRAMEUTIL", "接收重发应答�?..接收到的 frame = " + iByteValue + " 保存的sendframe = " + getSendFrameNumber());
                z11 = false;
                s12 = 0;
                c11 = 0;
                z12 = true;
                s11 = 0;
            } else {
                L_BluetoothLog.m114704e("FRAMEUTIL", "接收错误应答�?..接收到的 frame = " + iByteValue + " 保存的sendframe = " + getSendFrameNumber());
                z11 = false;
                s12 = 0;
                c11 = 0;
                z12 = false;
                s11 = 0;
            }
        } else if (68 == bByteValue6) {
            if (bHavnotRecvDataFlag || ((short) (iByteValue - getRecvFrameNumber())) == 0) {
                s11 = (short) (iByteValue + 1);
                z11 = true;
                s12 = 0;
                c11 = 2;
                z12 = false;
            } else if (((short) (getRecvFrameNumber() - iByteValue)) == 1) {
                L_BluetoothLog.m114704e("FRAMEUTIL", "接收DATA重发�?..接收到的 frame = " + iByteValue + " 保存的recvframe = " + getRecvFrameNumber());
                z11 = false;
                s12 = 0;
                c11 = 0;
                z12 = true;
                s11 = 0;
            } else {
                L_BluetoothLog.m114704e("FRAMEUTIL", "接收DATA帧错�?..接收到的 frame = " + iByteValue + " 保存的recvframe = " + getRecvFrameNumber());
                z11 = false;
                s12 = 0;
                c11 = 0;
                z12 = false;
                s11 = 0;
            }
        } else if (80 == bByteValue6) {
            sendFrameNumber2 = (short) (getSendFrameNumber() + 1);
            s12 = sendFrameNumber2;
            z11 = true;
            c11 = 1;
            z12 = false;
            s11 = 0;
        } else {
            L_BluetoothLog.m114704e("FRAMEUTIL", "接收其他类型不判�?..接收frame = " + iByteValue + " 保存recvframe = " + getRecvFrameNumber() + " 保存sendframe = " + getSendFrameNumber());
            z11 = true;
            s12 = 0;
            c11 = 0;
            z12 = false;
            s11 = 0;
        }
        l_CommFrame2.setFrameNumber(iByteValue);
        short sByteValue3 = (short) (((short) (list.get(4).byteValue() << 8)) | (list.get(5).byteValue() & 255));
        L_BluetoothLog.m114703d("FRAMEUTIL", C39136a.f142301d + ((int) sByteValue3));
        if (65 == bByteValue6 || 67 == bByteValue6 || 83 == bByteValue6 || 78 == bByteValue6) {
            if (sByteValue3 != 0) {
                return bByteValue6 != 77 ? -2 : -11;
            }
        } else if (sByteValue3 != list.size() - 8) {
            L_BluetoothLog.m114703d("FRAMEUTIL", "PACKLIST SIZE=" + list.size() + "Length=" + ((int) sByteValue3));
            return bByteValue6 != 77 ? -2 : -11;
        }
        l_CommFrame2.setFrameLength(sByteValue3);
        ArrayList arrayList2 = new ArrayList();
        int i14 = 6;
        while (i14 < sByteValue3 + 6) {
            arrayList2.add(list.get(i14));
            i14++;
            l_CommFrame2 = l_CommFrame2;
            b11 = 77;
        }
        l_CommFrame2.setFrameData(arrayList2);
        int i15 = i14 + 1;
        byte bByteValue7 = list.get(i14).byteValue();
        l_CommFrame2.setFrameLRC(bByteValue7);
        if (23 != list.get(i15).byteValue() && 3 != list.get(i15).byteValue()) {
            return bByteValue6 != b11 ? -5 : -11;
        }
        l_CommFrame2.setETX(list.get(i15).byteValue());
        L_BluetoothLog.m114703d("LRC", "^^^^^^^recv data^^^^^^");
        if (23 == list.get(i15).byteValue()) {
            L_BluetoothLog.m114703d("FRAMEUTIL", "Recv Frame ETB");
            List<Byte> frameData = l_CommFrame2.getFrameData();
            byte frameType = (byte) (((byte) (((byte) (((byte) (l_CommFrame2.getFrameType() ^ ((byte) ((l_CommFrame2.getFrameNumber() >> 8) & 255)))) ^ ((byte) (l_CommFrame2.getFrameNumber() & 255)))) ^ ((byte) ((l_CommFrame2.getFrameLength() >> 8) & 255)))) ^ ((byte) (l_CommFrame2.getFrameLength() & 255)));
            for (int i16 = 0; i16 < frameData.size(); i16++) {
                frameType = (byte) (frameType ^ frameData.get(i16).byteValue());
            }
            if (frameType != l_CommFrame2.getFrameLRC()) {
                L_BluetoothLog.m114704e("LRC", "ETB LRC WRONG " + ((int) l_CommFrame2.getFrameType()) + " LRC=" + ((int) frameType) + Constants.COLON_SEPARATOR + ((int) l_CommFrame2.getFrameLRC()));
                return -4;
            }
            L_BluetoothLog.m114703d("LRC", "ETB LRC OK" + ((int) l_CommFrame2.getFrameType()) + " LRC=" + ((int) frameType));
            l_CommData.setFrameOver(false);
            if (!z11) {
                if (z12) {
                    return 11;
                }
                L_BluetoothLog.m114704e("FRAMEUTIL", "FrameNumber is Wrong");
                return -12;
            }
            L_BluetoothLog.m114704e("LRC", "ETB Add queue");
            separateFrameQueue.offer(l_CommFrame2);
            l_CommData.setType(l_CommFrame2.getFrameType());
            l_CommData.setData(l_CommFrame2.getFrameData());
            l_CommData.setFrameNum(l_CommFrame2.getFrameNumber());
            L_BluetoothLog.m114704e("FRAMEUTIL", "ETB 正确");
            if ((c11 & 1) == 1) {
                setSendFrameNumber(s12);
                L_BluetoothLog.m114704e("FRAMEUTIL", "发�?帧号更新 = " + getSendFrameNumber());
            }
            if ((c11 & 2) == 2) {
                setRecvFrameNumber(s11);
                L_BluetoothLog.m114704e("FRAMEUTIL", "接收帧号更新 = " + getRecvFrameNumber());
            }
            if (68 != bByteValue6 || !bHavnotRecvDataFlag) {
                return 1;
            }
            bHavnotRecvDataFlag = false;
            subFrameBeginNum = (short) iByteValue;
            L_BluetoothLog.m114704e("FRAMEUTIL", "重置首帧  = " + subFrameBeginNum);
            return 1;
        }
        short s13 = s11;
        L_BluetoothLog.m114703d("FRAMEUTIL", "Recv Frame ETX");
        l_CommData.setFrameOver(true);
        if (!z11) {
            L_CommFrame l_CommFrame3 = l_CommFrame2;
            L_BluetoothLog.m114704e("FRAMEUTIL", "FrameNumber is Wrong");
            byte frameType2 = (byte) (((byte) (((byte) (((byte) (l_CommFrame3.getFrameType() ^ ((byte) ((l_CommFrame3.getFrameNumber() >> 8) & 255)))) ^ ((byte) (l_CommFrame3.getFrameNumber() & 255)))) ^ ((byte) ((l_CommFrame3.getFrameLength() >> 8) & 255)))) ^ ((byte) (l_CommFrame3.getFrameLength() & 255)));
            if (l_CommFrame3.getFrameData() != null) {
                for (int i17 = 0; i17 < l_CommFrame3.getFrameData().size(); i17++) {
                    frameType2 = (byte) (frameType2 ^ l_CommFrame3.getFrameData().get(i17).byteValue());
                }
            }
            if (frameType2 != bByteValue7) {
                L_BluetoothLog.m114704e("LRC", " - ETX LRC FAIL " + ((int) l_CommFrame3.getFrameType()));
                return bByteValue6 != 77 ? -4 : -11;
            }
            if (z12) {
                i11 = 11;
            } else {
                L_BluetoothLog.m114704e("FRAMEUTIL", "ETX 帧号错误，仍然SUCCESS");
                if ((c11 & 1) == 1) {
                    setSendFrameNumber(s12);
                    L_BluetoothLog.m114704e("FRAMEUTIL", "发�?帧号更新 = " + getSendFrameNumber());
                }
                if ((c11 & 2) == 2) {
                    setRecvFrameNumber(s13);
                    L_BluetoothLog.m114704e("FRAMEUTIL", "接收帧号更新 = " + getRecvFrameNumber());
                }
                if (68 == bByteValue6 && bHavnotRecvDataFlag) {
                    bHavnotRecvDataFlag = false;
                    subFrameBeginNum = (short) iByteValue;
                    L_BluetoothLog.m114704e("FRAMEUTIL", "重置首帧  = " + subFrameBeginNum);
                }
                i11 = 0;
            }
            L_BluetoothLog.m114703d("LRC", " - ETX LRC OK " + ((int) l_CommFrame3.getFrameType()) + " LRC = " + ((int) frameType2));
            L_BluetoothLog.m114704e("LRC", "Clear Frame Queue");
            separateFrameQueue.clear();
            l_CommData.setType(l_CommFrame3.getFrameType());
            l_CommData.setData(l_CommFrame3.getFrameData());
            l_CommData.setFrameNum(l_CommFrame3.getFrameNumber());
            return i11;
        }
        List<Byte> arrayList3 = new ArrayList<>();
        L_BluetoothLog.m114704e("LRC", "ETB num = " + separateFrameQueue.size());
        boolean z13 = true;
        byte frameType3 = 0;
        for (L_CommFrame l_CommFrame4 : separateFrameQueue) {
            if (l_CommFrame4.getFrameData() != null) {
                l_CommFrame = l_CommFrame2;
                if (l_CommFrame4.getFrameType() != l_CommFrame.getFrameType()) {
                    L_BluetoothLog.m114704e("LRC", "发现不同TYPE �?" + ((int) l_CommFrame.getFrameType()) + " frameType = " + ((int) l_CommFrame4.getFrameType()));
                    l_CommFrame2 = l_CommFrame;
                    b11 = 77;
                } else {
                    arrayList3.addAll(l_CommFrame4.getFrameData());
                }
            } else {
                l_CommFrame = l_CommFrame2;
            }
            if (z13) {
                frameType3 = (byte) (((byte) (((byte) (l_CommFrame4.getFrameType() ^ frameType3)) ^ ((byte) ((l_CommFrame4.getFrameNumber() >> 8) & 255)))) ^ ((byte) (l_CommFrame4.getFrameNumber() & 255)));
                l_CommFrame2 = l_CommFrame;
                z13 = false;
            } else {
                l_CommFrame2 = l_CommFrame;
            }
            b11 = 77;
        }
        if (l_CommFrame2.getFrameData() != null) {
            arrayList3.addAll(l_CommFrame2.getFrameData());
        }
        if (z13) {
            frameType3 = (byte) (((byte) (((byte) (l_CommFrame2.getFrameType() ^ frameType3)) ^ ((byte) ((l_CommFrame2.getFrameNumber() >> 8) & 255)))) ^ ((byte) (l_CommFrame2.getFrameNumber() & 255)));
        }
        byte size = (byte) (((byte) (((byte) ((arrayList3.size() >> 8) & 255)) ^ frameType3)) ^ ((byte) (arrayList3.size() & 255)));
        L_BluetoothLog.m114704e("FRAMEUTIL", "All Frame Size" + arrayList3.size());
        for (int i18 = 0; i18 < arrayList3.size(); i18++) {
            size = (byte) (size ^ arrayList3.get(i18).byteValue());
        }
        L_BluetoothLog.m114703d("FRAMEUTIL", "clacLRC:" + ((int) size) + " compareLRC:" + ((int) bByteValue7));
        if (size != bByteValue7) {
            L_BluetoothLog.m114704e("LRC", "ETX LRC WRONG " + ((int) l_CommFrame2.getFrameType()));
            return bByteValue6 != b11 ? -4 : -11;
        }
        L_BluetoothLog.m114704e("LRC", "Clear Frame Queue");
        L_BluetoothLog.m114704e("FRAMEUTIL", "ETX 正确");
        separateFrameQueue.clear();
        l_CommData.setType(l_CommFrame2.getFrameType());
        l_CommData.setData(arrayList3);
        if ((c11 & 1) == 1) {
            setSendFrameNumber(s12);
            L_BluetoothLog.m114704e("FRAMEUTIL", "发�?帧号更新 = " + getSendFrameNumber());
        }
        if ((c11 & 2) == 2) {
            setRecvFrameNumber(s13);
            L_BluetoothLog.m114704e("FRAMEUTIL", "接收帧号更新 = " + getRecvFrameNumber());
        }
        if (68 == bByteValue6 && bHavnotRecvDataFlag) {
            bHavnotRecvDataFlag = false;
            subFrameBeginNum = (short) iByteValue;
            L_BluetoothLog.m114704e("FRAMEUTIL", "重置首帧  = " + subFrameBeginNum);
        }
        L_BluetoothLog.m114703d("LRC", "ETX LRC OK " + ((int) l_CommFrame2.getFrameType()) + " LRC = " + ((int) size));
        return 0;
    }

    public static int bluetoothReadMsg(InputStream inputStream, byte[] bArr, int i11, int i12) throws InterruptedException, IOException {
        String str;
        long j11;
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i13 = i11;
        byte[] bArr2 = new byte[i13];
        String str2 = "FRAMEUTIL";
        L_BluetoothLog.m114706i("FRAMEUTIL", "bluetoothReadMsg read...");
        int i14 = 0;
        int i15 = 0;
        boolean z11 = false;
        boolean z12 = false;
        while (true) {
            try {
                str = str2;
                if (System.currentTimeMillis() - jCurrentTimeMillis >= i12 || i14 >= i13) {
                    break;
                }
                try {
                    int iAvailable = inputStream.available();
                    if (iAvailable == 0) {
                        j11 = 10;
                        Thread.sleep(10L);
                    } else if (z11) {
                        j11 = 10;
                    } else {
                        i15 = inputStream.read(bArr2);
                        if (i15 < 6) {
                            L_BluetoothLog.m114706i(str, "head length is less than 6");
                            return 0;
                        }
                        j11 = 10;
                        int i16 = ((short) (bArr2[4] << 8)) | (bArr2[5] & 255);
                        L_BluetoothLog.m114706i(str, "framHeadBuf--recv len=" + i15 + ",frameLength=" + i16);
                        System.arraycopy(bArr2, 0, bArr, 0, 6);
                        i13 = i16 + 2;
                        if (i15 >= 8) {
                            int i17 = i16 + 8;
                            if (i15 >= i17) {
                                L_BluetoothLog.m114706i(str, "all frame in one read");
                                System.arraycopy(bArr2, 0, bArr, 0, i17);
                                return i15;
                            }
                            L_BluetoothLog.m114706i(str, "the readed data len less than frameLength+8,continue read...");
                            System.arraycopy(bArr2, 0, bArr, 0, i15);
                            z12 = true;
                        }
                    }
                    if (!z11 && iAvailable != 0) {
                        iAvailable = inputStream.available();
                        z11 = true;
                    }
                    if (iAvailable != 0) {
                        byte[] bArr3 = (iAvailable < 0 || i14 + iAvailable > i13) ? new byte[i13 - i14] : new byte[iAvailable];
                        int i18 = inputStream.read(bArr3);
                        L_BluetoothLog.m114706i(str, "input.read() success,len=" + i18);
                        if (i18 != 0) {
                            if (z12) {
                                System.arraycopy(bArr3, 0, bArr, i14 + i15, i18);
                            } else {
                                System.arraycopy(bArr3, 0, bArr, i14 + 6, i18);
                            }
                            i14 += i18;
                        }
                    } else {
                        Thread.sleep(j11);
                    }
                    str2 = str;
                } catch (IOException e11) {
                    e = e11;
                    e.printStackTrace();
                    if (i14 == 0) {
                        i14 = -1;
                    }
                    L_BluetoothLog.m114706i(str, "receive length:" + i14 + i15);
                    return i14 + i15;
                } catch (InterruptedException e12) {
                    e = e12;
                    e.printStackTrace();
                    L_BluetoothLog.m114706i(str, "receive length:" + i14 + i15);
                    return i14 + i15;
                }
            } catch (IOException e13) {
                e = e13;
                str = str2;
            } catch (InterruptedException e14) {
                e = e14;
                str = str2;
            }
        }
    }

    public static byte getCommProtocol() {
        return commProtocol;
    }

    public static int getMaxFrameSize() {
        return maxFrameSize;
    }

    public static boolean getRecvDataFlag() {
        return bHavnotRecvDataFlag;
    }

    public static int getRecvFrameNumber() {
        return recvFrameNumber;
    }

    public static int getSendFrameNumber() {
        return sendFrameNumber;
    }

    public static void setCommProtocol(byte b11) {
        commProtocol = b11;
    }

    public static void setMaxFrameSize(int i11) {
        maxFrameSize = i11;
    }

    public static L_CommFrame PackBluetoothFrame(L_CommData l_CommData) {
        short size;
        byte type = l_CommData.getType();
        L_BluetoothLog.m114703d("FRAMEUTIL", "PackBluetoothFrame--commFrameType=" + ((int) type));
        if (type == 68) {
            if (l_CommData.getData() != null) {
                size = (short) l_CommData.getData().size();
            } else {
                size = 0;
            }
            L_BluetoothLog.m114703d("FRAMEUTIL", "PackFrame DATA Length=" + ((int) size));
        } else {
            if (type == 83) {
                L_BluetoothLog.m114703d("FRAMEUTIL", "PackFrame ShutDown");
            } else if (type == 67) {
                L_BluetoothLog.m114703d("FRAMEUTIL", "PackFrame Cancel");
            } else if (type == 65) {
                L_BluetoothLog.m114703d("FRAMEUTIL", "PackFrame Command");
            } else if (type == 78) {
                L_BluetoothLog.m114703d("FRAMEUTIL", "PackFrame NAK");
            } else {
                if (type != 80) {
                    return null;
                }
                if (l_CommData.getData() != null) {
                    size = (short) l_CommData.getData().size();
                } else {
                    size = 0;
                }
                L_BluetoothLog.m114703d("FRAMEUTIL", "PackFrame Paramater Lenght=" + ((int) size));
            }
            size = 0;
        }
        byte sendFrameNumber2 = (byte) (((byte) (((byte) (((byte) (type ^ ((byte) ((getSendFrameNumber() >> 8) & 255)))) ^ ((byte) (getSendFrameNumber() & 255)))) ^ ((byte) ((size >> 8) & 255)))) ^ ((byte) (size & 255)));
        for (int i11 = 0; i11 < size; i11++) {
            sendFrameNumber2 = (byte) (sendFrameNumber2 ^ l_CommData.getData().get(i11).byteValue());
        }
        L_CommFrame l_CommFrame = new L_CommFrame();
        l_CommFrame.setSTX((byte) 2);
        l_CommFrame.setFrameType(type);
        l_CommFrame.setFrameNumber(getSendFrameNumber());
        if (l_CommData.getData() != null) {
            l_CommFrame.setFrameLength((short) l_CommData.getData().size());
        } else {
            l_CommFrame.setFrameLength((short) 0);
        }
        l_CommFrame.setFrameData(l_CommData.getData());
        l_CommFrame.setFrameLRC(sendFrameNumber2);
        l_CommFrame.setETX((byte) 3);
        l_CommFrame.setFrameExtension(null);
        short sendFrameNumber3 = (short) getSendFrameNumber();
        L_BluetoothLog.m114703d("FRAMEUTIL", "sendFrameNumber_this=" + (sendFrameNumber3 & C35467d2.f133506d));
        short s11 = (short) (sendFrameNumber3 + 8);
        L_BluetoothLog.m114703d("FRAMEUTIL", "sendFrameNumber_next=" + (65535 & s11));
        if (s11 == 0) {
            setSendFrameNumber((short) 0);
            return l_CommFrame;
        }
        setSendFrameNumber(s11);
        return l_CommFrame;
    }

    public static void init(int i11, short s11, short s12, byte b11) {
        setMaxFrameSize(i11);
        setSendFrameNumber(s11);
        setRecvFrameNumber(s12);
        setCommProtocol(b11);
        FrameExtensionList.clear();
        for (int i12 = 0; i12 < 10; i12++) {
            FrameExtensionList.add((byte) 5);
        }
    }

    private static void setRecvFrameNumber(short s11) {
        recvFrameNumber = s11 & C35467d2.f133506d;
    }

    public static void setSendFrameNumber(short s11) {
        sendFrameNumber = s11 & C35467d2.f133506d;
    }

    public static int Bit2Frame(String str, List<Byte> list) {
        BitSet bitSet = new BitSet();
        if (str.length() % 11 != 0) {
            str = str.substring(0, str.length() - (str.length() % 11));
        }
        if (str.length() == 0 || str.length() % 11 != 0) {
            return -6;
        }
        for (int i11 = 0; i11 < str.length(); i11++) {
            if (str.charAt(i11) == '1') {
                bitSet.set(i11, true);
            } else {
                if (str.charAt(i11) != '0') {
                    return -7;
                }
                bitSet.set(i11, false);
            }
        }
        int i12 = 0;
        int i13 = 0;
        while (i12 < str.length()) {
            int i14 = i12 + 11;
            BitSet bitSet2 = bitSet.get(i12, i14);
            byte b11 = 0;
            for (int i15 = 0; i15 < bitSet2.length(); i15++) {
                if (i15 == 0 && bitSet2.get(i15)) {
                    return -8;
                }
                if (i15 == 9) {
                    int i16 = i13 % 2;
                    if (i16 == 0 && bitSet2.get(i15) && i16 == 1 && !bitSet2.get(i15)) {
                        return -9;
                    }
                } else {
                    if (i15 == 10 && !bitSet2.get(i15)) {
                        return -10;
                    }
                    if (bitSet2.get(i15)) {
                        i13++;
                        b11 = (byte) (b11 | (1 << (i15 - 1)));
                    }
                }
            }
            list.add(Byte.valueOf(b11));
            bitSet2.clear();
            i12 = i14;
        }
        return 0;
    }
}
