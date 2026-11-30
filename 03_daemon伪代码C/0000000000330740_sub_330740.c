// sub_330740 at 0x330740, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_330740()
{
    stack_20 = x30;
    stack_8 = x29;
    w2 = *(uint64_t*)0x6e55b0;
    if (((w2 >> 0) & 1) == 0) {
        while (true) {
            __asm("ldaxr x2, [x0]");
            x2 += x1;
            __asm("stlxr w27, x2, [x0]");
            if (x27 == 0) break;
        }
    } else {
        __asm("ldaddal x1, x2, [x0]");
        x2 += x1;
    }
    if (x1 <= 0) {
label_330784:
        if (((x1 >> 63) & 1) == 0) {
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        } else {
            x2 += x1;
            if (x1 > x2) {
                sub_365130("sysMemStat overflow", 0x13);
                __halt(); /* stops here */
            } else {
                x29 = stack_8;
                x30 = stack_0;
                return x0;
            }
        }
    } else {
        if (x1 > x2) {
            sub_365130("sysMemStat overflow", 0x13);
            __halt(); /* stops here */
        } else {
            goto label_330784;
        }
    }
}

