// sub_5ca680 at 0x5ca680, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_5ca680()
{
    stack_20[0] = x22; stack_20[1] = x21;
    stack_30[0] = x20; stack_30[1] = x19;
    x21 += 0x4d8;
    x22 += 0x4e0;
    x19 = *(uint64_t*)0x6e54d8;
    w8 = *(uint64_t*)0x6e54e0;
    if (w8 != 2) {
        x0 += 0x4e4;
        sub_5cb620();
        w8 = *(void*)(x22);
        if (w8 == 0) {
            x19 += 0x50c;
            x20 += 0x4e4;
            while (true) {
                sub_5cb630(x19, x20);
                w8 = *(void*)(x22);
                if (w8 != 0) break;
            }
        }
        x19 = *(uint64_t*)0x695cf8;
        x8 = *(void*)(x19);
        if (x8 == 0) {
            x0 += 0x548;
            x1 += 0xe4;
            x0 = sub_5cb590();
            if (w0 == 0) {
                w8 = 1;
                *(void*)(x19) = x8;
            }
        }
        w8 = 2;
        x0 += 0x4e4;
        x19 = *(void*)(x21);
        *(void*)(x22) = w8;
        sub_5cb640();
    }
    if (x19 == 0) {
        x0 = xzr;
    } else {
        stack_8 = xzr;
        (*x19)(sp + 8);
        x0 = stack_8;
    }
    x20 = stack_30[0]; x19 = stack_30[1];
    x22 = stack_20[0]; x21 = stack_20[1];
    return x0;
}

