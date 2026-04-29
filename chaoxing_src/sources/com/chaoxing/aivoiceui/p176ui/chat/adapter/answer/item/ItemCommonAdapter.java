package com.chaoxing.aivoiceui.p176ui.chat.adapter.answer.item;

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
import com.chaoxing.aicore.persistent.notice.p175db.model.AiNoticeCache;
import com.chaoxing.aicore.xuegong.model.StudentAffairsRobot;
import com.chaoxing.aivoiceui.C5421R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.List;
import p363u5.AbstractC7384m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class ItemCommonAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: d */
    public static final String f16289d = "tag_resource";

    /* renamed from: a */
    public final List<Object> f16290a = new ArrayList();

    /* renamed from: b */
    public String f16291b;

    /* renamed from: c */
    public AbstractC7384m f16292c;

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

    public Object getItem(int i9) {
        return this.f16290a.get(i9);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f16290a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i9) {
        Object obj = this.f16290a.get(i9);
        return obj instanceof AiCmdData ? ItemType.cmd.ordinal() : obj instanceof AiData.MenuItem ? ItemType.menu.ordinal() : obj instanceof AiLocalResource ? TextUtils.equals(this.f16291b, f16289d) ? ItemType.resource.ordinal() : ItemType.local_resource.ordinal() : obj instanceof AiData.MicroApp ? ItemType.micro_app.ordinal() : obj instanceof AiIntentData ? ItemType.intent.ordinal() : obj instanceof AiGuideQuestion ? ItemType.prologue.ordinal() : obj instanceof AiAgentImage ? ItemType.image_gallery.ordinal() : obj instanceof AiNoticeCache ? ItemType.notify.ordinal() : obj instanceof StudentAffairsRobot ? ItemType.prologue_robots.ordinal() : obj instanceof FindAgent ? ItemType.prologue_agents.ordinal() : ItemType.cmd.ordinal();
    }

    /* renamed from: n */
    public void m17795n(List<Object> list) {
        this.f16290a.clear();
        this.f16290a.addAll(list);
        notifyDataSetChanged();
    }

    /* renamed from: o */
    public void m17796o(AbstractC7384m abstractC7384m) {
        this.f16292c = abstractC7384m;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i9) {
        return i9 == ItemType.menu.ordinal() ? new MenuItemViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(C5421R.layout.cxai_item_answer_menu_content, viewGroup, false)) : i9 == ItemType.local_resource.ordinal() ? new LocalItemViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(C5421R.layout.cxai_item_answer_local_content, viewGroup, false)) : i9 == ItemType.micro_app.ordinal() ? new MicroAppItemViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(C5421R.layout.cxai_item_answer_micro_app_content, viewGroup, false)) : i9 == ItemType.intent.ordinal() ? new IntentItemViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(C5421R.layout.cxai_item_answer_intent_content, viewGroup, false)) : i9 == ItemType.resource.ordinal() ? new ResourceItemViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(C5421R.layout.cxai_item_answer_resource_content, viewGroup, false)) : i9 == ItemType.prologue.ordinal() ? new PrologueItemViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(C5421R.layout.cxai_item_answer_prologue_content, viewGroup, false)) : i9 == ItemType.image_gallery.ordinal() ? new ImageGalleryItemViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(C5421R.layout.cxai_item_answer_image_gallery, viewGroup, false)) : i9 == ItemType.notify.ordinal() ? new NotifyItemViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(C5421R.layout.cxai_item_answer_notify_content, viewGroup, false)) : i9 == ItemType.prologue_robots.ordinal() ? new PrologueRobotItemViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(C5421R.layout.cxai_item_answer_prologue_robot, viewGroup, false)) : i9 == ItemType.prologue_agents.ordinal() ? new PrologueAgentItemViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(C5421R.layout.cxai_item_answer_prologue_agent, viewGroup, false)) : new CmdItemViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(C5421R.layout.cxai_item_answer_cmd_content, viewGroup, false));
    }

    /* renamed from: p */
    public void m17797p(String str) {
        this.f16291b = str;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i9) throws NoSuchAlgorithmException {
        NBSActionInstrumentation.setRowTagForList(viewHolder, i9);
        Object obj = this.f16290a.get(i9);
        if (viewHolder instanceof ItemBaseViewHolder) {
            ((ItemBaseViewHolder) viewHolder).m17794l(this.f16292c);
        }
        if (viewHolder instanceof CmdItemViewHolder) {
            ((CmdItemViewHolder) viewHolder).mo17779j((AiCmdData) obj);
            return;
        }
        if (viewHolder instanceof LocalItemViewHolder) {
            ((LocalItemViewHolder) viewHolder).mo17779j((AiLocalResource) obj);
            return;
        }
        if (viewHolder instanceof MenuItemViewHolder) {
            ((MenuItemViewHolder) viewHolder).mo17779j((AiData.MenuItem) obj);
            return;
        }
        if (viewHolder instanceof MicroAppItemViewHolder) {
            ((MicroAppItemViewHolder) viewHolder).mo17779j((AiData.MicroApp) obj);
            return;
        }
        if (viewHolder instanceof IntentItemViewHolder) {
            ((IntentItemViewHolder) viewHolder).mo17779j((AiIntentData) obj);
            return;
        }
        if (viewHolder instanceof ResourceItemViewHolder) {
            ((ResourceItemViewHolder) viewHolder).mo17779j((AiLocalResource) obj);
            return;
        }
        if (viewHolder instanceof PrologueItemViewHolder) {
            ((PrologueItemViewHolder) viewHolder).mo17779j((AiGuideQuestion) obj);
            return;
        }
        if (viewHolder instanceof ImageGalleryItemViewHolder) {
            ((ImageGalleryItemViewHolder) viewHolder).mo17779j((AiAgentImage) obj);
            return;
        }
        if (viewHolder instanceof NotifyItemViewHolder) {
            ((NotifyItemViewHolder) viewHolder).mo17779j((AiNoticeCache) obj);
        } else if (viewHolder instanceof PrologueRobotItemViewHolder) {
            ((PrologueRobotItemViewHolder) viewHolder).mo17779j((StudentAffairsRobot) obj);
        } else if (viewHolder instanceof PrologueAgentItemViewHolder) {
            ((PrologueAgentItemViewHolder) viewHolder).mo17779j((FindAgent) obj);
        }
    }
}
