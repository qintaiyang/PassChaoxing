package com.chaoxing.fanya.common.model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class SearchKnowledge implements Parcelable {
    public static final Parcelable.Creator<SearchKnowledge> CREATOR = new C7419a();

    /* renamed from: id */
    private String f23569id;
    private int layer;
    private String name;
    private int status;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.common.model.SearchKnowledge$a */
    public class C7419a implements Parcelable.Creator<SearchKnowledge> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public SearchKnowledge createFromParcel(Parcel source) {
            return new SearchKnowledge(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public SearchKnowledge[] newArray(int size) {
            return new SearchKnowledge[size];
        }
    }

    public SearchKnowledge() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public SearchKnowledge(Parcel in2) {
        this.f23569id = in2.readString();
        this.status = in2.readInt();
        this.name = in2.readString();
        this.layer = in2.readInt();
    }

    public String getId() {
        return this.f23569id;
    }

    public int getLayer() {
        return this.layer;
    }

    public String getName() {
        return this.name;
    }

    public int getStatus() {
        return this.status;
    }

    public void setId(String id2) {
        this.f23569id = id2;
    }

    public void setLayer(int layer) {
        this.layer = layer;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.f23569id);
        dest.writeInt(this.status);
        dest.writeString(this.name);
        dest.writeInt(this.layer);
    }
}
