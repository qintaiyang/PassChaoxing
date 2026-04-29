package p1135yv;

import android.widget.AbsListView;
import com.fanzhou.image.loader.C25836a;
import com.nostra13.universalimageloader.core.listener.PauseOnScrollListener;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: yv.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C41781h extends PauseOnScrollListener {
    public C41781h(C25836a imageLoader, boolean pauseOnScroll, boolean pauseOnFling) {
        super(imageLoader.m105603g(), pauseOnScroll, pauseOnFling);
    }

    public C41781h(C25836a imageLoader, boolean pauseOnScroll, boolean pauseOnFling, AbsListView.OnScrollListener customListener) {
        super(imageLoader.m105603g(), pauseOnScroll, pauseOnFling, customListener);
    }
}
