package defpackage;

import java.util.concurrent.CancellationException;

/* renamed from: a, reason: case insensitive filesystem */
/* loaded from: res/8L.dex */
public final class C0000a {
    public static final C0000a b;
    public static final C0000a c;

    /* renamed from: a, reason: collision with root package name */
    public final CancellationException f7a;

    static {
        if (AbstractFutureC0006g.d) {
            c = null;
            b = null;
        } else {
            c = new C0000a(false, null);
            b = new C0000a(true, null);
        }
    }

    public C0000a(boolean z, CancellationException cancellationException) {
        this.f7a = cancellationException;
    }
}
