package com.chaoxing.mobile.chat.widget;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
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
/* renamed from: com.chaoxing.mobile.chat.widget.t0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C10242t0 {

    /* renamed from: a */
    public d f34674a;

    /* renamed from: b */
    public int[] f34675b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.widget.t0$a */
    public class a implements AdapterView.OnItemClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f34676a;

        public a(final PopupWindow val$pop) {
            this.f34676a = val$pop;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            if (C10242t0.this.f34674a != null) {
                if (id2 == C8207R.string.pcenter_message_conversation) {
                    C10242t0.this.f34674a.mo36177a();
                } else if (id2 == C8207R.string.pcenter_message_notify) {
                    C10242t0.this.f34674a.mo36181e();
                } else if (id2 == C8207R.string.public_new_folder) {
                    C10242t0.this.f34674a.mo36180d();
                } else if (id2 == C8207R.string.pcenter_message_Contacts) {
                    C10242t0.this.f34674a.mo36178b();
                } else if (id2 == C8207R.string.common_batch_edit) {
                    C10242t0.this.f34674a.mo36179c();
                }
                this.f34676a.dismiss();
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.widget.t0$b */
    public class b implements AdapterView.OnItemClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f34678a;

        public b(final PopupWindow val$pop) {
            this.f34678a = val$pop;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            if (C10242t0.this.f34674a != null) {
                if (id2 == C8207R.string.clear_red_point) {
                    C10242t0.this.f34674a.mo36182f();
                } else if (id2 == C8207R.string.menu_group_list_new_folder) {
                    C10242t0.this.f34674a.mo36180d();
                }
                this.f34678a.dismiss();
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.t0$c */
    public class c extends BaseAdapter {
        public c() {
        }

        public /* synthetic */ c(C10242t0 c10242t0, a aVar) {
            this();
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return C10242t0.this.f34675b.length;
        }

        @Override // android.widget.Adapter
        public Object getItem(int position) {
            return Integer.valueOf(C10242t0.this.f34675b[position]);
        }

        @Override // android.widget.Adapter
        public long getItemId(int position) {
            return C10242t0.this.f34675b[position];
        }

        @Override // android.widget.Adapter
        public View getView(int position, View convertView, ViewGroup parent) {
            if (convertView == null) {
                convertView = LayoutInflater.from(parent.getContext()).inflate(C25727R.layout.note_popupwindow_item, (ViewGroup) null);
            }
            TextView textView = (TextView) convertView.findViewById(C8207R.id.tv_item);
            convertView.findViewById(C8207R.id.container).setBackgroundResource(C16970h.m65785g(parent.getContext(), C25727R.drawable.selector_list_item));
            textView.setTextColor(C16970h.m65782d(parent.getContext(), C8207R.color.CommentTextColor));
            textView.setText(C10242t0.this.f34675b[position]);
            return convertView;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.t0$d */
    public interface d {
        /* renamed from: a */
        void mo36177a();

        /* renamed from: b */
        void mo36178b();

        /* renamed from: c */
        void mo36179c();

        /* renamed from: d */
        void mo36180d();

        /* renamed from: e */
        void mo36181e();

        /* renamed from: f */
        void mo36182f();
    }

    /* renamed from: c */
    public PopupWindow m39076c(Context context) {
        this.f34675b = new int[]{C8207R.string.pcenter_message_conversation, C8207R.string.public_new_folder, C8207R.string.common_batch_edit};
        View viewInflate = LayoutInflater.from(context).inflate(C25727R.layout.note_popupwindow, (ViewGroup) null);
        viewInflate.findViewById(C8207R.id.container).setBackgroundResource(C16970h.m65785g(context, C8207R.drawable.bg_popupwindow));
        PopupWindow popupWindow = new PopupWindow(viewInflate, (int) C6514d.m23592a(context, 104.0f), -2);
        ListView listView = (ListView) viewInflate.findViewById(C8207R.id.listView);
        listView.setAdapter((ListAdapter) new c(this, null));
        listView.setOnItemClickListener(new a(popupWindow));
        listView.setDivider(new ColorDrawable(C16970h.m65782d(context, C25727R.color.DividerColor)));
        listView.setDividerHeight(1);
        popupWindow.setBackgroundDrawable(new BitmapDrawable());
        popupWindow.setOutsideTouchable(true);
        popupWindow.setFocusable(true);
        return popupWindow;
    }

    /* renamed from: d */
    public PopupWindow m39077d(Context context, boolean canCreateFolder) {
        if (canCreateFolder) {
            this.f34675b = new int[]{C8207R.string.menu_group_list_new_folder, C8207R.string.clear_red_point};
        } else {
            this.f34675b = new int[]{C8207R.string.clear_red_point};
        }
        View viewInflate = LayoutInflater.from(context).inflate(C25727R.layout.note_popupwindow, (ViewGroup) null);
        PopupWindow popupWindow = new PopupWindow(viewInflate, (int) C6514d.m23592a(context, 112.0f), -2);
        ListView listView = (ListView) viewInflate.findViewById(C8207R.id.listView);
        listView.setAdapter((ListAdapter) new c(this, null));
        listView.setOnItemClickListener(new b(popupWindow));
        popupWindow.setBackgroundDrawable(new BitmapDrawable());
        popupWindow.setOutsideTouchable(true);
        popupWindow.setFocusable(true);
        return popupWindow;
    }

    /* renamed from: e */
    public void m39078e(d listener) {
        this.f34674a = listener;
    }
}
