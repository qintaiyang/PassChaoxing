package com.baidu.mapapi.map;

import android.util.Log;
import com.baidu.mapapi.common.Logger;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class TileOverlay {

    /* renamed from: a */
    private static final String f13188a = "TileOverlay";

    /* renamed from: b */
    private static int f13189b;

    /* renamed from: c */
    BaiduMap f13190c;

    /* renamed from: g */
    private TileProvider f13194g;

    /* renamed from: e */
    private HashMap<String, Tile> f13192e = new HashMap<>();

    /* renamed from: f */
    private HashSet<String> f13193f = new HashSet<>();

    /* renamed from: d */
    private ExecutorService f13191d = Executors.newFixedThreadPool(1);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.baidu.mapapi.map.TileOverlay$a */
    public class RunnableC4874a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ int f13195a;

        /* renamed from: b */
        final /* synthetic */ int f13196b;

        /* renamed from: c */
        final /* synthetic */ int f13197c;

        /* renamed from: d */
        final /* synthetic */ String f13198d;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC4874a(int i11, int i12, int i13, String str) {
            this.f13195a = i11;
            this.f13196b = i12;
            this.f13197c = i13;
            this.f13198d = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Tile tile = ((FileTileProvider) TileOverlay.this.f13194g).getTile(this.f13195a, this.f13196b, this.f13197c);
            if (tile != null) {
                if (tile.width == 256 && tile.height == 256) {
                    TileOverlay.this.m14513a(this.f13195a + "_" + this.f13196b + "_" + this.f13197c, tile);
                } else {
                    Log.e(TileOverlay.f13188a, "FileTile pic must be 256 * 256");
                }
            } else {
                Log.e(TileOverlay.f13188a, "FileTile pic is null");
            }
            TileOverlay.this.f13193f.remove(this.f13198d);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: c */
    private synchronized boolean m14516c(String str) {
        return this.f13193f.contains(str);
    }

    /* renamed from: b */
    private synchronized Tile m14514b(String str) {
        if (!this.f13192e.containsKey(str)) {
            return null;
        }
        Tile tile = this.f13192e.get(str);
        this.f13192e.remove(str);
        return tile;
    }

    /* renamed from: c */
    public void m14519c() {
        this.f13191d.shutdownNow();
    }

    public boolean clearTileCache() {
        BaiduMap baiduMap = this.f13190c;
        if (baiduMap == null) {
            return false;
        }
        return baiduMap.m14293a();
    }

    public void removeTileOverlay() {
        BaiduMap baiduMap = this.f13190c;
        if (baiduMap == null) {
            return;
        }
        baiduMap.m14292a(this);
    }

    public TileOverlay(BaiduMap baiduMap, TileProvider tileProvider) {
        this.f13190c = baiduMap;
        this.f13194g = tileProvider;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public synchronized void m14513a(String str, Tile tile) {
        this.f13192e.put(str, tile);
    }

    /* renamed from: a */
    private synchronized void m14512a(String str) {
        this.f13193f.add(str);
    }

    /* renamed from: b */
    public synchronized void m14518b() {
        Logger.logE(f13188a, "clearTaskSet");
        this.f13193f.clear();
        this.f13192e.clear();
    }

    /* renamed from: a */
    public Tile m14517a(int i11, int i12, int i13) {
        String str = i11 + "_" + i12 + "_" + i13;
        Tile tileM14514b = m14514b(str);
        if (tileM14514b != null) {
            return tileM14514b;
        }
        BaiduMap baiduMap = this.f13190c;
        if (baiduMap != null && f13189b == 0) {
            WinRound winRound = baiduMap.getMapStatus().f12767c.f14125j;
            f13189b = (((winRound.right - winRound.left) / 256) + 2) * (((winRound.bottom - winRound.f152658top) / 256) + 2);
        }
        if (this.f13192e.size() > f13189b) {
            m14518b();
        }
        if (m14516c(str) || this.f13191d.isShutdown()) {
            return null;
        }
        try {
            m14512a(str);
            this.f13191d.execute(new RunnableC4874a(i11, i12, i13, str));
            return null;
        } catch (RejectedExecutionException unused) {
            Log.e(f13188a, "ThreadPool excepiton");
            return null;
        } catch (Exception unused2) {
            Log.e(f13188a, "fileDir is not legal");
            return null;
        }
    }
}
