package com.networkbench.agent.impl.kshark.internal;

import com.networkbench.agent.impl.kshark.GcRoot;
import com.networkbench.agent.impl.kshark.LeakTraceReference;
import com.networkbench.agent.impl.kshark.LibraryLeakReferenceMatcher;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class ReferencePathNode {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static abstract class ChildNode extends ReferencePathNode {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public static final class LibraryLeakChildNode extends ChildNode implements LibraryLeakNode {

            @NotNull
            private final LibraryLeakReferenceMatcher matcher;
            private final long objectId;
            private final long owningClassId;

            @NotNull
            private final ReferencePathNode parent;

            @NotNull
            private final String refFromParentName;

            @NotNull
            private final LeakTraceReference.ReferenceType refFromParentType;

            public /* synthetic */ LibraryLeakChildNode(long j11, ReferencePathNode referencePathNode, LeakTraceReference.ReferenceType referenceType, String str, LibraryLeakReferenceMatcher libraryLeakReferenceMatcher, long j12, int i11, DefaultConstructorMarker defaultConstructorMarker) {
                this(j11, referencePathNode, referenceType, str, libraryLeakReferenceMatcher, (i11 & 32) != 0 ? 0L : j12);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public LibraryLeakChildNode(long j11, @NotNull ReferencePathNode parent, @NotNull LeakTraceReference.ReferenceType refFromParentType, @NotNull String refFromParentName, @NotNull LibraryLeakReferenceMatcher matcher, long j12) {
                super(null);
                C35645f0.m144277q(parent, "parent");
                C35645f0.m144277q(refFromParentType, "refFromParentType");
                C35645f0.m144277q(refFromParentName, "refFromParentName");
                C35645f0.m144277q(matcher, "matcher");
                this.objectId = j11;
                this.parent = parent;
                this.refFromParentType = refFromParentType;
                this.refFromParentName = refFromParentName;
                this.matcher = matcher;
                this.owningClassId = j12;
            }

            @Override // com.networkbench.agent.impl.kshark.internal.ReferencePathNode.LibraryLeakNode
            @NotNull
            public LibraryLeakReferenceMatcher getMatcher() {
                return this.matcher;
            }

            @Override // com.networkbench.agent.impl.kshark.internal.ReferencePathNode
            public long getObjectId() {
                return this.objectId;
            }

            @Override // com.networkbench.agent.impl.kshark.internal.ReferencePathNode.ChildNode
            public long getOwningClassId() {
                return this.owningClassId;
            }

            @Override // com.networkbench.agent.impl.kshark.internal.ReferencePathNode.ChildNode
            @NotNull
            public ReferencePathNode getParent() {
                return this.parent;
            }

            @Override // com.networkbench.agent.impl.kshark.internal.ReferencePathNode.ChildNode
            @NotNull
            public String getRefFromParentName() {
                return this.refFromParentName;
            }

            @Override // com.networkbench.agent.impl.kshark.internal.ReferencePathNode.ChildNode
            @NotNull
            public LeakTraceReference.ReferenceType getRefFromParentType() {
                return this.refFromParentType;
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public static final class NormalNode extends ChildNode {
            private final long objectId;
            private final long owningClassId;

            @NotNull
            private final ReferencePathNode parent;

            @NotNull
            private final String refFromParentName;

            @NotNull
            private final LeakTraceReference.ReferenceType refFromParentType;

            public /* synthetic */ NormalNode(long j11, ReferencePathNode referencePathNode, LeakTraceReference.ReferenceType referenceType, String str, long j12, int i11, DefaultConstructorMarker defaultConstructorMarker) {
                this(j11, referencePathNode, referenceType, str, (i11 & 16) != 0 ? 0L : j12);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public NormalNode(long j11, @NotNull ReferencePathNode parent, @NotNull LeakTraceReference.ReferenceType refFromParentType, @NotNull String refFromParentName, long j12) {
                super(null);
                C35645f0.m144277q(parent, "parent");
                C35645f0.m144277q(refFromParentType, "refFromParentType");
                C35645f0.m144277q(refFromParentName, "refFromParentName");
                this.objectId = j11;
                this.parent = parent;
                this.refFromParentType = refFromParentType;
                this.refFromParentName = refFromParentName;
                this.owningClassId = j12;
            }

            @Override // com.networkbench.agent.impl.kshark.internal.ReferencePathNode
            public long getObjectId() {
                return this.objectId;
            }

            @Override // com.networkbench.agent.impl.kshark.internal.ReferencePathNode.ChildNode
            public long getOwningClassId() {
                return this.owningClassId;
            }

            @Override // com.networkbench.agent.impl.kshark.internal.ReferencePathNode.ChildNode
            @NotNull
            public ReferencePathNode getParent() {
                return this.parent;
            }

            @Override // com.networkbench.agent.impl.kshark.internal.ReferencePathNode.ChildNode
            @NotNull
            public String getRefFromParentName() {
                return this.refFromParentName;
            }

            @Override // com.networkbench.agent.impl.kshark.internal.ReferencePathNode.ChildNode
            @NotNull
            public LeakTraceReference.ReferenceType getRefFromParentType() {
                return this.refFromParentType;
            }
        }

        private ChildNode() {
            super(null);
        }

        public abstract long getOwningClassId();

        @NotNull
        public abstract ReferencePathNode getParent();

        @NotNull
        public abstract String getRefFromParentName();

        @NotNull
        public abstract LeakTraceReference.ReferenceType getRefFromParentType();

        public /* synthetic */ ChildNode(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface LibraryLeakNode {
        @NotNull
        LibraryLeakReferenceMatcher getMatcher();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static abstract class RootNode extends ReferencePathNode {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public static final class LibraryLeakRootNode extends RootNode implements LibraryLeakNode {

            @NotNull
            private final GcRoot gcRoot;

            @NotNull
            private final LibraryLeakReferenceMatcher matcher;
            private final long objectId;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public LibraryLeakRootNode(long j11, @NotNull GcRoot gcRoot, @NotNull LibraryLeakReferenceMatcher matcher) {
                super(null);
                C35645f0.m144277q(gcRoot, "gcRoot");
                C35645f0.m144277q(matcher, "matcher");
                this.objectId = j11;
                this.gcRoot = gcRoot;
                this.matcher = matcher;
            }

            @Override // com.networkbench.agent.impl.kshark.internal.ReferencePathNode.RootNode
            @NotNull
            public GcRoot getGcRoot() {
                return this.gcRoot;
            }

            @Override // com.networkbench.agent.impl.kshark.internal.ReferencePathNode.LibraryLeakNode
            @NotNull
            public LibraryLeakReferenceMatcher getMatcher() {
                return this.matcher;
            }

            @Override // com.networkbench.agent.impl.kshark.internal.ReferencePathNode
            public long getObjectId() {
                return this.objectId;
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public static final class NormalRootNode extends RootNode {

            @NotNull
            private final GcRoot gcRoot;
            private final long objectId;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public NormalRootNode(long j11, @NotNull GcRoot gcRoot) {
                super(null);
                C35645f0.m144277q(gcRoot, "gcRoot");
                this.objectId = j11;
                this.gcRoot = gcRoot;
            }

            @Override // com.networkbench.agent.impl.kshark.internal.ReferencePathNode.RootNode
            @NotNull
            public GcRoot getGcRoot() {
                return this.gcRoot;
            }

            @Override // com.networkbench.agent.impl.kshark.internal.ReferencePathNode
            public long getObjectId() {
                return this.objectId;
            }
        }

        private RootNode() {
            super(null);
        }

        @NotNull
        public abstract GcRoot getGcRoot();

        public /* synthetic */ RootNode(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private ReferencePathNode() {
    }

    public abstract long getObjectId();

    public /* synthetic */ ReferencePathNode(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
