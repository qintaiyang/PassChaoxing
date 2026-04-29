package com.landicorp.robert.comm.decode;

import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.landicorp.robert.comm.setting.CSetting;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class SquareDecode extends Decode {
    public static final int BIT_ETX_ERROR = -10;
    public static final int BIT_INVAILEDCHAR_ERROR = -7;
    public static final int BIT_INVALID_DATA = -11;
    public static final int BIT_LENGTH_ERROR = -6;
    public static final int BIT_LRC_ERROR = -9;
    public static final int BIT_STX_ERROR = -8;
    public static final int SUCCESS = 0;
    protected static final int TRANS_ERROR_ALREADY_OVER = -2;
    protected static final int TRANS_ERROR_HAS_NOISE = -3;
    protected static final int TRANS_ERROR_MALLOC_MEMORY = -4;
    protected static final int TRANS_ERROR_NOT_OVER = -1;
    protected static final int TRANS_ERROR_PARAMS_INVALID = -6;
    protected static final int TRANS_ERROR_WAVDATA_EXCEED = -5;
    protected static final int TRANS_SUCCESS = 0;
    protected List<Byte> frame;
    protected byte[] mCmdBuffer;
    protected Queue<byte[]> mDecodeResult;
    protected native_Command mNativeCommand;
    protected int mFirst = 1;
    protected int mSamplePerBit = 0;
    protected native_WaveData mNativeWaveData = null;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class native_Command {
        public int mCmdLength = 0;
        public byte[] mCommand;

        public native_Command(byte[] bArr, int i11) {
            this.mCommand = bArr;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class native_WaveData {
        public int mDataLength;
        public int mDataPos;
        public short[] mWaveData;

        public native_WaveData(short[] sArr, int i11, int i12) {
            this.mWaveData = sArr;
            this.mDataLength = i11;
            this.mDataPos = i12;
        }
    }

    private native int Wave2Cmd(native_WaveData native_wavedata, int i11, native_Command native_command);

    @Override // com.landicorp.robert.comm.decode.Decode
    public synchronized int DecodeDataStream(short[] sArr) {
        native_WaveData native_wavedata = new native_WaveData(sArr, sArr.length, 0);
        this.mDecodeResult.clear();
        while (native_wavedata.mDataPos < native_wavedata.mDataLength) {
            int iWave2Cmd = Wave2Cmd(native_wavedata, this.mFirst, this.mNativeCommand);
            this.mFirst = 0;
            if (iWave2Cmd == -6) {
                throw new IllegalArgumentException("SquareDecode : TRANS_ERROR_PARAMS_INVALID.");
            }
            if (iWave2Cmd == -5) {
                throw new IllegalArgumentException("SquareDecode : TRANS_ERROR_WAVDATA_EXCEED.");
            }
            if (iWave2Cmd == -4) {
                throw new OutOfMemoryError("SquareDecode : TRANS_ERROR_MALLOC_MEMORY.");
            }
            if (iWave2Cmd == 0) {
                native_Command native_command = this.mNativeCommand;
                if (Bit2Frame(native_command.mCommand, native_command.mCmdLength, this.frame) == 0) {
                    byte[] bArr = new byte[this.frame.size()];
                    Iterator<Byte> it = this.frame.iterator();
                    int i11 = 0;
                    while (it.hasNext()) {
                        bArr[i11] = it.next().byteValue();
                        i11++;
                    }
                    this.mDecodeResult.offer(bArr);
                }
                this.frame.clear();
            }
        }
        return this.mDecodeResult.size();
    }

    @Override // com.landicorp.robert.comm.decode.Decode
    public synchronized byte[] GetDecodeResult() {
        return this.mDecodeResult.poll();
    }

    @Override // com.landicorp.robert.comm.decode.Decode
    public synchronized void InitDecoder(CSetting cSetting) {
        this.mFirst = 1;
        this.mSamplePerBit = cSetting.getRecordSampleRate() / cSetting.getRecordBaudRate();
        this.frame.clear();
        this.mDecodeResult.clear();
    }

    static {
        try {
            System.loadLibrary("landimposaudio");
        } catch (UnsatisfiedLinkError e11) {
            e11.printStackTrace();
        }
    }

    public static int Bit2Frame(byte[] bArr, int i11, List<Byte> list) {
        byte b11;
        byte[] bArr2 = new byte[11];
        int i12 = i11 % 11;
        int i13 = i12 != 0 ? i11 - i12 : 0;
        if (i13 == 0 || i13 % 11 != 0) {
            return -6;
        }
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        while (i14 < i13) {
            System.arraycopy(bArr, i14, bArr2, 0, 11);
            int i17 = 0;
            byte b12 = 0;
            while (true) {
                if (i17 >= 11) {
                    break;
                }
                if (i17 == 0 && bArr2[i17] != 0) {
                    i15 = -8;
                    break;
                }
                if (i17 != 9) {
                    if (i17 == 10 && bArr2[i17] != 1) {
                        i15 = -10;
                        break;
                    }
                    if (bArr2[i17] == 1) {
                        i16++;
                        b12 = (byte) (b12 | (1 << (i17 - 1)));
                    }
                    i17++;
                } else {
                    int i18 = i16 % 2;
                    if (i18 == 0 && (b11 = bArr2[i17]) != 0 && i18 == 1 && b11 != 1) {
                        i15 = -9;
                        break;
                    }
                    i17++;
                }
            }
            if (i15 != 0) {
                break;
            }
            list.add(Byte.valueOf(b12));
            i14 += 11;
        }
        if (i15 == 0 || i14 >= 50) {
            return i15;
        }
        return -11;
    }

    public SquareDecode() {
        byte[] bArr = new byte[BmLocated.HALF_RIGHT_BOTTOM];
        this.mCmdBuffer = bArr;
        this.mNativeCommand = new native_Command(bArr, bArr.length);
        this.frame = new ArrayList();
        this.mDecodeResult = new LinkedList();
    }
}
