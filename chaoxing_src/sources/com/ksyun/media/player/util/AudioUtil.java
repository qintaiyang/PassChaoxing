package com.ksyun.media.player.util;

import com.ksyun.media.player.KSYMediaPlayer;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
class AudioUtil {
    private static final String TAG = "AudioUtil";

    public static void onAudioPCMReady(Object obj, ByteBuffer byteBuffer, long j11, int i11, int i12, int i13) {
        KSYMediaPlayer kSYMediaPlayer = (KSYMediaPlayer) ((WeakReference) obj).get();
        if (kSYMediaPlayer != null) {
            kSYMediaPlayer._onAudioPCMReady(byteBuffer, j11, i11, i12, i13);
        }
    }
}
