package com.chaoxing.mobile.attachment.model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AttNoteBook implements Parcelable {
    public static final Parcelable.Creator<AttNoteBook> CREATOR = new C8318a();
    private String authorName;
    private int category;
    private String cid;
    private String createrPuid;
    private String introduce;
    private String logo;
    private String name;
    private int openedState;
    private String pcid;
    private boolean showIcon;

    /* renamed from: top, reason: collision with root package name */
    private int f152667top;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attachment.model.AttNoteBook$a */
    public class C8318a implements Parcelable.Creator<AttNoteBook> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AttNoteBook createFromParcel(Parcel parcel) {
            return new AttNoteBook(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AttNoteBook[] newArray(int i11) {
            return new AttNoteBook[i11];
        }
    }

    public AttNoteBook() {
        this.openedState = 0;
        this.f152667top = 0;
        this.showIcon = true;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getAuthorName() {
        return this.authorName;
    }

    public int getCategory() {
        return this.category;
    }

    public String getCid() {
        return this.cid;
    }

    public String getCreaterPuid() {
        return this.createrPuid;
    }

    public String getIntroduce() {
        return this.introduce;
    }

    public String getLogo() {
        return this.logo;
    }

    public String getName() {
        return this.name;
    }

    public int getOpenedState() {
        return this.openedState;
    }

    public String getPcid() {
        return this.pcid;
    }

    public int getTop() {
        return this.f152667top;
    }

    public boolean isShowIcon() {
        return this.showIcon;
    }

    public void setAuthorName(String str) {
        this.authorName = str;
    }

    public void setCategory(int i11) {
        this.category = i11;
    }

    public void setCid(String str) {
        this.cid = str;
    }

    public void setCreaterPuid(String str) {
        this.createrPuid = str;
    }

    public void setIntroduce(String str) {
        this.introduce = str;
    }

    public void setLogo(String str) {
        this.logo = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setOpenedState(int i11) {
        this.openedState = i11;
    }

    public void setPcid(String str) {
        this.pcid = str;
    }

    public void setShowIcon(boolean z11) {
        this.showIcon = z11;
    }

    public void setTop(int i11) {
        this.f152667top = i11;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.cid);
        parcel.writeString(this.pcid);
        parcel.writeString(this.name);
        parcel.writeString(this.introduce);
        parcel.writeInt(this.openedState);
        parcel.writeInt(this.f152667top);
        parcel.writeString(this.createrPuid);
        parcel.writeByte(this.showIcon ? (byte) 1 : (byte) 0);
        parcel.writeString(this.logo);
        parcel.writeInt(this.category);
        parcel.writeString(this.authorName);
    }

    public AttNoteBook(Parcel parcel) {
        this.openedState = 0;
        this.f152667top = 0;
        this.showIcon = true;
        this.cid = parcel.readString();
        this.pcid = parcel.readString();
        this.name = parcel.readString();
        this.introduce = parcel.readString();
        this.openedState = parcel.readInt();
        this.f152667top = parcel.readInt();
        this.createrPuid = parcel.readString();
        this.showIcon = parcel.readByte() != 0;
        this.logo = parcel.readString();
        this.category = parcel.readInt();
        this.authorName = parcel.readString();
    }
}
