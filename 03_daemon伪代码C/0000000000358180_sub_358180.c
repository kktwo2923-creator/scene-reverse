// sub_358180 at 0x358180, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_358180()
{
    stack_20 = x30;
    stack_8 = x29;
    x3 = xzr;
    while (true) {
        if (x3 >= 10) {
            break;
        } else {
            if (x3 >= 9) {
                x27 = *(void*)(x0);
                x4 = 0xffe0;
                if (x1 >= x4 /* unsigned */) {
                    goto label_35820c;
                } else {
                    x4 = x0 + 0x20;
                    *(void*)(x4 + x1) = w2;
label_358194:
                    x3 += 1;
                    __asm("lsr x2, x2, #0x7");
                    x1 += 1;
                    continue;
                }
            } else {
                x27 = *(void*)(x0);
                x4 = 0xffe0;
                if (x1 >= x4 /* unsigned */) {
                    goto label_358214;
                } else {
                    x4 = x0 + 0x20;
                    x5 = x2 | -0x80;
                    *(void*)(x4 + x1) = w5;
                    goto label_358194;
                }
            }
        }
    }
    if (x2 != 0) {
        sub_365130("", 0x26);
label_35820c:
        sub_36bea0(0xffe0);
label_358214:
        sub_36bea0(0xffe0);
    } else {
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    }
}

