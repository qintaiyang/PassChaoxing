package io.agora.rtm.internal;

import io.agora.common.Logging;
import io.agora.common.LruCache;
import io.agora.rtm.ErrorInfo;
import io.agora.rtm.ResultCallback;
import io.agora.rtm.RtmChannel;
import io.agora.rtm.RtmChannelAttribute;
import io.agora.rtm.RtmChannelListener;
import io.agora.rtm.RtmChannelMember;
import io.agora.rtm.RtmFileMessage;
import io.agora.rtm.RtmImageMessage;
import io.agora.rtm.RtmMessage;
import io.agora.rtm.SendMessageOptions;
import io.agora.rtm.jni.CHANNEL_MESSAGE_ERR_CODE;
import io.agora.rtm.jni.GET_MEMBERS_ERR;
import io.agora.rtm.jni.IChannel;
import io.agora.rtm.jni.IChannelEventHandler;
import io.agora.rtm.jni.IChannelMember;
import io.agora.rtm.jni.IFileMessage;
import io.agora.rtm.jni.IImageMessage;
import io.agora.rtm.jni.IMessage;
import io.agora.rtm.jni.IRtmChannelAttribute;
import io.agora.rtm.jni.ISendMessageOptions;
import io.agora.rtm.jni.JOIN_CHANNEL_ERR;
import io.agora.rtm.jni.LEAVE_CHANNEL_ERR;
import io.agora.rtm.jni.MESSAGE_TYPE;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
class RtmChannelImpl extends RtmChannel {
    private static final String TAG = "RtmChannelImpl";
    private String mChannelId;
    private RtmChannelListener mChannelListener;
    private ChannelEventHandlerNative mChannelListenerNative;
    private IChannel mChannelNative;
    private ResultCallback<List<RtmChannelMember>> mGetMembersCallback;
    private ResultCallback<Void> mJoinChannelCallback;
    private ResultCallback<Void> mLeaveChannelCallback;
    private RtmClientImpl mRtmClient;
    private final byte[] mChannelLock = new byte[0];
    private final byte[] mChannelCallbackLock = new byte[0];
    private final LruCache<Long, ResultCallback<Void>> mSendChannelMessageCallbacks = new LruCache<>(10000);
    private boolean mIsReleased = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class ChannelEventHandlerNative extends IChannelEventHandler {
        private ChannelEventHandlerNative() {
        }

        @Override // io.agora.rtm.jni.IChannelEventHandler
        public void onFileMessageReceived(String str, IFileMessage iFileMessage) {
            if (iFileMessage == null || RtmChannelImpl.this.mChannelListener == null) {
                Logging.m137346w(RtmChannelImpl.TAG, "empty file message or channel listener");
                return;
            }
            Logging.m137339d(RtmChannelImpl.TAG, "onFileMessageReceived from: " + Logging.desensetize(str));
            RtmFileMessageImpl rtmFileMessageImpl = new RtmFileMessageImpl();
            rtmFileMessageImpl.setText(iFileMessage.getText());
            rtmFileMessageImpl.setSize(iFileMessage.getSize());
            rtmFileMessageImpl.setFileName(iFileMessage.getFileName());
            rtmFileMessageImpl.setMediaId(iFileMessage.getMediaId());
            rtmFileMessageImpl.setThumbnail(iFileMessage.getThumbnailData());
            rtmFileMessageImpl.setServerReceivedTs(iFileMessage.getServerReceivedTs());
            rtmFileMessageImpl.setIsOfflineMessage(iFileMessage.isOfflineMessage());
            RtmChannelImpl.this.mChannelListener.onFileMessageReceived(rtmFileMessageImpl, new RtmChannelMemberImpl(str, RtmChannelImpl.this.mChannelId));
        }

        @Override // io.agora.rtm.jni.IChannelEventHandler
        public void onImageMessageReceived(String str, IImageMessage iImageMessage) {
            if (iImageMessage == null || RtmChannelImpl.this.mChannelListener == null) {
                Logging.m137346w(RtmChannelImpl.TAG, "empty image message or channel listener");
                return;
            }
            Logging.m137339d(RtmChannelImpl.TAG, "onImageMessageReceived from: " + Logging.desensetize(str));
            RtmImageMessageImpl rtmImageMessageImpl = new RtmImageMessageImpl();
            rtmImageMessageImpl.setText(iImageMessage.getText());
            rtmImageMessageImpl.setSize(iImageMessage.getSize());
            rtmImageMessageImpl.setFileName(iImageMessage.getFileName());
            rtmImageMessageImpl.setMediaId(iImageMessage.getMediaId());
            rtmImageMessageImpl.setThumbnail(iImageMessage.getThumbnailData());
            rtmImageMessageImpl.setHeight(iImageMessage.getHeight());
            rtmImageMessageImpl.setWidth(iImageMessage.getWidth());
            rtmImageMessageImpl.setThumbnailHeight(iImageMessage.getThumbnailHeight());
            rtmImageMessageImpl.setThumbnailWidth(iImageMessage.getThumbnailWidth());
            rtmImageMessageImpl.setServerReceivedTs(iImageMessage.getServerReceivedTs());
            rtmImageMessageImpl.setIsOfflineMessage(iImageMessage.isOfflineMessage());
            RtmChannelImpl.this.mChannelListener.onImageMessageReceived(rtmImageMessageImpl, new RtmChannelMemberImpl(str, RtmChannelImpl.this.mChannelId));
        }

        @Override // io.agora.rtm.jni.IChannelEventHandler
        public void onMemberJoined(IChannelMember iChannelMember) {
            if (iChannelMember == null || RtmChannelImpl.this.mChannelListener == null) {
                Logging.m137346w(RtmChannelImpl.TAG, "empty member or channel listener");
                return;
            }
            RtmChannelMemberImpl rtmChannelMemberImpl = new RtmChannelMemberImpl(iChannelMember);
            Logging.m137339d(RtmChannelImpl.TAG, "on member " + Logging.desensetize(rtmChannelMemberImpl.getUserId()) + " joined " + Logging.desensetize(rtmChannelMemberImpl.getChannelId()));
            RtmChannelImpl.this.mChannelListener.onMemberJoined(rtmChannelMemberImpl);
        }

        @Override // io.agora.rtm.jni.IChannelEventHandler
        public void onMemberLeft(IChannelMember iChannelMember) {
            if (iChannelMember == null || RtmChannelImpl.this.mChannelListener == null) {
                Logging.m137346w(RtmChannelImpl.TAG, "empty member or channel listener");
                return;
            }
            RtmChannelMemberImpl rtmChannelMemberImpl = new RtmChannelMemberImpl(iChannelMember);
            Logging.m137344i(RtmChannelImpl.TAG, "on member " + Logging.desensetize(rtmChannelMemberImpl.getUserId()) + " left " + Logging.desensetize(rtmChannelMemberImpl.getChannelId()));
            RtmChannelImpl.this.mChannelListener.onMemberLeft(rtmChannelMemberImpl);
        }

        @Override // io.agora.rtm.jni.IChannelEventHandler
        public void onMessageReceived(String str, IMessage iMessage) {
            if (iMessage == null || RtmChannelImpl.this.mChannelListener == null) {
                Logging.m137346w(RtmChannelImpl.TAG, "empty message or channel listener");
                return;
            }
            Logging.m137339d(RtmChannelImpl.TAG, "onMessageReceived from: " + Logging.desensetize(str));
            RtmChannelImpl.this.mChannelListener.onMessageReceived(iMessage.getMessageType() == MESSAGE_TYPE.MESSAGE_TYPE_TEXT ? new RtmMessageImpl(iMessage.getText(), iMessage.getServerReceivedTs(), iMessage.isOfflineMessage()) : iMessage.getMessageType() == MESSAGE_TYPE.MESSAGE_TYPE_RAW ? new RtmMessageImpl(iMessage.getRawMessageData(), iMessage.getText(), iMessage.getServerReceivedTs(), iMessage.isOfflineMessage()) : null, new RtmChannelMemberImpl(str, RtmChannelImpl.this.mChannelId));
        }

        @Override // io.agora.rtm.jni.IChannelEventHandler
        public void onAttributesUpdated(List<IRtmChannelAttribute> list) {
            int size;
            String str = RtmChannelImpl.TAG;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("onAttributesUpdated size: ");
            if (list != null) {
                size = list.size();
            } else {
                size = 0;
            }
            sb2.append(size);
            Logging.m137344i(str, sb2.toString());
            if (list != null && RtmChannelImpl.this.mChannelListener != null) {
                ArrayList arrayList = new ArrayList();
                for (IRtmChannelAttribute iRtmChannelAttribute : list) {
                    arrayList.add(new RtmChannelAttribute(iRtmChannelAttribute.getKey(), iRtmChannelAttribute.getValue(), iRtmChannelAttribute.getLastUpdateUserId(), iRtmChannelAttribute.getLastUpdateTs()));
                }
                RtmChannelImpl.this.mChannelListener.onAttributesUpdated(arrayList);
                return;
            }
            Logging.m137346w(RtmChannelImpl.TAG, "empty attribute or channel listener");
        }

        @Override // io.agora.rtm.jni.IChannelEventHandler
        public void onGetMembers(List<IChannelMember> list, GET_MEMBERS_ERR get_members_err) {
            int size;
            ResultCallback resultCallback;
            String str = RtmChannelImpl.TAG;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("onGetMembers size: ");
            if (list != null) {
                size = list.size();
            } else {
                size = 0;
            }
            sb2.append(size);
            sb2.append(" errorCode: ");
            sb2.append(get_members_err);
            Logging.m137344i(str, sb2.toString());
            if (get_members_err != null) {
                synchronized (RtmChannelImpl.this.mChannelCallbackLock) {
                    try {
                        resultCallback = null;
                        if (RtmChannelImpl.this.mGetMembersCallback != null) {
                            ResultCallback resultCallback2 = RtmChannelImpl.this.mGetMembersCallback;
                            RtmChannelImpl.this.mGetMembersCallback = null;
                            resultCallback = resultCallback2;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                if (resultCallback == null) {
                    return;
                }
                if (get_members_err != GET_MEMBERS_ERR.GET_MEMBERS_ERR_OK) {
                    resultCallback.onFailure(new ErrorInfo(get_members_err.swigValue(), get_members_err.toString()));
                    return;
                }
                if (list == null) {
                    resultCallback.onFailure(new ErrorInfo(1));
                    return;
                }
                ArrayList arrayList = new ArrayList();
                Iterator<IChannelMember> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(new RtmChannelMemberImpl(it.next()));
                }
                resultCallback.onSuccess(arrayList);
            }
        }

        @Override // io.agora.rtm.jni.IChannelEventHandler
        public void onJoinFailure(JOIN_CHANNEL_ERR join_channel_err) {
            ResultCallback resultCallback;
            Logging.m137344i(RtmChannelImpl.TAG, "onJoinFailure: " + join_channel_err);
            if (join_channel_err != null) {
                synchronized (RtmChannelImpl.this.mChannelCallbackLock) {
                    try {
                        resultCallback = null;
                        if (RtmChannelImpl.this.mJoinChannelCallback != null) {
                            ResultCallback resultCallback2 = RtmChannelImpl.this.mJoinChannelCallback;
                            RtmChannelImpl.this.mJoinChannelCallback = null;
                            resultCallback = resultCallback2;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                if (resultCallback != null) {
                    resultCallback.onFailure(new ErrorInfo(join_channel_err.swigValue(), join_channel_err.toString()));
                }
            }
        }

        @Override // io.agora.rtm.jni.IChannelEventHandler
        public void onJoinSuccess() {
            ResultCallback resultCallback;
            Logging.m137344i(RtmChannelImpl.TAG, "onJoinSuccess");
            synchronized (RtmChannelImpl.this.mChannelCallbackLock) {
                try {
                    if (RtmChannelImpl.this.mJoinChannelCallback != null) {
                        resultCallback = RtmChannelImpl.this.mJoinChannelCallback;
                        RtmChannelImpl.this.mJoinChannelCallback = null;
                    } else {
                        resultCallback = null;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (resultCallback != null) {
                resultCallback.onSuccess(null);
            }
        }

        @Override // io.agora.rtm.jni.IChannelEventHandler
        public void onLeave(LEAVE_CHANNEL_ERR leave_channel_err) {
            ResultCallback resultCallback;
            Logging.m137344i(RtmChannelImpl.TAG, "onLeave: " + leave_channel_err);
            if (leave_channel_err != null) {
                synchronized (RtmChannelImpl.this.mChannelCallbackLock) {
                    try {
                        if (RtmChannelImpl.this.mLeaveChannelCallback != null) {
                            resultCallback = RtmChannelImpl.this.mLeaveChannelCallback;
                            RtmChannelImpl.this.mLeaveChannelCallback = null;
                        } else {
                            resultCallback = null;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                if (resultCallback != null) {
                    if (leave_channel_err == LEAVE_CHANNEL_ERR.LEAVE_CHANNEL_ERR_OK) {
                        resultCallback.onSuccess(null);
                    } else {
                        resultCallback.onFailure(new ErrorInfo(leave_channel_err.swigValue(), leave_channel_err.toString()));
                    }
                }
            }
        }

        @Override // io.agora.rtm.jni.IChannelEventHandler
        public void onMemberCountUpdated(int i11) {
            Logging.m137344i(RtmChannelImpl.TAG, "onMemberCountUpdated membercount: " + i11);
            RtmChannelImpl.this.mChannelListener.onMemberCountUpdated(i11);
        }

        @Override // io.agora.rtm.jni.IChannelEventHandler
        public void onSendMessageResult(long j11, CHANNEL_MESSAGE_ERR_CODE channel_message_err_code) {
            ResultCallback resultCallback;
            Logging.m137339d(RtmChannelImpl.TAG, "onSendMessageResult id: " + j11 + " state: " + channel_message_err_code);
            if (channel_message_err_code != null) {
                synchronized (RtmChannelImpl.this.mChannelCallbackLock) {
                    resultCallback = (ResultCallback) RtmChannelImpl.this.mSendChannelMessageCallbacks.remove(Long.valueOf(j11));
                }
                if (resultCallback != null) {
                    if (channel_message_err_code == CHANNEL_MESSAGE_ERR_CODE.CHANNEL_MESSAGE_ERR_OK) {
                        resultCallback.onSuccess(null);
                    } else {
                        resultCallback.onFailure(new ErrorInfo(channel_message_err_code.swigValue(), channel_message_err_code.toString()));
                    }
                }
            }
        }
    }

    @Override // io.agora.rtm.RtmChannel
    public void sendMessage(RtmMessage rtmMessage, ResultCallback<Void> resultCallback) {
        sendMessage(rtmMessage, null, resultCallback);
    }

    private boolean isNativeReady() {
        RtmClientImpl rtmClientImpl;
        if (this.mChannelNative != null && (rtmClientImpl = this.mRtmClient) != null && rtmClientImpl.mRtmServiceNative != null) {
            return true;
        }
        Logging.m137346w(TAG, "rtm native not ready");
        return false;
    }

    public boolean attach(RtmClientImpl rtmClientImpl) {
        boolean z11;
        synchronized (this.mChannelLock) {
            this.mRtmClient = rtmClientImpl;
            ChannelEventHandlerNative channelEventHandlerNative = new ChannelEventHandlerNative();
            this.mChannelListenerNative = channelEventHandlerNative;
            IChannel iChannelCreateChannel = rtmClientImpl.mRtmServiceNative.createChannel(this.mChannelId, channelEventHandlerNative);
            this.mChannelNative = iChannelCreateChannel;
            z11 = iChannelCreateChannel != null;
        }
        return z11;
    }

    public void detach() {
        synchronized (this.mChannelLock) {
            try {
                IChannel iChannel = this.mChannelNative;
                if (iChannel != null) {
                    iChannel.release();
                    this.mChannelNative = null;
                }
                ChannelEventHandlerNative channelEventHandlerNative = this.mChannelListenerNative;
                if (channelEventHandlerNative != null) {
                    channelEventHandlerNative.delete();
                    this.mChannelListenerNative = null;
                }
                RtmClientImpl rtmClientImpl = this.mRtmClient;
                if (rtmClientImpl != null) {
                    rtmClientImpl.removeChannel(this);
                    this.mRtmClient = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void finalize() {
        Logging.m137344i(TAG, "rtm channel is destoryed");
    }

    @Override // io.agora.rtm.RtmChannel
    public String getId() {
        return this.mChannelId;
    }

    @Override // io.agora.rtm.RtmChannel
    public void getMembers(ResultCallback<List<RtmChannelMember>> resultCallback) {
        GET_MEMBERS_ERR get_members_err;
        if (resultCallback == null) {
            return;
        }
        String str = TAG;
        Logging.m137344i(str, "get members of channel " + Logging.desensetize(this.mChannelId));
        synchronized (this.mChannelLock) {
            try {
                if (isNativeReady()) {
                    synchronized (this.mChannelCallbackLock) {
                        try {
                            int members = this.mChannelNative.getMembers();
                            Logging.m137344i(str, "get members of channel " + Logging.desensetize(this.mChannelId) + " ret: " + members);
                            get_members_err = (GET_MEMBERS_ERR) RtmSdkContext.swigValueToEnumSafe(members, GET_MEMBERS_ERR.class);
                            if (get_members_err == GET_MEMBERS_ERR.GET_MEMBERS_ERR_OK) {
                                this.mGetMembersCallback = resultCallback;
                            }
                        } finally {
                        }
                    }
                } else {
                    get_members_err = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (get_members_err != GET_MEMBERS_ERR.GET_MEMBERS_ERR_OK) {
            if (get_members_err == null) {
                get_members_err = GET_MEMBERS_ERR.GET_MEMBERS_ERR_FAILURE;
            }
            resultCallback.onFailure(new ErrorInfo(get_members_err.swigValue(), get_members_err.toString()));
        }
    }

    public boolean isChannelNativeReady() {
        boolean zIsNativeReady;
        synchronized (this.mChannelLock) {
            zIsNativeReady = isNativeReady();
        }
        return zIsNativeReady;
    }

    @Override // io.agora.rtm.RtmChannel
    public void join(ResultCallback<Void> resultCallback) {
        JOIN_CHANNEL_ERR join_channel_err;
        String str = TAG;
        Logging.m137344i(str, "join channel: " + Logging.desensetize(this.mChannelId));
        synchronized (this.mChannelLock) {
            try {
                if (isNativeReady()) {
                    synchronized (this.mChannelCallbackLock) {
                        try {
                            int iJoin = this.mChannelNative.join();
                            Logging.m137344i(str, "join channel " + Logging.desensetize(this.mChannelId) + " ret: " + iJoin);
                            join_channel_err = (JOIN_CHANNEL_ERR) RtmSdkContext.swigValueToEnumSafe(iJoin, JOIN_CHANNEL_ERR.class);
                            if (join_channel_err == JOIN_CHANNEL_ERR.JOIN_CHANNEL_ERR_OK) {
                                this.mJoinChannelCallback = resultCallback;
                            }
                        } finally {
                        }
                    }
                } else {
                    join_channel_err = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (join_channel_err == JOIN_CHANNEL_ERR.JOIN_CHANNEL_ERR_OK || resultCallback == null) {
            return;
        }
        if (join_channel_err == null) {
            join_channel_err = JOIN_CHANNEL_ERR.JOIN_CHANNEL_ERR_REJECTED;
        }
        resultCallback.onFailure(new ErrorInfo(join_channel_err.swigValue(), join_channel_err.toString()));
    }

    @Override // io.agora.rtm.RtmChannel
    public void leave(ResultCallback<Void> resultCallback) {
        LEAVE_CHANNEL_ERR leave_channel_err;
        String str = TAG;
        Logging.m137344i(str, "leave channel: " + Logging.desensetize(this.mChannelId));
        synchronized (this.mChannelLock) {
            try {
                if (isNativeReady()) {
                    synchronized (this.mChannelCallbackLock) {
                        try {
                            int iLeave = this.mChannelNative.leave();
                            Logging.m137344i(str, "leave channel " + Logging.desensetize(this.mChannelId) + " ret: " + iLeave);
                            leave_channel_err = (LEAVE_CHANNEL_ERR) RtmSdkContext.swigValueToEnumSafe(iLeave, LEAVE_CHANNEL_ERR.class);
                            if (leave_channel_err == LEAVE_CHANNEL_ERR.LEAVE_CHANNEL_ERR_OK) {
                                this.mLeaveChannelCallback = resultCallback;
                            }
                        } finally {
                        }
                    }
                } else {
                    leave_channel_err = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (leave_channel_err == LEAVE_CHANNEL_ERR.LEAVE_CHANNEL_ERR_OK || resultCallback == null) {
            return;
        }
        if (leave_channel_err == null) {
            leave_channel_err = LEAVE_CHANNEL_ERR.LEAVE_CHANNEL_ERR_REJECTED;
        }
        resultCallback.onFailure(new ErrorInfo(leave_channel_err.swigValue(), leave_channel_err.toString()));
    }

    @Override // io.agora.rtm.RtmChannel
    public void release() {
        if (this.mIsReleased) {
            return;
        }
        Logging.m137344i(TAG, "release");
        detach();
        this.mIsReleased = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.agora.rtm.RtmChannel
    public void sendMessage(RtmMessage rtmMessage, SendMessageOptions sendMessageOptions, ResultCallback<Void> resultCallback) {
        CHANNEL_MESSAGE_ERR_CODE channel_message_err_code;
        IMessage iMessageCreateMessage;
        IImageMessage iImageMessage;
        int iSendMessage;
        String str = TAG;
        Logging.m137339d(str, "send message to channel " + Logging.desensetize(this.mChannelId) + ", " + sendMessageOptions);
        synchronized (this.mChannelLock) {
            try {
                channel_message_err_code = null;
                if (isNativeReady() && rtmMessage != null) {
                    if (rtmMessage.getMessageType() == 1) {
                        iMessageCreateMessage = this.mRtmClient.mRtmServiceNative.createMessage(rtmMessage.getText());
                    } else if (rtmMessage.getMessageType() == 2) {
                        byte[] rawMessage = rtmMessage.getRawMessage();
                        iMessageCreateMessage = rtmMessage.getText().isEmpty() ? this.mRtmClient.mRtmServiceNative.createMessage(rawMessage, rawMessage.length) : this.mRtmClient.mRtmServiceNative.createMessage(rawMessage, rawMessage.length, rtmMessage.getText());
                    } else {
                        if (rtmMessage.getMessageType() == 3) {
                            RtmFileMessage rtmFileMessage = (RtmFileMessage) rtmMessage;
                            IFileMessage iFileMessageCreateFileMessageByMediaId = this.mRtmClient.mRtmServiceNative.createFileMessageByMediaId(rtmFileMessage.getMediaId());
                            iFileMessageCreateFileMessageByMediaId.setText(rtmFileMessage.getText());
                            iFileMessageCreateFileMessageByMediaId.setFileName(rtmFileMessage.getFileName());
                            iFileMessageCreateFileMessageByMediaId.setThumbnail(rtmFileMessage.getThumbnail(), rtmFileMessage.getThumbnail().length);
                            iImageMessage = iFileMessageCreateFileMessageByMediaId;
                        } else if (rtmMessage.getMessageType() == 4) {
                            RtmImageMessage rtmImageMessage = (RtmImageMessage) rtmMessage;
                            IImageMessage iImageMessageCreateImageMessageByMediaId = this.mRtmClient.mRtmServiceNative.createImageMessageByMediaId(rtmImageMessage.getMediaId());
                            iImageMessageCreateImageMessageByMediaId.setText(rtmImageMessage.getText());
                            iImageMessageCreateImageMessageByMediaId.setFileName(rtmImageMessage.getFileName());
                            iImageMessageCreateImageMessageByMediaId.setThumbnail(rtmImageMessage.getThumbnail(), rtmImageMessage.getThumbnail().length);
                            iImageMessageCreateImageMessageByMediaId.setWidth(rtmImageMessage.getWidth());
                            iImageMessageCreateImageMessageByMediaId.setHeight(rtmImageMessage.getHeight());
                            iImageMessageCreateImageMessageByMediaId.setThumbnailWidth(rtmImageMessage.getThumbnailWidth());
                            iImageMessageCreateImageMessageByMediaId.setThumbnailHeight(rtmImageMessage.getThumbnailHeight());
                            iImageMessage = iImageMessageCreateImageMessageByMediaId;
                        } else {
                            iMessageCreateMessage = null;
                        }
                        iMessageCreateMessage = iImageMessage;
                    }
                    if (iMessageCreateMessage != null) {
                        iMessageCreateMessage.setText(rtmMessage.getText());
                        synchronized (this.mChannelCallbackLock) {
                            try {
                                if (sendMessageOptions == null) {
                                    iSendMessage = this.mChannelNative.sendMessage(iMessageCreateMessage);
                                } else {
                                    ISendMessageOptions iSendMessageOptions = new ISendMessageOptions();
                                    iSendMessageOptions.setEnableOfflineMessaging(false);
                                    iSendMessageOptions.setEnableHistoricalMessaging(sendMessageOptions.enableHistoricalMessaging);
                                    iSendMessage = this.mChannelNative.sendMessage(iMessageCreateMessage, iSendMessageOptions);
                                }
                                Logging.m137339d(str, "send message to channel " + Logging.desensetize(this.mChannelId) + " ret: " + iSendMessage);
                                channel_message_err_code = (CHANNEL_MESSAGE_ERR_CODE) RtmSdkContext.swigValueToEnumSafe(iSendMessage, CHANNEL_MESSAGE_ERR_CODE.class);
                                if (channel_message_err_code == CHANNEL_MESSAGE_ERR_CODE.CHANNEL_MESSAGE_ERR_OK && resultCallback != null) {
                                    this.mSendChannelMessageCallbacks.put(Long.valueOf(iMessageCreateMessage.getMessageId()), resultCallback);
                                }
                            } finally {
                            }
                        }
                        iMessageCreateMessage.release();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (channel_message_err_code == CHANNEL_MESSAGE_ERR_CODE.CHANNEL_MESSAGE_ERR_OK || resultCallback == null) {
            return;
        }
        if (channel_message_err_code == null) {
            channel_message_err_code = CHANNEL_MESSAGE_ERR_CODE.CHANNEL_MESSAGE_ERR_FAILURE;
        }
        resultCallback.onFailure(new ErrorInfo(channel_message_err_code.swigValue(), channel_message_err_code.toString()));
    }

    public RtmChannelImpl(String str, RtmChannelListener rtmChannelListener) {
        this.mChannelId = str;
        this.mChannelListener = rtmChannelListener;
    }
}
