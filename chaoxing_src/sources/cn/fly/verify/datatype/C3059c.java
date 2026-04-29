package cn.fly.verify.datatype;

import cn.fly.tools.proguard.EverythingKeeper;
import cn.fly.tools.utils.HashonHelper;
import java.io.Serializable;

/* renamed from: cn.fly.verify.datatype.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3059c implements EverythingKeeper, Serializable {
    public String toJSONString() {
        return HashonHelper.fromObject(this);
    }
}
