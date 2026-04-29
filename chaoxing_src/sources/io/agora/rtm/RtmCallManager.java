package io.agora.rtm;

import io.agora.common.annotation.NonNull;
import io.agora.common.annotation.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class RtmCallManager {
    public abstract void acceptRemoteInvitation(@NonNull RemoteInvitation remoteInvitation, ResultCallback<Void> resultCallback);

    public abstract void cancelLocalInvitation(@NonNull LocalInvitation localInvitation, ResultCallback<Void> resultCallback);

    @Nullable
    public abstract LocalInvitation createLocalInvitation(@NonNull String str);

    public abstract void refuseRemoteInvitation(@NonNull RemoteInvitation remoteInvitation, ResultCallback<Void> resultCallback);

    public abstract void sendLocalInvitation(@NonNull LocalInvitation localInvitation, ResultCallback<Void> resultCallback);

    public abstract void setEventListener(RtmCallEventListener rtmCallEventListener);
}
