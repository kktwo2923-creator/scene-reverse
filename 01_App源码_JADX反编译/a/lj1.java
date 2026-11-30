package a;

import android.widget.SeekBar;

/* loaded from: classes.dex */
public final class lj1 implements SeekBar.OnSeekBarChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.omarea.common.ui.SeekBar f348a;

    public lj1(com.omarea.common.ui.SeekBar seekBar) {
        this.f348a = seekBar;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        if (seekBar != null) {
            seekBar.performHapticFeedback(4);
        }
        int i2 = com.omarea.common.ui.SeekBar.i;
        com.omarea.common.ui.SeekBar seekBar2 = this.f348a;
        seekBar2.a();
        seekBar2.setProgress(i + seekBar2.h);
        SeekBar.OnSeekBarChangeListener onSeekBarChangeListener = seekBar2.f;
        if (onSeekBarChangeListener != null) {
            onSeekBarChangeListener.onProgressChanged(seekBar, seekBar2.getProgress(), z);
        }
        wr0 wr0Var = seekBar2.g;
        if (wr0Var != null) {
            wr0Var.i(Integer.valueOf(seekBar2.getProgress()));
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
        SeekBar.OnSeekBarChangeListener onSeekBarChangeListener = this.f348a.f;
        if (onSeekBarChangeListener != null) {
            onSeekBarChangeListener.onStartTrackingTouch(seekBar);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        SeekBar.OnSeekBarChangeListener onSeekBarChangeListener = this.f348a.f;
        if (onSeekBarChangeListener != null) {
            onSeekBarChangeListener.onStopTrackingTouch(seekBar);
        }
    }
}
