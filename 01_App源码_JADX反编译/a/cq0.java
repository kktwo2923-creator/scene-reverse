package a;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class cq0 implements qq1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f83a;
    public final /* synthetic */ ArrayList b;

    public cq0(View view, ArrayList arrayList) {
        this.f83a = view;
        this.b = arrayList;
    }

    @Override // a.qq1
    public final void a() {
    }

    @Override // a.qq1
    public final void b() {
    }

    @Override // a.qq1
    public final void c() {
    }

    @Override // a.qq1
    public final void d(rq1 rq1Var) {
        rq1Var.v(this);
        this.f83a.setVisibility(8);
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((View) arrayList.get(i)).setVisibility(0);
        }
    }

    @Override // a.qq1
    public final void e() {
    }
}
