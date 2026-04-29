package com.ndk.cxim.room;

import com.ndk.cxim.CXIMMessage;
import java.io.Serializable;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class CXIMChatRoom implements Serializable {
    private long chatRoomObj;

    private native boolean DeleteMessageObj(long obj, String messageId);

    private native String GetChatRoomDescObj(long obj);

    private native String GetChatRoomIdObj(long obj);

    private native String GetChatRoomSubjectObj(long obj);

    private native ArrayList<CXIMMessage> LoadNumbersOfMessagesAfterMessageIdObj(long obj, int count, String messageId);

    private native ArrayList<CXIMMessage> LoadNumbersOfMessagesObj(long obj, int count, String messageId);

    private native boolean SetChatRoomDescObj(long obj, String strDesc);

    public String GetChatRoomDesc() {
        return GetChatRoomDescObj(this.chatRoomObj);
    }

    public String GetChatRoomId() {
        return GetChatRoomIdObj(this.chatRoomObj);
    }

    public String GetChatRoomSubject() {
        return GetChatRoomSubjectObj(this.chatRoomObj);
    }

    public ArrayList<CXIMMessage> LoadNumbersOfMessages(int count, String messageId) {
        return LoadNumbersOfMessagesObj(this.chatRoomObj, count, messageId);
    }

    public ArrayList<CXIMMessage> LoadNumbersOfMessagesAfterMessageId(int count, String messageId) {
        return LoadNumbersOfMessagesAfterMessageIdObj(this.chatRoomObj, count, messageId);
    }

    public boolean SetChatRoomDesc(String newDesc) {
        return SetChatRoomDescObj(this.chatRoomObj, newDesc);
    }

    public boolean deleteMessageById(String messageId) {
        return DeleteMessageObj(this.chatRoomObj, messageId);
    }
}
