package a;

import android.content.Intent;
import com.omarea.Scene;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityFpsSession;

/* loaded from: classes.dex */
public final class b9 extends om1 implements as0 {
    public final /* synthetic */ v80 g;
    public final /* synthetic */ z71 h;
    public final /* synthetic */ ActivityFpsSession i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b9(v80 v80Var, z71 z71Var, ActivityFpsSession activityFpsSession, kz kzVar) {
        super(2, kzVar);
        this.g = v80Var;
        this.h = z71Var;
        this.i = activityFpsSession;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new b9(this.g, this.h, this.i, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        int i;
        xk1.B1(obj);
        this.g.a();
        z71 z71Var = this.h;
        long j = z71Var.f761a;
        ActivityFpsSession activityFpsSession = this.i;
        if (j > 0) {
            Intent intent = new Intent(activityFpsSession, (Class<?>) ActivityFpsSession.class);
            intent.putExtra("sessionId", z71Var.f761a);
            intent.putExtra("appName", activityFpsSession.N0);
            Intent intent2 = activityFpsSession.getIntent();
            intent.putExtra("packageName", intent2 != null ? intent2.getStringExtra("packageName") : null);
            Intent intent3 = activityFpsSession.getIntent();
            intent.putExtra("beginTime", intent3 != null ? new Long(intent3.getLongExtra("beginTime", 0L)) : null);
            activityFpsSession.startActivity(intent);
            activityFpsSession.finish();
        } else {
            switch (z71Var.b) {
                case ShellHandlerBase.EVENT_REDE /* 2 */:
                    i = R.string.fps_clip_no_thread_data;
                    break;
                case 3:
                    i = R.string.fps_clip_too_few_samples;
                    break;
                case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                    i = R.string.fps_clip_no_transition;
                    break;
                case 5:
                    i = R.string.fps_clip_too_much_transition;
                    break;
                case ShellHandlerBase.EVENT_WRITE /* 6 */:
                    i = R.string.fps_clip_session_not_found;
                    break;
                case 7:
                    i = R.string.fps_clip_failed;
                    break;
                default:
                    i = 0;
                    break;
            }
            if (i != 0) {
                fq fqVar = Scene.e;
                String string = activityFpsSession.getString(i);
                xk1.z(string, "getString(message)");
                nv1.Y(string, 0);
            }
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        b9 b9Var = (b9) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        b9Var.e(ur1Var);
        return ur1Var;
    }
}
