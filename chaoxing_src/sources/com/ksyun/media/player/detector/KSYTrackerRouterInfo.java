package com.ksyun.media.player.detector;

import android.os.Bundle;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class KSYTrackerRouterInfo {

    /* renamed from: a */
    private final String f106641a = "router_ip";

    /* renamed from: b */
    private final String f106642b = "router_max_delay";

    /* renamed from: c */
    private final String f106643c = "router_min_delay";

    /* renamed from: d */
    private final String f106644d = "router_avg_delay";

    /* renamed from: e */
    private final String f106645e = "router_avg_dev";

    /* renamed from: f */
    private final String f106646f = "router_pkt_loss";

    /* renamed from: g */
    private final String f106647g = "router_bandwidth";

    /* renamed from: h */
    private final String f106648h = "router_pkt_number";

    /* renamed from: i */
    private ArrayList<String> f106649i;

    /* renamed from: j */
    private float f106650j;

    /* renamed from: k */
    private float f106651k;

    /* renamed from: l */
    private float f106652l;

    /* renamed from: m */
    private float f106653m;

    /* renamed from: n */
    private float f106654n;

    /* renamed from: o */
    private int f106655o;

    /* renamed from: p */
    private int f106656p;

    public float getAverageDelay() {
        return this.f106652l;
    }

    public float getDelayAverageDeviation() {
        return this.f106653m;
    }

    public float getMaxDelay() {
        return this.f106650j;
    }

    public float getMinDelay() {
        return this.f106651k;
    }

    public float getPacketLossRate() {
        return this.f106654n;
    }

    public ArrayList<String> getRouterIP() {
        return this.f106649i;
    }

    public int parse(Bundle bundle) {
        if (bundle == null) {
            return -1;
        }
        this.f106649i = bundle.getStringArrayList("router_ip");
        this.f106650j = bundle.getFloat("router_max_delay");
        this.f106651k = bundle.getFloat("router_min_delay");
        this.f106652l = bundle.getFloat("router_avg_delay");
        this.f106653m = bundle.getFloat("router_avg_dev");
        this.f106654n = bundle.getFloat("router_pkt_loss");
        this.f106655o = bundle.getInt("router_bandwidth");
        this.f106656p = bundle.getInt("router_pkt_number");
        return 0;
    }
}
