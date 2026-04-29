package com.chaoxing.mobile.rklive;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class Rk46LiveParams implements Parcelable {
    public static final Parcelable.Creator<Rk46LiveParams> CREATOR = new C21595a();
    private String anchor_desc;
    private String anchor_name;
    private String anchor_pwd;
    private String anchor_url;
    private String chapterId;
    private String courseId;
    private String created;
    private String duration;
    private String is_open;
    private String live_source;
    private String m3u8_record_url;
    private String offlineUrl;
    private String playback_url;
    private String poster_url;
    private String pull_hls;
    private String pull_rtmp;
    private String recordfile_url;
    private String room_type;
    private String roomid;
    private String start_time;
    private String state;
    private String stop_time;
    private String sub_roomid;
    private String thema_url;
    private String topic;
    private String viewer_url;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rklive.Rk46LiveParams$a */
    public class C21595a implements Parcelable.Creator<Rk46LiveParams> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Rk46LiveParams createFromParcel(Parcel source) {
            return new Rk46LiveParams(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Rk46LiveParams[] newArray(int size) {
            return new Rk46LiveParams[size];
        }
    }

    public Rk46LiveParams() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Rk46LiveParams(Parcel in2) {
        this.thema_url = in2.readString();
        this.stop_time = in2.readString();
        this.anchor_name = in2.readString();
        this.is_open = in2.readString();
        this.created = in2.readString();
        this.anchor_pwd = in2.readString();
        this.poster_url = in2.readString();
        this.pull_rtmp = in2.readString();
        this.roomid = in2.readString();
        this.duration = in2.readString();
        this.anchor_url = in2.readString();
        this.start_time = in2.readString();
        this.recordfile_url = in2.readString();
        this.live_source = in2.readString();
        this.pull_hls = in2.readString();
        this.sub_roomid = in2.readString();
        this.anchor_desc = in2.readString();
        this.viewer_url = in2.readString();
        this.topic = in2.readString();
        this.state = in2.readString();
        this.playback_url = in2.readString();
        this.m3u8_record_url = in2.readString();
        this.room_type = in2.readString();
        this.courseId = in2.readString();
        this.chapterId = in2.readString();
        this.offlineUrl = in2.readString();
    }

    public String getAnchor_desc() {
        return this.anchor_desc;
    }

    public String getAnchor_name() {
        return this.anchor_name;
    }

    public String getAnchor_pwd() {
        return this.anchor_pwd;
    }

    public String getAnchor_url() {
        return this.anchor_url;
    }

    public String getChapterId() {
        return this.chapterId;
    }

    public String getCourseId() {
        return this.courseId;
    }

    public String getCreated() {
        return this.created;
    }

    public String getDuration() {
        return this.duration;
    }

    public String getIs_open() {
        return this.is_open;
    }

    public String getLive_source() {
        return this.live_source;
    }

    public String getM3u8_record_url() {
        return this.m3u8_record_url;
    }

    public String getOfflineUrl() {
        return this.offlineUrl;
    }

    public String getPlayback_url() {
        return this.playback_url;
    }

    public String getPoster_url() {
        return this.poster_url;
    }

    public String getPull_hls() {
        return this.pull_hls;
    }

    public String getPull_rtmp() {
        return this.pull_rtmp;
    }

    public String getRecordfile_url() {
        return this.recordfile_url;
    }

    public String getRoom_type() {
        return this.room_type;
    }

    public String getRoomid() {
        return this.roomid;
    }

    public String getStart_time() {
        return this.start_time;
    }

    public String getState() {
        return this.state;
    }

    public String getStop_time() {
        return this.stop_time;
    }

    public String getSub_roomid() {
        return this.sub_roomid;
    }

    public String getTag() {
        return this.courseId + "_" + this.chapterId;
    }

    public String getThema_url() {
        return this.thema_url;
    }

    public String getTopic() {
        return this.topic;
    }

    public String getViewer_url() {
        return this.viewer_url;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.thema_url);
        dest.writeString(this.stop_time);
        dest.writeString(this.anchor_name);
        dest.writeString(this.is_open);
        dest.writeString(this.created);
        dest.writeString(this.anchor_pwd);
        dest.writeString(this.poster_url);
        dest.writeString(this.pull_rtmp);
        dest.writeString(this.roomid);
        dest.writeString(this.duration);
        dest.writeString(this.anchor_url);
        dest.writeString(this.start_time);
        dest.writeString(this.recordfile_url);
        dest.writeString(this.live_source);
        dest.writeString(this.pull_hls);
        dest.writeString(this.sub_roomid);
        dest.writeString(this.anchor_desc);
        dest.writeString(this.viewer_url);
        dest.writeString(this.topic);
        dest.writeString(this.state);
        dest.writeString(this.playback_url);
        dest.writeString(this.m3u8_record_url);
        dest.writeString(this.room_type);
        dest.writeString(this.courseId);
        dest.writeString(this.chapterId);
        dest.writeString(this.offlineUrl);
    }
}
