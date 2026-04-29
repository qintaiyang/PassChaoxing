package com.rkcloud.data;

import a10.C0053b;
import com.hyphenate.util.ImageUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v0 com.rkcloud.data.VideoResolution, still in use, count: 1, list:
  (r0v0 com.rkcloud.data.VideoResolution) from 0x006e: INVOKE 
  (r8v3 java.util.HashMap)
  (r0v0 com.rkcloud.data.VideoResolution)
  (wrap:a10.b:0x006b: CONSTRUCTOR (160 int), (120 int) A[MD:(int, int):void (m), WRAPPED] (LINE:102) call: a10.b.<init>(int, int):void type: CONSTRUCTOR)
 INTERFACE call: java.util.Map.put(java.lang.Object, java.lang.Object):java.lang.Object A[MD:(K, V):V (c)] (LINE:105)
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:99)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:98)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:252)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:180)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class VideoResolution {
    R120P,
    R180P,
    R240P,
    R360P,
    R480P,
    R540P,
    R720P,
    R1080P;

    private static final Map<VideoResolution, C0053b> sizes;

    static {
        HashMap map = new HashMap();
        sizes = map;
        map.put(new VideoResolution(), new C0053b(160, 120));
        map.put(new VideoResolution(), new C0053b(320, 180));
        map.put(new VideoResolution(), new C0053b(320, 240));
        map.put(new VideoResolution(), new C0053b(640, 360));
        map.put(new VideoResolution(), new C0053b(640, 480));
        map.put(new VideoResolution(), new C0053b(ImageUtils.SCALE_IMAGE_HEIGHT, 540));
        map.put(new VideoResolution(), new C0053b(1280, 720));
        map.put(new VideoResolution(), new C0053b(1920, 1080));
    }

    public static C0053b[] getAllSize() {
        Map<VideoResolution, C0053b> map = sizes;
        C0053b[] c0053bArr = new C0053b[map.size()];
        map.values().toArray(c0053bArr);
        return c0053bArr;
    }

    public static VideoResolution getSimCastResolution(C0053b c0053b) {
        if (c0053b == null) {
            return R1080P;
        }
        int iM150f = c0053b.m150f() * c0053b.m149e();
        VideoResolution videoResolution = R120P;
        if (iM150f <= videoResolution.getPixel()) {
            return videoResolution;
        }
        VideoResolution videoResolution2 = R180P;
        if (iM150f <= videoResolution2.getPixel()) {
            return videoResolution2;
        }
        VideoResolution videoResolution3 = R240P;
        if (iM150f <= videoResolution3.getPixel()) {
            return videoResolution3;
        }
        VideoResolution videoResolution4 = R360P;
        if (iM150f <= videoResolution4.getPixel()) {
            return videoResolution4;
        }
        VideoResolution videoResolution5 = R480P;
        if (iM150f <= videoResolution5.getPixel()) {
            return videoResolution5;
        }
        VideoResolution videoResolution6 = R540P;
        if (iM150f <= videoResolution6.getPixel()) {
            return videoResolution6;
        }
        VideoResolution videoResolution7 = R720P;
        return iM150f <= videoResolution7.getPixel() ? videoResolution7 : R1080P;
    }

    public static VideoResolution valueOf(String str) {
        return (VideoResolution) Enum.valueOf(VideoResolution.class, str);
    }

    public static VideoResolution[] values() {
        return (VideoResolution[]) $VALUES.clone();
    }

    public C0053b getSize() {
        return sizes.get(this);
    }

    private VideoResolution() {
    }

    public int getPixel() {
        C0053b size = getSize();
        return size.m150f() * size.m149e();
    }
}
