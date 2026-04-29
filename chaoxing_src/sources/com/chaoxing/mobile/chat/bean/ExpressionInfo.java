package com.chaoxing.mobile.chat.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ExpressionInfo implements Parcelable {
    public static final Parcelable.Creator<ExpressionInfo> CREATOR = new C8581a();
    private String description;
    private int itemResId;
    private int resId;
    private String resName;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.bean.ExpressionInfo$a */
    public class C8581a implements Parcelable.Creator<ExpressionInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ExpressionInfo createFromParcel(Parcel source) {
            return new ExpressionInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ExpressionInfo[] newArray(int size) {
            return new ExpressionInfo[size];
        }
    }

    public ExpressionInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ExpressionInfo(Parcel in2) {
        this.itemResId = in2.readInt();
        this.resId = in2.readInt();
        this.resName = in2.readString();
        this.description = in2.readString();
    }

    public String getDescription() {
        return this.description;
    }

    public int getItemResId() {
        return this.itemResId;
    }

    public int getResId() {
        return this.resId;
    }

    public String getResName() {
        return this.resName;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setItemResId(int itemResId) {
        this.itemResId = itemResId;
    }

    public void setResId(int resId) {
        this.resId = resId;
    }

    public void setResName(String resName) {
        this.resName = resName;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.itemResId);
        dest.writeInt(this.resId);
        dest.writeString(this.resName);
        dest.writeString(this.description);
    }
}
