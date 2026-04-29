package com.chaoxing.mobile.note.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.BitmapDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.main.C16970h;
import com.chaoxing.study.contacts.C24133R;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.note.widget.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C18978e {

    /* renamed from: a */
    public c f69441a;

    /* renamed from: b */
    public String[] f69442b;

    /* renamed from: c */
    public View f69443c;

    /* renamed from: d */
    public Context f69444d;

    /* renamed from: e */
    public ListView f69445e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.e$a */
    public class a implements AdapterView.OnItemClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f69446a;

        public a(final PopupWindow val$pop) {
            this.f69446a = val$pop;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            if (C18978e.this.f69441a != null) {
                if (position == 0) {
                    C18978e.this.f69441a.m74684b();
                } else if (position == 1) {
                    C18978e.this.f69441a.m74683a();
                }
                this.f69446a.dismiss();
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.e$b */
    public class b extends BaseAdapter {
        public b() {
        }

        public /* synthetic */ b(C18978e c18978e, a aVar) {
            this();
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return C18978e.this.f69442b.length;
        }

        @Override // android.widget.Adapter
        public Object getItem(int position) {
            return C18978e.this.f69442b[position];
        }

        @Override // android.widget.Adapter
        public long getItemId(int position) {
            return 0L;
        }

        @Override // android.widget.Adapter
        public View getView(int position, View convertView, ViewGroup parent) {
            if (convertView == null) {
                convertView = LayoutInflater.from(parent.getContext()).inflate(C24133R.layout.note_list_popupwindow_item, (ViewGroup) null);
            }
            TextView textView = (TextView) convertView.findViewById(C8207R.id.tv_item);
            convertView.findViewById(C8207R.id.container).setBackgroundResource(C16970h.m65785g(C18978e.this.f69444d, C8207R.color.background));
            textView.setText(C18978e.this.f69442b[position]);
            textView.setTextColor(C16970h.m65782d(C18978e.this.f69444d, C8207R.color.CommentTextColor));
            return convertView;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.e$c */
    public interface c {
        /* renamed from: a */
        void m74683a();

        /* renamed from: b */
        void m74684b();
    }

    /* renamed from: d */
    public PopupWindow m74681d(Context context) {
        this.f69444d = context;
        View viewInflate = LayoutInflater.from(context).inflate(C25727R.layout.note_popupwindow, (ViewGroup) null);
        this.f69443c = viewInflate.findViewById(C8207R.id.container);
        Resources resources = context.getResources();
        this.f69442b = new String[]{resources.getString(C8207R.string.dynamic_my_note), resources.getString(C8207R.string.dynamic_my_topic)};
        PopupWindow popupWindow = new PopupWindow(viewInflate, (int) C6514d.m23592a(context, 112.0f), -2);
        ListView listView = (ListView) viewInflate.findViewById(C8207R.id.listView);
        this.f69445e = listView;
        listView.setAdapter((ListAdapter) new b(this, null));
        this.f69445e.setOnItemClickListener(new a(popupWindow));
        popupWindow.setBackgroundDrawable(new BitmapDrawable());
        popupWindow.setOutsideTouchable(true);
        popupWindow.setFocusable(true);
        return popupWindow;
    }

    /* renamed from: e */
    public void m74682e(c listener) {
        this.f69441a = listener;
    }
}
