package com.chaoxing.mobile.robot.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class HelpEntity implements Parcelable {
    public static final Parcelable.Creator<HelpEntity> CREATOR = new C21791a();
    private String firstLevelTitle;
    private String imgUlr;
    private List<HelpSubTitleEntity> subTitle;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.robot.bean.HelpEntity$a */
    public class C21791a implements Parcelable.Creator<HelpEntity> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public HelpEntity createFromParcel(Parcel source) {
            return new HelpEntity(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public HelpEntity[] newArray(int size) {
            return new HelpEntity[size];
        }
    }

    public HelpEntity() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public HelpEntity(Parcel in2) {
        this.imgUlr = in2.readString();
        this.firstLevelTitle = in2.readString();
        in2.readList(this.subTitle, Thread.currentThread().getContextClassLoader());
    }

    public String getFirstLevelTitle() {
        return this.firstLevelTitle;
    }

    public String getImgUlr() {
        return this.imgUlr;
    }

    public List<HelpSubTitleEntity> getSubTitle() {
        return this.subTitle;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.imgUlr);
        dest.writeString(this.firstLevelTitle);
        dest.writeList(this.subTitle);
    }
}
