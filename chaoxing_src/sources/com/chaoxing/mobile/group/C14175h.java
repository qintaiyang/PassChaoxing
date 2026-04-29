package com.chaoxing.mobile.group;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.ViewFlipper;
import ax.C2815a;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.ConversationInfo;
import com.chaoxing.mobile.chat.p217ui.C9861b3;
import com.chaoxing.mobile.chat.widget.ConversationAvatar2;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.dao.C17342n;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.ResourceClassBridge;
import com.chaoxing.mobile.settings.C22002o;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.CircleImageView;
import com.fanzhou.widget.ViewSwipeListItem;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;
import ie.C33961g;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.group.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C14175h extends ArrayAdapter<ForwardHistory> {

    /* renamed from: e */
    public static int f48714e = C8207R.layout.item_forward_history;

    /* renamed from: a */
    public LayoutInflater f48715a;

    /* renamed from: b */
    public Context f48716b;

    /* renamed from: c */
    public f f48717c;

    /* renamed from: d */
    public boolean f48718d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.h$a */
    public class a implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        public final /* synthetic */ ForwardHistory f48719a;

        /* renamed from: b */
        public final /* synthetic */ int f48720b;

        /* renamed from: c */
        public final /* synthetic */ g f48721c;

        public a(final ForwardHistory val$item, final int val$position, final g val$holder) {
            this.f48719a = val$item;
            this.f48720b = val$position;
            this.f48721c = val$holder;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean selected) {
            boolean zMo51395a;
            this.f48719a.selected = selected;
            if (C14175h.this.f48717c == null || (zMo51395a = C14175h.this.f48717c.mo51395a(this.f48719a, this.f48720b, selected))) {
                return;
            }
            this.f48721c.f48746q.setChecked(zMo51395a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.h$b */
    public class b extends C2815a<HashMap<String, CloudDiskFile1>> {
        public b() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.h$c */
    public class c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ForwardHistory f48724a;

        public c(final ForwardHistory val$history) {
            this.f48724a = val$history;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C14175h.this.f48717c.mo51396b(this.f48724a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.h$d */
    public class d implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ForwardHistory f48726a;

        public d(final ForwardHistory val$history) {
            this.f48726a = val$history;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C14175h.this.f48717c.mo51396b(this.f48726a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.h$e */
    public class e implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ForwardHistory f48728a;

        public e(final ForwardHistory val$history) {
            this.f48728a = val$history;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (C14175h.this.f48717c != null) {
                C14175h.this.f48717c.mo51397c(this.f48728a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.h$f */
    public interface f {
        /* renamed from: a */
        boolean mo51395a(ForwardHistory history, int position, boolean selected);

        /* renamed from: b */
        void mo51396b(ForwardHistory history);

        /* renamed from: c */
        void mo51397c(ForwardHistory history);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.h$g */
    public static class g {

        /* renamed from: a */
        public View f48730a;

        /* renamed from: b */
        public LinearLayout f48731b;

        /* renamed from: c */
        public ViewFlipper f48732c;

        /* renamed from: d */
        public ImageView f48733d;

        /* renamed from: e */
        public CircleImageView f48734e;

        /* renamed from: f */
        public ConversationAvatar2 f48735f;

        /* renamed from: g */
        public TextView f48736g;

        /* renamed from: h */
        public TextView f48737h;

        /* renamed from: i */
        public TextView f48738i;

        /* renamed from: j */
        public ImageView f48739j;

        /* renamed from: k */
        public LinearLayout f48740k;

        /* renamed from: l */
        public TextView f48741l;

        /* renamed from: m */
        public TextView f48742m;

        /* renamed from: n */
        public TextView f48743n;

        /* renamed from: o */
        public TextView f48744o;

        /* renamed from: p */
        public TextView f48745p;

        /* renamed from: q */
        public CheckBox f48746q;
    }

    /* renamed from: h */
    public final void m54642h(g holder) {
        holder.f48740k.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        int measuredWidth = holder.f48740k.getMeasuredWidth();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) holder.f48731b.getLayoutParams();
        marginLayoutParams.rightMargin = -measuredWidth;
        holder.f48731b.setLayoutParams(marginLayoutParams);
    }

    public C14175h(Context context, List<ForwardHistory> histories) {
        super(context, f48714e, histories);
        this.f48716b = context;
        this.f48715a = LayoutInflater.from(context);
    }

    /* renamed from: c */
    public final void m54637c(g holder, ForwardHistory item) {
        int measuredWidth;
        int measuredWidth2;
        int iM137143a;
        int iM137146d = C33961g.m137146d(this.f48716b) - C33961g.m137143a(this.f48716b, 80.0f);
        if (item.getTopSign() == 1) {
            holder.f48738i.measure(0, 0);
            measuredWidth = iM137146d - (holder.f48738i.getMeasuredWidth() + C33961g.m137143a(this.f48716b, 5.0f));
            holder.f48737h.measure(0, 0);
            measuredWidth2 = holder.f48737h.getMeasuredWidth();
            iM137143a = C33961g.m137143a(this.f48716b, 8.0f);
        } else {
            holder.f48744o.measure(0, 0);
            measuredWidth = iM137146d - (holder.f48744o.getMeasuredWidth() + C33961g.m137143a(this.f48716b, 10.0f));
            holder.f48737h.measure(0, 0);
            measuredWidth2 = holder.f48737h.getMeasuredWidth();
            iM137143a = C33961g.m137143a(this.f48716b, 8.0f);
        }
        holder.f48736g.setMaxWidth(measuredWidth - (measuredWidth2 + iM137143a));
    }

    /* renamed from: f */
    public void m54640f(boolean isMutSelect) {
        this.f48718d = isMutSelect;
    }

    /* renamed from: g */
    public void m54641g(f onItemOptionClickedListener) {
        this.f48717c = onItemOptionClickedListener;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        g gVar;
        if (convertView == null) {
            convertView = this.f48715a.inflate(f48714e, (ViewGroup) null);
            gVar = new g();
            gVar.f48731b = (LinearLayout) convertView.findViewById(C8207R.id.itemContainer);
            gVar.f48739j = (ImageView) convertView.findViewById(C8207R.id.iv_option);
            gVar.f48732c = (ViewFlipper) convertView.findViewById(C8207R.id.vf_avatar);
            gVar.f48733d = (ImageView) convertView.findViewById(C8207R.id.iv_avatar);
            gVar.f48734e = (CircleImageView) convertView.findViewById(C8207R.id.civ_avatar);
            gVar.f48735f = (ConversationAvatar2) convertView.findViewById(C8207R.id.ga_avatar);
            gVar.f48736g = (TextView) convertView.findViewById(C8207R.id.tvHistory);
            gVar.f48737h = (TextView) convertView.findViewById(C8207R.id.tvTag);
            gVar.f48738i = (TextView) convertView.findViewById(C8207R.id.tvTopTag);
            gVar.f48740k = (LinearLayout) convertView.findViewById(C8207R.id.options);
            gVar.f48741l = (TextView) convertView.findViewById(C8207R.id.tv_option);
            gVar.f48742m = (TextView) convertView.findViewById(C8207R.id.tv_option2);
            gVar.f48743n = (TextView) convertView.findViewById(C8207R.id.tv_self);
            gVar.f48744o = (TextView) convertView.findViewById(C8207R.id.tvTop);
            gVar.f48745p = (TextView) convertView.findViewById(C8207R.id.tvDesc);
            gVar.f48746q = (CheckBox) convertView.findViewById(C8207R.id.cb_select);
            convertView.setTag(gVar);
        } else {
            gVar = (g) convertView.getTag();
        }
        gVar.f48743n.setVisibility(8);
        gVar.f48745p.setVisibility(8);
        ForwardHistory forwardHistory = (ForwardHistory) getItem(position);
        m54636b(forwardHistory);
        m54638d(gVar, forwardHistory);
        m54639e(gVar, forwardHistory);
        m54645k(gVar, forwardHistory);
        m54643i(gVar, forwardHistory);
        m54637c(gVar, forwardHistory);
        m54644j(gVar, forwardHistory, position);
        return convertView;
    }

    /* renamed from: i */
    public final void m54643i(g holder, final ForwardHistory history) {
        holder.f48744o.setOnClickListener(new c(history));
        if (history.getTopSign() == 1) {
            holder.f48738i.setVisibility(0);
            holder.f48744o.setVisibility(8);
            holder.f48741l.setText(C8207R.string.record_cancelUse);
            holder.f48741l.setBackgroundResource(C8207R.color.color_commen_edit);
            holder.f48741l.setOnClickListener(new d(history));
            holder.f48741l.setVisibility(0);
        } else {
            holder.f48738i.setVisibility(8);
            holder.f48744o.setVisibility(0);
            holder.f48741l.setVisibility(8);
        }
        holder.f48742m.setText(C8207R.string.record_del);
        holder.f48742m.setBackgroundResource(C8207R.color.color_commen_del);
        holder.f48742m.setOnClickListener(new e(history));
        holder.f48742m.setVisibility(0);
        View view = holder.f48730a;
        if (view instanceof ViewSwipeListItem) {
            ((ViewSwipeListItem) view).setSlideable(true);
        }
        m54642h(holder);
    }

    /* renamed from: j */
    public final void m54644j(g holder, ForwardHistory item, int position) {
        holder.f48746q.setOnCheckedChangeListener(null);
        if (!this.f48718d) {
            holder.f48746q.setVisibility(8);
            holder.f48746q.setChecked(false);
            holder.f48746q.setEnabled(false);
            return;
        }
        holder.f48746q.setVisibility(0);
        if (item.getTargetType() != 3) {
            holder.f48746q.setChecked(false);
            holder.f48746q.setEnabled(false);
        } else {
            holder.f48746q.setChecked(item.selected);
            holder.f48746q.setEnabled(true);
            holder.f48746q.setOnCheckedChangeListener(new a(item, position, holder));
        }
    }

    /* renamed from: l */
    public final boolean m54646l(CloudDiskFile1 folder) {
        if (!TextUtils.equals(CloudDiskFile1.FOLDER_TYPE.RES_TYPE_YUNPAN_SHARED_RWFOLDER.name(), folder.getRestype())) {
            return false;
        }
        if (folder.getShareInfo() == null || C33960f.m137127c(folder.getShareInfo().getOwner())) {
            return true;
        }
        return Objects.equals(folder.getShareInfo().getOwner(), AccountManager.m97946E().m97969F().getPuid());
    }

    /* renamed from: b */
    public final void m54636b(ForwardHistory history) {
        int targetType = history.getTargetType();
        if (targetType != 1 && targetType != 5) {
            if (targetType == 2) {
                if (history.getNoteBook() == null) {
                    history.setNoteBook((NoteBook) C41243d.m166798a().m107935r(history.getJson(), NoteBook.class));
                    return;
                }
                return;
            }
            if (targetType == 3) {
                if (history.getConversationInfo() == null) {
                    history.setConversationInfo(ConversationInfo.fromJsonStr(history.getJson()));
                    return;
                }
                return;
            } else if (targetType == 4) {
                if (history.getFolder() == null) {
                    history.setFolder((Resource) C41243d.m166798a().m107935r(history.getJson(), Resource.class));
                    return;
                }
                return;
            } else {
                if (targetType == 6 && history.getChooseFolder() == null) {
                    HashMap map = (HashMap) C41243d.m166798a().m107936s(history.getJson(), new b().m2969g());
                    history.setChooseFolder((CloudDiskFile1) map.get("chooseFolder"));
                    history.setRootFolder((CloudDiskFile1) map.get("rootFolder"));
                    return;
                }
                return;
            }
        }
        if (history.getGroup() == null) {
            history.setGroup((Group) C41243d.m166798a().m107935r(history.getJson(), Group.class));
        }
    }

    /* renamed from: d */
    public final void m54638d(g holder, ForwardHistory history) {
        if (C22002o.m87784a().m87790f(this.f48716b)) {
            holder.f48735f.setCoverResource(C25727R.drawable.bg_conversation_head_round_night);
        } else {
            holder.f48735f.setCoverResource(C8207R.drawable.bg_conversation_head_round_new);
        }
        int targetType = history.getTargetType();
        if (targetType != 1 && targetType != 5) {
            if (targetType == 2) {
                NoteBook noteBook = history.getNoteBook();
                if ((noteBook != null && noteBook.getCategory() == 5) || (noteBook.getParent() != null && noteBook.getParent().getCategory() == 5)) {
                    String logo = noteBook.getLogo();
                    if (noteBook.getParent() != null && noteBook.getParent().getCategory() == 5) {
                        logo = noteBook.getParent().getLogo();
                    }
                    if (TextUtils.isEmpty(logo)) {
                        holder.f48733d.setImageResource(C8207R.drawable.icon_note_heji_default_logo);
                    } else {
                        C26119y.m106942q(this.f48716b, logo, holder.f48733d, C8207R.drawable.icon_note_heji_default_logo);
                    }
                } else if (noteBook.getOpenedState() >= 1) {
                    holder.f48733d.setImageResource(C25727R.drawable.ic_cloud_share_folder);
                } else {
                    holder.f48733d.setImageResource(C25727R.drawable.ic_folder_private);
                }
                holder.f48732c.setDisplayedChild(0);
                return;
            }
            if (targetType == 3) {
                ConversationInfo conversationInfo = history.getConversationInfo();
                if (conversationInfo != null) {
                    if (conversationInfo.isGroupGroup()) {
                        C26119y.m106942q(this.f48716b, conversationInfo.getPic(), holder.f48734e, C8207R.drawable.icon_chat_group_group);
                        holder.f48732c.setDisplayedChild(1);
                        return;
                    }
                    if (conversationInfo.getListPic() != null) {
                        holder.f48735f.setImage(conversationInfo.getListPic());
                        if (C22002o.m87784a().m87790f(getContext())) {
                            holder.f48735f.setCoverResource(C25727R.drawable.bg_conversation_head_round_night);
                        } else {
                            holder.f48735f.setCoverResource(C8207R.drawable.bg_conversation_head_round_new);
                        }
                        holder.f48732c.setDisplayedChild(2);
                        return;
                    }
                    if (!TextUtils.isEmpty(conversationInfo.getPic())) {
                        C26119y.m106942q(this.f48716b, conversationInfo.getPic(), holder.f48734e, C25727R.drawable.icon_user_head_portrait);
                        holder.f48732c.setDisplayedChild(1);
                        return;
                    } else {
                        if (conversationInfo.getType() == 11) {
                            String title = conversationInfo.getTitle();
                            if (!TextUtils.isEmpty(title) && title.length() > 4) {
                                title = title.substring(0, 4);
                            }
                            holder.f48734e.setImageDrawable(new C9861b3(this.f48716b, title));
                            holder.f48732c.setDisplayedChild(1);
                            return;
                        }
                        holder.f48732c.setDisplayedChild(1);
                        return;
                    }
                }
                return;
            }
            if (targetType == 4) {
                if (ResourceClassBridge.m82692k(history.getFolder()).getShareType() == 2) {
                    holder.f48733d.setImageResource(C25727R.drawable.ic_folder_private);
                } else {
                    holder.f48733d.setImageResource(C25727R.drawable.ic_cloud_share_folder);
                }
                holder.f48732c.setDisplayedChild(0);
                return;
            }
            if (targetType == 6) {
                CloudDiskFile1 chooseFolder = history.getChooseFolder();
                if (TextUtils.equals("-1000", chooseFolder.getResid())) {
                    holder.f48733d.setImageResource(C25727R.drawable.ic_cloud_other_share_folder);
                } else if (m54646l(chooseFolder)) {
                    holder.f48733d.setImageResource(C25727R.drawable.ic_cloud_share_folder);
                } else {
                    holder.f48733d.setImageResource(C25727R.drawable.ic_folder_private);
                }
                holder.f48732c.setDisplayedChild(0);
                return;
            }
            holder.f48733d.setImageResource(C25727R.drawable.icon_user_head_portrait);
            holder.f48732c.setDisplayedChild(0);
            return;
        }
        Group group = history.getGroup();
        if (group.getLogo_img() == null) {
            holder.f48735f.setImage(group.getPhotoList());
        } else {
            holder.f48735f.setImage(group.getLogo_img().getLitimg());
        }
        if (group.getIsCreater() == 1) {
            holder.f48743n.setVisibility(0);
        } else {
            holder.f48743n.setVisibility(8);
        }
        holder.f48732c.setDisplayedChild(2);
    }

    /* renamed from: e */
    public final void m54639e(g viewHolder, ForwardHistory history) {
        int targetType = history.getTargetType();
        if (targetType != 1 && targetType != 5) {
            if (targetType == 2) {
                NoteBook parent = history.getNoteBook().getParent();
                if (parent != null && parent.getCategory() == 5) {
                    viewHolder.f48736g.setText(parent.getName());
                    if (TextUtils.isEmpty(parent.getAuthorName()) && !TextUtils.isEmpty(parent.getTag())) {
                        try {
                            parent.setAuthorName(new JSONObject(parent.getTag()).optString(C17342n.f61919C, ""));
                        } catch (JSONException e11) {
                            e11.printStackTrace();
                        }
                    }
                    String authorName = parent.getAuthorName();
                    if (!TextUtils.isEmpty(parent.getAuthorName())) {
                        authorName = parent.getAuthorName();
                    } else if (TextUtils.equals(history.getNoteBook().getCreaterPuid(), AccountManager.m97946E().m97969F().getPuid())) {
                        authorName = AccountManager.m97946E().m97969F().getName();
                    }
                    viewHolder.f48745p.setText(authorName);
                    viewHolder.f48745p.setVisibility(0);
                    return;
                }
                viewHolder.f48736g.setText(history.getNoteBook().getName());
                viewHolder.f48745p.setVisibility(8);
                return;
            }
            if (targetType == 3) {
                viewHolder.f48736g.setText(history.getConversationInfo().getTitle());
                return;
            } else if (targetType == 4) {
                viewHolder.f48736g.setText(ResourceClassBridge.m82692k(history.getFolder()).getFolderName());
                return;
            } else {
                if (targetType == 6) {
                    viewHolder.f48736g.setText(history.getChooseFolder().getName());
                    return;
                }
                return;
            }
        }
        viewHolder.f48736g.setText(history.getGroup().getName());
    }

    /* renamed from: k */
    public final void m54645k(g viewHolder, ForwardHistory history) {
        int targetType = history.getTargetType();
        if (targetType == 1) {
            viewHolder.f48737h.setText(this.f48716b.getString(C8207R.string.forward_groups));
            return;
        }
        if (targetType == 2) {
            if ((history.getNoteBook() != null && history.getNoteBook().getCategory() == 5) || (history.getNoteBook().getParent() != null && history.getNoteBook().getParent().getCategory() == 5)) {
                viewHolder.f48737h.setText(this.f48716b.getString(C8207R.string.cloud_category_special));
                return;
            } else {
                viewHolder.f48737h.setText(this.f48716b.getString(C8207R.string.forward_note));
                return;
            }
        }
        if (targetType == 3) {
            viewHolder.f48737h.setText(this.f48716b.getResources().getString(C8207R.string.message_communication));
            ConversationInfo conversationInfo = history.getConversationInfo();
            if (conversationInfo.getType() == 2) {
                viewHolder.f48737h.setText(this.f48716b.getString(C8207R.string.forward_groupchat));
                return;
            } else {
                if (conversationInfo.getType() == 11) {
                    viewHolder.f48737h.setText(this.f48716b.getString(C8207R.string.forward_coursechat));
                    return;
                }
                return;
            }
        }
        if (targetType == 4) {
            viewHolder.f48737h.setText(this.f48716b.getString(C8207R.string.forward_collections));
            return;
        }
        if (targetType == 5) {
            viewHolder.f48737h.setText(this.f48716b.getString(C8207R.string.forward_coursegroup));
        } else if (targetType == 6) {
            viewHolder.f48737h.setText(this.f48716b.getString(C8207R.string.mine_header_clond));
        } else {
            viewHolder.f48737h.setText("");
        }
    }
}
