// sub_33b060 at 0x33b060, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_33b060()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            sub_369b70(x0, x1, x2, x30);
            continue;
        } else {
            break;
        }
        break;
    }
    stack_20 = x30;
    stack_8 = x29;
    w0 = *(uint64_t*)0x6e65b0;
    if (((w0 >> 0) & 1) == 0) {
        x0 += 0x624;
        while (true) {
            __asm("ldaxr w1, [x0]");
            __asm("stlxr w27, wzr, [x0]");
            if (x27 == 0) break;
        }
    } else {
        x0 += 0x624;
        __asm("swpal wzr, w1, [x0]");
    }
    if (w1 == 0) {
        x0 += 0x620;
        w0 = *(uint64_t*)0x6e6620;
        if (w0 == 0) {
            sub_33b110();
        }
    } else {
        stack_10 = w1;
        x0 = xzr;
        while (true) {
            if (w0 < w1 /* unsigned */) {
                sub_33b110(w0);
                w0 = stack_14;
                x0 += 1;
                w1 = stack_10;
                continue;
            } else {
                break;
            }
            break;
        }
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

