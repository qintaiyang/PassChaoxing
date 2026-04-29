package io.agora.rtm.jni;

import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public abstract class IChannelEventHandler {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    public IChannelEventHandler(long j11, boolean z11) {
        this.swigCMemOwn = z11;
        this.swigCPtr = j11;
    }

    public synchronized void delete() {
        try {
            long j11 = this.swigCPtr;
            if (j11 != 0) {
                if (this.swigCMemOwn) {
                    this.swigCMemOwn = false;
                    AgoraRtmServiceJNI.delete_IChannelEventHandler(j11);
                }
                this.swigCPtr = 0L;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public abstract void onAttributesUpdated(List<IRtmChannelAttribute> list);

    public abstract void onFileMessageReceived(String str, IFileMessage iFileMessage);

    public abstract void onGetMembers(List<IChannelMember> list, GET_MEMBERS_ERR get_members_err);

    public abstract void onImageMessageReceived(String str, IImageMessage iImageMessage);

    public abstract void onJoinFailure(JOIN_CHANNEL_ERR join_channel_err);

    public abstract void onJoinSuccess();

    public abstract void onLeave(LEAVE_CHANNEL_ERR leave_channel_err);

    public abstract void onMemberCountUpdated(int i11);

    public abstract void onMemberJoined(IChannelMember iChannelMember);

    public abstract void onMemberLeft(IChannelMember iChannelMember);

    public abstract void onMessageReceived(String str, IMessage iMessage);

    public abstract void onSendMessageResult(long j11, CHANNEL_MESSAGE_ERR_CODE channel_message_err_code);

    public void swigDirectorDisconnect() {
        this.swigCMemOwn = false;
    }

    public void swigReleaseOwnership() {
        this.swigCMemOwn = false;
        AgoraRtmServiceJNI.IChannelEventHandler_change_ownership(this, this.swigCPtr, false);
    }

    public void swigTakeOwnership() {
        this.swigCMemOwn = true;
        AgoraRtmServiceJNI.IChannelEventHandler_change_ownership(this, this.swigCPtr, true);
    }

    public static long getCPtr(IChannelEventHandler iChannelEventHandler) {
        if (iChannelEventHandler == null) {
            return 0L;
        }
        return iChannelEventHandler.swigCPtr;
    }

    public IChannelEventHandler() {
        this(AgoraRtmServiceJNI.new_IChannelEventHandler(), true);
        AgoraRtmServiceJNI.IChannelEventHandler_director_connect(this, this.swigCPtr, this.swigCMemOwn, true);
    }

    public void finalize() {
    }
}
