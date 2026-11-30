package a;

import android.content.Intent;
import android.view.View;
import android.widget.TextView;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityCpuControl;
import com.omarea.vtools.activities.ActivityPerfOptions;

/* loaded from: classes.dex */
public final /* synthetic */ class w6 implements View.OnClickListener {
    public final /* synthetic */ int c;
    public final /* synthetic */ TextView d;
    public final /* synthetic */ ActivityCpuControl e;

    public /* synthetic */ w6(TextView textView, ActivityCpuControl activityCpuControl, int i) {
        this.c = i;
        this.d = textView;
        this.e = activityCpuControl;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.c;
        ActivityCpuControl activityCpuControl = this.e;
        TextView textView = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                Intent intent = new Intent(textView.getContext(), (Class<?>) ActivityPerfOptions.class);
                intent.putExtra("config", R.raw.perf_uclamp);
                intent.putExtra("title", "CpuCtl");
                activityCpuControl.startActivity(intent);
                break;
            default:
                Intent intent2 = new Intent(textView.getContext(), (Class<?>) ActivityPerfOptions.class);
                intent2.putExtra("config", R.raw.perf_stune);
                intent2.putExtra("title", "SchedTune");
                activityCpuControl.startActivity(intent2);
                break;
        }
    }
}
