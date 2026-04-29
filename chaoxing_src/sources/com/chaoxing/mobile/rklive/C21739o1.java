package com.chaoxing.mobile.rklive;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.rklive.o1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C21739o1 extends RecyclerView.Adapter<a> {

    /* renamed from: c */
    public static final String f80213c = "系统时间有误";

    /* renamed from: a */
    public Context f80214a;

    /* renamed from: b */
    public List<RkCourseInfoEntity> f80215b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rklive.o1$a */
    public static class a extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f80216a;

        /* renamed from: b */
        public TextView f80217b;

        /* renamed from: c */
        public TextView f80218c;

        /* renamed from: d */
        public TextView f80219d;

        /* renamed from: e */
        public ImageView f80220e;

        /* renamed from: f */
        public ImageView f80221f;

        public a(View itemView) {
            super(itemView);
            this.f80216a = (TextView) itemView.findViewById(C8207R.id.course_type);
            this.f80217b = (TextView) itemView.findViewById(C8207R.id.course_name);
            this.f80218c = (TextView) itemView.findViewById(C8207R.id.download_count);
            this.f80219d = (TextView) itemView.findViewById(C8207R.id.remaining_time);
            this.f80220e = (ImageView) itemView.findViewById(C8207R.id.course_image);
            this.f80221f = (ImageView) itemView.findViewById(C8207R.id.expired);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<RkCourseInfoEntity> list = this.f80215b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* renamed from: o */
    public final String m86047o(RkCourseInfoEntity item) {
        long time;
        long time2;
        try {
            time = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(item.getTimeStamp()).getTime();
        } catch (ParseException e11) {
            e11.printStackTrace();
            time = 0;
        }
        if (Math.abs(System.currentTimeMillis() - time) >= 86400000) {
            return f80213c;
        }
        try {
            time2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(item.getExpiryTime()).getTime();
        } catch (ParseException e12) {
            e12.printStackTrace();
            time2 = 0;
        }
        long j11 = time2 - time;
        return (j11 > 0 ? ((int) ((((j11 / 1000) / 60) / 60) / 24)) + 1 : 0) + "";
    }

    /* renamed from: p */
    public void m86048p(@NonNull a holder, int position) {
        RkCourseInfoEntity rkCourseInfoEntity = this.f80215b.get(position);
        try {
            holder.f80216a.setText(new JSONObject(rkCourseInfoEntity.getClassify()).getString("cname"));
        } catch (JSONException e11) {
            C6335d.m22919d().mo22908e(C21707e.f80136a, (String) null, e11);
        }
        holder.f80217b.setText(rkCourseInfoEntity.getCourseName());
        List<RkChapterEntity> listM85985m = C21704d.m85979l(this.f80214a).m85985m("puid=" + AccountManager.m97946E().m97969F().getPuid() + " and " + C21760v1.f80264f + "=" + rkCourseInfoEntity.getId() + " and " + C21760v1.f80272n + "=2 and " + C21760v1.f80284z + "=1");
        String strM86046n = m86046n(listM85985m);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("已下载 ");
        sb2.append(listM85985m.size());
        sb2.append("(");
        sb2.append(strM86046n);
        sb2.append(" M) | 全部 ");
        sb2.append(rkCourseInfoEntity.getChapterCount());
        holder.f80218c.setText(sb2);
        String str = rkCourseInfoEntity.getExpiryTime().split(" ")[0];
        String strM86047o = m86047o(rkCourseInfoEntity);
        rkCourseInfoEntity.setRemainingTime(strM86047o);
        if (f80213c.equals(strM86047o)) {
            int length = str.length();
            SpannableStringBuilder spannableStringBuilderAppend = new SpannableStringBuilder().append((CharSequence) str).append((CharSequence) " 到期 ").append((CharSequence) strM86047o);
            spannableStringBuilderAppend.setSpan(new ForegroundColorSpan(this.f80214a.getResources().getColor(C8207R.color.color_cc_publisher)), 0, length, 34);
            int i11 = length + 4;
            spannableStringBuilderAppend.setSpan(new ForegroundColorSpan(this.f80214a.getResources().getColor(C25727R.color.color_999999)), length, i11, 34);
            spannableStringBuilderAppend.setSpan(new ForegroundColorSpan(this.f80214a.getResources().getColor(C8207R.color.color_cc_publisher)), i11, spannableStringBuilderAppend.length(), 34);
            holder.f80219d.setText(spannableStringBuilderAppend);
        } else {
            SpannableStringBuilder spannableStringBuilderAppend2 = new SpannableStringBuilder().append((CharSequence) str).append((CharSequence) " 到期 距离到期还有").append((CharSequence) strM86047o).append((CharSequence) "天");
            int iLastIndexOf = spannableStringBuilderAppend2.toString().lastIndexOf(strM86047o);
            int length2 = str.length();
            spannableStringBuilderAppend2.setSpan(new ForegroundColorSpan(this.f80214a.getResources().getColor(C8207R.color.color_cc_publisher)), 0, length2, 34);
            spannableStringBuilderAppend2.setSpan(new ForegroundColorSpan(this.f80214a.getResources().getColor(C25727R.color.color_999999)), length2, iLastIndexOf, 34);
            spannableStringBuilderAppend2.setSpan(new ForegroundColorSpan(this.f80214a.getResources().getColor(C8207R.color.color_cc_publisher)), iLastIndexOf, strM86047o.length() + iLastIndexOf, 34);
            spannableStringBuilderAppend2.setSpan(new ForegroundColorSpan(this.f80214a.getResources().getColor(C25727R.color.color_999999)), strM86047o.length() + iLastIndexOf, iLastIndexOf + strM86047o.length() + 1, 34);
            holder.f80219d.setText(spannableStringBuilderAppend2);
        }
        holder.f80221f.setVisibility("0".equals(strM86047o) ? 0 : 8);
        C26119y.m106942q(this.f80214a, rkCourseInfoEntity.getCoverImg(), holder.f80220e, C25727R.drawable.icon_user_head_portrait);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new a(LayoutInflater.from(this.f80214a).inflate(C8207R.layout.item_rk_offline_download, (ViewGroup) null));
    }

    public C21739o1(Context context, List<RkCourseInfoEntity> datas) {
        this.f80214a = context;
        this.f80215b = datas;
    }

    /* renamed from: n */
    public final String m86046n(List<RkChapterEntity> entities) {
        double totalSize = 0.0d;
        while (entities.iterator().hasNext()) {
            totalSize += r5.next().getTotalSize();
        }
        return new DecimalFormat("#0.0").format((totalSize / 1024.0d) / 1024.0d);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        m86048p((a) holder, position);
    }
}
