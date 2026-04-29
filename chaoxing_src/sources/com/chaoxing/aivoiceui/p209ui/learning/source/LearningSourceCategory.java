package com.chaoxing.aivoiceui.p209ui.learning.source;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class LearningSourceCategory implements Parcelable {
    public static final Parcelable.Creator<LearningSourceCategory> CREATOR = new C6118a();
    public static final String ID_LEARN = "learning_category_learn";
    public static final String ID_SPECIAL = "learning_category_special";
    private String categoryId;
    private String prompt;
    private String robotId;
    private String title;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.learning.source.LearningSourceCategory$a */
    public class C6118a implements Parcelable.Creator<LearningSourceCategory> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public LearningSourceCategory createFromParcel(Parcel parcel) {
            return new LearningSourceCategory(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public LearningSourceCategory[] newArray(int i11) {
            return new LearningSourceCategory[i11];
        }
    }

    public LearningSourceCategory() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public LearningSourceCategory(Parcel parcel) {
        this.robotId = parcel.readString();
        this.categoryId = parcel.readString();
        this.title = parcel.readString();
        this.prompt = parcel.readString();
    }

    public String getCategoryId() {
        return this.categoryId;
    }

    public String getPrompt() {
        return this.prompt;
    }

    public String getRobotId() {
        return this.robotId;
    }

    public String getTitle() {
        return this.title;
    }

    public void setCategoryId(String str) {
        this.categoryId = str;
    }

    public void setPrompt(String str) {
        this.prompt = str;
    }

    public void setRobotId(String str) {
        this.robotId = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.robotId);
        parcel.writeString(this.categoryId);
        parcel.writeString(this.title);
        parcel.writeString(this.prompt);
    }
}
