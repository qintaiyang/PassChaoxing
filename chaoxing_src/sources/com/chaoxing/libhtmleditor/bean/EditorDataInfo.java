package com.chaoxing.libhtmleditor.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.Serializable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class EditorDataInfo implements Parcelable {
    public static final Parcelable.Creator<EditorDataInfo> CREATOR = new C7668a();
    private Card card;

    /* renamed from: id */
    private String f24862id;
    private String name;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class Card implements Serializable {
        private List<CardList> data;

        public Card() {
        }

        public List<CardList> getData() {
            return this.data;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class CardList implements Serializable {
        private String cardorder;
        private String description;

        /* renamed from: id */
        private String f24863id;

        public CardList() {
        }

        public String getCardorder() {
            return this.cardorder;
        }

        public String getDescription() {
            return this.description;
        }

        public String getId() {
            return this.f24863id;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.bean.EditorDataInfo$a */
    public class C7668a implements Parcelable.Creator<EditorDataInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public EditorDataInfo createFromParcel(Parcel parcel) {
            return new EditorDataInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public EditorDataInfo[] newArray(int i11) {
            return new EditorDataInfo[i11];
        }
    }

    public EditorDataInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public EditorDataInfo(Parcel parcel) {
        this.card = (Card) parcel.readSerializable();
        this.name = parcel.readString();
        this.f24862id = parcel.readString();
    }

    public Card getCard() {
        return this.card;
    }

    public String getId() {
        return this.f24862id;
    }

    public String getName() {
        return this.name;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeSerializable(this.card);
        parcel.writeString(this.name);
        parcel.writeString(this.f24862id);
    }
}
