package cn.fly.commons;

import com.mob.commons.MOBLINK;
import com.mob.commons.MOBPUSH;
import com.mob.commons.SECVERIFY;
import com.mob.commons.SHARESDK;
import com.mob.commons.SMSSDK;
import java.util.LinkedList;
import java.util.List;

/* renamed from: cn.fly.commons.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3389p {

    /* renamed from: a */
    public static final List<Object> f5122a;

    static {
        LinkedList linkedList = new LinkedList();
        f5122a = linkedList;
        try {
            linkedList.add(SHARESDK.class);
        } catch (Throwable unused) {
        }
        try {
            f5122a.add(SMSSDK.class);
        } catch (Throwable unused2) {
        }
        try {
            f5122a.add(MOBLINK.class);
        } catch (Throwable unused3) {
        }
        try {
            f5122a.add(MOBPUSH.class);
        } catch (Throwable unused4) {
        }
        try {
            f5122a.add(SECVERIFY.class);
        } catch (Throwable unused5) {
        }
        try {
            f5122a.add(FLYVERIFY.class);
        } catch (Throwable unused6) {
        }
    }
}
