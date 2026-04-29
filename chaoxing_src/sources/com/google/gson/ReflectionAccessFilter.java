package com.google.gson;

import com.google.gson.internal.C26932j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public interface ReflectionAccessFilter {

    /* renamed from: a */
    public static final ReflectionAccessFilter f101217a = new C26849a();

    /* renamed from: b */
    public static final ReflectionAccessFilter f101218b = new C26850b();

    /* renamed from: c */
    public static final ReflectionAccessFilter f101219c = new C26851c();

    /* renamed from: d */
    public static final ReflectionAccessFilter f101220d = new C26852d();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum FilterResult {
        ALLOW,
        INDECISIVE,
        BLOCK_INACCESSIBLE,
        BLOCK_ALL
    }

    /* renamed from: a */
    FilterResult mo107956a(Class<?> cls);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.google.gson.ReflectionAccessFilter$a */
    public class C26849a implements ReflectionAccessFilter {
        @Override // com.google.gson.ReflectionAccessFilter
        /* renamed from: a */
        public FilterResult mo107956a(Class<?> cls) {
            if (C26932j.m108236f(cls)) {
                return FilterResult.BLOCK_INACCESSIBLE;
            }
            return FilterResult.INDECISIVE;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.google.gson.ReflectionAccessFilter$b */
    public class C26850b implements ReflectionAccessFilter {
        @Override // com.google.gson.ReflectionAccessFilter
        /* renamed from: a */
        public FilterResult mo107956a(Class<?> cls) {
            if (C26932j.m108236f(cls)) {
                return FilterResult.BLOCK_ALL;
            }
            return FilterResult.INDECISIVE;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.google.gson.ReflectionAccessFilter$c */
    public class C26851c implements ReflectionAccessFilter {
        @Override // com.google.gson.ReflectionAccessFilter
        /* renamed from: a */
        public FilterResult mo107956a(Class<?> cls) {
            if (C26932j.m108233c(cls)) {
                return FilterResult.BLOCK_ALL;
            }
            return FilterResult.INDECISIVE;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.google.gson.ReflectionAccessFilter$d */
    public class C26852d implements ReflectionAccessFilter {
        @Override // com.google.gson.ReflectionAccessFilter
        /* renamed from: a */
        public FilterResult mo107956a(Class<?> cls) {
            if (C26932j.m108235e(cls)) {
                return FilterResult.BLOCK_ALL;
            }
            return FilterResult.INDECISIVE;
        }
    }
}
