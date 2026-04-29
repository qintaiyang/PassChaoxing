package com.chaoxing.aicore.find.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class FindAgent implements Parcelable {
    public static final Parcelable.Creator<FindAgent> CREATOR = new C5754a();
    private String app_id;
    private String app_key;
    private String desc;
    private String icon;
    private String name;
    private String robot_id;
    private String source;
    private SourceConfig sourceConfig;
    private String uniqueId;
    private boolean upload;
    private String visitUrl;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.find.bean.FindAgent$a */
    public class C5754a implements Parcelable.Creator<FindAgent> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public FindAgent createFromParcel(Parcel in2) {
            return new FindAgent(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public FindAgent[] newArray(int size) {
            return new FindAgent[size];
        }
    }

    public FindAgent() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public FindAgent(Parcel in2) {
        this.uniqueId = in2.readString();
        this.app_id = in2.readString();
        this.app_key = in2.readString();
        this.robot_id = in2.readString();
        this.name = in2.readString();
        this.icon = in2.readString();
        this.desc = in2.readString();
        this.source = in2.readString();
        this.visitUrl = in2.readString();
        this.upload = in2.readByte() != 0;
        this.sourceConfig = (SourceConfig) in2.readParcelable(SourceConfig.class.getClassLoader());
    }

    public String getApp_id() {
        return this.app_id;
    }

    public String getApp_key() {
        return this.app_key;
    }

    public String getDesc() {
        return this.desc;
    }

    public String getIcon() {
        return this.icon;
    }

    public String getName() {
        return this.name;
    }

    public String getRobot_id() {
        return this.robot_id;
    }

    public String getSource() {
        return this.source;
    }

    public SourceConfig getSourceConfig() {
        return this.sourceConfig;
    }

    public String getUniqueId() {
        return this.uniqueId;
    }

    public String getVisitUrl() {
        return this.visitUrl;
    }

    public boolean isUpload() {
        return this.upload;
    }

    public void setApp_id(String app_id) {
        this.app_id = app_id;
    }

    public void setApp_key(String app_key) {
        this.app_key = app_key;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }

    public void setIcon(String icon) {
        this.icon = icon;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setRobot_id(String robot_id) {
        this.robot_id = robot_id;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public void setSourceConfig(SourceConfig sourceConfig) {
        this.sourceConfig = sourceConfig;
    }

    public void setUniqueId(String uniqueId) {
        this.uniqueId = uniqueId;
    }

    public void setUpload(boolean upload) {
        this.upload = upload;
    }

    public void setVisitUrl(String visitUrl) {
        this.visitUrl = visitUrl;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i11) {
        parcel.writeString(this.uniqueId);
        parcel.writeString(this.app_id);
        parcel.writeString(this.app_key);
        parcel.writeString(this.robot_id);
        parcel.writeString(this.name);
        parcel.writeString(this.icon);
        parcel.writeString(this.desc);
        parcel.writeString(this.source);
        parcel.writeString(this.visitUrl);
        parcel.writeByte(this.upload ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.sourceConfig, i11);
    }
}
