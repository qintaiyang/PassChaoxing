package com.chaoxing.mobile.note.widget;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.GridView;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.main.C16970h;
import com.chaoxing.mobile.note.NoteGroup;
import com.chaoxing.mobile.note.widget.DialogC18987i0;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.note.widget.e0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C18979e0 {

    /* renamed from: a */
    public Context f69449a;

    /* renamed from: b */
    public List<NoteGroup> f69450b = new ArrayList();

    /* renamed from: c */
    public int f69451c;

    /* renamed from: d */
    public String f69452d;

    /* renamed from: e */
    public DialogC18987i0.e f69453e;

    /* renamed from: f */
    public int f69454f;

    /* renamed from: g */
    public View f69455g;

    /* renamed from: h */
    public Context f69456h;

    /* renamed from: i */
    public GridView f69457i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.e0$a */
    public class a implements AdapterView.OnItemClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f69458a;

        public a(final PopupWindow val$pop) {
            this.f69458a = val$pop;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            if (C18979e0.this.f69453e != null) {
                if (position < C18979e0.this.f69450b.size()) {
                    C18979e0.this.f69453e.mo74434a((NoteGroup) C18979e0.this.f69450b.get(position));
                } else {
                    C18979e0.this.f69453e.mo74436c();
                }
                this.f69458a.dismiss();
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.e0$b */
    public class b extends BaseAdapter {
        public b() {
        }

        @Override // android.widget.Adapter
        public long getItemId(int position) {
            return position;
        }

        public /* synthetic */ b(C18979e0 c18979e0, a aVar) {
            this();
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return C18979e0.this.f69450b.size() + 1;
        }

        @Override // android.widget.Adapter
        public Object getItem(int position) {
            if (position >= C18979e0.this.f69450b.size()) {
                return null;
            }
            return C18979e0.this.f69450b.get(position);
        }

        @Override // android.widget.Adapter
        public View getView(final int position, View convertView, ViewGroup parent) {
            if (convertView == null) {
                convertView = LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.popupwindow_item_dynamic, (ViewGroup) null);
            }
            TextView textView = (TextView) convertView.findViewById(C8207R.id.tv_item);
            View viewFindViewById = convertView.findViewById(C8207R.id.ll_container);
            textView.setTextColor(C16970h.m65782d(C18979e0.this.f69456h, C8207R.color.CommentTextColor));
            if (position >= C18979e0.this.f69450b.size()) {
                textView.setText(C18979e0.this.f69456h.getString(C8207R.string.pcenter_message_my_Persongroup));
                textView.setTextColor(C18979e0.this.f69456h.getResources().getColor(C8207R.color.blue_0099ff));
                viewFindViewById.setBackgroundResource(C8207R.drawable.dynamic_title_item_blue_bg);
                return convertView;
            }
            NoteGroup noteGroup = (NoteGroup) C18979e0.this.f69450b.get(position);
            textView.setText(noteGroup.getName());
            viewFindViewById.setBackgroundResource(C8207R.drawable.dynamic_title_item_gray_bg);
            if (noteGroup.getId() == C18979e0.this.f69451c && C18979e0.this.m74693i(noteGroup.getGroupId(), C18979e0.this.f69452d)) {
                textView.setTextColor(C18979e0.this.f69456h.getResources().getColor(C8207R.color.blue_0099ff));
                return convertView;
            }
            textView.setTextColor(C18979e0.this.f69456h.getResources().getColor(C8207R.color.color_333333));
            return convertView;
        }
    }

    public C18979e0(Context context, int type) {
        this.f69449a = context;
    }

    /* renamed from: g */
    public void m74691g() {
        this.f69457i.setBackgroundResource(C16970h.m65785g(this.f69456h, C8207R.color.background));
    }

    /* renamed from: h */
    public PopupWindow m74692h(final Context context, int selectId, String groupId) {
        this.f69451c = selectId;
        this.f69452d = groupId;
        this.f69456h = context;
        View viewInflate = LayoutInflater.from(context).inflate(C8207R.layout.popupwindow_note_group, (ViewGroup) null);
        PopupWindow popupWindow = new PopupWindow(viewInflate, -1, -1);
        GridView gridView = (GridView) viewInflate.findViewById(C8207R.id.gridView);
        this.f69457i = gridView;
        gridView.setOnItemClickListener(new a(popupWindow));
        this.f69457i.setAdapter((ListAdapter) new b(this, null));
        popupWindow.setBackgroundDrawable(new BitmapDrawable());
        popupWindow.setOutsideTouchable(true);
        popupWindow.setFocusable(true);
        m74691g();
        return popupWindow;
    }

    /* renamed from: j */
    public NoteGroup m74694j(int type, String groupId) {
        for (NoteGroup noteGroup : this.f69450b) {
            if (noteGroup.getId() == type && m74693i(noteGroup.getGroupId(), groupId)) {
                return noteGroup;
            }
        }
        if (this.f69450b.isEmpty()) {
            return null;
        }
        return this.f69450b.get(0);
    }

    /* renamed from: k */
    public void m74695k() {
        GridView gridView = this.f69457i;
        if (gridView == null || gridView.getAdapter() == null) {
            return;
        }
        ((b) this.f69457i.getAdapter()).notifyDataSetChanged();
    }

    /* renamed from: l */
    public void m74696l(List<NoteGroup> listGroup) {
        List<NoteGroup> list = this.f69450b;
        if (list != null) {
            list.clear();
        } else {
            this.f69450b = new ArrayList();
        }
        if (listGroup != null && !listGroup.isEmpty()) {
            for (NoteGroup noteGroup : listGroup) {
                if (noteGroup.getId() != 21) {
                    this.f69450b.add(noteGroup);
                }
            }
        }
        m74695k();
    }

    /* renamed from: m */
    public void m74697m(DialogC18987i0.e listener) {
        this.f69453e = listener;
    }

    /* renamed from: n */
    public void m74698n(String selGroupId) {
        this.f69452d = selGroupId;
    }

    /* renamed from: o */
    public void m74699o(int selectId) {
        this.f69451c = selectId;
    }

    /* renamed from: i */
    public final boolean m74693i(String str1, String str2) {
        if (TextUtils.isEmpty(str1) && TextUtils.isEmpty(str2)) {
            return true;
        }
        return TextUtils.equals(str1, str2);
    }

    public C18979e0(Context context) {
        this.f69449a = context;
    }
}
