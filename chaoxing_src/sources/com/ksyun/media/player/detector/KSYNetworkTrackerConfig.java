package com.ksyun.media.player.detector;

import android.os.Bundle;
import com.ksyun.media.player.KSYNetworkDetector;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class KSYNetworkTrackerConfig {

    /* renamed from: a */
    private final String f106631a = "tracker_type";

    /* renamed from: b */
    private final String f106632b = "tracker_pkt_type";

    /* renamed from: c */
    private final String f106633c = "tracker_timeout";

    /* renamed from: d */
    private final String f106634d = "tracker_max_ttl";

    /* renamed from: e */
    private final String f106635e = "tracker_detect_count";

    /* renamed from: h */
    private int f106638h = 0;

    /* renamed from: i */
    private int f106639i = 0;

    /* renamed from: j */
    private int f106640j = 0;

    /* renamed from: f */
    private int f106636f = 1;

    /* renamed from: g */
    private KSYNetworkDetector.KSYDetectorPacketType f106637g = KSYNetworkDetector.KSYDetectorPacketType.KSY_DETECTOR_PACKET_TYPE_ICMP;

    public int getDetectCount() {
        return this.f106640j;
    }

    public int getMaxTimeToLiveCount() {
        return this.f106639i;
    }

    public int getTimeout() {
        return this.f106638h;
    }

    public int getTrackerType() {
        return this.f106636f;
    }

    public void parse(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        int i11 = bundle.getInt("tracker_pkt_type", 0);
        if (i11 < KSYNetworkDetector.KSYDetectorPacketType.values().length) {
            this.f106637g = KSYNetworkDetector.KSYDetectorPacketType.values()[i11];
        }
        this.f106638h = bundle.getInt("tracker_timeout");
        this.f106639i = bundle.getInt("tracker_max_ttl");
        this.f106640j = bundle.getInt("tracker_detect_count");
    }

    public void setDetectCount(int i11) {
        this.f106640j = i11;
    }

    public void setMaxTimeToLiveCount(int i11) {
        this.f106639i = i11;
    }

    public void setTimeout(int i11) {
        this.f106638h = i11;
    }

    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt("tracker_type", this.f106636f);
        bundle.putInt("tracker_pkt_type", this.f106637g.ordinal());
        bundle.putInt("tracker_timeout", this.f106638h);
        bundle.putInt("tracker_max_ttl", this.f106639i);
        bundle.putInt("tracker_detect_count", this.f106640j);
        return bundle;
    }
}
