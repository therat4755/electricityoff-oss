package expo.modules.fetch;

import expo.modules.kotlin.exception.CodedException;
import kotlin.Metadata;

/* compiled from: FetchExceptions.kt */
@Metadata(m636d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m637d2 = {"Lexpo/modules/fetch/FetchRedirectException;", "Lexpo/modules/kotlin/exception/CodedException;", "<init>", "()V", "expo_release"}, m638k = 1, m639mv = {2, 1, 0}, m641xi = 48)
/* loaded from: classes3.dex */
public final class FetchRedirectException extends CodedException {
    public FetchRedirectException() {
        super("Redirect is not allowed when redirect mode is 'error'", null, 2, 0 == true ? 1 : 0);
    }
}
