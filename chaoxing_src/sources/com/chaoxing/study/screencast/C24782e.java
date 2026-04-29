package com.chaoxing.study.screencast;

import android.content.Context;
import android.media.MediaPlayer;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Vibrator;
import android.util.Log;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.study.screencast.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C24782e {

    /* renamed from: a */
    public static final String f94175a = "e";

    /* renamed from: b */
    public static MediaPlayer f94176b;

    /* renamed from: a */
    public static void m101316a(Context context) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        try {
            Uri defaultUri = RingtoneManager.getDefaultUri(1);
            MediaPlayer mediaPlayer = new MediaPlayer();
            f94176b = mediaPlayer;
            mediaPlayer.setDataSource(context, defaultUri);
            f94176b.setAudioStreamType(2);
            f94176b.setLooping(true);
            f94176b.prepare();
            f94176b.start();
        } catch (Exception e11) {
            Log.e(f94175a, Log.getStackTraceString(e11));
        }
    }

    /* renamed from: f */
    public static void m101321f(Context context) {
        m101319d(context, new long[]{1000, 1000, 1000, 1000}, -1);
    }

    /* renamed from: b */
    public static void m101317b() throws IllegalStateException {
        MediaPlayer mediaPlayer = f94176b;
        if (mediaPlayer != null) {
            if (mediaPlayer.isPlaying()) {
                f94176b.stop();
                f94176b.release();
            }
            f94176b = null;
        }
    }

    /* renamed from: c */
    public static void m101318c(Context context, long j11) {
        Vibrator vibrator = (Vibrator) context.getSystemService("vibrator");
        if (vibrator == null || !vibrator.hasVibrator()) {
            return;
        }
        vibrator.vibrate(j11);
    }

    /* renamed from: d */
    public static void m101319d(Context context, long[] jArr, int i11) {
        Vibrator vibrator = (Vibrator) context.getSystemService("vibrator");
        if (vibrator == null || !vibrator.hasVibrator()) {
            return;
        }
        vibrator.vibrate(jArr, i11);
    }

    /* renamed from: e */
    public static void m101320e(Context context) {
        Vibrator vibrator = (Vibrator) context.getSystemService("vibrator");
        if (vibrator == null || !vibrator.hasVibrator()) {
            return;
        }
        vibrator.cancel();
    }
}
