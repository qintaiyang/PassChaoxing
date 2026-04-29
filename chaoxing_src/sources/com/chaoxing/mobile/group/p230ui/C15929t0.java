package com.chaoxing.mobile.group.p230ui;

import android.R;
import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.GroupMessage;
import com.chaoxing.mobile.resource.flower.StatisUserDataView;
import com.chaoxing.mobile.resource.flower.UserFlower;
import com.chaoxing.study.account.model.Account;
import com.chaoxing.study.mine.C24702w;
import com.fanzhou.image.loader.C25836a;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.group.ui.t0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C15929t0 extends ArrayAdapter<GroupMessage> {

    /* renamed from: f */
    public static int f56608f = C8207R.layout.item_group_message;

    /* renamed from: a */
    public Context f56609a;

    /* renamed from: b */
    public LayoutInflater f56610b;

    /* renamed from: c */
    public h f56611c;

    /* renamed from: d */
    public C25836a f56612d;

    /* renamed from: e */
    public List<UserFlower> f56613e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.t0$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ GroupMessage f56614a;

        public a(final GroupMessage val$item) {
            this.f56614a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C15929t0.this.m61507e(this.f56614a.getPersonId());
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.t0$b */
    public class b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ GroupMessage f56616a;

        public b(final GroupMessage val$item) {
            this.f56616a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C15929t0.this.f56611c.mo57771a(this.f56616a, -1);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.t0$c */
    public class c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ GroupMessage f56618a;

        public c(final GroupMessage val$item) {
            this.f56618a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C15929t0.this.f56611c.mo57772b(this.f56618a, 1);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.t0$d */
    public class d implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ GroupMessage f56620a;

        public d(final GroupMessage val$item) {
            this.f56620a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C15929t0.this.m61507e(this.f56620a.getPersonId());
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.t0$e */
    public class e implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ GroupMessage f56622a;

        public e(final GroupMessage val$item) {
            this.f56622a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C15929t0.this.f56611c.mo57771a(this.f56622a, -1);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.t0$f */
    public class f implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ GroupMessage f56624a;

        public f(final GroupMessage val$item) {
            this.f56624a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C15929t0.this.f56611c.mo57772b(this.f56624a, 1);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.t0$g */
    public class g implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ GroupMessage f56626a;

        public g(final GroupMessage val$item) {
            this.f56626a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C15929t0.this.m61507e(this.f56626a.getCheckPersonId());
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.t0$h */
    public interface h {
        /* renamed from: a */
        void mo57771a(GroupMessage message, int response);

        /* renamed from: b */
        void mo57772b(GroupMessage message, int response);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.t0$i */
    public static class i {

        /* renamed from: a */
        public GroupAvatar f56628a;

        /* renamed from: b */
        public TextView f56629b;

        /* renamed from: c */
        public TextView f56630c;

        /* renamed from: d */
        public TextView f56631d;

        /* renamed from: e */
        public TextView f56632e;

        /* renamed from: f */
        public TextView f56633f;

        /* renamed from: g */
        public TextView f56634g;

        /* renamed from: h */
        public TextView f56635h;

        /* renamed from: i */
        public StatisUserDataView f56636i;
    }

    /* renamed from: c */
    public final UserFlower m61505c(String puid) {
        for (int i11 = 0; i11 < this.f56613e.size(); i11++) {
            if (this.f56613e.get(i11).getPuid().equals(puid)) {
                return this.f56613e.get(i11);
            }
        }
        return null;
    }

    public C15929t0(Context context, List<GroupMessage> messageList, List<UserFlower> staticDataList) {
        super(context, f56608f, messageList);
        this.f56612d = C25836a.m105597h();
        this.f56609a = context;
        this.f56610b = LayoutInflater.from(context);
        this.f56613e = staticDataList;
    }

    /* renamed from: d */
    public final void m61506d(i viewHolder) {
        viewHolder.f56628a.setOnClickListener(null);
        viewHolder.f56629b.setText("");
        viewHolder.f56629b.setVisibility(8);
        viewHolder.f56630c.setText("");
        viewHolder.f56630c.setVisibility(8);
        viewHolder.f56631d.setText("");
        viewHolder.f56632e.setText("");
        viewHolder.f56632e.setVisibility(8);
        viewHolder.f56633f.setText("");
        viewHolder.f56633f.setVisibility(8);
        viewHolder.f56634g.setText("");
        viewHolder.f56634g.setTextColor(Color.parseColor("#FF999999"));
        viewHolder.f56634g.setBackgroundResource(C8207R.drawable.bg_btn_common_border_white);
        viewHolder.f56634g.setOnClickListener(null);
        viewHolder.f56634g.setVisibility(8);
        viewHolder.f56635h.setText("");
        viewHolder.f56635h.setTextColor(Color.parseColor("#FF999999"));
        viewHolder.f56635h.setBackgroundResource(C8207R.drawable.bg_btn_common_border_white);
        viewHolder.f56635h.setOnClickListener(null);
        viewHolder.f56635h.setVisibility(8);
        viewHolder.f56636i.setVisibility(8);
    }

    /* renamed from: f */
    public void m61508f(h groupMessageListener) {
        this.f56611c = groupMessageListener;
    }

    /* renamed from: g */
    public final Account m61509g(GroupMessage groupMessage) {
        if (groupMessage == null) {
            return null;
        }
        Account account = new Account();
        int type = groupMessage.getType();
        if (type == 0 || type == 2) {
            account.setUid(groupMessage.getPersonId() + "");
            account.setPuid(groupMessage.getInviterPuid() + "");
            account.setName(groupMessage.getU_name());
            return account;
        }
        if (type == 3) {
            account.setUid(groupMessage.getCheckPersonId() + "");
            account.setPuid(groupMessage.getReviewerPuid() + "");
            account.setName(groupMessage.getCheckPersonName());
        }
        return account;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        i iVar;
        View viewInflate;
        if (convertView == null) {
            iVar = new i();
            viewInflate = this.f56610b.inflate(f56608f, (ViewGroup) null);
            iVar.f56628a = (GroupAvatar) viewInflate.findViewById(C8207R.id.ivAvatar);
            iVar.f56629b = (TextView) viewInflate.findViewById(C8207R.id.tvAuthor);
            iVar.f56630c = (TextView) viewInflate.findViewById(C8207R.id.tvOrganization);
            iVar.f56631d = (TextView) viewInflate.findViewById(C8207R.id.tvRequestTime);
            iVar.f56632e = (TextView) viewInflate.findViewById(C8207R.id.tvRequest);
            iVar.f56633f = (TextView) viewInflate.findViewById(C8207R.id.tvRequestContent);
            iVar.f56634g = (TextView) viewInflate.findViewById(C8207R.id.button);
            iVar.f56635h = (TextView) viewInflate.findViewById(C8207R.id.button2);
            iVar.f56636i = (StatisUserDataView) viewInflate.findViewById(C8207R.id.statisDataView);
            viewInflate.setTag(iVar);
        } else {
            iVar = (i) convertView.getTag();
            viewInflate = convertView;
        }
        m61506d(iVar);
        GroupMessage groupMessage = (GroupMessage) getItem(position);
        if (groupMessage.getJoinDesc() == null) {
            groupMessage.setJoinDesc("");
        }
        if (groupMessage.getType() == 0) {
            iVar.f56628a.setImage(groupMessage.getU_photo());
            iVar.f56628a.setOnClickListener(new a(groupMessage));
            iVar.f56629b.setText(groupMessage.getU_name());
            iVar.f56629b.setVisibility(0);
            iVar.f56630c.setText(groupMessage.getU_schoolName());
            iVar.f56630c.setVisibility(0);
            iVar.f56632e.setText("申请加入：" + groupMessage.getC_name());
            iVar.f56632e.setVisibility(0);
            iVar.f56633f.setText("验证信息：" + groupMessage.getJoinDesc());
            iVar.f56633f.setVisibility(0);
            if (groupMessage.getIsCheck() == 0) {
                iVar.f56631d.setText(C26119y.m106916d(groupMessage.getApplyTime()));
                iVar.f56634g.setText("拒绝");
                iVar.f56634g.setTextColor(Color.parseColor("#FF999999"));
                iVar.f56634g.setOnClickListener(new b(groupMessage));
                iVar.f56634g.setVisibility(0);
                iVar.f56635h.setText("同意");
                iVar.f56635h.setTextColor(Color.parseColor("#FF0099FF"));
                iVar.f56635h.setOnClickListener(new c(groupMessage));
                iVar.f56635h.setVisibility(0);
            } else if (groupMessage.getIsCheck() == 1) {
                iVar.f56631d.setText(C26119y.m106916d(groupMessage.getCheckTime()));
                iVar.f56634g.setText("已同意");
                iVar.f56634g.setTextColor(Color.parseColor("#FF999999"));
                iVar.f56634g.setBackgroundColor(this.f56609a.getResources().getColor(R.color.transparent));
                iVar.f56634g.setVisibility(0);
            } else if (groupMessage.getIsCheck() == 2) {
                iVar.f56631d.setText(C26119y.m106916d(groupMessage.getCheckTime()));
                iVar.f56632e.setText("已被其他管理员同意");
                iVar.f56632e.setVisibility(0);
            } else if (groupMessage.getIsCheck() == -1) {
                iVar.f56631d.setText(C26119y.m106916d(groupMessage.getCheckTime()));
                iVar.f56634g.setText("已拒绝");
                iVar.f56634g.setTextColor(Color.parseColor("#FF999999"));
                iVar.f56634g.setBackgroundColor(this.f56609a.getResources().getColor(R.color.transparent));
                iVar.f56634g.setVisibility(0);
            } else if (groupMessage.getIsCheck() == -2) {
                iVar.f56631d.setText(C26119y.m106916d(groupMessage.getCheckTime()));
                iVar.f56632e.setText("已被其他管理员拒绝");
                iVar.f56632e.setVisibility(0);
            }
            UserFlower userFlowerM61505c = m61505c(groupMessage.getInviterPuid() + "");
            if (userFlowerM61505c != null) {
                iVar.f56636i.m83334k(userFlowerM61505c.getCount(), m61509g(groupMessage));
                iVar.f56636i.setVisibility(0);
            }
        } else if (groupMessage.getType() == 1) {
            if (groupMessage.getLogo_img() != null) {
                iVar.f56628a.setImage(groupMessage.getLogo_img().getLitimg());
            } else {
                iVar.f56628a.setImage(groupMessage.getPhotoList());
            }
            iVar.f56629b.setText(groupMessage.getC_name());
            iVar.f56629b.setVisibility(0);
            if (groupMessage.getIsCheck() == 0) {
                iVar.f56631d.setText(C26119y.m106916d(groupMessage.getApplyTime()));
                iVar.f56632e.setText("审核中...");
                iVar.f56632e.setVisibility(0);
            } else if (groupMessage.getIsCheck() == 1) {
                iVar.f56631d.setText(C26119y.m106916d(groupMessage.getCheckTime()));
                iVar.f56632e.setText("同意您加入小组");
                iVar.f56632e.setVisibility(0);
            } else if (groupMessage.getIsCheck() == 2) {
                iVar.f56631d.setText(C26119y.m106916d(groupMessage.getCheckTime()));
                iVar.f56632e.setText("已被其他管理员同意");
                iVar.f56632e.setVisibility(0);
            } else if (groupMessage.getIsCheck() == -1) {
                iVar.f56631d.setText(C26119y.m106916d(groupMessage.getCheckTime()));
                iVar.f56632e.setText("拒绝您加入小组");
                iVar.f56632e.setVisibility(0);
            } else if (groupMessage.getIsCheck() == -2) {
                iVar.f56631d.setText(C26119y.m106916d(groupMessage.getCheckTime()));
                iVar.f56632e.setText("已被其他管理员拒绝");
                iVar.f56632e.setVisibility(0);
            }
        } else if (groupMessage.getType() == 2) {
            iVar.f56628a.setImage(groupMessage.getU_photo());
            iVar.f56628a.setOnClickListener(new d(groupMessage));
            iVar.f56629b.setText(groupMessage.getU_name());
            iVar.f56629b.setVisibility(0);
            iVar.f56630c.setText(groupMessage.getU_schoolName());
            iVar.f56630c.setVisibility(0);
            iVar.f56632e.setText("邀请您加入：" + groupMessage.getC_name());
            iVar.f56632e.setVisibility(0);
            iVar.f56631d.setText(C26119y.m106916d(groupMessage.getApplyTime()));
            if (groupMessage.getIsCheck() == 0) {
                iVar.f56634g.setText("拒绝");
                iVar.f56634g.setTextColor(Color.parseColor("#FF999999"));
                iVar.f56634g.setOnClickListener(new e(groupMessage));
                iVar.f56634g.setVisibility(0);
                iVar.f56635h.setText("同意");
                iVar.f56635h.setTextColor(Color.parseColor("#FF0099FF"));
                iVar.f56635h.setOnClickListener(new f(groupMessage));
                iVar.f56635h.setVisibility(0);
            } else if (groupMessage.getIsCheck() == 1) {
                iVar.f56631d.setText(C26119y.m106916d(groupMessage.getCheckTime()));
                iVar.f56634g.setText("已同意");
                iVar.f56634g.setTextColor(Color.parseColor("#FF999999"));
                iVar.f56634g.setBackgroundColor(this.f56609a.getResources().getColor(R.color.transparent));
                iVar.f56634g.setVisibility(0);
            } else if (groupMessage.getIsCheck() == -1) {
                iVar.f56631d.setText(C26119y.m106916d(groupMessage.getCheckTime()));
                iVar.f56634g.setText("已拒绝");
                iVar.f56634g.setTextColor(Color.parseColor("#FF999999"));
                iVar.f56634g.setBackgroundColor(this.f56609a.getResources().getColor(R.color.transparent));
                iVar.f56634g.setVisibility(0);
            }
            UserFlower userFlowerM61505c2 = m61505c(groupMessage.getInviterPuid() + "");
            if (userFlowerM61505c2 != null) {
                iVar.f56636i.m83334k(userFlowerM61505c2.getCount(), m61509g(groupMessage));
                iVar.f56636i.setVisibility(0);
            }
        } else if (groupMessage.getType() == 3) {
            iVar.f56628a.setImage(groupMessage.getCheckPersonPhoto());
            iVar.f56628a.setOnClickListener(new g(groupMessage));
            iVar.f56629b.setText(groupMessage.getCheckPersonName());
            iVar.f56629b.setVisibility(0);
            iVar.f56630c.setText(groupMessage.getCheck_schoolName());
            iVar.f56630c.setVisibility(0);
            if (groupMessage.getIsCheck() == 1) {
                iVar.f56631d.setText(C26119y.m106916d(groupMessage.getCheckTime()));
                iVar.f56634g.setVisibility(8);
                iVar.f56632e.setText("已同意加入：" + groupMessage.getC_name());
                iVar.f56632e.setVisibility(0);
            } else if (groupMessage.getIsCheck() == -1) {
                iVar.f56631d.setText(C26119y.m106916d(groupMessage.getCheckTime()));
                iVar.f56632e.setText("已拒绝加入：" + groupMessage.getC_name());
                iVar.f56634g.setVisibility(8);
            }
            UserFlower userFlowerM61505c3 = m61505c(groupMessage.getReviewerPuid() + "");
            if (userFlowerM61505c3 != null) {
                iVar.f56636i.m83334k(userFlowerM61505c3.getCount(), m61509g(groupMessage));
                iVar.f56636i.setVisibility(0);
            }
        } else if (groupMessage.getType() == -1) {
            if (groupMessage.getLogo_img() != null) {
                iVar.f56628a.setImage(groupMessage.getLogo_img().getLitimg());
            } else {
                iVar.f56628a.setImage(groupMessage.getPhotoList());
            }
            iVar.f56629b.setText(groupMessage.getC_name());
            iVar.f56629b.setVisibility(0);
            iVar.f56631d.setText(C26119y.m106916d(groupMessage.getApplyTime()));
            iVar.f56632e.setText(groupMessage.getU_name() + " 退出了小组");
            iVar.f56632e.setVisibility(0);
        }
        iVar.f56636i.setVisibility(8);
        return viewInflate;
    }

    /* renamed from: e */
    public final void m61507e(int uId) {
        getContext().startActivity(C24702w.m101055b(getContext(), null, uId + ""));
    }
}
