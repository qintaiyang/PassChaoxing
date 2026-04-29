package p416z8;

import android.support.v4.media.session.PlaybackStateCompat;
import androidx.annotation.DrawableRes;
import com.chaoxing.aivoiceui.C5421R;
import java.util.Objects;
import p342s4.C7181c;
import p342s4.C7182d;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: z8.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7921a {
    /* renamed from: a */
    public static String m26256a(long j9) {
        float f10 = j9;
        if (f10 < 1024.0f) {
            return j9 + "B";
        }
        if (j9 < PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) {
            return String.format("%.2f", Float.valueOf(f10 / 1024.0f)) + "K";
        }
        if (j9 < IjkMediaMeta.AV_CH_STEREO_RIGHT) {
            return String.format("%.2f", Float.valueOf(f10 / 1048576.0f)) + "M";
        }
        return String.format("%.2f", Float.valueOf(f10 / 1.0737418E9f)) + "G";
    }

    @DrawableRes
    /* renamed from: b */
    public static int m26257b(String str) {
        if (!C7182d.m24090k(str) && !C7182d.m24093n(str)) {
            if (C7182d.m24092m(str)) {
                return C5421R.drawable.cxai_ic_file_excel_75dp;
            }
            if (C7182d.m24091l(str)) {
                return C5421R.drawable.cxai_ic_file_ppt_75dp;
            }
            if (C7182d.m24088i(str)) {
                return C5421R.drawable.cxai_ic_file_image_75dp;
            }
            if (C7182d.m24094o(str)) {
                return C5421R.drawable.cxai_ic_file_video_75dp;
            }
            if (C7182d.m24084e(str)) {
                return C5421R.drawable.cxai_ic_file_audio_75dp;
            }
            if (C7182d.m24095p(str)) {
                return C5421R.drawable.cxai_ic_file_zip_75dp;
            }
            if (C7182d.m24086g(str)) {
                return C5421R.drawable.cxai_ic_file_pdz_75dp;
            }
            if (Objects.equals(str, C7181c.f22534a)) {
                return C5421R.drawable.cxai_ic_file_pdf_75dp;
            }
            if (Objects.equals(str, C7181c.f22528O)) {
                return C5421R.drawable.cxai_ic_file_epub_75dp;
            }
            if (Objects.equals(str, C7181c.f22535b)) {
                return C5421R.drawable.cxai_ic_file_txt_75dp;
            }
            if (Objects.equals(str, C7181c.f22532S)) {
                return C5421R.drawable.cxai_ic_file_que_75dp;
            }
            if (Objects.equals(str, C7181c.f22533T)) {
                return C5421R.drawable.cxai_ic_file_que_75dp;
            }
            return C5421R.drawable.cxai_ic_file_75dp;
        }
        return C5421R.drawable.cxai_ic_file_word_75dp;
    }
}
