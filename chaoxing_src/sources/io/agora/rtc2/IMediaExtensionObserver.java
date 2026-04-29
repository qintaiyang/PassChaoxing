package io.agora.rtc2;

import io.agora.base.internal.CalledByNative;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public interface IMediaExtensionObserver {
    @CalledByNative
    boolean needExtensionContext();

    @CalledByNative
    @Deprecated
    void onError(String provider, String extension, int error, String message);

    @CalledByNative
    void onErrorWithContext(ExtensionContext extContext, int error, String message);

    @CalledByNative
    @Deprecated
    void onEvent(String provider, String extension, String key, String value);

    @CalledByNative
    void onEventWithContext(ExtensionContext extContext, String key, String value);

    @CalledByNative
    @Deprecated
    void onStarted(String provider, String extension);

    @CalledByNative
    void onStartedWithContext(ExtensionContext extContext);

    @CalledByNative
    @Deprecated
    void onStopped(String provider, String extension);

    @CalledByNative
    void onStoppedWithContext(ExtensionContext extContext);
}
