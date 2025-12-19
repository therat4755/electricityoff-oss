package expo.modules.filesystem.legacy;

import expo.modules.kotlin.exception.CodedException;
import kotlin.Metadata;

/* compiled from: FileSystemExceptions.kt */
@Metadata(m636d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m637d2 = {"Lexpo/modules/filesystem/legacy/FileSystemUnsupportedSchemeException;", "Lexpo/modules/kotlin/exception/CodedException;", "<init>", "()V", "expo-file-system_release"}, m638k = 1, m639mv = {2, 1, 0}, m641xi = 48)
/* loaded from: classes3.dex */
public final class FileSystemUnsupportedSchemeException extends CodedException {
    public FileSystemUnsupportedSchemeException() {
        super("Can't read Storage Access Framework directory, use StorageAccessFramework.readDirectoryAsync() instead", null, 2, null);
    }
}
