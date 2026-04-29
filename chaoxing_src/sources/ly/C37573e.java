package ly;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ly.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C37573e {

    /* renamed from: a */
    public static String[] f138581a = {"jpg", "jpeg", "bmp", "png", "gif", "tiff", "webp", "ico"};

    /* renamed from: b */
    public static String[] f138582b = {"avi", "asf", "mov", "flv", "swf", "mpg", "mpeg", "mp4", "wmv"};

    /* renamed from: c */
    public static Set<String> f138583c = new HashSet(Arrays.asList(f138581a));

    /* renamed from: d */
    public static Set<String> f138584d = new HashSet(Arrays.asList(f138582b));

    /* renamed from: a */
    public static String m154498a(String str) {
        return f138583c.contains(str.toLowerCase()) ? "image" : f138584d.contains(str.toLowerCase()) ? "video" : "file";
    }
}
