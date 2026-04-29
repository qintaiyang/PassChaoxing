package androidx.test.runner.intercepting;

import android.app.Activity;
import android.content.Intent;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public interface InterceptingActivityFactory {
    Activity create(ClassLoader classLoader, String className, Intent intent);

    boolean shouldIntercept(ClassLoader classLoader, String className, Intent intent);
}
