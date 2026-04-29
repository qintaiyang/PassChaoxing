package com.chaoxing.mobile.resource.home;

import android.content.Context;
import android.graphics.Color;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.makeramen.roundedimageview.RoundedImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.resource.home.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C21223d extends BaseAdapter {

    /* renamed from: a */
    public Context f78006a;

    /* renamed from: b */
    public List<Group> f78007b;

    /* renamed from: c */
    public LayoutInflater f78008c;

    /* renamed from: d */
    public b f78009d;

    /* renamed from: e */
    public String f78010e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.home.d$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Group f78011a;

        public a(final Group val$item) {
            this.f78011a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            C21223d.this.f78009d.mo83536a0(this.f78011a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.home.d$b */
    public interface b {
        /* renamed from: a0 */
        void mo83536a0(Group group);
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.home.d$c */
    public static class c {

        /* renamed from: a */
        public RoundedImageView f78013a;

        /* renamed from: b */
        public TextView f78014b;

        /* renamed from: c */
        public TextView f78015c;

        /* renamed from: d */
        public TextView f78016d;

        public c(View convertView) {
            this.f78013a = (RoundedImageView) convertView.findViewById(C8207R.id.ga_avatar);
            this.f78014b = (TextView) convertView.findViewById(C8207R.id.tv_name);
            this.f78015c = (TextView) convertView.findViewById(C8207R.id.tv_content);
            this.f78016d = (TextView) convertView.findViewById(C8207R.id.tv_join);
        }
    }

    /* renamed from: b */
    public final void m83793b(TextView tv2, String name) {
        if (tv2 == null) {
            return;
        }
        if (C26117w.m106867s(this.f78010e)) {
            tv2.setText(name);
            return;
        }
        int iIndexOf = name.indexOf(this.f78010e);
        if (iIndexOf == -1) {
            tv2.setText(name);
            return;
        }
        SpannableString spannableString = new SpannableString(name);
        spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF0099FF")), iIndexOf, this.f78010e.length() + iIndexOf, 33);
        tv2.setText(spannableString);
    }

    /* renamed from: c */
    public void m83794c(String mKeyWorld) {
        this.f78010e = mKeyWorld;
    }

    /* renamed from: d */
    public void m83795d(b onOptionsClickedListener) {
        this.f78009d = onOptionsClickedListener;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f78007b.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        return this.f78007b.get(position);
    }

    public C21223d(Context context, List<Group> groupList) {
        this.f78006a = context;
        this.f78007b = groupList;
        this.f78008c = LayoutInflater.from(context);
    }

    /* renamed from: e */
    public final void m83796e(c holder, final Group item) {
        if (item.getLogo_img() != null) {
            C26119y.m106942q(this.f78006a, ImageUrlBuilder.m98169l(item.getLogo_img().getLitimg()).m98180k(120).m98171b(), holder.f78013a, C25727R.drawable.ic_group_head_item);
        }
        m83793b(holder.f78014b, item.getName());
        String createRealName = item.getCreateRealName();
        String str = "";
        if (createRealName == null) {
            createRealName = "";
        }
        if (item.isShowTopicCount() && item.isShowMemberCount()) {
            str = createRealName + ", " + item.getS_memCount2() + "人, " + item.getS_topicCount2() + "话题";
        } else if (item.isShowTopicCount() && !item.isShowMemberCount()) {
            str = createRealName + ", " + item.getS_topicCount2() + "话题";
        } else if (!item.isShowTopicCount() && item.isShowMemberCount()) {
            str = createRealName + ", " + item.getS_memCount2() + "人";
        }
        holder.f78015c.setText(str);
        if (item.getStatus_join() == 0) {
            holder.f78016d.setBackgroundResource(C8207R.drawable.btn_join);
            holder.f78016d.setOnClickListener(new a(item));
        } else {
            holder.f78016d.setBackgroundResource(C8207R.drawable.btn_joined);
            holder.f78016d.setOnClickListener(null);
        }
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        c cVar;
        Group group = (Group) getItem(position);
        if (convertView == null) {
            convertView = this.f78008c.inflate(C8207R.layout.item_recommend_group, parent, false);
            cVar = new c(convertView);
            convertView.setTag(cVar);
        } else {
            cVar = (c) convertView.getTag();
        }
        m83796e(cVar, group);
        return convertView;
    }
}
