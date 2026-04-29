package com.chaoxing.mobile.player.danmu;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.util.SmileUtils;
import com.chaoxing.mobile.live.C16605b;
import com.chaoxing.mobile.live.DanmakuModel;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;
import yt.C41763a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class VideoChatAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public Context f75827a;

    /* renamed from: b */
    public List<DanmakuModel> f75828b;

    /* renamed from: c */
    public int f75829c = -1;

    /* renamed from: d */
    public InterfaceC20622c f75830d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.player.danmu.VideoChatAdapter$a */
    public class ViewOnClickListenerC20620a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f75831a;

        /* renamed from: b */
        public final /* synthetic */ DanmakuModel f75832b;

        public ViewOnClickListenerC20620a(final int val$position, final DanmakuModel val$message) {
            this.f75831a = val$position;
            this.f75832b = val$message;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            int i11 = VideoChatAdapter.this.f75829c;
            int i12 = this.f75831a;
            if (i11 != i12) {
                VideoChatAdapter.this.f75829c = i12;
                VideoChatAdapter.this.notifyDataSetChanged();
            } else if (VideoChatAdapter.this.f75830d != null) {
                VideoChatAdapter.this.f75830d.mo81625a(this.f75832b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.danmu.VideoChatAdapter$b */
    public class C20621b extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f75834a;

        /* renamed from: b */
        public TextView f75835b;

        /* renamed from: c */
        public TextView f75836c;

        /* renamed from: d */
        public ImageView f75837d;

        public C20621b(View itemView) {
            super(itemView);
            this.f75834a = (TextView) itemView.findViewById(C8207R.id.tvChatTime);
            this.f75835b = (TextView) itemView.findViewById(C8207R.id.tvName);
            this.f75836c = (TextView) itemView.findViewById(C8207R.id.tvChat);
            this.f75837d = (ImageView) itemView.findViewById(C8207R.id.ivSelect);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.danmu.VideoChatAdapter$c */
    public interface InterfaceC20622c {
        /* renamed from: a */
        void mo81625a(DanmakuModel danmuItem);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<DanmakuModel> list = this.f75828b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new C20621b(LayoutInflater.from(this.f75827a).inflate(C8207R.layout.item_video_chat, parent, false));
    }

    /* renamed from: q */
    public void m81619q(InterfaceC20622c itemClickListener) {
        this.f75830d = itemClickListener;
    }

    /* renamed from: r */
    public final void m81620r(String message, C20621b itemHolder) {
        String[] strArrSplit = message.split("：");
        if (strArrSplit.length == 2) {
            itemHolder.f75835b.setText(strArrSplit[0] + "：");
            message = strArrSplit[1];
        }
        if (C16605b.m64568e(message)) {
            itemHolder.f75836c.setText(C16605b.m64567d(this.f75827a, message));
        } else {
            itemHolder.f75836c.setText(SmileUtils.getSmiledText(this.f75827a, message));
        }
    }

    public VideoChatAdapter(Context context, List<DanmakuModel> messages) {
        this.f75827a = context;
        this.f75828b = messages;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        C20621b c20621b = (C20621b) holder;
        DanmakuModel danmakuModel = this.f75828b.get(position);
        int time = (int) danmakuModel.getTime();
        if (time < 0) {
            time = 0;
        }
        c20621b.f75834a.setText(C41763a.m168895u(time));
        m81620r(danmakuModel.getMessage().toString(), c20621b);
        c20621b.itemView.setBackgroundColor(-1);
        c20621b.f75837d.setVisibility(8);
        if (this.f75829c == position) {
            c20621b.itemView.setBackgroundColor(Color.parseColor("#F5F6FA"));
            c20621b.f75837d.setVisibility(0);
        }
        c20621b.itemView.setOnClickListener(new ViewOnClickListenerC20620a(position, danmakuModel));
    }
}
