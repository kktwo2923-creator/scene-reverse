package a;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

/* loaded from: classes.dex */
public final class u11 extends ic1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.google.android.material.datepicker.c f603a;
    public final /* synthetic */ MaterialButton b;
    public final /* synthetic */ v11 c;

    public u11(v11 v11Var, com.google.android.material.datepicker.c cVar, MaterialButton materialButton) {
        this.c = v11Var;
        this.f603a = cVar;
        this.b = materialButton;
    }

    @Override // a.ic1
    public final void a(RecyclerView recyclerView, int i) {
        if (i == 0) {
            recyclerView.announceForAccessibility(this.b.getText());
        }
    }

    @Override // a.ic1
    public final void b(RecyclerView recyclerView, int i, int i2) {
        v11 v11Var = this.c;
        int W0 = i < 0 ? ((LinearLayoutManager) v11Var.d0.getLayoutManager()).W0() : ((LinearLayoutManager) v11Var.d0.getLayoutManager()).X0();
        com.google.android.material.datepicker.c cVar = this.f603a;
        Calendar b = zr1.b(cVar.f.c.c);
        b.add(2, W0);
        v11Var.Z = new m41(b);
        Calendar b2 = zr1.b(cVar.f.c.c);
        b2.add(2, W0);
        b2.set(5, 1);
        Calendar b3 = zr1.b(b2);
        b3.get(2);
        b3.get(1);
        b3.getMaximum(7);
        b3.getActualMaximum(5);
        b3.getTimeInMillis();
        this.b.setText(zr1.a("yMMMM", Locale.getDefault()).format(new Date(b3.getTimeInMillis())));
    }
}
