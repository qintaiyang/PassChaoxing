package com.chaoxing.library.app;

import android.app.Activity;
import android.os.Bundle;
import androidx.annotation.MainThread;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.library.app.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public interface InterfaceC8100a {
    void addMessageReceiver(InterfaceC8101b messageReceiver);

    void clearMessageReceiver();

    @MainThread
    boolean onReceiveMessage(int what, Bundle message);

    @MainThread
    Activity previousActivity();

    void removeMessageReceiver(InterfaceC8101b messageReceiver);

    void sendMessage(int what, Bundle message);
}
