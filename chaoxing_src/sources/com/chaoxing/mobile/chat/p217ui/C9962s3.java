package com.chaoxing.mobile.chat.p217ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.CheckBox;
import android.widget.TextView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.ChatCourseInfo;
import com.chaoxing.mobile.chat.ConversationInfo;
import com.chaoxing.mobile.chat.manager.C8717g0;
import com.chaoxing.mobile.chat.manager.C8768q1;
import com.chaoxing.mobile.chat.p217ui.ConversationAdapter;
import com.chaoxing.mobile.chat.widget.ConversationAvatar2;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.settings.C22002o;
import com.chaoxing.mobile.util.C22796u;
import com.chaoxing.study.contacts.widget.GropChatItemView;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.ui.s3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C9962s3 extends BaseAdapter {

    /* renamed from: a */
    public Context f33301a;

    /* renamed from: b */
    public List<ConversationInfo> f33302b;

    /* renamed from: c */
    public ConversationAdapter.InterfaceC9209c f33303c;

    /* renamed from: d */
    public int f33304d;

    /* renamed from: e */
    public String f33305e;

    /* renamed from: f */
    public ArrayList<ConversationInfo> f33306f = new ArrayList<>();

    /* renamed from: g */
    public boolean f33307g = false;

    /* renamed from: h */
    public c f33308h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.s3$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ConversationInfo f33309a;

        public a(final ConversationInfo val$conversationInfo) {
            this.f33309a = val$conversationInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ConversationAdapter.InterfaceC9209c interfaceC9209c = C9962s3.this.f33303c;
            if (interfaceC9209c != null) {
                interfaceC9209c.mo35770d6(this.f33309a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.s3$b */
    public class b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ConversationInfo f33311a;

        /* renamed from: b */
        public final /* synthetic */ GropChatItemView f33312b;

        public b(final ConversationInfo val$conversationInfo, final GropChatItemView val$itemView) {
            this.f33311a = val$conversationInfo;
            this.f33312b = val$itemView;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            c cVar = C9962s3.this.f33308h;
            if (cVar != null) {
                cVar.mo37542b(this.f33311a, this.f33312b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.s3$c */
    public interface c {
        /* renamed from: a */
        boolean mo37541a(ConversationInfo item);

        /* renamed from: b */
        void mo37542b(ConversationInfo conversationInfo, GropChatItemView itemView);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.s3$d */
    public class d {

        /* renamed from: a */
        public CheckBox f33314a;

        /* renamed from: b */
        public ConversationAvatar2 f33315b;

        /* renamed from: c */
        public TextView f33316c;

        /* renamed from: d */
        public TextView f33317d;

        /* renamed from: e */
        public TextView f33318e;

        /* renamed from: f */
        public TextView f33319f;

        /* renamed from: g */
        public View f33320g;

        /* renamed from: h */
        public View f33321h;

        public d(View view) {
            this.f33320g = view.findViewById(C8207R.id.itemContainer);
            this.f33314a = (CheckBox) view.findViewById(C8207R.id.cb_selected);
            this.f33315b = (ConversationAvatar2) view.findViewById(C8207R.id.iv_icon);
            this.f33316c = (TextView) view.findViewById(C8207R.id.tvName);
            this.f33317d = (TextView) view.findViewById(C8207R.id.tvContent);
            this.f33318e = (TextView) view.findViewById(C8207R.id.tvRight);
            this.f33319f = (TextView) view.findViewById(C8207R.id.tvDelete);
            this.f33321h = view.findViewById(C8207R.id.tvTopTag);
        }

        /* renamed from: h */
        public void m38086h(boolean showDelButton) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f33320g.getLayoutParams();
            int i11 = 0;
            if (showDelButton) {
                this.f33319f.setVisibility(0);
                i11 = 50;
            } else {
                this.f33319f.setVisibility(8);
            }
            marginLayoutParams.rightMargin = (int) ((-C6514d.m23592a(this.f33320g.getContext(), i11)) - 1.0f);
            this.f33320g.setLayoutParams(marginLayoutParams);
        }
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        d dVar;
        if (convertView == null) {
            convertView = LayoutInflater.from(this.f33301a).inflate(C8207R.layout.item_group_chat, (ViewGroup) null);
            dVar = new d(convertView);
            convertView.setTag(dVar);
        } else {
            dVar = (d) convertView.getTag();
        }
        GropChatItemView gropChatItemView = (GropChatItemView) convertView;
        ConversationInfo conversationInfo = (ConversationInfo) getItem(position);
        if (conversationInfo.isGroupGroup()) {
            dVar.f33315b.setImageResource(C8207R.drawable.icon_chat_group_group);
        } else if (conversationInfo.getType() == 11) {
            dVar.f33315b.setImageResource(conversationInfo.getImageResourse());
        } else {
            dVar.f33315b.setImage(conversationInfo.getListPic());
            if (C22002o.m87784a().m87790f(this.f33301a)) {
                dVar.f33315b.setCoverResource(C25727R.drawable.bg_conversation_head_round_night);
            } else {
                dVar.f33315b.setCoverResource(C8207R.drawable.bg_conversation_head_round_new);
            }
        }
        gropChatItemView.setPersonInfo(conversationInfo);
        dVar.f33316c.setText(C22796u.m91476c(conversationInfo.getTitle(), this.f33305e));
        if (conversationInfo.getTop() > 0) {
            dVar.f33321h.setVisibility(0);
        } else {
            dVar.f33321h.setVisibility(8);
        }
        if (conversationInfo.isMyGroup()) {
            dVar.f33319f.setText("解散");
        } else {
            dVar.f33319f.setText("退出");
        }
        dVar.f33319f.setOnClickListener(new a(conversationInfo));
        dVar.m38086h(true);
        if (this.f33307g) {
            dVar.f33314a.setVisibility(0);
            gropChatItemView.m100277c(false);
            if (this.f33308h.mo37541a(conversationInfo)) {
                dVar.f33314a.setButtonDrawable(C25727R.drawable.group_member_mr_checked);
                dVar.f33314a.setOnClickListener(null);
            } else if (m38072a(conversationInfo)) {
                dVar.f33314a.setChecked(true);
                dVar.f33314a.setButtonDrawable(C25727R.drawable.group_member_checked);
            } else {
                dVar.f33314a.setChecked(false);
                dVar.f33314a.setButtonDrawable(C25727R.drawable.state_unchecked);
            }
            dVar.f33314a.setOnClickListener(new b(conversationInfo, gropChatItemView));
        } else {
            dVar.f33314a.setVisibility(8);
        }
        if (!this.f33307g || this.f33304d == C10883e.f36822F) {
            dVar.f33318e.setVisibility(0);
            dVar.f33318e.setText("");
        } else {
            dVar.f33318e.setVisibility(8);
        }
        ChatCourseInfo chatCourseInfo = conversationInfo.getChatCourseInfo();
        if (chatCourseInfo == null) {
            dVar.f33317d.setVisibility(8);
            return convertView;
        }
        if (!C8768q1.m33765o1(C8717g0.m33295m0(conversationInfo.getId())) || C26117w.m106867s(chatCourseInfo.getClazzName())) {
            dVar.f33317d.setVisibility(8);
            return convertView;
        }
        dVar.f33317d.setVisibility(0);
        dVar.f33317d.setText(chatCourseInfo.getClazzName());
        return convertView;
    }

    /* renamed from: a */
    public final boolean m38072a(ConversationInfo conversationInfo) {
        ArrayList<ConversationInfo> arrayList = this.f33306f;
        if (arrayList == null) {
            return false;
        }
        Iterator<ConversationInfo> it = arrayList.iterator();
        while (it.hasNext()) {
            if ((it.next().getId() + "").equals(conversationInfo.getId())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    public void m38073b(c addItemListener) {
        this.f33308h = addItemListener;
    }

    /* renamed from: c */
    public void m38074c(int from) {
        this.f33304d = from;
    }

    /* renamed from: d */
    public void m38075d(ConversationAdapter.InterfaceC9209c itemListener) {
        this.f33303c = itemListener;
    }

    /* renamed from: e */
    public void m38076e(String keyword) {
        this.f33305e = keyword;
    }

    /* renamed from: f */
    public void m38077f(boolean selectable) {
        this.f33307g = selectable;
    }

    /* renamed from: g */
    public void m38078g(ArrayList<ConversationInfo> selectedItemList) {
        this.f33306f = selectedItemList;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f33302b.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        return this.f33302b.get(position);
    }

    public C9962s3(Context context, List<ConversationInfo> list_conversation) {
        this.f33302b = list_conversation;
        this.f33301a = context;
    }
}
