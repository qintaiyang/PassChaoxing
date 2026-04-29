package p293o1;

import com.alibaba.fastjson2.JSONPath;
import com.alibaba.fastjson2.JSONReader;
import com.aliyun.odps.io.LongWritable;
import com.aliyun.odps.io.Text;
import com.aliyun.odps.udf.UDF;
import java.nio.charset.StandardCharsets;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: o1.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6311d extends UDF {

    /* renamed from: a */
    public final JSONPath f19466a;

    /* renamed from: b */
    public final LongWritable f19467b = new LongWritable();

    public C6311d(String str) {
        this.f19466a = JSONPath.m6641B(str);
    }

    /* renamed from: a */
    public LongWritable m21062a(Text text) {
        JSONReader jSONReaderM6715G1 = JSONReader.m6715G1(text.getBytes(), 0, text.getLength(), StandardCharsets.UTF_8);
        long jMo6681s = this.f19466a.mo6681s(jSONReaderM6715G1);
        if (jSONReaderM6715G1.wasNull()) {
            return null;
        }
        this.f19467b.set(jMo6681s);
        return this.f19467b;
    }
}
