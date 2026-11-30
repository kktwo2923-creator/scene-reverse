package a;

import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.model.ChargeStatSession;
import com.omarea.model.DeviceBindInfo;
import java.util.Comparator;

/* loaded from: classes.dex */
public final class jq0 implements Comparator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f288a;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f288a) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                return xk1.I(Boolean.valueOf(!((DeviceBindInfo) obj).getCurrent()), Boolean.valueOf(!((DeviceBindInfo) obj2).getCurrent()));
            default:
                return xk1.I(Integer.valueOf(((ChargeStatSession) obj2).session), Integer.valueOf(((ChargeStatSession) obj).session));
        }
    }
}
