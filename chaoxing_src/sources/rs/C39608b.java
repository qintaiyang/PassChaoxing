package rs;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rs.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final /* synthetic */ class C39608b {
    /* renamed from: e */
    public static String m160796e(String str, String str2, int i11, int i12, int i13) {
        if (i13 != -1) {
            return String.format(C39607a.m160788p(null) + "apis/toScreen/courseChapterToScreen?courseId=%s&chapterId=%s&num=%d&opt=%d&openInCurrent=%d", str, str2, Integer.valueOf(i11), Integer.valueOf(i12), 1);
        }
        return String.format(C39607a.m160788p(null) + "apis/toScreen/courseChapterToScreen?courseId=%s&chapterId=%s&num=%d&opt=%d", str, str2, Integer.valueOf(i11), Integer.valueOf(i12));
    }

    /* renamed from: a */
    public static String m160792a() {
        return C39607a.m160788p(null) + "apis/toScreen/resourceToScreen";
    }

    /* renamed from: b */
    public static String m160793b() {
        return String.format(C39607a.m160788p(null) + "apis/resControl/scroll", new Object[0]);
    }

    /* renamed from: c */
    public static String m160794c() {
        return C39607a.m160788p(null) + "mediaPreview/toVideoControlPage";
    }

    /* renamed from: d */
    public static String m160795d(int i11) {
        return String.format(C39607a.m160788p(null) + "apis/toScreen/courseChapterToScreen?opt=%d", Integer.valueOf(i11));
    }
}
