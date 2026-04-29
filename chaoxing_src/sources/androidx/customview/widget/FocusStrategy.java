package androidx.customview.widget;

import android.graphics.Rect;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class FocusStrategy {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface BoundsAdapter<T> {
        void obtainBounds(T t11, Rect rect);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface CollectionAdapter<T, V> {
        V get(T t11, int i11);

        int size(T t11);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class SequentialComparator<T> implements Comparator<T> {
        private final BoundsAdapter<T> mAdapter;
        private final boolean mIsLayoutRtl;
        private final Rect mTemp1 = new Rect();
        private final Rect mTemp2 = new Rect();

        @Override // java.util.Comparator
        public int compare(T t11, T t12) {
            Rect rect = this.mTemp1;
            Rect rect2 = this.mTemp2;
            this.mAdapter.obtainBounds(t11, rect);
            this.mAdapter.obtainBounds(t12, rect2);
            int i11 = rect.top;
            int i12 = rect2.top;
            if (i11 < i12) {
                return -1;
            }
            if (i11 > i12) {
                return 1;
            }
            int i13 = rect.left;
            int i14 = rect2.left;
            if (i13 < i14) {
                return this.mIsLayoutRtl ? 1 : -1;
            }
            if (i13 > i14) {
                return this.mIsLayoutRtl ? -1 : 1;
            }
            int i15 = rect.bottom;
            int i16 = rect2.bottom;
            if (i15 < i16) {
                return -1;
            }
            if (i15 > i16) {
                return 1;
            }
            int i17 = rect.right;
            int i18 = rect2.right;
            if (i17 < i18) {
                return this.mIsLayoutRtl ? 1 : -1;
            }
            if (i17 > i18) {
                return this.mIsLayoutRtl ? -1 : 1;
            }
            return 0;
        }

        public SequentialComparator(boolean z11, BoundsAdapter<T> boundsAdapter) {
            this.mIsLayoutRtl = z11;
            this.mAdapter = boundsAdapter;
        }
    }

    private static int majorAxisDistance(int i11, @NonNull Rect rect, @NonNull Rect rect2) {
        return Math.max(0, majorAxisDistanceRaw(i11, rect, rect2));
    }

    private static int majorAxisDistanceToFarEdge(int i11, @NonNull Rect rect, @NonNull Rect rect2) {
        return Math.max(1, majorAxisDistanceToFarEdgeRaw(i11, rect, rect2));
    }

    private static boolean beamsOverlap(int i11, @NonNull Rect rect, @NonNull Rect rect2) {
        if (i11 != 17) {
            if (i11 != 33) {
                if (i11 != 66) {
                    if (i11 != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                }
            }
            return rect2.right >= rect.left && rect2.left <= rect.right;
        }
        return rect2.bottom >= rect.top && rect2.top <= rect.bottom;
    }

    public static <L, T> T findNextFocusInAbsoluteDirection(@NonNull L l11, @NonNull CollectionAdapter<L, T> collectionAdapter, @NonNull BoundsAdapter<T> boundsAdapter, @Nullable T t11, @NonNull Rect rect, int i11) {
        Rect rect2 = new Rect(rect);
        if (i11 == 17) {
            rect2.offset(rect.width() + 1, 0);
        } else if (i11 == 33) {
            rect2.offset(0, rect.height() + 1);
        } else if (i11 == 66) {
            rect2.offset(-(rect.width() + 1), 0);
        } else {
            if (i11 != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            rect2.offset(0, -(rect.height() + 1));
        }
        int size = collectionAdapter.size(l11);
        Rect rect3 = new Rect();
        T t12 = null;
        for (int i12 = 0; i12 < size; i12++) {
            T t13 = collectionAdapter.get(l11, i12);
            if (t13 != t11) {
                boundsAdapter.obtainBounds(t13, rect3);
                if (isBetterCandidate(i11, rect, rect3, rect2)) {
                    rect2.set(rect3);
                    t12 = t13;
                }
            }
        }
        return t12;
    }

    private static int getWeightedDistanceFor(int i11, int i12) {
        return (i11 * 13 * i11) + (i12 * i12);
    }

    private static boolean isCandidate(@NonNull Rect rect, @NonNull Rect rect2, int i11) {
        if (i11 == 17) {
            int i12 = rect.right;
            int i13 = rect2.right;
            return (i12 > i13 || rect.left >= i13) && rect.left > rect2.left;
        }
        if (i11 == 33) {
            int i14 = rect.bottom;
            int i15 = rect2.bottom;
            return (i14 > i15 || rect.top >= i15) && rect.top > rect2.top;
        }
        if (i11 == 66) {
            int i16 = rect.left;
            int i17 = rect2.left;
            return (i16 < i17 || rect.right <= i17) && rect.right < rect2.right;
        }
        if (i11 != 130) {
            throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
        }
        int i18 = rect.top;
        int i19 = rect2.top;
        return (i18 < i19 || rect.bottom <= i19) && rect.bottom < rect2.bottom;
    }

    private static boolean isToDirectionOf(int i11, @NonNull Rect rect, @NonNull Rect rect2) {
        if (i11 == 17) {
            return rect.left >= rect2.right;
        }
        if (i11 == 33) {
            return rect.top >= rect2.bottom;
        }
        if (i11 == 66) {
            return rect.right <= rect2.left;
        }
        if (i11 == 130) {
            return rect.bottom <= rect2.top;
        }
        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
    }

    private static int majorAxisDistanceRaw(int i11, @NonNull Rect rect, @NonNull Rect rect2) {
        int i12;
        int i13;
        if (i11 == 17) {
            i12 = rect.left;
            i13 = rect2.right;
        } else if (i11 == 33) {
            i12 = rect.top;
            i13 = rect2.bottom;
        } else if (i11 == 66) {
            i12 = rect2.left;
            i13 = rect.right;
        } else {
            if (i11 != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            i12 = rect2.top;
            i13 = rect.bottom;
        }
        return i12 - i13;
    }

    private static int majorAxisDistanceToFarEdgeRaw(int i11, @NonNull Rect rect, @NonNull Rect rect2) {
        int i12;
        int i13;
        if (i11 == 17) {
            i12 = rect.left;
            i13 = rect2.left;
        } else if (i11 == 33) {
            i12 = rect.top;
            i13 = rect2.top;
        } else if (i11 == 66) {
            i12 = rect2.right;
            i13 = rect.right;
        } else {
            if (i11 != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            i12 = rect2.bottom;
            i13 = rect.bottom;
        }
        return i12 - i13;
    }

    private static int minorAxisDistance(int i11, @NonNull Rect rect, @NonNull Rect rect2) {
        if (i11 != 17) {
            if (i11 != 33) {
                if (i11 != 66) {
                    if (i11 != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                }
            }
            return Math.abs((rect.left + (rect.width() / 2)) - (rect2.left + (rect2.width() / 2)));
        }
        return Math.abs((rect.top + (rect.height() / 2)) - (rect2.top + (rect2.height() / 2)));
    }

    private FocusStrategy() {
    }

    private static boolean beamBeats(int i11, @NonNull Rect rect, @NonNull Rect rect2, @NonNull Rect rect3) {
        boolean zBeamsOverlap = beamsOverlap(i11, rect, rect2);
        if (beamsOverlap(i11, rect, rect3) || !zBeamsOverlap) {
            return false;
        }
        if (isToDirectionOf(i11, rect, rect3) && i11 != 17 && i11 != 66 && majorAxisDistance(i11, rect, rect2) >= majorAxisDistanceToFarEdge(i11, rect, rect3)) {
            return false;
        }
        return true;
    }

    public static <L, T> T findNextFocusInRelativeDirection(@NonNull L l11, @NonNull CollectionAdapter<L, T> collectionAdapter, @NonNull BoundsAdapter<T> boundsAdapter, @Nullable T t11, int i11, boolean z11, boolean z12) {
        int size = collectionAdapter.size(l11);
        ArrayList arrayList = new ArrayList(size);
        for (int i12 = 0; i12 < size; i12++) {
            arrayList.add(collectionAdapter.get(l11, i12));
        }
        Collections.sort(arrayList, new SequentialComparator(z11, boundsAdapter));
        if (i11 != 1) {
            if (i11 == 2) {
                return (T) getNextFocusable(t11, arrayList, z12);
            }
            throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD}.");
        }
        return (T) getPreviousFocusable(t11, arrayList, z12);
    }

    private static <T> T getNextFocusable(T t11, ArrayList<T> arrayList, boolean z11) {
        int iLastIndexOf;
        int size = arrayList.size();
        if (t11 == null) {
            iLastIndexOf = -1;
        } else {
            iLastIndexOf = arrayList.lastIndexOf(t11);
        }
        int i11 = iLastIndexOf + 1;
        if (i11 < size) {
            return arrayList.get(i11);
        }
        if (z11 && size > 0) {
            return arrayList.get(0);
        }
        return null;
    }

    private static <T> T getPreviousFocusable(T t11, ArrayList<T> arrayList, boolean z11) {
        int iIndexOf;
        int size = arrayList.size();
        if (t11 == null) {
            iIndexOf = size;
        } else {
            iIndexOf = arrayList.indexOf(t11);
        }
        int i11 = iIndexOf - 1;
        if (i11 >= 0) {
            return arrayList.get(i11);
        }
        if (z11 && size > 0) {
            return arrayList.get(size - 1);
        }
        return null;
    }

    private static boolean isBetterCandidate(int i11, @NonNull Rect rect, @NonNull Rect rect2, @NonNull Rect rect3) {
        if (!isCandidate(rect, rect2, i11)) {
            return false;
        }
        if (!isCandidate(rect, rect3, i11) || beamBeats(i11, rect, rect2, rect3)) {
            return true;
        }
        if (beamBeats(i11, rect, rect3, rect2) || getWeightedDistanceFor(majorAxisDistance(i11, rect, rect2), minorAxisDistance(i11, rect, rect2)) >= getWeightedDistanceFor(majorAxisDistance(i11, rect, rect3), minorAxisDistance(i11, rect, rect3))) {
            return false;
        }
        return true;
    }
}
