package a;

import com.omarea.vtools.SceneJNI;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class un0 extends om1 implements as0 {
    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new un0(2, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        ot0 ot0Var;
        xk1.B1(obj);
        b2 b2Var = ot0.n;
        try {
            HashMap<String, String> vulkanDeviceInfoMap = SceneJNI.getVulkanDeviceInfoMap();
            if (vulkanDeviceInfoMap != null && !vulkanDeviceInfoMap.isEmpty() && !vulkanDeviceInfoMap.containsKey("error")) {
                ot0Var = new ot0(vulkanDeviceInfoMap);
                return ot0Var;
            }
            ot0Var = new ot0();
            return ot0Var;
        } catch (Exception unused) {
            return new ot0();
        }
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((un0) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
