package androidx.recyclerview.selection;

import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.core.util.Preconditions;
import androidx.recyclerview.selection.ItemDetailsLookup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public abstract class BandPredicate {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class EmptyArea extends BandPredicate {
        private final RecyclerView mRecyclerView;

        @Override // androidx.recyclerview.selection.BandPredicate
        public boolean canInitiate(@NonNull MotionEvent motionEvent) {
            if (BandPredicate.hasSupportedLayoutManager(this.mRecyclerView) && !this.mRecyclerView.hasPendingAdapterUpdates()) {
                View viewFindChildViewUnder = this.mRecyclerView.findChildViewUnder(motionEvent.getX(), motionEvent.getY());
                if ((viewFindChildViewUnder != null ? this.mRecyclerView.getChildAdapterPosition(viewFindChildViewUnder) : -1) == -1) {
                    return true;
                }
            }
            return false;
        }

        public EmptyArea(@NonNull RecyclerView recyclerView) {
            boolean z11;
            if (recyclerView != null) {
                z11 = true;
            } else {
                z11 = false;
            }
            Preconditions.checkArgument(z11);
            this.mRecyclerView = recyclerView;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class NonDraggableArea extends BandPredicate {
        private final ItemDetailsLookup<?> mDetailsLookup;
        private final RecyclerView mRecyclerView;

        @Override // androidx.recyclerview.selection.BandPredicate
        public boolean canInitiate(@NonNull MotionEvent motionEvent) {
            if (!BandPredicate.hasSupportedLayoutManager(this.mRecyclerView) || this.mRecyclerView.hasPendingAdapterUpdates()) {
                return false;
            }
            ItemDetailsLookup.ItemDetails<?> itemDetails = this.mDetailsLookup.getItemDetails(motionEvent);
            return itemDetails == null || !itemDetails.inDragRegion(motionEvent);
        }

        public NonDraggableArea(@NonNull RecyclerView recyclerView, @NonNull ItemDetailsLookup<?> itemDetailsLookup) {
            boolean z11;
            if (recyclerView != null) {
                z11 = true;
            } else {
                z11 = false;
            }
            Preconditions.checkArgument(z11);
            Preconditions.checkArgument(itemDetailsLookup != null);
            this.mRecyclerView = recyclerView;
            this.mDetailsLookup = itemDetailsLookup;
        }
    }

    public abstract boolean canInitiate(@NonNull MotionEvent motionEvent);

    public static boolean hasSupportedLayoutManager(@NonNull RecyclerView recyclerView) {
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (!(layoutManager instanceof GridLayoutManager) && !(layoutManager instanceof LinearLayoutManager)) {
            return false;
        }
        return true;
    }
}
