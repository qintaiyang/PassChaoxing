package p1054wl;

import android.content.Context;
import android.text.TextUtils;
import com.chaoxing.mobile.robot.bean.ContentEntity;
import com.chaoxing.mobile.robot.bean.ResultEntity;
import com.chaoxing.mobile.robot.bean.RobotEntity;
import com.chaoxing.mobile.robot.bean.RowEntity;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: wl.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C41214b {
    /* renamed from: b */
    public static String m166631b(RobotEntity robotEntity) {
        ResultEntity result;
        List<ContentEntity> data;
        if (robotEntity == null || (result = robotEntity.getResult()) == null || (data = result.getData()) == null || data.isEmpty()) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        for (ContentEntity contentEntity : data) {
            String contentTitle = contentEntity.getContentTitle();
            if (TextUtils.isEmpty(contentTitle)) {
                contentTitle = "";
            }
            sb2.append(contentTitle);
            List<RowEntity> contentSubList = contentEntity.getContentSubList();
            if (contentSubList != null) {
                Iterator<RowEntity> it = contentSubList.iterator();
                while (it.hasNext()) {
                    String rowValue = it.next().getRowValue();
                    if (TextUtils.isEmpty(rowValue)) {
                        rowValue = "";
                    }
                    sb2.append(rowValue);
                }
            }
        }
        return sb2.toString();
    }

    public C41214b() {
        throw new UnsupportedOperationException();
    }

    /* renamed from: a */
    public static String m166630a(Context context, int resId) {
        return context.getApplicationContext().getResources().getString(resId);
    }
}
