package com.chaoxing.mobile.robot.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class HelpSubTitleEntity implements Parcelable {
    public static final Parcelable.Creator<HelpSubTitleEntity> CREATOR = new C21792a();
    private String title;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.robot.bean.HelpSubTitleEntity$a */
    public class C21792a implements Parcelable.Creator<HelpSubTitleEntity> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public HelpSubTitleEntity createFromParcel(Parcel source) {
            return new HelpSubTitleEntity(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public HelpSubTitleEntity[] newArray(int size) {
            return new HelpSubTitleEntity[size];
        }
    }

    public HelpSubTitleEntity() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public HelpSubTitleEntity(Parcel in2) {
        this.title = in2.readString();
    }

    public String getTitle() {
        return this.title;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.title);
    }
}
