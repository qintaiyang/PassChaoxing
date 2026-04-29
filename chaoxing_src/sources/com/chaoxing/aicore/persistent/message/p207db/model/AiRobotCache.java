package com.chaoxing.aicore.persistent.message.p207db.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.Index;
import androidx.room.PrimaryKey;
import androidx.room.TypeConverters;
import com.chaoxing.aicore.find.bean.SourceConfig;
import p942s5.C40014x;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@TypeConverters({C40014x.class})
@Entity(indices = {@Index(unique = true, value = {"robot_id", "source"})}, tableName = "ai_robot_cache")
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiRobotCache implements Parcelable {
    public static final Parcelable.Creator<AiRobotCache> CREATOR = new C5798a();
    private String app_id;
    private String app_key;
    private long createTime;
    private String desc;
    private String icon;

    /* renamed from: id */
    @PrimaryKey(autoGenerate = true)
    private int f17057id;
    private String name;
    private String robot_id;
    private String source;
    private SourceConfig sourceConfig;
    private long updateTime;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.persistent.message.db.model.AiRobotCache$a */
    public class C5798a implements Parcelable.Creator<AiRobotCache> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AiRobotCache createFromParcel(Parcel in2) {
            return new AiRobotCache(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AiRobotCache[] newArray(int size) {
            return new AiRobotCache[size];
        }
    }

    public AiRobotCache() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AiRobotCache(Parcel in2) {
        this.f17057id = in2.readInt();
        this.app_id = in2.readString();
        this.app_key = in2.readString();
        this.robot_id = in2.readString();
        this.name = in2.readString();
        this.icon = in2.readString();
        this.desc = in2.readString();
        this.source = in2.readString();
        this.sourceConfig = (SourceConfig) in2.readParcelable(SourceConfig.class.getClassLoader());
        this.createTime = in2.readLong();
        this.updateTime = in2.readLong();
    }

    public String getApp_id() {
        return this.app_id;
    }

    public String getApp_key() {
        return this.app_key;
    }

    public long getCreateTime() {
        return this.createTime;
    }

    public String getDesc() {
        return this.desc;
    }

    public String getIcon() {
        return this.icon;
    }

    public int getId() {
        return this.f17057id;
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

    public long getUpdateTime() {
        return this.updateTime;
    }

    public void setApp_id(String app_id) {
        this.app_id = app_id;
    }

    public void setApp_key(String app_key) {
        this.app_key = app_key;
    }

    public void setCreateTime(long createTime) {
        this.createTime = createTime;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }

    public void setIcon(String icon) {
        this.icon = icon;
    }

    public void setId(int id2) {
        this.f17057id = id2;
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

    public void setUpdateTime(long updateTime) {
        this.updateTime = updateTime;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel dest, int flags) {
        dest.writeInt(this.f17057id);
        dest.writeString(this.app_id);
        dest.writeString(this.app_key);
        dest.writeString(this.robot_id);
        dest.writeString(this.name);
        dest.writeString(this.icon);
        dest.writeString(this.desc);
        dest.writeString(this.source);
        dest.writeParcelable(this.sourceConfig, flags);
        dest.writeLong(this.createTime);
        dest.writeLong(this.updateTime);
    }
}
