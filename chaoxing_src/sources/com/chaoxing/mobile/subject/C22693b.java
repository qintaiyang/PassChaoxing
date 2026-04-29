package com.chaoxing.mobile.subject;

import android.content.Context;
import android.content.Intent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.chaoxing.mobile.subject.audioplayer.AudioList;
import com.chaoxing.mobile.subject.audioplayer.ControlConfig;
import com.chaoxing.mobile.subject.audioplayer.PlayStatus;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerFragment;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.subject.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22693b {
    /* renamed from: a */
    public static PlayStatus m90946a(@NonNull AudioList audioList, @Nullable String str, boolean z11, int i11) {
        PlayStatus playStatus = new PlayStatus();
        playStatus.setSourceType(audioList.getSourceType());
        playStatus.setMediaId(str);
        ControlConfig controlConfig = new ControlConfig();
        controlConfig.setPlayState(z11 ? 1 : 0);
        playStatus.setControlConfig(controlConfig);
        return playStatus;
    }

    /* renamed from: b */
    public static void m90947b(@NonNull Context context, @NonNull AudioList audioList, @Nullable String mediaId, int state, int loopMode) {
        PlayStatus playStatus = new PlayStatus();
        playStatus.setSourceType(audioList.getSourceType());
        playStatus.setMediaId(mediaId);
        ControlConfig controlConfig = new ControlConfig();
        if (state == 1) {
            controlConfig.setPlayState(1);
        } else if (state == 0) {
            controlConfig.setPlayState(2);
        } else {
            controlConfig.setPlayState(0);
        }
        controlConfig.setLoopMode(loopMode);
        playStatus.setControlConfig(controlConfig);
        Intent intent = new Intent(WebAppViewerFragment.f86027Z0);
        intent.putExtra("status", playStatus);
        LocalBroadcastManager.getInstance(context).sendBroadcast(intent);
    }
}
