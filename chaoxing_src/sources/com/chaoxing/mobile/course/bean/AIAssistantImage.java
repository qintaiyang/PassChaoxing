package com.chaoxing.mobile.course.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class AIAssistantImage implements Parcelable {
    public static final Parcelable.Creator<AIAssistantImage> CREATOR = new C11517a();
    private String buttonImg;
    private int height;

    /* renamed from: id */
    private String f39528id;
    private int offsetBottom;
    private int offsetRight;
    private String robotId;
    private String unitId;
    private int width;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.bean.AIAssistantImage$a */
    public class C11517a implements Parcelable.Creator<AIAssistantImage> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AIAssistantImage createFromParcel(Parcel in2) {
            return new AIAssistantImage(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AIAssistantImage[] newArray(int size) {
            return new AIAssistantImage[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getButtonImg() {
        return this.buttonImg;
    }

    public int getHeight() {
        return this.height;
    }

    public String getId() {
        return this.f39528id;
    }

    public int getOffsetBottom() {
        return this.offsetBottom;
    }

    public int getOffsetRight() {
        return this.offsetRight;
    }

    public String getRobotId() {
        return this.robotId;
    }

    public String getUnitId() {
        return this.unitId;
    }

    public int getWidth() {
        return this.width;
    }

    public void setButtonImg(String buttonImg) {
        this.buttonImg = buttonImg;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public void setId(String id2) {
        this.f39528id = id2;
    }

    public void setOffsetBottom(int offsetBottom) {
        this.offsetBottom = offsetBottom;
    }

    public void setOffsetRight(int offsetRight) {
        this.offsetRight = offsetRight;
    }

    public void setRobotId(String robotId) {
        this.robotId = robotId;
    }

    public void setUnitId(String unitId) {
        this.unitId = unitId;
    }

    public void setWidth(int width) {
        this.width = width;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.f39528id);
        dest.writeInt(this.offsetRight);
        dest.writeInt(this.offsetBottom);
        dest.writeInt(this.width);
        dest.writeInt(this.height);
        dest.writeString(this.buttonImg);
        dest.writeString(this.robotId);
        dest.writeString(this.unitId);
    }

    public AIAssistantImage(Parcel in2) {
        this.f39528id = in2.readString();
        this.offsetRight = in2.readInt();
        this.offsetBottom = in2.readInt();
        this.width = in2.readInt();
        this.height = in2.readInt();
        this.buttonImg = in2.readString();
        this.robotId = in2.readString();
        this.unitId = in2.readString();
    }
}
