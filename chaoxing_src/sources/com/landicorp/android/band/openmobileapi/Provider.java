package com.landicorp.android.band.openmobileapi;

import com.landicorp.android.band.openmobileapi.internal.ErrorStrings;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class Provider {
    private Channel mChannel;

    public Channel getChannel() {
        return this.mChannel;
    }

    public Provider(Channel channel) throws IllegalStateException {
        if (channel != null) {
            if (!channel.isClosed()) {
                this.mChannel = channel;
                return;
            }
            throw new IllegalStateException(ErrorStrings.CHANNEL_CLOSED);
        }
        throw new IllegalStateException(ErrorStrings.paramNull("channel"));
    }
}
