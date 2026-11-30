// sub_30b770 at 0x30b770, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_30b770()
{
    stack_30 = x30;
    stack_8 = x29;
    x3 = *(void*)(x28 + 0x30);
    x27 = *(void*)(x3);
    x3 += 0x530;
    w4 = *(uint64_t*)0x6e55b0;
    if (((w4 >> 0) & 1) == 0) {
        x4 = -1;
        while (true) {
            __asm("ldaxr w5, [x3]");
            x5 += x4;
            __asm("stlxr w27, w5, [x3]");
            if (x27 == 0) break;
        }
    } else {
        x4 = -1;
        __asm("ldaddal w4, w5, [x3]");
        x5 += x4;
    }
    stack_38 = x0;
    stack_20 = x3;
    while (true) {
        if (((w5 >> 31) & 1) == 0) {
            goto label_30b7f8;
        } else {
            sub_332150(x3, x5, x0);
            x0 = stack_38;
            if (((x0 >> 63) & 1) != 0) {
                x3 = stack_20;
                w5 = *(void*)(x3);
                continue;
            } else {
                break;
            }
        }
    }
    x0 = -1;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
label_30b7f8:
    x0 = xzr;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

