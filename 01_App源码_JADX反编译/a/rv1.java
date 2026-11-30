package a;

import android.animation.Animator;
import android.view.View;
import android.view.ViewGroup;
import com.omarea.vtools.R;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class rv1 extends sq1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f525a;
    public final /* synthetic */ View b;
    public final /* synthetic */ View c;
    public final /* synthetic */ hf0 d;

    public rv1(hf0 hf0Var, ViewGroup viewGroup, View view, View view2) {
        this.d = hf0Var;
        this.f525a = viewGroup;
        this.b = view;
        this.c = view2;
    }

    @Override // a.sq1, a.qq1
    public final void c() {
        this.f525a.getOverlay().remove(this.b);
    }

    @Override // a.qq1
    public final void d(rq1 rq1Var) {
        this.c.setTag(R.id.save_overlay_view, null);
        this.f525a.getOverlay().remove(this.b);
        rq1Var.v(this);
    }

    @Override // a.sq1, a.qq1
    public final void e() {
        View view = this.b;
        if (view.getParent() == null) {
            this.f525a.getOverlay().add(view);
            return;
        }
        hf0 hf0Var = this.d;
        ArrayList arrayList = hf0Var.o;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((Animator) arrayList.get(size)).cancel();
        }
        ArrayList arrayList2 = hf0Var.s;
        if (arrayList2 == null || arrayList2.size() <= 0) {
            return;
        }
        ArrayList arrayList3 = (ArrayList) hf0Var.s.clone();
        int size2 = arrayList3.size();
        for (int i = 0; i < size2; i++) {
            ((qq1) arrayList3.get(i)).a();
        }
    }
}
