package com.chaoxing.mobile.resource;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class Card implements Parcelable {
    public static final Parcelable.Creator<Card> CREATOR = new C20777a();
    private int cardorder;

    /* renamed from: id */
    private int f76312id;
    private int knowledgeid;
    private String title;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.Card$a */
    public class C20777a implements Parcelable.Creator<Card> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Card createFromParcel(Parcel in2) {
            return new Card(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Card[] newArray(int size) {
            return new Card[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getCardorder() {
        return this.cardorder;
    }

    public int getId() {
        return this.f76312id;
    }

    public int getKnowledgeid() {
        return this.knowledgeid;
    }

    public String getTitle() {
        return this.title;
    }

    public void setCardorder(int cardorder) {
        this.cardorder = cardorder;
    }

    public void setId(int id2) {
        this.f76312id = id2;
    }

    public void setKnowledgeid(int knowledgeid) {
        this.knowledgeid = knowledgeid;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.knowledgeid);
        dest.writeInt(this.f76312id);
        dest.writeInt(this.cardorder);
        dest.writeString(this.title);
    }

    public Card(Parcel in2) {
        this.knowledgeid = in2.readInt();
        this.f76312id = in2.readInt();
        this.cardorder = in2.readInt();
        this.title = in2.readString();
    }
}
