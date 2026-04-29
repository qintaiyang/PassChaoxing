package com.chaoxing.mobile.note.widget;

import android.content.Context;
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
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.note.widget.f0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C18981f0 {

    /* renamed from: a */
    public c f69477a;

    /* renamed from: b */
    public int[] f69478b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.f0$a */
    public class a implements AdapterView.OnItemClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f69479a;

        public a(final PopupWindow val$pop) {
            this.f69479a = val$pop;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            if (C18981f0.this.f69477a != null) {
                if (id2 == C8207R.string.pcenter_heji_edit_setting) {
                    C18981f0.this.f69477a.edit();
                } else if (id2 == C8207R.string.pcenter_heji_note_sort) {
                    C18981f0.this.f69477a.mo70176a();
                } else if (id2 == C8207R.string.pcenter_heji_move_to_note) {
                    C18981f0.this.f69477a.mo70179d();
                } else if (id2 == C8207R.string.common_batch_edit) {
                    C18981f0.this.f69477a.mo70178c();
                } else if (id2 == C8207R.string.pcenter_heji_edit_management) {
                    C18981f0.this.f69477a.mo70177b();
                }
                this.f69479a.dismiss();
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.f0$b */
    public class b extends BaseAdapter {
        public b() {
        }

        public /* synthetic */ b(C18981f0 c18981f0, a aVar) {
            this();
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return C18981f0.this.f69478b.length;
        }

        @Override // android.widget.Adapter
        public Object getItem(int position) {
            return Integer.valueOf(C18981f0.this.f69478b[position]);
        }

        @Override // android.widget.Adapter
        public long getItemId(int position) {
            return C18981f0.this.f69478b[position];
        }

        @Override // android.widget.Adapter
        public View getView(int position, View convertView, ViewGroup parent) {
            if (convertView == null) {
                convertView = LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.note_heji_popupwindow_item, (ViewGroup) null);
            }
            TextView textView = (TextView) convertView.findViewById(C8207R.id.tv_item);
            textView.setTextColor(C16970h.m65782d(parent.getContext(), C8207R.color.CommentTextColor));
            textView.setText(C18981f0.this.f69478b[position]);
            return convertView;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.f0$c */
    public interface c {
        /* renamed from: a */
        void mo70176a();

        /* renamed from: b */
        void mo70177b();

        /* renamed from: c */
        void mo70178c();

        /* renamed from: d */
        void mo70179d();

        void edit();
    }

    /* renamed from: d */
    public void m74713d(c listener) {
        this.f69477a = listener;
    }

    /* renamed from: c */
    public PopupWindow m74712c(Context context, boolean isMy, boolean isCooperate) {
        a aVar = null;
        View viewInflate = LayoutInflater.from(context).inflate(C25727R.layout.note_popupwindow, (ViewGroup) null);
        viewInflate.findViewById(C8207R.id.container).setBackgroundResource(C25727R.drawable.bg_pw_menu3);
        if (isMy) {
            this.f69478b = new int[]{C8207R.string.pcenter_heji_edit_management, C8207R.string.pcenter_heji_edit_setting, C8207R.string.pcenter_heji_note_sort, C8207R.string.common_batch_edit};
        } else if (isCooperate) {
            this.f69478b = new int[]{C8207R.string.pcenter_heji_edit_management, C8207R.string.common_batch_edit};
        }
        PopupWindow popupWindow = new PopupWindow(viewInflate, (int) C6514d.m23592a(context, 104.0f), -2);
        ListView listView = (ListView) viewInflate.findViewById(C8207R.id.listView);
        listView.setAdapter((ListAdapter) new b(this, aVar));
        listView.setOnItemClickListener(new a(popupWindow));
        popupWindow.setBackgroundDrawable(new BitmapDrawable());
        popupWindow.setOutsideTouchable(true);
        popupWindow.setFocusable(true);
        return popupWindow;
    }
}
