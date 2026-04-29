package androidx.recyclerview.selection;

import android.graphics.Point;
import android.graphics.Rect;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.core.util.Preconditions;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
final class ViewAutoScroller extends AutoScroller {
    private static final float DEFAULT_SCROLL_THRESHOLD_RATIO = 0.125f;
    private static final int MAX_SCROLL_STEP = 70;
    private static final String TAG = "ViewAutoScroller";
    private final ScrollHost mHost;

    @Nullable
    private Point mLastLocation;

    @Nullable
    private Point mOrigin;
    private boolean mPassedInitialMotionThreshold;
    private final Runnable mRunner;
    private final float mScrollThresholdRatio;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class RuntimeHost extends ScrollHost {
        private final RecyclerView mView;

        @Override // androidx.recyclerview.selection.ViewAutoScroller.ScrollHost
        public int getViewHeight() {
            Rect rect = new Rect();
            this.mView.getGlobalVisibleRect(rect);
            return rect.height();
        }

        @Override // androidx.recyclerview.selection.ViewAutoScroller.ScrollHost
        public void removeCallback(@NonNull Runnable runnable) {
            this.mView.removeCallbacks(runnable);
        }

        @Override // androidx.recyclerview.selection.ViewAutoScroller.ScrollHost
        public void runAtNextFrame(@NonNull Runnable runnable) {
            ViewCompat.postOnAnimation(this.mView, runnable);
        }

        @Override // androidx.recyclerview.selection.ViewAutoScroller.ScrollHost
        public void scrollBy(int i11) {
            this.mView.scrollBy(0, i11);
        }

        public RuntimeHost(@NonNull RecyclerView recyclerView) {
            this.mView = recyclerView;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static abstract class ScrollHost {
        public abstract int getViewHeight();

        public abstract void removeCallback(@NonNull Runnable runnable);

        public abstract void runAtNextFrame(@NonNull Runnable runnable);

        public abstract void scrollBy(int i11);
    }

    public ViewAutoScroller(@NonNull ScrollHost scrollHost) {
        this(scrollHost, DEFAULT_SCROLL_THRESHOLD_RATIO);
    }

    private float smoothOutOfBoundsRatio(float f11) {
        return (float) Math.pow(f11, 10.0d);
    }

    @VisibleForTesting
    public ViewAutoScroller(@NonNull ScrollHost scrollHost, float f11) {
        Preconditions.checkArgument(scrollHost != null);
        this.mHost = scrollHost;
        this.mScrollThresholdRatio = f11;
        this.mRunner = new Runnable() { // from class: androidx.recyclerview.selection.ViewAutoScroller.1
            @Override // java.lang.Runnable
            public void run() {
                ViewAutoScroller.this.runScroll();
            }
        };
    }

    private boolean aboveMotionThreshold(@NonNull Point point) {
        float viewHeight = this.mHost.getViewHeight();
        float f11 = this.mScrollThresholdRatio;
        return Math.abs(this.mOrigin.y - point.y) >= ((int) ((viewHeight * f11) * (f11 * 2.0f)));
    }

    public static ScrollHost createScrollHost(RecyclerView recyclerView) {
        return new RuntimeHost(recyclerView);
    }

    @VisibleForTesting
    public int computeScrollDistance(int i11) {
        int viewHeight = (int) (this.mHost.getViewHeight() * this.mScrollThresholdRatio);
        int iSignum = (int) Math.signum(i11);
        int iSmoothOutOfBoundsRatio = (int) (iSignum * 70 * smoothOutOfBoundsRatio(Math.min(1.0f, Math.abs(i11) / viewHeight)));
        return iSmoothOutOfBoundsRatio != 0 ? iSmoothOutOfBoundsRatio : iSignum;
    }

    @Override // androidx.recyclerview.selection.AutoScroller
    public void reset() {
        this.mHost.removeCallback(this.mRunner);
        this.mOrigin = null;
        this.mLastLocation = null;
        this.mPassedInitialMotionThreshold = false;
    }

    public void runScroll() {
        int viewHeight = (int) (this.mHost.getViewHeight() * this.mScrollThresholdRatio);
        int i11 = this.mLastLocation.y;
        int viewHeight2 = i11 <= viewHeight ? i11 - viewHeight : i11 >= this.mHost.getViewHeight() - viewHeight ? (this.mLastLocation.y - this.mHost.getViewHeight()) + viewHeight : 0;
        if (viewHeight2 == 0) {
            return;
        }
        if (this.mPassedInitialMotionThreshold || aboveMotionThreshold(this.mLastLocation)) {
            this.mPassedInitialMotionThreshold = true;
            if (viewHeight2 <= viewHeight) {
                viewHeight = viewHeight2;
            }
            this.mHost.scrollBy(computeScrollDistance(viewHeight));
            this.mHost.removeCallback(this.mRunner);
            this.mHost.runAtNextFrame(this.mRunner);
        }
    }

    @Override // androidx.recyclerview.selection.AutoScroller
    public void scroll(@NonNull Point point) {
        this.mLastLocation = point;
        if (this.mOrigin == null) {
            this.mOrigin = point;
        }
        this.mHost.runAtNextFrame(this.mRunner);
    }
}
