package a;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.omarea.vtools.R;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class f80 extends om1 implements as0 {
    public final /* synthetic */ View g;
    public final /* synthetic */ LinearLayoutManager h;
    public final /* synthetic */ ArrayList i;
    public final /* synthetic */ ed1 j;
    public final /* synthetic */ u80 k;
    public final /* synthetic */ wr0 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f80(View view, LinearLayoutManager linearLayoutManager, ArrayList arrayList, ed1 ed1Var, u80 u80Var, wr0 wr0Var, kz kzVar) {
        super(2, kzVar);
        this.g = view;
        this.h = linearLayoutManager;
        this.i = arrayList;
        this.j = ed1Var;
        this.k = u80Var;
        this.l = wr0Var;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new f80(this.g, this.h, this.i, this.j, this.k, this.l, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        View view = this.g;
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.chart_sessions);
        ed1 ed1Var = this.j;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(this.h);
            Context context = recyclerView.getContext();
            xk1.z(context, "context");
            ArrayList arrayList = this.i;
            gl glVar = new gl(context, arrayList);
            glVar.o = new e80(ed1Var, arrayList);
            recyclerView.setAdapter(glVar);
        }
        View findViewById = view.findViewById(R.id.btn_cancel);
        u80 u80Var = this.k;
        findViewById.setOnClickListener(new p80(u80Var, 21));
        view.findViewById(R.id.btn_confirm).setOnClickListener(new vh(ed1Var, u80Var, this.l, 20));
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        f80 f80Var = (f80) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        f80Var.e(ur1Var);
        return ur1Var;
    }
}
