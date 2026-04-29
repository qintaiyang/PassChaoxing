package androidx.test.services.storage.internal;

import android.content.ContentProviderClient;
import android.content.ContentResolver;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.os.RemoteException;
import androidx.annotation.RestrictTo;
import androidx.test.internal.util.Checks;
import androidx.test.services.storage.TestStorageException;
import com.fanzhou.document.SpeechInfo;
import java.io.BufferedInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.io.OutputStream;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class TestStorageUtil {
    public static OutputStream getOutputStream(Uri uri, ContentResolver contentResolver) throws FileNotFoundException {
        return getOutputStream(uri, contentResolver, false);
    }

    public static OutputStream getOutputStream(Uri uri, ContentResolver contentResolver, boolean append) throws FileNotFoundException {
        Checks.checkNotNull(uri);
        ContentProviderClient contentProviderClientMakeContentProviderClient = null;
        try {
            try {
                contentProviderClientMakeContentProviderClient = makeContentProviderClient(contentResolver, uri);
                ParcelFileDescriptor.AutoCloseOutputStream autoCloseOutputStream = new ParcelFileDescriptor.AutoCloseOutputStream(contentProviderClientMakeContentProviderClient.openFile(uri, append ? "wa" : SpeechInfo.WORD));
                contentProviderClientMakeContentProviderClient.release();
                return autoCloseOutputStream;
            } catch (RemoteException e11) {
                throw new TestStorageException("Unable to access content provider: " + String.valueOf(uri), e11);
            }
        } catch (Throwable th2) {
            if (contentProviderClientMakeContentProviderClient != null) {
                contentProviderClientMakeContentProviderClient.release();
            }
            throw th2;
        }
    }

    private TestStorageUtil() {
    }

    public static InputStream getInputStream(Uri uri, ContentResolver contentResolver) throws FileNotFoundException {
        Checks.checkNotNull(uri);
        ContentProviderClient contentProviderClientMakeContentProviderClient = null;
        try {
            try {
                contentProviderClientMakeContentProviderClient = makeContentProviderClient(contentResolver, uri);
                BufferedInputStream bufferedInputStream = new BufferedInputStream(new ParcelFileDescriptor.AutoCloseInputStream(contentProviderClientMakeContentProviderClient.openFile(uri, "r")));
                contentProviderClientMakeContentProviderClient.release();
                return bufferedInputStream;
            } catch (RemoteException e11) {
                throw new TestStorageException("Unable to access content provider: " + String.valueOf(uri), e11);
            }
        } catch (Throwable th2) {
            if (contentProviderClientMakeContentProviderClient != null) {
                contentProviderClientMakeContentProviderClient.release();
            }
            throw th2;
        }
    }

    private static ContentProviderClient makeContentProviderClient(ContentResolver resolver, Uri uri) {
        Checks.checkNotNull(resolver);
        ContentProviderClient contentProviderClientAcquireContentProviderClient = resolver.acquireContentProviderClient(uri);
        if (contentProviderClientAcquireContentProviderClient != null) {
            return contentProviderClientAcquireContentProviderClient;
        }
        throw new TestStorageException(String.format("No content provider registered for: %s. Are all test services apks installed?", uri));
    }
}
