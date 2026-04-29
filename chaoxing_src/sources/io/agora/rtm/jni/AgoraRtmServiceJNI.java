package io.agora.rtm.jni;

import io.agora.common.AgoraServiceJNI;
import io.agora.common.Logging;
import io.agora.common.annotation.NonNull;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class AgoraRtmServiceJNI {
    public static final native boolean ChannelAttributeOptions_enableNotificationToChannelMembers_get(long j11, IChannelAttributeOptions iChannelAttributeOptions);

    public static final native void ChannelAttributeOptions_enableNotificationToChannelMembers_set(long j11, IChannelAttributeOptions iChannelAttributeOptions, boolean z11);

    public static final native void IChannelEventHandler_change_ownership(IChannelEventHandler iChannelEventHandler, long j11, boolean z11);

    public static final native void IChannelEventHandler_director_connect(IChannelEventHandler iChannelEventHandler, long j11, boolean z11, boolean z12);

    public static final native String IChannelMember_getChannelId(long j11, IChannelMember iChannelMember);

    public static final native String IChannelMember_getUserId(long j11, IChannelMember iChannelMember);

    public static final native void IChannelMember_release(long j11, IChannelMember iChannelMember);

    public static final native String IChannel_getId(long j11, IChannel iChannel);

    public static final native int IChannel_getMembers(long j11, IChannel iChannel);

    public static final native int IChannel_join(long j11, IChannel iChannel);

    public static final native int IChannel_leave(long j11, IChannel iChannel);

    public static final native void IChannel_release(long j11, IChannel iChannel);

    public static final native int IChannel_sendMessage__SWIG_0(long j11, IChannel iChannel, long j12, IMessage iMessage);

    public static final native int IChannel_sendMessage__SWIG_1(long j11, IChannel iChannel, long j12, IMessage iMessage, long j13, ISendMessageOptions iSendMessageOptions);

    public static final native long IFileMessage_SWIGUpcast(long j11);

    public static final native String IFileMessage_getFileName(long j11, IFileMessage iFileMessage);

    public static final native String IFileMessage_getMediaId(long j11, IFileMessage iFileMessage);

    public static final native long IFileMessage_getSize(long j11, IFileMessage iFileMessage);

    public static final native byte[] IFileMessage_getThumbnailData(long j11, IFileMessage iFileMessage);

    public static final native long IFileMessage_getThumbnailLength(long j11, IFileMessage iFileMessage);

    public static final native void IFileMessage_setFileName(long j11, IFileMessage iFileMessage, String str);

    public static final native void IFileMessage_setSize(long j11, IFileMessage iFileMessage, long j12);

    public static final native void IFileMessage_setThumbnail(long j11, IFileMessage iFileMessage, byte[] bArr, int i11);

    public static final native long IImageMessage_SWIGUpcast(long j11);

    public static final native String IImageMessage_getFileName(long j11, IImageMessage iImageMessage);

    public static final native int IImageMessage_getHeight(long j11, IImageMessage iImageMessage);

    public static final native String IImageMessage_getMediaId(long j11, IImageMessage iImageMessage);

    public static final native long IImageMessage_getSize(long j11, IImageMessage iImageMessage);

    public static final native byte[] IImageMessage_getThumbnailData(long j11, IImageMessage iImageMessage);

    public static final native int IImageMessage_getThumbnailHeight(long j11, IImageMessage iImageMessage);

    public static final native long IImageMessage_getThumbnailLength(long j11, IImageMessage iImageMessage);

    public static final native int IImageMessage_getThumbnailWidth(long j11, IImageMessage iImageMessage);

    public static final native int IImageMessage_getWidth(long j11, IImageMessage iImageMessage);

    public static final native void IImageMessage_setFileName(long j11, IImageMessage iImageMessage, String str);

    public static final native void IImageMessage_setHeight(long j11, IImageMessage iImageMessage, int i11);

    public static final native void IImageMessage_setSize(long j11, IImageMessage iImageMessage, long j12);

    public static final native void IImageMessage_setThumbnail(long j11, IImageMessage iImageMessage, byte[] bArr, long j12);

    public static final native void IImageMessage_setThumbnailHeight(long j11, IImageMessage iImageMessage, int i11);

    public static final native void IImageMessage_setThumbnailWidth(long j11, IImageMessage iImageMessage, int i11);

    public static final native void IImageMessage_setWidth(long j11, IImageMessage iImageMessage, int i11);

    public static final native String ILocalCallInvitation_getCalleeId(long j11, ILocalCallInvitation iLocalCallInvitation);

    public static final native String ILocalCallInvitation_getChannelId(long j11, ILocalCallInvitation iLocalCallInvitation);

    public static final native String ILocalCallInvitation_getContent(long j11, ILocalCallInvitation iLocalCallInvitation);

    public static final native String ILocalCallInvitation_getResponse(long j11, ILocalCallInvitation iLocalCallInvitation);

    public static final native int ILocalCallInvitation_getState(long j11, ILocalCallInvitation iLocalCallInvitation);

    public static final native void ILocalCallInvitation_release(long j11, ILocalCallInvitation iLocalCallInvitation);

    public static final native void ILocalCallInvitation_setChannelId(long j11, ILocalCallInvitation iLocalCallInvitation, String str);

    public static final native void ILocalCallInvitation_setContent(long j11, ILocalCallInvitation iLocalCallInvitation, String str);

    public static final native long IMessage_getMessageId(long j11, IMessage iMessage);

    public static final native int IMessage_getMessageType(long j11, IMessage iMessage);

    public static final native byte[] IMessage_getRawMessageData(long j11, IMessage iMessage);

    public static final native int IMessage_getRawMessageLength(long j11, IMessage iMessage);

    public static final native long IMessage_getServerReceivedTs(long j11, IMessage iMessage);

    public static final native String IMessage_getText(long j11, IMessage iMessage);

    public static final native boolean IMessage_isOfflineMessage(long j11, IMessage iMessage);

    public static final native void IMessage_release(long j11, IMessage iMessage);

    public static final native void IMessage_setText(long j11, IMessage iMessage, String str);

    public static final native String IRemoteCallInvitation_getCallerId(long j11, IRemoteCallInvitation iRemoteCallInvitation);

    public static final native String IRemoteCallInvitation_getChannelId(long j11, IRemoteCallInvitation iRemoteCallInvitation);

    public static final native String IRemoteCallInvitation_getContent(long j11, IRemoteCallInvitation iRemoteCallInvitation);

    public static final native String IRemoteCallInvitation_getResponse(long j11, IRemoteCallInvitation iRemoteCallInvitation);

    public static final native int IRemoteCallInvitation_getState(long j11, IRemoteCallInvitation iRemoteCallInvitation);

    public static final native void IRemoteCallInvitation_release(long j11, IRemoteCallInvitation iRemoteCallInvitation);

    public static final native void IRemoteCallInvitation_setResponse(long j11, IRemoteCallInvitation iRemoteCallInvitation, String str);

    public static final native void IRtmCallEventHandler_change_ownership(IRtmCallEventHandler iRtmCallEventHandler, long j11, boolean z11);

    public static final native void IRtmCallEventHandler_director_connect(IRtmCallEventHandler iRtmCallEventHandler, long j11, boolean z11, boolean z12);

    public static final native int IRtmCallManager_acceptRemoteInvitation(long j11, IRtmCallManager iRtmCallManager, long j12, IRemoteCallInvitation iRemoteCallInvitation);

    public static final native int IRtmCallManager_cancelLocalInvitation(long j11, IRtmCallManager iRtmCallManager, long j12, ILocalCallInvitation iLocalCallInvitation);

    public static final native long IRtmCallManager_createLocalCallInvitation(long j11, IRtmCallManager iRtmCallManager, String str);

    public static final native int IRtmCallManager_refuseRemoteInvitation(long j11, IRtmCallManager iRtmCallManager, long j12, IRemoteCallInvitation iRemoteCallInvitation);

    public static final native void IRtmCallManager_release(long j11, IRtmCallManager iRtmCallManager);

    public static final native int IRtmCallManager_sendLocalInvitation(long j11, IRtmCallManager iRtmCallManager, long j12, ILocalCallInvitation iLocalCallInvitation);

    public static final native void IRtmServiceEventHandler_change_ownership(IRtmServiceEventHandler iRtmServiceEventHandler, long j11, boolean z11);

    public static final native void IRtmServiceEventHandler_director_connect(IRtmServiceEventHandler iRtmServiceEventHandler, long j11, boolean z11, boolean z12);

    public static final native String IRtmService_GetSessionId(long j11, IRtmService iRtmService);

    public static final native void IRtmService_addEventHandler(long j11, IRtmService iRtmService, long j12, IRtmServiceEventHandler iRtmServiceEventHandler);

    public static final native int IRtmService_addOrUpdateChannelAttributes(long j11, IRtmService iRtmService, String str, long j12, int i11, long j13, long j14);

    public static final native int IRtmService_addOrUpdateLocalUserAttributes(long j11, IRtmService iRtmService, long j12, int i11, long j13);

    public static final native int IRtmService_cancelMediaDownload(long j11, IRtmService iRtmService, long j12);

    public static final native int IRtmService_cancelMediaUpload(long j11, IRtmService iRtmService, long j12);

    public static final native int IRtmService_clearChannelAttributes(long j11, IRtmService iRtmService, String str, long j12, long j13);

    public static final native int IRtmService_clearLocalUserAttributes(long j11, IRtmService iRtmService, long j12);

    public static final native long IRtmService_createChannel(long j11, IRtmService iRtmService, String str, long j12, IChannelEventHandler iChannelEventHandler);

    public static final native long IRtmService_createFileMessageByMediaId(long j11, IRtmService iRtmService, String str);

    public static final native int IRtmService_createFileMessageByUploading(long j11, IRtmService iRtmService, String str, long j12);

    public static final native long IRtmService_createImageMessageByMediaId(long j11, IRtmService iRtmService, String str);

    public static final native int IRtmService_createImageMessageByUploading(long j11, IRtmService iRtmService, String str, long j12);

    public static final native long IRtmService_createMessage__SWIG_0(long j11, IRtmService iRtmService);

    public static final native long IRtmService_createMessage__SWIG_1(long j11, IRtmService iRtmService, String str);

    public static final native long IRtmService_createMessage__SWIG_2(long j11, IRtmService iRtmService, byte[] bArr, int i11);

    public static final native long IRtmService_createMessage__SWIG_3(long j11, IRtmService iRtmService, byte[] bArr, int i11, String str);

    public static final native int IRtmService_deleteChannelAttributesByKeys(long j11, IRtmService iRtmService, String str, String[] strArr, int i11, long j12, long j13);

    public static final native int IRtmService_deleteLocalUserAttributesByKeys(long j11, IRtmService iRtmService, String[] strArr, int i11, long j12);

    public static final native int IRtmService_downloadMediaToFile(long j11, IRtmService iRtmService, String str, String str2, long j12);

    public static final native int IRtmService_downloadMediaToMemory(long j11, IRtmService iRtmService, String str, long j12);

    public static final native int IRtmService_getChannelAttributes(long j11, IRtmService iRtmService, String str, long j12);

    public static final native int IRtmService_getChannelAttributesByKeys(long j11, IRtmService iRtmService, String str, String[] strArr, int i11, long j12);

    public static final native int IRtmService_getChannelMemberCount(long j11, IRtmService iRtmService, String[] strArr, int i11, long j12);

    public static final native long IRtmService_getRtmCallManager(long j11, IRtmService iRtmService, long j12, IRtmCallEventHandler iRtmCallEventHandler);

    public static final native int IRtmService_getUserAttributes(long j11, IRtmService iRtmService, String str, long j12);

    public static final native int IRtmService_getUserAttributesByKeys(long j11, IRtmService iRtmService, String str, String[] strArr, int i11, long j12);

    public static final native int IRtmService_initialize(long j11, IRtmService iRtmService, String str, long j12, IRtmServiceEventHandler iRtmServiceEventHandler);

    public static final native int IRtmService_login(long j11, IRtmService iRtmService, String str, String str2);

    public static final native int IRtmService_logout(long j11, IRtmService iRtmService);

    public static final native int IRtmService_queryPeersBySubscriptionOption(long j11, IRtmService iRtmService, int i11, long j12);

    public static final native int IRtmService_queryPeersOnlineStatus(long j11, IRtmService iRtmService, String[] strArr, int i11, long j12);

    public static final native void IRtmService_release__SWIG_0(long j11, IRtmService iRtmService, boolean z11);

    public static final native void IRtmService_release__SWIG_1(long j11, IRtmService iRtmService);

    public static final native void IRtmService_removeEventHandler(long j11, IRtmService iRtmService, long j12, IRtmServiceEventHandler iRtmServiceEventHandler);

    public static final native int IRtmService_renewToken(long j11, IRtmService iRtmService, String str);

    public static final native int IRtmService_sendMessageToPeer__SWIG_0(long j11, IRtmService iRtmService, String str, long j12, IMessage iMessage);

    public static final native int IRtmService_sendMessageToPeer__SWIG_1(long j11, IRtmService iRtmService, String str, long j12, IMessage iMessage, long j13, ISendMessageOptions iSendMessageOptions);

    public static final native int IRtmService_setChannelAttributes(long j11, IRtmService iRtmService, String str, long j12, int i11, long j13, long j14);

    public static final native int IRtmService_setLocalUserAttributes(long j11, IRtmService iRtmService, long j12, int i11, long j13);

    public static final native int IRtmService_setLogFile(long j11, IRtmService iRtmService, String str);

    public static final native int IRtmService_setLogFileSize(long j11, IRtmService iRtmService, int i11);

    public static final native int IRtmService_setLogFilter(long j11, IRtmService iRtmService, int i11);

    public static final native int IRtmService_setParameters(long j11, IRtmService iRtmService, String str);

    public static final native int IRtmService_subscribePeersOnlineStatus(long j11, IRtmService iRtmService, String[] strArr, int i11, long j12);

    public static final native int IRtmService_unsubscribePeersOnlineStatus(long j11, IRtmService iRtmService, String[] strArr, int i11, long j12);

    public static final native long MediaOperationProgress_currentSize_get(long j11, MediaOperationProgress mediaOperationProgress);

    public static final native void MediaOperationProgress_currentSize_set(long j11, MediaOperationProgress mediaOperationProgress, long j12);

    public static final native long MediaOperationProgress_totalSize_get(long j11, MediaOperationProgress mediaOperationProgress);

    public static final native void MediaOperationProgress_totalSize_set(long j11, MediaOperationProgress mediaOperationProgress, long j12);

    public static final native boolean PeerOnlineStatus_isOnline_get(long j11, PeerOnlineStatus peerOnlineStatus);

    public static final native void PeerOnlineStatus_isOnline_set(long j11, PeerOnlineStatus peerOnlineStatus, boolean z11);

    public static final native int PeerOnlineStatus_onlineState_get(long j11, PeerOnlineStatus peerOnlineStatus);

    public static final native void PeerOnlineStatus_onlineState_set(long j11, PeerOnlineStatus peerOnlineStatus, int i11);

    public static final native String PeerOnlineStatus_peerId_get(long j11, PeerOnlineStatus peerOnlineStatus);

    public static final native void PeerOnlineStatus_peerId_set(long j11, PeerOnlineStatus peerOnlineStatus, String str);

    public static final native String RtmAttribute_key_get(long j11, IRtmAttribute iRtmAttribute);

    public static final native void RtmAttribute_key_set(long j11, IRtmAttribute iRtmAttribute, String str);

    public static final native String RtmAttribute_value_get(long j11, IRtmAttribute iRtmAttribute);

    public static final native void RtmAttribute_value_set(long j11, IRtmAttribute iRtmAttribute, String str);

    public static final native long RtmChannelAttribute_LastUpdateTs_get(long j11, IRtmChannelAttribute iRtmChannelAttribute);

    public static final native String RtmChannelAttribute_LastUpdateUserId_get(long j11, IRtmChannelAttribute iRtmChannelAttribute);

    public static final native String RtmChannelAttribute_key_get(long j11, IRtmChannelAttribute iRtmChannelAttribute);

    public static final native void RtmChannelAttribute_key_set(long j11, IRtmChannelAttribute iRtmChannelAttribute, String str);

    public static final native String RtmChannelAttribute_value_get(long j11, IRtmChannelAttribute iRtmChannelAttribute);

    public static final native void RtmChannelAttribute_value_set(long j11, IRtmChannelAttribute iRtmChannelAttribute, String str);

    public static final native String RtmChannelMemberCount_channelID_get(long j11, IRtmChannelMemberCount iRtmChannelMemberCount);

    public static final native void RtmChannelMemberCount_channelID_set(long j11, IRtmChannelMemberCount iRtmChannelMemberCount, String str);

    public static final native int RtmChannelMemberCount_memberCount_get(long j11, IRtmChannelMemberCount iRtmChannelMemberCount);

    public static final native void RtmChannelMemberCount_memberCount_set(long j11, IRtmChannelMemberCount iRtmChannelMemberCount, int i11);

    public static final native int RtmServiceContext_areaCode_get(long j11, RtmServiceContext rtmServiceContext);

    public static final native void RtmServiceContext_areaCode_set(long j11, RtmServiceContext rtmServiceContext, int i11);

    public static final native boolean SendMessageOptions_enableHistoricalMessaging_get(long j11, ISendMessageOptions iSendMessageOptions);

    public static final native void SendMessageOptions_enableHistoricalMessaging_set(long j11, ISendMessageOptions iSendMessageOptions, boolean z11);

    public static final native boolean SendMessageOptions_enableOfflineMessaging_get(long j11, ISendMessageOptions iSendMessageOptions);

    public static final native void SendMessageOptions_enableOfflineMessaging_set(long j11, ISendMessageOptions iSendMessageOptions, boolean z11);

    /* renamed from: SwigDirector_IRtmServiceEventHandler_onGetChannelAttributesResult */
    public static void m137373xa39260ad(IRtmServiceEventHandler iRtmServiceEventHandler, long j11, long[] jArr, int i11, int i12) {
        IRtmChannelAttribute[] iRtmChannelAttributeArr = new IRtmChannelAttribute[i11];
        for (int i13 = 0; i13 < i11; i13++) {
            iRtmChannelAttributeArr[i13] = new IRtmChannelAttribute(jArr[i13], false);
        }
        iRtmServiceEventHandler.onGetChannelAttributesResult(j11, iRtmChannelAttributeArr, i11, ATTRIBUTE_OPERATION_ERR.swigToEnum(i12));
    }

    /* renamed from: SwigDirector_IRtmServiceEventHandler_onGetChannelMemberCountResult */
    public static void m137374xd57e81d9(IRtmServiceEventHandler iRtmServiceEventHandler, long j11, long[] jArr, int i11, int i12) {
        IRtmChannelMemberCount[] iRtmChannelMemberCountArr = new IRtmChannelMemberCount[i11];
        for (int i13 = 0; i13 < i11; i13++) {
            iRtmChannelMemberCountArr[i13] = new IRtmChannelMemberCount(jArr[i13], false);
        }
        iRtmServiceEventHandler.onGetChannelMemberCountResult(j11, iRtmChannelMemberCountArr, i11, GET_CHANNEL_MEMBER_COUNT_ERR.swigToEnum(i12));
    }

    public static void SwigDirector_IRtmServiceEventHandler_onGetUserAttributesResult(IRtmServiceEventHandler iRtmServiceEventHandler, long j11, String str, long[] jArr, int i11, int i12) {
        IRtmAttribute[] iRtmAttributeArr = new IRtmAttribute[i11];
        for (int i13 = 0; i13 < i11; i13++) {
            iRtmAttributeArr[i13] = new IRtmAttribute(jArr[i13], false);
        }
        iRtmServiceEventHandler.onGetUserAttributesResult(j11, str, iRtmAttributeArr, i11, ATTRIBUTE_OPERATION_ERR.swigToEnum(i12));
    }

    /* renamed from: SwigDirector_IRtmServiceEventHandler_onQueryPeersBySubscriptionOptionResult */
    public static void m137377x10746db(IRtmServiceEventHandler iRtmServiceEventHandler, long j11, Object[] objArr, int i11, int i12) {
        String[] strArr = new String[i11];
        for (int i13 = 0; i13 < i11; i13++) {
            strArr[i13] = (String) objArr[i13];
        }
        iRtmServiceEventHandler.onQueryPeersBySubscriptionOptionResult(j11, strArr, i11, QUERY_PEERS_BY_SUBSCRIPTION_OPTION_ERR.swigToEnum(i12));
    }

    /* renamed from: SwigDirector_IRtmServiceEventHandler_onQueryPeersOnlineStatusResult */
    public static void m137378xacc6a257(IRtmServiceEventHandler iRtmServiceEventHandler, long j11, long[] jArr, int i11, int i12) {
        PeerOnlineStatus[] peerOnlineStatusArr = new PeerOnlineStatus[i11];
        for (int i13 = 0; i13 < i11; i13++) {
            peerOnlineStatusArr[i13] = new PeerOnlineStatus(jArr[i13], false);
        }
        iRtmServiceEventHandler.onQueryPeersOnlineStatusResult(j11, peerOnlineStatusArr, i11, QUERY_PEERS_ONLINE_STATUS_ERR.swigToEnum(i12));
    }

    public static final native void delete_ChannelAttributeOptions(long j11);

    public static final native void delete_IChannelEventHandler(long j11);

    public static final native void delete_IFileMessage(long j11);

    public static final native void delete_IImageMessage(long j11);

    public static final native void delete_IRtmCallEventHandler(long j11);

    public static final native void delete_IRtmServiceEventHandler(long j11);

    public static final native void delete_MediaOperationProgress(long j11);

    public static final native void delete_PeerOnlineStatus(long j11);

    public static final native void delete_RtmAttribute(long j11);

    public static final native void delete_RtmChannelAttribute(long j11);

    public static final native void delete_RtmChannelMemberCount(long j11);

    public static final native void delete_RtmServiceContext(long j11);

    public static final native void delete_SendMessageOptions(long j11);

    public static final native long new_ChannelAttributeOptions();

    public static final native long new_IChannelEventHandler();

    public static final native long new_IRtmCallEventHandler();

    public static final native long new_IRtmServiceEventHandler();

    public static final native long new_MediaOperationProgress();

    public static final native long new_PeerOnlineStatus();

    public static final native long new_RtmAttribute();

    public static final native long new_RtmChannelAttribute(long j11);

    public static final native long new_RtmChannelMemberCount();

    public static final native long new_RtmServiceContext();

    public static final native long new_SendMessageOptions();

    public static final native int setRtmServiceContext(long j11, RtmServiceContext rtmServiceContext);

    private static final native void swig_module_init();

    public static void SwigDirector_IChannelEventHandler_onAttributesUpdated(IChannelEventHandler iChannelEventHandler, long j11, int i11) {
        ArrayList arrayList = new ArrayList(i11);
        for (int i12 = 0; i12 < i11; i12++) {
            arrayList.add(new IRtmChannelAttribute(AgoraServiceJNI.getPointerArrayElement(j11, i12), false));
        }
        iChannelEventHandler.onAttributesUpdated(arrayList);
    }

    public static void SwigDirector_IChannelEventHandler_onFileMessageReceived(IChannelEventHandler iChannelEventHandler, String str, long j11) {
        iChannelEventHandler.onFileMessageReceived(str, j11 == 0 ? null : new IFileMessage(j11, false));
    }

    public static void SwigDirector_IChannelEventHandler_onGetMembers(IChannelEventHandler iChannelEventHandler, long j11, int i11, int i12) {
        ArrayList arrayList = new ArrayList(i11);
        if (i12 == 0 && j11 != 0) {
            for (int i13 = 0; i13 < i11; i13++) {
                arrayList.add(new IChannelMember(AgoraServiceJNI.getPointerArrayElement(j11, i13), false));
            }
        }
        iChannelEventHandler.onGetMembers(arrayList, GET_MEMBERS_ERR.swigToEnum(i12));
    }

    public static void SwigDirector_IChannelEventHandler_onImageMessageReceived(IChannelEventHandler iChannelEventHandler, String str, long j11) {
        iChannelEventHandler.onImageMessageReceived(str, j11 == 0 ? null : new IImageMessage(j11, false));
    }

    public static void SwigDirector_IChannelEventHandler_onMemberJoined(IChannelEventHandler iChannelEventHandler, long j11) {
        iChannelEventHandler.onMemberJoined(j11 == 0 ? null : new IChannelMember(j11, false));
    }

    public static void SwigDirector_IChannelEventHandler_onMemberLeft(IChannelEventHandler iChannelEventHandler, long j11) {
        iChannelEventHandler.onMemberLeft(j11 == 0 ? null : new IChannelMember(j11, false));
    }

    public static void SwigDirector_IChannelEventHandler_onMessageReceived(IChannelEventHandler iChannelEventHandler, String str, long j11) {
        iChannelEventHandler.onMessageReceived(str, j11 == 0 ? null : new IMessage(j11, false));
    }

    public static void SwigDirector_IRtmCallEventHandler_onLocalInvitationAccepted(IRtmCallEventHandler iRtmCallEventHandler, long j11, String str) {
        iRtmCallEventHandler.onLocalInvitationAccepted(j11 == 0 ? null : new ILocalCallInvitation(j11, false), str);
    }

    public static void SwigDirector_IRtmCallEventHandler_onLocalInvitationCanceled(IRtmCallEventHandler iRtmCallEventHandler, long j11) {
        iRtmCallEventHandler.onLocalInvitationCanceled(j11 == 0 ? null : new ILocalCallInvitation(j11, false));
    }

    public static void SwigDirector_IRtmCallEventHandler_onLocalInvitationFailure(IRtmCallEventHandler iRtmCallEventHandler, long j11, int i11) {
        iRtmCallEventHandler.onLocalInvitationFailure(j11 == 0 ? null : new ILocalCallInvitation(j11, false), LOCAL_INVITATION_ERR_CODE.swigToEnum(i11));
    }

    /* renamed from: SwigDirector_IRtmCallEventHandler_onLocalInvitationReceivedByPeer */
    public static void m137365xef36d9e1(IRtmCallEventHandler iRtmCallEventHandler, long j11) {
        iRtmCallEventHandler.onLocalInvitationReceivedByPeer(j11 == 0 ? null : new ILocalCallInvitation(j11, false));
    }

    public static void SwigDirector_IRtmCallEventHandler_onLocalInvitationRefused(IRtmCallEventHandler iRtmCallEventHandler, long j11, String str) {
        iRtmCallEventHandler.onLocalInvitationRefused(j11 == 0 ? null : new ILocalCallInvitation(j11, false), str);
    }

    public static void SwigDirector_IRtmCallEventHandler_onRemoteInvitationAccepted(IRtmCallEventHandler iRtmCallEventHandler, long j11) {
        iRtmCallEventHandler.onRemoteInvitationAccepted(j11 == 0 ? null : new IRemoteCallInvitation(j11, false));
    }

    public static void SwigDirector_IRtmCallEventHandler_onRemoteInvitationCanceled(IRtmCallEventHandler iRtmCallEventHandler, long j11) {
        iRtmCallEventHandler.onRemoteInvitationCanceled(j11 == 0 ? null : new IRemoteCallInvitation(j11, false));
    }

    public static void SwigDirector_IRtmCallEventHandler_onRemoteInvitationFailure(IRtmCallEventHandler iRtmCallEventHandler, long j11, int i11) {
        iRtmCallEventHandler.onRemoteInvitationFailure(j11 == 0 ? null : new IRemoteCallInvitation(j11, false), REMOTE_INVITATION_ERR_CODE.swigToEnum(i11));
    }

    public static void SwigDirector_IRtmCallEventHandler_onRemoteInvitationReceived(IRtmCallEventHandler iRtmCallEventHandler, long j11) {
        iRtmCallEventHandler.onRemoteInvitationReceived(j11 == 0 ? null : new IRemoteCallInvitation(j11, false));
    }

    public static void SwigDirector_IRtmCallEventHandler_onRemoteInvitationRefused(IRtmCallEventHandler iRtmCallEventHandler, long j11) {
        iRtmCallEventHandler.onRemoteInvitationRefused(j11 == 0 ? null : new IRemoteCallInvitation(j11, false));
    }

    public static void SwigDirector_IRtmServiceEventHandler_onFileMediaUploadResult(IRtmServiceEventHandler iRtmServiceEventHandler, long j11, long j12, int i11) {
        iRtmServiceEventHandler.onFileMediaUploadResult(j11, new IFileMessage(j12, false), UPLOAD_MEDIA_ERR_CODE.swigToEnum(i11));
    }

    /* renamed from: SwigDirector_IRtmServiceEventHandler_onFileMessageReceivedFromPeer */
    public static void m137372x6ba8924c(IRtmServiceEventHandler iRtmServiceEventHandler, String str, long j11) {
        iRtmServiceEventHandler.onFileMessageReceivedFromPeer(str, j11 == 0 ? null : new IFileMessage(j11, false));
    }

    public static void SwigDirector_IRtmServiceEventHandler_onImageMediaUploadResult(IRtmServiceEventHandler iRtmServiceEventHandler, long j11, long j12, int i11) {
        iRtmServiceEventHandler.onImageMediaUploadResult(j11, new IImageMessage(j12, false), UPLOAD_MEDIA_ERR_CODE.swigToEnum(i11));
    }

    /* renamed from: SwigDirector_IRtmServiceEventHandler_onImageMessageReceivedFromPeer */
    public static void m137375x170855e5(IRtmServiceEventHandler iRtmServiceEventHandler, String str, long j11) {
        iRtmServiceEventHandler.onImageMessageReceivedFromPeer(str, j11 == 0 ? null : new IImageMessage(j11, false));
    }

    public static void SwigDirector_IRtmServiceEventHandler_onMediaDownloadingProgress(IRtmServiceEventHandler iRtmServiceEventHandler, long j11, long j12) {
        iRtmServiceEventHandler.onMediaDownloadingProgress(j11, new MediaOperationProgress(j12, false));
    }

    public static void SwigDirector_IRtmServiceEventHandler_onMediaUploadingProgress(IRtmServiceEventHandler iRtmServiceEventHandler, long j11, long j12) {
        iRtmServiceEventHandler.onMediaUploadingProgress(j11, new MediaOperationProgress(j12, false));
    }

    public static void SwigDirector_IRtmServiceEventHandler_onMessageReceivedFromPeer(IRtmServiceEventHandler iRtmServiceEventHandler, String str, long j11) {
        iRtmServiceEventHandler.onMessageReceivedFromPeer(str, j11 == 0 ? null : new IMessage(j11, false));
    }

    public static void SwigDirector_IRtmServiceEventHandler_onPeersOnlineStatusChanged(IRtmServiceEventHandler iRtmServiceEventHandler, long[] jArr, int i11) {
        PeerOnlineStatus[] peerOnlineStatusArr = new PeerOnlineStatus[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            peerOnlineStatusArr[i12] = new PeerOnlineStatus(jArr[i12], false);
        }
        iRtmServiceEventHandler.onPeersOnlineStatusChanged(peerOnlineStatusArr, i11);
    }

    public static <R> R swigToEnumOnError(int i11, @NonNull R r11) {
        Logging.m137341e("SWIG", "No enum " + r11.getClass() + " with value " + i11 + ". Use " + r11 + " instead");
        return r11;
    }

    static {
        AgoraServiceJNI.ensureNativeInitialized();
        swig_module_init();
    }

    public static void SwigDirector_IChannelEventHandler_onJoinFailure(IChannelEventHandler iChannelEventHandler, int i11) {
        iChannelEventHandler.onJoinFailure(JOIN_CHANNEL_ERR.swigToEnum(i11));
    }

    public static void SwigDirector_IChannelEventHandler_onJoinSuccess(IChannelEventHandler iChannelEventHandler) {
        iChannelEventHandler.onJoinSuccess();
    }

    public static void SwigDirector_IChannelEventHandler_onLeave(IChannelEventHandler iChannelEventHandler, int i11) {
        iChannelEventHandler.onLeave(LEAVE_CHANNEL_ERR.swigToEnum(i11));
    }

    public static void SwigDirector_IChannelEventHandler_onMemberCountUpdated(IChannelEventHandler iChannelEventHandler, int i11) {
        iChannelEventHandler.onMemberCountUpdated(i11);
    }

    public static void SwigDirector_IChannelEventHandler_onSendMessageResult(IChannelEventHandler iChannelEventHandler, long j11, int i11) {
        iChannelEventHandler.onSendMessageResult(j11, CHANNEL_MESSAGE_ERR_CODE.swigToEnum(i11));
    }

    /* renamed from: SwigDirector_IRtmServiceEventHandler_onAddOrUpdateChannelAttributesResult */
    public static void m137366xed6ff5d6(IRtmServiceEventHandler iRtmServiceEventHandler, long j11, int i11) {
        iRtmServiceEventHandler.onAddOrUpdateChannelAttributesResult(j11, ATTRIBUTE_OPERATION_ERR.swigToEnum(i11));
    }

    /* renamed from: SwigDirector_IRtmServiceEventHandler_onAddOrUpdateLocalUserAttributesResult */
    public static void m137367x701be8e9(IRtmServiceEventHandler iRtmServiceEventHandler, long j11, int i11) {
        iRtmServiceEventHandler.onAddOrUpdateLocalUserAttributesResult(j11, ATTRIBUTE_OPERATION_ERR.swigToEnum(i11));
    }

    /* renamed from: SwigDirector_IRtmServiceEventHandler_onClearChannelAttributesResult */
    public static void m137368x38e2a8d6(IRtmServiceEventHandler iRtmServiceEventHandler, long j11, int i11) {
        iRtmServiceEventHandler.onClearChannelAttributesResult(j11, ATTRIBUTE_OPERATION_ERR.swigToEnum(i11));
    }

    /* renamed from: SwigDirector_IRtmServiceEventHandler_onClearLocalUserAttributesResult */
    public static void m137369xa9addbe9(IRtmServiceEventHandler iRtmServiceEventHandler, long j11, int i11) {
        iRtmServiceEventHandler.onClearLocalUserAttributesResult(j11, ATTRIBUTE_OPERATION_ERR.swigToEnum(i11));
    }

    public static void SwigDirector_IRtmServiceEventHandler_onConnectionStateChanged(IRtmServiceEventHandler iRtmServiceEventHandler, int i11, int i12) {
        iRtmServiceEventHandler.onConnectionStateChanged(CONNECTION_STATE.swigToEnum(i11), CONNECTION_CHANGE_REASON.swigToEnum(i12));
    }

    /* renamed from: SwigDirector_IRtmServiceEventHandler_onDeleteChannelAttributesResult */
    public static void m137370x4e1f5860(IRtmServiceEventHandler iRtmServiceEventHandler, long j11, int i11) {
        iRtmServiceEventHandler.onDeleteChannelAttributesResult(j11, ATTRIBUTE_OPERATION_ERR.swigToEnum(i11));
    }

    /* renamed from: SwigDirector_IRtmServiceEventHandler_onDeleteLocalUserAttributesResult */
    public static void m137371x627cd0f3(IRtmServiceEventHandler iRtmServiceEventHandler, long j11, int i11) {
        iRtmServiceEventHandler.onDeleteLocalUserAttributesResult(j11, ATTRIBUTE_OPERATION_ERR.swigToEnum(i11));
    }

    public static void SwigDirector_IRtmServiceEventHandler_onLoginFailure(IRtmServiceEventHandler iRtmServiceEventHandler, int i11) {
        iRtmServiceEventHandler.onLoginFailure(LOGIN_ERR_CODE.swigToEnum(i11));
    }

    public static void SwigDirector_IRtmServiceEventHandler_onLoginSuccess(IRtmServiceEventHandler iRtmServiceEventHandler) {
        iRtmServiceEventHandler.onLoginSuccess();
    }

    public static void SwigDirector_IRtmServiceEventHandler_onLogout(IRtmServiceEventHandler iRtmServiceEventHandler, int i11) {
        iRtmServiceEventHandler.onLogout(LOGOUT_ERR_CODE.swigToEnum(i11));
    }

    public static void SwigDirector_IRtmServiceEventHandler_onMediaCancelResult(IRtmServiceEventHandler iRtmServiceEventHandler, long j11, int i11) {
        iRtmServiceEventHandler.onMediaCancelResult(j11, CANCEL_MEDIA_ERR_CODE.swigToEnum(i11));
    }

    public static void SwigDirector_IRtmServiceEventHandler_onMediaDownloadToFileResult(IRtmServiceEventHandler iRtmServiceEventHandler, long j11, int i11) {
        iRtmServiceEventHandler.onMediaDownloadToFileResult(j11, DOWNLOAD_MEDIA_ERR_CODE.swigToEnum(i11));
    }

    /* renamed from: SwigDirector_IRtmServiceEventHandler_onMediaDownloadToMemoryResult */
    public static void m137376x68789e59(IRtmServiceEventHandler iRtmServiceEventHandler, long j11, byte[] bArr, int i11) {
        iRtmServiceEventHandler.onMediaDownloadToMemoryResult(j11, bArr, DOWNLOAD_MEDIA_ERR_CODE.swigToEnum(i11));
    }

    public static void SwigDirector_IRtmServiceEventHandler_onRenewTokenResult(IRtmServiceEventHandler iRtmServiceEventHandler, String str, int i11) {
        iRtmServiceEventHandler.onRenewTokenResult(str, RENEW_TOKEN_ERR_CODE.swigToEnum(i11));
    }

    public static void SwigDirector_IRtmServiceEventHandler_onSendMessageResult(IRtmServiceEventHandler iRtmServiceEventHandler, long j11, int i11) {
        iRtmServiceEventHandler.onSendMessageResult(j11, PEER_MESSAGE_ERR_CODE.swigToEnum(i11));
    }

    /* renamed from: SwigDirector_IRtmServiceEventHandler_onSetChannelAttributesResult */
    public static void m137379xb9c24621(IRtmServiceEventHandler iRtmServiceEventHandler, long j11, int i11) {
        iRtmServiceEventHandler.onSetChannelAttributesResult(j11, ATTRIBUTE_OPERATION_ERR.swigToEnum(i11));
    }

    /* renamed from: SwigDirector_IRtmServiceEventHandler_onSetLocalUserAttributesResult */
    public static void m137380x711b5274(IRtmServiceEventHandler iRtmServiceEventHandler, long j11, int i11) {
        iRtmServiceEventHandler.onSetLocalUserAttributesResult(j11, ATTRIBUTE_OPERATION_ERR.swigToEnum(i11));
    }

    public static void SwigDirector_IRtmServiceEventHandler_onSubscriptionRequestResult(IRtmServiceEventHandler iRtmServiceEventHandler, long j11, int i11) {
        iRtmServiceEventHandler.onSubscriptionRequestResult(j11, PEER_SUBSCRIPTION_STATUS_ERR.swigToEnum(i11));
    }

    public static void SwigDirector_IRtmServiceEventHandler_onTokenExpired(IRtmServiceEventHandler iRtmServiceEventHandler) {
        iRtmServiceEventHandler.onTokenExpired();
    }

    public static long getLocalInvitationKey(ILocalCallInvitation iLocalCallInvitation) {
        return ILocalCallInvitation.getCPtr(iLocalCallInvitation);
    }

    public static long getRemoteInvitationKey(IRemoteCallInvitation iRemoteCallInvitation) {
        return IRemoteCallInvitation.getCPtr(iRemoteCallInvitation);
    }
}
