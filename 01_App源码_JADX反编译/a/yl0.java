package a;

import android.widget.SeekBar;
import android.widget.TextView;

/* loaded from: classes.dex */
public final class yl0 implements SeekBar.OnSeekBarChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TextView f745a;
    public final /* synthetic */ wr0 b;
    public final /* synthetic */ vl0 c;
    public final /* synthetic */ wr0 d;

    public yl0(TextView textView, em0 em0Var, u71 u71Var, em0 em0Var2) {
        this.f745a = textView;
        this.b = em0Var;
        this.c = u71Var;
        this.d = em0Var2;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        TextView textView = this.f745a;
        if (textView == null) {
            return;
        }
        textView.setText((CharSequence) this.b.i(Integer.valueOf(seekBar != null ? seekBar.getProgress() : 0)));
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        xk1.x(seekBar);
        this.c.setValue(this.d.i(Integer.valueOf(seekBar.getProgress())));
    }
}
