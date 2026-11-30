package a;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class rn1 implements Iterable {
    public final ArrayList c = new ArrayList();
    public final Context d;

    public rn1(Context context) {
        this.d = context;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.c.iterator();
    }
}
