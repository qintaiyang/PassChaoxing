package com.chaoxing.mobile.note.widget;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.p230ui.GroupAvatar;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.util.C22775j0;
import com.chaoxing.study.contacts.C24133R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.note.widget.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C18980f {

    /* renamed from: a */
    public d f69461a;

    /* renamed from: b */
    public int f69462b;

    /* renamed from: c */
    public NoteBook f69463c;

    /* renamed from: d */
    public Group f69464d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.f$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f69465a;

        public a(final PopupWindow val$pop) {
            this.f69465a = val$pop;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            this.f69465a.dismiss();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.f$b */
    public class b implements AdapterView.OnItemClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f69467a;

        /* renamed from: b */
        public final /* synthetic */ Context f69468b;

        public b(final PopupWindow val$pop, final Context val$context) {
            this.f69467a = val$pop;
            this.f69468b = val$context;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            if (C18980f.this.f69462b == position) {
                this.f69467a.dismiss();
                NBSActionInstrumentation.onItemClickExit();
                return;
            }
            if (position == 0) {
                C22775j0.m91372k(this.f69468b, "dynamic_new_group");
                if (C18980f.this.f69461a != null) {
                    C18980f.this.f69461a.m74708a(C18980f.this.f69463c);
                }
            } else {
                C22775j0.m91371j(this.f69468b, "dynamic_new_group", C41243d.m166798a().m107913D(C18980f.this.f69464d));
                if (C18980f.this.f69461a != null) {
                    C18980f.this.f69461a.m74709b(C18980f.this.f69464d);
                }
            }
            this.f69467a.dismiss();
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.f$c */
    public class c extends BaseAdapter {
        public c() {
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return 2;
        }

        public /* synthetic */ c(C18980f c18980f, a aVar) {
            this();
        }

        @Override // android.widget.Adapter
        public Object getItem(int position) {
            return position == 0 ? C18980f.this.f69463c : C18980f.this.f69464d;
        }

        @Override // android.widget.Adapter
        public long getItemId(int position) {
            return 0L;
        }

        @Override // android.widget.Adapter
        public View getView(int position, View convertView, ViewGroup parent) {
            e eVar;
            if (convertView == null) {
                convertView = LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.item_folder_select_for_dynamic, (ViewGroup) null);
                eVar = C18980f.this.new e(convertView);
                convertView.setTag(eVar);
            } else {
                eVar = (e) convertView.getTag();
            }
            if (position == 0) {
                eVar.f69471a.setVisibility(0);
                eVar.f69472b.setVisibility(8);
                eVar.f69473c.setText(C18980f.this.f69463c.getName());
                eVar.f69474d.setText("共享给好友");
            } else {
                eVar.f69471a.setVisibility(8);
                eVar.f69472b.setVisibility(0);
                C18980f c18980f = C18980f.this;
                c18980f.m74706g(eVar.f69472b, c18980f.f69464d);
                eVar.f69473c.setText(C18980f.this.f69464d.getName());
                eVar.f69474d.setText(String.format("共享给%d人", Integer.valueOf(C18980f.this.f69464d.getMem_count())));
            }
            if (C18980f.this.f69462b == position) {
                eVar.f69475e.setVisibility(0);
                return convertView;
            }
            eVar.f69475e.setVisibility(8);
            return convertView;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.f$d */
    public interface d {
        /* renamed from: a */
        void m74708a(NoteBook noteBook);

        /* renamed from: b */
        void m74709b(Group group);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.f$e */
    public class e {

        /* renamed from: a */
        public ImageView f69471a;

        /* renamed from: b */
        public GroupAvatar f69472b;

        /* renamed from: c */
        public TextView f69473c;

        /* renamed from: d */
        public TextView f69474d;

        /* renamed from: e */
        public ImageView f69475e;

        public e(View view) {
            this.f69471a = (ImageView) view.findViewById(C8207R.id.ivIcon);
            this.f69472b = (GroupAvatar) view.findViewById(C8207R.id.ga_avatar);
            this.f69473c = (TextView) view.findViewById(C8207R.id.tvName);
            this.f69474d = (TextView) view.findViewById(C8207R.id.tvIntroduction);
            this.f69475e = (ImageView) view.findViewById(C8207R.id.ivSelect);
        }
    }

    /* renamed from: g */
    public final void m74706g(GroupAvatar ga_avatar, Group group) {
        if (group == null) {
            ga_avatar.setImage(new ArrayList());
        }
        if (group.getLogo_img() != null) {
            ga_avatar.setImage(group.getLogo_img().getLitimg());
        } else {
            ga_avatar.setImage(group.getPhotoList());
        }
    }

    /* renamed from: h */
    public void m74707h(d listener) {
        this.f69461a = listener;
    }

    public C18980f(NoteBook noteBook, Group group, int curPos) {
        this.f69463c = noteBook;
        this.f69464d = group;
        this.f69462b = curPos;
    }

    /* renamed from: f */
    public PopupWindow m74705f(final Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(C24133R.layout.unit_sub_listview, (ViewGroup) null);
        PopupWindow popupWindow = new PopupWindow(viewInflate, -1, -1);
        ListView listView = (ListView) viewInflate.findViewById(C24133R.id.lvUnit);
        viewInflate.findViewById(C8207R.id.pbWait).setVisibility(8);
        viewInflate.findViewById(C8207R.id.viewClick).setOnClickListener(new a(popupWindow));
        listView.setAdapter((ListAdapter) new c(this, null));
        listView.setOnItemClickListener(new b(popupWindow, context));
        popupWindow.setBackgroundDrawable(new BitmapDrawable());
        popupWindow.setOutsideTouchable(true);
        popupWindow.setFocusable(true);
        return popupWindow;
    }
}
