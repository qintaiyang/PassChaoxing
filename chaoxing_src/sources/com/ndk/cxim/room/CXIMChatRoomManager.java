package com.ndk.cxim.room;

import com.ndk.cxim.CXIMClient;
import com.ndk.cxim.CXIMMessage;
import java.io.Serializable;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class CXIMChatRoomManager implements Serializable {
    private long chatRoomManagerObj;

    private native long CreateChatRoomManagerObj(CXIMClient client);

    private native CXIMChatRoom CreateChatRoomObj(long obj, String chatRoomSubject);

    private native CXIMChatRoom JoinChatRoomObj(long obj, String chatRoomId);

    private native boolean LeaveChatRoomObj(long obj, String chatRoomId);

    private native ArrayList<CXIMMessage> LoadNumbersOfMessagesAfterMessageIdObj(long obj, String chatRoomId, int count, String messageId);

    private native ArrayList<CXIMMessage> LoadNumbersOfMessagesObj(long obj, String chatRoomId, int count, String messageId);

    public CXIMChatRoom CreateChatRoom(String chatRoomSubject) {
        return CreateChatRoomObj(this.chatRoomManagerObj, chatRoomSubject);
    }

    public CXIMChatRoom JoinChatRoom(String chatRoomId) {
        return JoinChatRoomObj(this.chatRoomManagerObj, chatRoomId);
    }

    public boolean LeaveChatRoom(String chatRoomId) {
        return LeaveChatRoomObj(this.chatRoomManagerObj, chatRoomId);
    }

    public ArrayList<CXIMMessage> LoadNumbersChatroomOfMessages(String chatRoomId, int count, String messageId) {
        return LoadNumbersOfMessagesObj(this.chatRoomManagerObj, chatRoomId, count, messageId);
    }

    public ArrayList<CXIMMessage> LoadNumbersChatroomOfMessagesAfterMessageId(String chatRoomId, int count, String messageId) {
        return LoadNumbersOfMessagesAfterMessageIdObj(this.chatRoomManagerObj, chatRoomId, count, messageId);
    }

    public CXIMChatRoomManager(CXIMClient client) {
        this.chatRoomManagerObj = CreateChatRoomManagerObj(client);
    }
}
