package z102z;

import android.content.Context;
import android.media.AudioManager;
import android.view.View;
import com.iflytek.cloud.msc.util.log.DebugLog;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: z102z.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C41830c {
    /* renamed from: a */
    public static void m169167a(View view) {
        view.setLayerType(1, null);
    }

    /* renamed from: b */
    public static boolean m169168b(Context context, AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener) {
        try {
            DebugLog.LogD("start request music_stream focus");
            ((AudioManager) context.getSystemService("audio")).requestAudioFocus(onAudioFocusChangeListener, 3, 2);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: c */
    public static boolean m169169c(Context context, AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener) {
        try {
            DebugLog.LogD("start abandon audio focus");
            ((AudioManager) context.getSystemService("audio")).abandonAudioFocus(onAudioFocusChangeListener);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }
}
