package a;

import java.io.File;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class qg0 implements sj1 {

    /* renamed from: a, reason: collision with root package name */
    public final File f487a;
    public final int b;
    public final int c;

    public qg0(File file) {
        wk1.g(2, "direction");
        this.f487a = file;
        this.b = 2;
        this.c = Integer.MAX_VALUE;
    }

    @Override // a.sj1
    public final Iterator iterator() {
        return new og0(this);
    }
}
