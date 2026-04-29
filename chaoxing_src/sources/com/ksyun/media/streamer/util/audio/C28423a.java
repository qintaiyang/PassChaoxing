package com.ksyun.media.streamer.util.audio;

import android.content.Context;
import android.media.AudioManager;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.ksyun.media.streamer.util.audio.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28423a {
    /* renamed from: a */
    public static int m114521a(Context context) {
        return Integer.parseInt(((AudioManager) context.getSystemService("audio")).getProperty("android.media.property.OUTPUT_SAMPLE_RATE"));
    }

    /* renamed from: a */
    public static int m114522a(Context context, int i11) {
        AudioManager audioManager = (AudioManager) context.getSystemService("audio");
        if (i11 == Integer.parseInt(audioManager.getProperty("android.media.property.OUTPUT_SAMPLE_RATE"))) {
            return Integer.parseInt(audioManager.getProperty("android.media.property.OUTPUT_FRAMES_PER_BUFFER"));
        }
        return 1024;
    }
}
