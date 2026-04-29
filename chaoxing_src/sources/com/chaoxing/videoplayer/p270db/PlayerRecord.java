package com.chaoxing.videoplayer.p270db;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import ht.C33688c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Entity(primaryKeys = {C33688c.d.f128909b, "ext_id", "puid"}, tableName = "record_video")
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class PlayerRecord implements Parcelable {
    public static final Parcelable.Creator<PlayerRecord> CREATOR = new C24977a();
    private long duration;

    @NonNull
    @ColumnInfo(name = "ext_id")
    private String extId;
    private String extract;

    @ColumnInfo(name = "insert_time")
    private long insertTime;

    @ColumnInfo(name = "playing_time")
    private long playingTime;

    @NonNull
    private String puid;

    @NonNull
    @ColumnInfo(name = C33688c.d.f128909b)
    private String videoId;

    @ColumnInfo(name = C33688c.d.f128910c)
    private String videoName;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.videoplayer.db.PlayerRecord$a */
    public class C24977a implements Parcelable.Creator<PlayerRecord> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PlayerRecord createFromParcel(Parcel in2) {
            return new PlayerRecord(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public PlayerRecord[] newArray(int size) {
            return new PlayerRecord[size];
        }
    }

    public PlayerRecord() {
        this.extId = "";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public long getDuration() {
        return this.duration;
    }

    public String getExtId() {
        return this.extId;
    }

    public String getExtract() {
        return this.extract;
    }

    public long getInsertTime() {
        return this.insertTime;
    }

    public long getPlayingTime() {
        return this.playingTime;
    }

    public String getPuid() {
        return this.puid;
    }

    public String getVideoId() {
        return this.videoId;
    }

    public String getVideoName() {
        return this.videoName;
    }

    public void setDuration(long duration) {
        this.duration = duration;
    }

    public void setExtId(String extId) {
        this.extId = extId;
    }

    public void setExtract(String extract) {
        this.extract = extract;
    }

    public void setInsertTime(long insertTime) {
        this.insertTime = insertTime;
    }

    public void setPlayingTime(long playingTime) {
        this.playingTime = playingTime;
    }

    public void setPuid(String puid) {
        this.puid = puid;
    }

    public void setVideoId(String videoId) {
        this.videoId = videoId;
    }

    public void setVideoName(String videoName) {
        this.videoName = videoName;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.videoId);
        dest.writeString(this.extId);
        dest.writeString(this.puid);
        dest.writeString(this.videoName);
        dest.writeLong(this.duration);
        dest.writeLong(this.playingTime);
        dest.writeLong(this.insertTime);
        dest.writeString(this.extract);
    }

    public PlayerRecord(Parcel in2) {
        this.extId = "";
        this.videoId = in2.readString();
        this.extId = in2.readString();
        this.puid = in2.readString();
        this.videoName = in2.readString();
        this.duration = in2.readLong();
        this.playingTime = in2.readLong();
        this.insertTime = in2.readLong();
        this.extract = in2.readString();
    }
}
