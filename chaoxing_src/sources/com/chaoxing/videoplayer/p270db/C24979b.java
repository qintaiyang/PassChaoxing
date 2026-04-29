package com.chaoxing.videoplayer.p270db;

import android.content.Context;
import com.chaoxing.videoplayer.model.VideoItem;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import io.reactivex.AbstractC34882z;
import io.reactivex.schedulers.C34864b;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.videoplayer.db.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C24979b {

    /* renamed from: a */
    public static C24979b f95256a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.videoplayer.db.b$a */
    public class a implements Callable<Boolean> {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Context val$context;
        final /* synthetic */ PlayerRecord val$record;

        @Override // java.util.concurrent.Callable
        public /* bridge */ /* synthetic */ Boolean call() throws Exception {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolCall = call();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolCall;
        }

        public a(final Context val$context, final PlayerRecord val$record) {
            this.val$context = val$context;
            this.val$record = val$record;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public Boolean call() throws Exception {
            NBSRunnableInstrumentation.preRunMethod(this);
            C24979b.this.m102447a(this.val$context).mo102426i().mo102453a(this.val$record);
            Boolean bool = Boolean.TRUE;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return bool;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.videoplayer.db.b$b */
    public class b implements Callable<Boolean> {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Context val$context;
        final /* synthetic */ PlayerRecord val$record;

        @Override // java.util.concurrent.Callable
        public /* bridge */ /* synthetic */ Boolean call() throws Exception {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolCall = call();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolCall;
        }

        public b(final Context val$context, final PlayerRecord val$record) {
            this.val$context = val$context;
            this.val$record = val$record;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public Boolean call() throws Exception {
            NBSRunnableInstrumentation.preRunMethod(this);
            C24979b.this.m102447a(this.val$context).mo102426i().mo102454b(this.val$record);
            Boolean bool = Boolean.TRUE;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return bool;
        }
    }

    /* renamed from: b */
    public static C24979b m102446b() {
        if (f95256a == null) {
            f95256a = new C24979b();
        }
        return f95256a;
    }

    /* renamed from: e */
    public void m102450e(Context context, PlayerRecord record) {
        AbstractC34882z.fromCallable(new a(context, record)).subscribeOn(C34864b.m138669d()).subscribe();
    }

    /* renamed from: f */
    public void m102451f(Context context, VideoItem item, long playtime, long duration) {
        PlayerRecord playerRecord = new PlayerRecord();
        playerRecord.setPuid(item.getPuid());
        playerRecord.setVideoId(item.getId());
        playerRecord.setVideoName(item.getName());
        playerRecord.setPlayingTime(playtime);
        playerRecord.setDuration(duration);
        playerRecord.setInsertTime(System.currentTimeMillis());
        m102450e(context, playerRecord);
    }

    /* renamed from: g */
    public void m102452g(Context context, PlayerRecord record) {
        AbstractC34882z.fromCallable(new b(context, record)).subscribeOn(C34864b.m138669d()).subscribe();
    }

    /* renamed from: a */
    public PlayerDatabase m102447a(Context context) {
        return PlayerDatabase.m102425h(context.getApplicationContext());
    }

    /* renamed from: c */
    public long m102448c(Context context, VideoItem item) {
        PlayerRecord playerRecordM102449d = m102449d(context, item.getId(), item.getPuid());
        if (playerRecordM102449d != null && playerRecordM102449d.getPlayingTime() < playerRecordM102449d.getDuration()) {
            return playerRecordM102449d.getPlayingTime();
        }
        return 0L;
    }

    /* renamed from: d */
    public PlayerRecord m102449d(Context context, String videoId, String puid) {
        return m102447a(context).mo102426i().mo102455c(videoId, puid);
    }
}
