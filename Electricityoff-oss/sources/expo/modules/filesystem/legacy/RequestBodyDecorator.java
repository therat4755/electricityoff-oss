package expo.modules.filesystem.legacy;

import kotlin.Metadata;
import okhttp3.RequestBody;

/* compiled from: CountingRequestBody.kt */
@FunctionalInterface
@Metadata(m636d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bç\u0080\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&¨\u0006\u0005"}, m637d2 = {"Lexpo/modules/filesystem/legacy/RequestBodyDecorator;", "", "decorate", "Lokhttp3/RequestBody;", "requestBody", "expo-file-system_release"}, m638k = 1, m639mv = {2, 1, 0}, m641xi = 48)
/* loaded from: classes3.dex */
public interface RequestBodyDecorator {
    RequestBody decorate(RequestBody requestBody);
}
