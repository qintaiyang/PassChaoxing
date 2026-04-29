package com.googlecode.mp4parser.authoring.tracks;

import com.chaoxing.mobile.resource.ResourceAdapter;
import com.coremedia.iso.boxes.CompositionTimeToSample;
import com.coremedia.iso.boxes.SampleDependencyTypeBox;
import com.coremedia.iso.boxes.SampleDescriptionBox;
import com.coremedia.iso.boxes.sampleentry.AudioSampleEntry;
import com.googlecode.mp4parser.DataSource;
import com.googlecode.mp4parser.authoring.AbstractTrack;
import com.googlecode.mp4parser.authoring.Sample;
import com.googlecode.mp4parser.authoring.TrackMetaData;
import com.googlecode.mp4parser.boxes.DTSSpecificBox;
import com.hyphenate.util.ImageUtils;
import com.iflytek.cloud.ErrorCode;
import com.ksyun.media.streamer.kit.StreamerConstants;
import com.landicorp.android.band.openmobileapi.util.ISO7816;
import com.p457uc.crashsdk.export.LogType;
import com.panoramagl.enumerations.PLCameraParameterType;
import java.io.EOFException;
import java.io.IOException;
import java.io.PrintStream;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import kotlin.C35467d2;
import p775n3.C37860b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class DTSTrackImpl extends AbstractTrack {
    private static final int BUFFER = 67108864;
    int bcCoreBitRate;
    int bcCoreChannelMask;
    int bcCoreMaxSampleRate;
    int bitrate;
    int channelCount;
    int channelMask;
    int codecDelayAtMaxFs;
    int coreBitRate;
    int coreChannelMask;
    int coreFramePayloadInBytes;
    int coreMaxSampleRate;
    boolean coreSubStreamPresent;
    private int dataOffset;
    private DataSource dataSource;
    DTSSpecificBox ddts;
    int extAvgBitrate;
    int extFramePayloadInBytes;
    int extPeakBitrate;
    int extSmoothBuffSize;
    boolean extensionSubStreamPresent;
    int frameSize;
    boolean isVBR;
    private String lang;
    int lbrCodingPresent;
    int lsbTrimPercent;
    int maxSampleRate;
    int numExtSubStreams;
    int numFramesTotal;
    int numSamplesOrigAudioAtMaxFs;
    SampleDescriptionBox sampleDescriptionBox;
    private long[] sampleDurations;
    int sampleSize;
    int samplerate;
    private List<Sample> samples;
    int samplesPerFrame;
    int samplesPerFrameAtMaxFs;
    TrackMetaData trackMetaData;
    String type;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class LookAhead {
        ByteBuffer buffer;
        long bufferStartPos;
        private final int corePresent;
        long dataEnd;
        DataSource dataSource;
        int inBufferPos = 0;
        long start;

        public LookAhead(DataSource dataSource, long j11, long j12, int i11) throws IOException {
            this.dataSource = dataSource;
            this.bufferStartPos = j11;
            this.dataEnd = j12 + j11;
            this.corePresent = i11;
            fillBuffer();
        }

        private void discardByte() {
            this.inBufferPos++;
        }

        private void discardNext4AndMarkStart() {
            long j11 = this.bufferStartPos;
            int i11 = this.inBufferPos;
            this.start = j11 + i11;
            this.inBufferPos = i11 + 4;
        }

        private void discardQWord() {
            this.inBufferPos += 4;
        }

        private void fillBuffer() throws IOException {
            System.err.println("Fill Buffer");
            DataSource dataSource = this.dataSource;
            long j11 = this.bufferStartPos;
            this.buffer = dataSource.map(j11, Math.min(this.dataEnd - j11, 67108864L));
        }

        private ByteBuffer getSample() {
            long j11 = this.start;
            long j12 = this.bufferStartPos;
            if (j11 < j12) {
                throw new RuntimeException("damn! NAL exceeds buffer");
            }
            this.buffer.position((int) (j11 - j12));
            ByteBuffer byteBufferSlice = this.buffer.slice();
            byteBufferSlice.limit((int) (this.inBufferPos - (this.start - this.bufferStartPos)));
            return byteBufferSlice;
        }

        private boolean nextFourEquals(byte b11, byte b12, byte b13, byte b14) throws IOException {
            int iLimit = this.buffer.limit();
            int i11 = this.inBufferPos;
            if (iLimit - i11 >= 4) {
                return this.buffer.get(i11) == b11 && this.buffer.get(this.inBufferPos + 1) == b12 && this.buffer.get(this.inBufferPos + 2) == b13 && this.buffer.get(this.inBufferPos + 3) == b14;
            }
            if (this.bufferStartPos + i11 + 4 < this.dataSource.size()) {
                return false;
            }
            throw new EOFException();
        }

        private boolean nextFourEquals0x64582025() throws IOException {
            return nextFourEquals((byte) 100, (byte) 88, ISO7816.INS_VERIFY_20, (byte) 37);
        }

        private boolean nextFourEquals0x64582025orEof() throws IOException {
            return nextFourEqualsOrEof((byte) 100, (byte) 88, ISO7816.INS_VERIFY_20, (byte) 37);
        }

        private boolean nextFourEquals0x7FFE8001() throws IOException {
            return nextFourEquals(Byte.MAX_VALUE, (byte) -2, Byte.MIN_VALUE, (byte) 1);
        }

        private boolean nextFourEquals0x7FFE8001orEof() throws IOException {
            return nextFourEqualsOrEof(Byte.MAX_VALUE, (byte) -2, Byte.MIN_VALUE, (byte) 1);
        }

        private boolean nextFourEqualsOrEof(byte b11, byte b12, byte b13, byte b14) throws IOException {
            int iLimit = this.buffer.limit();
            int i11 = this.inBufferPos;
            if (iLimit - i11 >= 4) {
                if ((this.bufferStartPos + i11) % 1048576 == 0) {
                    PrintStream printStream = System.err;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(((this.bufferStartPos + this.inBufferPos) / 1024) / 1024);
                    printStream.println(sb2.toString());
                }
                return this.buffer.get(this.inBufferPos) == b11 && this.buffer.get(this.inBufferPos + 1) == b12 && this.buffer.get(this.inBufferPos + 2) == b13 && this.buffer.get(this.inBufferPos + 3) == b14;
            }
            long j11 = this.bufferStartPos;
            long j12 = i11 + j11 + 4;
            long j13 = this.dataEnd;
            if (j12 > j13) {
                return j11 + ((long) i11) == j13;
            }
            this.bufferStartPos = this.start;
            this.inBufferPos = 0;
            fillBuffer();
            return nextFourEquals0x7FFE8001();
        }

        public ByteBuffer findNextStart() throws IOException {
            while (true) {
                try {
                    if (this.corePresent == 1) {
                        if (nextFourEquals0x7FFE8001()) {
                            break;
                        }
                        discardByte();
                    } else {
                        if (nextFourEquals0x64582025()) {
                            break;
                        }
                        discardByte();
                    }
                } catch (EOFException unused) {
                    return null;
                }
            }
            discardNext4AndMarkStart();
            while (true) {
                if (this.corePresent == 1) {
                    if (nextFourEquals0x7FFE8001orEof()) {
                        break;
                    }
                    discardQWord();
                } else {
                    if (nextFourEquals0x64582025orEof()) {
                        break;
                    }
                    discardQWord();
                }
            }
            return getSample();
        }
    }

    public DTSTrackImpl(DataSource dataSource, String str) throws IOException {
        super(dataSource.toString());
        this.trackMetaData = new TrackMetaData();
        this.frameSize = 0;
        this.dataOffset = 0;
        this.ddts = new DTSSpecificBox();
        this.isVBR = false;
        this.coreSubStreamPresent = false;
        this.extensionSubStreamPresent = false;
        this.numExtSubStreams = 0;
        this.coreMaxSampleRate = 0;
        this.coreBitRate = 0;
        this.coreChannelMask = 0;
        this.coreFramePayloadInBytes = 0;
        this.extAvgBitrate = 0;
        this.extPeakBitrate = 0;
        this.extSmoothBuffSize = 0;
        this.extFramePayloadInBytes = 0;
        this.maxSampleRate = 0;
        this.lbrCodingPresent = 0;
        this.numFramesTotal = 0;
        this.samplesPerFrameAtMaxFs = 0;
        this.numSamplesOrigAudioAtMaxFs = 0;
        this.channelMask = 0;
        this.codecDelayAtMaxFs = 0;
        this.bcCoreMaxSampleRate = 0;
        this.bcCoreBitRate = 0;
        this.bcCoreChannelMask = 0;
        this.lsbTrimPercent = 0;
        this.type = "none";
        this.lang = str;
        this.dataSource = dataSource;
        parse();
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x0124, code lost:
    
        if (r9 != false) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x0126, code lost:
    
        if (r10 != false) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x0128, code lost:
    
        if (r13 != false) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x012a, code lost:
    
        r5 = 10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x012e, code lost:
    
        if (r14 != false) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0130, code lost:
    
        if (r15 != true) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x0132, code lost:
    
        if (r5 != true) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x0134, code lost:
    
        if (r9 != false) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x0136, code lost:
    
        if (r10 != false) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0138, code lost:
    
        if (r13 != false) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x013a, code lost:
    
        r5 = 13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x013e, code lost:
    
        if (r14 != false) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x0140, code lost:
    
        if (r15 != false) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x0142, code lost:
    
        if (r5 != false) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x0144, code lost:
    
        if (r9 != false) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x0146, code lost:
    
        if (r10 != true) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x0148, code lost:
    
        if (r13 != false) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x014a, code lost:
    
        r5 = 14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x014e, code lost:
    
        r5 = r17;
        r9 = r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x0152, code lost:
    
        if (r7 != 0) goto L127;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x0154, code lost:
    
        if (r14 != false) goto L127;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x0156, code lost:
    
        if (r15 != false) goto L127;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x0158, code lost:
    
        if (r5 != false) goto L127;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x015a, code lost:
    
        if (r9 != true) goto L127;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x015c, code lost:
    
        if (r10 != false) goto L127;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x015e, code lost:
    
        if (r13 != false) goto L127;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x0160, code lost:
    
        r5 = 7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x0164, code lost:
    
        if (r7 != 6) goto L136;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x0166, code lost:
    
        if (r14 != false) goto L136;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0030, code lost:
    
        r3 = r1.getLong();
        r27.dataOffset = r1.position();
        r5 = false;
        r6 = -1;
        r7 = 0;
        r8 = -1;
        r9 = 65535;
        r10 = false;
        r11 = false;
        r12 = 0;
        r13 = false;
        r14 = false;
        r15 = false;
        r16 = false;
        r17 = false;
        r18 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x0168, code lost:
    
        if (r15 != false) goto L136;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x016a, code lost:
    
        if (r5 != false) goto L136;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x016c, code lost:
    
        if (r9 != true) goto L136;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x016e, code lost:
    
        if (r10 != false) goto L136;
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x0170, code lost:
    
        if (r13 != false) goto L136;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x0172, code lost:
    
        r5 = 8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x0175, code lost:
    
        if (r7 != 0) goto L144;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x0177, code lost:
    
        if (r14 != false) goto L144;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x0179, code lost:
    
        if (r15 != false) goto L144;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x017b, code lost:
    
        if (r5 != true) goto L144;
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x017d, code lost:
    
        if (r9 != false) goto L144;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x017f, code lost:
    
        if (r10 != false) goto L144;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x0181, code lost:
    
        if (r13 != false) goto L144;
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x0183, code lost:
    
        r5 = 11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x0187, code lost:
    
        if (r7 != 6) goto L153;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x0189, code lost:
    
        if (r14 != false) goto L153;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x018b, code lost:
    
        if (r15 != false) goto L153;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x018d, code lost:
    
        if (r5 != true) goto L153;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x018f, code lost:
    
        if (r9 != false) goto L153;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x004c, code lost:
    
        if (r5 == false) goto L211;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x0191, code lost:
    
        if (r10 != false) goto L153;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x0193, code lost:
    
        if (r13 != false) goto L153;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x0195, code lost:
    
        r5 = 12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x0198, code lost:
    
        if (r7 != 0) goto L161;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x019a, code lost:
    
        if (r14 != false) goto L161;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x019c, code lost:
    
        if (r15 != false) goto L161;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x019e, code lost:
    
        if (r5 != false) goto L161;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x01a0, code lost:
    
        if (r9 != false) goto L161;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x01a2, code lost:
    
        if (r10 != true) goto L161;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x01a4, code lost:
    
        if (r13 != false) goto L161;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x004e, code lost:
    
        r1 = r27.samplesPerFrame;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x01a6, code lost:
    
        r5 = 15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x01aa, code lost:
    
        if (r7 != 2) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x01ac, code lost:
    
        if (r14 != false) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x01ae, code lost:
    
        if (r15 != false) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x01b0, code lost:
    
        if (r5 != false) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x01b2, code lost:
    
        if (r9 != false) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x01b4, code lost:
    
        if (r10 != true) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x01b6, code lost:
    
        if (r13 != false) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x01b8, code lost:
    
        r5 = 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0054, code lost:
    
        if (r1 == 512) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x01ba, code lost:
    
        r27.ddts.setDTSSamplingFrequency(r27.maxSampleRate);
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x01c4, code lost:
    
        if (r27.isVBR == false) goto L173;
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x01c6, code lost:
    
        r27.ddts.setMaxBitRate((r27.coreBitRate + r27.extPeakBitrate) * 1000);
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x01d4, code lost:
    
        r27.ddts.setMaxBitRate((r27.coreBitRate + r27.extAvgBitrate) * 1000);
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x01e1, code lost:
    
        r27.ddts.setAvgBitRate((r27.coreBitRate + r27.extAvgBitrate) * 1000);
        r27.ddts.setPcmSampleDepth(r27.sampleSize);
        r27.ddts.setFrameDuration(r1);
        r27.ddts.setStreamConstruction(r5);
        r1 = r27.coreChannelMask;
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x0203, code lost:
    
        if ((r1 & 8) > 0) goto L180;
     */
    /* JADX WARN: Code restructure failed: missing block: B:177:0x0206, code lost:
    
        if ((r1 & 4096) <= 0) goto L179;
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x0209, code lost:
    
        r27.ddts.setCoreLFEPresent(0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:180:0x0210, code lost:
    
        r27.ddts.setCoreLFEPresent(1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x0215, code lost:
    
        r27.ddts.setCoreLayout(r8);
        r27.ddts.setCoreSize(r27.coreFramePayloadInBytes);
        r27.ddts.setStereoDownmix(0);
        r27.ddts.setRepresentationType(4);
        r27.ddts.setChannelLayout(r27.channelMask);
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x0236, code lost:
    
        if (r27.coreMaxSampleRate <= 0) goto L186;
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x023a, code lost:
    
        if (r27.extAvgBitrate <= 0) goto L186;
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x023c, code lost:
    
        r27.ddts.setMultiAssetFlag(1);
        r5 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x0243, code lost:
    
        r5 = 0;
        r27.ddts.setMultiAssetFlag(0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:187:0x0249, code lost:
    
        r27.ddts.setLBRDurationMod(r27.lbrCodingPresent);
        r27.ddts.setReservedBoxPresent(r5);
        r27.channelCount = r5;
        r7 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:189:0x025a, code lost:
    
        if (r7 < 16) goto L192;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0058, code lost:
    
        if (r1 == 1024) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x025c, code lost:
    
        r1 = generateSamples(r27.dataSource, r27.dataOffset, r3, r6);
        r27.samples = r1;
        r1 = new long[r1.size()];
        r27.sampleDurations = r1;
        java.util.Arrays.fill(r1, r27.samplesPerFrame);
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x0277, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:192:0x0278, code lost:
    
        r2 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:193:0x027e, code lost:
    
        if (((r27.channelMask >> r7) & 1) != 1) goto L209;
     */
    /* JADX WARN: Code restructure failed: missing block: B:195:0x0282, code lost:
    
        if (r7 == 0) goto L208;
     */
    /* JADX WARN: Code restructure failed: missing block: B:196:0x0284, code lost:
    
        if (r7 == 12) goto L208;
     */
    /* JADX WARN: Code restructure failed: missing block: B:198:0x0288, code lost:
    
        if (r7 == 14) goto L208;
     */
    /* JADX WARN: Code restructure failed: missing block: B:200:0x028b, code lost:
    
        if (r7 == 3) goto L208;
     */
    /* JADX WARN: Code restructure failed: missing block: B:202:0x028e, code lost:
    
        if (r7 == 4) goto L208;
     */
    /* JADX WARN: Code restructure failed: missing block: B:204:0x0291, code lost:
    
        if (r7 == 7) goto L208;
     */
    /* JADX WARN: Code restructure failed: missing block: B:206:0x0295, code lost:
    
        if (r7 == 8) goto L208;
     */
    /* JADX WARN: Code restructure failed: missing block: B:207:0x0297, code lost:
    
        r27.channelCount += 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:208:0x02a0, code lost:
    
        r27.channelCount++;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x005c, code lost:
    
        if (r1 == 2048) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:210:0x02a8, code lost:
    
        r7 = r7 + 1;
        r6 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:211:0x02ad, code lost:
    
        r2 = r6;
        r23 = r17;
        r24 = r18;
        r17 = r1.position();
        r6 = r1.getInt();
        r25 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:212:0x02c2, code lost:
    
        if (r6 != 2147385345) goto L257;
     */
    /* JADX WARN: Code restructure failed: missing block: B:214:0x02c5, code lost:
    
        if (r2 != 1) goto L217;
     */
    /* JADX WARN: Code restructure failed: missing block: B:215:0x02c7, code lost:
    
        r6 = r2;
        r17 = r23;
        r18 = r24;
        r3 = r25;
        r5 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:216:0x02cf, code lost:
    
        r16 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:217:0x02d3, code lost:
    
        r2 = new com.googlecode.mp4parser.boxes.mp4.objectdescriptors.BitReaderBuffer(r1);
        r4 = r2.readBits(1);
        r7 = r2.readBits(5);
        r6 = r2.readBits(1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:218:0x02e5, code lost:
    
        if (r4 != 1) goto L353;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005e, code lost:
    
        if (r1 == 4096) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:220:0x02e9, code lost:
    
        if (r7 != 31) goto L354;
     */
    /* JADX WARN: Code restructure failed: missing block: B:221:0x02eb, code lost:
    
        if (r6 == 0) goto L223;
     */
    /* JADX WARN: Code restructure failed: missing block: B:222:0x02ed, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:223:0x02f1, code lost:
    
        r27.samplesPerFrame = (r2.readBits(7) + 1) * 32;
        r3 = r2.readBits(14);
        r27.frameSize += r3 + 1;
        r8 = r2.readBits(6);
        r27.samplerate = getSampleRate(r2.readBits(4));
        r27.bitrate = getBitRate(r2.readBits(5));
     */
    /* JADX WARN: Code restructure failed: missing block: B:224:0x0328, code lost:
    
        if (r2.readBits(1) == 0) goto L227;
     */
    /* JADX WARN: Code restructure failed: missing block: B:225:0x032a, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:227:0x032d, code lost:
    
        r2.readBits(1);
        r2.readBits(1);
        r2.readBits(1);
        r2.readBits(1);
        r12 = r2.readBits(3);
        r7 = r2.readBits(1);
        r2.readBits(1);
        r2.readBits(2);
        r2.readBits(1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:228:0x034e, code lost:
    
        if (r6 != 1) goto L230;
     */
    /* JADX WARN: Code restructure failed: missing block: B:229:0x0350, code lost:
    
        r2.readBits(16);
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0060, code lost:
    
        r1 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:230:0x0355, code lost:
    
        r2.readBits(1);
        r4 = r2.readBits(4);
        r2.readBits(2);
        r3 = r2.readBits(3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:231:0x0365, code lost:
    
        if (r3 == 0) goto L247;
     */
    /* JADX WARN: Code restructure failed: missing block: B:233:0x0368, code lost:
    
        if (r3 == 1) goto L247;
     */
    /* JADX WARN: Code restructure failed: missing block: B:235:0x036b, code lost:
    
        if (r3 == 2) goto L246;
     */
    /* JADX WARN: Code restructure failed: missing block: B:237:0x036e, code lost:
    
        if (r3 == 3) goto L246;
     */
    /* JADX WARN: Code restructure failed: missing block: B:239:0x0371, code lost:
    
        if (r3 == 5) goto L244;
     */
    /* JADX WARN: Code restructure failed: missing block: B:241:0x0374, code lost:
    
        if (r3 == 6) goto L244;
     */
    /* JADX WARN: Code restructure failed: missing block: B:242:0x0376, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:244:0x0379, code lost:
    
        r27.sampleSize = 24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:246:0x037f, code lost:
    
        r27.sampleSize = 20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:247:0x0384, code lost:
    
        r27.sampleSize = 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:248:0x0389, code lost:
    
        r2.readBits(1);
        r2.readBits(1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:249:0x0390, code lost:
    
        if (r4 == 6) goto L254;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0063, code lost:
    
        r1 = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:251:0x0393, code lost:
    
        if (r4 == 7) goto L253;
     */
    /* JADX WARN: Code restructure failed: missing block: B:252:0x0395, code lost:
    
        r2.readBits(4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:253:0x039a, code lost:
    
        r2.readBits(4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:254:0x039f, code lost:
    
        r2.readBits(4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:255:0x03a3, code lost:
    
        r1.position((r17 + r3) + 1);
        r12 = r7;
        r7 = r12;
        r17 = r23;
        r18 = r24;
        r3 = r25;
        r6 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:258:0x03be, code lost:
    
        if (r6 != 1683496997) goto L351;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0065, code lost:
    
        r1 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:260:0x03c1, code lost:
    
        if (r2 != (-1)) goto L262;
     */
    /* JADX WARN: Code restructure failed: missing block: B:261:0x03c3, code lost:
    
        r27.samplesPerFrame = r27.samplesPerFrameAtMaxFs;
        r6 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:262:0x03c9, code lost:
    
        r6 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:263:0x03ca, code lost:
    
        r2 = new com.googlecode.mp4parser.boxes.mp4.objectdescriptors.BitReaderBuffer(r1);
        r9 = 8;
        r2.readBits(8);
        r2.readBits(2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:264:0x03dd, code lost:
    
        if (r2.readBits(1) != 0) goto L266;
     */
    /* JADX WARN: Code restructure failed: missing block: B:265:0x03df, code lost:
    
        r4 = 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:266:0x03e2, code lost:
    
        r4 = 20;
        r9 = 12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:267:0x03e6, code lost:
    
        r9 = r2.readBits(r9) + 1;
        r2 = r2.readBits(r4) + 1;
        r1.position(r17 + r9);
        r4 = r1.getInt();
     */
    /* JADX WARN: Code restructure failed: missing block: B:268:0x03fc, code lost:
    
        if (r4 != 1515870810) goto L272;
     */
    /* JADX WARN: Code restructure failed: missing block: B:269:0x03fe, code lost:
    
        if (r11 != true) goto L271;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0067, code lost:
    
        r1 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:270:0x0400, code lost:
    
        r5 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:271:0x0401, code lost:
    
        r18 = r2;
        r9 = r23;
        r11 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:273:0x040a, code lost:
    
        if (r4 != 1191201283) goto L277;
     */
    /* JADX WARN: Code restructure failed: missing block: B:274:0x040c, code lost:
    
        if (r15 != true) goto L276;
     */
    /* JADX WARN: Code restructure failed: missing block: B:275:0x040e, code lost:
    
        r5 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:276:0x040f, code lost:
    
        r18 = r2;
        r9 = r23;
        r15 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:278:0x0418, code lost:
    
        if (r4 != 496366178) goto L283;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0069, code lost:
    
        r1 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:280:0x041c, code lost:
    
        if (r23 != true) goto L282;
     */
    /* JADX WARN: Code restructure failed: missing block: B:281:0x041e, code lost:
    
        r5 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:282:0x041f, code lost:
    
        r18 = r2;
        r9 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:283:0x0423, code lost:
    
        r18 = r2;
        r9 = r23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:284:0x042a, code lost:
    
        if (r4 != 1700671838) goto L289;
     */
    /* JADX WARN: Code restructure failed: missing block: B:286:0x042e, code lost:
    
        if (r24 != true) goto L288;
     */
    /* JADX WARN: Code restructure failed: missing block: B:287:0x0430, code lost:
    
        r5 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:288:0x0431, code lost:
    
        r24 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x006b, code lost:
    
        if (r1 != (-1)) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:290:0x0437, code lost:
    
        if (r4 != 176167201) goto L294;
     */
    /* JADX WARN: Code restructure failed: missing block: B:291:0x0439, code lost:
    
        if (r13 != true) goto L293;
     */
    /* JADX WARN: Code restructure failed: missing block: B:292:0x043b, code lost:
    
        r5 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:293:0x043c, code lost:
    
        r13 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:295:0x0441, code lost:
    
        if (r4 != 1101174087) goto L299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:296:0x0443, code lost:
    
        if (r10 != true) goto L298;
     */
    /* JADX WARN: Code restructure failed: missing block: B:297:0x0445, code lost:
    
        r5 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:298:0x0446, code lost:
    
        r10 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x006d, code lost:
    
        return r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:300:0x044b, code lost:
    
        if (r4 != 45126241) goto L304;
     */
    /* JADX WARN: Code restructure failed: missing block: B:301:0x044d, code lost:
    
        if (r14 != true) goto L303;
     */
    /* JADX WARN: Code restructure failed: missing block: B:302:0x044f, code lost:
    
        r5 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:303:0x0450, code lost:
    
        r14 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:304:0x0451, code lost:
    
        if (r5 != false) goto L306;
     */
    /* JADX WARN: Code restructure failed: missing block: B:305:0x0453, code lost:
    
        r27.frameSize += r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:306:0x0459, code lost:
    
        r1.position(r17 + r18);
        r17 = r9;
        r18 = r24;
        r3 = r25;
        r9 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:308:0x047f, code lost:
    
        throw new java.io.IOException("No DTS_SYNCWORD_* found at " + r1.position());
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x006e, code lost:
    
        if (r8 == 0) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0071, code lost:
    
        if (r8 == 2) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0073, code lost:
    
        switch(r8) {
            case 4: goto L35;
            case 5: goto L35;
            case 6: goto L35;
            case 7: goto L35;
            case 8: goto L35;
            case 9: goto L35;
            default: goto L34;
        };
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0076, code lost:
    
        r8 = 31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:365:?, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:366:?, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x007b, code lost:
    
        if (r6 != 0) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x007f, code lost:
    
        if (r10 != true) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0081, code lost:
    
        if (r14 != false) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0083, code lost:
    
        r27.type = com.coremedia.iso.boxes.sampleentry.AudioSampleEntry.TYPE11;
        r5 = 17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x008b, code lost:
    
        r27.type = com.coremedia.iso.boxes.sampleentry.AudioSampleEntry.TYPE12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x008d, code lost:
    
        r5 = 21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0090, code lost:
    
        if (r13 != true) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0092, code lost:
    
        r27.type = com.coremedia.iso.boxes.sampleentry.AudioSampleEntry.TYPE13;
        r5 = 18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x009a, code lost:
    
        if (r14 != true) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x009c, code lost:
    
        r27.type = com.coremedia.iso.boxes.sampleentry.AudioSampleEntry.TYPE12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x009e, code lost:
    
        if (r15 != false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00a0, code lost:
    
        if (r10 != false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00a2, code lost:
    
        r5 = 19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00a5, code lost:
    
        if (r15 != true) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00a7, code lost:
    
        if (r10 != false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00a9, code lost:
    
        r5 = 20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00ac, code lost:
    
        if (r15 != false) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00ae, code lost:
    
        if (r10 != true) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00b1, code lost:
    
        r5 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00b2, code lost:
    
        r27.samplerate = r27.maxSampleRate;
        r27.sampleSize = 24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00bc, code lost:
    
        if (r9 >= 1) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00c1, code lost:
    
        if (r12 <= 0) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00c3, code lost:
    
        if (r7 == 0) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00c6, code lost:
    
        if (r7 == 2) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00c9, code lost:
    
        if (r7 == 6) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00cb, code lost:
    
        r27.type = com.coremedia.iso.boxes.sampleentry.AudioSampleEntry.TYPE12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00cd, code lost:
    
        r5 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00d0, code lost:
    
        r27.type = com.coremedia.iso.boxes.sampleentry.AudioSampleEntry.TYPE12;
        r5 = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00d5, code lost:
    
        r27.type = "dtsc";
        r5 = 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00da, code lost:
    
        r27.type = "dtsc";
        r5 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x00df, code lost:
    
        r27.type = "dtsc";
        r5 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x00e4, code lost:
    
        r27.type = com.coremedia.iso.boxes.sampleentry.AudioSampleEntry.TYPE12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x00e6, code lost:
    
        if (r12 != 0) goto L118;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x00e8, code lost:
    
        if (r14 != false) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x00ea, code lost:
    
        if (r15 != true) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x00ec, code lost:
    
        r5 = r17;
        r9 = r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x00f0, code lost:
    
        if (r5 != false) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x00f2, code lost:
    
        if (r9 != false) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x00f4, code lost:
    
        if (r10 != false) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x00f6, code lost:
    
        if (r13 != false) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x00f8, code lost:
    
        r5 = 5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x00fb, code lost:
    
        r5 = r17;
        r9 = r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x00ff, code lost:
    
        if (r14 != false) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0101, code lost:
    
        if (r15 != false) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0103, code lost:
    
        if (r5 != false) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0105, code lost:
    
        if (r9 != true) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0107, code lost:
    
        if (r10 != false) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0109, code lost:
    
        if (r13 != false) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x010b, code lost:
    
        r5 = 6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x010e, code lost:
    
        if (r14 != false) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0110, code lost:
    
        if (r15 != true) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0112, code lost:
    
        if (r5 != false) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0114, code lost:
    
        if (r9 != true) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0116, code lost:
    
        if (r10 != false) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0118, code lost:
    
        if (r13 != false) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x011a, code lost:
    
        r5 = 9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x011e, code lost:
    
        if (r14 != false) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0120, code lost:
    
        if (r15 != false) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0122, code lost:
    
        if (r5 != true) goto L104;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean readVariables() throws IOException {
        ByteBuffer map = this.dataSource.map(0L, 25000L);
        int i11 = map.getInt();
        int i12 = map.getInt();
        if (i11 != 1146377032 || i12 != 1145586770) {
            throw new IOException("data does not start with 'DTSHDHDR' as required for a DTS-HD file");
        }
        while (true) {
            if ((i11 == 1398035021 && i12 == 1145132097) || map.remaining() <= 100) {
                break;
            }
            int i13 = (int) map.getLong();
            if (i11 == 1146377032 && i12 == 1145586770) {
                parseDtshdhdr(i13, map);
            } else if (i11 == 1129271877 && i12 == 1397968196) {
                if (!parseCoressmd(i13, map)) {
                    return false;
                }
            } else if (i11 == 1096110162 && i12 == 759710802) {
                if (!parseAuprhdr(i13, map)) {
                    return false;
                }
            } else if (i11 == 1163416659 && i12 == 1398754628) {
                if (!parseExtssmd(i13, map)) {
                    return false;
                }
            } else {
                for (int i14 = 0; i14 < i13; i14++) {
                    map.get();
                }
            }
            i11 = map.getInt();
            i12 = map.getInt();
        }
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractTrack, com.googlecode.mp4parser.authoring.Track
    public List<CompositionTimeToSample.Entry> getCompositionTimeEntries() {
        return null;
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractTrack, com.googlecode.mp4parser.authoring.Track
    public List<SampleDependencyTypeBox.Entry> getSampleDependencies() {
        return null;
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractTrack, com.googlecode.mp4parser.authoring.Track
    public long[] getSyncSamples() {
        return null;
    }

    private List<Sample> generateSamples(DataSource dataSource, int i11, long j11, int i12) throws IOException {
        LookAhead lookAhead = new LookAhead(dataSource, i11, j11, i12);
        ArrayList arrayList = new ArrayList();
        while (true) {
            final ByteBuffer byteBufferFindNextStart = lookAhead.findNextStart();
            if (byteBufferFindNextStart == null) {
                System.err.println("all samples found");
                return arrayList;
            }
            arrayList.add(new Sample() { // from class: com.googlecode.mp4parser.authoring.tracks.DTSTrackImpl.1
                @Override // com.googlecode.mp4parser.authoring.Sample
                public ByteBuffer asByteBuffer() {
                    return byteBufferFindNextStart;
                }

                @Override // com.googlecode.mp4parser.authoring.Sample
                public long getSize() {
                    return byteBufferFindNextStart.rewind().remaining();
                }

                @Override // com.googlecode.mp4parser.authoring.Sample
                public void writeTo(WritableByteChannel writableByteChannel) throws IOException {
                    writableByteChannel.write((ByteBuffer) byteBufferFindNextStart.rewind());
                }
            });
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.dataSource.close();
    }

    @Override // com.googlecode.mp4parser.authoring.Track
    public String getHandler() {
        return "soun";
    }

    @Override // com.googlecode.mp4parser.authoring.Track
    public SampleDescriptionBox getSampleDescriptionBox() {
        return this.sampleDescriptionBox;
    }

    @Override // com.googlecode.mp4parser.authoring.Track
    public long[] getSampleDurations() {
        return this.sampleDurations;
    }

    @Override // com.googlecode.mp4parser.authoring.Track
    public List<Sample> getSamples() {
        return this.samples;
    }

    @Override // com.googlecode.mp4parser.authoring.Track
    public TrackMetaData getTrackMetaData() {
        return this.trackMetaData;
    }

    private int getBitRate(int i11) throws IOException {
        switch (i11) {
            case 0:
                return 32;
            case 1:
                return 56;
            case 2:
                return 64;
            case 3:
                return 96;
            case 4:
                return 112;
            case 5:
                return 128;
            case 6:
                return 192;
            case 7:
                return 224;
            case 8:
                return 256;
            case 9:
                return 320;
            case 10:
                return C37860b.f139807b;
            case 11:
                return ResourceAdapter.f76802y;
            case 12:
                return 512;
            case 13:
                return 576;
            case 14:
                return 640;
            case 15:
                return 768;
            case 16:
                return ImageUtils.SCALE_IMAGE_HEIGHT;
            case 17:
                return 1024;
            case 18:
                return 1152;
            case 19:
                return 1280;
            case 20:
                return 1344;
            case 21:
                return 1408;
            case 22:
                return 1411;
            case 23:
                return 1472;
            case 24:
                return PLCameraParameterType.PLCameraParameterTypeFovRange;
            case 25:
                return -1;
            default:
                throw new IOException("Unknown bitrate value");
        }
    }

    private int getSampleRate(int i11) throws IOException {
        switch (i11) {
            case 1:
                return 8000;
            case 2:
                return 16000;
            case 3:
                return LogType.UNEXP_KNOWN_REASON;
            case 4:
            case 5:
            case 9:
            case 10:
            default:
                throw new IOException("Unknown Sample Rate");
            case 6:
                return 11025;
            case 7:
                return 22050;
            case 8:
                return StreamerConstants.DEFAULT_AUDIO_SAMPLE_RATE;
            case 11:
                return ErrorCode.MSP_ERROR_HTTP_BASE;
            case 12:
                return ErrorCode.ERROR_TTS_INVALID_PARA;
            case 13:
                return 48000;
        }
    }

    private void parse() throws IOException {
        if (readVariables()) {
            this.sampleDescriptionBox = new SampleDescriptionBox();
            AudioSampleEntry audioSampleEntry = new AudioSampleEntry(this.type);
            audioSampleEntry.setChannelCount(this.channelCount);
            audioSampleEntry.setSampleRate(this.samplerate);
            audioSampleEntry.setDataReferenceIndex(1);
            audioSampleEntry.setSampleSize(16);
            audioSampleEntry.addBox(this.ddts);
            this.sampleDescriptionBox.addBox(audioSampleEntry);
            this.trackMetaData.setCreationTime(new Date());
            this.trackMetaData.setModificationTime(new Date());
            this.trackMetaData.setLanguage(this.lang);
            this.trackMetaData.setTimescale(this.samplerate);
            return;
        }
        throw new IOException();
    }

    private boolean parseAuprhdr(int i11, ByteBuffer byteBuffer) {
        int i12;
        byteBuffer.get();
        short s11 = byteBuffer.getShort();
        this.maxSampleRate = (byteBuffer.get() << 16) | (byteBuffer.getShort() & C35467d2.f133506d);
        this.numFramesTotal = byteBuffer.getInt();
        this.samplesPerFrameAtMaxFs = byteBuffer.getShort();
        this.numSamplesOrigAudioAtMaxFs = (byteBuffer.get() << ISO7816.INS_VERIFY_20) | (byteBuffer.getInt() & 65535);
        this.channelMask = byteBuffer.getShort();
        this.codecDelayAtMaxFs = byteBuffer.getShort();
        if ((s11 & 3) == 3) {
            this.bcCoreMaxSampleRate = (byteBuffer.get() << 16) | (byteBuffer.getShort() & C35467d2.f133506d);
            this.bcCoreBitRate = byteBuffer.getShort();
            this.bcCoreChannelMask = byteBuffer.getShort();
            i12 = 28;
        } else {
            i12 = 21;
        }
        if ((s11 & 4) > 0) {
            this.lsbTrimPercent = byteBuffer.get();
            i12++;
        }
        if ((s11 & 8) > 0) {
            this.lbrCodingPresent = 1;
        }
        while (i12 < i11) {
            byteBuffer.get();
            i12++;
        }
        return true;
    }

    private boolean parseCoressmd(int i11, ByteBuffer byteBuffer) {
        this.coreMaxSampleRate = (byteBuffer.get() << 16) | (byteBuffer.getShort() & C35467d2.f133506d);
        this.coreBitRate = byteBuffer.getShort();
        this.coreChannelMask = byteBuffer.getShort();
        this.coreFramePayloadInBytes = byteBuffer.getInt();
        for (int i12 = 11; i12 < i11; i12++) {
            byteBuffer.get();
        }
        return true;
    }

    private void parseDtshdhdr(int i11, ByteBuffer byteBuffer) {
        byteBuffer.getInt();
        byteBuffer.get();
        byteBuffer.getInt();
        byteBuffer.get();
        short s11 = byteBuffer.getShort();
        byteBuffer.get();
        byte b11 = byteBuffer.get();
        this.numExtSubStreams = b11;
        if ((s11 & 1) == 1) {
            this.isVBR = true;
        }
        if ((s11 & 8) == 8) {
            this.coreSubStreamPresent = true;
        }
        if ((s11 & 16) == 16) {
            this.extensionSubStreamPresent = true;
            this.numExtSubStreams = b11 + 1;
        } else {
            this.numExtSubStreams = 0;
        }
        for (int i12 = 14; i12 < i11; i12++) {
            byteBuffer.get();
        }
    }

    private boolean parseExtssmd(int i11, ByteBuffer byteBuffer) {
        int i12;
        this.extAvgBitrate = (byteBuffer.get() << 16) | (byteBuffer.getShort() & C35467d2.f133506d);
        if (this.isVBR) {
            this.extPeakBitrate = (byteBuffer.get() << 16) | (byteBuffer.getShort() & C35467d2.f133506d);
            this.extSmoothBuffSize = byteBuffer.getShort();
            i12 = 8;
        } else {
            this.extFramePayloadInBytes = byteBuffer.getInt();
            i12 = 7;
        }
        while (i12 < i11) {
            byteBuffer.get();
            i12++;
        }
        return true;
    }

    public DTSTrackImpl(DataSource dataSource) throws IOException {
        super(dataSource.toString());
        this.trackMetaData = new TrackMetaData();
        this.frameSize = 0;
        this.dataOffset = 0;
        this.ddts = new DTSSpecificBox();
        this.isVBR = false;
        this.coreSubStreamPresent = false;
        this.extensionSubStreamPresent = false;
        this.numExtSubStreams = 0;
        this.coreMaxSampleRate = 0;
        this.coreBitRate = 0;
        this.coreChannelMask = 0;
        this.coreFramePayloadInBytes = 0;
        this.extAvgBitrate = 0;
        this.extPeakBitrate = 0;
        this.extSmoothBuffSize = 0;
        this.extFramePayloadInBytes = 0;
        this.maxSampleRate = 0;
        this.lbrCodingPresent = 0;
        this.numFramesTotal = 0;
        this.samplesPerFrameAtMaxFs = 0;
        this.numSamplesOrigAudioAtMaxFs = 0;
        this.channelMask = 0;
        this.codecDelayAtMaxFs = 0;
        this.bcCoreMaxSampleRate = 0;
        this.bcCoreBitRate = 0;
        this.bcCoreChannelMask = 0;
        this.lsbTrimPercent = 0;
        this.type = "none";
        this.lang = "eng";
        this.dataSource = dataSource;
        parse();
    }
}
