package androidx.camera.core;

import androidx.annotation.RequiresApi;
import p950sw.InterfaceC40103c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@RequiresApi(21)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
final class ImageReaderFormatRecommender {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC40103c
    public static abstract class FormatCombo {
        public abstract int imageAnalysisFormat();

        public abstract int imageCaptureFormat();

        public static FormatCombo create(int i11, int i12) {
            return new AutoValue_ImageReaderFormatRecommender_FormatCombo(i11, i12);
        }
    }

    public static FormatCombo chooseCombo() {
        return FormatCombo.create(256, 35);
    }

    private ImageReaderFormatRecommender() {
    }
}
