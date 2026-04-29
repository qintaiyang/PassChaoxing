package nr;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.chaoxing.mobile.attachment.bean.AttImage;
import com.chaoxing.mobile.attachment.bean.RemindBean;
import com.chaoxing.reminder.activity.AddRemindActivity;
import com.chaoxing.reminder.activity.RemindDetailActivity;
import com.chaoxing.reminder.activity.RemindDetailByNetActivity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kr.C37255b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: nr.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C38004i {
    /* renamed from: b */
    public static void m156551b(Activity activity, String str, int i11) {
        Intent intent = new Intent(activity, (Class<?>) AddRemindActivity.class);
        intent.putExtra("attachmentJson", str);
        activity.startActivityForResult(intent, i11);
    }

    /* renamed from: d */
    public static void m156553d(Context context, Long l11) {
        new C38003h(context).m156533b(l11);
    }

    /* renamed from: e */
    public static RemindBean m156554e(Context context) {
        return new C38003h(context).m156535d();
    }

    /* renamed from: g */
    public static void m156556g(Context context, Long l11, Long l12, String str) {
        RemindBean remindBeanM156538g = new C38003h(context).m156538g(l11);
        if (remindBeanM156538g != null) {
            Intent intent = new Intent(context, (Class<?>) RemindDetailActivity.class);
            Bundle bundle = new Bundle();
            bundle.putParcelable("remind", remindBeanM156538g);
            intent.putExtras(bundle);
            if (!Activity.class.isInstance(context)) {
                intent.addFlags(268435456);
            }
            context.startActivity(intent);
            return;
        }
        Intent intent2 = new Intent(context, (Class<?>) RemindDetailByNetActivity.class);
        intent2.putExtra("remindeContent", str);
        intent2.putExtra("happenTime", l12);
        intent2.putExtra("creatTime", l11);
        if (!Activity.class.isInstance(context)) {
            intent2.addFlags(268435456);
        }
        context.startActivity(intent2);
    }

    /* renamed from: h */
    public static void m156557h(Context context, int i11, List<AttImage> list) {
        C37255b c37255b = new C37255b(context);
        c37255b.m153207b(i11);
        if (list == null || list.size() <= 0) {
            return;
        }
        Iterator<AttImage> it = list.iterator();
        while (it.hasNext()) {
            it.next().setReminderId(i11);
        }
        c37255b.m153209d(list);
    }

    /* renamed from: i */
    public static List<RemindBean> m156558i(Context context, List<RemindBean> list, String str) {
        ArrayList arrayList;
        C38002g c38002g = new C38002g(context);
        if (list != null || list.size() > 0) {
            ArrayList arrayList2 = new ArrayList();
            for (RemindBean remindBean : list) {
                remindBean.setNoteJsonString(str);
                arrayList2.add(c38002g.m156529m(remindBean));
            }
            arrayList = arrayList2;
        } else {
            arrayList = null;
        }
        if (arrayList != null || arrayList.size() > 0) {
            for (RemindBean remindBean2 : list) {
                m156557h(context, remindBean2.getId(), remindBean2.getLocalImgs());
            }
        }
        return arrayList;
    }

    /* renamed from: j */
    public static void m156559j(Context context, Long l11, String str) {
        RemindBean remindBeanM156538g = new C38003h(context).m156538g(l11);
        if (remindBeanM156538g != null) {
            remindBeanM156538g.setNoteJsonString(str);
            new C38002g(context).m156531o(remindBeanM156538g);
        }
    }

    /* renamed from: c */
    public static void m156552c(Context context) {
    }

    /* renamed from: a */
    public static void m156550a(Context context, String str) {
    }

    /* renamed from: f */
    public static void m156555f(Context context, String str) {
    }
}
