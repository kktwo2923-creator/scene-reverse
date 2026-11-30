package a;

import androidx.recyclerview.widget.RecyclerView;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class nc1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f408a;

    public nc1(RecyclerView recyclerView) {
        this.f408a = recyclerView;
    }

    public final void a() {
        boolean z = RecyclerView.I0;
        RecyclerView recyclerView = this.f408a;
        if (z && recyclerView.v && recyclerView.u) {
            WeakHashMap weakHashMap = qt1.f501a;
            ys1.m(recyclerView, recyclerView.k);
        } else {
            recyclerView.C = true;
            recyclerView.requestLayout();
        }
    }
}
