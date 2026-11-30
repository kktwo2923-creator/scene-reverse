package a;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.omarea.vtools.R;
import java.util.Locale;

/* loaded from: classes.dex */
public final class dy1 extends wb1 {
    public final v11 f;

    public dy1(v11 v11Var) {
        this.f = v11Var;
    }

    @Override // a.wb1
    public final int c() {
        return this.f.Y.h;
    }

    @Override // a.wb1
    public final void i(vc1 vc1Var, int i) {
        v11 v11Var = this.f;
        int i2 = v11Var.Y.c.e + i;
        String format = String.format(Locale.getDefault(), "%d", Integer.valueOf(i2));
        TextView textView = ((cy1) vc1Var).u;
        textView.setText(format);
        Context context = textView.getContext();
        textView.setContentDescription(zr1.c().get(1) == i2 ? String.format(context.getString(R.string.mtrl_picker_navigate_to_current_year_description), Integer.valueOf(i2)) : String.format(context.getString(R.string.mtrl_picker_navigate_to_year_description), Integer.valueOf(i2)));
        wt wtVar = v11Var.b0;
        if (zr1.c().get(1) == i2) {
            rm rmVar = wtVar.b;
        } else {
            rm rmVar2 = wtVar.f688a;
        }
        throw null;
    }

    @Override // a.wb1
    public final vc1 k(RecyclerView recyclerView, int i) {
        return new cy1((TextView) LayoutInflater.from(recyclerView.getContext()).inflate(R.layout.mtrl_calendar_year, (ViewGroup) recyclerView, false));
    }
}
