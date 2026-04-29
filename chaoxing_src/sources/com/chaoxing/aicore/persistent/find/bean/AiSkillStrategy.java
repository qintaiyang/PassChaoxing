package com.chaoxing.aicore.persistent.find.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiSkillStrategy implements Parcelable {
    public static final Parcelable.Creator<AiSkillStrategy> CREATOR = new C5764a();
    private String desc;
    private int sort;
    private String title;

    /* renamed from: top, reason: collision with root package name */
    private int f152663top;
    private String url;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.persistent.find.bean.AiSkillStrategy$a */
    public class C5764a implements Parcelable.Creator<AiSkillStrategy> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AiSkillStrategy createFromParcel(Parcel in2) {
            return new AiSkillStrategy(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AiSkillStrategy[] newArray(int size) {
            return new AiSkillStrategy[size];
        }
    }

    public AiSkillStrategy() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AiSkillStrategy(Parcel in2) {
        this.title = in2.readString();
        this.desc = in2.readString();
        this.url = in2.readString();
        this.f152663top = in2.readInt();
        this.sort = in2.readInt();
    }

    public String getDesc() {
        return this.desc;
    }

    public int getSort() {
        return this.sort;
    }

    public String getTitle() {
        return this.title;
    }

    public int getTop() {
        return this.f152663top;
    }

    public String getUrl() {
        return this.url;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }

    public void setSort(int sort) {
        this.sort = sort;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setTop(int top2) {
        this.f152663top = top2;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel dest, int flags) {
        dest.writeString(this.title);
        dest.writeString(this.desc);
        dest.writeString(this.url);
        dest.writeInt(this.f152663top);
        dest.writeInt(this.sort);
    }
}
