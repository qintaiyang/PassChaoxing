package p1027vt;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.activity.C0264s;
import com.chaoxing.videoplayer.C24946R;
import yt.C41763a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: vt.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class DialogC40805b extends Dialog {

    /* renamed from: a */
    public TextView f148573a;

    /* renamed from: b */
    public TextView f148574b;

    /* renamed from: c */
    public ImageView f148575c;

    /* renamed from: c */
    public static boolean m165738c(Context context) {
        return context != null && C0264s.m968a(C41763a.m168879e(context)) && C41763a.m168879e(context).getWindow().getDecorView().findViewById(R.id.content).getY() > 0.0f;
    }

    /* renamed from: e */
    public void m165741e(float deltaX) {
        if (deltaX > 0.0f) {
            ImageView imageView = this.f148575c;
            if (imageView != null) {
                imageView.setBackgroundResource(C24946R.drawable.video_forward_icon);
                return;
            }
            return;
        }
        ImageView imageView2 = this.f148575c;
        if (imageView2 != null) {
            imageView2.setBackgroundResource(C24946R.drawable.video_backward_icon);
        }
    }

    public DialogC40805b(Context context) {
        super(context, C24946R.style.video_style_dialog_progress);
        setContentView(C24946R.layout.video_progress_dialog);
        m165739b();
    }

    /* renamed from: b */
    public final void m165739b() {
        this.f148573a = (TextView) findViewById(C24946R.id.tv_current);
        this.f148574b = (TextView) findViewById(C24946R.id.tv_duration);
        this.f148575c = (ImageView) findViewById(C24946R.id.duration_image_tip);
    }

    /* renamed from: d */
    public void m165740d(String time, String totalTime) {
        TextView textView = this.f148573a;
        if (textView != null) {
            textView.setText(time);
        }
        TextView textView2 = this.f148574b;
        if (textView2 != null) {
            textView2.setText(" / " + totalTime);
        }
    }

    /* renamed from: a */
    public static int m165737a(Context context) {
        Resources resources = context.getResources();
        return resources.getDimensionPixelSize(resources.getIdentifier("status_bar_height", "dimen", "android"));
    }

    /* renamed from: f */
    public void m165742f(int width, int height, int[] location) {
        if (getWindow() != null) {
            WindowManager.LayoutParams attributes = getWindow().getAttributes();
            attributes.gravity = 48;
            attributes.width = width;
            attributes.height = height;
            attributes.x = location[0];
            attributes.y = location[1] - m165737a(getContext());
            getWindow().setLayout(width, height);
            getWindow().setAttributes(attributes);
        }
    }
}
