package v20;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.toofifi.mobile.C30454R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: v20.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class DialogC40620d extends Dialog {

    /* renamed from: a */
    public View f148159a;

    /* renamed from: b */
    public TextView f148160b;

    /* renamed from: c */
    public ProgressBar f148161c;

    /* renamed from: d */
    public int f148162d;

    public DialogC40620d(Context context) {
        this(context, C30454R.style.dialogTheme);
        this.f148162d = 0;
    }

    public DialogC40620d(Context context, int i11) {
        super(context, i11);
        this.f148159a = View.inflate(context, C30454R.layout.loading_dialog, null);
        setCanceledOnTouchOutside(false);
    }

    /* renamed from: a */
    public void m165274a(int i11) {
        if (this.f148160b == null) {
            this.f148160b = (TextView) this.f148159a.findViewById(C30454R.id.loading_content);
        }
        this.f148160b.setText(i11);
    }

    /* renamed from: b */
    public void m165275b(String str) {
        if (this.f148160b == null) {
            this.f148160b = (TextView) this.f148159a.findViewById(C30454R.id.loading_content);
        }
        this.f148160b.setText(str);
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(this.f148159a, new LinearLayout.LayoutParams(-2, -2));
        View view = this.f148159a;
        this.f148160b = (TextView) view.findViewById(C30454R.id.loading_content);
        this.f148161c = (ProgressBar) view.findViewById(C30454R.id.loading_progress);
    }

    @Override // android.app.Dialog
    public void show() throws Resources.NotFoundException {
        super.show();
        TextView textView = this.f148160b;
        if (textView != null && this.f148161c != null && textView.getText() != null) {
            WindowManager.LayoutParams attributes = getWindow().getAttributes();
            int iMeasureText = (int) this.f148160b.getPaint().measureText(this.f148160b.getText().toString());
            if (iMeasureText < this.f148161c.getMeasuredWidth()) {
                iMeasureText = this.f148161c.getMeasuredWidth();
            }
            int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(C30454R.dimen.loading_min_width);
            if (iMeasureText < dimensionPixelSize) {
                iMeasureText = dimensionPixelSize;
            }
            attributes.width = iMeasureText;
            getWindow().setAttributes(attributes);
        }
    }
}
