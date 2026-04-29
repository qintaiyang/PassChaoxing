package com.chaoxing.mobile.resource;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class Chapter implements Parcelable {
    public static final Parcelable.Creator<Chapter> CREATOR = new C20779a();
    private CardData card;

    /* renamed from: id */
    private int f76313id;
    private int indexorder;
    private String label;
    private int layer;
    private String name;
    private int parentnodeid;
    private String status;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.Chapter$a */
    public class C20779a implements Parcelable.Creator<Chapter> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Chapter createFromParcel(Parcel in2) {
            return new Chapter(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Chapter[] newArray(int size) {
            return new Chapter[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public CardData getCard() {
        return this.card;
    }

    public int getId() {
        return this.f76313id;
    }

    public int getIndexorder() {
        return this.indexorder;
    }

    public String getLabel() {
        return this.label;
    }

    public int getLayer() {
        return this.layer;
    }

    public String getName() {
        return this.name;
    }

    public int getParentnodeid() {
        return this.parentnodeid;
    }

    public String getStatus() {
        return this.status;
    }

    public void setCard(CardData card) {
        this.card = card;
    }

    public void setId(int id2) {
        this.f76313id = id2;
    }

    public void setIndexorder(int indexorder) {
        this.indexorder = indexorder;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public void setLayer(int layer) {
        this.layer = layer;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setParentnodeid(int parentnodeid) {
        this.parentnodeid = parentnodeid;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.indexorder);
        dest.writeString(this.name);
        dest.writeInt(this.f76313id);
        dest.writeString(this.label);
        dest.writeInt(this.layer);
        dest.writeParcelable(this.card, flags);
        dest.writeInt(this.parentnodeid);
        dest.writeString(this.status);
    }

    public Chapter(Parcel in2) {
        this.indexorder = in2.readInt();
        this.name = in2.readString();
        this.f76313id = in2.readInt();
        this.label = in2.readString();
        this.layer = in2.readInt();
        this.card = (CardData) in2.readParcelable(CardData.class.getClassLoader());
        this.parentnodeid = in2.readInt();
        this.status = in2.readString();
    }
}
