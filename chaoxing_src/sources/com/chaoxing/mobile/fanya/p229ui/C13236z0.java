package com.chaoxing.mobile.fanya.p229ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.core.util.C6783l;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.util.C10025l;
import com.chaoxing.mobile.fanya.HomeworkInfo;
import com.chaoxing.mobile.group.widget.BadgeView;
import com.chaoxing.mobile.group.widget.GroupHead;
import com.fanzhou.image.loader.C25836a;
import com.fanzhou.widget.ViewSwipeListItem;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.fanya.ui.z0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C13236z0 extends BaseAdapter {

    /* renamed from: g */
    public static C25836a f45387g = C25836a.m105597h();

    /* renamed from: a */
    public final int f45388a;

    /* renamed from: b */
    public final int f45389b;

    /* renamed from: c */
    public final int f45390c;

    /* renamed from: d */
    public Context f45391d;

    /* renamed from: e */
    public List<HomeworkInfo> f45392e;

    /* renamed from: f */
    public a f45393f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.z0$a */
    public interface a {
        /* renamed from: i6 */
        void mo49690i6(HomeworkInfo info);

        /* renamed from: z8 */
        void mo49692z8(HomeworkInfo info);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.z0$b */
    public class b {

        /* renamed from: a */
        public LinearLayout f45394a;

        /* renamed from: b */
        public GroupHead f45395b;

        /* renamed from: c */
        public TextView f45396c;

        /* renamed from: d */
        public TextView f45397d;

        /* renamed from: e */
        public TextView f45398e;

        /* renamed from: f */
        public BadgeView f45399f;

        /* renamed from: g */
        public TextView f45400g;

        /* renamed from: h */
        public TextView f45401h;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.fanya.ui.z0$b$a */
        public class a implements View.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ HomeworkInfo f45403a;

            public a(final HomeworkInfo val$homeworkInfo) {
                this.f45403a = val$homeworkInfo;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                if (C13236z0.this.f45393f != null) {
                    C13236z0.this.f45393f.mo49692z8(this.f45403a);
                }
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.fanya.ui.z0$b$b, reason: collision with other inner class name */
        public class ViewOnClickListenerC42094b implements View.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ HomeworkInfo f45405a;

            public ViewOnClickListenerC42094b(final HomeworkInfo val$homeworkInfo) {
                this.f45405a = val$homeworkInfo;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                if (C13236z0.this.f45393f != null) {
                    C13236z0.this.f45393f.mo49690i6(this.f45405a);
                }
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        public b(View convertView) {
            this.f45394a = (LinearLayout) C6783l.m24761k(convertView, C8207R.id.itemContainer);
            this.f45395b = (GroupHead) C6783l.m24761k(convertView, C8207R.id.iv_icon);
            this.f45396c = (TextView) C6783l.m24761k(convertView, C8207R.id.tvName);
            this.f45397d = (TextView) C6783l.m24761k(convertView, C8207R.id.tvTime);
            this.f45398e = (TextView) C6783l.m24761k(convertView, C8207R.id.tvContent);
            this.f45400g = (TextView) C6783l.m24761k(convertView, C8207R.id.tv_remove_tip);
            this.f45401h = (TextView) C6783l.m24761k(convertView, C8207R.id.tv_delete_tip);
            BadgeView badgeView = new BadgeView(convertView.getContext());
            this.f45399f = badgeView;
            badgeView.setTargetView(this.f45395b);
        }

        /* renamed from: a */
        public void m50895a(final HomeworkInfo homeworkInfo, View convertView) {
            int i11;
            int i12;
            if (homeworkInfo.getStatus() != 0 && homeworkInfo.getStatus() != 1) {
                this.f45399f.setVisibility(8);
                this.f45400g.setVisibility(8);
                this.f45401h.setVisibility(0);
                i11 = C13236z0.this.f45388a * 2;
                i12 = C13236z0.this.f45390c * 2;
            } else {
                this.f45399f.setVisibility(0);
                this.f45399f.setText("");
                this.f45400g.setVisibility(0);
                this.f45401h.setVisibility(0);
                i11 = (C13236z0.this.f45388a * 2) + (C13236z0.this.f45389b * 2);
                i12 = C13236z0.this.f45390c * 6;
            }
            int i13 = i11 + i12;
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f45394a.getLayoutParams();
            marginLayoutParams.rightMargin = -i13;
            this.f45394a.setLayoutParams(marginLayoutParams);
            ((ViewSwipeListItem) convertView).setSlideable(true);
            this.f45397d.setText(C10025l.m38270c(homeworkInfo.getTaskcreatetime(), C13236z0.this.f45391d));
            this.f45396c.setText(homeworkInfo.getTitle());
            this.f45398e.setText("来自课程：" + homeworkInfo.getCoursename());
            this.f45395b.setUrl(homeworkInfo.getCoursecover());
            this.f45400g.setOnClickListener(new a(homeworkInfo));
            this.f45401h.setOnClickListener(new ViewOnClickListenerC42094b(homeworkInfo));
        }
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    @Override // android.widget.Adapter
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public HomeworkInfo getItem(int position) {
        return this.f45392e.get(position);
    }

    /* renamed from: g */
    public void m50894g(a removeTipListener) {
        this.f45393f = removeTipListener;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f45392e.size();
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        b bVar;
        if (convertView == null) {
            convertView = LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.homework_list_item, (ViewGroup) null);
            bVar = new b(convertView);
            convertView.setTag(bVar);
        } else {
            bVar = (b) convertView.getTag();
        }
        bVar.m50895a(getItem(position), convertView);
        return convertView;
    }

    public C13236z0(Context context, List<HomeworkInfo> list) {
        this.f45391d = context;
        this.f45392e = list;
        this.f45390c = (int) C6514d.m23595d(context, 16.0f);
        this.f45388a = (int) C6514d.m23592a(this.f45391d, 18.0f);
        this.f45389b = (int) C6514d.m23592a(this.f45391d, 12.0f);
    }
}
