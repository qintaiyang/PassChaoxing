package com.chaoxing.mobile.notify.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ButtonInfo implements Parcelable {
    public static final Parcelable.Creator<ButtonInfo> CREATOR = new C19023a();
    private int hasEdit;
    private int hasRetract;
    private int hasUnrad;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.bean.ButtonInfo$a */
    public class C19023a implements Parcelable.Creator<ButtonInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ButtonInfo createFromParcel(Parcel in2) {
            return new ButtonInfo(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ButtonInfo[] newArray(int size) {
            return new ButtonInfo[size];
        }
    }

    public ButtonInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ButtonInfo(Parcel in2) {
        this.hasEdit = in2.readInt();
        this.hasRetract = in2.readInt();
        this.hasUnrad = in2.readInt();
    }

    public int getHasEdit() {
        return this.hasEdit;
    }

    public int getHasRetract() {
        return this.hasRetract;
    }

    public int getHasUnrad() {
        return this.hasUnrad;
    }

    public void setHasEdit(int hasEdit) {
        this.hasEdit = hasEdit;
    }

    public void setHasRetract(int hasRetract) {
        this.hasRetract = hasRetract;
    }

    public void setHasUnrad(int hasUnrad) {
        this.hasUnrad = hasUnrad;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.hasEdit);
        dest.writeInt(this.hasRetract);
        dest.writeInt(this.hasUnrad);
    }
}
