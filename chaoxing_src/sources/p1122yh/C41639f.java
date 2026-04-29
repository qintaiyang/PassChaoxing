package p1122yh;

import android.content.Context;
import com.chaoxing.mobile.group.module.TopicOffsetData;
import com.chaoxing.mobile.group.module.TopicOffsetListData;
import com.fanzhou.loader.ListData;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26119y;
import com.google.gson.JsonSyntaxException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: yh.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C41639f {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: yh.f$a */
    public class a implements ParameterizedType {

        /* renamed from: a */
        public final /* synthetic */ Type[] f151136a;

        /* renamed from: b */
        public final /* synthetic */ Class f151137b;

        @Override // java.lang.reflect.ParameterizedType
        public Type getOwnerType() {
            return null;
        }

        public a(final Type[] val$args, final Class val$raw) {
            this.f151136a = val$args;
            this.f151137b = val$raw;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type[] getActualTypeArguments() {
            return this.f151136a;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getRawType() {
            return this.f151137b;
        }
    }

    /* renamed from: a */
    public static void m168617a(Context context, Result result, Class dataModel) {
        if (context == null) {
            result.setStatus(0);
            return;
        }
        Context applicationContext = context.getApplicationContext();
        try {
            TopicOffsetListData topicOffsetListData = (TopicOffsetListData) C41243d.m166798a().m107936s(result.getRawData(), m168618b(TopicOffsetListData.class, dataModel));
            if (topicOffsetListData != null) {
                if (topicOffsetListData.getResult() != 1) {
                    result.setStatus(0);
                    result.setMessage(topicOffsetListData.getErrorMsg());
                    return;
                }
                if (topicOffsetListData.getData() == null) {
                    result.setStatus(0);
                    result.setMessage(C26119y.m106895L(applicationContext, new JsonSyntaxException("")));
                    return;
                }
                result.setStatus(1);
                result.setData(topicOffsetListData.getData());
                result.setMessage(topicOffsetListData.getMsg());
                if (result.getData() == null) {
                    result.setData(new ListData());
                }
                TopicOffsetData topicOffsetData = (TopicOffsetData) result.getData();
                if (topicOffsetData.getList() == null) {
                    topicOffsetData.setList(new ArrayList());
                }
            }
        } catch (Exception e11) {
            e11.printStackTrace();
            result.setStatus(0);
            result.setMessage(C26119y.m106895L(applicationContext, e11));
        }
    }

    /* renamed from: b */
    public static ParameterizedType m168618b(final Class raw, final Type... args) {
        return new a(args, raw);
    }
}
