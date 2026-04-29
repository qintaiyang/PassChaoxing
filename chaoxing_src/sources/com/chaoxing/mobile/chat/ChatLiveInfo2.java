package com.chaoxing.mobile.chat;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.live.PullLinks;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ChatLiveInfo2 implements Parcelable {
    public static final Parcelable.Creator<ChatLiveInfo2> CREATOR = new C8531a();
    private String ViewerName;
    private int chatRoomId;
    private DownloadUrl downUrl;
    private String fileName;
    private String iconUrl;
    private String liveIntroduce;
    private int liveStatus;
    private String liveTitle;
    private int livestatus;
    private String objectId;
    private String pageNum;
    private String puid;
    private PullLinks pullUrl;
    private String pushUrl;
    private String streamName;
    private String thumb;
    private String userId;
    private String userName;
    private String vdoid;
    private int zhiboId;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class DownloadUrl implements Parcelable {
        public static final Parcelable.Creator<DownloadUrl> CREATOR = new C8530a();
        private String m3u8Url;
        private String mp4Url;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.chat.ChatLiveInfo2$DownloadUrl$a */
        public class C8530a implements Parcelable.Creator<DownloadUrl> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public DownloadUrl createFromParcel(Parcel source) {
                return new DownloadUrl(source);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public DownloadUrl[] newArray(int size) {
                return new DownloadUrl[size];
            }
        }

        public DownloadUrl() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public DownloadUrl(Parcel in2) {
            this.m3u8Url = in2.readString();
            this.mp4Url = in2.readString();
        }

        public String getM3u8Url() {
            return this.m3u8Url;
        }

        public String getMp4Url() {
            return this.mp4Url;
        }

        public void setM3u8Url(String m3u8Url) {
            this.m3u8Url = m3u8Url;
        }

        public void setMp4Url(String mp4Url) {
            this.mp4Url = mp4Url;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeString(this.m3u8Url);
            dest.writeString(this.mp4Url);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ChatLiveInfo2$a */
    public class C8531a implements Parcelable.Creator<ChatLiveInfo2> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ChatLiveInfo2 createFromParcel(Parcel source) {
            return new ChatLiveInfo2(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ChatLiveInfo2[] newArray(int size) {
            return new ChatLiveInfo2[size];
        }
    }

    public ChatLiveInfo2() {
        this.liveStatus = -1;
        this.chatRoomId = Integer.MIN_VALUE;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getChatRoomId() {
        return this.chatRoomId;
    }

    public DownloadUrl getDownUrl() {
        return this.downUrl;
    }

    public String getFileName() {
        return this.fileName;
    }

    public String getIconUrl() {
        return this.iconUrl;
    }

    public String getLiveIntroduce() {
        return this.liveIntroduce;
    }

    public int getLiveStatus() {
        return this.liveStatus;
    }

    public String getLiveTitle() {
        return this.liveTitle;
    }

    public int getLivestatus() {
        return this.livestatus;
    }

    public String getObjectId() {
        return this.objectId;
    }

    public String getPageNum() {
        return this.pageNum;
    }

    public String getPuid() {
        return this.puid;
    }

    public PullLinks getPullUrl() {
        return this.pullUrl;
    }

    public String getPushUrl() {
        return this.pushUrl;
    }

    public String getStreamName() {
        return this.streamName;
    }

    public String getThumb() {
        return this.thumb;
    }

    public String getUserId() {
        return this.userId;
    }

    public String getUserName() {
        return this.userName;
    }

    public String getVdoid() {
        return this.vdoid;
    }

    public String getViewerName() {
        return this.ViewerName;
    }

    public int getZhiboId() {
        return this.zhiboId;
    }

    public void setChatRoomId(int chatRoomId) {
        this.chatRoomId = chatRoomId;
    }

    public void setDownUrl(DownloadUrl downUrl) {
        this.downUrl = downUrl;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public void setIconUrl(String iconUrl) {
        this.iconUrl = iconUrl;
    }

    public void setLiveIntroduce(String liveIntroduce) {
        this.liveIntroduce = liveIntroduce;
    }

    public void setLiveStatus(int liveStatus) {
        this.liveStatus = liveStatus;
    }

    public void setLiveTitle(String liveTitle) {
        this.liveTitle = liveTitle;
    }

    public void setLivestatus(int livestatus) {
        this.livestatus = livestatus;
    }

    public void setObjectId(String objectId) {
        this.objectId = objectId;
    }

    public void setPageNum(String pageNum) {
        this.pageNum = pageNum;
    }

    public void setPuid(String puid) {
        this.puid = puid;
    }

    public void setPullUrl(PullLinks pullUrl) {
        this.pullUrl = pullUrl;
    }

    public void setPushUrl(String pushUrl) {
        this.pushUrl = pushUrl;
    }

    public void setStreamName(String streamName) {
        this.streamName = streamName;
    }

    public void setThumb(String thumb) {
        this.thumb = thumb;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public void setVdoid(String vdoid) {
        this.vdoid = vdoid;
    }

    public void setViewerName(String viewerName) {
        this.ViewerName = viewerName;
    }

    public void setZhiboId(int zhiboId) {
        this.zhiboId = zhiboId;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.liveStatus);
        dest.writeInt(this.zhiboId);
        dest.writeString(this.userId);
        dest.writeString(this.ViewerName);
        dest.writeString(this.iconUrl);
        dest.writeString(this.pushUrl);
        dest.writeString(this.streamName);
        dest.writeString(this.pageNum);
        dest.writeString(this.objectId);
        dest.writeString(this.fileName);
        dest.writeString(this.userName);
        dest.writeInt(this.livestatus);
        dest.writeString(this.thumb);
        dest.writeString(this.puid);
        dest.writeParcelable(this.pullUrl, flags);
        dest.writeParcelable(this.downUrl, flags);
        dest.writeInt(this.chatRoomId);
        dest.writeString(this.liveTitle);
        dest.writeString(this.liveIntroduce);
        dest.writeString(this.vdoid);
    }

    public ChatLiveInfo2(Parcel in2) {
        this.liveStatus = -1;
        this.chatRoomId = Integer.MIN_VALUE;
        this.liveStatus = in2.readInt();
        this.zhiboId = in2.readInt();
        this.userId = in2.readString();
        this.ViewerName = in2.readString();
        this.iconUrl = in2.readString();
        this.pushUrl = in2.readString();
        this.streamName = in2.readString();
        this.pageNum = in2.readString();
        this.objectId = in2.readString();
        this.fileName = in2.readString();
        this.userName = in2.readString();
        this.livestatus = in2.readInt();
        this.thumb = in2.readString();
        this.puid = in2.readString();
        this.pullUrl = (PullLinks) in2.readParcelable(PullLinks.class.getClassLoader());
        this.downUrl = (DownloadUrl) in2.readParcelable(DownloadUrl.class.getClassLoader());
        this.chatRoomId = in2.readInt();
        this.liveTitle = in2.readString();
        this.liveIntroduce = in2.readString();
        this.vdoid = in2.readString();
    }
}
