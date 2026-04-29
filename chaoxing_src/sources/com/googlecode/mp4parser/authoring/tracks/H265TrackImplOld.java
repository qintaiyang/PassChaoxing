package com.googlecode.mp4parser.authoring.tracks;

import com.coremedia.iso.IsoTypeReader;
import com.googlecode.mp4parser.DataSource;
import com.googlecode.mp4parser.FileDataSourceImpl;
import com.googlecode.mp4parser.authoring.Sample;
import com.googlecode.mp4parser.authoring.SampleImpl;
import com.googlecode.mp4parser.h264.read.CAVLCReader;
import com.googlecode.mp4parser.util.ByteBufferByteChannel;
import com.mp4parser.iso14496.part15.HevcDecoderConfigurationRecord;
import java.io.EOFException;
import java.io.IOException;
import java.lang.reflect.Array;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class H265TrackImplOld {
    public static final int AUD_NUT = 35;
    private static final int BLA_N_LP = 18;
    private static final int BLA_W_LP = 16;
    private static final int BLA_W_RADL = 17;
    private static final long BUFFER = 1048576;
    private static final int CRA_NUT = 21;
    private static final int IDR_N_LP = 20;
    private static final int IDR_W_RADL = 19;
    public static final int PPS_NUT = 34;
    public static final int PREFIX_SEI_NUT = 39;
    private static final int RADL_N = 6;
    private static final int RADL_R = 7;
    private static final int RASL_N = 8;
    private static final int RASL_R = 9;
    public static final int RSV_NVCL41 = 41;
    public static final int RSV_NVCL42 = 42;
    public static final int RSV_NVCL43 = 43;
    public static final int RSV_NVCL44 = 44;
    public static final int SPS_NUT = 33;
    private static final int STSA_N = 4;
    private static final int STSA_R = 5;
    private static final int TRAIL_N = 0;
    private static final int TRAIL_R = 1;
    private static final int TSA_N = 2;
    private static final int TSA_R = 3;
    public static final int UNSPEC48 = 48;
    public static final int UNSPEC49 = 49;
    public static final int UNSPEC50 = 50;
    public static final int UNSPEC51 = 51;
    public static final int UNSPEC52 = 52;
    public static final int UNSPEC53 = 53;
    public static final int UNSPEC54 = 54;
    public static final int UNSPEC55 = 55;
    public static final int VPS_NUT = 32;
    LinkedHashMap<Long, ByteBuffer> videoParamterSets = new LinkedHashMap<>();
    LinkedHashMap<Long, ByteBuffer> sequenceParamterSets = new LinkedHashMap<>();
    LinkedHashMap<Long, ByteBuffer> pictureParamterSets = new LinkedHashMap<>();
    List<Long> syncSamples = new ArrayList();
    List<Sample> samples = new ArrayList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class LookAhead {
        ByteBuffer buffer;
        DataSource dataSource;
        long start;
        long bufferStartPos = 0;
        int inBufferPos = 0;

        public LookAhead(DataSource dataSource) throws IOException {
            this.dataSource = dataSource;
            fillBuffer();
        }

        public void discardByte() {
            this.inBufferPos++;
        }

        public void discardNext3AndMarkStart() {
            int i11 = this.inBufferPos + 3;
            this.inBufferPos = i11;
            this.start = this.bufferStartPos + i11;
        }

        public void fillBuffer() throws IOException {
            DataSource dataSource = this.dataSource;
            this.buffer = dataSource.map(this.bufferStartPos, Math.min(dataSource.size() - this.bufferStartPos, 1048576L));
        }

        public ByteBuffer getNal() {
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

        public boolean nextThreeEquals000or001orEof() throws IOException {
            int iLimit = this.buffer.limit();
            int i11 = this.inBufferPos;
            if (iLimit - i11 >= 3) {
                return this.buffer.get(i11) == 0 && this.buffer.get(this.inBufferPos + 1) == 0 && (this.buffer.get(this.inBufferPos + 2) == 0 || this.buffer.get(this.inBufferPos + 2) == 1);
            }
            if (this.bufferStartPos + i11 + 3 > this.dataSource.size()) {
                return this.bufferStartPos + ((long) this.inBufferPos) == this.dataSource.size();
            }
            this.bufferStartPos = this.start;
            this.inBufferPos = 0;
            fillBuffer();
            return nextThreeEquals000or001orEof();
        }

        public boolean nextThreeEquals001() throws IOException {
            int iLimit = this.buffer.limit();
            int i11 = this.inBufferPos;
            if (iLimit - i11 >= 3) {
                return this.buffer.get(i11) == 0 && this.buffer.get(this.inBufferPos + 1) == 0 && this.buffer.get(this.inBufferPos + 2) == 1;
            }
            if (this.bufferStartPos + i11 == this.dataSource.size()) {
                throw new EOFException();
            }
            throw new RuntimeException("buffer repositioning require");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class NalUnitHeader {
        int forbiddenZeroFlag;
        int nalUnitType;
        int nuhLayerId;
        int nuhTemporalIdPlusOne;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum PARSE_STATE {
        AUD_SEI_SLICE,
        SEI_SLICE,
        SLICE_OES_EOB;

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static PARSE_STATE[] valuesCustom() {
            PARSE_STATE[] parse_stateArrValuesCustom = values();
            int length = parse_stateArrValuesCustom.length;
            PARSE_STATE[] parse_stateArr = new PARSE_STATE[length];
            System.arraycopy(parse_stateArrValuesCustom, 0, parse_stateArr, 0, length);
            return parse_stateArr;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void hrd_parameters(boolean z11, int i11, CAVLCReader cAVLCReader) throws IOException {
        boolean bool;
        boolean bool2;
        boolean bool3;
        if (z11) {
            bool = cAVLCReader.readBool("nal_hrd_parameters_present_flag");
            bool2 = cAVLCReader.readBool("vcl_hrd_parameters_present_flag");
            if (bool || bool2) {
                bool3 = cAVLCReader.readBool("sub_pic_hrd_params_present_flag");
                if (bool3) {
                    cAVLCReader.readU(8, "tick_divisor_minus2");
                    cAVLCReader.readU(5, "du_cpb_removal_delay_increment_length_minus1");
                    cAVLCReader.readBool("sub_pic_cpb_params_in_pic_timing_sei_flag");
                    cAVLCReader.readU(5, "dpb_output_delay_du_length_minus1");
                }
                cAVLCReader.readU(4, "bit_rate_scale");
                cAVLCReader.readU(4, "cpb_size_scale");
                if (bool3) {
                    cAVLCReader.readU(4, "cpb_size_du_scale");
                }
                cAVLCReader.readU(5, "initial_cpb_removal_delay_length_minus1");
                cAVLCReader.readU(5, "au_cpb_removal_delay_length_minus1");
                cAVLCReader.readU(5, "dpb_output_delay_length_minus1");
            }
            boolean[] zArr = new boolean[i11];
            boolean[] zArr2 = new boolean[i11];
            boolean[] zArr3 = new boolean[i11];
            int[] iArr = new int[i11];
            int[] iArr2 = new int[i11];
            for (int i12 = 0; i12 <= i11; i12++) {
                boolean bool4 = cAVLCReader.readBool("fixed_pic_rate_general_flag[" + i12 + "]");
                zArr[i12] = bool4;
                if (!bool4) {
                    zArr2[i12] = cAVLCReader.readBool("fixed_pic_rate_within_cvs_flag[" + i12 + "]");
                }
                if (zArr2[i12]) {
                    iArr2[i12] = cAVLCReader.readUE("elemental_duration_in_tc_minus1[" + i12 + "]");
                } else {
                    zArr3[i12] = cAVLCReader.readBool("low_delay_hrd_flag[" + i12 + "]");
                }
                if (!zArr3[i12]) {
                    iArr[i12] = cAVLCReader.readUE("cpb_cnt_minus1[" + i12 + "]");
                }
                if (bool) {
                    sub_layer_hrd_parameters(i12, iArr[i12], bool3, cAVLCReader);
                }
                if (bool2) {
                    sub_layer_hrd_parameters(i12, iArr[i12], bool3, cAVLCReader);
                }
            }
        }
        bool = false;
        bool2 = false;
        bool3 = false;
        boolean[] zArr4 = new boolean[i11];
        boolean[] zArr22 = new boolean[i11];
        boolean[] zArr32 = new boolean[i11];
        int[] iArr3 = new int[i11];
        int[] iArr22 = new int[i11];
        while (i12 <= i11) {
        }
    }

    public NalUnitHeader getNalUnitHeader(ByteBuffer byteBuffer) {
        byteBuffer.position(0);
        int uInt16 = IsoTypeReader.readUInt16(byteBuffer);
        NalUnitHeader nalUnitHeader = new NalUnitHeader();
        nalUnitHeader.forbiddenZeroFlag = (32768 & uInt16) >> 15;
        nalUnitHeader.nalUnitType = (uInt16 & 32256) >> 9;
        nalUnitHeader.nuhLayerId = (uInt16 & 504) >> 3;
        nalUnitHeader.nuhTemporalIdPlusOne = uInt16 & 7;
        return nalUnitHeader;
    }

    public H265TrackImplOld(DataSource dataSource) throws IOException {
        LookAhead lookAhead = new LookAhead(dataSource);
        ArrayList arrayList = new ArrayList();
        long j11 = 1;
        long j12 = 1;
        int i11 = 0;
        while (true) {
            ByteBuffer byteBufferFindNextNal = findNextNal(lookAhead);
            if (byteBufferFindNextNal == null) {
                System.err.println("");
                HevcDecoderConfigurationRecord hevcDecoderConfigurationRecord = new HevcDecoderConfigurationRecord();
                hevcDecoderConfigurationRecord.setArrays(getArrays());
                hevcDecoderConfigurationRecord.setAvgFrameRate(0);
                return;
            }
            NalUnitHeader nalUnitHeader = getNalUnitHeader(byteBufferFindNextNal);
            switch (nalUnitHeader.nalUnitType) {
                case 32:
                    this.videoParamterSets.put(Long.valueOf(j12), byteBufferFindNextNal);
                    break;
                case 33:
                    this.sequenceParamterSets.put(Long.valueOf(j12), byteBufferFindNextNal);
                    break;
                case 34:
                    this.pictureParamterSets.put(Long.valueOf(j12), byteBufferFindNextNal);
                    break;
            }
            int i12 = nalUnitHeader.nalUnitType;
            i11 = i12 < 32 ? i12 : i11;
            if (isFirstOfAU(i12, byteBufferFindNextNal, arrayList) && !arrayList.isEmpty()) {
                System.err.println("##########################");
                for (ByteBuffer byteBuffer : arrayList) {
                    NalUnitHeader nalUnitHeader2 = getNalUnitHeader(byteBuffer);
                    System.err.println(String.format("type: %3d - layer: %3d - tempId: %3d - size: %3d", Integer.valueOf(nalUnitHeader2.nalUnitType), Integer.valueOf(nalUnitHeader2.nuhLayerId), Integer.valueOf(nalUnitHeader2.nuhTemporalIdPlusOne), Integer.valueOf(byteBuffer.limit())));
                    j11 = 1;
                }
                System.err.println("                          ##########################");
                this.samples.add(createSample(arrayList));
                arrayList.clear();
                j12 += j11;
            }
            arrayList.add(byteBufferFindNextNal);
            if (i11 >= 16 && i11 <= 21) {
                this.syncSamples.add(Long.valueOf(j12));
            }
            j11 = 1;
        }
    }

    private List<HevcDecoderConfigurationRecord.Array> getArrays() {
        HevcDecoderConfigurationRecord.Array array = new HevcDecoderConfigurationRecord.Array();
        array.array_completeness = true;
        array.nal_unit_type = 32;
        array.nalUnits = new ArrayList();
        for (ByteBuffer byteBuffer : this.videoParamterSets.values()) {
            byte[] bArr = new byte[byteBuffer.limit()];
            byteBuffer.position(0);
            byteBuffer.get(bArr);
            array.nalUnits.add(bArr);
        }
        HevcDecoderConfigurationRecord.Array array2 = new HevcDecoderConfigurationRecord.Array();
        array2.array_completeness = true;
        array2.nal_unit_type = 33;
        array2.nalUnits = new ArrayList();
        for (ByteBuffer byteBuffer2 : this.sequenceParamterSets.values()) {
            byte[] bArr2 = new byte[byteBuffer2.limit()];
            byteBuffer2.position(0);
            byteBuffer2.get(bArr2);
            array2.nalUnits.add(bArr2);
        }
        HevcDecoderConfigurationRecord.Array array3 = new HevcDecoderConfigurationRecord.Array();
        array3.array_completeness = true;
        array3.nal_unit_type = 33;
        array3.nalUnits = new ArrayList();
        for (ByteBuffer byteBuffer3 : this.pictureParamterSets.values()) {
            byte[] bArr3 = new byte[byteBuffer3.limit()];
            byteBuffer3.position(0);
            byteBuffer3.get(bArr3);
            array3.nalUnits.add(bArr3);
        }
        return Arrays.asList(array, array2, array3);
    }

    public static void main(String[] strArr) throws IOException {
        new H265TrackImplOld(new FileDataSourceImpl("c:\\content\\test-UHD-HEVC_01_FMV_Med_track1.hvc"));
    }

    public int getFrameRate(ByteBuffer byteBuffer) throws IOException {
        CAVLCReader cAVLCReader = new CAVLCReader(Channels.newInputStream(new ByteBufferByteChannel((ByteBuffer) byteBuffer.position(0))));
        cAVLCReader.readU(4, "vps_parameter_set_id");
        cAVLCReader.readU(2, "vps_reserved_three_2bits");
        cAVLCReader.readU(6, "vps_max_layers_minus1");
        int u11 = cAVLCReader.readU(3, "vps_max_sub_layers_minus1");
        cAVLCReader.readBool("vps_temporal_id_nesting_flag");
        cAVLCReader.readU(16, "vps_reserved_0xffff_16bits");
        profile_tier_level(u11, cAVLCReader);
        boolean bool = cAVLCReader.readBool("vps_sub_layer_ordering_info_present_flag");
        int[] iArr = new int[bool ? 0 : u11];
        int[] iArr2 = new int[bool ? 0 : u11];
        int[] iArr3 = new int[bool ? 0 : u11];
        for (int i11 = bool ? 0 : u11; i11 <= u11; i11++) {
            iArr[i11] = cAVLCReader.readUE("vps_max_dec_pic_buffering_minus1[" + i11 + "]");
            iArr2[i11] = cAVLCReader.readUE("vps_max_dec_pic_buffering_minus1[" + i11 + "]");
            iArr3[i11] = cAVLCReader.readUE("vps_max_dec_pic_buffering_minus1[" + i11 + "]");
        }
        int u12 = cAVLCReader.readU(6, "vps_max_layer_id");
        int ue2 = cAVLCReader.readUE("vps_num_layer_sets_minus1");
        boolean[][] zArr = (boolean[][]) Array.newInstance((Class<?>) Boolean.TYPE, ue2, u12);
        for (int i12 = 1; i12 <= ue2; i12++) {
            for (int i13 = 0; i13 <= u12; i13++) {
                zArr[i12][i13] = cAVLCReader.readBool("layer_id_included_flag[" + i12 + "][" + i13 + "]");
            }
        }
        if (cAVLCReader.readBool("vps_timing_info_present_flag")) {
            cAVLCReader.readU(32, "vps_num_units_in_tick");
            cAVLCReader.readU(32, "vps_time_scale");
            if (cAVLCReader.readBool("vps_poc_proportional_to_timing_flag")) {
                cAVLCReader.readUE("vps_num_ticks_poc_diff_one_minus1");
            }
            int ue3 = cAVLCReader.readUE("vps_num_hrd_parameters");
            int[] iArr4 = new int[ue3];
            boolean[] zArr2 = new boolean[ue3];
            for (int i14 = 0; i14 < ue3; i14++) {
                iArr4[i14] = cAVLCReader.readUE("hrd_layer_set_idx[" + i14 + "]");
                if (i14 > 0) {
                    zArr2[i14] = cAVLCReader.readBool("cprms_present_flag[" + i14 + "]");
                } else {
                    zArr2[0] = true;
                }
                hrd_parameters(zArr2[i14], u11, cAVLCReader);
            }
        }
        if (cAVLCReader.readBool("vps_extension_flag")) {
            while (cAVLCReader.moreRBSPData()) {
                cAVLCReader.readBool("vps_extension_data_flag");
            }
        }
        cAVLCReader.readTrailingBits();
        return 0;
    }

    public void profile_tier_level(int i11, CAVLCReader cAVLCReader) throws IOException {
        int i12 = i11;
        int i13 = 2;
        cAVLCReader.readU(2, "general_profile_space ");
        cAVLCReader.readBool("general_tier_flag");
        cAVLCReader.readU(5, "general_profile_idc");
        int i14 = 32;
        boolean[] zArr = new boolean[32];
        char c11 = 0;
        int i15 = 0;
        while (i15 < i14) {
            zArr[i15] = cAVLCReader.readBool("general_profile_compatibility_flag[" + i15 + "]");
            i15++;
            i12 = i11;
            i14 = 32;
            i13 = 2;
            c11 = 0;
        }
        cAVLCReader.readBool("general_progressive_source_flag");
        cAVLCReader.readBool("general_interlaced_source_flag");
        cAVLCReader.readBool("general_non_packed_constraint_flag");
        cAVLCReader.readBool("general_frame_only_constraint_flag");
        cAVLCReader.readU(44, "general_reserved_zero_44bits");
        int i16 = 8;
        cAVLCReader.readU(8, "general_level_idc");
        boolean[] zArr2 = new boolean[i12];
        boolean[] zArr3 = new boolean[i12];
        int i17 = 0;
        while (i17 < i12) {
            zArr2[i17] = cAVLCReader.readBool("sub_layer_profile_present_flag[" + i17 + "]");
            zArr3[i17] = cAVLCReader.readBool("sub_layer_level_present_flag[" + i17 + "]");
            i17++;
            i12 = i11;
            i14 = 32;
            i13 = 2;
            c11 = 0;
            i16 = 8;
        }
        if (i12 > 0) {
            for (int i18 = i12; i18 < i16; i18++) {
                cAVLCReader.readU(i13, "reserved_zero_2bits");
            }
        }
        int[] iArr = new int[i12];
        boolean[] zArr4 = new boolean[i12];
        int[] iArr2 = new int[i12];
        int[] iArr3 = new int[i13];
        iArr3[1] = i14;
        iArr3[c11] = i12;
        boolean[][] zArr5 = (boolean[][]) Array.newInstance((Class<?>) Boolean.TYPE, iArr3);
        boolean[] zArr6 = new boolean[i12];
        boolean[] zArr7 = new boolean[i12];
        boolean[] zArr8 = new boolean[i12];
        boolean[] zArr9 = new boolean[i12];
        int[] iArr4 = new int[i12];
        int i19 = 0;
        while (i19 < i12) {
            if (zArr2[i19]) {
                iArr[i19] = cAVLCReader.readU(2, "sub_layer_profile_space[" + i19 + "]");
                zArr4[i19] = cAVLCReader.readBool("sub_layer_tier_flag[" + i19 + "]");
                iArr2[i19] = cAVLCReader.readU(5, "sub_layer_profile_idc[" + i19 + "]");
                int i21 = 0;
                while (i21 < 32) {
                    zArr5[i19][i21] = cAVLCReader.readBool("sub_layer_profile_compatibility_flag[" + i19 + "][" + i21 + "]");
                    i21++;
                    iArr4 = iArr4;
                }
                zArr6[i19] = cAVLCReader.readBool("sub_layer_progressive_source_flag[" + i19 + "]");
                zArr7[i19] = cAVLCReader.readBool("sub_layer_interlaced_source_flag[" + i19 + "]");
                zArr8[i19] = cAVLCReader.readBool("sub_layer_non_packed_constraint_flag[" + i19 + "]");
                zArr9[i19] = cAVLCReader.readBool("sub_layer_frame_only_constraint_flag[" + i19 + "]");
                cAVLCReader.readNBit(44, "reserved");
            }
            int[] iArr5 = iArr4;
            if (zArr3[i19]) {
                iArr5[i19] = cAVLCReader.readU(8, "sub_layer_level_idc");
            }
            i19++;
            i12 = i11;
            iArr4 = iArr5;
        }
    }

    public void sub_layer_hrd_parameters(int i11, int i12, boolean z11, CAVLCReader cAVLCReader) throws IOException {
        int[] iArr = new int[i12];
        int[] iArr2 = new int[i12];
        int[] iArr3 = new int[i12];
        int[] iArr4 = new int[i12];
        boolean[] zArr = new boolean[i12];
        for (int i13 = 0; i13 <= i12; i13++) {
            iArr[i13] = cAVLCReader.readUE("bit_rate_value_minus1[" + i13 + "]");
            iArr2[i13] = cAVLCReader.readUE("cpb_size_value_minus1[" + i13 + "]");
            if (z11) {
                iArr3[i13] = cAVLCReader.readUE("cpb_size_du_value_minus1[" + i13 + "]");
                iArr4[i13] = cAVLCReader.readUE("bit_rate_du_value_minus1[" + i13 + "]");
            }
            zArr[i13] = cAVLCReader.readBool("cbr_flag[" + i13 + "]");
        }
    }

    private ByteBuffer findNextNal(LookAhead lookAhead) throws IOException {
        while (!lookAhead.nextThreeEquals001()) {
            try {
                lookAhead.discardByte();
            } catch (EOFException unused) {
                return null;
            }
        }
        lookAhead.discardNext3AndMarkStart();
        while (!lookAhead.nextThreeEquals000or001orEof()) {
            lookAhead.discardByte();
        }
        return lookAhead.getNal();
    }

    public Sample createSample(List<ByteBuffer> list) {
        byte[] bArr = new byte[list.size() * 4];
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        Iterator<ByteBuffer> it = list.iterator();
        while (it.hasNext()) {
            byteBufferWrap.putInt(it.next().remaining());
        }
        ByteBuffer[] byteBufferArr = new ByteBuffer[list.size() * 2];
        for (int i11 = 0; i11 < list.size(); i11++) {
            int i12 = i11 * 2;
            byteBufferArr[i12] = ByteBuffer.wrap(bArr, i11 * 4, 4);
            byteBufferArr[i12 + 1] = list.get(i11);
        }
        return new SampleImpl(byteBufferArr);
    }

    public boolean isFirstOfAU(int i11, ByteBuffer byteBuffer, List<ByteBuffer> list) {
        boolean z11;
        if (list.isEmpty()) {
            return true;
        }
        if (getNalUnitHeader(list.get(list.size() - 1)).nalUnitType <= 31) {
            z11 = true;
        } else {
            z11 = false;
        }
        switch (i11) {
            case 32:
            case 33:
            case 34:
            case 35:
            case 39:
            case 41:
            case 42:
            case 43:
            case 44:
            case 48:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 54:
            case 55:
                if (z11) {
                    return true;
                }
                break;
        }
        switch (i11) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
                break;
            default:
                switch (i11) {
                }
                return true;
        }
        byteBuffer.position(0);
        byteBuffer.get(new byte[50]);
        byteBuffer.position(2);
        int uInt8 = IsoTypeReader.readUInt8(byteBuffer);
        if (z11 && (uInt8 & 128) > 0) {
            return true;
        }
        return false;
    }
}
