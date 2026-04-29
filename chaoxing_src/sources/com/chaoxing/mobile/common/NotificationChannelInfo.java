package com.chaoxing.mobile.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.chat.p217ui.search.ChatSearchBean;
import com.vivo.push.util.NotifyAdapterUtil;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class NotificationChannelInfo implements Parcelable {
    private String channelDescription;
    private String channelId;
    private String channelName;
    public static final NotificationChannelInfo CHANNEL_MESSAGE = new NotificationChannelInfo("CHANNEL_C5_MESSAGE", ChatSearchBean.SOURCE_NAME_MESSAGE, "聊天消息、通知站内信推送");
    public static final NotificationChannelInfo CHANNEL_VOICE_CALL = new NotificationChannelInfo("CHANNEL_F5_VOICE_CALL", "语音聊天邀请", "消息语音聊天");
    public static final NotificationChannelInfo CHANNEL_TODO = new NotificationChannelInfo("CHANNEL_H5_TODO", "待办提醒", "待办事项提醒");
    public static final NotificationChannelInfo CHANNEL_DEFAULT = new NotificationChannelInfo("CHANNEL_M5_DEFAULT", "其他通知", "课堂屏幕录制、录音、音频播放、在线课堂等");
    public static final NotificationChannelInfo CHANNEL_VPUSH = new NotificationChannelInfo(NotifyAdapterUtil.PRIMARY_CHANNEL, "推送通知", "消息推送等");
    public static final Parcelable.Creator<NotificationChannelInfo> CREATOR = new C10875a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.common.NotificationChannelInfo$a */
    public class C10875a implements Parcelable.Creator<NotificationChannelInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public NotificationChannelInfo createFromParcel(Parcel source) {
            return new NotificationChannelInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public NotificationChannelInfo[] newArray(int size) {
            return new NotificationChannelInfo[size];
        }
    }

    private NotificationChannelInfo(String channelId, String channelName, String channelDescription) {
        this.channelId = channelId;
        this.channelName = channelName;
        this.channelDescription = channelDescription;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getChannelDescription() {
        return this.channelDescription;
    }

    public String getChannelId() {
        return this.channelId;
    }

    public String getChannelName() {
        return this.channelName;
    }

    public void setChannelId(String channelId) {
        this.channelId = channelId;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.channelId);
        dest.writeString(this.channelName);
        dest.writeString(this.channelDescription);
    }

    public NotificationChannelInfo(Parcel in2) {
        this.channelId = in2.readString();
        this.channelName = in2.readString();
        this.channelDescription = in2.readString();
    }
}
