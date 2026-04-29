package com.hyphenate.chat.adapter;

import com.hyphenate.chat.EMMessage;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class EMAMessageStatistics extends EMABase {
    public native int nativeDirect();

    public native void nativeFinalize();

    public native long nativeGetAttachmentSize();

    public native int nativeGetChatType();

    public native String nativeGetFrom();

    public native String nativeGetMsgId();

    public native long nativeGetMsgSize();

    public native long nativeGetMsgTime();

    public native long nativeGetThumbnailSize();

    public native String nativeGetTo();

    public native int nativeGetType();

    public native void nativeInit();

    public native long nativeLocalTime();

    public EMAMessageStatistics() {
        nativeInit();
    }

    public EMMessage.Direct direct() {
        int iNativeDirect = nativeDirect();
        EMMessage.Direct direct = EMMessage.Direct.SEND;
        if (iNativeDirect == direct.ordinal()) {
            return direct;
        }
        return EMMessage.Direct.RECEIVE;
    }

    public void finalize() throws Throwable {
        nativeFinalize();
        super.finalize();
    }

    public long getAttachmentSize() {
        return nativeGetAttachmentSize();
    }

    public EMMessage.ChatType getChatType() {
        int iNativeGetChatType = nativeGetChatType();
        EMMessage.ChatType chatType = EMMessage.ChatType.Chat;
        if (iNativeGetChatType == chatType.ordinal()) {
            return chatType;
        }
        EMMessage.ChatType chatType2 = EMMessage.ChatType.GroupChat;
        if (iNativeGetChatType == chatType2.ordinal()) {
            return chatType2;
        }
        return EMMessage.ChatType.ChatRoom;
    }

    public String getFrom() {
        return nativeGetFrom();
    }

    public long getLocalTime() {
        return nativeLocalTime();
    }

    public String getMsgId() {
        return nativeGetMsgId();
    }

    public long getMsgSize() {
        return nativeGetMsgSize();
    }

    public long getMsgTime() {
        return nativeGetMsgTime();
    }

    public long getThumbnailSize() {
        return nativeGetThumbnailSize();
    }

    public String getTo() {
        return nativeGetTo();
    }

    public EMMessage.Type getType() {
        int iNativeGetType = nativeGetType();
        EMMessage.Type type = EMMessage.Type.TXT;
        EMMessage.Type type2 = EMMessage.Type.IMAGE;
        if (iNativeGetType == type2.ordinal()) {
            return type2;
        }
        EMMessage.Type type3 = EMMessage.Type.VIDEO;
        if (iNativeGetType == type3.ordinal()) {
            return type3;
        }
        EMMessage.Type type4 = EMMessage.Type.LOCATION;
        if (iNativeGetType == type4.ordinal()) {
            return type4;
        }
        EMMessage.Type type5 = EMMessage.Type.VOICE;
        if (iNativeGetType == type5.ordinal()) {
            return type5;
        }
        EMMessage.Type type6 = EMMessage.Type.FILE;
        if (iNativeGetType == type6.ordinal()) {
            return type6;
        }
        EMMessage.Type type7 = EMMessage.Type.CMD;
        if (iNativeGetType == type7.ordinal()) {
            return type7;
        }
        EMMessage.Type type8 = EMMessage.Type.CUSTOM;
        if (iNativeGetType == type8.ordinal()) {
            return type8;
        }
        return type;
    }
}
