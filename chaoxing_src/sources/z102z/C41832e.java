package z102z;

import android.content.Context;
import android.media.AudioManager;
import android.os.Build;
import android.view.View;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: z102z.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C41832e {

    /* renamed from: a */
    public static int f151837a = 9;

    /* renamed from: b */
    public static int f151838b = 14;

    /* renamed from: a */
    public static void m169174a(View view) {
        if (Build.VERSION.SDK_INT >= f151838b) {
            C41830c.m169167a(view);
        }
    }

    /* renamed from: b */
    public static boolean m169175b(Context context, Boolean bool, AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener) {
        if (bool.booleanValue() && Build.VERSION.SDK_INT >= f151837a) {
            C41830c.m169168b(context, onAudioFocusChangeListener);
            return false;
        }
        return false;
    }

    /* renamed from: c */
    public static boolean m169176c(Context context, Boolean bool, AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener) {
        if (bool.booleanValue() && Build.VERSION.SDK_INT >= f151837a) {
            return C41830c.m169169c(context, onAudioFocusChangeListener);
        }
        return false;
    }
}
