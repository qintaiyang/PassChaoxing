package p798o1;

import com.alibaba.fastjson2.JSONPath;
import com.alibaba.fastjson2.JSONReader;
import com.aliyun.odps.io.IntWritable;
import com.aliyun.odps.io.Text;
import com.aliyun.odps.udf.UDF;
import java.nio.charset.StandardCharsets;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: o1.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C38044c extends UDF {

    /* renamed from: a */
    public final JSONPath f140530a;

    /* renamed from: b */
    public final IntWritable f140531b = new IntWritable();

    public C38044c(String str) {
        this.f140530a = JSONPath.m9923B(str);
    }

    /* renamed from: a */
    public IntWritable m156730a(Text text) {
        JSONReader jSONReaderM9997G1 = JSONReader.m9997G1(text.getBytes(), 0, text.getLength(), StandardCharsets.UTF_8);
        int iMo9961q = this.f140530a.mo9961q(jSONReaderM9997G1);
        if (jSONReaderM9997G1.wasNull()) {
            return null;
        }
        this.f140531b.set(iMo9961q);
        return this.f140531b;
    }
}
