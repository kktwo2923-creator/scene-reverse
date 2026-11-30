package a;

import android.view.View;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class aq0 implements Runnable {
    public final /* synthetic */ int c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ ArrayList e;
    public final /* synthetic */ ArrayList f;
    public final /* synthetic */ ArrayList g;

    public aq0(int i, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4) {
        this.c = i;
        this.d = arrayList;
        this.e = arrayList2;
        this.f = arrayList3;
        this.g = arrayList4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        for (int i = 0; i < this.c; i++) {
            View view = (View) this.d.get(i);
            String str = (String) this.e.get(i);
            WeakHashMap weakHashMap = qt1.f501a;
            et1.v(view, str);
            et1.v((View) this.f.get(i), (String) this.g.get(i));
        }
    }
}
