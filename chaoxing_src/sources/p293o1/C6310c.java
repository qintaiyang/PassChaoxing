package p293o1;

import com.alibaba.fastjson2.JSONPath;
import com.alibaba.fastjson2.JSONReader;
import com.aliyun.odps.io.IntWritable;
import com.aliyun.odps.io.Text;
import com.aliyun.odps.udf.UDF;
import java.nio.charset.StandardCharsets;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: o1.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6310c extends UDF {

    /* renamed from: a */
    public final JSONPath f19464a;

    /* renamed from: b */
    public final IntWritable f19465b = new IntWritable();

    public C6310c(String str) {
        this.f19464a = JSONPath.m6641B(str);
    }

    /* renamed from: a */
    public IntWritable m21061a(Text text) {
        JSONReader jSONReaderM6715G1 = JSONReader.m6715G1(text.getBytes(), 0, text.getLength(), StandardCharsets.UTF_8);
        int iMo6679q = this.f19464a.mo6679q(jSONReaderM6715G1);
        if (jSONReaderM6715G1.wasNull()) {
            return null;
        }
        this.f19465b.set(iMo6679q);
        return this.f19465b;
    }
}
