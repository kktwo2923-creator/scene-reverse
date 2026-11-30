package a;

import android.content.pm.PackageManager;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class a60 extends lz {
    public e60 f;
    public String g;
    public PackageManager h;
    public v80 i;
    public zc1 j;
    public StringBuilder k;
    public Iterator l;
    public String m;
    public zc1 n;
    public boolean o;
    public /* synthetic */ Object p;
    public final /* synthetic */ e60 q;
    public int r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a60(e60 e60Var, kz kzVar) {
        super(kzVar);
        this.q = e60Var;
    }

    @Override // a.nr
    public final Object e(Object obj) {
        this.p = obj;
        this.r |= Integer.MIN_VALUE;
        return e60.d(this.q, false, this);
    }
}
