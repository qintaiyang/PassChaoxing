package com.chaoxing.mobile.clouddisk.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CategoryOption implements Parcelable {
    public static final Parcelable.Creator<CategoryOption> CREATOR = new C10301a();
    private int groupId;
    private int icon;
    private int optionId;
    private String title;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.bean.CategoryOption$a */
    public class C10301a implements Parcelable.Creator<CategoryOption> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CategoryOption createFromParcel(Parcel in2) {
            return new CategoryOption(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CategoryOption[] newArray(int size) {
            return new CategoryOption[size];
        }
    }

    public CategoryOption() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public CategoryOption(Parcel in2) {
        this.optionId = in2.readInt();
        this.title = in2.readString();
        this.icon = in2.readInt();
        this.groupId = in2.readInt();
    }

    public int getGroupId() {
        return this.groupId;
    }

    public int getIcon() {
        return this.icon;
    }

    public int getOptionId() {
        return this.optionId;
    }

    public String getTitle() {
        return this.title;
    }

    public void setGroupId(int groupId) {
        this.groupId = groupId;
    }

    public void setIcon(int icon) {
        this.icon = icon;
    }

    public void setOptionId(int optionId) {
        this.optionId = optionId;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.optionId);
        dest.writeString(this.title);
        dest.writeInt(this.icon);
        dest.writeInt(this.groupId);
    }
}
