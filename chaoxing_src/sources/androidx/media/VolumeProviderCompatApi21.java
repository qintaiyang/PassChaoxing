package androidx.media;

import android.media.VolumeProvider;
import androidx.annotation.RequiresApi;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@RequiresApi(21)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class VolumeProviderCompatApi21 {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface Delegate {
        void onAdjustVolume(int i11);

        void onSetVolumeTo(int i11);
    }

    public static Object createVolumeProvider(int i11, int i12, int i13, final Delegate delegate) {
        return new VolumeProvider(i11, i12, i13) { // from class: androidx.media.VolumeProviderCompatApi21.1
            @Override // android.media.VolumeProvider
            public void onAdjustVolume(int i14) {
                delegate.onAdjustVolume(i14);
            }

            @Override // android.media.VolumeProvider
            public void onSetVolumeTo(int i14) {
                delegate.onSetVolumeTo(i14);
            }
        };
    }

    public static void setCurrentVolume(Object obj, int i11) {
        ((VolumeProvider) obj).setCurrentVolume(i11);
    }

    private VolumeProviderCompatApi21() {
    }
}
