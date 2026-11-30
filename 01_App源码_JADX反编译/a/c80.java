package a;

import android.util.ArraySet;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class c80 implements e90 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ uu0 f72a;
    public final /* synthetic */ d80 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ TextView d;

    public c80(vg1 vg1Var, d80 d80Var, boolean z, TextView textView) {
        this.f72a = vg1Var;
        this.b = d80Var;
        this.c = z;
        this.d = textView;
    }

    @Override // a.e90
    public final void a(ArrayList arrayList, boolean[] zArr) {
        xk1.A(arrayList, "selected");
        ArraySet arraySet = new ArraySet();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arraySet.add(((mj1) it.next()).c);
        }
        ((vg1) this.f72a).c("scene:monitor_fps", arraySet);
        this.b.c(this.d, this.c);
    }
}
