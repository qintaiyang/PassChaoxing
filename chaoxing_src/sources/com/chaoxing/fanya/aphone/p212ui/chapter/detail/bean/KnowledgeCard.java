package com.chaoxing.fanya.aphone.p212ui.chapter.detail.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class KnowledgeCard implements Parcelable {
    public static final Parcelable.Creator<KnowledgeCard> CREATOR = new C6956a();
    public int cardorder;
    public String description;

    /* renamed from: id */
    public String f21930id;
    public String knowledgeTitile;
    public String knowledgeid;
    public int position;
    public String title;
    private int usetp;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.chapter.detail.bean.KnowledgeCard$a */
    public class C6956a implements Parcelable.Creator<KnowledgeCard> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public KnowledgeCard createFromParcel(Parcel in2) {
            return new KnowledgeCard(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public KnowledgeCard[] newArray(int size) {
            return new KnowledgeCard[size];
        }
    }

    public KnowledgeCard() {
        this.usetp = -1;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getCardorder() {
        return this.cardorder;
    }

    public String getDescription() {
        return this.description;
    }

    public String getId() {
        return this.f21930id;
    }

    public String getKnowledgeTitile() {
        return this.knowledgeTitile;
    }

    public String getKnowledgeid() {
        return this.knowledgeid;
    }

    public int getPosition() {
        return this.position;
    }

    public String getTitle() {
        return this.title;
    }

    public int getUsetp() {
        return this.usetp;
    }

    public void setCardorder(int cardorder) {
        this.cardorder = cardorder;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setId(String id2) {
        this.f21930id = id2;
    }

    public void setKnowledgeTitile(String knowledgeTitile) {
        this.knowledgeTitile = knowledgeTitile;
    }

    public void setKnowledgeid(String knowledgeid) {
        this.knowledgeid = knowledgeid;
    }

    public void setPosition(int position) {
        this.position = position;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setUsetp(int usetp) {
        this.usetp = usetp;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.f21930id);
        dest.writeString(this.knowledgeid);
        dest.writeString(this.title);
        dest.writeString(this.knowledgeTitile);
        dest.writeString(this.description);
        dest.writeInt(this.cardorder);
        dest.writeInt(this.position);
        dest.writeInt(this.usetp);
    }

    public KnowledgeCard(Parcel in2) {
        this.usetp = -1;
        this.f21930id = in2.readString();
        this.knowledgeid = in2.readString();
        this.title = in2.readString();
        this.knowledgeTitile = in2.readString();
        this.description = in2.readString();
        this.cardorder = in2.readInt();
        this.position = in2.readInt();
        this.usetp = in2.readInt();
    }
}
