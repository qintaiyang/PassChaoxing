package org.greenrobot.eventbus;

import java.lang.reflect.Method;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class SubscriberMethod {
    final Class<?> eventType;
    final Method method;
    String methodString;
    final int priority;
    final boolean sticky;
    final ThreadMode threadMode;

    private synchronized void checkMethodString() {
        if (this.methodString == null) {
            StringBuilder sb2 = new StringBuilder(64);
            sb2.append(this.method.getDeclaringClass().getName());
            sb2.append('#');
            sb2.append(this.method.getName());
            sb2.append('(');
            sb2.append(this.eventType.getName());
            this.methodString = sb2.toString();
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SubscriberMethod)) {
            return false;
        }
        checkMethodString();
        SubscriberMethod subscriberMethod = (SubscriberMethod) obj;
        subscriberMethod.checkMethodString();
        return this.methodString.equals(subscriberMethod.methodString);
    }

    public int hashCode() {
        return this.method.hashCode();
    }

    public SubscriberMethod(Method method, Class<?> cls, ThreadMode threadMode, int i11, boolean z11) {
        this.method = method;
        this.threadMode = threadMode;
        this.eventType = cls;
        this.priority = i11;
        this.sticky = z11;
    }
}
