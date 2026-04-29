package com.chaoxing.mobile.chat.util;

import android.media.AudioAttributes;
import android.os.Build;
import android.os.VibrationEffect;
import android.os.Vibrator;
import com.chaoxing.core.C6759c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.util.k0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C10024k0 {

    /* renamed from: a */
    public static Vibrator f33521a = (Vibrator) C6759c.m24570a().getSystemService("vibrator");

    /* renamed from: a */
    public static void m38262a() {
        m38266e(new long[]{0, 300, 300, 200}, 1);
    }

    /* renamed from: d */
    public static void m38265d(long time) {
        m38266e(new long[]{0, time}, -1);
    }

    /* renamed from: f */
    public static void m38267f() {
        m38266e(new long[]{0, 300, 300, 200}, -1);
    }

    /* renamed from: b */
    public static void m38263b() {
        if (f33521a.hasVibrator()) {
            f33521a.cancel();
        }
    }

    /* renamed from: c */
    public static void m38264c() {
        m38265d(500L);
    }

    /* renamed from: e */
    public static void m38266e(long[] pattern, int repeat) {
        if (f33521a.hasVibrator()) {
            if (Build.VERSION.SDK_INT < 26) {
                f33521a.vibrate(pattern, repeat);
                return;
            }
            f33521a.vibrate(VibrationEffect.createWaveform(pattern, repeat), new AudioAttributes.Builder().setContentType(4).setUsage(4).build());
        }
    }
}
