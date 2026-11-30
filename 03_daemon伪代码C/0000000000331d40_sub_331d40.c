// sub_331d40 at 0x331d40, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_331d40()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_331e1c:
            sub_369b70(x0, x1, x2, x30);
            continue;
        }
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_30 = x30;
    stack_8 = x29;
    w3 = *(uint64_t*)0x6e55b0;
    if (((w3 >> 0) & 1) == 0) {
        x3 = 1;
        x4 += 0x614;
        while (true) {
            __asm("ldaxr w27, [x4]");
            if (w27 != wzr) {
                break;
            } else {
                __asm("stlxr w27, w3, [x4]");
                if (x27 == 0) break;
                continue;
            }
            break;
        }
        __asm("cset x5, eq");
    } else {
        x3 = 1;
        x4 += 0x614;
        w27 = wzr;
        __asm("casal w27, w3, [x4]");
        __asm("cset x5, eq");
    }
    if (((w5 >> 0) & 1) == 0) {
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x3 = 1;
        stack_20 = x3;
        while (true) {
            x0 = sub_368470(*(uint64_t*)0x6e57f0, sp + 0x20, 8);
            if (w0 == 8) {
                goto label_331dfc;
            } else {
                wzr = w0 + 4;
                if (wzr != 0) break;
                continue;
            }
        }
        wzr = w0 + 11;
        if (wzr != 0) {
            sub_365130("k write failedforEachP: sched.safePointWait != 0schedule: spinning with local workruntime: g is running but p is notinva...", 0x22);
            goto label_331e1c;
        } else {
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        }
    }
label_331dfc:
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

