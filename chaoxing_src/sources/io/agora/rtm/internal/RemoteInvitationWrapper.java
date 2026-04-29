package io.agora.rtm.internal;

import io.agora.common.Logging;
import io.agora.common.annotation.NonNull;
import io.agora.rtm.RemoteInvitation;
import io.agora.rtm.jni.IRemoteCallInvitation;
import p774n2.C37850f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
class RemoteInvitationWrapper implements RemoteInvitation {
    private static final String TAG = "RemoteInvitationWrapper";
    IRemoteCallInvitation invitationNative;
    private String callerId = "";
    private String response = "";

    private boolean isNativeNull() {
        if (this.invitationNative != null) {
            return false;
        }
        Logging.m137341e(TAG, "native is null!");
        return true;
    }

    @Override // io.agora.rtm.RemoteInvitation
    public String getCallerId() {
        String str = this.callerId;
        if (str == null || str.isEmpty()) {
            this.callerId = isNativeNull() ? "" : this.invitationNative.getCallerId();
        }
        return this.callerId;
    }

    @Override // io.agora.rtm.RemoteInvitation
    public String getResponse() {
        return this.response;
    }

    @Override // io.agora.rtm.RemoteInvitation
    public void setResponse(String str) {
        this.response = str;
        if (isNativeNull()) {
            return;
        }
        this.invitationNative.setResponse(str);
    }

    public String toString() {
        return "remoteInvitation {callerId: " + getCallerId() + ", channelId: " + getChannelId() + C37850f.f139769d;
    }

    public RemoteInvitationWrapper(@NonNull IRemoteCallInvitation iRemoteCallInvitation) {
        this.invitationNative = iRemoteCallInvitation;
    }

    public void finalize() throws Throwable {
        super.finalize();
        if (!isNativeNull()) {
            this.invitationNative.release();
        }
    }

    @Override // io.agora.rtm.RemoteInvitation
    public String getChannelId() {
        if (isNativeNull()) {
            return "";
        }
        return this.invitationNative.getChannelId();
    }

    @Override // io.agora.rtm.RemoteInvitation
    public String getContent() {
        if (isNativeNull()) {
            return "";
        }
        return this.invitationNative.getContent();
    }

    @Override // io.agora.rtm.RemoteInvitation
    public int getState() {
        if (isNativeNull()) {
            return 0;
        }
        return this.invitationNative.getState().swigValue();
    }
}
