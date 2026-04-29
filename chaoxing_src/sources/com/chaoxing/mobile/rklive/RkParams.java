package com.chaoxing.mobile.rklive;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class RkParams implements Parcelable {
    public static final Parcelable.Creator<RkParams> CREATOR = new C21673a();
    public static final int PLAY_TYPE = 0;
    public static final int REPLAY_TYPE = 1;
    private String chapterId;
    private String courseId;
    private String liveId;
    private int playType;
    private String recordId;
    private String roomId;
    private RkShareParams share;
    private String title;
    private String userId;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rklive.RkParams$a */
    public class C21673a implements Parcelable.Creator<RkParams> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public RkParams createFromParcel(Parcel in2) {
            return new RkParams(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public RkParams[] newArray(int size) {
            return new RkParams[size];
        }
    }

    public RkParams() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public RkParams(Parcel in2) {
        this.title = in2.readString();
        this.userId = in2.readString();
        this.roomId = in2.readString();
        this.courseId = in2.readString();
        this.chapterId = in2.readString();
        this.playType = in2.readInt();
        this.share = (RkShareParams) in2.readParcelable(RkShareParams.class.getClassLoader());
        this.liveId = in2.readString();
        this.recordId = in2.readString();
    }

    public String getChapterId() {
        return this.chapterId;
    }

    public String getCourseId() {
        return this.courseId;
    }

    public String getLiveId() {
        return this.liveId;
    }

    public int getPlayType() {
        return this.playType;
    }

    public String getRecordId() {
        return this.recordId;
    }

    public String getRoomId() {
        return this.roomId;
    }

    public RkShareParams getShareParams() {
        return this.share;
    }

    public String getTitle() {
        return this.title;
    }

    public String getUserId() {
        return this.userId;
    }

    public void setChapterId(String chapterId) {
        this.chapterId = chapterId;
    }

    public void setCourseId(String courseId) {
        this.courseId = courseId;
    }

    public void setLiveId(String liveId) {
        this.liveId = liveId;
    }

    public void setPlayType(int playType) {
        this.playType = playType;
    }

    public void setRecordId(String recordId) {
        this.recordId = recordId;
    }

    public void setRoomId(String roomId) {
        this.roomId = roomId;
    }

    public void setShareParams(RkShareParams shareParams) {
        this.share = shareParams;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.title);
        dest.writeString(this.userId);
        dest.writeString(this.roomId);
        dest.writeString(this.courseId);
        dest.writeString(this.chapterId);
        dest.writeInt(this.playType);
        dest.writeParcelable(this.share, flags);
        dest.writeString(this.liveId);
        dest.writeString(this.recordId);
    }
}
