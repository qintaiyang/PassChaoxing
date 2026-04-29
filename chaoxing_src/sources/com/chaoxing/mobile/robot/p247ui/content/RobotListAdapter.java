package com.chaoxing.mobile.robot.p247ui.content;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.robot.bean.ContentEntity;
import com.chaoxing.mobile.robot.bean.LinkEntity;
import com.chaoxing.mobile.robot.bean.RowEntity;
import com.chaoxing.mobile.robot.p247ui.C21817i;
import com.chaoxing.mobile.robot.p247ui.widget.RobotExpandCollapseView;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;
import p1090xl.C41428a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class RobotListAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: c */
    public static final int f80379c = 0;

    /* renamed from: d */
    public static final int f80380d = 1;

    /* renamed from: a */
    public final Context f80381a;

    /* renamed from: b */
    public final List<ContentEntity> f80382b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.robot.ui.content.RobotListAdapter$a */
    public class ViewOnClickListenerC21808a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ContentEntity f80383a;

        public ViewOnClickListenerC21808a(final ContentEntity val$entity) {
            this.f80383a = val$entity;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C41428a.m167732a(RobotListAdapter.this.f80381a, this.f80383a.getContentUrl());
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.robot.ui.content.RobotListAdapter$b */
    public class C21809b extends ClickableSpan {

        /* renamed from: a */
        public final /* synthetic */ String f80385a;

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(@NonNull TextPaint ds2) {
            ds2.setUnderlineText(false);
        }

        public C21809b(final String val$url) {
            this.f80385a = val$url;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(@NonNull View widget) {
            NBSActionInstrumentation.onClickEventEnter(widget);
            C41428a.m167732a(RobotListAdapter.this.f80381a, this.f80385a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.robot.ui.content.RobotListAdapter$c */
    public static class C21810c extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public View f80387a;

        /* renamed from: b */
        public ImageView f80388b;

        /* renamed from: c */
        public RobotExpandCollapseView f80389c;

        /* renamed from: d */
        public TextView f80390d;

        public C21810c(View itemView) {
            super(itemView);
            this.f80387a = itemView;
            this.f80388b = (ImageView) itemView.findViewById(C8207R.id.cover);
            this.f80389c = (RobotExpandCollapseView) itemView.findViewById(C8207R.id.expand_collapse_view);
            this.f80390d = (TextView) itemView.findViewById(C8207R.id.hint);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.robot.ui.content.RobotListAdapter$d */
    public static class C21811d extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f80391a;

        public C21811d(View itemView) {
            super(itemView);
            this.f80391a = (TextView) itemView.findViewById(C8207R.id.content);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return viewType == 1 ? new C21810c(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.item_robot_nouncard, parent, false)) : new C21811d(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.item_robot_text, parent, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<ContentEntity> list = this.f80382b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return C21817i.b.f80409b.equals(this.f80382b.get(position).getContentType()) ? 1 : 0;
    }

    /* renamed from: o */
    public final CharSequence m86229o(ContentEntity entity) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) entity.getContentTitle());
        List<RowEntity> contentSubList = entity.getContentSubList();
        if (contentSubList != null && contentSubList.size() > 0) {
            int size = contentSubList.size();
            for (int i11 = 0; i11 < size; i11++) {
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                spannableStringBuilder2.append((CharSequence) "\n");
                RowEntity rowEntity = contentSubList.get(i11);
                spannableStringBuilder2.append((CharSequence) rowEntity.getRowValue());
                List<LinkEntity> linkParameters = rowEntity.getLinkParameters();
                if (linkParameters != null) {
                    for (LinkEntity linkEntity : linkParameters) {
                        int linkIndex = linkEntity.getLinkIndex();
                        int linkLength = linkEntity.getLinkLength();
                        String linkUrl = linkEntity.getLinkUrl();
                        int i12 = linkIndex + 1;
                        int i13 = linkIndex + linkLength + 1;
                        spannableStringBuilder2.setSpan(new ForegroundColorSpan(this.f80381a.getResources().getColor(C8207R.color.chaoxing_blue)), i12, i13, 17);
                        spannableStringBuilder2.setSpan(new C21809b(linkUrl), i12, i13, 17);
                    }
                }
                spannableStringBuilder.append((CharSequence) spannableStringBuilder2).append((CharSequence) "\n");
            }
        }
        return spannableStringBuilder;
    }

    public RobotListAdapter(Context context, List<ContentEntity> datas) {
        this.f80381a = context;
        this.f80382b = datas;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        ContentEntity contentEntity = this.f80382b.get(position);
        if (holder instanceof C21811d) {
            C21811d c21811d = (C21811d) holder;
            c21811d.f80391a.setText(m86229o(contentEntity));
            c21811d.f80391a.setMovementMethod(LinkMovementMethod.getInstance());
            return;
        }
        if (holder instanceof C21810c) {
            C21810c c21810c = (C21810c) holder;
            String contentImgUrl = contentEntity.getContentImgUrl();
            if (TextUtils.isEmpty(contentImgUrl)) {
                c21810c.f80388b.setVisibility(8);
            } else {
                c21810c.f80388b.setVisibility(0);
                C26119y.m106942q(this.f80381a, contentImgUrl, c21810c.f80388b, C8207R.drawable.ic_default_image);
            }
            c21810c.f80389c.setContent(contentEntity.getContentTitle());
            String linkHint = contentEntity.getLinkHint();
            if (TextUtils.isEmpty(linkHint)) {
                c21810c.f80390d.setVisibility(8);
            } else {
                c21810c.f80390d.setText(linkHint);
                c21810c.f80390d.setVisibility(0);
            }
            c21810c.f80387a.setOnClickListener(new ViewOnClickListenerC21808a(contentEntity));
        }
    }
}
