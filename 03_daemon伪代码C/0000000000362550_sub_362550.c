// sub_362550 at 0x362550, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_362550()
{
    stack_20 = x30;
    stack_8 = x29;
    w3 = *(uint64_t*)0x6e6aa0;
    if (((w3 >> 0) & 1) != 0) {
        stack_30 = x1;
        stack_38 = x2;
        sub_362490(x0, x2);
        x0 = stack_28;
        x1 = stack_30;
        x2 = stack_38;
    }
    w3 = *(uint64_t*)0x6e65b0;
    if (((w3 >> 0) & 1) == 0) {
        while (true) {
            __asm("ldaxr x27, [x0]");
            if (x27 != x1) {
                break;
            } else {
                __asm("stlxr w27, x2, [x0]");
                if (x27 == 0) break;
                continue;
            }
            break;
        }
        __asm("cset x3, eq");
    } else {
        x27 = x1;
        __asm("casal x27, x2, [x0]");
        __asm("cset x3, eq");
    }
    x0 = x3;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

