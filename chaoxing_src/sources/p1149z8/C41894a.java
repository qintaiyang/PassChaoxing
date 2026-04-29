package p1149z8;

import androidx.annotation.DrawableRes;
import com.chaoxing.aivoiceui.C5947R;
import com.networkbench.agent.impl.NBSSpanMetricUnit;
import java.util.Objects;
import p941s4.C39982d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: z8.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C41894a {
    /* renamed from: a */
    public static String m169419a(long j11) {
        float f11 = j11;
        if (f11 < 1024.0f) {
            return j11 + NBSSpanMetricUnit.Byte;
        }
        if (j11 < 1048576) {
            return String.format("%.2f", Float.valueOf(f11 / 1024.0f)) + "K";
        }
        if (j11 < 1073741824) {
            return String.format("%.2f", Float.valueOf(f11 / 1048576.0f)) + "M";
        }
        return String.format("%.2f", Float.valueOf(f11 / 1.0737418E9f)) + "G";
    }

    @DrawableRes
    /* renamed from: b */
    public static int m169420b(String str) {
        if (!C39982d.m162602k(str) && !C39982d.m162605n(str)) {
            if (C39982d.m162604m(str)) {
                return C5947R.drawable.cxai_ic_file_excel_75dp;
            }
            if (C39982d.m162603l(str)) {
                return C5947R.drawable.cxai_ic_file_ppt_75dp;
            }
            if (C39982d.m162600i(str)) {
                return C5947R.drawable.cxai_ic_file_image_75dp;
            }
            if (C39982d.m162606o(str)) {
                return C5947R.drawable.cxai_ic_file_video_75dp;
            }
            if (C39982d.m162596e(str)) {
                return C5947R.drawable.cxai_ic_file_audio_75dp;
            }
            if (C39982d.m162607p(str)) {
                return C5947R.drawable.cxai_ic_file_zip_75dp;
            }
            if (C39982d.m162598g(str)) {
                return C5947R.drawable.cxai_ic_file_pdz_75dp;
            }
            if (Objects.equals(str, "pdf")) {
                return C5947R.drawable.cxai_ic_file_pdf_75dp;
            }
            if (Objects.equals(str, "epub")) {
                return C5947R.drawable.cxai_ic_file_epub_75dp;
            }
            if (Objects.equals(str, "txt")) {
                return C5947R.drawable.cxai_ic_file_txt_75dp;
            }
            if (Objects.equals(str, "que")) {
                return C5947R.drawable.cxai_ic_file_que_75dp;
            }
            if (Objects.equals(str, "ti")) {
                return C5947R.drawable.cxai_ic_file_que_75dp;
            }
            return C5947R.drawable.cxai_ic_file_75dp;
        }
        return C5947R.drawable.cxai_ic_file_word_75dp;
    }
}
