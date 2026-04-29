package com.chaoxing.mobile.notify;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import ax.C2815a;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.core.util.C6784m;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.widget.ConversationAvatar2;
import com.chaoxing.mobile.notify.bean.NoticeRecentReceiverInfo;
import com.chaoxing.mobile.settings.C22002o;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;
import java.util.List;
import p961t9.C40262a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NotifyHistoryAdapter extends BaseAdapter {

    /* renamed from: a */
    public List f69622a;

    /* renamed from: b */
    public LayoutInflater f69623b;

    /* renamed from: c */
    public Context f69624c;

    /* renamed from: d */
    public InterfaceC19017d f69625d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum ItemType {
        TYPE_TAG,
        TYPE_ITEM
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.NotifyHistoryAdapter$a */
    public class C19014a extends C2815a<List<NoticeRecentReceiverInfo>> {
        public C19014a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.NotifyHistoryAdapter$b */
    public class ViewOnClickListenerC19015b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ NotifyHistory f69627a;

        public ViewOnClickListenerC19015b(final NotifyHistory val$history) {
            this.f69627a = val$history;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (NotifyHistoryAdapter.this.f69625d != null) {
                NotifyHistoryAdapter.this.f69625d.mo74801g2(this.f69627a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.NotifyHistoryAdapter$c */
    public class ViewOnClickListenerC19016c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ NotifyHistory f69629a;

        public ViewOnClickListenerC19016c(final NotifyHistory val$history) {
            this.f69629a = val$history;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (NotifyHistoryAdapter.this.f69625d != null) {
                NotifyHistoryAdapter.this.f69625d.mo74802i4(this.f69629a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.NotifyHistoryAdapter$d */
    public interface InterfaceC19017d {
        /* renamed from: g2 */
        void mo74801g2(NotifyHistory notifyHistory);

        /* renamed from: i4 */
        void mo74802i4(NotifyHistory notifyHistory);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.NotifyHistoryAdapter$e */
    public static class C19018e {

        /* renamed from: a */
        public ConversationAvatar2 f69631a;

        /* renamed from: b */
        public TextView f69632b;

        /* renamed from: c */
        public View f69633c;

        /* renamed from: d */
        public TextView f69634d;

        /* renamed from: e */
        public TextView f69635e;

        /* renamed from: f */
        public TextView f69636f;

        /* renamed from: g */
        public TextView f69637g;

        /* renamed from: h */
        public ViewGroup f69638h;
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return 2;
    }

    /* renamed from: b */
    public final void m74796b(C19018e viewHolder, NotifyHistory history) {
        viewHolder.f69636f.setText(history.getTop() == 1 ? "取消常用" : "添加常用");
        viewHolder.f69636f.setOnClickListener(new ViewOnClickListenerC19015b(history));
        viewHolder.f69637g.setOnClickListener(new ViewOnClickListenerC19016c(history));
    }

    /* renamed from: c */
    public final void m74797c(ConversationAvatar2 ivGroup, int type, boolean isAllTheSame) {
        if (ivGroup == null) {
            return;
        }
        if (!isAllTheSame) {
            ivGroup.setImageResource(C8207R.drawable.icon_recent_notice_receiver_groups40);
            return;
        }
        if (type == 1) {
            ivGroup.setImageResource(C8207R.drawable.icon_recent_receiver_person40);
            return;
        }
        if (type == 2) {
            ivGroup.setImageResource(C8207R.drawable.icon_recent_receiver_group40);
            return;
        }
        if (type == 6) {
            ivGroup.setImageResource(C8207R.drawable.icon_recent_receiver_chatgroup40);
        } else if (type == 4) {
            ivGroup.setImageResource(C8207R.drawable.icon_recent_receiver_clazz40);
        } else {
            ivGroup.setImageResource(C8207R.drawable.icon_recent_receiver_structure40);
        }
    }

    /* renamed from: d */
    public final void m74798d(C19018e viewHolder) {
        float f11 = viewHolder.f69634d.getVisibility() == 0 ? 37 : 1;
        viewHolder.f69632b.setPadding(0, 0, (int) C6514d.m23592a(this.f69624c, f11), 0);
        ((ViewGroup.MarginLayoutParams) viewHolder.f69633c.getLayoutParams()).leftMargin = (int) (-C6514d.m23592a(this.f69624c, f11));
    }

    /* renamed from: e */
    public final void m74799e(ConversationAvatar2 ivGroup, List<NoticeRecentReceiverInfo> recentReceivers) {
        NoticeRecentReceiverInfo noticeRecentReceiverInfo;
        if (ivGroup != null) {
            boolean z11 = true;
            if (C33960f.m137131g(recentReceivers) || (noticeRecentReceiverInfo = recentReceivers.get(0)) == null) {
                return;
            }
            int type = noticeRecentReceiverInfo.getType();
            if (type == 1 || type == 2 || type == 6 || type == 4) {
                int i11 = 1;
                while (true) {
                    if (i11 >= recentReceivers.size()) {
                        break;
                    }
                    if (type != recentReceivers.get(i11).getType()) {
                        z11 = false;
                        break;
                    }
                    i11++;
                }
                m74797c(ivGroup, type, z11);
                return;
            }
            for (int i12 = 1; i12 < recentReceivers.size(); i12++) {
                int type2 = recentReceivers.get(i12).getType();
                if (type2 == 1 || type2 == 2 || type2 == 6 || type2 == 4) {
                    z11 = false;
                    break;
                }
            }
            m74797c(ivGroup, type, z11);
        }
    }

    /* renamed from: f */
    public final void m74800f(C19018e viewHolder, NotifyHistory history) {
        List<NoticeRecentReceiverInfo> list;
        if (history == null || TextUtils.isEmpty(history.getReceiverJson())) {
            return;
        }
        try {
            list = (List) C40262a.m163449b(history.getReceiverJson(), new C19014a().m2969g());
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22908e("setRecentReceiverUI", "setRecentReceiverUI", e11);
            list = null;
        }
        if (C33960f.m137131g(list)) {
            return;
        }
        viewHolder.f69638h.setVisibility(0);
        viewHolder.f69631a.setVisibility(0);
        viewHolder.f69634d.setVisibility(history.getTop() == 1 ? 0 : 8);
        m74798d(viewHolder);
        if (list.size() == 1) {
            NoticeRecentReceiverInfo noticeRecentReceiverInfo = list.get(0);
            if (noticeRecentReceiverInfo == null) {
                return;
            }
            int type = noticeRecentReceiverInfo.getType();
            String name = noticeRecentReceiverInfo.getName();
            if (type == 1) {
                String strM74968c = C19065e.m74966a().m74968c(noticeRecentReceiverInfo.getId());
                if (!TextUtils.isEmpty(strM74968c)) {
                    name = strM74968c;
                }
            }
            if (!TextUtils.isEmpty(name)) {
                viewHolder.f69632b.setText(name);
            }
            C6784m.m24778n(viewHolder.f69635e, 0);
            if (type == 1) {
                if (C33960f.m137131g(noticeRecentReceiverInfo.getPic())) {
                    viewHolder.f69631a.setImageResource(C25727R.drawable.ic_group_head_item);
                } else {
                    viewHolder.f69631a.setImage(noticeRecentReceiverInfo.getPic().get(0));
                }
                viewHolder.f69631a.setVisibility(0);
                viewHolder.f69635e.setTextColor(Color.parseColor("#999999"));
                viewHolder.f69635e.setText(C8207R.string.forward_personal);
            } else if (type == 2) {
                if (C33960f.m137131g(noticeRecentReceiverInfo.getPic())) {
                    viewHolder.f69631a.setImageResource(C25727R.drawable.ic_group_head_item);
                } else {
                    viewHolder.f69631a.setImage(noticeRecentReceiverInfo.getPic().get(0));
                }
                viewHolder.f69631a.setVisibility(0);
                viewHolder.f69635e.setTextColor(Color.parseColor("#999999"));
                viewHolder.f69635e.setText("小组");
            } else if (type == 3 || type == 14 || type == 16 || type == 15 || type == 17 || type == 18) {
                viewHolder.f69638h.setVisibility(0);
                viewHolder.f69631a.setImageResource(C8207R.drawable.icon_recent_receiver_structure40);
                viewHolder.f69631a.setVisibility(0);
                if (type == 3 || type == 16 || type == 15) {
                    viewHolder.f69635e.setTextColor(Color.parseColor("#999999"));
                    if (type == 3 || type == 16) {
                        viewHolder.f69635e.setText(TextUtils.equals(noticeRecentReceiverInfo.getFunDept(), "1") ? "职能部门" : "部门");
                    } else {
                        viewHolder.f69635e.setText("部门");
                    }
                } else {
                    viewHolder.f69635e.setTextColor(Color.parseColor("#999999"));
                    viewHolder.f69635e.setText("单位");
                }
            } else if (type == 6) {
                if (C33960f.m137131g(noticeRecentReceiverInfo.getPic())) {
                    viewHolder.f69631a.setImageResource(C25727R.drawable.ic_group_head_item);
                } else {
                    viewHolder.f69631a.setImage(noticeRecentReceiverInfo.getPic());
                }
                viewHolder.f69631a.setVisibility(0);
                viewHolder.f69635e.setTextColor(Color.parseColor("#999999"));
                viewHolder.f69635e.setText("群聊");
            } else if (type == 4) {
                viewHolder.f69638h.setVisibility(0);
                viewHolder.f69631a.setImageResource(C8207R.drawable.icon_recent_receiver_clazz40);
                viewHolder.f69631a.setVisibility(0);
                viewHolder.f69635e.setTextColor(Color.parseColor("#999999"));
                viewHolder.f69635e.setText("班级");
            } else if (type == 19 || type == 20) {
                viewHolder.f69638h.setVisibility(0);
                viewHolder.f69631a.setImage(noticeRecentReceiverInfo.getPic());
                viewHolder.f69631a.setVisibility(0);
                viewHolder.f69635e.setTextColor(Color.parseColor("#999999"));
                if (type == 19) {
                    viewHolder.f69635e.setText(C8207R.string.notice_history_tag_role_group);
                } else {
                    viewHolder.f69635e.setText(C8207R.string.notice_history_tag_role);
                }
            } else {
                viewHolder.f69638h.setVisibility(0);
                viewHolder.f69631a.setImage(noticeRecentReceiverInfo.getPic());
                viewHolder.f69631a.setVisibility(0);
                C6784m.m24778n(viewHolder.f69635e, 8);
            }
        } else {
            m74799e(viewHolder.f69631a, list);
            viewHolder.f69631a.setVisibility(0);
            StringBuilder sb2 = new StringBuilder();
            for (NoticeRecentReceiverInfo noticeRecentReceiverInfo2 : list) {
                String name2 = noticeRecentReceiverInfo2.getName();
                if (noticeRecentReceiverInfo2.getType() == 1) {
                    String strM74968c2 = C19065e.m74966a().m74968c(noticeRecentReceiverInfo2.getId());
                    if (!TextUtils.isEmpty(strM74968c2)) {
                        name2 = strM74968c2;
                    }
                }
                if (!TextUtils.isEmpty(name2)) {
                    sb2.append(name2);
                    sb2.append("、");
                }
            }
            if (!TextUtils.isEmpty(sb2) && sb2.length() > 0) {
                viewHolder.f69632b.setText(sb2.substring(0, sb2.length() - 1));
            }
            C6784m.m24778n(viewHolder.f69635e, 8);
        }
        if (C22002o.m87784a().m87790f(this.f69624c)) {
            viewHolder.f69631a.setCoverResource(C25727R.drawable.bg_conversation_head_round_night);
        } else {
            viewHolder.f69631a.setCoverResource(C8207R.drawable.bg_conversation_head_round_new);
        }
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List list = this.f69622a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        List list = this.f69622a;
        if (list == null) {
            return null;
        }
        return list.get(position);
    }

    public NotifyHistoryAdapter(Context context, List allHistories, InterfaceC19017d onStickListener) {
        this.f69624c = context;
        this.f69622a = allHistories;
        this.f69623b = LayoutInflater.from(context);
        this.f69625d = onStickListener;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int position) {
        Object item = getItem(position);
        if (item instanceof String) {
            return ItemType.TYPE_TAG.ordinal();
        }
        if (item instanceof NotifyHistory) {
            return ItemType.TYPE_ITEM.ordinal();
        }
        return -1;
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        C19018e c19018e;
        int itemViewType = getItemViewType(position);
        if (itemViewType == ItemType.TYPE_TAG.ordinal()) {
            View viewInflate = this.f69623b.inflate(C8207R.layout.item_notice_history_tag, parent, false);
            ((TextView) viewInflate.findViewById(C8207R.id.tv_tag)).setText((String) getItem(position));
            return viewInflate;
        }
        if (itemViewType == ItemType.TYPE_ITEM.ordinal()) {
            if (convertView == null) {
                convertView = this.f69623b.inflate(C8207R.layout.item_notify_history, parent, false);
                c19018e = new C19018e();
                c19018e.f69638h = (ViewGroup) convertView.findViewById(C8207R.id.flIcon);
                c19018e.f69631a = (ConversationAvatar2) convertView.findViewById(C8207R.id.ivGroup);
                c19018e.f69632b = (TextView) convertView.findViewById(C8207R.id.tvHistory);
                c19018e.f69634d = (TextView) convertView.findViewById(C8207R.id.tv_commonly_used);
                c19018e.f69633c = convertView.findViewById(C8207R.id.llTopTag);
                c19018e.f69635e = (TextView) convertView.findViewById(C8207R.id.tvTag);
                c19018e.f69636f = (TextView) convertView.findViewById(C8207R.id.tvStick);
                c19018e.f69637g = (TextView) convertView.findViewById(C8207R.id.tvDelete);
                convertView.setTag(c19018e);
            } else {
                c19018e = (C19018e) convertView.getTag();
            }
            NotifyHistory notifyHistory = (NotifyHistory) getItem(position);
            m74800f(c19018e, notifyHistory);
            m74796b(c19018e, notifyHistory);
        }
        return convertView;
    }
}
