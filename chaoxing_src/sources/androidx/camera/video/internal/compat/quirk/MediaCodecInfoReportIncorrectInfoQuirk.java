package androidx.camera.video.internal.compat.quirk;

import android.media.MediaFormat;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.Quirk;
import com.daasuu.mp4compose.composer.C25389k;
import com.networkbench.agent.impl.kshark.AndroidReferenceMatchers;
import org.android.agoo.xiaomi.MiPushRegistar;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@RequiresApi(21)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class MediaCodecInfoReportIncorrectInfoQuirk implements Quirk {
    private static boolean isHuaweiMate9() {
        return "Huawei".equalsIgnoreCase(Build.BRAND) && "mha-l29".equalsIgnoreCase(Build.MODEL);
    }

    private static boolean isLGK430() {
        return "lge".equalsIgnoreCase(Build.BRAND) && "lg-k430".equalsIgnoreCase(Build.MODEL);
    }

    private static boolean isMotoC() {
        return AndroidReferenceMatchers.MOTOROLA.equalsIgnoreCase(Build.BRAND) && "moto c".equalsIgnoreCase(Build.MODEL);
    }

    private static boolean isNokia1() {
        return "Nokia".equalsIgnoreCase(Build.BRAND) && "Nokia 1".equalsIgnoreCase(Build.MODEL);
    }

    private static boolean isPositivoTwist2Pro() {
        return "positivo".equalsIgnoreCase(Build.BRAND) && "twist 2 pro".equalsIgnoreCase(Build.MODEL);
    }

    private static boolean isRedmiNote4() {
        return MiPushRegistar.XIAOMI.equalsIgnoreCase(Build.BRAND) && "redmi note 4".equalsIgnoreCase(Build.MODEL);
    }

    private boolean isVideoFormat(@NonNull MediaFormat mediaFormat) {
        return mediaFormat.getString("mime").contains(C25389k.f96686n);
    }

    private static boolean isX230() {
        return AndroidReferenceMatchers.f111286LG.equalsIgnoreCase(Build.BRAND) && "LG-X230".equalsIgnoreCase(Build.MODEL);
    }

    private static boolean isX650() {
        return "infinix".equalsIgnoreCase(Build.BRAND) && "infinix x650".equalsIgnoreCase(Build.MODEL);
    }

    public static boolean load() {
        if (!isNokia1() && !isMotoC() && !isX650() && !isX230() && !isHuaweiMate9() && !isPositivoTwist2Pro() && !isRedmiNote4() && !isLGK430()) {
            return false;
        }
        return true;
    }

    public boolean isUnSupportMediaCodecInfo(@NonNull MediaFormat mediaFormat) {
        if (!isNokia1() && !isMotoC() && !isX650() && !isX230() && !isPositivoTwist2Pro()) {
            if (isHuaweiMate9() && isVideoFormat(mediaFormat)) {
                int integer = mediaFormat.getInteger("width");
                int integer2 = mediaFormat.getInteger("height");
                if (integer == 3840 && integer2 == 2160) {
                    return true;
                }
                return false;
            }
            if ((isRedmiNote4() || isLGK430()) && "video/avc".equals(mediaFormat.getString("mime"))) {
                int integer3 = mediaFormat.getInteger("width");
                int integer4 = mediaFormat.getInteger("height");
                if (integer3 == 1920 && integer4 == 1080) {
                    return true;
                }
            }
            return false;
        }
        return "video/mp4v-es".equals(mediaFormat.getString("mime"));
    }
}
