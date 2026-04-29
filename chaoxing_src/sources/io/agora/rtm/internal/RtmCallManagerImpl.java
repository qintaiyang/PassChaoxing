package io.agora.rtm.internal;

import io.agora.common.Logging;
import io.agora.common.LruCache;
import io.agora.common.annotation.NonNull;
import io.agora.rtm.ErrorInfo;
import io.agora.rtm.LocalInvitation;
import io.agora.rtm.RemoteInvitation;
import io.agora.rtm.ResultCallback;
import io.agora.rtm.RtmCallEventListener;
import io.agora.rtm.RtmCallManager;
import io.agora.rtm.jni.AgoraRtmServiceJNI;
import io.agora.rtm.jni.ILocalCallInvitation;
import io.agora.rtm.jni.INVITATION_API_CALL_ERR_CODE;
import io.agora.rtm.jni.IRemoteCallInvitation;
import io.agora.rtm.jni.IRtmCallEventHandler;
import io.agora.rtm.jni.IRtmCallManager;
import io.agora.rtm.jni.LOCAL_INVITATION_ERR_CODE;
import io.agora.rtm.jni.REMOTE_INVITATION_ERR_CODE;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
class RtmCallManagerImpl extends RtmCallManager {
    private static final String TAG = "RtmCallManagerImpl";
    private CallEventHandlerNative callEventListenerNative;
    private IRtmCallManager callManagerNative;
    private RtmClientImpl rtmClient;
    private AtomicReference<RtmCallEventListener> eventListenerAtomic = new AtomicReference<>();
    final byte[] lock = new byte[0];
    boolean isNativeAttached = false;
    private LruCache<Long, LocalInvitationWrapper> localInvitationLruCache = new LruCache<>(50);
    private LruCache<Long, RemoteInvitationWrapper> remoteInvitationLruCache = new LruCache<>(50);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class CallEventHandlerNative extends IRtmCallEventHandler {
        private CallEventHandlerNative() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // io.agora.rtm.jni.IRtmCallEventHandler
        public void onLocalInvitationAccepted(ILocalCallInvitation iLocalCallInvitation, String str) {
            LocalInvitationWrapper localInvitationWrapper;
            Logging.m137344i(RtmCallManagerImpl.TAG, "local invite accepted, response: " + Logging.desensetize(str));
            synchronized (RtmCallManagerImpl.this.lock) {
                localInvitationWrapper = (LocalInvitationWrapper) RtmCallManagerImpl.this.localInvitationLruCache.remove(Long.valueOf(AgoraRtmServiceJNI.getLocalInvitationKey(iLocalCallInvitation)));
            }
            RtmCallEventListener rtmCallEventListener = (RtmCallEventListener) RtmCallManagerImpl.this.eventListenerAtomic.get();
            if (localInvitationWrapper != null && rtmCallEventListener != null) {
                rtmCallEventListener.onLocalInvitationAccepted(localInvitationWrapper, str);
            } else {
                Logging.m137341e(RtmCallManagerImpl.TAG, "accepted but callback target lost!");
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // io.agora.rtm.jni.IRtmCallEventHandler
        public void onLocalInvitationCanceled(ILocalCallInvitation iLocalCallInvitation) {
            LocalInvitationWrapper localInvitationWrapper;
            Logging.m137344i(RtmCallManagerImpl.TAG, "local invite canceled");
            synchronized (RtmCallManagerImpl.this.lock) {
                localInvitationWrapper = (LocalInvitationWrapper) RtmCallManagerImpl.this.localInvitationLruCache.remove(Long.valueOf(AgoraRtmServiceJNI.getLocalInvitationKey(iLocalCallInvitation)));
            }
            RtmCallEventListener rtmCallEventListener = (RtmCallEventListener) RtmCallManagerImpl.this.eventListenerAtomic.get();
            if (localInvitationWrapper != null && rtmCallEventListener != null) {
                rtmCallEventListener.onLocalInvitationCanceled(localInvitationWrapper);
            } else {
                Logging.m137341e(RtmCallManagerImpl.TAG, "canceled but callback target lost!");
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // io.agora.rtm.jni.IRtmCallEventHandler
        public void onLocalInvitationFailure(ILocalCallInvitation iLocalCallInvitation, LOCAL_INVITATION_ERR_CODE local_invitation_err_code) {
            LocalInvitationWrapper localInvitationWrapper;
            Logging.m137344i(RtmCallManagerImpl.TAG, "local invite failure: " + local_invitation_err_code);
            synchronized (RtmCallManagerImpl.this.lock) {
                localInvitationWrapper = (LocalInvitationWrapper) RtmCallManagerImpl.this.localInvitationLruCache.remove(Long.valueOf(AgoraRtmServiceJNI.getLocalInvitationKey(iLocalCallInvitation)));
            }
            RtmCallEventListener rtmCallEventListener = (RtmCallEventListener) RtmCallManagerImpl.this.eventListenerAtomic.get();
            if (localInvitationWrapper != null && rtmCallEventListener != null) {
                rtmCallEventListener.onLocalInvitationFailure(localInvitationWrapper, local_invitation_err_code.swigValue());
            } else {
                Logging.m137341e(RtmCallManagerImpl.TAG, "failure but callback target lost!");
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // io.agora.rtm.jni.IRtmCallEventHandler
        public void onLocalInvitationReceivedByPeer(ILocalCallInvitation iLocalCallInvitation) {
            LocalInvitationWrapper localInvitationWrapper;
            Logging.m137344i(RtmCallManagerImpl.TAG, "local invite received by peer");
            synchronized (RtmCallManagerImpl.this.lock) {
                localInvitationWrapper = (LocalInvitationWrapper) RtmCallManagerImpl.this.localInvitationLruCache.get(Long.valueOf(AgoraRtmServiceJNI.getLocalInvitationKey(iLocalCallInvitation)));
            }
            RtmCallEventListener rtmCallEventListener = (RtmCallEventListener) RtmCallManagerImpl.this.eventListenerAtomic.get();
            if (localInvitationWrapper != null && rtmCallEventListener != null) {
                rtmCallEventListener.onLocalInvitationReceivedByPeer(localInvitationWrapper);
            } else {
                Logging.m137341e(RtmCallManagerImpl.TAG, "received by peer but callback target lost!");
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // io.agora.rtm.jni.IRtmCallEventHandler
        public void onLocalInvitationRefused(ILocalCallInvitation iLocalCallInvitation, String str) {
            LocalInvitationWrapper localInvitationWrapper;
            Logging.m137344i(RtmCallManagerImpl.TAG, "local invite refused, response: " + Logging.desensetize(str));
            synchronized (RtmCallManagerImpl.this.lock) {
                localInvitationWrapper = (LocalInvitationWrapper) RtmCallManagerImpl.this.localInvitationLruCache.remove(Long.valueOf(AgoraRtmServiceJNI.getLocalInvitationKey(iLocalCallInvitation)));
            }
            RtmCallEventListener rtmCallEventListener = (RtmCallEventListener) RtmCallManagerImpl.this.eventListenerAtomic.get();
            if (localInvitationWrapper != null && rtmCallEventListener != null) {
                rtmCallEventListener.onLocalInvitationRefused(localInvitationWrapper, str);
            } else {
                Logging.m137341e(RtmCallManagerImpl.TAG, "refused but callback target lost!");
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // io.agora.rtm.jni.IRtmCallEventHandler
        public void onRemoteInvitationAccepted(IRemoteCallInvitation iRemoteCallInvitation) {
            RemoteInvitationWrapper remoteInvitationWrapper;
            Logging.m137344i(RtmCallManagerImpl.TAG, "remote invite accepted");
            synchronized (RtmCallManagerImpl.this.lock) {
                remoteInvitationWrapper = (RemoteInvitationWrapper) RtmCallManagerImpl.this.remoteInvitationLruCache.remove(Long.valueOf(AgoraRtmServiceJNI.getRemoteInvitationKey(iRemoteCallInvitation)));
            }
            RtmCallEventListener rtmCallEventListener = (RtmCallEventListener) RtmCallManagerImpl.this.eventListenerAtomic.get();
            if (remoteInvitationWrapper != null && rtmCallEventListener != null) {
                rtmCallEventListener.onRemoteInvitationAccepted(remoteInvitationWrapper);
            } else {
                Logging.m137341e(RtmCallManagerImpl.TAG, "remote accepted but callback target lost!");
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // io.agora.rtm.jni.IRtmCallEventHandler
        public void onRemoteInvitationCanceled(IRemoteCallInvitation iRemoteCallInvitation) {
            RemoteInvitationWrapper remoteInvitationWrapper;
            Logging.m137344i(RtmCallManagerImpl.TAG, "remote invitation canceled");
            synchronized (RtmCallManagerImpl.this.lock) {
                remoteInvitationWrapper = (RemoteInvitationWrapper) RtmCallManagerImpl.this.remoteInvitationLruCache.remove(Long.valueOf(AgoraRtmServiceJNI.getRemoteInvitationKey(iRemoteCallInvitation)));
            }
            RtmCallEventListener rtmCallEventListener = (RtmCallEventListener) RtmCallManagerImpl.this.eventListenerAtomic.get();
            if (remoteInvitationWrapper != null && rtmCallEventListener != null) {
                rtmCallEventListener.onRemoteInvitationCanceled(remoteInvitationWrapper);
            } else {
                Logging.m137341e(RtmCallManagerImpl.TAG, "remote canceled but callback target lost!");
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // io.agora.rtm.jni.IRtmCallEventHandler
        public void onRemoteInvitationFailure(IRemoteCallInvitation iRemoteCallInvitation, REMOTE_INVITATION_ERR_CODE remote_invitation_err_code) {
            RemoteInvitationWrapper remoteInvitationWrapper;
            Logging.m137344i(RtmCallManagerImpl.TAG, "remote invite failure: " + remote_invitation_err_code);
            synchronized (RtmCallManagerImpl.this.lock) {
                remoteInvitationWrapper = (RemoteInvitationWrapper) RtmCallManagerImpl.this.remoteInvitationLruCache.remove(Long.valueOf(AgoraRtmServiceJNI.getRemoteInvitationKey(iRemoteCallInvitation)));
            }
            RtmCallEventListener rtmCallEventListener = (RtmCallEventListener) RtmCallManagerImpl.this.eventListenerAtomic.get();
            if (remoteInvitationWrapper != null && rtmCallEventListener != null) {
                rtmCallEventListener.onRemoteInvitationFailure(remoteInvitationWrapper, remote_invitation_err_code.swigValue());
            } else {
                Logging.m137341e(RtmCallManagerImpl.TAG, "remote failure but callback target lost!");
            }
        }

        @Override // io.agora.rtm.jni.IRtmCallEventHandler
        public void onRemoteInvitationReceived(IRemoteCallInvitation iRemoteCallInvitation) {
            Logging.m137344i(RtmCallManagerImpl.TAG, "remote invite received, caller: " + Logging.desensetize(iRemoteCallInvitation.getCallerId()));
            RemoteInvitationWrapper remoteInvitationWrapper = new RemoteInvitationWrapper(iRemoteCallInvitation);
            synchronized (RtmCallManagerImpl.this.lock) {
                RtmCallManagerImpl.this.remoteInvitationLruCache.put(Long.valueOf(AgoraRtmServiceJNI.getRemoteInvitationKey(iRemoteCallInvitation)), remoteInvitationWrapper);
            }
            RtmCallEventListener rtmCallEventListener = (RtmCallEventListener) RtmCallManagerImpl.this.eventListenerAtomic.get();
            if (rtmCallEventListener != null) {
                rtmCallEventListener.onRemoteInvitationReceived(remoteInvitationWrapper);
            } else {
                Logging.m137341e(RtmCallManagerImpl.TAG, "remote received but callback target lost!");
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // io.agora.rtm.jni.IRtmCallEventHandler
        public void onRemoteInvitationRefused(IRemoteCallInvitation iRemoteCallInvitation) {
            RemoteInvitationWrapper remoteInvitationWrapper;
            Logging.m137344i(RtmCallManagerImpl.TAG, "remote invite refused");
            synchronized (RtmCallManagerImpl.this.lock) {
                remoteInvitationWrapper = (RemoteInvitationWrapper) RtmCallManagerImpl.this.remoteInvitationLruCache.remove(Long.valueOf(AgoraRtmServiceJNI.getRemoteInvitationKey(iRemoteCallInvitation)));
            }
            RtmCallEventListener rtmCallEventListener = (RtmCallEventListener) RtmCallManagerImpl.this.eventListenerAtomic.get();
            if (remoteInvitationWrapper != null && rtmCallEventListener != null) {
                rtmCallEventListener.onRemoteInvitationRefused(remoteInvitationWrapper);
            } else {
                Logging.m137341e(RtmCallManagerImpl.TAG, "remote refused but callback target lost!");
            }
        }
    }

    private static void handleApiCallResult(@NonNull INVITATION_API_CALL_ERR_CODE invitation_api_call_err_code, ResultCallback<Void> resultCallback) {
        if (resultCallback == null) {
            return;
        }
        if (invitation_api_call_err_code == INVITATION_API_CALL_ERR_CODE.INVITATION_API_CALL_ERR_OK) {
            resultCallback.onSuccess(null);
        } else {
            resultCallback.onFailure(new ErrorInfo(invitation_api_call_err_code.swigValue(), invitation_api_call_err_code.toString()));
        }
    }

    private boolean nativeNotInitialized() {
        RtmClientImpl rtmClientImpl;
        if (this.callManagerNative != null && (rtmClientImpl = this.rtmClient) != null && rtmClientImpl.mRtmServiceNative != null) {
            return false;
        }
        Logging.m137346w(TAG, "rtm native not ready");
        return true;
    }

    @Override // io.agora.rtm.RtmCallManager
    public void acceptRemoteInvitation(RemoteInvitation remoteInvitation, ResultCallback<Void> resultCallback) {
        INVITATION_API_CALL_ERR_CODE invitation_api_call_err_codeValueToApiCallErrEnumSafe;
        String str = TAG;
        Logging.m137344i(str, "accept invitation");
        if (remoteInvitation instanceof RemoteInvitationWrapper) {
            synchronized (this.lock) {
                try {
                    RemoteInvitationWrapper remoteInvitationWrapper = (RemoteInvitationWrapper) remoteInvitation;
                    if (nativeNotInitialized()) {
                        invitation_api_call_err_codeValueToApiCallErrEnumSafe = INVITATION_API_CALL_ERR_CODE.INVITATION_API_CALL_ERR_NOT_STARTED;
                    } else {
                        int iAcceptRemoteInvitation = this.callManagerNative.acceptRemoteInvitation(remoteInvitationWrapper.invitationNative);
                        Logging.m137344i(str, "accept invite from " + Logging.desensetize(remoteInvitationWrapper.getCallerId()) + " ret: " + iAcceptRemoteInvitation);
                        invitation_api_call_err_codeValueToApiCallErrEnumSafe = valueToApiCallErrEnumSafe(iAcceptRemoteInvitation);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } else {
            Logging.m137341e(str, "invalid invitation: " + remoteInvitation);
            invitation_api_call_err_codeValueToApiCallErrEnumSafe = INVITATION_API_CALL_ERR_CODE.INVITATION_API_CALL_ERR_INVALID_ARGUMENT;
        }
        handleApiCallResult(invitation_api_call_err_codeValueToApiCallErrEnumSafe, resultCallback);
    }

    public boolean attach(RtmClientImpl rtmClientImpl) {
        boolean z11;
        synchronized (this.lock) {
            this.rtmClient = rtmClientImpl;
            CallEventHandlerNative callEventHandlerNative = new CallEventHandlerNative();
            this.callEventListenerNative = callEventHandlerNative;
            IRtmCallManager rtmCallManager = rtmClientImpl.mRtmServiceNative.getRtmCallManager(callEventHandlerNative);
            this.callManagerNative = rtmCallManager;
            z11 = true;
            this.isNativeAttached = true;
            if (rtmCallManager == null) {
                z11 = false;
            }
        }
        return z11;
    }

    @Override // io.agora.rtm.RtmCallManager
    public void cancelLocalInvitation(LocalInvitation localInvitation, ResultCallback<Void> resultCallback) {
        INVITATION_API_CALL_ERR_CODE invitation_api_call_err_codeValueToApiCallErrEnumSafe;
        String str = TAG;
        Logging.m137344i(str, "cancel invitation");
        if (localInvitation instanceof LocalInvitationWrapper) {
            synchronized (this.lock) {
                try {
                    LocalInvitationWrapper localInvitationWrapper = (LocalInvitationWrapper) localInvitation;
                    if (nativeNotInitialized()) {
                        invitation_api_call_err_codeValueToApiCallErrEnumSafe = INVITATION_API_CALL_ERR_CODE.INVITATION_API_CALL_ERR_NOT_STARTED;
                    } else {
                        int iCancelLocalInvitation = this.callManagerNative.cancelLocalInvitation(localInvitationWrapper.invitationNative);
                        Logging.m137344i(str, "cancel invite to " + Logging.desensetize(localInvitationWrapper.getCalleeId()) + " ret: " + iCancelLocalInvitation);
                        invitation_api_call_err_codeValueToApiCallErrEnumSafe = valueToApiCallErrEnumSafe(iCancelLocalInvitation);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } else {
            Logging.m137341e(str, "invalid invitation: " + localInvitation);
            invitation_api_call_err_codeValueToApiCallErrEnumSafe = INVITATION_API_CALL_ERR_CODE.INVITATION_API_CALL_ERR_INVALID_ARGUMENT;
        }
        handleApiCallResult(invitation_api_call_err_codeValueToApiCallErrEnumSafe, resultCallback);
    }

    @Override // io.agora.rtm.RtmCallManager
    public LocalInvitation createLocalInvitation(String str) {
        String str2 = TAG;
        Logging.m137344i(str2, "create call invitation, callee: " + Logging.desensetize(str));
        synchronized (this.lock) {
            try {
                if (nativeNotInitialized()) {
                    return null;
                }
                LocalInvitationWrapper localInvitationWrapperCreate = LocalInvitationWrapper.create(this.callManagerNative, str);
                if (localInvitationWrapperCreate == null) {
                    Logging.m137341e(str2, "failed to create invitation");
                } else {
                    this.localInvitationLruCache.put(Long.valueOf(AgoraRtmServiceJNI.getLocalInvitationKey(localInvitationWrapperCreate.invitationNative)), localInvitationWrapperCreate);
                }
                return localInvitationWrapperCreate;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void detach() {
        synchronized (this.lock) {
            try {
                IRtmCallManager iRtmCallManager = this.callManagerNative;
                if (iRtmCallManager != null) {
                    iRtmCallManager.release();
                    this.callManagerNative = null;
                }
                CallEventHandlerNative callEventHandlerNative = this.callEventListenerNative;
                if (callEventHandlerNative != null) {
                    callEventHandlerNative.delete();
                    this.callEventListenerNative = null;
                }
                this.rtmClient = null;
                this.isNativeAttached = false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtm.RtmCallManager
    public void refuseRemoteInvitation(RemoteInvitation remoteInvitation, ResultCallback<Void> resultCallback) {
        INVITATION_API_CALL_ERR_CODE invitation_api_call_err_codeValueToApiCallErrEnumSafe;
        String str = TAG;
        Logging.m137344i(str, "refuse invitation");
        if (remoteInvitation instanceof RemoteInvitationWrapper) {
            synchronized (this.lock) {
                try {
                    RemoteInvitationWrapper remoteInvitationWrapper = (RemoteInvitationWrapper) remoteInvitation;
                    if (nativeNotInitialized()) {
                        invitation_api_call_err_codeValueToApiCallErrEnumSafe = INVITATION_API_CALL_ERR_CODE.INVITATION_API_CALL_ERR_NOT_STARTED;
                    } else {
                        int iRefuseRemoteInvitation = this.callManagerNative.refuseRemoteInvitation(remoteInvitationWrapper.invitationNative);
                        Logging.m137344i(str, "refuse invite from " + Logging.desensetize(remoteInvitationWrapper.getCallerId()) + " ret: " + iRefuseRemoteInvitation);
                        invitation_api_call_err_codeValueToApiCallErrEnumSafe = valueToApiCallErrEnumSafe(iRefuseRemoteInvitation);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } else {
            Logging.m137341e(str, "refuse invalid invitation: " + remoteInvitation);
            invitation_api_call_err_codeValueToApiCallErrEnumSafe = INVITATION_API_CALL_ERR_CODE.INVITATION_API_CALL_ERR_INVALID_ARGUMENT;
        }
        handleApiCallResult(invitation_api_call_err_codeValueToApiCallErrEnumSafe, resultCallback);
    }

    @Override // io.agora.rtm.RtmCallManager
    public void sendLocalInvitation(LocalInvitation localInvitation, ResultCallback<Void> resultCallback) {
        INVITATION_API_CALL_ERR_CODE invitation_api_call_err_codeValueToApiCallErrEnumSafe;
        String str = TAG;
        Logging.m137344i(str, "send invite");
        if (localInvitation instanceof LocalInvitationWrapper) {
            LocalInvitationWrapper localInvitationWrapper = (LocalInvitationWrapper) localInvitation;
            synchronized (this.lock) {
                try {
                    if (nativeNotInitialized()) {
                        invitation_api_call_err_codeValueToApiCallErrEnumSafe = INVITATION_API_CALL_ERR_CODE.INVITATION_API_CALL_ERR_NOT_STARTED;
                    } else {
                        int iSendLocalInvitation = this.callManagerNative.sendLocalInvitation(localInvitationWrapper.invitationNative);
                        Logging.m137344i(str, "send invite to " + Logging.desensetize(localInvitationWrapper.getCalleeId()) + " ret: " + iSendLocalInvitation);
                        invitation_api_call_err_codeValueToApiCallErrEnumSafe = valueToApiCallErrEnumSafe(iSendLocalInvitation);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } else {
            Logging.m137341e(str, "[send] invalid invitation: " + localInvitation);
            invitation_api_call_err_codeValueToApiCallErrEnumSafe = INVITATION_API_CALL_ERR_CODE.INVITATION_API_CALL_ERR_INVALID_ARGUMENT;
        }
        handleApiCallResult(invitation_api_call_err_codeValueToApiCallErrEnumSafe, resultCallback);
    }

    @Override // io.agora.rtm.RtmCallManager
    public void setEventListener(RtmCallEventListener rtmCallEventListener) {
        this.eventListenerAtomic.set(rtmCallEventListener);
    }

    @NonNull
    private static INVITATION_API_CALL_ERR_CODE valueToApiCallErrEnumSafe(int i11) {
        try {
            return INVITATION_API_CALL_ERR_CODE.swigToEnum(i11);
        } catch (IllegalArgumentException e11) {
            Logging.m137341e("RTM_EXCEPTION", e11.getMessage());
            return INVITATION_API_CALL_ERR_CODE.INVITATION_API_CALL_ERR_INVALID_ARGUMENT;
        }
    }
}
