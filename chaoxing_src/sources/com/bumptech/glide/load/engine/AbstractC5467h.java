package com.bumptech.glide.load.engine;

import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.EncodeStrategy;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.engine.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC5467h {

    /* renamed from: a */
    public static final AbstractC5467h f16001a = new a();

    /* renamed from: b */
    public static final AbstractC5467h f16002b = new b();

    /* renamed from: c */
    public static final AbstractC5467h f16003c = new c();

    /* renamed from: d */
    public static final AbstractC5467h f16004d = new d();

    /* renamed from: e */
    public static final AbstractC5467h f16005e = new e();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.engine.h$a */
    public class a extends AbstractC5467h {
        @Override // com.bumptech.glide.load.engine.AbstractC5467h
        /* renamed from: a */
        public boolean mo17832a() {
            return true;
        }

        @Override // com.bumptech.glide.load.engine.AbstractC5467h
        /* renamed from: b */
        public boolean mo17833b() {
            return true;
        }

        @Override // com.bumptech.glide.load.engine.AbstractC5467h
        /* renamed from: c */
        public boolean mo17834c(DataSource dataSource) {
            return dataSource == DataSource.REMOTE;
        }

        @Override // com.bumptech.glide.load.engine.AbstractC5467h
        /* renamed from: d */
        public boolean mo17835d(boolean z11, DataSource dataSource, EncodeStrategy encodeStrategy) {
            return (dataSource == DataSource.RESOURCE_DISK_CACHE || dataSource == DataSource.MEMORY_CACHE) ? false : true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.engine.h$b */
    public class b extends AbstractC5467h {
        @Override // com.bumptech.glide.load.engine.AbstractC5467h
        /* renamed from: a */
        public boolean mo17832a() {
            return false;
        }

        @Override // com.bumptech.glide.load.engine.AbstractC5467h
        /* renamed from: b */
        public boolean mo17833b() {
            return false;
        }

        @Override // com.bumptech.glide.load.engine.AbstractC5467h
        /* renamed from: c */
        public boolean mo17834c(DataSource dataSource) {
            return false;
        }

        @Override // com.bumptech.glide.load.engine.AbstractC5467h
        /* renamed from: d */
        public boolean mo17835d(boolean z11, DataSource dataSource, EncodeStrategy encodeStrategy) {
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.engine.h$c */
    public class c extends AbstractC5467h {
        @Override // com.bumptech.glide.load.engine.AbstractC5467h
        /* renamed from: a */
        public boolean mo17832a() {
            return true;
        }

        @Override // com.bumptech.glide.load.engine.AbstractC5467h
        /* renamed from: b */
        public boolean mo17833b() {
            return false;
        }

        @Override // com.bumptech.glide.load.engine.AbstractC5467h
        /* renamed from: d */
        public boolean mo17835d(boolean z11, DataSource dataSource, EncodeStrategy encodeStrategy) {
            return false;
        }

        @Override // com.bumptech.glide.load.engine.AbstractC5467h
        /* renamed from: c */
        public boolean mo17834c(DataSource dataSource) {
            return (dataSource == DataSource.DATA_DISK_CACHE || dataSource == DataSource.MEMORY_CACHE) ? false : true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.engine.h$d */
    public class d extends AbstractC5467h {
        @Override // com.bumptech.glide.load.engine.AbstractC5467h
        /* renamed from: a */
        public boolean mo17832a() {
            return false;
        }

        @Override // com.bumptech.glide.load.engine.AbstractC5467h
        /* renamed from: b */
        public boolean mo17833b() {
            return true;
        }

        @Override // com.bumptech.glide.load.engine.AbstractC5467h
        /* renamed from: c */
        public boolean mo17834c(DataSource dataSource) {
            return false;
        }

        @Override // com.bumptech.glide.load.engine.AbstractC5467h
        /* renamed from: d */
        public boolean mo17835d(boolean z11, DataSource dataSource, EncodeStrategy encodeStrategy) {
            return (dataSource == DataSource.RESOURCE_DISK_CACHE || dataSource == DataSource.MEMORY_CACHE) ? false : true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.engine.h$e */
    public class e extends AbstractC5467h {
        @Override // com.bumptech.glide.load.engine.AbstractC5467h
        /* renamed from: a */
        public boolean mo17832a() {
            return true;
        }

        @Override // com.bumptech.glide.load.engine.AbstractC5467h
        /* renamed from: b */
        public boolean mo17833b() {
            return true;
        }

        @Override // com.bumptech.glide.load.engine.AbstractC5467h
        /* renamed from: c */
        public boolean mo17834c(DataSource dataSource) {
            return dataSource == DataSource.REMOTE;
        }

        @Override // com.bumptech.glide.load.engine.AbstractC5467h
        /* renamed from: d */
        public boolean mo17835d(boolean z11, DataSource dataSource, EncodeStrategy encodeStrategy) {
            return ((z11 && dataSource == DataSource.DATA_DISK_CACHE) || dataSource == DataSource.LOCAL) && encodeStrategy == EncodeStrategy.TRANSFORMED;
        }
    }

    /* renamed from: a */
    public abstract boolean mo17832a();

    /* renamed from: b */
    public abstract boolean mo17833b();

    /* renamed from: c */
    public abstract boolean mo17834c(DataSource dataSource);

    /* renamed from: d */
    public abstract boolean mo17835d(boolean z11, DataSource dataSource, EncodeStrategy encodeStrategy);
}
