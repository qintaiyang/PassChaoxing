package com.googlecode.mp4parser.authoring.tracks.h265;

import com.googlecode.mp4parser.h264.read.CAVLCReader;
import com.googlecode.mp4parser.util.ByteBufferByteChannel;
import java.io.IOException;
import java.lang.reflect.Array;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class VideoParameterSet {
    ByteBuffer vps;
    int vps_parameter_set_id;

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

    public ByteBuffer toByteBuffer() {
        return this.vps;
    }

    public VideoParameterSet(ByteBuffer byteBuffer) throws IOException {
        int i11;
        int i12;
        int i13;
        int i14;
        this.vps = byteBuffer;
        CAVLCReader cAVLCReader = new CAVLCReader(Channels.newInputStream(new ByteBufferByteChannel((ByteBuffer) byteBuffer.position(0))));
        this.vps_parameter_set_id = cAVLCReader.readU(4, "vps_parameter_set_id");
        cAVLCReader.readU(2, "vps_reserved_three_2bits");
        cAVLCReader.readU(6, "vps_max_layers_minus1");
        int u11 = cAVLCReader.readU(3, "vps_max_sub_layers_minus1");
        cAVLCReader.readBool("vps_temporal_id_nesting_flag");
        cAVLCReader.readU(16, "vps_reserved_0xffff_16bits");
        profile_tier_level(u11, cAVLCReader);
        boolean bool = cAVLCReader.readBool("vps_sub_layer_ordering_info_present_flag");
        if (bool) {
            i11 = 1;
        } else {
            i11 = u11 + 1;
        }
        int[] iArr = new int[i11];
        if (bool) {
            i12 = 1;
        } else {
            i12 = u11 + 1;
        }
        int[] iArr2 = new int[i12];
        if (bool) {
            i13 = 1;
        } else {
            i13 = u11 + 1;
        }
        int[] iArr3 = new int[i13];
        if (bool) {
            i14 = 0;
        } else {
            i14 = u11;
        }
        while (i14 <= u11) {
            iArr[i14] = cAVLCReader.readUE("vps_max_dec_pic_buffering_minus1[" + i14 + "]");
            iArr2[i14] = cAVLCReader.readUE("vps_max_dec_pic_buffering_minus1[" + i14 + "]");
            iArr3[i14] = cAVLCReader.readUE("vps_max_dec_pic_buffering_minus1[" + i14 + "]");
            i14++;
        }
        int u12 = cAVLCReader.readU(6, "vps_max_layer_id");
        int ue2 = cAVLCReader.readUE("vps_num_layer_sets_minus1");
        boolean[][] zArr = (boolean[][]) Array.newInstance((Class<?>) Boolean.TYPE, ue2, u12);
        for (int i15 = 1; i15 <= ue2; i15++) {
            for (int i16 = 0; i16 <= u12; i16++) {
                zArr[i15][i16] = cAVLCReader.readBool("layer_id_included_flag[" + i15 + "][" + i16 + "]");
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
            for (int i17 = 0; i17 < ue3; i17++) {
                iArr4[i17] = cAVLCReader.readUE("hrd_layer_set_idx[" + i17 + "]");
                if (i17 > 0) {
                    zArr2[i17] = cAVLCReader.readBool("cprms_present_flag[" + i17 + "]");
                } else {
                    zArr2[0] = true;
                }
                hrd_parameters(zArr2[i17], u11, cAVLCReader);
            }
        }
        if (cAVLCReader.readBool("vps_extension_flag")) {
            while (cAVLCReader.moreRBSPData()) {
                cAVLCReader.readBool("vps_extension_data_flag");
            }
        }
        cAVLCReader.readTrailingBits();
    }
}
