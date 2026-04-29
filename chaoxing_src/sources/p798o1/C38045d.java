package p798o1;

import com.alibaba.fastjson2.JSONPath;
import com.alibaba.fastjson2.JSONReader;
import com.aliyun.odps.io.LongWritable;
import com.aliyun.odps.io.Text;
import com.aliyun.odps.udf.UDF;
import java.nio.charset.StandardCharsets;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: o1.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C38045d extends UDF {

    /* renamed from: a */
    public final JSONPath f140532a;

    /* renamed from: b */
    public final LongWritable f140533b = new LongWritable();

    public C38045d(String str) {
        this.f140532a = JSONPath.m9923B(str);
    }

    /* renamed from: a */
    public LongWritable m156731a(Text text) {
        JSONReader jSONReaderM9997G1 = JSONReader.m9997G1(text.getBytes(), 0, text.getLength(), StandardCharsets.UTF_8);
        long jMo9963s = this.f140532a.mo9963s(jSONReaderM9997G1);
        if (jSONReaderM9997G1.wasNull()) {
            return null;
        }
        this.f140533b.set(jMo9963s);
        return this.f140533b;
    }
}
