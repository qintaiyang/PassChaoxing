package com.chaoxing.mobile.fragment;

import androidx.fragment.app.FragmentManager;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public interface LoadSateCallback {
    void loadFailed(String loadFailedText, int loadFailedImageResource);

    void loadSuccess(FragmentManager fm2);

    void loading(String loadingText, int loadingImageResource);

    void setLoadingText(String loadingText);
}
