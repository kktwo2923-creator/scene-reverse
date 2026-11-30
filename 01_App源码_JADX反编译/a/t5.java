package a;

import android.content.SharedPreferences;
import android.widget.SeekBar;
import android.widget.TextView;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.R;

/* loaded from: classes.dex */
public final class t5 implements SeekBar.OnSeekBarChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f573a;
    public final Runnable b;
    public final SharedPreferences c;
    public final TextView d;

    public t5(r5 r5Var, SharedPreferences sharedPreferences, TextView textView, int i) {
        this.f573a = i;
        if (i != 1) {
            this.b = r5Var;
            this.c = sharedPreferences;
            this.d = textView;
        } else {
            this.b = r5Var;
            this.c = sharedPreferences;
            this.d = textView;
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        switch (this.f573a) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                this.d.setText((i * 100) + "mA");
                break;
            default:
                TextView textView = this.d;
                String string = textView.getContext().getString(R.string.battery_bp_status);
                xk1.z(string, "battery_bp_level_desc.co…string.battery_bp_status)");
                dl1.v(new Object[]{Integer.valueOf(i + 30), Integer.valueOf(i + 10)}, 2, string, "format(format, *args)", textView);
                break;
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        switch (this.f573a) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                xk1.x(seekBar);
                int progress = seekBar.getProgress() * 100;
                if (this.c.getInt("charge_limit_ma", 3000) != progress) {
                    this.c.edit().putInt("charge_limit_ma", progress).apply();
                    this.b.run();
                    break;
                }
                break;
            default:
                xk1.x(seekBar);
                int progress2 = seekBar.getProgress() + 30;
                if (this.c.getInt("bp_level", Integer.MIN_VALUE) != progress2) {
                    this.c.edit().putInt("bp_level", progress2).apply();
                    this.b.run();
                    break;
                }
                break;
        }
    }
}
