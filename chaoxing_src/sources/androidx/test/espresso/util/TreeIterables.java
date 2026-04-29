package androidx.test.espresso.util;

import android.view.View;
import android.view.ViewGroup;
import androidx.test.espresso.core.internal.deps.guava.base.Function;
import androidx.test.espresso.core.internal.deps.guava.base.Preconditions;
import androidx.test.espresso.core.internal.deps.guava.collect.AbstractIterator;
import androidx.test.espresso.core.internal.deps.guava.collect.Iterables;
import androidx.test.espresso.core.internal.deps.guava.collect.Lists;
import androidx.test.espresso.core.internal.deps.guava.collect.Maps;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class TreeIterables {
    private static final TreeViewer<View> VIEW_TREE_VIEWER = new ViewTreeViewer();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class DistanceRecordingTreeViewer<T> implements TreeViewer<T> {
        private final TreeViewer<T> delegateViewer;
        private final Map<T, Integer> nodeToDistance = Maps.newHashMap();
        private final T root;

        @Override // androidx.test.espresso.util.TreeIterables.TreeViewer
        public Collection<T> children(T t11) {
            if (t11 == this.root) {
                this.nodeToDistance.put(t11, 0);
            }
            int distance = getDistance(t11) + 1;
            Collection<T> collectionChildren = this.delegateViewer.children(t11);
            Iterator<T> it = collectionChildren.iterator();
            while (it.hasNext()) {
                this.nodeToDistance.put(it.next(), Integer.valueOf(distance));
            }
            return collectionChildren;
        }

        public int getDistance(T t11) {
            return ((Integer) Preconditions.checkNotNull(this.nodeToDistance.get(t11), "Never seen %s before", t11)).intValue();
        }

        public DistanceRecordingTreeViewer(T t11, TreeViewer<T> treeViewer) {
            this.root = (T) Preconditions.checkNotNull(t11);
            this.delegateViewer = (TreeViewer) Preconditions.checkNotNull(treeViewer);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static abstract class TraversalStrategy {
        public static final TraversalStrategy BREADTH_FIRST = new C22891("BREADTH_FIRST", 0);
        public static final TraversalStrategy DEPTH_FIRST = new C22902("DEPTH_FIRST", 1);
        private static final /* synthetic */ TraversalStrategy[] $VALUES = $values();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: androidx.test.espresso.util.TreeIterables$TraversalStrategy$1 */
        public enum C22891 extends TraversalStrategy {
            private C22891(String str, int i11) {
                super(str, i11);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.test.espresso.util.TreeIterables.TraversalStrategy
            public <T> void combineNewChildren(LinkedList<T> linkedList, Collection<T> collection) {
                linkedList.addAll(collection);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: androidx.test.espresso.util.TreeIterables$TraversalStrategy$2 */
        public enum C22902 extends TraversalStrategy {
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.test.espresso.util.TreeIterables.TraversalStrategy
            public <T> void combineNewChildren(LinkedList<T> linkedList, Collection<T> collection) {
                linkedList.addAll(0, collection);
            }

            private C22902(String str, int i11) {
                super(str, i11);
            }
        }

        private static /* synthetic */ TraversalStrategy[] $values() {
            return new TraversalStrategy[]{BREADTH_FIRST, DEPTH_FIRST};
        }

        public abstract <T> void combineNewChildren(LinkedList<T> linkedList, Collection<T> collection);

        private TraversalStrategy(String str, int i11) {
        }

        public static TraversalStrategy valueOf(String str) {
            return (TraversalStrategy) Enum.valueOf(TraversalStrategy.class, str);
        }

        public static TraversalStrategy[] values() {
            return (TraversalStrategy[]) $VALUES.clone();
        }

        public <T> T next(LinkedList<T> linkedList) {
            return linkedList.removeFirst();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class TreeTraversalIterable<T> implements Iterable<T> {
        private final T root;
        private final TraversalStrategy traversalStrategy;
        private final TreeViewer<T> treeViewer;

        private TreeTraversalIterable(T t11, TraversalStrategy traversalStrategy, TreeViewer<T> treeViewer) {
            this.root = (T) Preconditions.checkNotNull(t11);
            this.traversalStrategy = (TraversalStrategy) Preconditions.checkNotNull(traversalStrategy);
            this.treeViewer = (TreeViewer) Preconditions.checkNotNull(treeViewer);
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            final LinkedList linkedListNewLinkedList = Lists.newLinkedList();
            linkedListNewLinkedList.add(this.root);
            return new AbstractIterator<T>() { // from class: androidx.test.espresso.util.TreeIterables.TreeTraversalIterable.1
                @Override // androidx.test.espresso.core.internal.deps.guava.collect.AbstractIterator
                public T computeNext() {
                    if (linkedListNewLinkedList.isEmpty()) {
                        return endOfData();
                    }
                    T t11 = (T) Preconditions.checkNotNull(TreeTraversalIterable.this.traversalStrategy.next(linkedListNewLinkedList), "Null items not allowed!");
                    TreeTraversalIterable.this.traversalStrategy.combineNewChildren(linkedListNewLinkedList, TreeTraversalIterable.this.treeViewer.children(t11));
                    return t11;
                }
            };
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface TreeViewer<T> {
        Collection<T> children(T t11);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class ViewAndDistance {
        private final int distanceFromRoot;
        private final View view;

        private ViewAndDistance(View view, int i11) {
            this.view = view;
            this.distanceFromRoot = i11;
        }

        public int getDistanceFromRoot() {
            return this.distanceFromRoot;
        }

        public View getView() {
            return this.view;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class ViewTreeViewer implements TreeViewer<View> {
        @Override // androidx.test.espresso.util.TreeIterables.TreeViewer
        public Collection<View> children(View view) {
            Preconditions.checkNotNull(view);
            if (!(view instanceof ViewGroup)) {
                return Collections.EMPTY_LIST;
            }
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            ArrayList arrayListNewArrayList = Lists.newArrayList();
            for (int i11 = 0; i11 < childCount; i11++) {
                arrayListNewArrayList.add(viewGroup.getChildAt(i11));
            }
            return arrayListNewArrayList;
        }
    }

    public static Iterable<View> breadthFirstViewTraversal(View view) {
        return breadthFirstTraversal(view, VIEW_TREE_VIEWER);
    }

    public static Iterable<View> depthFirstViewTraversal(View view) {
        return depthFirstTraversal(view, VIEW_TREE_VIEWER);
    }

    public static Iterable<ViewAndDistance> depthFirstViewTraversalWithDistance(View view) {
        final DistanceRecordingTreeViewer distanceRecordingTreeViewer = new DistanceRecordingTreeViewer(view, VIEW_TREE_VIEWER);
        return Iterables.transform(depthFirstTraversal(view, distanceRecordingTreeViewer), new Function<View, ViewAndDistance>() { // from class: androidx.test.espresso.util.TreeIterables.1
            @Override // androidx.test.espresso.core.internal.deps.guava.base.Function
            public ViewAndDistance apply(View view2) {
                return new ViewAndDistance(view2, distanceRecordingTreeViewer.getDistance(view2));
            }
        });
    }

    private TreeIterables() {
    }

    public static <T> Iterable<T> breadthFirstTraversal(T t11, TreeViewer<T> treeViewer) {
        Preconditions.checkNotNull(t11);
        Preconditions.checkNotNull(treeViewer);
        return new TreeTraversalIterable(t11, TraversalStrategy.BREADTH_FIRST, treeViewer);
    }

    public static <T> Iterable<T> depthFirstTraversal(T t11, TreeViewer<T> treeViewer) {
        Preconditions.checkNotNull(t11);
        Preconditions.checkNotNull(treeViewer);
        return new TreeTraversalIterable(t11, TraversalStrategy.DEPTH_FIRST, treeViewer);
    }
}
