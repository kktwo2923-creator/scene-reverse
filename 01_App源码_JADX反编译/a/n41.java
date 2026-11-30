package a;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.omarea.vtools.R;
import java.util.Calendar;

/* loaded from: classes.dex */
public final class n41 extends BaseAdapter {
    public static final int f = zr1.d(null).getMaximum(4);
    public static final int g = (zr1.d(null).getMaximum(7) + zr1.d(null).getMaximum(5)) - 1;
    public final m41 c;
    public wt d;
    public final vt e;

    public n41(m41 m41Var, vt vtVar) {
        this.c = m41Var;
        this.e = vtVar;
        throw null;
    }

    public final int a() {
        int i = this.e.g;
        m41 m41Var = this.c;
        Calendar calendar = m41Var.c;
        int i2 = calendar.get(7);
        if (i <= 0) {
            i = calendar.getFirstDayOfWeek();
        }
        int i3 = i2 - i;
        return i3 < 0 ? i3 + m41Var.f : i3;
    }

    @Override // android.widget.Adapter
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Long getItem(int i) {
        if (i < a() || i > c()) {
            return null;
        }
        int a2 = (i - a()) + 1;
        Calendar b = zr1.b(this.c.c);
        b.set(5, a2);
        return Long.valueOf(b.getTimeInMillis());
    }

    public final int c() {
        return (a() + this.c.g) - 1;
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        return g;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i / this.c.f;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x006c  */
    @Override // android.widget.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View getView(int i, View view, ViewGroup viewGroup) {
        Long item;
        Context context = viewGroup.getContext();
        if (this.d == null) {
            this.d = new wt(context);
        }
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mtrl_calendar_day, viewGroup, false);
        }
        int a2 = i - a();
        if (a2 >= 0) {
            m41 m41Var = this.c;
            if (a2 < m41Var.g) {
                textView.setTag(m41Var);
                textView.setText(String.format(textView.getResources().getConfiguration().locale, "%d", Integer.valueOf(a2 + 1)));
                textView.setVisibility(0);
                textView.setEnabled(true);
                item = getItem(i);
                if (item != null) {
                    item.longValue();
                    if (textView != null) {
                        textView.getContext();
                        zr1.c().getTimeInMillis();
                        throw null;
                    }
                }
                return textView;
            }
        }
        textView.setVisibility(8);
        textView.setEnabled(false);
        item = getItem(i);
        if (item != null) {
        }
        return textView;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final boolean hasStableIds() {
        return true;
    }
}
