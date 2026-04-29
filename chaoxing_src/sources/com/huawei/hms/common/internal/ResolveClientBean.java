package com.huawei.hms.common.internal;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class ResolveClientBean {

    /* renamed from: a */
    private final int f102840a;

    /* renamed from: b */
    private final AnyClient f102841b;

    /* renamed from: c */
    private int f102842c;

    public void clientReconnect() {
        this.f102841b.connect(this.f102842c, true);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof ResolveClientBean)) {
            return false;
        }
        return this.f102841b.equals(((ResolveClientBean) obj).f102841b);
    }

    public AnyClient getClient() {
        return this.f102841b;
    }

    public int hashCode() {
        return this.f102840a;
    }

    public ResolveClientBean(AnyClient anyClient, int i11) {
        this.f102841b = anyClient;
        this.f102840a = Objects.hashCode(anyClient);
        this.f102842c = i11;
    }
}
