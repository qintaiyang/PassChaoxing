package org.easydarwin.util;

import android.media.MediaCodecInfo;
import android.util.Pair;
import com.iflytek.cloud.ErrorCode;
import com.ksyun.media.streamer.kit.StreamerConstants;
import com.p457uc.crashsdk.export.LogType;
import java.util.ArrayList;
import p501d1.C32365n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class CodecSpecificDataUtil {
    private static final int AUDIO_OBJECT_TYPE_AAC_LC = 2;
    private static final int AUDIO_OBJECT_TYPE_ER_BSAC = 22;
    private static final int AUDIO_OBJECT_TYPE_PS = 29;
    private static final int AUDIO_OBJECT_TYPE_SBR = 5;
    private static final int AUDIO_SPECIFIC_CONFIG_CHANNEL_CONFIGURATION_INVALID = -1;
    private static final int AUDIO_SPECIFIC_CONFIG_FREQUENCY_INDEX_ARBITRARY = 15;
    private static final byte[] NAL_START_CODE = {0, 0, 0, 1};
    public static final int[] AUDIO_SPECIFIC_CONFIG_SAMPLING_RATE_TABLE = {96000, 88200, 64000, 48000, StreamerConstants.DEFAULT_AUDIO_SAMPLE_RATE, LogType.UNEXP_KNOWN_REASON, ErrorCode.ERROR_TTS_INVALID_PARA, 22050, 16000, ErrorCode.MSP_ERROR_HTTP_BASE, 11025, 8000, 7350};
    private static final int[] AUDIO_SPECIFIC_CONFIG_CHANNEL_COUNT_TABLE = {0, 1, 2, 3, 4, 5, 6, 8, -1, -1, -1, 7, 8, -1, 8, -1};

    public static byte[] buildAacLcAudioSpecificConfig(int sampleRate, int numChannels) {
        int i11 = 0;
        int i12 = 0;
        int i13 = -1;
        while (true) {
            int[] iArr = AUDIO_SPECIFIC_CONFIG_SAMPLING_RATE_TABLE;
            if (i12 >= iArr.length) {
                break;
            }
            if (sampleRate == iArr[i12]) {
                i13 = i12;
            }
            i12++;
        }
        int i14 = -1;
        while (true) {
            int[] iArr2 = AUDIO_SPECIFIC_CONFIG_CHANNEL_COUNT_TABLE;
            if (i11 >= iArr2.length) {
                break;
            }
            if (numChannels == iArr2[i11]) {
                i14 = i11;
            }
            i11++;
        }
        if (sampleRate != -1 && i14 != -1) {
            return buildAacAudioSpecificConfig(2, i13, i14);
        }
        throw new IllegalArgumentException("Invalid sample rate or number of channels: " + sampleRate + ", " + numChannels);
    }

    private static int findNalStartCode(byte[] data, int index) {
        int length = data.length - NAL_START_CODE.length;
        while (index <= length) {
            if (isNalStartCode(data, index)) {
                return index;
            }
            index++;
        }
        return -1;
    }

    private static boolean isNalStartCode(byte[] data, int index) {
        if (data.length - index <= NAL_START_CODE.length) {
            return false;
        }
        int i11 = 0;
        while (true) {
            byte[] bArr = NAL_START_CODE;
            if (i11 >= bArr.length) {
                return true;
            }
            if (data[index + i11] != bArr[i11]) {
                return false;
            }
            i11++;
        }
    }

    public static byte[][] splitNalUnits(byte[] data) {
        if (!isNalStartCode(data, 0)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int iFindNalStartCode = 0;
        do {
            arrayList.add(Integer.valueOf(iFindNalStartCode));
            iFindNalStartCode = findNalStartCode(data, iFindNalStartCode + NAL_START_CODE.length);
        } while (iFindNalStartCode != -1);
        byte[][] bArr = new byte[arrayList.size()][];
        int i11 = 0;
        while (i11 < arrayList.size()) {
            int iIntValue = ((Integer) arrayList.get(i11)).intValue();
            int iIntValue2 = (i11 < arrayList.size() + (-1) ? ((Integer) arrayList.get(i11 + 1)).intValue() : data.length) - iIntValue;
            byte[] bArr2 = new byte[iIntValue2];
            System.arraycopy(data, iIntValue, bArr2, 0, iIntValue2);
            bArr[i11] = bArr2;
            i11++;
        }
        return bArr;
    }

    public static byte[] buildAacAudioSpecificConfig(int audioObjectType, int sampleRateIndex, int channelConfig) {
        return new byte[]{(byte) (((audioObjectType << 3) & C32365n.f125066m) | ((sampleRateIndex >> 1) & 7)), (byte) (((sampleRateIndex << 7) & 128) | ((channelConfig << 3) & 120))};
    }

    public static byte[] buildNalUnit(byte[] data, int offset, int length) {
        byte[] bArr = NAL_START_CODE;
        byte[] bArr2 = new byte[bArr.length + length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        System.arraycopy(data, offset, bArr2, bArr.length, length);
        return bArr2;
    }

    private static boolean isRecognizedFormat(int colorFormat) {
        if (colorFormat == 39 || colorFormat == 2130706688) {
            return true;
        }
        switch (colorFormat) {
            case 19:
            case 20:
            case 21:
                return true;
            default:
                return false;
        }
    }

    public static Pair<Integer, Integer> parseAacAudioSpecificConfig(byte[] audioSpecificConfig) {
        ParsableBitArray parsableBitArray = new ParsableBitArray(audioSpecificConfig);
        int bits = parsableBitArray.readBits(5);
        int bits2 = parsableBitArray.readBits(4);
        int bits3 = bits2 == 15 ? parsableBitArray.readBits(24) : AUDIO_SPECIFIC_CONFIG_SAMPLING_RATE_TABLE[bits2];
        int bits4 = parsableBitArray.readBits(4);
        if (bits == 5 || bits == 29) {
            int bits5 = parsableBitArray.readBits(4);
            bits3 = bits5 == 15 ? parsableBitArray.readBits(24) : AUDIO_SPECIFIC_CONFIG_SAMPLING_RATE_TABLE[bits5];
            if (parsableBitArray.readBits(5) == 22) {
                bits4 = parsableBitArray.readBits(4);
            }
        }
        return Pair.create(Integer.valueOf(bits3), Integer.valueOf(AUDIO_SPECIFIC_CONFIG_CHANNEL_COUNT_TABLE[bits4]));
    }

    private CodecSpecificDataUtil() {
    }

    public static int selectColorFormat(MediaCodecInfo codecInfo, String mimeType) {
        MediaCodecInfo.CodecCapabilities capabilitiesForType = codecInfo.getCapabilitiesForType(mimeType);
        int i11 = 0;
        while (true) {
            int[] iArr = capabilitiesForType.colorFormats;
            if (i11 >= iArr.length) {
                return 0;
            }
            int i12 = iArr[i11];
            if (isRecognizedFormat(i12)) {
                return i12;
            }
            i11++;
        }
    }
}
