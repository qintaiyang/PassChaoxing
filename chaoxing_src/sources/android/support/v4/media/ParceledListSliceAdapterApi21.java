package android.support.v4.media;

import android.media.browse.MediaBrowser;
import androidx.annotation.RequiresApi;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@RequiresApi(21)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
class ParceledListSliceAdapterApi21 {
    private static Constructor sConstructor;

    static {
        try {
        } catch (ClassNotFoundException | NoSuchMethodException e11) {
            e = e11;
        }
        try {
            sConstructor = Class.forName("android.content.pm.ParceledListSlice").getConstructor(List.class);
        } catch (NoSuchMethodException e12) {
            e = e12;
            e.printStackTrace();
        }
    }

    public static Object newInstance(List<MediaBrowser.MediaItem> list) {
        try {
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException e11) {
            e = e11;
        }
        try {
            return sConstructor.newInstance(list);
        } catch (IllegalAccessException e12) {
            e = e12;
            e.printStackTrace();
            return null;
        } catch (InvocationTargetException e13) {
            e = e13;
            e.printStackTrace();
            return null;
        }
    }

    private ParceledListSliceAdapterApi21() {
    }
}
