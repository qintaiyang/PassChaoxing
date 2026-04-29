package androidx.test.services.storage.file;

import android.net.Uri;
import androidx.test.annotation.ExperimentalTestApi;
import androidx.test.internal.util.Checks;
import androidx.test.services.storage.TestStorageConstants;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@ExperimentalTestApi
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class PropertyFile {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum Authority {
        TEST_ARGS(TestStorageConstants.TEST_ARGS_PROVIDER_AUTHORITY);

        private final String authority;

        public String getAuthority() {
            return this.authority;
        }

        Authority(String authority) {
            this.authority = (String) Checks.checkNotNull(authority);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum Column {
        NAME("name", 0),
        VALUE("value", 1);

        private final String columnName;
        private final int position;

        public String getName() {
            return this.columnName;
        }

        public int getPosition() {
            return this.position;
        }

        Column(String columnName, int position) {
            this.columnName = (String) Checks.checkNotNull(columnName);
            this.position = position;
        }

        public static String[] getNames() {
            Column[] columnArrValues = values();
            int length = values().length;
            String[] strArr = new String[length];
            for (int i11 = 0; i11 < length; i11++) {
                strArr[i11] = columnArrValues[i11].getName();
            }
            return strArr;
        }
    }

    public static Uri buildUri(Authority host) {
        Checks.checkNotNull(host);
        return new Uri.Builder().scheme("content").authority(host.getAuthority()).build();
    }

    private PropertyFile() {
    }

    public static Uri buildUri(Authority host, String property) {
        Checks.checkNotNull(host);
        Checks.checkNotNull(property);
        return new Uri.Builder().scheme("content").authority(host.getAuthority()).path(property).build();
    }
}
