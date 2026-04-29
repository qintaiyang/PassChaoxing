package org.easydarwin.easyscreenlive.screen_live.p829hw;

import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public interface VideoConsumer {
    int onVideo(byte[] data, int format);

    void onVideoStart(int width, int height) throws IOException;

    void onVideoStop();
}
