package kotlinx.coroutines.channels;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: BufferedChannel.kt */
@Metadata(m638k = 3, m639mv = {2, 0, 0}, m641xi = 48)
@DebugMetadata(m662c = "kotlinx.coroutines.channels.BufferedChannel", m663f = "BufferedChannel.kt", m664i = {}, m665l = {759}, m666m = "receiveCatching-JP2dKIU$suspendImpl", m667n = {}, m668s = {})
/* loaded from: classes3.dex */
final class BufferedChannel$receiveCatching$1<E> extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ BufferedChannel<E> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BufferedChannel$receiveCatching$1(BufferedChannel<E> bufferedChannel, Continuation<? super BufferedChannel$receiveCatching$1> continuation) {
        super(continuation);
        this.this$0 = bufferedChannel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objM3022receiveCatchingJP2dKIU$suspendImpl = BufferedChannel.m3022receiveCatchingJP2dKIU$suspendImpl(this.this$0, this);
        return objM3022receiveCatchingJP2dKIU$suspendImpl == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM3022receiveCatchingJP2dKIU$suspendImpl : ChannelResult.m3032boximpl(objM3022receiveCatchingJP2dKIU$suspendImpl);
    }
}
