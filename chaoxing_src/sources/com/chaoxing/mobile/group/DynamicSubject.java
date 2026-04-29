package com.chaoxing.mobile.group;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class DynamicSubject implements Parcelable {
    public static final Parcelable.Creator<DynamicSubject> CREATOR = new C13507a();
    private List<TopicImage> imgs;
    private String magname;
    private String resLogo;
    private String resTitle;
    private String resUrl;
    private String summary;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.DynamicSubject$a */
    public class C13507a implements Parcelable.Creator<DynamicSubject> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public DynamicSubject createFromParcel(Parcel source) {
            return new DynamicSubject(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public DynamicSubject[] newArray(int size) {
            return new DynamicSubject[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public List<TopicImage> getImgs() {
        return this.imgs;
    }

    public String getMagname() {
        return this.magname;
    }

    public String getResLogo() {
        return this.resLogo;
    }

    public String getResTitle() {
        return this.resTitle;
    }

    public String getResUrl() {
        return this.resUrl;
    }

    public String getSummary() {
        return this.summary;
    }

    public void setImgs(List<TopicImage> imgs) {
        this.imgs = imgs;
    }

    public void setMagname(String magname) {
        this.magname = magname;
    }

    public void setResLogo(String resLogo) {
        this.resLogo = resLogo;
    }

    public void setResTitle(String resTitle) {
        this.resTitle = resTitle;
    }

    public void setResUrl(String resUrl) {
        this.resUrl = resUrl;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.resTitle);
        if (this.imgs == null) {
            this.imgs = new ArrayList();
        }
        dest.writeList(this.imgs);
        dest.writeString(this.resLogo);
        dest.writeString(this.magname);
        dest.writeString(this.summary);
        dest.writeString(this.resUrl);
    }

    public DynamicSubject(Parcel in2) {
        this.resTitle = in2.readString();
        ArrayList arrayList = new ArrayList();
        this.imgs = arrayList;
        in2.readList(arrayList, TopicImage.class.getClassLoader());
        this.resLogo = in2.readString();
        this.magname = in2.readString();
        this.summary = in2.readString();
        this.resUrl = in2.readString();
    }
}
