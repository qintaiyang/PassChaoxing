package p1027vt;

import android.app.Dialog;
import android.content.Context;
import android.view.WindowManager;
import android.widget.ProgressBar;
import com.chaoxing.videoplayer.C24946R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: vt.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class DialogC40804a extends Dialog {

    /* renamed from: a */
    public ProgressBar f148572a;

    public DialogC40804a(Context context) {
        super(context, C24946R.style.video_style_dialog_progress);
        setContentView(C24946R.layout.video_brightness);
        m165734a();
    }

    /* renamed from: a */
    public final void m165734a() {
        this.f148572a = (ProgressBar) findViewById(C24946R.id.video_brightness_progressbar);
    }

    /* renamed from: b */
    public void m165735b(float percent) {
        ProgressBar progressBar = this.f148572a;
        if (progressBar != null) {
            progressBar.setProgress((int) (percent * 100.0f));
        }
    }

    /* renamed from: c */
    public void m165736c(int width, int height, int[] location) {
        if (getWindow() != null) {
            WindowManager.LayoutParams attributes = getWindow().getAttributes();
            attributes.gravity = 17;
            attributes.width = width;
            attributes.height = height;
            attributes.x = location[0];
            attributes.y = location[1];
            getWindow().addFlags(8);
            getWindow().addFlags(32);
            getWindow().addFlags(16);
            getWindow().setLayout(-2, -2);
            getWindow().setAttributes(attributes);
        }
    }
}
