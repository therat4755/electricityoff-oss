package com.google.common.p007io;

import java.io.IOException;

@ElementTypesAreNonnullByDefault
/* loaded from: classes2.dex */
public interface LineProcessor<T> {
    @ParametricNullness
    T getResult();

    boolean processLine(String str) throws IOException;
}
