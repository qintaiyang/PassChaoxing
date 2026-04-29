package com.chaoxing.aivoiceui.p209ui.chat.adapter.answer.item;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.aicore.data.AiAgentImage;
import com.chaoxing.aicore.data.AiCmdData;
import com.chaoxing.aicore.data.AiData;
import com.chaoxing.aicore.data.AiIntentData;
import com.chaoxing.aicore.data.AiLocalResource;
import com.chaoxing.aicore.find.bean.FindAgent;
import com.chaoxing.aicore.persistent.guide.AiGuideQuestion;
import com.chaoxing.aicore.persistent.notice.p208db.model.AiNoticeCache;
import com.chaoxing.aicore.xuegong.model.StudentAffairsRobot;
import com.chaoxing.aivoiceui.C5947R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.List;
import p978u5.AbstractC40454m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class ItemCommonAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: d */
    public static final String f18016d = "tag_resource";

    /* renamed from: a */
    public final List<Object> f18017a = new ArrayList();

    /* renamed from: b */
    public String f18018b;

    /* renamed from: c */
    public AbstractC40454m f18019c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum ItemType {
        cmd,
        menu,
        local_resource,
        micro_app,
        intent,
        resource,
        prologue,
        image_gallery,
        notify,
        prologue_robots,
        prologue_agents
    }

    public Object getItem(int i11) {
        return this.f18017a.get(i11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f18017a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i11) {
        Object obj = this.f18017a.get(i11);
        return obj instanceof AiCmdData ? ItemType.cmd.ordinal() : obj instanceof AiData.MenuItem ? ItemType.menu.ordinal() : obj instanceof AiLocalResource ? TextUtils.equals(this.f18018b, f18016d) ? ItemType.resource.ordinal() : ItemType.local_resource.ordinal() : obj instanceof AiData.MicroApp ? ItemType.micro_app.ordinal() : obj instanceof AiIntentData ? ItemType.intent.ordinal() : obj instanceof AiGuideQuestion ? ItemType.prologue.ordinal() : obj instanceof AiAgentImage ? ItemType.image_gallery.ordinal() : obj instanceof AiNoticeCache ? ItemType.notify.ordinal() : obj instanceof StudentAffairsRobot ? ItemType.prologue_robots.ordinal() : obj instanceof FindAgent ? ItemType.prologue_agents.ordinal() : ItemType.cmd.ordinal();
    }

    /* renamed from: n */
    public void m21046n(List<Object> list) {
        this.f18017a.clear();
        this.f18017a.addAll(list);
        notifyDataSetChanged();
    }

    /* renamed from: o */
    public void m21047o(AbstractC40454m abstractC40454m) {
        this.f18019c = abstractC40454m;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return i11 == ItemType.menu.ordinal() ? new MenuItemViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(C5947R.layout.cxai_item_answer_menu_content, viewGroup, false)) : i11 == ItemType.local_resource.ordinal() ? new LocalItemViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(C5947R.layout.cxai_item_answer_local_content, viewGroup, false)) : i11 == ItemType.micro_app.ordinal() ? new MicroAppItemViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(C5947R.layout.cxai_item_answer_micro_app_content, viewGroup, false)) : i11 == ItemType.intent.ordinal() ? new IntentItemViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(C5947R.layout.cxai_item_answer_intent_content, viewGroup, false)) : i11 == ItemType.resource.ordinal() ? new ResourceItemViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(C5947R.layout.cxai_item_answer_resource_content, viewGroup, false)) : i11 == ItemType.prologue.ordinal() ? new PrologueItemViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(C5947R.layout.cxai_item_answer_prologue_content, viewGroup, false)) : i11 == ItemType.image_gallery.ordinal() ? new ImageGalleryItemViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(C5947R.layout.cxai_item_answer_image_gallery, viewGroup, false)) : i11 == ItemType.notify.ordinal() ? new NotifyItemViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(C5947R.layout.cxai_item_answer_notify_content, viewGroup, false)) : i11 == ItemType.prologue_robots.ordinal() ? new PrologueRobotItemViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(C5947R.layout.cxai_item_answer_prologue_robot, viewGroup, false)) : i11 == ItemType.prologue_agents.ordinal() ? new PrologueAgentItemViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(C5947R.layout.cxai_item_answer_prologue_agent, viewGroup, false)) : new CmdItemViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(C5947R.layout.cxai_item_answer_cmd_content, viewGroup, false));
    }

    /* renamed from: p */
    public void m21048p(String str) {
        this.f18018b = str;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11) throws NoSuchAlgorithmException {
        NBSActionInstrumentation.setRowTagForList(viewHolder, i11);
        Object obj = this.f18017a.get(i11);
        if (viewHolder instanceof ItemBaseViewHolder) {
            ((ItemBaseViewHolder) viewHolder).m21045l(this.f18019c);
        }
        if (viewHolder instanceof CmdItemViewHolder) {
            ((CmdItemViewHolder) viewHolder).mo21030j((AiCmdData) obj);
            return;
        }
        if (viewHolder instanceof LocalItemViewHolder) {
            ((LocalItemViewHolder) viewHolder).mo21030j((AiLocalResource) obj);
            return;
        }
        if (viewHolder instanceof MenuItemViewHolder) {
            ((MenuItemViewHolder) viewHolder).mo21030j((AiData.MenuItem) obj);
            return;
        }
        if (viewHolder instanceof MicroAppItemViewHolder) {
            ((MicroAppItemViewHolder) viewHolder).mo21030j((AiData.MicroApp) obj);
            return;
        }
        if (viewHolder instanceof IntentItemViewHolder) {
            ((IntentItemViewHolder) viewHolder).mo21030j((AiIntentData) obj);
            return;
        }
        if (viewHolder instanceof ResourceItemViewHolder) {
            ((ResourceItemViewHolder) viewHolder).mo21030j((AiLocalResource) obj);
            return;
        }
        if (viewHolder instanceof PrologueItemViewHolder) {
            ((PrologueItemViewHolder) viewHolder).mo21030j((AiGuideQuestion) obj);
            return;
        }
        if (viewHolder instanceof ImageGalleryItemViewHolder) {
            ((ImageGalleryItemViewHolder) viewHolder).mo21030j((AiAgentImage) obj);
            return;
        }
        if (viewHolder instanceof NotifyItemViewHolder) {
            ((NotifyItemViewHolder) viewHolder).mo21030j((AiNoticeCache) obj);
        } else if (viewHolder instanceof PrologueRobotItemViewHolder) {
            ((PrologueRobotItemViewHolder) viewHolder).mo21030j((StudentAffairsRobot) obj);
        } else if (viewHolder instanceof PrologueAgentItemViewHolder) {
            ((PrologueAgentItemViewHolder) viewHolder).mo21030j((FindAgent) obj);
        }
    }
}
