package androidx.recyclerview.selection;

import android.os.Bundle;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.core.util.Preconditions;
import androidx.recyclerview.selection.Range;
import androidx.recyclerview.selection.SelectionTracker;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class DefaultSelectionTracker<K> extends SelectionTracker<K> implements Resettable {
    private static final String EXTRA_SELECTION_PREFIX = "androidx.recyclerview.selection";
    private static final String TAG = "DefaultSelectionTracker";
    private final AdapterObserver mAdapterObserver;
    private final ItemKeyProvider<K> mKeyProvider;

    @Nullable
    private Range mRange;
    private final DefaultSelectionTracker<K>.RangeCallbacks mRangeCallbacks;
    private final String mSelectionId;
    private final SelectionTracker.SelectionPredicate<K> mSelectionPredicate;
    private final boolean mSingleSelect;
    private final StorageStrategy<K> mStorage;
    private final Selection<K> mSelection = new Selection<>();
    private final List<SelectionTracker.SelectionObserver<K>> mObservers = new ArrayList(1);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class AdapterObserver extends RecyclerView.AdapterDataObserver {
        private final DefaultSelectionTracker<?> mSelectionTracker;

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onChanged() {
            this.mSelectionTracker.onDataSetChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeChanged(int i11, int i12, @Nullable Object obj) {
            if (SelectionTracker.SELECTION_CHANGED_MARKER.equals(obj)) {
                return;
            }
            this.mSelectionTracker.onDataSetChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeInserted(int i11, int i12) {
            this.mSelectionTracker.endRange();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeMoved(int i11, int i12, int i13) {
            this.mSelectionTracker.endRange();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeRemoved(int i11, int i12) {
            this.mSelectionTracker.endRange();
            this.mSelectionTracker.onDataSetChanged();
        }

        public AdapterObserver(@NonNull DefaultSelectionTracker<?> defaultSelectionTracker) {
            boolean z11;
            if (defaultSelectionTracker != null) {
                z11 = true;
            } else {
                z11 = false;
            }
            Preconditions.checkArgument(z11);
            this.mSelectionTracker = defaultSelectionTracker;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public final class RangeCallbacks extends Range.Callbacks {
        public RangeCallbacks() {
        }

        @Override // androidx.recyclerview.selection.Range.Callbacks
        public void updateForRange(int i11, int i12, boolean z11, int i13) {
            if (i13 == 0) {
                DefaultSelectionTracker.this.updateForRegularRange(i11, i12, z11);
            } else {
                if (i13 == 1) {
                    DefaultSelectionTracker.this.updateForProvisionalRange(i11, i12, z11);
                    return;
                }
                throw new IllegalArgumentException("Invalid range type: " + i13);
            }
        }
    }

    private Selection<K> clearSelectionQuietly() {
        this.mRange = null;
        MutableSelection<K> mutableSelection = new MutableSelection<>();
        if (hasSelection()) {
            copySelection(mutableSelection);
            this.mSelection.clear();
        }
        return mutableSelection;
    }

    private void notifyItemStateChanged(@NonNull K k11, boolean z11) {
        Preconditions.checkArgument(k11 != null);
        for (int size = this.mObservers.size() - 1; size >= 0; size--) {
            this.mObservers.get(size).onItemStateChanged(k11, z11);
        }
    }

    private void notifySelectionCleared() {
        Iterator<SelectionTracker.SelectionObserver<K>> it = this.mObservers.iterator();
        while (it.hasNext()) {
            it.next().onSelectionCleared();
        }
    }

    @Override // androidx.recyclerview.selection.SelectionTracker
    public void anchorRange(int i11) {
        Preconditions.checkArgument(i11 != -1);
        Preconditions.checkArgument(this.mSelection.contains(this.mKeyProvider.getKey(i11)));
        this.mRange = new Range(i11, this.mRangeCallbacks);
    }

    @Override // androidx.recyclerview.selection.SelectionTracker
    public boolean deselect(@NonNull K k11) {
        Preconditions.checkArgument(k11 != null);
        if (!this.mSelection.contains(k11) || !canSetState(k11, false)) {
            return false;
        }
        this.mSelection.remove(k11);
        notifyItemStateChanged(k11, false);
        notifySelectionChanged();
        if (this.mSelection.isEmpty() && isRangeActive()) {
            endRange();
        }
        return true;
    }

    @Override // androidx.recyclerview.selection.SelectionTracker
    public void endRange() {
        this.mRange = null;
        clearProvisionalSelection();
    }

    @Override // androidx.recyclerview.selection.SelectionTracker
    public void extendRange(int i11) {
        extendRange(i11, 0);
    }

    @Override // androidx.recyclerview.selection.SelectionTracker
    public void restoreSelection(@NonNull Selection<K> selection) {
        Preconditions.checkArgument(selection != null);
        setItemsSelectedQuietly(selection.mSelection, true);
        notifySelectionRestored();
    }

    @Override // androidx.recyclerview.selection.SelectionTracker
    public boolean select(@NonNull K k11) {
        Preconditions.checkArgument(k11 != null);
        if (this.mSelection.contains(k11) || !canSetState(k11, true)) {
            return false;
        }
        if (this.mSingleSelect && hasSelection()) {
            notifySelectionCleared(clearSelectionQuietly());
        }
        this.mSelection.add(k11);
        notifyItemStateChanged(k11, true);
        notifySelectionChanged();
        return true;
    }

    public void updateForProvisionalRange(int i11, int i12, boolean z11) {
        Preconditions.checkArgument(i12 >= i11);
        while (i11 <= i12) {
            K key = this.mKeyProvider.getKey(i11);
            if (key != null) {
                if (!z11) {
                    this.mSelection.mProvisionalSelection.remove(key);
                } else if (canSetState(key, true) && !this.mSelection.mSelection.contains(key)) {
                    this.mSelection.mProvisionalSelection.add(key);
                }
                notifyItemStateChanged(key, z11);
            }
            i11++;
        }
        notifySelectionChanged();
    }

    private boolean canSetState(@NonNull K k11, boolean z11) {
        return this.mSelectionPredicate.canSetStateForKey(k11, z11);
    }

    private void extendRange(int i11, int i12) {
        if (!isRangeActive()) {
            Log.e(TAG, "Ignoring attempt to extend unestablished range. Ignoring.");
            return;
        }
        if (i11 != -1) {
            this.mRange.extendRange(i11, i12);
            notifySelectionChanged();
        } else {
            Log.w(TAG, "Ignoring attempt to extend range to invalid position: " + i11);
        }
    }

    private void notifySelectionChanged() {
        for (int size = this.mObservers.size() - 1; size >= 0; size--) {
            this.mObservers.get(size).onSelectionChanged();
        }
    }

    private void notifySelectionRefresh() {
        for (int size = this.mObservers.size() - 1; size >= 0; size--) {
            this.mObservers.get(size).onSelectionRefresh();
        }
    }

    private void notifySelectionRestored() {
        for (int size = this.mObservers.size() - 1; size >= 0; size--) {
            this.mObservers.get(size).onSelectionRestored();
        }
    }

    @Override // androidx.recyclerview.selection.SelectionTracker
    public void addObserver(@NonNull SelectionTracker.SelectionObserver<K> selectionObserver) {
        Preconditions.checkArgument(selectionObserver != null);
        this.mObservers.add(selectionObserver);
    }

    @Override // androidx.recyclerview.selection.SelectionTracker
    public void clearProvisionalSelection() {
        Iterator<K> it = this.mSelection.mProvisionalSelection.iterator();
        while (it.hasNext()) {
            notifyItemStateChanged(it.next(), false);
        }
        this.mSelection.clearProvisionalSelection();
    }

    @Override // androidx.recyclerview.selection.SelectionTracker
    public void copySelection(@NonNull MutableSelection<K> mutableSelection) {
        mutableSelection.copyFrom(this.mSelection);
    }

    @Override // androidx.recyclerview.selection.SelectionTracker
    public void extendProvisionalRange(int i11) {
        if (this.mSingleSelect) {
            return;
        }
        extendRange(i11, 1);
    }

    @Override // androidx.recyclerview.selection.SelectionTracker
    @NonNull
    public RecyclerView.AdapterDataObserver getAdapterDataObserver() {
        return this.mAdapterObserver;
    }

    @VisibleForTesting
    public String getInstanceStateKey() {
        return "androidx.recyclerview.selection:" + this.mSelectionId;
    }

    @Override // androidx.recyclerview.selection.SelectionTracker
    @NonNull
    public Selection<K> getSelection() {
        return this.mSelection;
    }

    @Override // androidx.recyclerview.selection.SelectionTracker
    public boolean hasSelection() {
        return !this.mSelection.isEmpty();
    }

    @Override // androidx.recyclerview.selection.SelectionTracker
    public boolean isRangeActive() {
        return this.mRange != null;
    }

    @Override // androidx.recyclerview.selection.SelectionTracker
    public boolean isSelected(@Nullable K k11) {
        return this.mSelection.contains(k11);
    }

    @Override // androidx.recyclerview.selection.SelectionTracker
    public void mergeProvisionalSelection() {
        this.mSelection.mergeProvisionalSelection();
        notifySelectionChanged();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onDataSetChanged() {
        if (this.mSelection.isEmpty()) {
            Log.d(TAG, "Ignoring onDataSetChange. No active selection.");
            return;
        }
        this.mSelection.clearProvisionalSelection();
        notifySelectionRefresh();
        Iterator<K> it = this.mSelection.iterator();
        ArrayList arrayList = null;
        while (it.hasNext()) {
            K next = it.next();
            if (this.mKeyProvider.getPosition(next) == -1 || !canSetState(next, true)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(next);
            } else {
                for (int size = this.mObservers.size() - 1; size >= 0; size--) {
                    this.mObservers.get(size).onItemStateChanged(next, true);
                }
            }
        }
        if (arrayList != null) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                deselect(it2.next());
            }
        }
        notifySelectionChanged();
    }

    @Override // androidx.recyclerview.selection.SelectionTracker
    public final void onRestoreInstanceState(@Nullable Bundle bundle) {
        Bundle bundle2;
        Selection<K> selectionAsSelection;
        if (bundle == null || (bundle2 = bundle.getBundle(getInstanceStateKey())) == null || (selectionAsSelection = this.mStorage.asSelection(bundle2)) == null || selectionAsSelection.isEmpty()) {
            return;
        }
        restoreSelection(selectionAsSelection);
    }

    @Override // androidx.recyclerview.selection.SelectionTracker
    public final void onSaveInstanceState(@NonNull Bundle bundle) {
        if (this.mSelection.isEmpty()) {
            return;
        }
        bundle.putBundle(getInstanceStateKey(), this.mStorage.asBundle(this.mSelection));
    }

    @Override // androidx.recyclerview.selection.SelectionTracker
    public void setProvisionalSelection(@NonNull Set<K> set) {
        if (this.mSingleSelect) {
            return;
        }
        for (Map.Entry<K, Boolean> entry : this.mSelection.setProvisionalSelection(set).entrySet()) {
            notifyItemStateChanged(entry.getKey(), entry.getValue().booleanValue());
        }
        notifySelectionChanged();
    }

    @Override // androidx.recyclerview.selection.SelectionTracker
    public void startRange(int i11) {
        if (this.mSelection.contains(this.mKeyProvider.getKey(i11)) || select(this.mKeyProvider.getKey(i11))) {
            anchorRange(i11);
        }
    }

    public void updateForRegularRange(int i11, int i12, boolean z11) {
        Preconditions.checkArgument(i12 >= i11);
        while (i11 <= i12) {
            K key = this.mKeyProvider.getKey(i11);
            if (key != null) {
                if (z11) {
                    select(key);
                } else {
                    deselect(key);
                }
            }
            i11++;
        }
    }

    public DefaultSelectionTracker(@NonNull String str, @NonNull ItemKeyProvider<K> itemKeyProvider, @NonNull SelectionTracker.SelectionPredicate<K> selectionPredicate, @NonNull StorageStrategy<K> storageStrategy) {
        boolean z11;
        boolean z12;
        boolean z13;
        if (str != null) {
            z11 = true;
        } else {
            z11 = false;
        }
        Preconditions.checkArgument(z11);
        Preconditions.checkArgument(!str.trim().isEmpty());
        if (itemKeyProvider != null) {
            z12 = true;
        } else {
            z12 = false;
        }
        Preconditions.checkArgument(z12);
        if (selectionPredicate != null) {
            z13 = true;
        } else {
            z13 = false;
        }
        Preconditions.checkArgument(z13);
        Preconditions.checkArgument(storageStrategy != null);
        this.mSelectionId = str;
        this.mKeyProvider = itemKeyProvider;
        this.mSelectionPredicate = selectionPredicate;
        this.mStorage = storageStrategy;
        this.mRangeCallbacks = new RangeCallbacks();
        this.mSingleSelect = !selectionPredicate.canSelectMultiple();
        this.mAdapterObserver = new AdapterObserver(this);
    }

    private void clearPrimarySelection() {
        if (!hasSelection()) {
            return;
        }
        notifySelectionCleared(clearSelectionQuietly());
        notifySelectionChanged();
    }

    private void notifySelectionCleared(@NonNull Selection<K> selection) {
        Iterator<K> it = selection.mSelection.iterator();
        while (it.hasNext()) {
            notifyItemStateChanged(it.next(), false);
        }
        Iterator<K> it2 = selection.mProvisionalSelection.iterator();
        while (it2.hasNext()) {
            notifyItemStateChanged(it2.next(), false);
        }
    }

    private boolean setItemsSelectedQuietly(@NonNull Iterable<K> iterable, boolean z11) {
        boolean z12 = false;
        for (K k11 : iterable) {
            boolean z13 = true;
            if (!z11 ? !canSetState(k11, false) || !this.mSelection.remove(k11) : !canSetState(k11, true) || !this.mSelection.add(k11)) {
                z13 = false;
            }
            if (z13) {
                notifyItemStateChanged(k11, z11);
            }
            z12 |= z13;
        }
        return z12;
    }

    @Override // androidx.recyclerview.selection.SelectionTracker
    public boolean clearSelection() {
        if (!hasSelection()) {
            return false;
        }
        clearProvisionalSelection();
        clearPrimarySelection();
        notifySelectionCleared();
        return true;
    }

    @Override // androidx.recyclerview.selection.Resettable
    public boolean isResetRequired() {
        if (!hasSelection() && !isRangeActive()) {
            return false;
        }
        return true;
    }

    @Override // androidx.recyclerview.selection.Resettable
    public void reset() {
        clearSelection();
        this.mRange = null;
    }

    @Override // androidx.recyclerview.selection.SelectionTracker
    public boolean setItemsSelected(@NonNull Iterable<K> iterable, boolean z11) {
        boolean itemsSelectedQuietly = setItemsSelectedQuietly(iterable, z11);
        notifySelectionChanged();
        return itemsSelectedQuietly;
    }
}
