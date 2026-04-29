package com.meizu.p362p0;

import android.content.Context;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.p0.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C29003a {

    /* renamed from: a */
    private static final String f109128a = "a";

    /* renamed from: a */
    public static Map m116077a(String str, Context context) throws IOException {
        try {
            String str2 = f109128a;
            C29005c.m116084a(str2, "Attempting to retrieve map from: %s", str);
            ObjectInputStream objectInputStream = new ObjectInputStream(context.openFileInput(str));
            HashMap map = (HashMap) objectInputStream.readObject();
            objectInputStream.close();
            C29005c.m116084a(str2, " + Retrieved map from file: %s", map);
            return map;
        } catch (IOException | ClassNotFoundException e11) {
            C29005c.m116085b(f109128a, " + Exception getting vars map: %s", e11.getMessage());
            return null;
        }
    }

    /* renamed from: a */
    public static boolean m116078a(String str, Map map, Context context) throws IOException {
        try {
            String str2 = f109128a;
            C29005c.m116084a(str2, "Attempting to save: %s", map);
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(context.openFileOutput(str, 0));
            objectOutputStream.writeObject(map);
            objectOutputStream.close();
            C29005c.m116084a(str2, " + Successfully saved KV Pairs to: %s", str);
            return true;
        } catch (IOException e11) {
            C29005c.m116085b(f109128a, " + Exception saving vars map: %s", e11.getMessage());
            return false;
        }
    }
}
