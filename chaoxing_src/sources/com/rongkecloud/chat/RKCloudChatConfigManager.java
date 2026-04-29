package com.rongkecloud.chat;

import android.content.Context;
import android.text.TextUtils;
import com.rongkecloud.chat.impl.RKCloudChatMessageManagerImpl;
import com.rongkecloud.chat.util.ChatConfig;
import com.rongkecloud.sdkbase.RKCloud;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class RKCloudChatConfigManager {
    public static final String NEWMSG_NOTICE_MSGCONTENT = "chat.newmsg.notice.msgcontent";
    public static final String NEWMSG_NOTICE_SOUND = "chat.newmsg.notice.sound";
    public static final String NEWMSG_NOTICE_SOUND_URI = "chat.newmsg.notice.sound.uri";
    public static final String NEWMSG_NOTICE_VIBRATION = "chat.newmsg.notice.vibration";
    public static final int NEWMSG_NOTIFY_CLOSE = 0;
    public static final int NEWMSG_NOTIFY_OPEN = 1;
    public static final String NEWMSG_SHOW_IN_NOTIFICATIONBAR = "chat.newmsg.notice.enable";
    private static final String PLAY_AUDIOMMS_IN_EARPHONE = "chat.play.audiomsg.in.earphone";
    private static final String SYNC_MY_GROUPS_LASTTIME = "sync.mygroups.lasttime";
    private static ChatConfig mConfig;
    private static RKCloudChatConfigManager mInstance;
    private static String mLastUserAccount;
    private Context mContext;

    public static RKCloudChatConfigManager getInstance(Context context) {
        if (mInstance == null) {
            mInstance = new RKCloudChatConfigManager(context);
        } else if (!TextUtils.isEmpty(RKCloud.getUserName()) && !RKCloud.getUserName().equalsIgnoreCase(mLastUserAccount)) {
            mInstance = new RKCloudChatConfigManager(context);
        }
        return mInstance;
    }

    public static void unInit() {
        ChatConfig chatConfig = mConfig;
        if (chatConfig != null) {
            chatConfig.remove(SYNC_MY_GROUPS_LASTTIME);
            mConfig.remove(NEWMSG_SHOW_IN_NOTIFICATIONBAR);
            mConfig.remove(NEWMSG_NOTICE_SOUND);
            mConfig.remove(NEWMSG_NOTICE_SOUND_URI);
            mConfig.remove(NEWMSG_NOTICE_VIBRATION);
            mConfig.remove(NEWMSG_NOTICE_MSGCONTENT);
        }
        mLastUserAccount = "";
    }

    public boolean getBoolean(String str) {
        return mConfig.getBoolean(str, true);
    }

    public boolean getCustomBooleanValue(String str) {
        if (mConfig == null || TextUtils.isEmpty(str)) {
            return false;
        }
        return mConfig.getBoolean(str, false);
    }

    public float getCustomFloatValue(String str) {
        if (mConfig == null || TextUtils.isEmpty(str)) {
            return 0.0f;
        }
        return mConfig.getFloat(str, 0.0f);
    }

    public int getCustomIntValue(String str) {
        if (mConfig == null || TextUtils.isEmpty(str)) {
            return 0;
        }
        return mConfig.getInt(str, 0);
    }

    public long getCustomLongValue(String str) {
        if (mConfig == null || TextUtils.isEmpty(str)) {
            return 0L;
        }
        return mConfig.getLong(str, 0L);
    }

    public String getCustomStringValue(String str) {
        if (mConfig == null || TextUtils.isEmpty(str)) {
            return null;
        }
        return mConfig.getString(str, null);
    }

    public String getString(String str) {
        return mConfig.getString(str, "");
    }

    public long getSyncMyGroupsLastTime() {
        ChatConfig chatConfig = mConfig;
        if (chatConfig == null) {
            return 0L;
        }
        return chatConfig.getLong(SYNC_MY_GROUPS_LASTTIME, 0L);
    }

    public boolean getVoicePlayModel() {
        ChatConfig chatConfig = mConfig;
        if (chatConfig == null) {
            return true;
        }
        return chatConfig.getBoolean(PLAY_AUDIOMMS_IN_EARPHONE, true);
    }

    public void setBoolean(String str, boolean z11) {
        if (NEWMSG_SHOW_IN_NOTIFICATIONBAR.equals(str)) {
            RKCloudChatMessageManagerImpl.getInstance().setMsgRemind(z11, getBoolean(NEWMSG_NOTICE_MSGCONTENT), getBoolean(NEWMSG_NOTICE_SOUND), getBoolean(NEWMSG_NOTICE_VIBRATION), getString(NEWMSG_NOTICE_SOUND_URI));
            return;
        }
        if (NEWMSG_NOTICE_MSGCONTENT.equals(str)) {
            RKCloudChatMessageManagerImpl.getInstance().setMsgRemind(getBoolean(NEWMSG_SHOW_IN_NOTIFICATIONBAR), z11, getBoolean(NEWMSG_NOTICE_SOUND), getBoolean(NEWMSG_NOTICE_VIBRATION), getString(NEWMSG_NOTICE_SOUND_URI));
        } else if (NEWMSG_NOTICE_SOUND.equals(str)) {
            RKCloudChatMessageManagerImpl.getInstance().setMsgRemind(getBoolean(NEWMSG_SHOW_IN_NOTIFICATIONBAR), getBoolean(NEWMSG_NOTICE_MSGCONTENT), z11, getBoolean(NEWMSG_NOTICE_VIBRATION), getString(NEWMSG_NOTICE_SOUND_URI));
        } else if (NEWMSG_NOTICE_VIBRATION.equals(str)) {
            RKCloudChatMessageManagerImpl.getInstance().setMsgRemind(getBoolean(NEWMSG_SHOW_IN_NOTIFICATIONBAR), getBoolean(NEWMSG_NOTICE_MSGCONTENT), getBoolean(NEWMSG_NOTICE_SOUND), z11, getString(NEWMSG_NOTICE_SOUND_URI));
        }
    }

    public void setCustomBooleanValue(String str, boolean z11) {
        if (mConfig == null || TextUtils.isEmpty(str)) {
            return;
        }
        mConfig.put(str, z11);
    }

    public void setCustomFloatValue(String str, float f11) {
        if (mConfig == null || TextUtils.isEmpty(str)) {
            return;
        }
        mConfig.put(str, f11);
    }

    public void setCustomIntValue(String str, int i11) {
        if (mConfig == null || TextUtils.isEmpty(str)) {
            return;
        }
        mConfig.put(str, i11);
    }

    public void setCustomLongValue(String str, long j11) {
        if (mConfig == null || TextUtils.isEmpty(str)) {
            return;
        }
        mConfig.put(str, j11);
    }

    public void setCustomStringValue(String str, String str2) {
        if (mConfig == null || TextUtils.isEmpty(str)) {
            return;
        }
        mConfig.put(str, str2);
    }

    public void setMsgRemindBoolean(String str, boolean z11) {
        mConfig.put(str, z11);
    }

    public void setMsgRemindString(String str, String str2) {
        mConfig.put(str, str2);
    }

    public void setString(String str, String str2) {
        if (NEWMSG_NOTICE_SOUND_URI.equals(str)) {
            RKCloudChatMessageManagerImpl.getInstance().setMsgRemind(getBoolean(NEWMSG_SHOW_IN_NOTIFICATIONBAR), getBoolean(NEWMSG_NOTICE_MSGCONTENT), getBoolean(NEWMSG_NOTICE_SOUND), getBoolean(NEWMSG_NOTICE_VIBRATION), str2);
        }
    }

    public void setSyncMyGroupsLastTime() {
        ChatConfig chatConfig = mConfig;
        if (chatConfig == null) {
            return;
        }
        chatConfig.put(SYNC_MY_GROUPS_LASTTIME, System.currentTimeMillis());
    }

    public void setVoicePlayModel(boolean z11) {
        ChatConfig chatConfig = mConfig;
        if (chatConfig == null) {
            return;
        }
        chatConfig.put(PLAY_AUDIOMMS_IN_EARPHONE, z11);
    }

    private RKCloudChatConfigManager(Context context) {
        String userName;
        this.mContext = context;
        if (!TextUtils.isEmpty(RKCloud.getUserName())) {
            userName = RKCloud.getUserName();
        } else {
            userName = "";
        }
        mLastUserAccount = userName;
        if (!TextUtils.isEmpty(userName)) {
            mConfig = new ChatConfig(context);
        }
    }
}
