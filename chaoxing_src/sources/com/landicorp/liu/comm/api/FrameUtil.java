package com.landicorp.liu.comm.api;

import com.iflytek.cloud.ErrorCode;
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
public class FrameUtil {
    private static /* synthetic */ int[] $SWITCH_TABLE$com$landicorp$liu$comm$api$FrameUtil$FrameState = null;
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
    private static Queue<CommFrame> separateFrameQueue = new LinkedList();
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
            BluetoothLog.m114694e("FRAMEUTIL", "BIT2FRAME FAILED:" + i16 + " " + i15);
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

    public static /* synthetic */ int[] $SWITCH_TABLE$com$landicorp$liu$comm$api$FrameUtil$FrameState() {
        int[] iArr = $SWITCH_TABLE$com$landicorp$liu$comm$api$FrameUtil$FrameState;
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
        $SWITCH_TABLE$com$landicorp$liu$comm$api$FrameUtil$FrameState = iArr2;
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

    public static List<CommFrame> PackFrame(CommData commData) {
        short size;
        List<Byte> listSubList;
        int size2;
        short size3;
        ArrayList arrayList = new ArrayList();
        if (getCommProtocol() == 0) {
            BluetoothLog.m114698w("FrameUtil", "old protocol");
            byte type = commData.getType();
            if (type == 68) {
                size3 = commData.getData() != null ? (short) commData.getData().size() : (short) 0;
                BluetoothLog.m114698w("FRAMEUTIL", "PackFrame Data Lenght=" + ((int) size3));
            } else {
                if (type == 83) {
                    BluetoothLog.m114698w("FRAMEUTIL", "PackFrame ShutDown");
                    if (commData.getData() != null) {
                        BluetoothLog.m114694e("FRAMEUTIL", "Data and type not match");
                        return null;
                    }
                } else if (type == 67) {
                    BluetoothLog.m114698w("FRAMEUTIL", "PackFrame Cancel");
                    if (commData.getData() != null) {
                        BluetoothLog.m114694e("FRAMEUTIL", "Data and type not match");
                        return null;
                    }
                } else if (type == 65 || type == 78) {
                    BluetoothLog.m114698w("FRAMEUTIL", "PackFrame Command");
                    if (commData.getData() != null) {
                        BluetoothLog.m114694e("FRAMEUTIL", "Data and type not match");
                        return null;
                    }
                } else if (type == 80) {
                    size3 = commData.getData() != null ? (short) commData.getData().size() : (short) 0;
                    BluetoothLog.m114698w("FRAMEUTIL", "PackFrame Paramater Length=" + ((int) size3));
                }
                size3 = 0;
            }
            if (type != 65 && type != 78) {
                BluetoothLog.m114694e("LRC", "Clear Frame Queue");
                separateFrameQueue.clear();
            }
            CommFrame commFrame = new CommFrame();
            commFrame.setSTX((byte) 2);
            commFrame.setFrameType(type);
            commFrame.setFrameNumber(ErrorCode.ERROR_AITALK_ALREADY_STARTED);
            commFrame.setFrameLength(size3);
            byte bByteValue = (byte) (((byte) (((byte) (((byte) (type ^ ((byte) 90))) ^ ((byte) 90))) ^ ((byte) ((size3 >> 8) & 255)))) ^ ((byte) (size3 & 255)));
            commFrame.setFrameData(commData.getData());
            if (commData.getData() != null) {
                for (int i11 = 0; i11 < commData.getData().size(); i11++) {
                    bByteValue = (byte) (bByteValue ^ commData.getData().get(i11).byteValue());
                }
            }
            commFrame.setFrameLRC(bByteValue);
            commFrame.setETX((byte) 3);
            commFrame.setFrameExtension(FrameExtensionList);
            arrayList.add(commFrame);
            return arrayList;
        }
        if (getCommProtocol() != 1) {
            return null;
        }
        BluetoothLog.m114698w("FrameUtil", "new protocol");
        byte type2 = commData.getType();
        short sendFrameNumber2 = (short) (getSendFrameNumber() + 8);
        setSendFrameNumber(sendFrameNumber2);
        BluetoothLog.m114694e("LRC", "firstFrameNum = " + ((int) sendFrameNumber2));
        if (type2 == 68) {
            size = commData.getData() != null ? (short) commData.getData().size() : (short) 0;
            BluetoothLog.m114698w("FRAMEUTIL", "PackFrame DATA Length=" + ((int) size));
        } else {
            if (type2 == 83) {
                BluetoothLog.m114698w("LRC", "++ sendFrameNum(S) = " + getSendFrameNumber());
                BluetoothLog.m114698w("FRAMEUTIL", "PackFrame ShutDown");
            } else if (type2 == 67) {
                BluetoothLog.m114698w("LRC", "++ sendFrameNum(C) = " + getSendFrameNumber());
                BluetoothLog.m114698w("FRAMEUTIL", "PackFrame Cancel");
            } else if (type2 == 65 || type2 == 78) {
                BluetoothLog.m114694e("LRC", "=============ACK/NAK=============");
                sendFrameNumber2 = (short) getRecvFrameNumber();
                BluetoothLog.m114698w("FRAMEUTIL", "PackFrame Command");
            } else {
                if (type2 != 80) {
                    return null;
                }
                size = commData.getData() != null ? (short) commData.getData().size() : (short) 0;
                BluetoothLog.m114698w("FRAMEUTIL", "PackFrame Paramater Lenght=" + ((int) size));
            }
            size = 0;
        }
        BluetoothLog.m114698w("FRAMEUTIL", "before pack data remainderLen:" + ((int) size));
        int size4 = size;
        int i12 = sendFrameNumber2;
        int i13 = 0;
        do {
            if (size4 > 0) {
                if (size4 - getMaxFrameSize() >= 0) {
                    listSubList = commData.getData().subList(i13, getMaxFrameSize() + i13);
                    size2 = listSubList.size();
                } else {
                    listSubList = commData.getData().subList(i13, i13 + size4);
                    size2 = listSubList.size();
                }
                i13 += size2;
                size4 -= listSubList.size();
            } else {
                listSubList = null;
            }
            BluetoothLog.m114698w("FRAMEUTIL", "remainder data length:" + size4);
            CommFrame commFrame2 = new CommFrame();
            commFrame2.setSTX((byte) 2);
            commFrame2.setFrameType(type2);
            commFrame2.setFrameNumber(i12);
            i12++;
            if (listSubList != null) {
                commFrame2.setFrameLength((short) listSubList.size());
            } else {
                commFrame2.setFrameLength((short) 0);
            }
            commFrame2.setFrameData(listSubList);
            commFrame2.setETX((byte) 23);
            commFrame2.setFrameExtension(FrameExtensionList);
            BluetoothLog.m114698w("LRC", "======SUB LRC=====");
            byte frameType = commFrame2.getFrameType();
            BluetoothLog.m114698w("LRC", "LRC ^ Type:" + ((int) type2) + " LRC =" + ((int) frameType));
            byte frameNumber = (byte) (frameType ^ ((byte) ((commFrame2.getFrameNumber() >> 8) & 255)));
            BluetoothLog.m114698w("LRC", "LRC ^ Num:" + ((int) ((byte) ((commFrame2.getFrameNumber() >> 8) & 255))) + " LRC =" + ((int) frameNumber));
            byte frameNumber2 = (byte) (frameNumber ^ ((byte) (commFrame2.getFrameNumber() & 255)));
            BluetoothLog.m114698w("LRC", "LRC ^ Num:" + ((int) ((byte) (commFrame2.getFrameNumber() & 255))) + " LRC =" + ((int) frameNumber2));
            byte frameLength = (byte) (frameNumber2 ^ ((byte) ((commFrame2.getFrameLength() >> 8) & 255)));
            BluetoothLog.m114698w("LRC", "LRC ^ Type:" + ((int) ((byte) ((commFrame2.getFrameLength() >> 8) & 255))) + " LRC =" + ((int) frameLength));
            byte frameLength2 = (byte) (frameLength ^ ((byte) (commFrame2.getFrameLength() & 255)));
            BluetoothLog.m114698w("LRC", "LRC ^ Type:" + ((int) ((byte) (commFrame2.getFrameLength() & 255))) + " LRC =" + ((int) frameLength2));
            if (commFrame2.getFrameData() != null) {
                BluetoothLog.m114698w("FRAMEUTIL", "commFrame:byteSize = [" + commFrame2.getFrameData().size() + "]");
                for (int i14 = 0; i14 < commFrame2.getFrameData().size(); i14++) {
                    frameLength2 = (byte) (frameLength2 ^ commFrame2.getFrameData().get(i14).byteValue());
                }
            }
            BluetoothLog.m114698w("LRC", "LRC = " + ((int) frameLength2));
            commFrame2.setFrameLRC(frameLength2);
            BluetoothLog.m114694e("FRAMEUTIL", "send framNumber:" + getSendFrameNumber() + " except receive framNumber:" + ((int) ((byte) (getSendFrameNumber() + 1))));
            arrayList.add(commFrame2);
        } while (size4 > 0);
        ((CommFrame) arrayList.get(arrayList.size() - 1)).setETX((byte) 3);
        BluetoothLog.m114698w("LRC", "======LRC=====");
        byte b11 = type2;
        BluetoothLog.m114698w("LRC", "LRC ^ " + ((int) type2) + " LRC =" + ((int) b11));
        byte b12 = (byte) ((sendFrameNumber2 >> 8) & 255);
        byte b13 = (byte) (b11 ^ b12);
        BluetoothLog.m114698w("LRC", "LRC ^ framNumber:" + ((int) b12) + " LRC =" + ((int) b13));
        byte b14 = (byte) (sendFrameNumber2 & 255);
        byte b15 = (byte) (b13 ^ b14);
        BluetoothLog.m114698w("LRC", "LRC ^ framNumber:" + ((int) b14) + " LRC =" + ((int) b15));
        byte b16 = (byte) ((size >> 8) & 255);
        byte b17 = (byte) (b15 ^ b16);
        BluetoothLog.m114698w("LRC", "LRC ^ len:" + ((int) b16) + " LRC =" + ((int) b17));
        byte b18 = (byte) (size & 255);
        byte bByteValue2 = (byte) (b17 ^ b18);
        BluetoothLog.m114698w("LRC", "LRC ^len:" + ((int) b18) + " LRC =" + ((int) bByteValue2));
        for (int i15 = 0; i15 < size; i15++) {
            bByteValue2 = (byte) (commData.getData().get(i15).byteValue() ^ bByteValue2);
        }
        BluetoothLog.m114698w("LRC", "LRC = " + ((int) bByteValue2));
        ((CommFrame) arrayList.get(arrayList.size() + (-1))).setFrameLRC(bByteValue2);
        return arrayList;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01df A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01e5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static CommData UnPackBluetoothFrame(InputStream inputStream, long j11) throws InterruptedException, TimeoutException, IOException, FrameParseException {
        byte b11;
        short s11;
        short s12;
        long j12 = j11;
        ArrayList arrayList = new ArrayList();
        FrameState frameState = FrameState.STX;
        CommFrame commFrame = new CommFrame();
        long jCurrentTimeMillis = System.currentTimeMillis();
        byte b12 = 0;
        short s13 = 0;
        short s14 = 0;
        while (System.currentTimeMillis() - jCurrentTimeMillis <= j12) {
            byte[] bArr = new byte[65543];
            int iBluetoothReadMsg = bluetoothReadMsg(inputStream, bArr, 65543, (int) j12);
            BluetoothLog.m114698w("FRAMEUTIL", "receive data");
            int i11 = 0;
            while (iBluetoothReadMsg > 0) {
                switch ($SWITCH_TABLE$com$landicorp$liu$comm$api$FrameUtil$FrameState()[frameState.ordinal()]) {
                    case 1:
                        BluetoothLog.m114698w("FRAMEUTIL", "STX");
                        byte b13 = bArr[i11];
                        if (b13 != 2) {
                            FrameParseException frameParseException = new FrameParseException("STX is wrong!");
                            frameParseException.setErrorType(-1);
                            throw frameParseException;
                        }
                        commFrame.setSTX(b13);
                        frameState = FrameState.FRAMETYPE;
                        if (frameState != FrameState.FRAMELRC || s13 != 0) {
                            i11++;
                            iBluetoothReadMsg--;
                        }
                        j12 = j11;
                    case 2:
                        BluetoothLog.m114698w("FRAMEUTIL", "FRAMETYPE");
                        byte b14 = bArr[i11];
                        if (b14 != 80 && b14 != 83 && b14 != 65 && b14 != 78 && b14 != 77 && b14 != 68 && b14 != 67) {
                            FrameParseException frameParseException2 = new FrameParseException("FrameType is wrong!");
                            frameParseException2.setErrorType(-3);
                            throw frameParseException2;
                        }
                        BluetoothLog.m114698w("FRAMEUTIL", "FRAMETYPE=" + ((int) bArr[i11]));
                        byte b15 = bArr[i11];
                        b11 = (byte) (b12 ^ b15);
                        commFrame.setFrameType(b15);
                        frameState = FrameState.FRAMENUMBER_HI;
                        b12 = b11;
                        if (frameState != FrameState.FRAMELRC) {
                            i11++;
                            iBluetoothReadMsg--;
                        }
                        j12 = j11;
                        break;
                    case 3:
                        BluetoothLog.m114698w("FRAMEUTIL", "FRAMENUMBER_HI");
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
                        BluetoothLog.m114698w("FRAMEUTIL", "FRAMENUMBER_LO");
                        s11 = (short) ((bArr[i11] & 255) | s14);
                        if (s11 < 0) {
                            FrameParseException frameParseException3 = new FrameParseException("FrameNumber is wrong!");
                            frameParseException3.setErrorType(-12);
                            throw frameParseException3;
                        }
                        BluetoothLog.m114698w("FRAMEUTIL", "RcvFrameNumber=" + ((int) s11));
                        b11 = (byte) (bArr[i11] ^ b12);
                        commFrame.setFrameNumber(s11);
                        frameState = FrameState.FRAMELENGTH_HI;
                        s14 = s11;
                        b12 = b11;
                        if (frameState != FrameState.FRAMELRC) {
                        }
                        j12 = j11;
                        break;
                    case 5:
                        BluetoothLog.m114698w("FRAMEUTIL", "FRAMELENGTH_HI");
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
                        BluetoothLog.m114698w("FRAMEUTIL", "FRAMELENGTH_LO");
                        s12 = (short) ((bArr[i11] & 255) | s13);
                        if (s12 < 0 || s12 > 2048) {
                            FrameParseException frameParseException4 = new FrameParseException("FrameLength is wrong!");
                            frameParseException4.setErrorType(-2);
                            throw frameParseException4;
                        }
                        BluetoothLog.m114698w("FRAMEUTIL", "frameLength=" + ((int) s12));
                        b11 = (byte) (bArr[i11] ^ b12);
                        commFrame.setFrameLength(s12);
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
                            BluetoothLog.m114698w("FRAMEUTIL", "FRAMEDATA");
                            commFrame.setFrameData(arrayList);
                            frameState = FrameState.FRAMELRC;
                        }
                        if (frameState != FrameState.FRAMELRC) {
                        }
                        j12 = j11;
                        break;
                    case 8:
                        BluetoothLog.m114698w("FRAMEUTIL", "FRAMELRC");
                        byte b19 = bArr[i11];
                        BluetoothLog.m114694e("FRAMEUTIL", "offset:" + i11);
                        if (b12 != b19) {
                            FrameParseException frameParseException5 = new FrameParseException("FrameLRC is wrong! calcLRC:" + ((int) b12) + " compareLRC:" + ((int) b19));
                            frameParseException5.setErrorType(-4);
                            throw frameParseException5;
                        }
                        commFrame.setFrameLRC(b19);
                        frameState = FrameState.FRAMEETX;
                        if (frameState != FrameState.FRAMELRC) {
                        }
                        j12 = j11;
                        break;
                    case 9:
                        BluetoothLog.m114698w("FRAMEUTIL", "FRAMEETX");
                        byte b21 = bArr[i11];
                        if (b21 != 3) {
                            FrameParseException frameParseException6 = new FrameParseException("ETX is wrong!");
                            frameParseException6.setErrorType(-5);
                            throw frameParseException6;
                        }
                        commFrame.setETX(b21);
                        CommData commData = new CommData(commFrame.getFrameType(), commFrame.getFrameData());
                        commData.setFrameNum(commFrame.getFrameNumber());
                        return commData;
                    default:
                        if (frameState != FrameState.FRAMELRC) {
                        }
                        j12 = j11;
                        break;
                }
            }
        }
        BluetoothLog.m114698w("FRAMEUTIL", HttpHeaders.TIMEOUT);
        throw new TimeoutException("Unpack frame timeout");
    }

    public static int UnPackFrame(List<Byte> list, CommData commData) {
        boolean z11;
        short sendFrameNumber2;
        short s11;
        short s12;
        char c11;
        boolean z12;
        int i11;
        CommFrame commFrame;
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
            BluetoothLog.m114698w("FRAMEUTIL", C39136a.f142301d + ((int) sByteValue2));
            if (65 == bByteValue || 67 == bByteValue || 83 == bByteValue || 78 == bByteValue) {
                if (sByteValue2 != 0) {
                    if (bByteValue != 77) {
                        return -2;
                    }
                    BluetoothLog.m114694e("FRAMEUTIL", "type is MESSAGE,ignore the error");
                    return -11;
                }
            } else if (sByteValue2 != list.size() - 8) {
                if (bByteValue == 77) {
                    BluetoothLog.m114694e("FRAMEUTIL", "type is MESSAGE,ignore the error");
                    return -11;
                }
                BluetoothLog.m114698w("FRAMEUTIL", "PACKLIST SIZE=" + list.size() + "Length=" + ((int) sByteValue2));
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
                BluetoothLog.m114694e("FRAMEUTIL", "type is MESSAGE,ignore the error");
                return -11;
            }
            if (3 != list.get(i13).byteValue()) {
                if (bByteValue != 77) {
                    return -5;
                }
                BluetoothLog.m114694e("FRAMEUTIL", "type is MESSAGE,ignore the error");
                return -11;
            }
            if (bByteValue == 68) {
                BluetoothLog.m114698w("FRAMEUTIL", "Receive Data");
                commData.setType(bByteValue);
                commData.setData(arrayList);
            } else if (bByteValue == 67) {
                BluetoothLog.m114698w("FRAMEUTIL", "Receive Cancel");
                commData.setType(bByteValue);
                commData.setData(null);
            } else if (bByteValue == 83) {
                BluetoothLog.m114698w("FRAMEUTIL", "Receive ShutDown");
                commData.setType(bByteValue);
                commData.setData(null);
            } else if (bByteValue == 65 || bByteValue == 78) {
                BluetoothLog.m114698w("FRAMEUTIL", "Receive Command or NAK");
                commData.setType(bByteValue);
                commData.setData(null);
            } else if (bByteValue == 80) {
                BluetoothLog.m114698w("FRAMEUTIL", "Receive Paramater");
                commData.setType(bByteValue);
                commData.setData(arrayList);
            } else if (bByteValue == 77) {
                BluetoothLog.m114698w("FRAMEUTIL", "Receive Message");
                commData.setType(bByteValue);
                commData.setData(arrayList);
            } else {
                commData.setType(bByteValue);
                commData.setData(arrayList);
            }
            return 0;
        }
        if (getCommProtocol() != 1) {
            return -13;
        }
        CommFrame commFrame2 = new CommFrame();
        if (list.size() < 2) {
            BluetoothLog.m114694e("WAV2CMD", "Unpack FRAME_LENGTH_ERROR");
            return -2;
        }
        if (2 != list.get(0).byteValue()) {
            BluetoothLog.m114694e("WAV2CMD", "Unpack FRAME_STX_ERROR");
            return -1;
        }
        commFrame2.setSTX((byte) 2);
        byte bByteValue6 = list.get(1).byteValue();
        if (65 != bByteValue6 && 68 != bByteValue6 && 80 != bByteValue6 && 67 != bByteValue6 && 83 != bByteValue6 && 77 != bByteValue6 && 78 != bByteValue6) {
            BluetoothLog.m114694e("WAV2CMD", "Unpack FRAME_TYPE_ERROR");
            return -3;
        }
        commFrame2.setFrameType(bByteValue6);
        if (list.size() < 8) {
            if (bByteValue6 != 77) {
                BluetoothLog.m114694e("WAV2CMD", "Unpack FRAME_TYPE_ERROR [2]");
                return -2;
            }
            BluetoothLog.m114694e("WAV2CMD", "Unpack FRAME_IGNORE_ERROR");
            return -11;
        }
        int iByteValue = ((list.get(2).byteValue() << 8) & 65280) | (list.get(3).byteValue() & 255);
        BluetoothLog.m114694e("FRAMEUTIL", "current FrameNumber:" + iByteValue + " expect FrameNumber:" + getRecvFrameNumber());
        if (65 == bByteValue6) {
            if (((short) (iByteValue - getSendFrameNumber())) == 1) {
                sendFrameNumber2 = (short) iByteValue;
                s12 = sendFrameNumber2;
                z11 = true;
                c11 = 1;
                z12 = false;
                s11 = 0;
            } else if (((short) (getSendFrameNumber() - iByteValue)) == 0) {
                BluetoothLog.m114694e("FRAMEUTIL", "接收重发应答帧...接收到的 frame = " + iByteValue + " 保存的sendframe = " + getSendFrameNumber());
                z11 = false;
                s12 = 0;
                c11 = 0;
                z12 = true;
                s11 = 0;
            } else {
                BluetoothLog.m114694e("FRAMEUTIL", "接收错误应答帧...接收到的 frame = " + iByteValue + " 保存的sendframe = " + getSendFrameNumber());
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
                BluetoothLog.m114694e("FRAMEUTIL", "接收DATA重发帧...接收到的 frame = " + iByteValue + " 保存的recvframe = " + getRecvFrameNumber());
                z11 = false;
                s12 = 0;
                c11 = 0;
                z12 = true;
                s11 = 0;
            } else {
                BluetoothLog.m114694e("FRAMEUTIL", "接收DATA帧错误...接收到的 frame = " + iByteValue + " 保存的recvframe = " + getRecvFrameNumber());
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
            BluetoothLog.m114694e("FRAMEUTIL", "接收其他类型不判断...接收frame = " + iByteValue + " 保存recvframe = " + getRecvFrameNumber() + " 保存sendframe = " + getSendFrameNumber());
            z11 = true;
            s12 = 0;
            c11 = 0;
            z12 = false;
            s11 = 0;
        }
        commFrame2.setFrameNumber(iByteValue);
        short sByteValue3 = (short) (((short) (list.get(4).byteValue() << 8)) | (list.get(5).byteValue() & 255));
        BluetoothLog.m114698w("FRAMEUTIL", C39136a.f142301d + ((int) sByteValue3));
        if (65 == bByteValue6 || 67 == bByteValue6 || 83 == bByteValue6 || 78 == bByteValue6) {
            if (sByteValue3 != 0) {
                return bByteValue6 != 77 ? -2 : -11;
            }
        } else if (sByteValue3 != list.size() - 8) {
            BluetoothLog.m114698w("FRAMEUTIL", "PACKLIST SIZE=" + list.size() + "Length=" + ((int) sByteValue3));
            return bByteValue6 != 77 ? -2 : -11;
        }
        commFrame2.setFrameLength(sByteValue3);
        ArrayList arrayList2 = new ArrayList();
        int i14 = 6;
        while (i14 < sByteValue3 + 6) {
            arrayList2.add(list.get(i14));
            i14++;
            commFrame2 = commFrame2;
            b11 = 77;
        }
        commFrame2.setFrameData(arrayList2);
        int i15 = i14 + 1;
        byte bByteValue7 = list.get(i14).byteValue();
        commFrame2.setFrameLRC(bByteValue7);
        if (23 != list.get(i15).byteValue() && 3 != list.get(i15).byteValue()) {
            return bByteValue6 != b11 ? -5 : -11;
        }
        commFrame2.setETX(list.get(i15).byteValue());
        BluetoothLog.m114698w("LRC", "^^^^^^^recv data^^^^^^");
        if (23 == list.get(i15).byteValue()) {
            BluetoothLog.m114698w("FRAMEUTIL", "Recv Frame ETB");
            List<Byte> frameData = commFrame2.getFrameData();
            byte frameType = (byte) (((byte) (((byte) (((byte) (commFrame2.getFrameType() ^ ((byte) ((commFrame2.getFrameNumber() >> 8) & 255)))) ^ ((byte) (commFrame2.getFrameNumber() & 255)))) ^ ((byte) ((commFrame2.getFrameLength() >> 8) & 255)))) ^ ((byte) (commFrame2.getFrameLength() & 255)));
            for (int i16 = 0; i16 < frameData.size(); i16++) {
                frameType = (byte) (frameType ^ frameData.get(i16).byteValue());
            }
            if (frameType != commFrame2.getFrameLRC()) {
                BluetoothLog.m114694e("LRC", "ETB LRC WRONG " + ((int) commFrame2.getFrameType()) + " LRC=" + ((int) frameType) + com.xiaomi.mipush.sdk.Constants.COLON_SEPARATOR + ((int) commFrame2.getFrameLRC()));
                return -4;
            }
            BluetoothLog.m114698w("LRC", "ETB LRC OK" + ((int) commFrame2.getFrameType()) + " LRC=" + ((int) frameType));
            commData.setFrameOver(false);
            if (!z11) {
                if (z12) {
                    return 11;
                }
                BluetoothLog.m114694e("FRAMEUTIL", "FrameNumber is Wrong");
                return -12;
            }
            BluetoothLog.m114694e("LRC", "ETB Add queue");
            separateFrameQueue.offer(commFrame2);
            commData.setType(commFrame2.getFrameType());
            commData.setData(commFrame2.getFrameData());
            commData.setFrameNum(commFrame2.getFrameNumber());
            BluetoothLog.m114694e("FRAMEUTIL", "ETB 正确");
            if ((c11 & 1) == 1) {
                setSendFrameNumber(s12);
                BluetoothLog.m114694e("FRAMEUTIL", "发送帧号更新 = " + getSendFrameNumber());
            }
            if ((c11 & 2) == 2) {
                setRecvFrameNumber(s11);
                BluetoothLog.m114694e("FRAMEUTIL", "接收帧号更新 = " + getRecvFrameNumber());
            }
            if (68 != bByteValue6 || !bHavnotRecvDataFlag) {
                return 1;
            }
            bHavnotRecvDataFlag = false;
            subFrameBeginNum = (short) iByteValue;
            BluetoothLog.m114694e("FRAMEUTIL", "重置首帧  = " + subFrameBeginNum);
            return 1;
        }
        short s13 = s11;
        BluetoothLog.m114698w("FRAMEUTIL", "Recv Frame ETX");
        commData.setFrameOver(true);
        if (!z11) {
            CommFrame commFrame3 = commFrame2;
            BluetoothLog.m114694e("FRAMEUTIL", "FrameNumber is Wrong");
            byte frameType2 = (byte) (((byte) (((byte) (((byte) (commFrame3.getFrameType() ^ ((byte) ((commFrame3.getFrameNumber() >> 8) & 255)))) ^ ((byte) (commFrame3.getFrameNumber() & 255)))) ^ ((byte) ((commFrame3.getFrameLength() >> 8) & 255)))) ^ ((byte) (commFrame3.getFrameLength() & 255)));
            if (commFrame3.getFrameData() != null) {
                for (int i17 = 0; i17 < commFrame3.getFrameData().size(); i17++) {
                    frameType2 = (byte) (frameType2 ^ commFrame3.getFrameData().get(i17).byteValue());
                }
            }
            if (frameType2 != bByteValue7) {
                BluetoothLog.m114694e("LRC", " - ETX LRC FAIL " + ((int) commFrame3.getFrameType()));
                return bByteValue6 != 77 ? -4 : -11;
            }
            if (z12) {
                i11 = 11;
            } else {
                BluetoothLog.m114694e("FRAMEUTIL", "ETX 帧号错误，仍然SUCCESS");
                if ((c11 & 1) == 1) {
                    setSendFrameNumber(s12);
                    BluetoothLog.m114694e("FRAMEUTIL", "发送帧号更新 = " + getSendFrameNumber());
                }
                if ((c11 & 2) == 2) {
                    setRecvFrameNumber(s13);
                    BluetoothLog.m114694e("FRAMEUTIL", "接收帧号更新 = " + getRecvFrameNumber());
                }
                if (68 == bByteValue6 && bHavnotRecvDataFlag) {
                    bHavnotRecvDataFlag = false;
                    subFrameBeginNum = (short) iByteValue;
                    BluetoothLog.m114694e("FRAMEUTIL", "重置首帧  = " + subFrameBeginNum);
                }
                i11 = 0;
            }
            BluetoothLog.m114698w("LRC", " - ETX LRC OK " + ((int) commFrame3.getFrameType()) + " LRC = " + ((int) frameType2));
            BluetoothLog.m114694e("LRC", "Clear Frame Queue");
            separateFrameQueue.clear();
            commData.setType(commFrame3.getFrameType());
            commData.setData(commFrame3.getFrameData());
            commData.setFrameNum(commFrame3.getFrameNumber());
            return i11;
        }
        List<Byte> arrayList3 = new ArrayList<>();
        BluetoothLog.m114694e("LRC", "ETB num = " + separateFrameQueue.size());
        boolean z13 = true;
        byte frameType3 = 0;
        for (CommFrame commFrame4 : separateFrameQueue) {
            if (commFrame4.getFrameData() != null) {
                commFrame = commFrame2;
                if (commFrame4.getFrameType() != commFrame.getFrameType()) {
                    BluetoothLog.m114694e("LRC", "发现不同TYPE ： " + ((int) commFrame.getFrameType()) + " frameType = " + ((int) commFrame4.getFrameType()));
                    commFrame2 = commFrame;
                    b11 = 77;
                } else {
                    arrayList3.addAll(commFrame4.getFrameData());
                }
            } else {
                commFrame = commFrame2;
            }
            if (z13) {
                frameType3 = (byte) (((byte) (((byte) (commFrame4.getFrameType() ^ frameType3)) ^ ((byte) ((commFrame4.getFrameNumber() >> 8) & 255)))) ^ ((byte) (commFrame4.getFrameNumber() & 255)));
                commFrame2 = commFrame;
                z13 = false;
            } else {
                commFrame2 = commFrame;
            }
            b11 = 77;
        }
        if (commFrame2.getFrameData() != null) {
            arrayList3.addAll(commFrame2.getFrameData());
        }
        if (z13) {
            frameType3 = (byte) (((byte) (((byte) (commFrame2.getFrameType() ^ frameType3)) ^ ((byte) ((commFrame2.getFrameNumber() >> 8) & 255)))) ^ ((byte) (commFrame2.getFrameNumber() & 255)));
        }
        byte size = (byte) (((byte) (((byte) ((arrayList3.size() >> 8) & 255)) ^ frameType3)) ^ ((byte) (arrayList3.size() & 255)));
        BluetoothLog.m114694e("FRAMEUTIL", "All Frame Size" + arrayList3.size());
        for (int i18 = 0; i18 < arrayList3.size(); i18++) {
            size = (byte) (size ^ arrayList3.get(i18).byteValue());
        }
        BluetoothLog.m114698w("FRAMEUTIL", "clacLRC:" + ((int) size) + " compareLRC:" + ((int) bByteValue7));
        if (size != bByteValue7) {
            BluetoothLog.m114694e("LRC", "ETX LRC WRONG " + ((int) commFrame2.getFrameType()));
            return bByteValue6 != b11 ? -4 : -11;
        }
        BluetoothLog.m114694e("LRC", "Clear Frame Queue");
        BluetoothLog.m114694e("FRAMEUTIL", "ETX 正确");
        separateFrameQueue.clear();
        commData.setType(commFrame2.getFrameType());
        commData.setData(arrayList3);
        if ((c11 & 1) == 1) {
            setSendFrameNumber(s12);
            BluetoothLog.m114694e("FRAMEUTIL", "发送帧号更新 = " + getSendFrameNumber());
        }
        if ((c11 & 2) == 2) {
            setRecvFrameNumber(s13);
            BluetoothLog.m114694e("FRAMEUTIL", "接收帧号更新 = " + getRecvFrameNumber());
        }
        if (68 == bByteValue6 && bHavnotRecvDataFlag) {
            bHavnotRecvDataFlag = false;
            subFrameBeginNum = (short) iByteValue;
            BluetoothLog.m114694e("FRAMEUTIL", "重置首帧  = " + subFrameBeginNum);
        }
        BluetoothLog.m114698w("LRC", "ETX LRC OK " + ((int) commFrame2.getFrameType()) + " LRC = " + ((int) size));
        return 0;
    }

    public static int bluetoothReadMsg(InputStream inputStream, byte[] bArr, int i11, int i12) throws InterruptedException, IOException {
        String str;
        long j11;
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i13 = i11;
        byte[] bArr2 = new byte[i13];
        String str2 = "FRAMEUTIL";
        BluetoothLog.m114698w("FRAMEUTIL", "bluetoothReadMsg read...");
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
                            BluetoothLog.m114698w(str, "head length is less than 6");
                            return 0;
                        }
                        j11 = 10;
                        int i16 = ((short) (bArr2[4] << 8)) | (bArr2[5] & 255);
                        BluetoothLog.m114698w(str, "framHeadBuf--recv len=" + i15 + ",frameLength=" + i16);
                        System.arraycopy(bArr2, 0, bArr, 0, 6);
                        i13 = i16 + 2;
                        if (i15 >= 8) {
                            int i17 = i16 + 8;
                            if (i15 >= i17) {
                                BluetoothLog.m114698w(str, "all frame in one read");
                                System.arraycopy(bArr2, 0, bArr, 0, i17);
                                return i15;
                            }
                            BluetoothLog.m114698w(str, "the readed data len less than frameLength+8,continue read...");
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
                        BluetoothLog.m114698w(str, "input.read() success,len=" + i18);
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
                    BluetoothLog.m114698w(str, "receive length:" + i14 + i15);
                    return i14 + i15;
                } catch (InterruptedException e12) {
                    e = e12;
                    e.printStackTrace();
                    BluetoothLog.m114698w(str, "receive length:" + i14 + i15);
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

    public static CommFrame PackBluetoothFrame(CommData commData) {
        short size;
        byte type = commData.getType();
        BluetoothLog.m114698w("FRAMEUTIL", "PackBluetoothFrame--commFrameType=" + ((int) type));
        if (type == 68) {
            if (commData.getData() != null) {
                size = (short) commData.getData().size();
            } else {
                size = 0;
            }
            BluetoothLog.m114698w("FRAMEUTIL", "PackFrame DATA Length=" + ((int) size));
        } else {
            if (type == 83) {
                BluetoothLog.m114698w("FRAMEUTIL", "PackFrame ShutDown");
            } else if (type == 67) {
                BluetoothLog.m114698w("FRAMEUTIL", "PackFrame Cancel");
            } else if (type == 65) {
                BluetoothLog.m114698w("FRAMEUTIL", "PackFrame Command");
            } else if (type == 78) {
                BluetoothLog.m114698w("FRAMEUTIL", "PackFrame NAK");
            } else {
                if (type != 80) {
                    return null;
                }
                if (commData.getData() != null) {
                    size = (short) commData.getData().size();
                } else {
                    size = 0;
                }
                BluetoothLog.m114698w("FRAMEUTIL", "PackFrame Paramater Lenght=" + ((int) size));
            }
            size = 0;
        }
        byte sendFrameNumber2 = (byte) (((byte) (((byte) (((byte) (type ^ ((byte) ((getSendFrameNumber() >> 8) & 255)))) ^ ((byte) (getSendFrameNumber() & 255)))) ^ ((byte) ((size >> 8) & 255)))) ^ ((byte) (size & 255)));
        for (int i11 = 0; i11 < size; i11++) {
            sendFrameNumber2 = (byte) (sendFrameNumber2 ^ commData.getData().get(i11).byteValue());
        }
        CommFrame commFrame = new CommFrame();
        commFrame.setSTX((byte) 2);
        commFrame.setFrameType(type);
        commFrame.setFrameNumber(getSendFrameNumber());
        if (commData.getData() != null) {
            commFrame.setFrameLength((short) commData.getData().size());
        } else {
            commFrame.setFrameLength((short) 0);
        }
        commFrame.setFrameData(commData.getData());
        commFrame.setFrameLRC(sendFrameNumber2);
        commFrame.setETX((byte) 3);
        commFrame.setFrameExtension(null);
        short sendFrameNumber3 = (short) getSendFrameNumber();
        BluetoothLog.m114698w("FRAMEUTIL", "sendFrameNumber_this=" + (sendFrameNumber3 & C35467d2.f133506d));
        short s11 = (short) (sendFrameNumber3 + 8);
        BluetoothLog.m114698w("FRAMEUTIL", "sendFrameNumber_next=" + (65535 & s11));
        if (s11 == 0) {
            setSendFrameNumber((short) 0);
            return commFrame;
        }
        setSendFrameNumber(s11);
        return commFrame;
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
