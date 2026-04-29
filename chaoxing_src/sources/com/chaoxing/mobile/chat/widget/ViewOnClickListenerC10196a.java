package com.chaoxing.mobile.chat.widget;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.manager.C8768q1;
import com.chaoxing.mobile.chat.widget.ViewOnClickListenerC10196a;
import com.chaoxing.mobile.settings.C22002o;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.CircleImageView;
import com.hyphenate.chat.EMGroup;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.chat.widget.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ViewOnClickListenerC10196a extends PopupWindow implements View.OnClickListener {

    /* renamed from: a */
    public Context f34437a;

    /* renamed from: b */
    public TextView f34438b;

    /* renamed from: c */
    public RecyclerView f34439c;

    /* renamed from: d */
    public List<ContactPersonInfo> f34440d;

    /* renamed from: f */
    public c f34442f;

    /* renamed from: g */
    public boolean f34443g;

    /* renamed from: h */
    public b f34444h;

    /* renamed from: i */
    public List<String> f34445i;

    /* renamed from: j */
    public boolean f34446j;

    /* renamed from: k */
    public boolean f34447k;

    /* renamed from: e */
    public List<ContactPersonInfo> f34441e = new ArrayList();

    /* renamed from: l */
    public boolean f34448l = true;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.widget.a$b */
    public class b extends RecyclerView.Adapter<d> {
        public b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            if (ViewOnClickListenerC10196a.this.f34440d == null) {
                return 0;
            }
            return ViewOnClickListenerC10196a.this.f34440d.size();
        }

        /* renamed from: n */
        public void m38953n(@NonNull d holder, int position) {
            holder.m38956k((ContactPersonInfo) ViewOnClickListenerC10196a.this.f34440d.get(position));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NonNull
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public d onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            ViewOnClickListenerC10196a viewOnClickListenerC10196a = ViewOnClickListenerC10196a.this;
            return viewOnClickListenerC10196a.new d(LayoutInflater.from(viewOnClickListenerC10196a.f34437a).inflate(C8207R.layout.item_at_person, parent, false));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
            NBSActionInstrumentation.setRowTagForList(holder, position);
            m38953n((d) holder, position);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.a$c */
    public interface c {
        /* renamed from: a */
        void mo34555a(ContactPersonInfo info, boolean add);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.widget.a$d */
    public class d extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public CheckBox f34450a;

        /* renamed from: b */
        public ConversationAvatar2 f34451b;

        /* renamed from: c */
        public CircleImageView f34452c;

        /* renamed from: d */
        public TextView f34453d;

        /* renamed from: e */
        public TextView f34454e;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.chat.widget.a$d$a */
        public class a implements CompoundButton.OnCheckedChangeListener {

            /* renamed from: a */
            public final /* synthetic */ ContactPersonInfo f34456a;

            public a(final ContactPersonInfo val$info) {
                this.f34456a = val$info;
            }

            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                if (isChecked) {
                    ViewOnClickListenerC10196a.this.f34441e.add(this.f34456a);
                } else {
                    ViewOnClickListenerC10196a.this.f34441e.remove(this.f34456a);
                }
                if (ViewOnClickListenerC10196a.this.f34442f != null) {
                    ViewOnClickListenerC10196a.this.f34442f.mo34555a(this.f34456a, isChecked);
                }
            }
        }

        public d(View itemView) {
            super(itemView);
            this.f34450a = (CheckBox) itemView.findViewById(C8207R.id.checkBox);
            this.f34451b = (ConversationAvatar2) itemView.findViewById(C8207R.id.iv_icon);
            this.f34452c = (CircleImageView) itemView.findViewById(C8207R.id.ivAvatar);
            this.f34453d = (TextView) itemView.findViewById(C8207R.id.tvMemberName);
            this.f34454e = (TextView) itemView.findViewById(C8207R.id.tvMemberTag);
        }

        /* renamed from: k */
        public void m38956k(final ContactPersonInfo info) {
            Context context;
            int i11;
            if (ViewOnClickListenerC10196a.this.f34443g) {
                this.f34450a.setVisibility(0);
                this.f34450a.setOnCheckedChangeListener(null);
                this.f34450a.setChecked(ViewOnClickListenerC10196a.this.f34441e.contains(info));
                this.f34450a.setOnCheckedChangeListener(new a(info));
            } else {
                this.f34450a.setVisibility(8);
            }
            if (TextUtils.equals(info.getUid(), "-1")) {
                this.f34451b.setVisibility(0);
                this.f34452c.setVisibility(8);
                if (ViewOnClickListenerC10196a.this.f34446j) {
                    this.f34451b.setImageResource(C8207R.drawable.resource_course_logo);
                } else if (ViewOnClickListenerC10196a.this.f34447k) {
                    this.f34451b.setImageResource(C8207R.drawable.icon_class_chat);
                } else {
                    this.f34451b.setImage(ViewOnClickListenerC10196a.this.f34445i);
                    if (C22002o.m87784a().m87790f(ViewOnClickListenerC10196a.this.f34437a)) {
                        this.f34451b.setCoverResource(C25727R.drawable.bg_conversation_head_round_night);
                    } else {
                        this.f34451b.setCoverResource(C8207R.drawable.bg_conversation_head_round_new);
                    }
                }
            } else {
                this.f34452c.setVisibility(0);
                this.f34451b.setVisibility(8);
                C26119y.m106942q(ViewOnClickListenerC10196a.this.f34437a, info.getPic(), this.f34452c, C25727R.drawable.icon_user_head_portrait);
            }
            this.f34453d.setText(C8768q1.m33759m0(info));
            if (info.getManager() == 5) {
                this.f34454e.setText(ViewOnClickListenerC10196a.this.f34437a.getString(C8207R.string.pcenter_wechat_Owner));
                this.f34454e.setBackgroundResource(C8207R.drawable.bg_circular_bead_ff0099ff);
                this.f34454e.setVisibility(0);
            } else if (info.getManager() == 1) {
                TextView textView = this.f34454e;
                if (ViewOnClickListenerC10196a.this.f34447k) {
                    context = ViewOnClickListenerC10196a.this.f34437a;
                    i11 = C8207R.string.teacher;
                } else {
                    context = ViewOnClickListenerC10196a.this.f34437a;
                    i11 = C8207R.string.topiclist_code_Admin;
                }
                textView.setText(context.getString(i11));
                this.f34454e.setBackgroundResource(C8207R.drawable.bg_circular_bead_ffecab2e);
                this.f34454e.setVisibility(0);
            } else if (info.getManager() == 3) {
                this.f34454e.setText(ViewOnClickListenerC10196a.this.f34437a.getString(C8207R.string.pcenter_wechat_customer_service));
                this.f34454e.setBackgroundResource(C8207R.drawable.bg_validate_wechat);
                this.f34454e.setVisibility(0);
            } else {
                this.f34454e.setVisibility(8);
            }
            if (!ViewOnClickListenerC10196a.this.f34448l) {
                this.f34454e.setVisibility(8);
            }
            this.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.chat.widget.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewOnClickListenerC10196a.d.m38955j(this.f34460a, info, view);
                }
            });
        }

        /* renamed from: j */
        public static /* synthetic */ void m38955j(d dVar, ContactPersonInfo contactPersonInfo, View view) {
            dVar.getClass();
            NBSActionInstrumentation.onClickEventEnter(view);
            if (ViewOnClickListenerC10196a.this.f34443g) {
                dVar.f34450a.setChecked(!r1.isChecked());
            } else {
                if (ViewOnClickListenerC10196a.this.f34442f != null) {
                    ViewOnClickListenerC10196a.this.f34442f.mo34555a(contactPersonInfo, true);
                }
                ViewOnClickListenerC10196a.this.dismiss();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* renamed from: j */
    public final void m38946j(View view) {
        TextView textView = (TextView) view.findViewById(C8207R.id.tv_right);
        this.f34438b = textView;
        textView.setOnClickListener(this);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(C8207R.id.rv_person);
        this.f34439c = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(this.f34437a));
        b bVar = new b();
        this.f34444h = bVar;
        this.f34439c.setAdapter(bVar);
    }

    /* renamed from: k */
    public void m38947k(String name) {
        Iterator<ContactPersonInfo> it = this.f34441e.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            ContactPersonInfo next = it.next();
            if (TextUtils.equals(next.getShowName(), name)) {
                this.f34441e.remove(next);
                break;
            }
        }
        this.f34444h.notifyDataSetChanged();
    }

    /* renamed from: l */
    public void m38948l() {
        this.f34441e.clear();
        this.f34443g = false;
        this.f34438b.setText(this.f34437a.getString(C8207R.string.multi_select));
        this.f34444h.notifyDataSetChanged();
    }

    /* renamed from: m */
    public void m38949m(c clickListener) {
        this.f34442f = clickListener;
    }

    /* renamed from: n */
    public void m38950n(boolean showTag) {
        this.f34448l = showTag;
    }

    /* renamed from: o */
    public void m38951o(List<ContactPersonInfo> list) {
        this.f34440d = list;
        ArrayList arrayList = new ArrayList();
        for (ContactPersonInfo contactPersonInfo : this.f34441e) {
            if (list.contains(contactPersonInfo)) {
                arrayList.add(contactPersonInfo);
            }
        }
        this.f34441e = arrayList;
        this.f34444h.notifyDataSetChanged();
    }

    /* renamed from: p */
    public void m38952p(View anchor, int offsetHeight) {
        int height = (int) ((C6515e.m23597b(C6515e.m23600e(this.f34437a)).getHeight() - offsetHeight) - C6514d.m23592a(this.f34437a, 48.0f));
        int iM23592a = (int) ((C6514d.m23592a(this.f34437a, 45.0f) * this.f34440d.size()) + C6514d.m23592a(this.f34437a, 40.0f));
        update(anchor, 0, 0, getWidth(), iM23592a > height ? height : iM23592a);
    }

    public ViewOnClickListenerC10196a(Context context, EMGroup imGroup, List<String> groupPhotoList) {
        this.f34437a = context;
        this.f34446j = C8768q1.m33767p1(imGroup);
        this.f34447k = C8768q1.m33757l1(imGroup);
        this.f34445i = groupPhotoList;
        View viewInflate = LayoutInflater.from(context).inflate(C8207R.layout.layout_at_person_popup, (ViewGroup) null);
        m38946j(viewInflate);
        setContentView(viewInflate);
        setWidth(-1);
        setHeight(-2);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.equals(this.f34438b)) {
            if (this.f34443g) {
                dismiss();
            } else {
                this.f34438b.setText(this.f34437a.getString(C8207R.string.finish));
                this.f34444h.notifyDataSetChanged();
            }
            this.f34443g = !this.f34443g;
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
