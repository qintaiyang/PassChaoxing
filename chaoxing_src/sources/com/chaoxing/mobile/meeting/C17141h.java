package com.chaoxing.mobile.meeting;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.resource.flower.C21120c;
import com.chaoxing.mobile.resource.flower.StatisUserDataView;
import com.chaoxing.mobile.resource.flower.UserFlowerData;
import com.chaoxing.mobile.util.C22766f;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.CircleImageView;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.rongkecloud.multiVoice.RKCloudMeetingUserBean;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import p624he.C33627c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.meeting.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C17141h extends BaseAdapter {

    /* renamed from: g */
    public static int f61210g = C8207R.layout.item_meeting_member_manger;

    /* renamed from: a */
    public Context f61211a;

    /* renamed from: b */
    public MeetingUserManagerFragment f61212b;

    /* renamed from: c */
    public LayoutInflater f61213c;

    /* renamed from: e */
    public List<RKCloudMeetingUserBean> f61215e;

    /* renamed from: f */
    public int f61216f = 0;

    /* renamed from: d */
    public C21120c f61214d = C21120c.m83426a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.meeting.h$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ RKCloudMeetingUserBean val$item;
        final /* synthetic */ b val$mHandler;

        public a(final RKCloudMeetingUserBean val$item, final b val$mHandler) {
            this.val$item = val$item;
            this.val$mHandler = val$mHandler;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            String str = this.val$item.account;
            String strM135959g = null;
            try {
                strM135959g = C33627c.m135959g(C21883s.m86684Fd(null, str, str));
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            if (C26117w.m106867s(strM135959g)) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            Message messageObtain = Message.obtain();
            messageObtain.what = 0;
            messageObtain.obj = strM135959g;
            this.val$mHandler.sendMessage(messageObtain);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.meeting.h$b */
    public class b extends Handler {
        public static final int MSG_GET_NAME = 0;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        public c viewHolder;

        public b() {
        }

        public void setViewHolder(c viewHolder) {
            this.viewHolder = viewHolder;
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (msg.what == 0) {
                String str = (String) msg.obj;
                if (str != null && str.length() != 0) {
                    try {
                        JSONObject jSONObject = new JSONObject(new JSONObject(str).getString("msg"));
                        String string = jSONObject.getString("name");
                        String string2 = jSONObject.getString("schoolname");
                        String string3 = jSONObject.getString("pic");
                        String string4 = jSONObject.getString("uid");
                        if (!TextUtils.isEmpty(string)) {
                            this.viewHolder.f61219c.setText(string);
                        }
                        if (!TextUtils.isEmpty(string2)) {
                            this.viewHolder.f61221e.setText(string2);
                        } else {
                            this.viewHolder.f61221e.setText("未知单位");
                        }
                        if (!TextUtils.isEmpty(string3)) {
                            C26119y.m106942q(C17141h.this.f61211a, string3, this.viewHolder.f61218b, C25727R.drawable.icon_user_head_portrait);
                        }
                        C17141h.this.m66411e(this.viewHolder, string4);
                    } catch (JSONException e11) {
                        e11.printStackTrace();
                    }
                } else {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.meeting.h$c */
    public static class c {

        /* renamed from: a */
        public RelativeLayout f61217a;

        /* renamed from: b */
        public CircleImageView f61218b;

        /* renamed from: c */
        public TextView f61219c;

        /* renamed from: d */
        public TextView f61220d;

        /* renamed from: e */
        public TextView f61221e;

        /* renamed from: f */
        public LinearLayout f61222f;

        /* renamed from: g */
        public StatisUserDataView f61223g;

        /* renamed from: h */
        public View f61224h;
    }

    /* renamed from: d */
    public final int m66410d(View view) {
        view.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        return view.getMeasuredWidth();
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    @Override // android.widget.Adapter
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public RKCloudMeetingUserBean getItem(int position) {
        if (C22766f.m91330a(this.f61215e)) {
            return null;
        }
        return this.f61215e.get(position);
    }

    /* renamed from: f */
    public void m66412f(List<RKCloudMeetingUserBean> meetingUsers) {
        this.f61215e = meetingUsers;
        notifyDataSetChanged();
    }

    /* renamed from: g */
    public final void m66413g(c holder, UserFlowerData flowerData) {
        if (flowerData == null) {
            holder.f61223g.setVisibility(8);
            return;
        }
        if (holder.f61223g.m83334k(flowerData, AccountManager.m97946E().m97969F()) == 0) {
            holder.f61223g.setVisibility(8);
        } else {
            holder.f61223g.setVisibility(0);
        }
        holder.f61223g.setVisibility(8);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        if (C22766f.m91330a(this.f61215e)) {
            return 0;
        }
        return this.f61215e.size();
    }

    @Override // android.widget.Adapter
    public View getView(final int position, View convertView, ViewGroup parent) {
        c cVar;
        if (convertView == null) {
            convertView = this.f61213c.inflate(f61210g, (ViewGroup) null);
            cVar = new c();
            cVar.f61217a = (RelativeLayout) convertView.findViewById(C8207R.id.rlMember);
            cVar.f61218b = (CircleImageView) convertView.findViewById(C8207R.id.meeting_ivAvatar);
            cVar.f61219c = (TextView) convertView.findViewById(C8207R.id.meeting_tvMemberName);
            cVar.f61220d = (TextView) convertView.findViewById(C8207R.id.tv_meeting_member_category);
            cVar.f61221e = (TextView) convertView.findViewById(C8207R.id.meeting_tvUnit);
            cVar.f61222f = (LinearLayout) convertView.findViewById(C8207R.id.user_options);
            cVar.f61223g = (StatisUserDataView) convertView.findViewById(C8207R.id.meeting_statisDataView);
            cVar.f61224h = convertView.findViewById(C8207R.id.divler);
            convertView.setTag(cVar);
        } else {
            cVar = (c) convertView.getTag();
        }
        RKCloudMeetingUserBean item = getItem(position);
        cVar.f61220d.setVisibility(item.role == 1 ? 0 : 8);
        cVar.f61222f.setVisibility(item.role != 1 ? 0 : 8);
        b bVar = new b();
        bVar.setViewHolder(cVar);
        new Thread(new a(item, bVar)).start();
        return convertView;
    }

    /* renamed from: h */
    public final void m66414h(c holder) {
        if (((int) (((C6515e.m23597b(C6515e.m23600e(this.f61211a)).getWidth() - C6514d.m23592a(this.f61211a, 52.0f)) - C6514d.m23592a(this.f61211a, 42.0f)) - (C6514d.m23592a(this.f61211a, 15.0f) * 2.0f))) >= m66410d(holder.f61219c) + m66410d(holder.f61223g)) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(1, holder.f61219c.getId());
            layoutParams.addRule(15, holder.f61219c.getId());
            layoutParams.topMargin = 0;
            holder.f61223g.setLayoutParams(layoutParams);
            return;
        }
        holder.f61219c.setLayoutParams(new RelativeLayout.LayoutParams(-2, -2));
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(3, holder.f61219c.getId());
        layoutParams2.topMargin = -5;
        holder.f61223g.setLayoutParams(layoutParams2);
    }

    public C17141h(Context context, MeetingUserManagerFragment meetingUserManagerFragment, List<RKCloudMeetingUserBean> objects) {
        this.f61211a = context;
        this.f61212b = meetingUserManagerFragment;
        this.f61213c = LayoutInflater.from(context);
    }

    /* renamed from: e */
    public final void m66411e(c holder, String uid) {
    }
}
