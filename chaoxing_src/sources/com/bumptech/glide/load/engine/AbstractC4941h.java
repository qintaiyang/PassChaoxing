package com.bumptech.glide.load.engine;

import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.EncodeStrategy;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.engine.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC4941h {

    /* renamed from: a */
    public static final AbstractC4941h f14274a = new a();

    /* renamed from: b */
    public static final AbstractC4941h f14275b = new b();

    /* renamed from: c */
    public static final AbstractC4941h f14276c = new c();

    /* renamed from: d */
    public static final AbstractC4941h f14277d = new d();

    /* renamed from: e */
    public static final AbstractC4941h f14278e = new e();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.engine.h$a */
    public class a extends AbstractC4941h {
        @Override // com.bumptech.glide.load.engine.AbstractC4941h
        /* renamed from: a */
        public boolean mo14562a() {
            return true;
        }

        @Override // com.bumptech.glide.load.engine.AbstractC4941h
        /* renamed from: b */
        public boolean mo14563b() {
            return true;
        }

        @Override // com.bumptech.glide.load.engine.AbstractC4941h
        /* renamed from: c */
        public boolean mo14564c(DataSource dataSource) {
            return dataSource == DataSource.REMOTE;
        }

        @Override // com.bumptech.glide.load.engine.AbstractC4941h
        /* renamed from: d */
        public boolean mo14565d(boolean z9, DataSource dataSource, EncodeStrategy encodeStrategy) {
            return (dataSource == DataSource.RESOURCE_DISK_CACHE || dataSource == DataSource.MEMORY_CACHE) ? false : true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.engine.h$b */
    public class b extends AbstractC4941h {
        @Override // com.bumptech.glide.load.engine.AbstractC4941h
        /* renamed from: a */
        public boolean mo14562a() {
            return false;
        }

        @Override // com.bumptech.glide.load.engine.AbstractC4941h
        /* renamed from: b */
        public boolean mo14563b() {
            return false;
        }

        @Override // com.bumptech.glide.load.engine.AbstractC4941h
        /* renamed from: c */
        public boolean mo14564c(DataSource dataSource) {
            return false;
        }

        @Override // com.bumptech.glide.load.engine.AbstractC4941h
        /* renamed from: d */
        public boolean mo14565d(boolean z9, DataSource dataSource, EncodeStrategy encodeStrategy) {
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.engine.h$c */
    public class c extends AbstractC4941h {
        @Override // com.bumptech.glide.load.engine.AbstractC4941h
        /* renamed from: a */
        public boolean mo14562a() {
            return true;
        }

        @Override // com.bumptech.glide.load.engine.AbstractC4941h
        /* renamed from: b */
        public boolean mo14563b() {
            return false;
        }

        @Override // com.bumptech.glide.load.engine.AbstractC4941h
        /* renamed from: d */
        public boolean mo14565d(boolean z9, DataSource dataSource, EncodeStrategy encodeStrategy) {
            return false;
        }

        @Override // com.bumptech.glide.load.engine.AbstractC4941h
        /* renamed from: c */
        public boolean mo14564c(DataSource dataSource) {
            return (dataSource == DataSource.DATA_DISK_CACHE || dataSource == DataSource.MEMORY_CACHE) ? false : true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.engine.h$d */
    public class d extends AbstractC4941h {
        @Override // com.bumptech.glide.load.engine.AbstractC4941h
        /* renamed from: a */
        public boolean mo14562a() {
            return false;
        }

        @Override // com.bumptech.glide.load.engine.AbstractC4941h
        /* renamed from: b */
        public boolean mo14563b() {
            return true;
        }

        @Override // com.bumptech.glide.load.engine.AbstractC4941h
        /* renamed from: c */
        public boolean mo14564c(DataSource dataSource) {
            return false;
        }

        @Override // com.bumptech.glide.load.engine.AbstractC4941h
        /* renamed from: d */
        public boolean mo14565d(boolean z9, DataSource dataSource, EncodeStrategy encodeStrategy) {
            return (dataSource == DataSource.RESOURCE_DISK_CACHE || dataSource == DataSource.MEMORY_CACHE) ? false : true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.engine.h$e */
    public class e extends AbstractC4941h {
        @Override // com.bumptech.glide.load.engine.AbstractC4941h
        /* renamed from: a */
        public boolean mo14562a() {
            return true;
        }

        @Override // com.bumptech.glide.load.engine.AbstractC4941h
        /* renamed from: b */
        public boolean mo14563b() {
            return true;
        }

        @Override // com.bumptech.glide.load.engine.AbstractC4941h
        /* renamed from: c */
        public boolean mo14564c(DataSource dataSource) {
            return dataSource == DataSource.REMOTE;
        }

        @Override // com.bumptech.glide.load.engine.AbstractC4941h
        /* renamed from: d */
        public boolean mo14565d(boolean z9, DataSource dataSource, EncodeStrategy encodeStrategy) {
            return ((z9 && dataSource == DataSource.DATA_DISK_CACHE) || dataSource == DataSource.LOCAL) && encodeStrategy == EncodeStrategy.TRANSFORMED;
        }
    }

    /* renamed from: a */
    public abstract boolean mo14562a();

    /* renamed from: b */
    public abstract boolean mo14563b();

    /* renamed from: c */
    public abstract boolean mo14564c(DataSource dataSource);

    /* renamed from: d */
    public abstract boolean mo14565d(boolean z9, DataSource dataSource, EncodeStrategy encodeStrategy);
}
