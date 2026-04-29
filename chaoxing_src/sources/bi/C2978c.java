package bi;

import android.content.Context;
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
import com.chaoxing.core.util.C6778g;
import com.chaoxing.library.C8096R;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.TopicReplyOrder;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: bi.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C2978c {

    /* renamed from: a */
    public Context f3146a;

    /* renamed from: b */
    public PopupWindow f3147b;

    /* renamed from: c */
    public ListView f3148c;

    /* renamed from: d */
    public List<String> f3149d = new ArrayList();

    /* renamed from: e */
    public b f3150e;

    /* renamed from: f */
    public c f3151f;

    /* renamed from: g */
    public TopicReplyOrder f3152g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: bi.c$a */
    public class a implements AdapterView.OnItemClickListener {
        public a() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            if (C2978c.this.f3151f != null) {
                C2978c.this.f3151f.onClickItem((String) parent.getItemAtPosition(position));
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: bi.c$b */
    public final class b extends ArrayAdapter<String> {

        /* renamed from: a */
        public LayoutInflater f3154a;

        public b(Context context, List<String> items) {
            super(context, C25727R.layout.item_pw_menu, items);
            this.f3154a = LayoutInflater.from(context);
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public View getView(int position, View convertView, ViewGroup parent) {
            View viewInflate = this.f3154a.inflate(C8207R.layout.item_pw_new2_menu, (ViewGroup) null);
            TextView textView = (TextView) viewInflate.findViewById(C8207R.id.tvMenu);
            textView.setText((String) getItem(position));
            return viewInflate;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: bi.c$c */
    public interface c {
        void onClickItem(String item);
    }

    /* renamed from: b */
    public void m4397b(Context context, List<String> items) {
        m4398c(context, items, (int) C6514d.m23592a(context, 100.0f));
        this.f3146a = context;
    }

    /* renamed from: c */
    public void m4398c(Context context, List<String> items, int width) {
        if (items != null) {
            this.f3149d.clear();
            this.f3149d.addAll(items);
        }
        View viewInflate = LayoutInflater.from(context).inflate(C25727R.layout.pw_menu, (ViewGroup) null);
        PopupWindow popupWindow = new PopupWindow(viewInflate, width, -2, true);
        this.f3147b = popupWindow;
        popupWindow.setBackgroundDrawable(context.getResources().getDrawable(C8096R.mipmap.cl_toolbar_menu_background_r20dp));
        this.f3147b.setOutsideTouchable(true);
        this.f3148c = (ListView) viewInflate.findViewById(C8207R.id.lvMenu);
        b bVar = new b(context, this.f3149d);
        this.f3150e = bVar;
        this.f3148c.setAdapter((ListAdapter) bVar);
        this.f3148c.setOnItemClickListener(new a());
    }

    /* renamed from: d */
    public void m4399d(Context context, List<String> items, TopicReplyOrder topicOrder) {
        m4398c(context, items, (int) C6514d.m23592a(context, 100.0f));
        this.f3146a = context;
        this.f3152g = topicOrder;
    }

    /* renamed from: e */
    public void m4400e(Context context, String... items) {
        ArrayList arrayList = new ArrayList();
        Collections.addAll(arrayList, items);
        m4397b(context, arrayList);
        this.f3146a = context;
    }

    /* renamed from: f */
    public void m4401f() {
        PopupWindow popupWindow = this.f3147b;
        if (popupWindow == null || !popupWindow.isShowing()) {
            return;
        }
        this.f3147b.dismiss();
    }

    /* renamed from: g */
    public final TopicReplyOrder m4402g() {
        return this.f3152g;
    }

    /* renamed from: h */
    public void m4403h(List<String> items) {
        if (items != null) {
            this.f3149d.clear();
            this.f3149d.addAll(items);
            b bVar = this.f3150e;
            if (bVar != null) {
                bVar.notifyDataSetChanged();
            }
        }
    }

    /* renamed from: i */
    public void m4404i(Context context, int resId) {
        PopupWindow popupWindow = this.f3147b;
        if (popupWindow != null) {
            popupWindow.setBackgroundDrawable(context.getResources().getDrawable(resId));
        }
    }

    /* renamed from: j */
    public void m4405j(c onMenuClickedListener) {
        this.f3151f = onMenuClickedListener;
    }

    /* renamed from: k */
    public void m4406k(TopicReplyOrder mTopicReplyOrder) {
        this.f3152g = mTopicReplyOrder;
    }

    /* renamed from: m */
    public void m4408m(View v11, int gravity, int x11, int y11) {
        this.f3147b.showAtLocation(v11, gravity, x11, y11);
        C6778g.m24682d().m24684b(this.f3147b);
    }

    /* renamed from: n */
    public void m4409n(View v11, int gravity, int x11, int y11) {
        this.f3147b.showAsDropDown(v11, x11, y11, gravity);
        C6778g.m24682d().m24684b(this.f3147b);
    }

    /* renamed from: l */
    public void m4407l(View v11, int gravity) {
        m4408m(v11, gravity, (int) C6514d.m23592a(v11.getContext(), 5.0f), (int) C6514d.m23592a(v11.getContext(), 64.0f));
    }
}
