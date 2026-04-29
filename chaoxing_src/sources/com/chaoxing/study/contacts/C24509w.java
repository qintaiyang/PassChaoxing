package com.chaoxing.study.contacts;

import android.text.TextUtils;
import java.util.Objects;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.study.contacts.w */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C24509w {

    /* renamed from: a */
    public String f93111a;

    /* renamed from: b */
    public String f93112b;

    public C24509w() {
    }

    public boolean equals(Object o11) {
        if (this == o11) {
            return true;
        }
        if (o11 != null && getClass() == o11.getClass()) {
            C24509w c24509w = (C24509w) o11;
            if (!TextUtils.isEmpty(this.f93111a) && Objects.equals(this.f93111a, c24509w.f93111a)) {
                return true;
            }
            if (!TextUtils.isEmpty(this.f93112b) && Objects.equals(this.f93112b, c24509w.f93112b)) {
                return true;
            }
        }
        return false;
    }

    public C24509w(String uid, String puid) {
        this.f93111a = uid;
        this.f93112b = puid;
    }

    public int hashCode() {
        return Objects.hash(this.f93111a, this.f93112b);
    }
}
