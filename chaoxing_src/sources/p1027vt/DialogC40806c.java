package p1027vt;

import android.app.Dialog;
import android.content.Context;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.ProgressBar;
import com.chaoxing.videoplayer.C24946R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: vt.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class DialogC40806c extends Dialog {

    /* renamed from: a */
    public ProgressBar f148576a;

    /* renamed from: b */
    public ImageView f148577b;

    public DialogC40806c(Context context) {
        super(context, C24946R.style.video_style_dialog_progress);
        setContentView(C24946R.layout.video_volume_dialog);
        m165743a();
    }

    /* renamed from: a */
    public final void m165743a() {
        this.f148576a = (ProgressBar) findViewById(C24946R.id.volume_progressbar);
        this.f148577b = (ImageView) findViewById(C24946R.id.volume_icon);
    }

    /* renamed from: b */
    public void m165744b(int volumePercent) {
        ProgressBar progressBar = this.f148576a;
        if (progressBar != null) {
            progressBar.setProgress(volumePercent);
        }
        if (volumePercent <= 0) {
            this.f148577b.setImageResource(C24946R.drawable.video_volume_icon_mute);
        } else {
            this.f148577b.setImageResource(C24946R.drawable.video_volume_icon);
        }
    }

    /* renamed from: c */
    public void m165745c(int width, int height, int[] location) {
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
