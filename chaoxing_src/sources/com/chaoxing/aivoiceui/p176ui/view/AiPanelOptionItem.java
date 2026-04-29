package com.chaoxing.aivoiceui.p176ui.view;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiPanelOptionItem implements Parcelable {
    public static final Parcelable.Creator<AiPanelOptionItem> CREATOR = new C5615a();
    private int icon;

    /* renamed from: id */
    private int f17096id;
    private String title;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.view.AiPanelOptionItem$a */
    public class C5615a implements Parcelable.Creator<AiPanelOptionItem> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AiPanelOptionItem createFromParcel(Parcel parcel) {
            return new AiPanelOptionItem(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AiPanelOptionItem[] newArray(int i9) {
            return new AiPanelOptionItem[i9];
        }
    }

    public AiPanelOptionItem() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AiPanelOptionItem(String str) {
        this.title = str;
    }

    public int getIcon() {
        return this.icon;
    }

    public int getId() {
        return this.f17096id;
    }

    public String getTitle() {
        return this.title;
    }

    public void setIcon(int i9) {
        this.icon = i9;
    }

    public void setId(int i9) {
        this.f17096id = i9;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i9) {
        parcel.writeInt(this.f17096id);
        parcel.writeString(this.title);
        parcel.writeInt(this.icon);
    }

    public AiPanelOptionItem(Parcel parcel) {
        this.f17096id = parcel.readInt();
        this.title = parcel.readString();
        this.icon = parcel.readInt();
    }
}
