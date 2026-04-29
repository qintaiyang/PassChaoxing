package com.chaoxing.mobile.robot.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ResultEntity implements Parcelable {
    public static final Parcelable.Creator<ResultEntity> CREATOR = new C21795a();
    private List<ButtonEntity> buttonList;
    private List<ContentEntity> data;
    private String dataType;
    private int expressionType;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.robot.bean.ResultEntity$a */
    public class C21795a implements Parcelable.Creator<ResultEntity> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ResultEntity createFromParcel(Parcel source) {
            return new ResultEntity(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ResultEntity[] newArray(int size) {
            return new ResultEntity[size];
        }
    }

    public ResultEntity() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ResultEntity(Parcel in2) {
        this.expressionType = in2.readInt();
        this.dataType = in2.readString();
        in2.readList(this.buttonList, Thread.currentThread().getContextClassLoader());
        in2.readList(this.data, Thread.currentThread().getContextClassLoader());
    }

    public List<ButtonEntity> getButtonList() {
        return this.buttonList;
    }

    public List<ContentEntity> getData() {
        return this.data;
    }

    public String getDataType() {
        return this.dataType;
    }

    public int getExpressionType() {
        return this.expressionType;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.expressionType);
        dest.writeString(this.dataType);
        dest.writeList(this.buttonList);
        dest.writeList(this.data);
    }
}
