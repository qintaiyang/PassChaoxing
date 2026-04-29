package sh;

import android.R;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: sh.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ViewOnClickListenerC40054a extends PopupWindow implements View.OnClickListener {

    /* renamed from: a */
    public TextView f145995a;

    /* renamed from: b */
    public TextView f145996b;

    /* renamed from: c */
    public TextView f145997c;

    /* renamed from: d */
    public a f145998d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: sh.a$a */
    public interface a {
        /* renamed from: a */
        void mo51415a();

        /* renamed from: b */
        void mo51416b();
    }

    /* renamed from: a */
    public final void m162795a(View view) {
        this.f145995a = (TextView) view.findViewById(C8207R.id.tv_word);
        this.f145996b = (TextView) view.findViewById(C8207R.id.tv_pdf);
        this.f145997c = (TextView) view.findViewById(C8207R.id.tv_cancel);
        this.f145995a.setOnClickListener(this);
        this.f145996b.setOnClickListener(this);
        this.f145997c.setOnClickListener(this);
    }

    /* renamed from: b */
    public void m162796b(a onItemClickListener) {
        this.f145998d = onItemClickListener;
    }

    public ViewOnClickListenerC40054a(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(C8207R.layout.layout_forward_export_popup, (ViewGroup) null);
        m162795a(viewInflate);
        setContentView(viewInflate);
        setWidth(-1);
        setHeight(-1);
        setFocusable(true);
        setOutsideTouchable(true);
        setBackgroundDrawable(new ColorDrawable(context.getResources().getColor(R.color.transparent)));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.equals(this.f145995a)) {
            dismiss();
            a aVar = this.f145998d;
            if (aVar != null) {
                aVar.mo51415a();
            }
        } else if (v11.equals(this.f145996b)) {
            dismiss();
            a aVar2 = this.f145998d;
            if (aVar2 != null) {
                aVar2.mo51416b();
            }
        } else if (v11.equals(this.f145997c)) {
            dismiss();
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
