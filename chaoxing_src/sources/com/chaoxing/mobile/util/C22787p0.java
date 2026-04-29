package com.chaoxing.mobile.util;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.util.p0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22787p0 {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.util.p0$a */
    public class a implements ParameterizedType {

        /* renamed from: a */
        public final /* synthetic */ Type[] f84196a;

        /* renamed from: b */
        public final /* synthetic */ Class f84197b;

        @Override // java.lang.reflect.ParameterizedType
        public Type getOwnerType() {
            return null;
        }

        public a(final Type[] val$args, final Class val$raw) {
            this.f84196a = val$args;
            this.f84197b = val$raw;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type[] getActualTypeArguments() {
            return this.f84196a;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getRawType() {
            return this.f84197b;
        }
    }

    /* renamed from: a */
    public static ParameterizedType m91446a(final Class raw, final Type... args) {
        return new a(args, raw);
    }
}
