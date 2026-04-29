package com.chaoxing.mobile.office.utils;

import android.content.Context;
import android.media.MediaPlayer;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Vibrator;
import com.chaoxing.android.log.C6335d;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.office.utils.x1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C20146x1 {

    /* renamed from: a */
    public static final String f73972a = "x1";

    /* renamed from: b */
    public static MediaPlayer f73973b;

    /* renamed from: a */
    public static void m79511a(Context context) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        try {
            Uri defaultUri = RingtoneManager.getDefaultUri(1);
            MediaPlayer mediaPlayer = new MediaPlayer();
            f73973b = mediaPlayer;
            mediaPlayer.setDataSource(context, defaultUri);
            f73973b.setAudioStreamType(2);
            f73973b.setLooping(true);
            f73973b.prepare();
            f73973b.start();
        } catch (Exception e11) {
            C6335d.m22919d().mo22908e(f73972a, (String) null, e11);
        }
    }

    /* renamed from: f */
    public static void m79516f(Context context) {
        m79514d(context, new long[]{1000, 1000, 1000, 1000}, -1);
    }

    /* renamed from: b */
    public static void m79512b() throws IllegalStateException {
        MediaPlayer mediaPlayer = f73973b;
        if (mediaPlayer != null) {
            if (mediaPlayer.isPlaying()) {
                f73973b.stop();
                f73973b.release();
            }
            f73973b = null;
        }
    }

    /* renamed from: c */
    public static void m79513c(Context context, long milliseconds) {
        Vibrator vibrator = (Vibrator) context.getSystemService("vibrator");
        if (vibrator == null || !vibrator.hasVibrator()) {
            return;
        }
        vibrator.vibrate(milliseconds);
    }

    /* renamed from: d */
    public static void m79514d(Context context, long[] pattern, int repeat) {
        Vibrator vibrator = (Vibrator) context.getSystemService("vibrator");
        if (vibrator == null || !vibrator.hasVibrator()) {
            return;
        }
        vibrator.vibrate(pattern, repeat);
    }

    /* renamed from: e */
    public static void m79515e(Context context) {
        Vibrator vibrator = (Vibrator) context.getSystemService("vibrator");
        if (vibrator == null || !vibrator.hasVibrator()) {
            return;
        }
        vibrator.cancel();
    }
}
