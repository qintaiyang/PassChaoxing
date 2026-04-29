package androidx.recyclerview.selection;

import android.view.MotionEvent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public abstract class ItemDetailsLookup<K> {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static abstract class ItemDetails<K> {
        public abstract int getPosition();

        @Nullable
        public abstract K getSelectionKey();

        public boolean inDragRegion(@NonNull MotionEvent motionEvent) {
            return false;
        }

        public boolean inSelectionHotspot(@NonNull MotionEvent motionEvent) {
            return false;
        }

        public boolean equals(@Nullable Object obj) {
            return (obj instanceof ItemDetails) && isEqualTo((ItemDetails) obj);
        }

        private boolean isEqualTo(@NonNull ItemDetails<?> itemDetails) {
            boolean zEquals;
            K selectionKey = getSelectionKey();
            if (selectionKey == null) {
                if (itemDetails.getSelectionKey() == null) {
                    zEquals = true;
                } else {
                    zEquals = false;
                }
            } else {
                zEquals = selectionKey.equals(itemDetails.getSelectionKey());
            }
            if (!zEquals || getPosition() != itemDetails.getPosition()) {
                return false;
            }
            return true;
        }

        public boolean hasSelectionKey() {
            if (getSelectionKey() != null) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            return getPosition() >>> 8;
        }
    }

    @Nullable
    public abstract ItemDetails<K> getItemDetails(@NonNull MotionEvent motionEvent);

    private static boolean hasSelectionKey(@Nullable ItemDetails<?> itemDetails) {
        return (itemDetails == null || itemDetails.getSelectionKey() == null) ? false : true;
    }

    public final int getItemPosition(@NonNull MotionEvent motionEvent) {
        ItemDetails<K> itemDetails = getItemDetails(motionEvent);
        if (itemDetails != null) {
            return itemDetails.getPosition();
        }
        return -1;
    }

    public final boolean inItemDragRegion(@NonNull MotionEvent motionEvent) {
        if (overItem(motionEvent) && getItemDetails(motionEvent).inDragRegion(motionEvent)) {
            return true;
        }
        return false;
    }

    public final boolean inItemSelectRegion(@NonNull MotionEvent motionEvent) {
        if (overItem(motionEvent) && getItemDetails(motionEvent).inSelectionHotspot(motionEvent)) {
            return true;
        }
        return false;
    }

    public final boolean overItem(@NonNull MotionEvent motionEvent) {
        if (getItemPosition(motionEvent) != -1) {
            return true;
        }
        return false;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public boolean overItemWithSelectionKey(@NonNull MotionEvent motionEvent) {
        if (overItem(motionEvent) && hasSelectionKey(getItemDetails(motionEvent))) {
            return true;
        }
        return false;
    }
}
