package a;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.omarea.vtools.R;
import java.util.Calendar;
import java.util.Locale;

/* loaded from: classes.dex */
public final class o30 extends BaseAdapter {
    public final Calendar c;
    public final int d;
    public final int e;

    public o30() {
        Calendar d = zr1.d(null);
        this.c = d;
        this.d = d.getMaximum(7);
        this.e = d.getFirstDayOfWeek();
    }

    public o30(int i) {
        Calendar d = zr1.d(null);
        this.c = d;
        this.d = d.getMaximum(7);
        this.e = i;
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        return this.d;
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i) {
        int i2 = this.d;
        if (i >= i2) {
            return null;
        }
        int i3 = i + this.e;
        if (i3 > i2) {
            i3 -= i2;
        }
        return Integer.valueOf(i3);
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mtrl_calendar_day_of_week, viewGroup, false);
        }
        int i2 = i + this.e;
        int i3 = this.d;
        if (i2 > i3) {
            i2 -= i3;
        }
        Calendar calendar = this.c;
        calendar.set(7, i2);
        textView.setText(calendar.getDisplayName(7, 4, textView.getResources().getConfiguration().locale));
        textView.setContentDescription(String.format(viewGroup.getContext().getString(R.string.mtrl_picker_day_of_week_column_header), calendar.getDisplayName(7, 2, Locale.getDefault())));
        return textView;
    }
}
