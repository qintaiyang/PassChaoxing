package p1135yv;

import android.graphics.Bitmap;
import android.view.View;
import com.fanzhou.image.loader.LoadingException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: yv.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public interface InterfaceC41779f {
    void onCancelled(String imageUri, View view);

    void onComplete(String imageUri, View view, Bitmap loadedImage);

    void onFailed(String imageUri, View view, LoadingException loadingException);

    void onStarted(String imageUri, View view);
}
