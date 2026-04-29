package com.chaoxing.mobile.notify.p239ui;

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
import com.chaoxing.mobile.fanya.view.WheelView;
import com.chaoxing.mobile.notify.NoticeInfo;
import com.chaoxing.mobile.notify.bean.Folders;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class MoveNoticeFolderAdapter extends RecyclerView.Adapter {

    /* renamed from: a */
    public Context f70266a;

    /* renamed from: b */
    public List<Folders> f70267b;

    /* renamed from: c */
    public InterfaceC19206b f70268c;

    /* renamed from: d */
    public Folders f70269d;

    /* renamed from: e */
    public NoticeInfo f70270e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class ViewHolder extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public ImageView f70271a;

        /* renamed from: b */
        public TextView f70272b;

        /* renamed from: c */
        public TextView f70273c;

        public ViewHolder(View itemView) {
            super(itemView);
            this.f70271a = (ImageView) itemView.findViewById(C8207R.id.iv_icon);
            this.f70272b = (TextView) itemView.findViewById(C8207R.id.tv_top);
            this.f70273c = (TextView) itemView.findViewById(C8207R.id.tvName);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.MoveNoticeFolderAdapter$a */
    public class ViewOnClickListenerC19205a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Folders f70275a;

        public ViewOnClickListenerC19205a(final Folders val$folder) {
            this.f70275a = val$folder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (MoveNoticeFolderAdapter.this.f70268c != null) {
                MoveNoticeFolderAdapter.this.f70268c.mo75653M1(this.f70275a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.MoveNoticeFolderAdapter$b */
    public interface InterfaceC19206b {
        /* renamed from: M1 */
        void mo75653M1(Folders folders);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<Folders> list = this.f70267b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* renamed from: o */
    public void m75658o(InterfaceC19206b itemListener) {
        this.f70268c = itemListener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new ViewHolder(LayoutInflater.from(this.f70266a).inflate(C8207R.layout.item_move_noticefolder, parent, false));
    }

    /* renamed from: p */
    public void m75659p(Folders folders) {
        this.f70269d = folders;
    }

    /* renamed from: q */
    public void m75660q(NoticeInfo noticeInfo) {
        this.f70270e = noticeInfo;
    }

    public MoveNoticeFolderAdapter(Context context, List<Folders> dataList) {
        this.f70266a = context;
        this.f70267b = dataList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        ViewHolder viewHolder = (ViewHolder) holder;
        Folders folders = this.f70267b.get(position);
        if (folders != null) {
            viewHolder.f70273c.setText(folders.getFolderName());
            viewHolder.f70271a.setVisibility(0);
            if (folders.getTop() == 1) {
                viewHolder.f70272b.setVisibility(0);
            } else {
                viewHolder.f70272b.setVisibility(8);
            }
            Folders folders2 = this.f70269d;
            if (folders2 != null && folders2.getId() == folders.getId()) {
                viewHolder.f70273c.setTextColor(Color.parseColor(WheelView.f45510x));
                viewHolder.itemView.setOnClickListener(null);
                return;
            }
            NoticeInfo noticeInfo = this.f70270e;
            if (noticeInfo != null && noticeInfo.getFolderId() == folders.getId()) {
                viewHolder.f70273c.setTextColor(Color.parseColor(WheelView.f45510x));
                viewHolder.itemView.setOnClickListener(null);
            } else {
                viewHolder.f70273c.setTextColor(Color.parseColor("#333333"));
                viewHolder.itemView.setOnClickListener(new ViewOnClickListenerC19205a(folders));
            }
        }
    }
}
