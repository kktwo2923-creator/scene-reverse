package a;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.omarea.vtools.R;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class kl extends wb1 {
    public final Context f;
    public ArrayList g;
    public final wr0 h;

    public kl(Context context, p20 p20Var) {
        ArrayList arrayList = new ArrayList();
        this.f = context;
        this.g = arrayList;
        this.h = p20Var;
    }

    @Override // a.wb1
    public final int c() {
        return this.g.size();
    }

    @Override // a.wb1
    public final long d(int i) {
        return i;
    }

    @Override // a.wb1
    public final void i(vc1 vc1Var, int i) {
        jl jlVar = (jl) vc1Var;
        Object obj = this.g.get(i);
        xk1.z(obj, "list[position]");
        ep1 ep1Var = (ep1) obj;
        double d = ep1Var.i;
        StringBuilder sb = new StringBuilder();
        sb.append(d);
        jlVar.u.setText(sb.toString());
        int i2 = ep1Var.f135a;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(i2);
        jlVar.v.setText(sb2.toString());
        jlVar.w.setText(ep1Var.c);
        String str = ep1Var.j;
        if (str == null) {
            xk1.C1("comm");
            throw null;
        }
        jlVar.x.setText(str);
        jlVar.f642a.setOnClickListener(new zj(jlVar, 6, this));
    }

    @Override // a.wb1
    public final vc1 k(RecyclerView recyclerView, int i) {
        xk1.A(recyclerView, "parent");
        View inflate = LayoutInflater.from(this.f).inflate(R.layout.list_item_thread_float, (ViewGroup) recyclerView, false);
        xk1.z(inflate, "convertView");
        jl jlVar = new jl(inflate);
        View findViewById = inflate.findViewById(R.id.thread_load);
        xk1.z(findViewById, "itemView.findViewById(R.id.thread_load)");
        jlVar.u = (TextView) findViewById;
        View findViewById2 = inflate.findViewById(R.id.thread_pid);
        xk1.z(findViewById2, "itemView.findViewById(R.id.thread_pid)");
        jlVar.v = (TextView) findViewById2;
        View findViewById3 = inflate.findViewById(R.id.item_cpus);
        xk1.z(findViewById3, "itemView.findViewById(R.id.item_cpus)");
        jlVar.w = (TextView) findViewById3;
        View findViewById4 = inflate.findViewById(R.id.item_comm);
        xk1.z(findViewById4, "itemView.findViewById(R.id.item_comm)");
        jlVar.x = (TextView) findViewById4;
        return jlVar;
    }
}
