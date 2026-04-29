package com.fanzhou.loader;

import android.graphics.Bitmap;
import android.view.View;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public interface OnLoadingListener {
    void onCancelled(String imageUri, View view);

    void onComplete(String imageUri, View view, Bitmap loadedImage);

    void onFailed(String imageUri, View view, LoadingException loadingException);

    void onStarted(String imageUri, View view);
}
