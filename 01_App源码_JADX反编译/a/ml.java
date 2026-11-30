package a;

import android.content.Context;
import android.text.SpannableString;
import android.text.style.StyleSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.omarea.ui.fps.ThreadCPUView;
import com.omarea.vtools.R;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class ml extends wb1 {
    public final Context f;
    public final long g;
    public final u31 h;
    public final List i;
    public final Map j;
    public List k;
    public final StyleSpan l;
    public final kv m;
    public RecyclerView n;

    public ml(Context context, long j, List list, u31 u31Var, List list2, Map map) {
        xk1.A(context, "context");
        xk1.A(list2, "sampleIds");
        xk1.A(map, "sampleIndexMap");
        this.f = context;
        this.g = j;
        this.h = u31Var;
        this.i = list2;
        this.j = map;
        this.k = ww.L2(list, new vz(16));
        this.l = new StyleSpan(1);
        this.m = new kv();
    }

    @Override // a.wb1
    public final int c() {
        return this.k.size();
    }

    @Override // a.wb1
    public final long d(int i) {
        return i;
    }

    @Override // a.wb1
    public final void h(RecyclerView recyclerView) {
        xk1.A(recyclerView, "recyclerView");
        this.n = recyclerView;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0049, code lost:
    
        if ((((r2.getWidth() - r2.getPaddingLeft()) - r2.getPaddingRight()) / r3.getResources().getDisplayMetrics().density) >= 560.0f) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x007c, code lost:
    
        r2 = a.dl1.m(new java.lang.Object[]{java.lang.Double.valueOf(r11.c), java.lang.Double.valueOf(r11.e)}, 2, "AVG:%.1f%% MAX:%.1f%%", "format(format, *args)");
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0058, code lost:
    
        r2 = a.dl1.m(new java.lang.Object[]{java.lang.Double.valueOf(r11.f), java.lang.Double.valueOf(r11.g), java.lang.Double.valueOf(r11.c), java.lang.Double.valueOf(r11.e)}, 4, "Wait AVG:%.1f%% MAX:%.1f%%\u3000\u3000|\u3000\u3000Load AVG:%.1f%% MAX:%.1f%%", "format(format, *args)");
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0056, code lost:
    
        if (r3.getResources().getConfiguration().orientation == 2) goto L15;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // a.wb1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(vc1 vc1Var, int i) {
        String m;
        String str;
        ll llVar = (ll) vc1Var;
        fp1 fp1Var = (fp1) this.k.get(i);
        TextView textView = llVar.v;
        if (textView == null) {
            xk1.C1("threadID");
            throw null;
        }
        textView.setText(String.valueOf(fp1Var.f159a));
        TextView textView2 = llVar.w;
        if (textView2 == null) {
            xk1.C1("threadDuration");
            throw null;
        }
        RecyclerView recyclerView = this.n;
        Context context = this.f;
        if (recyclerView != null && recyclerView.getWidth() > 0) {
        }
        textView2.setText(m);
        ThreadCPUView threadCPUView = llVar.x;
        if (threadCPUView == null) {
            xk1.C1("threadTime");
            throw null;
        }
        List list = this.i;
        xk1.A(list, "sampleIds");
        Map map = this.j;
        xk1.A(map, "sampleIndexMap");
        threadCPUView.k = this.g;
        threadCPUView.l = fp1Var;
        threadCPUView.o = list;
        threadCPUView.m = map;
        threadCPUView.n = list.size();
        threadCPUView.s = null;
        threadCPUView.e = ud0.c;
        threadCPUView.p = vd0.c;
        threadCPUView.invalidate();
        TextView textView3 = llVar.u;
        if (textView3 == null) {
            xk1.C1("threadName");
            throw null;
        }
        long j = fp1Var.b;
        u31 u31Var = this.h;
        if (j > (u31Var.b - u31Var.f605a) / 2) {
            SpannableString spannableString = new SpannableString(fp1Var.a());
            spannableString.setSpan(this.l, 0, fp1Var.a().length(), 33);
            str = spannableString;
        } else {
            str = fp1Var.a();
        }
        textView3.setText(str);
    }

    @Override // a.wb1
    public final vc1 k(RecyclerView recyclerView, int i) {
        xk1.A(recyclerView, "parent");
        View inflate = LayoutInflater.from(this.f).inflate(R.layout.list_item_thread_stat, (ViewGroup) null);
        xk1.z(inflate, "convertView");
        ll llVar = new ll(inflate);
        View findViewById = inflate.findViewById(R.id.threadID);
        xk1.z(findViewById, "convertView.findViewById(R.id.threadID)");
        llVar.v = (TextView) findViewById;
        View findViewById2 = inflate.findViewById(R.id.threadName);
        xk1.z(findViewById2, "convertView.findViewById(R.id.threadName)");
        llVar.u = (TextView) findViewById2;
        View findViewById3 = inflate.findViewById(R.id.threadDuration);
        xk1.z(findViewById3, "convertView.findViewById(R.id.threadDuration)");
        llVar.w = (TextView) findViewById3;
        View findViewById4 = inflate.findViewById(R.id.threadTime);
        xk1.z(findViewById4, "convertView.findViewById(R.id.threadTime)");
        llVar.x = (ThreadCPUView) findViewById4;
        TextView textView = llVar.u;
        if (textView != null) {
            textView.setOnLongClickListener(new qj(this, 3, llVar));
            return llVar;
        }
        xk1.C1("threadName");
        throw null;
    }

    @Override // a.wb1
    public final void l(RecyclerView recyclerView) {
        xk1.A(recyclerView, "recyclerView");
        this.n = null;
    }

    @Override // a.wb1
    public final void m(vc1 vc1Var) {
        ThreadCPUView threadCPUView = ((ll) vc1Var).x;
        if (threadCPUView != null) {
            threadCPUView.setTooltipGroup(this.m);
        } else {
            xk1.C1("threadTime");
            throw null;
        }
    }

    @Override // a.wb1
    public final void n(vc1 vc1Var) {
        ThreadCPUView threadCPUView = ((ll) vc1Var).x;
        if (threadCPUView != null) {
            threadCPUView.setTooltipGroup(null);
        } else {
            xk1.C1("threadTime");
            throw null;
        }
    }
}
