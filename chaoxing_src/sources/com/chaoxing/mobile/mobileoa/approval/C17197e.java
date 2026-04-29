package com.chaoxing.mobile.mobileoa.approval;

import ae.C0133a;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import ax.C2815a;
import com.chaoxing.mobile.C8207R;
import com.fanzhou.util.C26117w;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Date;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.mobileoa.approval.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C17197e extends BaseAdapter {

    /* renamed from: a */
    public LayoutInflater f61465a;

    /* renamed from: b */
    public Context f61466b;

    /* renamed from: c */
    public List<ApprovalInfo> f61467c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.mobileoa.approval.e$a */
    public class a extends C2815a<List<ApprovalSummaryTips>> {
        public a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.mobileoa.approval.e$b */
    public class b {

        /* renamed from: a */
        public LinearLayout f61469a;

        /* renamed from: b */
        public TextView f61470b;

        /* renamed from: c */
        public ImageView f61471c;

        /* renamed from: d */
        public TextView f61472d;

        /* renamed from: e */
        public TextView f61473e;

        public b(View view) {
            this.f61469a = (LinearLayout) view.findViewById(C8207R.id.approval_msg_ll_card);
            this.f61470b = (TextView) view.findViewById(C8207R.id.approval_msg_title);
            this.f61472d = (TextView) view.findViewById(C8207R.id.approval_msg_info_time);
            this.f61473e = (TextView) view.findViewById(C8207R.id.approval_msg_go);
            this.f61471c = (ImageView) view.findViewById(C8207R.id.approval_msg_unread_state);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.mobileoa.approval.e$c */
    public class c {

        /* renamed from: a */
        public LinearLayout f61475a;

        /* renamed from: b */
        public TextView f61476b;

        /* renamed from: c */
        public ImageView f61477c;

        /* renamed from: d */
        public TextView f61478d;

        /* renamed from: e */
        public LinearLayout f61479e;

        public c(View view) {
            this.f61475a = (LinearLayout) view.findViewById(C8207R.id.approval_normal_ll_card);
            this.f61476b = (TextView) view.findViewById(C8207R.id.absence_title);
            this.f61477c = (ImageView) view.findViewById(C8207R.id.absence_unread_state);
            this.f61478d = (TextView) view.findViewById(C8207R.id.absence_info_time);
            this.f61479e = (LinearLayout) view.findViewById(C8207R.id.item_oa_absence_summary);
        }
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return 3;
    }

    @Override // android.widget.Adapter
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ApprovalInfo getItem(int position) {
        return this.f61467c.get(position);
    }

    /* renamed from: c */
    public void m66703c(List<ApprovalInfo> mDatas) {
        this.f61467c = mDatas;
        notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List<ApprovalInfo> list = this.f61467c;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int position) {
        ApprovalInfo approvalInfo = this.f61467c.get(position);
        if (!C26117w.m106852d(approvalInfo.getCurrentUserId(), approvalInfo.getApplicantUserId()) || approvalInfo.getAprvStatusTypeId() == 1) {
            return approvalInfo.getAprvStatusTypeId() == 1 ? 1 : 0;
        }
        return 2;
    }

    public C17197e(Context context, List<ApprovalInfo> datas) {
        this.f61465a = LayoutInflater.from(context);
        this.f61466b = context;
        this.f61467c = datas;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003d  */
    @Override // android.widget.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View getView(int position, View convertView, ViewGroup parent) {
        c cVar;
        b bVar;
        int itemViewType = getItemViewType(position);
        ApprovalInfo item = getItem(position);
        int i11 = 0;
        c cVar2 = null;
        if (convertView == null) {
            if (itemViewType != 1) {
                if (itemViewType == 2) {
                    convertView = this.f61465a.inflate(C8207R.layout.item_oa_approval_msg, parent, false);
                    bVar = new b(convertView);
                    convertView.setTag(C8207R.id.approval_viewholder_msg, bVar);
                } else {
                    bVar = null;
                }
            } else {
                convertView = this.f61465a.inflate(C8207R.layout.item_oa_approval_absence, parent, false);
                cVar = new c(convertView);
                convertView.setTag(C8207R.id.approval_viewholder_normal, cVar);
                cVar2 = cVar;
                bVar = null;
            }
        } else if (itemViewType != 1) {
            if (itemViewType == 2) {
                bVar = (b) convertView.getTag(C8207R.id.approval_viewholder_msg);
            }
        } else {
            cVar = (c) convertView.getTag(C8207R.id.approval_viewholder_normal);
            cVar2 = cVar;
            bVar = null;
        }
        int i12 = 8;
        if (itemViewType != 1) {
            if (itemViewType == 2) {
                bVar.f61470b.setText(item.getApproveTitle());
                ImageView imageView = bVar.f61471c;
                if (item.isReadStatus()) {
                    i11 = 8;
                }
                imageView.setVisibility(i11);
                bVar.f61472d.setText(C17202j.m66715c(new Date(item.getUpdatetime())));
                if (!C26117w.m106865q(item.getTaskFlag())) {
                    bVar.f61469a.setBackgroundResource(C8207R.drawable.shape_border_approval_item_bg_yellow);
                    return convertView;
                }
                bVar.f61469a.setBackgroundResource(C8207R.drawable.shape_border_approval_item_bg);
                return convertView;
            }
        } else {
            cVar2.f61476b.setText(item.getApproveTitle());
            ImageView imageView2 = cVar2.f61477c;
            if (!item.isReadStatus()) {
                i12 = 0;
            }
            imageView2.setVisibility(i12);
            cVar2.f61478d.setText(C17202j.m66715c(new Date(item.getUpdatetime())));
            if (!C26117w.m106865q(item.getTaskFlag())) {
                cVar2.f61475a.setBackgroundResource(C8207R.drawable.shape_border_approval_item_bg_yellow);
            } else {
                cVar2.f61475a.setBackgroundResource(C8207R.drawable.shape_border_approval_item_bg);
            }
            cVar2.f61479e.removeAllViews();
            if (!C26117w.m106865q(item.getAprvSummary())) {
                List list = (List) C0133a.m638c(item.getAprvSummary(), new a().m2969g());
                while (i11 < list.size()) {
                    TextView textView = new TextView(cVar2.f61479e.getContext());
                    textView.setText(((ApprovalSummaryTips) list.get(i11)).getKey() + Constants.COLON_SEPARATOR + ((ApprovalSummaryTips) list.get(i11)).getValue());
                    cVar2.f61479e.addView(textView);
                    i11++;
                }
            }
        }
        return convertView;
    }
}
