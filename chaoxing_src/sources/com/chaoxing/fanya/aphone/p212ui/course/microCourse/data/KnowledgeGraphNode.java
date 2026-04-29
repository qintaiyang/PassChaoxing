package com.chaoxing.fanya.aphone.p212ui.course.microCourse.data;

import android.os.Parcel;
import android.os.Parcelable;
import h70.InterfaceC33599g;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC33599g
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public final class KnowledgeGraphNode implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<KnowledgeGraphNode> CREATOR = new C7349a();
    private final int nextId;

    @NotNull
    private final String nextName;
    private final int preId;

    @NotNull
    private final String preName;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.microCourse.data.KnowledgeGraphNode$a */
    public static final class C7349a implements Parcelable.Creator<KnowledgeGraphNode> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final KnowledgeGraphNode createFromParcel(Parcel parcel) {
            C35645f0.m144276p(parcel, "parcel");
            return new KnowledgeGraphNode(parcel.readInt(), parcel.readString(), parcel.readInt(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final KnowledgeGraphNode[] newArray(int i11) {
            return new KnowledgeGraphNode[i11];
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KnowledgeGraphNode)) {
            return false;
        }
        KnowledgeGraphNode knowledgeGraphNode = (KnowledgeGraphNode) obj;
        return this.nextId == knowledgeGraphNode.nextId && C35645f0.m144267g(this.nextName, knowledgeGraphNode.nextName) && this.preId == knowledgeGraphNode.preId && C35645f0.m144267g(this.preName, knowledgeGraphNode.preName);
    }

    public KnowledgeGraphNode(int i11, @NotNull String nextName, int i12, @NotNull String preName) {
        C35645f0.m144276p(nextName, "nextName");
        C35645f0.m144276p(preName, "preName");
        this.nextId = i11;
        this.nextName = nextName;
        this.preId = i12;
        this.preName = preName;
    }

    public static /* synthetic */ KnowledgeGraphNode copy$default(KnowledgeGraphNode knowledgeGraphNode, int i11, String str, int i12, String str2, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i11 = knowledgeGraphNode.nextId;
        }
        if ((i13 & 2) != 0) {
            str = knowledgeGraphNode.nextName;
        }
        if ((i13 & 4) != 0) {
            i12 = knowledgeGraphNode.preId;
        }
        if ((i13 & 8) != 0) {
            str2 = knowledgeGraphNode.preName;
        }
        return knowledgeGraphNode.copy(i11, str, i12, str2);
    }

    public final int component1() {
        return this.nextId;
    }

    @NotNull
    public final String component2() {
        return this.nextName;
    }

    public final int component3() {
        return this.preId;
    }

    @NotNull
    public final String component4() {
        return this.preName;
    }

    @NotNull
    public final KnowledgeGraphNode copy(int i11, @NotNull String nextName, int i12, @NotNull String preName) {
        C35645f0.m144276p(nextName, "nextName");
        C35645f0.m144276p(preName, "preName");
        return new KnowledgeGraphNode(i11, nextName, i12, preName);
    }

    public final int getNextId() {
        return this.nextId;
    }

    @NotNull
    public final String getNextName() {
        return this.nextName;
    }

    public final int getPreId() {
        return this.preId;
    }

    @NotNull
    public final String getPreName() {
        return this.preName;
    }

    public int hashCode() {
        return (((((this.nextId * 31) + this.nextName.hashCode()) * 31) + this.preId) * 31) + this.preName.hashCode();
    }

    @NotNull
    public String toString() {
        return "KnowledgeGraphNode(nextId=" + this.nextId + ", nextName=" + this.nextName + ", preId=" + this.preId + ", preName=" + this.preName + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int i11) {
        C35645f0.m144276p(dest, "dest");
        dest.writeInt(this.nextId);
        dest.writeString(this.nextName);
        dest.writeInt(this.preId);
        dest.writeString(this.preName);
    }
}
