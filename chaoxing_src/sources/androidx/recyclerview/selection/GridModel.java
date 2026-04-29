package androidx.recyclerview.selection;

import android.graphics.Point;
import android.graphics.Rect;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.Preconditions;
import androidx.recyclerview.selection.BandSelectionHelper;
import androidx.recyclerview.selection.SelectionTracker;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
final class GridModel<K> {
    private static final int LEFT = 0;
    private static final int LOWER = 1;
    private static final int LOWER_LEFT = 1;
    private static final int LOWER_RIGHT = 3;
    static final int NOT_SET = -1;
    private static final int RIGHT = 2;
    private static final int UPPER = 0;
    private static final int UPPER_LEFT = 0;
    private static final int UPPER_RIGHT = 2;
    private final GridHost<K> mHost;
    private boolean mIsActive;
    private final ItemKeyProvider<K> mKeyProvider;
    private Point mPointer;
    private RelativePoint mRelOrigin;
    private RelativePoint mRelPointer;
    private final RecyclerView.OnScrollListener mScrollListener;
    private final SelectionTracker.SelectionPredicate<K> mSelectionPredicate;
    private final List<SelectionObserver<K>> mOnSelectionChangedListeners = new ArrayList();
    private final SparseArray<SparseIntArray> mColumns = new SparseArray<>();
    private final List<Limits> mColumnBounds = new ArrayList();
    private final List<Limits> mRowBounds = new ArrayList();
    private final SparseBooleanArray mKnownPositions = new SparseBooleanArray();
    private final Set<K> mSelection = new LinkedHashSet();
    private int mPositionNearestOrigin = -1;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static abstract class GridHost<K> extends BandSelectionHelper.BandHost<K> {
        public abstract Point createAbsolutePoint(@NonNull Point point);

        public abstract Rect getAbsoluteRectForChildViewAt(int i11);

        public abstract int getAdapterPositionAt(int i11);

        public abstract int getColumnCount();

        public abstract int getVisibleChildCount();

        public abstract boolean hasView(int i11);

        public abstract void removeOnScrollListener(@NonNull RecyclerView.OnScrollListener onScrollListener);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Limits implements Comparable<Limits> {
        public int lowerLimit;
        public int upperLimit;

        @Override // java.lang.Comparable
        public int compareTo(Limits limits) {
            return this.lowerLimit - limits.lowerLimit;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof Limits)) {
                return false;
            }
            Limits limits = (Limits) obj;
            return limits.lowerLimit == this.lowerLimit && limits.upperLimit == this.upperLimit;
        }

        public int hashCode() {
            return this.lowerLimit ^ this.upperLimit;
        }

        public String toString() {
            return "(" + this.lowerLimit + ", " + this.upperLimit + ")";
        }

        public Limits(int i11, int i12) {
            this.lowerLimit = i11;
            this.upperLimit = i12;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class RelativeCoordinate implements Comparable<RelativeCoordinate> {
        static final int AFTER_LAST_ITEM = 0;
        static final int BEFORE_FIRST_ITEM = 1;
        static final int BETWEEN_TWO_ITEMS = 2;
        static final int WITHIN_LIMITS = 3;
        public Limits limitsAfterCoordinate;
        public Limits limitsBeforeCoordinate;
        public Limits mFirstKnownItem;
        public Limits mLastKnownItem;
        public final int type;

        @Override // java.lang.Comparable
        public int compareTo(RelativeCoordinate relativeCoordinate) {
            return toComparisonValue() - relativeCoordinate.toComparisonValue();
        }

        public boolean equals(Object obj) {
            return (obj instanceof RelativeCoordinate) && toComparisonValue() == ((RelativeCoordinate) obj).toComparisonValue();
        }

        public int hashCode() {
            int i11 = this.mFirstKnownItem.lowerLimit ^ this.mLastKnownItem.upperLimit;
            Limits limits = this.limitsBeforeCoordinate;
            return (i11 ^ limits.upperLimit) ^ limits.lowerLimit;
        }

        public int toComparisonValue() {
            int i11 = this.type;
            return i11 == 1 ? this.mFirstKnownItem.lowerLimit - 1 : i11 == 0 ? this.mLastKnownItem.upperLimit + 1 : i11 == 2 ? this.limitsBeforeCoordinate.upperLimit + 1 : this.limitsBeforeCoordinate.lowerLimit;
        }

        public RelativeCoordinate(List<Limits> list, int i11) {
            int iBinarySearch = Collections.binarySearch(list, new Limits(i11, i11));
            if (iBinarySearch >= 0) {
                this.type = 3;
                this.limitsBeforeCoordinate = list.get(iBinarySearch);
                return;
            }
            int i12 = ~iBinarySearch;
            if (i12 == 0) {
                this.type = 1;
                this.mFirstKnownItem = list.get(0);
                return;
            }
            if (i12 == list.size()) {
                Limits limits = list.get(list.size() - 1);
                if (limits.lowerLimit <= i11 && i11 <= limits.upperLimit) {
                    this.type = 3;
                    this.limitsBeforeCoordinate = limits;
                    return;
                } else {
                    this.type = 0;
                    this.mLastKnownItem = limits;
                    return;
                }
            }
            int i13 = i12 - 1;
            Limits limits2 = list.get(i13);
            if (limits2.lowerLimit <= i11 && i11 <= limits2.upperLimit) {
                this.type = 3;
                this.limitsBeforeCoordinate = list.get(i13);
            } else {
                this.type = 2;
                this.limitsBeforeCoordinate = list.get(i13);
                this.limitsAfterCoordinate = list.get(i12);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class RelativePoint {

        /* renamed from: mX */
        final RelativeCoordinate f1730mX;

        /* renamed from: mY */
        final RelativeCoordinate f1731mY;

        public RelativePoint(@NonNull List<Limits> list, @NonNull List<Limits> list2, Point point) {
            this.f1730mX = new RelativeCoordinate(list, point.x);
            this.f1731mY = new RelativeCoordinate(list2, point.y);
        }

        public boolean equals(@Nullable Object obj) {
            if (!(obj instanceof RelativePoint)) {
                return false;
            }
            RelativePoint relativePoint = (RelativePoint) obj;
            return this.f1730mX.equals(relativePoint.f1730mX) && this.f1731mY.equals(relativePoint.f1731mY);
        }

        public int hashCode() {
            return this.f1730mX.toComparisonValue() ^ this.f1731mY.toComparisonValue();
        }

        public RelativePoint(@NonNull RelativeCoordinate relativeCoordinate, @NonNull RelativeCoordinate relativeCoordinate2) {
            this.f1730mX = relativeCoordinate;
            this.f1731mY = relativeCoordinate2;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static abstract class SelectionObserver<K> {
        public abstract void onSelectionChanged(Set<K> set);
    }

    private void recordVisibleChildren() {
        for (int i11 = 0; i11 < this.mHost.getVisibleChildCount(); i11++) {
            int adapterPositionAt = this.mHost.getAdapterPositionAt(i11);
            if (this.mHost.hasView(adapterPositionAt) && this.mSelectionPredicate.canSetStateAtPosition(adapterPositionAt, true) && !this.mKnownPositions.get(adapterPositionAt)) {
                this.mKnownPositions.put(adapterPositionAt, true);
                recordItemData(this.mHost.getAbsoluteRectForChildViewAt(i11), adapterPositionAt);
            }
        }
    }

    private void updateSelection(Rect rect) {
        List<Limits> list = this.mColumnBounds;
        int i11 = rect.left;
        int iBinarySearch = Collections.binarySearch(list, new Limits(i11, i11));
        Preconditions.checkArgument(iBinarySearch >= 0, "Rect doesn't intesect any known column.");
        int i12 = iBinarySearch;
        int i13 = i12;
        while (i12 < this.mColumnBounds.size() && this.mColumnBounds.get(i12).lowerLimit <= rect.right) {
            i13 = i12;
            i12++;
        }
        List<Limits> list2 = this.mRowBounds;
        int i14 = rect.top;
        int iBinarySearch2 = Collections.binarySearch(list2, new Limits(i14, i14));
        if (iBinarySearch2 < 0) {
            this.mPositionNearestOrigin = -1;
            return;
        }
        int i15 = iBinarySearch2;
        int i16 = i15;
        while (i15 < this.mRowBounds.size() && this.mRowBounds.get(i15).lowerLimit <= rect.bottom) {
            i16 = i15;
            i15++;
        }
        updateSelection(iBinarySearch, i13, iBinarySearch2, i16);
    }

    public void stopCapturing() {
        this.mIsActive = false;
    }

    private boolean areItemsCoveredByBand(@NonNull RelativePoint relativePoint, @NonNull RelativePoint relativePoint2) {
        return doesCoordinateLocationCoverItems(relativePoint.f1730mX, relativePoint2.f1730mX) && doesCoordinateLocationCoverItems(relativePoint.f1731mY, relativePoint2.f1731mY);
    }

    private boolean canSelect(K k11) {
        return this.mSelectionPredicate.canSetStateForKey(k11, true);
    }

    private Rect computeBounds() {
        Rect rect = new Rect();
        rect.left = getCoordinateValue(min(this.mRelOrigin.f1730mX, this.mRelPointer.f1730mX), this.mColumnBounds, true);
        rect.right = getCoordinateValue(max(this.mRelOrigin.f1730mX, this.mRelPointer.f1730mX), this.mColumnBounds, false);
        rect.top = getCoordinateValue(min(this.mRelOrigin.f1731mY, this.mRelPointer.f1731mY), this.mRowBounds, true);
        rect.bottom = getCoordinateValue(max(this.mRelOrigin.f1731mY, this.mRelPointer.f1731mY), this.mRowBounds, false);
        return rect;
    }

    private int computeCornerNearestOrigin() {
        RelativeCoordinate relativeCoordinate = this.mRelOrigin.f1731mY;
        int i11 = !relativeCoordinate.equals(min(relativeCoordinate, this.mRelPointer.f1731mY)) ? 1 : 0;
        RelativeCoordinate relativeCoordinate2 = this.mRelOrigin.f1730mX;
        return relativeCoordinate2.equals(min(relativeCoordinate2, this.mRelPointer.f1730mX)) ? i11 : i11 | 2;
    }

    private void computeCurrentSelection() {
        if (areItemsCoveredByBand(this.mRelPointer, this.mRelOrigin)) {
            updateSelection(computeBounds());
        } else {
            this.mSelection.clear();
            this.mPositionNearestOrigin = -1;
        }
    }

    private boolean doesCoordinateLocationCoverItems(@NonNull RelativeCoordinate relativeCoordinate, @NonNull RelativeCoordinate relativeCoordinate2) {
        int i11 = relativeCoordinate.type;
        if (i11 == 1 && relativeCoordinate2.type == 1) {
            return false;
        }
        if (i11 == 0 && relativeCoordinate2.type == 0) {
            return false;
        }
        return (i11 == 2 && relativeCoordinate2.type == 2 && relativeCoordinate.limitsBeforeCoordinate.equals(relativeCoordinate2.limitsBeforeCoordinate) && relativeCoordinate.limitsAfterCoordinate.equals(relativeCoordinate2.limitsAfterCoordinate)) ? false : true;
    }

    private int getCoordinateValue(@NonNull RelativeCoordinate relativeCoordinate, @NonNull List<Limits> list, boolean z11) {
        int i11 = relativeCoordinate.type;
        if (i11 == 0) {
            return list.get(list.size() - 1).upperLimit;
        }
        if (i11 == 1) {
            return list.get(0).lowerLimit;
        }
        if (i11 == 2) {
            return z11 ? relativeCoordinate.limitsAfterCoordinate.lowerLimit : relativeCoordinate.limitsBeforeCoordinate.upperLimit;
        }
        if (i11 == 3) {
            return relativeCoordinate.limitsBeforeCoordinate.lowerLimit;
        }
        throw new RuntimeException("Invalid coordinate value.");
    }

    private boolean isEmpty() {
        return this.mColumnBounds.size() == 0 || this.mRowBounds.size() == 0;
    }

    private void notifySelectionChanged() {
        Iterator<SelectionObserver<K>> it = this.mOnSelectionChangedListeners.iterator();
        while (it.hasNext()) {
            it.next().onSelectionChanged(this.mSelection);
        }
    }

    private void recordItemData(Rect rect, int i11) {
        if (this.mColumnBounds.size() != this.mHost.getColumnCount()) {
            recordLimits(this.mColumnBounds, new Limits(rect.left, rect.right));
        }
        recordLimits(this.mRowBounds, new Limits(rect.top, rect.bottom));
        SparseIntArray sparseIntArray = this.mColumns.get(rect.left);
        if (sparseIntArray == null) {
            sparseIntArray = new SparseIntArray();
            this.mColumns.put(rect.left, sparseIntArray);
        }
        sparseIntArray.put(rect.top, i11);
    }

    private void updateModel() {
        RelativePoint relativePoint = this.mRelPointer;
        RelativePoint relativePointCreateRelativePoint = createRelativePoint(this.mPointer);
        this.mRelPointer = relativePointCreateRelativePoint;
        if (relativePointCreateRelativePoint.equals(relativePoint)) {
            return;
        }
        computeCurrentSelection();
        notifySelectionChanged();
    }

    public void addOnSelectionChangedListener(SelectionObserver<K> selectionObserver) {
        this.mOnSelectionChangedListeners.add(selectionObserver);
    }

    public RelativePoint createRelativePoint(Point point) {
        return new RelativePoint(new RelativeCoordinate(this.mColumnBounds, point.x), new RelativeCoordinate(this.mRowBounds, point.y));
    }

    public int getPositionNearestOrigin() {
        return this.mPositionNearestOrigin;
    }

    public void onDestroy() {
        this.mOnSelectionChangedListeners.clear();
        this.mHost.removeOnScrollListener(this.mScrollListener);
    }

    public void onScrolled(RecyclerView recyclerView, int i11, int i12) {
        if (this.mIsActive) {
            Point point = this.mPointer;
            point.x += i11;
            point.y += i12;
            recordVisibleChildren();
            updateModel();
        }
    }

    public void resizeSelection(Point point) {
        this.mPointer = this.mHost.createAbsolutePoint(point);
        updateModel();
    }

    public GridModel(GridHost<K> gridHost, ItemKeyProvider<K> itemKeyProvider, SelectionTracker.SelectionPredicate<K> selectionPredicate) {
        boolean z11;
        boolean z12;
        if (gridHost != null) {
            z11 = true;
        } else {
            z11 = false;
        }
        Preconditions.checkArgument(z11);
        if (itemKeyProvider != null) {
            z12 = true;
        } else {
            z12 = false;
        }
        Preconditions.checkArgument(z12);
        Preconditions.checkArgument(selectionPredicate != null);
        this.mHost = gridHost;
        this.mKeyProvider = itemKeyProvider;
        this.mSelectionPredicate = selectionPredicate;
        RecyclerView.OnScrollListener onScrollListener = new RecyclerView.OnScrollListener() { // from class: androidx.recyclerview.selection.GridModel.1
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView, int i11, int i12) {
                GridModel.this.onScrolled(recyclerView, i11, i12);
            }
        };
        this.mScrollListener = onScrollListener;
        gridHost.addOnScrollListener(onScrollListener);
    }

    private boolean isPossiblePositionNearestOrigin(int i11, int i12, int i13, int i14, int i15, int i16) {
        int iComputeCornerNearestOrigin = computeCornerNearestOrigin();
        if (iComputeCornerNearestOrigin != 0) {
            if (iComputeCornerNearestOrigin != 1) {
                if (iComputeCornerNearestOrigin != 2) {
                    if (iComputeCornerNearestOrigin == 3) {
                        if (i14 != i16) {
                            return false;
                        }
                        return true;
                    }
                    throw new RuntimeException("Invalid corner type.");
                }
                if (i11 != i13 || i14 != i15) {
                    return false;
                }
                return true;
            }
            if (i11 != i12 || i14 != i16) {
                return false;
            }
            return true;
        }
        if (i11 != i12 || i14 != i15) {
            return false;
        }
        return true;
    }

    private RelativeCoordinate max(@NonNull RelativeCoordinate relativeCoordinate, @NonNull RelativeCoordinate relativeCoordinate2) {
        if (relativeCoordinate.compareTo(relativeCoordinate2) > 0) {
            return relativeCoordinate;
        }
        return relativeCoordinate2;
    }

    private RelativeCoordinate min(@NonNull RelativeCoordinate relativeCoordinate, @NonNull RelativeCoordinate relativeCoordinate2) {
        if (relativeCoordinate.compareTo(relativeCoordinate2) < 0) {
            return relativeCoordinate;
        }
        return relativeCoordinate2;
    }

    private void recordLimits(List<Limits> list, Limits limits) {
        int iBinarySearch = Collections.binarySearch(list, limits);
        if (iBinarySearch < 0) {
            list.add(~iBinarySearch, limits);
        }
    }

    public void startCapturing(Point point) {
        recordVisibleChildren();
        if (isEmpty()) {
            return;
        }
        this.mIsActive = true;
        Point pointCreateAbsolutePoint = this.mHost.createAbsolutePoint(point);
        this.mPointer = pointCreateAbsolutePoint;
        this.mRelOrigin = createRelativePoint(pointCreateAbsolutePoint);
        this.mRelPointer = createRelativePoint(this.mPointer);
        computeCurrentSelection();
        notifySelectionChanged();
    }

    private void updateSelection(int i11, int i12, int i13, int i14) {
        int i15;
        int i16;
        int i17;
        int i18;
        this.mSelection.clear();
        for (int i19 = i11; i19 <= i12; i19++) {
            SparseIntArray sparseIntArray = this.mColumns.get(this.mColumnBounds.get(i19).lowerLimit);
            int i21 = i13;
            while (i21 <= i14) {
                int i22 = sparseIntArray.get(this.mRowBounds.get(i21).lowerLimit, -1);
                if (i22 != -1) {
                    K key = this.mKeyProvider.getKey(i22);
                    if (key != null && canSelect(key)) {
                        this.mSelection.add(key);
                    }
                    i15 = i11;
                    i16 = i12;
                    i17 = i13;
                    i18 = i14;
                    if (isPossiblePositionNearestOrigin(i19, i15, i16, i21, i17, i18)) {
                        this.mPositionNearestOrigin = i22;
                    }
                } else {
                    i15 = i11;
                    i16 = i12;
                    i17 = i13;
                    i18 = i14;
                }
                i21++;
                i11 = i15;
                i12 = i16;
                i13 = i17;
                i14 = i18;
            }
        }
    }
}
