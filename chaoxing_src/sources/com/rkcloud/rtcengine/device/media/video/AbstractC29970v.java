package com.rkcloud.rtcengine.device.media.video;

import a10.C0053b;
import com.hyphenate.util.ImageUtils;
import com.meizu.cloud.pushsdk.notification.model.NotifyType;
import java.util.ArrayList;
import java.util.List;
import l00.C37291c;
import org.webrtc.RtpParameters;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.rkcloud.rtcengine.device.media.video.v */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AbstractC29970v {

    /* renamed from: a */
    public static final List f113847a;

    /* renamed from: b */
    public static C29949e m121448b(C0053b c0053b) {
        if (c0053b == null) {
            return null;
        }
        for (C29949e c29949e : f113847a) {
            if (c29949e.m121339b() == c0053b.m149e()) {
                return c29949e;
            }
        }
        int iM150f = c0053b.m150f() * c0053b.m149e();
        for (int size = f113847a.size() - 1; size >= 0; size--) {
            C29949e c29949e2 = (C29949e) f113847a.get(size);
            if (iM150f <= c29949e2.m121341d()) {
                return c29949e2;
            }
        }
        C37291c.m153265g("SimulcastConfig", "encodings:  size is illegal " + c0053b);
        return null;
    }

    static {
        ArrayList arrayList = new ArrayList();
        f113847a = arrayList;
        arrayList.add(new C29949e(1920, 1080, 15, 5000000));
        arrayList.add(new C29949e(1280, 720, 15, 2500000));
        arrayList.add(new C29949e(ImageUtils.SCALE_IMAGE_HEIGHT, 540, 15, 1500000));
        arrayList.add(new C29949e(640, 480, 15, 900000));
        arrayList.add(new C29949e(640, 360, 15, 700000));
        arrayList.add(new C29949e(480, 270, 15, 450000));
        arrayList.add(new C29949e(320, 240, 15, 250000));
        arrayList.add(new C29949e(320, 180, 15, 200000));
        arrayList.add(new C29949e(160, 120, 15, 65000));
    }

    /* renamed from: a */
    public static List m121447a(C0053b c0053b) {
        C29949e c29949eM121448b = m121448b(c0053b);
        C37291c.m153262d("SimulcastConfig", "encodings:  input highCameraSize = " + c0053b + " , highTableSize = " + c29949eM121448b);
        if (c29949eM121448b == null) {
            return null;
        }
        RtpParameters.Encoding encoding = new RtpParameters.Encoding("h", true, Double.valueOf(1.0d));
        encoding.maxBitrateBps = Integer.valueOf(c29949eM121448b.m121340c());
        encoding.maxFramerate = Integer.valueOf(c29949eM121448b.m121338a());
        double dM150f = (c0053b.m150f() * 1.0d) / 320.0d;
        C0053b c0053b2 = new C0053b(320, (int) (c0053b.m149e() / dM150f));
        C29949e c29949eM121448b2 = m121448b(c0053b2);
        C37291c.m153262d("SimulcastConfig", "encodings:  input highCameraSize = " + c0053b2 + " , lowTableSize = " + c29949eM121448b2);
        if (c29949eM121448b2 == null) {
            return null;
        }
        RtpParameters.Encoding encoding2 = new RtpParameters.Encoding(NotifyType.LIGHTS, true, Double.valueOf(dM150f));
        encoding2.maxBitrateBps = Integer.valueOf(c29949eM121448b2.m121340c() / 2);
        encoding2.maxFramerate = Integer.valueOf(c29949eM121448b2.m121338a());
        ArrayList arrayList = new ArrayList();
        arrayList.add(encoding2);
        arrayList.add(encoding);
        return arrayList;
    }
}
