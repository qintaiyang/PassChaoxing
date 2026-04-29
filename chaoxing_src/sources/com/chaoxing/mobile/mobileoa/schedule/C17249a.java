package com.chaoxing.mobile.mobileoa.schedule;

import android.content.Context;
import android.media.MediaPlayer;
import com.chaoxing.mobile.C8207R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.mobileoa.schedule.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C17249a {

    /* renamed from: a */
    public static MediaPlayer f61632a;

    /* renamed from: a */
    public static void m66774a(Context context) throws IllegalStateException {
        MediaPlayer mediaPlayer = f61632a;
        if (mediaPlayer != null) {
            mediaPlayer.start();
            return;
        }
        MediaPlayer mediaPlayerCreate = MediaPlayer.create(context, C8207R.raw.schedule_done_audio);
        f61632a = mediaPlayerCreate;
        mediaPlayerCreate.start();
    }
}
