package com.networkbench.agent.impl.kshark;

import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class LibraryLeakReferenceMatcher extends ReferenceMatcher {

    @NotNull
    private final String description;

    @NotNull
    private final ReferencePattern pattern;

    @NotNull
    private final InterfaceC39210l<HeapGraph, Boolean> patternApplies;

    public /* synthetic */ LibraryLeakReferenceMatcher(ReferencePattern referencePattern, String str, InterfaceC39210l interfaceC39210l, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(referencePattern, (i11 & 2) != 0 ? "" : str, (i11 & 4) != 0 ? new InterfaceC39210l<HeapGraph, Boolean>() { // from class: com.networkbench.agent.impl.kshark.LibraryLeakReferenceMatcher.1
            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final boolean invoke2(@NotNull HeapGraph it) {
                C35645f0.m144277q(it, "it");
                return true;
            }

            @Override // q50.InterfaceC39210l
            public /* bridge */ /* synthetic */ Boolean invoke(HeapGraph heapGraph) {
                return Boolean.valueOf(invoke2(heapGraph));
            }
        } : interfaceC39210l);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LibraryLeakReferenceMatcher copy$default(LibraryLeakReferenceMatcher libraryLeakReferenceMatcher, ReferencePattern referencePattern, String str, InterfaceC39210l interfaceC39210l, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            referencePattern = libraryLeakReferenceMatcher.getPattern();
        }
        if ((i11 & 2) != 0) {
            str = libraryLeakReferenceMatcher.description;
        }
        if ((i11 & 4) != 0) {
            interfaceC39210l = libraryLeakReferenceMatcher.patternApplies;
        }
        return libraryLeakReferenceMatcher.copy(referencePattern, str, interfaceC39210l);
    }

    @NotNull
    public final String component2() {
        return this.description;
    }

    @NotNull
    public final InterfaceC39210l<HeapGraph, Boolean> component3() {
        return this.patternApplies;
    }

    @NotNull
    public final LibraryLeakReferenceMatcher copy(@NotNull ReferencePattern pattern, @NotNull String description, @NotNull InterfaceC39210l<? super HeapGraph, Boolean> patternApplies) {
        C35645f0.m144277q(pattern, "pattern");
        C35645f0.m144277q(description, "description");
        C35645f0.m144277q(patternApplies, "patternApplies");
        return new LibraryLeakReferenceMatcher(pattern, description, patternApplies);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LibraryLeakReferenceMatcher)) {
            return false;
        }
        LibraryLeakReferenceMatcher libraryLeakReferenceMatcher = (LibraryLeakReferenceMatcher) obj;
        return C35645f0.m144267g(getPattern(), libraryLeakReferenceMatcher.getPattern()) && C35645f0.m144267g(this.description, libraryLeakReferenceMatcher.description) && C35645f0.m144267g(this.patternApplies, libraryLeakReferenceMatcher.patternApplies);
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    @Override // com.networkbench.agent.impl.kshark.ReferenceMatcher
    @NotNull
    public ReferencePattern getPattern() {
        return this.pattern;
    }

    @NotNull
    public final InterfaceC39210l<HeapGraph, Boolean> getPatternApplies() {
        return this.patternApplies;
    }

    @NotNull
    public String toString() {
        return "library leak: " + getPattern();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public LibraryLeakReferenceMatcher(@NotNull ReferencePattern pattern, @NotNull String description, @NotNull InterfaceC39210l<? super HeapGraph, Boolean> patternApplies) {
        super(null);
        C35645f0.m144277q(pattern, "pattern");
        C35645f0.m144277q(description, "description");
        C35645f0.m144277q(patternApplies, "patternApplies");
        this.pattern = pattern;
        this.description = description;
        this.patternApplies = patternApplies;
    }

    @NotNull
    public final ReferencePattern component1() {
        return getPattern();
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        ReferencePattern pattern = getPattern();
        int iHashCode3 = 0;
        if (pattern != null) {
            iHashCode = pattern.hashCode();
        } else {
            iHashCode = 0;
        }
        int i11 = iHashCode * 31;
        String str = this.description;
        if (str != null) {
            iHashCode2 = str.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i12 = (i11 + iHashCode2) * 31;
        InterfaceC39210l<HeapGraph, Boolean> interfaceC39210l = this.patternApplies;
        if (interfaceC39210l != null) {
            iHashCode3 = interfaceC39210l.hashCode();
        }
        return i12 + iHashCode3;
    }
}
