package io.agora.rtm.internal;

import io.agora.common.AgoraServiceJNI;
import io.agora.common.Logging;
import io.agora.common.LruCache;
import io.agora.common.annotation.NonNull;
import io.agora.rtm.ChannelAttributeOptions;
import io.agora.rtm.ErrorInfo;
import io.agora.rtm.ResultCallback;
import io.agora.rtm.RtmAttribute;
import io.agora.rtm.RtmCallManager;
import io.agora.rtm.RtmChannel;
import io.agora.rtm.RtmChannelAttribute;
import io.agora.rtm.RtmChannelListener;
import io.agora.rtm.RtmChannelMemberCount;
import io.agora.rtm.RtmClient;
import io.agora.rtm.RtmClientListener;
import io.agora.rtm.RtmFileMessage;
import io.agora.rtm.RtmImageMessage;
import io.agora.rtm.RtmMediaOperationProgress;
import io.agora.rtm.RtmMessage;
import io.agora.rtm.RtmRequestId;
import io.agora.rtm.SendMessageOptions;
import io.agora.rtm.jni.ATTRIBUTE_OPERATION_ERR;
import io.agora.rtm.jni.CANCEL_MEDIA_ERR_CODE;
import io.agora.rtm.jni.CONNECTION_CHANGE_REASON;
import io.agora.rtm.jni.CONNECTION_STATE;
import io.agora.rtm.jni.DOWNLOAD_MEDIA_ERR_CODE;
import io.agora.rtm.jni.GET_CHANNEL_MEMBER_COUNT_ERR;
import io.agora.rtm.jni.IChannelAttributeOptions;
import io.agora.rtm.jni.IFileMessage;
import io.agora.rtm.jni.IImageMessage;
import io.agora.rtm.jni.IMessage;
import io.agora.rtm.jni.IRtmAttribute;
import io.agora.rtm.jni.IRtmChannelAttribute;
import io.agora.rtm.jni.IRtmChannelMemberCount;
import io.agora.rtm.jni.IRtmService;
import io.agora.rtm.jni.IRtmServiceEventHandler;
import io.agora.rtm.jni.ISendMessageOptions;
import io.agora.rtm.jni.LOGIN_ERR_CODE;
import io.agora.rtm.jni.LOGOUT_ERR_CODE;
import io.agora.rtm.jni.MESSAGE_TYPE;
import io.agora.rtm.jni.MediaOperationProgress;
import io.agora.rtm.jni.PEER_MESSAGE_ERR_CODE;
import io.agora.rtm.jni.PEER_ONLINE_STATE;
import io.agora.rtm.jni.PEER_SUBSCRIPTION_OPTION;
import io.agora.rtm.jni.PEER_SUBSCRIPTION_STATUS_ERR;
import io.agora.rtm.jni.PeerOnlineStatus;
import io.agora.rtm.jni.QUERY_PEERS_BY_SUBSCRIPTION_OPTION_ERR;
import io.agora.rtm.jni.QUERY_PEERS_ONLINE_STATUS_ERR;
import io.agora.rtm.jni.RENEW_TOKEN_ERR_CODE;
import io.agora.rtm.jni.SWIGTYPE_p_long_long;
import io.agora.rtm.jni.UPLOAD_MEDIA_ERR_CODE;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
class RtmClientImpl extends RtmClient {
    private static final String TAG = "RtmClientImpl";
    private RtmClientListener mClientListener;
    private ResultCallback<Void> mLoginCallback;
    private ResultCallback<Void> mLogoutCallback;
    private RtmServiceEventHandlerNative mRtmEventHandlerNative;
    IRtmService mRtmServiceNative;
    private long mRtmServiceNativeHandle;
    private RtmCallManagerImpl rtmCallManager;
    private HashSet<RtmChannelImpl> mRefChannels = new HashSet<>();
    private final byte[] mRtmLock = new byte[0];
    private final byte[] mRtmCallbackLock = new byte[0];
    private boolean mIsInitialized = false;
    private final LruCache<String, ResultCallback<Void>> mRenewTokenCallbacks = new LruCache<>(50);
    private final LruCache<Long, ResultCallback<Void>> mSendPeerMessageCallbacks = new LruCache<>(10000);
    private final LruCache<Long, ResultCallback<Map<String, Boolean>>> mQueryOnlineStatusCallbacks = new LruCache<>(100);
    private final LruCache<Long, ResultCallback<Void>> mSubscribePeersOnlineStatusCallbacks = new LruCache<>(100);
    private final LruCache<Long, ResultCallback<Set<String>>> mQueryPeersBySubscriptionOptionCallbacks = new LruCache<>(100);
    private final LruCache<Long, ResultCallback<Void>> mSetLocalUserAttrCallbacks = new LruCache<>(100);
    private final LruCache<Long, ResultCallback<Void>> mAddOrUpdateLocalUserAttrCallbacks = new LruCache<>(100);
    private final LruCache<Long, ResultCallback<Void>> mDeleteLocalUserAttrCallbacks = new LruCache<>(100);
    private final LruCache<Long, ResultCallback<Void>> mClearLocalUserAttrCallbacks = new LruCache<>(100);
    private final LruCache<Long, ResultCallback<List<RtmAttribute>>> mGetUserAttrCallbacks = new LruCache<>(100);
    private final LruCache<Long, ResultCallback<Void>> mSetChannelAttrCallbacks = new LruCache<>(100);
    private final LruCache<Long, ResultCallback<Void>> mAddOrUpdateChannelAttrCallbacks = new LruCache<>(100);
    private final LruCache<Long, ResultCallback<Void>> mDeleteChannelAttrCallbacks = new LruCache<>(100);
    private final LruCache<Long, ResultCallback<Void>> mClearChannelAttrCallbacks = new LruCache<>(100);
    private final LruCache<Long, ResultCallback<List<RtmChannelAttribute>>> mGetChannelAttrCallbacks = new LruCache<>(100);
    private final LruCache<Long, ResultCallback<List<RtmChannelMemberCount>>> mGetChannelMemberCountCallbacks = new LruCache<>(100);
    private final LruCache<Long, ResultCallback<RtmFileMessage>> mUploadFileMediaCallbacks = new LruCache<>(100);
    private final LruCache<Long, ResultCallback<RtmImageMessage>> mUploadImageMediaCallbacks = new LruCache<>(100);
    private final LruCache<Long, ResultCallback<byte[]>> mDownloadMediaToMemoryCallbacks = new LruCache<>(100);
    private final LruCache<Long, ResultCallback<Void>> mDownloadMediaToFileCallbacks = new LruCache<>(100);
    private final LruCache<Long, ResultCallback<Void>> mCancelMediaCallbacks = new LruCache<>(100);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class RtmServiceEventHandlerNative extends IRtmServiceEventHandler {
        private RtmServiceEventHandlerNative() {
        }

        private void processAttrResultCallbackSimple(long j11, ATTRIBUTE_OPERATION_ERR attribute_operation_err, LruCache<Long, ResultCallback<Void>> lruCache) {
            ResultCallback<Void> resultCallbackRemove;
            if (attribute_operation_err == null) {
                Logging.m137341e(RtmClientImpl.TAG, "attr result callback with null error code!");
                return;
            }
            synchronized (RtmClientImpl.this.mRtmCallbackLock) {
                resultCallbackRemove = lruCache.remove(Long.valueOf(j11));
            }
            if (resultCallbackRemove == null) {
                Logging.m137341e(RtmClientImpl.TAG, "attr result callback target lost!");
            } else if (attribute_operation_err == ATTRIBUTE_OPERATION_ERR.ATTRIBUTE_OPERATION_ERR_OK) {
                resultCallbackRemove.onSuccess(null);
            } else {
                resultCallbackRemove.onFailure(new ErrorInfo(attribute_operation_err.swigValue(), attribute_operation_err.toString()));
            }
        }

        @Override // io.agora.rtm.jni.IRtmServiceEventHandler
        public void onFileMessageReceivedFromPeer(String str, IFileMessage iFileMessage) {
            if (str == null || str.isEmpty() || iFileMessage == null || RtmClientImpl.this.mClientListener == null) {
                Logging.m137346w(RtmClientImpl.TAG, "empty listener or invalid message received!");
                return;
            }
            RtmFileMessageImpl rtmFileMessageImpl = new RtmFileMessageImpl();
            rtmFileMessageImpl.setText(iFileMessage.getText());
            rtmFileMessageImpl.setSize(iFileMessage.getSize());
            rtmFileMessageImpl.setFileName(iFileMessage.getFileName());
            rtmFileMessageImpl.setMediaId(iFileMessage.getMediaId());
            rtmFileMessageImpl.setThumbnail(iFileMessage.getThumbnailData());
            rtmFileMessageImpl.setServerReceivedTs(iFileMessage.getServerReceivedTs());
            rtmFileMessageImpl.setIsOfflineMessage(iFileMessage.isOfflineMessage());
            Logging.m137344i(RtmClientImpl.TAG, "onFileMessageReceivedFromPeer, peerId: " + Logging.desensetize(str));
            RtmClientImpl.this.mClientListener.onFileMessageReceivedFromPeer(rtmFileMessageImpl, str);
        }

        @Override // io.agora.rtm.jni.IRtmServiceEventHandler
        public void onImageMessageReceivedFromPeer(String str, IImageMessage iImageMessage) {
            if (str == null || str.isEmpty() || iImageMessage == null || RtmClientImpl.this.mClientListener == null) {
                Logging.m137346w(RtmClientImpl.TAG, "empty listener or invalid message received!");
                return;
            }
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
            Logging.m137344i(RtmClientImpl.TAG, "onImageMessageReceivedFromPeer, peerId: " + Logging.desensetize(str));
            RtmClientImpl.this.mClientListener.onImageMessageReceivedFromPeer(rtmImageMessageImpl, str);
        }

        @Override // io.agora.rtm.jni.IRtmServiceEventHandler
        public void onMessageReceivedFromPeer(String str, IMessage iMessage) {
            if (str == null || str.isEmpty() || iMessage == null || RtmClientImpl.this.mClientListener == null) {
                Logging.m137346w(RtmClientImpl.TAG, "empty listener or invalid message received!");
                return;
            }
            RtmMessageImpl rtmMessageImpl = iMessage.getMessageType() == MESSAGE_TYPE.MESSAGE_TYPE_TEXT ? new RtmMessageImpl(iMessage.getText(), iMessage.getServerReceivedTs(), iMessage.isOfflineMessage()) : iMessage.getMessageType() == MESSAGE_TYPE.MESSAGE_TYPE_RAW ? new RtmMessageImpl(iMessage.getRawMessageData(), iMessage.getText(), iMessage.getServerReceivedTs(), iMessage.isOfflineMessage()) : null;
            Logging.m137344i(RtmClientImpl.TAG, "onMessageReceivedFromPeer, peerId: " + Logging.desensetize(str));
            RtmClientImpl.this.mClientListener.onMessageReceived(rtmMessageImpl, str);
        }

        @Override // io.agora.rtm.jni.IRtmServiceEventHandler
        public void onTokenExpired() {
            if (RtmClientImpl.this.mClientListener == null) {
                Logging.m137346w(RtmClientImpl.TAG, "no listener for token expiration!");
            } else {
                Logging.m137344i(RtmClientImpl.TAG, "token expired");
                RtmClientImpl.this.mClientListener.onTokenExpired();
            }
        }

        @Override // io.agora.rtm.jni.IRtmServiceEventHandler
        public void onAddOrUpdateChannelAttributesResult(long j11, ATTRIBUTE_OPERATION_ERR attribute_operation_err) {
            Logging.m137344i(RtmClientImpl.TAG, "onAddOrUpdateChannelAttributesResult: " + attribute_operation_err);
            processAttrResultCallbackSimple(j11, attribute_operation_err, RtmClientImpl.this.mAddOrUpdateChannelAttrCallbacks);
        }

        @Override // io.agora.rtm.jni.IRtmServiceEventHandler
        public void onAddOrUpdateLocalUserAttributesResult(long j11, ATTRIBUTE_OPERATION_ERR attribute_operation_err) {
            Logging.m137344i(RtmClientImpl.TAG, "onAddOrUpdateLocalUserAttributesResult: " + attribute_operation_err);
            processAttrResultCallbackSimple(j11, attribute_operation_err, RtmClientImpl.this.mAddOrUpdateLocalUserAttrCallbacks);
        }

        @Override // io.agora.rtm.jni.IRtmServiceEventHandler
        public void onClearChannelAttributesResult(long j11, ATTRIBUTE_OPERATION_ERR attribute_operation_err) {
            Logging.m137344i(RtmClientImpl.TAG, "onClearChannelAttributesResult: " + attribute_operation_err);
            processAttrResultCallbackSimple(j11, attribute_operation_err, RtmClientImpl.this.mClearChannelAttrCallbacks);
        }

        @Override // io.agora.rtm.jni.IRtmServiceEventHandler
        public void onClearLocalUserAttributesResult(long j11, ATTRIBUTE_OPERATION_ERR attribute_operation_err) {
            Logging.m137344i(RtmClientImpl.TAG, "onClearLocalUserAttributesResult: " + attribute_operation_err);
            processAttrResultCallbackSimple(j11, attribute_operation_err, RtmClientImpl.this.mClearLocalUserAttrCallbacks);
        }

        @Override // io.agora.rtm.jni.IRtmServiceEventHandler
        public void onConnectionStateChanged(CONNECTION_STATE connection_state, CONNECTION_CHANGE_REASON connection_change_reason) {
            Logging.m137344i(RtmClientImpl.TAG, "onConnectionStateChanged, state: " + connection_state + " reason: " + connection_change_reason);
            if (connection_state != null && connection_change_reason != null) {
                if (RtmClientImpl.this.mClientListener == null) {
                    Logging.m137346w(RtmClientImpl.TAG, "empty client listener!");
                } else {
                    RtmClientImpl.this.mClientListener.onConnectionStateChanged(connection_state.swigValue(), connection_change_reason.swigValue());
                }
            }
        }

        @Override // io.agora.rtm.jni.IRtmServiceEventHandler
        public void onDeleteChannelAttributesResult(long j11, ATTRIBUTE_OPERATION_ERR attribute_operation_err) {
            Logging.m137344i(RtmClientImpl.TAG, "onDeleteChannelAttributesResult: " + attribute_operation_err);
            processAttrResultCallbackSimple(j11, attribute_operation_err, RtmClientImpl.this.mDeleteChannelAttrCallbacks);
        }

        @Override // io.agora.rtm.jni.IRtmServiceEventHandler
        public void onDeleteLocalUserAttributesResult(long j11, ATTRIBUTE_OPERATION_ERR attribute_operation_err) {
            Logging.m137344i(RtmClientImpl.TAG, "onDeleteLocalUserAttributesResult: " + attribute_operation_err);
            processAttrResultCallbackSimple(j11, attribute_operation_err, RtmClientImpl.this.mDeleteLocalUserAttrCallbacks);
        }

        @Override // io.agora.rtm.jni.IRtmServiceEventHandler
        public void onFileMediaUploadResult(long j11, IFileMessage iFileMessage, UPLOAD_MEDIA_ERR_CODE upload_media_err_code) {
            ResultCallback resultCallback;
            Logging.m137344i(RtmClientImpl.TAG, "onFileMediaUploadResult, requestId: " + j11 + ", err: " + upload_media_err_code);
            if (upload_media_err_code != null) {
                synchronized (RtmClientImpl.this.mRtmCallbackLock) {
                    resultCallback = (ResultCallback) RtmClientImpl.this.mUploadFileMediaCallbacks.remove(Long.valueOf(j11));
                }
                if (resultCallback != null) {
                    if (upload_media_err_code == UPLOAD_MEDIA_ERR_CODE.UPLOAD_MEDIA_ERR_OK) {
                        RtmFileMessageImpl rtmFileMessageImpl = new RtmFileMessageImpl();
                        rtmFileMessageImpl.setText(iFileMessage.getText());
                        rtmFileMessageImpl.setSize(iFileMessage.getSize());
                        rtmFileMessageImpl.setFileName(iFileMessage.getFileName());
                        rtmFileMessageImpl.setMediaId(iFileMessage.getMediaId());
                        rtmFileMessageImpl.setThumbnail(iFileMessage.getThumbnailData());
                        resultCallback.onSuccess(rtmFileMessageImpl);
                        return;
                    }
                    resultCallback.onFailure(new ErrorInfo(upload_media_err_code.swigValue(), upload_media_err_code.toString()));
                }
            }
        }

        @Override // io.agora.rtm.jni.IRtmServiceEventHandler
        public void onGetChannelAttributesResult(long j11, IRtmChannelAttribute[] iRtmChannelAttributeArr, int i11, ATTRIBUTE_OPERATION_ERR attribute_operation_err) {
            ResultCallback resultCallback;
            Logging.m137344i(RtmClientImpl.TAG, "onGetChannelAttributesResult: " + attribute_operation_err);
            if (attribute_operation_err != null) {
                synchronized (RtmClientImpl.this.mRtmCallbackLock) {
                    resultCallback = (ResultCallback) RtmClientImpl.this.mGetChannelAttrCallbacks.remove(Long.valueOf(j11));
                }
                if (resultCallback == null) {
                    Logging.m137341e(RtmClientImpl.TAG, "onGetChannelAttributesResult: callback target lost!");
                    return;
                }
                if (attribute_operation_err == ATTRIBUTE_OPERATION_ERR.ATTRIBUTE_OPERATION_ERR_OK) {
                    ArrayList arrayList = new ArrayList();
                    for (IRtmChannelAttribute iRtmChannelAttribute : iRtmChannelAttributeArr) {
                        arrayList.add(new RtmChannelAttribute(iRtmChannelAttribute.getKey(), iRtmChannelAttribute.getValue(), iRtmChannelAttribute.getLastUpdateUserId(), iRtmChannelAttribute.getLastUpdateTs()));
                    }
                    resultCallback.onSuccess(arrayList);
                    return;
                }
                resultCallback.onFailure(new ErrorInfo(attribute_operation_err.swigValue(), attribute_operation_err.toString()));
                return;
            }
            Logging.m137341e(RtmClientImpl.TAG, "onGetChannelAttributesResult: null error code!");
        }

        @Override // io.agora.rtm.jni.IRtmServiceEventHandler
        public void onGetChannelMemberCountResult(long j11, IRtmChannelMemberCount[] iRtmChannelMemberCountArr, int i11, GET_CHANNEL_MEMBER_COUNT_ERR get_channel_member_count_err) {
            ResultCallback resultCallback;
            Logging.m137344i(RtmClientImpl.TAG, "onGetChannelMemberCountResult: " + get_channel_member_count_err);
            if (get_channel_member_count_err != null) {
                synchronized (RtmClientImpl.this.mRtmCallbackLock) {
                    resultCallback = (ResultCallback) RtmClientImpl.this.mGetChannelMemberCountCallbacks.remove(Long.valueOf(j11));
                }
                if (resultCallback == null) {
                    Logging.m137341e(RtmClientImpl.TAG, "onGetChannelMemberCountResult: callback target lost!");
                    return;
                }
                if (get_channel_member_count_err == GET_CHANNEL_MEMBER_COUNT_ERR.GET_CHANNEL_MEMBER_COUNT_ERR_OK) {
                    ArrayList arrayList = new ArrayList();
                    for (IRtmChannelMemberCount iRtmChannelMemberCount : iRtmChannelMemberCountArr) {
                        arrayList.add(new RtmChannelMemberCount(iRtmChannelMemberCount.getChannelID(), iRtmChannelMemberCount.getMemberCount()));
                    }
                    resultCallback.onSuccess(arrayList);
                    return;
                }
                resultCallback.onFailure(new ErrorInfo(get_channel_member_count_err.swigValue(), get_channel_member_count_err.toString()));
                return;
            }
            Logging.m137341e(RtmClientImpl.TAG, "onGetChannelMemberCountResult: null error code!");
        }

        @Override // io.agora.rtm.jni.IRtmServiceEventHandler
        public void onGetUserAttributesResult(long j11, String str, IRtmAttribute[] iRtmAttributeArr, int i11, ATTRIBUTE_OPERATION_ERR attribute_operation_err) {
            ResultCallback resultCallback;
            Logging.m137344i(RtmClientImpl.TAG, "onGetUserAttributesResult: " + attribute_operation_err);
            if (attribute_operation_err != null) {
                synchronized (RtmClientImpl.this.mRtmCallbackLock) {
                    resultCallback = (ResultCallback) RtmClientImpl.this.mGetUserAttrCallbacks.remove(Long.valueOf(j11));
                }
                if (resultCallback == null) {
                    Logging.m137341e(RtmClientImpl.TAG, "onGetUserAttributesResult: callback target lost!");
                    return;
                }
                if (attribute_operation_err == ATTRIBUTE_OPERATION_ERR.ATTRIBUTE_OPERATION_ERR_OK) {
                    ArrayList arrayList = new ArrayList();
                    for (IRtmAttribute iRtmAttribute : iRtmAttributeArr) {
                        arrayList.add(new RtmAttribute(iRtmAttribute.getKey(), iRtmAttribute.getValue()));
                    }
                    resultCallback.onSuccess(arrayList);
                    return;
                }
                resultCallback.onFailure(new ErrorInfo(attribute_operation_err.swigValue(), attribute_operation_err.toString()));
                return;
            }
            Logging.m137341e(RtmClientImpl.TAG, "onGetUserAttributesResult: null error code!");
        }

        @Override // io.agora.rtm.jni.IRtmServiceEventHandler
        public void onImageMediaUploadResult(long j11, IImageMessage iImageMessage, UPLOAD_MEDIA_ERR_CODE upload_media_err_code) {
            ResultCallback resultCallback;
            Logging.m137344i(RtmClientImpl.TAG, "onImageMediaUploadResult, requestId: " + j11 + ", err: " + upload_media_err_code);
            if (upload_media_err_code != null) {
                synchronized (RtmClientImpl.this.mRtmCallbackLock) {
                    resultCallback = (ResultCallback) RtmClientImpl.this.mUploadImageMediaCallbacks.remove(Long.valueOf(j11));
                }
                if (resultCallback != null) {
                    if (upload_media_err_code == UPLOAD_MEDIA_ERR_CODE.UPLOAD_MEDIA_ERR_OK) {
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
                        resultCallback.onSuccess(rtmImageMessageImpl);
                        return;
                    }
                    resultCallback.onFailure(new ErrorInfo(upload_media_err_code.swigValue(), upload_media_err_code.toString()));
                }
            }
        }

        @Override // io.agora.rtm.jni.IRtmServiceEventHandler
        public void onLoginFailure(LOGIN_ERR_CODE login_err_code) {
            ResultCallback resultCallback;
            Logging.m137341e(RtmClientImpl.TAG, "onLoginFailure, err: " + login_err_code);
            if (login_err_code != null) {
                synchronized (RtmClientImpl.this.mRtmCallbackLock) {
                    try {
                        resultCallback = null;
                        if (RtmClientImpl.this.mLoginCallback != null) {
                            ResultCallback resultCallback2 = RtmClientImpl.this.mLoginCallback;
                            RtmClientImpl.this.mLoginCallback = null;
                            resultCallback = resultCallback2;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                if (resultCallback != null) {
                    resultCallback.onFailure(new ErrorInfo(login_err_code.swigValue(), login_err_code.toString()));
                }
            }
        }

        @Override // io.agora.rtm.jni.IRtmServiceEventHandler
        public void onLoginSuccess() {
            ResultCallback resultCallback;
            Logging.m137344i(RtmClientImpl.TAG, "onLoginSuccess");
            synchronized (RtmClientImpl.this.mRtmCallbackLock) {
                try {
                    if (RtmClientImpl.this.mLoginCallback != null) {
                        resultCallback = RtmClientImpl.this.mLoginCallback;
                        RtmClientImpl.this.mLoginCallback = null;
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

        @Override // io.agora.rtm.jni.IRtmServiceEventHandler
        public void onLogout(LOGOUT_ERR_CODE logout_err_code) {
            ResultCallback resultCallback;
            Logging.m137344i(RtmClientImpl.TAG, "onLogout, err: " + logout_err_code);
            if (logout_err_code != null) {
                synchronized (RtmClientImpl.this.mRtmCallbackLock) {
                    try {
                        if (RtmClientImpl.this.mLogoutCallback != null) {
                            resultCallback = RtmClientImpl.this.mLogoutCallback;
                            RtmClientImpl.this.mLogoutCallback = null;
                        } else {
                            resultCallback = null;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                if (resultCallback != null) {
                    if (logout_err_code == LOGOUT_ERR_CODE.LOGOUT_ERR_OK) {
                        resultCallback.onSuccess(null);
                    } else {
                        resultCallback.onFailure(new ErrorInfo(logout_err_code.swigValue(), logout_err_code.toString()));
                    }
                }
            }
        }

        @Override // io.agora.rtm.jni.IRtmServiceEventHandler
        public void onMediaCancelResult(long j11, CANCEL_MEDIA_ERR_CODE cancel_media_err_code) {
            ResultCallback resultCallback;
            Logging.m137344i(RtmClientImpl.TAG, "onMediaCancelResult, requestId: " + j11 + ", err: " + cancel_media_err_code);
            if (cancel_media_err_code != null) {
                synchronized (RtmClientImpl.this.mRtmCallbackLock) {
                    resultCallback = (ResultCallback) RtmClientImpl.this.mCancelMediaCallbacks.remove(Long.valueOf(j11));
                }
                if (resultCallback != null) {
                    if (cancel_media_err_code == CANCEL_MEDIA_ERR_CODE.CANCEL_MEDIA_ERR_OK) {
                        resultCallback.onSuccess(null);
                    } else {
                        resultCallback.onFailure(new ErrorInfo(cancel_media_err_code.swigValue(), cancel_media_err_code.toString()));
                    }
                }
            }
        }

        @Override // io.agora.rtm.jni.IRtmServiceEventHandler
        public void onMediaDownloadToFileResult(long j11, DOWNLOAD_MEDIA_ERR_CODE download_media_err_code) {
            ResultCallback resultCallback;
            Logging.m137344i(RtmClientImpl.TAG, "onMediaDownloadToFileResult, requestId: " + j11 + ", err: " + download_media_err_code);
            if (download_media_err_code != null) {
                synchronized (RtmClientImpl.this.mRtmCallbackLock) {
                    resultCallback = (ResultCallback) RtmClientImpl.this.mDownloadMediaToFileCallbacks.remove(Long.valueOf(j11));
                }
                if (resultCallback != null) {
                    if (download_media_err_code == DOWNLOAD_MEDIA_ERR_CODE.DOWNLOAD_MEDIA_ERR_OK) {
                        resultCallback.onSuccess(null);
                    } else {
                        resultCallback.onFailure(new ErrorInfo(download_media_err_code.swigValue(), download_media_err_code.toString()));
                    }
                }
            }
        }

        @Override // io.agora.rtm.jni.IRtmServiceEventHandler
        public void onMediaDownloadToMemoryResult(long j11, byte[] bArr, DOWNLOAD_MEDIA_ERR_CODE download_media_err_code) {
            ResultCallback resultCallback;
            Logging.m137344i(RtmClientImpl.TAG, "onMediaDownloadToMemoryResult, requestId: " + j11 + ", err: " + download_media_err_code);
            if (download_media_err_code != null) {
                synchronized (RtmClientImpl.this.mRtmCallbackLock) {
                    resultCallback = (ResultCallback) RtmClientImpl.this.mDownloadMediaToMemoryCallbacks.remove(Long.valueOf(j11));
                }
                if (resultCallback != null) {
                    if (download_media_err_code == DOWNLOAD_MEDIA_ERR_CODE.DOWNLOAD_MEDIA_ERR_OK) {
                        resultCallback.onSuccess(bArr);
                    } else {
                        resultCallback.onFailure(new ErrorInfo(download_media_err_code.swigValue(), download_media_err_code.toString()));
                    }
                }
            }
        }

        @Override // io.agora.rtm.jni.IRtmServiceEventHandler
        public void onMediaDownloadingProgress(long j11, MediaOperationProgress mediaOperationProgress) {
            Logging.m137344i(RtmClientImpl.TAG, "onMediaDownloadingProgress, requestId: " + j11 + ", totalSize: " + mediaOperationProgress.getTotalSize() + ", currentSize: " + mediaOperationProgress.getCurrentSize());
            RtmMediaOperationProgress rtmMediaOperationProgress = new RtmMediaOperationProgress();
            rtmMediaOperationProgress.totalSize = mediaOperationProgress.getTotalSize();
            rtmMediaOperationProgress.currentSize = mediaOperationProgress.getCurrentSize();
            RtmClientImpl.this.mClientListener.onMediaDownloadingProgress(rtmMediaOperationProgress, j11);
        }

        @Override // io.agora.rtm.jni.IRtmServiceEventHandler
        public void onMediaUploadingProgress(long j11, MediaOperationProgress mediaOperationProgress) {
            Logging.m137344i(RtmClientImpl.TAG, "onMediaUploadingProgress, requestId: " + j11 + ", totalSize: " + mediaOperationProgress.getTotalSize() + ", currentSize: " + mediaOperationProgress.getCurrentSize());
            RtmMediaOperationProgress rtmMediaOperationProgress = new RtmMediaOperationProgress();
            rtmMediaOperationProgress.totalSize = mediaOperationProgress.getTotalSize();
            rtmMediaOperationProgress.currentSize = mediaOperationProgress.getCurrentSize();
            RtmClientImpl.this.mClientListener.onMediaUploadingProgress(rtmMediaOperationProgress, j11);
        }

        @Override // io.agora.rtm.jni.IRtmServiceEventHandler
        public void onPeersOnlineStatusChanged(PeerOnlineStatus[] peerOnlineStatusArr, int i11) {
            Logging.m137344i(RtmClientImpl.TAG, "onPeersOnlineStatusChanged");
            if (peerOnlineStatusArr != null && i11 > 0) {
                if (RtmClientImpl.this.mClientListener == null) {
                    Logging.m137346w(RtmClientImpl.TAG, "empty client listener!");
                    return;
                }
                HashMap map = new HashMap();
                for (PeerOnlineStatus peerOnlineStatus : peerOnlineStatusArr) {
                    map.put(peerOnlineStatus.getPeerId(), Integer.valueOf(RtmClientImpl.this.covertPeerOnlineState(peerOnlineStatus.getOnlineState())));
                }
                RtmClientImpl.this.mClientListener.onPeersOnlineStatusChanged(map);
            }
        }

        @Override // io.agora.rtm.jni.IRtmServiceEventHandler
        public void onQueryPeersBySubscriptionOptionResult(long j11, String[] strArr, int i11, QUERY_PEERS_BY_SUBSCRIPTION_OPTION_ERR query_peers_by_subscription_option_err) {
            ResultCallback resultCallback;
            Logging.m137344i(RtmClientImpl.TAG, "onQueryPeersBySubscriptionOptionResult, err: " + query_peers_by_subscription_option_err);
            if (query_peers_by_subscription_option_err != null) {
                synchronized (RtmClientImpl.this.mRtmCallbackLock) {
                    resultCallback = (ResultCallback) RtmClientImpl.this.mQueryPeersBySubscriptionOptionCallbacks.remove(Long.valueOf(j11));
                }
                if (resultCallback != null) {
                    if (query_peers_by_subscription_option_err == QUERY_PEERS_BY_SUBSCRIPTION_OPTION_ERR.QUERY_PEERS_BY_SUBSCRIPTION_OPTION_ERR_OK) {
                        HashSet hashSet = new HashSet(i11);
                        for (String str : strArr) {
                            hashSet.add(str);
                        }
                        resultCallback.onSuccess(hashSet);
                        return;
                    }
                    resultCallback.onFailure(new ErrorInfo(query_peers_by_subscription_option_err.swigValue(), query_peers_by_subscription_option_err.toString()));
                }
            }
        }

        @Override // io.agora.rtm.jni.IRtmServiceEventHandler
        public void onQueryPeersOnlineStatusResult(long j11, PeerOnlineStatus[] peerOnlineStatusArr, int i11, QUERY_PEERS_ONLINE_STATUS_ERR query_peers_online_status_err) {
            ResultCallback resultCallback;
            Logging.m137344i(RtmClientImpl.TAG, "onQueryPeersOnlineStatusResult, err: " + query_peers_online_status_err);
            if (query_peers_online_status_err != null) {
                synchronized (RtmClientImpl.this.mRtmCallbackLock) {
                    resultCallback = (ResultCallback) RtmClientImpl.this.mQueryOnlineStatusCallbacks.remove(Long.valueOf(j11));
                }
                if (resultCallback != null) {
                    if (query_peers_online_status_err == QUERY_PEERS_ONLINE_STATUS_ERR.QUERY_PEERS_ONLINE_STATUS_ERR_OK) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap(i11);
                        if (peerOnlineStatusArr != null) {
                            for (PeerOnlineStatus peerOnlineStatus : peerOnlineStatusArr) {
                                linkedHashMap.put(peerOnlineStatus.getPeerId(), Boolean.valueOf(peerOnlineStatus.getIsOnline()));
                            }
                        }
                        resultCallback.onSuccess(linkedHashMap);
                        return;
                    }
                    resultCallback.onFailure(new ErrorInfo(query_peers_online_status_err.swigValue(), query_peers_online_status_err.toString()));
                }
            }
        }

        @Override // io.agora.rtm.jni.IRtmServiceEventHandler
        public void onRenewTokenResult(String str, RENEW_TOKEN_ERR_CODE renew_token_err_code) {
            ResultCallback resultCallback;
            Logging.m137344i(RtmClientImpl.TAG, "onRenewTokenResult, err: " + renew_token_err_code);
            if (renew_token_err_code != null) {
                synchronized (RtmClientImpl.this.mRtmCallbackLock) {
                    resultCallback = (ResultCallback) RtmClientImpl.this.mRenewTokenCallbacks.remove(str);
                }
                if (resultCallback != null) {
                    if (renew_token_err_code == RENEW_TOKEN_ERR_CODE.RENEW_TOKEN_ERR_OK) {
                        resultCallback.onSuccess(null);
                    } else {
                        resultCallback.onFailure(new ErrorInfo(renew_token_err_code.swigValue(), renew_token_err_code.toString()));
                    }
                }
            }
        }

        @Override // io.agora.rtm.jni.IRtmServiceEventHandler
        public void onSendMessageResult(long j11, PEER_MESSAGE_ERR_CODE peer_message_err_code) {
            ResultCallback resultCallback;
            Logging.m137344i(RtmClientImpl.TAG, "onSendMessageResult, messageId: " + j11 + " err: " + peer_message_err_code);
            if (peer_message_err_code != null) {
                synchronized (RtmClientImpl.this.mRtmCallbackLock) {
                    resultCallback = (ResultCallback) RtmClientImpl.this.mSendPeerMessageCallbacks.remove(Long.valueOf(j11));
                }
                if (resultCallback != null) {
                    if (peer_message_err_code == PEER_MESSAGE_ERR_CODE.PEER_MESSAGE_ERR_OK) {
                        resultCallback.onSuccess(null);
                    } else {
                        resultCallback.onFailure(new ErrorInfo(peer_message_err_code.swigValue(), peer_message_err_code.toString()));
                    }
                }
            }
        }

        @Override // io.agora.rtm.jni.IRtmServiceEventHandler
        public void onSetChannelAttributesResult(long j11, ATTRIBUTE_OPERATION_ERR attribute_operation_err) {
            Logging.m137344i(RtmClientImpl.TAG, "onSetChannelAttributesResult: " + attribute_operation_err);
            processAttrResultCallbackSimple(j11, attribute_operation_err, RtmClientImpl.this.mSetChannelAttrCallbacks);
        }

        @Override // io.agora.rtm.jni.IRtmServiceEventHandler
        public void onSetLocalUserAttributesResult(long j11, ATTRIBUTE_OPERATION_ERR attribute_operation_err) {
            Logging.m137344i(RtmClientImpl.TAG, "onSetLocalUserAttributesResult: " + attribute_operation_err);
            processAttrResultCallbackSimple(j11, attribute_operation_err, RtmClientImpl.this.mSetLocalUserAttrCallbacks);
        }

        @Override // io.agora.rtm.jni.IRtmServiceEventHandler
        public void onSubscriptionRequestResult(long j11, PEER_SUBSCRIPTION_STATUS_ERR peer_subscription_status_err) {
            ResultCallback resultCallback;
            Logging.m137344i(RtmClientImpl.TAG, "onSubscriptionRequestResult, err: " + peer_subscription_status_err);
            if (peer_subscription_status_err != null) {
                synchronized (RtmClientImpl.this.mRtmCallbackLock) {
                    resultCallback = (ResultCallback) RtmClientImpl.this.mSubscribePeersOnlineStatusCallbacks.remove(Long.valueOf(j11));
                }
                if (resultCallback != null) {
                    if (peer_subscription_status_err == PEER_SUBSCRIPTION_STATUS_ERR.PEER_SUBSCRIPTION_STATUS_ERR_OK) {
                        resultCallback.onSuccess(null);
                    } else {
                        resultCallback.onFailure(new ErrorInfo(peer_subscription_status_err.swigValue(), peer_subscription_status_err.toString()));
                    }
                }
            }
        }
    }

    private int setParameter(String str, boolean z11) {
        return setParameters(formatString("{\"%s\":%b}", str, Boolean.valueOf(z11)));
    }

    private int setParameterObject(String str, String str2) {
        return setParameters(formatString("{\"%s\":%s}", str, str2));
    }

    @Override // io.agora.rtm.RtmClient
    public RtmMessage createMessage() {
        return new RtmMessageImpl("");
    }

    @Override // io.agora.rtm.RtmClient
    public void sendMessageToPeer(String str, RtmMessage rtmMessage, ResultCallback<Void> resultCallback) {
        sendMessageToPeer(str, rtmMessage, null, resultCallback);
    }

    private IChannelAttributeOptions convertChannelAttrOptToInternal(@NonNull ChannelAttributeOptions channelAttributeOptions) {
        IChannelAttributeOptions iChannelAttributeOptions = new IChannelAttributeOptions();
        iChannelAttributeOptions.setEnableNotificationToChannelMembers(channelAttributeOptions.getEnableNotificationToChannelMembers());
        return iChannelAttributeOptions;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int covertPeerOnlineState(PEER_ONLINE_STATE peer_online_state) {
        if (peer_online_state == PEER_ONLINE_STATE.PEER_ONLINE_STATE_ONLINE) {
            return 0;
        }
        if (peer_online_state == PEER_ONLINE_STATE.PEER_ONLINE_STATE_UNREACHABLE) {
            return 1;
        }
        return peer_online_state == PEER_ONLINE_STATE.PEER_ONLINE_STATE_OFFLINE ? 2 : -1;
    }

    private static String formatString(String str, Object... objArr) {
        return String.format(Locale.US, str, objArr);
    }

    private void initRtmService(RtmSdkContext rtmSdkContext, String str) throws IllegalArgumentException {
        if (rtmSdkContext == null || str == null || str.isEmpty()) {
            Logging.m137341e(TAG, "empty context or appId!");
            throw new IllegalArgumentException();
        }
        String configDir = rtmSdkContext.getConfigDir();
        String dataDir = rtmSdkContext.getDataDir();
        String pluginDir = rtmSdkContext.getPluginDir();
        String deviceId = rtmSdkContext.getDeviceId();
        String deviceInfo = rtmSdkContext.getDeviceInfo();
        String systemInfo = rtmSdkContext.getSystemInfo();
        String str2 = TAG;
        Logging.m137344i(str2, "Initialize Agora RTM service deviceId '" + deviceId + "' deviceInfo '" + deviceInfo + "' systemInfo '" + systemInfo + "' dir '" + configDir);
        synchronized (this.mRtmLock) {
            try {
                long jCreateRtmService = AgoraServiceJNI.createRtmService(str, deviceId, deviceInfo, systemInfo, configDir, dataDir, pluginDir);
                this.mRtmServiceNativeHandle = jCreateRtmService;
                this.mRtmServiceNative = new IRtmService(jCreateRtmService, true);
                RtmServiceEventHandlerNative rtmServiceEventHandlerNative = new RtmServiceEventHandlerNative();
                this.mRtmEventHandlerNative = rtmServiceEventHandlerNative;
                int iInitialize = this.mRtmServiceNative.initialize(str, rtmServiceEventHandlerNative);
                if (iInitialize != 0) {
                    throw new IllegalArgumentException("cannot initialize Agora RTM Service, error: " + iInitialize);
                }
                this.mIsInitialized = true;
                Logging.m137339d(str2, "init done. appId: " + Logging.desensetize(str) + " this: " + this);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private boolean isNativeReady() {
        if (this.mRtmServiceNative != null) {
            return true;
        }
        Logging.m137346w(TAG, "rtm native is not ready");
        return false;
    }

    private void processAttrApiError(ATTRIBUTE_OPERATION_ERR attribute_operation_err, ResultCallback<?> resultCallback) {
        if (attribute_operation_err == ATTRIBUTE_OPERATION_ERR.ATTRIBUTE_OPERATION_ERR_OK || resultCallback == null) {
            return;
        }
        if (attribute_operation_err == null) {
            attribute_operation_err = ATTRIBUTE_OPERATION_ERR.ATTRIBUTE_OPERATION_ERR_FAILURE;
        }
        resultCallback.onFailure(new ErrorInfo(attribute_operation_err.swigValue(), attribute_operation_err.toString()));
    }

    private void processGetChannelMemberCountApiError(GET_CHANNEL_MEMBER_COUNT_ERR get_channel_member_count_err, ResultCallback<?> resultCallback) {
        if (get_channel_member_count_err == GET_CHANNEL_MEMBER_COUNT_ERR.GET_CHANNEL_MEMBER_COUNT_ERR_OK || resultCallback == null) {
            return;
        }
        if (get_channel_member_count_err == null) {
            get_channel_member_count_err = GET_CHANNEL_MEMBER_COUNT_ERR.GET_CHANNEL_MEMBER_COUNT_ERR_FAILURE;
        }
        resultCallback.onFailure(new ErrorInfo(get_channel_member_count_err.swigValue(), get_channel_member_count_err.toString()));
    }

    private int setParameter(String str, int i11) {
        return setParameters(formatString("{\"%s\":%d}", str, Integer.valueOf(i11)));
    }

    public String GetSessionId() {
        IRtmService iRtmService = this.mRtmServiceNative;
        return iRtmService == null ? "" : iRtmService.GetSessionId();
    }

    @Override // io.agora.rtm.RtmClient
    public void addOrUpdateChannelAttributes(String str, List<RtmChannelAttribute> list, ChannelAttributeOptions channelAttributeOptions, ResultCallback<Void> resultCallback) {
        ATTRIBUTE_OPERATION_ERR attribute_operation_err;
        String str2 = TAG;
        Logging.m137344i(str2, "addOrUpdateChannelAttributes");
        if (list == null || list.isEmpty()) {
            Logging.m137341e(str2, "attribute list is null or empty!");
            processAttrApiError(ATTRIBUTE_OPERATION_ERR.ATTRIBUTE_OPERATION_ERR_INVALID_ARGUMENT, resultCallback);
            return;
        }
        IRtmChannelAttribute[] iRtmChannelAttributeArrConvertChannelAttrListToInternal = convertChannelAttrListToInternal(list);
        IChannelAttributeOptions iChannelAttributeOptionsConvertChannelAttrOptToInternal = convertChannelAttrOptToInternal(channelAttributeOptions);
        SWIGTYPE_p_long_long sWIGTYPE_p_long_long = new SWIGTYPE_p_long_long();
        synchronized (this.mRtmLock) {
            try {
                if (isNativeReady()) {
                    synchronized (this.mRtmCallbackLock) {
                        try {
                            int iAddOrUpdateChannelAttributes = this.mRtmServiceNative.addOrUpdateChannelAttributes(str, iRtmChannelAttributeArrConvertChannelAttrListToInternal, iChannelAttributeOptionsConvertChannelAttrOptToInternal, sWIGTYPE_p_long_long);
                            Logging.m137344i(str2, "addOrUpdateChannelAttributes ret: " + iAddOrUpdateChannelAttributes);
                            attribute_operation_err = (ATTRIBUTE_OPERATION_ERR) RtmSdkContext.swigValueToEnumSafe(iAddOrUpdateChannelAttributes, ATTRIBUTE_OPERATION_ERR.class);
                            if (attribute_operation_err == ATTRIBUTE_OPERATION_ERR.ATTRIBUTE_OPERATION_ERR_OK && resultCallback != null) {
                                this.mAddOrUpdateChannelAttrCallbacks.put(Long.valueOf(SWIGTYPE_p_long_long.dereference(sWIGTYPE_p_long_long)), resultCallback);
                            }
                        } finally {
                        }
                    }
                } else {
                    attribute_operation_err = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        processAttrApiError(attribute_operation_err, resultCallback);
    }

    @Override // io.agora.rtm.RtmClient
    public void addOrUpdateLocalUserAttributes(List<RtmAttribute> list, ResultCallback<Void> resultCallback) {
        ATTRIBUTE_OPERATION_ERR attribute_operation_err;
        String str = TAG;
        Logging.m137344i(str, "addOrUpdateLocalUserAttributes");
        if (list == null || list.isEmpty()) {
            Logging.m137341e(str, "attribute list is null or empty!");
            processAttrApiError(ATTRIBUTE_OPERATION_ERR.ATTRIBUTE_OPERATION_ERR_INVALID_ARGUMENT, resultCallback);
            return;
        }
        IRtmAttribute[] iRtmAttributeArrConvertAttrListToInternal = convertAttrListToInternal(list);
        SWIGTYPE_p_long_long sWIGTYPE_p_long_long = new SWIGTYPE_p_long_long();
        synchronized (this.mRtmLock) {
            try {
                if (isNativeReady()) {
                    synchronized (this.mRtmCallbackLock) {
                        try {
                            int iAddOrUpdateLocalUserAttributes = this.mRtmServiceNative.addOrUpdateLocalUserAttributes(iRtmAttributeArrConvertAttrListToInternal, sWIGTYPE_p_long_long);
                            Logging.m137344i(str, "addOrUpdateLocalUserAttributes ret: " + iAddOrUpdateLocalUserAttributes);
                            attribute_operation_err = (ATTRIBUTE_OPERATION_ERR) RtmSdkContext.swigValueToEnumSafe(iAddOrUpdateLocalUserAttributes, ATTRIBUTE_OPERATION_ERR.class);
                            if (attribute_operation_err == ATTRIBUTE_OPERATION_ERR.ATTRIBUTE_OPERATION_ERR_OK && resultCallback != null) {
                                this.mAddOrUpdateLocalUserAttrCallbacks.put(Long.valueOf(SWIGTYPE_p_long_long.dereference(sWIGTYPE_p_long_long)), resultCallback);
                            }
                        } finally {
                        }
                    }
                } else {
                    attribute_operation_err = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        processAttrApiError(attribute_operation_err, resultCallback);
    }

    @Override // io.agora.rtm.RtmClient
    public void cancelMediaDownload(RtmRequestId rtmRequestId, ResultCallback<Void> resultCallback) {
        CANCEL_MEDIA_ERR_CODE cancel_media_err_code;
        String str = TAG;
        Logging.m137344i(str, "cancelMediaDownload requestId: " + rtmRequestId.getRequestId());
        synchronized (this.mRtmLock) {
            try {
                if (isNativeReady()) {
                    synchronized (this.mRtmCallbackLock) {
                        try {
                            int iCancelMediaDownload = this.mRtmServiceNative.cancelMediaDownload(rtmRequestId.getRequestId());
                            Logging.m137344i(str, "cancelMediaDownload, ret: " + iCancelMediaDownload);
                            cancel_media_err_code = (CANCEL_MEDIA_ERR_CODE) RtmSdkContext.swigValueToEnumSafe(iCancelMediaDownload, CANCEL_MEDIA_ERR_CODE.class);
                            if (cancel_media_err_code == CANCEL_MEDIA_ERR_CODE.CANCEL_MEDIA_ERR_OK && resultCallback != null) {
                                this.mCancelMediaCallbacks.put(Long.valueOf(rtmRequestId.getRequestId()), resultCallback);
                            }
                        } finally {
                        }
                    }
                } else {
                    cancel_media_err_code = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (cancel_media_err_code == CANCEL_MEDIA_ERR_CODE.CANCEL_MEDIA_ERR_OK || resultCallback == null) {
            return;
        }
        if (cancel_media_err_code == null) {
            cancel_media_err_code = CANCEL_MEDIA_ERR_CODE.CANCEL_MEDIA_ERR_FAILURE;
        }
        resultCallback.onFailure(new ErrorInfo(cancel_media_err_code.swigValue(), cancel_media_err_code.toString()));
    }

    @Override // io.agora.rtm.RtmClient
    public void cancelMediaUpload(RtmRequestId rtmRequestId, ResultCallback<Void> resultCallback) {
        CANCEL_MEDIA_ERR_CODE cancel_media_err_code;
        String str = TAG;
        Logging.m137344i(str, "cancelMediaUpload requestId: " + rtmRequestId.getRequestId());
        synchronized (this.mRtmLock) {
            try {
                if (isNativeReady()) {
                    synchronized (this.mRtmCallbackLock) {
                        try {
                            int iCancelMediaUpload = this.mRtmServiceNative.cancelMediaUpload(rtmRequestId.getRequestId());
                            Logging.m137344i(str, "cancelMediaUpload, ret: " + iCancelMediaUpload);
                            cancel_media_err_code = (CANCEL_MEDIA_ERR_CODE) RtmSdkContext.swigValueToEnumSafe(iCancelMediaUpload, CANCEL_MEDIA_ERR_CODE.class);
                            if (cancel_media_err_code == CANCEL_MEDIA_ERR_CODE.CANCEL_MEDIA_ERR_OK && resultCallback != null) {
                                this.mCancelMediaCallbacks.put(Long.valueOf(rtmRequestId.getRequestId()), resultCallback);
                            }
                        } finally {
                        }
                    }
                } else {
                    cancel_media_err_code = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (cancel_media_err_code == CANCEL_MEDIA_ERR_CODE.CANCEL_MEDIA_ERR_OK || resultCallback == null) {
            return;
        }
        if (cancel_media_err_code == null) {
            cancel_media_err_code = CANCEL_MEDIA_ERR_CODE.CANCEL_MEDIA_ERR_FAILURE;
        }
        resultCallback.onFailure(new ErrorInfo(cancel_media_err_code.swigValue(), cancel_media_err_code.toString()));
    }

    @Override // io.agora.rtm.RtmClient
    public void clearChannelAttributes(String str, ChannelAttributeOptions channelAttributeOptions, ResultCallback<Void> resultCallback) {
        ATTRIBUTE_OPERATION_ERR attribute_operation_err;
        String str2 = TAG;
        Logging.m137344i(str2, "clearChannelAttributes");
        IChannelAttributeOptions iChannelAttributeOptionsConvertChannelAttrOptToInternal = convertChannelAttrOptToInternal(channelAttributeOptions);
        SWIGTYPE_p_long_long sWIGTYPE_p_long_long = new SWIGTYPE_p_long_long();
        synchronized (this.mRtmLock) {
            try {
                if (isNativeReady()) {
                    synchronized (this.mRtmCallbackLock) {
                        try {
                            int iClearChannelAttributes = this.mRtmServiceNative.clearChannelAttributes(str, iChannelAttributeOptionsConvertChannelAttrOptToInternal, sWIGTYPE_p_long_long);
                            Logging.m137344i(str2, "clearChannelAttributes ret: " + iClearChannelAttributes);
                            attribute_operation_err = (ATTRIBUTE_OPERATION_ERR) RtmSdkContext.swigValueToEnumSafe(iClearChannelAttributes, ATTRIBUTE_OPERATION_ERR.class);
                            if (attribute_operation_err == ATTRIBUTE_OPERATION_ERR.ATTRIBUTE_OPERATION_ERR_OK && resultCallback != null) {
                                this.mClearChannelAttrCallbacks.put(Long.valueOf(SWIGTYPE_p_long_long.dereference(sWIGTYPE_p_long_long)), resultCallback);
                            }
                        } finally {
                        }
                    }
                } else {
                    attribute_operation_err = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        processAttrApiError(attribute_operation_err, resultCallback);
    }

    @Override // io.agora.rtm.RtmClient
    public void clearLocalUserAttributes(ResultCallback<Void> resultCallback) {
        ATTRIBUTE_OPERATION_ERR attribute_operation_err;
        String str = TAG;
        Logging.m137344i(str, "clearLocalUserAttributes");
        SWIGTYPE_p_long_long sWIGTYPE_p_long_long = new SWIGTYPE_p_long_long();
        synchronized (this.mRtmLock) {
            try {
                if (isNativeReady()) {
                    synchronized (this.mRtmCallbackLock) {
                        try {
                            int iClearLocalUserAttributes = this.mRtmServiceNative.clearLocalUserAttributes(sWIGTYPE_p_long_long);
                            Logging.m137344i(str, "clearLocalUserAttributes ret: " + iClearLocalUserAttributes);
                            attribute_operation_err = (ATTRIBUTE_OPERATION_ERR) RtmSdkContext.swigValueToEnumSafe(iClearLocalUserAttributes, ATTRIBUTE_OPERATION_ERR.class);
                            if (attribute_operation_err == ATTRIBUTE_OPERATION_ERR.ATTRIBUTE_OPERATION_ERR_OK && resultCallback != null) {
                                this.mClearLocalUserAttrCallbacks.put(Long.valueOf(SWIGTYPE_p_long_long.dereference(sWIGTYPE_p_long_long)), resultCallback);
                            }
                        } finally {
                        }
                    }
                } else {
                    attribute_operation_err = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        processAttrApiError(attribute_operation_err, resultCallback);
    }

    @Override // io.agora.rtm.RtmClient
    public RtmChannel createChannel(String str, RtmChannelListener rtmChannelListener) throws RuntimeException {
        RtmChannelImpl next;
        synchronized (this.mRtmLock) {
            try {
                Iterator<RtmChannelImpl> it = this.mRefChannels.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (next.getId().equals(str)) {
                        if (next.isChannelNativeReady()) {
                            Logging.m137346w(TAG, "channel " + Logging.desensetize(str) + " created already");
                            return next;
                        }
                    }
                }
                if (next != null) {
                    this.mRefChannels.remove(next);
                }
                Logging.m137344i(TAG, "createChannel " + Logging.desensetize(str));
                RtmChannelImpl rtmChannelImpl = new RtmChannelImpl(str, rtmChannelListener);
                if (!isNativeReady()) {
                    throw new RuntimeException("RtmClient instance is released!");
                }
                if (!rtmChannelImpl.attach(this)) {
                    throw new RuntimeException("not allowed to create the channel or size over limit!");
                }
                this.mRefChannels.add(rtmChannelImpl);
                return rtmChannelImpl;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtm.RtmClient
    public RtmFileMessage createFileMessageByMediaId(@NonNull String str) {
        String str2 = TAG;
        Logging.m137344i(str2, "createFileMessageByMediaId mediaId: " + str);
        synchronized (this.mRtmLock) {
            try {
                if (!isNativeReady() || str == null) {
                    if (!isNativeReady()) {
                        throw new RuntimeException("RtmClient instance is released!");
                    }
                    Logging.m137341e(str2, "createFileMessageByMediaId failed, mediaId is null");
                    return null;
                }
                IFileMessage iFileMessageCreateFileMessageByMediaId = this.mRtmServiceNative.createFileMessageByMediaId(str);
                if (iFileMessageCreateFileMessageByMediaId == null) {
                    Logging.m137341e(str2, "createFileMessageByMediaId failed, mediaId maybe invalid");
                    return null;
                }
                RtmFileMessageImpl rtmFileMessageImpl = new RtmFileMessageImpl();
                rtmFileMessageImpl.setText(iFileMessageCreateFileMessageByMediaId.getText());
                rtmFileMessageImpl.setSize(iFileMessageCreateFileMessageByMediaId.getSize());
                rtmFileMessageImpl.setFileName(iFileMessageCreateFileMessageByMediaId.getFileName());
                rtmFileMessageImpl.setMediaId(iFileMessageCreateFileMessageByMediaId.getMediaId());
                rtmFileMessageImpl.setThumbnail(iFileMessageCreateFileMessageByMediaId.getThumbnailData());
                iFileMessageCreateFileMessageByMediaId.release();
                return rtmFileMessageImpl;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtm.RtmClient
    public void createFileMessageByUploading(@NonNull String str, RtmRequestId rtmRequestId, ResultCallback<RtmFileMessage> resultCallback) {
        UPLOAD_MEDIA_ERR_CODE upload_media_err_code;
        String str2 = TAG;
        Logging.m137344i(str2, "createFileMessageByUploading filePath:" + Logging.desensetize(str));
        synchronized (this.mRtmLock) {
            try {
                if (isNativeReady()) {
                    synchronized (this.mRtmCallbackLock) {
                        try {
                            SWIGTYPE_p_long_long sWIGTYPE_p_long_long = new SWIGTYPE_p_long_long();
                            int iCreateFileMessageByUploading = this.mRtmServiceNative.createFileMessageByUploading(str, sWIGTYPE_p_long_long);
                            rtmRequestId.setRequestId(SWIGTYPE_p_long_long.dereference(sWIGTYPE_p_long_long));
                            Logging.m137344i(str2, "createFileMessageByUploading, ret: " + iCreateFileMessageByUploading + ", requestId: " + SWIGTYPE_p_long_long.dereference(sWIGTYPE_p_long_long));
                            upload_media_err_code = (UPLOAD_MEDIA_ERR_CODE) RtmSdkContext.swigValueToEnumSafe(iCreateFileMessageByUploading, UPLOAD_MEDIA_ERR_CODE.class);
                            if (upload_media_err_code == UPLOAD_MEDIA_ERR_CODE.UPLOAD_MEDIA_ERR_OK && resultCallback != null) {
                                this.mUploadFileMediaCallbacks.put(Long.valueOf(SWIGTYPE_p_long_long.dereference(sWIGTYPE_p_long_long)), resultCallback);
                            }
                        } finally {
                        }
                    }
                } else {
                    upload_media_err_code = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (upload_media_err_code == UPLOAD_MEDIA_ERR_CODE.UPLOAD_MEDIA_ERR_OK || resultCallback == null) {
            return;
        }
        if (upload_media_err_code == null) {
            upload_media_err_code = UPLOAD_MEDIA_ERR_CODE.UPLOAD_MEDIA_ERR_FAILURE;
        }
        resultCallback.onFailure(new ErrorInfo(upload_media_err_code.swigValue(), upload_media_err_code.toString()));
    }

    @Override // io.agora.rtm.RtmClient
    public RtmImageMessage createImageMessageByMediaId(@NonNull String str) {
        String str2 = TAG;
        Logging.m137344i(str2, "createImageMessageByMediaId mediaId: " + str);
        synchronized (this.mRtmLock) {
            try {
                if (!isNativeReady() || str == null) {
                    if (!isNativeReady()) {
                        throw new RuntimeException("RtmClient instance is released!");
                    }
                    Logging.m137341e(str2, "createImageMessageByMediaId failed, mediaId is null");
                    return null;
                }
                IImageMessage iImageMessageCreateImageMessageByMediaId = this.mRtmServiceNative.createImageMessageByMediaId(str);
                if (iImageMessageCreateImageMessageByMediaId == null) {
                    Logging.m137341e(str2, "createImageMessageByMediaId failed, mediaId maybe invalid");
                    return null;
                }
                RtmImageMessageImpl rtmImageMessageImpl = new RtmImageMessageImpl();
                rtmImageMessageImpl.setText(iImageMessageCreateImageMessageByMediaId.getText());
                rtmImageMessageImpl.setSize(iImageMessageCreateImageMessageByMediaId.getSize());
                rtmImageMessageImpl.setFileName(iImageMessageCreateImageMessageByMediaId.getFileName());
                rtmImageMessageImpl.setMediaId(iImageMessageCreateImageMessageByMediaId.getMediaId());
                rtmImageMessageImpl.setThumbnail(iImageMessageCreateImageMessageByMediaId.getThumbnailData());
                rtmImageMessageImpl.setHeight(iImageMessageCreateImageMessageByMediaId.getHeight());
                rtmImageMessageImpl.setWidth(iImageMessageCreateImageMessageByMediaId.getWidth());
                rtmImageMessageImpl.setThumbnailHeight(iImageMessageCreateImageMessageByMediaId.getThumbnailHeight());
                rtmImageMessageImpl.setThumbnailWidth(iImageMessageCreateImageMessageByMediaId.getThumbnailWidth());
                iImageMessageCreateImageMessageByMediaId.release();
                return rtmImageMessageImpl;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtm.RtmClient
    public void createImageMessageByUploading(@NonNull String str, RtmRequestId rtmRequestId, ResultCallback<RtmImageMessage> resultCallback) {
        UPLOAD_MEDIA_ERR_CODE upload_media_err_code;
        String str2 = TAG;
        Logging.m137344i(str2, "createImageMessageByUploading, filePath:" + Logging.desensetize(str));
        synchronized (this.mRtmLock) {
            try {
                if (isNativeReady()) {
                    synchronized (this.mRtmCallbackLock) {
                        try {
                            SWIGTYPE_p_long_long sWIGTYPE_p_long_long = new SWIGTYPE_p_long_long();
                            int iCreateImageMessageByUploading = this.mRtmServiceNative.createImageMessageByUploading(str, sWIGTYPE_p_long_long);
                            rtmRequestId.setRequestId(SWIGTYPE_p_long_long.dereference(sWIGTYPE_p_long_long));
                            Logging.m137344i(str2, "createImageMessageByUploading, ret: " + iCreateImageMessageByUploading + ", requestId: " + SWIGTYPE_p_long_long.dereference(sWIGTYPE_p_long_long));
                            upload_media_err_code = (UPLOAD_MEDIA_ERR_CODE) RtmSdkContext.swigValueToEnumSafe(iCreateImageMessageByUploading, UPLOAD_MEDIA_ERR_CODE.class);
                            if (upload_media_err_code == UPLOAD_MEDIA_ERR_CODE.UPLOAD_MEDIA_ERR_OK && resultCallback != null) {
                                this.mUploadImageMediaCallbacks.put(Long.valueOf(SWIGTYPE_p_long_long.dereference(sWIGTYPE_p_long_long)), resultCallback);
                            }
                        } finally {
                        }
                    }
                } else {
                    upload_media_err_code = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (upload_media_err_code == UPLOAD_MEDIA_ERR_CODE.UPLOAD_MEDIA_ERR_OK || resultCallback == null) {
            return;
        }
        if (upload_media_err_code == null) {
            upload_media_err_code = UPLOAD_MEDIA_ERR_CODE.UPLOAD_MEDIA_ERR_FAILURE;
        }
        resultCallback.onFailure(new ErrorInfo(upload_media_err_code.swigValue(), upload_media_err_code.toString()));
    }

    @Override // io.agora.rtm.RtmClient
    public RtmMessage createMessage(String str) {
        return new RtmMessageImpl(str);
    }

    @Override // io.agora.rtm.RtmClient
    public void deleteChannelAttributesByKeys(String str, List<String> list, ChannelAttributeOptions channelAttributeOptions, ResultCallback<Void> resultCallback) {
        ATTRIBUTE_OPERATION_ERR attribute_operation_err;
        String str2 = TAG;
        Logging.m137344i(str2, "deleteChannelAttributesByKeys");
        if (list == null || list.isEmpty()) {
            Logging.m137341e(str2, "attribute keys is null or empty!");
            processAttrApiError(ATTRIBUTE_OPERATION_ERR.ATTRIBUTE_OPERATION_ERR_INVALID_ARGUMENT, resultCallback);
            return;
        }
        IChannelAttributeOptions iChannelAttributeOptionsConvertChannelAttrOptToInternal = convertChannelAttrOptToInternal(channelAttributeOptions);
        SWIGTYPE_p_long_long sWIGTYPE_p_long_long = new SWIGTYPE_p_long_long();
        synchronized (this.mRtmLock) {
            try {
                if (isNativeReady()) {
                    synchronized (this.mRtmCallbackLock) {
                        try {
                            int iDeleteChannelAttributesByKeys = this.mRtmServiceNative.deleteChannelAttributesByKeys(str, (String[]) list.toArray(new String[0]), iChannelAttributeOptionsConvertChannelAttrOptToInternal, sWIGTYPE_p_long_long);
                            Logging.m137344i(str2, "deleteChannelAttributesByKeys ret: " + iDeleteChannelAttributesByKeys);
                            attribute_operation_err = (ATTRIBUTE_OPERATION_ERR) RtmSdkContext.swigValueToEnumSafe(iDeleteChannelAttributesByKeys, ATTRIBUTE_OPERATION_ERR.class);
                            if (attribute_operation_err == ATTRIBUTE_OPERATION_ERR.ATTRIBUTE_OPERATION_ERR_OK && resultCallback != null) {
                                this.mDeleteChannelAttrCallbacks.put(Long.valueOf(SWIGTYPE_p_long_long.dereference(sWIGTYPE_p_long_long)), resultCallback);
                            }
                        } finally {
                        }
                    }
                } else {
                    attribute_operation_err = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        processAttrApiError(attribute_operation_err, resultCallback);
    }

    @Override // io.agora.rtm.RtmClient
    public void deleteLocalUserAttributesByKeys(List<String> list, ResultCallback<Void> resultCallback) {
        ATTRIBUTE_OPERATION_ERR attribute_operation_err;
        String str = TAG;
        Logging.m137344i(str, "deleteLocalUserAttributesByKeys");
        if (list == null || list.isEmpty()) {
            Logging.m137341e(str, "attribute keys is null or empty!");
            processAttrApiError(ATTRIBUTE_OPERATION_ERR.ATTRIBUTE_OPERATION_ERR_INVALID_ARGUMENT, resultCallback);
            return;
        }
        SWIGTYPE_p_long_long sWIGTYPE_p_long_long = new SWIGTYPE_p_long_long();
        synchronized (this.mRtmLock) {
            try {
                if (isNativeReady()) {
                    synchronized (this.mRtmCallbackLock) {
                        try {
                            int iDeleteLocalUserAttributesByKeys = this.mRtmServiceNative.deleteLocalUserAttributesByKeys((String[]) list.toArray(new String[0]), sWIGTYPE_p_long_long);
                            Logging.m137344i(str, "deleteLocalUserAttributesByKeys ret: " + iDeleteLocalUserAttributesByKeys);
                            attribute_operation_err = (ATTRIBUTE_OPERATION_ERR) RtmSdkContext.swigValueToEnumSafe(iDeleteLocalUserAttributesByKeys, ATTRIBUTE_OPERATION_ERR.class);
                            if (attribute_operation_err == ATTRIBUTE_OPERATION_ERR.ATTRIBUTE_OPERATION_ERR_OK && resultCallback != null) {
                                this.mDeleteLocalUserAttrCallbacks.put(Long.valueOf(SWIGTYPE_p_long_long.dereference(sWIGTYPE_p_long_long)), resultCallback);
                            }
                        } finally {
                        }
                    }
                } else {
                    attribute_operation_err = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        processAttrApiError(attribute_operation_err, resultCallback);
    }

    @Override // io.agora.rtm.RtmClient
    public void downloadMediaToFile(@NonNull String str, @NonNull String str2, RtmRequestId rtmRequestId, ResultCallback<Void> resultCallback) {
        DOWNLOAD_MEDIA_ERR_CODE download_media_err_code;
        String str3 = TAG;
        Logging.m137344i(str3, "downloadMediaToFile mediaId: " + str + ", filePath: " + Logging.desensetize(str2));
        synchronized (this.mRtmLock) {
            try {
                if (isNativeReady()) {
                    synchronized (this.mRtmCallbackLock) {
                        try {
                            SWIGTYPE_p_long_long sWIGTYPE_p_long_long = new SWIGTYPE_p_long_long();
                            int iDownloadMediaToFile = this.mRtmServiceNative.downloadMediaToFile(str, str2, sWIGTYPE_p_long_long);
                            rtmRequestId.setRequestId(SWIGTYPE_p_long_long.dereference(sWIGTYPE_p_long_long));
                            Logging.m137344i(str3, "downloadMediaToFile, ret: " + iDownloadMediaToFile + ", requestId: " + SWIGTYPE_p_long_long.dereference(sWIGTYPE_p_long_long));
                            download_media_err_code = (DOWNLOAD_MEDIA_ERR_CODE) RtmSdkContext.swigValueToEnumSafe(iDownloadMediaToFile, DOWNLOAD_MEDIA_ERR_CODE.class);
                            if (download_media_err_code == DOWNLOAD_MEDIA_ERR_CODE.DOWNLOAD_MEDIA_ERR_OK && resultCallback != null) {
                                this.mDownloadMediaToFileCallbacks.put(Long.valueOf(SWIGTYPE_p_long_long.dereference(sWIGTYPE_p_long_long)), resultCallback);
                            }
                        } finally {
                        }
                    }
                } else {
                    download_media_err_code = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (download_media_err_code == DOWNLOAD_MEDIA_ERR_CODE.DOWNLOAD_MEDIA_ERR_OK || resultCallback == null) {
            return;
        }
        if (download_media_err_code == null) {
            download_media_err_code = DOWNLOAD_MEDIA_ERR_CODE.DOWNLOAD_MEDIA_ERR_FAILURE;
        }
        resultCallback.onFailure(new ErrorInfo(download_media_err_code.swigValue(), download_media_err_code.toString()));
    }

    @Override // io.agora.rtm.RtmClient
    public void downloadMediaToMemory(@NonNull String str, RtmRequestId rtmRequestId, ResultCallback<byte[]> resultCallback) {
        DOWNLOAD_MEDIA_ERR_CODE download_media_err_code;
        String str2 = TAG;
        Logging.m137344i(str2, "downloadMediaToMemory requestId: " + rtmRequestId);
        synchronized (this.mRtmLock) {
            try {
                if (isNativeReady()) {
                    synchronized (this.mRtmCallbackLock) {
                        try {
                            SWIGTYPE_p_long_long sWIGTYPE_p_long_long = new SWIGTYPE_p_long_long();
                            int iDownloadMediaToMemory = this.mRtmServiceNative.downloadMediaToMemory(str, sWIGTYPE_p_long_long);
                            rtmRequestId.setRequestId(SWIGTYPE_p_long_long.dereference(sWIGTYPE_p_long_long));
                            Logging.m137344i(str2, "downloadMediaToMemory, ret: " + iDownloadMediaToMemory + ", requestId: " + SWIGTYPE_p_long_long.dereference(sWIGTYPE_p_long_long));
                            download_media_err_code = (DOWNLOAD_MEDIA_ERR_CODE) RtmSdkContext.swigValueToEnumSafe(iDownloadMediaToMemory, DOWNLOAD_MEDIA_ERR_CODE.class);
                            if (download_media_err_code == DOWNLOAD_MEDIA_ERR_CODE.DOWNLOAD_MEDIA_ERR_OK && resultCallback != null) {
                                this.mDownloadMediaToMemoryCallbacks.put(Long.valueOf(SWIGTYPE_p_long_long.dereference(sWIGTYPE_p_long_long)), resultCallback);
                            }
                        } finally {
                        }
                    }
                } else {
                    download_media_err_code = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (download_media_err_code == DOWNLOAD_MEDIA_ERR_CODE.DOWNLOAD_MEDIA_ERR_OK || resultCallback == null) {
            return;
        }
        if (download_media_err_code == null) {
            download_media_err_code = DOWNLOAD_MEDIA_ERR_CODE.DOWNLOAD_MEDIA_ERR_FAILURE;
        }
        resultCallback.onFailure(new ErrorInfo(download_media_err_code.swigValue(), download_media_err_code.toString()));
    }

    public void finalize() {
        Logging.m137344i(TAG, "rtm client is destroyed");
    }

    @Override // io.agora.rtm.RtmClient
    public void getChannelAttributes(String str, ResultCallback<List<RtmChannelAttribute>> resultCallback) {
        ATTRIBUTE_OPERATION_ERR attribute_operation_err;
        String str2 = TAG;
        Logging.m137344i(str2, "getChannelAttributes");
        SWIGTYPE_p_long_long sWIGTYPE_p_long_long = new SWIGTYPE_p_long_long();
        synchronized (this.mRtmLock) {
            try {
                if (isNativeReady()) {
                    synchronized (this.mRtmCallbackLock) {
                        try {
                            int channelAttributes = this.mRtmServiceNative.getChannelAttributes(str, sWIGTYPE_p_long_long);
                            Logging.m137344i(str2, "getChannelAttributes ret: " + channelAttributes);
                            attribute_operation_err = (ATTRIBUTE_OPERATION_ERR) RtmSdkContext.swigValueToEnumSafe(channelAttributes, ATTRIBUTE_OPERATION_ERR.class);
                            if (attribute_operation_err == ATTRIBUTE_OPERATION_ERR.ATTRIBUTE_OPERATION_ERR_OK && resultCallback != null) {
                                this.mGetChannelAttrCallbacks.put(Long.valueOf(SWIGTYPE_p_long_long.dereference(sWIGTYPE_p_long_long)), resultCallback);
                            }
                        } finally {
                        }
                    }
                } else {
                    attribute_operation_err = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        processAttrApiError(attribute_operation_err, resultCallback);
    }

    @Override // io.agora.rtm.RtmClient
    public void getChannelAttributesByKeys(String str, List<String> list, ResultCallback<List<RtmChannelAttribute>> resultCallback) {
        ATTRIBUTE_OPERATION_ERR attribute_operation_err;
        String str2 = TAG;
        Logging.m137344i(str2, "getChannelAttributesByKeys");
        if (list == null || list.isEmpty()) {
            Logging.m137341e(str2, "attribute keys is null or empty!");
            processAttrApiError(ATTRIBUTE_OPERATION_ERR.ATTRIBUTE_OPERATION_ERR_INVALID_ARGUMENT, resultCallback);
            return;
        }
        SWIGTYPE_p_long_long sWIGTYPE_p_long_long = new SWIGTYPE_p_long_long();
        synchronized (this.mRtmLock) {
            try {
                if (isNativeReady()) {
                    synchronized (this.mRtmCallbackLock) {
                        try {
                            int channelAttributesByKeys = this.mRtmServiceNative.getChannelAttributesByKeys(str, (String[]) list.toArray(new String[0]), sWIGTYPE_p_long_long);
                            Logging.m137344i(str2, "getChannelAttributesByKeys ret: " + channelAttributesByKeys);
                            attribute_operation_err = (ATTRIBUTE_OPERATION_ERR) RtmSdkContext.swigValueToEnumSafe(channelAttributesByKeys, ATTRIBUTE_OPERATION_ERR.class);
                            if (attribute_operation_err == ATTRIBUTE_OPERATION_ERR.ATTRIBUTE_OPERATION_ERR_OK && resultCallback != null) {
                                this.mGetChannelAttrCallbacks.put(Long.valueOf(SWIGTYPE_p_long_long.dereference(sWIGTYPE_p_long_long)), resultCallback);
                            }
                        } finally {
                        }
                    }
                } else {
                    attribute_operation_err = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        processAttrApiError(attribute_operation_err, resultCallback);
    }

    @Override // io.agora.rtm.RtmClient
    public void getChannelMemberCount(List<String> list, ResultCallback<List<RtmChannelMemberCount>> resultCallback) {
        GET_CHANNEL_MEMBER_COUNT_ERR get_channel_member_count_err;
        String str = TAG;
        Logging.m137344i(str, "getChannelMemberCount");
        if (list == null || list.isEmpty()) {
            Logging.m137341e(str, "channel Ids is null or empty!");
            processGetChannelMemberCountApiError(GET_CHANNEL_MEMBER_COUNT_ERR.GET_CHANNEL_MEMBER_COUNT_ERR_INVALID_ARGUMENT, resultCallback);
            return;
        }
        SWIGTYPE_p_long_long sWIGTYPE_p_long_long = new SWIGTYPE_p_long_long();
        synchronized (this.mRtmLock) {
            try {
                if (isNativeReady()) {
                    synchronized (this.mRtmCallbackLock) {
                        try {
                            int channelMemberCount = this.mRtmServiceNative.getChannelMemberCount((String[]) list.toArray(new String[0]), sWIGTYPE_p_long_long);
                            Logging.m137344i(str, "getChannelMemberCount ret: " + channelMemberCount);
                            get_channel_member_count_err = (GET_CHANNEL_MEMBER_COUNT_ERR) RtmSdkContext.swigValueToEnumSafe(channelMemberCount, GET_CHANNEL_MEMBER_COUNT_ERR.class);
                            if (get_channel_member_count_err == GET_CHANNEL_MEMBER_COUNT_ERR.GET_CHANNEL_MEMBER_COUNT_ERR_OK && resultCallback != null) {
                                this.mGetChannelMemberCountCallbacks.put(Long.valueOf(SWIGTYPE_p_long_long.dereference(sWIGTYPE_p_long_long)), resultCallback);
                            }
                        } finally {
                        }
                    }
                } else {
                    get_channel_member_count_err = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        processGetChannelMemberCountApiError(get_channel_member_count_err, resultCallback);
    }

    public double getMediaDownloadingPercentage(RtmRequestId rtmRequestId) {
        String str = TAG;
        Logging.m137344i(str, "getMediaDownloadingPercentage requestId: " + rtmRequestId.getRequestId());
        synchronized (this.mRtmLock) {
            try {
                if (isNativeReady()) {
                    return this.mRtmServiceNative.getMediaDownloadingPercentage(rtmRequestId.getRequestId());
                }
                if (!isNativeReady()) {
                    throw new RuntimeException("RtmClient instance is released!");
                }
                Logging.m137341e(str, "getMediaDownloadingPercentage failed, mediaId is null");
                return 0.0d;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public double getMediaUploadingPercentage(RtmRequestId rtmRequestId) {
        String str = TAG;
        Logging.m137344i(str, "getMediaUploadingPercentage requestId: " + rtmRequestId.getRequestId());
        synchronized (this.mRtmLock) {
            try {
                if (isNativeReady()) {
                    return this.mRtmServiceNative.getMediaUploadingPercentage(rtmRequestId.getRequestId());
                }
                if (!isNativeReady()) {
                    throw new RuntimeException("RtmClient instance is released!");
                }
                Logging.m137341e(str, "getMediaUploadingPercentage failed, mediaId is null");
                return 0.0d;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtm.RtmClient
    public RtmCallManager getRtmCallManager() {
        Logging.m137344i(TAG, "getRtmCallManager");
        synchronized (this.mRtmLock) {
            RtmCallManagerImpl rtmCallManagerImpl = this.rtmCallManager;
            if (rtmCallManagerImpl != null) {
                synchronized (rtmCallManagerImpl.lock) {
                    RtmCallManagerImpl rtmCallManagerImpl2 = this.rtmCallManager;
                    if (rtmCallManagerImpl2.isNativeAttached) {
                        return rtmCallManagerImpl2;
                    }
                }
            }
            this.rtmCallManager = new RtmCallManagerImpl();
            if (!isNativeReady() || !this.rtmCallManager.attach(this)) {
                return null;
            }
            return this.rtmCallManager;
        }
    }

    @Override // io.agora.rtm.RtmClient
    public void getUserAttributes(String str, ResultCallback<List<RtmAttribute>> resultCallback) {
        ATTRIBUTE_OPERATION_ERR attribute_operation_err;
        String str2 = TAG;
        Logging.m137344i(str2, "getUserAttributes");
        SWIGTYPE_p_long_long sWIGTYPE_p_long_long = new SWIGTYPE_p_long_long();
        synchronized (this.mRtmLock) {
            try {
                if (isNativeReady()) {
                    synchronized (this.mRtmCallbackLock) {
                        try {
                            int userAttributes = this.mRtmServiceNative.getUserAttributes(str, sWIGTYPE_p_long_long);
                            Logging.m137344i(str2, "getUserAttributes ret: " + userAttributes);
                            attribute_operation_err = (ATTRIBUTE_OPERATION_ERR) RtmSdkContext.swigValueToEnumSafe(userAttributes, ATTRIBUTE_OPERATION_ERR.class);
                            if (attribute_operation_err == ATTRIBUTE_OPERATION_ERR.ATTRIBUTE_OPERATION_ERR_OK && resultCallback != null) {
                                this.mGetUserAttrCallbacks.put(Long.valueOf(SWIGTYPE_p_long_long.dereference(sWIGTYPE_p_long_long)), resultCallback);
                            }
                        } finally {
                        }
                    }
                } else {
                    attribute_operation_err = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        processAttrApiError(attribute_operation_err, resultCallback);
    }

    @Override // io.agora.rtm.RtmClient
    public void getUserAttributesByKeys(String str, List<String> list, ResultCallback<List<RtmAttribute>> resultCallback) {
        ATTRIBUTE_OPERATION_ERR attribute_operation_err;
        String str2 = TAG;
        Logging.m137344i(str2, "getUserAttributesByKeys");
        if (list == null || list.isEmpty()) {
            Logging.m137341e(str2, "attribute keys is null or empty!");
            processAttrApiError(ATTRIBUTE_OPERATION_ERR.ATTRIBUTE_OPERATION_ERR_INVALID_ARGUMENT, resultCallback);
            return;
        }
        SWIGTYPE_p_long_long sWIGTYPE_p_long_long = new SWIGTYPE_p_long_long();
        synchronized (this.mRtmLock) {
            try {
                if (isNativeReady()) {
                    synchronized (this.mRtmCallbackLock) {
                        try {
                            int userAttributesByKeys = this.mRtmServiceNative.getUserAttributesByKeys(str, (String[]) list.toArray(new String[0]), sWIGTYPE_p_long_long);
                            Logging.m137344i(str2, "getUserAttributesByKeys ret: " + userAttributesByKeys);
                            attribute_operation_err = (ATTRIBUTE_OPERATION_ERR) RtmSdkContext.swigValueToEnumSafe(userAttributesByKeys, ATTRIBUTE_OPERATION_ERR.class);
                            if (attribute_operation_err == ATTRIBUTE_OPERATION_ERR.ATTRIBUTE_OPERATION_ERR_OK && resultCallback != null) {
                                this.mGetUserAttrCallbacks.put(Long.valueOf(SWIGTYPE_p_long_long.dereference(sWIGTYPE_p_long_long)), resultCallback);
                            }
                        } finally {
                        }
                    }
                } else {
                    attribute_operation_err = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        processAttrApiError(attribute_operation_err, resultCallback);
    }

    @Override // io.agora.rtm.RtmClient
    public void login(String str, String str2, ResultCallback<Void> resultCallback) {
        String str3;
        LOGIN_ERR_CODE login_err_code;
        String str4 = TAG;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("login token: ");
        if (str == null || str.length() < 8) {
            str3 = "invalid!";
        } else {
            str3 = str.substring(0, 4) + "****" + str.substring(str.length() - 4);
        }
        sb2.append(str3);
        sb2.append(" uid: ");
        sb2.append(Logging.desensetize(str2));
        sb2.append(" cb: ");
        sb2.append(resultCallback);
        Logging.m137344i(str4, sb2.toString());
        synchronized (this.mRtmLock) {
            try {
                if (isNativeReady()) {
                    synchronized (this.mRtmCallbackLock) {
                        try {
                            int iLogin = this.mRtmServiceNative.login(str, str2);
                            Logging.m137344i(str4, "login ret: " + iLogin);
                            login_err_code = (LOGIN_ERR_CODE) RtmSdkContext.swigValueToEnumSafe(iLogin, LOGIN_ERR_CODE.class);
                            if (login_err_code == LOGIN_ERR_CODE.LOGIN_ERR_OK) {
                                this.mLoginCallback = resultCallback;
                            }
                        } finally {
                        }
                    }
                } else {
                    login_err_code = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (login_err_code == LOGIN_ERR_CODE.LOGIN_ERR_OK || resultCallback == null) {
            return;
        }
        if (login_err_code == null) {
            login_err_code = LOGIN_ERR_CODE.LOGIN_ERR_UNKNOWN;
        }
        resultCallback.onFailure(new ErrorInfo(login_err_code.swigValue(), login_err_code.toString()));
    }

    @Override // io.agora.rtm.RtmClient
    public void logout(ResultCallback<Void> resultCallback) {
        LOGOUT_ERR_CODE logout_err_code;
        String str = TAG;
        Logging.m137344i(str, "logout");
        synchronized (this.mRtmLock) {
            try {
                Logging.m137344i(str, "clean up channels while logging out");
                Iterator it = ((HashSet) this.mRefChannels.clone()).iterator();
                while (true) {
                    logout_err_code = null;
                    if (!it.hasNext()) {
                        break;
                    }
                    RtmChannelImpl rtmChannelImpl = (RtmChannelImpl) it.next();
                    if (rtmChannelImpl != null) {
                        Logging.m137344i(TAG, "force leave channel " + Logging.desensetize(rtmChannelImpl.getId()));
                        rtmChannelImpl.leave(null);
                        rtmChannelImpl.detach();
                    }
                }
                this.mRefChannels.clear();
                if (isNativeReady()) {
                    synchronized (this.mRtmCallbackLock) {
                        try {
                            int iLogout = this.mRtmServiceNative.logout();
                            Logging.m137344i(TAG, "logout ret: " + iLogout);
                            logout_err_code = (LOGOUT_ERR_CODE) RtmSdkContext.swigValueToEnumSafe(iLogout, LOGOUT_ERR_CODE.class);
                            if (logout_err_code == LOGOUT_ERR_CODE.LOGOUT_ERR_OK) {
                                this.mLogoutCallback = resultCallback;
                            }
                        } finally {
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (logout_err_code == LOGOUT_ERR_CODE.LOGOUT_ERR_OK || resultCallback == null) {
            return;
        }
        if (logout_err_code == null) {
            logout_err_code = LOGOUT_ERR_CODE.LOGOUT_ERR_REJECTED;
        }
        resultCallback.onFailure(new ErrorInfo(logout_err_code.swigValue(), logout_err_code.toString()));
    }

    @Override // io.agora.rtm.RtmClient
    public void queryPeersBySubscriptionOption(Integer num, ResultCallback<Set<String>> resultCallback) {
        QUERY_PEERS_BY_SUBSCRIPTION_OPTION_ERR query_peers_by_subscription_option_err;
        String str = TAG;
        Logging.m137344i(str, "queryPeersBySubscriptionOption");
        if (num.intValue() != 0) {
            Logging.m137341e(str, "invalid subscription option");
            return;
        }
        PEER_SUBSCRIPTION_OPTION peer_subscription_option = PEER_SUBSCRIPTION_OPTION.PEER_SUBSCRIPTION_OPTION_ONLINE_STATUS;
        synchronized (this.mRtmLock) {
            try {
                if (isNativeReady()) {
                    synchronized (this.mRtmCallbackLock) {
                        try {
                            SWIGTYPE_p_long_long sWIGTYPE_p_long_long = new SWIGTYPE_p_long_long();
                            int iQueryPeersBySubscriptionOption = this.mRtmServiceNative.queryPeersBySubscriptionOption(peer_subscription_option, sWIGTYPE_p_long_long);
                            Logging.m137344i(str, "queryPeersBySubscriptionOption, ret: " + iQueryPeersBySubscriptionOption);
                            query_peers_by_subscription_option_err = (QUERY_PEERS_BY_SUBSCRIPTION_OPTION_ERR) RtmSdkContext.swigValueToEnumSafe(iQueryPeersBySubscriptionOption, QUERY_PEERS_BY_SUBSCRIPTION_OPTION_ERR.class);
                            if (query_peers_by_subscription_option_err == QUERY_PEERS_BY_SUBSCRIPTION_OPTION_ERR.QUERY_PEERS_BY_SUBSCRIPTION_OPTION_ERR_OK && resultCallback != null) {
                                this.mQueryPeersBySubscriptionOptionCallbacks.put(Long.valueOf(SWIGTYPE_p_long_long.dereference(sWIGTYPE_p_long_long)), resultCallback);
                            }
                        } finally {
                        }
                    }
                } else {
                    query_peers_by_subscription_option_err = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (query_peers_by_subscription_option_err == QUERY_PEERS_BY_SUBSCRIPTION_OPTION_ERR.QUERY_PEERS_BY_SUBSCRIPTION_OPTION_ERR_OK || resultCallback == null) {
            return;
        }
        if (query_peers_by_subscription_option_err == null) {
            query_peers_by_subscription_option_err = QUERY_PEERS_BY_SUBSCRIPTION_OPTION_ERR.QUERY_PEERS_BY_SUBSCRIPTION_OPTION_ERR_FAILURE;
        }
        resultCallback.onFailure(new ErrorInfo(query_peers_by_subscription_option_err.swigValue(), query_peers_by_subscription_option_err.toString()));
    }

    @Override // io.agora.rtm.RtmClient
    public void queryPeersOnlineStatus(Set<String> set, ResultCallback<Map<String, Boolean>> resultCallback) {
        QUERY_PEERS_ONLINE_STATUS_ERR query_peers_online_status_err;
        String str = TAG;
        Logging.m137344i(str, "queryPeersOnlineStatus");
        synchronized (this.mRtmLock) {
            try {
                if (isNativeReady()) {
                    synchronized (this.mRtmCallbackLock) {
                        try {
                            String[] strArr = new String[0];
                            if (set != null && !set.isEmpty()) {
                                strArr = (String[]) set.toArray(strArr);
                            }
                            SWIGTYPE_p_long_long sWIGTYPE_p_long_long = new SWIGTYPE_p_long_long();
                            int iQueryPeersOnlineStatus = this.mRtmServiceNative.queryPeersOnlineStatus(strArr, strArr.length, sWIGTYPE_p_long_long);
                            Logging.m137344i(str, "queryPeersOnlineStatus, ret: " + iQueryPeersOnlineStatus);
                            query_peers_online_status_err = (QUERY_PEERS_ONLINE_STATUS_ERR) RtmSdkContext.swigValueToEnumSafe(iQueryPeersOnlineStatus, QUERY_PEERS_ONLINE_STATUS_ERR.class);
                            if (query_peers_online_status_err == QUERY_PEERS_ONLINE_STATUS_ERR.QUERY_PEERS_ONLINE_STATUS_ERR_OK && resultCallback != null) {
                                this.mQueryOnlineStatusCallbacks.put(Long.valueOf(SWIGTYPE_p_long_long.dereference(sWIGTYPE_p_long_long)), resultCallback);
                            }
                        } finally {
                        }
                    }
                } else {
                    query_peers_online_status_err = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (query_peers_online_status_err == QUERY_PEERS_ONLINE_STATUS_ERR.QUERY_PEERS_ONLINE_STATUS_ERR_OK || resultCallback == null) {
            return;
        }
        if (query_peers_online_status_err == null) {
            query_peers_online_status_err = QUERY_PEERS_ONLINE_STATUS_ERR.QUERY_PEERS_ONLINE_STATUS_ERR_FAILURE;
        }
        resultCallback.onFailure(new ErrorInfo(query_peers_online_status_err.swigValue(), query_peers_online_status_err.toString()));
    }

    @Override // io.agora.rtm.RtmClient
    public void release() {
        Logging.m137344i(TAG, "release " + this);
        synchronized (this.mRtmLock) {
            try {
                if (this.mIsInitialized) {
                    this.mIsInitialized = false;
                    RtmCallManagerImpl rtmCallManagerImpl = this.rtmCallManager;
                    if (rtmCallManagerImpl != null) {
                        synchronized (rtmCallManagerImpl.lock) {
                            try {
                                RtmCallManagerImpl rtmCallManagerImpl2 = this.rtmCallManager;
                                if (rtmCallManagerImpl2.isNativeAttached) {
                                    rtmCallManagerImpl2.detach();
                                }
                            } finally {
                            }
                        }
                    }
                    Iterator<RtmChannelImpl> it = this.mRefChannels.iterator();
                    while (it.hasNext()) {
                        RtmChannelImpl next = it.next();
                        if (next != null) {
                            Logging.m137344i(TAG, "force leave channel " + Logging.desensetize(next.getId()));
                            next.release();
                        }
                    }
                    IRtmService iRtmService = this.mRtmServiceNative;
                    if (iRtmService != null) {
                        iRtmService.release(true);
                        this.mRtmServiceNative = null;
                    }
                    RtmServiceEventHandlerNative rtmServiceEventHandlerNative = this.mRtmEventHandlerNative;
                    if (rtmServiceEventHandlerNative != null) {
                        rtmServiceEventHandlerNative.delete();
                        this.mRtmEventHandlerNative = null;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void removeChannel(RtmChannelImpl rtmChannelImpl) {
        if (rtmChannelImpl != null) {
            Logging.m137344i(TAG, "remove channel " + Logging.desensetize(rtmChannelImpl.getId()) + " from rtm client");
            this.mRefChannels.remove(rtmChannelImpl);
        }
    }

    @Override // io.agora.rtm.RtmClient
    public void renewToken(String str, ResultCallback<Void> resultCallback) {
        String str2;
        RENEW_TOKEN_ERR_CODE renew_token_err_code;
        String str3 = TAG;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("renewToken: ");
        if (str == null || str.length() < 8) {
            str2 = "invalid!";
        } else {
            str2 = str.substring(0, 4) + "****" + str.substring(str.length() - 4);
        }
        sb2.append(str2);
        Logging.m137344i(str3, sb2.toString());
        synchronized (this.mRtmLock) {
            try {
                if (isNativeReady()) {
                    synchronized (this.mRtmCallbackLock) {
                        try {
                            int iRenewToken = this.mRtmServiceNative.renewToken(str);
                            Logging.m137344i(str3, "renewToken ret: " + iRenewToken);
                            renew_token_err_code = (RENEW_TOKEN_ERR_CODE) RtmSdkContext.swigValueToEnumSafe(iRenewToken, RENEW_TOKEN_ERR_CODE.class);
                            if (renew_token_err_code == RENEW_TOKEN_ERR_CODE.RENEW_TOKEN_ERR_OK && resultCallback != null) {
                                this.mRenewTokenCallbacks.put(str, resultCallback);
                            }
                        } finally {
                        }
                    }
                } else {
                    renew_token_err_code = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (renew_token_err_code == RENEW_TOKEN_ERR_CODE.RENEW_TOKEN_ERR_OK || resultCallback == null) {
            return;
        }
        if (renew_token_err_code == null) {
            renew_token_err_code = RENEW_TOKEN_ERR_CODE.RENEW_TOKEN_ERR_FAILURE;
        }
        resultCallback.onFailure(new ErrorInfo(renew_token_err_code.swigValue(), renew_token_err_code.toString()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.agora.rtm.RtmClient
    public void sendMessageToPeer(String str, RtmMessage rtmMessage, SendMessageOptions sendMessageOptions, ResultCallback<Void> resultCallback) {
        PEER_MESSAGE_ERR_CODE peer_message_err_code;
        IMessage iMessageCreateMessage;
        IImageMessage iImageMessage;
        int iSendMessageToPeer;
        String str2 = TAG;
        Logging.m137344i(str2, "sendMessageToPeer peerId: " + Logging.desensetize(str) + " options: " + sendMessageOptions);
        synchronized (this.mRtmLock) {
            try {
                peer_message_err_code = null;
                if (isNativeReady() && str != null && rtmMessage != null) {
                    if (rtmMessage.getMessageType() == 1) {
                        iMessageCreateMessage = this.mRtmServiceNative.createMessage(rtmMessage.getText());
                    } else if (rtmMessage.getMessageType() == 2) {
                        byte[] rawMessage = rtmMessage.getRawMessage();
                        iMessageCreateMessage = rtmMessage.getText().isEmpty() ? this.mRtmServiceNative.createMessage(rawMessage, rawMessage.length) : this.mRtmServiceNative.createMessage(rawMessage, rawMessage.length, rtmMessage.getText());
                    } else {
                        if (rtmMessage.getMessageType() == 3) {
                            RtmFileMessage rtmFileMessage = (RtmFileMessage) rtmMessage;
                            IFileMessage iFileMessageCreateFileMessageByMediaId = this.mRtmServiceNative.createFileMessageByMediaId(rtmFileMessage.getMediaId());
                            iFileMessageCreateFileMessageByMediaId.setText(rtmFileMessage.getText());
                            iFileMessageCreateFileMessageByMediaId.setFileName(rtmFileMessage.getFileName());
                            iFileMessageCreateFileMessageByMediaId.setThumbnail(rtmFileMessage.getThumbnail(), rtmFileMessage.getThumbnail().length);
                            iImageMessage = iFileMessageCreateFileMessageByMediaId;
                        } else if (rtmMessage.getMessageType() == 4) {
                            RtmImageMessage rtmImageMessage = (RtmImageMessage) rtmMessage;
                            IImageMessage iImageMessageCreateImageMessageByMediaId = this.mRtmServiceNative.createImageMessageByMediaId(rtmImageMessage.getMediaId());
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
                        synchronized (this.mRtmCallbackLock) {
                            try {
                                if (sendMessageOptions == null) {
                                    iSendMessageToPeer = this.mRtmServiceNative.sendMessageToPeer(str, iMessageCreateMessage);
                                } else {
                                    ISendMessageOptions iSendMessageOptions = new ISendMessageOptions();
                                    iSendMessageOptions.setEnableOfflineMessaging(sendMessageOptions.enableOfflineMessaging);
                                    iSendMessageOptions.setEnableHistoricalMessaging(sendMessageOptions.enableHistoricalMessaging);
                                    iSendMessageToPeer = this.mRtmServiceNative.sendMessageToPeer(str, iMessageCreateMessage, iSendMessageOptions);
                                }
                                Logging.m137339d(str2, "sendMessageToPeer peerId: " + Logging.desensetize(str) + " ret: " + iSendMessageToPeer);
                                peer_message_err_code = (PEER_MESSAGE_ERR_CODE) RtmSdkContext.swigValueToEnumSafe(iSendMessageToPeer, PEER_MESSAGE_ERR_CODE.class);
                                if (peer_message_err_code == PEER_MESSAGE_ERR_CODE.PEER_MESSAGE_ERR_OK && resultCallback != null) {
                                    this.mSendPeerMessageCallbacks.put(Long.valueOf(iMessageCreateMessage.getMessageId()), resultCallback);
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
        if (peer_message_err_code == PEER_MESSAGE_ERR_CODE.PEER_MESSAGE_ERR_OK || resultCallback == null) {
            return;
        }
        if (peer_message_err_code == null) {
            peer_message_err_code = PEER_MESSAGE_ERR_CODE.PEER_MESSAGE_ERR_FAILURE;
        }
        resultCallback.onFailure(new ErrorInfo(peer_message_err_code.swigValue(), peer_message_err_code.toString()));
    }

    @Override // io.agora.rtm.RtmClient
    public void setChannelAttributes(String str, List<RtmChannelAttribute> list, ChannelAttributeOptions channelAttributeOptions, ResultCallback<Void> resultCallback) {
        ATTRIBUTE_OPERATION_ERR attribute_operation_err;
        String str2 = TAG;
        Logging.m137344i(str2, "setChannelAttributes");
        if (list == null || list.isEmpty()) {
            Logging.m137341e(str2, "attribute list is null or empty!");
            processAttrApiError(ATTRIBUTE_OPERATION_ERR.ATTRIBUTE_OPERATION_ERR_INVALID_ARGUMENT, resultCallback);
            return;
        }
        IRtmChannelAttribute[] iRtmChannelAttributeArrConvertChannelAttrListToInternal = convertChannelAttrListToInternal(list);
        IChannelAttributeOptions iChannelAttributeOptionsConvertChannelAttrOptToInternal = convertChannelAttrOptToInternal(channelAttributeOptions);
        SWIGTYPE_p_long_long sWIGTYPE_p_long_long = new SWIGTYPE_p_long_long();
        synchronized (this.mRtmLock) {
            try {
                if (isNativeReady()) {
                    synchronized (this.mRtmCallbackLock) {
                        try {
                            int channelAttributes = this.mRtmServiceNative.setChannelAttributes(str, iRtmChannelAttributeArrConvertChannelAttrListToInternal, iChannelAttributeOptionsConvertChannelAttrOptToInternal, sWIGTYPE_p_long_long);
                            Logging.m137344i(str2, "setChannelAttributes ret: " + channelAttributes);
                            attribute_operation_err = (ATTRIBUTE_OPERATION_ERR) RtmSdkContext.swigValueToEnumSafe(channelAttributes, ATTRIBUTE_OPERATION_ERR.class);
                            if (attribute_operation_err == ATTRIBUTE_OPERATION_ERR.ATTRIBUTE_OPERATION_ERR_OK && resultCallback != null) {
                                this.mSetChannelAttrCallbacks.put(Long.valueOf(SWIGTYPE_p_long_long.dereference(sWIGTYPE_p_long_long)), resultCallback);
                            }
                        } finally {
                        }
                    }
                } else {
                    attribute_operation_err = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        processAttrApiError(attribute_operation_err, resultCallback);
    }

    @Override // io.agora.rtm.RtmClient
    public void setLocalUserAttributes(List<RtmAttribute> list, ResultCallback<Void> resultCallback) {
        ATTRIBUTE_OPERATION_ERR attribute_operation_err;
        String str = TAG;
        Logging.m137344i(str, "setLocalUserAttributes");
        if (list == null || list.isEmpty()) {
            Logging.m137341e(str, "attribute list is null or empty!");
            processAttrApiError(ATTRIBUTE_OPERATION_ERR.ATTRIBUTE_OPERATION_ERR_INVALID_ARGUMENT, resultCallback);
            return;
        }
        IRtmAttribute[] iRtmAttributeArrConvertAttrListToInternal = convertAttrListToInternal(list);
        SWIGTYPE_p_long_long sWIGTYPE_p_long_long = new SWIGTYPE_p_long_long();
        synchronized (this.mRtmLock) {
            try {
                if (isNativeReady()) {
                    synchronized (this.mRtmCallbackLock) {
                        try {
                            int localUserAttributes = this.mRtmServiceNative.setLocalUserAttributes(iRtmAttributeArrConvertAttrListToInternal, sWIGTYPE_p_long_long);
                            Logging.m137344i(str, "setLocalUserAttributes ret: " + localUserAttributes);
                            attribute_operation_err = (ATTRIBUTE_OPERATION_ERR) RtmSdkContext.swigValueToEnumSafe(localUserAttributes, ATTRIBUTE_OPERATION_ERR.class);
                            if (attribute_operation_err == ATTRIBUTE_OPERATION_ERR.ATTRIBUTE_OPERATION_ERR_OK && resultCallback != null) {
                                this.mSetLocalUserAttrCallbacks.put(Long.valueOf(SWIGTYPE_p_long_long.dereference(sWIGTYPE_p_long_long)), resultCallback);
                            }
                        } finally {
                        }
                    }
                } else {
                    attribute_operation_err = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        processAttrApiError(attribute_operation_err, resultCallback);
    }

    @Override // io.agora.rtm.RtmClient
    public int setLogFile(String str) {
        return this.mRtmServiceNative.setLogFile(str);
    }

    @Override // io.agora.rtm.RtmClient
    public int setLogFileSize(int i11) {
        return this.mRtmServiceNative.setLogFileSize(i11);
    }

    @Override // io.agora.rtm.RtmClient
    public int setLogFilter(int i11) {
        return this.mRtmServiceNative.setLogFilter(i11);
    }

    @Override // io.agora.rtm.RtmClient
    public int setParameters(String str) {
        return this.mRtmServiceNative.setParameters(str);
    }

    @Override // io.agora.rtm.RtmClient
    public void subscribePeersOnlineStatus(Set<String> set, ResultCallback<Void> resultCallback) {
        PEER_SUBSCRIPTION_STATUS_ERR peer_subscription_status_err;
        String str = TAG;
        Logging.m137344i(str, "subscribePeersOnlineStatus");
        synchronized (this.mRtmLock) {
            try {
                if (isNativeReady()) {
                    synchronized (this.mRtmCallbackLock) {
                        try {
                            String[] strArr = new String[0];
                            if (set != null && !set.isEmpty()) {
                                strArr = (String[]) set.toArray(strArr);
                            }
                            SWIGTYPE_p_long_long sWIGTYPE_p_long_long = new SWIGTYPE_p_long_long();
                            int iSubscribePeersOnlineStatus = this.mRtmServiceNative.subscribePeersOnlineStatus(strArr, strArr.length, sWIGTYPE_p_long_long);
                            Logging.m137344i(str, "subscribePeersOnlineStatus, ret: " + iSubscribePeersOnlineStatus);
                            peer_subscription_status_err = (PEER_SUBSCRIPTION_STATUS_ERR) RtmSdkContext.swigValueToEnumSafe(iSubscribePeersOnlineStatus, PEER_SUBSCRIPTION_STATUS_ERR.class);
                            if (peer_subscription_status_err == PEER_SUBSCRIPTION_STATUS_ERR.PEER_SUBSCRIPTION_STATUS_ERR_OK && resultCallback != null) {
                                this.mSubscribePeersOnlineStatusCallbacks.put(Long.valueOf(SWIGTYPE_p_long_long.dereference(sWIGTYPE_p_long_long)), resultCallback);
                            }
                        } finally {
                        }
                    }
                } else {
                    peer_subscription_status_err = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (peer_subscription_status_err == PEER_SUBSCRIPTION_STATUS_ERR.PEER_SUBSCRIPTION_STATUS_ERR_OK || resultCallback == null) {
            return;
        }
        if (peer_subscription_status_err == null) {
            peer_subscription_status_err = PEER_SUBSCRIPTION_STATUS_ERR.PEER_SUBSCRIPTION_STATUS_ERR_FAILURE;
        }
        resultCallback.onFailure(new ErrorInfo(peer_subscription_status_err.swigValue(), peer_subscription_status_err.toString()));
    }

    @Override // io.agora.rtm.RtmClient
    public void unsubscribePeersOnlineStatus(Set<String> set, ResultCallback<Void> resultCallback) {
        PEER_SUBSCRIPTION_STATUS_ERR peer_subscription_status_err;
        String str = TAG;
        Logging.m137344i(str, "subscribePeersOnlineStatus");
        synchronized (this.mRtmLock) {
            try {
                if (isNativeReady()) {
                    synchronized (this.mRtmCallbackLock) {
                        try {
                            String[] strArr = new String[0];
                            if (set != null && !set.isEmpty()) {
                                strArr = (String[]) set.toArray(strArr);
                            }
                            SWIGTYPE_p_long_long sWIGTYPE_p_long_long = new SWIGTYPE_p_long_long();
                            int iUnsubscribePeersOnlineStatus = this.mRtmServiceNative.unsubscribePeersOnlineStatus(strArr, strArr.length, sWIGTYPE_p_long_long);
                            Logging.m137344i(str, "unsubscribePeersOnlineStatus, ret: " + iUnsubscribePeersOnlineStatus);
                            peer_subscription_status_err = (PEER_SUBSCRIPTION_STATUS_ERR) RtmSdkContext.swigValueToEnumSafe(iUnsubscribePeersOnlineStatus, PEER_SUBSCRIPTION_STATUS_ERR.class);
                            if (peer_subscription_status_err == PEER_SUBSCRIPTION_STATUS_ERR.PEER_SUBSCRIPTION_STATUS_ERR_OK && resultCallback != null) {
                                this.mSubscribePeersOnlineStatusCallbacks.put(Long.valueOf(SWIGTYPE_p_long_long.dereference(sWIGTYPE_p_long_long)), resultCallback);
                            }
                        } finally {
                        }
                    }
                } else {
                    peer_subscription_status_err = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (peer_subscription_status_err == PEER_SUBSCRIPTION_STATUS_ERR.PEER_SUBSCRIPTION_STATUS_ERR_OK || resultCallback == null) {
            return;
        }
        if (peer_subscription_status_err == null) {
            peer_subscription_status_err = PEER_SUBSCRIPTION_STATUS_ERR.PEER_SUBSCRIPTION_STATUS_ERR_FAILURE;
        }
        resultCallback.onFailure(new ErrorInfo(peer_subscription_status_err.swigValue(), peer_subscription_status_err.toString()));
    }

    public RtmClientImpl(@NonNull RtmSdkContext rtmSdkContext, @NonNull String str, @NonNull RtmClientListener rtmClientListener) throws IllegalArgumentException {
        this.mClientListener = rtmClientListener;
        initRtmService(rtmSdkContext, str);
    }

    private IRtmAttribute[] convertAttrListToInternal(@NonNull List<RtmAttribute> list) {
        IRtmAttribute[] iRtmAttributeArr = new IRtmAttribute[list.size()];
        for (int i11 = 0; i11 < list.size(); i11++) {
            RtmAttribute rtmAttribute = list.get(i11);
            IRtmAttribute iRtmAttribute = new IRtmAttribute();
            iRtmAttribute.setKey(rtmAttribute.getKey());
            iRtmAttribute.setValue(rtmAttribute.getValue());
            iRtmAttributeArr[i11] = iRtmAttribute;
        }
        return iRtmAttributeArr;
    }

    private IRtmChannelAttribute[] convertChannelAttrListToInternal(@NonNull List<RtmChannelAttribute> list) {
        IRtmChannelAttribute[] iRtmChannelAttributeArr = new IRtmChannelAttribute[list.size()];
        for (int i11 = 0; i11 < list.size(); i11++) {
            RtmChannelAttribute rtmChannelAttribute = list.get(i11);
            IRtmChannelAttribute iRtmChannelAttribute = new IRtmChannelAttribute(this.mRtmServiceNativeHandle);
            iRtmChannelAttribute.setKey(rtmChannelAttribute.getKey());
            iRtmChannelAttribute.setValue(rtmChannelAttribute.getValue());
            iRtmChannelAttributeArr[i11] = iRtmChannelAttribute;
        }
        return iRtmChannelAttributeArr;
    }

    private int setParameter(String str, long j11) {
        return setParameters(formatString("{\"%s\":%d}", str, Long.valueOf(j11)));
    }

    @Override // io.agora.rtm.RtmClient
    public RtmMessage createMessage(byte[] bArr) {
        return new RtmMessageImpl(bArr);
    }

    private int setParameter(String str, double d11) {
        return setParameters(formatString("{\"%s\":%f}", str, Double.valueOf(d11)));
    }

    @Override // io.agora.rtm.RtmClient
    public RtmMessage createMessage(byte[] bArr, String str) {
        return new RtmMessageImpl(bArr, str);
    }

    private int setParameter(String str, String str2) {
        return setParameters(formatString("{\"%s\":\"%s\"}", str, str2));
    }
}
