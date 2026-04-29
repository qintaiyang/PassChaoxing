package io.agora.rtm.jni;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public abstract class IRtmServiceEventHandler {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    public IRtmServiceEventHandler(long j11, boolean z11) {
        this.swigCMemOwn = z11;
        this.swigCPtr = j11;
    }

    public synchronized void delete() {
        try {
            long j11 = this.swigCPtr;
            if (j11 != 0) {
                if (this.swigCMemOwn) {
                    this.swigCMemOwn = false;
                    AgoraRtmServiceJNI.delete_IRtmServiceEventHandler(j11);
                }
                this.swigCPtr = 0L;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public abstract void onAddOrUpdateChannelAttributesResult(long j11, ATTRIBUTE_OPERATION_ERR attribute_operation_err);

    public abstract void onAddOrUpdateLocalUserAttributesResult(long j11, ATTRIBUTE_OPERATION_ERR attribute_operation_err);

    public abstract void onClearChannelAttributesResult(long j11, ATTRIBUTE_OPERATION_ERR attribute_operation_err);

    public abstract void onClearLocalUserAttributesResult(long j11, ATTRIBUTE_OPERATION_ERR attribute_operation_err);

    public abstract void onConnectionStateChanged(CONNECTION_STATE connection_state, CONNECTION_CHANGE_REASON connection_change_reason);

    public abstract void onDeleteChannelAttributesResult(long j11, ATTRIBUTE_OPERATION_ERR attribute_operation_err);

    public abstract void onDeleteLocalUserAttributesResult(long j11, ATTRIBUTE_OPERATION_ERR attribute_operation_err);

    public abstract void onFileMediaUploadResult(long j11, IFileMessage iFileMessage, UPLOAD_MEDIA_ERR_CODE upload_media_err_code);

    public abstract void onFileMessageReceivedFromPeer(String str, IFileMessage iFileMessage);

    public abstract void onGetChannelAttributesResult(long j11, IRtmChannelAttribute[] iRtmChannelAttributeArr, int i11, ATTRIBUTE_OPERATION_ERR attribute_operation_err);

    public abstract void onGetChannelMemberCountResult(long j11, IRtmChannelMemberCount[] iRtmChannelMemberCountArr, int i11, GET_CHANNEL_MEMBER_COUNT_ERR get_channel_member_count_err);

    public abstract void onGetUserAttributesResult(long j11, String str, IRtmAttribute[] iRtmAttributeArr, int i11, ATTRIBUTE_OPERATION_ERR attribute_operation_err);

    public abstract void onImageMediaUploadResult(long j11, IImageMessage iImageMessage, UPLOAD_MEDIA_ERR_CODE upload_media_err_code);

    public abstract void onImageMessageReceivedFromPeer(String str, IImageMessage iImageMessage);

    public abstract void onLoginFailure(LOGIN_ERR_CODE login_err_code);

    public abstract void onLoginSuccess();

    public abstract void onLogout(LOGOUT_ERR_CODE logout_err_code);

    public abstract void onMediaCancelResult(long j11, CANCEL_MEDIA_ERR_CODE cancel_media_err_code);

    public abstract void onMediaDownloadToFileResult(long j11, DOWNLOAD_MEDIA_ERR_CODE download_media_err_code);

    public abstract void onMediaDownloadToMemoryResult(long j11, byte[] bArr, DOWNLOAD_MEDIA_ERR_CODE download_media_err_code);

    public abstract void onMediaDownloadingProgress(long j11, MediaOperationProgress mediaOperationProgress);

    public abstract void onMediaUploadingProgress(long j11, MediaOperationProgress mediaOperationProgress);

    public abstract void onMessageReceivedFromPeer(String str, IMessage iMessage);

    public abstract void onPeersOnlineStatusChanged(PeerOnlineStatus[] peerOnlineStatusArr, int i11);

    public abstract void onQueryPeersBySubscriptionOptionResult(long j11, String[] strArr, int i11, QUERY_PEERS_BY_SUBSCRIPTION_OPTION_ERR query_peers_by_subscription_option_err);

    public abstract void onQueryPeersOnlineStatusResult(long j11, PeerOnlineStatus[] peerOnlineStatusArr, int i11, QUERY_PEERS_ONLINE_STATUS_ERR query_peers_online_status_err);

    public abstract void onRenewTokenResult(String str, RENEW_TOKEN_ERR_CODE renew_token_err_code);

    public abstract void onSendMessageResult(long j11, PEER_MESSAGE_ERR_CODE peer_message_err_code);

    public abstract void onSetChannelAttributesResult(long j11, ATTRIBUTE_OPERATION_ERR attribute_operation_err);

    public abstract void onSetLocalUserAttributesResult(long j11, ATTRIBUTE_OPERATION_ERR attribute_operation_err);

    public abstract void onSubscriptionRequestResult(long j11, PEER_SUBSCRIPTION_STATUS_ERR peer_subscription_status_err);

    public abstract void onTokenExpired();

    public void swigDirectorDisconnect() {
        this.swigCMemOwn = false;
    }

    public void swigReleaseOwnership() {
        this.swigCMemOwn = false;
        AgoraRtmServiceJNI.IRtmServiceEventHandler_change_ownership(this, this.swigCPtr, false);
    }

    public void swigTakeOwnership() {
        this.swigCMemOwn = true;
        AgoraRtmServiceJNI.IRtmServiceEventHandler_change_ownership(this, this.swigCPtr, true);
    }

    public static long getCPtr(IRtmServiceEventHandler iRtmServiceEventHandler) {
        if (iRtmServiceEventHandler == null) {
            return 0L;
        }
        return iRtmServiceEventHandler.swigCPtr;
    }

    public IRtmServiceEventHandler() {
        this(AgoraRtmServiceJNI.new_IRtmServiceEventHandler(), true);
        AgoraRtmServiceJNI.IRtmServiceEventHandler_director_connect(this, this.swigCPtr, this.swigCMemOwn, true);
    }

    public void finalize() {
    }
}
