package p809oc;

import android.R;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.chaoxing.imageeditlibrary.C7489R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: oc.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ViewOnClickListenerC38131e extends PopupWindow implements View.OnClickListener {

    /* renamed from: a */
    public TextView f140811a;

    /* renamed from: b */
    public a f140812b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: oc.e$a */
    public interface a {
        /* renamed from: a */
        void m156996a(String str);
    }

    /* renamed from: a */
    public a m156993a() {
        return this.f140812b;
    }

    /* renamed from: b */
    public void m156994b(a aVar) {
        this.f140812b = aVar;
    }

    public ViewOnClickListenerC38131e(Context context, ArrayList<String> arrayList) {
        super(context);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        View viewInflate = layoutInflaterFrom.inflate(C7489R.layout.image_edit_window_image_menu, (ViewGroup) null);
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(C7489R.id.llContaner);
        TextView textViewM156995c = m156995c(viewInflate, C7489R.id.btnCancel);
        this.f140811a = textViewM156995c;
        textViewM156995c.setOnClickListener(this);
        Iterator<String> it = arrayList.iterator();
        while (it.hasNext()) {
            String next = it.next();
            View viewInflate2 = layoutInflaterFrom.inflate(C7489R.layout.image_edit_view_menu_btn, (ViewGroup) null);
            TextView textView = (TextView) viewInflate2.findViewById(C7489R.id.button);
            textView.setText(next);
            textView.setOnClickListener(this);
            linearLayout.addView(viewInflate2);
        }
        setContentView(viewInflate);
        setWidth(-1);
        setHeight(-2);
        setFocusable(true);
        setBackgroundDrawable(new ColorDrawable(context.getResources().getColor(R.color.transparent)));
        setOutsideTouchable(true);
        setAnimationStyle(C7489R.style.image_edit_popupwindow_anmation);
    }

    /* renamed from: c */
    public final TextView m156995c(View view, int i11) {
        return (TextView) view.findViewById(i11);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view.equals(this.f140811a)) {
            dismiss();
        } else if (view.getId() == C7489R.id.button) {
            if (this.f140812b != null && (view instanceof TextView)) {
                this.f140812b.m156996a(((TextView) view).getText().toString());
            }
            dismiss();
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
