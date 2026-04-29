package com.chaoxing.mobile.webapp;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class BottomTool implements Parcelable {
    public static final Parcelable.Creator<BottomTool> CREATOR = new C22839a();
    private ToolInfo info;
    private String name;
    private String type;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum ToolType {
        courseware,
        teachPlan,
        homework,
        exam
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.BottomTool$a */
    public class C22839a implements Parcelable.Creator<BottomTool> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public BottomTool createFromParcel(Parcel in2) {
            return new BottomTool(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public BottomTool[] newArray(int size) {
            return new BottomTool[size];
        }
    }

    public BottomTool(Parcel in2) {
        this.name = in2.readString();
        this.type = in2.readString();
        this.info = (ToolInfo) in2.readParcelable(ToolInfo.class.getClassLoader());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ToolInfo getInfo() {
        return this.info;
    }

    public String getName() {
        return this.name;
    }

    public String getType() {
        return this.type;
    }

    public void setInfo(ToolInfo info) {
        this.info = info;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setType(String type) {
        this.type = type;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.name);
        dest.writeString(this.type);
        dest.writeParcelable(this.info, flags);
    }

    public BottomTool() {
    }
}
