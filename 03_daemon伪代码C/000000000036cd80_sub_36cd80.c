// sub_36cd80 at 0x36cd80, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_36cd80()
{
    stack_20 = x30;
    stack_8 = x29;
    x20 = sp;
    x8 = *(uint64_t*)0x6e58c0;
    x21 = *(void*)(x28 + 0x30);
    x9 = *(void*)(x21 + 0x388);
    stack_8 = x9;
    x9 = *(void*)(x21 + 0x380);
    stack_10 = x9;
    *(void*)(x21 + 0x388) = x30;
    x9 = sp + 0x20;
    *(void*)(x21 + 0x380) = x9;
    x9 = sp;
    x9 &= -16;
    w9 = *(uint64_t*)0x697346;
    if (x9 != 0) {
label_36cdf4:
        (*x8)();
    } else {
        x9 = *(void*)(x21 + 0x48);
        if (x9 == 0) {
            goto label_36cdf4;
        } else {
            if (x9 == x28) {
                goto label_36cdf4;
            } else {
                x22 = *(void*)(x9);
                *(void*)(x22) = x28;
                (*x8)();
                *(void*)(x22) = xzr;
            }
        }
    }
    x1 = stack_10;
    *(void*)(x21 + 0x380) = x1;
    x1 = stack_8;
    *(void*)(x21 + 0x388) = x1;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

