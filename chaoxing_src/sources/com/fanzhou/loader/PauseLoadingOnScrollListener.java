package com.fanzhou.loader;

import android.widget.AbsListView;
import com.nostra13.universalimageloader.core.listener.PauseOnScrollListener;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class PauseLoadingOnScrollListener extends PauseOnScrollListener {
    public PauseLoadingOnScrollListener(SSImageLoader imageLoader, boolean pauseOnScroll, boolean pauseOnFling) {
        super(imageLoader.getImageLoader(), pauseOnScroll, pauseOnFling);
    }

    public PauseLoadingOnScrollListener(SSImageLoader imageLoader, boolean pauseOnScroll, boolean pauseOnFling, AbsListView.OnScrollListener customListener) {
        super(imageLoader.getImageLoader(), pauseOnScroll, pauseOnFling, customListener);
    }
}
