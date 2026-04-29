package io.agora.rtm;

import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class RtmChannel {
    public abstract String getId();

    public abstract void getMembers(ResultCallback<List<RtmChannelMember>> resultCallback);

    public abstract void join(ResultCallback<Void> resultCallback);

    public abstract void leave(ResultCallback<Void> resultCallback);

    public abstract void release();

    public abstract void sendMessage(RtmMessage rtmMessage, ResultCallback<Void> resultCallback);

    public abstract void sendMessage(RtmMessage rtmMessage, SendMessageOptions sendMessageOptions, ResultCallback<Void> resultCallback);
}
