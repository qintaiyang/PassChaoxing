package cn.fly.verify;

import cn.fly.tools.proguard.PublicMemberKeeper;
import java.util.HashMap;
import java.util.List;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class UiLocationHelper implements PublicMemberKeeper {
    private static UiLocationHelper instance;
    private HashMap<String, List<Integer>> viewLocations;

    public static UiLocationHelper getInstance() {
        if (instance == null) {
            synchronized (UiLocationHelper.class) {
                try {
                    if (instance == null) {
                        instance = new UiLocationHelper();
                    }
                } finally {
                }
            }
        }
        return instance;
    }

    public HashMap<String, List<Integer>> getViewLocations() {
        return this.viewLocations;
    }

    public void setViewLocations(HashMap<String, List<Integer>> map) {
        this.viewLocations = map;
    }

    private UiLocationHelper() {
    }
}
