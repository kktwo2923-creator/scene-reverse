package defpackage;

import com.omarea.krscript.model.ShellHandlerBase;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: j, reason: case insensitive filesystem */
/* loaded from: res/8L.dex */
public final class C0009j implements Iterator {

    /* renamed from: a, reason: collision with root package name */
    public int f806a;
    public int b;
    public boolean c;
    public final /* synthetic */ int d;
    public final /* synthetic */ C0013n e;

    public C0009j(int i) {
        this.f806a = i;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0009j(C0013n c0013n, int i) {
        this(c0013n.c);
        this.d = i;
        switch (i) {
            case 1:
                this.e = c0013n;
                this(c0013n.c);
                break;
            default:
                this.e = c0013n;
                break;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.b < this.f806a;
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object h;
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i = this.b;
        switch (this.d) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                h = this.e.h(i);
                break;
            default:
                h = this.e.l(i);
                break;
        }
        this.b++;
        this.c = true;
        return h;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.c) {
            throw new IllegalStateException("Call next() before removing an element.");
        }
        int i = this.b - 1;
        this.b = i;
        switch (this.d) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                this.e.j(i);
                break;
            default:
                this.e.j(i);
                break;
        }
        this.f806a--;
        this.c = false;
    }
}
