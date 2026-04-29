package io.agora.rtm;

import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public interface RtmClientListener {
    void onConnectionStateChanged(int i11, int i12);

    void onFileMessageReceivedFromPeer(RtmFileMessage rtmFileMessage, String str);

    void onImageMessageReceivedFromPeer(RtmImageMessage rtmImageMessage, String str);

    void onMediaDownloadingProgress(RtmMediaOperationProgress rtmMediaOperationProgress, long j11);

    void onMediaUploadingProgress(RtmMediaOperationProgress rtmMediaOperationProgress, long j11);

    void onMessageReceived(RtmMessage rtmMessage, String str);

    void onPeersOnlineStatusChanged(Map<String, Integer> map);

    void onTokenExpired();
}
