package androidx.recyclerview.selection;

import android.util.SparseArray;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.LongSparseArray;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class StableIdKeyProvider extends ItemKeyProvider<Long> {
    private static final String TAG = "StableIdKeyProvider";
    private final LongSparseArray<Integer> mKeyToPosition;
    private final SparseArray<Long> mPositionToKey;
    private final RecyclerView mRecyclerView;

    public StableIdKeyProvider(@NonNull RecyclerView recyclerView) {
        super(1);
        this.mPositionToKey = new SparseArray<>();
        this.mKeyToPosition = new LongSparseArray<>();
        this.mRecyclerView = recyclerView;
        recyclerView.addOnChildAttachStateChangeListener(new RecyclerView.OnChildAttachStateChangeListener() { // from class: androidx.recyclerview.selection.StableIdKeyProvider.1
            @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
            public void onChildViewAttachedToWindow(View view) {
                StableIdKeyProvider.this.onAttached(view);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
            public void onChildViewDetachedFromWindow(View view) {
                StableIdKeyProvider.this.onDetached(view);
            }
        });
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.recyclerview.selection.ItemKeyProvider
    @Nullable
    public Long getKey(int i11) {
        return this.mPositionToKey.get(i11, null);
    }

    @Override // androidx.recyclerview.selection.ItemKeyProvider
    public int getPosition(@NonNull Long l11) {
        return this.mKeyToPosition.get(l11.longValue(), -1).intValue();
    }

    public void onAttached(@NonNull View view) {
        RecyclerView.ViewHolder viewHolderFindContainingViewHolder = this.mRecyclerView.findContainingViewHolder(view);
        if (viewHolderFindContainingViewHolder == null) {
            return;
        }
        int adapterPosition = viewHolderFindContainingViewHolder.getAdapterPosition();
        long itemId = viewHolderFindContainingViewHolder.getItemId();
        if (adapterPosition == -1 || itemId == -1) {
            return;
        }
        this.mPositionToKey.put(adapterPosition, Long.valueOf(itemId));
        this.mKeyToPosition.put(itemId, Integer.valueOf(adapterPosition));
    }

    public void onDetached(@NonNull View view) {
        RecyclerView.ViewHolder viewHolderFindContainingViewHolder = this.mRecyclerView.findContainingViewHolder(view);
        if (viewHolderFindContainingViewHolder == null) {
            return;
        }
        int adapterPosition = viewHolderFindContainingViewHolder.getAdapterPosition();
        long itemId = viewHolderFindContainingViewHolder.getItemId();
        if (adapterPosition == -1 || itemId == -1) {
            return;
        }
        this.mPositionToKey.delete(adapterPosition);
        this.mKeyToPosition.remove(itemId);
    }
}
