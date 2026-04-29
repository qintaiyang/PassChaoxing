package com.googlecode.mp4parser.authoring.tracks.h265;

import com.googlecode.mp4parser.h264.read.CAVLCReader;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Array;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class SequenceParameterSetRbsp {
    private void profile_tier_level(int i11, CAVLCReader cAVLCReader) throws IOException {
        long[] jArr;
        int i12 = i11;
        int i13 = 2;
        cAVLCReader.readU(2, "general_profile_space");
        cAVLCReader.readBool("general_tier_flag");
        cAVLCReader.readU(5, "general_profile_idc");
        int i14 = 32;
        boolean[] zArr = new boolean[32];
        char c11 = 0;
        int i15 = 0;
        while (i15 < i14) {
            zArr[i15] = cAVLCReader.readBool();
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
        cAVLCReader.readNBit(44, "general_reserved_zero_44bits");
        cAVLCReader.readByte();
        boolean[] zArr2 = new boolean[i12];
        boolean[] zArr3 = new boolean[i12];
        int i16 = 0;
        while (i16 < i12) {
            zArr2[i16] = cAVLCReader.readBool("sub_layer_profile_present_flag[" + i16 + "]");
            zArr3[i16] = cAVLCReader.readBool("sub_layer_level_present_flag[" + i16 + "]");
            i16++;
            i12 = i11;
            i14 = 32;
            i13 = 2;
            c11 = 0;
        }
        if (i12 > 0) {
            int[] iArr = new int[8];
            for (int i17 = i12; i17 < 8; i17++) {
                iArr[i17] = cAVLCReader.readU(i13, "reserved_zero_2bits[" + i17 + "]");
            }
        }
        int[] iArr2 = new int[i12];
        boolean[] zArr4 = new boolean[i12];
        int[] iArr3 = new int[i12];
        int[] iArr4 = new int[i13];
        iArr4[1] = i14;
        iArr4[c11] = i12;
        boolean[][] zArr5 = (boolean[][]) Array.newInstance((Class<?>) Boolean.TYPE, iArr4);
        boolean[] zArr6 = new boolean[i12];
        boolean[] zArr7 = new boolean[i12];
        boolean[] zArr8 = new boolean[i12];
        boolean[] zArr9 = new boolean[i12];
        long[] jArr2 = new long[i12];
        int[] iArr5 = new int[i12];
        int i18 = 0;
        while (i18 < i12) {
            if (zArr2[i18]) {
                jArr = jArr2;
                iArr2[i18] = cAVLCReader.readU(2, "sub_layer_profile_space[" + i18 + "]");
                zArr4[i18] = cAVLCReader.readBool("sub_layer_tier_flag[" + i18 + "]");
                iArr3[i18] = cAVLCReader.readU(5, "sub_layer_profile_idc[" + i18 + "]");
                int i19 = 0;
                while (i19 < 32) {
                    zArr5[i18][i19] = cAVLCReader.readBool("sub_layer_profile_compatibility_flag[" + i18 + "][" + i19 + "]");
                    i19++;
                    iArr5 = iArr5;
                }
                zArr6[i18] = cAVLCReader.readBool("sub_layer_progressive_source_flag[" + i18 + "]");
                zArr7[i18] = cAVLCReader.readBool("sub_layer_interlaced_source_flag[" + i18 + "]");
                zArr8[i18] = cAVLCReader.readBool("sub_layer_non_packed_constraint_flag[" + i18 + "]");
                zArr9[i18] = cAVLCReader.readBool("sub_layer_frame_only_constraint_flag[" + i18 + "]");
                jArr[i18] = cAVLCReader.readNBit(44);
            } else {
                jArr = jArr2;
            }
            int[] iArr6 = iArr5;
            if (zArr3[i18]) {
                iArr6[i18] = cAVLCReader.readU(8, "sub_layer_level_idc[" + i18 + "]");
            }
            i18++;
            i12 = i11;
            jArr2 = jArr;
            iArr5 = iArr6;
        }
    }

    private void scaling_list_data(CAVLCReader cAVLCReader) throws IOException {
        int i11 = 4;
        boolean[][] zArr = new boolean[4][];
        int[][] iArr = new int[4][];
        int[][] iArr2 = new int[2][];
        int[][][] iArr3 = new int[4][][];
        int i12 = 0;
        while (i12 < i11) {
            int i13 = 0;
            while (true) {
                if (i13 >= (i12 == 3 ? 2 : 6)) {
                    break;
                }
                zArr[i12] = new boolean[i12 == 3 ? 2 : 6];
                iArr[i12] = new int[i12 == 3 ? 2 : 6];
                iArr3[i12] = new int[i12 == 3 ? 2 : 6][];
                zArr[i12][i13] = cAVLCReader.readBool();
                if (zArr[i12][i13]) {
                    int iMin = Math.min(64, 1 << ((i12 << 1) + i11));
                    int se2 = 8;
                    if (i12 > 1) {
                        int i14 = i12 - 2;
                        iArr2[i14][i13] = cAVLCReader.readSE("scaling_list_dc_coef_minus8[" + i12 + "- 2][" + i13 + "]");
                        se2 = 8 + iArr2[i14][i13];
                    }
                    iArr3[i12][i13] = new int[iMin];
                    for (int i15 = 0; i15 < iMin; i15++) {
                        se2 = ((se2 + cAVLCReader.readSE("scaling_list_delta_coef ")) + 256) % 256;
                        iArr3[i12][i13][i15] = se2;
                    }
                } else {
                    iArr[i12][i13] = cAVLCReader.readUE("scaling_list_pred_matrix_id_delta[" + i12 + "][" + i13 + "]");
                }
                i13++;
                i11 = 4;
            }
            i12++;
        }
    }

    public SequenceParameterSetRbsp(InputStream inputStream) throws IOException {
        int i11;
        CAVLCReader cAVLCReader = new CAVLCReader(inputStream);
        cAVLCReader.readNBit(4, "sps_video_parameter_set_id");
        int nBit = (int) cAVLCReader.readNBit(3, "sps_max_sub_layers_minus1");
        cAVLCReader.readBool("sps_temporal_id_nesting_flag");
        profile_tier_level(nBit, cAVLCReader);
        cAVLCReader.readUE("sps_seq_parameter_set_id");
        if (cAVLCReader.readUE("chroma_format_idc") == 3) {
            cAVLCReader.read1Bit();
            cAVLCReader.readUE("pic_width_in_luma_samples");
            cAVLCReader.readUE("pic_width_in_luma_samples");
            if (cAVLCReader.readBool("conformance_window_flag")) {
                cAVLCReader.readUE("conf_win_left_offset");
                cAVLCReader.readUE("conf_win_right_offset");
                cAVLCReader.readUE("conf_win_top_offset");
                cAVLCReader.readUE("conf_win_bottom_offset");
            }
        }
        cAVLCReader.readUE("bit_depth_luma_minus8");
        cAVLCReader.readUE("bit_depth_chroma_minus8");
        cAVLCReader.readUE("log2_max_pic_order_cnt_lsb_minus4");
        boolean bool = cAVLCReader.readBool("sps_sub_layer_ordering_info_present_flag");
        if (bool) {
            i11 = 0;
        } else {
            i11 = nBit;
        }
        int i12 = (nBit - i11) + 1;
        int[] iArr = new int[i12];
        int[] iArr2 = new int[i12];
        int[] iArr3 = new int[i12];
        for (int i13 = bool ? 0 : nBit; i13 <= nBit; i13++) {
            iArr[i13] = cAVLCReader.readUE("sps_max_dec_pic_buffering_minus1[" + i13 + "]");
            iArr2[i13] = cAVLCReader.readUE("sps_max_num_reorder_pics[" + i13 + "]");
            iArr3[i13] = cAVLCReader.readUE("sps_max_latency_increase_plus1[" + i13 + "]");
        }
        cAVLCReader.readUE("log2_min_luma_coding_block_size_minus3");
        cAVLCReader.readUE("log2_diff_max_min_luma_coding_block_size");
        cAVLCReader.readUE("log2_min_transform_block_size_minus2");
        cAVLCReader.readUE("log2_diff_max_min_transform_block_size");
        cAVLCReader.readUE("max_transform_hierarchy_depth_inter");
        cAVLCReader.readUE("max_transform_hierarchy_depth_intra");
        if (cAVLCReader.readBool("scaling_list_enabled_flag") && cAVLCReader.readBool("sps_scaling_list_data_present_flag")) {
            scaling_list_data(cAVLCReader);
        }
        cAVLCReader.readBool("amp_enabled_flag");
        cAVLCReader.readBool("sample_adaptive_offset_enabled_flag");
        if (cAVLCReader.readBool("pcm_enabled_flag")) {
            cAVLCReader.readNBit(4, "pcm_sample_bit_depth_luma_minus1");
            cAVLCReader.readNBit(4, "pcm_sample_bit_depth_chroma_minus1");
            cAVLCReader.readUE("log2_min_pcm_luma_coding_block_size_minus3");
        }
    }
}
