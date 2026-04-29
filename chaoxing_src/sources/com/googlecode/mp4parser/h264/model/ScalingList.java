package com.googlecode.mp4parser.h264.model;

import com.googlecode.mp4parser.h264.read.CAVLCReader;
import com.googlecode.mp4parser.h264.write.CAVLCWriter;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class ScalingList {
    public int[] scalingList;
    public boolean useDefaultScalingMatrixFlag;

    public static ScalingList read(CAVLCReader cAVLCReader, int i11) throws IOException {
        ScalingList scalingList = new ScalingList();
        scalingList.scalingList = new int[i11];
        int se2 = 8;
        int i12 = 8;
        int i13 = 0;
        while (i13 < i11) {
            if (se2 != 0) {
                se2 = ((cAVLCReader.readSE("deltaScale") + i12) + 256) % 256;
                scalingList.useDefaultScalingMatrixFlag = i13 == 0 && se2 == 0;
            }
            int[] iArr = scalingList.scalingList;
            if (se2 != 0) {
                i12 = se2;
            }
            iArr[i13] = i12;
            i13++;
        }
        return scalingList;
    }

    public String toString() {
        return "ScalingList{scalingList=" + this.scalingList + ", useDefaultScalingMatrixFlag=" + this.useDefaultScalingMatrixFlag + '}';
    }

    public void write(CAVLCWriter cAVLCWriter) throws IOException {
        int i11 = 0;
        if (this.useDefaultScalingMatrixFlag) {
            cAVLCWriter.writeSE(0, "SPS: ");
            return;
        }
        int i12 = 8;
        while (true) {
            if (i11 >= this.scalingList.length) {
                return;
            }
            cAVLCWriter.writeSE((r3[i11] - i12) - 256, "SPS: ");
            i12 = this.scalingList[i11];
            i11++;
        }
    }
}
