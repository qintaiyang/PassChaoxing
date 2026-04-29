package p065ce;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.library.C8096R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ce.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C3185a {

    /* renamed from: b */
    public int f3881b;

    /* renamed from: c */
    public Drawable f3882c;

    /* renamed from: d */
    public c f3883d;

    /* renamed from: f */
    public PopupWindow f3885f;

    /* renamed from: g */
    public PopupWindow.OnDismissListener f3886g;

    /* renamed from: a */
    public List<String> f3880a = new ArrayList();

    /* renamed from: e */
    public boolean f3884e = true;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: ce.a$a */
    public class a implements AdapterView.OnItemClickListener {
        public a() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            try {
                if (C3185a.this.f3883d != null) {
                    C3185a.this.f3883d.mo5480a((String) parent.getItemAtPosition(position));
                }
            } catch (Throwable th2) {
                try {
                    th2.printStackTrace();
                    if (C3185a.this.f3884e) {
                    }
                } finally {
                    if (C3185a.this.f3884e) {
                        C3185a.this.m5469c();
                    }
                    NBSActionInstrumentation.onItemClickExit();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ce.a$b */
    public final class b extends ArrayAdapter<String> {

        /* renamed from: a */
        public LayoutInflater f3888a;

        public b(Context context, List<String> menus) {
            super(context, C8096R.layout.cl_toolbar_menu_item, menus);
            this.f3888a = LayoutInflater.from(context);
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public View getView(int position, View convertView, ViewGroup parent) {
            View viewInflate = this.f3888a.inflate(C8096R.layout.cl_toolbar_menu_item, (ViewGroup) null);
            ((TextView) viewInflate.findViewById(C8096R.id.tv_menu)).setText((String) getItem(position));
            return viewInflate;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ce.a$c */
    public interface c {
        /* renamed from: a */
        void mo5480a(String item);
    }

    /* renamed from: k */
    public C3185a m5477k(final View anchor) {
        return m5478l(anchor, 0, 0);
    }

    /* renamed from: c */
    public void m5469c() {
        PopupWindow popupWindow = this.f3885f;
        if (popupWindow != null) {
            popupWindow.dismiss();
        }
    }

    /* renamed from: d */
    public C3185a m5470d(boolean autoDismiss) {
        this.f3884e = autoDismiss;
        return this;
    }

    /* renamed from: e */
    public C3185a m5471e(Drawable background) {
        this.f3882c = background;
        return this;
    }

    /* renamed from: f */
    public C3185a m5472f(Context context, int menuResId) {
        this.f3880a.clear();
        new ArrayList();
        this.f3880a.addAll(Arrays.asList(context.getResources().getStringArray(menuResId)));
        return this;
    }

    /* renamed from: g */
    public C3185a m5473g(List<String> menus) {
        this.f3880a.clear();
        if (menus != null) {
            this.f3880a.addAll(menus);
        }
        return this;
    }

    /* renamed from: h */
    public C3185a m5474h(PopupWindow.OnDismissListener onDismissListener) {
        this.f3886g = onDismissListener;
        return this;
    }

    /* renamed from: i */
    public C3185a m5475i(c onMenuItemClickListener) {
        this.f3883d = onMenuItemClickListener;
        return this;
    }

    /* renamed from: j */
    public C3185a m5476j(int width) {
        this.f3881b = width;
        return this;
    }

    /* renamed from: m */
    public C3185a m5479m(final View anchor, final int xoff, final int yoff, final int gravity) {
        if (anchor != null && !C33960f.m137131g(this.f3880a)) {
            Context context = anchor.getContext();
            int i11 = this.f3881b;
            if (i11 == -2 || i11 == 0) {
                TextView textView = (TextView) LayoutInflater.from(context).inflate(C8096R.layout.cl_toolbar_menu_item, (ViewGroup) null).findViewById(C8096R.id.tv_menu);
                Iterator<String> it = this.f3880a.iterator();
                int i12 = 0;
                while (it.hasNext()) {
                    textView.setText(it.next());
                    textView.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
                    int measuredWidth = textView.getMeasuredWidth();
                    if (measuredWidth > i12) {
                        i12 = measuredWidth;
                    }
                }
                this.f3881b = (int) (i12 + C6514d.m23592a(context, 8.0f));
            }
            View viewInflate = LayoutInflater.from(context).inflate(C8096R.layout.cl_toolbar_menu, (ViewGroup) null);
            PopupWindow popupWindow = new PopupWindow(viewInflate, this.f3881b, -2, true);
            this.f3885f = popupWindow;
            Drawable drawable = this.f3882c;
            if (drawable == null) {
                popupWindow.setBackgroundDrawable(new ColorDrawable(-1));
            } else {
                popupWindow.setBackgroundDrawable(drawable);
            }
            this.f3885f.setOutsideTouchable(true);
            this.f3885f.setOnDismissListener(this.f3886g);
            ListView listView = (ListView) viewInflate.findViewById(C8096R.id.lv_menu);
            listView.setAdapter((ListAdapter) new b(anchor.getContext(), this.f3880a));
            listView.setOnItemClickListener(new a());
            this.f3885f.showAsDropDown(anchor, xoff, yoff, gravity);
        }
        return this;
    }

    /* renamed from: l */
    public C3185a m5478l(final View anchor, final int xoff, final int yoff) {
        return m5479m(anchor, xoff, yoff, 8388659);
    }
}
