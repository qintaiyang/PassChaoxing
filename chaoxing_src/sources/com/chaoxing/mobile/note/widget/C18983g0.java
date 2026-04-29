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
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.main.C16970h;
import com.chaoxing.mobile.note.NoteBook;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.note.widget.g0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C18983g0 {

    /* renamed from: a */
    public l f69490a;

    /* renamed from: b */
    public i f69491b;

    /* renamed from: c */
    public j f69492c;

    /* renamed from: d */
    public int[] f69493d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.g0$a */
    public class a implements AdapterView.OnItemClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f69494a;

        public a(final PopupWindow val$pop) {
            this.f69494a = val$pop;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            if (C18983g0.this.f69490a != null) {
                if (id2 == C8207R.string.pcenter_notes_my_createfolder) {
                    C18983g0.this.f69490a.mo70062f();
                } else if (id2 == C8207R.string.pcenter_notes_my_note) {
                    C18983g0.this.f69490a.mo70060d();
                } else if (id2 == C8207R.string.pcenter_notes_my_reorder) {
                    C18983g0.this.f69490a.mo70066j();
                } else if (id2 == C8207R.string.pcenter_notes_new_richtext) {
                    C18983g0.this.f69490a.mo70067k();
                } else if (id2 == C8207R.string.pcenter_notes_my_label) {
                    C18983g0.this.f69490a.mo70064h();
                } else if (id2 == C8207R.string.create_resource) {
                    C18983g0.this.f69490a.mo70069m();
                }
                this.f69494a.dismiss();
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.g0$b */
    public class b implements AdapterView.OnItemClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f69496a;

        public b(final PopupWindow val$pop) {
            this.f69496a = val$pop;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            if (C18983g0.this.f69490a != null) {
                if (id2 == C8207R.string.pcenter_notes_clear_recyclebin) {
                    C18983g0.this.f69490a.mo70065i();
                } else if (id2 == C8207R.string.pcenter_notes_my_reorder) {
                    C18983g0.this.f69490a.mo70066j();
                }
                this.f69496a.dismiss();
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.g0$c */
    public class c implements AdapterView.OnItemClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f69498a;

        public c(final PopupWindow val$pop) {
            this.f69498a = val$pop;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            if (C18983g0.this.f69490a != null) {
                if (id2 == C8207R.string.pcenter_notes_my_createfolder) {
                    C18983g0.this.f69490a.mo70062f();
                } else if (id2 == C8207R.string.create_resource) {
                    C18983g0.this.f69490a.mo70069m();
                }
                this.f69498a.dismiss();
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.g0$d */
    public class d implements AdapterView.OnItemClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f69500a;

        public d(final PopupWindow val$pop) {
            this.f69500a = val$pop;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            if (C18983g0.this.f69492c != null) {
                if (id2 == C8207R.string.comment_note_my_subject) {
                    C18983g0.this.f69492c.m74739b();
                } else if (id2 == C8207R.string.comment_note_cooperate_subject) {
                    C18983g0.this.f69492c.m74738a();
                }
                this.f69500a.dismiss();
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.g0$e */
    public class e implements AdapterView.OnItemClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f69502a;

        public e(final PopupWindow val$pop) {
            this.f69502a = val$pop;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            if (C18983g0.this.f69490a != null) {
                if (id2 == C8207R.string.common_reback) {
                    C18983g0.this.f69490a.mo70063g();
                } else if (id2 == C25727R.string.common_delete) {
                    C18983g0.this.f69490a.mo70059c();
                }
                this.f69502a.dismiss();
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.g0$f */
    public class f implements AdapterView.OnItemClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f69504a;

        public f(final PopupWindow val$pop) {
            this.f69504a = val$pop;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            if (C18983g0.this.f69490a != null) {
                if (C8207R.string.pcenter_notes_my_createfolder == id2) {
                    C18983g0.this.f69490a.mo70062f();
                } else if (C8207R.string.menu_group_list_transfer == id2) {
                    C18983g0.this.f69490a.mo70058b();
                } else if (C8207R.string.create_folder_subject == id2) {
                    C18983g0.this.f69490a.mo70068l();
                } else if (C8207R.string.pcenter_notes_my_reorder == id2) {
                    C18983g0.this.f69490a.mo70066j();
                } else if (id2 == C8207R.string.pcenter_notes_share_range) {
                    C18983g0.this.f69490a.mo70061e();
                } else if (id2 == C8207R.string.create_resource) {
                    C18983g0.this.f69490a.mo70069m();
                }
                this.f69504a.dismiss();
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.g0$g */
    public class g implements AdapterView.OnItemClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f69506a;

        public g(final PopupWindow val$pop) {
            this.f69506a = val$pop;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            if (C18983g0.this.f69490a != null) {
                if (id2 == C8207R.string.pcenter_notes_my_createfolder) {
                    C18983g0.this.f69490a.mo70062f();
                }
                this.f69506a.dismiss();
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.g0$h */
    public class h implements AdapterView.OnItemClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f69508a;

        public h(final PopupWindow val$pop) {
            this.f69508a = val$pop;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            if (C18983g0.this.f69491b != null) {
                if (id2 == C8207R.string.note_PresstoMove) {
                    C18983g0.this.f69491b.mo70579b();
                } else if (id2 == C8207R.string.note_unit_PresstoMove) {
                    C18983g0.this.f69491b.mo70578a();
                }
                this.f69508a.dismiss();
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.g0$i */
    public interface i {
        /* renamed from: a */
        void mo70578a();

        /* renamed from: b */
        void mo70579b();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.g0$j */
    public interface j {
        /* renamed from: a */
        void m74738a();

        /* renamed from: b */
        void m74739b();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.g0$k */
    public class k extends BaseAdapter {

        /* renamed from: a */
        public int f69510a;

        /* renamed from: b */
        public boolean f69511b;

        public k() {
            this.f69511b = false;
        }

        /* renamed from: b */
        public void m74740b(int selectPosition) {
            this.f69510a = selectPosition;
        }

        /* renamed from: c */
        public void m74741c(boolean selectVisible) {
            this.f69511b = selectVisible;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return C18983g0.this.f69493d.length;
        }

        @Override // android.widget.Adapter
        public Object getItem(int position) {
            return Integer.valueOf(C18983g0.this.f69493d[position]);
        }

        @Override // android.widget.Adapter
        public long getItemId(int position) {
            return C18983g0.this.f69493d[position];
        }

        @Override // android.widget.Adapter
        public View getView(int position, View convertView, ViewGroup parent) {
            if (convertView == null) {
                convertView = LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.note_popupwindow_item2, (ViewGroup) null);
            }
            TextView textView = (TextView) convertView.findViewById(C8207R.id.tv_item);
            ImageView imageView = (ImageView) convertView.findViewById(C8207R.id.ivSelect);
            if (this.f69511b && this.f69510a == position) {
                imageView.setVisibility(0);
            } else {
                imageView.setVisibility(8);
            }
            convertView.findViewById(C8207R.id.container).setBackgroundResource(C16970h.m65785g(parent.getContext(), C25727R.drawable.selector_list_item));
            textView.setTextColor(C16970h.m65782d(parent.getContext(), C8207R.color.CommentTextColor));
            textView.setText(C18983g0.this.f69493d[position]);
            return convertView;
        }

        public /* synthetic */ k(C18983g0 c18983g0, a aVar) {
            this();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.g0$l */
    public interface l {
        /* renamed from: a */
        void mo70057a();

        /* renamed from: b */
        void mo70058b();

        /* renamed from: c */
        void mo70059c();

        /* renamed from: d */
        void mo70060d();

        /* renamed from: e */
        void mo70061e();

        /* renamed from: f */
        void mo70062f();

        /* renamed from: g */
        void mo70063g();

        /* renamed from: h */
        void mo70064h();

        /* renamed from: i */
        void mo70065i();

        /* renamed from: j */
        void mo70066j();

        /* renamed from: k */
        void mo70067k();

        /* renamed from: l */
        void mo70068l();

        /* renamed from: m */
        void mo70069m();
    }

    /* renamed from: m */
    public void m74735m(i changedListener) {
        this.f69491b = changedListener;
    }

    /* renamed from: n */
    public void m74736n(l listener) {
        this.f69490a = listener;
    }

    /* renamed from: o */
    public void m74737o(j onHeJiTitleChangedListener) {
        this.f69492c = onHeJiTitleChangedListener;
    }

    /* renamed from: e */
    public PopupWindow m74727e(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(C25727R.layout.note_popupwindow, (ViewGroup) null);
        this.f69493d = new int[]{C8207R.string.pcenter_notes_my_createfolder, C8207R.string.create_resource};
        PopupWindow popupWindow = new PopupWindow(viewInflate, (int) C6514d.m23592a(context, 104.0f), -2);
        ListView listView = (ListView) viewInflate.findViewById(C8207R.id.listView);
        listView.setAdapter((ListAdapter) new k(this, null));
        listView.setOnItemClickListener(new c(popupWindow));
        popupWindow.setBackgroundDrawable(new BitmapDrawable());
        popupWindow.setOutsideTouchable(true);
        popupWindow.setFocusable(true);
        return popupWindow;
    }

    /* renamed from: f */
    public PopupWindow m74728f(Context context, boolean isShowBatchEdit) {
        View viewInflate = LayoutInflater.from(context).inflate(C25727R.layout.note_popupwindow, (ViewGroup) null);
        context.getResources();
        this.f69493d = new int[]{C8207R.string.pcenter_notes_my_createfolder, C8207R.string.create_resource, C8207R.string.pcenter_notes_my_reorder};
        PopupWindow popupWindow = new PopupWindow(viewInflate, (int) C6514d.m23592a(context, 104.0f), -2);
        ListView listView = (ListView) viewInflate.findViewById(C8207R.id.listView);
        listView.setAdapter((ListAdapter) new k(this, null));
        listView.setOnItemClickListener(new a(popupWindow));
        popupWindow.setBackgroundDrawable(new BitmapDrawable());
        popupWindow.setOutsideTouchable(true);
        popupWindow.setFocusable(true);
        return popupWindow;
    }

    /* renamed from: g */
    public PopupWindow m74729g(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(C25727R.layout.note_popupwindow, (ViewGroup) null);
        this.f69493d = new int[]{C8207R.string.note_PresstoMove, C8207R.string.note_unit_PresstoMove};
        viewInflate.findViewById(C8207R.id.container).setBackgroundResource(C25727R.drawable.bg_pw_menu3);
        PopupWindow popupWindow = new PopupWindow(viewInflate, (int) C6514d.m23592a(context, 112.0f), -2);
        ListView listView = (ListView) viewInflate.findViewById(C8207R.id.listView);
        listView.setAdapter((ListAdapter) new k(this, null));
        listView.setOnItemClickListener(new h(popupWindow));
        popupWindow.setBackgroundDrawable(new BitmapDrawable());
        popupWindow.setOutsideTouchable(true);
        popupWindow.setFocusable(true);
        return popupWindow;
    }

    /* renamed from: h */
    public PopupWindow m74730h(Context context, boolean canCreateFolder, boolean isShareToSomeOne, boolean isFirstLevel, NoteBook noteBook, boolean isShowBatchEdit) {
        a aVar = null;
        View viewInflate = LayoutInflater.from(context).inflate(C25727R.layout.note_popupwindow, (ViewGroup) null);
        if (isShareToSomeOne) {
            if (canCreateFolder) {
                if (isFirstLevel) {
                    if (isShowBatchEdit) {
                        this.f69493d = new int[]{C8207R.string.pcenter_notes_share_range, C8207R.string.pcenter_notes_my_createfolder, C8207R.string.pcenter_notes_my_reorder, C8207R.string.create_resource, C8207R.string.menu_group_list_transfer};
                    } else {
                        this.f69493d = new int[]{C8207R.string.pcenter_notes_share_range, C8207R.string.pcenter_notes_my_createfolder, C8207R.string.create_resource, C8207R.string.menu_group_list_transfer};
                    }
                } else if (isShowBatchEdit) {
                    this.f69493d = new int[]{C8207R.string.pcenter_notes_my_createfolder, C8207R.string.pcenter_notes_my_reorder, C8207R.string.create_resource, C8207R.string.menu_group_list_transfer};
                } else {
                    this.f69493d = new int[]{C8207R.string.pcenter_notes_my_createfolder, C8207R.string.create_resource, C8207R.string.menu_group_list_transfer};
                }
            } else if (isFirstLevel) {
                if (isShowBatchEdit) {
                    this.f69493d = new int[]{C8207R.string.pcenter_notes_my_reorder, C8207R.string.menu_group_list_transfer, C8207R.string.create_resource, C8207R.string.pcenter_notes_share_range};
                } else {
                    this.f69493d = new int[]{C8207R.string.menu_group_list_transfer, C8207R.string.create_resource, C8207R.string.pcenter_notes_share_range};
                }
            } else if (isShowBatchEdit) {
                this.f69493d = new int[]{C8207R.string.pcenter_notes_my_reorder, C8207R.string.menu_group_list_transfer, C8207R.string.create_resource};
            } else {
                this.f69493d = new int[]{C8207R.string.menu_group_list_transfer, C8207R.string.create_resource};
            }
        } else if (canCreateFolder) {
            if (isShowBatchEdit) {
                this.f69493d = new int[]{C8207R.string.pcenter_notes_my_createfolder, C8207R.string.pcenter_notes_my_reorder, C8207R.string.create_resource, C8207R.string.menu_group_list_transfer};
            } else {
                this.f69493d = new int[]{C8207R.string.pcenter_notes_my_createfolder, C8207R.string.create_resource, C8207R.string.menu_group_list_transfer};
            }
        } else if (isShowBatchEdit) {
            this.f69493d = new int[]{C8207R.string.pcenter_notes_my_reorder, C8207R.string.menu_group_list_transfer, C8207R.string.create_resource};
        } else {
            this.f69493d = new int[]{C8207R.string.menu_group_list_transfer, C8207R.string.create_resource};
        }
        PopupWindow popupWindow = new PopupWindow(viewInflate, (int) C6514d.m23592a(context, 112.0f), -2);
        ListView listView = (ListView) viewInflate.findViewById(C8207R.id.listView);
        listView.setAdapter((ListAdapter) new k(this, aVar));
        listView.setOnItemClickListener(new f(popupWindow));
        popupWindow.setBackgroundDrawable(new BitmapDrawable());
        popupWindow.setOutsideTouchable(true);
        popupWindow.setFocusable(true);
        return popupWindow;
    }

    /* renamed from: i */
    public PopupWindow m74731i(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(C25727R.layout.note_popupwindow, (ViewGroup) null);
        this.f69493d = new int[]{C8207R.string.pcenter_notes_my_createfolder};
        PopupWindow popupWindow = new PopupWindow(viewInflate, (int) C6514d.m23592a(context, 112.0f), -2);
        ListView listView = (ListView) viewInflate.findViewById(C8207R.id.listView);
        listView.setAdapter((ListAdapter) new k(this, null));
        listView.setOnItemClickListener(new g(popupWindow));
        popupWindow.setBackgroundDrawable(new BitmapDrawable());
        popupWindow.setOutsideTouchable(true);
        popupWindow.setFocusable(true);
        return popupWindow;
    }

    /* renamed from: j */
    public PopupWindow m74732j(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(C25727R.layout.note_popupwindow, (ViewGroup) null);
        this.f69493d = new int[]{C8207R.string.common_reback, C25727R.string.common_delete};
        PopupWindow popupWindow = new PopupWindow(viewInflate, (int) C6514d.m23592a(context, 76.0f), -2);
        ListView listView = (ListView) viewInflate.findViewById(C8207R.id.listView);
        listView.setAdapter((ListAdapter) new k(this, null));
        listView.setOnItemClickListener(new e(popupWindow));
        popupWindow.setBackgroundDrawable(new BitmapDrawable());
        popupWindow.setOutsideTouchable(true);
        popupWindow.setFocusable(true);
        return popupWindow;
    }

    /* renamed from: k */
    public PopupWindow m74733k(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(C25727R.layout.note_popupwindow, (ViewGroup) null);
        this.f69493d = new int[]{C8207R.string.pcenter_notes_my_reorder, C8207R.string.pcenter_notes_clear_recyclebin};
        PopupWindow popupWindow = new PopupWindow(viewInflate, (int) C6514d.m23592a(context, 104.0f), -2);
        ListView listView = (ListView) viewInflate.findViewById(C8207R.id.listView);
        listView.setAdapter((ListAdapter) new k(this, null));
        listView.setOnItemClickListener(new b(popupWindow));
        popupWindow.setBackgroundDrawable(new BitmapDrawable());
        popupWindow.setOutsideTouchable(true);
        popupWindow.setFocusable(true);
        return popupWindow;
    }

    /* renamed from: l */
    public PopupWindow m74734l(Context context, boolean z11) {
        View viewInflate = LayoutInflater.from(context).inflate(C25727R.layout.note_popupwindow, (ViewGroup) null);
        this.f69493d = new int[]{C8207R.string.comment_note_my_subject, C8207R.string.comment_note_cooperate_subject};
        viewInflate.findViewById(C8207R.id.container).setBackgroundResource(C25727R.drawable.bg_pw_menu3);
        PopupWindow popupWindow = new PopupWindow(viewInflate, (int) C6514d.m23592a(context, 104.0f), -2);
        ListView listView = (ListView) viewInflate.findViewById(C8207R.id.listView);
        k kVar = new k(this, null);
        kVar.m74741c(true);
        kVar.m74740b(!z11 ? 1 : 0);
        listView.setAdapter((ListAdapter) kVar);
        listView.setOnItemClickListener(new d(popupWindow));
        popupWindow.setBackgroundDrawable(new BitmapDrawable());
        popupWindow.setOutsideTouchable(true);
        popupWindow.setFocusable(true);
        return popupWindow;
    }
}
