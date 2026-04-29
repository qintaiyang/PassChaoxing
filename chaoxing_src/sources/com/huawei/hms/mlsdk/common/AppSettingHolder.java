package com.huawei.hms.mlsdk.common;

import java.util.Arrays;
import p774n2.C37850f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class AppSettingHolder<T> {
    private final String persistenceKey;
    private final T setting;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AppSettingHolder) {
            AppSettingHolder appSettingHolder = (AppSettingHolder) obj;
            if (this.persistenceKey.equals(appSettingHolder.persistenceKey) && this.setting.equals(appSettingHolder.setting)) {
                return true;
            }
        }
        return false;
    }

    public static <T> AppSettingHolder<T> create(String str, T t11) {
        return new AppSettingHolder<>(str, t11);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.persistenceKey, this.setting});
    }

    public final String toString() {
        String str = this.persistenceKey;
        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 97 + String.valueOf(this.setting).length());
        sb2.append("MlModelDriverInstanceKey{persistentKey=");
        sb2.append(str);
        sb2.append(", setting=");
        sb2.append(this.setting);
        sb2.append(C37850f.f139769d);
        return sb2.toString();
    }

    private AppSettingHolder(String str, T t11) {
        if (str != null) {
            if (t11 != null) {
                this.persistenceKey = str;
                this.setting = t11;
                return;
            }
            throw new NullPointerException("Null setting");
        }
        throw new NullPointerException("Null PersistentKey");
    }
}
