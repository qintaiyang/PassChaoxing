package com.chaoxing.mobile.group;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class DynamicTopic implements Parcelable {
    public static final Parcelable.Creator<DynamicTopic> CREATOR = new C13508a();
    private int circleId;
    private String circleName;
    private String content;
    private int createrId;
    private String createrName;

    /* renamed from: id */
    private int f46442id;
    private List<String> imgs;
    private String title;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.DynamicTopic$a */
    public class C13508a implements Parcelable.Creator<DynamicTopic> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public DynamicTopic createFromParcel(Parcel in2) {
            return new DynamicTopic(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public DynamicTopic[] newArray(int size) {
            return new DynamicTopic[size];
        }
    }

    public DynamicTopic() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public DynamicTopic(Parcel in2) {
        this.createrId = in2.readInt();
        this.createrName = in2.readString();
        this.f46442id = in2.readInt();
        this.title = in2.readString();
        this.content = in2.readString();
        this.imgs = in2.createStringArrayList();
        this.circleId = in2.readInt();
        this.circleName = in2.readString();
    }

    public int getCircleId() {
        return this.circleId;
    }

    public String getCircleName() {
        return this.circleName;
    }

    public String getContent() {
        return this.content;
    }

    public int getCreaterId() {
        return this.createrId;
    }

    public String getCreaterName() {
        return this.createrName;
    }

    public int getId() {
        return this.f46442id;
    }

    public List<String> getImgs() {
        return this.imgs;
    }

    public String getTitle() {
        return this.title;
    }

    public void setCircleId(int circleId) {
        this.circleId = circleId;
    }

    public void setCircleName(String circleName) {
        this.circleName = circleName;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setCreaterId(int createrId) {
        this.createrId = createrId;
    }

    public void setCreaterName(String createrName) {
        this.createrName = createrName;
    }

    public void setId(int id2) {
        this.f46442id = id2;
    }

    public void setImgs(List<String> imgs) {
        this.imgs = imgs;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.createrId);
        parcel.writeString(this.createrName);
        parcel.writeInt(this.f46442id);
        parcel.writeString(this.title);
        parcel.writeString(this.content);
        parcel.writeStringList(this.imgs);
        parcel.writeInt(this.circleId);
        parcel.writeString(this.circleName);
    }
}
