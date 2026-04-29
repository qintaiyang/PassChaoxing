package io.agora.base.internal.video;

import io.agora.base.VideoFrame;
import io.agora.base.internal.CalledByNative;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
class WrappedNativeColorSpace implements VideoFrame.ColorSpace {
    private VideoFrame.ColorSpace.Matrix matrix;
    private VideoFrame.ColorSpace.Primary primary;
    private VideoFrame.ColorSpace.Range range;
    private VideoFrame.ColorSpace.Transfer transfer;

    @Override // io.agora.base.VideoFrame.ColorSpace
    public VideoFrame.ColorSpace.Matrix getMatrix() {
        return this.matrix;
    }

    @Override // io.agora.base.VideoFrame.ColorSpace
    public VideoFrame.ColorSpace.Primary getPrimary() {
        return this.primary;
    }

    @Override // io.agora.base.VideoFrame.ColorSpace
    public VideoFrame.ColorSpace.Range getRange() {
        return this.range;
    }

    @Override // io.agora.base.VideoFrame.ColorSpace
    public VideoFrame.ColorSpace.Transfer getTransfer() {
        return this.transfer;
    }

    @CalledByNative
    public WrappedNativeColorSpace(int i11, int i12, int i13, int i14) {
        this.range = VideoFrame.ColorSpace.Range.Invalid;
        this.matrix = VideoFrame.ColorSpace.Matrix.Unspecified;
        this.transfer = VideoFrame.ColorSpace.Transfer.Unspecified;
        this.primary = VideoFrame.ColorSpace.Primary.Unspecified;
        VideoFrame.ColorSpace.Range[] rangeArrValues = VideoFrame.ColorSpace.Range.values();
        int length = rangeArrValues.length;
        int i15 = 0;
        while (true) {
            if (i15 >= length) {
                break;
            }
            VideoFrame.ColorSpace.Range range = rangeArrValues[i15];
            if (range.getRange() == i11) {
                this.range = range;
                break;
            }
            i15++;
        }
        VideoFrame.ColorSpace.Matrix[] matrixArrValues = VideoFrame.ColorSpace.Matrix.values();
        int length2 = matrixArrValues.length;
        int i16 = 0;
        while (true) {
            if (i16 >= length2) {
                break;
            }
            VideoFrame.ColorSpace.Matrix matrix = matrixArrValues[i16];
            if (matrix.getMatrix() == i12) {
                this.matrix = matrix;
                break;
            }
            i16++;
        }
        VideoFrame.ColorSpace.Transfer[] transferArrValues = VideoFrame.ColorSpace.Transfer.values();
        int length3 = transferArrValues.length;
        int i17 = 0;
        while (true) {
            if (i17 >= length3) {
                break;
            }
            VideoFrame.ColorSpace.Transfer transfer = transferArrValues[i17];
            if (transfer.getTransfer() == i13) {
                this.transfer = transfer;
                break;
            }
            i17++;
        }
        for (VideoFrame.ColorSpace.Primary primary : VideoFrame.ColorSpace.Primary.values()) {
            if (primary.getPrimary() == i14) {
                this.primary = primary;
                return;
            }
        }
    }
}
