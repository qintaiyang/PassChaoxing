package androidx.camera.video;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.chaoxing.videoplayer.model.ClarityItem;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import p950sw.InterfaceC40103c;
import yt.C41767e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@RequiresApi(21)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class Quality {
    public static final Quality FHD;

    /* renamed from: HD */
    public static final Quality f1258HD;
    public static final Quality HIGHEST;
    public static final Quality LOWEST;
    static final Quality NONE;
    private static final Set<Quality> QUALITIES;
    private static final List<Quality> QUALITIES_ORDER_BY_SIZE;

    /* renamed from: SD */
    public static final Quality f1259SD;
    public static final Quality UHD;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC40103c
    public static abstract class ConstantQuality extends Quality {
        public ConstantQuality() {
            super();
        }

        @NonNull
        public abstract String getName();

        public abstract int getValue();

        @NonNull
        /* renamed from: of */
        public static ConstantQuality m1414of(int i11, @NonNull String str) {
            return new AutoValue_Quality_ConstantQuality(i11, str);
        }
    }

    static {
        ConstantQuality constantQualityM1414of = ConstantQuality.m1414of(4, ClarityItem.f95265SD);
        f1259SD = constantQualityM1414of;
        ConstantQuality constantQualityM1414of2 = ConstantQuality.m1414of(5, ClarityItem.f95263HD);
        f1258HD = constantQualityM1414of2;
        ConstantQuality constantQualityM1414of3 = ConstantQuality.m1414of(6, "FHD");
        FHD = constantQualityM1414of3;
        ConstantQuality constantQualityM1414of4 = ConstantQuality.m1414of(8, "UHD");
        UHD = constantQualityM1414of4;
        ConstantQuality constantQualityM1414of5 = ConstantQuality.m1414of(0, "LOWEST");
        LOWEST = constantQualityM1414of5;
        ConstantQuality constantQualityM1414of6 = ConstantQuality.m1414of(1, "HIGHEST");
        HIGHEST = constantQualityM1414of6;
        NONE = ConstantQuality.m1414of(-1, C41767e.f151484g);
        QUALITIES = new HashSet(Arrays.asList(constantQualityM1414of5, constantQualityM1414of6, constantQualityM1414of, constantQualityM1414of2, constantQualityM1414of3, constantQualityM1414of4));
        QUALITIES_ORDER_BY_SIZE = Arrays.asList(constantQualityM1414of4, constantQualityM1414of3, constantQualityM1414of2, constantQualityM1414of);
    }

    private Quality() {
    }

    public static boolean containsQuality(@NonNull Quality quality) {
        return QUALITIES.contains(quality);
    }

    @NonNull
    public static List<Quality> getSortedQualities() {
        return new ArrayList(QUALITIES_ORDER_BY_SIZE);
    }
}
