package a;

import java.io.BufferedReader;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public final class zy0 implements Iterator, bx0 {
    public String c;
    public boolean d;
    public final /* synthetic */ yt1 e;

    public zy0(yt1 yt1Var) {
        this.e = yt1Var;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.c == null && !this.d) {
            String readLine = ((BufferedReader) this.e.b).readLine();
            this.c = readLine;
            if (readLine == null) {
                this.d = true;
            }
        }
        return this.c != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        String str = this.c;
        this.c = null;
        xk1.x(str);
        return str;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
