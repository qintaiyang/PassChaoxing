package com.chaoxing.mobile.player.course.model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class TestOptionItem implements Parcelable {
    public static final Parcelable.Creator<TestOptionItem> CREATOR = new C20568a();
    private String description;
    private boolean isRight;
    private String name;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.model.TestOptionItem$a */
    public class C20568a implements Parcelable.Creator<TestOptionItem> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public TestOptionItem createFromParcel(Parcel in2) {
            return new TestOptionItem(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public TestOptionItem[] newArray(int size) {
            return new TestOptionItem[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getDescription() {
        return this.description;
    }

    public String getName() {
        return this.name;
    }

    public boolean isRight() {
        return this.isRight;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setRight(boolean right) {
        this.isRight = right;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeByte(this.isRight ? (byte) 1 : (byte) 0);
        parcel.writeString(this.name);
        parcel.writeString(this.description);
    }

    public TestOptionItem(Parcel in2) {
        boolean z11;
        if (in2.readByte() != 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        this.isRight = z11;
        this.name = in2.readString();
        this.description = in2.readString();
    }
}
