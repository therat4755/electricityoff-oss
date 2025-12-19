package coil3.util;

import kotlin.Metadata;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;

/* compiled from: coroutines.nonJsCommon.kt */
@Metadata(m636d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\b\u0010\u0000\u001a\u00020\u0001H\u0000¨\u0006\u0002"}, m637d2 = {"ioCoroutineDispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "coil-core_release"}, m638k = 2, m639mv = {2, 0, 0}, m641xi = 48)
/* loaded from: classes.dex */
public final class Coroutines_nonJsCommonKt {
    public static final CoroutineDispatcher ioCoroutineDispatcher() {
        return Dispatchers.getIO();
    }
}
