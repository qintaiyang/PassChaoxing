package androidx.recyclerview.selection;

import android.graphics.Point;
import android.graphics.Rect;
import android.util.Log;
import android.view.MotionEvent;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.Preconditions;
import androidx.recyclerview.selection.GridModel;
import androidx.recyclerview.selection.SelectionTracker;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Set;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class BandSelectionHelper<K> implements RecyclerView.OnItemTouchListener, Resettable {
    static final boolean DEBUG = false;
    static final String TAG = "BandSelectionHelper";
    private final BandPredicate mBandPredicate;

    @Nullable
    private Point mCurrentPosition;
    private final FocusDelegate<K> mFocusDelegate;
    private final GridModel.SelectionObserver<K> mGridObserver;
    private final BandHost<K> mHost;
    private final ItemKeyProvider<K> mKeyProvider;
    private final OperationMonitor mLock;

    @Nullable
    private GridModel<K> mModel;

    @Nullable
    private Point mOrigin;
    private final AutoScroller mScroller;
    final SelectionTracker<K> mSelectionTracker;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static abstract class BandHost<K> {
        public abstract void addOnScrollListener(@NonNull RecyclerView.OnScrollListener onScrollListener);

        public abstract GridModel<K> createGridModel();

        public abstract void hideBand();

        public abstract void showBand(@NonNull Rect rect);
    }

    public static <K> BandSelectionHelper<K> create(@NonNull RecyclerView recyclerView, @NonNull AutoScroller autoScroller, @DrawableRes int i11, @NonNull ItemKeyProvider<K> itemKeyProvider, @NonNull SelectionTracker<K> selectionTracker, @NonNull SelectionTracker.SelectionPredicate<K> selectionPredicate, @NonNull BandPredicate bandPredicate, @NonNull FocusDelegate<K> focusDelegate, @NonNull OperationMonitor operationMonitor) {
        return new BandSelectionHelper<>(new DefaultBandHost(recyclerView, i11, itemKeyProvider, selectionPredicate), autoScroller, itemKeyProvider, selectionTracker, bandPredicate, focusDelegate, operationMonitor);
    }

    private void endBandSelect() {
        int positionNearestOrigin = this.mModel.getPositionNearestOrigin();
        if (positionNearestOrigin != -1 && this.mSelectionTracker.isSelected(this.mKeyProvider.getKey(positionNearestOrigin))) {
            this.mSelectionTracker.anchorRange(positionNearestOrigin);
        }
        this.mSelectionTracker.mergeProvisionalSelection();
        this.mLock.stop();
        this.mHost.hideBand();
        GridModel<K> gridModel = this.mModel;
        if (gridModel != null) {
            gridModel.stopCapturing();
            this.mModel.onDestroy();
        }
        this.mModel = null;
        this.mOrigin = null;
        this.mScroller.reset();
    }

    private boolean isActive() {
        return this.mModel != null;
    }

    private void resizeBand() {
        this.mHost.showBand(new Rect(Math.min(this.mOrigin.x, this.mCurrentPosition.x), Math.min(this.mOrigin.y, this.mCurrentPosition.y), Math.max(this.mOrigin.x, this.mCurrentPosition.x), Math.max(this.mOrigin.y, this.mCurrentPosition.y)));
    }

    public BandSelectionHelper(@NonNull BandHost<K> bandHost, @NonNull AutoScroller autoScroller, @NonNull ItemKeyProvider<K> itemKeyProvider, @NonNull SelectionTracker<K> selectionTracker, @NonNull BandPredicate bandPredicate, @NonNull FocusDelegate<K> focusDelegate, @NonNull OperationMonitor operationMonitor) {
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        if (bandHost != null) {
            z11 = true;
        } else {
            z11 = false;
        }
        Preconditions.checkArgument(z11);
        if (autoScroller != null) {
            z12 = true;
        } else {
            z12 = false;
        }
        Preconditions.checkArgument(z12);
        if (itemKeyProvider != null) {
            z13 = true;
        } else {
            z13 = false;
        }
        Preconditions.checkArgument(z13);
        if (selectionTracker != null) {
            z14 = true;
        } else {
            z14 = false;
        }
        Preconditions.checkArgument(z14);
        if (bandPredicate != null) {
            z15 = true;
        } else {
            z15 = false;
        }
        Preconditions.checkArgument(z15);
        if (focusDelegate != null) {
            z16 = true;
        } else {
            z16 = false;
        }
        Preconditions.checkArgument(z16);
        Preconditions.checkArgument(operationMonitor != null);
        this.mHost = bandHost;
        this.mKeyProvider = itemKeyProvider;
        this.mSelectionTracker = selectionTracker;
        this.mBandPredicate = bandPredicate;
        this.mFocusDelegate = focusDelegate;
        this.mLock = operationMonitor;
        bandHost.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: androidx.recyclerview.selection.BandSelectionHelper.1
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView, int i11, int i12) {
                BandSelectionHelper.this.onScrolled(recyclerView, i11, i12);
            }
        });
        this.mScroller = autoScroller;
        this.mGridObserver = new GridModel.SelectionObserver<K>() { // from class: androidx.recyclerview.selection.BandSelectionHelper.2
            @Override // androidx.recyclerview.selection.GridModel.SelectionObserver
            public void onSelectionChanged(Set<K> set) {
                BandSelectionHelper.this.mSelectionTracker.setProvisionalSelection(set);
            }
        };
    }

    private boolean shouldStart(@NonNull MotionEvent motionEvent) {
        if (MotionEvents.isPrimaryMouseButtonPressed(motionEvent) && MotionEvents.isActionMove(motionEvent) && this.mBandPredicate.canInitiate(motionEvent) && !isActive()) {
            return true;
        }
        return false;
    }

    private boolean shouldStop(@NonNull MotionEvent motionEvent) {
        if (isActive() && MotionEvents.isActionUp(motionEvent)) {
            return true;
        }
        return false;
    }

    private void startBandSelect(@NonNull MotionEvent motionEvent) {
        if (!MotionEvents.isCtrlKeyPressed(motionEvent)) {
            this.mSelectionTracker.clearSelection();
        }
        Point origin = MotionEvents.getOrigin(motionEvent);
        GridModel<K> gridModelCreateGridModel = this.mHost.createGridModel();
        this.mModel = gridModelCreateGridModel;
        gridModelCreateGridModel.addOnSelectionChangedListener(this.mGridObserver);
        this.mLock.start();
        this.mFocusDelegate.clearFocus();
        this.mOrigin = origin;
        this.mCurrentPosition = origin;
        this.mModel.startCapturing(origin);
    }

    @Override // androidx.recyclerview.selection.Resettable
    public boolean isResetRequired() {
        return isActive();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    public boolean onInterceptTouchEvent(@NonNull RecyclerView recyclerView, @NonNull MotionEvent motionEvent) {
        if (shouldStart(motionEvent)) {
            startBandSelect(motionEvent);
        } else if (shouldStop(motionEvent)) {
            endBandSelect();
        }
        return isActive();
    }

    public void onScrolled(@NonNull RecyclerView recyclerView, int i11, int i12) {
        if (!isActive()) {
            return;
        }
        Point point = this.mOrigin;
        if (point == null) {
            Log.e(TAG, "onScrolled called while mOrigin null.");
        } else if (this.mCurrentPosition == null) {
            Log.e(TAG, "onScrolled called while mCurrentPosition null.");
        } else {
            point.y -= i12;
            resizeBand();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    public void onTouchEvent(@NonNull RecyclerView recyclerView, @NonNull MotionEvent motionEvent) {
        if (shouldStop(motionEvent)) {
            endBandSelect();
            return;
        }
        if (!isActive()) {
            return;
        }
        Point origin = MotionEvents.getOrigin(motionEvent);
        this.mCurrentPosition = origin;
        this.mModel.resizeSelection(origin);
        resizeBand();
        this.mScroller.scroll(this.mCurrentPosition);
    }

    @Override // androidx.recyclerview.selection.Resettable
    public void reset() {
        if (!isActive()) {
            return;
        }
        this.mHost.hideBand();
        GridModel<K> gridModel = this.mModel;
        if (gridModel != null) {
            gridModel.stopCapturing();
            this.mModel.onDestroy();
        }
        this.mModel = null;
        this.mOrigin = null;
        this.mScroller.reset();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    public void onRequestDisallowInterceptTouchEvent(boolean z11) {
    }
}
