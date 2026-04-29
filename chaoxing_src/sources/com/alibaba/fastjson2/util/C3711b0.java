package com.alibaba.fastjson2.util;

import java.lang.reflect.Field;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.util.b0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3711b0 {

    /* renamed from: a */
    public static final int f7080a;

    /* renamed from: b */
    public static final Field f7081b;

    /* renamed from: c */
    public static final long f7082c;

    /* renamed from: d */
    public static volatile boolean f7083d;

    /* renamed from: e */
    public static final Class<?> f7084e;

    /* renamed from: f */
    public static final Class<?> f7085f;

    /* renamed from: g */
    public static final boolean f7086g;

    /* renamed from: h */
    public static final boolean f7087h;

    /* renamed from: a */
    public static /* synthetic */ boolean m7824a(Object obj) {
        try {
            return C3749u0.f7221a != null;
        } catch (Throwable unused) {
            return false;
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:26:0x0024
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:131)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:57)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:49)
        */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    static {
        /*
            java.lang.String r0 = "java.specification.version"
            java.lang.String r0 = java.lang.System.getProperty(r0)     // Catch: java.lang.Throwable -> L1a
            java.lang.String r1 = "1."
            boolean r1 = r0.startsWith(r1)     // Catch: java.lang.Throwable -> L1a
            if (r1 == 0) goto L15
            r1 = 2
            java.lang.String r0 = r0.substring(r1)     // Catch: java.lang.Throwable -> L1a
        L15:
            int r0 = java.lang.Integer.parseInt(r0)     // Catch: java.lang.Throwable -> L1a
            goto L1b
        L1a:
            r0 = -1
        L1b:
            r1 = 1
            r2 = 0
            java.lang.Class<javax.sql.DataSource> r3 = javax.sql.DataSource.class
            java.lang.Class<javax.sql.RowSet> r4 = javax.sql.RowSet.class
            r5 = 1
            goto L27
        L23:
            r3 = r2
        L24:
            r4 = 0
            r4 = r2
            r5 = 0
        L27:
            com.alibaba.fastjson2.util.C3711b0.f7084e = r3
            com.alibaba.fastjson2.util.C3711b0.f7085f = r4
            com.alibaba.fastjson2.util.C3711b0.f7086g = r5
            com.alibaba.fastjson2.util.C3711b0.f7080a = r0
            r3 = 8
            r4 = -1
            if (r0 != r3) goto L4e
            java.lang.Class<java.lang.String> r0 = java.lang.String.class
            java.lang.String r3 = "value"
            java.lang.reflect.Field r0 = r0.getDeclaredField(r3)     // Catch: java.lang.Exception -> L46
            r0.setAccessible(r1)     // Catch: java.lang.Exception -> L47
            long r4 = com.alibaba.fastjson2.util.C3749u0.m7959a(r0)     // Catch: java.lang.Exception -> L47
            goto L49
        L46:
            r0 = r2
        L47:
            com.alibaba.fastjson2.util.C3711b0.f7083d = r1
        L49:
            com.alibaba.fastjson2.util.C3711b0.f7081b = r0
            com.alibaba.fastjson2.util.C3711b0.f7082c = r4
            goto L54
        L4e:
            com.alibaba.fastjson2.util.C3711b0.f7083d = r1
            com.alibaba.fastjson2.util.C3711b0.f7081b = r2
            com.alibaba.fastjson2.util.C3711b0.f7082c = r4
        L54:
            com.alibaba.fastjson2.util.a0 r0 = new com.alibaba.fastjson2.util.a0
            r0.<init>()
            boolean r0 = a1.a0.a(r0, r2)
            com.alibaba.fastjson2.util.C3711b0.f7087h = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson2.util.C3711b0.<clinit>():void");
    }

    /* renamed from: b */
    public static boolean m7825b(Class<?> cls) {
        Class<?> cls2 = f7084e;
        if (cls2 != null && cls2.isAssignableFrom(cls)) {
            return true;
        }
        Class<?> cls3 = f7085f;
        return cls3 != null && cls3.isAssignableFrom(cls);
    }
}
