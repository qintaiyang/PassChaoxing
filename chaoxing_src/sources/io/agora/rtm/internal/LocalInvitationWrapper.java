package io.agora.rtm.internal;

import io.agora.common.Logging;
import io.agora.common.annotation.NonNull;
import io.agora.rtm.LocalInvitation;
import io.agora.rtm.jni.ILocalCallInvitation;
import io.agora.rtm.jni.IRtmCallManager;
import p774n2.C37850f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
class LocalInvitationWrapper implements LocalInvitation {
    private static final String TAG = "LocalInvitationWrapper";
    private String calleeId;
    ILocalCallInvitation invitationNative;
    private String content = "";
    private String channelId = "";

    private boolean isNativeNull() {
        if (this.invitationNative != null) {
            return false;
        }
        Logging.m137341e(TAG, "native is null!");
        return true;
    }

    @Override // io.agora.rtm.LocalInvitation
    public String getCalleeId() {
        return this.calleeId;
    }

    @Override // io.agora.rtm.LocalInvitation
    public String getChannelId() {
        return this.channelId;
    }

    @Override // io.agora.rtm.LocalInvitation
    public String getContent() {
        return this.content;
    }

    @Override // io.agora.rtm.LocalInvitation
    public void setChannelId(String str) {
        this.channelId = str;
        if (isNativeNull()) {
            return;
        }
        this.invitationNative.setChannelId(str);
    }

    @Override // io.agora.rtm.LocalInvitation
    public void setContent(String str) {
        this.content = str;
        if (isNativeNull()) {
            return;
        }
        this.invitationNative.setContent(str);
    }

    public String toString() {
        return "localInvitation {callee: " + getCalleeId() + ", channelId: " + getChannelId() + C37850f.f139769d;
    }

    private LocalInvitationWrapper(ILocalCallInvitation iLocalCallInvitation, String str) {
        this.invitationNative = iLocalCallInvitation;
        this.calleeId = str;
    }

    public static LocalInvitationWrapper create(@NonNull IRtmCallManager iRtmCallManager, String str) {
        ILocalCallInvitation iLocalCallInvitationCreateLocalCallInvitation = iRtmCallManager.createLocalCallInvitation(str);
        if (iLocalCallInvitationCreateLocalCallInvitation == null) {
            return null;
        }
        return new LocalInvitationWrapper(iLocalCallInvitationCreateLocalCallInvitation, str);
    }

    public void finalize() throws Throwable {
        super.finalize();
        if (!isNativeNull()) {
            this.invitationNative.release();
        }
    }

    @Override // io.agora.rtm.LocalInvitation
    public String getResponse() {
        if (isNativeNull()) {
            return "";
        }
        return this.invitationNative.getResponse();
    }

    @Override // io.agora.rtm.LocalInvitation
    public int getState() {
        if (isNativeNull()) {
            return 0;
        }
        return this.invitationNative.getState().swigValue();
    }
}
