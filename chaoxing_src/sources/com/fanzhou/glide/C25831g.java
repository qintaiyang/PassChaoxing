package com.fanzhou.glide;

import androidx.annotation.NonNull;
import de.C32534r;
import java.io.InputStream;
import okhttp3.Call;
import p758m3.C37615e;
import p849p3.C38883g;
import p849p3.C38894r;
import p849p3.InterfaceC38890n;
import p849p3.InterfaceC38891o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.fanzhou.glide.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25831g implements InterfaceC38890n<C38883g, InputStream> {

    /* renamed from: a */
    public final Call.Factory f98865a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.glide.g$a */
    public static class a implements InterfaceC38891o<C38883g, InputStream> {

        /* renamed from: b */
        public static volatile Call.Factory f98866b;

        /* renamed from: a */
        public final Call.Factory f98867a;

        public a() {
            this(m105583a());
        }

        public a(@NonNull Call.Factory client) {
            this.f98867a = client;
        }

        /* renamed from: a */
        public static Call.Factory m105583a() {
            if (f98866b == null) {
                synchronized (a.class) {
                    try {
                        if (f98866b == null) {
                            f98866b = C32534r.m132426a().m133386b();
                        }
                    } finally {
                    }
                }
            }
            return f98866b;
        }

        @Override // p849p3.InterfaceC38891o
        @NonNull
        /* renamed from: b */
        public InterfaceC38890n<C38883g, InputStream> mo105584b(C38894r multiFactory) {
            return new C25831g(this.f98867a);
        }

        @Override // p849p3.InterfaceC38891o
        /* renamed from: c */
        public void mo105585c() {
        }
    }

    @Override // p849p3.InterfaceC38890n
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo105580b(@NonNull C38883g url) {
        return true;
    }

    @Override // p849p3.InterfaceC38890n
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC38890n.a<InputStream> mo105579a(@NonNull C38883g model, int width, int height, @NonNull C37615e options) {
        return new InterfaceC38890n.a<>(model, new C25830f(this.f98865a, model));
    }

    public C25831g(@NonNull Call.Factory client) {
        this.f98865a = client;
    }
}
